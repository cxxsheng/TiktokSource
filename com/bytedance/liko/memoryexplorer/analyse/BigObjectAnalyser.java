package com.bytedance.liko.memoryexplorer.analyse;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTraceTracker;
import com.bytedance.liko.memoryexplorer.assemble.BigObjectAssembler;
import com.bytedance.liko.memoryexplorer.assemble.IAssembler;
import com.bytedance.liko.memoryexplorer.report.BigObjectReporter;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.util.FormatUtils;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.snapshot.model.NamedReference;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class BigObjectAnalyser implements HprofAnalyser {
    public List<String> cacheObjectIds = new ArrayList();
    public String[] excludes = {"java.lang.Object[]", "java.lang.ref.FinalizerReference"};
    public List<String> excludesList = Arrays.asList(this.excludes);
    public final BigObjectAssembler mBigObjectAssembler;
    public MemoryConfig mMemoryConfig;

    @Override // com.bytedance.liko.memoryexplorer.analyse.HprofAnalyser
    public void analysis(ISnapshot iSnapshot, IProgressListener iProgressListener) {
        try {
            Collection<IClass> classes = iSnapshot.getClasses();
            if (classes != null && classes.size() != 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<IClass> it = classes.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    IClass next = it.next();
                    if ((next instanceof ClassImpl) && (!next.getName().contains("$") || (!next.getName().startsWith("java") && !next.getName().startsWith("android")))) {
                        if (!next.getName().startsWith("org.eclipse.mat") && (!this.mMemoryConfig.bigObjectFilterSystem || (!next.getName().startsWith("java.util") && !next.getName().endsWith("[]")))) {
                            for (int i : ((ClassImpl) next).getObjectIds()) {
                                IObject object = iSnapshot.getObject(i);
                                if (object != null && object.getRetainedHeapSize() > Config.DEFAULT_MAX_FILE_LENGTH && !this.excludesList.contains(object.getClazz().getName()) && !object.getClazz().getName().startsWith("org.eclipse.mat")) {
                                    arrayList.add(object);
                                }
                            }
                        }
                    }
                }
                Collections.sort(arrayList, new Comparator<IObject>() { // from class: com.bytedance.liko.memoryexplorer.analyse.BigObjectAnalyser.1
                    @Override // java.util.Comparator
                    public int compare(IObject iObject, IObject iObject2) {
                        return (int) (iObject2.getRetainedHeapSize() - iObject.getRetainedHeapSize());
                    }
                });
                if (arrayList.size() > 1) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        IObject iObject = (IObject) it2.next();
                        IObject object2 = iObject;
                        while (true) {
                            try {
                                object2 = iSnapshot.getObject(iSnapshot.getImmediateDominatorId(object2.getObjectId()));
                                if (object2 != null) {
                                    if (arrayList.contains(object2)) {
                                        arrayList2.add(iObject);
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.BigObjectAnalyser", "ana", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList.remove((IObject) it3.next());
                    }
                }
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    IObject iObject2 = (IObject) it4.next();
                    ExplorerAnalysisResult.ResultBigObjectNode resultBigObjectNode = new ExplorerAnalysisResult.ResultBigObjectNode();
                    List<String> list = this.cacheObjectIds;
                    list.removeAll(list);
                    LeakTrace leakTraceFindMemoryLeak = findMemoryLeak(iSnapshot, iObject2, iObject2.getClazz().getName());
                    if (leakTraceFindMemoryLeak != null) {
                        ExplorerAnalysisResult.ObjectRefs objectRefs = resultBigObjectNode.object_ref;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("0x");
                        sb.append(Integer.toHexString((int) iObject2.getObjectAddress()));
                        objectRefs.objectId = StringBuilderCache.release(sb);
                        resultBigObjectNode.object_ref.shallow_heap_size = iObject2.getUsedHeapSize() / 1024.0f;
                        resultBigObjectNode.object_ref.retained_heap_size = iObject2.getRetainedHeapSize() / 1024.0f;
                        resultBigObjectNode.object_ref.ref_name = iObject2.getClazz().getName();
                        this.cacheObjectIds.add(resultBigObjectNode.object_ref.objectId);
                        if (this.mMemoryConfig.supportBigObjectAnalysis) {
                            Logger.i("start auto BigObjectAnalyser", new Object[0]);
                            findOutboundReferences(resultBigObjectNode.object_ref, iObject2, this.mMemoryConfig.bigObjectLatitude);
                        }
                        this.mBigObjectAssembler.onAssemble(new LeakInfo(leakTraceFindMemoryLeak, resultBigObjectNode));
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lik1.mem2.analyse.BigObjectAnalyser", "ana", "java/lang/Exception", ProfileManager.VERSION);
            System.out.println("BigObjectAnalyser's SnapshotException ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public BigObjectAnalyser(MemoryConfig memoryConfig, IAssembler iAssembler, ExplorerAnalysisResult explorerAnalysisResult) {
        this.mMemoryConfig = memoryConfig;
        this.mBigObjectAssembler = new BigObjectAssembler(iAssembler, new BigObjectReporter(explorerAnalysisResult), memoryConfig.packageName);
    }

    private LeakTrace findMemoryLeak(ISnapshot iSnapshot, IObject iObject, String str) {
        LeakTrace leakTraceFindLeakTrace = new LeakTraceTracker().findLeakTrace(iSnapshot, iObject, this.mMemoryConfig.excludedRefs);
        if (leakTraceFindLeakTrace == null || leakTraceFindLeakTrace.elements.size() <= 1 || str.startsWith("android.graphics") || this.excludesList.contains(str)) {
            return null;
        }
        String str2 = leakTraceFindLeakTrace.format(false);
        if (("byte[]".equals(str) && str2.contains("android.graphics.Bitmap.mBuffer")) || str2.startsWith("org.eclipse.mat")) {
            return null;
        }
        return leakTraceFindLeakTrace;
    }

    private void findOutboundReferences(ExplorerAnalysisResult.ObjectRefs objectRefs, IObject iObject, int i) {
        List<NamedReference> outboundReferences = iObject.getOutboundReferences();
        if (i > 0 && !outboundReferences.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (NamedReference namedReference : outboundReferences) {
                try {
                    if (!"java.lang.Class".equals(namedReference.getObject().getClazz().getName()) && namedReference.getObject().getRetainedHeapSize() > 512000) {
                        List<String> list = this.cacheObjectIds;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("0x");
                        sb.append(Integer.toHexString((int) namedReference.getObject().getObjectAddress()));
                        if (!list.contains(StringBuilderCache.release(sb))) {
                            arrayList.add(namedReference);
                        }
                    }
                } catch (SnapshotException e) {
                    CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.BigObjectAnalyser", "findOutboundReferences", "org/eclipse/mat/SnapshotException", ProfileManager.VERSION);
                    Logger.i("findOutOutboundReferences SnapshotException:%s", e.toString());
                }
            }
            Collections.sort(arrayList, new Comparator<NamedReference>() { // from class: com.bytedance.liko.memoryexplorer.analyse.BigObjectAnalyser.2
                @Override // java.util.Comparator
                public int compare(NamedReference namedReference2, NamedReference namedReference3) {
                    try {
                        return (int) (namedReference3.getObject().getRetainedHeapSize() - namedReference2.getObject().getRetainedHeapSize());
                    } catch (SnapshotException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.lik1.mem2.analyse.BigObjectAnalyser$2", "com13", "org/eclipse/mat/SnapshotException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return 1;
                    }
                }
            });
            int size = 10;
            if (arrayList.size() <= 10) {
                size = arrayList.size();
            }
            for (NamedReference namedReference2 : arrayList.subList(0, size)) {
                try {
                    ExplorerAnalysisResult.ObjectRefs objectRefs2 = new ExplorerAnalysisResult.ObjectRefs();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("0x");
                    sb2.append(Integer.toHexString((int) namedReference2.getObject().getObjectAddress()));
                    String strRelease = StringBuilderCache.release(sb2);
                    objectRefs2.objectId = strRelease;
                    this.cacheObjectIds.add(strRelease);
                    objectRefs2.shallow_heap_size = FormatUtils.getUsedHeapSizeKB(namedReference2.getObject().getUsedHeapSize());
                    objectRefs2.retained_heap_size = namedReference2.getObject().getRetainedHeapSize() / 1024;
                    objectRefs2.ref_name = namedReference2.getObject().getClazz().getName();
                    objectRefs2.ref_class = String.format("%s.%s", objectRefs.ref_name, namedReference2.getName());
                    objectRefs.object_refs.add(objectRefs2);
                    findOutboundReferences(objectRefs2, namedReference2.getObject(), i - 1);
                } catch (SnapshotException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lik1.mem2.analyse.BigObjectAnalyser", "findOutboundReferences", "org/eclipse/mat/SnapshotException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
    }
}
