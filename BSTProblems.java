
package problems;

import adt.bst.BSTImpl;
import adt.bst.BSTNode;

public class BSTProblems extends BSTImpl<Integer> {

    /**
     * Retorna a quantidade de folhas da BST.
     *
     * Uma folha é um nó que não possui filhos não NIL.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    15
     *    / \
     *   2   7
     *
     * Resultado: 3
     *
     * Complexidade esperada: O(n).
     */
    public int countLeaves() {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna a quantidade de nós que possuem exatamente
     * um filho não NIL.
     *
     * Exemplo:
     *       10
     *      /
     *     5
     *      \
     *       7
     *
     * Resultado: 2
     *
     * Complexidade esperada: O(n).
     */
    public int countOneChild() {
        return countOneChild(this.root);
    }

    private int countOneChild(BSTNode<Integer> node){
        int count = 0;

        if(!node.isEmpty()){
            if((!node.getRight().isEmpty() && node.getLeft().isEmpty()) || (node.getRight().isEmpty() && !node.getLeft().isEmpty())){
                count++;        
            }
            count += countOneChild((BSTNode<Integer>) node.getLeft());
            count += countOneChild((BSTNode<Integer>) node.getRight());
        }

        return count;
    }

    /**
     * Retorna a soma de todos os elementos da BST.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    15
     *
     * Resultado: 30
     *
     * Complexidade esperada: O(n).
     */
    public int sum() {
        return sum(this.root);
    }

    private int sum(BSTNode<Integer> node){
        int sum = 0;
        
        if(!node.isEmpty()){
            sum += node.getData();
            sum += sum((BSTNode<Integer>) node.getRight());
            sum += sum((BSTNode<Integer>) node.getLeft());
        }
        
        return sum;
    }

    /**
     * Retorna true se a BST contém o elemento informado
     * e false caso contrário.
     *
     * Não utilize o método search() da classe pai.
     *
     * Complexidade esperada: O(h).
     */
    public boolean contains(Integer element) {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna o segundo maior elemento da BST.
     *
     * Caso a árvore tenha menos de dois elementos,
     * retorna null.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    20
     *         /
     *        15
     *
     * Resultado: 15
     *
     * Complexidade esperada: O(h).
     */
    public Integer secondMaximum() {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna o segundo menor elemento da BST.
     *
     * Caso a árvore tenha menos de dois elementos,
     * retorna null.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    20
     *      \
     *       7
     *
     * Resultado: 7
     *
     * Complexidade esperada: O(h).
     */
    public Integer secondMinimum() {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna a quantidade de elementos que estão
     * em um determinado nível da BST.
     *
     * A raiz está no nível 0.
     *
     * Exemplo:
     *       10          nível 0
     *      /  \
     *     5    15       nível 1
     *    /
     *   2               nível 2
     *
     * level = 1
     * Resultado: 2
     *
     * Se o nível não existir, retorna 0.
     *
     * Complexidade esperada: O(n).
     */
    public int countLevel(int level) {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna true se a BST possui a mesma quantidade
     * de elementos nas subárvores esquerda e direita
     * da raiz.
     *
     * Uma árvore vazia é considerada balanceada
     * em quantidade de nós.
     *
     * Complexidade esperada: O(n).
     */
    public boolean hasSameNumberOfNodes() {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna a quantidade de elementos da BST que são
     * maiores que min e menores que max.
     *
     * Os limites não devem ser incluídos.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    15
     *    / \   / \
     *   2  7  12  20
     *
     * min = 5
     * max = 15
     *
     * Resultado: 2 (7 e 12)
     *
     * Complexidade esperada: O(n).
     */
    public int countBetween(Integer min, Integer max) {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna true se a árvore é uma BST válida.
     *
     * Deve verificar se todos os elementos da subárvore
     * esquerda são menores que o nó e todos os elementos
     * da subárvore direita são maiores que o nó.
     *
     * Não basta comparar apenas os filhos imediatos.
     *
     * Complexidade esperada: O(n).
     */
    public boolean isValidBST() {
        throw new UnsupportedOperationException();
    }

    /**
     * Retorna o ancestral comum mais próximo (Lowest Common
     * Ancestor - LCA) de dois elementos existentes na BST.
     *
     * Caso algum elemento não exista, retorna null.
     *
     * Exemplo:
     *          20
     *         /  \
     *       10    30
     *      /  \
     *     5   15
     *
     * LCA(5, 15) = 10
     * LCA(5, 30) = 20
     *
     * Complexidade esperada: O(h).
     */
    public Integer lowestCommonAncestor(Integer a, Integer b) {
        throw new UnsupportedOperationException();
    }

    /**
     * Remove todos os elementos da BST que são menores
     * que o valor informado.
     *
     * Exemplo:
     *       10
     *      /  \
     *     5    15
     *    / \
     *   2   7
     *
     * removeLessThan(7)
     *
     * Resultado: {7, 10, 15}
     *
     * Não utilize estruturas auxiliares.
     *
     * Complexidade esperada: O(n).
     */
    public void removeLessThan(Integer value) {
        throw new UnsupportedOperationException();
    }

}
