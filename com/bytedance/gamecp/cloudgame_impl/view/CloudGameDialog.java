package com.bytedance.gamecp.cloudgame_impl.view;

import X.C1261570ipE;
import X.C1420005aN;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CloudGameDialog extends Dialog {
    public Button mButton;
    public TextView mContentText;
    public View mRootView;
    public TextView mTitleText;
    public HSImageView mTopImage;

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void setupViews() {
        this.mTopImage = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._09__res_0x7f0ab12c);
        this.mTitleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._09__res_0x7f0ab12b);
        this.mContentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._09__res_0x7f0ab12a);
        this.mButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._099_res_0x7f0ab129);
    }

    private final void initEvents(C1420005aN c1420005aN) {
        throw null;
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CloudGameDialog cloudGameDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameDialog, false);
        }
        cloudGameDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog__hide$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CloudGameDialog cloudGameDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameDialog, true);
        }
        cloudGameDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog__onStart$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CloudGameDialog cloudGameDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameDialog, false);
        }
        cloudGameDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameDialog(Context context, C1420005aN parameter) {
        super(context, R.style.__res_0x7f1207f5);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        throw null;
    }
}
