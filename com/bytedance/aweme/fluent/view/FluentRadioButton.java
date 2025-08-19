package com.bytedance.aweme.fluent.view;

import X.C0XNL;
import X.C20302714Pm;
import X.C20302914Po;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RadioButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS21S0102000_41;
import kotlin.jvm.internal.ALambdaS2S0104000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;

/* loaded from: classes37.dex */
public final class FluentRadioButton extends RadioButton implements IFluentView {
    public FluentCostComponent a;
    public String b;
    public boolean c;
    public boolean d;
    public String e;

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

    @Override // android.view.View
    public final void requestLayout() {
        if (!this.c) {
            return;
        }
        C20302714Pm.LJFF(getMFluentCostComponent(), new ALambdaS872S0100000_41(this, 22));
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setMFluentCostComponent(FluentCostComponent fluentCostComponent) {
        this.a = fluentCostComponent;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setParentName(String str) {
        this.b = str;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setViewName(String str) {
        this.e = str;
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            mFluentCostComponent.setViewName$fluentlib_release(getViewName());
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (getBackground() != null) {
            return;
        }
        C20302714Pm.LIZIZ(getMFluentCostComponent(), new ALambdaS566S0200000_41(this, canvas, 17));
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (getBackground() == null) {
            return;
        }
        C20302714Pm.LIZIZ(getMFluentCostComponent(), new ALambdaS566S0200000_41(this, canvas, 18));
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

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.aw.flu.v.FluentRadioButton", "com_bytedance_aweme_fluent_view_FluentRadioButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        C20302714Pm.LIZLLL(getMFluentCostComponent(), new ALambdaS21S0102000_41(this, i, i2, 4));
    }

    public FluentRadioButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = "";
        this.e = "";
        setMFluentCostComponent(new FluentCostComponent(this));
        this.c = true;
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            mFluentCostComponent.setHasVisibled(this.d);
        }
    }

    @Override // android.view.View
    public final void layout(int i, int i2, int i3, int i4) {
        C20302714Pm.LIZJ(getMFluentCostComponent(), new ALambdaS2S0104000_41(this, i, i2, i3, i4, 4));
    }
}
