package com.ss.android.ugc.aweme.goldbooster.popup;

import X.AbstractC1022380cbR;
import X.C0LNW;
import X.C112J;
import X.C1141860fi9;
import X.C1141870fiA;
import X.C439980H6z;
import X.C779860Ubl;
import X.C856600XcF;
import X.C959790ayU;
import X.C963110b3q;
import X.C997103oM;
import Y.AConsumerS112S0100000_25;
import Y.ADListenerS218S0300000_25;
import android.os.BaseBundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.manager.RedPacketLandingManager;
import com.ss.android.ugc.aweme.goldbooster.settings.LostUserBigRedPacketPopupSettings;
import com.ss.android.ugc.aweme.goldbooster_api.popup.BigRedPacketCompensateTrigger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS13S0101100_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LostUserBigRedPacketDialogTask extends AbstractC1022380cbR {
    public C1141870fiA a;
    public boolean b;
    public long c;
    public long d;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.c);
        this.c = System.currentTimeMillis();
        C1141860fi9.LJII("pre_request_luck_draw", "lost_user", -99, -99, Boolean.FALSE, this.b, iCurrentTimeMillis, (int) (System.currentTimeMillis() - this.d), 0, 0, "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C963110b3q c963110b3q = IncentiveFeedPopupManager.LIZ;
        IncentiveFeedPopupManager.LIZJ(1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS13S0101100_25(jCurrentTimeMillis, this, iCurrentTimeMillis, 3), 64), new AConsumerS112S0100000_25((Function1) new ALambdaS13S0101100_25(jCurrentTimeMillis, this, iCurrentTimeMillis, 4), 64));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        boolean z;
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
        this.c = System.currentTimeMillis();
        this.d = System.currentTimeMillis();
        BigRedPacketCompensateTrigger bigRedPacketCompensateTrigger = BigRedPacketCompensateTrigger.LIZ;
        bigRedPacketCompensateTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(bigRedPacketCompensateTrigger));
        if (baseBundle != null) {
            z = baseBundle.getBoolean("is_compensate");
        } else {
            z = false;
        }
        this.b = z;
        if (!((C959790ayU) LostUserBigRedPacketPopupSettings.LIZIZ.getValue()).LIZIZ()) {
            C1141860fi9.LJFF("can_show_red_packet", "not_hit_exp", "lost_user", -99, -99, Boolean.FALSE, false, iCurrentTimeMillis, 0, 0, 0, "", "");
            return false;
        }
        long jLIZIZ = C439980H6z.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get last active time, time = ");
        sb.append(jLIZIZ);
        ALog.i("LostUserBigRedPacketDialogTask", StringBuilderCache.release(sb));
        C439980H6z.LIZIZ.storeLong("last_active_time", System.currentTimeMillis());
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            if (jLIZIZ > 0) {
                if (System.currentTimeMillis() - jLIZIZ > r6.LIZ() * 86400000) {
                    C1141860fi9.LJII("can_show_red_packet", "lost_user", -99, -99, Boolean.FALSE, false, iCurrentTimeMillis, 0, 0, 0, "");
                    return true;
                }
                C1141860fi9.LJFF("can_show_red_packet", "inactive_time_not_match", "lost_user", -99, -99, Boolean.FALSE, false, iCurrentTimeMillis, 0, 0, 0, "", "");
                return false;
            }
            C1141860fi9.LJFF("can_show_red_packet", "last_active_time_less_than_zero", "lost_user", -99, -99, Boolean.FALSE, false, iCurrentTimeMillis, 0, 0, 0, "", "");
            return false;
        }
        ALog.i("LostUserBigRedPacketDialogTask", "is teen_mode");
        C1141860fi9.LJFF("can_show_red_packet", "is_teen_or_guest_mode", "lost_user", -99, -99, Boolean.FALSE, false, iCurrentTimeMillis, 0, 0, 0, "", "");
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.c = System.currentTimeMillis();
        if (this.a != null && context.LIZJ() != null) {
            try {
                FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                Intrinsics.checkNotNull(fragmentActivityLIZJ);
                C1141870fiA c1141870fiA = this.a;
                Intrinsics.checkNotNull(c1141870fiA);
                BigRedPacketDialog bigRedPacketDialog = new BigRedPacketDialog(fragmentActivityLIZJ, "lost_user", c1141870fiA, AFLambdaS323S0000000_25.get$arr$(290), AFLambdaS323S0000000_25.get$arr$(291), null, true, this.b, this.c, this.d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bigRedPacketDialog);
                C1141870fiA c1141870fiA2 = this.a;
                if (c1141870fiA2 != null) {
                    numValueOf = Integer.valueOf(c1141870fiA2.LJIJJLI());
                } else {
                    numValueOf = null;
                }
                RedPacketLandingManager redPacketLandingManager = RedPacketLandingManager.LIZ;
                RedPacketLandingManager.LIZJ(numValueOf, wrapper, "lost_user", this.b);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bigRedPacketDialog, new ADListenerS218S0300000_25(numValueOf, this, wrapper, 1));
                ALog.i("LostUserBigRedPacketDialogTask", "lost red packet is showed");
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.los1", "spop1v", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showPopView:");
                sb.append(th);
                C779860Ubl.LIZIZ("LostUserBigRedPacketDialogTask", StringBuilderCache.release(sb));
                wrapper.LIZIZ();
                return;
            }
        }
        wrapper.LIZIZ();
    }
}
