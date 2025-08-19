package com.ss.android.ugc.aweme.emoji.store.store;

import X.AbstractC1742880vLX;
import X.C0XNL;
import X.C21431118nC;
import X.RunnableC21431018nB;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.store.store.BannerViewPager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BannerViewPager extends RelativeLayout implements ByteXGenericLifecycleObserver {
    public final Context a;
    public LinearLayout b;
    public ViewPager2 c;
    public AbstractC1742880vLX<?, ?> d;
    public final CompositePageTransformer e;
    public MarginPageTransformer f;
    public int g;
    public int h;
    public final TransmitHandler i;
    public final RunnableC21431018nB j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9700m;
    public boolean n;
    public int o;
    public int p;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f9701t;
    public final C21431118nC u;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop(lifecycleOwner);
        }
    }

    public final void LIZLLL() {
        if (this.l && this.d != null && this.h > 1) {
            QmiHandler.removeCallbacks2(this.i, this.j);
            this.i.postDelayed(this.j, this.k);
        }
    }

    public final void LIZIZ() {
        int i;
        ViewPager2 viewPager2 = null;
        if (this.f9700m && (i = this.h) > 1) {
            this.g = 250 - (250 % i);
            ViewPager2 viewPager22 = this.c;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            } else {
                viewPager2 = viewPager22;
            }
            viewPager2.setCurrentItem(this.g, false);
            return;
        }
        ViewPager2 viewPager23 = this.c;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager2 = viewPager23;
        }
        viewPager2.setCurrentItem(0, false);
        this.g = 0;
    }

    public final void LIZ() {
        int i;
        boolean z;
        RecyclerView recyclerView;
        AbstractC1742880vLX<?, ?> abstractC1742880vLX = this.d;
        if (abstractC1742880vLX != null) {
            int size = ((ArrayList) abstractC1742880vLX.a).size();
            if (size <= 0) {
                return;
            }
            this.h = size;
            ViewPager2 viewPager2 = null;
            if (size < 2) {
                LinearLayout linearLayout = this.b;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIndicatorLayout");
                    linearLayout = null;
                }
                linearLayout.setVisibility(8);
            } else {
                LinearLayout linearLayout2 = this.b;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIndicatorLayout");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(0);
                LinearLayout linearLayout3 = this.b;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIndicatorLayout");
                    linearLayout3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
                if (this.n && (i = this.h) > 1) {
                    int i2 = 0;
                    do {
                        ImageView imageView = new ImageView(this.a);
                        imageView.setImageResource(this.f9701t);
                        if (i2 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        imageView.setSelected(z);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        int i3 = this.r;
                        layoutParams.setMargins(i3, i3, i3, this.s);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                        LinearLayout linearLayout4 = this.b;
                        if (linearLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIndicatorLayout");
                            linearLayout4 = null;
                        }
                        linearLayout4.addView(imageView);
                        i2++;
                    } while (i2 < i);
                }
            }
            if (this.d != null) {
                QmiHandler.removeCallbacks2(this.i, this.j);
                if (this.p != -1) {
                    ViewPager2 viewPager22 = this.c;
                    if (viewPager22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                        viewPager22 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager22, 0);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && (recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                        int i4 = this.o + this.p;
                        recyclerView.setPadding(i4, 0, i4, 0);
                        recyclerView.setClipToPadding(false);
                    }
                }
                AbstractC1742880vLX<?, ?> abstractC1742880vLX2 = this.d;
                if (abstractC1742880vLX2 != null) {
                    abstractC1742880vLX2.b = this.f9700m;
                }
                ViewPager2 viewPager23 = this.c;
                if (viewPager23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    viewPager23 = null;
                }
                viewPager23.setAdapter(this.d);
                LIZIZ();
                ViewPager2 viewPager24 = this.c;
                if (viewPager24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    viewPager24 = null;
                }
                viewPager24.unregisterOnPageChangeCallback(this.u);
                ViewPager2 viewPager25 = this.c;
                if (viewPager25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    viewPager25 = null;
                }
                viewPager25.registerOnPageChangeCallback(this.u);
                ViewPager2 viewPager26 = this.c;
                if (viewPager26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                } else {
                    viewPager2 = viewPager26;
                }
                viewPager2.setOffscreenPageLimit(this.q);
                LIZLLL();
                LIZIZ();
                return;
            }
            throw new NullPointerException("You must set adapter for BannerViewPager");
        }
        throw new NullPointerException("You must set adapter for BannerViewPager");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart(LifecycleOwner lifecycleOwner) {
        LIZLLL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop(LifecycleOwner lifecycleOwner) {
        QmiHandler.removeCallbacks2(this.i, this.j);
    }

    public final void LIZJ(float f) {
        CompositePageTransformer compositePageTransformer;
        this.o = (int) UIUtils.dip2Px(getContext(), f);
        MarginPageTransformer marginPageTransformer = this.f;
        if (marginPageTransformer != null && (compositePageTransformer = this.e) != null) {
            compositePageTransformer.removeTransformer(marginPageTransformer);
        }
        MarginPageTransformer marginPageTransformer2 = new MarginPageTransformer(this.o);
        CompositePageTransformer compositePageTransformer2 = this.e;
        if (compositePageTransformer2 != null) {
            compositePageTransformer2.addTransformer(marginPageTransformer2);
        }
        this.f = marginPageTransformer2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1 || action == 3 || action == 4) {
                LIZLLL();
            }
        } else {
            QmiHandler.removeCallbacks2(this.i, this.j);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.sto.BannerViewPager", "com_ss_android_ugc_aweme_emoji_store_store_BannerViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIndicatorDots(int i) {
        int i2;
        if (this.n && (i2 = this.h) > 1) {
            int i3 = i % i2;
            int i4 = this.g % i2;
            LinearLayout linearLayout = this.b;
            LinearLayout linearLayout2 = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIndicatorLayout");
                linearLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i4).setSelected(false);
            LinearLayout linearLayout3 = this.b;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIndicatorLayout");
            } else {
                linearLayout2 = linearLayout3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i3).setSelected(true);
            this.g = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.18nC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.18nB] */
    public BannerViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.a = context2;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BannerViewPager_<init>_mHandler");
        this.i = transmitHandler;
        this.j = new Runnable() { // from class: X.18nB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPager2 viewPager2 = this.a.c;
                ViewPager2 viewPager22 = null;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    viewPager2 = null;
                }
                int currentItem = viewPager2.getCurrentItem();
                BannerViewPager bannerViewPager = this.a;
                boolean z = true;
                if (bannerViewPager.f9700m) {
                    ViewPager2 viewPager23 = bannerViewPager.c;
                    if (viewPager23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    } else {
                        viewPager22 = viewPager23;
                    }
                    viewPager22.setCurrentItem(currentItem + 1);
                } else if (currentItem == bannerViewPager.h - 1) {
                    ViewPager2 viewPager24 = bannerViewPager.c;
                    if (viewPager24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    } else {
                        viewPager22 = viewPager24;
                    }
                    if (this.a.h != 2) {
                        z = false;
                    }
                    viewPager22.setCurrentItem(0, z);
                } else {
                    ViewPager2 viewPager25 = bannerViewPager.c;
                    if (viewPager25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    } else {
                        viewPager22 = viewPager25;
                    }
                    viewPager22.setCurrentItem(currentItem + 1);
                }
                BannerViewPager bannerViewPager2 = this.a;
                bannerViewPager2.i.postDelayed(this, bannerViewPager2.k);
            }
        };
        this.k = PageSessionHandleDelay.DEFAULT;
        this.p = -1;
        this.q = 1;
        this.r = (int) UIUtils.dip2Px(getContext(), 5.0f);
        this.s = (int) UIUtils.dip2Px(getContext(), 6.0f);
        this.f9701t = R.drawable.im_banner_tab_bg;
        this.u = new ViewPager2.OnPageChangeCallback() { // from class: X.18nC
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                super.onPageScrollStateChanged(i);
                this.a.getClass();
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                super.onPageSelected(i);
                BannerViewPager bannerViewPager = this.a;
                if (bannerViewPager.d != null) {
                    bannerViewPager.getClass();
                    bannerViewPager.setIndicatorDots(i);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
                BannerViewPager bannerViewPager = this.a;
                if (bannerViewPager.d != null) {
                    bannerViewPager.getClass();
                }
            }
        };
        RelativeLayout.inflate(getContext(), R.layout.__res_0x7f0d0f95, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y6s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ViewPager2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y6t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        this.e = compositePageTransformer;
        ViewPager2 viewPager2 = this.c;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setPageTransformer(compositePageTransformer);
    }
}
