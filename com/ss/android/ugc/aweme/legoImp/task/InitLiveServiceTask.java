package com.ss.android.ugc.aweme.legoImp.task;

import O.O;
import X.C1295040jhD;
import X.C14NF;
import X.C14NP;
import X.C14NQ;
import X.C1EWD;
import X.C1EWF;
import X.C1F6P;
import X.C2305531F6e;
import X.C2329561G0p;
import X.C385001Uv;
import X.C442650HHg;
import X.C624702Pa;
import X.C819710Vyw;
import X.C937420aOP;
import Y.AObjectS120S0000000_27;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Looper;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.v2.SettingCacheV2;
import com.bytedance.android.livehostapi.LiveSdkInitHelper;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.experiment.BootFinishOptLowDeviceAB;
import com.ss.android.ugc.aweme.feed.experiments.LiveInitLegoTaskOpt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import com.ss.android.ugc.aweme.im.push.dygame.DyGamePushHandler;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveInnerService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class InitLiveServiceTask implements LegoTask {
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
        return WorkType.BOOT_FINISH;
    }

    public InitLiveServiceTask() {
        if (LiveInitLegoTaskOpt.LIZ()) {
            return;
        }
        LIZ();
    }

    public static void LIZ() {
        C1EWD.LIZJ(4, "InitLiveServiceTask", "init");
        if (!LiveInitLegoTaskOpt.LIZ()) {
            ServiceManager.get().bind(ILiveService.class, new ServiceProvider() { // from class: X.1Fj3
                @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
                public final Object get() {
                    return new C1GL9();
                }
            });
        }
        C937420aOP.LIZ(ILiveInnerService.class, new LiveInnerService());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.getApplicationContext() instanceof Application) {
            C442650HHg.LIZ = (Application) appContextManager.getApplicationContext();
        }
        C1EWF.LIZIZ(3, "LivePushGuideHelper", "registerGlobalPermissionGuideTriggerListener");
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin != null) {
            iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_LIVE_APPOINTMENT, new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15D3
                @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
                public final PermissionType getPermissionType() {
                    return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
                }

                @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
                public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                    return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DX
                        @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                        public final void onLoadFailed(FailedType failedType) {
                            Intrinsics.checkNotNullParameter(failedType, "failedType");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("loadFailed");
                            sb.append(failedType);
                            C1EWF.LIZIZ(6, "LivePushGuideHelper", StringBuilderCache.release(sb));
                        }

                        @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                        public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                            DialogFragment dialogFragmentMakeDefaultPushPermissionGuideDialog;
                            FragmentActivity fragmentActivity;
                            final IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                            Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                            C1EWF.LIZIZ(6, "LivePushGuideHelper", "loadSucceed");
                            JSONObject jSONObjectLJJIJIIJIL = uiComponent.LJJIJIIJIL();
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            if (jSONObjectLJJIJIIJIL != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIJIIJIL);
                            }
                            C1EWF.LIZIZ(3, "LivePushGuideHelper", O.C("originTrackData : ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                            final HashMap map = new HashMap();
                            if (jSONObjectLJJIJIIJIL != null) {
                                try {
                                    map.put("enter_from_merge", jSONObjectLJJIJIIJIL.optString("enter_from_merge"));
                                    map.put("enter_method", jSONObjectLJJIJIIJIL.optString("enter_method"));
                                    map.put("room_id", jSONObjectLJJIJIIJIL.optString("room_id"));
                                    map.put("anchor_id", JSONObjectProtectorUtils.getString(jSONObjectLJJIJIIJIL, "anchor_id"));
                                    map.put("appointment_id", jSONObjectLJJIJIIJIL.optString("appointment_id"));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.pus.liv478", "pacomli", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            IPushApi iPushApiCreateIPushApibyMonsterPlugin2 = PushService.createIPushApibyMonsterPlugin(false);
                            if (iPushApiCreateIPushApibyMonsterPlugin2 != null && (dialogFragmentMakeDefaultPushPermissionGuideDialog = iPushApiCreateIPushApibyMonsterPlugin2.makeDefaultPushPermissionGuideDialog(uiComponent, new C15GR() { // from class: X.15DY
                                @Override // X.InterfaceC20533815Gj
                                public final C15E7 LIZIZ() {
                                    return null;
                                }

                                @Override // X.InterfaceC320030CZq
                                public final Map<String, Object> LIZLLL() {
                                    return null;
                                }

                                @Override // X.InterfaceC20533815Gj
                                public final InterfaceC20534015Gl LIZ() {
                                    return new InterfaceC20534015Gl() { // from class: X.15DZ
                                        @Override // X.InterfaceC20534015Gl
                                        public final void LIZ(DialogFragment popupDialog) {
                                            Intrinsics.checkNotNullParameter(popupDialog, "popupDialog");
                                        }
                                    };
                                }

                                @Override // X.InterfaceC20533815Gj
                                public final InterfaceC20534115Gm LIZJ() {
                                    final IPushPermissionGuideData iPushPermissionGuideData2 = uiComponent;
                                    final HashMap<String, String> map2 = map;
                                    return new InterfaceC20534115Gm() { // from class: X.15Da
                                        @Override // X.InterfaceC20534115Gm
                                        public final void LIZ(DialogFragment popupDialog) {
                                            Intrinsics.checkNotNullParameter(popupDialog, "popupDialog");
                                            PushGuideMessage pushGuideMessageLIZIZ = iPushPermissionGuideData2.LIZIZ();
                                            if (pushGuideMessageLIZIZ != null && pushGuideMessageLIZIZ.getType() == 1) {
                                                map2.put("status_type", "all");
                                                C15C2.LIZ("livesdk_push_status_card_click", map2);
                                            }
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // X.InterfaceC20534115Gm
                                        public final void LIZIZ(DialogFragment popupDialog, Map map3) {
                                            Intrinsics.checkNotNullParameter(popupDialog, "popupDialog");
                                            PushGuideMessage pushGuideMessageLIZIZ = iPushPermissionGuideData2.LIZIZ();
                                            if (pushGuideMessageLIZIZ != null && pushGuideMessageLIZIZ.getType() == 0) {
                                                Object obj = ((LinkedHashMap) map3).get("selectionType");
                                                if (!(obj instanceof String) || obj == null) {
                                                    obj = "";
                                                }
                                                map2.put("status_type", obj);
                                                C15C2.LIZ("livesdk_push_status_card_click", map2);
                                            }
                                        }
                                    };
                                }
                            })) != null) {
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                                    dialogFragmentMakeDefaultPushPermissionGuideDialog.showNow(fragmentActivity.getSupportFragmentManager(), "PushPermissionGuideDialog");
                                    C15C2.LIZ("livesdk_push_status_card_show", map);
                                }
                                Dialog dialog = dialogFragmentMakeDefaultPushPermissionGuideDialog.getDialog();
                                if (dialog != null && dialog.isShowing()) {
                                    Lazy lazy = ServiceCache.LIZ;
                                    InterfaceC1303000ju3 interfaceC1303000ju3 = (InterfaceC1303000ju3) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC1303000ju3.class);
                                    if (interfaceC1303000ju3 != null) {
                                        interfaceC1303000ju3.LJIILIIL();
                                    }
                                }
                                dialogFragmentMakeDefaultPushPermissionGuideDialog.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0ju2
                                    @Override // androidx.lifecycle.LifecycleEventObserver
                                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                        if (event == Lifecycle.Event.ON_DESTROY) {
                                            destroy();
                                        }
                                    }

                                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                    public final void destroy() {
                                        Lazy lazy2 = ServiceCache.LIZ;
                                        InterfaceC1303000ju3 interfaceC1303000ju32 = (InterfaceC1303000ju3) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC1303000ju3.class);
                                        if (interfaceC1303000ju32 != null) {
                                            interfaceC1303000ju32.remove();
                                        }
                                    }
                                });
                            }
                        }
                    };
                }
            });
        }
        AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(9));
        if (!LiveInitLegoTaskOpt.LIZ() && C385001Uv.LJ("ab_repo_cold_boot").LIZ("live_preload_live_setting_keys", "com/ss/android/ugc/aweme/live/experiments/LivePreloadSettingsKevaImpl", "ExpGroup2", false)) {
            SettingCacheV2.LIZ.getClass();
            SettingCacheV2.LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, android.os.Handler, com.ss.android.ugc.bytex.async.stack.TransmitHandler] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (LiveInitLegoTaskOpt.LIZ()) {
            LIZ();
        }
        C1EWD.LIZJ(4, "InitLiveServiceTask", "run");
        Live.initDecouplingService();
        if (((Boolean) BootFinishOptLowDeviceAB.LJIILIIL.getValue()).booleanValue()) {
            C1EWD.LIZJ(5, "ttlive_init", "InitLiveServiceTask match low device opt");
            if (AppContextManager.INSTANCE.isDouyinLite() && LiveSdkInitHelper.isEnableLauncherOpt()) {
                Live.setEnsureDelayInit();
                return;
            }
            return;
        }
        try {
            LiveOuterService.LLLLLLIL().LJJIJLIJ();
            C819710Vyw.LIZ.LIZ();
            C14NP c14np = C14NF.LIZ;
            c14np.getClass();
            C14NQ.LIZ("checkAfterLiveInit");
            c14np.LIZ = true;
            c14np.LIZ();
            InnerPushService.createIInnerPushServicebyMonsterPlugin(false).registerInnerPushHandler(new DyGamePushHandler(context));
            boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
            if (LiveSdkInitHelper.isEnableLauncherOpt()) {
                if (zIsLiveAvailable) {
                    LiveOuterService.LLLLLLIL().LJJIJLIJ();
                    Live.delayInit();
                    LiveOuterService.LLLLLLIL().LJJIJLIJ();
                    Live.onBootFinish();
                } else {
                    LiveOuterService.LLLLLLIL().LJJIJLIJ();
                    Live.setEnsureDelayInit();
                    LiveOuterService.LLLLLLIL().LJJIJLIJ();
                    Live.ensureBootFinish();
                }
            } else {
                if (zIsLiveAvailable) {
                    LiveOuterService.LLLLLLIL().LJJIJLIJ();
                    Live.onBootFinish();
                }
                LiveOuterService.LLLLLLIL().LJJIJLIJ();
                Live.ensureBootFinish();
            }
            LiveOuterService.LLLLLLIL().LJJIJLIJ();
            if (C2329561G0p.LIZ.hasPluginInstalled()) {
                C624702Pa.LIZJ("com.bytedance.android.livesdk.TTLiveSDKContext", "triggerSummer", Integer.valueOf(R.style.__res_0x7f1201ad));
            }
            C1295040jhD c1295040jhDLLJJJJ = LiveOuterService.LLLLLLIL().LLJJJJ();
            if (c1295040jhDLLJJJJ != null && ((Boolean) c1295040jhDLLJJJJ.LIZ("live_sdk_view_nita", Boolean.FALSE)).booleanValue()) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("NitaThreadForLive");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "InitLiveServiceTask_run_inflateHandler");
                TransmitHandler transmitHandler2 = transmitHandler;
                AsyncStackHandler.postAtFrontOfQueue(transmitHandler2, new Runnable() { // from class: X.0PsF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws NoSuchFieldException, SecurityException {
                        try {
                            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
                            declaredField.setAccessible(true);
                            ((ThreadLocal) declaredField.get(null)).set(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.InitLiveServiceTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C1EWD.LIZJ(5, "InitLiveServiceTask", "Exception in inflateHandler.postAtFrontOfQueue");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                });
                C1F6P.LJ.getClass();
                C2305531F6e c2305531F6e = C1F6P.LIZIZ;
                KProperty[] kPropertyArr = C1F6P.LIZ;
                c2305531F6e.LIZ = transmitHandler2;
                c2305531F6e.LIZIZ = true;
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                if (liveService != null) {
                    liveService.preInflateLiveView(context, R.style.__res_0x7f1201ad);
                    liveService.preInflateGiftPanelView(context, R.style.__res_0x7f1201ad);
                }
                LiveOuterService.LLLLLLIL().preloadView(context);
            } else {
                C1EWD.LIZJ(5, "InitLiveServiceTask", "preInflate is closed or live is not init");
            }
            Lazy lazy2 = ServiceCache.LIZ;
            if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IHostGameCP.class) != null) {
                ((IHostGameCP) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IHostGameCP.class)).init();
            }
            if (ServiceManagerExt.getOrNull(ILiveService.class) != null) {
                ((ILiveService) ServiceManagerExt.getOrNull(ILiveService.class)).initWidgetDefaultPriority(context);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ini18", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZJ(5, "InitLiveServiceTask", "Exception in InitLiveServiceTask");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
