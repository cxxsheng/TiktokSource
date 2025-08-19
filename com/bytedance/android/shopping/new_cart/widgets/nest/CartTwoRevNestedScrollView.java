package com.bytedance.android.shopping.new_cart.widgets.nest;

import X.C0XNL;
import X.C358350DuY;
import X.C360400Dxr;
import X.C360460Dxx;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS153S0101000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class CartTwoRevNestedScrollView extends NestedScrollView {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public RecyclerView e;
    public RecyclerView f;
    public C358350DuY g;
    public C358350DuY h;
    public ViewGroup i;
    public Pair<? extends Object, Integer> j;
    public final C360460Dxx k;
    public final ASListenerS3S0100000_7 l;

    /* renamed from: m, reason: collision with root package name */
    public final CartTwoRevNestedScrollView$scrollListener$1 f7202m;
    public RecyclerView.OnScrollListener n;
    public RecyclerView.OnScrollListener o;

    public void LJ(int i) {
    }

    public RecyclerView.OnScrollListener LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    public void LJI(int i) {
    }

    public String getSessionId() {
        return "";
    }

    public final ViewGroup getInnerLayout() {
        return this.i;
    }

    public final RecyclerView.OnScrollListener getFirstFpsHook() {
        if (this.n == null) {
            this.n = LJFF("rev1");
        }
        return this.n;
    }

    public final RecyclerView.OnScrollListener getSecondFpsHook() {
        if (this.o == null) {
            this.o = LJFF("rev2");
        }
        return this.o;
    }

    public final void setInnerLayout(ViewGroup viewGroup) {
        this.i = viewGroup;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.nes3.CartTwoRevNestedScrollView", "com_bytedance_android_shopping_new_cart_widgets_nest_CartTwoRevNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.b
            if (r0 == 0) goto L33
            int r0 = r7.getAction()
            r2 = 1
            if (r0 != 0) goto L1c
            X.0Dxx r0 = r6.k
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.LIZ
            kotlin.Pair<? extends java.lang.Object, java.lang.Integer> r0 = r6.j
            if (r0 == 0) goto L31
            r0 = 1
        L19:
            r1.set(r0)
        L1c:
            X.0Dxx r0 = r6.k
            android.view.GestureDetector r0 = r0.LIZIZ
            boolean r0 = r0.onTouchEvent(r7)
            if (r0 == 0) goto L33
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L57
            boolean r5 = r0.booleanValue()
            goto L38
        L31:
            r0 = 0
            goto L19
        L33:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L26
        L38:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4a
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L56
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4a
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L56
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L4a
            return r5
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.new7.wid.nes3.CartTwoRevNestedScrollView"
            java.lang.String r0 = "com_bytedance_android_shopping_new_cart_widgets_nest_CartTwoRevNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L56:
            return r5
        L57:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CartTwoRevNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJII(RecyclerView recyclerView, String revType) {
        RecyclerView recyclerView2;
        RecyclerView.OnScrollListener secondFpsHook;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNullParameter(revType, "revType");
        C360460Dxx c360460Dxx = this.k;
        c360460Dxx.getClass();
        C358350DuY c358350DuY = null;
        if (Intrinsics.areEqual(revType, "rev1")) {
            C358350DuY c358350DuY2 = c360460Dxx.LJ.g;
            if (c358350DuY2 != null) {
                recyclerView3 = c358350DuY2.LIZ;
            } else {
                recyclerView3 = null;
            }
            c360460Dxx.LIZIZ(recyclerView3);
            c360460Dxx.LJ.g = null;
        } else if (Intrinsics.areEqual(revType, "rev2")) {
            C358350DuY c358350DuY3 = c360460Dxx.LJ.h;
            if (c358350DuY3 != null) {
                recyclerView2 = c358350DuY3.LIZ;
            } else {
                recyclerView2 = null;
            }
            c360460Dxx.LIZIZ(recyclerView2);
            c360460Dxx.LJ.h = null;
        }
        C360460Dxx c360460Dxx2 = this.k;
        c360460Dxx2.getClass();
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.addOnScrollListener(c360460Dxx2.LJ.l);
            recyclerView.addOnScrollListener(c360460Dxx2.LJ.f7202m);
        }
        if (Intrinsics.areEqual(revType, "rev1")) {
            RecyclerView.OnScrollListener firstFpsHook = c360460Dxx2.LJ.getFirstFpsHook();
            if (firstFpsHook != null && recyclerView != null) {
                recyclerView.addOnScrollListener(firstFpsHook);
            }
        } else if (Intrinsics.areEqual(revType, "rev2") && (secondFpsHook = c360460Dxx2.LJ.getSecondFpsHook()) != null && recyclerView != null) {
            recyclerView.addOnScrollListener(secondFpsHook);
        }
        if (Intrinsics.areEqual(revType, "rev1")) {
            if (recyclerView != null) {
                c358350DuY = new C358350DuY(recyclerView);
            }
            this.g = c358350DuY;
            this.e = recyclerView;
            return;
        }
        if (!Intrinsics.areEqual(revType, "rev2")) {
            return;
        }
        if (recyclerView != null) {
            c358350DuY = new C358350DuY(recyclerView);
        }
        this.h = c358350DuY;
        this.f = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView$scrollListener$1] */
    public CartTwoRevNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = true;
        this.c = true;
        this.d = true;
        this.k = new C360460Dxx(this);
        this.l = new ASListenerS3S0100000_7(this, 33);
        this.f7202m = new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView$scrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) throws JSONException {
                String str;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (i2 == 0 || i2 == 2) {
                    try {
                        Lazy lazy = CartCommonLog.LIZ;
                        CartCommonLog.LIZ("CartTwoRevNestedScrollView", new ALambdaS153S0101000_7(this.a, i2, 4));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("session_id", this.a.getSessionId());
                        if (i2 == 0) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        jSONObject.put("is_scrolling", str);
                        ECLiveHybridUtil.enqueueEvent("page_scroll_state_change", jSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.nes3.CartTwoRevNestedScrollView$scrollListener$1", "oscr1sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
                this.a.LJ(i2);
                super.onScrollStateChanged(recyclerView, i2);
            }
        };
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Object first;
        Pair<? extends Object, Integer> pair;
        Object first2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.c && i2 == 0) {
            Pair<? extends Object, Integer> pair2 = this.j;
            if (pair2 != null) {
                first = pair2.getFirst();
            } else {
                first = null;
            }
            if (!Intrinsics.areEqual(first, target) && (pair = this.j) != null && pair.getSecond().intValue() == 2) {
                Pair<? extends Object, Integer> pair3 = this.j;
                if (pair3 != null) {
                    first2 = pair3.getFirst();
                } else {
                    first2 = null;
                }
                if ((first2 instanceof RecyclerView) && (recyclerView = (RecyclerView) first2) != null) {
                    recyclerView.stopScroll();
                }
                this.j = null;
            }
        }
        super.onNestedScrollAccepted(child, target, i, i2);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Object first;
        int height;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        Pair<? extends Object, Integer> pair = this.j;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (!Intrinsics.areEqual(first, target)) {
            consumed[1] = i2;
            if ((target instanceof RecyclerView) && (recyclerView = (RecyclerView) target) != null) {
                recyclerView.stopScroll();
            }
        } else {
            if (this.d) {
                LJI(i2);
            }
            super.onNestedPreScroll(target, i, i2 - consumed[1], consumed, i3);
            int i4 = i2 - consumed[1];
            if (i4 < 0) {
                if (Intrinsics.areEqual(target, this.e) && canScrollVertically(i4)) {
                    int iMax = Math.max(-GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i4);
                    consumed[1] = consumed[1] + iMax;
                    scrollBy(0, iMax);
                }
            } else if (Intrinsics.areEqual(target, this.f) && canScrollVertically(i4)) {
                ViewGroup viewGroup = this.i;
                if (viewGroup != null) {
                    height = viewGroup.getHeight();
                } else {
                    height = 0;
                }
                int iMin = Math.min((height - getHeight()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i4);
                consumed[1] = consumed[1] + iMin;
                scrollBy(0, iMin);
            }
        }
        int i5 = i2 - consumed[1];
        if (Math.abs(i2) < Math.abs(i5)) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dy被放大了! ");
            sb.append(i2);
            sb.append(" -> ");
            sb.append(i5);
            C360400Dxr.LJIIIIZZ("dy error", StringBuilderCache.release(sb), null, MapsKt__MapsKt.emptyMap());
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (!this.d) {
            LJI(i2 + i4);
        }
        super.onNestedScroll(target, i, i2, i3, i4, i5, consumed);
        if (this.a) {
            int i6 = i4 - consumed[1];
            if (Intrinsics.areEqual(target, this.e) && i6 > 0 && (recyclerView2 = this.f) != null && recyclerView2.canScrollVertically(i6) && this.k.LIZ(this.f)) {
                RecyclerView recyclerView3 = this.f;
                if (recyclerView3 != null) {
                    recyclerView3.scrollBy(0, i6);
                }
                consumed[1] = consumed[1] + i6;
                return;
            }
            if (!Intrinsics.areEqual(target, this.f) || i6 >= 0 || (recyclerView = this.e) == null || !recyclerView.canScrollVertically(i6) || !this.k.LIZ(this.e)) {
                return;
            }
            RecyclerView recyclerView4 = this.e;
            if (recyclerView4 != null) {
                recyclerView4.scrollBy(0, i6);
            }
            consumed[1] = consumed[1] + i6;
        }
    }
}
