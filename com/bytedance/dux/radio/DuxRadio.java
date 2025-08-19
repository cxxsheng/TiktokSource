package com.bytedance.dux.radio;

import X.C0XNL;
import X.C839250WpM;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class DuxRadio extends AppCompatRadioButton {
    public static final DuxComponent k = DuxComponent.RADIO;
    public final boolean d;
    public boolean e;
    public final boolean f;
    public final boolean g;
    public boolean h;
    public int i;
    public boolean j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxRadio(Context context, AttributeSet attributeSet) {
        this(0, 60, context, attributeSet, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getAdaptLargeFont() {
        return this.j;
    }

    private final Drawable getCheckDrawableNew() {
        C839250WpM c839250WpM = new C839250WpM(this);
        c839250WpM.LIZIZ(Integer.valueOf(R.drawable.__res_0x7f08183d), Integer.valueOf(R.drawable.__res_0x7f08183c), null, null);
        return c839250WpM;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.d && this.g) {
            ViewExtensionsKt.expandTouchArea(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    private final Drawable getRoundDrawableNew() {
        C839250WpM c839250WpM = new C839250WpM(this);
        boolean z = this.f;
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f08185a);
        if (z) {
            c839250WpM.LIZIZ(numValueOf, Integer.valueOf(R.drawable.__res_0x7f081859), Integer.valueOf(R.drawable.__res_0x7f081837), Integer.valueOf(R.drawable.__res_0x7f081833));
            return c839250WpM;
        }
        c839250WpM.LIZIZ(numValueOf, Integer.valueOf(R.drawable.__res_0x7f081858), Integer.valueOf(R.drawable.__res_0x7f081836), Integer.valueOf(R.drawable.__res_0x7f081832));
        return c839250WpM;
    }

    public final void LIZ() {
        int i;
        Drawable drawable;
        Drawable drawable2;
        if (this.d) {
            return;
        }
        if (this.i == 1) {
            if (this.j) {
                drawable2 = getCheckDrawableNew();
            } else {
                drawable2 = AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f081856);
            }
            if (this.h && drawable2 != null) {
                DrawableCompat.wrap(drawable2);
                Drawable drawableMutate = drawable2.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06028b));
            }
            setButtonDrawable(drawable2);
        } else {
            if (this.j) {
                drawable = getRoundDrawableNew();
            } else {
                Context context = getContext();
                if (this.f) {
                    i = R.drawable.__res_0x7f08185e;
                } else {
                    i = R.drawable.__res_0x7f08185d;
                }
                drawable = AppCompatResources.getDrawable(context, i);
            }
            setButtonDrawable(drawable);
        }
        setChecked(isChecked());
    }

    public final void setAdaptLargeFont(boolean z) {
        this.j = z;
    }

    public final void setAdaptDarkModeForStyle1(boolean z) {
        this.h = z;
        LIZ();
    }

    public final void setAdaptLargeFont(Boolean bool) {
        setAdaptLargeFontInternal(bool);
        LIZ();
    }

    public final void setLimitLargeFontScale(boolean z) {
        this.e = z;
        LIZ();
    }

    private final void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.j = DuxLargeFontHelper.LIZ(k, bool);
    }

    public final void setStyle(int i) {
        if (this.d) {
            return;
        }
        this.i = i;
        LIZ();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        int i;
        super.setChecked(z);
        if (!this.d && this.i == 1) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            setVisibility(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.rad.DuxRadio", "com_bytedance_dux_radio_DuxRadio_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView
    @Deprecated(message = "Use DuxTextView individually", replaceWith = @ReplaceWith(expression = "DuxTextView", imports = {}))
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxRadio(int i, int i2, Context context, AttributeSet attributeSet, boolean z) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        i = (i2 & 4) != 0 ? 0 : i;
        z = (i2 & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        this.d = z;
        this.e = false;
        this.g = true;
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.j = DuxLargeFontHelper.LIZ(k, null);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04010e, R.attr.__res_0x7f040550, R.attr.__res_0x7f0405d0, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040a8d}, i, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.d = typedArrayObtainStyledAttributes.getBoolean(3, z);
            this.i = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.g = typedArrayObtainStyledAttributes.getBoolean(1, true);
            this.f = typedArrayObtainStyledAttributes.getBoolean(2, false);
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                setAdaptLargeFontInternal(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
            }
            if (typedArrayObtainStyledAttributes.hasValue(4)) {
                this.e = typedArrayObtainStyledAttributes.getBoolean(4, this.e);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (!this.d) {
            LIZ();
        } else {
            setClickable(true);
        }
    }
}
