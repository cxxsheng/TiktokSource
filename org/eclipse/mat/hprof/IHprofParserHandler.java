package org.eclipse.mat.hprof;

import java.util.List;
import org.eclipse.mat.collect.ArrayLong;
import org.eclipse.mat.collect.HashMapLongObject;
import org.eclipse.mat.parser.IPreliminaryIndex;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.parser.model.XSnapshotInfo;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public interface IHprofParserHandler {
    public static final String VERSION = "VERSION";

    void addClass(ClassImpl classImpl, long j);

    void addGCRoot(long j, long j2, int i);

    void addObject(HeapObject heapObject, long j);

    void addProperty(String str, String str2);

    void beforePass1(XSnapshotInfo xSnapshotInfo);

    void beforePass2(IProgressListener iProgressListener);

    void cancel();

    IIndexReader.IOne2LongIndex fillIn(IPreliminaryIndex iPreliminaryIndex);

    HashMapLongObject<String> getConstantPool();

    int getIdentifierSize();

    XSnapshotInfo getSnapshotInfo();

    IClass lookupClass(long j);

    IClass lookupClassByIndex(int i);

    IClass lookupClassByName(String str, boolean z);

    int mapAddressToId(long j);

    void reportInstance(long j, long j2);

    void reportRequiredObjectArray(long j);

    void reportRequiredPrimitiveArray(int i);

    List<IClass> resolveClassHierarchy(long j);

    public static class HeapObject {
        public ClassImpl clazz;
        public long objectAddress;
        public int objectId;
        public int usedHeapSize;
        public ArrayLong references = new ArrayLong();
        public boolean isArray = false;

        public HeapObject(int i, long j, ClassImpl classImpl, int i2) {
            this.objectId = i;
            this.objectAddress = j;
            this.clazz = classImpl;
            this.usedHeapSize = i2;
        }
    }
}
