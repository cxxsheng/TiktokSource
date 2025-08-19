package com.ss.android.ugc.aweme.profile.ui;

import X.C1261570ipE;
import X.C1283904tW;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class EnterpriseTransformBusinessHourDialog extends Dialog {
    public static final C1283904tW Companion = new Object() { // from class: X.04tW
    };
    public final OfflineInfo.Content content;

    public void com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final OfflineInfo.Content getContent() {
        return this.content;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(EnterpriseTransformBusinessHourDialog enterpriseTransformBusinessHourDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(enterpriseTransformBusinessHourDialog, false);
        }
        enterpriseTransformBusinessHourDialog.com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(EnterpriseTransformBusinessHourDialog enterpriseTransformBusinessHourDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(enterpriseTransformBusinessHourDialog, true);
        }
        enterpriseTransformBusinessHourDialog.com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(EnterpriseTransformBusinessHourDialog enterpriseTransformBusinessHourDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(enterpriseTransformBusinessHourDialog, false);
        }
        enterpriseTransformBusinessHourDialog.com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformBusinessHourDialog__onStop$___twin___();
    }

    private final DmtTextView createContentView(String str) {
        DmtTextView dmtTextView = new DmtTextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new LinearLayout.LayoutParams(-2, -2));
        if (str == null) {
            str = "";
        }
        dmtTextView.setText(str);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.TextReverse2));
        dmtTextView.setTextSize(1, 14.0f);
        return dmtTextView;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2a5c);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        String title = this.content.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._2ja_res_0x7f0ab982), new ACListenerS40S0100000_2(this, 3544));
        String content = this.content.getContent();
        if (content != null) {
            ((ViewGroup) findViewById(R.id.lpe)).addView(createContentView(content));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseTransformBusinessHourDialog(OfflineInfo.Content content, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        this.content = content;
    }

    @JvmStatic
    public static final void show(OfflineInfo.Content content, Context context) {
        Companion.getClass();
        if (content != null && context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new EnterpriseTransformBusinessHourDialog(content, context));
        }
    }
}
