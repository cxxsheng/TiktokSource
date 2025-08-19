package com.ss.android.ugc.aweme.poi.nearby.card;

import X.AbstractC1011380cJh;
import X.C03AM;
import X.C0W7D;
import X.C0WOS;
import X.C0XNL;
import X.C1105504Dy;
import X.C1383480lzr;
import X.C1489220okP;
import X.C1913910znO;
import X.C1HG9;
import X.C20744015zf;
import X.C2264731Dds;
import X.C2401111IsM;
import X.C534830KrW;
import X.C817760Vvn;
import X.C823780WDd;
import X.InterfaceC1914010znY;
import X.InterfaceC1914730zoi;
import X.InterfaceC823770WDc;
import X.RunnableC2358961HFr;
import X.RunnableC2358971HFs;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS168S0100000_31;
import Y.AObserverS235S0100000_1;
import Y.AUListenerS232S0100000_50;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.layout.WrapLineFlowLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyNameValuePair;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.collect.net.PoiFeedDetailCollectApi;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.LifeCardDanmakuStruct;
import com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData;
import com.ss.android.ugc.aweme.poi.nearby.card.MobHelper;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.poi.nearby.ui.PoiBarrageLayout;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.poi.widget.PoiGradientAlphaImageView;
import com.ss.android.ugc.aweme.poi.widget.PoiGradientColorView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class PoiDetailCardModulePresenter extends PoiDetailCardWithLynxModulePresenter implements View.OnClickListener, View.OnLongClickListener {
    public AnimationSet B;
    public ValueAnimator C;
    public DmtTextView C1;
    public View D;
    public PoiGradientColorView E;
    public PoiGradientAlphaImageView F;
    public LinearLayout G;
    public PoiBarrageLayout H;
    public DmtTextView H0;
    public DmtTextView H1;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public DmtTextView f11706J;
    public LinearLayout K;
    public DmtTextView L;
    public View L0;
    public SmartImageView L1;
    public View M;
    public DmtTextView N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayout f11707O;
    public LinearLayout P;
    public ImageView P0;
    public PoiGradientColorView P1;
    public SmartImageView Q;
    public DmtTextView R;
    public DmtTextView S;
    public DmtTextView T;
    public PoiGradientColorView T1;
    public DmtButton U;
    public DmtButton V;
    public ImageView V0;
    public DuxBanner V1;
    public BubblePopupWindow W;

    /* renamed from: X, reason: collision with root package name */
    public Space f11708X;

    /* renamed from: Y, reason: collision with root package name */
    public WrapLineFlowLayout f11709Y;
    public ImageView Z;
    public LinearLayout b1;
    public DuxCarouselIndicator b2;
    public Space g1;
    public FrameLayout g2;
    public C1105504Dy h;
    public NearbyFeedCardVM i;
    public NearbyLifeCardStruct p;
    public View p1;
    public Integer r;
    public boolean s;
    public boolean u;
    public ConstraintLayout u1;
    public long v;
    public SmartImageView v1;
    public boolean w;
    public DmtTextView x1;
    public DmtTextView y1;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(250));
    public final int j = C0W7D.LIZ("#161823");
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 587));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 586));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11710m = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(445));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(209));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(208));
    public int q = -1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11711t = true;
    public final Map<Double, Integer> x = new LinkedHashMap();
    public int y = -1;
    public final int z = n0(800.0d);
    public final int A = n0(2.0d);
    public int p2 = n0(88.0d);
    public int u2 = n0(21.0d);
    public int v2 = this.p2 - n0(44.0d);
    public int x2 = this.u2 - n0(15.0d);
    public final Lazy y2 = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 415));
    public final float C2 = (s0() * 0.8f) / ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
    public final RunnableC2358961HFr G2 = new Runnable() { // from class: X.1HFr
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ViewPager2 viewPager2;
            FrameLayout frameLayout;
            PoiDetailCardModulePresenter poiDetailCardModulePresenter = this.a;
            AnimationSet animationSet = poiDetailCardModulePresenter.B;
            if (animationSet != null && (frameLayout = poiDetailCardModulePresenter.I) != null) {
                frameLayout.startAnimation(animationSet);
            }
            DuxBanner duxBanner = this.a.V1;
            if (duxBanner != null && duxBanner.getVisibility() == 0) {
                DuxBanner duxBanner2 = this.a.V1;
                if (duxBanner2 != null && (viewPager2 = duxBanner2.getViewPager2()) != null) {
                    viewPager2.setCurrentItem(0);
                }
                DuxBanner duxBanner3 = this.a.V1;
                if (duxBanner3 != null) {
                    duxBanner3.LJ();
                }
            }
        }
    };
    public final RunnableC2358971HFs H2 = new Runnable() { // from class: X.1HFs
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ViewPager2 viewPager2;
            FrameLayout frameLayout = this.a.I;
            if (frameLayout != null) {
                frameLayout.clearAnimation();
            }
            DuxBanner duxBanner = this.a.V1;
            if (duxBanner != null && duxBanner.getVisibility() == 0) {
                DuxBanner duxBanner2 = this.a.V1;
                if (duxBanner2 != null) {
                    duxBanner2.LIZJ();
                }
                DuxBanner duxBanner3 = this.a.V1;
                if (duxBanner3 != null && (viewPager2 = duxBanner3.getViewPager2()) != null) {
                    viewPager2.setCurrentItem(0);
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardWithLynxModulePresenter
    public final void e0() {
    }

    public final Context getContext() {
        return getQContext().context();
    }

    @Override // X.AbstractC1489950ola
    public final void b0() {
        ThreadUtils.LIZ(this.G2);
        ThreadUtils.runOnUiThread(this.H2);
        final PoiBarrageLayout poiBarrageLayout = this.H;
        if (poiBarrageLayout != null) {
            TimonTransmit.android_view_View_post(poiBarrageLayout, new Runnable() { // from class: X.1FKg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC2309161FKd abstractC2309161FKd = poiBarrageLayout.a;
                    if (abstractC2309161FKd != null) {
                        abstractC2309161FKd.LJ();
                    }
                }
            });
        }
    }

    public final void o0() {
        Aweme aweme;
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
            String aid = aweme.getAid();
            if (aid != null && aid.length() > 0) {
                C2401111IsM.LIZIZ.LJJJZ(aid);
            }
            EventBusWrapper.post(new DeleteAwemeEvent(aweme, "homepage_fresh", "PoiDetailCardModulePresenter.handleDislike"));
        }
        DmtToast.makeNeutralToast(getContext(), C817760Vvn.LJFF(R.string.__res_0x7f116a25)).show();
    }

    public final int s0() {
        if (this.z >= ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext())) {
            return n0(380.0d);
        }
        return n0(426.0d);
    }

    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    public final void unBindSafe() {
        this.e = null;
        EventBusWrapper.unregister(this);
        this.p = null;
        this.q = -1;
        this.r = null;
        this.s = false;
        this.f11711t = true;
        this.u = false;
        this.v = 0L;
        this.w = false;
        AnimationSet animationSet = this.B;
        if (animationSet != null) {
            animationSet.cancel();
        }
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PoiGradientAlphaImageView poiGradientAlphaImageView = this.F;
        if (poiGradientAlphaImageView != null) {
            poiGradientAlphaImageView.setImageResource(0);
        }
        PoiGradientColorView poiGradientColorView = this.E;
        if (poiGradientColorView != null) {
            poiGradientColorView.LJI(0, 0, -1);
        }
        this.y = -1;
    }

    @Override // X.AbstractC1489950ola
    public final void a0() {
        final int iN0;
        int iRoundToInt;
        ArrayList arrayList;
        ThreadUtils.LIZ(this.H2);
        ThreadUtils.runOnUiThread(this.G2);
        C1105504Dy c1105504Dy = this.h;
        if (c1105504Dy != null) {
            iN0 = c1105504Dy.LJIILJJIL;
        } else {
            iN0 = n0(20.0d);
        }
        C1105504Dy c1105504Dy2 = this.h;
        if (c1105504Dy2 != null) {
            iRoundToInt = c1105504Dy2.LJIILL;
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(n0(45.0d) * LargeFontModeService.LIZ().getCurrentFontScale());
        }
        final int i = iRoundToInt + iN0;
        Space space = this.g1;
        if (space != null) {
            TimonTransmit.android_view_View_post(space, new Runnable() { // from class: X.1FKi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iMin;
                    final PoiBarrageLayout poiBarrageLayout;
                    FrameLayout frameLayout;
                    int i2;
                    int iN02 = this.a.n0(30.0d) - iN0;
                    PoiDetailCardModulePresenter poiDetailCardModulePresenter = this.a;
                    Space space2 = poiDetailCardModulePresenter.f11708X;
                    if (space2 != null) {
                        int i3 = i;
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(poiDetailCardModulePresenter.n0(20.0d) - space2.getBottom(), 0);
                        if (iCoerceAtLeast > 0) {
                            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast - iN02, 0);
                            iN02 = 0;
                        }
                        int iCeil = (int) Math.ceil(iCoerceAtLeast / i3);
                        C1105504Dy c1105504Dy3 = poiDetailCardModulePresenter.h;
                        if (c1105504Dy3 != null) {
                            i2 = c1105504Dy3.LIZLLL;
                        } else {
                            i2 = 4;
                        }
                        iMin = RangesKt___RangesKt.coerceAtLeast(i2 - iCeil, 0);
                    } else {
                        iMin = 0;
                    }
                    if (((Boolean) this.a.f11710m.getValue()).booleanValue()) {
                        iMin = Math.min(iMin, 2);
                        iN02 = 0;
                    }
                    final PoiBarrageLayout poiBarrageLayout2 = this.a.H;
                    if (poiBarrageLayout2 != null) {
                        final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (iMin - 1) * i);
                        layoutParams.bottomMargin = iN02;
                        AbstractC2309161FKd abstractC2309161FKd = poiBarrageLayout2.a;
                        if (abstractC2309161FKd != null) {
                            abstractC2309161FKd.LIZLLL = iMin;
                        }
                        TimonTransmit.android_view_View_post(poiBarrageLayout2, new Runnable() { // from class: X.1Dhe
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiBarrageLayout2, layoutParams);
                            }
                        });
                    }
                    FrameLayout frameLayout2 = this.a.g2;
                    if (frameLayout2 != null && frameLayout2.getVisibility() == 0 && (frameLayout = this.a.g2) != null) {
                        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = iN0 + iN02;
                        } else {
                            layoutParams2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                    }
                    if (iMin > 1 && (poiBarrageLayout = this.a.H) != null) {
                        TimonTransmit.android_view_View_post(poiBarrageLayout, new Runnable() { // from class: X.1FKf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final AbstractC2309161FKd abstractC2309161FKd2 = poiBarrageLayout.a;
                                if (abstractC2309161FKd2 != null && abstractC2309161FKd2.LIZ() > 0 && abstractC2309161FKd2.LIZLLL > 0) {
                                    abstractC2309161FKd2.LJ();
                                    Iterator it = ((ArrayList) abstractC2309161FKd2.LIZJ).iterator();
                                    while (it.hasNext()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(abstractC2309161FKd2.LIZ, (View) it.next());
                                    }
                                    ((ArrayList) abstractC2309161FKd2.LIZJ).clear();
                                    abstractC2309161FKd2.LIZIZ = -1;
                                    abstractC2309161FKd2.LJII = 0.0f;
                                    int i4 = abstractC2309161FKd2.LIZLLL;
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        View viewLIZJ = abstractC2309161FKd2.LIZJ(i5);
                                        if (i5 == abstractC2309161FKd2.LIZLLL - 1) {
                                            viewLIZJ.setAlpha(0.0f);
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(abstractC2309161FKd2.LIZ, viewLIZJ);
                                        abstractC2309161FKd2.LIZ.addView(viewLIZJ);
                                    }
                                    int i6 = abstractC2309161FKd2.LIZLLL - 1;
                                    long j = 100;
                                    for (int i7 = 0; i7 < i6; i7++) {
                                        View viewLIZJ2 = abstractC2309161FKd2.LIZJ(i7);
                                        AnimationSet animationSet = new AnimationSet(true);
                                        animationSet.addAnimation(new TranslateAnimation(0.0f, 0.0f, ((Number) abstractC2309161FKd2.LJFF.getValue()).floatValue(), 0.0f));
                                        animationSet.addAnimation(new AlphaAnimation(0.0f, 1.0f));
                                        animationSet.setInterpolator(new C1383480lzr());
                                        animationSet.setDuration(300L);
                                        animationSet.setStartOffset(j);
                                        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.1FKe
                                            @Override // android.view.animation.Animation.AnimationListener
                                            public final void onAnimationRepeat(Animation animation) {
                                            }

                                            @Override // android.view.animation.Animation.AnimationListener
                                            public final void onAnimationStart(Animation animation) {
                                            }

                                            @Override // android.view.animation.Animation.AnimationListener
                                            public final void onAnimationEnd(Animation animation) {
                                                AbstractC2309161FKd abstractC2309161FKd3 = abstractC2309161FKd2;
                                                int i8 = abstractC2309161FKd3.LIZIZ + 1;
                                                abstractC2309161FKd3.LIZIZ = i8;
                                                if (i8 == abstractC2309161FKd3.LIZLLL - 2) {
                                                    abstractC2309161FKd3.LJI = true;
                                                    ((AnimatorSet) abstractC2309161FKd3.LJ.getValue()).start();
                                                }
                                            }
                                        });
                                        viewLIZJ2.startAnimation(animationSet);
                                        j += 50;
                                    }
                                }
                            }
                        });
                    }
                }
            });
        }
        Lazy lazy = MobHelper.LIZ;
        MobHelper.LJIIJ(this.p);
        int i2 = -1;
        if (this.y != -1) {
            arrayList = new ArrayList();
            arrayList.add(new NearbyNameValuePair("gecko_channel", "feed_card_container_effect"));
            arrayList.add(new NearbyNameValuePair("gecko_exist", String.valueOf(this.y)));
        } else {
            arrayList = null;
        }
        NearbyLifeCardStruct nearbyLifeCardStruct = this.p;
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null) {
            i2 = abstractC1011380cJh.c;
        }
        MobHelper.LJI(nearbyLifeCardStruct, i2, arrayList);
    }

    public final void v0() throws Throwable {
        String poiId;
        this.f11711t = false;
        int i = !this.s ? 1 : 0;
        PoiFeedDetailCollectApi poiFeedDetailCollectApi = (PoiFeedDetailCollectApi) this.g.getValue();
        SimplePoiInfoStruct simplePoiInfoStructY = Y();
        if (simplePoiInfoStructY == null || (poiId = simplePoiInfoStructY.getPoiId()) == null) {
            poiId = "";
        }
        poiFeedDetailCollectApi.collectPoi(poiId, i, "awemeId", "source", "fToken", "fSceneName", null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<PoiCollectResponse>() { // from class: X.1HFo
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.f11711t = true;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(PoiCollectResponse t2) {
                Drawable background;
                TransitionDrawable transitionDrawable;
                Intrinsics.checkNotNullParameter(t2, "t");
                final PoiDetailCardModulePresenter poiDetailCardModulePresenter = this.a;
                boolean z = poiDetailCardModulePresenter.s;
                boolean z2 = !z;
                if (z != z2) {
                    poiDetailCardModulePresenter.s = z2;
                    poiDetailCardModulePresenter.c0(z2);
                    ImageView imageView = poiDetailCardModulePresenter.Z;
                    String poiId2 = null;
                    if (imageView != null) {
                        background = imageView.getBackground();
                    } else {
                        background = null;
                    }
                    if ((background instanceof TransitionDrawable) && (transitionDrawable = (TransitionDrawable) background) != null) {
                        if (poiDetailCardModulePresenter.s) {
                            transitionDrawable.startTransition(300);
                            TimonTransmit.android_view_View_postDelayed(poiDetailCardModulePresenter.getView(), new Runnable() { // from class: X.0ole
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    float fN0 = (poiDetailCardModulePresenter.n0(14.0d) / 2) + poiDetailCardModulePresenter.n0(15.0d);
                                    PoiDetailCardModulePresenter poiDetailCardModulePresenter2 = poiDetailCardModulePresenter;
                                    BubblePopupWindow bubblePopupWindow = poiDetailCardModulePresenter2.W;
                                    if (bubblePopupWindow != null) {
                                        bubblePopupWindow.LJIILL(fN0, 80, poiDetailCardModulePresenter2.L0, false);
                                    }
                                    Lazy lazy = MobHelper.LIZ;
                                    MobHelper.LJIIJJI(poiDetailCardModulePresenter.p);
                                }
                            }, 100L);
                        } else {
                            transitionDrawable.reverseTransition(300);
                            BubblePopupWindow bubblePopupWindow = poiDetailCardModulePresenter.W;
                            if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                            }
                            DmtToast.makeNeutralToast(poiDetailCardModulePresenter.getContext(), C817760Vvn.LJFF(R.string.__res_0x7f116893)).show();
                        }
                    }
                    ValueAnimator valueAnimator = poiDetailCardModulePresenter.C;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                    boolean z3 = poiDetailCardModulePresenter.s;
                    SimplePoiInfoStruct simplePoiInfoStructY2 = poiDetailCardModulePresenter.Y();
                    if (simplePoiInfoStructY2 != null) {
                        poiId2 = simplePoiInfoStructY2.getPoiId();
                    }
                    EventBusWrapper.post(new C20744015zf(z3 ? 1 : 0, poiId2, 9));
                    if (poiDetailCardModulePresenter.s) {
                        Lazy lazy = MobHelper.LIZ;
                        MobHelper.LJIIIZ(poiDetailCardModulePresenter.p);
                    } else {
                        Lazy lazy2 = MobHelper.LIZ;
                        MobHelper.LJ(poiDetailCardModulePresenter.p);
                    }
                }
            }
        });
    }

    public final void q0() {
        List<LifeCardDanmakuStruct> danmakuList;
        C1105504Dy c1105504Dy;
        C1105504Dy c1105504Dy2;
        GradientDrawable gradientDrawable;
        NearbyPoiDetailCardData nearbyPoiDetailCardDataX;
        SimplePoiInfoStruct simplePoiInfo;
        SimplePoiInfoStruct simplePoiInfo2;
        String capsuleColor;
        PoiBarrageLayout poiBarrageLayout = this.H;
        if (poiBarrageLayout != null) {
            poiBarrageLayout.setVisibility(0);
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), R.color.__res_0x7f0615af);
        if (C1489220okP.LIZIZ() && (nearbyPoiDetailCardDataX = X()) != null && (simplePoiInfo = nearbyPoiDetailCardDataX.getSimplePoiInfo()) != null && simplePoiInfo.getCapsuleColor() != null) {
            NearbyPoiDetailCardData nearbyPoiDetailCardDataX2 = X();
            if (nearbyPoiDetailCardDataX2 != null && (simplePoiInfo2 = nearbyPoiDetailCardDataX2.getSimplePoiInfo()) != null && (capsuleColor = simplePoiInfo2.getCapsuleColor()) != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ColorUtil.getColorWithAlpha(0.9f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(capsuleColor));
            }
        } else {
            Integer num = this.r;
            if (num != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ColorUtil.getColorWithAlpha(0.4f, C534830KrW.LJ(num.intValue(), Float.valueOf(0.7f), Float.valueOf(0.4f)));
            }
        }
        C1105504Dy c1105504Dy3 = this.h;
        if (c1105504Dy3 != null) {
            c1105504Dy3.LJIIL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            Iterator it = CollectionsKt___CollectionsKt.toList(c1105504Dy3.LIZJ).iterator();
            while (it.hasNext()) {
                Drawable background = ((View) it.next()).getBackground();
                if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                    gradientDrawable.setColor(c1105504Dy3.LJIIL);
                }
            }
        }
        if (C03AM.LIZIZ() && (c1105504Dy2 = this.h) != null) {
            c1105504Dy2.LIZLLL = 3;
        }
        NearbyPoiDetailCardData nearbyPoiDetailCardDataX3 = X();
        if (nearbyPoiDetailCardDataX3 != null && (danmakuList = nearbyPoiDetailCardDataX3.getDanmakuList()) != null && (c1105504Dy = this.h) != null) {
            ((ArrayList) c1105504Dy.LJIILIIL).clear();
            ((ArrayList) c1105504Dy.LJIILIIL).addAll(danmakuList);
        }
        if (this.g1 != null) {
            return;
        }
        Space space = new Space(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, new ViewGroup.LayoutParams(1, 1));
        this.g1 = space;
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            linearLayout.addView(space);
        }
    }

    public final void r0() {
        String coverRGB;
        Object objCreateFailure;
        PoiGradientColorView poiGradientColorView = this.T1;
        if (poiGradientColorView != null) {
            poiGradientColorView.setVisibility(8);
        }
        PoiGradientColorView poiGradientColorView2 = this.E;
        if (poiGradientColorView2 != null) {
            poiGradientColorView2.setVisibility(8);
        }
        SmartImageView smartImageView = this.L1;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        PoiGradientColorView poiGradientColorView3 = this.P1;
        if (poiGradientColorView3 != null) {
            poiGradientColorView3.setVisibility(8);
        }
        SimplePoiInfoStruct simplePoiInfoStructY = Y();
        if (simplePoiInfoStructY != null && (coverRGB = simplePoiInfoStructY.getCoverRGB()) != null) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(coverRGB);
                this.r = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                int iLJ = C534830KrW.LJ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, Float.valueOf(0.7f), Float.valueOf(0.7f));
                int iLJ2 = C534830KrW.LJ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, Float.valueOf(0.6f), Float.valueOf(0.6f));
                PoiGradientColorView poiGradientColorView4 = this.E;
                if (poiGradientColorView4 != null) {
                    poiGradientColorView4.LJI(iLJ, iLJ2, Integer.valueOf(iLJ2));
                }
                PoiGradientColorView poiGradientColorView5 = this.E;
                if (poiGradientColorView5 != null) {
                    poiGradientColorView5.setVisibility(0);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.poi52", "inwpri5col", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        this.r = Integer.valueOf(this.j);
        PoiGradientColorView poiGradientColorView6 = this.T1;
        if (poiGradientColorView6 != null) {
            poiGradientColorView6.setVisibility(0);
        }
    }

    public final void u0() {
        String poiDetailSchema;
        SimplePoiInfoStruct simplePoiInfoStructY = Y();
        if (simplePoiInfoStructY != null && (poiDetailSchema = simplePoiInfoStructY.getPoiDetailSchema()) != null && poiDetailSchema.length() > 0) {
            Activity activity = null;
            if (1 != 0) {
                if (C1489220okP.LIZ() && !C2264731Dds.LIZ()) {
                    IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                    if (iPoiServiceLLJJJJLIIL == null) {
                        return;
                    }
                    Context context = getContext();
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    }
                    if (activity instanceof FragmentActivity) {
                        PoiBundle poiBundleV = V();
                        C1913910znO c1913910znO = new C1913910znO();
                        c1913910znO.LIZJ = 0.75f;
                        c1913910znO.LJ = new InterfaceC1914010znY() { // from class: X.1HFt
                            @Override // X.InterfaceC1914010znY
                            public final void onShowHeightChange(float f, float f2) {
                                QLiveData<Boolean> qLiveData;
                                QLiveData<Boolean> qLiveData2;
                                if (f > 0.0f) {
                                    EventBusWrapper.post(new C2209551BTa(false, "PoiDetailCardModulePresenter", 0));
                                    NearbyFeedCardVM nearbyFeedCardVM = this.LIZ.i;
                                    if (nearbyFeedCardVM != null && (qLiveData2 = nearbyFeedCardVM.g) != null) {
                                        qLiveData2.setValue(Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                EventBusWrapper.post(new C2209551BTa(true, "PoiDetailCardModulePresenter", 0));
                                NearbyFeedCardVM nearbyFeedCardVM2 = this.LIZ.i;
                                if (nearbyFeedCardVM2 == null || (qLiveData = nearbyFeedCardVM2.g) == null) {
                                    return;
                                }
                                qLiveData.setValue(Boolean.TRUE);
                            }
                        };
                        c1913910znO.LJFF = new InterfaceC1914730zoi() { // from class: X.1HG4
                            @Override // X.InterfaceC1914730zoi
                            public final void LIZLLL() {
                            }

                            @Override // X.InterfaceC1914730zoi
                            public final void LIZIZ() {
                                EventBusWrapper.post(new C1675990tbe(0));
                            }

                            @Override // X.InterfaceC1914730zoi
                            public final void LIZJ() {
                                EventBusWrapper.post(new C1675990tbe(1));
                            }

                            @Override // X.InterfaceC1914730zoi
                            public final boolean LIZ() {
                                QLiveData<Boolean> qLiveData;
                                Boolean value;
                                NearbyFeedCardVM nearbyFeedCardVM = this.LIZ.i;
                                if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.f) != null && (value = qLiveData.getValue()) != null) {
                                    return value.booleanValue();
                                }
                                return false;
                            }
                        };
                        iPoiServiceLLJJJJLIIL.LLII((FragmentActivity) activity, poiBundleV, c1913910znO.LIZ(), "");
                        return;
                    }
                    return;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), poiDetailSchema);
                smartRouteBuildRoute.withParam("enter_from", "homepage_fresh");
                smartRouteBuildRoute.withParam("enter_method", "poi_card");
                smartRouteBuildRoute.withParam("poi_bundle", V());
                smartRouteBuildRoute.open();
            }
        }
    }

    public final void w0() {
        Aweme aweme;
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null) {
            aweme = abstractC1011380cJh.b;
        } else {
            aweme = null;
        }
        builder.LIZJ(aweme);
        builder.LJII("homepage_hot");
        LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116a26);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        C823780WDd c823780WDd = new C823780WDd(R.drawable.__res_0x7f084dd8, strLJFF, 0, new InterfaceC823770WDc() { // from class: X.1HFz
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = MobHelper.LIZ;
                MobHelper.LJIIIIZZ(this.LIZ.p, "location");
                this.LIZ.o0();
            }
        });
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f116a24);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        C823780WDd c823780WDd2 = new C823780WDd(R.drawable.__res_0x7f084dd7, strLJFF2, 0, new InterfaceC823770WDc() { // from class: X.1HG2
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = MobHelper.LIZ;
                MobHelper.LJIIIIZZ(this.LIZ.p, "card_type");
                this.LIZ.o0();
            }
        });
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f116a27);
        String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f116a28);
        Intrinsics.checkNotNull(strLJFF3);
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(strLJFF4);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf, "valueOf(...)");
        Dialog dialogLJJLJ = C2401111IsM.LIZIZ.LJJLJ(getContext(), longPressDialogConfig, CollectionsKt__CollectionsKt.mutableListOf(c823780WDd, c823780WDd2, new C823780WDd(R.drawable.__res_0x7f084dd9, strLJFF3, 0, null, new C0WOS(spannableStringBuilderValueOf, strLJFF3))));
        if (dialogLJJLJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJJLJ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v147, types: [X.051y] */
    @Override // com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardWithLynxModulePresenter, X.AbstractC1489950ola, X.AbstractC1011080cJD
    public final void T() {
        int i;
        DmtButton dmtButton;
        DmtButton dmtButton2;
        ImageView imageView;
        DmtTextView dmtTextView;
        Activity activity;
        BubblePopupWindow bubblePopupWindow;
        Drawable drawableMutate;
        TextPaint paint;
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k36);
        this.E = (PoiGradientColorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nci);
        this.G = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pol);
        this.F = (PoiGradientAlphaImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ncn);
        this.H = (PoiBarrageLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b0c);
        this.I = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i4s);
        this.b1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pop);
        this.V0 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nco);
        this.f11706J = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2ya_res_0x7f0abbdf);
        this.K = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.poq);
        this.L = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbde);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4p1_res_0x7f0ac72c);
        this.N = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbdc);
        View view = getView();
        if (!C1489220okP.LIZ() && !C1HG9.LIZIZ()) {
            i = R.id.pot;
        } else {
            i = R.id.pou;
        }
        WrapLineFlowLayout wrapLineFlowLayout = (WrapLineFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        this.f11709Y = wrapLineFlowLayout;
        if (wrapLineFlowLayout != null) {
            wrapLineFlowLayout.setVisibility(0);
        }
        this.f11707O = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pos);
        this.P = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.por);
        this.Q = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ncr);
        this.R = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2yc_res_0x7f0abbe1);
        this.S = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2yb_res_0x7f0abbe0);
        this.T = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2yd_res_0x7f0abbe2);
        this.f11708X = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yq3);
        this.P0 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nck);
        this.p1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2ye_res_0x7f0abbe3);
        Drawable drawableMutate2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2893, (ViewGroup) null);
        this.L0 = viewInflate;
        if (viewInflate != null) {
            dmtButton = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cl4);
        } else {
            dmtButton = null;
        }
        this.U = dmtButton;
        View view2 = this.L0;
        if (view2 != null) {
            dmtButton2 = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cl5);
        } else {
            dmtButton2 = null;
        }
        this.V = dmtButton2;
        View view3 = this.L0;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ncq);
        } else {
            imageView = null;
        }
        this.Z = imageView;
        View view4 = this.L0;
        if (view4 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._2x__res_0x7f0abbdd);
        } else {
            dmtTextView = null;
        }
        this.H0 = dmtTextView;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null) {
            View viewInflate2 = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d29cf, (ViewGroup) null);
            bubblePopupWindow = new BubblePopupWindow(activity, true);
            bubblePopupWindow.LJIIL(viewInflate2);
            bubblePopupWindow.LJIILIIL(false);
            bubblePopupWindow.LJIIZILJ = 300L;
            bubblePopupWindow.LJIJ = 300L;
            bubblePopupWindow.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._2x5_res_0x7f0abbd6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0200000_20(bubblePopupWindow, this, 72));
            }
        } else {
            bubblePopupWindow = null;
        }
        this.W = bubblePopupWindow;
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(new TranslateAnimation(0.0f, 0.0f, n0(30.0d), 0.0f));
        animationSet.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        animationSet.setInterpolator(new C1383480lzr());
        animationSet.setDuration(300L);
        this.B = animationSet;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (valueAnimatorOfFloat != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1Gyt
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.f11711t = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.f11711t = true;
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 21));
        } else {
            valueAnimatorOfFloat = null;
        }
        this.C = valueAnimatorOfFloat;
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f16);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
        } else {
            drawableMutate = null;
        }
        Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f0f);
        if (drawable2 != null) {
            DrawableCompat.wrap(drawable2);
            drawableMutate2 = drawable2.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
            DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.Secondary));
        }
        ImageView imageView2 = this.Z;
        if (imageView2 != null) {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableMutate, drawableMutate2});
            transitionDrawable.setCrossFadeEnabled(true);
            imageView2.setBackground(transitionDrawable);
        }
        PoiBarrageLayout poiBarrageLayout = this.H;
        if (poiBarrageLayout != null) {
            C1105504Dy c1105504Dy = new C1105504Dy(getContext(), poiBarrageLayout);
            this.h = c1105504Dy;
            c1105504Dy.LJIIIIZZ = new ACListenerS57S0100000_20(this, 139);
            if (poiBarrageLayout.a == null) {
                poiBarrageLayout.a = c1105504Dy;
            }
        }
        PoiGradientAlphaImageView poiGradientAlphaImageView = this.F;
        if (poiGradientAlphaImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiGradientAlphaImageView, this);
        }
        LinearLayout linearLayout = this.K;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this);
        }
        LinearLayout linearLayout2 = this.f11707O;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this);
        }
        LinearLayout linearLayout3 = this.P;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, this);
        }
        DmtButton dmtButton3 = this.U;
        if (dmtButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, this);
        }
        DmtButton dmtButton4 = this.V;
        if (dmtButton4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton4, this);
        }
        LinearLayout linearLayout4 = this.b1;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, this);
        }
        DuxBanner duxBanner = this.V1;
        if (duxBanner != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxBanner, this);
        }
        DmtTextView dmtTextView2 = this.f11706J;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, this);
        }
        WrapLineFlowLayout wrapLineFlowLayout2 = this.f11709Y;
        if (wrapLineFlowLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(wrapLineFlowLayout2, this);
        }
        PoiGradientColorView poiGradientColorView = this.E;
        if (poiGradientColorView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(poiGradientColorView, this);
        }
        PoiGradientAlphaImageView poiGradientAlphaImageView2 = this.F;
        if (poiGradientAlphaImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(poiGradientAlphaImageView2, this);
        }
        LinearLayout linearLayout5 = this.K;
        if (linearLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout5, this);
        }
        LinearLayout linearLayout6 = this.f11707O;
        if (linearLayout6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout6, this);
        }
        LinearLayout linearLayout7 = this.P;
        if (linearLayout7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout7, this);
        }
        DmtButton dmtButton5 = this.U;
        if (dmtButton5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtButton5, this);
        }
        DmtButton dmtButton6 = this.V;
        if (dmtButton6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtButton6, this);
        }
        LinearLayout linearLayout8 = this.b1;
        if (linearLayout8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout8, this);
        }
        ConstraintLayout constraintLayout = this.u1;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(constraintLayout, this);
        }
        ConstraintLayout constraintLayout2 = this.u1;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, this);
        }
        this.u1 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.drg);
        this.v1 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ncl);
        this.x1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x8_res_0x7f0abbd9);
        this.y1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbdb);
        DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x9_res_0x7f0abbda);
        this.C1 = dmtTextView3;
        if (dmtTextView3 != null && (paint = dmtTextView3.getPaint()) != null) {
            paint.setFlags(17);
        }
        this.H1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x7_res_0x7f0abbd8);
        this.L1 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ncm);
        this.P1 = (PoiGradientColorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nct);
        this.T1 = (PoiGradientColorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ncj);
        this.V1 = (DuxBanner) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bof);
        this.b2 = (DuxCarouselIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lqx);
        this.g2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lqw);
        DuxBanner duxBanner2 = this.V1;
        if (duxBanner2 != null) {
            final ACListenerS57S0100000_20 aCListenerS57S0100000_20 = new ACListenerS57S0100000_20(this, 138);
            final ?? r0 = new View.OnLongClickListener() { // from class: X.051y
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view5) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view5);
                    }
                    OperateMonitor.onLongClick(view5, ViewOnLongClickListenerC13291051y.class.getName());
                    return LIZ(this, view5);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13291051y viewOnLongClickListenerC13291051y, View view5) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13291051y.toString());
                            sb.append(',');
                            if (view5 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.nea.car.PoiDetailCardModulePresenter$initView$2", "com_ss_android_ugc_aweme_poi_nearby_card_PoiDetailCardModulePresenter$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC13291051y.a.w0();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            duxBanner2.registerViewHolder(new IBannerViewHolderFactory(aCListenerS57S0100000_20, r0) { // from class: X.1HF2
                public final View.OnClickListener LIZ;
                public final View.OnLongClickListener LIZIZ;

                @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
                public final String getKey() {
                    return "poi_detail_card_banner";
                }

                @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
                public final BannerViewHolder newInstance(ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2935, parent, false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZIZ);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1HF0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                {
                    this.LIZ = aCListenerS57S0100000_20;
                    this.LIZIZ = r0;
                }
            });
        }
        DuxBanner duxBanner3 = this.V1;
        if (duxBanner3 != null) {
            duxBanner3.initViewPager2();
        }
    }

    public final int n0(double d) {
        Map<Double, Integer> map = this.x;
        Double dValueOf = Double.valueOf(d);
        Integer numValueOf = map.get(dValueOf);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(UnitUtils.dp2px(d));
            map.put(dValueOf, numValueOf);
        }
        return numValueOf.intValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            k0(this, view);
        } else {
            OperateMonitor.onClick(view, PoiDetailCardModulePresenter.class.getName());
            k0(this, view);
        }
    }

    @Subscribe
    public final void onCollectEvent(C20744015zf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 9) {
            return;
        }
        boolean z = true;
        if (event.LIZ != 1) {
            z = false;
        }
        p0(Boolean.valueOf(z));
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return m0(this, view);
        }
        OperateMonitor.onLongClick(view, PoiDetailCardModulePresenter.class.getName());
        return m0(this, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardWithLynxModulePresenter, X.AbstractC1489950ola, X.AbstractC1011080cJD
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        MutableLiveData<Boolean> mutableLiveData;
        super.observeVM(fragment);
        if (fragment != 0 && (fragment instanceof QViewModelOwner)) {
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            this.i = nearbyFeedCardVM;
            if (nearbyFeedCardVM != null && (mutableLiveData = nearbyFeedCardVM.d) != null) {
                mutableLiveData.observe(fragment, new AObjectS168S0100000_31(this, 80));
            }
            NearbyFeedCardVM nearbyFeedCardVM2 = this.i;
            if (nearbyFeedCardVM2 != null && (qLiveData = nearbyFeedCardVM2.e) != null) {
                qLiveData.observe(fragment, new AObserverS235S0100000_1(this, 32));
            }
        }
    }

    public final void p0(Boolean bool) {
        boolean zBooleanValue;
        Boolean boolValueOf;
        float f;
        int i;
        int i2;
        int i3;
        int iN0;
        int iN02;
        TransitionDrawable transitionDrawable;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Drawable background = null;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            SimplePoiInfoStruct simplePoiInfoStructY = Y();
            if (simplePoiInfoStructY != null && (boolValueOf = Boolean.valueOf(simplePoiInfoStructY.isCollected())) != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        this.s = zBooleanValue;
        if (zBooleanValue) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ImageView imageView = this.Z;
        if (imageView != null && (layoutParams3 = imageView.getLayoutParams()) != null) {
            i = layoutParams3.width;
        } else {
            i = 0;
        }
        ImageView imageView2 = this.Z;
        if (imageView2 != null && (layoutParams2 = imageView2.getLayoutParams()) != null) {
            i2 = layoutParams2.height;
        } else {
            i2 = 0;
        }
        DmtButton dmtButton = this.U;
        if (dmtButton != null && (layoutParams = dmtButton.getLayoutParams()) != null) {
            i3 = layoutParams.height;
        } else {
            i3 = 0;
        }
        if (this.s) {
            iN0 = n0(15.0d);
        } else {
            iN0 = this.u2;
        }
        if (this.s) {
            iN02 = n0(44.0d);
        } else {
            iN02 = this.p2;
        }
        DmtTextView dmtTextView = this.H0;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
        ImageView imageView3 = this.Z;
        if (imageView3 != null) {
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i, i2);
            layoutParams4.setMarginStart(iN0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams4);
        }
        DmtButton dmtButton2 = this.U;
        if (dmtButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtButton2, new LinearLayout.LayoutParams(iN02, i3));
        }
        ImageView imageView4 = this.Z;
        if (imageView4 != null) {
            background = imageView4.getBackground();
        }
        if ((background instanceof TransitionDrawable) && (transitionDrawable = (TransitionDrawable) background) != null) {
            if (this.s) {
                transitionDrawable.startTransition(0);
            } else {
                transitionDrawable.resetTransition();
            }
        }
        if (bool != null) {
            c0(bool.booleanValue());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x09ea, code lost:
    
        if (r1.equals("90") == false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x09f4, code lost:
    
        if (r1.equals("91") == false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x09fe, code lost:
    
        if (r1.equals("92") == false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x0a08, code lost:
    
        if (r1.equals("93") == false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0a10, code lost:
    
        if (r1.equals(com.bytedance.common.profilesdk.ProfileManager.VERSION) == false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x0a14, code lost:
    
        r0 = java.lang.Integer.valueOf(com.ss.android.ugc.aweme.R.drawable.__res_0x7f084d11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0a22, code lost:
    
        if (r1.equals("30") != false) goto L587;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x0a24, code lost:
    
        r0 = java.lang.Integer.valueOf(com.ss.android.ugc.aweme.R.drawable.__res_0x7f084d12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x0a2b, code lost:
    
        if (r0 == null) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x0a2d, code lost:
    
        r1 = com.bytedance.lighten.core.Lighten.load(r0.intValue());
        r1.actualImageScaleType(com.bytedance.lighten.core.ScaleType.CENTER_CROP);
        r1.callerId("PoiDetailCardModuleP");
        r1.into(r21.Q);
        r1.display();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0a69  */
    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(X.AbstractC1011380cJh r22) {
        /*
            Method dump skipped, instructions count: 2718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardModulePresenter.U(X.0cJh):void");
    }

    public static void i0(PoiDetailCardModulePresenter poiDetailCardModulePresenter, String str) {
        poiDetailCardModulePresenter.f0(str, ((Number) poiDetailCardModulePresenter.k.getValue()).intValue(), null, R.drawable.__res_0x7f084dde, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m0(com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardModulePresenter r5, android.view.View r6) {
        /*
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L5b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L5b
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L4f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4f
            r2.<init>()     // Catch: java.lang.Exception -> L4f
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L4f
            r2.append(r0)     // Catch: java.lang.Exception -> L4f
            java.lang.String r0 = ",3,"
            r2.append(r0)     // Catch: java.lang.Exception -> L4f
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L4f
            r2.append(r0)     // Catch: java.lang.Exception -> L4f
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L4f
            if (r6 == 0) goto L32
            goto L34
        L32:
            r0 = 0
            goto L3c
        L34:
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L4f
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L4f
        L3c:
            r2.append(r0)     // Catch: java.lang.Exception -> L4f
            r2.append(r1)     // Catch: java.lang.Exception -> L4f
            r2.append(r3)     // Catch: java.lang.Exception -> L4f
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L4f
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L4f
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L4f
            goto L5b
        L4f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.nea.car.poi52"
            java.lang.String r2 = "com_ss_android_ugc_aweme_poi_nearby_card_PoiDetailCardModulePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L5b:
            com.ss.android.ugc.aweme.poi.widget.PoiGradientColorView r0 = r5.E
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc8
            com.ss.android.ugc.aweme.poi.widget.PoiGradientAlphaImageView r0 = r5.F
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc8
            com.ss.android.ugc.aweme.poi.nearby.ui.PoiBarrageLayout r0 = r5.H
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc4
            android.widget.LinearLayout r0 = r5.K
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc4
            android.widget.LinearLayout r0 = r5.f11707O
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc0
            android.widget.LinearLayout r0 = r5.P
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc0
            com.bytedance.ies.dmt.ui.widget.DmtButton r0 = r5.U
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lbc
            com.bytedance.ies.dmt.ui.widget.DmtButton r0 = r5.V
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lbc
            android.widget.LinearLayout r0 = r5.b1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lbc
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.u1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto Lba
            r5.w0()
        Lae:
            r0 = 1
        Laf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lcc
            boolean r0 = r0.booleanValue()
            return r0
        Lba:
            r0 = 0
            goto Laf
        Lbc:
            r5.w0()
            goto Lae
        Lc0:
            r5.w0()
            goto Lae
        Lc4:
            r5.w0()
            goto Lae
        Lc8:
            r5.w0()
            goto Lae
        Lcc:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardModulePresenter.m0(com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardModulePresenter, android.view.View):boolean");
    }

    public static void k0(final PoiDetailCardModulePresenter poiDetailCardModulePresenter, View view) throws Throwable {
        ValueAnimator valueAnimator;
        poiDetailCardModulePresenter.w = true;
        String simpleName = null;
        if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.F)) {
            poiDetailCardModulePresenter.u0();
            Lazy lazy = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, "pic_area", null);
        } else if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.b1)) {
            poiDetailCardModulePresenter.u0();
            Lazy lazy2 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, "card_area", null);
        } else if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.K)) {
            poiDetailCardModulePresenter.u0();
            Lazy lazy3 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, "address", null);
        } else if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.f11707O) || Intrinsics.areEqual(view, poiDetailCardModulePresenter.P)) {
            poiDetailCardModulePresenter.u0();
            Lazy lazy4 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, "project_card", null);
        } else if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.U)) {
            if (!NoDoubleClickUtils.LIZ(poiDetailCardModulePresenter.U, 300L) && poiDetailCardModulePresenter.f11711t && ((valueAnimator = poiDetailCardModulePresenter.C) == null || !valueAnimator.isRunning())) {
                if (!AccountProxyService.userService().isLogin()) {
                    AccountProxyService.showLogin(poiDetailCardModulePresenter.getContext(), "poi_card", "click_favorite_poi", null, new AccountProxyService.OnLoginCallback() { // from class: X.1HGE
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() throws Throwable {
                            this.a.v0();
                        }
                    });
                } else {
                    poiDetailCardModulePresenter.v0();
                }
            }
            Lazy lazy5 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, "fav_poi", null);
        } else if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.V)) {
            poiDetailCardModulePresenter.u0();
            Lazy lazy6 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, "check_position", null);
        } else if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.u1)) {
            poiDetailCardModulePresenter.u0();
            Lazy lazy7 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, "project_card", null);
        } else if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.f11706J)) {
            poiDetailCardModulePresenter.u0();
            Lazy lazy8 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, MiPushMessage.KEY_TITLE, null);
        } else if (Intrinsics.areEqual(view, poiDetailCardModulePresenter.f11709Y)) {
            poiDetailCardModulePresenter.u0();
            Lazy lazy9 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardModulePresenter.p, "cost_info", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(poiDetailCardModulePresenter.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.nea.car.poi52", "com_ss_android_ugc_aweme_poi_nearby_card_PoiDetailCardModulePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void f0(String str, int i, Typeface typeface, int i2, boolean z) {
        WrapLineFlowLayout wrapLineFlowLayout;
        SimplePoiInfoStruct simplePoiInfoStructY;
        if (str != null && str.length() != 0 && (wrapLineFlowLayout = this.f11709Y) != null) {
            final DmtTextView dmtTextView = new DmtTextView(getContext());
            dmtTextView.setPadding(n0(4.0d), 0, n0(4.0d), 0);
            dmtTextView.setText(str);
            dmtTextView.setTextSize(11.0f);
            dmtTextView.setGravity(16);
            dmtTextView.setTextColor(i);
            dmtTextView.setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f0615b4));
            if (typeface != null) {
                dmtTextView.setTypeface(typeface);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new WrapLineFlowLayout.LayoutParams(-2, n0(18.0d)));
            dmtTextView.setBackgroundResource(i2);
            if (z && (simplePoiInfoStructY = Y()) != null && simplePoiInfoStructY.getFavRstImg() != null) {
                TimonTransmit.android_view_View_post(dmtTextView, new Runnable() { // from class: X.044h
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup viewGroup;
                        int height = dmtTextView.getHeight();
                        ViewParent parent = dmtTextView.getParent();
                        if ((parent instanceof WrapLineFlowLayout) && (viewGroup = (ViewGroup) parent) != null) {
                            ImageView imageView = new ImageView(dmtTextView.getContext());
                            imageView.setBackgroundResource(R.drawable.__res_0x7f084dd4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new WrapLineFlowLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(height * 2.3333333333333335d), height));
                            viewGroup.addView(imageView);
                        }
                    }
                });
            }
            wrapLineFlowLayout.addView(dmtTextView);
        }
    }
}
