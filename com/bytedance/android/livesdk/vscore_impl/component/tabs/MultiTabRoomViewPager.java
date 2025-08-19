package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import X.C0XNL;
import X.InterfaceC1682006bX;
import X.InterfaceC1682106bY;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiTabRoomViewPager extends SSViewPager implements InterfaceC1682106bY {
    public final GestureDetector a;
    public Float b;
    public Float c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public MotionEvent i;
    public final Lazy j;
    public GestureDetector.SimpleOnGestureListener k;
    public Function1<? super MotionEvent, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public List<InterfaceC1682006bX> f6926m;

    public final boolean getEnableParentNotInterceptVertical() {
        return this.g;
    }

    public final boolean getEnableScrollHorizontalIntercept() {
        return this.f;
    }

    public final boolean getEnableSwipe() {
        return this.h;
    }

    public final boolean getEnableSwipeRightIntercept() {
        return this.e;
    }

    public final Function1<MotionEvent, Unit> getSwipeRightListener() {
        return this.l;
    }

    public final List<InterfaceC1682006bX> getTabChildren() {
        return this.f6926m;
    }

    public final GestureDetector.SimpleOnGestureListener getTapListener() {
        return this.k;
    }

    private final int getScaledTouchSlop() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final void setEnableSwipe(boolean z) {
        this.h = z;
    }

    public final void setSwipeRightListener(Function1<? super MotionEvent, Unit> function1) {
        this.l = function1;
    }

    public final void setTapListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.k = simpleOnGestureListener;
    }

    public final void setTabChildren(List<InterfaceC1682006bX> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f6926m = list;
    }

    @Override // X.InterfaceC1682106bY
    public final void LIZIZ(InterfaceC1682006bX tabChild) {
        Intrinsics.checkNotNullParameter(tabChild, "tabChild");
        this.f6926m.remove(tabChild);
    }

    @Override // X.InterfaceC1682106bY
    public final void LJI(InterfaceC1682006bX tabChild) {
        Intrinsics.checkNotNullParameter(tabChild, "tabChild");
        if (!this.f6926m.contains(tabChild)) {
            this.f6926m.add(tabChild);
        }
    }

    public final void setEnableParentNotInterceptVertical(boolean z) {
        boolean z2;
        if (z && VSSettingKeys.MATCH_ROOM_PARENT_NOT_INTERCEPT_VERTICAL_EVENT.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.g = z2;
    }

    public final void setEnableScrollHorizontalIntercept(boolean z) {
        boolean z2;
        if (z && VSSettingKeys.MATCH_ROOM_INTERCEPT_CHAT_TAB.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = z2;
    }

    public final void setEnableSwipeRightIntercept(boolean z) {
        boolean z2;
        if (z && VSSettingKeys.MATCH_ROOM_TAB_ENABLE_CLEAR_SCREEN.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e = z2;
    }

    public static MotionEvent LJII(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getMetaState());
        Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(...)");
        return motionEventObtain;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.b = Float.valueOf(ev.getX());
            this.c = Float.valueOf(ev.getY());
            this.i = LJII(ev);
            this.d = false;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (zDispatchTouchEvent && this.g) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (ev.getAction() == 3 || ev.getAction() == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            MotionEvent motionEvent = this.i;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            this.i = null;
        }
        return zDispatchTouchEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    @Override // com.bytedance.android.live.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r1 = r6.h
            r0 = 0
            if (r1 == 0) goto L6c
            boolean r0 = r6.f
            if (r0 == 0) goto L68
            r2 = 1
            if (r7 == 0) goto L68
            int r1 = r7.getAction()
            r0 = 2
            if (r1 != r0) goto L68
            java.lang.Float r0 = r6.b
            if (r0 == 0) goto Lb8
            java.lang.Float r0 = r6.c
            if (r0 == 0) goto Lb8
            float r3 = r7.getX()
            java.lang.Float r0 = r6.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            float r3 = r3 - r0
            float r1 = r7.getY()
            java.lang.Float r0 = r6.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            float r0 = java.lang.Math.abs(r3)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L68
            float r1 = java.lang.Math.abs(r3)
            int r0 = r6.getScaledTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L68
            java.util.List<X.06bX> r0 = r6.f6926m
            java.util.Iterator r1 = r0.iterator()
        L56:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r1.next()
            X.06bX r0 = (X.InterfaceC1682006bX) r0
            boolean r0 = r0.vd()
            if (r0 == 0) goto L56
        L68:
            boolean r0 = super.onInterceptTouchEvent(r7)
        L6c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lec
            boolean r5 = r0.booleanValue()
            goto Lcd
        L77:
            boolean r0 = r6.e
            if (r0 == 0) goto Lb4
            java.lang.Float r0 = r6.b
            if (r0 == 0) goto Lb4
            float r1 = r7.getX()
            java.lang.Float r0 = r6.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb4
            r6.d = r2
            android.view.MotionEvent r0 = r6.i
            if (r0 == 0) goto Lb2
            android.view.MotionEvent r1 = LJII(r0)
            kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r0 = r6.l
            if (r0 == 0) goto La1
            r0.invoke(r1)
        La1:
            r1.recycle()
            android.view.MotionEvent r1 = LJII(r7)
            kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r0 = r6.l
            if (r0 == 0) goto Laf
            r0.invoke(r1)
        Laf:
            r1.recycle()
        Lb2:
            r0 = 1
            goto L6c
        Lb4:
            super.onInterceptTouchEvent(r7)
            goto Lb2
        Lb8:
            float r0 = r7.getX()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r6.b = r0
            float r0 = r7.getY()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r6.c = r0
            goto L68
        Lcd:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ldf
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ldf
            if (r0 == 0) goto Leb
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ldf
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ldf
            if (r0 == 0) goto Leb
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Ldf
            return r5
        Ldf:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.vsc.com3.tab3.MultiTabRoomViewPager"
            java.lang.String r0 = "com_bytedance_android_livesdk_vscore_impl_component_tabs_MultiTabRoomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Leb:
            return r5
        Lec:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabRoomViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.bytedance.android.live.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (!this.h) {
            zOnTouchEvent = false;
        } else if (this.d && this.l != null) {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && (numValueOf.intValue() == 2 || numValueOf.intValue() == 1 || numValueOf.intValue() == 3)) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getMetaState());
                Function1<? super MotionEvent, Unit> function1 = this.l;
                if (function1 != null) {
                    function1.invoke(motionEventObtain);
                }
                motionEventObtain.recycle();
            }
            zOnTouchEvent = true;
        } else {
            if (motionEvent != null) {
                this.a.onTouchEvent(motionEvent);
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.MultiTabRoomViewPager", "com_bytedance_android_livesdk_vscore_impl_component_tabs_MultiTabRoomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MultiTabRoomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.06bW
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                GestureDetector.SimpleOnGestureListener tapListener = this.a.getTapListener();
                if (tapListener != null) {
                    tapListener.onDoubleTap(e);
                }
                return super.onDoubleTap(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                GestureDetector.SimpleOnGestureListener tapListener = this.a.getTapListener();
                if (tapListener != null) {
                    tapListener.onSingleTapUp(e);
                }
                return super.onSingleTapUp(e);
            }
        });
        this.h = true;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 392));
        this.f6926m = new ArrayList();
    }
}
