package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W06;
import X.C0W1G;
import X.C0W5X;
import X.C0XNL;
import X.C1464905hc;
import X.C2397761Imx;
import X.C511700JvJ;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyEnterpriseStatusItemAction extends C0W06 {
    public final CommonItemView c;
    public Boolean d;
    public Boolean e;

    public final void LIZ() {
        CommonItemView commonItemView;
        Boolean bool = this.d;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(this.e, bool2)) {
            Boolean bool3 = this.d;
            Boolean bool4 = Boolean.FALSE;
            if (Intrinsics.areEqual(bool3, bool4) && Intrinsics.areEqual(this.e, bool4) && (commonItemView = this.c) != null) {
                commonItemView.setVisibility(8);
                return;
            }
            return;
        }
        CommonItemView commonItemView2 = this.c;
        if (commonItemView2 == null) {
            return;
        }
        commonItemView2.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    @Override // X.C0W08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isVisible() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel r0 = r3.b
            r0.getClass()
            androidx.lifecycle.MutableLiveData r0 = com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel.el1()
            java.lang.Object r0 = r0.getValue()
            r2 = 1
            if (r0 != 0) goto L68
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            X.0W4v r0 = r0.getB2CService()
            int r0 = r0.LIZ()
            if (r0 == 0) goto L80
        L1e:
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService r0 = r0.getExperimentService()
            r0.LJJIIZI()
            r1 = 1
        L2a:
            com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel r0 = r3.b
            r0.getClass()
            androidx.lifecycle.MutableLiveData r0 = com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel.dl1()
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L4e
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            X.0W4v r0 = r0.getB2CService()
            int r0 = r0.LIZLLL()
            if (r0 == 0) goto L66
        L47:
            r0 = 1
        L48:
            if (r1 != 0) goto L4d
            if (r0 != 0) goto L4d
            r2 = 0
        L4d:
            return r2
        L4e:
            com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel r0 = r3.b
            r0.getClass()
            androidx.lifecycle.MutableLiveData r0 = com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel.dl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L47
            int r0 = r0.intValue()
            if (r0 == 0) goto L66
            goto L47
        L66:
            r0 = 0
            goto L48
        L68:
            com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel r0 = r3.b
            r0.getClass()
            androidx.lifecycle.MutableLiveData r0 = com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel.el1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L1e
            int r0 = r0.intValue()
            if (r0 == 0) goto L80
            goto L1e
        L80:
            r1 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.action.PrivacyEnterpriseStatusItemAction.isVisible():boolean");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PrivacyEnterpriseStatusItemAction.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyEnterpriseStatusItemAction(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.el1().observe(fragmentActivity, new C511700JvJ(new ALambdaS903S0100000_19(this, 618)));
        this.b.getClass();
        PrivacySettingViewModel.dl1().observe(fragmentActivity, new C511700JvJ(new ALambdaS903S0100000_19(this, 619)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(final PrivacyEnterpriseStatusItemAction privacyEnterpriseStatusItemAction, View view) {
        privacyEnterpriseStatusItemAction.getClass();
        String simpleName = null;
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            privacyEnterpriseStatusItemAction.b.getClass();
            Integer num = (Integer) PrivacySettingViewModel.dl1().getValue();
            boolean z = false;
            if (num != null && num.intValue() == 0) {
                String string = privacyEnterpriseStatusItemAction.a.getString(R.string.__res_0x7f117e0f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1464905hc c1464905hc = new C1464905hc(string);
                c1464905hc.LIZIZ = privacyEnterpriseStatusItemAction.a.getString(R.string.__res_0x7f117e0e);
                String string2 = privacyEnterpriseStatusItemAction.a.getString(R.string.__res_0x7f117e0d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c1464905hc.LIZLLL(string2);
                c1464905hc.LIZJ(R.drawable.__res_0x7f08585c);
                privacyEnterpriseStatusItemAction.b.getClass();
                Integer num2 = (Integer) PrivacySettingViewModel.el1().getValue();
                if (num2 != null && num2.intValue() == 1) {
                    z = true;
                }
                c1464905hc.LJIIIZ = z;
                c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(471);
                c1464905hc.LJI = new ALambdaS903S0100000_19(privacyEnterpriseStatusItemAction, 620);
                C0W1G c0w1gLIZ = c1464905hc.LIZ();
                FragmentManager supportFragmentManager = privacyEnterpriseStatusItemAction.a.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                c0w1gLIZ.showDialog(supportFragmentManager, "tag_nearby_dispatch_dialog");
            } else {
                privacyEnterpriseStatusItemAction.b.c.LIZLLL(1000L);
                C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(new C0W5X() { // from class: X.0W1f
                    @Override // X.C0W5X
                    public final boolean S() {
                        return false;
                    }

                    @Override // X.C0W5X
                    public final void onFailed(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.a.b.c.LIZ();
                        DmtToast.makeNeutralToast(this.a.a, R.string.__res_0x7f117d7e).show();
                    }

                    @Override // X.C0W5X
                    public final void onSuccess(PushSettings settings) {
                        Intrinsics.checkNotNullParameter(settings, "settings");
                        this.a.b.c.LJ();
                        ViewOnClickListenerC820700W1h viewOnClickListenerC820700W1h = new ViewOnClickListenerC820700W1h();
                        FragmentTransaction fragmentTransactionBeginTransaction = this.a.a.getSupportFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                        fragmentTransactionBeginTransaction.replace(R.id.un6, viewOnClickListenerC820700W1h, (String) null);
                        fragmentTransactionBeginTransaction.addToBackStack(null);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                }, false, false, "");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(privacyEnterpriseStatusItemAction.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyEnterpriseStatusItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyEnterpriseStatusItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
