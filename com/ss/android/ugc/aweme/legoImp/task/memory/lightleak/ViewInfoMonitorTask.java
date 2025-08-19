package com.ss.android.ugc.aweme.legoImp.task.memory.lightleak;

import X.AbstractC1261460ip3;
import X.C1261340ior;
import X.C1261490ip6;
import X.C1261570ipE;
import X.C1262350iqU;
import X.C1901280zT1;
import X.C2272541DqT;
import X.C2272551DqU;
import X.C2332081GAh;
import X.C2372331Hn2;
import X.C2372361Hn5;
import X.C2372381Hn7;
import X.C2372391Hn8;
import X.C969010bDM;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Process;
import android.view.View;
import com.bytedance.common.jato.gc.ActivityLeakCheck;
import com.bytedance.common.jato.gc.FragmentLeakCheck;
import com.bytedance.common.jato.gc.LightLeakObject;
import com.bytedance.common.jato.gc.RefPath;
import com.bytedance.common.jato.view.ViewInfo;
import com.bytedance.common.jato.view.ViewInfoListener;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jarvis.experiencemap.config.impl.ViewConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ab.LeakObjectConfigAB;
import com.ss.android.ugc.aweme.ab.ViewInfoDumpAB;
import com.ss.android.ugc.aweme.ab.ViewLeakReporterAB;
import com.ss.android.ugc.aweme.ab.ViewNumberReporterAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ViewInfoMonitorTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean zBooleanValue;
        boolean z;
        File fileLJ;
        ViewConfig view;
        Application application;
        Lazy lazy = ViewLeakReporterAB.LIZJ;
        boolean zBooleanValue2 = ((Boolean) lazy.getValue()).booleanValue();
        Lazy lazy2 = ViewNumberReporterAB.LIZ;
        if (!((Boolean) lazy.getValue()).booleanValue() && !ViewInfoDumpAB.LIZ()) {
            zBooleanValue = ((Boolean) ViewNumberReporterAB.LIZLLL.getValue()).booleanValue();
        } else {
            zBooleanValue = true;
        }
        boolean z2 = false;
        if (!((Boolean) LeakObjectConfigAB.LIZJ.getValue()).booleanValue() && !zBooleanValue2) {
            z = false;
        } else {
            z = true;
        }
        if (zBooleanValue || zBooleanValue2) {
            z2 = true;
            ViewInfoManager.getInstance().addInfoListener(new ViewInfoListener<ViewInfo>() { // from class: X.1Hmz
                @Override // com.bytedance.common.jato.view.ViewInfoListener
                public final void onViewAttached(View view2, ViewInfo viewInfo) {
                }

                @Override // com.bytedance.common.jato.view.ViewInfoListener
                public final void onViewDestroy(ViewInfo viewInfo) {
                }

                @Override // com.bytedance.common.jato.view.ViewInfoListener
                public final void onViewDetached(View view2, ViewInfo viewInfo) {
                }

                @Override // com.bytedance.common.jato.view.ViewInfoListener
                public final void onViewCreated(View view2, ViewInfo viewInfo) {
                    viewInfo.setScene(C2265801Dfb.LIZ);
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null) {
                        viewInfo.setActivity(topActivity.getClass().getName());
                    }
                }
            });
            if (((Boolean) ViewNumberReporterAB.LJ.getValue()).booleanValue()) {
                ViewInfoManager.getInstance().addInfoListener(new ViewInfoListener<ViewInfo>() { // from class: X.1Hmx
                    @Override // com.bytedance.common.jato.view.ViewInfoListener
                    public final void onViewDestroy(ViewInfo viewInfo) {
                        C2372271Hmw c2372271Hmw;
                        Object extraInfo = viewInfo.getExtraInfo();
                        if (extraInfo != null && (extraInfo instanceof C2372291Hmy) && (c2372271Hmw = ((C2372291Hmy) extraInfo).LIZ) != null) {
                            c2372271Hmw.onViewDestroy(viewInfo);
                        }
                        C2372271Hmw c2372271HmwLIZJ = C2372271Hmw.LIZJ(viewInfo);
                        if (c2372271HmwLIZJ != null) {
                            c2372271HmwLIZJ.onViewDestroy(viewInfo);
                        }
                    }

                    @Override // com.bytedance.common.jato.view.ViewInfoListener
                    public final void onViewAttached(View view2, ViewInfo viewInfo) {
                        C2372271Hmw c2372271HmwLIZ;
                        Object extraInfo = viewInfo.getExtraInfo();
                        if (extraInfo != null && (extraInfo instanceof C2372291Hmy)) {
                            c2372271HmwLIZ = ((C2372291Hmy) extraInfo).LIZ;
                        } else {
                            c2372271HmwLIZ = C2372271Hmw.LIZ(view2);
                        }
                        if (c2372271HmwLIZ != null) {
                            c2372271HmwLIZ.onViewAttached(view2, viewInfo);
                        }
                        C2372271Hmw c2372271HmwLIZJ = C2372271Hmw.LIZJ(viewInfo);
                        if (c2372271HmwLIZJ != null) {
                            c2372271HmwLIZJ.onViewAttached(view2, viewInfo);
                        }
                    }

                    @Override // com.bytedance.common.jato.view.ViewInfoListener
                    public final void onViewCreated(View view2, ViewInfo viewInfo) {
                        C2372291Hmy c2372291Hmy;
                        Object extraInfo = viewInfo.getExtraInfo();
                        if (extraInfo == null) {
                            c2372291Hmy = new C2372291Hmy();
                            viewInfo.setExtraInfo(c2372291Hmy);
                        } else if (!(extraInfo instanceof C2372291Hmy) || (c2372291Hmy = (C2372291Hmy) extraInfo) == null) {
                            return;
                        }
                        C2372271Hmw c2372271HmwLIZ = C2372271Hmw.LIZ(view2);
                        c2372291Hmy.LIZ = c2372271HmwLIZ;
                        C2372271Hmw c2372271HmwLIZJ = C2372271Hmw.LIZJ(viewInfo);
                        if (c2372271HmwLIZJ != null) {
                            c2372271HmwLIZJ.onViewCreated(view2, viewInfo);
                        }
                        c2372271HmwLIZ.onViewCreated(view2, viewInfo);
                    }

                    @Override // com.bytedance.common.jato.view.ViewInfoListener
                    public final void onViewDetached(View view2, ViewInfo viewInfo) {
                        C2372271Hmw c2372271HmwLIZ;
                        Object extraInfo = viewInfo.getExtraInfo();
                        if (extraInfo != null && (extraInfo instanceof C2372291Hmy)) {
                            c2372271HmwLIZ = ((C2372291Hmy) extraInfo).LIZ;
                        } else {
                            c2372271HmwLIZ = C2372271Hmw.LIZ(view2);
                        }
                        if (c2372271HmwLIZ != null) {
                            c2372271HmwLIZ.onViewDetached(view2, viewInfo);
                        }
                        C2372271Hmw c2372271HmwLIZJ = C2372271Hmw.LIZJ(viewInfo);
                        if (c2372271HmwLIZJ != null) {
                            c2372271HmwLIZJ.onViewDetached(view2, viewInfo);
                        }
                    }
                });
            }
            Application application2 = ApplicationHolder.getApplication();
            if (application2 != null) {
                if (C2272551DqU.h == null) {
                    synchronized (C2272551DqU.class) {
                        C2272551DqU.h = new C2272551DqU();
                    }
                }
                C2272551DqU c2272551DqU = C2272551DqU.h;
                c2272551DqU.getClass();
                application2.unregisterActivityLifecycleCallbacks(c2272551DqU);
                application2.registerActivityLifecycleCallbacks(c2272551DqU);
            }
            ViewInfoManager.getInstance().startMonitor();
            if (zBooleanValue && Build.VERSION.SDK_INT >= 26 && Process.is64Bit()) {
                C2372361Hn5 c2372361Hn5 = new C2372361Hn5();
                if (ViewInfoDumpAB.LIZ()) {
                    c2372361Hn5.LJIILLIIL = new C2332081GAh();
                }
                if (zBooleanValue2) {
                    c2372361Hn5.LJIIZILJ = new C969010bDM();
                }
                c2372361Hn5.LJIJJ = new C2272541DqT();
                C1262350iqU.LIZIZ().LIZ(c2372361Hn5);
            }
        }
        if (z) {
            final C2372331Hn2 c2372331Hn2 = (C2372331Hn2) LeakObjectConfigAB.LIZIZ.getValue();
            if (c2372331Hn2.LIZLLL() || z2) {
                LightLeakObject.Config config = new LightLeakObject.Config(ThreadPoolHelper.getIOExecutor(), new LightLeakObject.LeakCallback() { // from class: X.1Hn3
                    public static JSONObject LIZIZ(RefPath.PathNode pathNode) throws JSONException {
                        if (pathNode == null) {
                            return null;
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("name", pathNode.name);
                            ArrayList<RefPath.PathNode> arrayList = pathNode.holders;
                            if (arrayList != null && arrayList.size() > 0) {
                                JSONArray jSONArray = new JSONArray();
                                Iterator<RefPath.PathNode> it = pathNode.holders.iterator();
                                while (it.hasNext()) {
                                    jSONArray.put(LIZIZ(it.next()));
                                }
                                jSONObject.put("next", jSONArray);
                                return jSONObject;
                            }
                            jSONObject.put("gc_type", pathNode.getRootType());
                            return jSONObject;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.LeakReporter", "getStack", "org/json/JSONException", ProfileManager.VERSION);
                            return null;
                        }
                    }

                    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakCallback
                    public final void onLeak(Object obj, LightLeakObject.LeakInfo leakInfo, RefPath.RefPathData refPathData) throws Resources.NotFoundException {
                        try {
                            RigServiceImpl.LIZLLL().reportEvent("prf_leak_object", LIZ(obj, refPathData, leakInfo));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.LeakReporter", "onLeak", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x00b4  */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x00f3  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x0119  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static org.json.JSONObject LIZ(java.lang.Object r12, com.bytedance.common.jato.gc.RefPath.RefPathData r13, com.bytedance.common.jato.gc.LightLeakObject.LeakInfo r14) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
                        /*
                            Method dump skipped, instructions count: 456
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2372341Hn3.LIZ(java.lang.Object, com.bytedance.common.jato.gc.RefPath$RefPathData, com.bytedance.common.jato.gc.LightLeakObject$LeakInfo):org.json.JSONObject");
                    }
                });
                config.setEnable(true);
                config.setFetchPathFork(c2372331Hn2.LJ());
                config.setFetchPathTimeout(c2372331Hn2.LJFF());
                config.setCheckInterval(c2372331Hn2.LIZJ());
                config.setLeakThreshold(c2372331Hn2.LJII());
                config.setCatchAll(c2372331Hn2.LIZIZ());
                config.setMaxDeep(c2372331Hn2.LJIIIZ());
                config.setMaxCount(c2372331Hn2.LJIIIIZZ());
                config.setSizeDeep(c2372331Hn2.LJIIL());
                config.setUseSelfImpl(c2372331Hn2.LJIIJJI());
                config.config();
                if (z2) {
                    ViewInfoManager.getInstance().addInfoListener(new ViewInfoListener<ViewInfo>() { // from class: X.1Hn1
                        @Override // com.bytedance.common.jato.view.ViewInfoListener
                        public final void onViewDestroy(ViewInfo viewInfo) {
                        }

                        @Override // com.bytedance.common.jato.view.ViewInfoListener
                        public final void onViewDetached(View view2, ViewInfo viewInfo) {
                        }

                        @Override // com.bytedance.common.jato.view.ViewInfoListener
                        public final void onViewAttached(View view2, ViewInfo viewInfo) {
                            C1261580ipF c1261580ipFLIZ;
                            if (C1261570ipE.LIZIZ() && (c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL)) != null) {
                                Object objLIZIZ = c1261580ipFLIZ.LIZIZ();
                                if (objLIZIZ instanceof C1267690iz6) {
                                    Object extraInfo = viewInfo.getExtraInfo();
                                    if (extraInfo instanceof C2372291Hmy) {
                                        C2372291Hmy c2372291Hmy = (C2372291Hmy) extraInfo;
                                        AbstractC1267670iz4 abstractC1267670iz4 = (AbstractC1267670iz4) objLIZIZ;
                                        String str = abstractC1267670iz4.LIZIZ;
                                        long jCurrentTimeMillis = System.currentTimeMillis() - abstractC1267670iz4.LIZ;
                                        c2372291Hmy.LIZLLL = str;
                                        c2372291Hmy.LJ = jCurrentTimeMillis;
                                    }
                                }
                            }
                        }

                        @Override // com.bytedance.common.jato.view.ViewInfoListener
                        public final void onViewCreated(View view2, ViewInfo viewInfo) {
                            C2372291Hmy c2372291Hmy;
                            C1261580ipF c1261580ipFLIZ;
                            Object extraInfo = viewInfo.getExtraInfo();
                            if (extraInfo == null) {
                                c2372291Hmy = new C2372291Hmy();
                                viewInfo.setExtraInfo(c2372291Hmy);
                            } else if (!(extraInfo instanceof C2372291Hmy) || (c2372291Hmy = (C2372291Hmy) extraInfo) == null) {
                                return;
                            }
                            if (C1261570ipE.LIZIZ() && (c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL)) != null) {
                                Object objLIZIZ = c1261580ipFLIZ.LIZIZ();
                                if (objLIZIZ instanceof C1267690iz6) {
                                    AbstractC1267670iz4 abstractC1267670iz4 = (AbstractC1267670iz4) objLIZIZ;
                                    String str = abstractC1267670iz4.LIZIZ;
                                    long jCurrentTimeMillis = System.currentTimeMillis() - abstractC1267670iz4.LIZ;
                                    c2372291Hmy.LIZIZ = str;
                                    c2372291Hmy.LIZJ = jCurrentTimeMillis;
                                }
                            }
                        }
                    });
                }
                if (c2372331Hn2.LIZ() > 0 && (application = ApplicationHolder.getApplication()) != null) {
                    ActivityLeakCheck activityLeakCheck = new ActivityLeakCheck() { // from class: X.1Hn0
                        @Override // com.bytedance.common.jato.gc.ActivityLeakCheck
                        public final FragmentLeakCheck createFragmentLeakCheck() {
                            FragmentLeakCheck fragmentLeakCheckCreateFragmentLeakCheck = super.createFragmentLeakCheck();
                            fragmentLeakCheckCreateFragmentLeakCheck.setSampleRate(c2372331Hn2.LJI());
                            return fragmentLeakCheckCreateFragmentLeakCheck;
                        }
                    };
                    activityLeakCheck.setSampleRate(c2372331Hn2.LIZ());
                    application.registerActivityLifecycleCallbacks(activityLeakCheck);
                }
            }
            RefPath.setOnDumpListener(new RefPath.OnDumpListener() { // from class: X.0jGc
                @Override // com.bytedance.common.jato.gc.RefPath.OnDumpListener
                public final void onDump(int i, int i2, long j, int i3) {
                    if (i2 == 1) {
                        C1031260cpl.LIZ(30, j, "ref_path", null);
                    } else {
                        C1031260cpl.LIZ(31, j, "ref_path", RefPath.getReason(i3));
                    }
                }
            });
        }
        if (z2 && C1261570ipE.LIZIZ() && C1261490ip6.LIZIZ != null && (view = C1261490ip6.LIZIZ.getView()) != null && view.isOpen()) {
            C2372381Hn7 c2372381Hn7 = new AbstractC1261460ip3<C2372391Hn8, ViewConfig>() { // from class: X.1Hn7
                @Override // X.AbstractC1261460ip3
                public final List<String> LIZLLL() {
                    return Arrays.asList("PageVisibilityChange");
                }

                @Override // X.InterfaceC1094870eUM
                public final List<Long> getIdList() {
                    return Arrays.asList(Long.valueOf(C1282220jMX.LJIIIIZZ));
                }

                @Override // X.AbstractC1261460ip3
                public final C1261580ipF LIZ(AbstractC1261590ipG abstractC1261590ipG) {
                    return new C1261580ipF(C1282220jMX.LJIIIIZZ, abstractC1261590ipG.LIZ, abstractC1261590ipG, (Map<String, String>) null);
                }

                @Override // X.AbstractC1261460ip3
                public final AbstractC1261590ipG LJ(long j) {
                    C2372391Hn8 c2372391Hn8 = new C2372391Hn8();
                    c2372391Hn8.LIZ = j;
                    c2372391Hn8.LIZIZ = ViewInfoManager.getInstance().getLeakedViewCount();
                    c2372391Hn8.LIZJ = ViewInfoManager.getInstance().getRenderNodeCreatedCount();
                    c2372391Hn8.LIZLLL = ViewInfoManager.getInstance().getActiveRenderNodeCount();
                    c2372391Hn8.LJ = ViewInfoManager.getInstance().getMainThreadCreatedRenderNodeCount();
                    c2372391Hn8.LJFF = ViewInfoManager.getInstance().getCreatedHistoryViewCount();
                    c2372391Hn8.LJI = ViewInfoManager.getInstance().getActiveViewCount();
                    c2372391Hn8.LJII = ViewInfoManager.getInstance().getAttachedViewCount();
                    c2372391Hn8.LJIIIIZZ = ViewInfoManager.getInstance().getAttachedHistoryViewCount();
                    c2372391Hn8.LJIIIZ = ViewInfoManager.getInstance().getDetachedHistoryViewCount();
                    c2372391Hn8.LJIIJ = ViewInfoManager.getInstance().getAttachedOnceHistoryViewCount();
                    c2372391Hn8.LJIIJJI = ViewInfoManager.getInstance().getActiveDetachedViewCount();
                    c2372391Hn8.LJIIL = ViewInfoManager.getInstance().getActiveNotAttachedViewCount();
                    return c2372391Hn8;
                }
            };
            c2372381Hn7.LIZJ = view;
            C1261340ior c1261340ior = C1261340ior.LJIIJ;
            ((CopyOnWriteArrayList) c1261340ior.LIZ).add(c2372381Hn7);
            c1261340ior.LIZJ(c2372381Hn7);
            c1261340ior.LIZIZ(c2372381Hn7);
        }
        if (!ViewInfoDumpAB.LIZ() && ViewInfoDumpAB.LIZIZ().LJFF() > 0 && (fileLJ = C2332081GAh.LJ()) != null) {
            C1901280zT1.LIZ(fileLJ);
        }
    }
}
