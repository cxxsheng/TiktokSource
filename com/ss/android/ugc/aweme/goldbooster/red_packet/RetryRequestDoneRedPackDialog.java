package com.ss.android.ugc.aweme.goldbooster.red_packet;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RetryRequestDoneRedPackDialog extends Dialog {
    public final Function0<Unit> clickRetryBtnCallback;

    public void com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RetryRequestDoneRedPackDialog retryRequestDoneRedPackDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(retryRequestDoneRedPackDialog, false);
        }
        retryRequestDoneRedPackDialog.com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RetryRequestDoneRedPackDialog retryRequestDoneRedPackDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(retryRequestDoneRedPackDialog, true);
        }
        retryRequestDoneRedPackDialog.com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RetryRequestDoneRedPackDialog retryRequestDoneRedPackDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(retryRequestDoneRedPackDialog, false);
        }
        retryRequestDoneRedPackDialog.com_ss_android_ugc_aweme_goldbooster_red_packet_RetryRequestDoneRedPackDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d14ca);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) findViewById(R.id._24z_res_0x7f0abceb);
        if (textView != null) {
            textView.setText("网络异常");
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT_BOLD;
            }
            textView.setTypeface(fontSync);
        }
        TextView textView2 = (TextView) findViewById(R.id._24y_res_0x7f0abcea);
        if (textView2 != null) {
            textView2.setText("点击重试按钮");
        }
        TextView textView3 = (TextView) findViewById(R.id._24w_res_0x7f0abce8);
        if (textView3 != null) {
            textView3.setText("重试");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 2289));
        }
        View viewFindViewById = findViewById(R.id._24x_res_0x7f0abce9);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.nfh);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2290));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryRequestDoneRedPackDialog(Context context, Function0<Unit> clickRetryBtnCallback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickRetryBtnCallback, "clickRetryBtnCallback");
        this.clickRetryBtnCallback = clickRetryBtnCallback;
    }
}
