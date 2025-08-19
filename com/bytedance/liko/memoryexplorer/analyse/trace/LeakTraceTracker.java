package com.bytedance.liko.memoryexplorer.analyse.trace;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTraceElement;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.eclipse.mat.snapshot.IPathsFromGCRootsComputer;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.PathsFromGCRootsTree;
import org.eclipse.mat.snapshot.model.IArray;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.snapshot.model.NamedReference;
import org.eclipse.mat.snapshot.model.PrettyPrinter;
import org.eclipse.mat.snapshot.model.ThreadToLocalReference;

/* loaded from: classes49.dex */
public class LeakTraceTracker {
    private String getThreadName(IObject iObject) {
        return PrettyPrinter.objectAsString((IObject) iObject.resolveValue("name"), UserPublishActiveness.INVALID_VALUE);
    }

    public static Map<IClass, Set<String>> buildClassExcludeMap(ISnapshot iSnapshot, Map<String, Set<String>> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Set<String>> entry : map.entrySet()) {
            Collection<IClass> classesByName = iSnapshot.getClassesByName(entry.getKey(), false);
            if (classesByName != null && classesByName.size() == 1) {
                linkedHashMap.put(classesByName.iterator().next(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    private PathsFromGCRootsTree shortestPathToGcRoots(ISnapshot iSnapshot, IObject iObject, ExcludedRefs excludedRefs) {
        return shortestValidPath(iSnapshot, iSnapshot.getPathsFromGCRoots(iObject.getObjectId(), buildClassExcludeMap(iSnapshot, excludedRefs.excludeFieldMap)), excludedRefs);
    }

    private PathsFromGCRootsTree shortestValidPath(ISnapshot iSnapshot, IPathsFromGCRootsComputer iPathsFromGCRootsComputer, ExcludedRefs excludedRefs) {
        PathsFromGCRootsTree tree;
        Map<IClass, Set<String>> mapBuildClassExcludeMap = buildClassExcludeMap(iSnapshot, excludedRefs.excludeStaticFieldMap);
        do {
            int[] nextShortestPath = iPathsFromGCRootsComputer.getNextShortestPath();
            if (nextShortestPath != null) {
                tree = iPathsFromGCRootsComputer.getTree(Collections.singletonList(nextShortestPath));
            } else {
                return null;
            }
        } while (!validPath(iSnapshot, tree, mapBuildClassExcludeMap, excludedRefs));
        return tree;
    }

    private LeakTrace buildLeakTrace(ISnapshot iSnapshot, PathsFromGCRootsTree pathsFromGCRootsTree, ExcludedRefs excludedRefs) {
        ArrayList arrayList = new ArrayList();
        IObject iObject = null;
        while (pathsFromGCRootsTree != null) {
            IObject object = iSnapshot.getObject(pathsFromGCRootsTree.getOwnId());
            arrayList.add(0, buildLeakElement(iObject, object, excludedRefs));
            int[] objectIds = pathsFromGCRootsTree.getObjectIds();
            if (objectIds.length <= 0) {
                break;
            }
            pathsFromGCRootsTree = pathsFromGCRootsTree.getBranch(objectIds[0]);
            iObject = object;
        }
        return new LeakTrace(arrayList);
    }

    private NamedReference findChildInParent(IObject iObject, IObject iObject2, ExcludedRefs excludedRefs) {
        if (iObject == null) {
            return null;
        }
        Set<String> set = excludedRefs.excludeFieldMap.get(iObject2.getClazz());
        try {
            for (NamedReference namedReference : iObject2.getOutboundReferences()) {
                if (namedReference.getObjectId() == iObject.getObjectId() && (set == null || !set.contains(namedReference.getName()))) {
                    return namedReference;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.tra2.LeakTraceTracker", "findChildInParent", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i("findChildInParent Exception:%s", e.toString());
        }
        return null;
    }

    public LeakTrace findLeakTrace(ISnapshot iSnapshot, IObject iObject, ExcludedRefs excludedRefs) {
        PathsFromGCRootsTree pathsFromGCRootsTreeShortestPathToGcRoots = shortestPathToGcRoots(iSnapshot, iObject, excludedRefs);
        if (pathsFromGCRootsTreeShortestPathToGcRoots == null) {
            return null;
        }
        LeakTrace leakTraceBuildLeakTrace = buildLeakTrace(iSnapshot, pathsFromGCRootsTreeShortestPathToGcRoots, excludedRefs);
        if (leakTraceBuildLeakTrace.getLeakedElement() != null && !leakTraceBuildLeakTrace.isEmpty()) {
            leakTraceBuildLeakTrace.getLeakedElement().retainedHeapSize = iObject.getRetainedHeapSize();
            leakTraceBuildLeakTrace.getLeakedElement().getUsedHeapSize = iObject.getUsedHeapSize();
            LeakTraceElement leakedElement = leakTraceBuildLeakTrace.getLeakedElement();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0x");
            sb.append(Integer.toHexString((int) iObject.getObjectAddress()));
            leakedElement.objectId = StringBuilderCache.release(sb);
            LeakTraceElement leakedElement2 = leakTraceBuildLeakTrace.getLeakedElement();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("0x");
            sb2.append(Long.toHexString(iSnapshot.mapIdToAddress(iObject.getObjectId())));
            leakedElement2.address = StringBuilderCache.release(sb2);
        }
        return leakTraceBuildLeakTrace;
    }

    private LeakTraceElement buildLeakElement(IObject iObject, IObject iObject2, ExcludedRefs excludedRefs) {
        String name;
        LeakTraceElement.Type type;
        String name2;
        LeakTraceElement.Holder holder;
        NamedReference namedReferenceFindChildInParent = findChildInParent(iObject, iObject2, excludedRefs);
        String strRelease = null;
        if (namedReferenceFindChildInParent != null) {
            name = namedReferenceFindChildInParent.getName();
            if (iObject2 instanceof IClass) {
                type = LeakTraceElement.Type.STATIC_FIELD;
            } else if (namedReferenceFindChildInParent instanceof ThreadToLocalReference) {
                type = LeakTraceElement.Type.LOCAL;
            } else {
                type = LeakTraceElement.Type.INSTANCE_FIELD;
            }
        } else {
            name = null;
            type = null;
        }
        if (iObject2 instanceof IClass) {
            holder = LeakTraceElement.Holder.CLASS;
            name2 = ((IClass) iObject2).getName();
        } else if (iObject2 instanceof IArray) {
            holder = LeakTraceElement.Holder.ARRAY;
            name2 = iObject2.getClazz().getName();
        } else {
            IClass clazz = iObject2.getClazz();
            name2 = clazz.getName();
            if (clazz.doesExtend(Thread.class.getName())) {
                holder = LeakTraceElement.Holder.THREAD;
                String threadName = getThreadName(iObject2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("(named '");
                sb.append(threadName);
                sb.append("')");
                strRelease = StringBuilderCache.release(sb);
            } else if (name2.matches("^.+\\$\\d+$")) {
                String name3 = clazz.getSuperClass().getName();
                if (Object.class.getName().equals(name3)) {
                    holder = LeakTraceElement.Holder.OBJECT;
                    try {
                        Class<?> cls = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(clazz.getName()).getInterfaces()[0];
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("(anonymous class implements ");
                        sb2.append(cls.getName());
                        sb2.append(")");
                        strRelease = StringBuilderCache.release(sb2);
                    } catch (ClassNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.tra2.LeakTraceTracker", "buildLeakElement", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    }
                } else {
                    holder = LeakTraceElement.Holder.OBJECT;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("(anonymous class extends ");
                    sb3.append(name3);
                    sb3.append(")");
                    strRelease = StringBuilderCache.release(sb3);
                }
            } else {
                holder = LeakTraceElement.Holder.OBJECT;
            }
        }
        return new LeakTraceElement(name, type, holder, name2, strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    private LeakTrace buildLeakTrace(ISnapshot iSnapshot, PathsFromGCRootsTree pathsFromGCRootsTree, ExcludedRefs excludedRefs, int i) {
        ArrayList arrayList = new ArrayList();
        IObject iObject = null;
        while (pathsFromGCRootsTree != null) {
            IObject object = iSnapshot.getObject(pathsFromGCRootsTree.getOwnId());
            arrayList.add(0, buildLeakElement(iObject, object, excludedRefs));
            int[] objectIds = pathsFromGCRootsTree.getObjectIds();
            if (objectIds.length > 0) {
                pathsFromGCRootsTree = pathsFromGCRootsTree.getBranch(objectIds[0]);
            } else {
                pathsFromGCRootsTree = null;
            }
            iObject = object;
        }
        int size = arrayList.size();
        ArrayList arrayListSubList = arrayList;
        if (size > i) {
            arrayListSubList = arrayList.subList(0, i);
        }
        return new LeakTrace(arrayListSubList);
    }

    private boolean validPath(ISnapshot iSnapshot, PathsFromGCRootsTree pathsFromGCRootsTree, Map<IClass, Set<String>> map, ExcludedRefs excludedRefs) {
        NamedReference namedReferenceFindChildInParent;
        if (map.isEmpty() && excludedRefs.excludedThreads.isEmpty()) {
            return true;
        }
        IObject iObject = null;
        while (pathsFromGCRootsTree != null) {
            IObject object = iSnapshot.getObject(pathsFromGCRootsTree.getOwnId());
            if (object instanceof IClass) {
                Set<String> set = map.get(object);
                if (set != null && (namedReferenceFindChildInParent = findChildInParent(iObject, object, excludedRefs)) != null && set.contains(namedReferenceFindChildInParent.getName())) {
                    return false;
                }
            } else if (object.getClazz().doesExtend(Thread.class.getName()) && excludedRefs.excludedThreads.contains(getThreadName(object))) {
                return false;
            }
            int[] objectIds = pathsFromGCRootsTree.getObjectIds();
            if (objectIds.length <= 0) {
                break;
            }
            pathsFromGCRootsTree = pathsFromGCRootsTree.getBranch(objectIds[0]);
            iObject = object;
        }
        return true;
    }

    public LeakTrace findLeakTrace(ISnapshot iSnapshot, IObject iObject, ExcludedRefs excludedRefs, int i) {
        PathsFromGCRootsTree pathsFromGCRootsTreeShortestPathToGcRoots = shortestPathToGcRoots(iSnapshot, iObject, excludedRefs);
        if (pathsFromGCRootsTreeShortestPathToGcRoots == null) {
            return null;
        }
        LeakTrace leakTraceBuildLeakTrace = buildLeakTrace(iSnapshot, pathsFromGCRootsTreeShortestPathToGcRoots, excludedRefs, i);
        if (leakTraceBuildLeakTrace.getLeakedElement() != null && !leakTraceBuildLeakTrace.isEmpty()) {
            leakTraceBuildLeakTrace.getLeakedElement().retainedHeapSize = iObject.getRetainedHeapSize();
            leakTraceBuildLeakTrace.getLeakedElement().getUsedHeapSize = iObject.getUsedHeapSize();
            LeakTraceElement leakedElement = leakTraceBuildLeakTrace.getLeakedElement();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0x");
            sb.append(Integer.toHexString((int) iObject.getObjectAddress()));
            leakedElement.objectId = StringBuilderCache.release(sb);
            LeakTraceElement leakedElement2 = leakTraceBuildLeakTrace.getLeakedElement();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("0x");
            sb2.append(Long.toHexString(iSnapshot.mapIdToAddress(iObject.getObjectId())));
            leakedElement2.address = StringBuilderCache.release(sb2);
        }
        return leakTraceBuildLeakTrace;
    }
}
