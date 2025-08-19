package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UploadDialog extends Dialog {
    public ImageView closeBtn;
    public DmtStatusView statusView;

    public void com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final ImageView getCloseBtn() {
        return this.closeBtn;
    }

    public final DmtStatusView getStatusView() {
        return this.statusView;
    }

    public final void setCloseBtn(ImageView imageView) {
        this.closeBtn = imageView;
    }

    public final void setStatusView(DmtStatusView dmtStatusView) {
        this.statusView = dmtStatusView;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(UploadDialog uploadDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(uploadDialog, false);
        }
        uploadDialog.com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(UploadDialog uploadDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(uploadDialog, true);
        }
        uploadDialog.com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(UploadDialog uploadDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(uploadDialog, false);
        }
        uploadDialog.com_ss_android_ugc_aweme_im_sdk_widget_UploadDialog__onStop$___twin___();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UploadDialog(Context context) {
        this(context, R.style.__res_0x7f12016e);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1ca3);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        this.closeBtn = (ImageView) findViewById(R.id.close);
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.uje);
        this.statusView = dmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        ImageView imageView = this.closeBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2930));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
