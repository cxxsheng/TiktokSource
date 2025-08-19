package com.ss.android.ugc.aweme.poi.player.photo;

import X.C0XGY;
import X.C0XNL;
import X.C15X2;
import X.C1661630tEU;
import X.C1898590zOg;
import X.InterfaceC1661780tEj;
import X.InterfaceC1898620zOj;
import X.InterfaceC20575915Wo;
import X.InterfaceC20576015Wp;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.model.ProgressBarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.player.PoiPlayer;
import com.ss.android.ugc.aweme.poi.player.api.PlayState;
import com.ss.android.ugc.aweme.poi.player.photo.SlidesPhotosView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class SlidesPhotosView implements InterfaceC20576015Wp, InterfaceC1898620zOj, View.OnClickListener {
    public final ViewGroup a;
    public final Function1<View, Unit> b;
    public InterfaceC20575915Wo c;
    public InterfaceC1898620zOj d;
    public SlidesPhotosViewConfig e;
    public int f;
    public PlayState g;
    public final View h;
    public final ViewPager2 i;
    public final View j;
    public boolean k;
    public final C1898590zOg l;

    /* renamed from: m, reason: collision with root package name */
    public final PoiSlidesPhotosProgressBar f11740m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final AtomicBoolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C1661630tEU f11741t;
    public C15X2 u;
    public final CopyOnWriteArrayList<ViewPager2.OnPageChangeCallback> v;
    public final CopyOnWriteArrayList<View.OnAttachStateChangeListener> w;

    public final void LJII() {
        this.f11741t.LJIIIIZZ(false);
        this.i.endFakeDrag();
        PlayState playState = this.g;
        PlayState playState2 = PlayState.PLAY_STATE_STOPPED;
        if (playState != playState2) {
            this.g = playState2;
            InterfaceC20575915Wo interfaceC20575915Wo = this.c;
            if (interfaceC20575915Wo != null) {
                interfaceC20575915Wo.LIZJ(playState2);
            }
        }
    }

    public final void LIZIZ() {
        this.i.setUserInputEnabled(this.e.getDragEnabled());
        this.i.setOrientation(this.e.getOrientation());
        if (this.e.getShowProgressBar() && this.f > 1) {
            this.f11740m.setVisibility(0);
        }
        C1661630tEU c1661630tEU = this.f11741t;
        long photoPlayDuration = this.e.getPhotoPlayDuration();
        c1661630tEU.b = photoPlayDuration;
        c1661630tEU.d = (c1661630tEU.c / photoPlayDuration) * 100.0f;
        C1661630tEU c1661630tEU2 = this.f11741t;
        long progressInterval = this.e.getProgressInterval();
        c1661630tEU2.c = progressInterval;
        c1661630tEU2.d = (progressInterval / c1661630tEU2.b) * 100.0f;
    }

    @Override // X.InterfaceC1898620zOj
    public final void onLoading(String urlStruct) {
        Intrinsics.checkNotNullParameter(urlStruct, "urlStruct");
        InterfaceC1898620zOj interfaceC1898620zOj = this.d;
        if (interfaceC1898620zOj != null) {
            interfaceC1898620zOj.onLoading(urlStruct);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, SlidesPhotosView.class.getName());
            LIZJ(this, view);
        }
    }

    public static void LJFF(SlidesPhotosView slidesPhotosView) {
        int itemCount;
        int itemCount2;
        slidesPhotosView.LJII();
        int currentItem = slidesPhotosView.i.getCurrentItem();
        if (slidesPhotosView.l.getItemCount() > 0) {
            itemCount = currentItem % slidesPhotosView.l.getItemCount();
        } else {
            itemCount = currentItem;
        }
        if (itemCount != 0) {
            if (slidesPhotosView.e.getEnableLoop()) {
                if (slidesPhotosView.l.getItemCount() > 0) {
                    itemCount2 = currentItem % slidesPhotosView.l.getItemCount();
                } else {
                    itemCount2 = currentItem;
                }
                slidesPhotosView.LJI(currentItem - itemCount2, false, 0L);
            } else {
                slidesPhotosView.LJI(0, false, 0L);
            }
        }
        slidesPhotosView.f11740m.LIZJ(0);
    }

    @Override // X.InterfaceC1898620zOj
    public final void onFailed(String urlStruct, Throwable th) {
        Intrinsics.checkNotNullParameter(urlStruct, "urlStruct");
        InterfaceC1898620zOj interfaceC1898620zOj = this.d;
        if (interfaceC1898620zOj != null) {
            interfaceC1898620zOj.onFailed(urlStruct, th);
        }
    }

    @Override // X.InterfaceC20576015Wp
    public final void LIZ(int i, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        ViewGroup viewGroup = this.a;
        if (viewGroup.indexOfChild(this.h) == -1) {
            viewGroup.addView(this.h, i, layoutParams);
        }
    }

    @Override // X.InterfaceC1898620zOj
    public final void LJ(int i, String urlStruct) {
        InterfaceC20575915Wo interfaceC20575915Wo;
        Intrinsics.checkNotNullParameter(urlStruct, "urlStruct");
        InterfaceC1898620zOj interfaceC1898620zOj = this.d;
        if (interfaceC1898620zOj != null) {
            interfaceC1898620zOj.LJ(i, urlStruct);
        }
        if (!this.s.getAndSet(true) && (interfaceC20575915Wo = this.c) != null) {
            interfaceC20575915Wo.onRenderStart();
        }
    }

    public static void LIZJ(SlidesPhotosView slidesPhotosView, View view) {
        String simpleName;
        slidesPhotosView.k = false;
        Function1<View, Unit> function1 = slidesPhotosView.b;
        if (function1 != null) {
            function1.invoke(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(slidesPhotosView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.pho.sli13", "com_ss_android_ugc_aweme_poi_player_photo_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJI(final int i, final boolean z, long j) {
        if (this.i.isFakeDragging()) {
            this.i.endFakeDrag();
        }
        if (j > 0) {
            TimonTransmit.android_view_View_postDelayed(this.i, new Runnable() { // from class: com.ss.android.ugc.aweme.poi.player.photo.SlidesPhotosView$setCurrentPosition$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2 = z;
                    if (z2) {
                        ViewPager2 viewPager2 = this.i;
                        Intrinsics.checkNotNullExpressionValue(viewPager2, "access$getMViewPager$p(...)");
                        C0XGY.LIZ(viewPager2, i, this.e.getScrollAnimationDuration(), new ALambdaS873S0100000_42(this, 481), new ALambdaS873S0100000_42(this, 482));
                        return;
                    }
                    this.i.setCurrentItem(i, z2);
                }
            }, j);
        } else {
            if (z) {
                ViewPager2 mViewPager = this.i;
                Intrinsics.checkNotNullExpressionValue(mViewPager, "mViewPager");
                C0XGY.LIZ(mViewPager, i, this.e.getScrollAnimationDuration(), new ALambdaS873S0100000_42(this, 483), new ALambdaS873S0100000_42(this, 484));
                return;
            }
            this.i.setCurrentItem(i, z);
        }
    }

    public SlidesPhotosView(PoiPlayer container, SlidesPhotosViewConfig config, Function1 function1) throws Throwable {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = container;
        this.b = function1;
        Context context = container.getContext();
        this.e = config;
        this.g = PlayState.PLAY_STATE_UNKNOWN;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d299f, container, false);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewPager2 viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_5_res_0x7f0a84e8);
        this.i = viewPager2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_7_res_0x7f0a84ea);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS393S0000000_35.get$arr$(56)));
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: X.15X1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Iterator<View.OnAttachStateChangeListener> it = this.a.w.iterator();
                while (it.hasNext()) {
                    it.next().onViewAttachedToWindow(v);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Iterator<View.OnAttachStateChangeListener> it = this.a.w.iterator();
                while (it.hasNext()) {
                    it.next().onViewDetachedFromWindow(v);
                }
            }
        };
        ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: X.15Wy
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                super.onPageScrollStateChanged(i);
                Iterator<ViewPager2.OnPageChangeCallback> it = this.a.v.iterator();
                while (it.hasNext()) {
                    it.next().onPageScrollStateChanged(i);
                }
                if (i != 0) {
                    if (i == 1) {
                        SlidesPhotosView slidesPhotosView = this.a;
                        slidesPhotosView.p = true ^ slidesPhotosView.i.isFakeDragging();
                        return;
                    }
                    return;
                }
                this.a.p = false;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                long photoPlayDuration;
                int itemCount = i;
                super.onPageSelected(itemCount);
                Iterator<ViewPager2.OnPageChangeCallback> it = this.a.v.iterator();
                while (it.hasNext()) {
                    it.next().onPageSelected(itemCount);
                }
                SlidesPhotosView slidesPhotosView = this.a;
                InterfaceC20575915Wo interfaceC20575915Wo = slidesPhotosView.c;
                if (interfaceC20575915Wo != null) {
                    interfaceC20575915Wo.onProgressUpdate(itemCount, slidesPhotosView.l.getItemCount());
                }
                SlidesPhotosView slidesPhotosView2 = this.a;
                slidesPhotosView2.o = itemCount;
                if (slidesPhotosView2.l.getItemCount() > 0) {
                    itemCount %= slidesPhotosView2.l.getItemCount();
                }
                slidesPhotosView2.n = itemCount;
                if (this.a.e.getStopByDrag()) {
                    SlidesPhotosView slidesPhotosView3 = this.a;
                    if (slidesPhotosView3.p) {
                        slidesPhotosView3.q = true;
                    }
                }
                if (this.a.e.getAutoPlayEnabled() && !this.a.q) {
                    SlidesPhotosView slidesPhotosView4 = this.a;
                    C1661630tEU c1661630tEU = slidesPhotosView4.f11741t;
                    if (c1661630tEU.g) {
                        if (c1661630tEU.h) {
                            c1661630tEU.LIZIZ();
                            SlidesPhotosView slidesPhotosView5 = this.a;
                            SlidesPhotosView.LIZLLL(slidesPhotosView5, slidesPhotosView5.n, 0.0f, 0.0f, 0L, false, 24);
                        } else {
                            if (slidesPhotosView4.n != 0 && !slidesPhotosView4.p) {
                                photoPlayDuration = slidesPhotosView4.e.getPhotoPlayDuration() + this.a.e.getScrollAnimationDuration();
                            } else {
                                photoPlayDuration = slidesPhotosView4.e.getPhotoPlayDuration();
                            }
                            SlidesPhotosView slidesPhotosView6 = this.a;
                            slidesPhotosView6.q = false;
                            slidesPhotosView6.f11741t.LJI(photoPlayDuration, true, true, false);
                        }
                    }
                } else {
                    SlidesPhotosView slidesPhotosView7 = this.a;
                    if (slidesPhotosView7.q) {
                        slidesPhotosView7.f11741t.LJIIIIZZ(false);
                    }
                    SlidesPhotosView slidesPhotosView8 = this.a;
                    SlidesPhotosView.LIZLLL(slidesPhotosView8, slidesPhotosView8.n, 100.0f, 100.0f, 0L, slidesPhotosView8.q, 8);
                }
                this.a.r = false;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                int itemCount;
                super.onPageScrolled(i, f, i2);
                Iterator<ViewPager2.OnPageChangeCallback> it = this.a.v.iterator();
                while (it.hasNext()) {
                    it.next().onPageScrolled(i, f, i2);
                }
                SlidesPhotosView slidesPhotosView = this.a;
                if (slidesPhotosView.l.getItemCount() > 0) {
                    itemCount = i % slidesPhotosView.l.getItemCount();
                } else {
                    itemCount = i;
                }
                if (i == 0 && f == 0.0f && this.a.r) {
                    onPageSelected(itemCount);
                }
            }
        };
        C1898590zOg c1898590zOg = new C1898590zOg();
        c1898590zOg.b = this;
        c1898590zOg.c = this;
        this.l = c1898590zOg;
        PoiSlidesPhotosProgressBar poiSlidesPhotosProgressBar = (PoiSlidesPhotosProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_6_res_0x7f0a84e9);
        poiSlidesPhotosProgressBar.setProgressBarConfig(new ProgressBarConfig());
        this.f11740m = poiSlidesPhotosProgressBar;
        this.r = true;
        this.s = new AtomicBoolean(false);
        InterfaceC1661780tEj interfaceC1661780tEj = new InterfaceC1661780tEj() { // from class: X.15X0
            @Override // X.InterfaceC1661780tEj
            public final boolean checkTaskEnable() {
                if (this.LIZ.e.getAutoPlayEnabled()) {
                    C15X2 c15x2 = this.LIZ.u;
                    if (c15x2 != null) {
                        c15x2.checkTaskEnable();
                        return true;
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1661780tEj
            public final void LIZ(float f, long j, float f2) {
                SlidesPhotosView slidesPhotosView = this.LIZ;
                SlidesPhotosView.LIZLLL(slidesPhotosView, slidesPhotosView.n, f, f2, j, false, 16);
                if (f == 100.0f) {
                    SlidesPhotosView slidesPhotosView2 = this.LIZ;
                    C15X2 c15x2 = slidesPhotosView2.u;
                    if (c15x2 != null) {
                        c15x2.onPlayCompleted();
                    }
                    int itemCount = slidesPhotosView2.l.getItemCount();
                    int i = slidesPhotosView2.o + 1;
                    if (!slidesPhotosView2.p && itemCount > 1) {
                        C15X2 c15x22 = slidesPhotosView2.u;
                        if (c15x22 != null) {
                            c15x22.checkNextEnabled();
                        }
                        if ((i >= itemCount && !slidesPhotosView2.e.getEnableLoop()) || (slidesPhotosView2.e.getEnableLoop() && i >= 10000)) {
                            InterfaceC20575915Wo interfaceC20575915Wo = slidesPhotosView2.c;
                            if (interfaceC20575915Wo != null) {
                                interfaceC20575915Wo.onPlayCompleted();
                            }
                            C15X2 c15x23 = slidesPhotosView2.u;
                            if (c15x23 != null) {
                                c15x23.checkRepeatEnabled();
                                slidesPhotosView2.LJI(0, false, 0L);
                                return;
                            }
                            return;
                        }
                        slidesPhotosView2.LJI(i, true, 0L);
                    }
                }
            }
        };
        C1661630tEU c1661630tEU = new C1661630tEU();
        c1661630tEU.f = interfaceC1661780tEj;
        this.f11741t = c1661630tEU;
        this.v = new CopyOnWriteArrayList<>();
        this.w = new CopyOnWriteArrayList<>();
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.addOnAttachStateChangeListener(onAttachStateChangeListener);
        viewPager2.registerOnPageChangeCallback(onPageChangeCallback);
        viewPager2.setAdapter(c1898590zOg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 0);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && (recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        LIZIZ();
    }

    public static void LIZLLL(SlidesPhotosView slidesPhotosView, int i, float f, float f2, long j, boolean z, int i2) {
        long j2 = j;
        if ((i2 & 8) != 0) {
            j2 = 300;
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        if (!slidesPhotosView.k) {
            if (slidesPhotosView.e.getShowProgressBar() && slidesPhotosView.f > 1) {
                if (slidesPhotosView.e.getAutoPlayEnabled() && !z) {
                    PoiSlidesPhotosProgressBar.LIZLLL(slidesPhotosView.f11740m, i, f2 / 100.0f, j2, 8);
                } else {
                    slidesPhotosView.f11740m.LJ(f2 / 100.0f, i);
                }
            }
            C15X2 c15x2 = slidesPhotosView.u;
            if (c15x2 != null) {
                c15x2.LIZ();
            }
        }
    }
}
