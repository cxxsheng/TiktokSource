package com.minigame.merge.miniapp.view;

import X.C1261570ipE;
import X.C492840JEh;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RightAgeDialog extends Dialog {
    public int mHeightPx;
    public int mWidthPx;

    public void com_minigame_merge_miniapp_view_RightAgeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_minigame_merge_miniapp_view_RightAgeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_minigame_merge_miniapp_view_RightAgeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_minigame_merge_miniapp_view_RightAgeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_minigame_merge_miniapp_view_RightAgeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_minigame_merge_miniapp_view_RightAgeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_minigame_merge_miniapp_view_RightAgeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_view_RightAgeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_minigame_merge_miniapp_view_RightAgeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RightAgeDialog rightAgeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(rightAgeDialog, false);
        }
        rightAgeDialog.com_minigame_merge_miniapp_view_RightAgeDialog__hide$___twin___();
    }

    public static void com_minigame_merge_miniapp_view_RightAgeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RightAgeDialog rightAgeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(rightAgeDialog, true);
        }
        rightAgeDialog.com_minigame_merge_miniapp_view_RightAgeDialog__onStart$___twin___();
    }

    public static void com_minigame_merge_miniapp_view_RightAgeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RightAgeDialog rightAgeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(rightAgeDialog, false);
        }
        rightAgeDialog.com_minigame_merge_miniapp_view_RightAgeDialog__onStop$___twin___();
    }

    public final void setOwnerActivityLightness(float f) {
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity != null && (window = ownerActivity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.alpha = f;
            Activity ownerActivity2 = getOwnerActivity();
            if (ownerActivity2 != null && (window2 = ownerActivity2.getWindow()) != null) {
                window2.setAttributes(attributes);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RightAgeDialog(Context context, String tips) {
        Spanned spannedFromHtml;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.mWidthPx = C492840JEh.LIZ(context, 300.0f);
        this.mHeightPx = C492840JEh.LIZ(context, 372.0f);
        if (context instanceof Activity) {
            setOwnerActivity((Activity) context);
        }
        if (context.getApplicationContext().getResources().getConfiguration().orientation == 2) {
            this.mWidthPx = C492840JEh.LIZ(context, 388.0f);
            this.mHeightPx = C492840JEh.LIZ(context, 320.0f);
        }
        View viewInflate = LayoutInflater.from(context.getApplicationContext()).inflate(R.layout.__res_0x7f0d2563, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q1b), new ACListenerS40S0100000_2(this, 1240));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q1c);
        if (Build.VERSION.SDK_INT >= 24) {
            spannedFromHtml = Html.fromHtml(tips, 63);
        } else {
            spannedFromHtml = Html.fromHtml(tips);
        }
        textView.setText(spannedFromHtml);
        addContentView(viewInflate, new RelativeLayout.LayoutParams(this.mWidthPx, this.mHeightPx));
        setCancelable(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new GradientDrawable());
        }
    }
}
