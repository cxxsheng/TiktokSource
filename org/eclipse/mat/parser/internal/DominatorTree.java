package org.eclipse.mat.parser.internal;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.IOException;
import java.util.Arrays;
import java.util.NoSuchElementException;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.collect.ArrayUtils;
import org.eclipse.mat.collect.BitField;
import org.eclipse.mat.collect.IteratorInt;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.index.IndexManager;
import org.eclipse.mat.parser.index.IndexWriter;
import org.eclipse.mat.parser.internal.util.IntStack;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.SimpleMonitor;

/* loaded from: classes49.dex */
public class DominatorTree {

    public static class Calculator {
        public static int ROOT_VALUE = -1;
        public static int[] ROOT_VALUE_ARR = {-1};
        public int[] anchestor;
        public int[] bucket;
        public int[] dom;
        public int[] gcRootsArray;
        public BitField gcRootsSet;
        public IIndexReader.IOne2ManyIndex inboundIndex;
        public int[] label;
        public SimpleMonitor monitor;
        public int n;
        public IIndexReader.IOne2ManyIndex outboundIndex;
        public int[] parent;
        public int r;
        public int[] semi;
        public SnapshotImpl snapshot;
        public int[] vertex;

        public class FlatDominatorTree {
            public int[] dom;
            public SnapshotImpl dump;
            public int[] elements;
            public long[] ts;
            public long[] tempLongArray = new long[1000000];
            public int[] tempIntArray = new int[1000000];

            public class SuccessorsEnum {
                public int nextIndex;
                public int parent;

                public boolean hasMoreElements() {
                    if (this.nextIndex > 0) {
                        return true;
                    }
                    return false;
                }

                public int nextElement() {
                    int i = this.nextIndex;
                    if (i >= 0) {
                        FlatDominatorTree flatDominatorTree = FlatDominatorTree.this;
                        int[] iArr = flatDominatorTree.elements;
                        int i2 = i + 1;
                        this.nextIndex = i2;
                        int i3 = iArr[i];
                        int[] iArr2 = flatDominatorTree.dom;
                        if (i2 >= iArr2.length || iArr2[i2] != this.parent + 2) {
                            this.nextIndex = -1;
                        }
                        return i3;
                    }
                    throw new NoSuchElementException();
                }

                public int findFirstChildIndex(int i) {
                    int iBinarySearch = Arrays.binarySearch(FlatDominatorTree.this.dom, i);
                    while (iBinarySearch > 1 && FlatDominatorTree.this.dom[iBinarySearch - 1] == i) {
                        iBinarySearch--;
                    }
                    return iBinarySearch;
                }

                public SuccessorsEnum(int i) {
                    this.parent = i;
                    this.nextIndex = findFirstChildIndex(i + 2);
                }
            }

            public SuccessorsEnum getSuccessorsEnum(int i) {
                return new SuccessorsEnum(i);
            }

            public int[] getSuccessorsArr(int i) {
                int i2 = i + 2;
                int iBinarySearch = Arrays.binarySearch(this.dom, i2);
                if (iBinarySearch < 0) {
                    return new int[0];
                }
                int i3 = iBinarySearch;
                while (i3 > 1 && this.dom[i3 - 1] == i2) {
                    i3--;
                }
                while (true) {
                    int[] iArr = this.dom;
                    if (iBinarySearch >= iArr.length || iArr[iBinarySearch] != i2) {
                        break;
                    }
                    iBinarySearch++;
                }
                int i4 = iBinarySearch - i3;
                int[] iArr2 = new int[i4];
                System.arraycopy(this.elements, i3, iArr2, 0, i4);
                return iArr2;
            }

            public void sortByTotalSize(int[] iArr) {
                int length = iArr.length;
                long[] jArr = new long[length];
                for (int i = 0; i < length; i++) {
                    jArr[i] = this.ts[iArr[i] + 2];
                }
                if (length > 1) {
                    if (length > 1000000) {
                        ArrayUtils.sortDesc(jArr, iArr);
                    } else {
                        ArrayUtils.sortDesc(jArr, iArr, this.tempLongArray, this.tempIntArray);
                    }
                }
            }

