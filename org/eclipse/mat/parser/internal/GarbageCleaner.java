package org.eclipse.mat.parser.internal;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.eclipse.mat.collect.BitField;
import org.eclipse.mat.collect.HashMapIntObject;
import org.eclipse.mat.collect.IteratorInt;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.index.IndexManager;
import org.eclipse.mat.parser.index.IndexWriter;
import org.eclipse.mat.parser.internal.snapshot.ObjectMarker;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.parser.model.XGCRootInfo;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.MessageUtil;
import org.eclipse.mat.util.SilentProgressListener;

/* loaded from: classes49.dex */
public class GarbageCleaner {

    public static abstract class NewObjectIntIterator extends NewObjectIterator implements IteratorInt {
        public abstract int doGetNextInt(int i);

        public NewObjectIntIterator() {
        }

        @Override // org.eclipse.mat.collect.IteratorInt
        public int next() {
            int iDoGetNextInt = doGetNextInt(this.nextIndex);
            findNext();
            return iDoGetNextInt;
        }
    }

    public static abstract class NewObjectIterator {
        public int nextIndex = -1;
        public int[] $map = getMap();

        public abstract int[] getMap();

        public NewObjectIterator() {
            findNext();
        }

        public boolean hasNext() {
            if (this.nextIndex < this.$map.length) {
                return true;
            }
            return false;
        }

        public void findNext() {
            this.nextIndex++;
            while (true) {
                int i = this.nextIndex;
                int[] iArr = this.$map;
                if (i < iArr.length && iArr[i] < 0) {
                    this.nextIndex = i + 1;
                } else {
                    return;
                }
            }
        }
    }

    public static class KeyWriterImpl implements IndexWriter.KeyWriter {
        public HashMapIntObject<ClassImpl> classesByNewId;

        public KeyWriterImpl(HashMapIntObject<ClassImpl> hashMapIntObject) {
            this.classesByNewId = hashMapIntObject;
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.KeyWriter
        public void storeKey(int i, Serializable serializable) {
            this.classesByNewId.get(i).setCacheEntry(serializable);
        }
    }

    public static HashMapIntObject<XGCRootInfo[]> fix(HashMapIntObject<List<XGCRootInfo>> hashMapIntObject, int[] iArr) {
        HashMapIntObject<XGCRootInfo[]> hashMapIntObject2 = new HashMapIntObject<>(hashMapIntObject.size());
        Iterator<List<XGCRootInfo>> itValues = hashMapIntObject.values();
        while (itValues.hasNext()) {
            List<XGCRootInfo> next = itValues.next();
            int size = next.size();
            XGCRootInfo[] xGCRootInfoArr = new XGCRootInfo[size];
            for (int i = 0; i < size; i++) {
                XGCRootInfo xGCRootInfo = next.get(i);
                xGCRootInfoArr[i] = xGCRootInfo;
                xGCRootInfo.setObjectId(iArr[xGCRootInfo.getObjectId()]);
                if (xGCRootInfoArr[i].getContextAddress() != 0) {
                    XGCRootInfo xGCRootInfo2 = xGCRootInfoArr[i];
                    xGCRootInfo2.setContextId(iArr[xGCRootInfo2.getContextId()]);
                }
            }
            hashMapIntObject2.put(xGCRootInfoArr[0].getObjectId(), xGCRootInfoArr);
        }
        return hashMapIntObject2;
    }

