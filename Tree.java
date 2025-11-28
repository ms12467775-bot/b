
public class Tree{
    class Node{
        int item;
        Node right;
        Node left;
        Node(){
            item=0;
            right=null;
            left=null;
        }

        public class BST{
            Node root;
            BST(){
            root=null;
            }
Node insert(Node root,int item){
    Node n=new Node();
    if(root==null){
        return n;
    }
    if(item<root.item){
        root.left=insert(root.left,item);
    }
    if(item>root.item){
        root.right=insert(root.right,item);
    }
    return root;
}
            
           }
        }
        Node Delete(Node root,int item){
            if (root==null){
                return null;
            }
            if(item<root.item){
               root.left= Delete(root.left,item);
            }
            if (item>root.item){
              root.right=  Delete(root.right,item);
            }
            else
            {
                if(root.left==null&&root.right==null){//leaf
               return null;
                }
                if (root.left==null ){ 

                    return root.right;
                }
                   if(root.right==null) {

                    return root.left;
                   }
                   Node current=root.right;
                   while(current.left!=null){
                    current=current.left;
                   }
                   root.item=current.item;
                   root.right=Delete(root.right,current.item);
             
                }
                return root;
            }
        }
    
