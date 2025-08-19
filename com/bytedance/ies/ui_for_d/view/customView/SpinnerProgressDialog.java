package com.bytedance.ies.ui_for_d.view.customView;

import X.C05GP;
import X.C1261570ipE;
import X.C19837012cf;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS223S0100000_39;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.SpinnerProgressDrawable;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class SpinnerProgressDialog extends Dialog implements DialogInterface.OnKeyListener {
    public static final C19837012cf Companion = new Object() { // from class: X.12cf
    };
    public ImageView ivCancel;
    public DmtStatusView loadingStatusView;
    public RelativeLayout mClose;
    public C05GP mCloseListener;
    public final FastOutSlowInInterpolator mInterpolator;
    public Function1<? super Integer, Unit> mProgressListener;
    public TextView mProgressText;
    public ImageView mSpinner;
    public final SpinnerProgressDrawable mSpinnerDrawable;
    public TextView mText;

    public void com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void initView() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.c_x_res_0x7f0a19ab);
        TextView textView = null;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
            relativeLayout.setContentDescription(relativeLayout.getContext().getResources().getString(R.string.__res_0x7f116fbd));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS40S0100000_2(this, 1131));
        } else {
            relativeLayout = null;
        }
        this.mClose = relativeLayout;
        ImageView imageView = (ImageView) findViewById(R.id.kif);
        if (imageView != null) {
            imageView.setImageDrawable(this.mSpinnerDrawable);
        } else {
            imageView = null;
        }
        this.mSpinner = imageView;
        TextView textView2 = (TextView) findViewById(R.id.text);
        if (textView2 != null) {
            textView2.setText(textView2.getContext().getResources().getString(R.string.__res_0x7f116fbf));
            textView = textView2;
        }
        this.mText = textView;
        this.mProgressText = (TextView) findViewById(R.id.xwy);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SpinnerProgressDialog spinnerProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(spinnerProgressDialog, false);
        }
        spinnerProgressDialog.com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog__hide$___twin___();
    }

    public static void com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SpinnerProgressDialog spinnerProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(spinnerProgressDialog, true);
        }
        spinnerProgressDialog.com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog__onStart$___twin___();
    }

    public static void com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SpinnerProgressDialog spinnerProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(spinnerProgressDialog, false);
        }
        spinnerProgressDialog.com_bytedance_ies_ui_for_d_view_customView_SpinnerProgressDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        setContentView(R.layout.__res_0x7f0d0a89);
        initView();
    }

    public final void finishLoading(final Function0<Unit> function0) {
        this.mProgressListener = null;
        this.mSpinnerDrawable.setProgress(100);
        TextView textView = this.mProgressText;
        if (textView != null) {
            textView.setText("100%");
        }
        ImageView imageView = this.mSpinner;
        if (imageView != null) {
            TimonTransmit.android_view_View_postDelayed(imageView, new Runnable() { // from class: X.12ce
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    this.dismiss();
                }
            }, 100L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpinnerProgressDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSpinnerDrawable = new SpinnerProgressDrawable();
        this.mInterpolator = new FastOutSlowInInterpolator();
    }

    public final void startLoading(int i, long j, C05GP c05gp) {
        if (j <= 0) {
            return;
        }
        this.mCloseListener = c05gp;
        this.mProgressListener = new ALambdaS923S0100000_39(this, 440);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS223S0100000_39(this, 5));
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.start();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }
}
