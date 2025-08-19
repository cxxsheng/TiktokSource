package org.eclipse.mat.snapshot;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.eclipse.mat.collect.HashMapIntObject;
import org.eclipse.mat.collect.SetInt;
import org.eclipse.mat.snapshot.model.IClass;

/* loaded from: classes49.dex */
public class MultiplePathsFromGCRootsClassRecord {
    public IClass clazz;
    public SetInt distinctObjects;
    public boolean fromRoots;
    public int level;
    public List<int[]> paths = new ArrayList();
    public long referencedSize = -1;
    public ISnapshot snapshot;

    public IClass getClazz() {
        return this.clazz;
    }

    public int getLevel() {
        return this.level;
    }

    public List<int[]> getPaths() {
        return this.paths;
    }

    public boolean isFromRoots() {
        return this.fromRoots;
    }

    public static Comparator<MultiplePathsFromGCRootsClassRecord> getComparatorByNumberOfReferencedObjects() {
        return new Comparator<MultiplePathsFromGCRootsClassRecord>() { // from class: org.eclipse.mat.snapshot.MultiplePathsFromGCRootsClassRecord.1
            @Override // java.util.Comparator
            public int compare(MultiplePathsFromGCRootsClassRecord multiplePathsFromGCRootsClassRecord, MultiplePathsFromGCRootsClassRecord multiplePathsFromGCRootsClassRecord2) {
                if (multiplePathsFromGCRootsClassRecord.paths.size() < multiplePathsFromGCRootsClassRecord2.paths.size()) {
                    return 1;
                }
                if (multiplePathsFromGCRootsClassRecord.paths.size() > multiplePathsFromGCRootsClassRecord2.paths.size()) {
                    return -1;
                }
                return 0;
            }
        };
    }

    public static Comparator<MultiplePathsFromGCRootsClassRecord> getComparatorByReferencedHeapSize() {
        return new Comparator<MultiplePathsFromGCRootsClassRecord>() { // from class: org.eclipse.mat.snapshot.MultiplePathsFromGCRootsClassRecord.2
            @Override // java.util.Comparator
            public int compare(MultiplePathsFromGCRootsClassRecord multiplePathsFromGCRootsClassRecord, MultiplePathsFromGCRootsClassRecord multiplePathsFromGCRootsClassRecord2) {
                if (multiplePathsFromGCRootsClassRecord.getReferencedHeapSize() < multiplePathsFromGCRootsClassRecord2.getReferencedHeapSize()) {
                    return 1;
                }
                if (multiplePathsFromGCRootsClassRecord.getReferencedHeapSize() <= multiplePathsFromGCRootsClassRecord2.getReferencedHeapSize()) {
                    return 0;
                }
                return -1;
            }
        };
    }

    public int getCount() {
        return this.paths.size();
    }

    public long getReferencedHeapSize() {
        if (this.referencedSize == -1) {
            this.referencedSize = this.snapshot.getHeapSize(getReferencedObjects());
        }
        return this.referencedSize;
    }

    public int getDistinctCount() {
        if (this.distinctObjects == null) {
            this.distinctObjects = new SetInt();
            for (int[] iArr : this.paths) {
                this.distinctObjects.add(iArr[this.fromRoots ? (iArr.length - this.level) - 1 : this.level]);
            }
        }
        return this.distinctObjects.size();
    }

    public int[] getReferencedObjects() {
        int[] iArr = new int[this.paths.size()];
        Iterator<int[]> it = this.paths.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next()[0];
            i++;
        }
        return iArr;
    }

    public MultiplePathsFromGCRootsClassRecord[] nextLevel() {
        int length;
        int i = this.level + 1;
        if (i < 0) {
            return null;
        }
        HashMapIntObject hashMapIntObject = new HashMapIntObject();
        for (int[] iArr : this.paths) {
            if (iArr != null) {
                if (this.fromRoots) {
                    length = (iArr.length - i) - 1;
                    if (length >= 0) {
                    }
                } else {
                    length = i;
                }
                if (length < iArr.length) {
                    IClass classOf = this.snapshot.getClassOf(iArr[length]);
                    MultiplePathsFromGCRootsClassRecord multiplePathsFromGCRootsClassRecord = (MultiplePathsFromGCRootsClassRecord) hashMapIntObject.get(classOf.getObjectId());
                    if (multiplePathsFromGCRootsClassRecord == null) {
                        multiplePathsFromGCRootsClassRecord = new MultiplePathsFromGCRootsClassRecord(classOf, i, this.fromRoots, this.snapshot);
                        hashMapIntObject.put(classOf.getObjectId(), multiplePathsFromGCRootsClassRecord);
                    }
                    multiplePathsFromGCRootsClassRecord.addPath(iArr);
                }
            }
        }
        return (MultiplePathsFromGCRootsClassRecord[]) hashMapIntObject.getAllValues(new MultiplePathsFromGCRootsClassRecord[0]);
    }

    public void addPath(int[] iArr) {
        this.paths.add(iArr);
    }

    public MultiplePathsFromGCRootsClassRecord(IClass iClass, int i, boolean z, ISnapshot iSnapshot) {
        this.clazz = iClass;
        this.level = i;
        this.fromRoots = z;
        this.snapshot = iSnapshot;
    }
}
