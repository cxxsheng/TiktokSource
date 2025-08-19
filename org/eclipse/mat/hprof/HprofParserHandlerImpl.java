package org.eclipse.mat.hprof;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.collect.HashMapIntObject;
import org.eclipse.mat.collect.HashMapLongObject;
import org.eclipse.mat.collect.IteratorLong;
import org.eclipse.mat.hprof.AbstractParser;
import org.eclipse.mat.hprof.IHprofParserHandler;
import org.eclipse.mat.parser.IPreliminaryIndex;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.index.IndexManager;
import org.eclipse.mat.parser.index.IndexWriter;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.parser.model.XGCRootInfo;
import org.eclipse.mat.parser.model.XSnapshotInfo;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.FieldDescriptor;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IPrimitiveArray;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.MessageUtil;

/* loaded from: classes49.dex */
public class HprofParserHandlerImpl implements IHprofParserHandler {
    public AbstractParser.Version version;
    public XSnapshotInfo info = new XSnapshotInfo();
    public HashMapLongObject<String> constantPool = new HashMapLongObject<>(10000);
    public Map<String, List<ClassImpl>> classesByName = new HashMap();
    public HashMapLongObject<ClassImpl> classesByAddress = new HashMapLongObject<>();
    public HashMapLongObject<List<XGCRootInfo>> gcRoots = new HashMapLongObject<>(CameraPositionSearchWaitTime.DEFAULT);
    public IndexWriter.Identifier identifiers = null;
    public IndexWriter.IntArray1NWriter outbound = null;
    public IndexWriter.IntIndexCollector object2classId = null;
    public IndexWriter.LongIndexCollector object2position = null;
    public IndexWriter.IntIndexCollectorUncompressed array2size = null;
    public Set<Long> requiredArrayClassIDs = new HashSet();
    public Set<Integer> requiredPrimitiveArrays = new HashSet();
    public HashMapLongObject<HashMapLongObject<List<XGCRootInfo>>> threadAddressToLocals = new HashMapLongObject<>();

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public HashMapLongObject<String> getConstantPool() {
        return this.constantPool;
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public XSnapshotInfo getSnapshotInfo() {
        return this.info;
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public int getIdentifierSize() {
        return this.info.getIdentifierSize();
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void cancel() {
        HashMapLongObject<String> hashMapLongObject = this.constantPool;
        if (hashMapLongObject != null) {
            hashMapLongObject.clear();
        }
        IndexWriter.IntArray1NWriter intArray1NWriter = this.outbound;
        if (intArray1NWriter != null) {
            intArray1NWriter.cancel();
        }
    }

    private void createRequiredFakeClasses() throws SnapshotException {
        if (!this.requiredArrayClassIDs.isEmpty()) {
            Iterator<Long> it = this.requiredArrayClassIDs.iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                if (lookupClass(jLongValue) == null) {
                    if (this.identifiers.reverse(jLongValue) < 0) {
                        addClass(new ClassImpl(jLongValue, "unknown-class[]", 0L, 0L, new Field[0], new FieldDescriptor[0]), -1L);
                    } else {
                        throw new SnapshotException(MessageUtil.format(Messages.HprofParserHandlerImpl_Error_ExpectedClassSegment, Long.toHexString(jLongValue)));
                    }
                }
            }
        }
        this.requiredArrayClassIDs = null;
        if (!this.requiredPrimitiveArrays.isEmpty()) {
            Iterator<Integer> it2 = this.requiredPrimitiveArrays.iterator();
            long j = 0;
            while (it2.hasNext()) {
                String str = IPrimitiveArray.TYPE[it2.next().intValue()];
                if (lookupClassByName(str, true) == null) {
                    do {
                        j++;
                    } while (this.identifiers.reverse(j) >= 0);
                    addClass(new ClassImpl(j, str, 0L, 0L, new Field[0], new FieldDescriptor[0]), -1L);
                }
            }
        }
        this.identifiers.sort();
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public int mapAddressToId(long j) {
        return this.identifiers.reverse(j);
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void beforePass1(XSnapshotInfo xSnapshotInfo) {
        this.info = xSnapshotInfo;
        this.identifiers = new IndexWriter.Identifier();
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public ClassImpl lookupClass(long j) {
        return this.classesByAddress.get(j);
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public IClass lookupClassByIndex(int i) {
        return lookupClass(this.identifiers.get(i));
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void reportRequiredObjectArray(long j) {
        this.requiredArrayClassIDs.add(Long.valueOf(j));
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void reportRequiredPrimitiveArray(int i) {
        this.requiredPrimitiveArrays.add(Integer.valueOf(i));
    }

    private int calculateInstanceSize(ClassImpl classImpl) {
        if (!classImpl.isArrayType()) {
            return alignUpToX(calculateSizeRecursive(classImpl), 8);
        }
        return this.info.getIdentifierSize();
    }

    private int sizeOf(FieldDescriptor fieldDescriptor) {
        int type = fieldDescriptor.getType();
        if (type == 2) {
            return this.info.getIdentifierSize();
        }
        return IPrimitiveArray.ELEMENT_SIZE[type];
    }

    private int calculateClassSize(ClassImpl classImpl) {
        Iterator<Field> it = classImpl.getStaticFields().iterator();
        int iSizeOf = 0;
        while (it.hasNext()) {
            iSizeOf += sizeOf(it.next());
        }
        return alignUpToX(iSizeOf, 8);
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public List<IClass> resolveClassHierarchy(long j) {
        ArrayList arrayList = new ArrayList();
        ClassImpl classImpl = this.classesByAddress.get(j);
        arrayList.add(classImpl);
        while (classImpl.hasSuperClass()) {
            classImpl = this.classesByAddress.get(classImpl.getSuperClassAddress());
            arrayList.add(classImpl);
        }
        return arrayList;
    }

    private int calculateSizeRecursive(ClassImpl classImpl) {
        if (classImpl.getSuperClassAddress() == 0) {
            return this.info.getIdentifierSize() * 2;
        }
        ClassImpl classImpl2 = this.classesByAddress.get(classImpl.getSuperClassAddress());
        Iterator<FieldDescriptor> it = classImpl.getFieldDescriptors().iterator();
        int iSizeOf = 0;
        while (it.hasNext()) {
            iSizeOf += sizeOf(it.next());
        }
        return alignUpToX(iSizeOf + calculateSizeRecursive(classImpl2), this.info.getIdentifierSize());
    }

    private HashMapIntObject<List<XGCRootInfo>> map2ids(HashMapLongObject<List<XGCRootInfo>> hashMapLongObject) {
        HashMapIntObject<List<XGCRootInfo>> hashMapIntObject = new HashMapIntObject<>();
        Iterator<HashMapLongObject.Entry<List<XGCRootInfo>>> itEntries = hashMapLongObject.entries();
        while (itEntries.hasNext()) {
            HashMapLongObject.Entry<List<XGCRootInfo>> next = itEntries.next();
            int iReverse = this.identifiers.reverse(next.getKey());
            if (iReverse >= 0) {
                Iterator<XGCRootInfo> it = next.getValue().iterator();
                while (it.hasNext()) {
                    XGCRootInfo next2 = it.next();
                    next2.setObjectId(iReverse);
                    if (next2.getContextAddress() != 0) {
                        int iReverse2 = this.identifiers.reverse(next2.getContextAddress());
                        if (iReverse2 < 0) {
                            it.remove();
                        } else {
                            next2.setContextId(iReverse2);
                        }
                    }
                }
                hashMapIntObject.put(iReverse, next.getValue());
            }
        }
        return hashMapIntObject;
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void beforePass2(IProgressListener iProgressListener) {
        this.identifiers.add(0L);
        this.identifiers.sort();
        if (!this.requiredArrayClassIDs.isEmpty() || !this.requiredPrimitiveArrays.isEmpty()) {
            createRequiredFakeClasses();
        }
        iProgressListener.sendUserMessage(IProgressListener.Severity.INFO, MessageUtil.format(Messages.HprofParserHandlerImpl_HeapContainsObjects, this.info.getPath(), Integer.valueOf(this.identifiers.size())), null);
        Iterator<ClassImpl> itValues = this.classesByAddress.values();
        int iMax = 0;
        while (itValues.hasNext()) {
            ClassImpl next = itValues.next();
            int iReverse = this.identifiers.reverse(next.getObjectAddress());
            next.setObjectId(iReverse);
            iMax = Math.max(iMax, iReverse);
            next.setHeapSizePerInstance(calculateInstanceSize(next));
            next.setUsedHeapSize(calculateClassSize(next));
        }
        int size = this.identifiers.size();
        IndexManager.Index index = IndexManager.Index.OUTBOUND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.info.getPrefix());
        sb.append("temp.");
        this.outbound = new IndexWriter.IntArray1NWriter(size, index.getFile(StringBuilderCache.release(sb)));
        this.object2classId = new IndexWriter.IntIndexCollector(this.identifiers.size(), IndexWriter.mostSignificantBit(iMax));
        this.object2position = new IndexWriter.LongIndexCollector(this.identifiers.size(), IndexWriter.mostSignificantBit(new File(this.info.getPath()).length()));
        this.array2size = new IndexWriter.IntIndexCollectorUncompressed(this.identifiers.size());
        ClassImpl classImpl = this.classesByName.get("java.lang.Class").get(0);
        classImpl.setObjectId(this.identifiers.reverse(classImpl.getObjectAddress()));
        Iterator<ClassImpl> itValues2 = this.classesByAddress.values();
        while (itValues2.hasNext()) {
            ClassImpl next2 = itValues2.next();
            next2.setSuperClassIndex(this.identifiers.reverse(next2.getSuperClassAddress()));
            next2.setClassLoaderIndex(this.identifiers.reverse(next2.getClassLoaderAddress()));
            if (next2.getClassLoaderId() < 0) {
                next2.setClassLoaderAddress(0L);
                next2.setClassLoaderIndex(this.identifiers.reverse(0L));
            }
            next2.setClassInstance(classImpl);
            classImpl.addInstance(next2.getUsedHeapSize());
            ClassImpl classImplLookupClass = lookupClass(next2.getSuperClassAddress());
            if (classImplLookupClass != null) {
                classImplLookupClass.addSubClass(next2);
            }
            this.object2classId.set(next2.getObjectId(), next2.getClazz().getObjectId());
            this.outbound.log(this.identifiers, next2.getObjectId(), next2.getReferences());
        }
        ClassImpl classImpl2 = this.classesByName.get("java.lang.ClassLoader").get(0);
        IHprofParserHandler.HeapObject heapObject = new IHprofParserHandler.HeapObject(this.identifiers.reverse(0L), 0L, classImpl2, classImpl2.getHeapSizePerInstance());
        heapObject.references.add(classImpl2.getObjectAddress());
        addObject(heapObject, 0L);
        this.constantPool = null;
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public IIndexReader.IOne2LongIndex fillIn(IPreliminaryIndex iPreliminaryIndex) {
        for (ClassImpl classImpl : (ClassImpl[]) this.classesByAddress.getAllValues(new ClassImpl[0])) {
            if (classImpl.getClassLoaderAddress() == 0 && !classImpl.isArrayType() && !this.gcRoots.containsKey(classImpl.getObjectAddress())) {
                addGCRoot(classImpl.getObjectAddress(), 0L, 2);
            }
        }
        HashMapIntObject<ClassImpl> hashMapIntObject = new HashMapIntObject<>(this.classesByAddress.size());
        Iterator<ClassImpl> itValues = this.classesByAddress.values();
        while (itValues.hasNext()) {
            ClassImpl next = itValues.next();
            hashMapIntObject.put(next.getObjectId(), next);
        }
        iPreliminaryIndex.setClassesById(hashMapIntObject);
        iPreliminaryIndex.setGcRoots(map2ids(this.gcRoots));
        HashMapIntObject<HashMapIntObject<List<XGCRootInfo>>> hashMapIntObject2 = new HashMapIntObject<>();
        Iterator<HashMapLongObject.Entry<HashMapLongObject<List<XGCRootInfo>>>> itEntries = this.threadAddressToLocals.entries();
        while (itEntries.hasNext()) {
            HashMapLongObject.Entry<HashMapLongObject<List<XGCRootInfo>>> next2 = itEntries.next();
            int iReverse = this.identifiers.reverse(next2.getKey());
            if (iReverse >= 0) {
                HashMapIntObject<List<XGCRootInfo>> hashMapIntObjectMap2ids = map2ids(next2.getValue());
                if (!hashMapIntObjectMap2ids.isEmpty()) {
                    hashMapIntObject2.put(iReverse, hashMapIntObjectMap2ids);
                }
            }
        }
        iPreliminaryIndex.setThread2objects2roots(hashMapIntObject2);
        iPreliminaryIndex.setIdentifiers(this.identifiers);
        IndexWriter.IntIndexCollectorUncompressed intIndexCollectorUncompressed = this.array2size;
        IndexManager.Index index = IndexManager.Index.A2SIZE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.info.getPrefix());
        sb.append("temp.");
        iPreliminaryIndex.setArray2size(intIndexCollectorUncompressed.writeTo(index.getFile(StringBuilderCache.release(sb))));
        iPreliminaryIndex.setObject2classId(this.object2classId);
        iPreliminaryIndex.setOutbound(this.outbound.flush());
        IndexWriter.LongIndexCollector longIndexCollector = this.object2position;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.info.getPrefix());
        sb2.append("temp.o2hprof.index");
        return longIndexCollector.writeTo(new File(StringBuilderCache.release(sb2)));
    }

    private int alignUpToX(int i, int i2) {
        int i3 = i % i2;
        if (i3 != 0) {
            return (i + i2) - i3;
        }
        return i;
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void reportInstance(long j, long j2) {
        this.identifiers.add(j);
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void addClass(ClassImpl classImpl, long j) {
        this.identifiers.add(classImpl.getObjectAddress());
        this.classesByAddress.put(classImpl.getObjectAddress(), classImpl);
        List<ClassImpl> arrayList = this.classesByName.get(classImpl.getName());
        if (arrayList == null) {
            Map<String, List<ClassImpl>> map = this.classesByName;
            String name = classImpl.getName();
            arrayList = new ArrayList<>();
            map.put(name, arrayList);
        }
        arrayList.add(classImpl);
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public IClass lookupClassByName(String str, boolean z) {
        List<ClassImpl> list = this.classesByName.get(str);
        if (list == null) {
            return null;
        }
        if (z && list.size() != 1) {
            throw new RuntimeException(MessageUtil.format(Messages.HprofParserHandlerImpl_Error_MultipleClassInstancesExist, str));
        }
        return list.get(0);
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void addObject(IHprofParserHandler.HeapObject heapObject, long j) {
        int i = heapObject.objectId;
        HashMapLongObject<List<XGCRootInfo>> hashMapLongObject = this.threadAddressToLocals.get(heapObject.objectAddress);
        if (hashMapLongObject != null) {
            IteratorLong iteratorLongKeys = hashMapLongObject.keys();
            while (iteratorLongKeys.hasNext()) {
                heapObject.references.add(iteratorLongKeys.next());
            }
        }
        this.outbound.log(this.identifiers, i, heapObject.references);
        int objectId = heapObject.clazz.getObjectId();
        heapObject.clazz.addInstance(heapObject.usedHeapSize);
        this.object2classId.set(i, objectId);
        this.object2position.set(i, j);
        if (heapObject.isArray) {
            this.array2size.set(i, heapObject.usedHeapSize);
        }
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void addProperty(String str, String str2) {
        if (IHprofParserHandler.VERSION.equals(str)) {
            AbstractParser.Version versionValueOf = AbstractParser.Version.valueOf(str2);
            this.version = versionValueOf;
            this.info.setProperty("hprof.version", versionValueOf.name());
        } else if ("ID_SIZE".equals(str)) {
            this.info.setIdentifierSize(Integer.parseInt(str2));
        } else {
            if (!"CREATION_DATE".equals(str)) {
                return;
            }
            this.info.setCreationDate(new Date(Long.parseLong(str2)));
        }
    }

    @Override // org.eclipse.mat.hprof.IHprofParserHandler
    public void addGCRoot(long j, long j2, int i) {
        if (j2 != 0) {
            HashMapLongObject<List<XGCRootInfo>> hashMapLongObject = this.threadAddressToLocals.get(j2);
            if (hashMapLongObject == null) {
                hashMapLongObject = new HashMapLongObject<>();
                this.threadAddressToLocals.put(j2, hashMapLongObject);
            }
            List<XGCRootInfo> arrayList = hashMapLongObject.get(j);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                hashMapLongObject.put(j, arrayList);
            }
            arrayList.add(new XGCRootInfo(j, j2, i));
            return;
        }
        List<XGCRootInfo> arrayList2 = this.gcRoots.get(j);
        if (arrayList2 == null) {
            HashMapLongObject<List<XGCRootInfo>> hashMapLongObject2 = this.gcRoots;
            arrayList2 = new ArrayList<>(3);
            hashMapLongObject2.put(j, arrayList2);
        }
        arrayList2.add(new XGCRootInfo(j, j2, i));
    }
}
