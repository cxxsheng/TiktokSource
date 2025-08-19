package com.ss.android.ugc.aweme.shortvideo.view;

import X.C05CI;
import X.InterfaceC19398510o8;
import Y.ACListenerS16S0200000_2;
import Y.ARunnableS378S0100000_42;
import Y.AUListenerS225S0100000_42;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class AwemeCancelableProgressDialog extends AlertDialog implements DialogInterface.OnKeyListener {
    public Drawable mBackground;
    public ImageView mCancelView;
    public boolean mCreated;
    public DialogShowingManager mDialogShowingManager;
    public boolean mIndeterminate;
    public CircularProgressView mLodingProgressView;
    public int mMaxProgress;
    public CharSequence mMessage;
    public TextView mMessageView;
    public C05CI mOnCancelViewListener;
    public InterfaceC19398510o8 mOnKeyEventListener;
    public int mProgressIntValue;
    public TextView mProgressTextView;
    public View mRootView;
    public boolean mShowProgress;
    public long mStartTime;
    public String mTipContent;
    public TextView mTipContentView;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismiss$0() {
        if (this.mLodingProgressView == null) {
            this.mLodingProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
        }
        this.mLodingProgressView.LIZIZ();
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ARunnableS378S0100000_42 aRunnableS378S0100000_42 = new ARunnableS378S0100000_42(this, 28);
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            aRunnableS378S0100000_42.run();
        } else {
            Worker.postMain(aRunnableS378S0100000_42);
        }
        this.mDialogShowingManager.setDownloadDialogShowing(false);
    }

    public void rotate() {
        if (this.mCreated) {
            if (this.mShowProgress) {
                this.mProgressTextView.setVisibility(0);
            } else {
                this.mProgressTextView.setVisibility(4);
            }
        }
    }

    private void initView() {
        this.mRootView = findViewById(R.id.root);
        this.mMessageView = (TextView) findViewById(R.id.nhr);
        this.mLodingProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
        this.mTipContentView = (TextView) findViewById(R.id._0k0_res_0x7f0aad20);
        this.mCancelView = (ImageView) findViewById(R.id.c1q);
        this.mProgressTextView = (TextView) findViewById(R.id.progress);
    }

    public void setOnCancelViewListener(C05CI c05ci) {
        this.mOnCancelViewListener = c05ci;
    }

    public void setOnKeyEventListener(InterfaceC19398510o8 interfaceC19398510o8) {
        this.mOnKeyEventListener = interfaceC19398510o8;
    }

    public void setShowProgress(boolean z) {
        this.mShowProgress = z;
    }

    private void setMax(int i) {
        if (this.mCreated) {
            this.mLodingProgressView.setMaxProgress(i);
        }
        this.mMaxProgress = i;
    }

    public AwemeCancelableProgressDialog(Context context) {
        super(context, 3);
        this.mShowProgress = true;
        this.mMaxProgress = 100;
    }

    private void setTipContent(String str) {
        if (this.mCreated && this.mTipContentView != null && !StringUtils.isEmpty(str)) {
            this.mTipContentView.setText(str);
            UIUtils.setViewVisibility(this.mTipContentView, 0);
        }
        this.mTipContent = str;
    }

    public void setIndeterminate(boolean z) {
        int i;
        if (this.mCreated) {
            this.mLodingProgressView.setIndeterminate(z);
            TextView textView = this.mProgressTextView;
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
        }
        this.mIndeterminate = z;
    }

    @Override // android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        TextView textView;
        int i;
        if (this.mCreated && (textView = this.mMessageView) != null) {
            textView.setText(charSequence);
            TextView textView2 = this.mMessageView;
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
        }
        this.mMessage = charSequence;
    }

    public void setBackground(Drawable drawable) {
        if (this.mCreated) {
            this.mRootView.setBackground(new LayerDrawable(new Drawable[]{drawable, ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f080a59)}));
        }
        this.mBackground = drawable;
    }

    public void setProgress(int i) {
        if (this.mCreated) {
            TextView textView = this.mProgressTextView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("%");
            textView.setText(StringBuilderCache.release(sb));
            this.mLodingProgressView.setProgress(i);
        }
        this.mProgressIntValue = i;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d05de);
        initView();
        this.mCreated = true;
        DialogShowingManager dialogShowingManager = DialogShowingManager.getInstance(getContext());
        this.mDialogShowingManager = dialogShowingManager;
        dialogShowingManager.setDownloadDialogShowing(true);
        setMessage(this.mMessage);
        setIndeterminate(this.mIndeterminate);
        setMax(this.mMaxProgress);
        setProgress(this.mProgressIntValue);
        setTipContent(this.mTipContent);
        rotate();
        Drawable drawable = this.mBackground;
        if (drawable != null) {
            setBackground(drawable);
        }
        setOnKeyListener(this);
        this.mStartTime = System.currentTimeMillis();
    }

    public void startCancelDialogAnimation(int i) {
        ValueAnimator valueAnimatorOfInt;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        if (this.mCreated) {
            AnimatorSet animatorSet = new AnimatorSet();
            View viewFindViewById = findViewById(R.id.root);
            this.mRootView = viewFindViewById;
            ObjectAnimator objectAnimatorOfFloat3 = null;
            if (viewFindViewById != null) {
                valueAnimatorOfInt = ValueAnimator.ofInt(viewFindViewById.getWidth(), i);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS225S0100000_42(this, 13));
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.setTarget(this.mRootView);
            } else {
                valueAnimatorOfInt = null;
            }
            ImageView imageView = (ImageView) findViewById(R.id.c1q);
            this.mCancelView = imageView;
            if (imageView != null) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(200L);
            } else {
                objectAnimatorOfFloat = null;
            }
            TextView textView = (TextView) findViewById(R.id.nhr);
            this.mMessageView = textView;
            if (textView != null) {
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat3.setDuration(100L);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new Animator.AnimatorListener() { // from class: X.15xC
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        TextView textView2 = this.a.mMessageView;
                        if (textView2 != null) {
                            textView2.setText(R.string.__res_0x7f112642);
                        }
                    }
                });
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mMessageView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(100L);
            } else {
                objectAnimatorOfFloat2 = null;
            }
            animatorSet.play(valueAnimatorOfInt).with(objectAnimatorOfFloat);
            animatorSet.play(objectAnimatorOfFloat).before(objectAnimatorOfFloat3);
            animatorSet.play(objectAnimatorOfFloat3).before(objectAnimatorOfFloat2);
            animatorSet.start();
        }
    }

    public static AwemeCancelableProgressDialog show(Context context, String str) {
        return show(context, str, (InterfaceC19398510o8) null);
    }

    public AwemeCancelableProgressDialog(Context context, int i) {
        super(context, i);
        this.mShowProgress = true;
        this.mMaxProgress = 100;
    }

    public static AwemeCancelableProgressDialog show(Context context, String str, int i) {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = new AwemeCancelableProgressDialog(context, i);
        awemeCancelableProgressDialog.setCancelable(false);
        awemeCancelableProgressDialog.setIndeterminate(false);
        awemeCancelableProgressDialog.setMax(100);
        awemeCancelableProgressDialog.setMessage(str);
        awemeCancelableProgressDialog.rotate();
        if ((context instanceof Activity) && ((!(context instanceof AbsActivity) || ((AbsActivity) context).isActive()) && !((Activity) context).isFinishing())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(awemeCancelableProgressDialog);
        }
        return awemeCancelableProgressDialog;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) throws JSONException {
        if (i == 4 && keyEvent.getAction() == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("time", (jCurrentTimeMillis - this.mStartTime) / 1000);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.awe74", "ok", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TerminalMonitor.monitorCommonLog("ug_save_video_click_back", jSONObject);
        }
        InterfaceC19398510o8 interfaceC19398510o8 = this.mOnKeyEventListener;
        if (interfaceC19398510o8 != null) {
            interfaceC19398510o8.LIZ(i, keyEvent);
        }
        return false;
    }

    public static AwemeCancelableProgressDialog show(Context context, String str, InterfaceC19398510o8 interfaceC19398510o8) {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = new AwemeCancelableProgressDialog(context, 3);
        awemeCancelableProgressDialog.setCancelable(false);
        awemeCancelableProgressDialog.setOnKeyEventListener(interfaceC19398510o8);
        awemeCancelableProgressDialog.setIndeterminate(false);
        awemeCancelableProgressDialog.setMax(100);
        awemeCancelableProgressDialog.setMessage(str);
        awemeCancelableProgressDialog.rotate();
        if ((context instanceof Activity) && ((!(context instanceof AbsActivity) || ((AbsActivity) context).isActive()) && !((Activity) context).isFinishing())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(awemeCancelableProgressDialog);
        }
        return awemeCancelableProgressDialog;
    }

    public void setCancelViewVisible(boolean z, float f, Context context) {
        ImageView imageView;
        int i;
        if (this.mCreated && (imageView = (ImageView) findViewById(R.id.c1q)) != null) {
            imageView.setAlpha(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            if (z) {
                View viewFindViewById = findViewById(R.id.fhd);
                if (viewFindViewById != null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 1;
                    layoutParams.setMargins(0, 0, 0, (int) UIUtils.dip2Px(context, 10.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 1088));
            }
        }
    }

    public static AwemeCancelableProgressDialog show(Context context, String str, String str2, int i) {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = new AwemeCancelableProgressDialog(context, i);
        awemeCancelableProgressDialog.setCancelable(false);
        awemeCancelableProgressDialog.setIndeterminate(false);
        awemeCancelableProgressDialog.setMax(100);
        awemeCancelableProgressDialog.setMessage(str);
        awemeCancelableProgressDialog.setTipContent(str2);
        awemeCancelableProgressDialog.rotate();
        if ((context instanceof Activity) && ((!(context instanceof AbsActivity) || ((AbsActivity) context).isActive()) && !((Activity) context).isFinishing())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(awemeCancelableProgressDialog);
        }
        return awemeCancelableProgressDialog;
    }
}
