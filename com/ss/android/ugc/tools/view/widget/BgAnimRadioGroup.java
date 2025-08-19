package com.ss.android.ugc.tools.view.widget;

import X.C0XNL;
import X.C1473905j4;
import X.InterfaceC827500WRl;
import Y.ACListenerS57S0100000_20;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BgAnimRadioGroup extends FrameLayout {
    public int a;
    public float b;
    public float c;
    public float d;
    public int e;
    public int f;
    public InterfaceC827500WRl g;
    public final View h;
    public final LinearLayout i;
    public final ValueAnimator j;
    public final ACListenerS57S0100000_20 k;

    public final LinearLayout getContainer() {
        return this.i;
    }

    public final int getItemTextNormalColor() {
        return this.e;
    }

    public final int getItemTextSelectColor() {
        return this.f;
    }

    public final float getItemTextSize() {
        return this.d;
    }

    public final void setItemTextNormalColor(int i) {
        this.e = i;
    }

    public final void setItemTextSelectColor(int i) {
        this.f = i;
    }

    public final void setItemTextSize(float f) {
        this.d = f;
    }

    public final void setOnItemChangeListener(InterfaceC827500WRl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    public final void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d376d, this.i, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        textView.setText(content);
        textView.setTextSize(0, this.d);
        textView.setTextColor(this.e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.k);
        C1473905j4.LIZIZ(textView);
        this.i.addView(textView);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.BgAnimRadioGroup", "com_ss_android_ugc_tools_view_widget_BgAnimRadioGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCurrentItem(int i) {
        int i2;
        if (i >= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, i).setSelected(true);
        }
        int i3 = this.a;
        if (i3 >= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, i3).setSelected(false);
        }
        this.a = i;
        int childCount = this.i.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, i4);
            if (i4 == i) {
                i2 = this.f;
            } else {
                i2 = this.e;
            }
            LIZIZ(i2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
    }

    public final void LIZIZ(int i, View view) {
        if (view != null && (view instanceof TextView) && this.f != -1) {
            ((TextView) view).setTextColor(i);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChild(this.h, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()) / this.i.getChildCount(), Integer.MIN_VALUE), i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgAnimRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        this.h = view;
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        this.i = linearLayout;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 112));
        this.j = valueAnimatorOfFloat;
        this.k = new ACListenerS57S0100000_20(this, 193);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04078e, R.attr.__res_0x7f040796, R.attr.__res_0x7f04079b, R.attr.__res_0x7f04079f}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.d = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.f = typedArrayObtainStyledAttributes.getColor(2, -1);
        typedArrayObtainStyledAttributes.recycle();
        view.setBackground(drawable);
        addView(view);
        addView(linearLayout);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, this.a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            this.h.setX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getX());
        }
    }
}
