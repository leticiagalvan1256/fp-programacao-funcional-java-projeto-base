package exercicios;

import exercicios.base.Aula;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Aula07 extends Aula {

    private final Predicate<Estudante> mulheresAprovadas =
            ((Predicate<Estudante>) Estudante::isMulher)
                    .and(Estudante::hasCurso)
                    .and(Estudante::isAprovado);

    private final Comparator<Estudante> porCurso =
            Comparator.comparing(estudante -> estudante.getCurso().getNome());

    private final Comparator<Estudante> porNota =
            Comparator.comparingDouble(Estudante::getNota);

    private final Comparator<Estudante> cursoCrescenteNotaCrescente =
            porCurso.thenComparing(porNota);

    private final Comparator<Estudante> cursoDecrescenteNotaCrescente =
            porCurso.reversed().thenComparing(porNota);

    private final Comparator<Estudante> cursoDecrescenteNotaDecrescente =
            cursoCrescenteNotaCrescente.reversed();

    private final Comparator<Estudante> cursoCrescenteNotaDecrescente =
            porCurso.thenComparing(porNota.reversed());

    public Aula07() {
    }

    public static void main(String[] args) {
        new Aula07();
    }

    public List<Estudante> getEstudantesMulheresAprovadas() {
        return estudantes.stream()
                .filter(mulheresAprovadas)
                .toList();
    }

    public List<Estudante> getEstudantesMulheresAprovadasOrdenadasPorCursoAndNota() {
        return estudantes.stream()
                .filter(mulheresAprovadas)
                .sorted(cursoCrescenteNotaCrescente)
                .toList();
    }

    public List<Estudante> getEstudantesMulheresAprovadasOrdenadasPorCursoDecrescenteAndNotaCrescente() {
        return estudantes.stream()
                .filter(mulheresAprovadas)
                .sorted(cursoDecrescenteNotaCrescente)
                .toList();
    }

    public List<Estudante> getEstudantesMulheresAprovadasNaoOrdenadasModificavel() {
        return estudantes.stream()
                .filter(mulheresAprovadas)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public List<Estudante> getEstudantesMulheresAprovadasOrdenadasTotalmenteDecrescente() {
        return estudantes.stream()
                .filter(mulheresAprovadas)
                .sorted(cursoDecrescenteNotaDecrescente)
                .toList();
    }

    public List<Estudante> getEstudantesMulheresAprovadasOrdenadasPorCursoCrescenteAndNotaDecrescente() {
        return estudantes.stream()
                .filter(mulheresAprovadas)
                .sorted(cursoCrescenteNotaDecrescente)
                .toList();
    }
}
