package com.bytedance.user.engagement.widget.view;

import X.C0WH4;
import X.C1261570ipE;
import X.C463080Hz5;
import X.C818860VxZ;
import Y.ADListenerS429S0200000_20;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class BaseSysPermissionDialog extends Dialog {
    public final String TAG;
    public boolean activeDismissed;
    public final C0WH4 config;

    public void com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getActiveDismissed() {
        return this.activeDismissed;
    }

    public final C0WH4 getConfig() {
        return this.config;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void setActiveDismissed(boolean z) {
        this.activeDismissed = z;
    }

    public static void INVOKESPECIAL_com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BaseSysPermissionDialog baseSysPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseSysPermissionDialog, false);
        }
        baseSysPermissionDialog.com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog__hide$___twin___();
    }

    public static void com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BaseSysPermissionDialog baseSysPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseSysPermissionDialog, true);
        }
        baseSysPermissionDialog.com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog__onStart$___twin___();
    }

    public static void com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BaseSysPermissionDialog baseSysPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseSysPermissionDialog, false);
        }
        baseSysPermissionDialog.com_bytedance_user_engagement_widget_view_BaseSysPermissionDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSysPermissionDialog(C0WH4 config) {
        super(config.LIZ, R.style.__res_0x7f120b2a);
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.TAG = "BaseSysPermissionDialog";
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0WH4 c0wh4 = this.config;
        ((TextView) findViewById(R.id._26d_res_0x7f0abd26)).setText(c0wh4.LIZIZ);
        ((TextView) findViewById(R.id._25__res_0x7f0abd22)).setText(c0wh4.LIZJ);
        ((TextView) findViewById(R.id._26a_res_0x7f0abd23)).setText(c0wh4.LIZLLL);
        ImageView imageView = (ImageView) findViewById(R.id.lnl);
        imageView.setImageResource(c0wh4.LJ);
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("previewImg.maxWidth:");
        sb.append(imageView.getMaxWidth());
        sb.append(" previewImg.maxHeight:");
        sb.append(imageView.getMaxHeight());
        C463080Hz5.LIZ(tag, StringBuilderCache.release(sb));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(81);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        }
        C463080Hz5.LIZ(getTAG(), "canceledOnTouchOutSide:" + c0wh4.LJI + " disableBackBtn:" + c0wh4.LJII);
        setCanceledOnTouchOutside(c0wh4.LJI);
        setCancelable(c0wh4.LJII ^ true);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS429S0200000_20(this, c0wh4, 4));
    }

    /* renamed from: onCreate$lambda-2$lambda-1, reason: not valid java name */
    public static final void m653onCreate$lambda2$lambda1(BaseSysPermissionDialog this$0, C0WH4 this_with, DialogInterface dialogInterface) {
        Function1<String, Unit> function1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        C463080Hz5.LIZ(this$0.TAG, Intrinsics.stringPlus("on dialog dismiss,activeDismissed:", Boolean.valueOf(this$0.activeDismissed)));
        if (!this$0.activeDismissed && (function1 = this_with.LJIIIIZZ) != null) {
            function1.invoke("user dismiss");
        }
    }
}
