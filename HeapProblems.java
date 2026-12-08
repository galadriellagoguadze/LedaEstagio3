package adt.heap;

import java.util.Arrays;
import java.util.Comparator;

public class HeapProblems<T extends Comparable<T>>{

    protected T[] heap;
	protected int index = -1;
	/**
	 * O comparador é utilizado para fazer as comparações da heap. O ideal é
	 * mudar apenas o comparator e mandar reordenar a heap usando esse
	 * comparator. Assim os metodos da heap não precisam saber se vai funcionar
	 * como max-heap ou min-heap.
	 */
	protected Comparator<T> comparator;

	protected static final int INITIAL_SIZE = 20;
	protected static final int INCREASING_FACTOR = 10;

	/**
	 * Construtor da classe. Note que de inicio a heap funciona como uma
	 * min-heap. Ou seja, voce deve considerar que a heap usa o comparator
	 * interno e se o comparator responde compare(x,y) < 0 entao o x eh menor
	 * e sobe na heap.
	 */
	@SuppressWarnings("unchecked")
	public HeapProblems(Comparator<T> comparator) {
		this.heap = (T[]) (new Comparable[INITIAL_SIZE]);
		this.comparator = comparator;
	}

	// /////////////////// METODOS IMPLEMENTADOS
	@SuppressWarnings("unused")
	private int parent(int i) {
		return (i - 1) / 2;
	}

	/**
	 * Deve retornar o indice que representa o filho a esquerda do elemento
	 * indexado pela posicao i no vetor
	 */
	@SuppressWarnings("unused")
	private int left(int i) {
		return (i * 2 + 1);
	}

	/**
	 * Deve retornar o indice que representa o filho a direita do elemento
	 * indexado pela posicao i no vetor
	 */
	@SuppressWarnings("unused")
	private int right(int i) {
		return (i * 2 + 1) + 1;
	}

	
	public boolean isEmpty() {
		return (index == -1);
	}

	
	public T[] toArray() {
		return Arrays.copyOf(this.heap, this.index + 1);
	}
     /**
     * 1. Retorna quantas vezes um elemento aparece na heap.
     *
     * Exemplo:
     * Heap: [10, 8, 9, 3, 5, 7, 8]
     * countOccurrences(8) -> 2
     */
    public int countOccurrences(T element) {
        int res = 0;
		if(!isEmpty() && element != null){
			for(int i = 0; i <= index; i++){
				if(heap[i].equals(element)){
					res++;
				}
			}
		}
        return res;
    }

    /**
     * 2. Verifica se determinado elemento existe na heap.
     *
     * Exemplo:
     * Heap: [20, 15, 18, 7, 10, 12]
     * contains(15) -> true
     * contains(5)  -> false
     */
    public boolean contains(T element) {
        boolean contains = false;
		if(!isEmpty() && element != null){
			for(int i = 0; i <= index; i++){
				if(heap[i].equals(element)){
					contains = true;
				}
			}
		}
        return contains;
    }

    /**
     * 3. Retorna a quantidade de folhas da heap.
     *
     * Uma folha e um no que nao possui filhos.
     *
     * Exemplo:
     *         20
     *        /  \
     *       15   18
     *      / \   /
     *     7  10 12
     *
     * getLeavesCount() -> 3
     */
    public int getLeavesCount() {
        int res = 0;
		if(!isEmpty()){
			for(int i = 0; i <= index; i++){
				int left = left(i);
				int right = right(i);

				if(heap[left] == null && heap[right] == null){
					res++;
				}
			}
		}
        return res;
    }

    /**
     * 4. Retorna a altura da heap.
     *
     * A raiz esta no nivel 0.
     * Heap vazia tem altura -1.
     *
     * Exemplo:
     *         20
     *        /  \
     *       15   18
     *      /
     *     7
     *
     * getHeight() -> 2
     */
    public int getHeight() {
        int height = 0;
        boolean encontrado = false;
        int i = 0;
        while(!encontrado){
            int left = left(i);
            if(heap[left] == null){
                encontrado = 
            }
        }
    }

    /**
     * 5. Retorna o segundo maior elemento de uma MAX HEAP.
     *
     * Exemplo:
     *         50
     *        /  \
     *       30   40
     *      / \   /
     *     10 20 35
     *
     * getSecondLargest() -> 40
     */
    public T getSecondLargest() {
        // TODO
        return null;
    }

    /**
     * 6. Retorna o k-esimo menor elemento da heap.
     *
     * k comeca em 1.
     *
     * Exemplo:
     * Heap: [20, 8, 15, 3, 5, 10, 12]
     *
     * getKthSmallest(1) -> 3
     * getKthSmallest(2) -> 5
     * getKthSmallest(3) -> 8
     */
    public T getKthSmallest(int k) {
        // TODO
        return null;
    }

    /**
     * 7. Retorna quantos elementos existem em determinado nivel.
     *
     * A raiz esta no nivel 0.
     *
     * Exemplo:
     *         20          nivel 0
     *        /  \
     *       15   18       nivel 1
     *      / \   /
     *     7  10 12        nivel 2
     *
     * countLevel(0) -> 1
     * countLevel(1) -> 2
     * countLevel(2) -> 3
     */
    public int countLevel(int level) {
        // TODO
        return 0;
    }

    /**
     * 8. Remove todas as ocorrencias de um elemento.
     *
     * Deve manter a propriedade da heap.
     *
     * Exemplo:
     * Heap: [20, 15, 18, 7, 15, 12]
     *
     * removeAll(15)
     *
     * Resultado: [20, 12, 18, 7]
     */
    public void removeAll(T element) {
        // TODO
    }

    /**
     * 9. Verifica se o array representa uma heap valida,
     * considerando o comparator da heap.
     *
     * Exemplo para MAX HEAP:
     * [20, 15, 18, 7, 10] -> true
     * [10, 20, 18, 7, 15] -> false
     */
    public boolean isValidHeap() {
        // TODO
        return false;
    }

    /**
     * 10. Combina duas heaps em uma unica heap.
     *
     * A heap resultante deve preservar a propriedade
     * definida pelo comparator.
     */
    public void merge(HeapImpl<T> other) {
        // TODO
    }

    /**
     * 11. Remove todos os elementos maiores que o valor recebido.
     *
     * Deve manter a propriedade da heap.
     */
    public void removeGreaterThan(T element) {
        // 1) acha o indice do primeiro elemento maior que element
        boolean encontrado = false;
        int i = 0;
        while(!encontrado){
            if(heap[i].compareTo(element) > 0){
                encontrado = true;
            }
            i++;
        }

        // 2) Remove a partir do i encontrado
        for(int j = i; i < index; i++){
            heap[j] = null;
        }
    }

    /**
     * 12. Substitui a raiz pelo elemento recebido e reorganiza a heap.
     *
     * Exemplo para MAX HEAP:
     * Heap: [50, 30, 40, 10, 20]
     *
     * replaceRoot(25)
     *
     * Resultado: [40, 30, 25, 10, 20]
     */
    public void replaceRoot(T element) {
        // TODO
    }
}
