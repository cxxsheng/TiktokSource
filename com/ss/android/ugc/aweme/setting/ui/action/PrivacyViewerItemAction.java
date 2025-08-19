package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W06;
import X.C0W1G;
import X.C0XNL;
import X.C114G;
import X.C1464905hc;
import X.C511730JvM;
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
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyViewerItemAction extends C0W06 {
    public final CommonItemView c;
    public boolean d;

    @Override // X.C0W08
    public final boolean isVisible() {
        if (C805902yc.LIZ() && C114G.LIZIZ.LJII()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PrivacyViewerItemAction.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyViewerItemAction(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.U.getValue().observe(fragmentActivity, new C511730JvM(new ALambdaS903S0100000_19(this, 644)));
    }

    public static void LIZ(PrivacyViewerItemAction privacyViewerItemAction, View view) {
        String simpleName;
        String string;
        String string2;
        Context context;
        privacyViewerItemAction.getClass();
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L) && !privacyViewerItemAction.a.isFinishing()) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            PrivacySettingViewModel privacySettingViewModel = privacyViewerItemAction.b;
            c820250Vzo.LIZ = privacySettingViewModel.d;
            c820250Vzo.LIZIZ = privacySettingViewModel.e;
            C820240Vzn.LIZLLL("click_work_browsing", c820250Vzo.LIZ());
            CommonItemView commonItemView = privacyViewerItemAction.c;
            if (commonItemView == null || (context = commonItemView.getContext()) == null || (string = context.getString(R.string.__res_0x7f116c61)) == null) {
                string = "作品浏览记录";
            }
            MomentService momentService = MomentService.INSTANCE;
            if (momentService.LJIIL()) {
                string2 = BrandService.INSTANCE.getString("关闭后，将看不到自己作品的浏览记录。你看他人作品也不会留下浏览记录。浏览记录仅对已关注的人有效。{social_brand}的浏览记录不受本开关影响。");
            } else if (momentService.LJFF()) {
                string2 = "关闭后，将看不到自己作品的浏览记录。你看他人作品也不会留下浏览记录。浏览记录仅对已关注的人有效。";
            } else {
                BrandService brandService = BrandService.INSTANCE;
                brandService.getClass();
                string2 = brandService.getString("关闭后，将看不到自己作品的浏览记录。你看他人作品也不会留下浏览记录。浏览记录仅对已关注的人有效。密友{social_brand}的浏览记录不受本开关影响。", BrandService.LIZIZ);
            }
            C1464905hc c1464905hc = new C1464905hc(string);
            c1464905hc.LIZIZ = string2;
            c1464905hc.LIZLLL = 0;
            c1464905hc.LJIIJJI = string;
            c1464905hc.LIZJ(R.drawable.__res_0x7f084e5e);
            c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
            boolean z = privacyViewerItemAction.d;
            c1464905hc.LJIIJ = !z;
            c1464905hc.LJIIIZ = z;
            c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(479);
            c1464905hc.LJI = new ALambdaS903S0100000_19(privacyViewerItemAction, 645);
            C0W1G c0w1gLIZ = c1464905hc.LIZ();
            FragmentManager supportFragmentManager = privacyViewerItemAction.a.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c0w1gLIZ.showDialog(supportFragmentManager, "PrivacyViewerItemAction");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(privacyViewerItemAction.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyViewerItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyViewerItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
