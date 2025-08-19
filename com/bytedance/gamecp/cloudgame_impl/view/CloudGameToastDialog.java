package com.bytedance.gamecp.cloudgame_impl.view;

import X.C1261570ipE;
import X.C126C;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CloudGameToastDialog extends Dialog {
    public boolean attachedToWindow;
    public boolean isLynx;

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean isAttachedToWindow() {
        return this.attachedToWindow;
    }

    public final boolean isLynx() {
        return this.isLynx;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.attachedToWindow = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.attachedToWindow = false;
    }

    public final void setLynx(boolean z) {
        this.isLynx = z;
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CloudGameToastDialog cloudGameToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameToastDialog, false);
        }
        cloudGameToastDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog__hide$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CloudGameToastDialog cloudGameToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameToastDialog, true);
        }
        cloudGameToastDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog__onStart$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CloudGameToastDialog cloudGameToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameToastDialog, false);
        }
        cloudGameToastDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameToastDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameToastDialog(Context context, boolean z) {
        super(context, R.style.__res_0x7f1206ac);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isLynx = z;
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C126C c126c;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.isLynx) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            if ((view instanceof C126C) && (c126c = (C126C) view) != null) {
                c126c.LIZIZ(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            }
            super.setContentView(frameLayout, layoutParams);
            return;
        }
        super.setContentView(view, layoutParams);
    }
}
