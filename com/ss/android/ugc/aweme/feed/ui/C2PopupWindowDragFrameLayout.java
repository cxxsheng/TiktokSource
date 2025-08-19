package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2PopupWindowDragFrameLayout extends FrameLayout {
    public Function4<? super Float, ? super Float, ? super Float, ? super Float, Unit> a;
    public Function0<Unit> b;
    public float c;
    public float d;
    public boolean e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;

    @Override // android.view.View
    public final boolean performClick() {
        if (this.h) {
            return false;
        }
        return super.performClick();
    }

    public final void setPerformDownEvent(boolean z) {
        this.i = z;
    }

    public final void setDragListener(Function4<? super Float, ? super Float, ? super Float, ? super Float, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    public final void setDragReleaseListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C2RecommendNewEntryLongPressDragExp.LIZJ()) {
            int actionMasked = event.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        float f = this.c;
                        float f2 = this.d;
                        float rawX = event.getRawX();
                        float rawY = event.getRawY();
                        float f3 = rawX - f;
                        float f4 = rawY - f2;
                        float f5 = rawX - this.f;
                        float f6 = rawY - this.g;
                        Function4<? super Float, ? super Float, ? super Float, ? super Float, Unit> function4 = this.a;
                        if (function4 != null) {
                            function4.invoke(Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), Float.valueOf(f6));
                        }
                        this.c = event.getRawX();
                        this.d = event.getRawY();
                        if (Math.abs(f5) > 20.0f || Math.abs(f6) > 20.0f) {
                            this.h = true;
                        }
                    }
                } else {
                    if (this.h && (function0 = this.b) != null) {
                        function0.invoke();
                    }
                    this.e = false;
                }
            } else {
                this.c = event.getRawX();
                this.d = event.getRawY();
                if (!this.e) {
                    this.f = event.getRawX();
                    this.g = event.getRawY();
                    this.e = true;
                }
                if (this.i) {
                    this.i = false;
                    this.h = true;
                } else {
                    this.h = false;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(event));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.C2PopupWindowDragFrameLayout", "com_ss_android_ugc_aweme_feed_ui_C2PopupWindowDragFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2PopupWindowDragFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1.0f;
        this.d = -1.0f;
        this.f = -1.0f;
        this.g = -1.0f;
    }
}
