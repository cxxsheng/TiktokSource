package com.ss.android.ugc.incentive_social.goldlike;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2219308g0;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C779860Ubl;
import X.C846270X1q;
import X.C846280X1r;
import X.C846290X1s;
import X.C846300X1t;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS158S0100000_20;
import Y.AUListenerS205S0100000_20;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeSendBottomDialog;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class GoldLikeSendBottomDialog extends BottomSheetDialog {
    public static Boolean hasShowSendDialog;
    public static Boolean shouldShowSendDialog;
    public final String aid;
    public LottieAnimationView animationView;
    public View cancelBtn;
    public View confirmBtn;
    public ViewGroup container;
    public int goldLikeAmount;
    public boolean hasInit;
    public boolean hasPause;
    public boolean isConfirmed;
    public LottieComposition lastCache;
    public View lottiePlaceHolder;
    public String lottieToast;
    public DuxCheckBox notRemindCheckBox;
    public TextView notRemindTv;
    public final Observer<C846280X1r> observer;
    public final Function1<Boolean, Unit> onConfirmCallback;
    public TextView subtitleTv;
    public TextView titleTv;
    public static final C846270X1q Companion = new C846270X1q();
    public static final Lazy<Keva> keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(677));

    public final int getGoldLikeAmount() {
        return this.goldLikeAmount;
    }

    public final boolean isConfirmed() {
        return this.isConfirmed;
    }

    private final View getCancelBtn() {
        if (this.cancelBtn == null) {
            this.cancelBtn = findViewById(R.id.j53);
        }
        return this.cancelBtn;
    }

    private final View getConfirmBtn() {
        if (this.confirmBtn == null) {
            this.confirmBtn = findViewById(R.id.j54);
        }
        return this.confirmBtn;
    }

    private final View getLottiePlaceHolder() {
        if (this.lottiePlaceHolder == null) {
            this.lottiePlaceHolder = findViewById(R.id.j5q);
        }
        return this.lottiePlaceHolder;
    }

    private final ViewGroup getContainer() {
        if (this.container == null) {
            this.container = (ViewGroup) findViewById(R.id.j38);
        }
        return this.container;
    }

    private final DuxCheckBox getNotRemindCheckBox() {
        if (this.notRemindCheckBox == null) {
            this.notRemindCheckBox = (DuxCheckBox) findViewById(R.id.j55);
        }
        return this.notRemindCheckBox;
    }

    private final TextView getNotRemindTv() {
        if (this.notRemindTv == null) {
            this.notRemindTv = (TextView) findViewById(R.id.j56);
        }
        return this.notRemindTv;
    }

    private final TextView getSubtitleTv() {
        if (this.subtitleTv == null) {
            this.subtitleTv = (TextView) findViewById(R.id.j57);
        }
        return this.subtitleTv;
    }

    private final TextView getTitleTv() {
        if (this.titleTv == null) {
            this.titleTv = (TextView) findViewById(R.id.j58);
        }
        return this.titleTv;
    }

    public final LottieAnimationView getAnimationView() {
        if (this.animationView == null) {
            this.animationView = (LottieAnimationView) findViewById(R.id.j5r);
        }
        return this.animationView;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        boolean z;
        C846290X1s c846290X1sLIZ;
        QLiveData<C846280X1r> qLiveData;
        super.dismiss();
        C779860Ubl.LIZJ("gold_like_send_bottom_dialog", "dismiss");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (currentActivity instanceof FragmentActivity) && (c846290X1sLIZ = C846300X1t.LIZ((FragmentActivity) currentActivity)) != null && (qLiveData = c846290X1sLIZ.c) != null) {
            qLiveData.removeObserver(this.observer);
        }
        if (this.isConfirmed) {
            Companion.getClass();
            Keva kevaLIZ = C846270X1q.LIZ();
            DuxCheckBox notRemindCheckBox = getNotRemindCheckBox();
            if (notRemindCheckBox != null && notRemindCheckBox.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            kevaLIZ.storeBoolean("should_show_dialog", !z);
        }
        C846270X1q c846270X1q = Companion;
        Boolean bool = Boolean.TRUE;
        c846270X1q.getClass();
        if (bool != null && !Intrinsics.areEqual(bool, hasShowSendDialog)) {
            hasShowSendDialog = bool;
            C846270X1q.LIZ().storeBoolean("has_show_dialog", true);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        LottieAnimationView animationView;
        if (getWindow() != null && !this.hasInit) {
            this.hasInit = true;
            Window window = getWindow();
            if (window != null) {
                window.setGravity(80);
                setCanceledOnTouchOutside(true);
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.requestFeature(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                window.setDimAmount(0.0f);
            }
        }
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C779860Ubl.LIZJ("gold_like_send_bottom_dialog", "show");
        LottieAnimationView animationView2 = getAnimationView();
        if (animationView2 != null) {
            animationView2.addAnimatorUpdateListener(new AUListenerS205S0100000_20(this, 109));
        }
        LottieAnimationView animationView3 = getAnimationView();
        if ((animationView3 != null && animationView3.isAnimating()) || (animationView = getAnimationView()) == null) {
            return;
        }
        ResLoaderExtensionKt.LIZ(animationView, "aweme_ug_localres_upload", "gold_like_bottom.zip", new ALambdaS904S0100000_20(this, 339));
    }

    private final void initView() {
        View view;
        C846290X1s c846290X1sLIZ;
        QLiveData<C846280X1r> qLiveData;
        View confirmBtn = getConfirmBtn();
        if (confirmBtn != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(confirmBtn, new View.OnTouchListener() { // from class: X.07j6
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 1) {
                            view2.setAlpha(1.0f);
                            return false;
                        }
                        return false;
                    }
                    view2.setAlpha(0.9f);
                    return false;
                }
            });
        }
        this.isConfirmed = false;
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (currentActivity instanceof FragmentActivity) && (c846290X1sLIZ = C846300X1t.LIZ((FragmentActivity) currentActivity)) != null && (qLiveData = c846290X1sLIZ.c) != null) {
            qLiveData.observe((LifecycleOwner) currentActivity, this.observer);
        }
        View confirmBtn2 = getConfirmBtn();
        if (confirmBtn2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(confirmBtn2, new ACListenerS40S0100000_2(this, 4448));
        }
        View cancelBtn = getCancelBtn();
        if (cancelBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelBtn, new ACListenerS40S0100000_2(this, 4449));
        }
        SpannableString spannableString = new SpannableString("送出*表达喜欢这个视频");
        View cancelBtn2 = getCancelBtn();
        Intrinsics.checkNotNull(cancelBtn2);
        Drawable drawable = ContextCompat.getDrawable(cancelBtn2.getContext(), R.drawable.__res_0x7f082327);
        Object parent = null;
        if (drawable != null) {
            float f = 26;
            drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            drawable = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2219308g0(drawable), 2, 3, 1);
        TextView titleTv = getTitleTv();
        if (titleTv != null) {
            titleTv.setText(spannableString);
        }
        TextView subtitleTv = getSubtitleTv();
        if (subtitleTv != null) {
            String string = getContext().getString(R.string.__res_0x7f113694);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.goldLikeAmount)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            subtitleTv.setText(str);
        }
        String string2 = getContext().getString(R.string.__res_0x7f113696);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        TextView notRemindTv = getNotRemindTv();
        if (notRemindTv != null) {
            notRemindTv.setText(string2);
        }
        DuxCheckBox notRemindCheckBox = getNotRemindCheckBox();
        if (notRemindCheckBox != null) {
            notRemindCheckBox.setChecked(true);
        }
        ViewGroup container = getContainer();
        if (container != null) {
            parent = container.getParent();
        }
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            view.setBackgroundResource(android.R.color.transparent);
        }
    }

    public final void doTranslationAnimation() {
        View viewFindViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
        LottieAnimationView animationView = getAnimationView();
        if (animationView != null) {
            int screenHeight = (ScreenUtils.getScreenHeight(animationView.getContext()) / 2) - (animationView.getHeight() / 2);
            Rect rect = new Rect();
            animationView.getGlobalVisibleRect(rect);
            int i = rect.top - screenHeight;
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(animationView, "translationY", animationView.getTranslationY(), -i), ObjectAnimator.ofFloat(animationView, "scaleY", 1.0f, 1.17f), ObjectAnimator.ofFloat(animationView, "scaleX", 1.0f, 1.17f));
            animatorSet.setDuration(417L);
            animatorSet.setInterpolator(new EaseCubicInterpolator() { // from class: X.0fcz
                {
                    PointF pointF = this.mControlPoint1;
                    pointF.x = 0.13f;
                    pointF.y = 0.09f;
                    PointF pointF2 = this.mControlPoint2;
                    pointF2.x = 0.41f;
                    pointF2.y = 1.0f;
                }
            });
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null && (viewFindViewById = currentActivity.findViewById(android.R.id.content)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bottom_dialog_prefix");
                sb.append(this.aid);
                ViewGroup viewGroup2 = (ViewGroup) viewFindViewById.findViewWithTag(StringBuilderCache.release(sb));
                if (viewGroup2 != null) {
                    animationView.pauseAnimation();
                    ViewGroup.LayoutParams layoutParams = animationView.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    ViewParent parent = animationView.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, animationView);
                    }
                    View lottiePlaceHolder = getLottiePlaceHolder();
                    if (lottiePlaceHolder != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottiePlaceHolder, new LinearLayout.LayoutParams(animationView.getWidth(), animationView.getHeight()));
                        lottiePlaceHolder.setVisibility(0);
                    }
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = rect.top - UIUtils.getStatusBarHeight(getContext());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(animationView, marginLayoutParams);
                    viewGroup2.addView(animationView);
                    ResLoaderExtensionKt.LIZ(animationView, "aweme_ug_localres_upload", "gold_like_bottom.zip", new ALambdaS243S0300000_20(this, animationView, animatorSet, 26));
                    return;
                }
            }
            dismiss();
        }
    }

    public final void setConfirmed(boolean z) {
        this.isConfirmed = z;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void setGoldLikeAmount(int i) {
        if (i > 0) {
            this.goldLikeAmount = i;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1480);
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public final void realPlayAnimation(final LottieAnimationView lottieAnimationView, final AnimatorSet animatorSet) {
        if (!this.hasPause) {
            this.hasPause = true;
            lottieAnimationView.setProgress(0.5f);
            lottieAnimationView.pauseAnimation();
        }
        TimonTransmit.android_view_View_post(lottieAnimationView, new Runnable(this) { // from class: X.0X1u
            public CallbackRunnable _d_p;
            public final /* synthetic */ GoldLikeSendBottomDialog c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                lottieAnimationView.resumeAnimation();
                animatorSet.start();
                this.c.dismiss();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GoldLikeSendBottomDialog(String str, Context context, Function1<? super Boolean, Unit> function1) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120718, true));
        Intrinsics.checkNotNullParameter(context, "context");
        this.aid = str;
        this.onConfirmCallback = function1;
        this.goldLikeAmount = 10;
        this.observer = new AObjectS158S0100000_20(this, 137);
    }
}
