package com.ss.android.ugc.aweme.setting.ui;

import X.C1090930eO0;
import X.C1111104Gc;
import X.C1317804yz;
import X.C1317904z0;
import X.C2256571DDw;
import X.C2256591DDy;
import X.C674940QSr;
import X.C855670Xak;
import X.C855730Xaq;
import X.InterfaceC2256521DDr;
import X.InterfaceC855680Xal;
import X.InterpolatorC836940Wld;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.android.ugc.aweme.setting.ui.ShowC2HomePageClickEntrySettingDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ShowC2HomePageClickEntrySettingDialog extends BottomSheetDialog implements InterfaceC2256521DDr {
    public InterfaceC855680Xal callback;
    public final String enterMethod;
    public final boolean forceDarkMode;
    public final boolean isSettingStyle;
    public View longClickHeader;
    public final Function2<String, String, Unit> onPanelDismiss;
    public C674940QSr selectionViewPanel;
    public View settingHeader;
    public View settingHometabView;
    public AnimatorSet showOrHideAnim;

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return !isBigScreen();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewFindViewById = findViewById(R.id._01h_res_0x7f0aafcd);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, true, null, null, false, false, false, false, false, false, 4093);
    }

    public final boolean isBigScreen() {
        boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
        boolean zIsFoldDevice = FoldCommonServiceImpl.LJFF().isFoldDevice();
        if (!zIsPad && !zIsFoldDevice) {
            return false;
        }
        return true;
    }

    private final void changeStyle() {
        if (this.isSettingStyle) {
            View view = this.settingHeader;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.longClickHeader;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.settingHeader;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.longClickHeader;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(0);
    }

    private final void initHometabView() {
        View viewFindViewById = findViewById(R.id.b_i_res_0x7f0a1301);
        this.settingHometabView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setAlpha(1.0f);
        }
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        Locale locale = Locale.ROOT;
        String lowerCase = "NORMAL".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strLIZIZ = c855730Xaq.LIZIZ("key_c2_hometab_show_with_icon", lowerCase);
        final DuxSwitch duxSwitch = (DuxSwitch) findViewById(R.id.xw_);
        if (duxSwitch != null) {
            String lowerCase2 = "STRENGTHEN".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(strLIZIZ, lowerCase2)) {
                duxSwitch.setChecked(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.0Xad
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    String str;
                    C855730Xaq c855730Xaq2 = C855730Xaq.LIZJ;
                    if (z) {
                        str = "STRENGTHEN";
                    } else {
                        str = "NORMAL";
                    }
                    String lowerCase3 = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    c855730Xaq2.LJ("key_c2_hometab_show_with_icon", lowerCase3);
                    C1BJV c1bjv = C1BJV.LIZ;
                    Context context = duxSwitch.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    boolean z2 = this.isSettingStyle;
                    c1bjv.getClass();
                    C1BJV.LIZIZ(context, z, z2);
                    C1BJV.LIZ(this.enterMethod, C2PreviewSettingImpl.LJ().getSetting());
                }
            });
        }
        this.callback = new InterfaceC855680Xal() { // from class: X.0Xae
            @Override // X.InterfaceC855680Xal
            public final void LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (C855670Xak.LIZ(key)) {
                    C855730Xaq c855730Xaq2 = C855730Xaq.LIZJ;
                    Locale locale2 = Locale.ROOT;
                    String lowerCase3 = "NORMAL".toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    String strLIZIZ2 = c855730Xaq2.LIZIZ("key_c2_hometab_show_with_icon", lowerCase3);
                    String lowerCase4 = "STRENGTHEN".toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (Intrinsics.areEqual(strLIZIZ2, lowerCase4)) {
                        C1BJV c1bjv = C1BJV.LIZ;
                        Context context = this.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        boolean z = this.LIZ.isSettingStyle;
                        c1bjv.getClass();
                        C1BJV.LIZIZ(context, true, z);
                    }
                    this.LIZ.showSettingHometabView();
                    return;
                }
                C1BJV c1bjv2 = C1BJV.LIZ;
                Context context2 = this.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                boolean z2 = this.LIZ.isSettingStyle;
                c1bjv2.getClass();
                C1BJV.LIZIZ(context2, false, z2);
                this.LIZ.hideSettingHometabView();
            }
        };
        if (C855670Xak.LIZ(C2PreviewSettingImpl.LJ().getSetting())) {
            View view = this.settingHometabView;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.settingHometabView;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void hideSettingHometabView() {
        View view;
        final int height;
        float height2;
        AnimatorSet animatorSet = this.showOrHideAnim;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        View view2 = this.settingHometabView;
        if ((view2 == null || view2.getVisibility() != 8) && (view = this.settingHometabView) != null) {
            final View viewFindViewById = findViewById(R.id.xwk);
            if (viewFindViewById != null) {
                height = viewFindViewById.getHeight();
            } else {
                height = 0;
            }
            View view3 = this.settingHometabView;
            if (view3 != null) {
                height2 = view3.getHeight();
            } else {
                height2 = 0.0f;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, height2);
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.33f, 1.0f, 0.68f, 1.0f));
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Xah
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator anim) {
                    Intrinsics.checkNotNullParameter(anim, "anim");
                    View view4 = viewFindViewById;
                    if (view4 != null) {
                        ShowC2HomePageClickEntrySettingDialog showC2HomePageClickEntrySettingDialog = this;
                        int i = height;
                        if (showC2HomePageClickEntrySettingDialog.isBigScreen()) {
                            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                            Object animatedValue = anim.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            layoutParams2.height = i - ((int) ((Float) animatedValue).floatValue());
                            layoutParams2.gravity = 16;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
                            return;
                        }
                        Object animatedValue2 = anim.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        view4.setTranslationY(((Float) animatedValue2).floatValue());
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.setInterpolator(new InterpolatorC836940Wld(0.33f, 1.0f, 0.68f, 1.0f));
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view, 245));
            animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0Xai
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    View view4;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    View view5 = this.a.settingHometabView;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                    if (!this.a.isBigScreen() && (view4 = viewFindViewById) != null) {
                        view4.setTranslationY(0.0f);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    View view4;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    View view5 = this.a.settingHometabView;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                    if (!this.a.isBigScreen() && (view4 = viewFindViewById) != null) {
                        view4.setTranslationY(0.0f);
                    }
                }
            });
            this.showOrHideAnim = animatorSet2;
            animatorSet2.start();
        }
    }

    public final void showSettingHometabView() {
        View view;
        int iLIZIZ;
        final int height;
        AnimatorSet animatorSet = this.showOrHideAnim;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        View view2 = this.settingHometabView;
        if ((view2 == null || view2.getVisibility() != 0) && (view = this.settingHometabView) != null) {
            final View viewFindViewById = findViewById(R.id.xwk);
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            View view3 = this.settingHometabView;
            if (view3 != null) {
                iLIZIZ = view3.getHeight();
            } else {
                iLIZIZ = DimensUtilKt.LIZIZ(52);
            }
            floatRef.element = iLIZIZ;
            if (viewFindViewById != null) {
                height = viewFindViewById.getHeight();
            } else {
                height = 0;
            }
            if (floatRef.element == 0.0f) {
                floatRef.element = DimensUtilKt.LIZIZ(52);
            }
            if (!isBigScreen() && viewFindViewById != null) {
                viewFindViewById.setTranslationY(floatRef.element);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(floatRef.element, 0.0f);
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.32f, 0.0f, 0.67f, 0.0f));
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Xag
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator anim) {
                    Intrinsics.checkNotNullParameter(anim, "anim");
                    View view4 = viewFindViewById;
                    if (view4 != null) {
                        ShowC2HomePageClickEntrySettingDialog showC2HomePageClickEntrySettingDialog = this;
                        int i = height;
                        Ref.FloatRef floatRef2 = floatRef;
                        if (showC2HomePageClickEntrySettingDialog.isBigScreen()) {
                            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                            float f = floatRef2.element;
                            Object animatedValue = anim.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            layoutParams2.height = (int) (i + (f - ((Float) animatedValue).floatValue()));
                            layoutParams2.gravity = 16;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
                            return;
                        }
                        Object animatedValue2 = anim.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        view4.setTranslationY(((Float) animatedValue2).floatValue());
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.setInterpolator(new InterpolatorC836940Wld(0.32f, 0.0f, 0.67f, 0.0f));
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view, 246));
            animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0Xaj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    View view4 = this.a.settingHometabView;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    View view4 = this.a.settingHometabView;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    View view5 = viewFindViewById;
                    if (view5 != null && !this.a.isBigScreen()) {
                        view5.setTranslationY(0.0f);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    View view4 = this.a.settingHometabView;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    View view5 = viewFindViewById;
                    if (view5 != null && !this.a.isBigScreen()) {
                        view5.setTranslationY(0.0f);
                    }
                }
            });
            this.showOrHideAnim = animatorSet2;
            animatorSet2.start();
        }
    }

    private final void changeColor() {
        int i;
        int i2;
        if (this.isSettingStyle) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF8F8F8");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08161823");
        Context context = getContext();
        int i3 = R.color.TextReverse;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
        if (this.forceDarkMode) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06011b);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060091);
            Context context2 = getContext();
            i3 = R.color.__res_0x7f060095;
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060095);
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
            i = R.color.__res_0x7f060127;
            i2 = R.drawable.__res_0x7f0857cc;
        } else {
            i = R.color.BGReverse;
            i2 = R.drawable.__res_0x7f0857cb;
        }
        View viewFindViewById = findViewById(R.id.xwk);
        if (viewFindViewById != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewFindViewById);
            c1317904z0LIZ.LIZJ.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            float f = 12;
            c1317904z0LIZ.LIZIZ(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f);
            c1317904z0LIZ.LIZJ();
        }
        View viewFindViewById2 = findViewById(R.id.iv_close);
        if (viewFindViewById2 != null) {
            C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(viewFindViewById2);
            c1317904z0LIZ2.LIZJ.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
            c1317904z0LIZ2.LIZJ.setCornerRadius(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1317904z0LIZ2.LIZJ();
        }
        ImageView imageView = (ImageView) findViewById(R.id.mrf);
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i3));
        }
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        TextView textView2 = (TextView) findViewById(R.id.xw__res_0x7f0a9c23);
        if (textView2 != null) {
            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.xy4);
        if (imageView2 != null) {
            imageView2.setImageResource(i2);
            C1111104Gc.LIZ(20, 20, imageView2);
        }
        View view = this.settingHometabView;
        if (view != null) {
            C1317904z0 c1317904z0LIZ3 = C1317804yz.LIZ(view);
            c1317904z0LIZ3.LIZ(i);
            c1317904z0LIZ3.LIZJ.setCornerRadius(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1317904z0LIZ3.LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initWidgets() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.ShowC2HomePageClickEntrySettingDialog.initWidgets():void");
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d329b);
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        Window window = getWindow();
        if (window != null) {
            C1090930eO0.LIZ(window, -1);
        }
        initWidgets();
        changeStyle();
        changeColor();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShowC2HomePageClickEntrySettingDialog(Context context, boolean z, boolean z2, String enterMethod, Function2<? super String, ? super String, Unit> function2) {
        super(context, C2256571DDw.LIZIZ.LJIIIIZZ(R.style.__res_0x7f120ccc, true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.isSettingStyle = z;
        this.forceDarkMode = z2;
        this.enterMethod = enterMethod;
        this.onPanelDismiss = function2;
    }
}
