package com.bytedance.oscar.common.view.ui.settings;

import X.C1261570ipE;
import X.C1353905Bm;
import X.C818860VxZ;
import Y.ACListenerS32S0200000_19;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import com.GlobalProxyLancet;
import com.bytedance.oscar.logger.LLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class PassportDialog extends Dialog {
    public static final C1353905Bm Companion = new Object() { // from class: X.05Bm
    };
    public final AccountActivity activity;
    public final int position;

    public void com_bytedance_oscar_common_view_ui_settings_PassportDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_oscar_common_view_ui_settings_PassportDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_oscar_common_view_ui_settings_PassportDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_oscar_common_view_ui_settings_PassportDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_oscar_common_view_ui_settings_PassportDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_oscar_common_view_ui_settings_PassportDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_oscar_common_view_ui_settings_PassportDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_oscar_common_view_ui_settings_PassportDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_oscar_common_view_ui_settings_PassportDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PassportDialog passportDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(passportDialog, false);
        }
        passportDialog.com_bytedance_oscar_common_view_ui_settings_PassportDialog__hide$___twin___();
    }

    public static void com_bytedance_oscar_common_view_ui_settings_PassportDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PassportDialog passportDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(passportDialog, true);
        }
        passportDialog.com_bytedance_oscar_common_view_ui_settings_PassportDialog__onStart$___twin___();
    }

    public static void com_bytedance_oscar_common_view_ui_settings_PassportDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PassportDialog passportDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(passportDialog, false);
        }
        passportDialog.com_bytedance_oscar_common_view_ui_settings_PassportDialog__onStop$___twin___();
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
        setContentView(R.layout.__res_0x7f0d2777);
        setCanceledOnTouchOutside(true);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.drawable.__res_0x7f080ee5);
        }
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            attributes.width = -1;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.c9f), new CompoundButton.OnCheckedChangeListener() { // from class: X.0Vx2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Ref.IntRef intRef2 = intRef;
                int i = 0;
                if (z) {
                    LLog.LIZIZ("PassportDialog", "Checked", new Object[0]);
                    i = 1;
                } else {
                    LLog.LIZIZ("PassportDialog", "not Checked", new Object[0]);
                }
                intRef2.element = i;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._4gq_res_0x7f0ac5b9), new ACListenerS32S0200000_19(this, intRef, 1));
    }

    public PassportDialog(AccountActivity accountActivity, int i) {
        super(accountActivity);
        this.activity = accountActivity;
        this.position = i;
    }
}
