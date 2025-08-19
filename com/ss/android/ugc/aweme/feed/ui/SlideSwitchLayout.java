package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C1226310huM;
import X.InterfaceC1226320huN;
import X.InterfaceC1226330huO;
import X.InterfaceC1226340huP;
import X.InterfaceC1226350huQ;
import android.content.Context;
import android.graphics.Rect;
import android.os.Trace;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.ui.SlideSwitchLayout;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class SlideSwitchLayout extends HorizontalScrollView {
    public static final int s = ScreenUtils.getFixedScreenWidth(AppContextManager.INSTANCE.getApplicationContext());

    /* renamed from: t, reason: collision with root package name */
    public static final int f10101t = ViewConfiguration.getMaximumFlingVelocity();
    public static final int u = UnitUtils.dp2px(500.0d);
    public static final int v = UnitUtils.dp2px(8.0d);
    public boolean a;
    public int b;
    public int c;
    public boolean d;
    public final List<C1226310huM> e;
    public VelocityTracker f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10102m;
    public int n;
    public boolean o;
    public boolean p;
    public Runnable q;
    public InterfaceC1226320huN r;

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i) {
    }

    public void setOnFeedScrollListener(InterfaceC1226340huP interfaceC1226340huP) {
    }

    public void setOnFlingToIndexListener(InterfaceC1226350huQ interfaceC1226350huQ) {
    }

    public void setOnPageChangeListener(InterfaceC1226330huO interfaceC1226330huO) {
    }

    public int getCurrentItem() {
        return this.n;
    }

    public String getCurrentItemName() {
        ((ArrayList) this.e).get(this.n).getClass();
        return null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f = VelocityTracker.obtain();
    }

    private void setCurrentItem(int i) {
        LIZIZ(i);
    }

    public void setCanScroll(boolean z) {
        this.j = z;
    }

    public void setOnFlingEndListener(InterfaceC1226320huN interfaceC1226320huN) {
        this.r = interfaceC1226320huN;
    }

    public void setOverScrollLeftAction(Runnable runnable) {
        this.q = runnable;
    }

    public void setScrowToChildWhenRequestChildFocus(boolean z) {
        this.a = z;
    }

    @Override // android.widget.HorizontalScrollView
    public final int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        if (this.a) {
            return super.computeScrollDeltaToGetChildRectOnScreen(rect);
        }
        return 0;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            setScrollX(this.n * s);
        }
    }

    public final void LIZIZ(final int i) {
        if (i != this.n || getScrollX() != s * i) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0huK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.smoothScrollTo(i * SlideSwitchLayout.s, 0);
                    this.b.l = System.currentTimeMillis();
                    this.b.n = i;
                }
            });
            this.f10102m = true;
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0huL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f10102m = false;
                }
            }, 150L);
        }
    }

    public void setCanScrollToProfile(boolean z) {
        for (int i = 0; i < ((ArrayList) this.e).size(); i++) {
            C1226310huM c1226310huM = (C1226310huM) ((ArrayList) this.e).get(i);
            c1226310huM.getClass();
            if (TextUtils.equals(null, "page_profile")) {
                c1226310huM.LIZ = z;
                return;
            }
        }
    }

    public void setCurrentItem(String str) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= ((ArrayList) this.e).size()) {
                break;
            }
            ((ArrayList) this.e).get(i2).getClass();
            if (TextUtils.equals(str, null)) {
                i = i2;
                break;
            }
            i2++;
        }
        LIZIZ(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r6.g
            int r1 = r7.findPointerIndex(r0)
            r3 = 1
            r0 = -1
            if (r1 == r0) goto L89
            float r0 = r7.getX(r1)
            int r2 = (int) r0
            int r0 = r6.b
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = com.ss.android.ugc.aweme.feed.ui.SlideSwitchLayout.s
            if (r1 > r0) goto L71
            r1 = 1
        L1c:
            int r0 = r6.b
            int r2 = r2 - r0
            if (r2 <= 0) goto L6f
            r5 = 1
        L22:
            if (r1 == 0) goto L89
            int r4 = r6.c
            int r4 = r4 - r2
            int r2 = r6.n
            if (r2 > 0) goto L6b
            if (r2 >= 0) goto L6d
            int r1 = r2 + 1
        L2f:
            if (r4 < 0) goto L69
            java.util.List<X.0huM> r0 = r6.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r2)
            X.0huM r0 = (X.C1226310huM) r0
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L69
            r2 = 1
        L40:
            r0 = 0
            if (r4 > r0) goto L67
            java.util.List<X.0huM> r0 = r6.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            X.0huM r0 = (X.C1226310huM) r0
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L67
            r1 = 1
        L52:
            if (r5 == 0) goto L55
            r1 = r2
        L55:
            if (r2 != 0) goto L64
            boolean r0 = r6.o
            if (r0 != 0) goto L64
            java.lang.Runnable r0 = r6.q
            if (r0 == 0) goto L64
            r6.o = r3
            r0.run()
        L64:
            if (r1 == 0) goto L89
            goto L73
        L67:
            r1 = 0
            goto L52
        L69:
            r2 = 0
            goto L40
        L6b:
            int r2 = r2 + (-1)
        L6d:
            r1 = 0
            goto L2f
        L6f:
            r5 = 0
            goto L22
        L71:
            r1 = 0
            goto L1c
        L73:
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.Exception -> L7a
            if (r0 == 0) goto L89
            return r3
        L7a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ui.sli28"
            java.lang.String r0 = "sup2otoesaf1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
        L89:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.SlideSwitchLayout.LIZ(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.j) {
            if (this.f10102m) {
                z = true;
            } else if (this.l != 0 && System.currentTimeMillis() - this.l < 150) {
                z = this.p;
            } else if (canScrollHorizontally(-1) || canScrollHorizontally(1)) {
                this.p = false;
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            this.p = true;
                        } else {
                            float fAbs = Math.abs(this.h - motionEvent.getX());
                            float fAbs2 = Math.abs(this.i - motionEvent.getY());
                            float f = v;
                            if ((fAbs > f || fAbs2 > f) && this.k) {
                                if (fAbs - fAbs2 >= 0.0f) {
                                    this.p = true;
                                } else {
                                    this.p = false;
                                }
                                this.k = false;
                            }
                        }
                    } else {
                        this.p = false;
                    }
                } else {
                    this.h = (int) motionEvent.getX();
                    this.i = (int) motionEvent.getY();
                    this.g = motionEvent.getPointerId(0);
                    this.b = (int) motionEvent.getX();
                    this.c = getScrollX();
                    super.onTouchEvent(motionEvent);
                    this.k = true;
                }
                z = this.p;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.sli28", "com_ss_android_ugc_aweme_feed_ui_SlideSwitchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // android.widget.HorizontalScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.SlideSwitchLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        if ((-i) != s) {
            super.scrollBy(i, i2);
        }
    }

    public SlideSwitchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = true;
        this.e = new ArrayList(5);
        this.j = true;
        this.k = false;
        this.f10102m = false;
        this.n = 0;
        this.p = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e5S
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                SlideSwitchLayout slideSwitchLayout = this.a;
                if (!slideSwitchLayout.d) {
                    slideSwitchLayout.d = true;
                    slideSwitchLayout.setScrollX(slideSwitchLayout.n * SlideSwitchLayout.s);
                }
                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1079430e5S.class.getName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("predraw false ");
                sb.append(strCheckClassName);
                Trace.beginSection(StringBuilderCache.release(sb));
                OnPreDrawLancet.cancelCount++;
                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("predraw false ");
                sb2.append(strCheckClassName);
                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                    OnPreDrawLancet.cancelCount = 0;
                    int i = OnPreDrawLancet.reportCount;
                    OnPreDrawLancet.reportCount = i + 1;
                    if (i % ReportExperiment.MASK_REPORT == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("OnPreDrawLancet ");
                        sb3.append(strCheckClassName);
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                    }
                }
                Trace.endSection();
                return false;
            }
        });
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        if (i3 == 0 && i == s) {
            setCurrentItem("page_feed");
        } else {
            super.onScrollChanged(i, i2, i3, i4);
        }
    }
}
