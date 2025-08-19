package com.bytedance.gamecp.cloudgame_impl.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ADListenerS720S0100000_39;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.DouyinBallLoadingAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DoubleBallLoadingDialog extends Dialog {
    public boolean canBackCancel;
    public boolean cancelFromBackKey;
    public final String desc;
    public DouyinBallLoadingAnimationView loadingView;
    public Function1<? super Boolean, Unit> onDismiss;
    public Function0<Unit> onShow;
    public View rootView;
    public boolean showBackground;
    public TextView tvDesc;

    public void com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getCanBackCancel() {
        return this.canBackCancel;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Function1<Boolean, Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final Function0<Unit> getOnShow() {
        return this.onShow;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final boolean getShowBackground() {
        return this.showBackground;
    }

    public final void setCanBackCancel(boolean z) {
        this.canBackCancel = z;
    }

    public final void setOnDismiss(Function1<? super Boolean, Unit> function1) {
        this.onDismiss = function1;
    }

    public final void setOnShow(Function0<Unit> function0) {
        this.onShow = function0;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setShowBackground(boolean z) {
        this.showBackground = z;
    }

    public final void shouldShowBackground(boolean z) {
        this.showBackground = z;
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DoubleBallLoadingDialog doubleBallLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(doubleBallLoadingDialog, false);
        }
        doubleBallLoadingDialog.com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog__hide$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DoubleBallLoadingDialog doubleBallLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(doubleBallLoadingDialog, true);
        }
        doubleBallLoadingDialog.com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog__onStart$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DoubleBallLoadingDialog doubleBallLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(doubleBallLoadingDialog, false);
        }
        doubleBallLoadingDialog.com_bytedance_gamecp_cloudgame_impl_dialog_DoubleBallLoadingDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        View viewFindViewById;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1374);
        if (!this.showBackground && (viewFindViewById = findViewById(R.id.wg4)) != null) {
            viewFindViewById.setBackground(null);
        }
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        DouyinBallLoadingAnimationView douyinBallLoadingAnimationView = (DouyinBallLoadingAnimationView) findViewById(R.id.ga_);
        this.loadingView = douyinBallLoadingAnimationView;
        if (douyinBallLoadingAnimationView != null) {
            douyinBallLoadingAnimationView.LIZ();
        }
        TextView textView = (TextView) findViewById(R.id.tv_desc);
        this.tvDesc = textView;
        String str = this.desc;
        if (str != null && textView != null) {
            textView.setText(str);
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.12Bb
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DouyinBallLoadingAnimationView douyinBallLoadingAnimationView2 = this.a.loadingView;
                if (douyinBallLoadingAnimationView2 != null) {
                    douyinBallLoadingAnimationView2.LIZ();
                }
                Function0<Unit> onShow = this.a.getOnShow();
                if (onShow != null) {
                    onShow.invoke();
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS720S0100000_39(this, 1));
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.12Bc
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (!this.a.getCanBackCancel()) {
                    return true;
                }
                if (i == 4 && keyEvent != null && keyEvent.getAction() == 1) {
                    this.a.cancelFromBackKey = true;
                }
                return false;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleBallLoadingDialog(Context context, String str) {
        super(context, R.style.__res_0x7f120803);
        Intrinsics.checkNotNullParameter(context, "context");
        this.desc = str;
        this.showBackground = true;
        this.canBackCancel = true;
    }
}
