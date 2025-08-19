package com.bytedance.oscar.common.view.panel;

import X.C1261570ipE;
import X.C1354205Bp;
import X.C818860VxZ;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RecordKillAppDialog extends Dialog {
    public static final C1354205Bp Companion = new Object() { // from class: X.05Bp
    };
    public View rootView;

    public void com_bytedance_oscar_common_view_panel_RecordKillAppDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_oscar_common_view_panel_RecordKillAppDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_oscar_common_view_panel_RecordKillAppDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_oscar_common_view_panel_RecordKillAppDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_oscar_common_view_panel_RecordKillAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_oscar_common_view_panel_RecordKillAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_oscar_common_view_panel_RecordKillAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public RecordKillAppDialog(Context context) {
        super(context);
    }

    public static void INVOKESPECIAL_com_bytedance_oscar_common_view_panel_RecordKillAppDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_oscar_common_view_panel_RecordKillAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RecordKillAppDialog recordKillAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(recordKillAppDialog, false);
        }
        recordKillAppDialog.com_bytedance_oscar_common_view_panel_RecordKillAppDialog__hide$___twin___();
    }

    public static void com_bytedance_oscar_common_view_panel_RecordKillAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RecordKillAppDialog recordKillAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(recordKillAppDialog, true);
        }
        recordKillAppDialog.com_bytedance_oscar_common_view_panel_RecordKillAppDialog__onStart$___twin___();
    }

    public static void com_bytedance_oscar_common_view_panel_RecordKillAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RecordKillAppDialog recordKillAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(recordKillAppDialog, false);
        }
        recordKillAppDialog.com_bytedance_oscar_common_view_panel_RecordKillAppDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d2778, null);
        this.rootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwNpe();
        }
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag("ignore_window");
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.drawable.__res_0x7f080ee5);
        }
        View view = this.rootView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5y)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS57S0100000_20(this, 54));
        }
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            int iLJ = ScreenUtils.LJ();
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            attributes.width = iLJ - ((int) (30 * resources.getDisplayMetrics().density));
        }
    }
}
