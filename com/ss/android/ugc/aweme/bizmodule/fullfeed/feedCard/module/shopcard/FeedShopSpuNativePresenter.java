package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.shopcard;

import X.AbstractC1011080cJD;
import X.AbstractC1011380cJh;
import X.C0XNL;
import X.C1010650cIW;
import X.C1010780cIj;
import X.C1010920cIx;
import X.C1010930cIy;
import X.C1010990cJ4;
import X.C1011000cJ5;
import X.C1011150cJK;
import X.C1011160cJL;
import X.C1011190cJO;
import X.C1011200cJP;
import X.C1011460cJp;
import X.C1011470cJq;
import X.C1012160cKx;
import X.C14HE;
import X.C2161008Rx;
import X.C2197008cP;
import X.C2227308hI;
import X.C23573095k;
import X.C507710Jos;
import X.C507730Jou;
import X.C547560LSt;
import X.C920003bv;
import X.InterfaceC1010840cIp;
import X.InterfaceC2154508Pk;
import X.RunnableC1010340cI1;
import Y.AObserverS253S0100000_23;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.ContentBgAnimator;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.MainPoiInfoView;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.ShopCardMainPoiContainer;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.SpuInfoListView;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.SpuNativeNearbyShopView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.BackGroundInfo;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt;
import com.ss.android.ugc.aweme.feed.model.poi.NearbyPoiInfoStruct;
import com.ss.android.ugc.aweme.feed.model.poi.RecommendInfoStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SpuInfoStruct;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardFactory;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayerLoaderConfig;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS638S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class FeedShopSpuNativePresenter extends AbstractC1011080cJD implements InterfaceC1010840cIp, View.OnLongClickListener, InterfaceC2154508Pk {
    public boolean A;
    public long B;
    public ConstraintLayout e;
    public FrameLayout f;
    public ImageView g;
    public View h;
    public AppCompatImageView i;
    public AppCompatImageView j;
    public AppCompatImageView k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public ShopCardMainPoiContainer f8750m;
    public SmartImageView n;
    public SpuNativeNearbyShopView o;
    public View p;
    public SmartImageView q;
    public int r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public FeedShopCardStruct f8751t;
    public C1010930cIy u;
    public GeckoResourceLoader v;
    public C1011000cJ5 w;
    public C1011160cJL y;
    public ContentBgAnimator z;
    public Boolean x = Boolean.FALSE;
    public final RunnableC1010340cI1 C = new Runnable() { // from class: X.0cI1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            SmartImageView smartImageView = this.a.n;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            C1011160cJL c1011160cJL = this.a.y;
            if (c1011160cJL != null) {
                ((Animator) c1011160cJL.LIZIZ.getValue()).start();
            }
        }
    };

    @Override // X.InterfaceC1010840cIp
    public final void dismiss() {
    }

    @Override // X.AbstractC1011080cJD
    public final void unBindSafe() {
        V();
    }

    public final void V() {
        C1010920cIx c1010920cIx;
        if (Build.VERSION.SDK_INT >= 26) {
            ContentBgAnimator contentBgAnimator = this.z;
            if (contentBgAnimator != null && ((Animator) contentBgAnimator.LIZIZ.getValue()).isStarted()) {
                ((Animator) contentBgAnimator.LIZIZ.getValue()).cancel();
            }
            ShopCardMainPoiContainer shopCardMainPoiContainer = this.f8750m;
            if (shopCardMainPoiContainer != null && (c1010920cIx = shopCardMainPoiContainer.j) != null) {
                c1010920cIx.LIZ();
            }
            ConstraintLayout constraintLayout = this.e;
            if (constraintLayout != null) {
                TimonTransmit.android_view_View_removeCallbacks(constraintLayout, this.C);
            }
            SmartImageView smartImageView = this.n;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            C1011160cJL c1011160cJL = this.y;
            if (c1011160cJL != null && ((Animator) c1011160cJL.LIZIZ.getValue()).isStarted()) {
                ((Animator) c1011160cJL.LIZIZ.getValue()).cancel();
            }
        }
    }

    @Override // X.AbstractC1011080cJD
    public final void T() {
        this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pmz);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ive);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.mnc);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yqa);
        this.i = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.mzo);
        this.j = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_h_res_0x7f0a593d);
        this.k = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_r_res_0x7f0a5947);
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pm0);
        this.f8750m = (ShopCardMainPoiContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ixq);
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p_v);
        this.o = (SpuNativeNearbyShopView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pm4);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b9k);
        this.q = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_i_res_0x7f0a58ee);
        this.w = new C1011000cJ5(this.g);
        ShopCardMainPoiContainer shopCardMainPoiContainer = this.f8750m;
        if (shopCardMainPoiContainer != null) {
            shopCardMainPoiContainer.LIZ(this.o, this);
        }
        ConstraintLayout constraintLayout = this.e;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(constraintLayout, this);
        }
        SmartImageView smartImageView = this.n;
        if (smartImageView != null) {
            this.y = new C1011160cJL(smartImageView);
        }
        View view = this.p;
        if (view != null) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context = getQContext().context();
            c14he.getClass();
            IMExtKt.setHeight(view, C14HE.LJFF(context));
        }
        ArrayList arrayList = new ArrayList();
        AppCompatImageView appCompatImageView = this.i;
        if (appCompatImageView != null) {
            arrayList.add(appCompatImageView);
        }
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            arrayList.add(viewGroup);
        }
        this.z = new ContentBgAnimator(arrayList);
    }

    @Override // X.InterfaceC1010840cIp
    public final void LLIILZL(String str) {
        C1010650cIW.LIZLLL(this.f8751t, str, 1);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return W(this, view);
        }
        OperateMonitor.onLongClick(view, FeedShopSpuNativePresenter.class.getName());
        return W(this, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1011080cJD
    public final void observeVM(Fragment fragment) {
        final C1011000cJ5 c1011000cJ5;
        if (fragment != 0) {
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            nearbyFeedCardVM.a.observe(fragment, new AObserverS253S0100000_23(this, 12));
            nearbyFeedCardVM.d.observe(fragment, new C507710Jos(new ALambdaS907S0100000_23(this, 286)));
        }
        if (Build.VERSION.SDK_INT >= 26 && (c1011000cJ5 = this.w) != null && fragment != 0 && (fragment instanceof QViewModelOwner)) {
            ((NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class)).h.observe(fragment, new C507730Jou(new ALambdaS907S0100000_23(c1011000cJ5, 284)));
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0cJ2
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    DCard dCard = c1011000cJ5.LIZIZ;
                    if (dCard != null) {
                        dCard.LIZ();
                    }
                    c1011000cJ5.LIZIZ = null;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47, types: [com.ss.android.ugc.aweme.base.model.UrlModel] */
    /* JADX WARN: Type inference failed for: r1v76 */
    @Override // X.AbstractC1011080cJD
    public final void U(AbstractC1011380cJh abstractC1011380cJh) throws Throwable {
        FeedShopCardStruct feedShopCardStruct;
        ViewGroup.LayoutParams layoutParams;
        int iDip2Px;
        ViewGroup.LayoutParams layoutParams2;
        int iDip2Px2;
        int i;
        Integer colorCode;
        C1010930cIy c1010930cIy;
        String str;
        String str2;
        Boolean boolValueOf;
        ShopCardMainPoiContainer shopCardMainPoiContainer;
        boolean z;
        SpuNativeNearbyShopView spuNativeNearbyShopView;
        int i2;
        int iCoerceAtMost;
        String spuName;
        String content;
        String originPrice;
        String discount;
        ?? headImage;
        BackGroundInfo backgroundInfo;
        String lynxUrl;
        Activity activity;
        Aweme aweme;
        String aid;
        String aid2;
        C2197008cP c2197008cP;
        C1011150cJK c1011150cJK;
        C1011470cJq c1011470cJq;
        Aweme aweme2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        String str3;
        BackGroundInfo backgroundInfo2;
        FrameLayout.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Aweme aweme3;
        String price = null;
        if (abstractC1011380cJh != null && (aweme3 = abstractC1011380cJh.b) != null) {
            feedShopCardStruct = aweme3.getFeedShopCardStruct();
        } else {
            feedShopCardStruct = null;
        }
        this.f8751t = feedShopCardStruct;
        float fDip2Px = UIUtils.dip2Px(getQContext().context(), 44.0f);
        int statusBarHeight = ScreenUtils.getStatusBarHeight();
        View view = this.h;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (C14HE.LJIIJJI() <= 0) {
                fDip2Px += statusBarHeight;
            }
            this.s = fDip2Px;
            marginLayoutParams.topMargin = (int) fDip2Px;
            View view2 = this.h;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            }
        }
        if (C14HE.LJIJ <= 0) {
            Context context = getQContext().context();
            C14HE c14he = C920003bv.LIZ;
            Context context2 = getQContext().context();
            c14he.getClass();
            iDip2Px = (int) UIUtils.dip2Px(context, C14HE.LJIIJ(context2));
            View view3 = this.p;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            View view4 = this.p;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            iDip2Px = 0;
        }
        ConstraintLayout constraintLayout = this.e;
        if (constraintLayout != null) {
            layoutParams2 = constraintLayout.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams3.bottomMargin = iDip2Px;
            ConstraintLayout constraintLayout2 = this.e;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams3);
            }
        }
        Context context3 = getQContext().context();
        if (C14HE.LJIJ <= 0) {
            C920003bv.LIZ.getClass();
            iDip2Px2 = (int) UIUtils.dip2Px(context3, C14HE.LJIIJ(context3));
        } else {
            iDip2Px2 = 0;
        }
        int i3 = (C14HE.LJIJI - iDip2Px2) - ((int) this.s);
        float fLIZIZ = C23573095k.LIZIZ(590);
        float f = i3;
        if (f < C23573095k.LIZIZ(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)) {
            i = 2;
        } else if (f < fLIZIZ) {
            i = 1;
        } else {
            i = 0;
        }
        this.r = i;
        C1010930cIy c1010930cIy2 = C1010990cJ4.LIZ;
        FeedShopCardStruct feedShopCardStruct2 = this.f8751t;
        if (feedShopCardStruct2 != null && (backgroundInfo2 = feedShopCardStruct2.getBackgroundInfo()) != null) {
            colorCode = backgroundInfo2.getColorCode();
        } else {
            colorCode = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, colorCode);
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                if (iLIZIZ != 3) {
                    c1010930cIy = C1010990cJ4.LIZ;
                } else {
                    c1010930cIy = C1010990cJ4.LIZLLL;
                }
            } else {
                c1010930cIy = C1010990cJ4.LIZJ;
            }
        } else {
            c1010930cIy = C1010990cJ4.LIZIZ;
        }
        this.u = c1010930cIy;
        C1010930cIy c1010930cIy3 = this.u;
        if (c1010930cIy3 != null) {
            str = c1010930cIy3.LJI;
        } else {
            str = null;
        }
        GeckoResourceLoader geckoResourceLoader = new GeckoResourceLoader(C547560LSt.LJFF(str));
        this.v = geckoResourceLoader;
        AppCompatImageView appCompatImageView = this.i;
        C1010930cIy c1010930cIy4 = this.u;
        if (c1010930cIy4 != null) {
            str2 = c1010930cIy4.LJII;
        } else {
            str2 = null;
        }
        geckoResourceLoader.LJIIIIZZ(appCompatImageView, C547560LSt.LJFF(str2), true, 480, R.drawable.__res_0x7f084a0b);
        GeckoResourceLoader geckoResourceLoader2 = this.v;
        if (geckoResourceLoader2 != null) {
            SmartImageView smartImageView = this.n;
            C1010930cIy c1010930cIy5 = this.u;
            if (c1010930cIy5 != null) {
                str3 = c1010930cIy5.LJIIIIZZ;
            } else {
                str3 = null;
            }
            geckoResourceLoader2.LJIIIZ(smartImageView, C547560LSt.LJFF(str3), true, 0, null);
        }
        GeckoResourceLoader geckoResourceLoader3 = this.v;
        if (geckoResourceLoader3 != null) {
            geckoResourceLoader3.LJIIIZ(this.q, "/material/texture.png", true, 0, null);
        }
        AppCompatImageView appCompatImageView2 = this.k;
        if (appCompatImageView2 != null) {
            C1010930cIy c1010930cIy6 = this.u;
            if (c1010930cIy6 != null) {
                numValueOf3 = Integer.valueOf(c1010930cIy6.LIZJ);
            } else {
                numValueOf3 = null;
            }
            appCompatImageView2.setImageResource(C547560LSt.LIZIZ(0, numValueOf3));
        }
        AppCompatImageView appCompatImageView3 = this.j;
        if (appCompatImageView3 != null) {
            C1010930cIy c1010930cIy7 = this.u;
            if (c1010930cIy7 != null) {
                numValueOf2 = Integer.valueOf(c1010930cIy7.LIZIZ);
            } else {
                numValueOf2 = null;
            }
            appCompatImageView3.setImageResource(C547560LSt.LIZIZ(0, numValueOf2));
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.g;
        if (imageView2 != null) {
            C1010930cIy c1010930cIy8 = this.u;
            if (c1010930cIy8 != null) {
                numValueOf = Integer.valueOf(c1010930cIy8.LIZ);
            } else {
                numValueOf = null;
            }
            imageView2.setImageResource(C547560LSt.LIZIZ(0, numValueOf));
        }
        FeedShopCardStruct feedShopCardStruct3 = this.f8751t;
        if (feedShopCardStruct3 != null && (backgroundInfo = feedShopCardStruct3.getBackgroundInfo()) != null && (lynxUrl = backgroundInfo.getLynxUrl()) != null && Build.VERSION.SDK_INT >= 26) {
            Context context4 = getQContext().context();
            if (context4 instanceof Activity) {
                activity = (Activity) context4;
            } else {
                activity = null;
            }
            C1011000cJ5 c1011000cJ5 = this.w;
            if (c1011000cJ5 != null) {
                AbstractC1011380cJh abstractC1011380cJh2 = this.d;
                if (abstractC1011380cJh2 != null) {
                    aweme = abstractC1011380cJh2.b;
                } else {
                    aweme = null;
                }
                FrameLayout frameLayout = this.f;
                Map<String, Object> mapLJFF = C1012160cKx.LJFF(new JSONObject(FormatExtensionKtKt.toJSONString(aweme)));
                Object obj = ((HashMap) mapLJFF).get("feed_shop_card");
                if (frameLayout != null && activity != null && obj != null) {
                    C1011150cJK c1011150cJK2 = new C1011150cJK();
                    C1011190cJO c1011190cJO = new C1011190cJO();
                    DCardLynxLayerLoaderConfig dCardLynxLayerLoaderConfig = new DCardLynxLayerLoaderConfig();
                    dCardLynxLayerLoaderConfig.LIZ = lynxUrl;
                    dCardLynxLayerLoaderConfig.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("common_biz_data", obj), TuplesKt.to("aweme", mapLJFF));
                    c1011190cJO.LIZJ = dCardLynxLayerLoaderConfig;
                    C1011460cJp c1011460cJp = new C1011460cJp();
                    c1011460cJp.LIZIZ = new ALambdaS638S0200000_23(frameLayout, c1011000cJ5, 1);
                    c1011190cJO.LIZLLL = c1011460cJp;
                    List<? extends C1011200cJP> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1011190cJO);
                    Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
                    c1011150cJK2.LIZIZ = listListOf;
                    C1011470cJq c1011470cJq2 = new C1011470cJq();
                    c1011470cJq2.LIZ = "PoiShopCard_bg";
                    c1011470cJq2.LIZIZ = aweme;
                    c1011150cJK2.LIZ = c1011470cJq2;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    DCard dCard = c1011000cJ5.LIZIZ;
                    if (dCard != null && (c1011150cJK = dCard.LIZIZ) != null && (c1011470cJq = c1011150cJK.LIZ) != null && (aweme2 = c1011470cJq.LIZIZ) != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (!Intrinsics.areEqual(aid, aid2)) {
                        DCard dCard2 = c1011000cJ5.LIZIZ;
                        if (dCard2 != null) {
                            dCard2.LIZ();
                        }
                        c1011000cJ5.LIZIZ = null;
                    }
                    if (c1011000cJ5.LIZIZ == null) {
                        DCard dCardLIZ = DCardFactory.LIZ(activity, c1011150cJK2);
                        c1011000cJ5.LIZIZ = dCardLIZ;
                        DCardLynxLayer dCardLynxLayerLIZ = C1012160cKx.LIZ(dCardLIZ);
                        if (dCardLynxLayerLIZ != null && (c2197008cP = dCardLynxLayerLIZ.LJIIJJI) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c2197008cP);
                            frameLayout.addView(c2197008cP, new ViewGroup.LayoutParams(-1, -1));
                        }
                    }
                } else {
                    View view5 = c1011000cJ5.LIZ;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                }
            }
        }
        GeckoResourceLoader geckoResourceLoader4 = this.v;
        if (geckoResourceLoader4 != null) {
            boolValueOf = Boolean.valueOf(geckoResourceLoader4.LIZJ());
        } else {
            boolValueOf = null;
        }
        this.x = boolValueOf;
        FeedShopCardStruct feedShopCardStruct4 = this.f8751t;
        if (feedShopCardStruct4 != null && (shopCardMainPoiContainer = this.f8750m) != null) {
            C1010930cIy c1010930cIy9 = this.u;
            int i4 = this.r;
            shopCardMainPoiContainer.b = c1010930cIy9;
            shopCardMainPoiContainer.i = feedShopCardStruct4;
            MainPoiInfoView mainPoiInfoView = shopCardMainPoiContainer.c;
            if (mainPoiInfoView != null) {
                mainPoiInfoView.o = feedShopCardStruct4;
                SimplePoiInfoStruct poiInfoStruct = feedShopCardStruct4.getPoiInfoStruct();
                if (poiInfoStruct != null) {
                    C1010780cIj c1010780cIj = C1010780cIj.LIZ;
                    DmtTextView dmtTextView = mainPoiInfoView.b;
                    String poiName = poiInfoStruct.getPoiName();
                    c1010780cIj.getClass();
                    C1010780cIj.LIZ(dmtTextView, poiName);
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayList) C1010780cIj.LJ(poiInfoStruct)).iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        String str4 = (String) next;
                        if (i5 == 0) {
                            sb.append(str4);
                        } else {
                            sb.append(" · ");
                            sb.append(str4);
                        }
                        i5 = i6;
                    }
                    C1010780cIj c1010780cIj2 = C1010780cIj.LIZ;
                    DmtTextView dmtTextView2 = mainPoiInfoView.c;
                    String string = sb.toString();
                    c1010780cIj2.getClass();
                    C1010780cIj.LIZ(dmtTextView2, string);
                }
                boolean zLIZIZ = FeedShopCardStructKt.LIZIZ(feedShopCardStruct4);
                List<RecommendInfoStruct> recommendInfo = feedShopCardStruct4.getRecommendInfo();
                if (recommendInfo != null) {
                    int i7 = 0;
                    for (Object obj2 : recommendInfo) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RecommendInfoStruct recommendInfoStruct = (RecommendInfoStruct) obj2;
                        if (i7 != 0) {
                            if (i7 != 1) {
                                if (i7 == 2) {
                                    MainPoiInfoView.D1(mainPoiInfoView.k, mainPoiInfoView.l, mainPoiInfoView.f8754m, recommendInfoStruct, zLIZIZ);
                                }
                            } else {
                                MainPoiInfoView.D1(mainPoiInfoView.h, mainPoiInfoView.i, mainPoiInfoView.j, recommendInfoStruct, zLIZIZ);
                            }
                        } else {
                            MainPoiInfoView.D1(mainPoiInfoView.e, mainPoiInfoView.f, mainPoiInfoView.g, recommendInfoStruct, zLIZIZ);
                        }
                        i7 = i8;
                    }
                }
            }
            SpuInfoListView spuInfoListView = shopCardMainPoiContainer.d;
            if (spuInfoListView != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(spuInfoListView, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(spuInfoListView);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    spuInfoListView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
                spuInfoListView.a.clear();
                List<SpuInfoStruct> listSpuInfoList = feedShopCardStruct4.spuInfoList();
                if (i4 == 0) {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(listSpuInfoList.size(), 2);
                } else {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(listSpuInfoList.size(), 1);
                }
                for (int i9 = 0; i9 < iCoerceAtMost; i9++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(spuInfoListView.getContext()), R.layout.__res_0x7f0d26b3, spuInfoListView, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                    if (i9 == 0) {
                        marginLayoutParams2.topMargin = (int) C23573095k.LIZIZ(12);
                    } else {
                        marginLayoutParams2.topMargin = (int) C23573095k.LIZIZ(16);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding((int) C23573095k.LIZIZ(16), 0, (int) C23573095k.LIZIZ(16), 0);
                    spuInfoListView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                        spuInfoListView.a.add(new C2161008Rx((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, spuInfoListView.b));
                    }
                }
                Iterator<C2161008Rx> it2 = spuInfoListView.a.iterator();
                int i10 = 0;
                while (it2.hasNext()) {
                    C2161008Rx next2 = it2.next();
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C2161008Rx c2161008Rx = next2;
                    SpuInfoStruct spuInfoStruct = listSpuInfoList.get(i10);
                    c2161008Rx.LJIIIZ = spuInfoStruct;
                    c2161008Rx.LJIIJ = feedShopCardStruct4;
                    SmartImageView smartImageView2 = c2161008Rx.LIZJ;
                    if (smartImageView2 != null) {
                        if (spuInfoStruct != null) {
                            headImage = spuInfoStruct.getHeadImage();
                        } else {
                            headImage = price;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(headImage));
                        lightenImageRequestBuilderLoad.callerId("feed_shop_spu_card_spu");
                        lightenImageRequestBuilderLoad.into(smartImageView2);
                        lightenImageRequestBuilderLoad.display();
                    }
                    C1010780cIj c1010780cIj3 = C1010780cIj.LIZ;
                    DmtTextView dmtTextView3 = c2161008Rx.LIZLLL;
                    if (spuInfoStruct != null) {
                        spuName = spuInfoStruct.getSpuName();
                    } else {
                        spuName = price;
                    }
                    c1010780cIj3.getClass();
                    C1010780cIj.LIZ(dmtTextView3, spuName);
                    DmtTextView dmtTextView4 = c2161008Rx.LJ;
                    if (spuInfoStruct != null) {
                        content = spuInfoStruct.getContent();
                    } else {
                        content = price;
                    }
                    C1010780cIj.LIZ(dmtTextView4, content);
                    if (spuInfoStruct != null) {
                        price = spuInfoStruct.getPrice();
                        originPrice = spuInfoStruct.getOriginPrice();
                        discount = spuInfoStruct.getDiscount();
                    } else {
                        originPrice = price;
                        discount = price;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(price) && StringUtilsKt.isNonNullOrEmpty(originPrice) && StringUtilsKt.isNonNullOrEmpty(discount)) {
                        View view6 = c2161008Rx.LJIIIIZZ;
                        if (view6 != null) {
                            view6.setVisibility(0);
                        }
                        c2161008Rx.LIZ(price);
                        DmtTextView dmtTextView5 = c2161008Rx.LJI;
                        if (dmtTextView5 != null) {
                            dmtTextView5.setVisibility(0);
                        }
                        DmtTextView dmtTextView6 = c2161008Rx.LJI;
                        if (dmtTextView6 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append((char) 165);
                            sb2.append(originPrice);
                            dmtTextView6.setText(StringBuilderCache.release(sb2));
                            dmtTextView6.getPaint().setFlags(16);
                        }
                        DmtTextView dmtTextView7 = c2161008Rx.LJII;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setVisibility(0);
                        }
                        DmtTextView dmtTextView8 = c2161008Rx.LJII;
                        if (dmtTextView8 != null) {
                            dmtTextView8.setText(discount);
                        }
                    } else if (StringUtilsKt.isNonNullOrEmpty(price)) {
                        View view7 = c2161008Rx.LJIIIIZZ;
                        if (view7 != null) {
                            view7.setVisibility(0);
                        }
                        c2161008Rx.LIZ(price);
                        DmtTextView dmtTextView9 = c2161008Rx.LJI;
                        if (dmtTextView9 != null) {
                            dmtTextView9.setVisibility(8);
                        }
                        DmtTextView dmtTextView10 = c2161008Rx.LJII;
                        if (dmtTextView10 != null) {
                            dmtTextView10.setVisibility(8);
                        }
                    } else {
                        View view8 = c2161008Rx.LJIIIIZZ;
                        if (view8 != null) {
                            view8.setVisibility(8);
                        }
                    }
                    i10 = i11;
                    price = null;
                }
            }
            C1010930cIy c1010930cIy10 = shopCardMainPoiContainer.b;
            if (c1010930cIy10 != null) {
                ViewGroup viewGroup = shopCardMainPoiContainer.e;
                if (viewGroup != null) {
                    viewGroup.setBackgroundResource(c1010930cIy10.LIZLLL);
                }
                TextView textView = shopCardMainPoiContainer.f;
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(shopCardMainPoiContainer.getContext().getResources(), c1010930cIy10.LJFF));
                }
                AppCompatImageView appCompatImageView4 = shopCardMainPoiContainer.g;
                if (appCompatImageView4 != null) {
                    appCompatImageView4.setImageResource(c1010930cIy10.LJ);
                }
            }
            if (i4 == 2) {
                z = true;
            } else {
                z = false;
            }
            SpuNativeNearbyShopView spuNativeNearbyShopView2 = shopCardMainPoiContainer.a;
            if (spuNativeNearbyShopView2 != null) {
                if (!z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                spuNativeNearbyShopView2.setVisibility(i2);
            }
            if (!z && (spuNativeNearbyShopView = shopCardMainPoiContainer.a) != null) {
                List<NearbyPoiInfoStruct> nearbyPoiInfo = feedShopCardStruct4.getNearbyPoiInfo();
                spuNativeNearbyShopView.e = feedShopCardStruct4;
                if (nearbyPoiInfo != null && !nearbyPoiInfo.isEmpty()) {
                    spuNativeNearbyShopView.setVisibility(0);
                    if (nearbyPoiInfo.size() == 1) {
                        SmartImageView smartImageView3 = spuNativeNearbyShopView.a;
                        if (smartImageView3 != null) {
                            smartImageView3.setVisibility(8);
                        }
                    } else {
                        SmartImageView smartImageView4 = spuNativeNearbyShopView.a;
                        if (smartImageView4 != null) {
                            smartImageView4.setVisibility(0);
                        }
                    }
                    StringBuilder sb3 = new StringBuilder();
                    int i12 = 0;
                    for (Object obj3 : nearbyPoiInfo) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NearbyPoiInfoStruct nearbyPoiInfoStruct = (NearbyPoiInfoStruct) obj3;
                        if (i12 != 0) {
                            if (i12 == 1) {
                                String nearbyPoiName = nearbyPoiInfoStruct.getNearbyPoiName();
                                if (sb3.length() != 0 && nearbyPoiName != null && nearbyPoiName.length() != 0) {
                                    sb3.append("、");
                                }
                                sb3.append(nearbyPoiInfoStruct.getNearbyPoiName());
                                SmartImageView smartImageView5 = spuNativeNearbyShopView.b;
                                if (smartImageView5 != null) {
                                    C1010780cIj c1010780cIj4 = C1010780cIj.LIZ;
                                    UrlModel headImage2 = nearbyPoiInfoStruct.getHeadImage();
                                    c1010780cIj4.getClass();
                                    C1010780cIj.LIZLLL(smartImageView5, headImage2);
                                }
                            }
                        } else {
                            sb3.append(nearbyPoiInfoStruct.getNearbyPoiName());
                            SmartImageView smartImageView6 = spuNativeNearbyShopView.a;
                            if (smartImageView6 != null) {
                                C1010780cIj c1010780cIj5 = C1010780cIj.LIZ;
                                UrlModel headImage3 = nearbyPoiInfoStruct.getHeadImage();
                                c1010780cIj5.getClass();
                                C1010780cIj.LIZLLL(smartImageView6, headImage3);
                            }
                        }
                        i12 = i13;
                    }
                    C1010780cIj c1010780cIj6 = C1010780cIj.LIZ;
                    DmtTextView dmtTextView11 = spuNativeNearbyShopView.c;
                    String string2 = sb3.toString();
                    c1010780cIj6.getClass();
                    C1010780cIj.LIZ(dmtTextView11, string2);
                    return;
                }
                spuNativeNearbyShopView.setVisibility(8);
            }
        }
    }

    @Override // X.InterfaceC2154508Pk
    public final void LJJJJI(String clickArea, NearbyPoiInfoStruct nearbyPoiInfoStruct) {
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        FeedShopCardStruct feedShopCardStruct = null;
        if (Intrinsics.areEqual("long_press", clickArea)) {
            AbstractC1011380cJh abstractC1011380cJh = this.d;
            if (abstractC1011380cJh != null) {
                aweme2 = abstractC1011380cJh.b;
            } else {
                aweme2 = null;
            }
            Context context = getQContext().context();
            C1010780cIj.LIZ.getClass();
            C1010780cIj.LJFF(context, aweme2, this);
        }
        AbstractC1011380cJh abstractC1011380cJh2 = this.d;
        if (abstractC1011380cJh2 != null && (aweme = abstractC1011380cJh2.b) != null) {
            feedShopCardStruct = aweme.getFeedShopCardStruct();
        }
        C1010650cIW.LIZJ(clickArea, feedShopCardStruct, nearbyPoiInfoStruct, 1);
    }

    public static boolean W(FeedShopSpuNativePresenter feedShopSpuNativePresenter, View view) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(feedShopSpuNativePresenter.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.sho23.FeedShopSpuNativePresenter", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_module_shopcard_FeedShopSpuNativePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        feedShopSpuNativePresenter.getClass();
        feedShopSpuNativePresenter.LJJJJI("long_press", null);
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
