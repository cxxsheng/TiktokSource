package com.scwang.smartrefresh.layout;

import X.C0O8B;
import X.C0O8M;
import X.C0XNL;
import X.C2287531EYy;
import X.C2287541EYz;
import X.C2287631EZi;
import X.C2287791EZy;
import X.C2287831Ea2;
import X.C618820O8v;
import X.C818160VwR;
import X.InterfaceC2287771EZw;
import X.InterfaceC2287811Ea0;
import X.InterfaceC2287851Ea4;
import X.InterfaceC2287861Ea5;
import X.InterfaceC2287871Ea6;
import X.InterfaceC2287881Ea7;
import X.InterfaceC564930Lyy;
import X.InterpolatorC2287511EYw;
import X.RunnableC2287661EZl;
import X.RunnableC2287671EZm;
import X.RunnableC2287691EZo;
import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class SmartRefreshLayout extends ViewGroup implements RefreshLayout, NestedScrollingParent {
    public static final ViewGroup.MarginLayoutParams V3 = new ViewGroup.MarginLayoutParams(-1, -1);
    public boolean A;
    public boolean B;
    public final boolean C;
    public C2287791EZy C1;
    public RefreshState C2;
    public boolean C3;
    public final boolean D;
    public final boolean E;
    public boolean F;
    public boolean G;
    public RefreshState G2;
    public MotionEvent G3;
    public final boolean H;
    public OnRefreshListener H0;
    public int H1;
    public long H2;
    public Runnable H3;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f8325J;
    public boolean K;
    public final boolean L;
    public OnLoadMoreListener L0;
    public final int L1;
    public final boolean M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f8326O;
    public boolean P;
    public InterfaceC2287811Ea0 P0;
    public float P1;
    public int P2;
    public ValueAnimator P3;
    public boolean Q;
    public final boolean R;
    public boolean S;
    public boolean T;
    public final float T1;
    public int T2;
    public boolean U;
    public final boolean V;
    public int V0;
    public float V1;
    public boolean V2;
    public boolean W;
    public final int a;
    public int b;
    public boolean b1;
    public final float b2;
    public int c;
    public int d;
    public final int e;
    public int f;
    public final int g;
    public final int[] g1;
    public InterfaceC564930Lyy g2;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public char f8327m;
    public boolean n;
    public boolean o;
    public boolean o3;
    public final int p;
    public final NestedScrollingChildHelper p1;
    public InterfaceC2287851Ea4 p2;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f8328t;
    public final int u;
    public final NestedScrollingParentHelper u1;
    public C2287531EYy u2;
    public int v;
    public int v1;
    public Paint v2;
    public final Scroller w;
    public final VelocityTracker x;
    public C2287791EZy x1;
    public TransmitHandler x2;
    public final InterpolatorC2287511EYw y;
    public int y1;
    public final C2287631EZi y2;
    public final int[] z;

    public SmartRefreshLayout() {
        throw null;
    }

    public static void setDefaultRefreshFooterCreator(InterfaceC2287861Ea5 interfaceC2287861Ea5) {
    }

    public static void setDefaultRefreshHeaderCreator(InterfaceC2287871Ea6 interfaceC2287871Ea6) {
    }

    public static void setDefaultRefreshInitializer(InterfaceC2287881Ea7 interfaceC2287881Ea7) {
    }

    @Override // com.scwang.smartrefresh.layout.api.RefreshLayout
    public ViewGroup getLayout() {
        return this;
    }

    public RefreshState getState() {
        return this.C2;
    }

    @Override // com.scwang.smartrefresh.layout.api.RefreshLayout
    public RefreshLayout finishLoadMore() {
        LJIILJJIL(true);
        return this;
    }

    public RefreshLayout finishRefresh() {
        finishRefresh(true);
        return this;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.u1.getNestedScrollAxes();
    }

    public InterfaceC2287851Ea4 getRefreshFooter() {
        InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
        if (!(interfaceC2287851Ea4 instanceof InterfaceC2287851Ea4)) {
            return null;
        }
        return interfaceC2287851Ea4;
    }

    public InterfaceC564930Lyy getRefreshHeader() {
        InterfaceC564930Lyy interfaceC564930Lyy = this.g2;
        if (!(interfaceC564930Lyy instanceof InterfaceC564930Lyy)) {
            return null;
        }
        return interfaceC564930Lyy;
    }

    public RefreshLayout resetNoMoreData() {
        LJJI(false);
        return this;
    }

    public RefreshLayout finishLoadMoreWithNoMoreData() {
        LJIILIIL(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.H2))), 300) << 16, true, true);
        return this;
    }

    public RefreshLayout finishRefreshWithNoMoreData() {
        LJIILL(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.H2))), 300) << 16, Boolean.TRUE, true);
        return this;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        if (this.P) {
            if (this.f8325J || this.A || this.B) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIIJ() {
        int i;
        if (this.V2) {
            i = 0;
        } else {
            i = 400;
        }
        int i2 = this.f;
        float f = (this.P1 / 2.0f) + 0.5f;
        int i3 = this.v1;
        float f2 = f * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return LJIIJJI(f2 / i3, i, i2, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V2 = false;
        this.y2.LIZIZ(0, true);
        LJIJJ(RefreshState.None);
        TransmitHandler transmitHandler = this.x2;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.U = true;
        this.H3 = null;
        ValueAnimator valueAnimator = this.P3;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.P3.removeAllUpdateListeners();
            this.P3.cancel();
            this.P3 = null;
        }
        this.o3 = false;
    }

    @Override // android.view.View
    public final void computeScroll() {
        final float currVelocity;
        RefreshState refreshState;
        this.w.getCurrY();
        if (this.w.computeScrollOffset()) {
            int finalY = this.w.getFinalY();
            if (finalY >= 0 ? finalY <= 0 || ((!this.B && !this.f8325J) || !this.u2.LIZ()) : (!this.A && !this.f8325J) || !this.u2.LIZIZ()) {
                this.C3 = true;
                invalidate();
                return;
            }
            if (this.C3) {
                if (finalY > 0) {
                    currVelocity = -this.w.getCurrVelocity();
                } else {
                    currVelocity = this.w.getCurrVelocity();
                }
                if (this.P3 == null) {
                    if (currVelocity > 0.0f && ((refreshState = this.C2) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                        final int i = this.v1;
                        this.H3 = new Runnable(currVelocity, i) { // from class: X.1EZn
                            public CallbackRunnable _d_p;
                            public int a;
                            public final int b;
                            public long c = AnimationUtils.currentAnimationTimeMillis();
                            public float d;
                            public float e;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SmartRefreshLayout smartRefreshLayout = this.f;
                                if (smartRefreshLayout.H3 == this && !smartRefreshLayout.C2.isFinishing) {
                                    if (Math.abs(smartRefreshLayout.b) >= Math.abs(this.b)) {
                                        if (this.b != 0) {
                                            double d = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d * Math.pow(0.44999998807907104d, r0 * 2));
                                        } else {
                                            double d2 = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d2 * Math.pow(0.8500000238418579d, r0 * 2));
                                        }
                                    } else {
                                        double d3 = this.e;
                                        this.a = this.a + 1;
                                        this.e = (float) (d3 * Math.pow(0.949999988079071d, r0 * 2));
                                    }
                                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                    float f = this.e * (((jCurrentAnimationTimeMillis - this.c) * 1.0f) / 1000.0f);
                                    if (Math.abs(f) >= 1.0f) {
                                        this.c = jCurrentAnimationTimeMillis;
                                        float f2 = this.d + f;
                                        this.d = f2;
                                        this.f.LJIJI(f2);
                                        this.f.x2.postDelayed(this, 10);
                                        return;
                                    }
                                    SmartRefreshLayout smartRefreshLayout2 = this.f;
                                    RefreshState refreshState2 = smartRefreshLayout2.G2;
                                    if (refreshState2.isDragging) {
                                        if (refreshState2.isHeader) {
                                            smartRefreshLayout2.y2.LIZJ(RefreshState.PullDownCanceled);
                                        } else if (refreshState2.isFooter) {
                                            smartRefreshLayout2.y2.LIZJ(RefreshState.PullUpCanceled);
                                        }
                                    }
                                    SmartRefreshLayout smartRefreshLayout3 = this.f;
                                    smartRefreshLayout3.H3 = null;
                                    if (Math.abs(smartRefreshLayout3.b) < Math.abs(this.b)) {
                                        return;
                                    }
                                    int iMin = Math.min(Math.max((int) (Math.abs(this.f.b - this.b) / InterpolatorC2287511EYw.LIZIZ), 30), 100) * 10;
                                    SmartRefreshLayout smartRefreshLayout4 = this.f;
                                    smartRefreshLayout4.LJIIIZ(this.b, 0, iMin, smartRefreshLayout4.y);
                                }
                            }

                            {
                                this.e = currVelocity;
                                this.b = i;
                                this.f.x2.postDelayed(this, 10);
                                if (currVelocity > 0.0f) {
                                    this.f.y2.LIZJ(RefreshState.PullDownToRefresh);
                                } else {
                                    this.f.y2.LIZJ(RefreshState.PullUpToLoad);
                                }
                            }
                        };
                    } else if (currVelocity < 0.0f && (this.C2 == RefreshState.Loading || ((this.G && this.S && this.T && LJIIZILJ(this.B)) || (this.K && !this.S && LJIIZILJ(this.B) && this.C2 != RefreshState.Refreshing)))) {
                        final int i2 = -this.y1;
                        this.H3 = new Runnable(currVelocity, i2) { // from class: X.1EZn
                            public CallbackRunnable _d_p;
                            public int a;
                            public final int b;
                            public long c = AnimationUtils.currentAnimationTimeMillis();
                            public float d;
                            public float e;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SmartRefreshLayout smartRefreshLayout = this.f;
                                if (smartRefreshLayout.H3 == this && !smartRefreshLayout.C2.isFinishing) {
                                    if (Math.abs(smartRefreshLayout.b) >= Math.abs(this.b)) {
                                        if (this.b != 0) {
                                            double d = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d * Math.pow(0.44999998807907104d, r0 * 2));
                                        } else {
                                            double d2 = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d2 * Math.pow(0.8500000238418579d, r0 * 2));
                                        }
                                    } else {
                                        double d3 = this.e;
                                        this.a = this.a + 1;
                                        this.e = (float) (d3 * Math.pow(0.949999988079071d, r0 * 2));
                                    }
                                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                    float f = this.e * (((jCurrentAnimationTimeMillis - this.c) * 1.0f) / 1000.0f);
                                    if (Math.abs(f) >= 1.0f) {
                                        this.c = jCurrentAnimationTimeMillis;
                                        float f2 = this.d + f;
                                        this.d = f2;
                                        this.f.LJIJI(f2);
                                        this.f.x2.postDelayed(this, 10);
                                        return;
                                    }
                                    SmartRefreshLayout smartRefreshLayout2 = this.f;
                                    RefreshState refreshState2 = smartRefreshLayout2.G2;
                                    if (refreshState2.isDragging) {
                                        if (refreshState2.isHeader) {
                                            smartRefreshLayout2.y2.LIZJ(RefreshState.PullDownCanceled);
                                        } else if (refreshState2.isFooter) {
                                            smartRefreshLayout2.y2.LIZJ(RefreshState.PullUpCanceled);
                                        }
                                    }
                                    SmartRefreshLayout smartRefreshLayout3 = this.f;
                                    smartRefreshLayout3.H3 = null;
                                    if (Math.abs(smartRefreshLayout3.b) < Math.abs(this.b)) {
                                        return;
                                    }
                                    int iMin = Math.min(Math.max((int) (Math.abs(this.f.b - this.b) / InterpolatorC2287511EYw.LIZIZ), 30), 100) * 10;
                                    SmartRefreshLayout smartRefreshLayout4 = this.f;
                                    smartRefreshLayout4.LJIIIZ(this.b, 0, iMin, smartRefreshLayout4.y);
                                }
                            }

                            {
                                this.e = currVelocity;
                                this.b = i2;
                                this.f.x2.postDelayed(this, 10);
                                if (currVelocity > 0.0f) {
                                    this.f.y2.LIZJ(RefreshState.PullDownToRefresh);
                                } else {
                                    this.f.y2.LIZJ(RefreshState.PullUpToLoad);
                                }
                            }
                        };
                    } else if (this.b == 0 && this.I) {
                        final int i3 = 0;
                        this.H3 = new Runnable(currVelocity, i3) { // from class: X.1EZn
                            public CallbackRunnable _d_p;
                            public int a;
                            public final int b;
                            public long c = AnimationUtils.currentAnimationTimeMillis();
                            public float d;
                            public float e;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SmartRefreshLayout smartRefreshLayout = this.f;
                                if (smartRefreshLayout.H3 == this && !smartRefreshLayout.C2.isFinishing) {
                                    if (Math.abs(smartRefreshLayout.b) >= Math.abs(this.b)) {
                                        if (this.b != 0) {
                                            double d = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d * Math.pow(0.44999998807907104d, r0 * 2));
                                        } else {
                                            double d2 = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d2 * Math.pow(0.8500000238418579d, r0 * 2));
                                        }
                                    } else {
                                        double d3 = this.e;
                                        this.a = this.a + 1;
                                        this.e = (float) (d3 * Math.pow(0.949999988079071d, r0 * 2));
                                    }
                                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                    float f = this.e * (((jCurrentAnimationTimeMillis - this.c) * 1.0f) / 1000.0f);
                                    if (Math.abs(f) >= 1.0f) {
                                        this.c = jCurrentAnimationTimeMillis;
                                        float f2 = this.d + f;
                                        this.d = f2;
                                        this.f.LJIJI(f2);
                                        this.f.x2.postDelayed(this, 10);
                                        return;
                                    }
                                    SmartRefreshLayout smartRefreshLayout2 = this.f;
                                    RefreshState refreshState2 = smartRefreshLayout2.G2;
                                    if (refreshState2.isDragging) {
                                        if (refreshState2.isHeader) {
                                            smartRefreshLayout2.y2.LIZJ(RefreshState.PullDownCanceled);
                                        } else if (refreshState2.isFooter) {
                                            smartRefreshLayout2.y2.LIZJ(RefreshState.PullUpCanceled);
                                        }
                                    }
                                    SmartRefreshLayout smartRefreshLayout3 = this.f;
                                    smartRefreshLayout3.H3 = null;
                                    if (Math.abs(smartRefreshLayout3.b) < Math.abs(this.b)) {
                                        return;
                                    }
                                    int iMin = Math.min(Math.max((int) (Math.abs(this.f.b - this.b) / InterpolatorC2287511EYw.LIZIZ), 30), 100) * 10;
                                    SmartRefreshLayout smartRefreshLayout4 = this.f;
                                    smartRefreshLayout4.LJIIIZ(this.b, 0, iMin, smartRefreshLayout4.y);
                                }
                            }

                            {
                                this.e = currVelocity;
                                this.b = i3;
                                this.f.x2.postDelayed(this, 10);
                                if (currVelocity > 0.0f) {
                                    this.f.y2.LIZJ(RefreshState.PullDownToRefresh);
                                } else {
                                    this.f.y2.LIZJ(RefreshState.PullUpToLoad);
                                }
                            }
                        };
                    }
                }
            }
            this.w.forceFinished(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFinishInflate() {
        /*
            r10 = this;
            super.onFinishInflate()
            int r6 = super.getChildCount()
            r9 = 3
            if (r6 > r9) goto L9a
            r5 = -1
            r8 = -1
            r7 = 0
            r3 = 0
        Le:
            r2 = 1
            r4 = 2
            if (r7 >= r6) goto L32
            android.view.View r1 = LIZJ(r7, r10)
            boolean r0 = X.InterpolatorC2287511EYw.LIZLLL(r1)
            if (r0 == 0) goto L25
            if (r3 < r4) goto L20
            if (r7 != r2) goto L25
        L20:
            r8 = r7
            r3 = 2
        L22:
            int r7 = r7 + 1
            goto Le
        L25:
            boolean r0 = r1 instanceof X.InterfaceC2287771EZw
            if (r0 != 0) goto L22
            if (r3 >= r2) goto L22
            if (r7 <= 0) goto L30
            r3 = 1
        L2e:
            r8 = r7
            goto L22
        L30:
            r3 = 0
            goto L2e
        L32:
            if (r8 < 0) goto L96
            X.1EYy r1 = new X.1EYy
            android.view.View r0 = LIZJ(r8, r10)
            r1.<init>(r0)
            r10.u2 = r1
            if (r8 != r2) goto L91
            if (r6 == r9) goto L44
            r4 = -1
        L44:
            r3 = 0
        L45:
            r2 = 0
        L46:
            if (r2 >= r6) goto L99
            android.view.View r1 = LIZJ(r2, r10)
            if (r2 == r3) goto L5a
            if (r2 == r4) goto L6c
            if (r3 != r5) goto L6c
            X.0Lyy r0 = r10.g2
            if (r0 != 0) goto L6c
            boolean r0 = r1 instanceof X.InterfaceC564930Lyy
            if (r0 == 0) goto L6c
        L5a:
            boolean r0 = r1 instanceof X.InterfaceC564930Lyy
            if (r0 == 0) goto L65
            X.0Lyy r1 = (X.InterfaceC564930Lyy) r1
        L60:
            r10.g2 = r1
        L62:
            int r2 = r2 + 1
            goto L46
        L65:
            X.0O12 r0 = new X.0O12
            r0.<init>(r1)
            r1 = r0
            goto L60
        L6c:
            if (r2 == r4) goto L74
            if (r4 != r5) goto L62
            boolean r0 = r1 instanceof X.InterfaceC2287851Ea4
            if (r0 == 0) goto L62
        L74:
            boolean r0 = r10.B
            if (r0 != 0) goto L8f
            boolean r0 = r10.U
            if (r0 == 0) goto L8f
            r0 = 0
        L7d:
            r10.B = r0
            boolean r0 = r1 instanceof X.InterfaceC2287851Ea4
            if (r0 == 0) goto L88
            X.1Ea4 r1 = (X.InterfaceC2287851Ea4) r1
        L85:
            r10.p2 = r1
            goto L62
        L88:
            X.0O11 r0 = new X.0O11
            r0.<init>(r1)
            r1 = r0
            goto L85
        L8f:
            r0 = 1
            goto L7d
        L91:
            if (r6 != r4) goto L96
            r3 = -1
            r4 = 1
            goto L45
        L96:
            r3 = -1
            r4 = -1
            goto L45
        L99:
            return
        L9a:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "最多只支持3个子View，Most only support three sub view"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    public final void LJIJJLI() {
        RefreshState refreshState = this.C2;
        RefreshState refreshState2 = RefreshState.TwoLevel;
        if (refreshState == refreshState2) {
            if (this.v > -1000 && this.b > getMeasuredHeight() / 2) {
                ValueAnimator valueAnimatorLIZ = this.y2.LIZ(getMeasuredHeight());
                if (valueAnimatorLIZ != null) {
                    valueAnimatorLIZ.setDuration(this.e);
                    return;
                }
                return;
            }
            if (!this.n) {
                return;
            }
            C2287631EZi c2287631EZi = this.y2;
            SmartRefreshLayout smartRefreshLayout = c2287631EZi.LIZ;
            if (smartRefreshLayout.C2 != refreshState2) {
                return;
            }
            smartRefreshLayout.y2.LIZJ(RefreshState.TwoLevelFinish);
            if (c2287631EZi.LIZ.b == 0) {
                c2287631EZi.LIZIZ(0, false);
                c2287631EZi.LIZ.LJIJJ(RefreshState.None);
                return;
            } else {
                c2287631EZi.LIZ(0).setDuration(c2287631EZi.LIZ.e);
                return;
            }
        }
        RefreshState refreshState3 = RefreshState.Loading;
        if (refreshState == refreshState3 || (this.G && this.S && this.T && this.b < 0 && LJIIZILJ(this.B))) {
            int i = this.b;
            int i2 = -this.y1;
            if (i < i2) {
                this.y2.LIZ(i2);
                return;
            } else {
                if (i <= 0) {
                    return;
                }
                this.y2.LIZ(0);
                return;
            }
        }
        RefreshState refreshState4 = this.C2;
        RefreshState refreshState5 = RefreshState.Refreshing;
        if (refreshState4 == refreshState5) {
            int i3 = this.b;
            int i4 = this.v1;
            if (i3 > i4) {
                this.y2.LIZ(i4);
                return;
            } else {
                if (i3 >= 0) {
                    return;
                }
                this.y2.LIZ(0);
                return;
            }
        }
        if (refreshState4 == RefreshState.PullDownToRefresh) {
            this.y2.LIZJ(RefreshState.PullDownCanceled);
            return;
        }
        if (refreshState4 == RefreshState.PullUpToLoad) {
            this.y2.LIZJ(RefreshState.PullUpCanceled);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToRefresh) {
            this.y2.LIZJ(refreshState5);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToLoad) {
            this.y2.LIZJ(refreshState3);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToTwoLevel) {
            this.y2.LIZJ(RefreshState.TwoLevelReleased);
            return;
        }
        if (refreshState4 == RefreshState.RefreshReleased) {
            if (this.P3 != null) {
                return;
            }
            this.y2.LIZ(this.v1);
        } else if (refreshState4 == RefreshState.LoadReleased) {
            if (this.P3 != null) {
                return;
            }
            this.y2.LIZ(-this.y1);
        } else {
            if (this.b == 0) {
                return;
            }
            this.y2.LIZ(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC2287851Ea4 interfaceC2287851Ea4;
        super.onAttachedToWindow();
        boolean z = true;
        this.V2 = true;
        if (!isInEditMode()) {
            if (this.g2 == null) {
                LIZ(new C0O8M(getContext()));
            }
            if (this.p2 == null) {
                boolean z2 = this.B;
                LJJIII(new C0O8B(getContext()), -2);
                this.B = z2;
            } else {
                if (!this.B && this.U) {
                    z = false;
                }
                this.B = z;
            }
            if (this.u2 == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                    InterfaceC564930Lyy interfaceC564930Lyy = this.g2;
                    if ((interfaceC564930Lyy == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != interfaceC564930Lyy.getView()) && ((interfaceC2287851Ea4 = this.p2) == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != interfaceC2287851Ea4.getView())) {
                        this.u2 = new C2287531EYy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                }
            }
            if (this.u2 == null) {
                int iLIZJ = InterpolatorC2287511EYw.LIZJ(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.__res_0x7f118523);
                super.addView(textView, 0, new C618820O8v(-1));
                C2287531EYy c2287531EYy = new C2287531EYy(textView);
                this.u2 = c2287531EYy;
                c2287531EYy.a.setPadding(iLIZJ, iLIZJ, iLIZJ, iLIZJ);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.p);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.q);
            C2287531EYy c2287531EYy2 = this.u2;
            C2287541EYz c2287541EYz = c2287531EYy2.i;
            c2287541EYz.LIZIZ = null;
            c2287541EYz.LIZJ = this.f8326O;
            c2287531EYy2.LJFF(this.y2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            if (this.b != 0) {
                LJIJJ(RefreshState.None);
                C2287531EYy c2287531EYy3 = this.u2;
                this.b = 0;
                c2287531EYy3.LIZLLL(0, this.r, this.s);
            }
        }
        int[] iArr = this.z;
        if (iArr != null) {
            InterfaceC564930Lyy interfaceC564930Lyy2 = this.g2;
            if (interfaceC564930Lyy2 != null) {
                interfaceC564930Lyy2.setPrimaryColors(iArr);
            }
            InterfaceC2287851Ea4 interfaceC2287851Ea42 = this.p2;
            if (interfaceC2287851Ea42 != null) {
                interfaceC2287851Ea42.setPrimaryColors(this.z);
            }
        }
        C2287531EYy c2287531EYy4 = this.u2;
        if (c2287531EYy4 != null) {
            super.bringChildToFront(c2287531EYy4.a);
        }
        InterfaceC564930Lyy interfaceC564930Lyy3 = this.g2;
        if (interfaceC564930Lyy3 != null && interfaceC564930Lyy3.getSpinnerStyle().LIZ) {
            super.bringChildToFront(this.g2.getView());
        }
        InterfaceC2287851Ea4 interfaceC2287851Ea43 = this.p2;
        if (interfaceC2287851Ea43 != null && interfaceC2287851Ea43.getSpinnerStyle().LIZ) {
            super.bringChildToFront(this.p2.getView());
        }
    }

    @Override // com.scwang.smartrefresh.layout.api.RefreshLayout
    public RefreshLayout setEnableRefresh(boolean z) {
        this.A = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.api.RefreshLayout
    public final SmartRefreshLayout LIZIZ(boolean z) {
        this.U = true;
        this.B = z;
        return this;
    }

    public final void LJIIL(int i) {
        LJIILIIL(i, true, false);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.P = z;
        this.p1.setNestedScrollingEnabled(z);
    }

    public final boolean LJIIZILJ(boolean z) {
        if (z && !this.L) {
            return true;
        }
        return false;
    }

    public final void LJJIFFI(OnLoadMoreListener onLoadMoreListener) {
        boolean z;
        this.L0 = onLoadMoreListener;
        if (!this.B && this.U) {
            z = false;
        } else {
            z = true;
        }
        this.B = z;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C618820O8v(getContext(), attributeSet);
    }

    public final void LJIILJJIL(boolean z) {
        int iMin;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.H2;
        if (z) {
            iMin = Math.min(Math.max(0, 300 - ((int) jCurrentTimeMillis)), 300) << 16;
        } else {
            iMin = 0;
        }
        LJIILIIL(iMin, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        this.u1.onStopNestedScroll(view);
        this.b1 = false;
        this.V0 = 0;
        LJIJJLI();
        this.p1.stopNestedScroll();
    }

    public RefreshLayout setOnRefreshLoadMoreListener(OnRefreshLoadMoreListener onRefreshLoadMoreListener) {
        boolean z;
        this.H0 = onRefreshLoadMoreListener;
        this.L0 = onRefreshLoadMoreListener;
        if (this.B || (!this.U && onRefreshLoadMoreListener != null)) {
            z = true;
        } else {
            z = false;
        }
        this.B = z;
        return this;
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.C2;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            LJIJJ(RefreshState.None);
        }
        if (this.G2 != refreshState) {
            this.G2 = refreshState;
        }
    }

    public final boolean LJIILLIIL(int i) {
        if (i == 0) {
            if (this.P3 != null) {
                RefreshState refreshState = this.C2;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.y2.LIZJ(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.y2.LIZJ(RefreshState.PullUpToLoad);
                }
                this.P3.cancel();
                this.P3 = null;
            }
            this.H3 = null;
        }
        if (this.P3 != null) {
            return true;
        }
        return false;
    }

    public final void LJIJJ(RefreshState refreshState) {
        RefreshState refreshState2 = this.C2;
        if (refreshState2 != refreshState) {
            this.C2 = refreshState;
            this.G2 = refreshState;
            InterfaceC564930Lyy interfaceC564930Lyy = this.g2;
            InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
            InterfaceC2287811Ea0 interfaceC2287811Ea0 = this.P0;
            if (interfaceC564930Lyy != null) {
                interfaceC564930Lyy.LJIILLIIL(this, refreshState2, refreshState);
            }
            if (interfaceC2287851Ea4 != null) {
                interfaceC2287851Ea4.LJIILLIIL(this, refreshState2, refreshState);
            }
            if (interfaceC2287811Ea0 != null) {
                interfaceC2287811Ea0.LJIILLIIL(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.o3 = false;
                return;
            }
            return;
        }
        if (this.G2 == refreshState2) {
            return;
        }
        this.G2 = refreshState2;
    }

    @Override // com.scwang.smartrefresh.layout.api.RefreshLayout
    public RefreshLayout finishRefresh(boolean z) {
        if (z) {
            LJIILL(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.H2))), 300) << 16, Boolean.FALSE, true);
            return this;
        }
        LJIILL(0, null, false);
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStateLoading(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.1Ea1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.setStateDirectLoading(z);
            }
        };
        LJIJJ(RefreshState.LoadReleased);
        ValueAnimator valueAnimatorLIZ = this.y2.LIZ(-this.y1);
        if (valueAnimatorLIZ != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, animatorListenerAdapter);
        }
        InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
        if (interfaceC2287851Ea4 != null) {
            int i = this.y1;
            interfaceC2287851Ea4.LJIIJ(this, i, (int) (this.T1 * i));
        }
        InterfaceC2287811Ea0 interfaceC2287811Ea0 = this.P0;
        if (interfaceC2287811Ea0 != null && (this.p2 instanceof InterfaceC2287851Ea4)) {
            interfaceC2287811Ea0.LJI();
        }
        if (valueAnimatorLIZ == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.1EZr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.H2 = System.currentTimeMillis();
                this.b.LJIJJ(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = this.b;
                OnRefreshListener onRefreshListener = smartRefreshLayout.H0;
                if (onRefreshListener != null) {
                    if (z) {
                        onRefreshListener.onRefresh(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.P0 == null) {
                    smartRefreshLayout.LJIILL(3000, Boolean.FALSE, true);
                }
                SmartRefreshLayout smartRefreshLayout2 = this.b;
                InterfaceC564930Lyy interfaceC564930Lyy = smartRefreshLayout2.g2;
                if (interfaceC564930Lyy != null) {
                    int i = smartRefreshLayout2.v1;
                    interfaceC564930Lyy.LJIILIIL(smartRefreshLayout2, i, (int) (smartRefreshLayout2.P1 * i));
                }
                SmartRefreshLayout smartRefreshLayout3 = this.b;
                InterfaceC2287811Ea0 interfaceC2287811Ea0 = smartRefreshLayout3.P0;
                if (interfaceC2287811Ea0 != null && (smartRefreshLayout3.g2 instanceof InterfaceC564930Lyy)) {
                    if (z) {
                        interfaceC2287811Ea0.onRefresh(smartRefreshLayout3);
                    }
                    this.b.P0.LIZJ();
                }
            }
        };
        LJIJJ(RefreshState.RefreshReleased);
        ValueAnimator valueAnimatorLIZ = this.y2.LIZ(this.v1);
        if (valueAnimatorLIZ != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, animatorListenerAdapter);
        }
        InterfaceC564930Lyy interfaceC564930Lyy = this.g2;
        if (interfaceC564930Lyy != null) {
            int i = this.v1;
            interfaceC564930Lyy.LJIIJ(this, i, (int) (this.P1 * i));
        }
        InterfaceC2287811Ea0 interfaceC2287811Ea0 = this.P0;
        if (interfaceC2287811Ea0 != null && (this.g2 instanceof InterfaceC564930Lyy)) {
            interfaceC2287811Ea0.LIZLLL();
        }
        if (valueAnimatorLIZ == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    @Override // com.scwang.smartrefresh.layout.api.RefreshLayout
    public RefreshLayout LIZ(InterfaceC564930Lyy interfaceC564930Lyy) {
        InterfaceC564930Lyy interfaceC564930Lyy2;
        InterfaceC564930Lyy interfaceC564930Lyy3 = this.g2;
        if (interfaceC564930Lyy3 != null) {
            View view = interfaceC564930Lyy3.getView();
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
        this.g2 = interfaceC564930Lyy;
        this.P2 = 0;
        this.x1 = this.x1.LIZIZ();
        if (this.g2.getSpinnerStyle().LIZ) {
            super.addView(this.g2.getView(), getChildCount(), new C618820O8v(-2));
        } else {
            super.addView(this.g2.getView(), 0, new C618820O8v(-2));
        }
        int[] iArr = this.z;
        if (iArr != null && (interfaceC564930Lyy2 = this.g2) != null) {
            interfaceC564930Lyy2.setPrimaryColors(iArr);
        }
        return this;
    }

    public final void LJJII(View view) {
        C2287531EYy c2287531EYy = this.u2;
        if (c2287531EYy != null) {
            View view2 = c2287531EYy.a;
            RemoveViewLancet.addHookInfoIfEnabled(this, view2);
            super.removeView(view2);
        }
        super.addView(view, getChildCount(), new C618820O8v(-1));
        this.u2 = new C2287531EYy(view);
        if (this.V2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.p);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.q);
            C2287531EYy c2287531EYy2 = this.u2;
            C2287541EYz c2287541EYz = c2287531EYy2.i;
            c2287541EYz.LIZIZ = null;
            c2287541EYz.LIZJ = this.f8326O;
            c2287531EYy2.LJFF(this.y2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        InterfaceC564930Lyy interfaceC564930Lyy = this.g2;
        if (interfaceC564930Lyy != null && interfaceC564930Lyy.getSpinnerStyle().LIZ) {
            super.bringChildToFront(this.g2.getView());
        }
        InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
        if (interfaceC2287851Ea4 != null && interfaceC2287851Ea4.getSpinnerStyle().LIZ) {
            super.bringChildToFront(this.p2.getView());
        }
    }

    public void setStateDirectLoading(boolean z) {
        RefreshState refreshState = this.C2;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.H2 = System.currentTimeMillis();
            this.o3 = true;
            LJIJJ(refreshState2);
            OnLoadMoreListener onLoadMoreListener = this.L0;
            if (onLoadMoreListener != null) {
                if (z) {
                    onLoadMoreListener.onLoadMore(this);
                }
            } else if (this.P0 == null) {
                LJIIL(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            }
            InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
            if (interfaceC2287851Ea4 != null) {
                int i = this.y1;
                interfaceC2287851Ea4.LJIILIIL(this, i, (int) (this.T1 * i));
            }
            InterfaceC2287811Ea0 interfaceC2287811Ea0 = this.P0;
            if (interfaceC2287811Ea0 != null && (this.p2 instanceof InterfaceC2287851Ea4)) {
                if (z) {
                    interfaceC2287811Ea0.onLoadMore(this);
                }
                this.P0.LJFF();
            }
        }
    }

    public final void LJIL(float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZJ = InterpolatorC2287511EYw.LIZJ(f);
        if (iLIZJ == this.y1) {
            return;
        }
        C2287791EZy c2287791EZy = this.C1;
        C2287791EZy c2287791EZy2 = C2287791EZy.LJII;
        if (c2287791EZy.LIZ(c2287791EZy2)) {
            this.y1 = iLIZJ;
            InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
            if (interfaceC2287851Ea4 != null && this.V2 && this.C1.LIZIZ) {
                C2287831Ea2 spinnerStyle = interfaceC2287851Ea4.getSpinnerStyle();
                if (spinnerStyle != C2287831Ea2.LJFF && !spinnerStyle.LIZIZ) {
                    View view = this.p2.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = V3;
                    }
                    int i = 0;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.y1 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i2 = marginLayoutParams.leftMargin;
                    int measuredHeight = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.L1;
                    if (spinnerStyle != C2287831Ea2.LIZJ) {
                        i = this.y1;
                    }
                    int i3 = measuredHeight - i;
                    view.layout(i2, i3, view.getMeasuredWidth() + i2, view.getMeasuredHeight() + i3);
                }
                this.C1 = c2287791EZy2;
                InterfaceC2287851Ea4 interfaceC2287851Ea42 = this.p2;
                C2287631EZi c2287631EZi = this.y2;
                int i4 = this.y1;
                interfaceC2287851Ea42.LJIILJJIL(c2287631EZi, i4, (int) (this.T1 * i4));
                return;
            }
            this.C1 = C2287791EZy.LJI;
        }
    }

    public final void LJJ(float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZJ = InterpolatorC2287511EYw.LIZJ(f);
        if (iLIZJ == this.v1) {
            return;
        }
        C2287791EZy c2287791EZy = this.x1;
        C2287791EZy c2287791EZy2 = C2287791EZy.LJII;
        if (c2287791EZy.LIZ(c2287791EZy2)) {
            this.v1 = iLIZJ;
            InterfaceC564930Lyy interfaceC564930Lyy = this.g2;
            if (interfaceC564930Lyy != null && this.V2 && this.x1.LIZIZ) {
                C2287831Ea2 spinnerStyle = interfaceC564930Lyy.getSpinnerStyle();
                if (spinnerStyle != C2287831Ea2.LJFF && !spinnerStyle.LIZIZ) {
                    View view = this.g2.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = V3;
                    }
                    int i = 0;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.v1 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i2 = marginLayoutParams.leftMargin;
                    int i3 = marginLayoutParams.topMargin + this.H1;
                    if (spinnerStyle == C2287831Ea2.LIZJ) {
                        i = this.v1;
                    }
                    int i4 = i3 - i;
                    view.layout(i2, i4, view.getMeasuredWidth() + i2, view.getMeasuredHeight() + i4);
                }
                this.x1 = c2287791EZy2;
                InterfaceC564930Lyy interfaceC564930Lyy2 = this.g2;
                C2287631EZi c2287631EZi = this.y2;
                int i5 = this.v1;
                interfaceC564930Lyy2.LJIILJJIL(c2287631EZi, i5, (int) (this.P1 * i5));
                return;
            }
            this.x1 = C2287791EZy.LJI;
        }
    }

    public final void LJJI(boolean z) {
        RefreshState refreshState = this.C2;
        if (refreshState == RefreshState.Refreshing && z) {
            finishRefreshWithNoMoreData();
            return;
        }
        if (refreshState == RefreshState.Loading && z) {
            finishLoadMoreWithNoMoreData();
            return;
        }
        if (this.S == z) {
            return;
        }
        this.S = z;
        InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
        if (!(interfaceC2287851Ea4 instanceof InterfaceC2287851Ea4)) {
            return;
        }
        if (interfaceC2287851Ea4.LIZIZ(z)) {
            this.T = true;
            if (!this.S || !this.G || this.b <= 0 || this.p2.getSpinnerStyle() != C2287831Ea2.LIZJ || !LJIIZILJ(this.B) || !LJIJ(this.A, this.g2)) {
                return;
            }
            this.p2.getView().setTranslationY(this.b);
            return;
        }
        this.T = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Footer:");
        sb.append(this.p2);
        sb.append(" NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new RuntimeException(StringBuilderCache.release(sb)));
    }

    public final void LJIJI(float f) {
        RefreshState refreshState;
        float f2 = f;
        if (this.b1 && !this.f8326O && f2 < 0.0f && !this.u2.LIZ()) {
            f2 = 0.0f;
        }
        if (f2 > this.g * 5 && getTag() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0));
            setTag("你这么死拉，臣妾做不到啊！");
        }
        RefreshState refreshState2 = this.C2;
        if (refreshState2 == RefreshState.TwoLevel && f2 > 0.0f) {
            this.y2.LIZIZ(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (refreshState2 == RefreshState.Refreshing && f2 >= 0.0f) {
            float f3 = this.v1;
            if (f2 < f3) {
                this.y2.LIZIZ((int) f2, true);
            } else {
                double d = (this.P1 - 1.0f) * f3;
                int iMax = Math.max((this.g * 4) / 3, getHeight());
                int i = this.v1;
                double d2 = iMax - i;
                double dMax = Math.max(0.0f, (f2 - i) * this.l);
                double d3 = -dMax;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                this.y2.LIZIZ(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), dMax)) + this.v1, true);
            }
        } else if (f2 < 0.0f && (refreshState2 == RefreshState.Loading || ((this.G && this.S && this.T && LJIIZILJ(this.B)) || (this.K && !this.S && LJIIZILJ(this.B))))) {
            int i2 = this.y1;
            if (f2 > (-i2)) {
                this.y2.LIZIZ((int) f2, true);
            } else {
                double d4 = (this.T1 - 1.0f) * i2;
                int iMax2 = Math.max((this.g * 4) / 3, getHeight());
                int i3 = this.y1;
                double d5 = iMax2 - i3;
                double d6 = -Math.min(0.0f, (i3 + f2) * this.l);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                this.y2.LIZIZ(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.y1, true);
            }
        } else if (f2 >= 0.0f) {
            double d8 = this.P1 * this.v1;
            double dMax2 = Math.max(this.g / 2, getHeight());
            double dMax3 = Math.max(0.0f, this.l * f2);
            double d9 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.y2.LIZIZ((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / dMax2)), dMax3), true);
        } else {
            double d10 = this.T1 * this.y1;
            double dMax4 = Math.max(this.g / 2, getHeight());
            double d11 = -Math.min(0.0f, this.l * f2);
            double d12 = -d11;
            if (dMax4 == 0.0d) {
                dMax4 = 1.0d;
            }
            this.y2.LIZIZ((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / dMax4)), d11)), true);
        }
        if (this.K && !this.S && LJIIZILJ(this.B) && f2 < 0.0f && (refreshState = this.C2) != RefreshState.Refreshing && refreshState != RefreshState.Loading && refreshState != RefreshState.LoadFinish) {
            if (this.R) {
                this.H3 = null;
                this.y2.LIZ(-this.y1);
            }
            setStateDirectLoading(false);
            this.x2.postDelayed(new Runnable() { // from class: X.1EZz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SmartRefreshLayout smartRefreshLayout = this.a;
                    OnLoadMoreListener onLoadMoreListener = smartRefreshLayout.L0;
                    if (onLoadMoreListener != null) {
                        onLoadMoreListener.onLoadMore(smartRefreshLayout);
                    } else if (smartRefreshLayout.P0 == null) {
                        smartRefreshLayout.LJIIL(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                    }
                    SmartRefreshLayout smartRefreshLayout2 = this.a;
                    InterfaceC2287811Ea0 interfaceC2287811Ea0 = smartRefreshLayout2.P0;
                    if (interfaceC2287811Ea0 != null) {
                        interfaceC2287811Ea0.onLoadMore(smartRefreshLayout2);
                    }
                }
            }, this.f);
        }
    }

    public final boolean LJJIIJ(float f) {
        RefreshState refreshState;
        float f2 = f;
        if (f2 == 0.0f) {
            f2 = this.v;
        }
        if (Build.VERSION.SDK_INT > 27 && this.u2 != null) {
            getScaleY();
            View view = this.u2.a;
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f2 = -f2;
            }
        }
        int i = 0;
        if (Math.abs(f2) > this.f8328t) {
            int i2 = this.b;
            if (i2 * f2 < 0.0f) {
                RefreshState refreshState2 = this.C2;
                RefreshState refreshState3 = RefreshState.Refreshing;
                if (refreshState2 == refreshState3 || refreshState2 == RefreshState.Loading || (i2 < 0 && this.S)) {
                    RunnableC2287671EZm runnableC2287671EZm = new RunnableC2287671EZm(this, f2);
                    RefreshState refreshState4 = this.C2;
                    if (!refreshState4.isFinishing) {
                        if (this.b != 0 && ((!refreshState4.isOpening && (!this.S || !this.G || !this.T || !LJIIZILJ(this.B))) || (((this.C2 == RefreshState.Loading || (this.S && this.G && this.T && LJIIZILJ(this.B))) && this.b < (-this.y1)) || (this.C2 == refreshState3 && this.b > this.v1)))) {
                            int i3 = this.b;
                            float fPow = runnableC2287671EZm.b;
                            int i4 = i3;
                            while (true) {
                                if (i3 * i4 <= 0) {
                                    break;
                                }
                                i++;
                                fPow = (float) (fPow * Math.pow(0.98f, (i * 10) / 10.0f));
                                float f3 = ((10 * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f3) < 1.0f) {
                                    SmartRefreshLayout smartRefreshLayout = runnableC2287671EZm.e;
                                    RefreshState refreshState5 = smartRefreshLayout.C2;
                                    if (!refreshState5.isOpening || ((refreshState5 == (refreshState = RefreshState.Refreshing) && i4 > smartRefreshLayout.v1) || (refreshState5 != refreshState && i4 < (-smartRefreshLayout.y1)))) {
                                    }
                                } else {
                                    i4 = (int) (i4 + f3);
                                }
                            }
                            runnableC2287671EZm = null;
                        }
                        runnableC2287671EZm.c = AnimationUtils.currentAnimationTimeMillis();
                        runnableC2287671EZm.e.x2.postDelayed(runnableC2287671EZm, 10);
                    } else {
                        runnableC2287671EZm = null;
                    }
                    this.H3 = runnableC2287671EZm;
                    return true;
                }
                if (refreshState2.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f2 < 0.0f && ((this.I && (this.B || this.f8325J)) || ((this.C2 == RefreshState.Loading && i2 >= 0) || (this.K && LJIIZILJ(this.B))))) || (f2 > 0.0f && ((this.I && this.A) || this.f8325J || (this.C2 == RefreshState.Refreshing && this.b <= 0)))) {
                this.C3 = false;
                this.w.fling(0, 0, 0, (int) (-f2), 0, 0, -2147483647, UserPublishActiveness.INVALID_VALUE);
                this.w.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02da  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 871
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public static View LIZJ(int i, ViewGroup viewGroup) {
        View childAt = super.getChildAt(i);
        if (childAt instanceof C818160VwR) {
            View viewLIZIZ = ((C818160VwR) childAt).LIZIZ(true);
            GoneViewODFirstFeedExperiment.LIZ(viewLIZIZ.getId(), 2);
            return viewLIZIZ;
        }
        return childAt;
    }

    public final boolean LJIJ(boolean z, InterfaceC2287771EZw interfaceC2287771EZw) {
        if (!z && !this.L && interfaceC2287771EZw != null && interfaceC2287771EZw.getSpinnerStyle() != C2287831Ea2.LIZLLL) {
            return false;
        }
        return true;
    }

    public final void LJJIII(InterfaceC2287851Ea4 interfaceC2287851Ea4, int i) {
        boolean z;
        InterfaceC2287851Ea4 interfaceC2287851Ea42;
        InterfaceC2287851Ea4 interfaceC2287851Ea43 = this.p2;
        if (interfaceC2287851Ea43 != null) {
            View view = interfaceC2287851Ea43.getView();
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
        this.p2 = interfaceC2287851Ea4;
        this.o3 = false;
        this.T2 = 0;
        this.T = false;
        this.C1 = this.C1.LIZIZ();
        if (this.U && !this.B) {
            z = false;
        } else {
            z = true;
        }
        this.B = z;
        if (this.p2.getSpinnerStyle().LIZ) {
            super.addView(this.p2.getView(), getChildCount(), new C618820O8v(i));
        } else {
            super.addView(this.p2.getView(), 0, new C618820O8v(i));
        }
        int[] iArr = this.z;
        if (iArr != null && (interfaceC2287851Ea42 = this.p2) != null) {
            interfaceC2287851Ea42.setPrimaryColors(iArr);
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        boolean z;
        boolean z2;
        boolean z3;
        C2287791EZy c2287791EZy;
        C2287791EZy c2287791EZy2;
        super(context, attributeSet);
        this.e = 300;
        this.f = 300;
        this.l = 0.5f;
        this.f8327m = 'n';
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.s = -1;
        this.A = true;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = true;
        this.H = true;
        this.I = true;
        this.K = true;
        this.M = true;
        this.N = true;
        this.f8326O = true;
        this.P = true;
        this.g1 = new int[2];
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(this);
        this.p1 = nestedScrollingChildHelper;
        this.u1 = new NestedScrollingParentHelper(this);
        C2287791EZy c2287791EZy3 = C2287791EZy.LIZJ;
        this.x1 = c2287791EZy3;
        this.C1 = c2287791EZy3;
        this.P1 = 2.5f;
        this.T1 = 2.5f;
        this.V1 = 1.0f;
        this.b2 = 1.0f;
        this.y2 = new C2287631EZi(this);
        RefreshState refreshState = RefreshState.None;
        this.C2 = refreshState;
        this.G2 = refreshState;
        this.H2 = 0L;
        this.P2 = 0;
        this.T2 = 0;
        this.o3 = false;
        this.C3 = false;
        this.G3 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SmartRefreshLayout_<init>_mHandler");
        this.x2 = transmitHandler;
        this.w = new Scroller(context);
        this.x = VelocityTracker.obtain();
        this.g = context.getResources().getDisplayMetrics().heightPixels;
        this.y = new InterpolatorC2287511EYw(0);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.f8328t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.u = viewConfiguration.getScaledMaximumFlingVelocity();
        this.y1 = InterpolatorC2287511EYw.LIZJ(60.0f);
        this.v1 = InterpolatorC2287511EYw.LIZJ(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.clipChildren, android.R.attr.clipToPadding, R.attr.__res_0x7f040c94, R.attr.__res_0x7f040c97, R.attr.__res_0x7f040c98, R.attr.__res_0x7f040c99, R.attr.__res_0x7f040ca0, R.attr.__res_0x7f040ca1, R.attr.__res_0x7f040ca2, R.attr.__res_0x7f040ca3, R.attr.__res_0x7f040ca4, R.attr.__res_0x7f040ca5, R.attr.__res_0x7f040ca6, R.attr.__res_0x7f040ca9, R.attr.__res_0x7f040caa, R.attr.__res_0x7f040cab, R.attr.__res_0x7f040cac, R.attr.__res_0x7f040cad, R.attr.__res_0x7f040cae, R.attr.__res_0x7f040cb0, R.attr.__res_0x7f040cb1, R.attr.__res_0x7f040cb2, R.attr.__res_0x7f040cb3, R.attr.__res_0x7f040cb6, R.attr.__res_0x7f040cb7, R.attr.__res_0x7f040cba, R.attr.__res_0x7f040cbb, R.attr.__res_0x7f040cbc, R.attr.__res_0x7f040cbd, R.attr.__res_0x7f040cbe, R.attr.__res_0x7f040cbf, R.attr.__res_0x7f040cc0, R.attr.__res_0x7f040cc1, R.attr.__res_0x7f040cc2, R.attr.__res_0x7f040cc3, R.attr.__res_0x7f040cc6, R.attr.__res_0x7f040cc7});
        if (!typedArrayObtainStyledAttributes.hasValue(1)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(0)) {
            super.setClipChildren(false);
        }
        this.l = typedArrayObtainStyledAttributes.getFloat(5, this.l);
        this.P1 = typedArrayObtainStyledAttributes.getFloat(32, this.P1);
        this.T1 = typedArrayObtainStyledAttributes.getFloat(27, 2.5f);
        this.V1 = typedArrayObtainStyledAttributes.getFloat(34, this.V1);
        this.b2 = typedArrayObtainStyledAttributes.getFloat(29, 1.0f);
        this.A = typedArrayObtainStyledAttributes.getBoolean(20, this.A);
        this.f = typedArrayObtainStyledAttributes.getInt(36, this.f);
        this.B = typedArrayObtainStyledAttributes.getBoolean(13, this.B);
        this.v1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(30, this.v1);
        this.y1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(25, this.y1);
        this.H1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(31, this.H1);
        this.L1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, this.L1);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(4, this.Q);
        this.R = typedArrayObtainStyledAttributes.getBoolean(3, this.R);
        this.E = typedArrayObtainStyledAttributes.getBoolean(12, true);
        this.F = typedArrayObtainStyledAttributes.getBoolean(11, this.F);
        this.H = typedArrayObtainStyledAttributes.getBoolean(18, true);
        this.K = typedArrayObtainStyledAttributes.getBoolean(6, this.K);
        this.I = typedArrayObtainStyledAttributes.getBoolean(16, this.I);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(19, this.L);
        this.L = z4;
        this.M = typedArrayObtainStyledAttributes.getBoolean(21, true);
        this.N = typedArrayObtainStyledAttributes.getBoolean(22, true);
        this.f8326O = typedArrayObtainStyledAttributes.getBoolean(14, true);
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(9, this.G);
        this.G = z5;
        this.G = typedArrayObtainStyledAttributes.getBoolean(10, z5);
        this.C = typedArrayObtainStyledAttributes.getBoolean(8, true);
        this.D = typedArrayObtainStyledAttributes.getBoolean(7, true);
        this.f8325J = typedArrayObtainStyledAttributes.getBoolean(17, this.f8325J);
        this.p = typedArrayObtainStyledAttributes.getResourceId(24, -1);
        this.q = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.r = typedArrayObtainStyledAttributes.getResourceId(33, -1);
        this.s = typedArrayObtainStyledAttributes.getResourceId(28, -1);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(15, this.P);
        this.P = z6;
        nestedScrollingChildHelper.setNestedScrollingEnabled(z6);
        if (!this.U && !typedArrayObtainStyledAttributes.hasValue(13)) {
            z = false;
        } else {
            z = true;
        }
        this.U = z;
        if (!this.V && !typedArrayObtainStyledAttributes.hasValue(12)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.V = z2;
        if (!this.W && !typedArrayObtainStyledAttributes.hasValue(11)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.W = z3;
        if (typedArrayObtainStyledAttributes.hasValue(30)) {
            c2287791EZy = C2287791EZy.LJFF;
        } else {
            c2287791EZy = this.x1;
        }
        this.x1 = c2287791EZy;
        if (typedArrayObtainStyledAttributes.hasValue(25)) {
            c2287791EZy2 = C2287791EZy.LJFF;
        } else {
            c2287791EZy2 = this.C1;
        }
        this.C1 = c2287791EZy2;
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(35, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.z = new int[]{color2, color};
            } else {
                this.z = new int[]{color2};
            }
        } else if (color != 0) {
            this.z = new int[]{0, color};
        }
        if (z4 && !this.U && !this.B) {
            this.B = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    public final void LJIILIIL(int i, boolean z, boolean z2) {
        int i2 = (i << 16) >> 16;
        RunnableC2287661EZl runnableC2287661EZl = new RunnableC2287661EZl(this, i >> 16, z2, z);
        if (i2 > 0) {
            this.x2.postDelayed(runnableC2287661EZl, i2);
        } else {
            runnableC2287661EZl.run();
        }
    }

    public final void LJIILL(int i, final Boolean bool, final boolean z) {
        final int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        Runnable runnable = new Runnable() { // from class: X.1EZk
            public CallbackRunnable _d_p;
            public int a;

            @Override // java.lang.Runnable
            public final void run() {
                C2287531EYy c2287531EYyLJ = null;
                if (this.a == 0) {
                    SmartRefreshLayout smartRefreshLayout = this.e;
                    RefreshState refreshState = smartRefreshLayout.C2;
                    RefreshState refreshState2 = RefreshState.None;
                    if (refreshState == refreshState2 && smartRefreshLayout.G2 == RefreshState.Refreshing) {
                        smartRefreshLayout.G2 = refreshState2;
                    } else {
                        ValueAnimator valueAnimator = smartRefreshLayout.P3;
                        if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                            smartRefreshLayout.P3 = null;
                            valueAnimator.cancel();
                            this.e.y2.LIZJ(refreshState2);
                        } else if (refreshState == RefreshState.Refreshing && smartRefreshLayout.g2 != null && smartRefreshLayout.u2 != null) {
                            this.a = 1;
                            smartRefreshLayout.x2.postDelayed(this, i2);
                            this.e.LJIJJ(RefreshState.RefreshFinish);
                            if (bool == Boolean.FALSE) {
                                this.e.LJJI(false);
                            }
                        }
                    }
                    if (bool == Boolean.TRUE) {
                        this.e.LJJI(true);
                        return;
                    }
                    return;
                }
                SmartRefreshLayout smartRefreshLayout2 = this.e;
                int iLJIILL = smartRefreshLayout2.g2.LJIILL(smartRefreshLayout2, z);
                SmartRefreshLayout smartRefreshLayout3 = this.e;
                InterfaceC2287811Ea0 interfaceC2287811Ea0 = smartRefreshLayout3.P0;
                if (interfaceC2287811Ea0 != null && (smartRefreshLayout3.g2 instanceof InterfaceC564930Lyy)) {
                    interfaceC2287811Ea0.LJIIL(z);
                }
                if (iLJIILL >= Integer.MAX_VALUE) {
                    return;
                }
                SmartRefreshLayout smartRefreshLayout4 = this.e;
                if (smartRefreshLayout4.n || smartRefreshLayout4.b1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout5 = this.e;
                    if (smartRefreshLayout5.n) {
                        float f = smartRefreshLayout5.k;
                        smartRefreshLayout5.i = f;
                        smartRefreshLayout5.d = 0;
                        smartRefreshLayout5.n = false;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout5.j, (f + smartRefreshLayout5.b) - (smartRefreshLayout5.a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout6 = this.e;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout6.j, smartRefreshLayout6.k + smartRefreshLayout6.b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout7 = this.e;
                    if (smartRefreshLayout7.b1) {
                        smartRefreshLayout7.V0 = 0;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout7.j, smartRefreshLayout7.k, 0));
                        SmartRefreshLayout smartRefreshLayout8 = this.e;
                        smartRefreshLayout8.b1 = false;
                        smartRefreshLayout8.d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout9 = this.e;
                int i4 = smartRefreshLayout9.b;
                if (i4 > 0) {
                    ValueAnimator valueAnimatorLJIIIZ = smartRefreshLayout9.LJIIIZ(0, iLJIILL, smartRefreshLayout9.f, smartRefreshLayout9.y);
                    SmartRefreshLayout smartRefreshLayout10 = this.e;
                    if (smartRefreshLayout10.N) {
                        c2287531EYyLJ = smartRefreshLayout10.u2.LJ(smartRefreshLayout10.b);
                    }
                    if (valueAnimatorLJIIIZ == null || c2287531EYyLJ == null) {
                        return;
                    }
                    valueAnimatorLJIIIZ.addUpdateListener(c2287531EYyLJ);
                    return;
                }
                if (i4 < 0) {
                    smartRefreshLayout9.LJIIIZ(0, iLJIILL, smartRefreshLayout9.f, smartRefreshLayout9.y);
                } else {
                    smartRefreshLayout9.y2.LIZIZ(0, false);
                    this.e.y2.LIZJ(RefreshState.None);
                }
            }
        };
        if (i3 > 0) {
            this.x2.postDelayed(runnable, i3);
        } else {
            runnable.run();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if ((!this.o3 || f2 <= 0.0f) && !LJJIIJ(-f2) && !this.p1.dispatchNestedPreFling(f, f2)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.u1.onNestedScrollAccepted(view, view2, i);
        this.p1.startNestedScroll(i & 2);
        this.V0 = this.b;
        this.b1 = true;
        LJIILLIIL(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) {
            if (this.f8325J || this.A || this.B) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        View view2;
        Paint paint;
        Paint paint2;
        C2287531EYy c2287531EYy = this.u2;
        if (c2287531EYy != null) {
            view2 = c2287531EYy.a;
        } else {
            view2 = null;
        }
        InterfaceC564930Lyy interfaceC564930Lyy = this.g2;
        if (interfaceC564930Lyy != null && interfaceC564930Lyy.getView() == view) {
            if (!LJIIZILJ(this.A) || (!this.H && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.b, view.getTop());
                int i = this.P2;
                if (i != 0 && (paint2 = this.v2) != null) {
                    paint2.setColor(i);
                    if (this.g2.getSpinnerStyle().LIZIZ) {
                        iMax = view.getBottom();
                    } else if (this.g2.getSpinnerStyle() == C2287831Ea2.LIZJ) {
                        iMax = view.getBottom() + this.b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), iMax, this.v2);
                }
                if (this.C && this.g2.getSpinnerStyle() == C2287831Ea2.LIZLLL) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
        if (interfaceC2287851Ea4 != null && interfaceC2287851Ea4.getView() == view) {
            if (!LJIIZILJ(this.B) || (!this.H && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.b, view.getBottom());
                int i2 = this.T2;
                if (i2 != 0 && (paint = this.v2) != null) {
                    paint.setColor(i2);
                    if (this.p2.getSpinnerStyle().LIZIZ) {
                        iMin = view.getTop();
                    } else if (this.p2.getSpinnerStyle() == C2287831Ea2.LIZJ) {
                        iMin = view.getTop() + this.b;
                    }
                    canvas.drawRect(0.0f, iMin, getWidth(), view.getBottom(), this.v2);
                }
                if (this.D && this.p2.getSpinnerStyle() == C2287831Ea2.LIZLLL) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.p1.dispatchNestedFling(f, f2, z);
    }

    public final boolean LJIIJJI(float f, int i, int i2, boolean z) {
        if (this.C2 == RefreshState.None && LJIIZILJ(this.A)) {
            RunnableC2287691EZo runnableC2287691EZo = new RunnableC2287691EZo(this, f, i2, z);
            setViceState(RefreshState.Refreshing);
            if (i > 0) {
                this.x2.postDelayed(runnableC2287691EZo, i);
                return true;
            }
            runnableC2287691EZo.run();
            return true;
        }
        return false;
    }

    public final ValueAnimator LJIIIZ(int i, int i2, int i3, Interpolator interpolator) {
        if (this.b == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.P3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.H3 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, i);
        this.P3 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i3);
        this.P3.setInterpolator(interpolator);
        TimonTransmit.android_animation_Animator_addListener(this.P3, new AnimatorListenerAdapter() { // from class: X.1EZx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                RefreshState refreshState;
                RefreshState refreshState2;
                SmartRefreshLayout smartRefreshLayout = this.a;
                smartRefreshLayout.P3 = null;
                if (smartRefreshLayout.b == 0 && (refreshState = smartRefreshLayout.C2) != (refreshState2 = RefreshState.None) && !refreshState.isOpening && !refreshState.isDragging) {
                    smartRefreshLayout.LJIJJ(refreshState2);
                    return;
                }
                RefreshState refreshState3 = smartRefreshLayout.C2;
                if (refreshState3 == smartRefreshLayout.G2) {
                    return;
                }
                smartRefreshLayout.setViceState(refreshState3);
            }
        });
        this.P3.addUpdateListener(new AUListenerS231S0100000_49(this, 25));
        this.P3.setStartDelay(i2);
        this.P3.start();
        return this.P3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.V0;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.V0)) {
                int i5 = this.V0;
                this.V0 = 0;
                i4 = i5;
            } else {
                this.V0 -= i2;
                i4 = i2;
            }
            LJIJI(this.V0);
        } else if (i2 > 0 && this.o3) {
            int i6 = i3 - i2;
            this.V0 = i6;
            LJIJI(i6);
            i4 = i2;
        }
        this.p1.dispatchNestedPreScroll(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        RefreshState refreshState;
        boolean zDispatchNestedScroll = this.p1.dispatchNestedScroll(i, i2, i3, i4, this.g1);
        int i5 = i4 + this.g1[1];
        if (i5 >= 0 ? !(i5 <= 0 || (!this.B && !this.f8325J)) : !(!this.A && !this.f8325J)) {
            RefreshState refreshState2 = this.G2;
            if (refreshState2 == RefreshState.None || refreshState2.isOpening) {
                C2287631EZi c2287631EZi = this.y2;
                if (i5 > 0) {
                    refreshState = RefreshState.PullUpToLoad;
                } else {
                    refreshState = RefreshState.PullDownToRefresh;
                }
                c2287631EZi.LIZJ(refreshState);
                if (!zDispatchNestedScroll) {
                    ViewParent parent = getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i6 = this.V0 - i5;
            this.V0 = i6;
            LJIJI(i6);
        }
        if (this.o3 && i2 < 0) {
            this.o3 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iMax;
        int i5;
        int i6;
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        boolean z3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View viewLIZJ = LIZJ(i7, this);
            if (viewLIZJ.getVisibility() != 8 && viewLIZJ.getTag(R.string.__res_0x7f118522) != viewLIZJ) {
                C2287531EYy c2287531EYy = this.u2;
                boolean z4 = true;
                if (c2287531EYy != null && c2287531EYy.a == viewLIZJ) {
                    if (isInEditMode() && this.H && LJIIZILJ(this.A) && this.g2 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    View view = this.u2.a;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams3 = V3;
                    }
                    int i8 = marginLayoutParams3.leftMargin + paddingLeft;
                    int i9 = marginLayoutParams3.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i8;
                    int measuredHeight = view.getMeasuredHeight() + i9;
                    if (z3 && LJIJ(this.E, this.g2)) {
                        int i10 = this.v1;
                        i9 += i10;
                        measuredHeight += i10;
                    }
                    view.layout(i8, i9, measuredWidth, measuredHeight);
                }
                InterfaceC564930Lyy interfaceC564930Lyy = this.g2;
                if (interfaceC564930Lyy != null && interfaceC564930Lyy.getView() == viewLIZJ) {
                    if (isInEditMode() && this.H && LJIIZILJ(this.A)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    View view2 = this.g2.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams2 = V3;
                    }
                    int i11 = marginLayoutParams2.leftMargin;
                    int i12 = marginLayoutParams2.topMargin + this.H1;
                    int measuredWidth2 = view2.getMeasuredWidth() + i11;
                    int measuredHeight2 = view2.getMeasuredHeight() + i12;
                    if (!z2 && this.g2.getSpinnerStyle() == C2287831Ea2.LIZJ) {
                        int i13 = this.v1;
                        i12 -= i13;
                        measuredHeight2 -= i13;
                    }
                    view2.layout(i11, i12, measuredWidth2, measuredHeight2);
                }
                InterfaceC2287851Ea4 interfaceC2287851Ea4 = this.p2;
                if (interfaceC2287851Ea4 != null && interfaceC2287851Ea4.getView() == viewLIZJ) {
                    if (!isInEditMode() || !this.H || !LJIIZILJ(this.B)) {
                        z4 = false;
                    }
                    View view3 = this.p2.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    } else {
                        marginLayoutParams = V3;
                    }
                    C2287831Ea2 spinnerStyle = this.p2.getSpinnerStyle();
                    int i14 = marginLayoutParams.leftMargin;
                    int measuredHeight3 = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.L1;
                    if (this.S && this.T && this.G && this.u2 != null && this.p2.getSpinnerStyle() == C2287831Ea2.LIZJ && LJIIZILJ(this.B)) {
                        View view4 = this.u2.a;
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                            i6 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                        } else {
                            i6 = 0;
                        }
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + i6;
                    }
                    if (spinnerStyle == C2287831Ea2.LJFF) {
                        measuredHeight3 = marginLayoutParams.topMargin - this.L1;
                    } else {
                        if (!z4 && spinnerStyle != C2287831Ea2.LJ && spinnerStyle != C2287831Ea2.LIZLLL) {
                            if (spinnerStyle.LIZIZ && this.b < 0) {
                                if (LJIIZILJ(this.B)) {
                                    i5 = -this.b;
                                } else {
                                    i5 = 0;
                                }
                                iMax = Math.max(i5, 0);
                            }
                        } else {
                            iMax = this.y1;
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i14, measuredHeight3, view3.getMeasuredWidth() + i14, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }
}
