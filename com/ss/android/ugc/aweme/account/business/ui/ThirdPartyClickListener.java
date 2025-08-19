package com.ss.android.ugc.aweme.account.business.ui;

import X.AnonymousClass0418;
import X.C0V5I;
import X.C0VC4;
import X.C244500qG;
import X.InterfaceC806980VeP;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ThirdPartyClickListener implements AnonymousClass0418, InterfaceC806980VeP {
    public final Context LIZ;
    public final BaseAccountFlowFragment LIZIZ;
    public final Function0<Unit> LIZJ;
    public final C0VC4 LIZLLL;
    public String LJ;
    public Function1<? super Function0<Unit>, Unit> LJFF;

    @Override // X.InterfaceC806980VeP
    public final void LIZIZ() {
        Function1<? super Function0<Unit>, Unit> function1 = this.LJFF;
        if (function1 != null) {
            function1.invoke(new ALambdaS850S0100000_19(this, 375));
        } else {
            if (!LIZLLL(this.LJ)) {
                return;
            }
            LJ(this.LJ);
            this.LIZLLL.LIZ(this.LJ);
        }
    }

    @Override // X.InterfaceC806980VeP
    public final void LIZJ() {
        if (!Intrinsics.areEqual(this.LJ, "qzone_sns") && !Intrinsics.areEqual(this.LJ, "weixin")) {
            return;
        }
        Bundle arguments = this.LIZIZ.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZIZ;
        arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
        baseAccountFlowFragment.notifyResult(arguments, 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r3) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Ld
            int r0 = r3.hashCode()
            switch(r0) {
                case -1530308138: goto L16;
                case -1134307907: goto L21;
                case -791575966: goto L2a;
                case -471473230: goto L33;
                default: goto Ld;
            }
        Ld:
            java.lang.String r2 = ""
        Lf:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L3e
            return
        L16:
            java.lang.String r0 = "qzone_sns"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            java.lang.String r2 = "qq"
            goto Lf
        L21:
            java.lang.String r2 = "toutiao"
            boolean r0 = r3.equals(r2)
            if (r0 != 0) goto Lf
            goto Ld
        L2a:
            java.lang.String r2 = "weixin"
            boolean r0 = r3.equals(r2)
            if (r0 != 0) goto Lf
            goto Ld
        L33:
            java.lang.String r0 = "sina_weibo"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            java.lang.String r2 = "weibo"
            goto Lf
        L3e:
            com.ss.android.ugc.aweme.common.MobClick r1 = com.ss.android.ugc.aweme.common.MobClick.obtain()
            java.lang.String r0 = "sign_in"
            r1.setEventName(r0)
            r1.setLabelName(r2)
            com.ss.android.ugc.aweme.common.MobClickHelper.onEvent(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener.LJ(java.lang.String):void");
    }

    public final boolean LIZLLL(String str) {
        if (Intrinsics.areEqual("weixin", str)) {
            if (!ThirdApkUtils.isAppInstall(this.LIZ, "com.tencent.mm")) {
                DmtToast.makeNegativeToast(this.LIZ, R.string.__res_0x7f118b1e).show();
                return false;
            }
            return true;
        }
        if (Intrinsics.areEqual("qzone_sns", str)) {
            if (!ThirdApkUtils.isAppInstall(this.LIZ, "com.tencent.mobileqq")) {
                DmtToast.makeNegativeToast(this.LIZ, R.string.__res_0x7f118b1b).show();
                return false;
            }
            return true;
        }
        if (Intrinsics.areEqual("sina_weibo", str) && !ThirdApkUtils.isAppInstall(this.LIZ, "com.sina.weibo")) {
            DmtToast.makeNegativeToast(this.LIZ, R.string.__res_0x7f118b1c).show();
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(java.lang.String r12) {
        /*
            r11 = this;
            android.content.Context r0 = r11.LIZ
            boolean r0 = com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(r0)
            r5 = 0
            if (r0 != 0) goto L36
            java.lang.String r0 = "email"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r0 != 0) goto L36
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.ThirdPartyLoginOpt.LIZ()
            if (r0 == 0) goto L29
            com.bytedance.dux.toast.DuxToastV2 r0 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            android.content.Context r1 = r11.LIZ
            java.lang.String r2 = "请检查网络连接后重试"
            r3 = 0
            r9 = 252(0xfc, float:3.53E-43)
            r4 = r3
            r6 = r5
            r7 = r3
            r8 = r5
            r10 = r3
            com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r5
        L29:
            android.content.Context r1 = r11.LIZ
            r0 = 2131845674(0x7f11622a, float:1.9324776E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r1, r0)
            r0.show()
            return r5
        L36:
            boolean r0 = r11.LIZLLL(r12)
            if (r0 != 0) goto L3d
            return r5
        L3d:
            int r1 = r12.hashCode()
            r0 = -1530308138(0xffffffffa4c959d6, float:-8.732204E-17)
            if (r1 == r0) goto L9c
            r0 = -791575966(0xffffffffd0d18262, float:-2.81198633E10)
            if (r1 == r0) goto L92
            r0 = -471473230(0xffffffffe3e5e3b2, float:-8.481423E21)
            if (r1 != r0) goto La6
            java.lang.String r0 = "sina_weibo"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto La6
            r1 = 6
        L59:
            com.ss.android.ugc.aweme.account.service.ILegacyBindService r0 = com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl.LJIIJ()
            X.0VR5 r4 = r0.LIZ(r1)
            r3 = 1
            if (r4 == 0) goto La8
            int r0 = r4.LIZ()
            if (r0 != r3) goto La8
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r1 = r0.getCurrentActivity()
            java.lang.String r0 = "//webview"
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            java.lang.String r1 = "url"
            java.lang.String r0 = r4.LIZIZ()
            r2.withParam(r1, r0)
            java.lang.String r0 = "show_load_dialog"
            r2.withParam(r0, r3)
            java.lang.String r0 = "hide_nav_bar"
            r2.withParam(r0, r3)
            java.lang.String r0 = "hide_status_bar"
            r2.withParam(r0, r3)
            r2.open()
            return r5
        L92:
            java.lang.String r0 = "weixin"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto La6
            r1 = 5
            goto L59
        L9c:
            java.lang.String r0 = "qzone_sns"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto La6
            r1 = 4
            goto L59
        La6:
            r1 = 0
            goto L59
        La8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener.LJFF(java.lang.String):boolean");
    }

    @Override // X.AnonymousClass0418
    public final void LIZ(View view, String platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        if (NoDoubleClickUtils.isDoubleClick(view) || !LJFF(platform)) {
            return;
        }
        if (Intrinsics.areEqual(platform, "retrieve_account")) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ, C244500qG.LIZ);
            smartRouteBuildRoute.withParam("enter_from", "login_panel");
            smartRouteBuildRoute.open();
            return;
        }
        if (Intrinsics.areEqual(platform, "email")) {
            Function0<Unit> function0 = this.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            C0V5I.LJI(this.LIZIZ);
            return;
        }
        this.LJ = platform;
        if (!Intrinsics.areEqual(platform, "qzone_sns") && !Intrinsics.areEqual(platform, "weixin")) {
            LIZIZ();
            return;
        }
        ThirdPartyUtil thirdPartyUtil = ThirdPartyUtil.LIZ;
        Context context = this.LIZ;
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZIZ;
        thirdPartyUtil.getClass();
        ThirdPartyUtil.LIZLLL(context, platform, false, baseAccountFlowFragment, this);
    }

    public ThirdPartyClickListener(Context context, BaseAccountFlowFragment baseFragment, Function0<Unit> function0, C0VC4 toLogin) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
        Intrinsics.checkNotNullParameter(toLogin, "toLogin");
        this.LIZ = context;
        this.LIZIZ = baseFragment;
        this.LIZJ = function0;
        this.LIZLLL = toLogin;
        this.LJ = "";
    }
}
