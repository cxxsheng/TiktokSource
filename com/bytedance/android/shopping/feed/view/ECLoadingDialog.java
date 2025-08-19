package com.bytedance.android.shopping.feed.view;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "请使用ui-ec-widget中的ECLoadingDialog")
/* loaded from: classes52.dex */
public final class ECLoadingDialog extends Dialog implements DialogInterface.OnKeyListener {
    public final ECStatusView ecStatusView;

    public void com_bytedance_android_shopping_feed_view_ECLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_shopping_feed_view_ECLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_shopping_feed_view_ECLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_shopping_feed_view_ECLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return true;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_shopping_feed_view_ECLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_shopping_feed_view_ECLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_shopping_feed_view_ECLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECLoadingDialog(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_feed_view_ECLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_shopping_feed_view_ECLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ECLoadingDialog eCLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCLoadingDialog, false);
        }
        eCLoadingDialog.com_bytedance_android_shopping_feed_view_ECLoadingDialog__hide$___twin___();
    }

    public static void com_bytedance_android_shopping_feed_view_ECLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ECLoadingDialog eCLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCLoadingDialog, true);
        }
        eCLoadingDialog.com_bytedance_android_shopping_feed_view_ECLoadingDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_shopping_feed_view_ECLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ECLoadingDialog eCLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCLoadingDialog, false);
        }
        eCLoadingDialog.com_bytedance_android_shopping_feed_view_ECLoadingDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        setCancelable(false);
        setOnKeyListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLoadingDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentView(R.layout.__res_0x7f0d0e12);
        ECStatusView eCStatusView = (ECStatusView) findViewById(R.id.pxr);
        this.ecStatusView = eCStatusView;
        if (eCStatusView != null) {
            eCStatusView.setEmptyViewAndErrorView(context, null, null);
            eCStatusView.showLoading();
        }
    }
}
