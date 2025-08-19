package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.birthdaywishes;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressTextView;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DownloadProgressDialog extends Dialog {
    public void com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadProgressDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DownloadProgressDialog downloadProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadProgressDialog, false);
        }
        downloadProgressDialog.com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DownloadProgressDialog downloadProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadProgressDialog, true);
        }
        downloadProgressDialog.com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DownloadProgressDialog downloadProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadProgressDialog, false);
        }
        downloadProgressDialog.com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_DownloadProgressDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1783);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.mnn), new ACListenerS40S0100000_2(this, 2370));
    }

    public final void setProgress(float f) {
        ((CircleProgressTextView) findViewById(R.id.kf__res_0x7f0a4712)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white));
        ((CircleProgressView) findViewById(R.id.kf__res_0x7f0a4712)).setProgress(f);
    }
}
