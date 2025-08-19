package org.eclipse.mat.parser.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.collect.ArrayInt;
import org.eclipse.mat.collect.ArrayIntBig;
import org.eclipse.mat.collect.BitField;
import org.eclipse.mat.collect.HashMapIntObject;
import org.eclipse.mat.collect.IteratorInt;
import org.eclipse.mat.collect.SetInt;
import org.eclipse.mat.parser.IObjectReader;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.index.IndexManager;
import org.eclipse.mat.parser.internal.snapshot.MultiplePathsFromGCRootsComputerImpl;
import org.eclipse.mat.parser.internal.snapshot.ObjectCache;
import org.eclipse.mat.parser.internal.snapshot.ObjectMarker;
import org.eclipse.mat.parser.internal.snapshot.PathsFromGCRootsTreeBuilder;
import org.eclipse.mat.parser.internal.snapshot.RetainedSizeCache;
import org.eclipse.mat.parser.internal.util.IntStack;
import org.eclipse.mat.parser.internal.util.ParserRegistry;
import org.eclipse.mat.parser.model.AbstractObjectImpl;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.parser.model.ClassLoaderImpl;
import org.eclipse.mat.parser.model.InstanceImpl;
import org.eclipse.mat.parser.model.XGCRootInfo;
import org.eclipse.mat.parser.model.XSnapshotInfo;
import org.eclipse.mat.snapshot.DominatorsSummary;
import org.eclipse.mat.snapshot.ExcludedReferencesDescriptor;
import org.eclipse.mat.snapshot.IMultiplePathsFromGCRootsComputer;
import org.eclipse.mat.snapshot.IPathsFromGCRootsComputer;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.PathsFromGCRootsTree;
import org.eclipse.mat.snapshot.model.GCRootInfo;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.snapshot.model.IThreadStack;
import org.eclipse.mat.snapshot.model.NamedReference;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.MessageUtil;
import org.eclipse.mat.util.VoidProgressListener;

/* loaded from: classes49.dex */
public final class SnapshotImpl implements ISnapshot {
    public static final String VERSION = "MAT_01";
    public BitField arrayObjects;
    public HashMapIntObject<ClassImpl> classCache;
    public Map<String, List<IClass>> classCacheByName;
    public boolean dominatorTreeCalculated;
    public IObjectReader heapObjectReader;
    public IndexManager indexManager;
    public HashMapIntObject<String> loaderLabels;
    public ObjectCache<IObject> objectCache;
    public boolean parsedThreads;
    public RetainedSizeCache retainedSizeCache;
    public HashMapIntObject<XGCRootInfo[]> roots;
    public HashMapIntObject<HashMapIntObject<XGCRootInfo[]>> rootsPerThread;
    public XSnapshotInfo snapshotInfo;
    public HashMapIntObject<IThreadStack> threadId2stack;

    public static class Path {
        public int index;
        public Path next;

        public int getIndex() {
            return this.index;
        }

        public Path getNext() {
            return this.next;
        }

        public boolean contains(long j) {
            for (Path path = this; path != null; path = path.next) {
                if (path.index == j) {
                    return true;
                }
            }
            return false;
        }

        public Path(int i, Path path) {
            this.index = i;
            this.next = path;
        }
    }

    private boolean isDominatorTreeCalculated() {
        return this.dominatorTreeCalculated;
    }

    public IObjectReader getHeapObjectReader() {
        return this.heapObjectReader;
    }

    public IndexManager getIndexManager() {
        return this.indexManager;
    }

    public RetainedSizeCache getRetainedSizeCache() {
        return this.retainedSizeCache;
    }

