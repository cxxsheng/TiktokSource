package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W06;
import X.C0W1G;
import X.C0W1N;
import X.C0W28;
import X.C0XNL;
import X.C1464905hc;
import X.C1IB2;
import X.C511670JvG;
import X.C805902yc;
import X.C820240Vzn;
import X.C820250Vzo;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FindMyWayCanBeSearchedByShareItemAction extends C0W06 {
    public static final /* synthetic */ int e = 0;
    public final CommonItemView c;
    public Integer d;

    @Override // X.C0W08
    public final boolean isVisible() {
        return true;
    }

    public final void LIZJ() {
        int i;
        if (this.a.isFinishing()) {
            return;
        }
        boolean z = false;
        if (C0W1N.LIZIZ.LIZ(0, "key_can_be_searched_by_share") == 0) {
            z = true;
        }
        String switchContentText = C1IB2.LIZ;
        C1464905hc c1464905hc = new C1464905hc(switchContentText);
        c1464905hc.LIZIZ = C1IB2.LIZIZ;
        Intrinsics.checkNotNullParameter(switchContentText, "switchContentText");
        c1464905hc.LJIIJJI = switchContentText;
        if (C805902yc.LIZ()) {
            i = R.drawable.__res_0x7f084e61;
        } else {
            i = R.drawable.__res_0x7f0830c5;
        }
        c1464905hc.LIZJ(i);
        c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
        c1464905hc.LJIIJ = !z;
        c1464905hc.LJIIIZ = z;
        c1464905hc.LJIIIIZZ = new ALambdaS903S0100000_19(this, 603);
        c1464905hc.LJI = new ALambdaS903S0100000_19(this, 604);
        C0W1G c0w1gLIZ = c1464905hc.LIZ();
        FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        c0w1gLIZ.showDialog(supportFragmentManager, "tag_can_be_found_by_share_dialog");
        LIZIZ("show");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, FindMyWayCanBeSearchedByShareItemAction.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("trigger_scene", this.b.d);
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_reflow_rec_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByShareItemAction", "com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByShareItemAction", "mob", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindMyWayCanBeSearchedByShareItemAction(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        if (C805902yc.LIZ() && commonItemView != null) {
            commonItemView.setLeftText("通过我分享的链接找到我");
        }
        this.b.getClass();
        PrivacySettingViewModel.N.getValue().observe(fragmentActivity, new C511670JvG(new ALambdaS903S0100000_19(this, 602)));
    }

    public static void LIZ(FindMyWayCanBeSearchedByShareItemAction findMyWayCanBeSearchedByShareItemAction, View view) {
        String simpleName;
        findMyWayCanBeSearchedByShareItemAction.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (findMyWayCanBeSearchedByShareItemAction.d == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, findMyWayCanBeSearchedByShareItemAction.a, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                C0W28.LIZ(findMyWayCanBeSearchedByShareItemAction.b.d, "hide_reflow");
            } else {
                if (C805902yc.LIZ()) {
                    C820250Vzo c820250Vzo = new C820250Vzo();
                    PrivacySettingViewModel privacySettingViewModel = findMyWayCanBeSearchedByShareItemAction.b;
                    c820250Vzo.LIZ = privacySettingViewModel.d;
                    c820250Vzo.LIZIZ = privacySettingViewModel.e;
                    C820240Vzn.LIZLLL("click_share_find", c820250Vzo.LIZ());
                } else {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", findMyWayCanBeSearchedByShareItemAction.b.d);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_reflow_rec_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByShareItemAction", "com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByShareItemAction", "com_ss_android_ugc_aweme_setting_ui_action_FindMyWayCanBeSearchedByShareItemAction__onClick$___twin___", "(Landroid/view/View;)V", "0");
                }
                findMyWayCanBeSearchedByShareItemAction.LIZJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(findMyWayCanBeSearchedByShareItemAction.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ui.act1.FindMyWayCanBeSearchedByShareItemAction", "com_ss_android_ugc_aweme_setting_ui_action_FindMyWayCanBeSearchedByShareItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
