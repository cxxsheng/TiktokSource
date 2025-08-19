package com.bytedance.android.shopping.anchorv4.widgets;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4SlideContainer extends UserInteractFrameLayout {
    public AnchorV4VM c;
    public final GestureDetectorCompat d;

    public final AnchorV4VM getAnchorV4VM() {
        return this.c;
    }

    public final void setAnchorV4VM(AnchorV4VM anchorV4VM) {
        this.c = anchorV4VM;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.d.onTouchEvent(ev);
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.AnchorV4SlideContainer", "com_bytedance_android_shopping_anchorv4_widgets_AnchorV4SlideContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4SlideContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, (Object) null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new GestureDetectorCompat(context, new GestureDetector.OnGestureListener() { // from class: X.0Cvv
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Boolean boolValueOf;
                InterfaceC333750Cvy interfaceC333750Cvy;
                InterfaceC333750Cvy interfaceC333750Cvy2;
                View viewLIZIZ;
                InterfaceC328280Cn9 interfaceC328280Cn9;
                View viewLJI;
                Intrinsics.checkNotNullParameter(e2, "e2");
                AnchorV4VM anchorV4VM = this.a.getAnchorV4VM();
                Boolean boolValueOf2 = null;
                if (anchorV4VM != null && (interfaceC328280Cn9 = anchorV4VM.L1) != null && (viewLJI = interfaceC328280Cn9.LJI()) != null) {
                    boolValueOf = Boolean.valueOf(C337470D4s.LIZLLL(viewLJI, motionEvent));
                } else {
                    boolValueOf = null;
                }
                AnchorV4VM anchorV4VM2 = this.a.getAnchorV4VM();
                if (anchorV4VM2 != null && (interfaceC333750Cvy2 = anchorV4VM2.f7054X) != null && (viewLIZIZ = interfaceC333750Cvy2.LIZIZ()) != null) {
                    boolValueOf2 = Boolean.valueOf(C337470D4s.LIZLLL(viewLIZIZ, motionEvent));
                }
                boolean z = false;
                if (motionEvent != null) {
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(boolValueOf, bool) && !Intrinsics.areEqual(boolValueOf2, bool)) {
                        float x = motionEvent.getX() - e2.getX();
                        if (Math.abs(motionEvent.getY() - e2.getY()) < Math.abs(x)) {
                            AnchorV4VM anchorV4VM3 = this.a.getAnchorV4VM();
                            if (anchorV4VM3 != null && (interfaceC333750Cvy = anchorV4VM3.f7054X) != null) {
                                if (x < 0.0f) {
                                    z = true;
                                }
                                interfaceC333750Cvy.LIZ(z);
                            }
                            return true;
                        }
                    }
                }
                return false;
            }
        });
    }
}
