package com.ss.android.ugc.aweme.ml.video.channel;

import X.C1268960j19;
import X.C1BKF;
import X.C1BKX;
import X.C1BNM;
import X.C1BQV;
import X.C2207191BJy;
import android.content.Context;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MLVideoChannelTab extends C1BQV {
    public String c;
    public final Lazy d;

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        return 1;
    }

    @Override // X.C1BQV
    public final boolean LJJJIL() {
        return false;
    }

    @Override // X.C1BQV
    public final boolean LJJJJLI() {
        return true;
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        return TiktokSkinHelper.isNightMode();
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean LJJIFFI() {
        IMLVideoChannelService.LIZ.getClass();
        return !C1268960j19.LIZ().LJIJJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BQV
    public final void LJJJJZI() {
        T t2;
        super.LJJJJZI();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Context context = this.a.LIZIZ;
            if (context != null) {
                IMLVideoChannelService.LIZ.getClass();
                C1268960j19.LIZ().LJIILJJIL(context);
                t2 = Unit.INSTANCE;
            } else {
                t2 = 0;
            }
            callResult.value = t2;
        }
        callScope.getCallResult();
    }

    public final C1BKF LJJLI() {
        ActivityResultCaller activityResultCaller;
        C1BKF c1bkf;
        Fragment fragment;
        if (!MLChannelNewArchExp.LIZ()) {
            return null;
        }
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        } else {
            activityResultCaller = null;
        }
        if (activityResultCaller instanceof C1BKF) {
            c1bkf = (C1BKF) activityResultCaller;
        } else {
            c1bkf = null;
        }
        WeakReference<Fragment> weakReference2 = this.a.LIZJ;
        if (weakReference2 == null || (fragment = weakReference2.get()) == null || !fragment.isAdded()) {
            return null;
        }
        return c1bkf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            IMLVideoChannelService.LIZ.getClass();
            callResult.value = C1268960j19.LIZ().LIZIZ();
        }
        return (String) callScope.getCallResult().value;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJIIJZLJL(C2207191BJy c2207191BJy) {
        super.LJJIIJZLJL(c2207191BJy);
        IMLVideoChannelService.LIZ.getClass();
        C1268960j19.LIZ().LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJ(final java.lang.String r4) {
        /*
            r3 = this;
            X.1BKF r2 = r3.LJJLI()
            if (r2 == 0) goto L45
            java.lang.String r0 = "back_press"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L57
            android.os.Bundle r1 = X.C1BR0.LIZ
            if (r1 == 0) goto L55
            java.lang.String r0 = "enter_method"
            java.lang.Object r1 = r1.get(r0)
        L18:
            java.lang.String r0 = "gesture_return"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L57
            r1 = 0
        L21:
            java.lang.String r0 = "click_bottom_tab"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.c2feed.helper.ExitMethod r0 = com.ss.android.ugc.aweme.c2feed.helper.ExitMethod.CLICK_BOTTOM_TAB
            java.lang.String r4 = r0.getMethod()
        L2f:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "MLVideoChannelTab_onNewArchExit"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            X.1BKC r0 = new X.1BKC
            r0.<init>()
            r1.post(r0)
        L45:
            return
        L46:
            if (r1 == 0) goto L4f
            com.ss.android.ugc.aweme.c2feed.helper.ExitMethod r0 = com.ss.android.ugc.aweme.c2feed.helper.ExitMethod.CLICK_BACK_KEY
            java.lang.String r4 = r0.getMethod()
            goto L2f
        L4f:
            java.lang.String r0 = r3.c
            if (r0 == 0) goto L2f
            r4 = r0
            goto L2f
        L55:
            r1 = 0
            goto L18
        L57:
            r1 = 1
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelTab.LJJLIIIJ(java.lang.String):void");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        LJJLIIIJ(exitType);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILIIL(String exitType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1BKX.LIZJ(params, exitType);
        LJJLIIIJ(exitType);
    }

    public final void LJJLIIIIJ(final String str, final String str2) {
        final C1BKF c1bkfLJJLI = LJJLI();
        if (c1bkfLJJLI != null) {
            this.c = str2;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MLVideoChannelTab_onNewArchEnter");
            transmitHandler.post(new Runnable() { // from class: X.1BKB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1bkfLJJLI.li(new C1BCP(str, str2, (String) null, 12));
                }
            });
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C1BKX.LIZIZ(params, enterType);
        IMLVideoChannelService.LIZ.getClass();
        C1268960j19.LIZ().setTabEnterTime(System.currentTimeMillis());
        LJJLIIIIJ((String) params.get("enter_from"), (String) params.get("enter_method"));
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        String string;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        IMLVideoChannelService.LIZ.getClass();
        C1268960j19.LIZ().setTabEnterTime(System.currentTimeMillis());
        String string2 = null;
        if (bundle != null) {
            string = bundle.getString("enter_from");
            string2 = bundle.getString("enter_method");
        } else {
            string = null;
        }
        LJJLIIIIJ(string, string2);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        IMLVideoChannelService.LIZ.getClass();
        if (C1268960j19.LIZ().LJIJJ()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) params);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
        Context context = this.a.LIZIZ;
        if (context != null) {
            if (C1268960j19.LIZ().LJJIIZI(context)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_cache", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_mediumvideo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelTab", "com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }
}
