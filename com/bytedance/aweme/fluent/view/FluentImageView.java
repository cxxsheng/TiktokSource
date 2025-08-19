package com.bytedance.aweme.fluent.view;

import X.C0XNL;
import X.C20302714Pm;
import X.C20302914Po;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS25S0102000_53;
import kotlin.jvm.internal.ALambdaS3S0104000_53;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.ALambdaS884S0100000_53;

/* loaded from: classes50.dex */
public class FluentImageView extends ImageView implements IFluentView {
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

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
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

    public final void LJ() {
        setMFluentCostComponent(new FluentCostComponent(this));
        this.c = true;
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            mFluentCostComponent.setHasVisibled(this.d);
        }
    }

    @Override // android.view.View
    public void requestLayout() {
        if (!this.c) {
            return;
        }
        C20302714Pm.LJFF(getMFluentCostComponent(), new ALambdaS884S0100000_53(this, 16));
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setMFluentCostComponent(FluentCostComponent fluentCostComponent) {
        this.a = fluentCostComponent;
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setParentName(String str) {
        this.b = str;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        C20302714Pm.LIZIZ(getMFluentCostComponent(), new ALambdaS578S0200000_53(this, canvas, 9));
    }

    @Override // com.bytedance.aweme.fluent.view.IFluentView
    public void setViewName(String str) {
        this.e = str;
        FluentCostComponent mFluentCostComponent = getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            mFluentCostComponent.setViewName$fluentlib_release(getViewName());
        }
    }

    public FluentImageView(Context context) {
        super(context);
        this.b = "";
        this.e = "";
        LJ();
    }

    @Override // android.widget.ImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.aw.flu.v.FluentImageView", "com_bytedance_aweme_fluent_view_FluentImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FluentImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = "";
        this.e = "";
        LJ();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        C20302714Pm.LIZLLL(getMFluentCostComponent(), new ALambdaS25S0102000_53(this, i, i2, 1));
    }

    public FluentImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = "";
        this.e = "";
        LJ();
    }

    @Override // android.view.View
    public final void layout(int i, int i2, int i3, int i4) {
        C20302714Pm.LIZJ(getMFluentCostComponent(), new ALambdaS3S0104000_53(this, i, i2, i3, i4, 1));
    }
}
