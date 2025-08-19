package com.ss.android.ugc.aweme.commercialize.views.popupwebpage;

import X.AbstractC1556400qUl;
import X.C0XNL;
import X.C1555780qTl;
import X.InterfaceC1556390qUk;
import X.InterfaceC1556430qUo;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior;
import com.ss.android.ugc.aweme.commercialize.views.popupwebpage.AdPopUpWebBottomSheetContainer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdPopUpWebBottomSheetContainer extends CoordinatorLayout {
    public static boolean e;
    public AdPopUpWebBottomSheetBehavior<AdPopUpWebBottomSheetContainer> a;
    public final Lazy b;
    public int c;
    public InterfaceC1556390qUk d;

    public final InterfaceC1556430qUo getOnInterceptListener() {
        return null;
    }

    public final void setOnInterceptListener(InterfaceC1556430qUo interfaceC1556430qUo) {
    }

    public final AdPopUpWebBottomSheetBehavior<AdPopUpWebBottomSheetContainer> getBehavior() {
        return this.a;
    }

    public final InterfaceC1556390qUk getCallback() {
        return this.d;
    }

    public final void LIZ() {
        this.a.setState(4);
    }

    public final C1555780qTl getActionMode() {
        return (C1555780qTl) this.b.getValue();
    }

    public final void setCallback(InterfaceC1556390qUk interfaceC1556390qUk) {
        this.d = interfaceC1556390qUk;
    }

    public final void setBehavior(AdPopUpWebBottomSheetBehavior<AdPopUpWebBottomSheetContainer> adPopUpWebBottomSheetBehavior) {
        Intrinsics.checkNotNullParameter(adPopUpWebBottomSheetBehavior, "<set-?>");
        this.a = adPopUpWebBottomSheetBehavior;
    }

    public final void setWebViewForDragBehavior(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.a.w = webView;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.vie3.pop30.AdPopUpWebBottomSheetContainer", "com_ss_android_ugc_aweme_commercialize_views_popupwebpage_AdPopUpWebBottomSheetContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = true;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.c = (int) motionEvent.getY();
        }
        if (this.a.i == 4 && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getY() - this.c >= ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
            this.c = (int) motionEvent.getY();
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.vie3.pop30.AdPopUpWebBottomSheetContainer", "com_ss_android_ugc_aweme_commercialize_views_popupwebpage_AdPopUpWebBottomSheetContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdPopUpWebBottomSheetContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPopUpWebBottomSheetContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        final AdPopUpWebBottomSheetBehavior<AdPopUpWebBottomSheetContainer> adPopUpWebBottomSheetBehavior = new AdPopUpWebBottomSheetBehavior<>();
        adPopUpWebBottomSheetBehavior.q = new AbstractC1556400qUl() { // from class: X.0qUi
            @Override // X.AbstractC1556400qUl
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                InterfaceC1556390qUk callback = this.getCallback();
                if (callback != null) {
                    callback.LIZ(bottomSheet, f);
                }
            }

            @Override // X.AbstractC1556400qUl
            public final void LIZIZ(View bottomSheet, int i2) {
                InterfaceC1556390qUk callback;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i2 != 1) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5 && (callback = this.getCallback()) != null) {
                                callback.onHidden();
                                return;
                            }
                            return;
                        }
                        InterfaceC1556390qUk callback2 = this.getCallback();
                        if (callback2 == null) {
                            return;
                        }
                        callback2.LIZIZ();
                        return;
                    }
                    if (this.getActionMode().LJ != 0) {
                        adPopUpWebBottomSheetBehavior.setPeekHeight(this.getActionMode().LJ);
                    }
                    InterfaceC1556390qUk callback3 = this.getCallback();
                    if (callback3 == null) {
                        return;
                    }
                    callback3.LIZJ();
                    return;
                }
                if (!AdPopUpWebBottomSheetContainer.e && !C1555890qTw.LJ) {
                    adPopUpWebBottomSheetBehavior.setState(3);
                }
                InterfaceC1556390qUk callback4 = this.getCallback();
                if (callback4 == null) {
                    return;
                }
                callback4.LJ();
            }
        };
        this.a = adPopUpWebBottomSheetBehavior;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(context, this, 61));
        AdPopUpWebBottomSheetBehavior<AdPopUpWebBottomSheetContainer> adPopUpWebBottomSheetBehavior2 = this.a;
        adPopUpWebBottomSheetBehavior2.g = true;
        e = true;
        adPopUpWebBottomSheetBehavior2.setState(5);
        this.a.setPeekHeight(getActionMode().LIZLLL);
    }
}
