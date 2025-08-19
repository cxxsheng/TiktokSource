package com.bytedance.liko.memoryexplorer.analyse;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTraceTracker;
import com.bytedance.liko.memoryexplorer.assemble.IAssembler;
import com.bytedance.liko.memoryexplorer.assemble.LeakAssembler;
import com.bytedance.liko.memoryexplorer.report.LeakReporter;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.util.CollectionsUtil;
import com.bytedance.liko.memoryexplorer.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import org.eclipse.mat.parser.model.InstanceImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class LeakAnalyser implements HprofAnalyser {
    public final MemoryConfig mAnalysisConfig;
    public final LeakAssembler mLeakReport;

    private boolean isFragment(String str) {
        if (!"android.app.Fragment".equals(str) && !"androidx.fragment.app.Fragment".equals(str)) {
            return false;
        }
        return true;
    }

    private boolean canIgnore(LeakTrace leakTrace, String str) {
        if (leakTrace == null) {
            return true;
        }
        String str2 = leakTrace.format(false);
        if ("androidx.fragment.app.Fragment".equals(str)) {
            if (str2.contains("androidx.fragment.app.FragmentManagerImpl.mAdded") || str2.contains("Activity")) {
                return true;
            }
            return false;
        }
        if (!"android.app.Fragment".equals(str)) {
            return false;
        }
        if (str2.contains("android.app.FragmentManagerImpl.mAdded") || str2.contains("Activity")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.liko.memoryexplorer.analyse.HprofAnalyser
    public void analysis(ISnapshot iSnapshot, IProgressListener iProgressListener) {
        boolean z;
        Field field;
        try {
            try {
                Collection<IClass> classesByName = iSnapshot.getClassesByName("com.facebook.common.references.SharedReference", true);
                if (classesByName != null) {
                    Iterator<IClass> it = classesByName.iterator();
                    while (it.hasNext()) {
                        for (int i : it.next().getObjectIds()) {
                            Field field2 = ((InstanceImpl) iSnapshot.getObject(i)).getField("mRefCount");
                            if (field2 != null) {
                                int iIntValue = ((Integer) field2.getValue()).intValue();
                                PrintStream printStream = System.out;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("mRefCount ");
                                sb.append(iIntValue);
                                printStream.println(StringBuilderCache.release(sb));
                            }
                        }
                    }
                }
                for (String str : this.mAnalysisConfig.detectedClasses) {
                    Collection<IClass> classesByName2 = iSnapshot.getClassesByName(str, true);
                    if (!CollectionsUtil.isEmpty(classesByName2)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<IClass> it2 = classesByName2.iterator();
                        while (it2.hasNext()) {
                            for (int i2 : it2.next().getObjectIds()) {
                                arrayList.add(iSnapshot.getObject(i2));
                            }
                        }
                        Collections.sort(arrayList, new Comparator<IObject>() { // from class: com.bytedance.liko.memoryexplorer.analyse.LeakAnalyser.1
                            @Override // java.util.Comparator
                            public int compare(IObject iObject, IObject iObject2) {
                                return (int) (iObject2.getRetainedHeapSize() - iObject.getRetainedHeapSize());
                            }
                        });
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            IObject iObject = (IObject) it3.next();
                            if ("android.app.Activity".equals(str) && (iObject instanceof InstanceImpl) && (field = ((InstanceImpl) iObject).getField("mDestroyed")) != null && !((Boolean) field.getValue()).booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (isFragment(str) && (iObject instanceof InstanceImpl)) {
                                Field field3 = ((InstanceImpl) iObject).getField("mCalled");
                                if (field3 != null && !((Boolean) field3.getValue()).booleanValue()) {
                                    z = false;
                                }
                                Field field4 = ((InstanceImpl) iObject).getField("mState");
                                if (field4 != null && ((Integer) field4.getValue()).intValue() != 0) {
                                    z = false;
                                }
                                Field field5 = ((InstanceImpl) iObject).getField("mChildFragmentManager");
                                if (field5 == null || field5.getValue() == null) {
                                }
                            }
                            if (z) {
                                try {
                                    findMemoryLeak(iSnapshot, iObject, str);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.analyse.LeakAnalyser", "ana", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(e.toString());
                                    sb2.append(" className:");
                                    sb2.append(iObject.getClazz().getName());
                                    Logger.i("findMemoryLeak() exception %s", StringBuilderCache.release(sb2));
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lik1.mem2.analyse.LeakAnalyser", "ana", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                Logger.i("LeakAnalyser exception %s", e2.toString());
            }
        } finally {
            this.mLeakReport.onFinish();
        }
    }

    public LeakAnalyser(MemoryConfig memoryConfig, IAssembler iAssembler, ExplorerAnalysisResult explorerAnalysisResult) {
        this.mAnalysisConfig = memoryConfig;
        this.mLeakReport = new LeakAssembler(iAssembler, new LeakReporter(explorerAnalysisResult), memoryConfig.packageName);
    }

    private void findMemoryLeak(ISnapshot iSnapshot, IObject iObject, String str) {
        LeakTrace leakTraceFindLeakTrace = new LeakTraceTracker().findLeakTrace(iSnapshot, iObject, this.mAnalysisConfig.excludedRefs);
        Logger.i("LeakAnalyser LeakTrace %s", leakTraceFindLeakTrace.format(false));
        if (canIgnore(leakTraceFindLeakTrace, str)) {
            return;
        }
        this.mLeakReport.onAssemble(leakTraceFindLeakTrace);
    }
}
