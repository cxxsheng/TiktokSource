package com.bytedance.locallife.pdp.rv;

import X.C16PI;
import X.C16PK;
import X.C16W4;
import X.C16WJ;
import X.C20625815gb;
import X.C20626115ge;
import X.InterfaceC20625915gc;
import Y.ASListenerS14S0200000_42;
import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView;
import com.bytedance.locallife.pdp.container.view.GoodsDetailNewBaseLynxView;
import com.bytedance.locallife.pdp.rv.NestedParentRecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class NestedParentRecyclerView extends C16WJ implements NestedScrollingParent3, NestedScrollingParent2 {
    public float c;
    public int d;
    public ViewGroup e;
    public RecyclerView f;
    public final int[] g;
    public final int[] h;
    public final NestedScrollingParentHelper i;
    public C20625815gb j;
    public C20626115ge k;
    public final Map<String, Set<Integer>> l;

    /* renamed from: m, reason: collision with root package name */
    public int f8026m;
    public final boolean n;
    public ViewGroup o;
    public final Lazy p;
    public String q;

    public final ViewGroup getGoodsDetailLynxView() {
        return this.o;
    }

    public final String getSchema() {
        return this.q;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.i.getNestedScrollAxes();
    }

    private final boolean getFixNestedClickError() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final void LJJIII() {
        RecyclerView recyclerViewLJJII = LJJII();
        if (recyclerViewLJJII != null) {
            recyclerViewLJJII.scrollToPosition(0);
        }
        this.c = 0.0f;
        this.d = 0;
        int[] iArr = this.g;
        iArr[0] = 0;
        iArr[1] = 0;
        int[] iArr2 = this.h;
        iArr2[0] = 0;
        iArr2[1] = 0;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.16T8] */
    public final RecyclerView LJJII() {
        int iIntValue;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        Integer numLJJLIIIJJIZ;
        if (this.f == null) {
            this.f = C16W4.LIZ(this.e);
            C16PI c16pi = C16PK.LIZ;
            if (c16pi != null && (numLJJLIIIJJIZ = c16pi.LJJLIIIJJIZ()) != null) {
                iIntValue = numLJJLIIIJJIZ.intValue();
            } else {
                iIntValue = 1;
            }
            if (iIntValue == 1) {
                RecyclerView recyclerView = this.f;
                RecyclerView.LayoutManager layoutManager = null;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                }
                if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                    staggeredGridLayoutManager.setGapStrategy(0);
                    addOnScrollListener(new ASListenerS14S0200000_42(staggeredGridLayoutManager, this, 5));
                }
            }
            RecyclerView recyclerView2 = this.f;
            if (recyclerView2 != null) {
                this.j = new C20625815gb(recyclerView2, this.k, new InterfaceC20625915gc() { // from class: X.16T8
                    @Override // X.InterfaceC20625915gc
                    public final void LIZ(int i, String eventName, JSONObject params) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        NestedParentRecyclerView nestedParentRecyclerView = this.LIZ;
                        if (nestedParentRecyclerView.n) {
                            if (i < 0) {
                                return;
                            }
                            Set<Integer> linkedHashSet = (Set) ((LinkedHashMap) nestedParentRecyclerView.l).get(eventName);
                            if (linkedHashSet == null) {
                                linkedHashSet = new LinkedHashSet<>();
                                this.LIZ.l.put(eventName, linkedHashSet);
                            }
                            if (linkedHashSet.contains(Integer.valueOf(i))) {
                                NestedParentRecyclerView nestedParentRecyclerView2 = this.LIZ;
                                if (nestedParentRecyclerView2.f8026m < 3) {
                                    Function3<String, Map<String, String>, String, Unit> trackException = nestedParentRecyclerView2.getTrackException();
                                    if (trackException != null) {
                                        trackException.invoke("send_log_unexpected_onExposure", MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", eventName), TuplesKt.to("position", String.valueOf(i)), TuplesKt.to("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params))), null);
                                    }
                                    this.LIZ.f8026m++;
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.LIZ.getGoodsDetailLynxView() instanceof GoodsDetailBaseLynxView) {
                            ViewGroup goodsDetailLynxView = this.LIZ.getGoodsDetailLynxView();
                            Intrinsics.checkNotNull(goodsDetailLynxView, "null cannot be cast to non-null type com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView");
                            GoodsDetailBaseLynxView goodsDetailBaseLynxView = (GoodsDetailBaseLynxView) goodsDetailLynxView;
                            goodsDetailBaseLynxView.getClass();
                            IPoiLynxKitDelegate iPoiLynxKitDelegate = goodsDetailBaseLynxView.v1;
                            if (iPoiLynxKitDelegate != null) {
                                iPoiLynxKitDelegate.sendEvent(eventName, params);
                                return;
                            }
                            return;
                        }
                        if (!(this.LIZ.getGoodsDetailLynxView() instanceof GoodsDetailNewBaseLynxView)) {
                            return;
                        }
                        ViewGroup goodsDetailLynxView2 = this.LIZ.getGoodsDetailLynxView();
                        Intrinsics.checkNotNull(goodsDetailLynxView2, "null cannot be cast to non-null type com.bytedance.locallife.pdp.container.view.GoodsDetailNewBaseLynxView");
                        GoodsDetailNewBaseLynxView goodsDetailNewBaseLynxView = (GoodsDetailNewBaseLynxView) goodsDetailLynxView2;
                        goodsDetailNewBaseLynxView.getClass();
                        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = goodsDetailNewBaseLynxView.H0;
                        if (iPoiLynxKitDelegate2 == null) {
                            return;
                        }
                        iPoiLynxKitDelegate2.sendEvent(eventName, params);
                    }
                });
            }
        }
        return this.f;
    }

    public final void setGoodsDetailLynxView(ViewGroup viewGroup) {
        this.o = viewGroup;
    }

    public final void setSchema(String str) {
        this.q = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void smoothScrollToPosition(int i) {
        LJJIII();
        super.smoothScrollToPosition(i);
    }

    @Override // X.C16WJ
    public final void LJJI(int i) {
        RecyclerView recyclerViewLJJII;
        if (i > 0 && (recyclerViewLJJII = LJJII()) != null) {
            recyclerViewLJJII.fling(0, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        onStopNestedScroll(target, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildAttachedToWindow(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        ViewGroup viewGroupLIZIZ = C16W4.LIZIZ(child);
        this.o = viewGroupLIZIZ;
        if (viewGroupLIZIZ != null) {
            this.e = (ViewGroup) child;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildDetachedFromWindow(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child == this.e) {
            this.e = null;
            this.f = null;
            this.o = null;
        }
    }

    public final void setNestedBuilder(C20626115ge builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (Intrinsics.areEqual(builder, this.k)) {
            return;
        }
        this.k = builder;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        if (i != 2) {
            return;
        }
        addOnScrollListener(new ASListenerS30S0100000_42(this, 8));
        super.setOverScrollMode(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.view.ViewGroup r0 = r6.e
            r2 = 0
            if (r0 == 0) goto L49
            float r1 = r7.getY()
            android.view.ViewGroup r0 = r6.e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getTop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L49
            float r1 = r7.getY()
            android.view.ViewGroup r0 = r6.e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getBottom()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L49
            androidx.recyclerview.widget.RecyclerView r0 = r6.LJJII()
            if (r0 == 0) goto L49
            int r1 = r6.getScrollState()
            r0 = 2
            if (r1 != r0) goto L3e
            r6.stopScroll()
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L6d
            boolean r5 = r0.booleanValue()
            goto L4e
        L49:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L3e
        L4e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L60
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L6c
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L60
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L6c
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L60
            return r5
        L60:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.pd.rv.nes2"
            java.lang.String r0 = "com_bytedance_locallife_pdp_rv_NestedParentRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6c:
            return r5
        L6d:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.rv.NestedParentRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    @Override // X.C16WJ, androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.getActionMasked()
            r6 = 0
            if (r1 == 0) goto La2
            r0 = 2
            r5 = 1
            if (r1 == r0) goto L51
            r0 = 5
            if (r1 == r0) goto L40
            r0 = 6
            if (r1 != r0) goto L31
            int r2 = r8.getActionIndex()
            int r1 = r8.getPointerId(r2)
            int r0 = r7.d
            if (r1 != r0) goto L31
            if (r2 != 0) goto L25
            r6 = 1
        L25:
            float r0 = r8.getY(r6)
            r7.c = r0
            int r0 = r8.getPointerId(r6)
            r7.d = r0
        L31:
            boolean r0 = super.onTouchEvent(r8)
        L35:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Ld1
            boolean r5 = r0.booleanValue()
            goto Lb2
        L40:
            int r1 = r8.getActionIndex()
            float r0 = r8.getY(r1)
            r7.c = r0
            int r0 = r8.getPointerId(r1)
            r7.d = r0
            goto L31
        L51:
            int r0 = r7.d
            int r1 = r8.findPointerIndex(r0)
            r0 = -1
            if (r1 != r0) goto L75
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Invalid pointerId="
            r1.append(r0)
            int r0 = r7.d
            r1.append(r0)
            java.lang.String r0 = " in onTouchEvent"
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = super.onTouchEvent(r8)
            goto L35
        L75:
            float r4 = r8.getY(r1)
            boolean r0 = r7.canScrollVertically(r5)
            r0 = r0 ^ 1
            if (r0 == 0) goto L9f
            androidx.recyclerview.widget.RecyclerView r3 = r7.LJJII()
            if (r3 == 0) goto L9f
            float r0 = r7.c
            float r0 = r0 - r4
            int r1 = (int) r0
            int[] r0 = r7.g
            r0[r5] = r6
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r3)
            r3.scrollBy(r6, r1)
            int[] r1 = r7.g
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r3)
            int r0 = r0 - r2
            r1[r5] = r0
        L9f:
            r7.c = r4
            goto L31
        La2:
            float r0 = r8.getY()
            r7.c = r0
            int r0 = r8.getPointerId(r6)
            r7.d = r0
            r7.stopScroll()
            goto L31
        Lb2:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc4
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc4
            if (r0 == 0) goto Ld0
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc4
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc4
            if (r0 == 0) goto Ld0
            defpackage.v2.LIZJ(r5, r8, r7)     // Catch: java.lang.Exception -> Lc4
            return r5
        Lc4:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.pd.rv.nes2"
            java.lang.String r0 = "com_bytedance_locallife_pdp_rv_NestedParentRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld0:
            return r5
        Ld1:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.rv.NestedParentRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NestedParentRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        if ((i == 0 && getScrollState() == 2) || getFixNestedClickError()) {
            stopScroll();
        }
        this.i.onStopNestedScroll(target, i);
        stopNestedScroll(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        onNestedScrollAccepted(child, target, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return onStartNestedScroll(child, target, i, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedParentRecyclerView(Context context, AttributeSet attributeSet, int i) {
        Integer numLJJLIIIJ;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOverScrollMode(0);
        this.g = new int[2];
        this.h = new int[2];
        this.i = new NestedScrollingParentHelper(this);
        this.l = new LinkedHashMap();
        C16PI c16pi = C16PK.LIZ;
        C16PI c16pi2 = C16PK.LIZ;
        this.n = c16pi2 == null || (numLJJLIIIJ = c16pi2.LJJLIIIJ()) == null || numLJJLIIIJ.intValue() == 1;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(122));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        onNestedPreScroll(target, i, i2, consumed, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.i.onNestedScrollAccepted(child, target, i, i2);
        startNestedScroll(2, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if ((i & 2) != 0) {
            if (i2 == 0 && getScrollState() == 2) {
                stopScroll();
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedFling velocityY: ");
        sb.append(f2);
        sb.append(", consumed: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        fling(0, (int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(target, "target");
        onNestedScroll(target, i, i2, i3, i4, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (dispatchNestedPreScroll(i, i2, consumed, null, i3)) {
            return;
        }
        int i4 = 1;
        if (i2 > 0 && !(!canScrollVertically(1))) {
            int[] iArr = this.g;
            iArr[1] = 0;
            LJIJJLI(i2, iArr);
            consumed[1] = this.g[1];
            if (i3 != 0) {
                i4 = 2;
            }
            LJJIFFI(i4);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        onNestedScroll(target, i, i2, i3, i4, i5, this.h);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i4 != 0) {
            int[] iArr = this.g;
            iArr[1] = 0;
            LJIJJLI(i4, iArr);
            int i6 = this.g[1];
            consumed[1] = consumed[1] + i6;
            dispatchNestedScroll(0, i6, 0, i4 - i6, null, i5, consumed);
            if (i4 < 0 && i5 == 0) {
                LJJIFFI(1);
            }
        }
    }
}
