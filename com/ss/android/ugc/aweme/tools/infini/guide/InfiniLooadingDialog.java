package com.ss.android.ugc.aweme.tools.infini.guide;

import X.C06TN;
import X.C07F1;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InfiniLooadingDialog extends Dialog {
    public static final C07F1 Companion = new Object() { // from class: X.07F1
    };
    public ImageView ivLoading;
    public final Lazy rotateAnimation$delegate;
    public DmtStatusView statusView;

    public void com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final RotateAnimation getRotateAnimation() {
        return (RotateAnimation) this.rotateAnimation$delegate.getValue();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InfiniLooadingDialog infiniLooadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(infiniLooadingDialog, false);
        }
        infiniLooadingDialog.com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InfiniLooadingDialog infiniLooadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(infiniLooadingDialog, true);
        }
        infiniLooadingDialog.com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InfiniLooadingDialog infiniLooadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(infiniLooadingDialog, false);
        }
        infiniLooadingDialog.com_ss_android_ugc_aweme_tools_infini_guide_InfiniLooadingDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniLooadingDialog(Context context) {
        super(context, R.style.__res_0x7f120485);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rotateAnimation$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(450));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0287);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        this.ivLoading = (ImageView) findViewById(R.id.kf__res_0x7f0a4712);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    public final void showOrHideLoading(boolean z) {
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
            ImageView imageView = this.ivLoading;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.ivLoading;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f083191);
            }
            ImageView imageView3 = this.ivLoading;
            if (imageView3 != null) {
                imageView3.startAnimation(getRotateAnimation());
                return;
            }
            return;
        }
        C06TN.LIZ(this);
        ImageView imageView4 = this.ivLoading;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
        ImageView imageView5 = this.ivLoading;
        if (imageView5 != null) {
            imageView5.setImageDrawable(null);
        }
        getRotateAnimation().cancel();
    }
}
