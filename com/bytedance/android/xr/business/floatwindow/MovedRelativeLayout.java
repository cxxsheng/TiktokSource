package com.bytedance.android.xr.business.floatwindow;

import X.C0XNL;
import X.InterfaceC1823720xRv;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MovedRelativeLayout extends RoundKornerRelativeLayout {
    public int b;
    public int c;
    public final int d;
    public VelocityTracker e;
    public Function0<Boolean> f;
    public PreviewRelativeState g;
    public boolean h;
    public InterfaceC1823720xRv i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    public final PreviewRelativeState getCurrentRelativeState() {
        return this.g;
    }

    public final InterfaceC1823720xRv getOnMoveGestureListener() {
        return this.i;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class PreviewRelativeState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PreviewRelativeState[] $VALUES;
        public static final PreviewRelativeState FULL_SCREEN;
        public static final PreviewRelativeState HALF_BOTTOM;
        public static final PreviewRelativeState HALF_UP;
        public static final PreviewRelativeState SMALL_WINDOW;

        public static EnumEntries<PreviewRelativeState> getEntries() {
            return $ENTRIES;
        }

        public static PreviewRelativeState[] values() {
            return (PreviewRelativeState[]) $VALUES.clone();
        }

        static {
            PreviewRelativeState previewRelativeState = new PreviewRelativeState("HALF_UP", 0);
            HALF_UP = previewRelativeState;
            PreviewRelativeState previewRelativeState2 = new PreviewRelativeState("HALF_BOTTOM", 1);
            HALF_BOTTOM = previewRelativeState2;
            PreviewRelativeState previewRelativeState3 = new PreviewRelativeState("FULL_SCREEN", 2);
            FULL_SCREEN = previewRelativeState3;
            PreviewRelativeState previewRelativeState4 = new PreviewRelativeState("SMALL_WINDOW", 3);
            SMALL_WINDOW = previewRelativeState4;
            PreviewRelativeState[] previewRelativeStateArr = {previewRelativeState, previewRelativeState2, previewRelativeState3, previewRelativeState4};
            $VALUES = previewRelativeStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(previewRelativeStateArr);
        }

        public static PreviewRelativeState valueOf(String str) {
            return (PreviewRelativeState) Enum.valueOf(PreviewRelativeState.class, str);
        }

        public PreviewRelativeState(String str, int i) {
        }
    }

    private final float getMaximumFlingVelocity() {
        return ((Number) this.k.getValue()).floatValue();
    }

    private final float getMinimumFlingVelocity() {
        return ((Number) this.j.getValue()).floatValue();
    }

    public final void LIZJ() {
        this.h = false;
        InterfaceC1823720xRv interfaceC1823720xRv = this.i;
        if (interfaceC1823720xRv != null) {
            interfaceC1823720xRv.LJ(null);
        }
    }

    public final float getDensity() {
        return ((Number) this.l.getValue()).floatValue();
    }

    public final void setOnMoveGestureListener(InterfaceC1823720xRv interfaceC1823720xRv) {
        this.i = interfaceC1823720xRv;
    }

    public final void setOnTouchChecker(Function0<Boolean> function0) {
        this.f = function0;
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
    }

    public final void setCurrentRelativeState(PreviewRelativeState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.g = state;
    }

    @Override // com.bytedance.android.xr.business.floatwindow.RoundKornerRelativeLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.i == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            Function0<Boolean> function0 = this.f;
            if ((function0 == null || function0.invoke().booleanValue()) && motionEvent != null) {
                if (this.e == null) {
                    this.e = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.e;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3) {
                                LIZJ();
                            }
                        } else {
                            if (!this.h) {
                                int i = rawX - this.b;
                                int i2 = rawY - this.c;
                                if (Math.abs(i) >= this.d || Math.abs(i2) >= this.d) {
                                    this.h = true;
                                    InterfaceC1823720xRv interfaceC1823720xRv = this.i;
                                    if (interfaceC1823720xRv != null) {
                                        interfaceC1823720xRv.LJI(rawX, rawY);
                                    }
                                }
                            }
                            if (this.h) {
                                InterfaceC1823720xRv interfaceC1823720xRv2 = this.i;
                                if (interfaceC1823720xRv2 != null) {
                                    interfaceC1823720xRv2.LIZIZ(rawX, rawY);
                                }
                                zOnTouchEvent = true;
                            }
                        }
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    } else {
                        VelocityTracker velocityTracker2 = this.e;
                        if (velocityTracker2 != null) {
                            velocityTracker2.computeCurrentVelocity(1000, getMaximumFlingVelocity());
                            velocityTracker2.getXVelocity();
                            velocityTracker2.getYVelocity();
                            velocityTracker2.recycle();
                            this.e = null;
                        }
                        if (this.h) {
                            LIZJ();
                            zOnTouchEvent = true;
                        }
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    }
                } else if (this.h) {
                    LIZJ();
                    zOnTouchEvent = false;
                } else {
                    this.h = false;
                    this.b = rawX;
                    this.c = rawY;
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                }
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.MovedRelativeLayout", "com_bytedance_android_xr_business_floatwindow_MovedRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovedRelativeLayout(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 10;
        this.g = PreviewRelativeState.FULL_SCREEN;
        this.j = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.MovedRelativeLayout$minimumFlingVelocity$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(ViewConfiguration.get(context).getScaledMinimumFlingVelocity());
            }
        });
        this.k = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.MovedRelativeLayout$maximumFlingVelocity$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(ViewConfiguration.get(context).getScaledMaximumFlingVelocity());
            }
        });
        this.l = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.MovedRelativeLayout$density$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(context.getResources().getDisplayMetrics().density);
            }
        });
        this.d = (int) (10 * getDensity());
    }
}
