package com.ss.android.ugc.aweme.legoImp.task.crash;

import X.AbstractC1258650ikW;
import X.C0IHJ;
import X.C1241540iIv;
import X.C1258150iji;
import X.C1258630ikU;
import X.C1258670ikY;
import X.C1258700ikb;
import X.C1258810ikm;
import X.C1258880ikt;
import X.C1259030il8;
import X.C1259590im2;
import X.C1268100izl;
import X.C1268160izr;
import X.C1754190vdm;
import X.C2370751HkU;
import X.C337801Cr;
import X.C442930HIi;
import X.InterfaceC1259610im4;
import Y.AObjectS120S0000000_27;
import Y.ARunnableS155S0000000_27;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.librarian.Librarian;
import com.bytedance.mt.precisefuse.BusinessTokenManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.degrade.experiment.CrashSdkAsyncInitAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.wcdb.ABEnablePreloadWCDBSo;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.task.crash.ICrashTaskParams;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillServiceImpl;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.nunki.IMPreloadDegradeAB;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public class CrashSdkAsyncInitTask implements LegoTask {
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
        return 233832439;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        ICrashTaskParams iCrashTaskParamsLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICrashTaskParams.class, false);
        if (serviceFromMap != null) {
            iCrashTaskParamsLIZ = (ICrashTaskParams) serviceFromMap;
        } else {
            iCrashTaskParamsLIZ = DefaultCrashTaskParams.LIZ();
        }
        return iCrashTaskParamsLIZ.getCrashAsyncInitWorkType();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        if (ToolUtils.getCurProcessName(context).contains("miniapp")) {
            return;
        }
        if (((Boolean) CrashSdkAsyncInitAB.LIZ.getValue()).booleanValue() && !ToolUtils.getCurProcessName(context).contains("miniapp")) {
            if (LocalTest.get().isFastbotRun(context)) {
                ((Application) AppContextManager.INSTANCE.getApplicationContext()).registerActivityLifecycleCallbacks(new C1258670ikY());
            }
            C1258700ikb.LIZ(context);
            String[] strArrLIZLLL = ExceptionManager.LIZIZ(context).LIZLLL();
            for (int i = 0; i < strArrLIZLLL.length; i++) {
            }
            C2370751HkU c2370751HkULIZIZ = C2370751HkU.LIZIZ();
            if (c2370751HkULIZIZ.LIZ == null) {
                c2370751HkULIZIZ.LJ = true;
            }
            Npth.scanNativeCrash(context, new AbstractC1258650ikW() { // from class: X.0ikV
            }, strArrLIZLLL);
            C2370751HkU.LIZIZ().LJ = false;
            Npth.init(context, new C1268160izr(context), true, true, true);
            C1258880ikt.LIZ(context);
            InterfaceC1259610im4 interfaceC1259610im4 = new InterfaceC1259610im4() { // from class: X.0ilm
                @Override // X.InterfaceC1259610im4
                public final void LIZ() {
                }

                @Override // X.InterfaceC1259610im4
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1259610im4
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1259610im4
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1259610im4
                public final void LJI(Throwable th) {
                    th.printStackTrace(new PrintStream(new ByteArrayOutputStream()));
                    HashMap map = new HashMap();
                    map.put("PreciseFuse/Token", C1259590im2.LIZ().toString());
                    Ensure.ensureNotReachHere("LOG_TYPE_PUBLISH_SPEC_ACT_FUSED_TEST", th, "PENDANT_TIME_SWITCH", map);
                }

                @Override // X.InterfaceC1259610im4
                public final void LJ(String str, String str2) {
                    Npth.addTag(str, str2);
                }

                @Override // X.InterfaceC1259610im4
                public final void LJFF(Context context2, String str) {
                    PublishDrillServiceImpl.LIZJ().LIZ(context2, str);
                }
            };
            C1259590im2.LIZIZ = context;
            C1259590im2.LIZJ = interfaceC1259610im4;
            BusinessTokenManager.LJFF.LIZLLL = new C1258630ikU();
            Npth.addAttachUserData(new AttachUserData() { // from class: X.0ikT
                @Override // com.bytedance.crash.AttachUserData
                public final Map getUserData(CrashType crashType) {
                    HashMap map = new HashMap();
                    map.put("PreciseFuse/Token", C1259590im2.LIZ().toString());
                    return map;
                }
            }, CrashType.ALL);
            GeckoGlobalManager.registerGeckoUpdateListener(new GeckoUpdateListener() { // from class: X.0jj5
                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onChannelAccess(GeckoUpdateListener.GeckoParams geckoParams) {
                    super.onChannelAccess(geckoParams);
                    if (geckoParams != null) {
                        long j = geckoParams.version;
                        if (j != 0) {
                            String.format("%s,%s,%s,%d", geckoParams.accessKey, geckoParams.channel, Long.valueOf(j), Long.valueOf(System.currentTimeMillis()));
                            LruCache<String, String> lruCache = C1258810ikm.LIZ;
                            synchronized (lruCache) {
                                lruCache.put(String.format("%s,%s", geckoParams.accessKey, geckoParams.channel), String.format("%s,%d", Long.valueOf(geckoParams.version), Long.valueOf(System.currentTimeMillis())));
                            }
                        }
                    }
                }
            });
        }
        if (!C1258150iji.LIZ) {
            C1258810ikm.LIZIZ(context, false);
        }
        if (!C337801Cr.LIZ() && Build.VERSION.SDK_INT == 23) {
            C442930HIi.LIZ().getClass();
        }
        ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.19ij
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType crashType, String str, Thread thread) {
                Context context2 = context;
                if (str != null) {
                    if (C709802j7.LIZIZ()) {
                        DBHelper.enableCacheOpt = false;
                        try {
                            if (C21658119ii.LIZ()) {
                                if (C21658119ii.LIZ) {
                                    DBHelper.getInstance(ApplicationHolder.getApplication()).insertEventWithCache(null);
                                }
                                if (C21658119ii.LIZIZ) {
                                    DBHelper.getInstance(ApplicationHolder.getApplication()).insertMiscLogWithCache(null);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cr.cra8", "lambda$initNpthExtend$0", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (SettingsManager.getInstance().getBooleanValue("splash_crash_protect", true)) {
                        SplashAdServices.LJFF().LJIIIZ(context2, str);
                    }
                }
            }
        };
        CrashType crashType = CrashType.ALL;
        Npth.registerCrashCallback(iCrashCallback, crashType);
        Npth.getConfigManager().setDebugMode(false);
        int i2 = C1241540iIv.LIZ;
        if (i2 != 3 && i2 != 101) {
            Npth.setAttachUserData(C1268100izl.LIZIZ(), crashType);
        } else {
            ThreadPoolHelper.getIOExecutor().execute(new ARunnableS155S0000000_27(84));
        }
        if (!C337801Cr.LIZ() && ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            IExternalService.Companion.runOnReady(new AObjectS120S0000000_27(20));
        }
        if (!C337801Cr.LIZ()) {
            com.ss.android.cloudcontrol.library.utils.Worker.postMain(new Runnable() { // from class: X.0iiQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    new RunnableC1259860imT().run();
                }
            }, CameraPositionSearchWaitTime.DEFAULT);
        }
        C0IHJ.LIZ();
        Librarian.LIZLLL("ttcrypto");
        Librarian.LIZLLL("ttboringssl");
        if (((Number) ABEnablePreloadWCDBSo.LIZ.getValue()).intValue() != 2 && ToolUtils.isMainProcess(context)) {
            C1754190vdm.LIZ.LIZ();
        }
        if (!C337801Cr.LIZ() && C1259030il8.LIZ()) {
            try {
                CrashlyticsWrapper.init(context.getApplicationContext(), null);
                CrashlyticsWrapper.log("initCatalyticWrapper end,alog ready");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.cr.cra8", "incat6wra1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (!((Boolean) IMPreloadDegradeAB.LIZ.getValue()).booleanValue() && !IMServiceInitOptAB.LIZIZ().LJI()) {
            IMProxy.LIZ(context);
        }
        C1268160izr.LIZIZ = true;
    }
}
