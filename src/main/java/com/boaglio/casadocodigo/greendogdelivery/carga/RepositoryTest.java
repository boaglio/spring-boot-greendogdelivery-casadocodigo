package com.boaglio.casadocodigo.greendogdelivery.carga;

import com.boaglio.casadocodigo.greendogdelivery.api.FluxoPedido;
import com.boaglio.casadocodigo.greendogdelivery.domain.Cliente;
import com.boaglio.casadocodigo.greendogdelivery.domain.Item;
import com.boaglio.casadocodigo.greendogdelivery.domain.Pedido;
import com.boaglio.casadocodigo.greendogdelivery.repository.ClienteRepository;
import com.boaglio.casadocodigo.greendogdelivery.repository.ItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RepositoryTest
		implements ApplicationRunner
{

	Logger logger = LoggerFactory.getLogger(ApplicationRunner.class.getSimpleName());

	@Autowired
	private ClienteRepository clienteRepository;

	@Autowired
	private ItemRepository itemRepository;

	@Override
	public void run(ApplicationArguments applicationArguments) throws Exception {

		logger.info(">>> Iniciando carga de dados...");
		var fernando = new Cliente(null,"Fernando Boaglio","Sampa");
		var zePequeno = new Cliente(null,"Zé Pequeno","Cidade de Deus");

		var dog1 = new Item(null,"Green Dog tradicional",25d);
		var dog2 = new Item(null,"Green Dog tradicional picante",27d);
		var dog3 = new Item(null,"Green Dog max salada",30d);

		// os ids sao gerados pelo banco, na ordem em que os registros sao gravados
		itemRepository.saveAll(List.of(dog2,dog3,dog1));

		var listaPedidoFernando1 = new ArrayList<Item>();
		listaPedidoFernando1.add(dog1);

		var listaPedidoZePequeno1 = new ArrayList<Item>();
		listaPedidoZePequeno1.add(dog2);
		listaPedidoZePequeno1.add(dog3);

		var pedidoDoFernando = new Pedido(null,fernando,listaPedidoFernando1,dog1.getPreco(),FluxoPedido.CHEGOU_NA_COZINHA.name() );
		fernando.novoPedido(pedidoDoFernando);

		var pedidoDoZepequeno = new Pedido(null,zePequeno,listaPedidoZePequeno1, dog2.getPreco()+dog3.getPreco(),FluxoPedido.CHEGOU_NA_COZINHA.name());
		zePequeno.novoPedido(pedidoDoZepequeno);

		logger.info(">>> Pedido 1 - Fernando : "+ pedidoDoFernando);
		logger.info(">>> Pedido 2 - Ze Pequeno: "+ pedidoDoZepequeno);

		clienteRepository.saveAndFlush(zePequeno);
		logger.info(">>> Gravado cliente 2: "+zePequeno);

		var listaPedidoFernando2 = new ArrayList<Item>();
		listaPedidoFernando2.add(dog2);
		var pedido2DoFernando  = new Pedido(null,fernando,listaPedidoFernando2,dog2.getPreco(),FluxoPedido.CHEGOU_NA_COZINHA.name());
		fernando.novoPedido(pedido2DoFernando);
		clienteRepository.saveAndFlush(fernando);
		logger.info(">>> Pedido 2 - Fernando : "+ pedido2DoFernando);
		logger.info(">>> Gravado cliente 1: "+fernando);

	}

}
