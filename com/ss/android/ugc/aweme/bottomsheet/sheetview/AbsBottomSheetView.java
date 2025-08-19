package com.ss.android.ugc.aweme.bottomsheet.sheetview;

import X.AbstractC2281471EBq;
import X.C0XNL;
import X.C1567350qmQ;
import X.C1ED0;
import X.C1ED4;
import X.C1EF0;
import X.C1EFU;
import X.C2282291EEu;
import X.InterfaceC1567440qmZ;
import X.InterfaceC2281461EBp;
import X.InterfaceC2282331EEy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bottomsheet.behavior.AdBottomSheetBehavior;
import com.ss.android.ugc.aweme.bottomsheet.container.BottomSheetContainer;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class AbsBottomSheetView extends FrameLayout implements InterfaceC1567440qmZ, ByteXGenericLifecycleObserver {
    public ViewGroup a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public View e;
    public int f;
    public C2282291EEu g;
    public C1ED4 h;
    public List<AbstractC2281471EBq> i;
    public List<InterfaceC2282331EEy> j;
    public C1567350qmQ k;
    public Bundle l;

    /* renamed from: m, reason: collision with root package name */
    public View.OnClickListener f8767m;
    public C1EFU n;
    public boolean o;
    public final C1EF0 p;

    public abstract C1ED0 LIZJ();

    public abstract View LJ(ViewGroup viewGroup);

    public abstract CoordinatorLayout.LayoutParams LJFF();

    public abstract void LJI();

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public final List<InterfaceC2282331EEy> getBehaviorListenerList() {
        return this.j;
    }

    public final Bundle getBundle() {
        return this.l;
    }

    public final View getContentView() {
        return this.e;
    }

    public final int getCurrentState() {
        return this.f;
    }

    public final C1EFU getInflateViewPreloadService() {
        return this.n;
    }

    public final C1ED4 getKeyDownCallback() {
        return this.h;
    }

    public final C1567350qmQ getParams() {
        return this.k;
    }

    @Override // android.view.View
    public final ViewGroup getRootView() {
        return this.a;
    }

    public final List<AbstractC2281471EBq> getStateChangeCallbackList() {
        return this.i;
    }

    public final View.OnClickListener getTouchOutListener() {
        return this.f8767m;
    }

    @Override // X.InterfaceC1567440qmZ
    public ViewGroup getView() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void dismiss() {
        if (getBehavior().isHideable()) {
            setState(5);
        }
    }

    public final C1ED0 getBehavior() {
        return getBottomSheetContainer().getBehavior();
    }

    public final C2282291EEu getBehaviorHelper() {
        C2282291EEu c2282291EEu = this.g;
        if (c2282291EEu != null) {
            return c2282291EEu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("behaviorHelper");
        return null;
    }

    public final BottomSheetContainer getBottomSheetContainer() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BottomSheetContainer) value;
    }

    public final View getBottomSheetMask() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View getBottomSheetTouchOutside() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJIIIZ();
        LJI();
    }

    public void LJIIIZ() {
        LJIIJ();
        if (this.k.LIZ.LIZIZ) {
            getBottomSheetMask().setVisibility(0);
        }
    }

    public final void LJIIJ() {
        BottomSheetContainer bottomSheetContainer = getBottomSheetContainer();
        ViewGroup.LayoutParams layoutParams = bottomSheetContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.k.LIZ.LIZLLL;
        bottomSheetContainer.requestLayout();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        Iterator<T> it = this.j.iterator();
        while (it.hasNext()) {
            ((InterfaceC2282331EEy) it.next()).LIZ(3);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Iterator<T> it = this.j.iterator();
        while (it.hasNext()) {
            ((InterfaceC2282331EEy) it.next()).LIZ(2);
        }
    }

    public void LJII() {
        setOnKeyListener(new View.OnKeyListener() { // from class: X.1EF1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    C1ED4 keyDownCallback = this.a.getKeyDownCallback();
                    if (keyDownCallback != null) {
                        keyDownCallback.onBackPressed();
                        return true;
                    }
                    if (this.a.getParams().LIZJ.LIZ) {
                        this.a.dismiss();
                        return true;
                    }
                }
                return false;
            }
        });
        getBehavior().LIZ(this.p);
        getBehavior().LJ(new InterfaceC2281461EBp() { // from class: X.1EF2
            @Override // X.InterfaceC2281461EBp
            public final void LIZ(float f, View bottomSheet) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (Float.isNaN(f)) {
                    this.LIZ.getBottomSheetMask().setAlpha(1.0f);
                } else {
                    if (f <= 0.0f) {
                        return;
                    }
                    this.LIZ.getBottomSheetMask().setAlpha(1.0f - f);
                }
            }
        });
        if (this.k.LIZJ.LIZIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBottomSheetTouchOutside(), new ACListenerS40S0100000_2(this, 1496));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void show() {
        /*
            r4 = this;
            X.1EEu r0 = r4.getBehaviorHelper()
            int r3 = r0.LIZIZ
            r2 = 1
            if (r3 == r2) goto L40
            r1 = 2
            r0 = 3
            if (r3 == r1) goto L10
            if (r3 == r0) goto L40
            r0 = 5
        L10:
            r4.setState(r0)
            android.view.View r0 = r4.getBottomSheetTouchOutside()
            r1 = 0
            r0.setVisibility(r1)
            X.0qmQ r0 = r4.k
            X.0qmI r0 = r0.LIZ
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto L2a
            android.view.View r0 = r4.getBottomSheetMask()
            r0.setVisibility(r1)
        L2a:
            java.util.List<X.1EEy> r0 = r4.j
            java.util.Iterator r1 = r0.iterator()
        L30:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r1.next()
            X.1EEy r0 = (X.InterfaceC2282331EEy) r0
            r0.LIZ(r2)
            goto L30
        L40:
            r0 = 4
            goto L10
        L42:
            r4.setMIsFocus(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView.show():void");
    }

    public void LJIIIIZZ() {
        if (this.e == null) {
            View viewLJ = LJ(getBottomSheetContainer());
            this.e = viewLJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJ, LJFF());
            getBottomSheetContainer().addView(viewLJ);
        }
        View view = this.e;
        if (view == null) {
            return;
        }
        BottomSheetContainer bottomSheetContainer = getBottomSheetContainer();
        C1567350qmQ params = this.k;
        C1ED0 c1ed0LIZJ = LIZJ();
        bottomSheetContainer.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        if (c1ed0LIZJ == null) {
            c1ed0LIZJ = new AdBottomSheetBehavior();
        }
        bottomSheetContainer.a = c1ed0LIZJ;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        Object obj = bottomSheetContainer.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior<out android.view.View>");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior((CoordinatorLayout.Behavior) obj);
        bottomSheetContainer.getBehavior().setHideable(params.LIZ.LJII);
        if (bottomSheetContainer.getBehavior().isHideable()) {
            bottomSheetContainer.getBehavior().setState(5);
        } else {
            bottomSheetContainer.getBehavior().setState(4);
            int i = params.LIZ.LIZ;
            if (i == 1 || i == 3) {
                bottomSheetContainer.getBehavior().LIZLLL(true);
            }
        }
        setBehaviorHelper(LIZLLL(getBehavior()));
        getBehaviorHelper().LIZIZ = this.k.LIZ.LIZ;
        getBehavior().setPeekHeight(this.k.LIZ.LIZJ);
        getBehavior().LIZIZ(this.k.LIZ.LJIIIIZZ);
        LJII();
    }

    public final void setContentView(View view) {
        this.e = view;
    }

    public final void setCurrentState(int i) {
        this.f = i;
    }

    public final void setInflateViewPreloadService(C1EFU c1efu) {
        this.n = c1efu;
    }

    public final void setKeyDownCallback(C1ED4 c1ed4) {
        this.h = c1ed4;
    }

    public final void setTouchOutListener(View.OnClickListener onClickListener) {
        this.f8767m = onClickListener;
    }

    public final void setBehaviorHelper(C2282291EEu c2282291EEu) {
        Intrinsics.checkNotNullParameter(c2282291EEu, "<set-?>");
        this.g = c2282291EEu;
    }

    public final void setBehaviorListenerList(List<InterfaceC2282331EEy> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.j = list;
    }

    public final void setBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.l = bundle;
    }

    public final void setRootView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.a = viewGroup;
    }

    public final void setState(int i) {
        getBehavior().setState(i);
    }

    public final void setStateChangeCallbackList(List<AbstractC2281471EBq> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.i = list;
    }

    public C2282291EEu LIZLLL(C1ED0 behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        return new C2282291EEu(behavior);
    }

    public final void setParams(C1567350qmQ value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.k = value;
        LJIIIIZZ();
    }

    public final void setMIsFocus(boolean z) {
        if (this.o ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            if (z) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.o = z;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bot2.sheetview.AbsBottomSheetView", "com_ss_android_ugc_aweme_bottomsheet_sheetview_AbsBottomSheetView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1EF0] */
    public AbsBottomSheetView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d05b1, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.a = (ViewGroup) viewInflate;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS880S0100000_49(this, 128));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS880S0100000_49(this, 129));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS880S0100000_49(this, NitaOptAB.OPEN_ALL));
        this.f = -1;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new C1567350qmQ();
        this.l = new Bundle();
        this.p = new AbstractC2281471EBq() { // from class: X.1EF0
            @Override // X.AbstractC2281471EBq
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Iterator<T> it = this.LIZ.getStateChangeCallbackList().iterator();
                while (it.hasNext()) {
                    ((AbstractC2281471EBq) it.next()).LIZ(bottomSheet, f);
                }
            }

            @Override // X.AbstractC2281471EBq
            public final void LIZIZ(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                this.LIZ.getBehaviorHelper().LIZ(i2);
                if (i2 != 3 && i2 != 4) {
                    if (i2 != 5) {
                        Iterator<T> it = this.LIZ.getStateChangeCallbackList().iterator();
                        while (it.hasNext()) {
                            ((AbstractC2281471EBq) it.next()).LIZIZ(bottomSheet, i2);
                        }
                        return;
                    } else {
                        if (this.LIZ.getCurrentState() == 5 && this.LIZ.getParams().LIZJ.LIZJ) {
                            return;
                        }
                        this.LIZ.setCurrentState(5);
                        this.LIZ.getBottomSheetMask().setVisibility(8);
                        this.LIZ.getBottomSheetTouchOutside().setVisibility(8);
                        Iterator<T> it2 = this.LIZ.getBehaviorListenerList().iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC2282331EEy) it2.next()).LIZ(4);
                        }
                        this.LIZ.setMIsFocus(false);
                        Iterator<T> it3 = this.LIZ.getStateChangeCallbackList().iterator();
                        while (it3.hasNext()) {
                            ((AbstractC2281471EBq) it3.next()).LIZIZ(bottomSheet, i2);
                        }
                        return;
                    }
                }
                if (this.LIZ.getCurrentState() == i2 && this.LIZ.getParams().LIZJ.LIZJ) {
                    return;
                }
                this.LIZ.setCurrentState(i2);
                Iterator<T> it4 = this.LIZ.getStateChangeCallbackList().iterator();
                while (it4.hasNext()) {
                    ((AbstractC2281471EBq) it4.next()).LIZIZ(bottomSheet, i2);
                }
            }
        };
    }
}
