package com.bytedance.liko.memoryexplorer.analyse;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.liko.memoryexplorer.assemble.IAssembler;
import com.bytedance.liko.memoryexplorer.assemble.ObjectInstanceAssembler;
import com.bytedance.liko.memoryexplorer.report.ObjectInstanceReporter;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.MultiplePathsFromGCRootsRecord;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class ObjectInstanceAnalyser implements HprofAnalyser {
    public String[] excludes = {"java.lang.Object[]", "java.lang.ref.FinalizerReference"};
    public List<String> excludesList = Arrays.asList(this.excludes);
    public final ObjectInstanceAssembler mInstanceAssembler;
    public MemoryConfig mMemoryConfig;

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

    @Override // com.bytedance.liko.memoryexplorer.analyse.HprofAnalyser
    public void analysis(ISnapshot iSnapshot, IProgressListener iProgressListener) {
        try {
            Collection<IClass> classes = iSnapshot.getClasses();
            if (classes != null && classes.size() != 0) {
                ArrayList arrayList = new ArrayList();
                Map<IClass, Set<String>> mapBuildClassExcludeMap = buildClassExcludeMap(iSnapshot, this.mMemoryConfig.excludedRefs.excludeFieldMap);
                for (IClass iClass : classes) {
                    if ((iClass instanceof ClassImpl) && !"java.lang.ref.FinalizerReference".equals(iClass.getName()) && !iClass.getName().startsWith("org.eclipse.mat") && !"sun.misc.Cleaner".equals(iClass.getName()) && (!this.mMemoryConfig.objectInstanceFilterSystem || (!iClass.getName().startsWith("java") && !iClass.getName().endsWith("[]")))) {
                        ExplorerAnalysisResult.ResultClassNode resultClassNode = new ExplorerAnalysisResult.ResultClassNode();
                        ClassImpl classImpl = (ClassImpl) iClass;
                        int[] objectIds = classImpl.getObjectIds();
                        long retainedHeapSize = 0;
                        for (int i : objectIds) {
                            retainedHeapSize += iSnapshot.getObject(i).getRetainedHeapSize();
                        }
                        if (objectIds.length > 500 && retainedHeapSize > 2097152 && retainedHeapSize < 524288000) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("----");
                            sb.append(iClass.getName());
                            sb.append("----instance_count:");
                            sb.append(objectIds.length);
                            Logger.i(StringBuilderCache.release(sb), new Object[0]);
                            if (this.mMemoryConfig.supportObjectInstanceAnalysis) {
                                Logger.i("start auto ObjectInstanceAnalyser", new Object[0]);
                                findMultiplePathsFromGCRootsRecord(resultClassNode.instance_traces, iSnapshot.getMultiplePathsFromGCRoots(objectIds, mapBuildClassExcludeMap).getPathsByGCRoot(iProgressListener), objectIds.length, iSnapshot, this.mMemoryConfig.objectInstanceLatitude, iProgressListener);
                            }
                            resultClassNode.retained_heap_size = retainedHeapSize / 1024.0f;
                            resultClassNode.object_class = classImpl.getName();
                            resultClassNode.instance_count = classImpl.getNumberOfObjects();
                            resultClassNode.objectId = "0x" + Integer.toHexString((int) classImpl.getObjectAddress());
                            arrayList.add(resultClassNode);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.mInstanceAssembler.onAssemble((ExplorerAnalysisResult.ResultClassNode) it.next());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.ObjectInstanceAnalyser", "ana", "java/lang/Exception", ProfileManager.VERSION);
            System.out.println("ObjectInstanceAnalyser's SnapshotException ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public ObjectInstanceAnalyser(MemoryConfig memoryConfig, IAssembler iAssembler, ExplorerAnalysisResult explorerAnalysisResult) {
        this.mMemoryConfig = memoryConfig;
        this.mInstanceAssembler = new ObjectInstanceAssembler(iAssembler, new ObjectInstanceReporter(explorerAnalysisResult), memoryConfig.packageName);
    }

    private void findMultiplePathsFromGCRootsRecord(List<ExplorerAnalysisResult.InstanceTraces> list, MultiplePathsFromGCRootsRecord[] multiplePathsFromGCRootsRecordArr, int i, ISnapshot iSnapshot, int i2, IProgressListener iProgressListener) {
        ISnapshot iSnapshot2;
        if (i2 > 0) {
            for (MultiplePathsFromGCRootsRecord multiplePathsFromGCRootsRecord : multiplePathsFromGCRootsRecordArr) {
                int count = multiplePathsFromGCRootsRecord.getCount();
                if (count > i / 20) {
                    ExplorerAnalysisResult.InstanceTraces instanceTraces = new ExplorerAnalysisResult.InstanceTraces();
                    instanceTraces.instance_count = count;
                    try {
                        iSnapshot2 = iSnapshot;
                    } catch (SnapshotException e) {
                        e = e;
                    }
                    try {
                        IObject object = iSnapshot2.getObject(multiplePathsFromGCRootsRecord.getObjectId());
                        instanceTraces.retained_heap_size = object.getRetainedHeapSize() / 1024.0f;
                        instanceTraces.object_class = object.getClazz().getName();
                        instanceTraces.shallow_heap_size = object.getUsedHeapSize() / 1024.0f;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("0x");
                        sb.append(Integer.toHexString((int) object.getObjectAddress()));
                        instanceTraces.objectId = StringBuilderCache.release(sb);
                    } catch (SnapshotException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.ObjectInstanceAnalyser", "findMultiplePathsFromGCRootsRecord", "org/eclipse/mat/SnapshotException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        list.add(instanceTraces);
                        findMultiplePathsFromGCRootsRecord(instanceTraces.instance_traces, multiplePathsFromGCRootsRecord.nextLevel(), i, iSnapshot2, i2 - 1, iProgressListener);
                    }
                    list.add(instanceTraces);
                    findMultiplePathsFromGCRootsRecord(instanceTraces.instance_traces, multiplePathsFromGCRootsRecord.nextLevel(), i, iSnapshot2, i2 - 1, iProgressListener);
                }
            }
        }
    }
}
