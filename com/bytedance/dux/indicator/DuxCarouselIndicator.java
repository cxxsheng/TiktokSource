package com.bytedance.dux.indicator;

import X.AbstractC1251500iYz;
import X.C0XNL;
import X.C2281741ECr;
import X.C2281761ECt;
import X.InterfaceC2281771ECu;
import Y.ACListenerS12S0101000_16;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class DuxCarouselIndicator extends DuxBaseIndicator {
    public static final DuxComponent q = DuxComponent.CAROUSEL_INDICATOR;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f7507m;
    public float n;
    public int o;
    public final ArgbEvaluator p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxCarouselIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getDotsWidthFactor() {
        return this.n;
    }

    public final int getSelectedDotColor() {
        return this.o;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1ECt] */
    @Override // com.bytedance.dux.indicator.DuxBaseIndicator
    public final C2281761ECt LIZIZ() {
        return new AbstractC1251500iYz() { // from class: X.1ECt
            @Override // X.AbstractC1251500iYz
            public final void LIZ() {
            }

            @Override // X.AbstractC1251500iYz
            public final int LIZIZ() {
                return this.LIZLLL.c.size();
            }

            @Override // X.AbstractC1251500iYz
            public final void LJ(int i) {
                View view = this.LIZLLL.c.get(i);
                Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                IndicatorExternalsKt.LIZ(view, (int) this.LIZLLL.getDotsSize());
                this.LIZLLL.LIZLLL(i);
            }

            @Override // X.AbstractC1251500iYz
            public final void LIZLLL(float f, int i, int i2) {
                View view = this.LIZLLL.c.get(i);
                Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                View view2 = view;
                float f2 = 1;
                IndicatorExternalsKt.LIZ(view2, (int) (this.LIZLLL.getDotsSize() + (this.LIZLLL.getDotsSize() * (this.LIZLLL.getDotsWidthFactor() - f2) * (f2 - f))));
                ArrayList<View> arrayList = this.LIZLLL.c;
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                if (i2 >= 0 && i2 < arrayList.size()) {
                    View view3 = this.LIZLLL.c.get(i2);
                    Intrinsics.checkNotNullExpressionValue(view3, "get(...)");
                    View view4 = view3;
                    IndicatorExternalsKt.LIZ(view4, (int) (this.LIZLLL.getDotsSize() + (this.LIZLLL.getDotsSize() * (this.LIZLLL.getDotsWidthFactor() - f2) * f)));
                    Drawable background = view2.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    GradientDrawable gradientDrawable = (GradientDrawable) background;
                    Drawable background2 = view4.getBackground();
                    Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    GradientDrawable gradientDrawable2 = (GradientDrawable) background2;
                    if (this.LIZLLL.getSelectedDotColor() != this.LIZLLL.getDotsColor()) {
                        DuxCarouselIndicator duxCarouselIndicator = this.LIZLLL;
                        Object objEvaluate = duxCarouselIndicator.p.evaluate(f, Integer.valueOf(duxCarouselIndicator.getSelectedDotColor()), Integer.valueOf(this.LIZLLL.getDotsColor()));
                        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) objEvaluate).intValue();
                        DuxCarouselIndicator duxCarouselIndicator2 = this.LIZLLL;
                        Object objEvaluate2 = duxCarouselIndicator2.p.evaluate(f, Integer.valueOf(duxCarouselIndicator2.getDotsColor()), Integer.valueOf(this.LIZLLL.getSelectedDotColor()));
                        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                        gradientDrawable2.setColor(((Integer) objEvaluate2).intValue());
                        InterfaceC2281771ECu pager = this.LIZLLL.getPager();
                        if (pager != null && i == pager.getCurrentItem()) {
                            gradientDrawable.setColor(this.LIZLLL.getSelectedDotColor());
                        } else {
                            gradientDrawable.setColor(iIntValue);
                        }
                    }
                }
                this.LIZLLL.invalidate();
            }
        };
    }

    @Override // com.bytedance.dux.indicator.DuxBaseIndicator
    public final void LJII() {
        LinearLayout linearLayout = this.f7507m;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            linearLayout = null;
        }
        LinearLayout linearLayout3 = this.f7507m;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
        } else {
            linearLayout2 = linearLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(linearLayout, linearLayout2.getChildCount() - 1);
        this.c.remove(r1.size() - 1);
    }

    @Override // com.bytedance.dux.indicator.DuxBaseIndicator
    public C2281741ECr getCustom() {
        float fApplyDimension;
        if (getLimitLargeFontScale()) {
            fApplyDimension = TypedValue.applyDimension(1, 6 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = TypedValue.applyDimension(2, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        return new C2281741ECr(fApplyDimension, TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), new int[]{R.attr.__res_0x7f040400, R.attr.__res_0x7f040402, R.attr.__res_0x7f040406, R.attr.__res_0x7f040512, R.attr.__res_0x7f040513, R.attr.__res_0x7f040514, R.attr.__res_0x7f040515, R.attr.__res_0x7f040516, R.attr.__res_0x7f040a38});
    }

    public final void setSelectedDotColor(int i) {
        if (this.o != i) {
            this.o = i;
            LJFF();
        }
    }

    public final void setDotsWidthFactor(float f) {
        if (this.n != f) {
            if (f < 1.0f) {
                f = 2.667f;
            }
            this.n = f;
        }
    }

    @Override // com.bytedance.dux.indicator.DuxBaseIndicator, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.ind1.DuxCarouselIndicator", "com_bytedance_dux_indicator_DuxCarouselIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.dux.indicator.DuxBaseIndicator
    public final void LIZLLL(int i) {
        GradientDrawable gradientDrawable;
        View view = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(view, "get(...)");
        View view2 = view;
        Drawable background = view2.getBackground();
        if (background instanceof GradientDrawable) {
            gradientDrawable = (GradientDrawable) background;
            if (gradientDrawable != null) {
                InterfaceC2281771ECu pager = getPager();
                Intrinsics.checkNotNull(pager);
                if (i == pager.getCurrentItem()) {
                    gradientDrawable.setColor(this.o);
                } else {
                    gradientDrawable.setColor(getDotsColor());
                }
                gradientDrawable.setCornerRadius(getDotsCornerRadius());
                gradientDrawable.setStroke((int) getDotsStrokeWidth(), getDotsStrokeColor());
            }
        } else {
            gradientDrawable = null;
        }
        view2.setBackground(gradientDrawable);
        view2.invalidate();
    }

    @Override // com.bytedance.dux.indicator.DuxBaseIndicator
    public final void LIZ(int i) {
        int dotsColor;
        int dotsColor2;
        View imageView = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) getDotsSize(), (int) getDotsSize());
        layoutParams.setMargins((int) getDotsSpacing(), 0, (int) getDotsSpacing(), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getDotsCornerRadius());
        if (isInEditMode()) {
            if (i == 0) {
                dotsColor2 = this.o;
            } else {
                dotsColor2 = getDotsColor();
            }
            gradientDrawable.setColor(dotsColor2);
        } else {
            InterfaceC2281771ECu pager = getPager();
            if (pager != null && pager.getCurrentItem() == i) {
                dotsColor = this.o;
            } else {
                dotsColor = getDotsColor();
            }
            gradientDrawable.setColor(dotsColor);
        }
        gradientDrawable.setStroke((int) getDotsStrokeWidth(), getDotsStrokeColor());
        imageView.setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS12S0101000_16(this, i, 2));
        imageView.setImportantForAccessibility(2);
        this.c.add(imageView);
        LinearLayout linearLayout = this.f7507m;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            linearLayout = null;
        }
        linearLayout.addView(imageView);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxCarouselIndicator(Context context, AttributeSet attributeSet, int i) {
        LinearLayout linearLayout = null;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = 0;
        super(context, attributeSet, 0, false);
        Lazy lazy = DuxLargeFontHelper.LIZ;
        DuxLargeFontHelper.LIZ(q, null);
        this.n = 2.667f;
        this.o = getDotsColor();
        this.p = new ArgbEvaluator();
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.f7507m = linearLayout2;
        linearLayout2.setOrientation(0);
        LinearLayout linearLayout3 = this.f7507m;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
        } else {
            linearLayout = linearLayout3;
        }
        addView(linearLayout, -2, -2);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, getCustom().LIZJ);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setSelectedDotColor(typedArrayObtainStyledAttributes.getColor(8, getDotsColor()));
            setDotsWidthFactor(typedArrayObtainStyledAttributes.getFloat(2, this.n));
            typedArrayObtainStyledAttributes.recycle();
        }
        if (isInEditMode()) {
            int size = this.c.size();
            do {
                LIZ(i2 + size);
                i2++;
            } while (i2 < 5);
            LJ();
        }
    }
}
