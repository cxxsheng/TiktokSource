package com.ss.android.ugc.aweme.tools.infini.brush.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BrushBottomItemView extends ConstraintLayout {
    public Drawable a;
    public String b;
    public ImageView c;
    public TextView d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;

    private final Drawable getLoadingDrawable() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Drawable) value;
    }

    private final RotateAnimation getRotateAnimation() {
        return (RotateAnimation) this.g.getValue();
    }

    public final void D1() {
        this.e = true;
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setImageDrawable(getLoadingDrawable());
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.startAnimation(getRotateAnimation());
        }
    }

    public final void E1() {
        if (this.e) {
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setImageDrawable(this.a);
            }
            getRotateAnimation().cancel();
            this.e = false;
        }
    }

    public final void setBackground(int i) {
        setBackgroundResource(i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bru.v.BrushBottomItemView", "com_ss_android_ugc_aweme_tools_infini_brush_view_BrushBottomItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrushBottomItemView(Context context, AttributeSet attributeSet) {
        ImageView imageView;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 692));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(448));
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d05b6, this);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mn_);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1s__res_0x7f0ab4c7);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040427, R.attr.__res_0x7f0406f6});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = typedArrayObtainStyledAttributes.getDrawable(1);
            this.b = typedArrayObtainStyledAttributes.getString(0);
            typedArrayObtainStyledAttributes.recycle();
        }
        Drawable drawable = this.a;
        if (drawable != null && (imageView = this.c) != null) {
            imageView.setImageDrawable(drawable);
        }
        if (StringExtKt.isNotNullOrEmpty(this.b)) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(this.b);
            }
            setContentDescription(this.b);
        }
    }
}
