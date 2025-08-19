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
public class MovedFrameLayout extends RoundKornerFrameLayout {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public VelocityTracker g;
    public Function0<Boolean> h;
    public PreviewRelativeState i;
    public boolean j;
    public boolean k;
    public InterfaceC1823720xRv l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7365m;
    public final Lazy n;
    public final Lazy o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MovedFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final PreviewRelativeState getCurrentRelativeState() {
        return this.i;
    }

    public final int getLastTouchX() {
        return this.d;
    }

    public final int getLastTouchY() {
        return this.e;
    }

    public final InterfaceC1823720xRv getOnMoveGestureListener() {
        return this.l;
    }

    public final Function0<Boolean> getOnTouchChecker() {
        return this.h;
    }

    public int getStartTouchSlop() {
        return this.f;
    }

    public final int getTouchX() {
        return this.b;
    }

    public final int getTouchY() {
        return this.c;
    }

    public final VelocityTracker getVelocityTracker() {
        return this.g;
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

    private final float getDensity() {
        return ((Number) this.o.getValue()).floatValue();
    }

    private final float getMaximumFlingVelocity() {
        return ((Number) this.n.getValue()).floatValue();
    }

    private final float getMinimumFlingVelocity() {
        return ((Number) this.f7365m.getValue()).floatValue();
    }

    public final void setFloatWindow(boolean z) {
        this.k = z;
    }

    public final void setLastTouchX(int i) {
        this.d = i;
    }

    public final void setLastTouchY(int i) {
        this.e = i;
    }

    public final void setMoved(boolean z) {
        this.j = z;
    }

    public final void setOnMoveGestureListener(InterfaceC1823720xRv interfaceC1823720xRv) {
        this.l = interfaceC1823720xRv;
    }

    public final void setOnTouchChecker(Function0<Boolean> function0) {
        this.h = function0;
    }

    public final void setOnTouchChecker1(Function0<Boolean> function0) {
        this.h = function0;
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
    }

    public void setStartTouchSlop(int i) {
        this.f = i;
    }

    public final void setTouchX(int i) {
        this.b = i;
    }

    public final void setTouchY(int i) {
        this.c = i;
    }

    public final void setVelocityTracker(VelocityTracker velocityTracker) {
        this.g = velocityTracker;
    }

    public final void setCurrentRelativeState(PreviewRelativeState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.i = state;
    }

    public static void LIZLLL(MovedFrameLayout movedFrameLayout) {
        movedFrameLayout.j = false;
        InterfaceC1823720xRv interfaceC1823720xRv = movedFrameLayout.l;
        if (interfaceC1823720xRv != null) {
            interfaceC1823720xRv.LJ(null);
        }
    }

    @Override // com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = false;
        if (!this.k) {
            if (this.l == null) {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                Function0<Boolean> function0 = this.h;
                if ((function0 == null || function0.invoke().booleanValue()) && motionEvent != null) {
                    if (this.g == null) {
                        this.g = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker = this.g;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action != 2) {
                                if (action == 3) {
                                    LIZLLL(this);
                                }
                            } else {
                                int rawX = (int) motionEvent.getRawX();
                                int rawY = (int) motionEvent.getRawY();
                                if (!this.j) {
                                    int i = rawX - this.b;
                                    int i2 = rawY - this.c;
                                    if (Math.abs(i) >= getStartTouchSlop() || Math.abs(i2) >= getStartTouchSlop()) {
                                        this.j = true;
                                        InterfaceC1823720xRv interfaceC1823720xRv = this.l;
                                        if (interfaceC1823720xRv != null) {
                                            interfaceC1823720xRv.LJI(rawX, rawY);
                                        }
                                    }
                                } else {
                                    InterfaceC1823720xRv interfaceC1823720xRv2 = this.l;
                                    if (interfaceC1823720xRv2 != null) {
                                        interfaceC1823720xRv2.LIZIZ(rawX, rawY);
                                    }
                                }
                            }
                            zOnTouchEvent = super.onTouchEvent(motionEvent);
                        } else {
                            VelocityTracker velocityTracker2 = this.g;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.g = null;
                            }
                            if (this.j) {
                                LIZLLL(this);
                            } else {
                                performClick();
                                zOnTouchEvent = super.onTouchEvent(motionEvent);
                            }
                        }
                    } else if (this.j) {
                        LIZLLL(this);
                    } else {
                        int rawX2 = (int) motionEvent.getRawX();
                        int rawY2 = (int) motionEvent.getRawY();
                        this.b = rawX2;
                        this.c = rawY2;
                    }
                    zOnTouchEvent = true;
                } else {
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                }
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.MovedFrameLayout", "com_bytedance_android_xr_business_floatwindow_MovedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovedFrameLayout(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 10;
        this.i = PreviewRelativeState.FULL_SCREEN;
        this.f7365m = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.MovedFrameLayout$minimumFlingVelocity$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(ViewConfiguration.get(context).getScaledMinimumFlingVelocity());
            }
        });
        this.n = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.MovedFrameLayout$maximumFlingVelocity$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(ViewConfiguration.get(context).getScaledMaximumFlingVelocity());
            }
        });
        this.o = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.MovedFrameLayout$density$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(context.getResources().getDisplayMetrics().density);
            }
        });
        setStartTouchSlop((int) (10 * getDensity()));
    }

    public /* synthetic */ MovedFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
