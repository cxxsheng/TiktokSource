package com.bytedance.locallife.aweme.groupon.bizmodule.diamond;

import X.C04EM;
import X.C0XNL;
import X.C996460bvd;
import X.C996730bw4;
import X.InterfaceC996750bw6;
import X.RunnableC996450bvc;
import X.RunnableC996780bw9;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondContainerLayout extends FrameLayout implements InterfaceC996750bw6 {
    public final C996460bvd a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NearbyC2DiamondContainerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // X.InterfaceC996750bw6
    public final void LIZJ() {
        C996730bw4.LIZLLL(this);
    }

    @Override // X.InterfaceC996750bw6
    public final boolean LJI() {
        return C996730bw4.LIZIZ(this).LJI;
    }

    @Override // X.InterfaceC996750bw6
    public final void LJII() {
        this.a.LIZ = null;
    }

    @Override // X.InterfaceC996750bw6
    public C04EM getCacheMockImageView() {
        return C996730bw4.LIZ(this);
    }

    @Override // X.InterfaceC996750bw6
    public boolean getHasGesture() {
        return C996730bw4.LIZIZ(this).LIZJ;
    }

    @Override // X.InterfaceC996750bw6
    public Function0<Unit> getHideAction() {
        return C996730bw4.LIZIZ(this).LJFF;
    }

    @Override // X.InterfaceC996750bw6
    public void setHideAction(Function0<Unit> function0) {
        C996730bw4.LIZIZ(this).LJFF = function0;
    }

    @Override // X.InterfaceC996750bw6
    public void setIsOverlayMockImage(boolean z) {
        C996730bw4.LIZIZ(this).LJI = z;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.NearbyC2DiamondContainerLayout", "com_bytedance_locallife_aweme_groupon_bizmodule_diamond_NearbyC2DiamondContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (C996730bw4.LJ(this, motionEvent)) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.NearbyC2DiamondContainerLayout", "com_bytedance_locallife_aweme_groupon_bizmodule_diamond_NearbyC2DiamondContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC996750bw6
    public final void LJIIIIZZ(int i, RunnableC996780bw9 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C996460bvd c996460bvd = this.a;
        c996460bvd.getClass();
        c996460bvd.LIZ = task;
        if (i <= 0) {
            task.run();
        } else {
            MainThreadPostUtils.LIZIZ(new RunnableC996450bvc(i, c996460bvd, task));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NearbyC2DiamondContainerLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new C996460bvd();
        C996730bw4.LIZJ(this, context, this);
    }
}
