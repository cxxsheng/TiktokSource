package com.ss.android.ugc.aweme.homepage.ui.titlebar;

import X.C0XNL;
import X.InterfaceC2209571BTc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.jato.views.LayoutHookHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.FixSizeMeasureOpt;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MainTitleBarContainer extends VisibilityControlledFrameLayout implements LayoutHookHelper.ViewInterface, InterfaceC2209571BTc {
    public LayoutHookHelper g;

    @Override // com.bytedance.common.jato.views.LayoutHookHelper.ViewInterface
    public final void requestLayoutDelegate() {
        super.requestLayout();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (FixSizeMeasureOpt.LIZ() && isAttachedToWindow()) {
            LayoutHookHelper layoutHookHelper = this.g;
            if (layoutHookHelper != null) {
                layoutHookHelper.proxyRequestLayout(true);
                return;
            } else {
                super.requestLayout();
                return;
            }
        }
        super.requestLayout();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout, android.view.View
    public void setVisibility(int i) {
        setHasFixSize(false);
        super.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTitleBarContainer(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout, android.view.View
    public void setAlpha(float f) {
        if (Math.abs(getAlpha() - f) > 0.001d) {
            setHasFixSize(false);
            super.setAlpha(f);
        }
    }

    @Override // X.InterfaceC2209571BTc
    public void setHasFixSize(boolean z) {
        if (FixSizeMeasureOpt.LIZ() && FixSizeMeasureOpt.LIZIZ) {
            if (this.g == null) {
                this.g = new LayoutHookHelper("MainTitleBarContainer", this);
            }
            LayoutHookHelper layoutHookHelper = this.g;
            if (layoutHookHelper != null) {
                layoutHookHelper.setSkipMeasure(z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.tit.MainTitleBarContainer", "com_ss_android_ugc_aweme_homepage_ui_titlebar_MainTitleBarContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setHasFixSize(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTitleBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
