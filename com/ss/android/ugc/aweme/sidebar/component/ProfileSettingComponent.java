package com.ss.android.ugc.aweme.sidebar.component;

import X.C849860XFl;
import X.C852090XOa;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ProfileSettingComponent extends C852090XOa {
    public Function1<? super Boolean, Unit> q;

    @Override // X.C852090XOa
    public final boolean LJJJJZI() {
        return false;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        Function1<? super Boolean, Unit> function1 = this.q;
        if (function1 != null) {
            HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LJI(function1);
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        super.LJJIJL();
        HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LIZJ(this.p.LIZLLL());
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LIZIZ(this.p.LIZLLL());
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        if (this.q == null) {
            this.q = new ALambdaS904S0100000_20(this, 311);
        }
        Function1<? super Boolean, Unit> function1 = this.q;
        if (function1 != null) {
            HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LJIIJJI(function1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileSettingComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f3  */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    @Override // X.C852090XOa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(X.InterfaceC828980WXd<X.C0XF7> r11, X.C0XF7 r12) throws org.json.JSONException {
        /*
            r10 = this;
            X.0XFl r0 = r10.a
            androidx.fragment.app.Fragment r0 = r0.LIZ
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            java.lang.String r0 = "set"
            java.lang.String r5 = "personal_homepage"
            X.C19818512Zg.onEvent(r1, r0, r5)
            X.1Imx r1 = X.C2397761Imx.LIZIZ
            X.0XFl r0 = r10.a
            androidx.fragment.app.Fragment r0 = r0.LIZ
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            android.content.Intent r1 = r1.getDouYinSettingNewVersionActivityIntent(r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r2 = "enter_method"
            java.lang.String r0 = "click_button"
            r4.appendParam(r2, r0)
            com.ss.aweme.paas.CallScope r3 = new com.ss.aweme.paas.CallScope
            r3.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r3.getHasMatched()
            java.lang.String r2 = "previous_page"
            if (r0 != 0) goto L41
            com.ss.aweme.paas.CallResult r0 = r3.getCallResult()
            r4.appendParam(r2, r5)
            r0.value = r4
        L41:
            r3.getCallResult()
            java.lang.String r3 = "enter_setting_page"
            java.util.Map r4 = r4.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.sidebar.component.ProfileSettingComponent"
            java.lang.String r6 = "com.ss.android.ugc.aweme.sidebar.component.ProfileSettingComponent"
            java.lang.String r7 = "clickSetting"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            if (r1 == 0) goto Lca
            X.0XFl r0 = r10.a
            androidx.fragment.app.Fragment r0 = r0.LIZ
            androidx.fragment.app.FragmentActivity r4 = r0.getActivity()
            java.lang.String r3 = "adCenterYellowDotStatus"
            r0 = 0
            r1.putExtra(r3, r0)
            X.0XFl r0 = r10.a
            boolean r0 = r0.LJFF
            java.lang.String r3 = ""
            if (r0 == 0) goto Lf5
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto Lf3
            java.lang.String r6 = r0.currentShowTab()
            if (r6 == 0) goto Lf3
            int r5 = r6.hashCode()
            r0 = -376425896(0xffffffffe9903258, float:-2.1790382E25)
            if (r5 == r0) goto Le8
            r0 = 910467728(0x3644a290, float:2.93009E-6)
            if (r5 == r0) goto Ldd
            r0 = 1491203484(0x58e1f59c, float:1.98756E15)
            if (r5 != r0) goto Lf3
            java.lang.String r0 = "homepage_notification"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Lf3
            java.lang.String r0 = "navigation_notification"
        L98:
            r1.putExtra(r2, r0)
            X.0Wa9 r0 = r10.LJJIII()
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.getEnterMethod()
            if (r0 == 0) goto La8
            r3 = r0
        La8:
            java.lang.String r0 = "enter_sidebar_method"
            r1.putExtra(r0, r3)
            X.0Wa9 r0 = r10.LJJIII()
            if (r0 == 0) goto Lda
            long r2 = r0.LJJJJIZL()
        Lb7:
            java.lang.String r0 = "enter_sidebar_time"
            r1.putExtra(r0, r2)
            if (r4 == 0) goto Lca
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r4, r1)
            r1 = 2130772653(0x7f0102ad, float:1.714843E38)
            r0 = 2130772654(0x7f0102ae, float:1.7148433E38)
            r4.overridePendingTransition(r1, r0)
        Lca:
            com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy r0 = com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy.INSTANCE
            X.0XOZ r1 = r0.getSideBarBridge()
            X.0XOb r0 = r10.p
            java.lang.String r0 = r0.LIZLLL()
            r1.LIZ(r0)
            return
        Lda:
            r2 = -1
            goto Lb7
        Ldd:
            java.lang.String r0 = "homepage_home"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Lf3
            java.lang.String r0 = "navigation_home"
            goto L98
        Le8:
            java.lang.String r0 = "homepage_profile"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Lf3
            java.lang.String r0 = "navigation_personal"
            goto L98
        Lf3:
            r0 = r3
            goto L98
        Lf5:
            java.lang.String r0 = "navigation_personal_old"
            goto L98
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.ProfileSettingComponent.LJJJLL(X.0WXd, X.0XF7):void");
    }
}
