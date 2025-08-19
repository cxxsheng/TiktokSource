package com.bytedance.ies.ui_for_d.view.customView;

import X.C0XNL;
import X.C835330Wj2;
import X.InterfaceC835340Wj3;
import Y.ACListenerS57S0100000_20;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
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
import java.util.List;

/* loaded from: classes14.dex */
public class NaviTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {
    public static final /* synthetic */ int s = 0;
    public final Context a;
    public List<String> b;
    public final LinearLayout c;
    public int d;
    public int e;
    public int f;
    public final Rect g;
    public final Drawable h;
    public float i;
    public int j;
    public float k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7817m;
    public final ValueAnimator n;
    public boolean o;
    public InterfaceC835340Wj3 p;
    public final C835330Wj2 q;
    public final C835330Wj2 r;

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.d);
        return bundle;
    }

    public void setOnTabSelectListener(InterfaceC835340Wj3 interfaceC835340Wj3) {
        this.p = interfaceC835340Wj3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C835330Wj2 c835330Wj2 = (C835330Wj2) valueAnimator.getAnimatedValue();
        Rect rect = this.g;
        rect.left = (int) c835330Wj2.LIZ;
        rect.right = (int) c835330Wj2.LIZIZ;
        invalidate();
    }

    public final void LIZ(int i) {
        boolean z;
        int i2;
        for (int i3 = 0; i3 < this.f; i3++) {
            View childAt = this.c.getChildAt(i3);
            if (i3 == i) {
                z = true;
            } else {
                z = false;
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id.ry7);
            if (z) {
                i2 = this.l;
            } else {
                i2 = this.f7817m;
            }
            textView.setTextColor(i2);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.d != 0 && this.c.getChildCount() > 0) {
                LIZ(this.d);
            }
        }
        super.onRestoreInstanceState(parcelable);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.cus13.NaviTabLayout", "com_bytedance_ies_ui_for_d_view_customView_NaviTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f > 0) {
            if (this.o) {
                this.o = false;
                View childAt = this.c.getChildAt(this.d);
                if (childAt != null) {
                    this.g.left = childAt.getLeft();
                    this.g.right = childAt.getRight();
                }
            }
            this.h.setBounds(this.g.left, 0, (int) (r0.right + this.i), getHeight());
            this.h.draw(canvas);
        }
    }

    public void setCurrentTab(int i) {
        this.e = this.d;
        this.d = i;
        LIZ(i);
        if (this.c.getChildAt(this.d) != null) {
            this.q.LIZ = r2.getLeft();
            this.q.LIZIZ = r2.getRight();
        }
        if (this.c.getChildAt(this.e) != null) {
            this.r.LIZ = r2.getLeft();
            this.r.LIZIZ = r2.getRight();
        }
        C835330Wj2 c835330Wj2 = this.r;
        float f = c835330Wj2.LIZ;
        C835330Wj2 c835330Wj22 = this.q;
        if (f == c835330Wj22.LIZ && c835330Wj2.LIZIZ == c835330Wj22.LIZIZ) {
            invalidate();
            return;
        }
        this.n.setObjectValues(c835330Wj2, c835330Wj22);
        this.n.setDuration(250L);
        this.n.start();
    }

    public void setTabData(List<String> list) {
        int i;
        this.b = list;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
        this.f = this.b.size();
        for (int i2 = 0; i2 < this.f; i2++) {
            View viewInflate = View.inflate(this.a, R.layout.__res_0x7f0d2b70, null);
            viewInflate.setTag(Integer.valueOf(i2));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ry7)).setText(this.b.get(i2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS57S0100000_20(this, 50));
            if (this.j > 0) {
                this.c.addView(viewInflate, i2, new LinearLayout.LayoutParams(this.j, -1));
            } else {
                this.c.addView(viewInflate, i2, new LinearLayout.LayoutParams(-2, -1));
            }
        }
        for (int i3 = 0; i3 < this.f; i3++) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c.getChildAt(i3), R.id.ry7);
            if (i3 == this.d) {
                i = this.l;
            } else {
                i = this.f7817m;
            }
            textView.setTextColor(i);
            textView.setTextSize(0, this.k);
        }
    }

    public NaviTabLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        this.g = new Rect();
        this.h = getResources().getDrawable(R.drawable.__res_0x7f085115);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061611);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061612);
        this.f7817m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061613);
        this.o = true;
        C835330Wj2 c835330Wj2 = new C835330Wj2();
        this.q = c835330Wj2;
        C835330Wj2 c835330Wj22 = new C835330Wj2();
        this.r = c835330Wj22;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        addView(linearLayout);
        this.k = (int) ((context.getResources().getDisplayMetrics().scaledDensity * 15.0f) + 0.5f);
        this.j = (int) ((70.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
        this.i = (int) ((8.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<C835330Wj2>(this) { // from class: X.0Wj1
            @Override // android.animation.TypeEvaluator
            public final C835330Wj2 evaluate(float f, C835330Wj2 c835330Wj23, C835330Wj2 c835330Wj24) {
                C835330Wj2 c835330Wj25 = c835330Wj23;
                C835330Wj2 c835330Wj26 = c835330Wj24;
                float f2 = c835330Wj25.LIZ;
                float f3 = f2 + ((c835330Wj26.LIZ - f2) * f);
                float f4 = c835330Wj25.LIZIZ;
                float f5 = f4 + (f * (c835330Wj26.LIZIZ - f4));
                C835330Wj2 c835330Wj27 = new C835330Wj2();
                c835330Wj27.LIZ = f3;
                c835330Wj27.LIZIZ = f5;
                return c835330Wj27;
            }
        }, c835330Wj22, c835330Wj2);
        this.n = valueAnimatorOfObject;
        valueAnimatorOfObject.addUpdateListener(this);
    }
}
