import java.util.Comparator;

public class InsertionSort<T> extends ObservableSort<T> {
    
    private void insert(T[] array, int i, Comparator<T> comparator, boolean decrescente){
        T eleito = array[i];
        int indiceComparacao = i - 1;

        while(indiceComparacao >= 0 && 
              (decrescente ? comparator.compare(eleito, array[indiceComparacao]) > 0 
                           : comparator.compare(eleito, array[indiceComparacao]) < 0)){
            
            notificarComparacao(indiceComparacao, i);
            array[indiceComparacao + 1] = array[indiceComparacao];
            notificarTroca(indiceComparacao + 1, indiceComparacao);
            indiceComparacao--;    
        }
        
        
        if (indiceComparacao >= 0) {
            notificarComparacao(indiceComparacao, i);
        }
        
        array[indiceComparacao + 1] = eleito;
    }

    public T[] sort(T[] array, Comparator<T> comparator){
        return sort(array, comparator, false); 
    }
    
    public T[] sort(T[] array, Comparator<T> comparator, boolean decrescente){
        for(int i = 1; i < array.length; i++){
            insert(array, i, comparator, decrescente);
        }
        notificarConclusao();
        return array;
    }

    public T[] sort(T[] array){
        return sort(array, (a,b)->((Comparable<T>) a).compareTo(b), false);
    }
    
    public T[] sort(T[] array, boolean decrescente){
        return sort(array, (a,b)->((Comparable<T>) a).compareTo(b), decrescente);
    }
}