package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import X.C049X;
import X.C058O;
import X.C05MO;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS190S0100000_2;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class SaveLocalProgressDialog extends Dialog implements DialogInterface.OnKeyListener {
    public static final C05MO Companion = new Object() { // from class: X.05MO
    };
    public final Activity activity;
    public ValueAnimator animator;
    public final ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
    public RelativeLayout close;
    public C058O closeListener;
    public TextView progressText;
    public ImageView spinner;
    public final C049X spinnerDrawable;

    public void com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void initView() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.c_x_res_0x7f0a19ab);
        ImageView imageView = null;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS40S0100000_2(this, 4214));
        } else {
            relativeLayout = null;
        }
        this.close = relativeLayout;
        ImageView imageView2 = (ImageView) findViewById(R.id.kif);
        if (imageView2 != null) {
            imageView2.setImageDrawable(this.spinnerDrawable);
            imageView = imageView2;
        }
        this.spinner = imageView;
        this.progressText = (TextView) findViewById(R.id.xwy);
    }

    public final void setCloseListener(C058O closeListener) {
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.closeListener = closeListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SaveLocalProgressDialog saveLocalProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(saveLocalProgressDialog, false);
        }
        saveLocalProgressDialog.com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SaveLocalProgressDialog saveLocalProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(saveLocalProgressDialog, true);
        }
        saveLocalProgressDialog.com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SaveLocalProgressDialog saveLocalProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(saveLocalProgressDialog, false);
        }
        saveLocalProgressDialog.com_ss_android_ugc_aweme_tools_draftui_draftbox_savelocal_SaveLocalProgressDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        setContentView(R.layout.__res_0x7f0d0bb0);
        initView();
    }

    public final void startLoading(int i, String progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        updateLoading(i, progress);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveLocalProgressDialog(Activity activity, int i) {
        super(activity, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.spinnerDrawable = new C049X();
        this.animatorUpdateListener = new AUListenerS190S0100000_2(this, 42);
    }

    public final void updateLoading(int i, String progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.removeUpdateListener(this.animatorUpdateListener);
        }
        ValueAnimator valueAnimator2 = this.animator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.spinnerDrawable.LIZIZ, i);
        valueAnimatorOfInt.addUpdateListener(this.animatorUpdateListener);
        valueAnimatorOfInt.setDuration(200L);
        this.animator = valueAnimatorOfInt;
        TextView textView = this.progressText;
        if (textView != null) {
            textView.setText(progress);
        }
        ValueAnimator valueAnimator3 = this.animator;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final void finishLoading(int i, String progress, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        updateLoading(i, progress);
        ImageView imageView = this.spinner;
        if (imageView != null) {
            TimonTransmit.android_view_View_postDelayed(imageView, new Runnable() { // from class: X.05MN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    if (!this.activity.isFinishing()) {
                        this.dismiss();
                    }
                }
            }, 200L);
        }
    }
}
