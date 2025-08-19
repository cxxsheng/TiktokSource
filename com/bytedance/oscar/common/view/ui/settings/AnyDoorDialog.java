package com.bytedance.oscar.common.view.ui.settings;

import X.C1261570ipE;
import X.C1354005Bn;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AnyDoorDialog extends Dialog {
    public static final C1354005Bn Companion = new Object() { // from class: X.05Bn
    };
    public final String anyDoorId;

    public void com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AnyDoorDialog anyDoorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(anyDoorDialog, false);
        }
        anyDoorDialog.com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog__hide$___twin___();
    }

    public static void com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AnyDoorDialog anyDoorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(anyDoorDialog, true);
        }
        anyDoorDialog.com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog__onStart$___twin___();
    }

    public static void com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AnyDoorDialog anyDoorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(anyDoorDialog, false);
        }
        anyDoorDialog.com_bytedance_oscar_common_view_ui_settings_AnyDoorDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag("ignore_window");
        }
        setContentView(R.layout.__res_0x7f0d2771);
        setCanceledOnTouchOutside(true);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.drawable.__res_0x7f080ee5);
        }
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            float fLJ = ScreenUtils.LJ();
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            attributes.width = (int) (fLJ - (20 * resources.getDisplayMetrics().density));
        }
        ((TextView) findViewById(R.id.hwr)).setText(this.anyDoorId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._4gq_res_0x7f0ac5b9), new ACListenerS40S0100000_2(this, 1167));
    }

    public AnyDoorDialog(Context context, String str) {
        super(context);
        this.anyDoorId = str;
    }
}