    public static int[] clean(final PreliminaryIndexImpl preliminaryIndexImpl, SnapshotImplBuilder snapshotImplBuilder, Map<String, String> map, IProgressListener iProgressListener) throws IOException {
        int iMarkSingleThreaded;
        boolean z;
        IndexManager indexManager = new IndexManager();
        try {
            iProgressListener.beginTask(Messages.GarbageCleaner_RemovingUnreachableObjects, 11);
            iProgressListener.subTask(Messages.GarbageCleaner_SearchingForUnreachableObjects);
            int size = preliminaryIndexImpl.identifiers.size();
            boolean[] zArr = new boolean[size];
            int[] allKeys = preliminaryIndexImpl.gcRoots.getAllKeys();
            IIndexReader.IOne2LongIndex iOne2LongIndex = preliminaryIndexImpl.identifiers;
            IIndexReader.IOne2ManyIndex iOne2ManyIndex = preliminaryIndexImpl.outbound;
            IIndexReader.IOne2OneIndex iOne2OneIndex = preliminaryIndexImpl.object2classId;
            HashMapIntObject<ClassImpl> hashMapIntObject = preliminaryIndexImpl.classesById;
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            ObjectMarker objectMarker = new ObjectMarker(allKeys, zArr, iOne2ManyIndex, new SilentProgressListener(iProgressListener));
            if (iAvailableProcessors > 1) {
                try {
                    objectMarker.markMultiThreaded(iAvailableProcessors);
                    iMarkSingleThreaded = 0;
                    for (int i = 0; i < size; i++) {
                        if (zArr[i]) {
                            iMarkSingleThreaded++;
                        }
                    }
                } catch (InterruptedException e) {
                    IOException iOException = new IOException(e.getMessage());
                    iOException.initCause(e);
                    throw iOException;
                }
            } else {
                try {
                    iMarkSingleThreaded = objectMarker.markSingleThreaded();
                } catch (IProgressListener.OperationCanceledException unused) {
                    preliminaryIndexImpl.delete();
                    if (iProgressListener.isCanceled()) {
                        indexManager.delete();
                        return null;
                    }
                    return null;
                }
            }
            if (iMarkSingleThreaded < size) {
                Serializable property = preliminaryIndexImpl.getSnapshotInfo().getProperty("keep_unreachable_objects");
                if (property instanceof Integer) {
                    markUnreachbleAsGCRoots(preliminaryIndexImpl, zArr, iMarkSingleThreaded, ((Integer) property).intValue(), iProgressListener);
                    iMarkSingleThreaded = size;
                }
            }
            if (!iProgressListener.isCanceled()) {
                iProgressListener.worked(1);
                iProgressListener.subTask(Messages.GarbageCleaner_ReIndexingObjects);
                final int[] iArr = new int[size];
                long[] jArr = new long[iMarkSingleThreaded];
                ArrayList arrayList = new ArrayList();
                IIndexReader.IOne2OneIndex iOne2OneIndex2 = preliminaryIndexImpl.array2size;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    if (zArr[i3]) {
                        iArr[i3] = i2;
                        int i4 = i2 + 1;
                        jArr[i2] = iOne2LongIndex.get(i3);
                        i2 = i4;
                    } else {
                        iArr[i3] = -1;
                        ClassImpl classImpl = hashMapIntObject.get(iOne2OneIndex.get(i3));
                        int i5 = iOne2OneIndex2.get(i3);
                        if (i5 > 0) {
                            classImpl.removeInstance(i5);
                        } else {
                            ClassImpl classImpl2 = hashMapIntObject.get(i3);
                            if (classImpl2 == null) {
                                classImpl.removeInstance(classImpl.getHeapSizePerInstance());
                            } else {
                                classImpl.removeInstance(classImpl2.getUsedHeapSize());
                                arrayList.add(classImpl2);
                            }
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ClassImpl classImpl3 = (ClassImpl) it.next();
                    hashMapIntObject.remove(classImpl3.getObjectId());
                    ClassImpl classImpl4 = hashMapIntObject.get(classImpl3.getSuperClassId());
                    if (classImpl4 != null) {
                        classImpl4.removeSubClass(classImpl3);
                    }
                }
                iOne2LongIndex.close();
                iOne2LongIndex.delete();
                if (!iProgressListener.isCanceled()) {
                    iProgressListener.worked(1);
                    iProgressListener.subTask(Messages.GarbageCleaner_ReIndexingClasses);
                    HashMapIntObject<ClassImpl> hashMapIntObject2 = new HashMapIntObject<>(hashMapIntObject.size());
                    Iterator<ClassImpl> itValues = hashMapIntObject.values();
                    while (itValues.hasNext()) {
                        ClassImpl next = itValues.next();
                        int i6 = iArr[next.getObjectId()];
                        next.setObjectId(i6);
                        if (next.getSuperClassId() >= 0) {
                            next.setSuperClassIndex(iArr[next.getSuperClassId()]);
                        }
                        next.setClassLoaderIndex(iArr[next.getClassLoaderId()]);
                        hashMapIntObject2.put(i6, next);
                    }
                    preliminaryIndexImpl.getSnapshotInfo().setNumberOfClasses(hashMapIntObject2.size());
                    if (!iProgressListener.isCanceled()) {
                        iProgressListener.worked(1);
                        IndexManager.Index index = IndexManager.Index.IDENTIFIER;
                        File file = index.getFile(preliminaryIndexImpl.snapshotInfo.getPrefix());
                        iProgressListener.subTask(MessageUtil.format(Messages.GarbageCleaner_Writing, file.getAbsolutePath()));
                        indexManager.setReader(index, new IndexWriter.LongIndexStreamer().writeTo(file, jArr));
                        if (!iProgressListener.isCanceled()) {
                            iProgressListener.worked(1);
                            IndexManager.Index index2 = IndexManager.Index.O2CLASS;
                            File file2 = index2.getFile(preliminaryIndexImpl.snapshotInfo.getPrefix());
                            iProgressListener.subTask(MessageUtil.format(Messages.GarbageCleaner_Writing, file2.getAbsolutePath()));
                            indexManager.setReader(index2, new IndexWriter.IntIndexStreamer().writeTo(file2, new NewObjectIntIterator() { // from class: org.eclipse.mat.parser.internal.GarbageCleaner.1
                                @Override // org.eclipse.mat.parser.internal.GarbageCleaner.NewObjectIterator
                                public int[] getMap() {
                                    return iArr;
                                }

                                @Override // org.eclipse.mat.parser.internal.GarbageCleaner.NewObjectIntIterator
                                public int doGetNextInt(int i7) {
                                    return iArr[preliminaryIndexImpl.object2classId.get(this.nextIndex)];
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super();
                                }
                            }));
                            iOne2OneIndex.close();
                            iOne2OneIndex.delete();
                            if (!iProgressListener.isCanceled()) {
                                iProgressListener.worked(1);
                                IndexManager.Index index3 = IndexManager.Index.A2SIZE;
                                File file3 = index3.getFile(preliminaryIndexImpl.snapshotInfo.getPrefix());
                                iProgressListener.subTask(MessageUtil.format(Messages.GarbageCleaner_Writing, file3.getAbsolutePath()));
                                BitField bitField = new BitField(iMarkSingleThreaded);
                                indexManager.setReader(index3, new IndexWriter.IntIndexStreamer().writeTo(file3, new NewObjectIntIterator(bitField, iArr) { // from class: org.eclipse.mat.parser.internal.GarbageCleaner.2
                                    public IIndexReader.IOne2OneIndex a2size;
                                    public int newIndex;
                                    public final /* synthetic */ BitField val$arrayObjects;
                                    public final /* synthetic */ int[] val$map;

                                    @Override // org.eclipse.mat.parser.internal.GarbageCleaner.NewObjectIterator
                                    public int[] getMap() {
                                        return this.val$map;
                                    }

                                    @Override // org.eclipse.mat.parser.internal.GarbageCleaner.NewObjectIntIterator
                                    public int doGetNextInt(int i7) {
                                        int i8 = this.a2size.get(this.nextIndex);
                                        if (i8 > 0) {
                                            this.val$arrayObjects.set(this.newIndex);
                                        }
                                        this.newIndex++;
                                        return i8;
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super();
                                        this.val$arrayObjects = bitField;
                                        this.val$map = iArr;
                                        this.a2size = this.val$preA2size;
                                    }
                                }));
                                iOne2OneIndex2.close();
                                iOne2OneIndex2.delete();
                                if (!iProgressListener.isCanceled()) {
                                    iProgressListener.worked(1);
                                    iProgressListener.subTask(Messages.GarbageCleaner_ReIndexingOutboundIndex);
                                    IndexWriter.IntArray1NSortedWriter intArray1NSortedWriter = new IndexWriter.IntArray1NSortedWriter(iMarkSingleThreaded, IndexManager.Index.OUTBOUND.getFile(preliminaryIndexImpl.snapshotInfo.getPrefix()));
                                    IndexWriter.InboundWriter inboundWriter = new IndexWriter.InboundWriter(iMarkSingleThreaded, IndexManager.Index.INBOUND.getFile(preliminaryIndexImpl.snapshotInfo.getPrefix()));
                                    for (int i7 = 0; i7 < size; i7++) {
                                        int i8 = iArr[i7];
                                        if (i8 >= 0) {
                                            int[] iArr2 = iOne2ManyIndex.get(i7);
                                            int[] iArr3 = new int[iArr2.length];
                                            for (int i9 = 0; i9 < iArr2.length; i9++) {
                                                int i10 = iArr[iArr2[i9]];
                                                iArr3[i9] = i10;
                                                if (i9 == 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                inboundWriter.log(i10, i8, z);
                                            }
                                            intArray1NSortedWriter.log(i8, iArr3);
                                        }
                                    }
                                    iOne2ManyIndex.close();
                                    iOne2ManyIndex.delete();
                                    if (!iProgressListener.isCanceled()) {
                                        iProgressListener.worked(1);
                                        iProgressListener.subTask(MessageUtil.format(Messages.GarbageCleaner_Writing, inboundWriter.getIndexFile().getAbsolutePath()));
                                        indexManager.setReader(IndexManager.Index.INBOUND, inboundWriter.flush(iProgressListener, new KeyWriterImpl(hashMapIntObject2)));
                                        if (!iProgressListener.isCanceled()) {
                                            iProgressListener.worked(1);
                                            iProgressListener.subTask(MessageUtil.format(Messages.GarbageCleaner_Writing, intArray1NSortedWriter.getIndexFile().getAbsolutePath()));
                                            indexManager.setReader(IndexManager.Index.OUTBOUND, intArray1NSortedWriter.flush());
                                            if (!iProgressListener.isCanceled()) {
                                                iProgressListener.worked(1);
                                                HashMapIntObject<XGCRootInfo[]> hashMapIntObjectFix = fix(preliminaryIndexImpl.gcRoots, iArr);
                                                preliminaryIndexImpl.getSnapshotInfo().setNumberOfGCRoots(hashMapIntObjectFix.size());
                                                HashMapIntObject<HashMapIntObject<XGCRootInfo[]>> hashMapIntObject3 = new HashMapIntObject<>();
                                                IteratorInt iteratorIntKeys = preliminaryIndexImpl.thread2objects2roots.keys();
                                                while (iteratorIntKeys.hasNext()) {
                                                    int next2 = iteratorIntKeys.next();
                                                    int i11 = iArr[next2];
                                                    if (i11 >= 0) {
                                                        hashMapIntObject3.put(i11, fix(preliminaryIndexImpl.thread2objects2roots.get(next2), iArr));
                                                    }
                                                }
                                                snapshotImplBuilder.setIndexManager(indexManager);
                                                snapshotImplBuilder.setClassCache(hashMapIntObject2);
                                                snapshotImplBuilder.setArrayObjects(bitField);
                                                snapshotImplBuilder.setRoots(hashMapIntObjectFix);
                                                snapshotImplBuilder.setRootsPerThread(hashMapIntObject3);
                                                return iArr;
                                            }
                                            throw new IProgressListener.OperationCanceledException();
                                        }
                                        intArray1NSortedWriter.cancel();
                                        throw new IProgressListener.OperationCanceledException();
                                    }
                                    inboundWriter.cancel();
                                    intArray1NSortedWriter.cancel();
                                    throw new IProgressListener.OperationCanceledException();
                                }
                                throw new IProgressListener.OperationCanceledException();
                            }
                            throw new IProgressListener.OperationCanceledException();
                        }
                        throw new IProgressListener.OperationCanceledException();
                    }
                    throw new IProgressListener.OperationCanceledException();
                }
                throw new IProgressListener.OperationCanceledException();
            }
            throw new IProgressListener.OperationCanceledException();
        } finally {
            preliminaryIndexImpl.delete();
            if (iProgressListener.isCanceled()) {
                indexManager.delete();
            }
        }
    }

    public static void markUnreachbleAsGCRoots(PreliminaryIndexImpl preliminaryIndexImpl, boolean[] zArr, int i, int i2, IProgressListener iProgressListener) {
        int iMarkSingleThreaded = i;
        int length = zArr.length;
        IIndexReader.IOne2LongIndex iOne2LongIndex = preliminaryIndexImpl.identifiers;
        IIndexReader.IOne2ManyIndex iOne2ManyIndex = preliminaryIndexImpl.outbound;
        int[] iArr = new int[1];
        ObjectMarker objectMarker = new ObjectMarker(iArr, zArr, iOne2ManyIndex, new SilentProgressListener(iProgressListener));
        boolean[] zArr2 = new boolean[length];
        for (int i3 = 0; i3 < length; i3++) {
            if (!zArr[i3]) {
                for (int i4 : iOne2ManyIndex.get(i3)) {
                    zArr2[i4] = true;
                }
            }
        }
        int i5 = 0;
        do {
            for (int i6 = 0; i6 < length && iMarkSingleThreaded < length; i6++) {
                if (!zArr[i6] && (i5 == 1 || !zArr2[i6])) {
                    iArr[0] = i6;
                    i2 = i2;
                    XGCRootInfo xGCRootInfo = new XGCRootInfo(iOne2LongIndex.get(i6), 0L, i2);
                    xGCRootInfo.setObjectId(i6);
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(xGCRootInfo);
                    preliminaryIndexImpl.gcRoots.put(i6, arrayList);
                    iMarkSingleThreaded += objectMarker.markSingleThreaded();
                }
            }
            i5++;
        } while (i5 < 2);
        preliminaryIndexImpl.setGcRoots(preliminaryIndexImpl.gcRoots);
        preliminaryIndexImpl.getSnapshotInfo().setNumberOfGCRoots(preliminaryIndexImpl.gcRoots.size());
    }
}