            public void calculateTotalSizesIterative(int i) throws IllegalAccessException, IllegalArgumentException {
                long heapSize;
                IndexWriter.LongIndexCollector longIndexCollector = new IndexWriter.LongIndexCollector(this.dump.getSnapshotInfo().getNumberOfObjects(), IndexWriter.mostSignificantBit(this.dump.getSnapshotInfo().getUsedHeapSize()));
                int i2 = 2048;
                int[] iArr = new int[2048];
                SuccessorsEnum[] successorsEnumArr = new SuccessorsEnum[2048];
                SuccessorsEnum successorsEnum = getSuccessorsEnum(i);
                iArr[0] = i;
                successorsEnumArr[0] = successorsEnum;
                IProgressListener iProgressListenerNextMonitor = Calculator.this.monitor.nextMonitor();
                iProgressListenerNextMonitor.beginTask(Messages.DominatorTree_CalculateRetainedSizes, this.dump.getSnapshotInfo().getNumberOfObjects() / 1000);
                int i3 = 0;
                int i4 = 1;
                do {
                    int i5 = i4 - 1;
                    int i6 = iArr[i5];
                    SuccessorsEnum successorsEnum2 = successorsEnumArr[i5];
                    if (successorsEnum2.hasMoreElements()) {
                        int iNextElement = successorsEnum2.nextElement();
                        SuccessorsEnum successorsEnum3 = getSuccessorsEnum(iNextElement);
                        long[] jArr = this.ts;
                        int i7 = iNextElement + 2;
                        if (iNextElement < 0) {
                            heapSize = 0;
                        } else {
                            heapSize = Calculator.this.snapshot.getHeapSize(iNextElement);
                        }
                        jArr[i7] = heapSize;
                        if (i4 == i2) {
                            int i8 = i2 << 1;
                            int[] iArr2 = new int[i8];
                            System.arraycopy(iArr, 0, iArr2, 0, i2);
                            SuccessorsEnum[] successorsEnumArr2 = new SuccessorsEnum[i8];
                            System.arraycopy(successorsEnumArr, 0, successorsEnumArr2, 0, i2);
                            successorsEnumArr = successorsEnumArr2;
                            i2 = i8;
                            iArr = iArr2;
                        }
                        iArr[i4] = iNextElement;
                        successorsEnumArr[i4] = successorsEnum3;
                        i4++;
                    } else {
                        i4--;
                        if (i4 > 0) {
                            long[] jArr2 = this.ts;
                            int i9 = iArr[i4 - 1] + 2;
                            jArr2[i9] = jArr2[i9] + jArr2[i6 + 2];
                        }
                        if (i6 >= 0) {
                            longIndexCollector.set(i6, this.ts[i6 + 2]);
                            i3++;
                            if (i3 % 1000 == 0) {
                                if (!iProgressListenerNextMonitor.isCanceled()) {
                                    iProgressListenerNextMonitor.worked(1);
                                } else {
                                    throw new IProgressListener.OperationCanceledException();
                                }
                            }
                        }
                    }
                } while (i4 > 0);
                IndexManager indexManager = this.dump.getIndexManager();
                IndexManager.Index index = IndexManager.Index.O2RETAINED;
                indexManager.setReader(index, longIndexCollector.writeTo(index.getFile(this.dump.getSnapshotInfo().getPrefix())));
                iProgressListenerNextMonitor.done();
            }

            public FlatDominatorTree(SnapshotImpl snapshotImpl, int[] iArr, int[] iArr2, int i) throws IllegalAccessException, IllegalArgumentException {
                this.dump = snapshotImpl;
                this.dom = iArr;
                this.elements = iArr2;
                this.ts = new long[iArr.length];
                calculateTotalSizesIterative(i);
            }
        }

