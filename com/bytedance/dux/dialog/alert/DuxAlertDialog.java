package com.bytedance.dux.dialog.alert;

import X.C1111104Gc;
import X.C1C2T;
import X.C1CHH;
import X.C1CMK;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class DuxAlertDialog extends AbstractDialog {
    public static final C1CHH Companion = new Object() { // from class: X.1CHH
    };
    public boolean autoDismiss;
    public FrameLayout bodyPanel;
    public StyleController bodyStyleController;
    public FrameLayout buttonPanel;
    public StyleController buttonStyleController;
    public boolean customMaxLine;
    public FrameLayout iconPanel;
    public StyleController iconStyleController;
    public TextView messageTextView;
    public TextView titleTextView;
    public final boolean withHeightMatchParent;

    @Override // com.bytedance.dux.dialog.base.AbstractDialog
    public int getLayout() {
        return R.layout.__res_0x7f0d0be0;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        performExitAnimation();
    }

    public final TextView getMessageView() {
        return this.messageTextView;
    }

    public final TextView getTitleView() {
        return this.titleTextView;
    }

    public final boolean isAutoDismiss() {
        return this.autoDismiss;
    }

    public final void allowMoreThanTwoLinesMessage() {
        TextView textView = this.messageTextView;
        if (textView != null) {
            textView.setMaxLines(UserPublishActiveness.INVALID_VALUE);
        }
    }

    public final CharSequence getMessageStr() {
        TextView textView = this.messageTextView;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    public final CharSequence getTitleStr() {
        TextView textView = this.titleTextView;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    private final void setLimitLargeFontScaleInternal() {
        if (!getLimitLargeFontScale()) {
            return;
        }
        TextView textView = this.titleTextView;
        if (textView != null) {
            C1111104Gc.LIZJ(textView, 17.0f);
        }
        TextView textView2 = this.messageTextView;
        if (textView2 != null) {
            C1111104Gc.LIZJ(textView2, 14.0f);
        }
    }

    public final DuxButton getNegativeButton() {
        StyleController styleController = this.buttonStyleController;
        if (styleController != null && (styleController instanceof ButtonStyleController)) {
            Intrinsics.checkNotNull(styleController, "null cannot be cast to non-null type com.bytedance.dux.dialog.alert.ButtonStyleController");
            return ((ButtonStyleController) styleController).LIZLLL;
        }
        return null;
    }

    public final DuxButton getNeutralButton() {
        StyleController styleController = this.buttonStyleController;
        if (styleController != null && (styleController instanceof ButtonStyleController)) {
            Intrinsics.checkNotNull(styleController, "null cannot be cast to non-null type com.bytedance.dux.dialog.alert.ButtonStyleController");
            return ((ButtonStyleController) styleController).LJ;
        }
        return null;
    }

    public final DuxButton getPositiveButton() {
        StyleController styleController = this.buttonStyleController;
        if (styleController != null && (styleController instanceof ButtonStyleController)) {
            Intrinsics.checkNotNull(styleController, "null cannot be cast to non-null type com.bytedance.dux.dialog.alert.ButtonStyleController");
            return ((ButtonStyleController) styleController).LIZJ;
        }
        return null;
    }

    public final void originDismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.di.ale1.dux15", "oridis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void updateUIByToken() {
        C1CMK dialogToken = getDialogToken();
        if (dialogToken == null) {
            return;
        }
        Float fLJIIIIZZ = dialogToken.LJIIIIZZ();
        if (fLJIIIIZZ != null) {
            float fFloatValue = fLJIIIIZZ.floatValue();
            TextView textView = this.titleTextView;
            if (textView != null) {
                textView.setTextSize(1, fFloatValue);
            }
        }
        Float fLIZLLL = dialogToken.LIZLLL();
        if (fLIZLLL != null) {
            float fFloatValue2 = fLIZLLL.floatValue();
            TextView textView2 = this.messageTextView;
            if (textView2 != null) {
                textView2.setTextSize(1, fFloatValue2);
            }
        }
    }

    public final void cancelCountDown() {
        StyleController styleController = this.buttonStyleController;
        if (styleController != null && (styleController instanceof ButtonStyleController)) {
            Intrinsics.checkNotNull(styleController, "null cannot be cast to non-null type com.bytedance.dux.dialog.alert.ButtonStyleController");
            ButtonStyleController buttonStyleController = (ButtonStyleController) styleController;
            buttonStyleController.LJIIIIZZ = null;
            DuxButton duxButton = buttonStyleController.LIZJ;
            if (duxButton != null) {
                CountDownTimer countDownTimer = duxButton.i;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                duxButton.setEnabled(true);
                String str = duxButton.j;
                if (str != null) {
                    duxButton.setText(str);
                }
            }
        }
    }

    @Override // com.bytedance.dux.dialog.base.AbstractDialog, android.app.Dialog
    public void onStart() {
        C1C2T c1c2t;
        INVOKESPECIAL_com_bytedance_dux_dialog_alert_DuxAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        performEnterAnimation();
        StyleController styleController = this.buttonStyleController;
        if (styleController instanceof ButtonStyleController) {
            Intrinsics.checkNotNull(styleController, "null cannot be cast to non-null type com.bytedance.dux.dialog.alert.ButtonStyleController");
            ButtonStyleController buttonStyleController = (ButtonStyleController) styleController;
            DuxButton duxButton = buttonStyleController.LIZJ;
            if (duxButton != null && ViewExtensionsKt.isVisibile(duxButton) && (c1c2t = buttonStyleController.LJIIIIZZ) != null) {
                Intrinsics.checkNotNull(c1c2t);
                buttonStyleController.LJIIIIZZ = c1c2t;
                DuxButton duxButton2 = buttonStyleController.LIZJ;
                if (duxButton2 != null) {
                    duxButton2.LJ(c1c2t);
                }
            }
        }
    }

    private final void performExitAnimation() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "scaleX", 1.0f, 0.9f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "scaleY", 1.0f, 0.9f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "alpha", 1.0f, 0.0f);
            animatorSet.setDuration(160L);
            animatorSet.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.9f, 0.6f));
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1CFS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.originDismiss();
                }
            });
            animatorSet.start();
        }
    }

    private final void performEnterAnimation() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "scaleX", 0.9f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "scaleY", 0.9f, 1.0f);
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new SpringInterpolator(0.81f));
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(90L);
            objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(animatorSet).with(objectAnimatorOfFloat3);
            animatorSet2.start();
        }
    }

    public final void setAutoDismiss(boolean z) {
        this.autoDismiss = z;
    }

    public static void INVOKESPECIAL_com_bytedance_dux_dialog_alert_DuxAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AbstractDialog abstractDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(abstractDialog);
        }
        super.onStart();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxAlertDialog(Context context) {
        this(context, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StyleController styleController = this.iconStyleController;
        if (styleController != null) {
            styleController.attachToDialog(this);
        }
        StyleController styleController2 = this.buttonStyleController;
        if (styleController2 != null) {
            styleController2.attachToDialog(this);
        }
        StyleController styleController3 = this.bodyStyleController;
        if (styleController3 != null) {
            styleController3.attachToDialog(this);
        }
    }

    public final void setButtonStyleController(StyleController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.buttonStyleController = controller;
        FrameLayout frameLayout = this.buttonPanel;
        if (frameLayout != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            controller.attachToParent(context, frameLayout);
        }
    }

    public final void setTitleText(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(title);
        }
    }

    public final void setTopImageStyleController(StyleController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.iconStyleController = controller;
        FrameLayout frameLayout = this.iconPanel;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            controller.attachToParent(context, frameLayout);
        }
    }

    public final void startBtnCountDown(C1C2T config) {
        Intrinsics.checkNotNullParameter(config, "config");
        StyleController styleController = this.buttonStyleController;
        if (styleController != null && (styleController instanceof ButtonStyleController)) {
            Intrinsics.checkNotNull(styleController, "null cannot be cast to non-null type com.bytedance.dux.dialog.alert.ButtonStyleController");
            ButtonStyleController buttonStyleController = (ButtonStyleController) styleController;
            buttonStyleController.LJIIIIZZ = config;
            DuxButton duxButton = buttonStyleController.LIZJ;
            if (duxButton != null) {
                duxButton.LJ(config);
            }
        }
    }

    public final void setBodyStyleController(StyleController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.bodyStyleController = controller;
        FrameLayout frameLayout = this.bodyPanel;
        if (frameLayout != null) {
            if (this.withHeightMatchParent) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                layoutParams.height = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            }
            frameLayout.setVisibility(0);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            controller.attachToParent(context, frameLayout);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxAlertDialog(Context context, boolean z) {
        this(context, z, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setMessage(CharSequence message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        TextView textView = this.messageTextView;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(message);
        }
        TextView textView2 = this.messageTextView;
        if (textView2 != null) {
            textView2.setMaxLines(UserPublishActiveness.INVALID_VALUE);
        }
    }

    public final void setMessageMaxLine(int i, TextUtils.TruncateAt ellipsize) {
        Intrinsics.checkNotNullParameter(ellipsize, "ellipsize");
        TextView textView = this.messageTextView;
        if (textView != null) {
            textView.setMaxLines(i);
        }
        TextView textView2 = this.messageTextView;
        if (textView2 != null) {
            textView2.setEllipsize(ellipsize);
        }
        this.customMaxLine = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxAlertDialog(Context context, boolean z, boolean z2) {
        super(context, z, z2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.withHeightMatchParent = z;
        this.autoDismiss = true;
        this.iconPanel = (FrameLayout) findViewById(R.id.kyz);
        this.titleTextView = (TextView) findViewById(R.id._0ab_res_0x7f0aab71);
        this.messageTextView = (TextView) findViewById(R.id.z___res_0x7f0aab6f);
        this.buttonPanel = (FrameLayout) findViewById(R.id.bpb);
        this.bodyPanel = (FrameLayout) findViewById(R.id.a0c);
        if (getDialogToken() != null) {
            updateUIByToken();
        } else {
            setLimitLargeFontScaleInternal();
        }
    }
}
