package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W06;
import X.C0W1G;
import X.C0XNL;
import X.C1464905hc;
import X.C19512111Fk;
import X.C511740JvN;
import X.C805902yc;
import X.C820240Vzn;
import X.C820250Vzo;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyVisitorItemAction extends C0W06 {
    public final CommonItemView c;
    public boolean d;

    @Override // X.C0W08
    public final boolean isVisible() {
        if (C805902yc.LIZ() && C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PrivacyVisitorItemAction.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyVisitorItemAction(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.T.getValue().observe(fragmentActivity, new C511740JvN(new ALambdaS903S0100000_19(this, 646)));
    }

    public static void LIZ(PrivacyVisitorItemAction privacyVisitorItemAction, View view) {
        String simpleName;
        String string;
        Context context;
        privacyVisitorItemAction.getClass();
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L) && !privacyVisitorItemAction.a.isFinishing()) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            PrivacySettingViewModel privacySettingViewModel = privacyVisitorItemAction.b;
            c820250Vzo.LIZ = privacySettingViewModel.d;
            c820250Vzo.LIZIZ = privacySettingViewModel.e;
            C820240Vzn.LIZLLL("click_visitor_record", c820250Vzo.LIZ());
            CommonItemView commonItemView = privacyVisitorItemAction.c;
            if (commonItemView == null || (context = commonItemView.getContext()) == null || (string = context.getString(R.string.__res_0x7f116c62)) == null) {
                string = "主页访客记录";
            }
            C1464905hc c1464905hc = new C1464905hc(string);
            c1464905hc.LIZIZ = "关闭后，无法查看自己主页的访客记录。查看他人主页时也不会留下记录。";
            c1464905hc.LIZLLL = 0;
            c1464905hc.LJIIJJI = string;
            c1464905hc.LIZJ(R.drawable.__res_0x7f084e60);
            c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
            boolean z = privacyVisitorItemAction.d;
            c1464905hc.LJIIJ = !z;
            c1464905hc.LJIIIZ = z;
            c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(480);
            c1464905hc.LJI = new ALambdaS903S0100000_19(privacyVisitorItemAction, 647);
            C0W1G c0w1gLIZ = c1464905hc.LIZ();
            FragmentManager supportFragmentManager = privacyVisitorItemAction.a.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c0w1gLIZ.showDialog(supportFragmentManager, "PrivacyVisitorItemAction");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(privacyVisitorItemAction.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyVisitorItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyVisitorItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