        public void compute() throws IllegalAccessException, IllegalArgumentException {
            IProgressListener iProgressListenerNextMonitor = this.monitor.nextMonitor();
            iProgressListenerNextMonitor.beginTask(Messages.DominatorTree_DominatorTreeCalculation, 3);
            this.n = 0;
            dfs(this.r);
            this.snapshot.getIndexManager().outbound().unload();
            IProgressListener iProgressListenerNextMonitor2 = this.monitor.nextMonitor();
            iProgressListenerNextMonitor2.beginTask(Messages.DominatorTree_ComputingDominators, this.n / 1000);
            for (int i = this.n; i >= 2; i--) {
                int i2 = this.vertex[i];
                for (int i3 : getPredecessors(i2)) {
                    int i4 = i3 + 2;
                    if (i4 >= 0) {
                        int iEval = eval(i4);
                        int[] iArr = this.semi;
                        int i5 = iArr[iEval];
                        if (i5 < iArr[i2]) {
                            iArr[i2] = i5;
                        }
                    }
                }
                int[] iArr2 = this.bucket;
                int[] iArr3 = this.vertex;
                int[] iArr4 = this.semi;
                iArr2[i2] = iArr2[iArr3[iArr4[i2]]];
                iArr2[iArr3[iArr4[i2]]] = i2;
                link(this.parent[i2], i2);
                int i6 = this.bucket[this.parent[i2]];
                while (i6 != -1) {
                    int iEval2 = eval(i6);
                    int[] iArr5 = this.semi;
                    if (iArr5[iEval2] < iArr5[i6]) {
                        this.dom[i6] = iEval2;
                    } else {
                        this.dom[i6] = this.parent[i2];
                    }
                    i6 = this.bucket[i6];
                }
                this.bucket[this.parent[i2]] = -1;
                if (i % 1000 == 0) {
                    if (!iProgressListenerNextMonitor2.isCanceled()) {
                        iProgressListenerNextMonitor2.worked(1);
                    } else {
                        throw new IProgressListener.OperationCanceledException();
                    }
                }
            }
            for (int i7 = 2; i7 <= this.n; i7++) {
                int[] iArr6 = this.vertex;
                int i8 = iArr6[i7];
                int[] iArr7 = this.dom;
                int i9 = iArr7[i8];
                if (i9 != iArr6[this.semi[i8]]) {
                    iArr7[i8] = iArr7[i9];
                }
            }
            this.dom[this.r] = 0;
            iProgressListenerNextMonitor2.done();
            this.bucket = null;
            this.semi = null;
            this.label = null;
            this.vertex = null;
            this.anchestor = null;
            this.parent = null;
            this.snapshot.getIndexManager().inbound().unload();
            if (!iProgressListenerNextMonitor.isCanceled()) {
                IndexManager indexManager = this.snapshot.getIndexManager();
                IndexManager.Index index = IndexManager.Index.DOMINATOR;
                indexManager.setReader(index, new IndexWriter.IntIndexStreamer().writeTo(index.getFile(this.snapshot.getSnapshotInfo().getPrefix()), new IteratorInt() { // from class: org.eclipse.mat.parser.internal.DominatorTree.Calculator.1
                    public int nextIndex = 2;

                    @Override // org.eclipse.mat.collect.IteratorInt
                    public boolean hasNext() {
                        if (this.nextIndex < Calculator.this.dom.length) {
                            return true;
                        }
                        return false;
                    }

                    @Override // org.eclipse.mat.collect.IteratorInt
                    public int next() {
                        int[] iArr8 = Calculator.this.dom;
                        int i10 = this.nextIndex;
                        this.nextIndex = i10 + 1;
                        return iArr8[i10];
                    }
                }));
                int numberOfObjects = this.snapshot.getSnapshotInfo().getNumberOfObjects() + 2;
                int[] iArr8 = new int[numberOfObjects];
                for (int i10 = 0; i10 < numberOfObjects; i10++) {
                    iArr8[i10] = i10 - 2;
                }
                iArr8[0] = -2;
                iArr8[1] = ROOT_VALUE;
                iProgressListenerNextMonitor.worked(1);
                int[] iArr9 = this.dom;
                ArrayUtils.sort(iArr9, iArr8, 2, iArr9.length - 2);
                iProgressListenerNextMonitor.worked(1);
                FlatDominatorTree flatDominatorTree = new FlatDominatorTree(this.snapshot, this.dom, iArr8, ROOT_VALUE);
                if (!iProgressListenerNextMonitor.isCanceled()) {
                    writeIndexFiles(flatDominatorTree);
                    iProgressListenerNextMonitor.done();
                    return;
                }
                throw new IProgressListener.OperationCanceledException();
            }
            throw new IProgressListener.OperationCanceledException();
        }

