package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W06;
import X.C0XNL;
import X.C511690JvI;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS197S0101000_3;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhoneProtectItemAction extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        this.b.getClass();
        Integer value = PrivacySettingViewModel.L.getValue().getValue();
        if (value != null && value.intValue() == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PhoneProtectItemAction.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneProtectItemAction(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.L.getValue().observe(fragmentActivity, new C511690JvI(new ALambdaS903S0100000_19(this, 610)));
    }

    public static void LIZ(PhoneProtectItemAction phoneProtectItemAction, View view) {
        String simpleName;
        phoneProtectItemAction.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(phoneProtectItemAction, 611);
            CommonItemView commonItemView = phoneProtectItemAction.c;
            if (commonItemView != null && commonItemView.LJIIIZ() && 1 != 0) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(phoneProtectItemAction.a);
                duxAlertDialogBuilder.message("该功能无需付费使用，自称抖音客服来电让您关闭或者注销功能，下载软件的都是诈骗");
                duxAlertDialogBuilder.title("风险提示");
                duxAlertDialogBuilder.negativeButton("取消", AFLambdaS426S0000000_13.get$arr$(51));
                duxAlertDialogBuilder.positiveButton("继续关闭", new ALambdaS197S0101000_3(aLambdaS903S0100000_19, (Function1<? super Integer, Unit>) 2, 1));
                duxAlertDialogBuilder.show();
            } else {
                aLambdaS903S0100000_19.invoke(1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(phoneProtectItemAction.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PhoneProtectItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PhoneProtectItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
