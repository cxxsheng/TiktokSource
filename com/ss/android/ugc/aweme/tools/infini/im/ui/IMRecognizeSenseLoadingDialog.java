package com.ss.android.ugc.aweme.tools.infini.im.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S0110000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public final class IMRecognizeSenseLoadingDialog extends Dialog {
    public DuxTextView cancelBtn;
    public final Function1<Boolean, Unit> cancelListener;
    public ValueAnimator loadAnimator;
    public LottieAnimationView loadLottie;
    public float loadProgress;
    public DuxTextView progressTxt;

    public void com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function1<Boolean, Unit> getCancelListener() {
        return this.cancelListener;
    }

    public final float getLoadProgress() {
        return this.loadProgress;
    }

    private final void setCancelClickListener() {
        safetyRun(this, new ALambdaS834S0100000_3(this, 540));
    }

    public final void setLoadProgress(float f) {
        this.loadProgress = f;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(IMRecognizeSenseLoadingDialog iMRecognizeSenseLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iMRecognizeSenseLoadingDialog, false);
        }
        iMRecognizeSenseLoadingDialog.com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(IMRecognizeSenseLoadingDialog iMRecognizeSenseLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iMRecognizeSenseLoadingDialog, true);
        }
        iMRecognizeSenseLoadingDialog.com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(IMRecognizeSenseLoadingDialog iMRecognizeSenseLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iMRecognizeSenseLoadingDialog, false);
        }
        iMRecognizeSenseLoadingDialog.com_ss_android_ugc_aweme_tools_infini_im_ui_IMRecognizeSenseLoadingDialog__onStop$___twin___();
    }

    public final void showOrHideLoading(boolean z) {
        safetyRun(this, new ALambdaS118S0110000_3(z, this, 8));
    }

    public final void setProgress(final float f) {
        if (f > 0.0f && f <= 1.0f) {
            safetyRun(this, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.im.ui.IMRecognizeSenseLoadingDialog.setProgress.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set progress: ");
                    sb.append(f);
                    IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb));
                    DuxTextView duxTextView = this.progressTxt;
                    LottieAnimationView lottieAnimationView = null;
                    if (duxTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressTxt");
                        duxTextView = null;
                    }
                    duxTextView.setText(StringsKt__StringsJVMKt.replace$default("测试题生成中 {0}%", "{0}", String.valueOf((int) (f * 100)), false, 4, (Object) null));
                    ValueAnimator valueAnimator = this.loadAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    this.loadAnimator = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(100L);
                    LottieAnimationView lottieAnimationView2 = this.loadLottie;
                    if (lottieAnimationView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadLottie");
                    } else {
                        lottieAnimationView = lottieAnimationView2;
                    }
                    final float progress = lottieAnimationView.getProgress();
                    final IMRecognizeSenseLoadingDialog iMRecognizeSenseLoadingDialog = this;
                    ValueAnimator valueAnimator2 = iMRecognizeSenseLoadingDialog.loadAnimator;
                    if (valueAnimator2 != null) {
                        final float f2 = f;
                        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07G8
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Object animatedValue = animation.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) animatedValue).floatValue();
                                float f3 = f2;
                                float f4 = progress;
                                float f5 = (fFloatValue * (f3 - f4)) + f4;
                                LottieAnimationView lottieAnimationView3 = iMRecognizeSenseLoadingDialog.loadLottie;
                                if (lottieAnimationView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("loadLottie");
                                    lottieAnimationView3 = null;
                                }
                                lottieAnimationView3.setProgress(f5);
                            }
                        });
                    }
                    ValueAnimator valueAnimator3 = this.loadAnimator;
                    if (valueAnimator3 != null) {
                        valueAnimator3.start();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2df6);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        View viewFindViewById = findViewById(R.id.loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.loadLottie = (LottieAnimationView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.pxe);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cancelBtn = (DuxTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.o9w);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.progressTxt = (DuxTextView) viewFindViewById3;
        setCancelClickListener();
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMRecognizeSenseLoadingDialog(Context context, Function1<? super Boolean, Unit> function1) {
        super(context, R.style.__res_0x7f120485);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cancelListener = function1;
    }

    private final <T> void safetyRun(T t2, Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.ui.imr8", "saf2ru", "java/lang/Exception", ProfileManager.VERSION);
            IMRecognizeSenseLogger.LIZ("IMRecognizeSenseLoadingDialog safe run e: " + e);
        }
    }
}
