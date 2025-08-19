package com.ss.android.ugc.aweme.commercialize.widget;

import X.AnonymousClass1938;
import X.AnonymousClass1955;
import X.C09BC;
import X.C10VM;
import X.C1355280lGN;
import X.C146D;
import X.C1558450qY4;
import X.C1564560qhv;
import X.C195J;
import X.C195O;
import X.C197Q;
import X.C197Z;
import X.C929170aB6;
import X.C951690alQ;
import X.InterfaceC215219194k;
import Y.ARunnableS175S0200000_44;
import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageMaskLayer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppAdUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class AdFeedLiveBottomBarWidget extends C197Q {
    public final C146D j;
    public AdHalfWebPageContainer k;
    public AdHalfWebPageMaskLayer l;

    /* renamed from: m, reason: collision with root package name */
    public C10VM f9216m;
    public Runnable n;
    public final Lazy o;

    @Override // X.C197Q, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C197Q, X.AbstractC1330370kcC
    public final void onDestroy() {
        super.onDestroy();
        if (AnonymousClass1938.LJIILL(this.h)) {
            release();
        }
    }

    @Override // X.C197Q
    public final void LJIJJ() {
        super.LJIJJ();
        this.d.al1("ad_feed_on_page_selected", this, false);
        this.d.al1("ad_feed_on_page_unselected", this, false);
        this.d.al1("action_ad_paid_live_mask_show", this, false);
    }

    public final void release() {
        View view = this.c;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.n);
        }
        this.n = null;
        C10VM c10vm = this.f9216m;
        if (c10vm != null) {
            ((AnonymousClass1955) c10vm).LJIIJJI();
        }
        this.f9216m = null;
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final void LJJ() {
        Fragment fragment;
        if (this.h != null && this.d != null && this.k != null && this.l != null && (fragment = this.i) != null && fragment.isAdded() && this.f9216m == null && this.a != null) {
            InterfaceC215219194k interfaceC215219194kProvideAdHalfWebPageControllerBuilder = AdCardServiceImpl.LIZ().provideAdHalfWebPageControllerBuilder();
            Context mContext = this.a;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            C195O context = interfaceC215219194kProvideAdHalfWebPageControllerBuilder.setContext(mContext);
            Aweme aweme = this.h;
            Intrinsics.checkNotNull(aweme);
            context.LIZ.LIZLLL = aweme;
            AdHalfWebPageContainer adHalfWebPageContainer = this.k;
            Intrinsics.checkNotNull(adHalfWebPageContainer);
            context.LIZIZ(adHalfWebPageContainer);
            AdHalfWebPageMaskLayer adHalfWebPageMaskLayer = this.l;
            Intrinsics.checkNotNull(adHalfWebPageMaskLayer);
            AnonymousClass1955 anonymousClass1955 = context.LIZ;
            anonymousClass1955.LJI = adHalfWebPageMaskLayer;
            anonymousClass1955.LJ = 2;
            Fragment fragment2 = this.i;
            Intrinsics.checkNotNull(fragment2);
            FragmentManager childFragmentManager = fragment2.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            AnonymousClass1955 anonymousClass19552 = context.LIZ;
            anonymousClass19552.LJIIIIZZ = childFragmentManager;
            Fragment fragment3 = this.i;
            if (fragment3 != null) {
                anonymousClass19552.LJII = fragment3;
            }
            this.f9216m = anonymousClass19552;
            anonymousClass19552.LJI();
            EventBusWrapper.register(this);
        }
    }

    public final void LJJI() {
        C10VM c10vm;
        if (((C197Z) this.o.getValue()).LIZ(this.j.getAweme()) && (c10vm = this.f9216m) != null) {
            AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) c10vm;
            anonymousClass1955.LJIJ.post(new ARunnableS175S0200000_44(anonymousClass1955, new C1355280lGN((int) TimeUnit.SECONDS.toMillis(AnonymousClass1938.LJFF(this.j, "3")), "passive_show"), 24));
            if (C1564560qhv.LIZLLL(this.h)) {
                MiniAppServiceProxy.inst().getService().preloadMiniApp(MiniAppAdUtils.LIZ(this.h), MiniAppAdUtils.LIZIZ(this.h));
            }
        }
    }

    @Override // X.C197Q, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    public AdFeedLiveBottomBarWidget(C146D dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.j = dataProvider;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(342));
    }

    @Override // X.AbstractC1330370kcC
    public final void LJIJ(View view) throws Throwable {
        AdHalfWebPageContainer adHalfWebPageContainer;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1ec8, viewGroup, true);
            }
        }
        AdHalfWebPageMaskLayer adHalfWebPageMaskLayer = null;
        if (view != null) {
            adHalfWebPageContainer = (AdHalfWebPageContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zs);
        } else {
            adHalfWebPageContainer = null;
        }
        this.k = adHalfWebPageContainer;
        if (adHalfWebPageContainer != null) {
            adHalfWebPageContainer.setRadius(UnitUtils.dp2px(8.0d));
        }
        if (view != null) {
            adHalfWebPageMaskLayer = (AdHalfWebPageMaskLayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zu);
        }
        this.l = adHalfWebPageMaskLayer;
    }

    @Override // X.C197Q
    public final void LJIJI(C929170aB6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIJI(params);
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.i, null, true);
        if (viewModelProviderLIZ != null) {
            viewModelProviderLIZ.get(C195J.class);
        }
        if (!AdDisableUnusedTraceExp.LIZ()) {
            AdCardTraceLogger.LIZ.LJ(this.h);
        }
        if (AnonymousClass1938.LJIILL(this.h)) {
            View view = this.c;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.n);
            }
            Runnable runnable = new Runnable() { // from class: X.197X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJ();
                }
            };
            this.n = runnable;
            View view2 = this.c;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, runnable, 1000L);
            }
        }
        ((C197Z) this.o.getValue()).LIZIZ(params.LIZ);
    }

    @Subscribe
    public final void onEvent(C1558450qY4 c1558450qY4) {
        C10VM c10vm;
        AwemeRawAd awemeRawAdLIZIZ;
        if (c1558450qY4 == null || c1558450qY4.LIZLLL != this.a.hashCode()) {
            return;
        }
        Aweme aweme = this.h;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLiveStrongStyleCardInfo() != null && TextUtils.equals(c1558450qY4.LJFF, "10")) {
            return;
        }
        Object systemService = ApplicationHolder.getApplication().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        float f = this.a.getResources().getDisplayMetrics().density / displayMetrics.density;
        int i = c1558450qY4.LIZIZ;
        int i2 = (int) (i / f);
        int i3 = c1558450qY4.LIZ;
        int i4 = (int) (i3 / f);
        int i5 = c1558450qY4.LIZJ;
        if (i5 != 1) {
            if (i5 == 2 && (c10vm = this.f9216m) != null) {
                ((AnonymousClass1955) c10vm).LJFF(i, i3);
                return;
            }
            return;
        }
        C10VM c10vm2 = this.f9216m;
        if (c10vm2 == null) {
            return;
        }
        ((AnonymousClass1955) c10vm2).LJ(i2, i4);
    }

    @Override // X.C197Q
    /* renamed from: LJIJJLI */
    public final void onChanged(C09BC c09bc) {
        String str;
        super.onChanged(c09bc);
        if (c09bc != null && (str = c09bc.LIZ) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1963787075) {
                if (iHashCode != -1540531799) {
                    if (iHashCode == -1132409520 && str.equals("ad_feed_on_page_selected") && AnonymousClass1938.LJIILL(this.h)) {
                        IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
                        if (iFeedAdTraceLogServiceLJ != null) {
                            iFeedAdTraceLogServiceLJ.LIZJ(this.h, false);
                        }
                        if (this.f9216m == null) {
                            View view = this.c;
                            if (view != null) {
                                TimonTransmit.android_view_View_removeCallbacks(view, this.n);
                            }
                            LJJ();
                            LJJI();
                            return;
                        }
                        LJJI();
                        return;
                    }
                    return;
                }
                if (!str.equals("ad_feed_on_page_unselected") || !AnonymousClass1938.LJIILL(this.h)) {
                    return;
                }
                if (!AdDisableUnusedTraceExp.LIZ()) {
                    AdCardTraceLogger adCardTraceLogger = AdCardTraceLogger.LIZ;
                    Aweme aweme = this.h;
                    adCardTraceLogger.getClass();
                    AdCardTraceLogger.LJII(aweme);
                }
                release();
                return;
            }
            if (!str.equals("action_ad_paid_live_mask_show") || !AnonymousClass1938.LJIILL(this.h)) {
                return;
            }
            release();
        }
    }
}
