public class BinaryTreeArray02 {
    Mahasiswa02[] dataMahasiswa;
    int idxLast;
 
    public BinaryTreeArray02() {
        this.dataMahasiswa = new Mahasiswa02[10];
        this.idxLast = -1;
    }
 
    void populateData(Mahasiswa02 dataMhs[], int idxLast) {
        this.dataMahasiswa = dataMhs;
        this.idxLast = idxLast;
    }
 
    void traverseInOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                traverseInOrder(2 * idxStart + 1);
                dataMahasiswa[idxStart].tampilInformasi();
                traverseInOrder(2 * idxStart + 2);
            }
        }
    }
 
    //Tugas Praktikum no. 4a: tambah data ke binary tree array
    void add(Mahasiswa02 data) {
        if (idxLast + 1 >= dataMahasiswa.length) {
            System.out.println("Array penuh, tidak bisa menambah data lagi.");
            return;
        }
        idxLast++;
        dataMahasiswa[idxLast] = data;
    }
 
    //Tugas Praktikum no. 4b: traversePreOrder untuk binary tree array
    void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                dataMahasiswa[idxStart].tampilInformasi();
                traversePreOrder(2 * idxStart + 1);
                traversePreOrder(2 * idxStart + 2);
            }
        }
    }
}