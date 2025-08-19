package com.bytedance.android.livesdk.overscroll;

import X.C1621630sBy;
import X.C1EYC;
import X.C1IH9;
import X.C1IHD;
import X.C1IHW;
import X.C1IHX;
import X.C1IHY;
import X.C1IHZ;
import X.C2384791IHa;
import X.C2384831IHe;
import X.C2384841IHf;
import X.C2384851IHg;
import X.C2384861IHh;
import X.C2384871IHi;
import X.C2384881IHj;
import X.C274850AjA;
import X.InterfaceC2384821IHd;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase;
import com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public abstract class OverScrollBounceEffectDecoratorBase implements IOverScrollDecor, View.OnTouchListener {
    public static final float B = C1621630sBy.LIZJ(60.0f);
    public static final float C = C1621630sBy.LIZJ(60.0f);
    public static final float D = C1621630sBy.LIZJ(180.0f);
    public final View A;
    public final IOverScrollDecoratorAdapter b;
    public final C2384791IHa c;
    public final C1IHZ d;
    public final C1IHW e;
    public final C1IHY f;
    public final C1IHX g;
    public InterfaceC2384821IHd h;
    public InterfaceC2384821IHd i;
    public final boolean j;
    public float q;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f6885t;
    public float u;
    public boolean v;
    public VelocityTracker w;
    public boolean x;
    public final C2384841IHf y;
    public final View z;
    public final C2384831IHe a = new C2384831IHe();
    public boolean k = false;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public IOverScrollStateListener f6884m = new C2384861IHh();
    public IOverScrollUpdateListener n = new C2384851IHg();
    public IOverScrollRefreshListener o = new C2384881IHj();
    public IOverScrollLoadMoreListener p = new C2384871IHi();

    public abstract C1IHD LIZJ();

    public abstract C1IH9 LIZLLL();

    public abstract void LJI(float f, View view);

    public abstract void LJII(View view, float f, MotionEvent motionEvent);

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final View getFooterView() {
        return this.A;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final View getHeaderView() {
        return this.z;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final boolean getLoadingEnable() {
        return this.l;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final IOverScrollDecoratorAdapter getOverScrollDecoratorAdapter() {
        return this.b;
    }

    public final View LJ() {
        return this.b.getView();
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final boolean getAutoSlide() {
        InterfaceC2384821IHd interfaceC2384821IHd = this.i;
        C1IHX c1ihx = this.g;
        if (interfaceC2384821IHd == c1ihx && c1ihx.b) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final boolean getLoading() {
        if (this.h == this.g) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final boolean getRefreshing() {
        if (this.h == this.f) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJ(), this);
        LJ().setOverScrollMode(2);
        if (LJ() instanceof LiveVerticalViewPager) {
            LiveVerticalViewPager liveVerticalViewPager = (LiveVerticalViewPager) LJ();
            C2384841IHf c2384841IHf = this.y;
            if (c2384841IHf != null) {
                liveVerticalViewPager.z4.add(c2384841IHf);
            } else {
                liveVerticalViewPager.getClass();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void setDefaultHeaderEnable(boolean z) {
        this.r = z;
    }

    public final void LJFF(InterfaceC2384821IHd interfaceC2384821IHd) {
        InterfaceC2384821IHd interfaceC2384821IHd2 = this.h;
        this.h = interfaceC2384821IHd;
        interfaceC2384821IHd.LIZLLL(interfaceC2384821IHd2);
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void setOverScrollLoadMoreListener(IOverScrollLoadMoreListener iOverScrollLoadMoreListener) {
        if (iOverScrollLoadMoreListener == null) {
            iOverScrollLoadMoreListener = new C2384871IHi();
        }
        this.p = iOverScrollLoadMoreListener;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void setOverScrollRefreshListener(IOverScrollRefreshListener iOverScrollRefreshListener) {
        if (iOverScrollRefreshListener == null) {
            iOverScrollRefreshListener = new C2384881IHj();
        }
        this.o = iOverScrollRefreshListener;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void setOverScrollStateListener(IOverScrollStateListener iOverScrollStateListener) {
        if (iOverScrollStateListener == null) {
            iOverScrollStateListener = new C2384861IHh();
        }
        this.f6884m = iOverScrollStateListener;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void setOverScrollUpdateListener(IOverScrollUpdateListener iOverScrollUpdateListener) {
        if (iOverScrollUpdateListener == null) {
            iOverScrollUpdateListener = new C2384851IHg();
        }
        this.n = iOverScrollUpdateListener;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void setRefreshEnable(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRefreshEnable: ");
        sb.append(z);
        ALogger.i("OverScrollDecor", StringBuilderCache.release(sb));
        this.x = z;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final boolean setLoading(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLoading: ");
        sb.append(z);
        sb.append(", currentState: ");
        sb.append(this.h);
        ALogger.i("OverScrollDecor", StringBuilderCache.release(sb));
        InterfaceC2384821IHd interfaceC2384821IHd = this.h;
        C1IHX c1ihx = this.g;
        if (interfaceC2384821IHd == c1ihx && !z) {
            this.i = this.c;
            c1ihx.LJII();
            return true;
        }
        if (interfaceC2384821IHd == this.c && z) {
            LJFF(c1ihx);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void setRefreshing(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRefreshing: ");
        sb.append(z);
        sb.append(", currentState: ");
        sb.append(this.h);
        ALogger.i("OverScrollDecor", StringBuilderCache.release(sb));
        InterfaceC2384821IHd interfaceC2384821IHd = this.h;
        C1IHY c1ihy = this.f;
        if (interfaceC2384821IHd == c1ihy && !z) {
            c1ihy.LJII();
        } else {
            if (interfaceC2384821IHd != this.c || !z) {
                return;
            }
            LJFF(c1ihy);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1IHf] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1IHa, X.1IHd] */
    public OverScrollBounceEffectDecoratorBase(IOverScrollDecoratorAdapter iOverScrollDecoratorAdapter) {
        this.j = false;
        float f = C;
        this.s = f;
        this.f6885t = f;
        this.u = D;
        this.v = false;
        this.w = null;
        this.y = new C1EYC() { // from class: X.1IHf
            @Override // X.C1EYC
            public final void LIZ(MotionEvent motionEvent) {
                this.LIZ.h.LJ();
            }
        };
        this.b = iOverScrollDecoratorAdapter;
        this.e = new C1IHW(this);
        this.d = new C1IHZ(this);
        ?? r1 = new InterfaceC2384821IHd() { // from class: X.1IHa
            public final C1IH9 a;

            @Override // X.InterfaceC2384821IHd
            public final int LIZIZ() {
                return 0;
            }

            @Override // X.InterfaceC2384821IHd
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC2384821IHd
            public final boolean LJFF(float f2) {
                return false;
            }

            {
                this.a = this.b.LIZLLL();
            }

            @Override // X.InterfaceC2384821IHd
            public final void LIZLLL(InterfaceC2384821IHd interfaceC2384821IHd) {
                OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.b;
                overScrollBounceEffectDecoratorBase.f6884m.onOverScrollStateChange(overScrollBounceEffectDecoratorBase, interfaceC2384821IHd.LIZIZ(), 0);
                this.b.k = false;
            }

            @Override // X.InterfaceC2384821IHd
            public final boolean LIZ(MotionEvent motionEvent) {
                if (!this.a.LIZ(motionEvent, this.b.b.getView())) {
                    return false;
                }
                if ((!this.b.b.LIZIZ() || !this.a.LIZJ) && (!this.b.b.LIZ() || this.a.LIZJ)) {
                    return false;
                }
                OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.b;
                if (overScrollBounceEffectDecoratorBase.r && overScrollBounceEffectDecoratorBase.z == null) {
                    if (this.a.LIZJ) {
                        if (overScrollBounceEffectDecoratorBase.LJ().getOverScrollMode() != 0) {
                            this.b.LJ().setOverScrollMode(0);
                        }
                        return false;
                    }
                    if (overScrollBounceEffectDecoratorBase.LJ().getOverScrollMode() != 2) {
                        this.b.LJ().setOverScrollMode(2);
                    }
                }
                this.b.a.LIZ = motionEvent.getPointerId(0);
                OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.b;
                C2384831IHe c2384831IHe = overScrollBounceEffectDecoratorBase2.a;
                C1IH9 c1ih9 = this.a;
                c2384831IHe.LIZIZ = c1ih9.LIZ;
                c2384831IHe.LIZJ = c1ih9.LIZJ;
                overScrollBounceEffectDecoratorBase2.LJFF(overScrollBounceEffectDecoratorBase2.d);
                this.b.d.LIZ(motionEvent);
                return true;
            }
        };
        this.c = r1;
        this.f = new C1IHY(this);
        this.g = new C1IHX(this);
        this.h = r1;
        this.j = false;
        LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void setLoadingEnable(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLoadingEnable: hasMore = ");
        sb.append(z);
        ALogger.i("OverScrollDecor", StringBuilderCache.release(sb));
        this.l = z;
        View footerView = getFooterView();
        if (footerView instanceof OverScrollFooterView) {
            OverScrollFooterView overScrollFooterView = (OverScrollFooterView) footerView;
            overScrollFooterView.e = z;
            if (z) {
                LinearLayout linearLayout = overScrollFooterView.a;
                if (linearLayout != null) {
                    UtilityKotlinExtentionsKt.LJIL(linearLayout);
                }
                TextView textView = overScrollFooterView.c;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView);
                    return;
                }
                return;
            }
            TextView textView2 = overScrollFooterView.c;
            if (textView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView2);
            }
            LinearLayout linearLayout2 = overScrollFooterView.a;
            if (linearLayout2 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(linearLayout2);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        float yVelocity;
        if (this.w == null) {
            this.w = VelocityTracker.obtain();
        }
        this.w.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return false;
                }
            } else {
                return this.h.LIZ(motionEvent);
            }
        }
        VelocityTracker velocityTracker = this.w;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            yVelocity = this.w.getYVelocity();
            this.w.recycle();
            this.w = null;
        } else {
            yVelocity = 0.0f;
        }
        return this.h.LJFF(yVelocity);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1IHf] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1IHa, X.1IHd] */
    public OverScrollBounceEffectDecoratorBase(C274850AjA c274850AjA, View view, View view2) {
        this.j = false;
        float f = C;
        this.s = f;
        this.f6885t = f;
        this.u = D;
        this.v = false;
        this.w = null;
        this.y = new C1EYC() { // from class: X.1IHf
            @Override // X.C1EYC
            public final void LIZ(MotionEvent motionEvent) {
                this.LIZ.h.LJ();
            }
        };
        this.b = c274850AjA;
        this.z = view;
        this.A = view2;
        this.e = new C1IHW(this);
        this.d = new C1IHZ(this);
        ?? r1 = new InterfaceC2384821IHd() { // from class: X.1IHa
            public final C1IH9 a;

            @Override // X.InterfaceC2384821IHd
            public final int LIZIZ() {
                return 0;
            }

            @Override // X.InterfaceC2384821IHd
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC2384821IHd
            public final boolean LJFF(float f2) {
                return false;
            }

            {
                this.a = this.b.LIZLLL();
            }

            @Override // X.InterfaceC2384821IHd
            public final void LIZLLL(InterfaceC2384821IHd interfaceC2384821IHd) {
                OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.b;
                overScrollBounceEffectDecoratorBase.f6884m.onOverScrollStateChange(overScrollBounceEffectDecoratorBase, interfaceC2384821IHd.LIZIZ(), 0);
                this.b.k = false;
            }

            @Override // X.InterfaceC2384821IHd
            public final boolean LIZ(MotionEvent motionEvent) {
                if (!this.a.LIZ(motionEvent, this.b.b.getView())) {
                    return false;
                }
                if ((!this.b.b.LIZIZ() || !this.a.LIZJ) && (!this.b.b.LIZ() || this.a.LIZJ)) {
                    return false;
                }
                OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.b;
                if (overScrollBounceEffectDecoratorBase.r && overScrollBounceEffectDecoratorBase.z == null) {
                    if (this.a.LIZJ) {
                        if (overScrollBounceEffectDecoratorBase.LJ().getOverScrollMode() != 0) {
                            this.b.LJ().setOverScrollMode(0);
                        }
                        return false;
                    }
                    if (overScrollBounceEffectDecoratorBase.LJ().getOverScrollMode() != 2) {
                        this.b.LJ().setOverScrollMode(2);
                    }
                }
                this.b.a.LIZ = motionEvent.getPointerId(0);
                OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.b;
                C2384831IHe c2384831IHe = overScrollBounceEffectDecoratorBase2.a;
                C1IH9 c1ih9 = this.a;
                c2384831IHe.LIZIZ = c1ih9.LIZ;
                c2384831IHe.LIZJ = c1ih9.LIZJ;
                overScrollBounceEffectDecoratorBase2.LJFF(overScrollBounceEffectDecoratorBase2.d);
                this.b.d.LIZ(motionEvent);
                return true;
            }
        };
        this.c = r1;
        this.f = new C1IHY(this);
        this.g = new C1IHX(this);
        this.h = r1;
        this.j = true;
        LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.overscroll.IOverScrollDecor
    public final void LIZ(float f, float f2, float f3, boolean z) {
        this.v = z;
        this.s = C1621630sBy.LIZJ(f);
        this.f6885t = C1621630sBy.LIZJ(f2);
        this.u = C1621630sBy.LIZJ(f3);
    }
}
