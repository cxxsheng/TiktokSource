package com.ss.android.ugc.aweme.sticker.story.gesture;

import X.AbstractC707590RiU;
import X.C0SEV;
import X.C0XNL;
import X.C727180SXp;
import X.C728500Sb7;
import X.C728830Sbe;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class StoryStickerGestureLayout extends FrameLayout {
    public final List<AbstractC707590RiU> a;
    public final List<AbstractC707590RiU> b;
    public final List<AbstractC707590RiU> c;
    public final List<AbstractC707590RiU> d;
    public final C728830Sbe e;

    public C0SEV getDeleteView() {
        return this.e;
    }

    public List<AbstractC707590RiU> getHightLayerListenerList() {
        return this.b;
    }

    public void setHightLayerListenerToFirst(AbstractC707590RiU abstractC707590RiU) {
        ((ArrayList) this.b).remove(abstractC707590RiU);
        ((ArrayList) this.b).add(0, abstractC707590RiU);
    }

    public void setGestureModule(C727180SXp c727180SXp) {
        if (c727180SXp == null) {
            return;
        }
        ((ArrayList) c727180SXp.LIZJ.a).add(0, new AbstractC707590RiU() { // from class: X.0Shi
            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onDown(MotionEvent motionEvent) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onDown(motionEvent)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onDown(motionEvent)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onDown(motionEvent)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onDown(motionEvent)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onMove(C1FYK c1fyk) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onMove(c1fyk)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onMove(c1fyk)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onMove(c1fyk)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onMove(c1fyk)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final void onMoveEnd(C1FYK c1fyk) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null) {
                        abstractC732600Shj.onMoveEnd(c1fyk);
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null) {
                        abstractC732600Shj2.onMoveEnd(c1fyk);
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null) {
                        abstractC732600Shj3.onMoveEnd(c1fyk);
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null) {
                        abstractC732600Shj4.onMoveEnd(c1fyk);
                    }
                }
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onRotation(float f) {
                AbstractC732600Shj abstractC732600Shj;
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onRotation(f)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onRotation(f)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onRotation(f)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext() && ((abstractC732600Shj = (AbstractC732600Shj) it4.next()) == null || !abstractC732600Shj.onRotation(f))) {
                }
                return true;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onRotationBegin(C1FYP c1fyp) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onRotationBegin(c1fyp)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onRotationBegin(c1fyp)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onRotationBegin(c1fyp)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onRotationBegin(c1fyp)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onRotationEnd(float f) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onRotationEnd(f)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onRotationEnd(f)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onRotationEnd(f)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onRotationEnd(f)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onScale(scaleGestureDetector)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onScale(scaleGestureDetector)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onScale(scaleGestureDetector)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onScale(scaleGestureDetector)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onScaleBegin(scaleGestureDetector)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onScaleBegin(scaleGestureDetector)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onScaleBegin(scaleGestureDetector)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onScaleBegin(scaleGestureDetector)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScaleEnd(float f) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onScaleEnd(f)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onScaleEnd(f)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onScaleEnd(f)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onScaleEnd(f)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onSingleTapConfirmed(motionEvent)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onSingleTapConfirmed(motionEvent)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onSingleTapConfirmed(motionEvent)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onSingleTapConfirmed(motionEvent)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onUp(MotionEvent motionEvent) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onUp(motionEvent)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onUp(motionEvent)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onUp(motionEvent)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onUp(motionEvent)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onMoveBegin(c1fyk, f, f2)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onMoveBegin(c1fyk, f, f2)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onMoveBegin(c1fyk, f, f2)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onMoveBegin(c1fyk, f, f2)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onFling(motionEvent, motionEvent2, f, f2)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onFling(motionEvent, motionEvent2, f, f2)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onFling(motionEvent, motionEvent2, f, f2)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onFling(motionEvent, motionEvent2, f, f2)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Iterator it = ((ArrayList) this.a.a).iterator();
                while (it.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
                    if (abstractC732600Shj != null && abstractC732600Shj.onScroll(motionEvent, motionEvent2, f, f2)) {
                        return true;
                    }
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj2 = (AbstractC732600Shj) it2.next();
                    if (abstractC732600Shj2 != null && abstractC732600Shj2.onScroll(motionEvent, motionEvent2, f, f2)) {
                        return true;
                    }
                }
                Iterator it3 = ((ArrayList) this.a.c).iterator();
                while (it3.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj3 = (AbstractC732600Shj) it3.next();
                    if (abstractC732600Shj3 != null && abstractC732600Shj3.onScroll(motionEvent, motionEvent2, f, f2)) {
                        return true;
                    }
                }
                Iterator it4 = ((ArrayList) this.a.d).iterator();
                while (it4.hasNext()) {
                    AbstractC732600Shj abstractC732600Shj4 = (AbstractC732600Shj) it4.next();
                    if (abstractC732600Shj4 != null && abstractC732600Shj4.onScroll(motionEvent, motionEvent2, f, f2)) {
                        return true;
                    }
                }
                return false;
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sto2.ges.StoryStickerGestureLayout", "com_ss_android_ugc_aweme_sticker_story_gesture_StoryStickerGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public StoryStickerGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        C0SEV c0sevLIZ = C728500Sb7.LIZ.LIZ(context);
        this.e = (C728830Sbe) c0sevLIZ;
        addView(c0sevLIZ.getContentView());
    }
}
