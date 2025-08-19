package com.bytedance.android.xr.business.helper.feedsharehelper;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class XrDraggableFrameLayout extends FrameLayout {
    public final int a;
    public final int b;
    public boolean c;
    public float d;
    public float e;
    public float f;
    public float g;

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.feedsharehelper.XrDraggableFrameLayout", "com_bytedance_android_xr_business_helper_feedsharehelper_XrDraggableFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.c = true;
                this.d = motionEvent.getRawX();
                this.e = motionEvent.getRawY();
                this.f = getTranslationX();
                this.g = getTranslationY();
            } else if (numValueOf.intValue() == 2) {
                if (this.c) {
                    setTranslationX((this.f + motionEvent.getRawX()) - this.d);
                    setTranslationY((this.g + motionEvent.getRawY()) - this.e);
                }
            } else if (numValueOf.intValue() == 1) {
                float translationX = getTranslationX();
                float translationY = getTranslationY();
                if (translationX < 0.0f) {
                    translationX = 0.0f;
                }
                float width = getWidth() + translationX;
                int i = this.a;
                if (width > i) {
                    translationX = i - getWidth();
                }
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                float height = getHeight() + translationY;
                int i2 = this.b;
                if (height > i2) {
                    translationY = i2 - getHeight();
                }
                if (translationX != getTranslationX() || translationY != getTranslationY()) {
                    animate().cancel();
                    animate().translationX(translationX).translationY(translationY).setDuration(300L).start();
                }
                this.c = false;
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.feedsharehelper.XrDraggableFrameLayout", "com_bytedance_android_xr_business_helper_feedsharehelper_XrDraggableFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrDraggableFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.getScreenWidth(context);
        this.b = UIUtils.getScreenHeight(context);
    }
}
