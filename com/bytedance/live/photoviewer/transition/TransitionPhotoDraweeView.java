package com.bytedance.live.photoviewer.transition;

import X.C0XNL;
import X.C834010Wgu;
import X.C846720X3j;
import X.C846730X3k;
import X.C846740X3l;
import X.InterfaceC832290We8;
import X.InterfaceC832300We9;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.photoviewer.ZoomableControllerImp;
import com.bytedance.live.photoviewer.transition.TransitionPhotoDraweeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TransitionPhotoDraweeView extends C846730X3k implements InterfaceC832300We9 {
    public C834010Wgu h;
    public float i;
    public final LinkedHashSet<InterfaceC832290We8> j;

    public final boolean getTransitionEnabled() {
        return false;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // X.C846730X3k
    public final C846720X3j LJIIL() {
        final C834010Wgu c834010Wgu = this.h;
        if (c834010Wgu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerImp");
        }
        return new C846720X3j(c834010Wgu) { // from class: X.0Wgr
            public final C834010Wgu c;

            {
                super(c834010Wgu);
                this.c = c834010Wgu;
            }

            @Override // X.C846720X3j, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (this.c.D == 3) {
                    return false;
                }
                super.onFling(motionEvent, motionEvent2, f, f2);
                return false;
            }
        };
    }

    @Override // X.C846730X3k
    public final ZoomableControllerImp LJI() {
        C834010Wgu c834010Wgu = new C834010Wgu(new C846740X3l(), getContext());
        this.h = c834010Wgu;
        return c834010Wgu;
    }

    @Override // X.InterfaceC832300We9
    public final void LIZ(InterfaceC832290We8 interfaceC832290We8) {
        this.j.add(interfaceC832290We8);
    }

    @Override // X.InterfaceC832300We9
    public final void LIZJ(InterfaceC832290We8 interfaceC832290We8) {
        this.j.remove(interfaceC832290We8);
    }

    public final void setTransitionEnabled(boolean z) {
        C834010Wgu c834010Wgu = this.h;
        if (c834010Wgu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerImp");
        }
        c834010Wgu.C = z;
    }

    @Override // X.C846730X3k, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.l.photoviewer.tra53.TransitionPhotoDraweeView", "com_bytedance_live_photoviewer_transition_TransitionPhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = new LinkedHashSet<>();
        InterfaceC832290We8 interfaceC832290We8 = new InterfaceC832290We8() { // from class: X.0WeA
            @Override // X.InterfaceC832290We8
            public final void onTransitionEnd(int i2) {
                Iterator<InterfaceC832290We8> it = this.LIZ.j.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(i2);
                }
            }

            @Override // X.InterfaceC832290We8
            public final void onTransitionBegin(int i2) {
                Iterator<InterfaceC832290We8> it = this.LIZ.j.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(i2);
                }
                if (i2 == 2) {
                    TransitionPhotoDraweeView transitionPhotoDraweeView = this.LIZ;
                    if (transitionPhotoDraweeView.i == 0.0f) {
                        transitionPhotoDraweeView.i = 1.0f;
                    }
                }
            }

            @Override // X.InterfaceC832290We8
            public final void onTransitionChanged(int i2, float f) {
                Iterator<InterfaceC832290We8> it = this.LIZ.j.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionChanged(i2, f);
                }
                if (i2 == 3) {
                    this.LIZ.i = f;
                    return;
                }
                if (i2 != 2) {
                    return;
                }
                TransitionPhotoDraweeView transitionPhotoDraweeView = this.LIZ;
                float f2 = transitionPhotoDraweeView.i;
                if (f2 <= 0) {
                    return;
                }
                transitionPhotoDraweeView.setAlpha((1 / f2) * f);
            }
        };
        C834010Wgu c834010Wgu = this.h;
        if (c834010Wgu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerImp");
        }
        c834010Wgu.LIZ(interfaceC832290We8);
    }
}
