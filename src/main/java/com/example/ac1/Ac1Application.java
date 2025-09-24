package com.example.ac1;

import com.example.ac1.models.Diretor;
import com.example.ac1.models.Filme;
import com.example.ac1.Repositories.DiretorRepository;
import com.example.ac1.Repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Ac1Application implements CommandLineRunner {

    @Autowired
    private FilmeRepository filmeRepository;
    
    @Autowired
    private DiretorRepository diretorRepository;

    public static void main(String[] args) {
        SpringApplication.run(Ac1Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("====== INICIANDO TESTES AC1 ======\n");
        
        System.out.println("===== TESTANDO FILMES SEM DIRETOR =====");
        
        Filme filme1 = Filme.builder()
                .titulo("Vingadores: Ultimato")
                .duracao(181)
                .build();
        
        Filme filme2 = Filme.builder()
                .titulo("Vingadores: Guerra Infinita")
                .duracao(149)
                .build();
        
        Filme filme3 = Filme.builder()
                .titulo("Homem de Ferro")
                .duracao(126)
                .build();
        
        filmeRepository.saveAll(Arrays.asList(filme1, filme2, filme3));
        System.out.println(" 3 filmes inseridos com sucesso!\n");
        
       
        System.out.println(" FILMES COM DURAÇÃO MAIOR QUE 140 MINUTOS:");
        List<Filme> filmesLongos = filmeRepository.findByDuracaoGreaterThan(140);
        filmesLongos.forEach(f -> System.out.println("- " + f.getTitulo() + " (" + f.getDuracao() + " min)"));
        System.out.println();
        
        
        System.out.println("FILMES COM DURAÇÃO MENOR OU IGUAL A 150 MINUTOS:");
        List<Filme> filmesMedias = filmeRepository.findByDuracaoLessThanEqual(150);
        filmesMedias.forEach(f -> System.out.println("- " + f.getTitulo() + " (" + f.getDuracao() + " min)"));
        System.out.println();
        
        
        System.out.println(" FILMES QUE COMEÇAM COM 'VINGADORES':");
        List<Filme> filmesVingadores = filmeRepository.findByTituloStartingWithIgnoreCase("Vingadores");
        filmesVingadores.forEach(f -> System.out.println("- " + f.getTitulo()));
        System.out.println();
        
        
        System.out.println("===== TESTANDO DIRETORES COM FILMES =====");
        
        Diretor diretor1 = Diretor.builder()
                .nome("Anthony Russo")
                .build();
        
        Diretor diretor2 = Diretor.builder()
                .nome("Jon Favreau")
                .build();
        
        diretor1 = diretorRepository.save(diretor1);
        diretor2 = diretorRepository.save(diretor2);
        
        Filme filmeComDiretor1 = Filme.builder()
                .titulo("Capitão América: Guerra Civil")
                .duracao(147)
                .diretor(diretor1)
                .build();
        
        Filme filmeComDiretor2 = Filme.builder()
                .titulo("Homem de Ferro 2")
                .duracao(124)
                .diretor(diretor2)
                .build();
        
        Filme filmeComDiretor3 = Filme.builder()
                .titulo("O Rei Leão (2019)")
                .duracao(118)
                .diretor(diretor2)
                .build();
        
        filmeRepository.saveAll(Arrays.asList(filmeComDiretor1, filmeComDiretor2, filmeComDiretor3));
        System.out.println(" 2 diretores com filmes associados inseridos!\n");
        
        System.out.println(" DIRETORES CUJO NOME COMEÇA COM 'JON':");
        List<Diretor> diretoresJon = diretorRepository.findByNomeStartingWithIgnoreCase("Jon");
        diretoresJon.forEach(d -> System.out.println("- " + d.getNome()));
        System.out.println();
        
        System.out.println(" DIRETOR COM ID " + diretor2.getId() + " E SEUS FILMES (usando LEFT JOIN FETCH):");
        Optional<Diretor> diretorComFilmes = diretorRepository.findByIdWithFilmes(diretor2.getId());
        if (diretorComFilmes.isPresent()) {
            Diretor d = diretorComFilmes.get();
            System.out.println("Diretor: " + d.getNome());
            System.out.println("Filmes dirigidos:");
            d.getFilmes().forEach(f -> System.out.println("  - " + f.getTitulo() + " (" + f.getDuracao() + " min)"));
        }
        System.out.println();
        
        System.out.println(" DIRETOR COM ID " + diretor1.getId() + " E SEUS FILMES (usando LEFT JOIN FETCH):");
        Optional<Diretor> diretor1ComFilmes = diretorRepository.findByIdWithFilmes(diretor1.getId());
        if (diretor1ComFilmes.isPresent()) {
            Diretor d = diretor1ComFilmes.get();
            System.out.println("Diretor: " + d.getNome());
            System.out.println("Filmes dirigidos:");
            d.getFilmes().forEach(f -> System.out.println("  - " + f.getTitulo() + " (" + f.getDuracao() + " min)"));
        }
        
        System.out.println("\n====== TODOS OS TESTES AC1 CONCLUÍDOS COM SUCESSO! ======");
    }
}