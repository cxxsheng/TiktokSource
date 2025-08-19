package com.bytedance.android.shopping.mall.homepage.pendant.anchor;

import X.AbstractC582470MmA;
import X.C0N25;
import X.C0N3M;
import X.C2131308Gm;
import X.C591550N1y;
import X.InterfaceC582810Mmi;
import X.ViewTreeObserverOnScrollChangedListenerC591530N1w;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant;
import com.bytedance.android.shopping.mall.settings.MallSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class AnchorPendant extends RecyclerView.OnScrollListener implements InterfaceC582810Mmi {
    public static final Lazy<Boolean> u = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(315));
    public final ViewGroup a;
    public final View b;
    public final ConstraintLayout c;
    public final View d;
    public final View e;
    public final C0N25 f;
    public final C591550N1y g;
    public final AbstractC582470MmA h;
    public final Function0<Integer> i;
    public boolean j;
    public final View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public int f7190m;
    public int n;
    public final ViewTreeObserverOnScrollChangedListenerC591530N1w o;
    public final Lazy p;
    public final String q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7191t;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema = ");
        sb.append(this.g.LIZ);
        return StringBuilderCache.release(sb);
    }

    public final void LLJJJIL() {
        int measuredHeight;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.d, iArr);
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.b, iArr2);
        int i = iArr[0] - iArr2[0];
        int i2 = iArr[1] - iArr2[1];
        View view = this.k;
        int measuredWidth = this.d.getMeasuredWidth();
        if (i2 < 0) {
            measuredHeight = RangesKt___RangesKt.coerceAtLeast(this.d.getMeasuredHeight() + i2, 1);
        } else {
            measuredHeight = this.d.getMeasuredHeight();
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(measuredWidth, measuredHeight);
        layoutParams.leftToLeft = 0;
        layoutParams.topToTop = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final String LLJJIJIL() {
        boolean z;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int top;
        RecyclerView recyclerView;
        AbstractC582470MmA abstractC582470MmA;
        AbstractC582470MmA abstractC582470MmA2;
        if (!this.r && !this.s) {
            Lazy<Boolean> lazy = u;
            if (lazy.getValue().booleanValue() && (abstractC582470MmA2 = this.h) != null && !abstractC582470MmA2.LIZ()) {
                return this.q;
            }
            if (lazy.getValue().booleanValue() && (abstractC582470MmA = this.h) != null && abstractC582470MmA.LIZ()) {
                View view = this.b;
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                if (rect.width() <= 0 && rect.height() <= 0) {
                    ((Handler) this.f7191t.getValue()).postDelayed(new Runnable() { // from class: X.0N23
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LLJJIJIL();
                        }
                    }, 350L);
                    return this.q;
                }
            }
            if (!this.g.LIZLLL) {
                View viewLIZ = C0N3M.LIZ(this.a, AFLambdaS358S0000000_6.get$arr$(258));
                this.l = viewLIZ;
                if ((viewLIZ instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLIZ) != null) {
                    recyclerView.addOnScrollListener(this);
                }
                View view2 = this.l;
                if (view2 instanceof RecyclerView) {
                    top = this.f7190m - this.n;
                } else if (view2 != null) {
                    top = view2.getTop();
                } else {
                    top = 0;
                }
                this.f7190m = top;
            }
            ViewParent parent = this.k.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.k);
            }
            LLJJJIL();
            this.c.addView(this.k);
            View view3 = this.e;
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(C2131308Gm.LIZ(this.f.LIZ), C2131308Gm.LIZ(this.f.LIZIZ));
            String str = this.f.LIZJ;
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        layoutParams.topToBottom = this.k.getId();
                        break;
                    }
                    break;
                case 115029:
                    if (str.equals("top")) {
                        layoutParams.bottomToTop = this.k.getId();
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        layoutParams.rightToLeft = this.k.getId();
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        layoutParams.leftToRight = this.k.getId();
                        break;
                    }
                    break;
            }
            if (!Intrinsics.areEqual(this.f.LIZJ, "left") && !Intrinsics.areEqual(this.f.LIZJ, "right")) {
                z = false;
            } else {
                z = true;
            }
            String str2 = this.f.LIZLLL;
            if (Intrinsics.areEqual(str2, "start")) {
                if (z) {
                    layoutParams.topToTop = this.k.getId();
                } else {
                    layoutParams.leftToLeft = this.k.getId();
                }
            } else if (Intrinsics.areEqual(str2, "end")) {
                if (z) {
                    layoutParams.bottomToBottom = this.k.getId();
                } else {
                    layoutParams.rightToRight = this.k.getId();
                }
            } else if (z) {
                layoutParams.topToTop = this.k.getId();
                layoutParams.bottomToBottom = this.k.getId();
            } else {
                layoutParams.leftToLeft = this.k.getId();
                layoutParams.rightToRight = this.k.getId();
            }
            Number[] numberArr = this.f.LJ;
            layoutParams.setMargins(C2131308Gm.LIZIZ(numberArr[0]), C2131308Gm.LIZIZ(numberArr[1]), C2131308Gm.LIZIZ(numberArr[2]), C2131308Gm.LIZIZ(numberArr[3]));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
            ViewParent parent2 = this.e.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.e);
            }
            this.c.addView(this.e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(this.d.getViewTreeObserver(), this.o);
            if (MallSettings.LIZ()) {
                this.d.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) this.p.getValue());
            }
            this.r = true;
            AbstractC582470MmA abstractC582470MmA3 = this.h;
            if (abstractC582470MmA3 != null) {
                ((ArrayList) abstractC582470MmA3.LIZ).remove(this);
            }
            return this.q;
        }
        return this.q;
    }

    @Override // X.InterfaceC582810Mmi
    public final void LJIILJJIL(boolean z) {
        if (!this.s && !this.r && z) {
            ((Handler) this.f7191t.getValue()).postDelayed(new Runnable() { // from class: X.0N1z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC582470MmA abstractC582470MmA = this.a.h;
                    if (abstractC582470MmA != null && abstractC582470MmA.LIZ()) {
                        View view = this.a.b;
                        Rect rect = new Rect();
                        view.getGlobalVisibleRect(rect);
                        if (rect.width() > 0 || rect.height() > 0) {
                            this.a.LLJJIJIL();
                            return;
                        }
                    }
                    AbstractC582470MmA abstractC582470MmA2 = this.a.h;
                    if (abstractC582470MmA2 == null || !abstractC582470MmA2.LIZ()) {
                        return;
                    }
                    Handler handler = (Handler) this.a.f7191t.getValue();
                    final AnchorPendant anchorPendant = this.a;
                    handler.postDelayed(new Runnable() { // from class: X.0N22
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnchorPendant anchorPendant2 = anchorPendant;
                            anchorPendant2.LJIILJJIL(anchorPendant2.h.LIZ());
                        }
                    }, 350L);
                }
            }, 350L);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        this.n += i2;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0N1w] */
    public AnchorPendant(ViewGroup rootView, View pendantContainer, ConstraintLayout internalPendantContainer, View anchor, View pendant, C0N25 layout, C591550N1y extra, AbstractC582470MmA abstractC582470MmA, Function0<Integer> instantTopBoundaryGetter) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pendantContainer, "pendantContainer");
        Intrinsics.checkNotNullParameter(internalPendantContainer, "internalPendantContainer");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(instantTopBoundaryGetter, "instantTopBoundaryGetter");
        this.a = rootView;
        this.b = pendantContainer;
        this.c = internalPendantContainer;
        this.d = anchor;
        this.e = pendant;
        this.f = layout;
        this.g = extra;
        this.h = abstractC582470MmA;
        this.i = instantTopBoundaryGetter;
        this.j = true;
        View view = new View(internalPendantContainer.getContext());
        view.setId(view.hashCode());
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant.<init>()");
        this.k = view;
        this.o = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0N1w
            /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onScrollChanged() {
                /*
                    r11 = this;
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r3 = r11.a
                    X.0N1y r0 = r3.g
                    boolean r0 = r0.LIZLLL
                    if (r0 == 0) goto L9
                    return
                L9:
                    android.view.View r1 = r3.l
                    boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
                    r5 = 0
                    if (r0 == 0) goto L93
                    int r2 = r3.f7190m
                    int r0 = r3.n
                    int r2 = r2 - r0
                L15:
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r1 = r11.a
                    int r0 = r1.f7190m
                    int r2 = r2 - r0
                    android.view.View r1 = r1.e
                    float r0 = (float) r2
                    r1.setTranslationY(r0)
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r0 = r11.a
                    android.view.View r0 = r0.e
                    float r1 = r0.getY()
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r0 = r11.a
                    kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r0.i
                    java.lang.Object r0 = r0.invoke()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    float r0 = (float) r0
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 <= 0) goto L91
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r0 = r11.a
                    android.view.View r0 = r0.e
                    float r2 = r0.getY()
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r0 = r11.a
                    android.view.View r0 = r0.e
                    android.view.ViewParent r1 = r0.getParent()
                    boolean r0 = r1 instanceof android.view.View
                    if (r0 == 0) goto L8d
                    android.view.View r1 = (android.view.View) r1
                    if (r1 == 0) goto L8d
                    int r0 = r1.getMeasuredHeight()
                L57:
                    float r0 = (float) r0
                    int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                    if (r0 >= 0) goto L91
                    r2 = 1
                L5d:
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r1 = r11.a
                    boolean r0 = r1.j
                    if (r2 == r0) goto L8c
                    X.0N1y r0 = r1.g
                    X.0N20 r0 = r0.LIZIZ
                    com.bytedance.android.ec.hybrid.card.api.IECLynxCard r1 = r0.LIZIZ
                    boolean r0 = r1 instanceof com.bytedance.android.ec.hybrid.card.impl.ECLynxCard
                    if (r0 == 0) goto L7e
                    com.bytedance.android.ec.hybrid.card.impl.ECLynxCard r1 = (com.bytedance.android.ec.hybrid.card.impl.ECLynxCard) r1
                    if (r1 == 0) goto L7e
                    java.lang.String r3 = "list"
                    java.lang.String r4 = ""
                    r10 = 248(0xf8, float:3.48E-43)
                    r6 = r5
                    r7 = r5
                    r8 = r5
                    r9 = r5
                    com.bytedance.android.ec.hybrid.card.impl.ECLynxCard.LJII(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                L7e:
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r0 = r11.a
                    android.view.View r0 = r0.e
                    if (r2 != 0) goto L85
                    r5 = 4
                L85:
                    r0.setVisibility(r5)
                    com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r0 = r11.a
                    r0.j = r2
                L8c:
                    return
                L8d:
                    r0 = 2147483647(0x7fffffff, float:NaN)
                    goto L57
                L91:
                    r2 = 0
                    goto L5d
                L93:
                    if (r1 == 0) goto L9b
                    int r2 = r1.getTop()
                    goto L15
                L9b:
                    r2 = 0
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnScrollChangedListenerC591530N1w.onScrollChanged():void");
            }
        };
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 331));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.q = string;
        this.f7191t = LazyKt__LazyJVMKt.lazy((AnchorPendant$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AnchorPendant$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        if (abstractC582470MmA != null) {
            ((ArrayList) abstractC582470MmA.LIZ).add(this);
        }
    }
}
