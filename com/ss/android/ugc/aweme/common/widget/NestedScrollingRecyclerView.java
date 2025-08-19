package com.ss.android.ugc.aweme.common.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.widget.BaseRecyclerView;
import defpackage.v2;

/* loaded from: classes53.dex */
public class NestedScrollingRecyclerView extends BaseRecyclerView {
    public int a;
    public int b;
    public int c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int i) {
        super.setScrollingTouchSlop(i);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.d = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            return;
        }
        this.d = viewConfiguration.getScaledTouchSlop();
    }

    @Override // com.ss.android.ugc.aweme.base.widget.BaseRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.NestedScrollingRecyclerView", "com_ss_android_ugc_aweme_common_widget_NestedScrollingRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        boolean zOnInterceptTouchEvent = false;
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked != 5) {
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                } else {
                    this.a = motionEvent.getPointerId(actionIndex);
                    this.b = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.c = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                }
            } else {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.a);
                if (iFindPointerIndex >= 0) {
                    int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (getScrollState() != 1) {
                        int i = x - this.b;
                        int i2 = y - this.c;
                        boolean zCanScrollHorizontally = getLayoutManager().canScrollHorizontally();
                        boolean zCanScrollVertically = getLayoutManager().canScrollVertically();
                        if (zCanScrollHorizontally && Math.abs(i) > this.d) {
                            if (Math.abs(i) >= Math.abs(i2) || zCanScrollVertically) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                        if (((zCanScrollVertically && Math.abs(i2) > this.d && (Math.abs(i2) >= Math.abs(i) || zCanScrollHorizontally)) || z) && super.onInterceptTouchEvent(motionEvent)) {
                            zOnInterceptTouchEvent = true;
                        }
                    } else {
                        zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                    }
                }
            }
        } else {
            this.a = motionEvent.getPointerId(0);
            this.b = (int) (motionEvent.getX() + 0.5f);
            this.c = (int) (motionEvent.getY() + 0.5f);
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.NestedScrollingRecyclerView", "com_ss_android_ugc_aweme_common_widget_NestedScrollingRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NestedScrollingRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NestedScrollingRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.a = -1;
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
