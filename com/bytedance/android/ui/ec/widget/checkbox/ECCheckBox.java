package com.bytedance.android.ui.ec.widget.checkbox;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ECCheckBox extends AppCompatImageView implements Checkable {
    public static final int[] l = {R.attr.state_checked};
    public int a;
    public int b;
    public int c;
    public boolean d;
    public ColorFilter e;
    public ColorFilter f;
    public OnCheckedChangeListener g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;

    public interface OnCheckedChangeListener {
        void onCheckedChanged(ECCheckBox eCCheckBox, boolean z);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.d);
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        boolean zPerformClick = super.performClick();
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    public final void LJ() {
        ColorFilter colorFilter;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.clearColorFilter();
        }
        LIZJ();
        Drawable drawable2 = getDrawable();
        if (drawable2 != null) {
            if (this.d) {
                colorFilter = this.e;
            } else {
                colorFilter = this.f;
            }
            drawable2.setColorFilter(colorFilter);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.j) {
            final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final boolean z = false;
            if (getParent() != null) {
                ViewParent parent = getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                final ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup != null) {
                    TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.045K
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Rect rect = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this, rect);
                            int iWidth = (iRoundToInt - rect.width()) / 2;
                            int iHeight = (iRoundToInt - rect.height()) / 2;
                            if (iWidth < 0 && !z) {
                                iWidth = 0;
                            }
                            if (iHeight < 0 && !z) {
                                iHeight = 0;
                            }
                            rect.left -= iWidth;
                            rect.top -= iHeight;
                            rect.right += iWidth;
                            rect.bottom += iHeight;
                            viewGroup.setTouchDelegate(new TouchDelegate(rect, this));
                        }
                    });
                }
            }
        }
    }

    public final void LIZJ() {
        if (this.h != -1) {
            this.e = new ColorMatrixColorFilter(new float[]{1.0f, 0.0f, 0.0f, 0.0f, Color.red(r4), 0.0f, 1.0f, 0.0f, 0.0f, Color.green(r4), 0.0f, 0.0f, 1.0f, 0.0f, Color.blue(r4), 0.0f, 0.0f, 0.0f, (Color.alpha(r4) * 1.0f) / 255, 0.0f});
        }
        if (this.i != -1) {
            this.f = new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN);
        }
    }

    public final void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
        this.g = onCheckedChangeListener;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.d) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, l);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.d != z) {
            this.d = z;
            LJ();
            refreshDrawableState();
            OnCheckedChangeListener onCheckedChangeListener = this.g;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, this.d);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.k) {
            zOnTouchEvent = false;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.checkbox.ECCheckBox", "com_bytedance_android_ui_ec_widget_checkbox_ECCheckBox_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setShape(int i) throws Resources.NotFoundException {
        Drawable drawable;
        this.a = i;
        if (i == 0) {
            drawable = getResources().getDrawable(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0819a5);
        } else {
            drawable = getResources().getDrawable(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0819a6);
        }
        setImageDrawable(drawable);
        invalidate();
    }

    public final void setSize(int i) {
        int iRoundToInt;
        this.b = i;
        if (i == 0) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        this.c = iRoundToInt;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCheckBox(Context context) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = -1;
        this.i = -1;
        this.j = true;
        init(context, null, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400c6);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.c;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        int i4 = this.c;
        if (i4 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCheckBox(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.h = -1;
        this.i = -1;
        this.j = true;
        init(context, attrs, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400c6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCheckBox(Context context, AttributeSet attrs, int i) throws Resources.NotFoundException {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.h = -1;
        this.i = -1;
        this.j = true;
        init(context, attrs, i);
    }

    public final void init(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f04010e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04029f, com.ss.android.ugc.aweme.R.attr.__res_0x7f04032c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04032f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040330, com.ss.android.ugc.aweme.R.attr.__res_0x7f040331, com.ss.android.ugc.aweme.R.attr.__res_0x7f04040b}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.j = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.h = typedArrayObtainStyledAttributes.getColor(3, -1);
        this.i = typedArrayObtainStyledAttributes.getColor(5, -1);
        if (typedArrayObtainStyledAttributes.getDrawable(2) == null) {
            getResources().getDrawable(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0819a5);
        }
        this.k = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
        LIZJ();
        setShape(this.a);
        setSize(this.b);
        setBackgroundDrawable(null);
        LJ();
        setClickable(true);
    }
}
