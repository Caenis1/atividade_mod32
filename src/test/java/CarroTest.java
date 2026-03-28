import java.time.Instant;
import java.util.List;

import atividade_mod32.dao.CarroDAO;
import atividade_mod32.dao.ICarroDAO;
import atividade_mod32.dao.IMarcaDAO;
import atividade_mod32.dao.MarcaDAO;
import atividade_mod32.domain.Carro;
import atividade_mod32.domain.Marca;

public class CarroTest {
	
    private ICarroDAO carroDao;
	
	private IMarcaDAO marcaDao;
	
	public CarroTest() {
		carroDao = new CarroDAO();
		marcaDao = new MarcaDAO();
	}

	@Test
	public void cadastrar() {
		Marca marca = new Marca();
		marca.setNome("Marca de Teste");
		marca = marcaDao.cadastrar(marca);

		Carro carro = new Carro();
		carro.setCodigo("ABC1234");
		carro.setDataFabri(Instant.now());
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);

		assertNotNull(carro);
		assertNotNull(carro.getId());
	}
}
		cursoDao = new CursoDao();
	}
	
	@After
	public void end() {
		List<Carro> list = carroDao.buscarTodos();
		list.forEach(car -> carroDao.excluir(car));
		
		List<Marca> listCursos = marcaDao.buscarTodos();
		listCursos.forEach(mar -> marcaDao.excluir(mar));
	}

	@Test
	public void cadastrar() {
		Marca marca = criarMarca("Marca de Teste");
		Carro carro = new Carro();
		carro.setCodigo("ABC1234");
		carro.setDataFabri(Instant.now());
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
	}

	private Marca criarMarca(String nome) {
		Marca marca = new Marca();
		marca.setNome(nome);
		return marcaDao.cadastrar(marca);
	}
}
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
	}
	
	@Test
	public void pesquisarPorMarca() {
		Marca marca = criarMarca("Marca de Teste");
		Carro carro = new Carro();
		carro.setCodigo("ABC1234");
		carro.setDataFabri(Instant.now());
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
	}
}
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
		
		Carro carroBD = carroDao.buscarPorMarca(marca);
		assertNotNull(carroBD);
		assertEquals(carro.getId(), carroBD.getId());
	}
	
	@Test
	public void pesquisarPorCodigoMarca() {
		Marca marca = criarMarca("Marca de Teste");
		Carro carro = new Carro();
		carro.setCodigo("ABC1234");
		carro.setDataFabri(Instant.now());
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
		
		Carro carroBD = carroDao.buscarPorCodigoMarca(carro.getCodigo());
		assertNotNull(carroBD);
		assertEquals(carro.getId(), carroBD.getId());
	}
}
		carro.setValor(2000d);
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
		
		Carro carroBD = carroDao.buscarPorCodigoMarca(carro.getCodigo());
		assertNotNull(carroBD);
		assertEquals(carro.getId(), carroBD.getId());
	}
	
	@Test
	public void pesquisarPorCodigoMarcaCriteria() {
		Marca marca = criarMarca("Marca de Teste");
		Carro carro = new Carro();
		carro.setCodigo("ABC1234");
		carro.setDataFabri(Instant.now());
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
		
		Carro carroBD = carroDao.buscarPorCodigoMarcaCriteria(carro.getCodigo());
		assertNotNull(carroBD);
		assertEquals(carro.getId(), carroBD.getId());
	}
}
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
		
		Carro carroBD = carroDao.buscarPorCodigoMarcaCriteria(carro.getCodigo());
		assertNotNull(carroBD);
		assertEquals(carro.getId(), carroBD.getId());
	}
	
	@Test
	public void pesquisarPorCursoCriteria() {
		Marca marca = criarMarca("A1");
		Carro carro = new Carro();
		carro.setCodigo("A1");
		carro.setDataFabri(Instant.now());
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
		
		Carro carroBD = carroDao.buscarPorCodigoMarcaCriteria(carro.getCodigo());
		assertNotNull(carroBD);
		assertEquals(carro.getId(), carroBD.getId());
	}
}
		carro.setMarca(marca);
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
		
		Carro carroBD = carroDao.buscarPorodigoMarcaCriteria(carro.getCodigo());
		assertNotNull(carroBD);
		assertEquals(carro.getId(), carroBD.getId());
	}
	
	private Marca criarMarca(String codigo) {
		Marca marca = new Marca();
		marca.setCodigo(codigo);
		marca.setDescricao("MARCA TESTE");
		marca.setNome("Marca de Teste");
		return marcaDao.cadastrar(marca);
	}



