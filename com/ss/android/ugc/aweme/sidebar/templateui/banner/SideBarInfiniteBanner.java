package com.ss.android.ugc.aweme.sidebar.templateui.banner;

import X.AbstractC547750LTm;
import X.C0XHE;
import X.C0XHG;
import X.C0XHH;
import X.C0XHI;
import X.C0XNL;
import X.C1BQX;
import X.C1EDI;
import X.C547770LTo;
import X.C551070Lcc;
import X.InterfaceC547740LTl;
import X.InterfaceC850780XIz;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.sidebar.templateui.banner.SideBarInfiniteBanner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarInfiniteBanner extends RadiusLayout implements InterfaceC547740LTl, InterfaceC850780XIz {
    public ViewPager2.OnPageChangeCallback A;
    public C0XHE B;
    public int C;
    public boolean D;
    public boolean E;
    public long h;
    public long i;
    public final Lazy j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12689m;
    public boolean n;
    public DuxCarouselIndicator o;
    public List<C547770LTo> p;
    public boolean q;
    public boolean r;
    public final C0XHI s;

    /* renamed from: t, reason: collision with root package name */
    public final C0XHG f12690t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final MutableLiveData<Integer> y;
    public final Lazy z;

    public final long getAutoPlayInternal() {
        return this.h;
    }

    public final long getAutoPlayInternalAfterUserTouch() {
        return this.i;
    }

    @Override // X.InterfaceC547740LTl
    public long getAutoSwitchIntervalMs() {
        return this.h;
    }

    @Override // X.InterfaceC547740LTl
    public LiveData<Integer> getSelectedFakePosition() {
        return this.y;
    }

    @Override // X.InterfaceC547740LTl
    public final void LIZ() {
        this.w = true;
        LJIIIZ();
    }

    @Override // X.InterfaceC850780XIz
    public int getCount() {
        return getItemCount();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJIIIZ();
    }

    private final CompositePageTransformer getCompositePageTransformer() {
        return (CompositePageTransformer) this.z.getValue();
    }

    public final C551070Lcc getAdapter() {
        return (C551070Lcc) this.f12689m.getValue();
    }

    public final int getCurrentItem() {
        return getViewPager2().getCurrentItem() % getItemCount();
    }

    public final int getFakeItemCount() {
        return getAdapter().getItemCount();
    }

    public final ViewPager2 getViewPager2() {
        return (ViewPager2) this.j.getValue();
    }

    public final int getItemCount() {
        if (getAdapter().e.size() == 1) {
            return 1;
        }
        return r2.e.size() - 2;
    }

    @Override // X.InterfaceC850780XIz
    public final void LIZJ() {
        if (this.x || this.u) {
            this.l = false;
            this.k = -1L;
            this.x = false;
            Handler handler = getHandler();
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, this.s);
            }
            Handler handler2 = getHandler();
            if (handler2 != null) {
                QmiHandler.removeCallbacks2(handler2, this.f12690t);
            }
            this.u = false;
        }
    }

    @Override // X.InterfaceC850780XIz
    public final void LJ() {
        if (!this.q || this.x || this.u || getItemCount() <= 1) {
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.f12690t);
        }
        Handler handler2 = getHandler();
        if (handler2 != null) {
            handler2.postDelayed(this.f12690t, this.h);
        }
        if (getHandler() != null) {
            this.u = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0XHE, androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback] */
    public final void initViewPager2() {
        addView(getViewPager2(), new FrameLayout.LayoutParams(-1, -1));
        getViewPager2().setPageTransformer(getCompositePageTransformer());
        ?? r1 = new ViewPager2.OnPageChangeCallback() { // from class: X.0XHE
            public int a = -1;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                View viewLJIIJ;
                View viewLJIIJ2;
                if (i == 0) {
                    SideBarInfiniteBanner sideBarInfiniteBanner = this.b;
                    if (sideBarInfiniteBanner.getFakeItemCount() != 1) {
                        int currentItem = sideBarInfiniteBanner.getViewPager2().getCurrentItem();
                        if (currentItem == 0) {
                            sideBarInfiniteBanner.getViewPager2().setCurrentItem(sideBarInfiniteBanner.getFakeItemCount() - 2, false);
                            if (sideBarInfiniteBanner.E && (viewLJIIJ2 = sideBarInfiniteBanner.LJIIJ(sideBarInfiniteBanner.getFakeItemCount() - 2)) != null) {
                                viewLJIIJ2.setTranslationX(0.0f);
                                sideBarInfiniteBanner.E = false;
                            }
                        } else if (currentItem == sideBarInfiniteBanner.getFakeItemCount() - 1) {
                            sideBarInfiniteBanner.getViewPager2().setCurrentItem(1, false);
                            if (sideBarInfiniteBanner.D && (viewLJIIJ = sideBarInfiniteBanner.LJIIJ(1)) != null) {
                                viewLJIIJ.setTranslationX(0.0f);
                                sideBarInfiniteBanner.D = false;
                            }
                        }
                    }
                }
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.b.A;
                if (onPageChangeCallback != null) {
                    onPageChangeCallback.onPageScrollStateChanged(i);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                int i2;
                this.a = i;
                if (this.b.getFakeItemCount() == 1 || (i != 0 && i != this.b.getFakeItemCount() - 1)) {
                    if (this.b.A != null) {
                        if (i == r1.getFakeItemCount() - 2) {
                            i2 = 0;
                        } else {
                            i2 = i;
                        }
                        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.b.A;
                        if (onPageChangeCallback != null) {
                            onPageChangeCallback.onPageSelected(i2);
                        }
                    }
                    this.b.y.setValue(Integer.valueOf(i));
                }
                this.b.w = false;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                View viewLJIIJ;
                int i3;
                int i4;
                if (this.a != -1) {
                    int itemCount = this.b.getAdapter().getItemCount();
                    SideBarInfiniteBanner sideBarInfiniteBanner = this.b;
                    boolean z = sideBarInfiniteBanner.E;
                    if (!z && this.a == 1 && i == 0 && f != 0.0f) {
                        int i5 = itemCount - 2;
                        View viewLJIIJ2 = sideBarInfiniteBanner.LJIIJ(i5);
                        if (viewLJIIJ2 != null) {
                            SideBarInfiniteBanner sideBarInfiniteBanner2 = this.b;
                            viewLJIIJ2.setTranslationX((-viewLJIIJ2.getWidth()) * i5);
                            sideBarInfiniteBanner2.E = true;
                        }
                    } else {
                        boolean z2 = sideBarInfiniteBanner.D;
                        if (!z2 && this.a == itemCount - 2 && i == i4 && f != 0.0f) {
                            View viewLJIIJ3 = sideBarInfiniteBanner.LJIIJ(1);
                            if (viewLJIIJ3 != null) {
                                SideBarInfiniteBanner sideBarInfiniteBanner3 = this.b;
                                viewLJIIJ3.setTranslationX(viewLJIIJ3.getWidth() * i4);
                                sideBarInfiniteBanner3.D = true;
                            }
                        } else if (z && this.a == itemCount - 3 && i == i3 && f != 0.0f) {
                            View viewLJIIJ4 = sideBarInfiniteBanner.LJIIJ(i + 1);
                            if (viewLJIIJ4 != null) {
                                SideBarInfiniteBanner sideBarInfiniteBanner4 = this.b;
                                viewLJIIJ4.setTranslationX(0.0f);
                                sideBarInfiniteBanner4.E = false;
                            }
                        } else if (z2 && this.a == 2 && i == 1 && f != 0.0f && (viewLJIIJ = sideBarInfiniteBanner.LJIIJ(i)) != null) {
                            SideBarInfiniteBanner sideBarInfiniteBanner5 = this.b;
                            viewLJIIJ.setTranslationX(0.0f);
                            sideBarInfiniteBanner5.D = false;
                        }
                    }
                }
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.b.A;
                if (onPageChangeCallback != null) {
                    onPageChangeCallback.onPageScrolled(i, f, i2);
                }
            }
        };
        getViewPager2().registerOnPageChangeCallback(r1);
        this.B = r1;
        ViewCompat.setAccessibilityDelegate(getViewPager2(), new AccessibilityDelegateCompat() { // from class: X.0XHF
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                int size = 1;
                if (event.getEventType() == 4096) {
                    C551070Lcc adapter = this.a.getAdapter();
                    if (adapter.e.size() != 1) {
                        size = adapter.e.size() - 2;
                    }
                    event.setItemCount(size);
                    if (size > 0) {
                        event.setFromIndex(this.a.getViewPager2().getCurrentItem() % size);
                        event.setToIndex(this.a.getViewPager2().getCurrentItem() % size);
                    }
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }
        });
    }

    public final void LJIIIZ() {
        View viewLJIIJ;
        if (this.x && this.h > 0) {
            if (this.v) {
                C1EDI.LIZ("检查换页：正在拖动，不换页");
                return;
            }
            if (!isAttachedToWindow()) {
                C1EDI.LIZ("剥离window，不换页");
                return;
            }
            if (this.l) {
                this.l = false;
                Handler handler = getHandler();
                if (handler != null) {
                    QmiHandler.removeCallbacks2(handler, this.s);
                }
                Handler handler2 = getHandler();
                if (handler2 != null) {
                    handler2.postDelayed(this.s, this.i);
                }
                C1EDI.LIZ("用户操作了，延迟换页");
                return;
            }
            if (SystemClock.uptimeMillis() - this.k < this.i) {
                C1EDI.LIZ("等待延迟换页");
                return;
            }
            if (this.w) {
                if (getFakeItemCount() != 1) {
                    int currentItem = getViewPager2().getCurrentItem() + 1;
                    int itemCount = getAdapter().getItemCount();
                    if (currentItem == itemCount - 1 && !this.D) {
                        View viewLJIIJ2 = LJIIJ(1);
                        if (viewLJIIJ2 != null) {
                            viewLJIIJ2.setTranslationX(viewLJIIJ2.getWidth() * (itemCount - 2));
                            this.D = true;
                        }
                    } else if (currentItem == itemCount - 2 && this.E && (viewLJIIJ = LJIIJ(currentItem)) != null) {
                        viewLJIIJ.setTranslationX(0.0f);
                        this.E = false;
                    }
                    getViewPager2().setCurrentItem(getViewPager2().getCurrentItem() + 1, true);
                    return;
                }
                return;
            }
            C1EDI.LIZ("检查换页：不是业务触发的，不换页");
            return;
        }
        C1EDI.LIZ("检查换页：开关 false，不换页");
    }

    public final void setAutoPlayInternal(long j) {
        this.h = j;
    }

    public final void setAutoPlayInternalAfterUserTouch(long j) {
        this.i = j;
    }

    public final void setStartPosition(int i) {
        this.C = i;
    }

    public final void setOnPageChangeListener(ViewPager2.OnPageChangeCallback onPageChangeListener) {
        Intrinsics.checkNotNullParameter(onPageChangeListener, "onPageChangeListener");
        this.A = onPageChangeListener;
    }

    public final int LJIIJJI(int i) {
        if (getFakeItemCount() == 1) {
            return 0;
        }
        if (i <= 0) {
            return getFakeItemCount() - 2;
        }
        if (i < getItemCount()) {
            return i;
        }
        return getFakeItemCount() - 3;
    }

    public final View LJIIJ(int i) {
        ViewParent parent;
        if (i < 0 || i >= getAdapter().getItemCount()) {
            return null;
        }
        View realView = getAdapter().e.get(i).a.getRealView();
        if (realView != null) {
            parent = realView.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return null;
        }
        return (View) parent;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.v = true;
        } else if (action == 1 || action == 3) {
            this.v = false;
            this.k = SystemClock.uptimeMillis();
            this.l = true;
            LJIIIZ();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.dux.widget.RadiusLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.ban.sid10", "com_ss_android_ugc_aweme_sidebar_templateui_banner_SideBarInfiniteBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC850780XIz
    public final void setCurrentItem(int i) {
        View viewLJIIJ;
        DuxCarouselIndicator duxCarouselIndicator;
        if (getFakeItemCount() != 1 && getViewPager2().getScrollState() == 0) {
            try {
                int iLJIIJJI = LJIIJJI(i);
                if (iLJIIJJI == 1 && this.D) {
                    View viewLJIIJ2 = LJIIJ(iLJIIJJI);
                    if (viewLJIIJ2 != null) {
                        viewLJIIJ2.setTranslationX(0.0f);
                        this.D = false;
                    }
                } else if (iLJIIJJI == getFakeItemCount() - 2 && this.E && (viewLJIIJ = LJIIJ(iLJIIJJI)) != null) {
                    viewLJIIJ.setTranslationX(0.0f);
                    this.E = false;
                }
                getViewPager2().setCurrentItem(iLJIIJJI, false);
                if (this.n && (duxCarouselIndicator = this.o) != null) {
                    duxCarouselIndicator.LJ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.ban.sid10", "secuit", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
    }

    public final void setIndicator(int i) {
        if (i <= 1) {
            DuxCarouselIndicator duxCarouselIndicator = this.o;
            if (duxCarouselIndicator != null) {
                ViewExtensionsKt.LJIIIZ(duxCarouselIndicator);
            }
            this.o = null;
            return;
        }
        if (this.o == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxCarouselIndicator duxCarouselIndicator2 = new DuxCarouselIndicator(context, null, 14);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = DuxUnitExtensionKt.dp2px(6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxCarouselIndicator2, layoutParams);
            duxCarouselIndicator2.setDotsColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxCarouselIndicator2.getContext(), R.color.__res_0x7f060097));
            duxCarouselIndicator2.setSelectedDotColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxCarouselIndicator2.getContext(), R.color.__res_0x7f060096));
            duxCarouselIndicator2.setDotsClickable(false);
            this.n = true;
            this.o = duxCarouselIndicator2;
        }
        DuxCarouselIndicator duxCarouselIndicator3 = this.o;
        if (duxCarouselIndicator3 != null) {
            duxCarouselIndicator3.setViewPager2(getViewPager2(), i);
        }
        DuxCarouselIndicator duxCarouselIndicator4 = this.o;
        if (duxCarouselIndicator4 == null || duxCarouselIndicator4.getParent() != null) {
            return;
        }
        addView(duxCarouselIndicator4);
    }

    public final void setData(List<C547770LTo> dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        if (dataSet.isEmpty()) {
            return;
        }
        this.p = dataSet;
        if (dataSet.size() == 1) {
            C551070Lcc adapter = getAdapter();
            adapter.getClass();
            adapter.e = dataSet;
            LIZJ();
        } else {
            ArrayList arrayList = new ArrayList();
            C547770LTo c547770LTo = dataSet.get(0);
            c547770LTo.getClass();
            arrayList.add(C547770LTo.LIZIZ(c547770LTo, 0, true, 11));
            arrayList.addAll(dataSet.subList(1, dataSet.size()));
            arrayList.add(dataSet.get(0));
            C547770LTo c547770LTo2 = dataSet.get(1);
            c547770LTo2.getClass();
            arrayList.add(C547770LTo.LIZIZ(c547770LTo2, 0, true, 11));
            C551070Lcc adapter2 = getAdapter();
            adapter2.getClass();
            adapter2.e = arrayList;
        }
        getViewPager2().setOffscreenPageLimit(dataSet.size() + 1);
        getViewPager2().setAdapter(getAdapter());
        getViewPager2().setCurrentItem(LJIIJJI(this.C), false);
        this.C = 0;
        getViewPager2().requestTransform();
        this.q = true;
    }

    @Override // X.InterfaceC850780XIz
    public final void LJFF(C0XHH removeComponent, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(removeComponent, "removeComponent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        this.C = removeComponent.LJIJI();
        List<C547770LTo> list = this.p;
        if (list != null) {
            int i = 0;
            for (C547770LTo c547770LTo : list) {
                if (!Intrinsics.areEqual(c547770LTo.a, removeComponent)) {
                    C547770LTo c547770LToLIZIZ = C547770LTo.LIZIZ(c547770LTo, i, false, 13);
                    c547770LToLIZIZ.a.Zb(i);
                    arrayList.add(c547770LToLIZIZ);
                    i++;
                }
            }
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData, new data = ");
        sb.append(arrayList);
        c1bqx.LIZLLL("SideBarInfiniteBanner", StringBuilderCache.release(sb));
        this.p = arrayList;
        if (arrayList.size() <= 0) {
            if (!this.r) {
                this.x = false;
                Handler handler = getHandler();
                if (handler != null) {
                    QmiHandler.removeCallbacks2(handler, this.s);
                }
                Handler handler2 = getHandler();
                if (handler2 != null) {
                    QmiHandler.removeCallbacks2(handler2, this.f12690t);
                }
                Iterator<Map.Entry<AbstractC547750LTm, Unit>> it = getAdapter().d.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getKey().onDetach();
                }
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.B;
                if (onPageChangeCallback != null) {
                    getViewPager2().unregisterOnPageChangeCallback(onPageChangeCallback);
                }
                getViewPager2().setAdapter(null);
                this.r = true;
                return;
            }
            return;
        }
        setData(arrayList);
        setIndicator(arrayList.size());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0XHI] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0XHG] */
    public SideBarInfiniteBanner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = PageSessionHandleDelay.DEFAULT;
        this.i = 6000L;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 793));
        this.k = -1L;
        this.f12689m = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 697));
        this.s = new Runnable() { // from class: X.0XHI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIZ();
            }
        };
        this.f12690t = new Runnable() { // from class: X.0XHG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SideBarInfiniteBanner sideBarInfiniteBanner = this.a;
                sideBarInfiniteBanner.x = true;
                sideBarInfiniteBanner.u = false;
                sideBarInfiniteBanner.LJIIIZ();
            }
        };
        this.y = new MutableLiveData<>(0);
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(555));
    }
}
