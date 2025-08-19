package com.bytedance.common.jato.views;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.jato.views.LayoutHookHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class JatoOptFrameLayout extends FrameLayout implements LayoutHookHelper.ViewInterface {
    public LayoutHookHelper mViewOptHelper;

    public boolean com_bytedance_common_jato_views_JatoOptFrameLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_common_jato_views_JatoOptFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.common.jato.views.LayoutHookHelper.ViewInterface
    public void requestLayoutDelegate() {
        super.requestLayout();
    }

    public void requestLayoutMarginChanged() {
        super.requestLayout();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        LayoutHookHelper layoutHookHelper = this.mViewOptHelper;
        if (layoutHookHelper != null) {
            layoutHookHelper.proxyRequestLayout(true);
        } else {
            super.requestLayout();
        }
    }

    public JatoOptFrameLayout(Context context) {
        super(context);
    }

    public void setHasFixSize(boolean z) {
        if (this.mViewOptHelper == null) {
            this.mViewOptHelper = new LayoutHookHelper("JatoOptFrameLayout", this);
        }
        this.mViewOptHelper.setSkipMeasure(z);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        LayoutHookHelper layoutHookHelper;
        super.onDraw(canvas);
        if (ViewOpt.isIsStrictMode() && (layoutHookHelper = this.mViewOptHelper) != null && !layoutHookHelper.checkViewPropAvailable(getMeasuredWidth(), getMeasuredHeight(), getLeft(), getTop(), getRight(), getBottom())) {
            throw new RuntimeException();
        }
    }

    public JatoOptFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_common_jato_views_JatoOptFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(JatoOptFrameLayout jatoOptFrameLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(jatoOptFrameLayout.com_bytedance_common_jato_views_JatoOptFrameLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, jatoOptFrameLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.JatoOptFrameLayout", "com_bytedance_common_jato_views_JatoOptFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public JatoOptFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
