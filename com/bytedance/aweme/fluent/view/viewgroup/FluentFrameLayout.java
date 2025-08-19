package com.bytedance.aweme.fluent.view.viewgroup;

import X.C0XNL;
import X.C20302714Pm;
import X.C20302914Po;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.aweme.fluent.view.FluentCostComponent;
import com.bytedance.aweme.fluent.view.IFluentView;
import com.bytedance.aweme.fluent.view.IFluentViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS0S0114000_53;
import kotlin.jvm.internal.ALambdaS25S0102000_53;
import kotlin.jvm.internal.ALambdaS326S0300000_53;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.ALambdaS76S0301000_53;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public class FluentFrameLayout extends FrameLayout implements IFluentViewGroup {
    public FluentCostComponent a;
    public String b;
    public boolean c;
    public boolean d;
    public String e;
    public HashMap f;

    public View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) this.f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public FluentCostComponent getMFluentCostComponent() {
        return this.a;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public String getParentName() {
        return this.b;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public String getViewName() {
        return this.e;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public final Long createCost() {
        return C20302914Po.LIZ(this);
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public final Integer drawCount() {
        return C20302914Po.LIZIZ(this);
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public final Integer layoutCount() {
        return C20302914Po.LIZJ(this);
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public final Integer measureCount() {
        return C20302914Po.LIZLLL(this);
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentViewGroup
    public final long addCost() {
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            return mFluentCostComponent.getAddViewCost();
        }
        return 0L;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public final long drawCost() {
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            return mFluentCostComponent.getMDrawCost();
        }
        return 0L;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public final boolean hasVisibled() {
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null && mFluentCostComponent.getHasVisibled()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public final long layoutCost() {
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            return mFluentCostComponent.getMLayoutCost();
        }
        return 0L;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public final long measureCost() {
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            return mFluentCostComponent.getMMesureCost();
        }
        return 0L;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        C20302714Pm.LJII(getMFluentCostComponent(), getVisibility());
        super.onFinishInflate();
    }

    public final void LJII() {
        setMFluentCostComponent(new FluentCostComponent(this));
        this.c = true;
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            mFluentCostComponent.setHasVisibled(this.d);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.c) {
            return;
        }
        C20302714Pm.LJFF(getMFluentCostComponent(), new ALambdaS884S0100000_53(this, 19));
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setMFluentCostComponent(FluentCostComponent fluentCostComponent) {
        this.a = fluentCostComponent;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setParentName(String str) {
        this.b = str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C20302714Pm.LIZIZ(getMFluentCostComponent(), new ALambdaS578S0200000_53(this, canvas, 13));
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C20302714Pm.LIZIZ(getMFluentCostComponent(), new ALambdaS578S0200000_53(this, canvas, 14));
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setViewName(String str) {
        this.e = str;
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            mFluentCostComponent.setViewName$fluentlib_release(getViewName());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluentFrameLayout(Context context) {
        super(context);
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.b = "";
        this.e = "";
        LJII();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z;
        if (!this.c) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            this.d = z;
            return;
        }
        C20302714Pm.LJII(getMFluentCostComponent(), i);
        super.setVisibility(i);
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
                CatcherTrace.reportThrowable(e, "c.b.aw.flu.v.viewgroup.FluentFrameLayout", "com_bytedance_aweme_fluent_view_viewgroup_FluentFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        C20302714Pm.LIZLLL(getMFluentCostComponent(), new ALambdaS25S0102000_53(this, i, i2, 4));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) throws Exception {
        if (!this.c) {
            return;
        }
        C20302714Pm.LJ(getMFluentCostComponent(), view, view2, new ALambdaS326S0300000_53(this, view, view2, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.b = "";
        this.e = "";
        LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        C20302714Pm.LIZ(getMFluentCostComponent(), new ALambdaS76S0301000_53(this, view, i, layoutParams, 1));
        if (view instanceof IFluentView) {
            ((IFluentView) view).setParentName(getViewName());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.b = "";
        this.e = "";
        LJII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluentFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.b = "";
        this.e = "";
        LJII();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C20302714Pm.LIZJ(getMFluentCostComponent(), new ALambdaS0S0114000_53(this, z, i, i2, i3, i4, 1));
    }
}