        private int eval(int i) {
            if (this.anchestor[i] == 0) {
                return i;
            }
            compress(i);
            return this.label[i];
        }

        private int[] getPredecessors(int i) {
            int i2 = i - 2;
            if (this.gcRootsSet.get(i2)) {
                return ROOT_VALUE_ARR;
            }
            return this.inboundIndex.get(i2);
        }

        private void compress(int i) {
            IntStack intStack = new IntStack();
            while (true) {
                int[] iArr = this.anchestor;
                if (iArr[iArr[i]] == 0) {
                    break;
                }
                intStack.push(i);
                i = this.anchestor[i];
            }
            while (intStack.size() > 0) {
                int iPop = intStack.pop();
                int[] iArr2 = this.semi;
                int[] iArr3 = this.label;
                int[] iArr4 = this.anchestor;
                int i2 = iArr3[iArr4[iPop]];
                if (iArr2[i2] < iArr2[iArr3[iPop]]) {
                    iArr3[iPop] = i2;
                }
                iArr4[iPop] = iArr4[iArr4[iPop]];
            }
        }

        private void writeIndexFiles(FlatDominatorTree flatDominatorTree) throws IllegalAccessException, IllegalArgumentException {
            IndexWriter.IntArray1NWriter intArray1NWriter = new IndexWriter.IntArray1NWriter(this.dom.length - 1, IndexManager.Index.DOMINATED.getFile(this.snapshot.getSnapshotInfo().getPrefix()));
            int numberOfObjects = this.snapshot.getSnapshotInfo().getNumberOfObjects();
            IProgressListener iProgressListenerNextMonitor = this.monitor.nextMonitor();
            iProgressListenerNextMonitor.beginTask(Messages.DominatorTree_CreateDominatorsIndexFile, numberOfObjects / 1000);
            int i = -1;
            while (i < numberOfObjects) {
                int[] successorsArr = flatDominatorTree.getSuccessorsArr(i);
                flatDominatorTree.sortByTotalSize(successorsArr);
                int i2 = i + 1;
                intArray1NWriter.log(i2, successorsArr);
                if (i % 1000 == 0) {
                    if (!iProgressListenerNextMonitor.isCanceled()) {
                        iProgressListenerNextMonitor.worked(1);
                    } else {
                        throw new IProgressListener.OperationCanceledException();
                    }
                }
                i = i2;
            }
            this.snapshot.getIndexManager().setReader(IndexManager.Index.DOMINATED, intArray1NWriter.flush());
            iProgressListenerNextMonitor.done();
        }

