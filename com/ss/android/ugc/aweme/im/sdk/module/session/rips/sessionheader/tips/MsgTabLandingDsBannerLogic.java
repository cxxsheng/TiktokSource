package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C14PK;
import X.C1726060uuP;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C969810bEe;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLandingDSBannerSettings;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.LandingDsBannerManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.SimplePriorityLogic;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MsgTabLandingDsBannerLogic extends SimplePriorityLogic<C969810bEe> {
    public boolean cancel;

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS399S0000000_41.get$arr$(44));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS399S0000000_41.get$arr$(45));
    }

    public final void handleOnCancel() {
        this.cancel = true;
        requestCheckPriority();
        LandingDsBannerManager.LIZLLL();
        LandingDsBannerManager.LIZJ("dismiss", "");
    }

    @Override // com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check canShow: ");
        sb.append(LandingDsBannerManager.LIZIZ());
        sb.append(" cancel:");
        sb.append(this.cancel);
        IMLog.i(StringBuilderCache.release(sb));
        if (LandingDsBannerManager.LIZIZ() && !this.cancel) {
            return true;
        }
        return false;
    }

    public final void handleOnConfirm() {
        Lazy lazy = LandingDsBannerManager.LIZ;
        PackageManager packageManager = null;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        Lazy lazy2 = ImLandingDSBannerSettings.LIZIZ;
        String strLIZ = ((C14PK) lazy2.getValue()).LIZ();
        String strLIZIZ = ((C14PK) lazy2.getValue()).LIZIZ();
        if (strLIZ != null && strLIZIZ != null) {
            if (context != null) {
                packageManager = context.getPackageManager();
            }
            boolean z = false;
            if (packageManager != null) {
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, strLIZ, 0) != null) {
                        z = true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.lan26", "isapkins3", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.LIZJ("get packageinfo error");
                }
            }
            if (z) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("snssdk1349://notification"));
                if (context != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
                LandingDsBannerManager.LIZJ("click", "duoshan");
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "message");
                c1849320y7D.LJJIFFI("enter_method", "banner");
                C1866710yZG.LJFF("duoshan_jump", c1849320y7D.builder());
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append("&enter_from=");
            sb.append("message");
            C1726060uuP.LIZIZ(StringBuilderCache.release(sb), "download_duoshan");
            LandingDsBannerManager.LIZJ("click", "duoshan_download");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgTabLandingDsBannerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
