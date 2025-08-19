package com.ss.android.ugc.aweme.dsp.luna;

import X.C1261570ipE;
import X.C1282004tD;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class LunaDownloadPauseBaseDialog extends Dialog {
    public static final C1282004tD Companion = new Object() { // from class: X.04tD
    };
    public final Lazy defaultMonitorScene$delegate;
    public LinearLayout llDownloadManager;
    public TextView tvContinue;
    public TextView tvMessage;
    public TextView tvPause;

    public void com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public abstract void onCancel();

    public abstract void onContinueClick();

    public abstract void onDownloadManagerClick();

    public abstract void onPauseClick();

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final LinearLayout getLlDownloadManager() {
        return this.llDownloadManager;
    }

    public final TextView getTvContinue() {
        return this.tvContinue;
    }

    public final TextView getTvMessage() {
        return this.tvMessage;
    }

    public final TextView getTvPause() {
        return this.tvPause;
    }

    private final String getDefaultMonitorScene() {
        return (String) this.defaultMonitorScene$delegate.getValue();
    }

    private final void initView() {
        this.tvMessage = (TextView) findViewById(R.id._2m__res_0x7f0aba23);
        this.llDownloadManager = (LinearLayout) findViewById(R.id.plu);
        this.tvContinue = (TextView) findViewById(R.id._2na_res_0x7f0aba25);
        this.tvPause = (TextView) findViewById(R.id._2m__res_0x7f0aba24);
        LinearLayout linearLayout = this.llDownloadManager;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, this, 452));
        }
        TextView textView = this.tvContinue;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 453));
        }
        TextView textView2 = this.tvPause;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(textView2, this, 454));
        }
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.04t9
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.onCancel();
            }
        });
    }

    public final void setLlDownloadManager(LinearLayout linearLayout) {
        this.llDownloadManager = linearLayout;
    }

    public final void setTvContinue(TextView textView) {
        this.tvContinue = textView;
    }

    public final void setTvMessage(TextView textView) {
        this.tvMessage = textView;
    }

    public final void setTvPause(TextView textView) {
        this.tvPause = textView;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LunaDownloadPauseBaseDialog lunaDownloadPauseBaseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lunaDownloadPauseBaseDialog, false);
        }
        lunaDownloadPauseBaseDialog.com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LunaDownloadPauseBaseDialog lunaDownloadPauseBaseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lunaDownloadPauseBaseDialog, true);
        }
        lunaDownloadPauseBaseDialog.com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LunaDownloadPauseBaseDialog lunaDownloadPauseBaseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lunaDownloadPauseBaseDialog, false);
        }
        lunaDownloadPauseBaseDialog.com_ss_android_ugc_aweme_dsp_luna_LunaDownloadPauseBaseDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LunaDownloadPauseBaseDialog(Context context) {
        super(context, R.style.Dialog_Dim);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultMonitorScene$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(464));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d23f2);
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        initView();
    }
}
