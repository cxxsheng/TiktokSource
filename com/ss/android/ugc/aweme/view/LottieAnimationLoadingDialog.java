package com.ss.android.ugc.aweme.view;

import X.C1254790ieI;
import X.C1473905j4;
import X.C1774010w9k;
import X.C1774020w9l;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C298440Bg7;
import Y.ACListenerS43S0100000_6;
import android.animation.Animator;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.download.OnCancelListener;
import com.ss.android.ugc.aweme.setting.TextMVTemplateLoadingResources;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class LottieAnimationLoadingDialog extends ProgressDialog implements DialogInterface.OnKeyListener, Animator.AnimatorListener {
    public static final C298440Bg7 Companion = new C298440Bg7();
    public DelegateAnimatorListener _d_p;
    public OnCancelListener cancelListener;
    public final TextMVTemplateLoadingResources config;
    public LottieAnimationView mAnimationView;
    public ImageView mCancelView;
    public boolean mCreated;
    public CharSequence mMessage;
    public int mProgressIntValue;
    public TextView mProgressTextView;
    public ViewGroup mRootView;

    @JvmStatic
    public static final LottieAnimationLoadingDialog initLoadingDialog(Context context, LottieAnimationLoadingDialog lottieAnimationLoadingDialog) {
        Companion.getClass();
        C298440Bg7.LIZ(context, lottieAnimationLoadingDialog);
        return lottieAnimationLoadingDialog;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    public final OnCancelListener getCancelListener() {
        return this.cancelListener;
    }

    public final void initCancelView() {
        ImageView imageView = this.mCancelView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public final void setBackgroundEmpty() {
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
    }

    private final void initView() {
        this.mRootView = (ViewGroup) findViewById(R.id.root);
        this.mCancelView = (ImageView) findViewById(R.id.c1q);
        this.mProgressTextView = (TextView) findViewById(R.id.e8);
        this.mAnimationView = (LottieAnimationView) findViewById(R.id.uje);
        initCancelView();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setInterpolator(new C1774020w9l());
        alphaAnimation.setDuration(330L);
        alphaAnimation.setRepeatCount(0);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Bg8
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                ViewGroup viewGroup = this.a.mRootView;
                if (viewGroup != null) {
                    viewGroup.clearAnimation();
                }
            }
        });
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            viewGroup.clearAnimation();
        }
        ViewGroup viewGroup2 = this.mRootView;
        if (viewGroup2 != null) {
            viewGroup2.startAnimation(alphaAnimation);
        }
    }

    private final void initData() {
        this.mCreated = true;
        setProgress(this.mProgressIntValue);
        LottieAnimationView lottieAnimationView = this.mAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimationFromUrl(this.config.getLoadingLottieFile());
        }
        LottieAnimationView lottieAnimationView2 = this.mAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.addAnimatorListener(this);
        }
        LottieAnimationView lottieAnimationView3 = this.mAnimationView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setRepeatMode(1);
        }
        LottieAnimationView lottieAnimationView4 = this.mAnimationView;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setRepeatCount(-1);
        }
        LottieAnimationView lottieAnimationView5 = this.mAnimationView;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        LottieAnimationView lottieAnimationView6 = this.mAnimationView;
        if (lottieAnimationView6 != null) {
            lottieAnimationView6.playAnimation();
        }
        setCanceledOnTouchOutside(false);
        ImageView imageView = this.mCancelView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 607));
        }
        C1473905j4.LJ(this.mCancelView, new ALambdaS837S0100000_6(this, 348));
        ImageView imageView2 = this.mCancelView;
        if (imageView2 != null) {
            imageView2.setImportantForAccessibility(1);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(new C1774010w9k());
        alphaAnimation.setDuration(330L);
        alphaAnimation.setRepeatCount(0);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Bg9
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                ViewGroup viewGroup = this.a.mRootView;
                if (viewGroup != null) {
                    viewGroup.clearAnimation();
                }
            }
        });
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            viewGroup.clearAnimation();
        }
        ViewGroup viewGroup2 = this.mRootView;
        if (viewGroup2 != null) {
            viewGroup2.startAnimation(alphaAnimation);
        }
    }

    public final void setCancelListener(OnCancelListener onCancelListener) {
        this.cancelListener = onCancelListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(ProgressDialog progressDialog) {
        super.show();
        DialogLancet.injectIfEnable(progressDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(ProgressDialog progressDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(progressDialog);
        C1254790ieI.LIZ(progressDialog);
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2005);
        initView();
        initData();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(ProgressDialog progressDialog) {
        Intrinsics.checkNotNull(progressDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(progressDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(progressDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(progressDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(ProgressDialog progressDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(progressDialog);
        } else {
            ModalEventMonitor.record(3, progressDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(progressDialog);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LottieAnimationView lottieAnimationView = this.mAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setProgress(0.26229507f);
        }
        LottieAnimationView lottieAnimationView2 = this.mAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.playAnimation();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(ProgressDialog progressDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(progressDialog);
        if (progressDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((progressDialog instanceof BottomSheetDialog) || (progressDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (progressDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(progressDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(progressDialog);
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        int i;
        super.setMessage(charSequence);
        if (this.mCreated) {
            TextView textView = this.mProgressTextView;
            if (textView != null) {
                textView.setText(charSequence);
            }
            TextView textView2 = this.mProgressTextView;
            if (textView2 != null) {
                if (TextUtils.isEmpty(charSequence)) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView2.setVisibility(i);
            }
        }
        this.mMessage = charSequence;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(ProgressDialog progressDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_view_LottieAnimationLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(progressDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((progressDialog instanceof Dialog) && progressDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(progressDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (progressDialog instanceof Dialog) && progressDialog != null) {
                c2252541CzJ.LJIIIIZZ(progressDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (progressDialog instanceof Dialog) && progressDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(progressDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (progressDialog instanceof Dialog) && progressDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(progressDialog));
        }
    }

    @Override // android.app.ProgressDialog
    public void setProgress(int i) {
        boolean z;
        String strRelease;
        if (i < this.mProgressIntValue) {
            return;
        }
        if (this.mCreated) {
            TextView textView = this.mProgressTextView;
            Intrinsics.checkNotNull(textView);
            String loadingText = this.config.getLoadingText();
            if (loadingText != null && !StringsKt__StringsKt.isBlank(loadingText)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.config.getLoadingText());
                sb.append(i);
                sb.append('%');
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(getContext().getResources().getString(R.string.__res_0x7f1155e1));
                sb2.append(i);
                sb2.append('%');
                strRelease = StringBuilderCache.release(sb2);
            }
            textView.setText(strRelease);
        }
        this.mProgressIntValue = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LottieAnimationLoadingDialog(Context context, TextMVTemplateLoadingResources config) {
        this(context, config, R.style.__res_0x7f12069d);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieAnimationLoadingDialog(Context context, TextMVTemplateLoadingResources config, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @JvmStatic
    public static final LottieAnimationLoadingDialog show(Context context, TextMVTemplateLoadingResources config, OnCancelListener onCancelListener) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        LottieAnimationLoadingDialog lottieAnimationLoadingDialog = new LottieAnimationLoadingDialog(context, config);
        lottieAnimationLoadingDialog.setCancelListener(onCancelListener);
        C298440Bg7.LIZ(context, lottieAnimationLoadingDialog);
        return lottieAnimationLoadingDialog;
    }

    @JvmStatic
    public static final LottieAnimationLoadingDialog show(Context context, int i, TextMVTemplateLoadingResources config, OnCancelListener onCancelListener) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        LottieAnimationLoadingDialog lottieAnimationLoadingDialog = new LottieAnimationLoadingDialog(context, config, i);
        lottieAnimationLoadingDialog.setCancelListener(onCancelListener);
        C298440Bg7.LIZ(context, lottieAnimationLoadingDialog);
        return lottieAnimationLoadingDialog;
    }
}
