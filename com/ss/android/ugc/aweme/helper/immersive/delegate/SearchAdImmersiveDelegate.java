package com.ss.android.ugc.aweme.helper.immersive.delegate;

import X.C0Y9L;
import X.C0Y9Q;
import X.C0YB9;
import X.C0YN2;
import X.C0YOQ;
import X.C1178580gfN;
import X.C1972707hK;
import X.C2199208cl;
import X.C550610Lbs;
import X.C874840YDn;
import X.C876170YIq;
import X.C876240YIx;
import X.C877410YNk;
import X.InterfaceC1177560gdj;
import X.InterfaceC870590Xyo;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.event.SearchImmersiveEggEvent;
import com.ss.android.ugc.aweme.commercialize.model.AdPopConfig;
import com.ss.android.ugc.aweme.commercialize.setting.SearchSoftAdNewEnableSettings;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.discover.model.immersive.MediaVideoTimeModel;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchAdImmersiveDelegate;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchSimpleVideoView;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdImmersiveDelegate implements InterfaceC1177560gdj {
    public SearchImmersiveConfig LIZ;
    public SearchSimpleVideoView LIZIZ;
    public SearchLiveView LIZJ;
    public C876170YIq LIZLLL;
    public C550610Lbs LJ;
    public long LJFF;
    public boolean LJI;

    @Override // X.InterfaceC1177560gdj
    public final void LJII(SearchImmersiveHelper.ImmersiveDisplay by) {
        Intrinsics.checkNotNullParameter(by, "by");
    }

    @Override // X.InterfaceC1177560gdj
    public final View LJIIJ(FragmentActivity activity, SearchImmersiveConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // X.InterfaceC1177560gdj
    public final InterfaceC873680Y9b LIZIZ() {
        String type;
        SearchLiveView searchLiveView;
        SearchImmersiveConfig searchImmersiveConfig = this.LIZ;
        if (searchImmersiveConfig != null) {
            type = searchImmersiveConfig.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, UGCMonitor.TYPE_VIDEO)) {
            SearchSimpleVideoView searchSimpleVideoView = this.LIZIZ;
            if (searchSimpleVideoView == null) {
                return null;
            }
            return searchSimpleVideoView.getMCore();
        }
        if (!Intrinsics.areEqual(type, "live") || (searchLiveView = this.LIZJ) == null) {
            return null;
        }
        return searchLiveView.getLiveCore();
    }

    public final HashMap<String, Object> LJIIL() {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Long displayType;
        String aid;
        Aweme aweme2;
        SearchImmersiveConfig searchImmersiveConfig = this.LIZ;
        if (searchImmersiveConfig != null && (aweme = searchImmersiveConfig.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (displayType = awemeRawAdLIZIZ.getDisplayType()) != null && displayType.longValue() >= 69) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("module", "head_image");
            pairArr[1] = TuplesKt.to("index", ProfileManager.VERSION);
            SearchImmersiveConfig searchImmersiveConfig2 = this.LIZ;
            if (searchImmersiveConfig2 == null || (aweme2 = searchImmersiveConfig2.getAweme()) == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            pairArr[2] = TuplesKt.to("video_item_id", aid);
            return MapsKt__MapsKt.hashMapOf(pairArr);
        }
        return new HashMap<>();
    }

    public final ItemMobParam LJIILIIL() {
        String str;
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str2;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
        String str3 = "";
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ2.LIZ) == null) {
            str = "";
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ2 = c1178580gfN.LIZ();
        if (iSearchCommonMobParamProviderLIZ2 != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ2.LIZ()) != null && (str2 = searchCommonMobParamLIZ.LIZIZ) != null) {
            str3 = str2;
        }
        String strLJFF = C1972707hK.LIZ.LJFF(str);
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "general_search";
        itemMobParam.LJIIL = str;
        itemMobParam.LJIILJJIL = str;
        itemMobParam.LJIIZILJ = 0;
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJFF = str3;
        itemMobParam.LJIL = new ALambdaS905S0100000_21(this, 131);
        itemMobParam.LJJIFFI = new ALambdaS905S0100000_21(this, 132);
        return itemMobParam;
    }

    @Override // X.InterfaceC1177560gdj
    public final boolean LIZJ(String businessType) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        return Intrinsics.areEqual(businessType, "ad");
    }

    @Override // X.InterfaceC1177560gdj
    public final void LIZ(SearchImmersiveHelper.ImmersiveDisplay by) {
        SearchPlayerCore mCore;
        Intrinsics.checkNotNullParameter(by, "by");
        if (by == SearchImmersiveHelper.ImmersiveDisplay.RESET) {
            SearchSimpleVideoView searchSimpleVideoView = this.LIZIZ;
            if (searchSimpleVideoView != null) {
                searchSimpleVideoView.getMCore().LJIIIZ();
            }
            SearchSimpleVideoView searchSimpleVideoView2 = this.LIZIZ;
            if (searchSimpleVideoView2 != null && (mCore = searchSimpleVideoView2.getMCore()) != null) {
                mCore.wI();
            }
        }
    }

    @Override // X.InterfaceC1177560gdj
    public final SmartImageView LJIIIIZZ(FragmentActivity activity, final SearchImmersiveConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        SmartImageView smartImageView = new SmartImageView(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, LJIIJJI(activity, config));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) config.getImageURL());
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0YIs
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                SearchAdDataUtils.INSTANCE.logAd(config.getAweme(), "othershow_fail", "head_image", false, 0L, null, true);
            }
        });
        return smartImageView;
    }

    public final ViewGroup.LayoutParams LJIIJJI(FragmentActivity fragmentActivity, SearchImmersiveConfig searchImmersiveConfig) {
        double ratio;
        if (searchImmersiveConfig.getRatio() == 0.0d) {
            ratio = 1.0d;
        } else {
            ratio = searchImmersiveConfig.getRatio();
        }
        return new ViewGroup.LayoutParams(UIUtils.getScreenWidth(fragmentActivity), ((int) (UIUtils.getScreenWidth(fragmentActivity) / ratio)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    @Override // X.InterfaceC1177560gdj
    public final View LJ(FragmentActivity activity, SearchImmersiveConfig config) {
        List<String> imageList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        final C876170YIq c876170YIq = new C876170YIq(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c876170YIq, LJIIJJI(activity, config));
        c876170YIq.a = config;
        if (config.getImageList() != null) {
            List<String> list = c876170YIq.b;
            SearchImmersiveConfig searchImmersiveConfig = c876170YIq.a;
            if (searchImmersiveConfig != null) {
                imageList = searchImmersiveConfig.getImageList();
            } else {
                imageList = null;
            }
            Intrinsics.checkNotNull(imageList);
            ((ArrayList) list).addAll(imageList);
        }
        ViewPager2 viewPager2 = c876170YIq.c;
        viewPager2.getContext();
        final List<String> list2 = c876170YIq.b;
        viewPager2.setAdapter(new RecyclerView.Adapter<C2199208cl>(list2) { // from class: X.08ck
            public final List<String> a;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                List<String> list3 = this.a;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            {
                this.a = list2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                SmartImageView smartImageView = new SmartImageView(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(-1, -1));
                return new C2199208cl(smartImageView);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                SmartImageView smartImageView;
                C2199208cl holder = (C2199208cl) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                List<String> list3 = this.a;
                if (list3 != null) {
                    String str = list3.get(i);
                    holder.getClass();
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
                    lightenImageRequestBuilderLoad.callerId("SearchImmersive");
                    View view = holder.a;
                    if (view instanceof SmartImageView) {
                        smartImageView = (SmartImageView) view;
                    } else {
                        smartImageView = null;
                    }
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                }
            }
        });
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0YIt
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                super.onPageSelected(i);
                c876170YIq.getClass();
            }
        });
        c876170YIq.LIZ(0.0f, 0);
        this.LIZLLL = c876170YIq;
        return c876170YIq;
    }

    @Override // X.InterfaceC1177560gdj
    public final View LJIIIZ(FragmentActivity activity, SearchImmersiveConfig config) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        if (config.getAdEgg() == null) {
            return null;
        }
        final C550610Lbs c550610Lbs = new C550610Lbs(activity);
        final AdPopConfig adEgg = config.getAdEgg();
        final ViewGroup.LayoutParams layoutParams = LJIIJJI(activity, config);
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        if (adEgg != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c550610Lbs, layoutParams);
            final AwemeRawAd awemeRawAd = new AwemeRawAd();
            awemeRawAd.setCreativeId(Long.valueOf(C877410YNk.LIZLLL(adEgg.getLogExtra())));
            awemeRawAd.setLogExtra(adEgg.getLogExtra());
            String logExtra = adEgg.getLogExtra();
            long jOptLong = 0;
            if (logExtra != null) {
                try {
                    jOptLong = new JSONObject(logExtra).optLong("group_id");
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.sea16", "ggrid", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            awemeRawAd.setGroupId(Long.valueOf(jOptLong));
            final String schema = adEgg.getSchema();
            if (schema == null) {
                schema = "";
            }
            C0YOQ.LIZLLL(adEgg.getSchema(), awemeRawAd, 12);
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(schema, new ContainerViewStrategy() { // from class: X.0YIu
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final boolean needAutoReleaseWhenDetached() {
                    return true;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    return c550610Lbs;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup.LayoutParams getLayoutParams() {
                    return layoutParams;
                }
            });
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
            SearchJson searchJson = SearchJson.LIZ;
            Gson gson = GsonUtil.getGson();
            searchJson.getClass();
            lynxInitDataWrapper.put("ad_egg", SearchJson.LIZ(gson, adEgg));
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapper);
            rifleLoaderBuilderWith.LJ = contextProviderFactory;
            rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0YIr
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    c550610Lbs.setKitViewService(iKitViewService);
                    C0YOQ.LIZJ(adEgg.getSchema(), awemeRawAd, 1, null, 56);
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (c550610Lbs.getVisibility() == 8) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c550610Lbs);
                    c550610Lbs.setVisibility(8);
                    C0YOQ.LIZJ(schema, awemeRawAd, 0, e.getMessage(), 48);
                }
            });
            rifleLoaderBuilderWith.LJJIIJZLJL = "SearchAdImmersive";
            c550610Lbs.a = rifleLoaderBuilderWith.load();
        }
        this.LJ = c550610Lbs;
        return c550610Lbs;
    }

    @Override // X.InterfaceC1177560gdj
    public final View LIZLLL(FragmentActivity activity, final SearchImmersiveConfig config, Function0<? extends InterfaceC872300Y3t> containerStatusProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        this.LIZ = config;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final SearchSimpleVideoView searchSimpleVideoView = new SearchSimpleVideoView(activity, null, 6);
        this.LIZIZ = searchSimpleVideoView;
        if (SearchSoftAdNewEnableSettings.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchSimpleVideoView, LJIIJJI(activity, config));
        }
        searchSimpleVideoView.setAweme(config.getAweme());
        searchSimpleVideoView.getMDataProvider().LJ(containerStatusProvider.invoke());
        searchSimpleVideoView.getMDataProvider().x = LJIILIIL();
        FrameLayout mLayoutPlayStatus = searchSimpleVideoView.getMLayoutPlayStatus();
        if (mLayoutPlayStatus != null) {
            mLayoutPlayStatus.setVisibility(8);
        }
        if (!SearchSoftAdNewEnableSettings.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchSimpleVideoView, LJIIJJI(activity, config));
        }
        CollectionsKt__MutableCollectionsKt.addAll(searchSimpleVideoView.n, new InterfaceC870590Xyo[]{new InterfaceC870590Xyo() { // from class: X.0Y6d
            @Override // X.InterfaceC870590Xyo
            public final void LJFF() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onFirstFrame() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onLoading() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onViewAttachedToWindow() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onViewDetachedFromWindow() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onPlay() {
                SearchAdImmersiveDelegate searchAdImmersiveDelegate = this.a;
                if (searchAdImmersiveDelegate.LJFF == 0 && !searchAdImmersiveDelegate.LJI) {
                    SearchAdDataUtils.INSTANCE.logAd(searchSimpleVideoView.getAweme(), "play", UGCMonitor.TYPE_VIDEO, false, 0L, this.a.LJIIL(), true);
                    this.a.LJI = true;
                }
                this.a.LJFF = System.currentTimeMillis();
            }

            @Override // X.InterfaceC870590Xyo
            public final void onPause() {
                Video video;
                if (this.a.LJI) {
                    SearchAdDataUtils searchAdDataUtils = SearchAdDataUtils.INSTANCE;
                    Aweme aweme = searchSimpleVideoView.getAweme();
                    HashMap<String, Object> mapLJIIL = this.a.LJIIL();
                    HashMap<String, Object> map = null;
                    numValueOf = null;
                    Integer numValueOf = null;
                    if (mapLJIIL != null) {
                        SearchAdImmersiveDelegate searchAdImmersiveDelegate = this.a;
                        SearchSimpleVideoView searchSimpleVideoView2 = searchSimpleVideoView;
                        mapLJIIL.put("duration", Long.valueOf(System.currentTimeMillis() - searchAdImmersiveDelegate.LJFF));
                        Aweme aweme2 = searchSimpleVideoView2.getAweme();
                        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                            numValueOf = Integer.valueOf(video.getVideoLength());
                        }
                        mapLJIIL.put("video_length", String.valueOf(numValueOf));
                        map = mapLJIIL;
                    }
                    searchAdDataUtils.logAd(aweme, "break", UGCMonitor.TYPE_VIDEO, false, 0L, map, true);
                    this.a.LJI = false;
                }
                this.a.LJFF = 0L;
            }

            @Override // X.InterfaceC870590Xyo
            public final void onEnded() {
                Aweme aweme;
                Integer numValueOf;
                Video video;
                Video video2;
                SearchAdDataUtils searchAdDataUtils = SearchAdDataUtils.INSTANCE;
                Aweme aweme2 = searchSimpleVideoView.getAweme();
                HashMap<String, Object> mapLJIIL = this.a.LJIIL();
                HashMap<String, Object> map = null;
                numValueOf = null;
                Integer numValueOf2 = null;
                if (mapLJIIL != null) {
                    SearchSimpleVideoView searchSimpleVideoView2 = searchSimpleVideoView;
                    Aweme aweme3 = searchSimpleVideoView2.getAweme();
                    if (aweme3 != null && (video2 = aweme3.getVideo()) != null) {
                        numValueOf = Integer.valueOf(video2.getVideoLength());
                    } else {
                        numValueOf = null;
                    }
                    mapLJIIL.put("duration", String.valueOf(numValueOf));
                    Aweme aweme4 = searchSimpleVideoView2.getAweme();
                    if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                        numValueOf2 = Integer.valueOf(video.getVideoLength());
                    }
                    mapLJIIL.put("video_length", String.valueOf(numValueOf2));
                    map = mapLJIIL;
                }
                searchAdDataUtils.logAd(aweme2, "over", UGCMonitor.TYPE_VIDEO, false, 0L, map, true);
                if (searchSimpleVideoView.getMDataProvider().i && (aweme = searchSimpleVideoView.getAweme()) != null && aweme.isAd()) {
                    searchAdDataUtils.logAd(searchSimpleVideoView.getAweme(), "play", UGCMonitor.TYPE_VIDEO, false, 0L, this.a.LJIIL(), true);
                }
            }

            @Override // X.InterfaceC870590Xyo
            public final void onError(String errorStr) {
                Intrinsics.checkNotNullParameter(errorStr, "errorStr");
            }

            @Override // X.InterfaceC870590Xyo
            public final void LJJIZ(int i) throws JSONException {
                Integer start;
                Integer step;
                SearchCommonMobParam searchCommonMobParamLIZ;
                MediaVideoTimeModel mediaVideoTime = config.getMediaVideoTime();
                String str = null;
                if (mediaVideoTime != null) {
                    start = mediaVideoTime.getStart();
                } else {
                    start = null;
                }
                int iLJI = C0G0D.LJI(start);
                MediaVideoTimeModel mediaVideoTime2 = config.getMediaVideoTime();
                if (mediaVideoTime2 != null) {
                    step = mediaVideoTime2.getStep();
                } else {
                    step = null;
                }
                int iLJI2 = C0G0D.LJI(step);
                if (!booleanRef.element && Math.abs(iLJI - i) <= iLJI2) {
                    JSONObject jSONObject = new JSONObject();
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                    if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                        str = searchCommonMobParamLIZ.LIZ;
                    }
                    jSONObject.put("search_id", str);
                    jSONObject.put("ms", iLJI);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    EventBusWrapper.post(new SearchImmersiveEggEvent("mediaVideoUpdate", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                    booleanRef.element = true;
                }
            }
        }});
        return searchSimpleVideoView;
    }

    @Override // X.InterfaceC1177560gdj
    public final C876240YIx LJFF(FragmentActivity activity, SearchImmersiveConfig config, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FrameLayout frameLayout = new FrameLayout(activity);
        SmartImageView smartImageView = new SmartImageView(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, i + iRoundToInt));
        smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f085618);
        lightenImageRequestBuilderLoad.blur(new BlurOptions(25));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("SearchImmersive");
        lightenImageRequestBuilderLoad.display();
        frameLayout.addView(smartImageView);
        return new C876240YIx(iRoundToInt, frameLayout);
    }

    @Override // X.InterfaceC1177560gdj
    public final View LJI(FragmentActivity activity, SearchImmersiveConfig config, Function0<? extends InterfaceC872300Y3t> containerStatusProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        Aweme aweme = config.getAweme();
        String title = null;
        if (aweme == null) {
            return null;
        }
        this.LIZ = config;
        SearchLiveView searchLiveView = new SearchLiveView(activity, null, 6);
        this.LIZJ = searchLiveView;
        C0Y9L c0y9lLIZ = C0Y9Q.LIZ(new ALambdaS494S0200000_21(searchLiveView, (SearchLiveView) containerStatusProvider, (Function0<? extends InterfaceC872300Y3t>) 41));
        searchLiveView.LJI(new C0YB9(activity, searchLiveView.getLiveCore().getDataProvider()));
        searchLiveView.getDataProvider().d = c0y9lLIZ;
        C874840YDn c874840YDnLIZJ = C0YN2.LIZJ(aweme);
        if (c874840YDnLIZJ.LIZ > c874840YDnLIZJ.LIZIZ) {
            searchLiveView.getLiveCore().setFitType(1);
        } else {
            searchLiveView.getLiveCore().setFitType(0);
        }
        SearchMediaCenter.LIZ.LJIILJJIL(searchLiveView.getLiveCore());
        searchLiveView.LIZLLL(aweme, LJIILIIL());
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ != null) {
            title = roomLIZ.getTitle();
        }
        searchLiveView.setContentDescription(title);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchLiveView, LJIIJJI(activity, config));
        return this.LIZJ;
    }
}
