package com.bytedance.android.shopping.new_cart.widgets.nest;

import X.C0XNL;
import X.C357840Dtj;
import X.C360460Dxx;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.widgets.CartRefreshHeadView;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartSwipeNestRefreshLayoutV2 extends NestedScrollView {
    public Function0<Unit> a;
    public final boolean b;
    public final int c;
    public CartRefreshHeadView d;
    public CartLinkedScrollViewV2 e;
    public boolean f;
    public boolean g;

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
    }

    public final CartLinkedScrollViewV2 getBodyView() {
        return this.e;
    }

    public final CartRefreshHeadView getHeaderView() {
        return this.d;
    }

    public final boolean getOnAnimate() {
        return this.g;
    }

    public final void setBodyView(CartLinkedScrollViewV2 cartLinkedScrollViewV2) {
        this.e = cartLinkedScrollViewV2;
    }

    public final void setHeaderView(CartRefreshHeadView cartRefreshHeadView) {
        this.d = cartRefreshHeadView;
    }

    public final void setOnAnimate(boolean z) {
        this.g = z;
    }

    public final void setOnRefreshListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    public final void LJ(float f) {
        CartRefreshHeadView cartRefreshHeadView;
        if (((int) f) <= 0 && (cartRefreshHeadView = this.d) != null) {
            cartRefreshHeadView.LIZIZ();
        }
        int i = CartRefreshHeadView.c;
        int i2 = CartRefreshHeadView.c;
        if (f < i2) {
            CartRefreshHeadView cartRefreshHeadView2 = this.d;
            if (cartRefreshHeadView2 != null) {
                cartRefreshHeadView2.setTranslationY(f);
            }
        } else {
            CartRefreshHeadView cartRefreshHeadView3 = this.d;
            if (cartRefreshHeadView3 != null) {
                cartRefreshHeadView3.setTranslationY(((f - i2) / 2) + i2);
            }
        }
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.e;
        if (cartLinkedScrollViewV2 != null) {
            cartLinkedScrollViewV2.setTranslationY(Math.max(0.0f, f));
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.nes3.CartSwipeNestRefreshLayoutV2", "com_bytedance_android_shopping_new_cart_widgets_nest_CartSwipeNestRefreshLayoutV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(boolean z) {
        int translationY;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2;
        if (this.g) {
            return;
        }
        int i = 0;
        if (!z && ((cartLinkedScrollViewV2 = this.e) == null || ((int) cartLinkedScrollViewV2.getTranslationY()) == 0)) {
            return;
        }
        int[] iArr = new int[2];
        CartLinkedScrollViewV2 cartLinkedScrollViewV22 = this.e;
        if (cartLinkedScrollViewV22 != null) {
            translationY = (int) cartLinkedScrollViewV22.getTranslationY();
        } else {
            translationY = 0;
        }
        iArr[0] = translationY;
        if (z) {
            i = this.c;
        }
        iArr[1] = i;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 9));
        AnimatorUtilsKt.doOnEnd(valueAnimatorOfInt, new ALambdaS891S0100000_7(this, 422));
        this.g = true;
        valueAnimatorOfInt.start();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CartSwipeNestRefreshLayoutV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        int translationY;
        Intrinsics.checkNotNullParameter(target, "target");
        if (i == 0) {
            CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.e;
            boolean z = false;
            if (cartLinkedScrollViewV2 != null) {
                translationY = (int) cartLinkedScrollViewV2.getTranslationY();
            } else {
                translationY = 0;
            }
            if (translationY > this.c) {
                z = true;
            }
            if (translationY > 0) {
                LJFF(z);
                if (z && !this.f) {
                    this.f = true;
                    CartRefreshHeadView cartRefreshHeadView = this.d;
                    if (cartRefreshHeadView != null) {
                        cartRefreshHeadView.LIZ();
                    }
                    Function0<Unit> function0 = this.a;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        }
        super.onStopNestedScroll(target, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartSwipeNestRefreshLayoutV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ECSettingKeys eCSettingKeys = ECSettingKeys.INSTANCE;
        this.b = eCSettingKeys.getCART_LIST_V2_PULL_DOWN_OPT();
        this.c = C357840Dtj.LIZIZ(Integer.valueOf(eCSettingKeys.getYATA_CART_PULL_REFRESH_THRESHOLD()));
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Dy7
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                CartLinkedScrollViewV2 bodyView;
                int i10 = i5 - i3;
                CartLinkedScrollViewV2 bodyView2 = this.a.getBodyView();
                if ((bodyView2 != null && bodyView2.getOuterHeight() == i10) || (bodyView = this.a.getBodyView()) == null) {
                    return;
                }
                bodyView.setOuterHeight(i10);
            }
        });
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        int translationY;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        int iMin = i2 - consumed[1];
        CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.e;
        if (cartLinkedScrollViewV2 != null) {
            translationY = (int) cartLinkedScrollViewV2.getTranslationY();
        } else {
            translationY = 0;
        }
        if (!this.g) {
            if (iMin > 0 && translationY > 0) {
                iMin = Math.min(iMin, translationY);
                LJ(Math.max(0, translationY - iMin));
            } else {
                iMin = 0;
            }
        }
        int i4 = consumed[1] + iMin;
        consumed[1] = i4;
        super.onNestedPreScroll(target, i, i2 - i4, consumed, i3);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        int i6;
        float translationY;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i4 < 0 && i5 == 0) {
            if (this.b) {
                CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.e;
                if (cartLinkedScrollViewV2 != null) {
                    C360460Dxx c360460Dxx = cartLinkedScrollViewV2.k;
                    if (c360460Dxx.LJ.canScrollVertically(i4) || (((recyclerView = c360460Dxx.LJ.e) != null && recyclerView.canScrollVertically(i4)) || ((recyclerView2 = c360460Dxx.LJ.f) != null && recyclerView2.canScrollVertically(i4)))) {
                    }
                }
                i6 = 0;
            }
            CartLinkedScrollViewV2 cartLinkedScrollViewV22 = this.e;
            if (cartLinkedScrollViewV22 != null) {
                translationY = cartLinkedScrollViewV22.getTranslationY();
            } else {
                translationY = 0.0f;
            }
            LJ(Math.max(0.0f, translationY - (Math.max(0.2f, (300 - Math.abs(translationY)) / 300.0f) * i4)));
            consumed[1] = consumed[1] + i4;
            i6 = i4;
        } else {
            i6 = 0;
        }
        super.onNestedScroll(target, i, i6, i3, i4 - i6, i5, consumed);
    }
}
