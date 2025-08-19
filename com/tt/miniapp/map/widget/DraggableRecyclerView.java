package com.tt.miniapp.map.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DraggableRecyclerView extends RecyclerView {
    public int draggableVerticalDistance;
    public final GestureDetector gestureDetector;
    public boolean handledByGestureDetector;
    public float lastRawY;
    public OffsetTopAndBottomListener offsetTopAndBottomListener;

    public interface OffsetTopAndBottomListener {
        void onChange();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_map_widget_DraggableRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final int getDraggableVerticalDistance() {
        return this.draggableVerticalDistance;
    }

    public final OffsetTopAndBottomListener getOffsetTopAndBottomListener() {
        return this.offsetTopAndBottomListener;
    }

    public final boolean canScrollUp() {
        return canScrollVertically(-1);
    }

    public final void setOffsetTopAndBottomListener(OffsetTopAndBottomListener offsetTopAndBottomListener) {
        this.offsetTopAndBottomListener = offsetTopAndBottomListener;
    }

    public boolean com_tt_miniapp_map_widget_DraggableRecyclerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (!this.handledByGestureDetector) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final void setDraggableVerticalDistance(int i) {
        this.draggableVerticalDistance = i;
        requestLayout();
        updateTranslationY(i);
    }

    public final void updateTranslationY(float f) {
        setTranslationY(f);
        OffsetTopAndBottomListener offsetTopAndBottomListener = this.offsetTopAndBottomListener;
        if (offsetTopAndBottomListener != null) {
            offsetTopAndBottomListener.onChange();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.handledByGestureDetector = false;
        if (this.gestureDetector.onTouchEvent(ev)) {
            this.handledByGestureDetector = true;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableRecyclerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.tt.miniapp.map.widget.DraggableRecyclerView$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.this$0.lastRawY = e.getRawY();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                float rawY = e2.getRawY();
                DraggableRecyclerView draggableRecyclerView = this.this$0;
                float f3 = rawY - draggableRecyclerView.lastRawY;
                draggableRecyclerView.lastRawY = e2.getRawY();
                if (((int) f3) < 0) {
                    if (this.this$0.getTranslationY() > 0.0f) {
                        DraggableRecyclerView draggableRecyclerView2 = this.this$0;
                        draggableRecyclerView2.updateTranslationY(draggableRecyclerView2.getTranslationY() - Math.min(Math.abs(f3), this.this$0.getTranslationY()));
                        return true;
                    }
                    return false;
                }
                if (!this.this$0.canScrollUp() && this.this$0.getTranslationY() < this.this$0.getDraggableVerticalDistance()) {
                    DraggableRecyclerView draggableRecyclerView3 = this.this$0;
                    draggableRecyclerView3.updateTranslationY(draggableRecyclerView3.getTranslationY() + Math.min(f3, Math.abs(this.this$0.getDraggableVerticalDistance() - this.this$0.getTranslationY())));
                    return true;
                }
                return false;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.tt.miniapp.map.widget.DraggableRecyclerView$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.this$0.lastRawY = e.getRawY();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                float rawY = e2.getRawY();
                DraggableRecyclerView draggableRecyclerView = this.this$0;
                float f3 = rawY - draggableRecyclerView.lastRawY;
                draggableRecyclerView.lastRawY = e2.getRawY();
                if (((int) f3) < 0) {
                    if (this.this$0.getTranslationY() > 0.0f) {
                        DraggableRecyclerView draggableRecyclerView2 = this.this$0;
                        draggableRecyclerView2.updateTranslationY(draggableRecyclerView2.getTranslationY() - Math.min(Math.abs(f3), this.this$0.getTranslationY()));
                        return true;
                    }
                    return false;
                }
                if (!this.this$0.canScrollUp() && this.this$0.getTranslationY() < this.this$0.getDraggableVerticalDistance()) {
                    DraggableRecyclerView draggableRecyclerView3 = this.this$0;
                    draggableRecyclerView3.updateTranslationY(draggableRecyclerView3.getTranslationY() + Math.min(f3, Math.abs(this.this$0.getDraggableVerticalDistance() - this.this$0.getTranslationY())));
                    return true;
                }
                return false;
            }
        });
    }

    public static boolean com_tt_miniapp_map_widget_DraggableRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DraggableRecyclerView draggableRecyclerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(draggableRecyclerView.com_tt_miniapp_map_widget_DraggableRecyclerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, draggableRecyclerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.map.w.DraggableRecyclerView", "com_tt_miniapp_map_widget_DraggableRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.tt.miniapp.map.widget.DraggableRecyclerView$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.this$0.lastRawY = e.getRawY();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                float rawY = e2.getRawY();
                DraggableRecyclerView draggableRecyclerView = this.this$0;
                float f3 = rawY - draggableRecyclerView.lastRawY;
                draggableRecyclerView.lastRawY = e2.getRawY();
                if (((int) f3) < 0) {
                    if (this.this$0.getTranslationY() > 0.0f) {
                        DraggableRecyclerView draggableRecyclerView2 = this.this$0;
                        draggableRecyclerView2.updateTranslationY(draggableRecyclerView2.getTranslationY() - Math.min(Math.abs(f3), this.this$0.getTranslationY()));
                        return true;
                    }
                    return false;
                }
                if (!this.this$0.canScrollUp() && this.this$0.getTranslationY() < this.this$0.getDraggableVerticalDistance()) {
                    DraggableRecyclerView draggableRecyclerView3 = this.this$0;
                    draggableRecyclerView3.updateTranslationY(draggableRecyclerView3.getTranslationY() + Math.min(f3, Math.abs(this.this$0.getDraggableVerticalDistance() - this.this$0.getTranslationY())));
                    return true;
                }
                return false;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        OffsetTopAndBottomListener offsetTopAndBottomListener = this.offsetTopAndBottomListener;
        if (offsetTopAndBottomListener != null) {
            offsetTopAndBottomListener.onChange();
        }
    }
}
