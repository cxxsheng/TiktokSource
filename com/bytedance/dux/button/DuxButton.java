package com.bytedance.dux.button;

import X.C0XNL;
import X.C1C2T;
import X.C1CMD;
import X.C1CMF;
import X.C1EI9;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.CountDownTimer;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.utils.EmojiTextViewHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public class DuxButton extends MaterialButton {
    public static final DuxComponent x = DuxComponent.BUTTON;
    public Drawable a;
    public ColorStateList b;
    public Float c;
    public Float d;
    public int e;
    public int f;
    public int g;
    public int h;
    public CountDownTimer i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f7498m;
    public float n;
    public boolean o;
    public C1CMF p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f7499t;
    public EmojiTextViewHelper u;
    public CharSequence v;
    public Drawable w;

    private final EmojiTextViewHelper getEmojiViewHelper() {
        EmojiTextViewHelper emojiTextViewHelper = this.u;
        if (emojiTextViewHelper == null) {
            EmojiTextViewHelper emojiTextViewHelper2 = new EmojiTextViewHelper(this);
            this.u = emojiTextViewHelper2;
            return emojiTextViewHelper2;
        }
        return emojiTextViewHelper;
    }

    public final Rect getInset() {
        return new Rect(this.e, this.g, this.f, this.h);
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final boolean LIZJ() {
        if (getIcon() instanceof RotatingDrawable) {
            Drawable icon = getIcon();
            Intrinsics.checkNotNull(icon, "null cannot be cast to non-null type com.bytedance.dux.drawable.RotatingDrawable");
            return ((RotatingDrawable) icon).isRunning();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        Drawable drawable;
        super.drawableStateChanged();
        Drawable drawable2 = this.a;
        if (drawable2 != null && drawable2.isStateful() && (drawable = this.a) != null) {
            drawable.setState(getDrawableState());
        }
    }

    private final void LIZLLL() {
        if (this.b == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getCornerRadius());
        DrawableCompat.setTintList(gradientDrawable, this.b);
        Intrinsics.checkNotNull(gradientDrawable);
        setForegroundDrawable(new InsetDrawable((Drawable) gradientDrawable, this.e, this.g, this.f, this.h));
    }

    public final void endLoading() {
        if (LIZJ()) {
            Drawable icon = getIcon();
            if (icon instanceof RotatingDrawable) {
                ((RotatingDrawable) icon).stop();
            }
            setText(this.v);
            this.v = null;
            setIconSize(this.f7499t);
            setIcon(this.w);
            this.w = null;
        }
    }

    public final void startLoading() {
        this.w = getIcon();
        RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0816c3));
        rotatingDrawable.start();
        this.v = getText();
        setText("");
        setIcon(rotatingDrawable);
        setIconSize(this.s);
    }

    public final void setEnableParseEmoji(boolean z) {
        getEmojiViewHelper().LIZJ(z);
    }

    private final void setAdaptLargeFont(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.k = DuxLargeFontHelper.LIZ(x, bool);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    public final void setTextSpec(DuxTextView.TextSpec textSpec) {
        Intrinsics.checkNotNullParameter(textSpec, "textSpec");
        TextViewCompat.setTextAppearance(this, textSpec.getTextStyle());
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        InputFilter[] inputFilterArrLIZIZ = getEmojiViewHelper().LIZIZ(inputFilterArr);
        if (inputFilterArrLIZIZ != null && inputFilterArrLIZIZ.length != 0) {
            super.setFilters(inputFilterArrLIZIZ);
        } else {
            super.setFilters(inputFilterArr);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (!super.verifyDrawable(who) && !Intrinsics.areEqual(who, this.a)) {
            return false;
        }
        return true;
    }

    public final void LJ(final C1C2T config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.j = getText().toString();
        if (config.LJ) {
            setEnabled(false);
        }
        CountDownTimer countDownTimer = this.i;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        final long j = config.LIZ;
        final long j2 = config.LIZIZ;
        CountDownTimer countDownTimer2 = new CountDownTimer(j, j2) { // from class: X.1C2S
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Function0<Unit> function0 = config.LIZLLL;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    DuxButton duxButton = this.LIZ;
                    duxButton.setText(duxButton.j);
                    this.LIZ.setEnabled(true);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j3) {
                DuxButton duxButton = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.j);
                sb.append(" (");
                sb.append((int) ((j3 / 1000) + 1));
                sb.append("s)");
                duxButton.setText(StringBuilderCache.release(sb));
                Function1<Long, Unit> function1 = config.LIZJ;
                if (function1 != null) {
                    function1.invoke(Long.valueOf(j3));
                }
            }
        };
        CallbackContextCarrier.captureAndSet(countDownTimer2);
        this.i = countDownTimer2.start();
    }

    @Override // com.google.android.material.button.MaterialButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.but.dux11", "com_bytedance_dux_button_DuxButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            Float f = this.c;
            if (f != null) {
                Intrinsics.checkNotNull(f);
                setAlpha(f.floatValue());
                return;
            }
            return;
        }
        Float f2 = this.d;
        if (f2 == null) {
            return;
        }
        Intrinsics.checkNotNull(f2);
        setAlpha(f2.floatValue());
    }

    public void setForegroundDrawable(Drawable drawable) {
        if (Intrinsics.areEqual(this.a, drawable)) {
            return;
        }
        Drawable drawable2 = this.a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(drawable2);
        }
        this.a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
        }
        requestLayout();
        invalidate();
    }

    public void LIZ(int i) throws Resources.NotFoundException {
        ColorStateList colorStateListValueOf;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(i, new int[]{android.R.attr.textAppearance, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.background, android.R.attr.paddingLeft, android.R.attr.paddingTop, android.R.attr.paddingRight, android.R.attr.paddingBottom, android.R.attr.foreground, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.drawablePadding, android.R.attr.insetLeft, android.R.attr.insetRight, android.R.attr.insetTop, android.R.attr.insetBottom, android.R.attr.stateListAnimator, R.attr.__res_0x7f0400d0, R.attr.__res_0x7f04010c, R.attr.__res_0x7f04017e, R.attr.__res_0x7f0402fc, R.attr.__res_0x7f0402fd, R.attr.__res_0x7f04034b, R.attr.elevation, R.attr.__res_0x7f04059a, R.attr.__res_0x7f0405f9, R.attr.__res_0x7f04068e, R.attr.__res_0x7f040691, R.attr.__res_0x7f040695, R.attr.__res_0x7f04075f, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040b20, R.attr.__res_0x7f040c8b, R.attr.__res_0x7f040d00, R.attr.__res_0x7f040d01, R.attr.__res_0x7f040d14, R.attr.__res_0x7f040d18, R.attr.__res_0x7f040d19});
        try {
            try {
                if (typedArrayObtainStyledAttributes.hasValue(2)) {
                    setTextColor(typedArrayObtainStyledAttributes.getColorStateList(2));
                }
                if (typedArrayObtainStyledAttributes.hasValue(17)) {
                    setBackgroundTintList(typedArrayObtainStyledAttributes.getColorStateList(17));
                }
                if (typedArrayObtainStyledAttributes.hasValue(32)) {
                    colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(32);
                } else {
                    colorStateListValueOf = ColorStateList.valueOf(0);
                }
                setStrokeColor(colorStateListValueOf);
                setStrokeWidth((int) typedArrayObtainStyledAttributes.getDimension(35, 0.0f));
                ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(28);
                if (colorStateList == null) {
                    colorStateList = ColorStateList.valueOf(0);
                    Intrinsics.checkNotNullExpressionValue(colorStateList, "valueOf(...)");
                }
                setIconTint(colorStateList);
                ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(25);
                if (colorStateList2 == null) {
                    colorStateList2 = ColorStateList.valueOf(0);
                    Intrinsics.checkNotNullExpressionValue(colorStateList2, "valueOf(...)");
                }
                this.b = colorStateList2;
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(8);
                if (drawable == null) {
                    LIZLLL();
                } else {
                    setForegroundDrawable(drawable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.but.dux11", "app1stycol", "java/lang/Exception", ProfileManager.VERSION);
                C1EI9.LIZ("DuxButton", "apply style Color: " + e);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxButton(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.__res_0x7f120330), attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.k = DuxLargeFontHelper.LIZ(x, null);
        this.q = -1;
        this.r = -1;
        LIZIZ(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.k = DuxLargeFontHelper.LIZ(x, null);
        this.q = -1;
        this.r = -1;
        LIZIZ(new ContextThemeWrapper(context, R.style.__res_0x7f120330), attributeSet, i);
    }

    private final void LIZIZ(Context context, AttributeSet attributeSet, int i) {
        C1CMD c1cmdLIZJ;
        Integer numLIZIZ;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.textAppearance, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.background, android.R.attr.paddingLeft, android.R.attr.paddingTop, android.R.attr.paddingRight, android.R.attr.paddingBottom, android.R.attr.foreground, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.drawablePadding, android.R.attr.insetLeft, android.R.attr.insetRight, android.R.attr.insetTop, android.R.attr.insetBottom, android.R.attr.stateListAnimator, R.attr.__res_0x7f0400d0, R.attr.__res_0x7f04010c, R.attr.__res_0x7f04017e, R.attr.__res_0x7f0402fc, R.attr.__res_0x7f0402fd, R.attr.__res_0x7f04034b, R.attr.elevation, R.attr.__res_0x7f04059a, R.attr.__res_0x7f0405f9, R.attr.__res_0x7f04068e, R.attr.__res_0x7f040691, R.attr.__res_0x7f040695, R.attr.__res_0x7f04075f, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040b20, R.attr.__res_0x7f040c8b, R.attr.__res_0x7f040d00, R.attr.__res_0x7f040d01, R.attr.__res_0x7f040d14, R.attr.__res_0x7f040d18, R.attr.__res_0x7f040d19}, i, R.style.__res_0x7f12033e);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getColorStateList(25);
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setAdaptLargeFont(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(18, false)));
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(8);
        this.l = typedArrayObtainStyledAttributes.getBoolean(30, false);
        this.f7498m = typedArrayObtainStyledAttributes.getDimension(36, 0.0f);
        this.n = typedArrayObtainStyledAttributes.getDimension(37, 0.0f);
        this.o = typedArrayObtainStyledAttributes.getBoolean(29, false);
        this.p = C1CMF.LJFF.LIZ(this.l);
        this.q = typedArrayObtainStyledAttributes.getInt(20, -1);
        this.r = typedArrayObtainStyledAttributes.getInt(21, -1);
        this.s = getIconSize();
        this.f7499t = getIconSize();
        C1CMF c1cmf = this.p;
        if (c1cmf != null && (c1cmdLIZJ = c1cmf.LIZJ(this.q, this.r)) != null) {
            Float fLIZIZ = c1cmdLIZJ.LIZIZ();
            if (fLIZIZ != null) {
                setTextSize(1, fLIZIZ.floatValue());
            }
            if (c1cmdLIZJ.LIZLLL() != null) {
                setIconSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (c1cmdLIZJ.LIZJ() != null) {
                setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (this.o) {
                setMinWidth(getMinHeight());
            }
            C1CMF c1cmf2 = this.p;
            if (c1cmf2 != null && (numLIZIZ = c1cmf2.LIZIZ()) != null) {
                int iIntValue = numLIZIZ.intValue();
                if (this.r == 0 && this.q == 0) {
                    this.s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                if (this.r == 0 && this.q == 1) {
                    float f = iIntValue;
                    this.f7499t = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    this.s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    setIconSize(this.f7499t);
                }
            }
        } else if (this.k && this.f7498m > 0.0f && this.n > 0.0f) {
            int minHeight = getMinHeight();
            if (this.l) {
                float textSize = getTextSize();
                float f2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                if (f2 > 1.15f) {
                    textSize = (textSize / f2) * 1.15f;
                }
                setTextSize(0, textSize);
                int iconSize = getIconSize();
                float f3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                float f4 = iconSize;
                if (f3 > 1.15f) {
                    f4 = (f4 / f3) * 1.15f;
                }
                setIconSize(MathKt__MathJVMKt.roundToInt(f4));
                float f5 = this.f7498m;
                float f6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                if (f6 > 1.15f) {
                    f5 = (f5 / f6) * 1.15f;
                }
                this.f7498m = f5;
            }
            if (minHeight > 0) {
                float f7 = this.f7498m + this.n;
                if (f7 > minHeight) {
                    setMinHeight((int) f7);
                }
            }
            if (this.o) {
                setMinWidth(getMinHeight());
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.insetLeft, android.R.attr.insetRight, android.R.attr.insetTop, android.R.attr.insetBottom, R.attr.__res_0x7f0400d0, R.attr.__res_0x7f04017e, R.attr.__res_0x7f04034b, R.attr.__res_0x7f04068a, R.attr.__res_0x7f04068e, R.attr.__res_0x7f040691, R.attr.__res_0x7f040692, R.attr.__res_0x7f040695, R.attr.__res_0x7f040696, R.attr.__res_0x7f040b20, R.attr.__res_0x7f040c8b, R.attr.__res_0x7f040d14}, i, R.style.__res_0x7f12033e);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        this.e = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
        this.g = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, 0);
        this.h = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, 0);
        this.f = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(34)) {
                this.c = Float.valueOf(typedArrayObtainStyledAttributes2.getFloat(34, 1.0f));
            }
            if (typedArrayObtainStyledAttributes2.hasValue(33)) {
                this.d = Float.valueOf(typedArrayObtainStyledAttributes2.getFloat(33, 1.0f));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.but.dux11", "in", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init attributes error:");
            sb.append(e.getMessage());
            C1EI9.LIZIZ("DuxButton", StringBuilderCache.release(sb), null);
        }
        typedArrayObtainStyledAttributes2.recycle();
        if (drawable == null) {
            LIZLLL();
        } else {
            setForegroundDrawable(drawable);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            invalidate();
        }
    }
}
