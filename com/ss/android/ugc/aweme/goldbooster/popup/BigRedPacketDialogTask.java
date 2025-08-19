package com.ss.android.ugc.aweme.goldbooster.popup;

import X.AbstractC1022380cbR;
import X.C0LNW;
import X.C112J;
import X.C1136440fZP;
import X.C1138960fdT;
import X.C1140120ffL;
import X.C1141860fi9;
import X.C1141870fiA;
import X.C1142100fiX;
import X.C1142210fii;
import X.C1150120fvT;
import X.C2045107t0;
import X.C779860Ubl;
import X.C856600XcF;
import X.C963110b3q;
import X.C997103oM;
import Y.AConsumerS112S0100000_25;
import Y.ADListenerS218S0300000_25;
import android.os.BaseBundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeShortCutServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.manager.RedPacketLandingManager;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageOptimize;
import com.ss.android.ugc.aweme.goldbooster_api.IShortCutService;
import com.ss.android.ugc.aweme.goldbooster_api.popup.BigRedPacketCompensateTrigger;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.viewbinder.EcommerceDownload;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS35S0010000_25;
import kotlin.jvm.internal.ALambdaS75S0201000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BigRedPacketDialogTask extends AbstractC1022380cbR {
    public static int g;
    public C1141870fiA a;
    public long b;
    public long c;
    public boolean d;
    public Disposable e;
    public Disposable f;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public final void LJFF() {
        try {
            Disposable disposable = this.e;
            if (disposable != null && !disposable.isDisposed()) {
                Disposable disposable2 = this.e;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.e = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.big1", "clediddis11", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJI() {
        try {
            Disposable disposable = this.f;
            if (disposable != null && !disposable.isDisposed()) {
                Disposable disposable2 = this.f;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.f = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.big1", "cleluc2dradis11", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final class Companion {
        public static void LIZ(boolean z) {
            TaskPageOptimize taskPageOptimize = TaskPageOptimize.a;
            if (!((Keva) TaskPageOptimize.c.getValue()).getBoolean("unlogin_opt_status", false)) {
                ALog.i("BigRedPacket", " has not met un login exp 1");
            } else if (AccountProxyService.userService().isLogin()) {
                ALog.i("BigRedPacket", "has login");
            } else {
                C1136440fZP.LIZ.requestUnLoginPendantData(new C2045107t0(z)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS35S0010000_25(z, 1), 64), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(342), 64));
            }
        }
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.b);
        this.b = System.currentTimeMillis();
        C1141860fi9.LJII("pre_request_luck_draw", "feed", -99, -99, Boolean.FALSE, this.d, iCurrentTimeMillis, (int) (System.currentTimeMillis() - this.c), 0, 0, "");
        try {
            final FragmentActivity fragmentActivityLIZJ = context.LIZJ();
            if (fragmentActivityLIZJ != null && (lifecycle = fragmentActivityLIZJ.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0fiV
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onLifecycleDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onLifecycleDestroy() {
                        Lifecycle lifecycle2 = fragmentActivityLIZJ.getLifecycle();
                        if (lifecycle2 != null) {
                            lifecycle2.removeObserver(this);
                        }
                        this.LJFF();
                        this.LJI();
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.big1", "ruasta", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LJFF();
        this.e = DeviceidManager.INSTANCE.getDiviceIdChangedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS75S0201000_25(this, iCurrentTimeMillis, context, 2), 64));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return false;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
        this.b = System.currentTimeMillis();
        this.c = System.currentTimeMillis();
        BigRedPacketCompensateTrigger bigRedPacketCompensateTrigger = BigRedPacketCompensateTrigger.LIZ;
        bigRedPacketCompensateTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(bigRedPacketCompensateTrigger));
        if (baseBundle != null) {
            z = baseBundle.getBoolean("is_compensate");
        } else {
            z = false;
        }
        this.d = z;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.big11", "op", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (SettingsManager.getInstance().getIntValue("big_red_package_evade_from_pay", 0) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C1138960fdT.LIZ && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1141860fi9.LJII("get_priority_from_dialog_manager", "feed", -99, -99, Boolean.FALSE, this.d, iCurrentTimeMillis, 0, 0, 0, "");
        C1140120ffL.LIZ.getClass();
        if (C1150120fvT.LIZLLL()) {
            return false;
        }
        C1141860fi9.LJII("not_had_show_big_red_packet", "feed", -99, -99, Boolean.FALSE, this.d, iCurrentTimeMillis, 0, 0, 0, "");
        if (z3) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "bigRedPacket");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("evade_from_pay_outer_side", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask", "canShowBySync", "(Lcom/bytedance/ies/popviewmanager/PopViewContext;)Z", "0");
            ALog.i("BigRedPacket", "evade from pay outer side: BigRedPacket");
            C1141860fi9.LJFF("can_show_red_packet", "launch from pay", "feed", -99, -99, Boolean.FALSE, this.d, iCurrentTimeMillis, 0, 0, 0, "", "");
            return false;
        }
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            C1141860fi9.LJII("can_show_red_packet", "feed", -99, -99, Boolean.FALSE, this.d, iCurrentTimeMillis, 0, 0, 0, "");
            return true;
        }
        C1141860fi9.LJFF("can_show_red_packet", "is teen_mode", "feed", -99, -99, Boolean.FALSE, this.d, iCurrentTimeMillis, 0, 0, 0, "", "");
        ALog.i("BigRedPacket", "is teen_mode");
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        IShortCutService iShortCutServiceLIZIZ;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        String str;
        Integer numValueOf3;
        Integer numLJIIIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.b);
        this.b = System.currentTimeMillis();
        if (this.a == null) {
            wrapper.LIZIZ();
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShortCutService.class, false);
        if (serviceFromMap != null) {
            iShortCutServiceLIZIZ = (IShortCutService) serviceFromMap;
        } else {
            iShortCutServiceLIZIZ = DowngradeShortCutServiceImpl.LIZIZ();
        }
        iShortCutServiceLIZIZ.LIZ(context.LIZ);
        Boolean boolValueOf = null;
        try {
            C1141870fiA c1141870fiA = this.a;
            Intrinsics.checkNotNull(c1141870fiA);
            if (c1141870fiA.LJJII() == 1 && StringUtilsKt.isNonNullOrEmpty(c1141870fiA.LIZLLL())) {
                C1142100fiX.d = c1141870fiA;
                C1142100fiX.e = wrapper;
                XBridge.INSTANCE.registerIDLMethod(C1142100fiX.class, XBridgePlatformType.ALL, "DEFAULT");
                FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                Intrinsics.checkNotNull(fragmentActivityLIZJ);
                SmartRouter.buildRoute(fragmentActivityLIZJ, c1141870fiA.LIZLLL()).open();
                C1142100fiX.f.postDelayed(C1142100fiX.g, 4000L);
                return;
            }
            FragmentActivity fragmentActivityLIZJ2 = context.LIZJ();
            Intrinsics.checkNotNull(fragmentActivityLIZJ2);
            BigRedPacketDialog bigRedPacketDialog = new BigRedPacketDialog(fragmentActivityLIZJ2, "feed", c1141870fiA, AFLambdaS323S0000000_25.get$arr$(292), AFLambdaS323S0000000_25.get$arr$(291), AFLambdaS383S0000000_25.get$arr$(383), false, this.d, this.b, this.c);
            C1142210fii c1142210fiiLJIIIIZZ = c1141870fiA.LJIIIIZZ();
            if (c1142210fiiLJIIIIZZ != null && (numLJIIIZ = c1142210fiiLJIIIIZZ.LJIIIZ()) != null) {
                iIntValue = numLJIIIZ.intValue();
            } else {
                iIntValue = 3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BigRedPacket showPopView called, ecommerceInfo style is ");
            sb.append(iIntValue);
            ALog.i("BigRedPacket", StringBuilderCache.release(sb));
            if (iIntValue == 4) {
                new EcommerceDownload(bigRedPacketDialog, c1141870fiA).LIZIZ();
            } else {
                C1141870fiA c1141870fiA2 = this.a;
                if (c1141870fiA2 != null && (str = c1141870fiA2.LJJIJL) != null) {
                    C963110b3q c963110b3q = IncentiveFeedPopupManager.LIZ;
                    IncentiveFeedPopupManager.LJFF(str);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bigRedPacketDialog);
            }
            wrapper.LJ();
            RedPacketLandingManager redPacketLandingManager = RedPacketLandingManager.LIZ;
            RedPacketLandingManager.LIZJ(Integer.valueOf(c1141870fiA.LJIJJLI()), wrapper, "feed", this.d);
            C1141870fiA c1141870fiA3 = this.a;
            if (c1141870fiA3 != null) {
                numValueOf3 = Integer.valueOf(c1141870fiA3.LJIJJLI());
            } else {
                numValueOf3 = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bigRedPacketDialog, new ADListenerS218S0300000_25(numValueOf3, this, wrapper, 0));
            this.a = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.big1", "spop1v", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception:{");
            sb2.append(th.getMessage());
            sb2.append('}');
            String strRelease = StringBuilderCache.release(sb2);
            C1141870fiA c1141870fiA4 = this.a;
            if (c1141870fiA4 != null) {
                numValueOf = Integer.valueOf(c1141870fiA4.LJJII());
            } else {
                numValueOf = null;
            }
            C1141870fiA c1141870fiA5 = this.a;
            if (c1141870fiA5 != null) {
                numValueOf2 = Integer.valueOf(c1141870fiA5.LJIJJLI());
            } else {
                numValueOf2 = null;
            }
            C1141870fiA c1141870fiA6 = this.a;
            if (c1141870fiA6 != null) {
                boolValueOf = Boolean.valueOf(c1141870fiA6.LJIILJJIL());
            }
            C1141860fi9.LJFF("request_luck_draw_success", strRelease, "feed", numValueOf, numValueOf2, boolValueOf, this.d, iCurrentTimeMillis, (int) (System.currentTimeMillis() - this.c), 0, 0, "", "");
            wrapper.LIZIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BigRedPacket showPopView called, exception:{");
            sb3.append(th.getMessage());
            sb3.append('}');
            C779860Ubl.LIZIZ("BigRedPacket", StringBuilderCache.release(sb3));
        }
    }
}
