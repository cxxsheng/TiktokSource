package com.bytedance.android.uicomponent.button;

import X.C06SV;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UIButton extends AppCompatTextView {
    public final float a;
    public final int b;
    public final int c;
    public final Rect d;

    public final Rect getBounds() {
        return this.d;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.uic.but.UIButton", "com_bytedance_android_uicomponent_button_UIButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UIButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e4e, R.attr.__res_0x7f040e4f, R.attr.__res_0x7f040e56, R.attr.__res_0x7f040e57, R.attr.__res_0x7f040e58, R.attr.__res_0x7f040e59, R.attr.__res_0x7f040e5a, R.attr.__res_0x7f040e5b});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i2 = typedArrayObtainStyledAttributes.getInt(0, 1);
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2 || i2 != 3) {
                    this.a = C06SV.LIZ(context, 4.0f);
                    this.b = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e47);
                    this.c = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e47);
                } else {
                    this.a = C06SV.LIZ(context, 4.0f);
                    this.b = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e46);
                    this.c = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e46);
                }
            } else {
                this.a = C06SV.LIZ(context, 4.0f);
                this.b = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e48);
                this.c = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e48);
            }
        } else {
            this.a = C06SV.LIZ(context, 2.0f);
            this.b = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e49);
            this.c = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e49);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(4);
        Drawable drawable2 = null;
        if (drawable != null) {
            drawable.setBounds(0, 0, this.b, this.c);
        } else {
            drawable = null;
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(6);
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.b, this.c);
        } else {
            drawable3 = null;
        }
        Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(5);
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, this.b, this.c);
        } else {
            drawable4 = null;
        }
        Drawable drawable5 = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable5 != null) {
            drawable5.setBounds(0, 0, this.b, this.c);
            drawable2 = drawable5;
        }
        setCompoundDrawables(drawable, drawable3, drawable4, drawable2);
        setCompoundDrawablePadding((int) this.a);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        getPaint().getTextBounds(getText().toString(), 0, getText().length(), this.d);
        int width = (int) ((getWidth() / 2.0d) - (((this.b + this.a) + this.d.width()) / 2.0d));
        setCompoundDrawablePadding((int) ((-width) + this.a));
        boolean z3 = true;
        if (getCompoundDrawables()[0] != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (getCompoundDrawables()[2] == null) {
            z3 = false;
        }
        if (z2) {
            if (z3) {
                setPadding(width, getPaddingTop(), width, getPaddingBottom());
                return;
            } else {
                setPadding(width, getPaddingTop(), 0, getPaddingBottom());
                return;
            }
        }
        if (z3) {
            setPadding(0, getPaddingTop(), width, getPaddingBottom());
        } else {
            setPadding(0, getPaddingTop(), 0, getPaddingBottom());
        }
    }
}
