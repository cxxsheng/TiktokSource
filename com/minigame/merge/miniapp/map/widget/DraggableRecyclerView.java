package com.minigame.merge.miniapp.map.widget;

import X.C0XNL;
import X.InterfaceC1778430wGs;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.map.widget.DraggableRecyclerView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DraggableRecyclerView extends RecyclerView {
    public final GestureDetector a;
    public float b;
    public int c;
    public boolean d;
    public InterfaceC1778430wGs e;

    public final int getDraggableVerticalDistance() {
        return this.c;
    }

    public final InterfaceC1778430wGs getOffsetTopAndBottomListener() {
        return this.e;
    }

    public final void setOffsetTopAndBottomListener(InterfaceC1778430wGs interfaceC1778430wGs) {
        this.e = interfaceC1778430wGs;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.d = false;
        if (this.a.onTouchEvent(ev)) {
            this.d = true;
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void setDraggableVerticalDistance(int i) {
        this.c = i;
        requestLayout();
        setTranslationY(i);
        InterfaceC1778430wGs interfaceC1778430wGs = this.e;
        if (interfaceC1778430wGs != null) {
            interfaceC1778430wGs.onChange();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (!this.d) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.map.w.DraggableRecyclerView", "com_minigame_merge_miniapp_map_widget_DraggableRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0wGr
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.b = e.getRawY();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                float rawY = e2.getRawY();
                DraggableRecyclerView draggableRecyclerView = this.a;
                float f3 = rawY - draggableRecyclerView.b;
                draggableRecyclerView.b = e2.getRawY();
                if (((int) f3) < 0) {
                    if (this.a.getTranslationY() > 0.0f) {
                        DraggableRecyclerView draggableRecyclerView2 = this.a;
                        draggableRecyclerView2.setTranslationY(draggableRecyclerView2.getTranslationY() - Math.min(Math.abs(f3), this.a.getTranslationY()));
                        InterfaceC1778430wGs interfaceC1778430wGs = draggableRecyclerView2.e;
                        if (interfaceC1778430wGs != null) {
                            interfaceC1778430wGs.onChange();
                        }
                        return true;
                    }
                    return false;
                }
                if (!this.a.canScrollVertically(-1) && this.a.getTranslationY() < this.a.getDraggableVerticalDistance()) {
                    DraggableRecyclerView draggableRecyclerView3 = this.a;
                    draggableRecyclerView3.setTranslationY(draggableRecyclerView3.getTranslationY() + Math.min(f3, Math.abs(this.a.getDraggableVerticalDistance() - this.a.getTranslationY())));
                    InterfaceC1778430wGs interfaceC1778430wGs2 = draggableRecyclerView3.e;
                    if (interfaceC1778430wGs2 != null) {
                        interfaceC1778430wGs2.onChange();
                    }
                    return true;
                }
                return false;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        InterfaceC1778430wGs interfaceC1778430wGs = this.e;
        if (interfaceC1778430wGs != null) {
            interfaceC1778430wGs.onChange();
        }
    }
}
