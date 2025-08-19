package org.eclipse.mat.parser.internal.snapshot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.eclipse.mat.collect.ArrayInt;
import org.eclipse.mat.collect.BitField;
import org.eclipse.mat.collect.QueueInt;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.internal.Messages;
import org.eclipse.mat.parser.internal.SnapshotImpl;
import org.eclipse.mat.snapshot.IMultiplePathsFromGCRootsComputer;
import org.eclipse.mat.snapshot.MultiplePathsFromGCRootsClassRecord;
import org.eclipse.mat.snapshot.MultiplePathsFromGCRootsRecord;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.snapshot.model.NamedReference;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class MultiplePathsFromGCRootsComputerImpl implements IMultiplePathsFromGCRootsComputer {
    public BitField excludeInstances;
    public Map<IClass, Set<String>> excludeMap;
    public int[] objectIds;
    public IIndexReader.IOne2ManyIndex outboundIndex;
    public Object[] paths;
    public boolean pathsCalculated;
    public SnapshotImpl snapshot;

    private void initExcludeInstances() {
        this.excludeInstances = new BitField(this.snapshot.getIndexManager().o2address().size());
        Iterator<IClass> it = this.excludeMap.keySet().iterator();
        while (it.hasNext()) {
            for (int i : it.next().getObjectIds()) {
                this.excludeInstances.set(i);
            }
        }
    }

    @Override // org.eclipse.mat.snapshot.IMultiplePathsFromGCRootsComputer
    public Object[] getAllPaths(IProgressListener iProgressListener) {
        if (!this.pathsCalculated) {
            computePaths(iProgressListener);
        }
        return this.paths;
    }

    private void computePaths(IProgressListener iProgressListener) {
        ArrayList arrayList = new ArrayList();
        int[] iArrBfs = bfs(iProgressListener);
        int i = 0;
        while (true) {
            int[] iArr = this.objectIds;
            if (i < iArr.length) {
                int[] pathFromBFS = getPathFromBFS(iArr[i], iArrBfs);
                if (pathFromBFS != null) {
                    arrayList.add(pathFromBFS);
                }
                i++;
            } else {
                this.pathsCalculated = true;
                this.paths = arrayList.toArray();
                return;
            }
        }
    }

    @Override // org.eclipse.mat.snapshot.IMultiplePathsFromGCRootsComputer
    public MultiplePathsFromGCRootsRecord[] getPathsByGCRoot(IProgressListener iProgressListener) {
        if (!this.pathsCalculated) {
            computePaths(iProgressListener);
        }
        MultiplePathsFromGCRootsRecord multiplePathsFromGCRootsRecord = new MultiplePathsFromGCRootsRecord(-1, -1, this.snapshot);
        int i = 0;
        while (true) {
            Object[] objArr = this.paths;
            if (i < objArr.length) {
                multiplePathsFromGCRootsRecord.addPath((int[]) objArr[i]);
                i++;
            } else {
                return multiplePathsFromGCRootsRecord.nextLevel();
            }
        }
    }

    private int[] bfs(IProgressListener iProgressListener) {
        boolean z;
        int numberOfObjects = this.snapshot.getSnapshotInfo().getNumberOfObjects();
        if (this.excludeMap != null) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr = new int[numberOfObjects];
        Arrays.fill(iArr, -2);
        boolean[] zArr = new boolean[numberOfObjects];
        int i = 0;
        for (int i2 : this.objectIds) {
            if (!zArr[i2]) {
                i++;
            }
            zArr[i2] = true;
        }
        QueueInt queueInt = new QueueInt(numberOfObjects / 8);
        for (int i3 : this.snapshot.getGCRoots()) {
            queueInt.put(i3);
            iArr[i3] = -1;
        }
        int iMax = Math.max(10, numberOfObjects / 100);
        iProgressListener.beginTask(Messages.MultiplePathsFromGCRootsComputerImpl_FindingPaths, 100);
        int i4 = 0;
        while (queueInt.size() > 0 && i > 0) {
            int i5 = queueInt.get();
            if (zArr[i5]) {
                i--;
            }
            for (int i6 : this.outboundIndex.get(i5)) {
                if (iArr[i6] == -2 && (!z || !refersOnlyThroughExcluded(i5, i6))) {
                    iArr[i6] = i5;
                    queueInt.put(i6);
                }
            }
            i4++;
            if (i4 % iMax == 0) {
                if (!iProgressListener.isCanceled()) {
                    iProgressListener.worked(1);
                } else {
                    throw new IProgressListener.OperationCanceledException();
                }
            }
        }
        iProgressListener.done();
        return iArr;
    }

    private int[] getPathFromBFS(int i, int[] iArr) {
        if (iArr[i] == -2) {
            return null;
        }
        ArrayInt arrayInt = new ArrayInt();
        while (i != -1) {
            arrayInt.add(i);
            i = iArr[i];
        }
        return arrayInt.toArray();
    }

    public MultiplePathsFromGCRootsClassRecord[] getPathsGroupedByClass(boolean z, IProgressListener iProgressListener) {
        if (!this.pathsCalculated) {
            computePaths(iProgressListener);
        }
        MultiplePathsFromGCRootsClassRecord multiplePathsFromGCRootsClassRecord = new MultiplePathsFromGCRootsClassRecord(null, -1, z, this.snapshot);
        int i = 0;
        while (true) {
            Object[] objArr = this.paths;
            if (i < objArr.length) {
                multiplePathsFromGCRootsClassRecord.addPath((int[]) objArr[i]);
                i++;
            } else {
                return multiplePathsFromGCRootsClassRecord.nextLevel();
            }
        }
    }

    private boolean refersOnlyThroughExcluded(int i, int i2) {
        if (!this.excludeInstances.get(i)) {
            return false;
        }
        IObject object = this.snapshot.getObject(i);
        Set<String> set = this.excludeMap.get(object.getClazz());
        if (set == null) {
            return true;
        }
        long jMapIdToAddress = this.snapshot.mapIdToAddress(i2);
        for (NamedReference namedReference : object.getOutboundReferences()) {
            if (jMapIdToAddress == namedReference.getObjectAddress() && !set.contains(namedReference.getName())) {
                return false;
            }
        }
        return true;
    }

    public MultiplePathsFromGCRootsComputerImpl(int[] iArr, Map<IClass, Set<String>> map, SnapshotImpl snapshotImpl) {
        this.snapshot = snapshotImpl;
        this.objectIds = iArr;
        this.excludeMap = map;
        this.outboundIndex = snapshotImpl.getIndexManager().outbound;
        if (map != null) {
            initExcludeInstances();
        }
    }
}
