package com.bytedance.dux.filter;

import X.C0XNL;
import X.C1111104Gc;
import X.C347170DcW;
import X.InterfaceC347210Dca;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public class DuxFilter extends C347170DcW {
    public static final DuxComponent l = DuxComponent.FILTER;
    public final boolean a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public final int f;
    public Drawable g;
    public final boolean h;
    public boolean i;
    public int j;
    public boolean k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxFilter(Context context, AttributeSet attributeSet) {
        this(60, context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setSelectChangeListener(InterfaceC347210Dca listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final boolean getIsAlwaysLight() {
        return this.i;
    }

    public final int getStyle() {
        return this.f;
    }

    private final float getFontScale() {
        if (this.k) {
            if (this.a) {
                return RangesKt___RangesKt.coerceAtMost(getContext().getResources().getConfiguration().fontScale, 1.15f);
            }
            if (!this.a) {
                return getContext().getResources().getConfiguration().fontScale;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void LIZ() {
        int iRoundToInt;
        int i;
        int i2;
        float f;
        DisplayMetrics displayMetrics;
        Drawable drawableMutate;
        if (!isEnabled()) {
            return;
        }
        int i3 = this.f;
        if (i3 != 1 && i3 != 2) {
            iRoundToInt = -1;
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        setMinHeight(iRoundToInt);
        boolean zIsSelected = isSelected();
        int i4 = R.color.Transparent;
        int i5 = R.color.TextReverse;
        if (zIsSelected) {
            int i6 = this.f;
            if (i6 != 1) {
                i4 = R.color.BGInput;
                if (i6 != 2) {
                    boolean z = this.i;
                    if (z) {
                        i = R.color.BGInputReverse;
                    } else {
                        i = R.color.BGInput;
                        i5 = R.color.TextPrimary;
                    }
                    this.j = i5;
                    if (z) {
                        i4 = R.color.BGInputReverse;
                    }
                    setTypeface(null, 1);
                } else {
                    boolean z2 = this.i;
                    if (z2) {
                        i = R.color.BGInputReverse;
                    } else {
                        i = R.color.BGInput;
                        i5 = R.color.TextPrimary;
                    }
                    this.j = i5;
                    if (z2) {
                        i4 = R.color.BGInputReverse;
                    }
                    setTypeface(null, 1);
                }
            } else {
                boolean z3 = this.i;
                int i7 = R.color.__res_0x7f060156;
                if (z3) {
                    i = R.color.__res_0x7f060156;
                } else {
                    i = R.color.__res_0x7f060180;
                    i7 = R.color.__res_0x7f060180;
                }
                this.j = i7;
                setTypeface(null, 1);
            }
        } else {
            int i8 = this.f;
            i = R.color.__res_0x7f0601ed;
            if (i8 != 1) {
                if (i8 != 2) {
                    boolean z4 = this.i;
                    i4 = R.color.__res_0x7f060040;
                    if (z4) {
                        i = R.color.BGInputReverse;
                        i2 = R.color.TextReverse3;
                    } else {
                        i = R.color.__res_0x7f060040;
                        i2 = R.color.__res_0x7f060198;
                    }
                    this.j = i2;
                    if (z4) {
                        i4 = R.color.BGInputReverse;
                    }
                    setTypeface(null, 0);
                } else {
                    if (!this.i) {
                        i = R.color.__res_0x7f0600f3;
                        i5 = R.color.TextPrimary;
                    }
                    this.j = i5;
                    setTypeface(null, 0);
                }
            } else {
                if (!this.i) {
                    i = R.color.__res_0x7f0600f3;
                    i5 = R.color.TextPrimary;
                }
                this.j = i5;
                setTypeface(null, 0);
            }
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (this.f == 0) {
            f = 4;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 8;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)));
        int i9 = this.f;
        if (i9 == 1 || (i9 == 2 && !isSelected())) {
            gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i4));
        setBackground(gradientDrawable);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.j));
        if (this.h) {
            if (this.g == null) {
                Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0817ef);
                if (drawable != null) {
                    drawableMutate = drawable.mutate();
                } else {
                    drawableMutate = null;
                }
                this.g = drawableMutate;
            }
            Drawable drawable2 = this.g;
            Intrinsics.checkNotNull(drawable2);
            DrawableCompat.wrap(drawable2);
            Intrinsics.checkNotNullExpressionValue(drawable2, "wrap(...)");
            DrawableCompat.setTintMode(drawable2, PorterDuff.Mode.SRC_IN);
            DrawableCompat.setTint(drawable2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.j));
            drawable2.setBounds(0, 0, (int) (drawable2.getIntrinsicWidth() * getFontScale()), (int) (drawable2.getIntrinsicHeight() * getFontScale()));
            setGravity(8388629);
            setCompoundDrawables(null, null, drawable2, null);
            int i10 = this.d;
            int i11 = this.e;
            setPadding(i10, i11, i10, i11);
            return;
        }
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        int i12 = this.b;
        int i13 = this.c;
        setPadding(i12, i13, i12, i13);
        setGravity(17);
    }

    public final void setAlwaysLight(boolean z) {
        this.i = z;
        LIZ();
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        LIZ();
    }

    private final void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.k = DuxLargeFontHelper.LIZ(l, bool);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            setAlpha(1.0f);
            LIZ();
        } else {
            setAlpha(0.5f);
        }
    }

    @Override // X.C347170DcW, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.fi.DuxFilter", "com_bytedance_dux_filter_DuxFilter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAdaptLargeFont(Boolean bool) {
        float f;
        DisplayMetrics displayMetrics;
        setAdaptLargeFontInternal(bool);
        if (this.k) {
            f = 12;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 16;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = iRoundToInt;
        this.e = iRoundToInt2;
        LIZ();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxFilter(int i, Context context, AttributeSet attributeSet) {
        float fApplyDimension;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = false;
        float f = 12;
        this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 16;
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f3 = 7;
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.k = DuxLargeFontHelper.LIZ(l, null);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f0405c4, R.attr.__res_0x7f0405ce, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040c41}, 0, 0);
        try {
            this.f = typedArrayObtainStyledAttributes.getInt(2, 0);
            this.h = typedArrayObtainStyledAttributes.getBoolean(4, false);
            this.i = typedArrayObtainStyledAttributes.getBoolean(1, false);
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                setAdaptLargeFontInternal(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
            }
            boolean z = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.a = z;
            typedArrayObtainStyledAttributes.recycle();
            setSingleLine();
            setTextSize(0, context.getResources().getDimension(R.dimen.__res_0x7f07050f));
            setCompoundDrawablePadding(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07050e));
            if (this.k) {
                fApplyDimension = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            } else {
                fApplyDimension = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(fApplyDimension);
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.d = iRoundToInt;
            this.e = iRoundToInt2;
            setGravity(17);
            if (z) {
                C1111104Gc.LIZJ(this, 13.0f);
            }
            LIZ();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
