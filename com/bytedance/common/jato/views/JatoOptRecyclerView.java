package com.bytedance.common.jato.views;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.jato.views.LayoutHookHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class JatoOptRecyclerView extends RecyclerView implements LayoutHookHelper.ViewInterface {
    public LayoutHookHelper mViewOptHelper;

    public boolean com_bytedance_common_jato_views_JatoOptRecyclerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_common_jato_views_JatoOptRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.common.jato.views.LayoutHookHelper.ViewInterface
    public void requestLayoutDelegate() {
        super.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        LayoutHookHelper layoutHookHelper = this.mViewOptHelper;
        if (layoutHookHelper != null) {
            layoutHookHelper.proxyRequestLayout(false);
        } else {
            super.requestLayout();
        }
    }

    public JatoOptRecyclerView(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setHasFixedSize(boolean z) {
        super.setHasFixedSize(z);
        if (this.mViewOptHelper == null) {
            this.mViewOptHelper = new LayoutHookHelper("JatoOptRecyclerView", this);
        }
        this.mViewOptHelper.setSkipMeasure(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        LayoutHookHelper layoutHookHelper;
        super.onDraw(canvas);
        if (ViewOpt.isIsStrictMode() && (layoutHookHelper = this.mViewOptHelper) != null && !layoutHookHelper.checkViewPropAvailable(getMeasuredWidth(), getMeasuredHeight(), getLeft(), getTop(), getRight(), getBottom())) {
            throw new RuntimeException();
        }
    }

    public JatoOptRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_common_jato_views_JatoOptRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(JatoOptRecyclerView jatoOptRecyclerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(jatoOptRecyclerView.com_bytedance_common_jato_views_JatoOptRecyclerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, jatoOptRecyclerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.JatoOptRecyclerView", "com_bytedance_common_jato_views_JatoOptRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public JatoOptRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