        private void dfs(int i) {
            IProgressListener iProgressListenerNextMonitor = this.monitor.nextMonitor();
            iProgressListenerNextMonitor.beginTask(Messages.DominatorTree_DepthFirstSearch, this.snapshot.getSnapshotInfo().getNumberOfObjects() >> 16);
            int i2 = 2048;
            int[] iArr = new int[2048];
            int[] iArr2 = new int[2048];
            Object[] objArr = new Object[2048];
            int[] iArr3 = this.gcRootsArray;
            iArr[0] = i;
            objArr[0] = iArr3;
            iArr2[0] = 0;
            int i3 = 1;
            while (true) {
                int i4 = i3 - 1;
                int i5 = iArr[i4];
                int[] iArr4 = (int[]) objArr[i4];
                int i6 = iArr2[i4];
                int[] iArr5 = this.semi;
                if (iArr5[i5] == 0) {
                    int i7 = this.n + 1;
                    this.n = i7;
                    iArr5[i5] = i7;
                    this.vertex[i7] = i5;
                    this.label[i5] = i5;
                    this.anchestor[i5] = 0;
                }
                if (i6 < iArr4.length) {
                    int i8 = iArr4[i6] + 2;
                    iArr2[i4] = i6 + 1;
                    if (iArr5[i8] == 0) {
                        this.parent[i8] = i5;
                        int[] iArr6 = this.outboundIndex.get(i8 - 2);
                        if (i3 == i2) {
                            int i9 = i2 << 1;
                            int[] iArr7 = new int[i9];
                            System.arraycopy(iArr, 0, iArr7, 0, i2);
                            int[] iArr8 = new int[i9];
                            System.arraycopy(iArr2, 0, iArr8, 0, i2);
                            Object[] objArr2 = new Object[i9];
                            System.arraycopy(objArr, 0, objArr2, 0, i2);
                            objArr = objArr2;
                            i2 = i9;
                            iArr2 = iArr8;
                            iArr = iArr7;
                        }
                        iArr[i3] = i8;
                        objArr[i3] = iArr6;
                        iArr2[i3] = 0;
                        i3++;
                        if ((this.n & 65535) == 0) {
                            if (!iProgressListenerNextMonitor.isCanceled()) {
                                iProgressListenerNextMonitor.worked(1);
                            } else {
                                throw new IProgressListener.OperationCanceledException();
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    i3--;
                }
                if (i3 <= 0) {
                    iProgressListenerNextMonitor.done();
                    return;
                }
            }
        }

        private void link(int i, int i2) {
            this.anchestor[i2] = i;
        }

        public Calculator(SnapshotImpl snapshotImpl, IProgressListener iProgressListener) throws SnapshotException {
            this.snapshot = snapshotImpl;
            this.inboundIndex = snapshotImpl.getIndexManager().inbound();
            this.outboundIndex = snapshotImpl.getIndexManager().outbound();
            this.monitor = new SimpleMonitor(Messages.DominatorTree_CalculatingDominatorTree, iProgressListener, new int[]{300, 300, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT});
            this.gcRootsArray = snapshotImpl.getGCRoots();
            this.gcRootsSet = new BitField(snapshotImpl.getSnapshotInfo().getNumberOfObjects());
            for (int i : this.gcRootsArray) {
                this.gcRootsSet.set(i);
            }
            IndexManager indexManager = this.snapshot.getIndexManager();
            try {
                indexManager.a2size().unload();
                indexManager.o2address().unload();
                indexManager.o2class().unload();
                int numberOfObjects = snapshotImpl.getSnapshotInfo().getNumberOfObjects() + 1;
                this.n = numberOfObjects;
                this.r = 1;
                this.dom = new int[numberOfObjects + 1];
                this.parent = new int[numberOfObjects + 1];
                this.anchestor = new int[numberOfObjects + 1];
                this.vertex = new int[numberOfObjects + 1];
                this.label = new int[numberOfObjects + 1];
                this.semi = new int[numberOfObjects + 1];
                int[] iArr = new int[numberOfObjects + 1];
                this.bucket = iArr;
                Arrays.fill(iArr, -1);
            } catch (IOException e) {
                throw new SnapshotException(e);
            }
        }
    }

    public static void calculate(SnapshotImpl snapshotImpl, IProgressListener iProgressListener) {
        new Calculator(snapshotImpl, iProgressListener).compute();
    }
}
