package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.ui;

import X.C0WX7;
import X.C0XNL;
import X.C972830bJW;
import X.RunnableC548601yD;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfErrorExp;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CustomCoordinatorLayout extends CoordinatorLayout {
    public GestureDetector.SimpleOnGestureListener a;
    public C0WX7 b;
    public int c;
    public boolean d;
    public float e;
    public float f;
    public final int g;
    public ViewGroup h;
    public final GestureDetector i;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ehu);
    }

    public final void setGestureListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.a = simpleOnGestureListener;
    }

    public final void setScrollerController(C0WX7 scrollController) {
        Intrinsics.checkNotNullParameter(scrollController, "scrollController");
        this.b = scrollController;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.ui.cus36", "com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_ui_CustomCoordinatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean z;
        Map<String, String> mapExtraParam;
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.i.onTouchEvent(ev);
        int action = ev.getAction();
        if (action == 0) {
            this.d = false;
            int pointerId = ev.getPointerId(0);
            this.c = pointerId;
            int iFindPointerIndex = ev.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.e = ev.getX(iFindPointerIndex);
            this.f = ev.getY(iFindPointerIndex);
        } else if (action == 2) {
            int iFindPointerIndex2 = ev.findPointerIndex(this.c);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            float x = ev.getX(iFindPointerIndex2);
            float y = ev.getY(iFindPointerIndex2);
            float f = x - this.e;
            float f2 = y - this.f;
            if (!((Boolean) NearbyHalfErrorExp.LIZ.getValue()).booleanValue() || (Math.abs(f) < Math.abs(f2) && (-f2) > this.g / 2.0f)) {
                z = true;
            } else {
                z = false;
            }
            C0WX7 c0wx7 = this.b;
            if (c0wx7 != null && !c0wx7.isNestedScrollEnabled() && z) {
                this.d = true;
                return true;
            }
            this.e = x;
            this.f = y;
        } else if (action == 1 || action == 3) {
            if (this.d) {
                MotionEvent motionEventObtain = MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 3, 0.0f, 0.0f, 0);
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != null) {
                        childAt.dispatchTouchEvent(motionEventObtain);
                    }
                }
                return true;
            }
            this.d = false;
        }
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.ui.cus36", "dis2toe", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                String message = thM1869exceptionOrNullimpl.getMessage();
                C0WX7 c0wx72 = this.b;
                if (c0wx72 != null) {
                    mapExtraParam = c0wx72.extraParam();
                } else {
                    mapExtraParam = null;
                }
                Schedulers.io().scheduleDirect(new RunnableC548601yD(message, mapExtraParam));
            }
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.i = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0Wkx
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a.a;
                if (simpleOnGestureListener != null) {
                    simpleOnGestureListener.onFling(motionEvent, e2, f, f2);
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
    }
}
