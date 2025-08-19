package com.ss.android.ugc.aweme.ml.video.channel.ui.gesture;

import X.C0XNL;
import X.InterfaceC1685250tqa;
import X.InterfaceC1685270tqc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewGroupKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelGestureOpt;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.strategy.PlayableCardDisallowStrategy;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelGestureContainer extends MeasureOnceRelativeLayout2 {
    public float A;
    public float B;
    public long C;
    public MotionEvent D;
    public final Lazy E;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11351t;
    public MLChannelGestureDispatcher u;
    public boolean v;
    public boolean w;
    public InterfaceC1685270tqc x;
    public final Lazy y;
    public final Lazy z;

    private final List<Pair<Float, InterfaceC1685270tqc>> getDisallowStrategyList() {
        return (List) this.f11351t.getValue();
    }

    private final GestureDetector getGestureDetector() {
        return (GestureDetector) this.E.getValue();
    }

    private final int getLongPressTime() {
        return ((Number) this.z.getValue()).intValue();
    }

    private final int getTouchSlop() {
        return ((Number) this.y.getValue()).intValue();
    }

    public final void setDispatcher(MLChannelGestureDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.u = dispatcher;
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ui.ges.MLChannelGestureContainer", "com_ss_android_ugc_aweme_ml_video_channel_ui_gesture_MLChannelGestureContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, X.C2234511CRa, X.C285500B0v, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        float x;
        MLChannelGestureDispatcher mLChannelGestureDispatcher;
        Intrinsics.checkNotNullParameter(event, "event");
        TouchDelegate touchDelegate = getTouchDelegate();
        if ((touchDelegate == null || !touchDelegate.onTouchEvent(event)) && event.getActionMasked() == 1) {
            MotionEvent motionEvent = this.D;
            float y = Float.MIN_VALUE;
            if (motionEvent != null) {
                x = motionEvent.getX() - this.A;
            } else {
                x = Float.MIN_VALUE;
            }
            if (Math.abs(x) <= getTouchSlop()) {
                MotionEvent motionEvent2 = this.D;
                if (motionEvent2 != null) {
                    y = motionEvent2.getY() - this.B;
                }
                if (Math.abs(y) <= getTouchSlop() && System.currentTimeMillis() - this.C < getLongPressTime() && !this.w && (mLChannelGestureDispatcher = this.u) != null) {
                    Iterator it = ((List) mLChannelGestureDispatcher.LIZ.getValue()).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1685250tqa) it.next()).LIZJ();
                    }
                }
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ui.ges.MLChannelGestureContainer", "com_ss_android_ugc_aweme_ml_video_channel_ui_gesture_MLChannelGestureContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!MLChannelGestureOpt.LIZ()) {
            return super.dispatchTouchEvent(ev);
        }
        this.D = MotionEvent.obtain(ev);
        ViewParent parent = getParent();
        InterfaceC1685270tqc interfaceC1685270tqc = null;
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setMotionEventSplittingEnabled(false);
        }
        if (this.v && (ev.getAction() == 1 || ev.getAction() == 3 || ev.getAction() == 4)) {
            this.v = false;
            MLChannelGestureDispatcher mLChannelGestureDispatcher = this.u;
            if (mLChannelGestureDispatcher != null) {
                Iterator it = ((List) mLChannelGestureDispatcher.LIZ.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1685250tqa) it.next()).LIZLLL();
                }
            }
        }
        if (this.w && ev.getActionMasked() == 0) {
            this.w = false;
        }
        if (this.w) {
            for (View view : ViewGroupKt.getChildren(this)) {
                MotionEvent motionEventObtain = MotionEvent.obtain(ev);
                motionEventObtain.setAction(3);
                view.dispatchTouchEvent(motionEventObtain);
            }
        }
        getGestureDetector().onTouchEvent(ev);
        MLChannelGestureDispatcher mLChannelGestureDispatcher2 = this.u;
        if (mLChannelGestureDispatcher2 != null) {
            Iterator it2 = ((List) mLChannelGestureDispatcher2.LIZ.getValue()).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1685250tqa) it2.next()).LIZIZ(ev);
            }
        }
        float y = ev.getY();
        if (ev.getActionMasked() == 0) {
            this.A = ev.getX();
            this.B = ev.getY();
            this.C = System.currentTimeMillis();
            Float fValueOf = Float.valueOf(y);
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue() / getHeight();
                Iterator<T> it3 = getDisallowStrategyList().iterator();
                float f = 0.0f;
                while (true) {
                    if (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        float fFloatValue2 = ((Number) pair.getFirst()).floatValue();
                        if (fFloatValue > f && fFloatValue <= fFloatValue2) {
                            interfaceC1685270tqc = (InterfaceC1685270tqc) pair.getSecond();
                            break;
                        }
                        f = fFloatValue2;
                    } else {
                        interfaceC1685270tqc = new InterfaceC1685270tqc() { // from class: X.0tqb
                            @Override // X.InterfaceC1685270tqc
                            public final boolean LIZ(MotionEvent ev2) {
                                Intrinsics.checkNotNullParameter(ev2, "ev");
                                return false;
                            }
                        };
                        break;
                    }
                }
            }
            this.x = interfaceC1685270tqc;
        }
        if (!this.w) {
            InterfaceC1685270tqc interfaceC1685270tqc2 = this.x;
            if (interfaceC1685270tqc2 != null && interfaceC1685270tqc2.LIZ(ev)) {
                requestDisallowInterceptTouchEvent(true);
            } else {
                requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLChannelGestureContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11351t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(764));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(755));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(562));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(context, this, 63));
    }

    public final void LJIILIIL(float f, PlayableCardDisallowStrategy strategy) {
        Pair<Float, InterfaceC1685270tqc> pair;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (f <= 1.0f) {
            List<Pair<Float, InterfaceC1685270tqc>> disallowStrategyList = getDisallowStrategyList();
            int size = getDisallowStrategyList().size() - 1;
            if (size >= 0 && size < disallowStrategyList.size()) {
                pair = disallowStrategyList.get(size);
            } else {
                pair = null;
            }
            Pair<Float, InterfaceC1685270tqc> pair2 = pair;
            if (pair2 != null) {
                fFloatValue = pair2.getFirst().floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (f > fFloatValue) {
                getDisallowStrategyList().add(new Pair<>(Float.valueOf(f), strategy));
            }
        }
    }
}
