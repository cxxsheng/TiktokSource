package com.ss.android.ugc.aweme.commercialize.views;

import X.C0XNL;
import X.InterfaceC1556380qUj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes26.dex */
public final class AdBottomSheetContainer extends CoordinatorLayout {
    public boolean a;
    public BottomSheetBehavior<FrameLayout> b;
    public int c;
    public volatile boolean d;
    public volatile boolean e;
    public InterfaceC1556380qUj f;

    public final BottomSheetBehavior<FrameLayout> getBehavior() {
        return this.b;
    }

    public final InterfaceC1556380qUj getCallback() {
        return this.f;
    }

    public final boolean getEnableTouch() {
        return this.d;
    }

    public final boolean getHideable() {
        return this.a;
    }

    public final int getMPeekHeight() {
        return this.c;
    }

    public final boolean isShowing() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.b;
        if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 3) {
            return true;
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.b;
        if (bottomSheetBehavior2 != null && bottomSheetBehavior2.getState() == 4) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.b;
        if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 4) {
            return;
        }
        setTouchable(true);
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.b;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.setPeekHeight(this.c);
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior3 = this.b;
        if (bottomSheetBehavior3 != null) {
            bottomSheetBehavior3.setSkipCollapsed(false);
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior4 = this.b;
        if (bottomSheetBehavior4 == null) {
            return;
        }
        bottomSheetBehavior4.setState(4);
    }

    public final void setBehavior(BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
        this.b = bottomSheetBehavior;
    }

    public final void setCallback(InterfaceC1556380qUj interfaceC1556380qUj) {
        this.f = interfaceC1556380qUj;
    }

    public final void setEnableTouch(boolean z) {
        this.d = z;
    }

    public final void setHideable(boolean z) {
        this.a = z;
    }

    public final void setMPeekHeight(int i) {
        this.c = i;
    }

    public final void setTouchFilterBar(boolean z) {
        this.e = z;
    }

    public final void setTouchable(boolean z) {
        if (this.c != 0) {
            this.d = z;
        }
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AdBottomSheetContainer", "com_ss_android_ugc_aweme_commercialize_views_AdBottomSheetContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdBottomSheetContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.material.bottomsheet.BottomSheetBehavior, com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout>, com.ss.android.ugc.aweme.commercialize.views.AdBottomSheetContainer$createBehavior$1] */
    public final BottomSheetBehavior<FrameLayout> LIZ(View view, Map<String, String> uiParams) {
        double dDoubleValue;
        int screenHeight;
        Double doubleOrNull;
        Double doubleOrNull2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uiParams, "uiParams");
        String str = uiParams.get("screen_height");
        double dDoubleValue2 = 0.7316341829085458d;
        if (str != null && (doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str)) != null) {
            dDoubleValue = doubleOrNull2.doubleValue();
        } else {
            dDoubleValue = 0.7316341829085458d;
        }
        if (dDoubleValue == 0.9d) {
            screenHeight = UIUtils.getStatusBarHeight(getContext());
        } else {
            screenHeight = (int) ((1 - dDoubleValue) * ScreenUtils.getScreenHeight(getContext()));
        }
        view.setPadding(getPaddingLeft(), screenHeight, getPaddingRight(), getPaddingBottom());
        if (Intrinsics.areEqual(uiParams.get("light_transition_type"), ProfileManager.VERSION)) {
            String str2 = uiParams.get("screen_height_in_half_state");
            if (str2 != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str2)) != null) {
                dDoubleValue2 = doubleOrNull.doubleValue();
            }
            this.c = ((int) (dDoubleValue2 * ScreenUtils.getScreenHeight(getContext()))) + screenHeight;
        }
        int i = this.c;
        final ?? r1 = new BottomSheetBehavior<FrameLayout>() { // from class: com.ss.android.ugc.aweme.commercialize.views.AdBottomSheetContainer$createBehavior$1
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
            public final boolean onInterceptTouchEvent(CoordinatorLayout parent, View child, MotionEvent event) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                if (super.onInterceptTouchEvent(parent, child, event)) {
                    if (this.a.getEnableTouch() || this.a.e) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
            public final boolean onLayoutChild(CoordinatorLayout parent, View child, int i2) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(child, "child");
                if (getState() == 4) {
                    InterfaceC1556380qUj callback = this.a.getCallback();
                    if (callback != null) {
                        callback.LIZIZ();
                    }
                } else if (getState() == 3) {
                    if (this.a.c == 0) {
                        setPeekHeight(0);
                        BottomSheetBehavior<FrameLayout> behavior = this.a.getBehavior();
                        if (behavior != null) {
                            behavior.setSkipCollapsed(true);
                        }
                    }
                    InterfaceC1556380qUj callback2 = this.a.getCallback();
                    if (callback2 != null) {
                        callback2.LIZJ();
                    }
                }
                return super.onLayoutChild(parent, child, i2);
            }
        };
        r1.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0qUh
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                InterfaceC1556380qUj callback = this.LIZ.getCallback();
                if (callback != null) {
                    callback.LIZLLL(f);
                }
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i2) {
                InterfaceC1556380qUj callback;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i2 != 1) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5 && (callback = this.LIZ.getCallback()) != null) {
                                callback.onHidden();
                                return;
                            }
                            return;
                        }
                        InterfaceC1556380qUj callback2 = this.LIZ.getCallback();
                        if (callback2 == null) {
                            return;
                        }
                        callback2.LIZIZ();
                        return;
                    }
                    InterfaceC1556380qUj callback3 = this.LIZ.getCallback();
                    if (callback3 != null) {
                        callback3.LIZJ();
                    }
                    setPeekHeight(0);
                    setSkipCollapsed(true);
                    return;
                }
                if (!this.LIZ.getHideable()) {
                    setState(3);
                }
                InterfaceC1556380qUj callback4 = this.LIZ.getCallback();
                if (callback4 == null) {
                    return;
                }
                callback4.LJ();
            }
        });
        this.a = true;
        r1.setHideable(true);
        r1.setPeekHeight(i);
        this.b = r1;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(this.b);
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.b;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(5);
        }
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBottomSheetContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.d = true;
    }
}