    public HashMapIntObject<HashMapIntObject<XGCRootInfo[]>> getRootsPerThread() {
        return this.rootsPerThread;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public XSnapshotInfo getSnapshotInfo() {
        return this.snapshotInfo;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getGCRoots() {
        return this.roots.getAllKeys();
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public void dispose() {
        try {
            this.heapObjectReader.close();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        try {
            this.indexManager.close();
        } catch (IOException e2) {
            e = e2;
        }
        this.retainedSizeCache.close();
        if (e == null) {
        } else {
            throw new RuntimeException(e);
        }
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public Collection<IClass> getClasses() {
        HashMapIntObject<ClassImpl> hashMapIntObject = this.classCache;
        return Arrays.asList(hashMapIntObject.getAllValues(new IClass[hashMapIntObject.size()]));
    }

    public class PathsFromGCRootsComputerImpl implements IPathsFromGCRootsComputer {
        public int currentId;
        public Path currentPath;
        public int[] currentReferrers;
        public int currentReferringThread;
        public BitField excludeInstances;
        public Map<IClass, Set<String>> excludeMap;
        public LinkedList<Path> fifo = new LinkedList<>();
        public int[] foundPath;
        public IIndexReader.IOne2ManyIndex inboundIndex;
        public int lastReadReferrer;
        public int nextState;
        public int objectId;
        public int[] referringThreads;
        public int state;
        public BitField visited;

        private void initExcludeInstances() {
            this.excludeInstances = new BitField(SnapshotImpl.this.indexManager.o2address().size());
            Iterator<IClass> it = this.excludeMap.keySet().iterator();
            while (it.hasNext()) {
                for (int i : it.next().getObjectIds()) {
                    this.excludeInstances.set(i);
                }
            }
        }

        @Override // org.eclipse.mat.snapshot.IPathsFromGCRootsComputer
        public int[] getNextShortestPath() {
            int[] iArrProcessCurrentReferrefs;
            int[] iArrProcessCurrentReferrefs2;
            int i = this.state;
            if (i != 0) {
                if (i == 1) {
                    return null;
                }
                if (i != 2) {
                    if (i == 3) {
                        if (this.currentReferrers != null && (iArrProcessCurrentReferrefs2 = processCurrentReferrefs(this.lastReadReferrer + 1)) != null) {
                            return iArrProcessCurrentReferrefs2;
                        }
                        while (this.fifo.size() > 0) {
                            this.currentPath = this.fifo.getFirst();
                            this.fifo.removeFirst();
                            int index = this.currentPath.getIndex();
                            this.currentId = index;
                            int[] iArr = this.inboundIndex.get(index);
                            this.currentReferrers = iArr;
                            if (iArr != null && (iArrProcessCurrentReferrefs = processCurrentReferrefs(0)) != null) {
                                return iArrProcessCurrentReferrefs;
                            }
                        }
                        return null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Messages.SnapshotImpl_Error_UnrecognizedState);
                    sb.append(this.state);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
                if (this.referringThreads == null) {
                    SnapshotImpl snapshotImpl = SnapshotImpl.this;
                    int[] iArr2 = this.foundPath;
                    int[] referringTreads = getReferringTreads(snapshotImpl.getGCRootInfo(iArr2[iArr2.length - 1]));
                    this.referringThreads = referringTreads;
                    this.currentReferringThread = 0;
                    if (referringTreads.length == 0) {
                        this.state = this.nextState;
                        return this.foundPath;
                    }
                }
                if (this.currentReferringThread < this.referringThreads.length) {
                    int[] iArr3 = this.foundPath;
                    int length = iArr3.length + 1;
                    int[] iArr4 = new int[length];
                    System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
                    int[] iArr5 = this.referringThreads;
                    int i2 = this.currentReferringThread;
                    iArr4[length - 1] = iArr5[i2];
                    this.currentReferringThread = i2 + 1;
                    return iArr4;
                }
                this.state = this.nextState;
                return getNextShortestPath();
            }
            if (SnapshotImpl.this.roots.containsKey(this.currentId)) {
                this.referringThreads = null;
                this.state = 2;
                this.nextState = 1;
                this.foundPath = new int[]{this.currentId};
                return getNextShortestPath();
            }
            this.state = 3;
            return getNextShortestPath();
        }

        private int[] getReferringTreads(GCRootInfo[] gCRootInfoArr) {
            SetInt setInt = new SetInt();
            for (GCRootInfo gCRootInfo : gCRootInfoArr) {
                if (gCRootInfo.getContextAddress() != 0 && gCRootInfo.getObjectAddress() != gCRootInfo.getContextAddress()) {
                    setInt.add(gCRootInfo.getContextId());
                }
            }
            return setInt.toArray();
        }

        private int[] path2Int(Path path) {
            IntStack intStack = new IntStack();
            while (path != null) {
                intStack.push(path.getIndex());
                path = path.getNext();
            }
            int size = intStack.size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = intStack.pop();
            }
            return iArr;
        }

        @Override // org.eclipse.mat.snapshot.IPathsFromGCRootsComputer
        public PathsFromGCRootsTree getTree(Collection<int[]> collection) {
            PathsFromGCRootsTreeBuilder pathsFromGCRootsTreeBuilder = new PathsFromGCRootsTreeBuilder(this.objectId);
            for (int[] iArr : collection) {
                PathsFromGCRootsTreeBuilder pathsFromGCRootsTreeBuilder2 = pathsFromGCRootsTreeBuilder;
                for (int i = 1; i < iArr.length; i++) {
                    int i2 = iArr[i];
                    PathsFromGCRootsTreeBuilder pathsFromGCRootsTreeBuilder3 = pathsFromGCRootsTreeBuilder2.getObjectReferers().get(Integer.valueOf(i2));
                    if (pathsFromGCRootsTreeBuilder3 == null) {
                        pathsFromGCRootsTreeBuilder3 = new PathsFromGCRootsTreeBuilder(i2);
                        pathsFromGCRootsTreeBuilder2.addObjectReferer(pathsFromGCRootsTreeBuilder3);
                    }
                    pathsFromGCRootsTreeBuilder2 = pathsFromGCRootsTreeBuilder3;
                }
            }
            return pathsFromGCRootsTreeBuilder.toPathsFromGCRootsTree();
        }

        private int[] processCurrentReferrefs(int i) {
            while (true) {
                int[] iArr = this.currentReferrers;
                if (i < iArr.length) {
                    if (SnapshotImpl.this.roots.get(iArr[i]) != null) {
                        if (this.excludeMap == null) {
                            this.lastReadReferrer = i;
                            Path path = new Path(this.currentReferrers[i], this.currentPath);
                            this.referringThreads = null;
                            this.state = 2;
                            this.nextState = 3;
                            this.foundPath = path2Int(path);
                            return getNextShortestPath();
                        }
                        if (!refersOnlyThroughExcluded(this.currentReferrers[i], this.currentId)) {
                            this.lastReadReferrer = i;
                            Path path2 = new Path(this.currentReferrers[i], this.currentPath);
                            this.referringThreads = null;
                            this.state = 2;
                            this.nextState = 3;
                            this.foundPath = path2Int(path2);
                            return getNextShortestPath();
                        }
                    }
                    i++;
                } else {
                    for (int i2 : iArr) {
                        if (i2 >= 0 && !this.visited.get(i2) && !SnapshotImpl.this.roots.containsKey(i2)) {
                            if (this.excludeMap == null) {
                                this.fifo.add(new Path(i2, this.currentPath));
                                this.visited.set(i2);
                            } else if (!refersOnlyThroughExcluded(i2, this.currentId)) {
                                this.fifo.add(new Path(i2, this.currentPath));
                                this.visited.set(i2);
                            }
                        }
                    }
                    return null;
                }
            }
        }

        private boolean refersOnlyThroughExcluded(int i, int i2) {
            if (!this.excludeInstances.get(i)) {
                return false;
            }
            IObject object = SnapshotImpl.this.getObject(i);
            Set<String> set = this.excludeMap.get(object.getClazz());
            if (set == null) {
                return true;
            }
            long jMapIdToAddress = SnapshotImpl.this.mapIdToAddress(i2);
            for (NamedReference namedReference : object.getOutboundReferences()) {
                if (jMapIdToAddress == namedReference.getObjectAddress() && !set.contains(namedReference.getName())) {
                    return false;
                }
            }
            return true;
        }

        public PathsFromGCRootsComputerImpl(int i, Map<IClass, Set<String>> map) {
            this.visited = new BitField(SnapshotImpl.this.indexManager.o2address().size());
            this.objectId = i;
            this.excludeMap = map;
            this.inboundIndex = SnapshotImpl.this.indexManager.inbound();
            if (map != null) {
                initExcludeInstances();
            }
            this.currentId = i;
            this.visited.set(i);
            if (SnapshotImpl.this.roots.get(i) == null) {
                this.fifo.add(new Path(i, null));
            }
        }
    }

    private void calculateLoaderLabels() {
        String classSpecificName;
        this.loaderLabels = new HashMapIntObject<>();
        long totalSize = 0;
        int iReverse = this.indexManager.o2address().reverse(0L);
        Object[] allValues = this.classCache.getAllValues();
        int i = 0;
        while (true) {
            String str = "__none__";
            String classSpecificName2 = "<system class loader>";
            if (i >= allValues.length) {
                break;
            }
            ClassImpl classImpl = (ClassImpl) allValues[i];
            totalSize += classImpl.getTotalSize();
            int classLoaderId = classImpl.getClassLoaderId();
            if (this.loaderLabels.get(classLoaderId) == null) {
                if (classLoaderId == iReverse || (classSpecificName2 = getObject(classLoaderId).getClassSpecificName()) != null) {
                    str = classSpecificName2;
                }
                this.loaderLabels.put(classLoaderId, str);
            }
            i++;
        }
        Collection<IClass> classesByName = getClassesByName("java.lang.ClassLoader", true);
        if (classesByName != null) {
            Iterator<IClass> it = classesByName.iterator();
            while (it.hasNext()) {
                for (int i2 : it.next().getObjectIds()) {
                    if (this.loaderLabels.get(i2) == null) {
                        if (i2 == iReverse) {
                            classSpecificName = "<system class loader>";
                        } else {
                            classSpecificName = getObject(i2).getClassSpecificName();
                            if (classSpecificName == null) {
                                classSpecificName = "__none__";
                            }
                        }
                        this.loaderLabels.put(i2, classSpecificName);
                    }
                }
            }
        }
        this.snapshotInfo.setUsedHeapSize(totalSize);
        this.snapshotInfo.setNumberOfObjects(this.indexManager.idx.size());
        this.snapshotInfo.setNumberOfClassLoaders(this.loaderLabels.size());
        this.snapshotInfo.setNumberOfGCRoots(this.roots.size());
        this.snapshotInfo.setNumberOfClasses(this.classCache.size());
        this.objectCache.clear();
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public <A> A getSnapshotAddons(Class<A> cls) {
        return (A) this.heapObjectReader.getAddon(cls);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public boolean isClass(int i) {
        return this.classCache.containsKey(i);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public boolean isClassLoader(int i) {
        return this.loaderLabels.containsKey(i);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public boolean isGCRoot(int i) {
        return this.roots.containsKey(i);
    }

    public String getClassLoaderLabel(int i) {
        return this.loaderLabels.get(i);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public GCRootInfo[] getGCRootInfo(int i) {
        return this.roots.get(i);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getInboundRefererIds(int i) {
        return this.indexManager.inbound().get(i);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getOutboundReferentIds(int i) {
        return this.indexManager.outbound().get(i);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public long mapIdToAddress(int i) {
        return this.indexManager.o2address().get(i);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public IClass getClassOf(int i) {
        if (isClass(i)) {
            return getObject(i).getClazz();
        }
        return (IClass) getObject(this.indexManager.o2class().get(i));
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getImmediateDominatedIds(int i) throws SnapshotException {
        if (isDominatorTreeCalculated()) {
            return this.indexManager.dominated().get(i + 1);
        }
        throw new SnapshotException(Messages.SnapshotImpl_Error_DomTreeNotAvailable);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int getImmediateDominatorId(int i) throws SnapshotException {
        if (isDominatorTreeCalculated()) {
            return this.indexManager.dominator().get(i) - 2;
        }
        throw new SnapshotException(Messages.SnapshotImpl_Error_DomTreeNotAvailable);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public IObject getObject(int i) {
        ClassImpl classImpl = this.classCache.get(i);
        if (classImpl != null) {
            return classImpl;
        }
        return this.objectCache.get(i);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public long getRetainedHeapSize(int i) {
        if (isDominatorTreeCalculated()) {
            return this.indexManager.o2retained().get(i);
        }
        return 0L;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public IThreadStack getThreadStack(int i) {
        if (!this.parsedThreads) {
            this.threadId2stack = ThreadStackHelper.loadThreadsData(this);
            this.parsedThreads = true;
        }
        HashMapIntObject<IThreadStack> hashMapIntObject = this.threadId2stack;
        if (hashMapIntObject != null) {
            return hashMapIntObject.get(i);
        }
        return null;
    }

    private int[] getSingleObjectRetainedSet(int i) throws SnapshotException {
        ArrayIntBig arrayIntBig = new ArrayIntBig();
        IntStack intStack = new IntStack();
        intStack.push(i);
        while (intStack.size() > 0) {
            int iPop = intStack.pop();
            arrayIntBig.add(iPop);
            for (int i2 : getImmediateDominatedIds(iPop)) {
                intStack.push(i2);
            }
        }
        return arrayIntBig.toArray();
    }

    public void calculateDominatorTree(IProgressListener iProgressListener) throws SnapshotException {
        boolean z;
        try {
            DominatorTree.calculate(this, iProgressListener);
            if (this.indexManager.dominated() != null && this.indexManager.o2retained() != null && this.indexManager.dominator() != null) {
                z = true;
            } else {
                z = false;
            }
            this.dominatorTreeCalculated = z;
        } catch (IOException e) {
            throw new SnapshotException(e);
        }
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int getHeapSize(int i) {
        if (this.arrayObjects.get(i)) {
            return this.indexManager.a2size().get(i);
        }
        ClassImpl classImpl = this.classCache.get(i);
        if (classImpl != null) {
            return classImpl.getUsedHeapSize();
        }
        return this.classCache.get(this.indexManager.o2class().get(i)).getHeapSizePerInstance();
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public boolean isArray(int i) {
        if (!this.arrayObjects.get(i) || !this.classCache.get(this.indexManager.o2class().get(i)).isArrayType()) {
            return false;
        }
        return true;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int mapAddressToId(long j) throws SnapshotException {
        int iReverse = this.indexManager.o2address().reverse(j);
        if (iReverse >= 0) {
            return iReverse;
        }
        String str = Messages.SnapshotImpl_Error_ObjectNotFound;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0x");
        sb.append(Long.toHexString(j));
        throw new SnapshotException(MessageUtil.format(str, StringBuilderCache.release(sb)));
    }

    public List<IClass> resolveClassHierarchy(int i) {
        ClassImpl classImpl = this.classCache.get(i);
        if (classImpl == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(classImpl);
        while (classImpl.hasSuperClass()) {
            classImpl = this.classCache.get(classImpl.getSuperClassId());
            if (classImpl == null) {
                return null;
            }
            arrayList.add(classImpl);
        }
        return arrayList;
    }

    public static final class HeapObjectCache extends ObjectCache<IObject> {
        public SnapshotImpl snapshot;

        @Override // org.eclipse.mat.parser.internal.snapshot.ObjectCache
        public IObject load(int i) {
            IObject instanceImpl;
            try {
                if (this.snapshot.isArray(i)) {
                    SnapshotImpl snapshotImpl = this.snapshot;
                    instanceImpl = snapshotImpl.heapObjectReader.read(i, snapshotImpl);
                } else {
                    SnapshotImpl snapshotImpl2 = this.snapshot;
                    ClassImpl classImpl = (ClassImpl) snapshotImpl2.getObject(snapshotImpl2.indexManager.o2class().get(i));
                    if (this.snapshot.isClassLoader(i)) {
                        instanceImpl = new ClassLoaderImpl(i, Long.MIN_VALUE, classImpl, null);
                    } else {
                        instanceImpl = new InstanceImpl(i, Long.MIN_VALUE, classImpl, null);
                    }
                }
                ((AbstractObjectImpl) instanceImpl).setSnapshot(this.snapshot);
                return instanceImpl;
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (SnapshotException e2) {
                throw new RuntimeException(e2);
            }
        }

        public HeapObjectCache(SnapshotImpl snapshotImpl, int i) {
            super(i);
            this.snapshot = snapshotImpl;
        }
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public long getHeapSize(int[] iArr) {
        int heapSizePerInstance;
        IIndexReader.IOne2OneIndex iOne2OneIndexO2class = this.indexManager.o2class();
        IIndexReader.IOne2OneIndex iOne2OneIndexA2size = this.indexManager.a2size();
        long j = 0;
        for (int i : iArr) {
            if (this.arrayObjects.get(i)) {
                heapSizePerInstance = iOne2OneIndexA2size.get(i);
            } else {
                ClassImpl classImpl = this.classCache.get(i);
                if (classImpl != null) {
                    heapSizePerInstance = classImpl.getUsedHeapSize();
                } else {
                    heapSizePerInstance = this.classCache.get(iOne2OneIndexO2class.get(i)).getHeapSizePerInstance();
                }
            }
            j += heapSizePerInstance;
        }
        return j;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public IMultiplePathsFromGCRootsComputer getMultiplePathsFromGCRoots(int[] iArr, Map<IClass, Set<String>> map) {
        return new MultiplePathsFromGCRootsComputerImpl(iArr, map, this);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public IPathsFromGCRootsComputer getPathsFromGCRoots(int i, Map<IClass, Set<String>> map) {
        return new PathsFromGCRootsComputerImpl(i, map);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getRetainedSet(int[] iArr, IProgressListener iProgressListener) {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors > 1) {
            return getRetainedSetMultiThreaded(iArr, iAvailableProcessors, iProgressListener);
        }
        return getRetainedSetSingleThreaded(iArr, iProgressListener);
    }

    public void setClassLoaderLabel(int i, String str) {
        if (str != null) {
            if (this.loaderLabels.put(i, str) != null) {
                return;
            } else {
                throw new RuntimeException(Messages.SnapshotImpl_Error_ReplacingNonExistentClassLoader);
            }
        }
        throw new NullPointerException(Messages.SnapshotImpl_Label);
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public Collection<IClass> getClassesByName(String str, boolean z) {
        List<IClass> list = this.classCacheByName.get(str);
        if (list == null) {
            return null;
        }
        if (!z) {
            return Collections.unmodifiableCollection(list);
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(list);
        Iterator<IClass> it = list.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().getAllSubclasses());
        }
        return hashSet;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public long getMinRetainedSize(int[] iArr, IProgressListener iProgressListener) {
        if (iArr.length == 1) {
            return getRetainedHeapSize(iArr[0]);
        }
        long retainedHeapSize = 0;
        if (iArr.length == 0) {
            return 0L;
        }
        for (int i : getTopAncestorsInDominatorTree(iArr, iProgressListener)) {
            retainedHeapSize += getRetainedHeapSize(i);
        }
        return retainedHeapSize;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public Collection<IClass> getClassesByName(Pattern pattern, boolean z) {
        HashSet hashSet = new HashSet();
        for (Object obj : this.classCache.getAllValues()) {
            IClass iClass = (IClass) obj;
            if (pattern.matcher(iClass.getName()).matches()) {
                hashSet.add(iClass);
                if (z) {
                    hashSet.addAll(iClass.getAllSubclasses());
                }
            }
        }
        return hashSet;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getInboundRefererIds(int[] iArr, IProgressListener iProgressListener) {
        if (iProgressListener == null) {
            iProgressListener = new VoidProgressListener();
        }
        IIndexReader.IOne2ManyIndex iOne2ManyIndexInbound = this.indexManager.inbound();
        SetInt setInt = new SetInt();
        iProgressListener.beginTask(Messages.SnapshotImpl_ReadingInboundReferrers, iArr.length / 100);
        for (int i = 0; i < iArr.length; i++) {
            for (int i2 : iOne2ManyIndexInbound.get(iArr[i])) {
                setInt.add(i2);
            }
            if (i % 100 == 0) {
                if (iProgressListener.isCanceled()) {
                    return null;
                }
                iProgressListener.worked(1);
            }
        }
        int[] array = setInt.toArray();
        iProgressListener.done();
        return array;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getOutboundReferentIds(int[] iArr, IProgressListener iProgressListener) {
        if (iProgressListener == null) {
            iProgressListener = new VoidProgressListener();
        }
        IIndexReader.IOne2ManyIndex iOne2ManyIndexOutbound = this.indexManager.outbound();
        SetInt setInt = new SetInt();
        iProgressListener.beginTask(Messages.SnapshotImpl_ReadingOutboundReferrers, iArr.length / 100);
        for (int i = 0; i < iArr.length; i++) {
            for (int i2 : iOne2ManyIndexOutbound.get(iArr[i])) {
                setInt.add(i2);
            }
            if (i % 100 == 0) {
                if (iProgressListener.isCanceled()) {
                    return null;
                }
                iProgressListener.worked(1);
            }
        }
        int[] array = setInt.toArray();
        iProgressListener.done();
        return array;
    }

    public int[] getRetainedSetSingleThreaded(int[] iArr, IProgressListener iProgressListener) {
        if (iArr.length == 0) {
            return new int[0];
        }
        if (iArr.length == 1) {
            return getSingleObjectRetainedSet(iArr[0]);
        }
        int numberOfObjects = this.snapshotInfo.getNumberOfObjects();
        if (iProgressListener == null) {
            iProgressListener = new VoidProgressListener();
        }
        boolean[] zArr = new boolean[numberOfObjects];
        for (int i : iArr) {
            zArr[i] = true;
        }
        try {
            int[] iArr2 = new int[numberOfObjects - new ObjectMarker(this.roots.getAllKeys(), zArr, this.indexManager.outbound(), iProgressListener).markSingleThreaded()];
            for (int i2 : iArr) {
                zArr[i2] = false;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < numberOfObjects; i4++) {
                if (!zArr[i4]) {
                    iArr2[i3] = i4;
                    i3++;
                }
            }
            return iArr2;
        } catch (IProgressListener.OperationCanceledException unused) {
            return null;
        }
    }

    private int[] getTopAncestorsWithBooleanCache(int[] iArr, IProgressListener iProgressListener) {
        boolean[] zArr = new boolean[this.snapshotInfo.getNumberOfObjects()];
        boolean[] zArr2 = new boolean[this.snapshotInfo.getNumberOfObjects()];
        for (int i : iArr) {
            zArr2[i] = true;
        }
        ArrayInt arrayInt = new ArrayInt();
        int i2 = 10240;
        int[] iArr2 = new int[10240];
        IIndexReader.IOne2OneIndex iOne2OneIndexDominator = this.indexManager.dominator();
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i3++;
            if ((65535 & i3) == 0 && iProgressListener.isCanceled()) {
                throw new IProgressListener.OperationCanceledException();
            }
            int i6 = iOne2OneIndexDominator.get(i5) - 2;
            while (true) {
                if (i6 <= -1) {
                    break;
                }
                if (i4 == i2) {
                    int i7 = i2 << 1;
                    int[] iArr3 = new int[i7];
                    System.arraycopy(iArr2, 0, iArr3, 0, i2);
                    iArr2 = iArr3;
                    i2 = i7;
                }
                int i8 = i4 + 1;
                iArr2[i4] = i6;
                if (zArr2[i6]) {
                    i4 = i8;
                    while (i4 > 0) {
                        i4--;
                        zArr2[iArr2[i4]] = true;
                    }
                } else {
                    if (zArr[i6]) {
                        i4 = i8;
                        break;
                    }
                    i6 = iOne2OneIndexDominator.get(i6) - 2;
                    i4 = i8;
                }
            }
            arrayInt.add(i5);
            while (i4 > 0) {
                i4--;
                zArr[iArr2[i4]] = true;
            }
        }
        return arrayInt.toArray();
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getMinRetainedSet(int[] iArr, IProgressListener iProgressListener) {
        if (iArr.length == 1) {
            return getSingleObjectRetainedSet(iArr[0]);
        }
        SetInt setInt = new SetInt(iArr.length * 2);
        for (int i : iArr) {
            setInt.add(i);
        }
        SetInt setInt2 = new SetInt(iArr.length * 2);
        int i2 = 10240;
        int[] iArr2 = new int[10240];
        IIndexReader.IOne2OneIndex iOne2OneIndexDominator = this.indexManager.dominator();
        IIndexReader.IOne2ManyIndex iOne2ManyIndexDominated = this.indexManager.dominated();
        int[] iArr3 = new int[10240];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 10240;
        for (int i7 : iArr) {
            i3++;
            if ((i3 & 65535) == 0 && iProgressListener.isCanceled()) {
                throw new IProgressListener.OperationCanceledException();
            }
            int i8 = iOne2OneIndexDominator.get(i7) - 2;
            while (true) {
                if (i8 <= -1) {
                    break;
                }
                if (i4 == i2) {
                    int i9 = i2 << 1;
                    int[] iArr4 = new int[i9];
                    System.arraycopy(iArr2, 0, iArr4, 0, i2);
                    iArr2 = iArr4;
                    i2 = i9;
                }
                int i10 = i4 + 1;
                iArr2[i4] = i8;
                if (setInt.contains(i8)) {
                    i4 = i10;
                    break;
                }
                if (setInt2.contains(i8)) {
                    i4 = i10;
                    break;
                }
                i8 = iOne2OneIndexDominator.get(i8) - 2;
                i4 = i10;
            }
            while (i4 > 0) {
                i4--;
                setInt2.add(iArr2[i4]);
            }
            iArr3[i5] = i7;
            i5++;
            while (i5 > 0) {
                i5--;
                int i11 = iArr3[i5];
                setInt.add(i11);
                int[] iArr5 = iOne2ManyIndexDominated.get(i11 + 1);
                int length = iArr5.length;
                int i12 = 0;
                while (i12 < length) {
                    int i13 = iArr5[i12];
                    if (i5 == i6) {
                        int i14 = i6 << 1;
                        int[] iArr6 = new int[i14];
                        System.arraycopy(iArr3, 0, iArr6, 0, i6);
                        iArr3 = iArr6;
                        i6 = i14;
                    }
                    iArr3[i5] = i13;
                    i12++;
                    i5++;
                }
            }
        }
        return setInt.toArray();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
    
        r7.add(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0099, code lost:
    
        if (r14 <= 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009b, code lost:
    
        r14 = r14 - 1;
        r9.add(r5[r14]);
     */
    @Override // org.eclipse.mat.snapshot.ISnapshot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int[] getTopAncestorsInDominatorTree(int[] r18, org.eclipse.mat.util.IProgressListener r19) throws org.eclipse.mat.SnapshotException {
        /*
            r17 = this;
            r10 = r19
            r3 = r17
            boolean r0 = r3.isDominatorTreeCalculated()
            if (r0 == 0) goto Lb3
            if (r10 != 0) goto L11
            org.eclipse.mat.util.VoidProgressListener r10 = new org.eclipse.mat.util.VoidProgressListener
            r10.<init>()
        L11:
            r11 = r18
            int r1 = r11.length
            r0 = 1000000(0xf4240, float:1.401298E-39)
            if (r1 <= r0) goto L1e
            int[] r0 = r3.getTopAncestorsWithBooleanCache(r11, r10)
            return r0
        L1e:
            org.eclipse.mat.collect.SetInt r9 = new org.eclipse.mat.collect.SetInt
            int r0 = r11.length
            r9.<init>(r0)
            org.eclipse.mat.collect.SetInt r8 = new org.eclipse.mat.collect.SetInt
            int r0 = r11.length
            int r0 = r0 * 2
            r8.<init>(r0)
            int r2 = r11.length
            r1 = 0
        L2e:
            if (r1 >= r2) goto L38
            r0 = r11[r1]
            r8.add(r0)
            int r1 = r1 + 1
            goto L2e
        L38:
            org.eclipse.mat.collect.ArrayInt r7 = new org.eclipse.mat.collect.ArrayInt
            r7.<init>()
            r6 = 10240(0x2800, float:1.4349E-41)
            int[] r5 = new int[r6]
            org.eclipse.mat.parser.index.IndexManager r0 = r3.indexManager
            org.eclipse.mat.parser.index.IIndexReader$IOne2OneIndex r4 = r0.dominator()
            int r3 = r11.length
            r2 = 0
            r16 = 0
            r14 = 0
        L4c:
            if (r2 >= r3) goto Lae
            r13 = r11[r2]
            int r16 = r16 + 1
            r0 = 65535(0xffff, float:9.1834E-41)
            r0 = r16 & r0
            if (r0 != 0) goto L65
            boolean r0 = r10.isCanceled()
            if (r0 == 0) goto L65
            org.eclipse.mat.util.IProgressListener$OperationCanceledException r0 = new org.eclipse.mat.util.IProgressListener$OperationCanceledException
            r0.<init>()
            throw r0
        L65:
            int r0 = r4.get(r13)
            int r12 = r0 + (-2)
        L6b:
            r0 = -1
            if (r12 <= r0) goto L96
            if (r14 != r6) goto L7a
            int r15 = r6 << 1
            int[] r1 = new int[r15]
            r0 = 0
            java.lang.System.arraycopy(r5, r0, r1, r0, r6)
            r5 = r1
            r6 = r15
        L7a:
            int r1 = r14 + 1
            r5[r14] = r12
            boolean r0 = r8.contains(r12)
            if (r0 == 0) goto L8f
            r14 = r1
        L85:
            if (r14 <= 0) goto Lab
            int r14 = r14 + (-1)
            r0 = r5[r14]
            r8.add(r0)
            goto L85
        L8f:
            boolean r0 = r9.contains(r12)
            if (r0 == 0) goto La3
            r14 = r1
        L96:
            r7.add(r13)
        L99:
            if (r14 <= 0) goto Lab
            int r14 = r14 + (-1)
            r0 = r5[r14]
            r9.add(r0)
            goto L99
        La3:
            int r0 = r4.get(r12)
            int r12 = r0 + (-2)
            r14 = r1
            goto L6b
        Lab:
            int r2 = r2 + 1
            goto L4c
        Lae:
            int[] r0 = r7.toArray()
            return r0
        Lb3:
            org.eclipse.mat.SnapshotException r1 = new org.eclipse.mat.SnapshotException
            java.lang.String r0 = org.eclipse.mat.parser.internal.Messages.SnapshotImpl_Error_DomTreeNotAvailable
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.mat.parser.internal.SnapshotImpl.getTopAncestorsInDominatorTree(int[], org.eclipse.mat.util.IProgressListener):int[]");
    }

    private int[] getRetainedSetMultiThreaded(int[] iArr, int i, IProgressListener iProgressListener) throws SnapshotException {
        if (iArr.length == 0) {
            return new int[0];
        }
        if (iArr.length == 1) {
            return getSingleObjectRetainedSet(iArr[0]);
        }
        int numberOfObjects = this.snapshotInfo.getNumberOfObjects();
        if (iProgressListener == null) {
            iProgressListener = new VoidProgressListener();
        }
        boolean[] zArr = new boolean[numberOfObjects];
        for (int i2 : iArr) {
            zArr[i2] = true;
        }
        try {
            new ObjectMarker(this.roots.getAllKeys(), zArr, this.indexManager.outbound(), iProgressListener).markMultiThreaded(i);
            for (int i3 : iArr) {
                zArr[i3] = false;
            }
            ArrayIntBig arrayIntBig = new ArrayIntBig();
            for (int i4 = 0; i4 < numberOfObjects; i4++) {
                if (!zArr[i4]) {
                    arrayIntBig.add(i4);
                }
            }
            return arrayIntBig.toArray();
        } catch (InterruptedException e) {
            throw new SnapshotException(e);
        }
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getRetainedSet(int[] iArr, String[] strArr, IProgressListener iProgressListener) {
        if (iArr.length == 0) {
            return new int[0];
        }
        int size = this.indexManager.o2address().size();
        if (iProgressListener == null) {
            iProgressListener = new VoidProgressListener();
        }
        BitField bitField = new BitField(size);
        for (int i : iArr) {
            bitField.set(i);
        }
        if (iProgressListener.isCanceled()) {
            return null;
        }
        BitField bitField2 = new BitField(size);
        int[] iArr2 = new int[size - dfs2(bitField2, bitField, strArr)];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (!bitField2.get(i3)) {
                iArr2[i2] = i3;
                i2++;
            }
        }
        return iArr2;
    }

    private int dfs2(BitField bitField, BitField bitField2, String[] strArr) {
        HashSet hashSet = new HashSet(strArr.length);
        for (String str : strArr) {
            hashSet.add(str);
        }
        IIndexReader.IOne2ManyIndex iOne2ManyIndexOutbound = this.indexManager.outbound();
        IntStack intStack = new IntStack();
        IteratorInt iteratorIntKeys = this.roots.keys();
        int i = 0;
        while (iteratorIntKeys.hasNext()) {
            int next = iteratorIntKeys.next();
            intStack.push(next);
            bitField.set(next);
            i++;
        }
        while (intStack.size() > 0) {
            int iPop = intStack.pop();
            if (bitField2.get(iPop)) {
                for (int i2 : iOne2ManyIndexOutbound.get(iPop)) {
                    IObject object = getObject(iPop);
                    long jMapIdToAddress = mapIdToAddress(i2);
                    for (NamedReference namedReference : object.getOutboundReferences()) {
                        if (!bitField.get(i2) && namedReference.getObjectAddress() == jMapIdToAddress && !hashSet.contains(namedReference.getName())) {
                            intStack.push(i2);
                            bitField.set(i2);
                            i++;
                        }
                    }
                }
            } else {
                for (int i3 : iOne2ManyIndexOutbound.get(iPop)) {
                    if (!bitField.get(i3)) {
                        intStack.push(i3);
                        bitField.set(i3);
                        i++;
                    }
                }
            }
        }
        return i;
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public int[] getRetainedSet(int[] iArr, ExcludedReferencesDescriptor[] excludedReferencesDescriptorArr, IProgressListener iProgressListener) {
        int numberOfObjects = getSnapshotInfo().getNumberOfObjects();
        boolean[] zArr = new boolean[numberOfObjects];
        for (int i : iArr) {
            zArr[i] = true;
        }
        new ObjectMarker(getGCRoots(), zArr, getIndexManager().outbound, new VoidProgressListener()).markSingleThreaded(excludedReferencesDescriptorArr, this);
        for (int i2 : iArr) {
            zArr[i2] = false;
        }
        boolean[] zArr2 = new boolean[numberOfObjects];
        System.arraycopy(zArr, 0, zArr2, 0, numberOfObjects);
        new ObjectMarker(iArr, zArr2, getIndexManager().outbound, new VoidProgressListener()).markSingleThreaded();
        int numberOfObjects2 = getSnapshotInfo().getNumberOfObjects();
        ArrayIntBig arrayIntBig = new ArrayIntBig();
        for (int i3 = 0; i3 < numberOfObjects2; i3++) {
            if (!zArr[i3] && zArr2[i3]) {
                arrayIntBig.add(i3);
            }
        }
        return arrayIntBig.toArray();
    }

    public static SnapshotImpl readFromFile(File file, String str, IProgressListener iProgressListener) throws Throwable {
        FileInputStream fileInputStream;
        iProgressListener.beginTask(Messages.SnapshotImpl_ReopeningParsedHeapDumpFile, 9);
        FileInputStream fileInputStream2 = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("index");
                fileInputStream = new FileInputStream(StringBuilderCache.release(sb));
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                }
                iProgressListener.done();
                throw th;
            }
        } catch (ClassCastException e) {
            e = e;
        } catch (ClassNotFoundException e2) {
            e = e2;
        }
        try {
            iProgressListener.worked(1);
            ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
            String utf = objectInputStream.readUTF();
            if (VERSION.equals(utf)) {
                String utf2 = objectInputStream.readUTF();
                ParserRegistry.Parser parserLookupParser = ParserRegistry.lookupParser(utf2);
                if (parserLookupParser != null) {
                    iProgressListener.worked(1);
                    IObjectReader objectReader = parserLookupParser.getObjectReader();
                    XSnapshotInfo xSnapshotInfo = (XSnapshotInfo) objectInputStream.readObject();
                    xSnapshotInfo.setProperty("$heapFormat", parserLookupParser.getId());
                    HashMapIntObject hashMapIntObject = (HashMapIntObject) objectInputStream.readObject();
                    if (!iProgressListener.isCanceled()) {
                        HashMapIntObject hashMapIntObject2 = (HashMapIntObject) objectInputStream.readObject();
                        HashMapIntObject hashMapIntObject3 = (HashMapIntObject) objectInputStream.readObject();
                        iProgressListener.worked(1);
                        if (!iProgressListener.isCanceled()) {
                            HashMapIntObject hashMapIntObject4 = (HashMapIntObject) objectInputStream.readObject();
                            BitField bitField = (BitField) objectInputStream.readObject();
                            iProgressListener.worked(3);
                            xSnapshotInfo.setPrefix(str);
                            xSnapshotInfo.setPath(file.getAbsolutePath());
                            IndexManager indexManager = new IndexManager();
                            indexManager.init(str);
                            SnapshotImpl snapshotImpl = new SnapshotImpl(xSnapshotInfo, objectReader, hashMapIntObject, hashMapIntObject2, hashMapIntObject3, hashMapIntObject4, bitField, indexManager);
                            iProgressListener.worked(3);
                            fileInputStream.close();
                            iProgressListener.done();
                            return snapshotImpl;
                        }
                        throw new IProgressListener.OperationCanceledException();
                    }
                    throw new IProgressListener.OperationCanceledException();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(Messages.SnapshotImpl_Error_ParserNotFound);
                sb2.append(utf2);
                throw new IOException(StringBuilderCache.release(sb2));
            }
            throw new IOException(MessageUtil.format(Messages.SnapshotImpl_Error_UnknownVersion, utf));
        } catch (ClassCastException e3) {
            e = e3;
            IOException iOException = new IOException(e.getMessage());
            iOException.initCause(e);
            throw iOException;
        } catch (ClassNotFoundException e4) {
            e = e4;
            IOException iOException2 = new IOException(e.getMessage());
            iOException2.initCause(e);
            throw iOException2;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            fileInputStream2.close();
            iProgressListener.done();
            throw th;
        }
    }

    @Override // org.eclipse.mat.snapshot.ISnapshot
    public DominatorsSummary getDominatorsOf(int[] iArr, Pattern pattern, IProgressListener iProgressListener) throws SnapshotException {
        int i;
        ClassImpl classImpl;
        String name;
        int classLoaderId;
        IProgressListener voidProgressListener = iProgressListener;
        if (isDominatorTreeCalculated()) {
            if (voidProgressListener == null) {
                voidProgressListener = new VoidProgressListener();
            }
            IIndexReader.IOne2OneIndex iOne2OneIndexDominator = this.indexManager.dominator();
            IIndexReader.IOne2OneIndex iOne2OneIndexO2class = this.indexManager.o2class();
            SetInt setInt = new SetInt();
            SetInt setInt2 = new SetInt();
            voidProgressListener.beginTask(Messages.SnapshotImpl_RetrievingDominators, iArr.length / 10);
            HashMap map = new HashMap();
            for (int i2 = 0; i2 < iArr.length; i2++) {
                int i3 = iArr[i2];
                int i4 = iOne2OneIndexDominator.get(i3) - 2;
                if (i4 == -1) {
                    name = "<ROOT>";
                    i = -1;
                    classImpl = null;
                } else {
                    i = iOne2OneIndexO2class.get(i4);
                    classImpl = this.classCache.get(i);
                    name = classImpl.getName();
                }
                if (pattern != null && i4 >= 0) {
                    while (!voidProgressListener.isCanceled()) {
                        if (setInt.contains(i)) {
                            i4 = iOne2OneIndexDominator.get(i4) - 2;
                            if (i4 == -1) {
                                name = "<ROOT>";
                                classImpl = null;
                                i = -1;
                            } else {
                                i = iOne2OneIndexO2class.get(i4);
                                classImpl = this.classCache.get(i);
                                name = classImpl.getName();
                            }
                        } else if (!setInt2.contains(i)) {
                            if (pattern.matcher(name).matches() && i4 >= 0) {
                                setInt.add(i);
                            } else {
                                setInt2.add(i);
                            }
                        }
                    }
                    throw new IProgressListener.OperationCanceledException();
                }
                DominatorsSummary.ClassDominatorRecord classDominatorRecord = (DominatorsSummary.ClassDominatorRecord) map.get(classImpl);
                if (classDominatorRecord == null) {
                    classDominatorRecord = new DominatorsSummary.ClassDominatorRecord();
                    map.put(classImpl, classDominatorRecord);
                    classDominatorRecord.setClassName(name);
                    classDominatorRecord.setClassId(i);
                    if (i4 != -1 && classImpl != null) {
                        classLoaderId = classImpl.getClassLoaderId();
                    } else {
                        classLoaderId = -1;
                    }
                    classDominatorRecord.setClassloaderId(classLoaderId);
                }
                if (classDominatorRecord.addDominator(i4) && i4 != -1) {
                    classDominatorRecord.addDominatorNetSize(getHeapSize(i4));
                }
                if (classDominatorRecord.addDominated(i3)) {
                    classDominatorRecord.addDominatedNetSize(getHeapSize(i3));
                }
                if (i2 % 10 == 0) {
                    if (!voidProgressListener.isCanceled()) {
                        voidProgressListener.worked(1);
                    } else {
                        throw new IProgressListener.OperationCanceledException();
                    }
                }
            }
            DominatorsSummary.ClassDominatorRecord[] classDominatorRecordArr = (DominatorsSummary.ClassDominatorRecord[]) map.values().toArray(new DominatorsSummary.ClassDominatorRecord[0]);
            voidProgressListener.done();
            return new DominatorsSummary(classDominatorRecordArr, this);
        }
        throw new SnapshotException(Messages.SnapshotImpl_Error_DomTreeNotAvailable);
    }

    public SnapshotImpl(XSnapshotInfo xSnapshotInfo, IObjectReader iObjectReader, HashMapIntObject<ClassImpl> hashMapIntObject, HashMapIntObject<XGCRootInfo[]> hashMapIntObject2, HashMapIntObject<HashMapIntObject<XGCRootInfo[]>> hashMapIntObject3, HashMapIntObject<String> hashMapIntObject4, BitField bitField, IndexManager indexManager) {
        boolean z;
        this.snapshotInfo = xSnapshotInfo;
        this.heapObjectReader = iObjectReader;
        this.classCache = hashMapIntObject;
        this.roots = hashMapIntObject2;
        this.rootsPerThread = hashMapIntObject3;
        this.loaderLabels = hashMapIntObject4;
        this.arrayObjects = bitField;
        this.indexManager = indexManager;
        this.retainedSizeCache = new RetainedSizeCache(xSnapshotInfo);
        this.classCacheByName = new HashMap(this.classCache.size());
        Iterator<ClassImpl> itValues = this.classCache.values();
        while (itValues.hasNext()) {
            ClassImpl next = itValues.next();
            next.setSnapshot(this);
            List<IClass> arrayList = this.classCacheByName.get(next.getName());
            if (arrayList == null) {
                Map<String, List<IClass>> map = this.classCacheByName;
                String name = next.getName();
                arrayList = new ArrayList<>();
                map.put(name, arrayList);
            }
            arrayList.add(next);
        }
        if (indexManager.dominated() != null && indexManager.o2retained() != null && indexManager.dominator() != null) {
            z = true;
        } else {
            z = false;
        }
        this.dominatorTreeCalculated = z;
        this.objectCache = new HeapObjectCache(1000);
        this.heapObjectReader.open(this);
    }

    public static SnapshotImpl create(XSnapshotInfo xSnapshotInfo, String str, IObjectReader iObjectReader, HashMapIntObject<ClassImpl> hashMapIntObject, HashMapIntObject<XGCRootInfo[]> hashMapIntObject2, HashMapIntObject<HashMapIntObject<XGCRootInfo[]>> hashMapIntObject3, BitField bitField, IndexManager indexManager, IProgressListener iProgressListener) throws Throwable {
        ObjectOutputStream objectOutputStream;
        SnapshotImpl snapshotImpl = new SnapshotImpl(xSnapshotInfo, iObjectReader, hashMapIntObject, hashMapIntObject2, hashMapIntObject3, null, bitField, indexManager);
        snapshotImpl.calculateLoaderLabels();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(xSnapshotInfo.getPrefix());
        sb.append("index");
        FileOutputStream fileOutputStream = new FileOutputStream(StringBuilderCache.release(sb));
        try {
            objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
        } catch (Throwable th) {
            th = th;
        }
        try {
            objectOutputStream.writeUTF(VERSION);
            objectOutputStream.writeUTF(str);
            objectOutputStream.writeObject(snapshotImpl.snapshotInfo);
            objectOutputStream.writeObject(snapshotImpl.classCache);
            if (!iProgressListener.isCanceled()) {
                objectOutputStream.writeObject(snapshotImpl.roots);
                objectOutputStream.writeObject(snapshotImpl.rootsPerThread);
                if (!iProgressListener.isCanceled()) {
                    objectOutputStream.writeObject(snapshotImpl.loaderLabels);
                    objectOutputStream.writeObject(snapshotImpl.arrayObjects);
                    objectOutputStream.close();
                    fileOutputStream.close();
                    return snapshotImpl;
                }
                throw new IProgressListener.OperationCanceledException();
            }
            throw new IProgressListener.OperationCanceledException();
        } finally {
            th = th;
            if (fileOutputStream == null) {
            }
            fileOutputStream.close();
            throw th;
        }
    }
}
