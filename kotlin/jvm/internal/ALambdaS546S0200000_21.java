package kotlin.jvm.internal;

import X.AbstractC1023460cdB;
import X.C041I;
import X.C0Y11;
import X.C0Y3F;
import X.C0Y3G;
import X.C0Y4G;
import X.C0Y5P;
import X.C0Y8U;
import X.C0Y9L;
import X.C0YAW;
import X.C0YF9;
import X.C0YFA;
import X.C0YFB;
import X.C0YFC;
import X.C0YMY;
import X.C0YN1;
import X.C0YN2;
import X.C0YN5;
import X.C0YN6;
import X.C0YN7;
import X.C0YOX;
import X.C0YWY;
import X.C0Z7H;
import X.C1065003zJ;
import X.C1074350dxG;
import X.C1171180gTR;
import X.C1181130gjU;
import X.C1214220har;
import X.C14HI;
import X.C1501405nV;
import X.C1502205nd;
import X.C1IWY;
import X.C404380Fmb;
import X.C408500FtF;
import X.C788990UqU;
import X.C850710XIs;
import X.C861140XjZ;
import X.C861250Xjk;
import X.C861500Xk9;
import X.C861570XkG;
import X.C865370XqO;
import X.C866380Xs1;
import X.C869760XxT;
import X.C869770XxU;
import X.C870470Xyc;
import X.C871010XzU;
import X.C872240Y3n;
import X.C874790YDi;
import X.C875110YEo;
import X.C875160YEt;
import X.C875200YEx;
import X.C875420YFt;
import X.C875450YFw;
import X.C875570YGi;
import X.C875580YGj;
import X.C876470YJu;
import X.C877530YNw;
import X.C878550YRu;
import X.C879300YUr;
import X.C881420YbB;
import X.C881940Yc1;
import X.C883110Ydu;
import X.C883380YeL;
import X.C885310YhS;
import X.C885890YiO;
import X.C886700Yjh;
import X.C887370Ykm;
import X.C888920YnH;
import X.C889060YnV;
import X.C889660YoT;
import X.C889980Yoz;
import X.C889990Yp0;
import X.C890000Yp1;
import X.C891380YrF;
import X.C892850Ytc;
import X.C893390YuU;
import X.C893560Yul;
import X.C893570Yum;
import X.C893630Yus;
import X.C893960YvP;
import X.C894550YwM;
import X.C895310Yxa;
import X.C896870Z0g;
import X.C938603ev;
import X.InterfaceC864550Xp4;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.InterfaceC873080Y6t;
import X.InterfaceC877200YMp;
import X.InterfaceC878570YRw;
import X.InterfaceC881440YbD;
import X.InterfaceC884060YfR;
import X.InterfaceC886820Yjt;
import X.InterfaceC887470Ykw;
import X.InterfaceC889200Ynj;
import X.InterfaceC889500YoD;
import X.InterfaceC890040Yp5;
import X.InterfaceC890160YpH;
import X.InterfaceC891850Ys0;
import X.InterfaceC892030YsI;
import X.InterfaceC894070Yva;
import X.InterfaceC894400Yw7;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.continueplay.SearchContinueBubbleHelper;
import com.ss.android.ugc.aweme.base.module.desc.DescPresenter;
import com.ss.android.ugc.aweme.base.module.player.PressPresenter;
import com.ss.android.ugc.aweme.base.module.player.controller.ProgressBarPresenter;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoMixEnterPresenter;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoRelatedEnterPresenter;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.chapter.SearchChapterView;
import com.ss.android.ugc.aweme.commercialize.crash.CommercializeCrashDataManagerService;
import com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder;
import com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdBottomBarElement;
import com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdFeedbackElement;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdBottomBarManager;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityLiveScrollStateObserver;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchCommodityLiveViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchCommodityAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleCardViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common.SearchCommodityUserViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate;
import com.ss.android.ugc.aweme.discover.commodity.topsection.HybridTopSectionManager;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.viewmodel.AIIconType;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchCarBrandAladdinViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMusicAladdinViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardQuestionnairePresenter;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.FeedBoxBanner;
import com.ss.android.ugc.aweme.discover.model.ImgContent;
import com.ss.android.ugc.aweme.discover.model.ImgTextContent;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.presenter.SearchMusicFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveReplayViewHolder;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.utils.ColorUtilsKt;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer.AiDrawerContainerPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.BaseAiWrapContentCard;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.SearchAiNativeWrapLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiStatusViewModule;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory;
import com.ss.android.ugc.aweme.search.cachalot.factory.SearchWebViewCardFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.topsection.TopSectionManager;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.CardStatusChangeAbility;
import com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.render.loader.ReuseRenderLoader;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.SearchIntermediateCachalotCard;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeAsyncPending;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder;
import com.ss.android.ugc.aweme.search.viewholder.SearchGridRelatedWordsViewHolder;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity;
import com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment;
import com.ss.android.ugc.aweme.topic.ui.viewholder.TopicBulletViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.aweme.widget.SearchCouponContainer;
import com.ss.android.ugc.aweme.widget.commercialize.SearchAdCouponContainer;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideo;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideoV2;
import com.ss.android.ugc.aweme.xsearch.longvideo.SearchLongVideoV2ForLynx;
import com.ss.android.ugc.aweme.xsearch.mixbullet.SearchBulletViewHolderScrollObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class ALambdaS546S0200000_21 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS546S0200000_21(InterfaceC864550Xp4 interfaceC864550Xp4, InterfaceC864550Xp4<Object, Object> interfaceC864550Xp42, BaseSearchComponentModule<Object, Object> baseSearchComponentModule) {
        super(0);
        this.$t = baseSearchComponentModule;
        this.l0 = interfaceC864550Xp4;
        this.l1 = interfaceC864550Xp42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(C875110YEo c875110YEo, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c875110YEo;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(C878550YRu c878550YRu, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c878550YRu;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(C0YWY c0ywy, ProgressBarPresenter progressBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0ywy;
        this.l1 = progressBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(C885890YiO c885890YiO, RecomWordData recomWordData, int i) {
        super(0);
        this.$t = i;
        this.l1 = c885890YiO;
        this.l0 = recomWordData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(C886700Yjh c886700Yjh, InterfaceC886820Yjt interfaceC886820Yjt, int i) {
        super(0);
        this.$t = i;
        this.l1 = c886700Yjh;
        this.l0 = interfaceC886820Yjt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(C891380YrF c891380YrF, SearchMusicFragment searchMusicFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = c891380YrF;
        this.l1 = searchMusicFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(Context context, Configuration configuration, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = configuration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(Context context, SearchChapterView searchChapterView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = searchChapterView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(View view, C875110YEo c875110YEo, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c875110YEo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(View view, C889060YnV c889060YnV, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c889060YnV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(View view, SearchMultiVideoViewHolder searchMultiVideoViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = searchMultiVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(View view, SearchCommodityLynxViewHolder searchCommodityLynxViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = searchCommodityLynxViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(View view, SearchLiveCommoditySingleCardViewHolder searchLiveCommoditySingleCardViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = searchLiveCommoditySingleCardViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(View view, SearchGridRelatedWordsViewHolder searchGridRelatedWordsViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = searchGridRelatedWordsViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(ViewGroup viewGroup, SearchWebViewCardFactory.WebViewCachalotCardImpl webViewCachalotCardImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = webViewCachalotCardImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(RecyclerView recyclerView, C881940Yc1 c881940Yc1, int i) {
        super(0);
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = c881940Yc1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(RecyclerView recyclerView, C885310YhS c885310YhS, int i) {
        super(0);
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = c885310YhS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(ReadableMap readableMap, LynxSearchLongVideo lynxSearchLongVideo, int i) {
        super(0);
        this.$t = i;
        this.l0 = readableMap;
        this.l1 = lynxSearchLongVideo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(ReadableMap readableMap, LynxSearchLongVideoV2 lynxSearchLongVideoV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = readableMap;
        this.l1 = lynxSearchLongVideoV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchContinueBubbleHelper searchContinueBubbleHelper, ProgressBarPresenter progressBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchContinueBubbleHelper;
        this.l1 = progressBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(DescPresenter descPresenter, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l1 = descPresenter;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(PressPresenter pressPresenter, SearchCardParams searchCardParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = pressPresenter;
        this.l0 = searchCardParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchVideoMixEnterPresenter searchVideoMixEnterPresenter, SearchCardParams searchCardParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoMixEnterPresenter;
        this.l0 = searchCardParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchVideoRelatedEnterPresenter searchVideoRelatedEnterPresenter, SearchCardParams searchCardParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoRelatedEnterPresenter;
        this.l0 = searchCardParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(CommercialFlowFeedDelegateV2 commercialFlowFeedDelegateV2, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = commercialFlowFeedDelegateV2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchAdMixStaggerVideoViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchAdBottomBarElement searchAdBottomBarElement, C0YOX c0yox, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchAdBottomBarElement;
        this.l0 = c0yox;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchMultiVideoItemViewHolder searchMultiVideoItemViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchMultiVideoItemViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchCommodityFeedBoxBannerViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(BaseSearchCommodityLiveViewHolder baseSearchCommodityLiveViewHolder, C0Y9L c0y9l, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseSearchCommodityLiveViewHolder;
        this.l0 = c0y9l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchCommodityUserViewHolder searchCommodityUserViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchCommodityUserViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchCarBrandAladdinViewHolder searchCarBrandAladdinViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchCarBrandAladdinViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchMixVideoViewHolder searchMixVideoViewHolder, MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchMixVideoViewHolder;
        this.l0 = maxLinesEllipsizeEndTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchMusicAladdinViewHolder searchMusicAladdinViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchMusicAladdinViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(MixBaseViewHolderCard mixBaseViewHolderCard, CachalotContext cachalotContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = mixBaseViewHolderCard;
        this.l0 = cachalotContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS546S0200000_21(SearchCommonCard searchCommonCard, SearchCommonCard<T> searchCommonCard2, CachalotContext cachalotContext) {
        super(0);
        this.$t = cachalotContext;
        this.l1 = searchCommonCard;
        this.l0 = searchCommonCard2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchLiveReplayViewHolder searchLiveReplayViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchLiveReplayViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(Aweme aweme, SearchMixBulletViewHolder searchMixBulletViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = searchMixBulletViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(Aweme aweme, CardStatusChangeAbility cardStatusChangeAbility, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = cardStatusChangeAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(QContext qContext, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l0 = qContext;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(QContext qContext, MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, int i) {
        super(0);
        this.$t = i;
        this.l1 = qContext;
        this.l0 = maxLinesEllipsizeEndTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(AiDrawerContainerPresenter aiDrawerContainerPresenter, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = aiDrawerContainerPresenter;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS546S0200000_21(BaseAiWrapContentCard baseAiWrapContentCard, BaseAiWrapContentCard<T> baseAiWrapContentCard2, CachalotContext cachalotContext) {
        super(0);
        this.$t = cachalotContext;
        this.l1 = baseAiWrapContentCard;
        this.l0 = baseAiWrapContentCard2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS546S0200000_21(SearchAiStatusViewModule searchAiStatusViewModule, SearchAiStatusViewModule searchAiStatusViewModule2, InterfaceC891850Ys0<?> interfaceC891850Ys0) {
        super(0);
        this.$t = interfaceC891850Ys0;
        this.l1 = searchAiStatusViewModule;
        this.l0 = searchAiStatusViewModule2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchLynxCardFactory.CachalotCardImpl cachalotCardImpl, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = cachalotCardImpl;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchLynxCardFactory.MixSearchCachalotCardImpl mixSearchCachalotCardImpl, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = mixSearchCachalotCardImpl;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, SurfaceTexture surfaceTexture, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoListenerDelegate;
        this.l0 = surfaceTexture;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoListenerDelegate;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, MediaError mediaError, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoListenerDelegate;
        this.l0 = mediaError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, PlayerEvent playerEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoListenerDelegate;
        this.l0 = playerEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchIntermediateCachalotCard searchIntermediateCachalotCard, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchIntermediateCachalotCard;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchOptimizeAsyncPending searchOptimizeAsyncPending, C893960YvP c893960YvP, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchOptimizeAsyncPending;
        this.l0 = c893960YvP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchBaseLiveViewHolder searchBaseLiveViewHolder, C0Y9L c0y9l, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchBaseLiveViewHolder;
        this.l0 = c0y9l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(VisualSearchBaseStaggerQuickViewHolder visualSearchBaseStaggerQuickViewHolder, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = visualSearchBaseStaggerQuickViewHolder;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS546S0200000_21(SearchCouponContainer searchCouponContainer, SearchCouponContainer searchCouponContainer2, List<Coupon> list) {
        super(0);
        this.$t = list;
        this.l1 = searchCouponContainer;
        this.l0 = searchCouponContainer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchAdCouponContainer searchAdCouponContainer, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchAdCouponContainer;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(LynxSearchLongVideo lynxSearchLongVideo, ReadableMap readableMap, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxSearchLongVideo;
        this.l0 = readableMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(LynxSearchLongVideoV2 lynxSearchLongVideoV2, ReadableMap readableMap, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxSearchLongVideoV2;
        this.l0 = readableMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(CachalotContext cachalotContext, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = cachalotContext;
        this.l1 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS546S0200000_21(CachalotContext cachalotContext, CachalotContext cachalotContext2, BaseAiWrapContentCard<T> baseAiWrapContentCard) {
        super(0);
        this.$t = baseAiWrapContentCard;
        this.l0 = cachalotContext;
        this.l1 = cachalotContext2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS546S0200000_21(Ref.ObjectRef objectRef, Ref.ObjectRef<SearchAggregateCommodity> objectRef2, HybridTopSectionManager hybridTopSectionManager) {
        super(0);
        this.$t = hybridTopSectionManager;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS546S0200000_21(Ref.ObjectRef objectRef, Ref.ObjectRef<SearchAggregateCommodity> objectRef2, TopSectionManager topSectionManager) {
        super(0);
        this.$t = topSectionManager;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(JSONObject jSONObject, KiwiBaseBulletDelegate kiwiBaseBulletDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = kiwiBaseBulletDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(JSONObject jSONObject, SearchBaseBulletDelegate searchBaseBulletDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = searchBaseBulletDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(JSONObject jSONObject, com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBaseBulletDelegate kiwiBaseBulletDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = kiwiBaseBulletDelegate;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        final SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder = (SearchCommodityFeedBoxBannerViewHolder) aLambdaS546S0200000_21.l1;
        final View view = (View) aLambdaS546S0200000_21.l0;
        return new InterfaceC877200YMp() { // from class: X.0YNa
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC877200YMp
            public final void LIZ(View view2, SearchAggregateCommodity data, Function1<? super C877190YMo, Unit> withParams) throws JSONException {
                ImgTextContent imgTextContent;
                String bannerSchema;
                Object obj;
                String string;
                JSONObject jSONObject;
                String imprId;
                Object obj2;
                ImgContent imgContent;
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(withParams, "withParams");
                if (1 == searchCommodityFeedBoxBannerViewHolder.J2()) {
                    FeedBoxBanner feedBanner = data.getFeedBanner();
                    if (feedBanner != null && (imgContent = feedBanner.getImgContent()) != null) {
                        bannerSchema = imgContent.getBannerSchema();
                    } else {
                        return;
                    }
                } else {
                    FeedBoxBanner feedBanner2 = data.getFeedBanner();
                    if (feedBanner2 != null && (imgTextContent = feedBanner2.getImgTextContent()) != null) {
                        bannerSchema = imgTextContent.getBannerSchema();
                    } else {
                        return;
                    }
                }
                if (bannerSchema != null) {
                    Uri uri = Uri.parse(bannerSchema);
                    Intrinsics.checkNotNull(uri);
                    String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "meta_params");
                    if (queryParameterSafely == null || !(true ^ StringsKt__StringsKt.isBlank(queryParameterSafely))) {
                        queryParameterSafely = "{}";
                    }
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "banner";
                    String queryParameter = uri.getQueryParameter("extraLogParams");
                    if (queryParameter != null) {
                        try {
                            String strOptString = new JSONObject(queryParameter).optString("enter_method");
                            Result.m1866constructorimpl(strOptString);
                            obj = strOptString;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.SearchCommodityFeedBoxBannerViewHolder$schemaClicker$2$1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            obj = objCreateFailure;
                        }
                        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                        T t2 = obj;
                        if (zM1872isFailureimpl || obj == null) {
                            t2 = "banner";
                        }
                        objectRef.element = t2;
                    }
                    Map<String, Object> logInfo = data.getLogInfo();
                    if (logInfo == null || (obj2 = logInfo.get("source_method")) == null || (string = obj2.toString()) == null) {
                        string = "banner";
                    }
                    try {
                        jSONObject = new JSONObject(queryParameterSafely);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.SearchCommodityFeedBoxBannerViewHolder$schemaClicker$2$1", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    Uri.Builder builderBuildUpon = SchemaUtilsKt.removeQueryParameterSafely(uri, "meta_params").buildUpon();
                    Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("enter_method", (String) objectRef.element).appendQueryParameter("carrier_type", searchCommodityFeedBoxBannerViewHolder.s);
                    LogPbBean logPbBean = data.getLogPbBean();
                    if (logPbBean != null) {
                        imprId = logPbBean.getImprId();
                    } else {
                        imprId = null;
                    }
                    builderAppendQueryParameter.appendQueryParameter("log_pb", imprId).appendQueryParameter("ecom_entrance_form", string).appendQueryParameter("enter_from", "search_ecommerce").appendQueryParameter("source_page", C0YNF.LIZLLL(searchCommodityFeedBoxBannerViewHolder.getContext()));
                    JSONObject jSONObjectK2 = searchCommodityFeedBoxBannerViewHolder.K2();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("carrier_source", C0YNF.LIZLLL(searchCommodityFeedBoxBannerViewHolder.getContext()));
                    jSONObject2.put("enter_method", objectRef.element);
                    jSONObject2.put("source_method", string);
                    jSONObject2.put("search_id", C1176270gbe.LIZLLL());
                    jSONObject2.put("search_params", jSONObjectK2);
                    ISearchBusinessService.LIZ.getClass();
                    C877210YMq.LIZ().LJJI();
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                    if (iSearchCommonMobParamProviderLIZ != null) {
                        builderBuildUpon.appendQueryParameter("search_keyword", iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ);
                        jSONObject2.put("search_keyword", iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ);
                    }
                    JSONObject jSONObject3 = new JSONObject(jSONObject.optString("entrance_info", "{}"));
                    Iterator<String> itKeys = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject3.opt(next));
                    }
                    jSONObject.put("entrance_info", jSONObject2);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("ecom_entrance_form", "banner");
                    jSONObject4.put("source_method", string);
                    jSONObject4.put("search_params", jSONObjectK2);
                    builderBuildUpon.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    builderBuildUpon.appendQueryParameter("tracker", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("search_params", jSONObjectK2);
                    builderBuildUpon.appendQueryParameter("v3_events_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                    withParams.invoke(new C877190YMo(jSONObjectK2, string));
                    SmartRouter.buildRoute(view.getContext(), builderBuildUpon.toString()).open();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        InterfaceC864550Xp4 interfaceC864550Xp4 = (InterfaceC864550Xp4) aLambdaS546S0200000_21.l0;
        if (interfaceC864550Xp4 == null) {
            return ((BaseSearchComponentModule) aLambdaS546S0200000_21.l1).LJJII();
        }
        return interfaceC864550Xp4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        final MixBaseViewHolderCard mixBaseViewHolderCard = (MixBaseViewHolderCard) aLambdaS546S0200000_21.l1;
        final CachalotContext cachalotContext = (CachalotContext) aLambdaS546S0200000_21.l0;
        return new FeedCardHost() { // from class: X.0Xxo
            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
            public final CachalotContext getContext() {
                return cachalotContext;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
            public final int getAdapterPosition() {
                return mixBaseViewHolderCard.getBindPosition();
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
            public final View getView() {
                return FeedCardHost.DefaultImpls.getView(this);
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
            public final boolean isRefresh() {
                return FeedCardHost.DefaultImpls.isRefresh(this);
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost
            public final int getColumnWidth() {
                FeedCardHost host = mixBaseViewHolderCard.getHost();
                if (host != null) {
                    return host.getColumnWidth();
                }
                return 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return new C885890YiO(((C886700Yjh) aLambdaS546S0200000_21.l1).LJI, (InterfaceC886820Yjt) aLambdaS546S0200000_21.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS546S0200000_21 aLambdaS546S0200000_21) throws JSONException {
        ((C885890YiO) aLambdaS546S0200000_21.l1).LJIIIZ((RecomWordData) aLambdaS546S0200000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS546S0200000_21 aLambdaS546S0200000_21) throws JSONException {
        ((C885890YiO) aLambdaS546S0200000_21.l1).LJIIIZ((RecomWordData) aLambdaS546S0200000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return Integer.valueOf(C14HI.LIZ((Context) aLambdaS546S0200000_21.l0, (Configuration) aLambdaS546S0200000_21.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ReadableMap readableMap = (ReadableMap) aLambdaS546S0200000_21.l0;
        if (readableMap != null) {
            C883110Ydu c883110Ydu = (C883110Ydu) ((LynxSearchLongVideo) aLambdaS546S0200000_21.l1).mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            c883110Ydu.setLogExtra(hashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ReadableMap readableMap = (ReadableMap) aLambdaS546S0200000_21.l0;
        if (readableMap != null) {
            ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS546S0200000_21.l1).mView).setSeq(readableMap.getInt("seq"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ReadableMap readableMap = (ReadableMap) aLambdaS546S0200000_21.l0;
        if (readableMap != null) {
            SearchLongVideoV2ForLynx searchLongVideoV2ForLynx = (SearchLongVideoV2ForLynx) ((LynxSearchLongVideoV2) aLambdaS546S0200000_21.l1).mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            searchLongVideoV2ForLynx.setLogExtra(hashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return new SearchAdBottomBarManager(((SearchAdBottomBarElement) aLambdaS546S0200000_21.l1).LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SearchAdBottomBarElement) aLambdaS546S0200000_21.l1).LIZLLL, R.id.lk0), ((C0YOX) aLambdaS546S0200000_21.l0).LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return new C877530YNw(((SearchAdFeedbackElement) aLambdaS546S0200000_21.l1).LJIIZILJ(), ((SearchAdFeedbackElement) aLambdaS546S0200000_21.l1).LIZLLL, ((C0YOX) aLambdaS546S0200000_21.l0).LIZLLL.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        View view = (View) aLambdaS546S0200000_21.l0;
        SearchMultiVideoViewHolder searchMultiVideoViewHolder = (SearchMultiVideoViewHolder) aLambdaS546S0200000_21.l1;
        return new SearchMultiVideoHolder(view, searchMultiVideoViewHolder.i, searchMultiVideoViewHolder.j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ALambdaS494S0200000_21 aLambdaS494S0200000_21 = new ALambdaS494S0200000_21((C0Y9L) aLambdaS546S0200000_21.l0, (C875420YFt) aLambdaS546S0200000_21.l1, 7);
        SearchAdCommodityLiveScrollStateObserver searchAdCommodityLiveScrollStateObserver = new SearchAdCommodityLiveScrollStateObserver();
        aLambdaS494S0200000_21.invoke(searchAdCommodityLiveScrollStateObserver);
        ((C875420YFt) aLambdaS546S0200000_21.l1).h = searchAdCommodityLiveScrollStateObserver;
        return searchAdCommodityLiveScrollStateObserver;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ALambdaS494S0200000_21 aLambdaS494S0200000_21 = new ALambdaS494S0200000_21((C0Y9L) aLambdaS546S0200000_21.l0, (C875450YFw) aLambdaS546S0200000_21.l1, 8);
        SearchAdCommodityLiveScrollStateObserver searchAdCommodityLiveScrollStateObserver = new SearchAdCommodityLiveScrollStateObserver();
        aLambdaS494S0200000_21.invoke(searchAdCommodityLiveScrollStateObserver);
        ((C875450YFw) aLambdaS546S0200000_21.l1).h = searchAdCommodityLiveScrollStateObserver;
        return searchAdCommodityLiveScrollStateObserver;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        SearchBulletViewHolderScrollObserver searchBulletViewHolderScrollObserver = new SearchBulletViewHolderScrollObserver((View) aLambdaS546S0200000_21.l0);
        final SearchCommodityLynxViewHolder searchCommodityLynxViewHolder = (SearchCommodityLynxViewHolder) aLambdaS546S0200000_21.l1;
        searchBulletViewHolderScrollObserver.f13726m = new InterfaceC889200Ynj() { // from class: X.0YoG
            @Override // X.InterfaceC889200Ynj
            public void onActiveEvent(int i) {
                boolean z;
                SearchCommodityLynxViewHolder searchCommodityLynxViewHolder2 = searchCommodityLynxViewHolder;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                searchCommodityLynxViewHolder2.D = z;
                searchCommodityLynxViewHolder2.H2(i);
            }
        };
        searchBulletViewHolderScrollObserver.n = new ALambdaS852S0100000_21(searchCommodityLynxViewHolder, 232);
        return searchBulletViewHolderScrollObserver;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ALambdaS494S0200000_21 aLambdaS494S0200000_21 = new ALambdaS494S0200000_21((C0Y9L) aLambdaS546S0200000_21.l0, (BaseSearchCommodityLiveViewHolder) aLambdaS546S0200000_21.l1, 13);
        SearchCommodityAutoPlayScrollStateObserver searchCommodityAutoPlayScrollStateObserver = new SearchCommodityAutoPlayScrollStateObserver();
        aLambdaS494S0200000_21.invoke(searchCommodityAutoPlayScrollStateObserver);
        ((BaseSearchCommodityLiveViewHolder) aLambdaS546S0200000_21.l1).h = searchCommodityAutoPlayScrollStateObserver;
        return searchCommodityAutoPlayScrollStateObserver;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id._457_res_0x7f0ac9bc)).inflate();
        ((C875110YEo) aLambdaS546S0200000_21.l1).u = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        return new C875200YEx(viewInflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return ((JSONObject) aLambdaS546S0200000_21.l0).put("logPb", C404380Fmb.LIZIZ(((KiwiBaseBulletDelegate) aLambdaS546S0200000_21.l1).p));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return ((JSONObject) aLambdaS546S0200000_21.l0).put("logPb", GsonUtil.fromJson(GsonUtil.toJson(((KiwiBaseBulletDelegate) aLambdaS546S0200000_21.l1).p), Map.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return ((JSONObject) aLambdaS546S0200000_21.l0).put("logPb", C404380Fmb.LIZIZ(((SearchBaseBulletDelegate) aLambdaS546S0200000_21.l1).u));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return ((JSONObject) aLambdaS546S0200000_21.l0).put("logPb", GsonUtil.fromJson(GsonUtil.toJson(((SearchBaseBulletDelegate) aLambdaS546S0200000_21.l1).u), Map.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return Integer.valueOf(C14HI.LIZLLL((Context) aLambdaS546S0200000_21.l0, (Configuration) aLambdaS546S0200000_21.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return Integer.valueOf(C14HI.LIZ((Context) aLambdaS546S0200000_21.l0, (Configuration) aLambdaS546S0200000_21.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return Integer.valueOf(C14HI.LIZLLL((Context) aLambdaS546S0200000_21.l0, (Configuration) aLambdaS546S0200000_21.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return Integer.valueOf(C14HI.LIZ((Context) aLambdaS546S0200000_21.l0, (Configuration) aLambdaS546S0200000_21.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        C869760XxT c869760XxT = new C869760XxT((SearchMusicAladdinViewHolder) aLambdaS546S0200000_21.l1, "main_card");
        C869760XxT.LJFF(c869760XxT, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.w_p_res_0x7f0a97e9), null, 6);
        return c869760XxT;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return Integer.valueOf(C14HI.LIZLLL((Context) aLambdaS546S0200000_21.l0, (Configuration) aLambdaS546S0200000_21.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return Integer.valueOf(C14HI.LIZ((Context) aLambdaS546S0200000_21.l0, (Configuration) aLambdaS546S0200000_21.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        RecyclerView recyclerView = ((C891380YrF) aLambdaS546S0200000_21.l0).H;
        final SearchMusicFragment searchMusicFragment = (SearchMusicFragment) aLambdaS546S0200000_21.l1;
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Z1v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC897200Z1n abstractC897200Z1n = (AbstractC897200Z1n) searchMusicFragment.vW().getModel();
                if (abstractC897200Z1n != null) {
                    abstractC897200Z1n.LJJLJ();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return ((JSONObject) aLambdaS546S0200000_21.l0).put("logPb", C404380Fmb.LIZIZ(((com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBaseBulletDelegate) aLambdaS546S0200000_21.l1).n));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return ((JSONObject) aLambdaS546S0200000_21.l0).put("logPb", GsonUtil.fromJson(GsonUtil.toJson(((com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBaseBulletDelegate) aLambdaS546S0200000_21.l1).n), Map.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        return Integer.valueOf(C14HI.LIZLLL((Context) aLambdaS546S0200000_21.l0, (Configuration) aLambdaS546S0200000_21.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        VisualSearchBaseStaggerQuickViewHolder visualSearchBaseStaggerQuickViewHolder = (VisualSearchBaseStaggerQuickViewHolder) aLambdaS546S0200000_21.l1;
        Aweme aweme = (Aweme) aLambdaS546S0200000_21.l0;
        VisualSearchBaseStaggerQuickViewHolder.BtmArea btmArea = VisualSearchBaseStaggerQuickViewHolder.BtmArea.CARD;
        visualSearchBaseStaggerQuickViewHolder.getClass();
        return EventTrackingUtils.getBtmMobParam(VisualSearchBaseStaggerQuickViewHolder.k2(aweme, btmArea), ((VisualSearchBaseStaggerQuickViewHolder) aLambdaS546S0200000_21.l1).itemView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((SearchAdCouponContainer) aLambdaS546S0200000_21.l1);
        ((SearchAdCouponContainer) aLambdaS546S0200000_21.l1).addView((View) aLambdaS546S0200000_21.l0, new LinearLayout.LayoutParams(-2, -2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        BulletWrapperView bulletWrapperView;
        View view = (View) aLambdaS546S0200000_21.l0;
        if (!(view instanceof BulletWrapperView) || (bulletWrapperView = (BulletWrapperView) view) == null) {
            return null;
        }
        C889060YnV c889060YnV = (C889060YnV) aLambdaS546S0200000_21.l1;
        return new SearchBulletDelegate(c889060YnV.h, c889060YnV.i, bulletWrapperView, c889060YnV);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ReadableMap readableMap = (ReadableMap) aLambdaS546S0200000_21.l0;
        if (readableMap != null) {
            ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS546S0200000_21.l1).mView).setAwemeIndex(new C0Y4G((int) readableMap.getDouble("card_rank"), (int) readableMap.getDouble("aweme_index")));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ReadableMap readableMap = (ReadableMap) aLambdaS546S0200000_21.l0;
        if (readableMap != null) {
            C883110Ydu c883110Ydu = (C883110Ydu) ((LynxSearchLongVideo) aLambdaS546S0200000_21.l1).mView;
            String json = GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), readableMap);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            c883110Ydu.setLongAweme(json);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((C0YAW) ((LynxSearchLongVideoV2) aLambdaS546S0200000_21.l1).mView).LJIILIIL(((ReadableMap) aLambdaS546S0200000_21.l0).getInt("position", 0), null, ((ReadableMap) aLambdaS546S0200000_21.l0).getBoolean("shouldPlay", true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ReadableMap readableMap = (ReadableMap) aLambdaS546S0200000_21.l0;
        if (readableMap != null) {
            ((SearchLongVideoV2ForLynx) ((LynxSearchLongVideoV2) aLambdaS546S0200000_21.l1).mView).setAwemeIndex(new C0Y4G((int) readableMap.getDouble("card_rank"), (int) readableMap.getDouble("aweme_index")));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<Unit> qLiveData;
        QLiveData<Unit> qLiveData2;
        C0YWY c0ywy = ((SearchContinueBubbleHelper) aLambdaS546S0200000_21.l0).f;
        if (c0ywy != null && c0ywy.LJI != null) {
            C865370XqO c865370XqOU = ((ProgressBarPresenter) aLambdaS546S0200000_21.l1).U();
            if (c865370XqOU != null && (qLiveData2 = c865370XqOU.A) != null) {
                qLiveData2.setValue(Unit.INSTANCE);
            }
        } else {
            C865370XqO c865370XqOU2 = ((ProgressBarPresenter) aLambdaS546S0200000_21.l1).U();
            if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.B) != null) {
                qLiveData.setValue(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<Unit> qLiveData;
        QLiveData<Unit> qLiveData2;
        C0YWY c0ywy = (C0YWY) aLambdaS546S0200000_21.l0;
        if (c0ywy != null && c0ywy.LJI != null) {
            C865370XqO c865370XqOU = ((ProgressBarPresenter) aLambdaS546S0200000_21.l1).U();
            if (c865370XqOU != null && (qLiveData2 = c865370XqOU.A) != null) {
                qLiveData2.setValue(Unit.INSTANCE);
            }
        } else {
            C865370XqO c865370XqOU2 = ((ProgressBarPresenter) aLambdaS546S0200000_21.l1).U();
            if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.B) != null) {
                qLiveData.setValue(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ;
        View view = ((SearchAdMixStaggerVideoViewHolder) aLambdaS546S0200000_21.l1).w;
        if (view != null && (iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ()) != null) {
            return iCommercialFlowFeedServiceLIZ.LJIJJ(((SearchAdMixStaggerVideoViewHolder) aLambdaS546S0200000_21.l1).getContext(), (View) aLambdaS546S0200000_21.l0, view, ((SearchAdMixStaggerVideoViewHolder) aLambdaS546S0200000_21.l1).p1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        String str;
        C878550YRu c878550YRu = (C878550YRu) aLambdaS546S0200000_21.l1;
        InterfaceC878570YRw interfaceC878570YRw = c878550YRu.a;
        int adapterPosition = c878550YRu.getAdapterPosition();
        C878550YRu c878550YRu2 = (C878550YRu) aLambdaS546S0200000_21.l1;
        Music music = c878550YRu2.g;
        if (c878550YRu2.i) {
            str = "click_play_music";
        } else {
            str = "click_pause_music";
        }
        interfaceC878570YRw.LJFF(adapterPosition, music, str);
        ((C878550YRu) aLambdaS546S0200000_21.l1).i = !r1.i;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        SearchMultiVideoItemViewHolder searchMultiVideoItemViewHolder = (SearchMultiVideoItemViewHolder) aLambdaS546S0200000_21.l1;
        final C0Y8U c0y8u = searchMultiVideoItemViewHolder.d;
        final SearchVideoView searchVideoViewL2 = searchMultiVideoItemViewHolder.l2();
        final ImageView imageViewJ2 = ((SearchMultiVideoItemViewHolder) aLambdaS546S0200000_21.l1).j2();
        SearchMultiVideoItemViewHolder searchMultiVideoItemViewHolder2 = (SearchMultiVideoItemViewHolder) aLambdaS546S0200000_21.l1;
        final InterfaceC872300Y3t interfaceC872300Y3t = searchMultiVideoItemViewHolder2.a;
        final a0 a0Var = searchMultiVideoItemViewHolder2.b;
        final C0Y11 c0y11 = searchMultiVideoItemViewHolder2.c;
        final View view = (View) aLambdaS546S0200000_21.l0;
        return new InterfaceC873080Y6t(c0y8u, searchVideoViewL2, imageViewJ2, interfaceC872300Y3t, a0Var, c0y11, view) { // from class: X.0Y7n
            public final C0Y8U a;
            public final SearchVideoView b;
            public final InterfaceC872300Y3t c;
            public final C0Y11 d;
            public final View e;
            public InterfaceC871950Y2k f;
            public final SearchVideoDataProvider g;
            public final C873300Y7p h;
            public final C0Y82 i;

            @Override // X.InterfaceC873080Y6t
            public final InterfaceC871950Y2k LJJJJL() {
                return this.f;
            }

            @Override // X.InterfaceC873080Y6t
            public final C0Y82 LLJL() {
                return this.i;
            }

            @Override // X.InterfaceC873080Y6t
            public final SearchVideoDataProvider T0() {
                return this.g;
            }

            @Override // X.InterfaceC872110Y3a
            public final void LJIIIIZZ() {
                this.h.LJIIIIZZ();
            }

            @Override // X.InterfaceC872110Y3a
            public final void LJIIIZ() {
                this.h.LJIIIZ();
            }

            @Override // X.InterfaceC872110Y3a
            public final void LJJLI() {
                this.h.LJJLI();
            }

            @Override // X.InterfaceC872110Y3a
            public final void onDestroy() {
                this.h.onDestroy();
            }

            @Override // X.InterfaceC872110Y3a
            public final void LJLJLLL(long j) {
                this.h.LJLJLLL(j);
            }

            @Override // X.InterfaceC873080Y6t
            public final void LJJLL(InterfaceC871950Y2k interfaceC871950Y2k) {
                this.f = interfaceC871950Y2k;
                SearchVideoDataProvider searchVideoDataProvider = this.g;
                if (searchVideoDataProvider != null) {
                    searchVideoDataProvider.p = interfaceC871950Y2k;
                }
            }

            {
                SearchVideoDataProvider dataProvider;
                InterfaceC872040Y2t core;
                InterfaceC872040Y2t core2;
                SearchMultiVideoViewHolder searchMultiVideoViewHolder;
                SearchPlayerCore searchPlayerCore;
                Intrinsics.checkNotNullParameter(interfaceC872300Y3t, "mContainerStatusProvider");
                Intrinsics.checkNotNullParameter(a0Var, "scrollManager");
                Intrinsics.checkNotNullParameter(c0y11, "mPlayVideoObserver");
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.a = c0y8u;
                this.b = searchVideoViewL2;
                this.c = interfaceC872300Y3t;
                this.d = c0y11;
                this.e = view;
                C0Y8U c0y8uS2 = null;
                if (searchVideoViewL2 != null) {
                    dataProvider = searchVideoViewL2.getDataProvider();
                } else {
                    dataProvider = null;
                }
                this.g = dataProvider;
                if (searchVideoViewL2 != null) {
                    core = searchVideoViewL2.getCore();
                } else {
                    core = null;
                }
                C873300Y7p c873300Y7p = new C873300Y7p(core, dataProvider);
                this.h = c873300Y7p;
                if (searchVideoViewL2 != null) {
                    core2 = searchVideoViewL2.getCore();
                } else {
                    core2 = null;
                }
                C0Y82 c0y82 = new C0Y82(core2, c873300Y7p);
                this.i = c0y82;
                if (searchVideoViewL2 != null) {
                    InterfaceC872040Y2t core3 = searchVideoViewL2.getCore();
                    if ((core3 instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core3) != null) {
                        searchPlayerCore.setUseFitType(false);
                    }
                    SearchVideoDataProvider dataProvider2 = searchVideoViewL2.getDataProvider();
                    if (dataProvider2 != null) {
                        dataProvider2.n = c0y82;
                    }
                    SearchVideoDataProvider dataProvider3 = searchVideoViewL2.getDataProvider();
                    if (dataProvider3 != null) {
                        dataProvider3.f12094m = a0Var;
                    }
                    SearchVideoDataProvider dataProvider4 = searchVideoViewL2.getDataProvider();
                    if (dataProvider4 != null) {
                        dataProvider4.k = c0y11;
                    }
                    SearchVideoDataProvider dataProvider5 = searchVideoViewL2.getDataProvider();
                    if (dataProvider5 != null) {
                        dataProvider5.LJ(interfaceC872300Y3t);
                    }
                    SearchVideoDataProvider dataProvider6 = searchVideoViewL2.getDataProvider();
                    if (dataProvider6 != null) {
                        dataProvider6.LJFF(view);
                    }
                    SearchVideoDataProvider dataProvider7 = searchVideoViewL2.getDataProvider();
                    if (dataProvider7 != null) {
                        dataProvider7.o = c873300Y7p;
                    }
                    SearchVideoDataProvider dataProvider8 = searchVideoViewL2.getDataProvider();
                    if (dataProvider8 != null) {
                        dataProvider8.p = this.f;
                    }
                    SearchVideoDataProvider dataProvider9 = searchVideoViewL2.getDataProvider();
                    if (dataProvider9 != null) {
                        dataProvider9.v = "general_search";
                    }
                    SearchVideoDataProvider dataProvider10 = searchVideoViewL2.getDataProvider();
                    if (dataProvider10 != null) {
                        if ((c0y8u instanceof SearchMultiVideoViewHolder) && (searchMultiVideoViewHolder = (SearchMultiVideoViewHolder) c0y8u) != null) {
                            c0y8uS2 = searchMultiVideoViewHolder.s2();
                        }
                        dataProvider10.F = c0y8uS2;
                    }
                    searchVideoViewL2.setMCoverView(imageViewJ2);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZ = C895310Yxa.LIZ();
        View view = (View) aLambdaS546S0200000_21.l0;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        SearchCommodityLynxViewHolder searchCommodityLynxViewHolder = (SearchCommodityLynxViewHolder) aLambdaS546S0200000_21.l1;
        return ecommerceServiceLIZ.createFallBackStatusView((ViewGroup) view, searchCommodityLynxViewHolder.C, searchCommodityLynxViewHolder.r);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZ = C895310Yxa.LIZ();
        View view = (View) aLambdaS546S0200000_21.l0;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        SearchCommodityLynxViewHolder searchCommodityLynxViewHolder = (SearchCommodityLynxViewHolder) aLambdaS546S0200000_21.l1;
        return ecommerceServiceLIZ.LJJJJL((ViewGroup) view, searchCommodityLynxViewHolder.C, searchCommodityLynxViewHolder.r, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C876470YJu((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (CommodityContentRecommendListener) ((SearchLiveCommoditySingleCardViewHolder) aLambdaS546S0200000_21.l1).s.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        C875580YGj c875580YGjLIZJ = C875570YGi.LIZJ(((SearchCommodityUserViewHolder) aLambdaS546S0200000_21.l1).E, UIUtils.getScreenWidth(((View) aLambdaS546S0200000_21.l0).getContext()) - (((View) aLambdaS546S0200000_21.l0).getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a10) * 3), ((SearchCommodityUserViewHolder) aLambdaS546S0200000_21.l1).L2());
        ((SearchCommodityUserViewHolder) aLambdaS546S0200000_21.l1).E.addView(c875580YGjLIZJ.LIZ);
        return c875580YGjLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<C861250Xjk> qLiveData;
        boolean misLongDesc;
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView;
        C861500Xk9 c861500Xk9 = (C861500Xk9) ((QContext) aLambdaS546S0200000_21.l0).vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.k) != null) {
            AIIconType aIIconType = AIIconType.VIDEO_ABSTRACT;
            TextView textView = (TextView) aLambdaS546S0200000_21.l1;
            if ((textView instanceof MaxLinesEllipsizeEndTextView) && (maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) textView) != null) {
                misLongDesc = maxLinesEllipsizeEndTextView.getMisLongDesc();
            } else {
                misLongDesc = false;
            }
            qLiveData.postValue(new C861250Xjk(aIIconType, misLongDesc));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ViewGroup viewGroup;
        C869760XxT c869760XxT = new C869760XxT((SearchCarBrandAladdinViewHolder) aLambdaS546S0200000_21.l1, "single_content");
        View view = (View) aLambdaS546S0200000_21.l0;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.bottomToBottom = R.id.gk7;
        layoutParams.topToTop = R.id.gk7;
        layoutParams.endToEnd = 0;
        layoutParams.setMarginEnd((int) C850710XIs.LIZIZ(16));
        ImageView imageViewLIZ = C869770XxU.LIZ(layoutParams, false);
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            viewGroup.addView(imageViewLIZ);
        }
        C869760XxT.LJFF(c869760XxT, imageViewLIZ, null, 6);
        return c869760XxT;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchMixVideoViewHolder) aLambdaS546S0200000_21.l1).N5(((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc(), true);
        ((SearchMixVideoViewHolder) aLambdaS546S0200000_21.l1).l6("click_panel_button", ((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchMixVideoViewHolder) aLambdaS546S0200000_21.l1).M5(((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc(), true);
        ((SearchMixVideoViewHolder) aLambdaS546S0200000_21.l1).l6("click_panel_button", ((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchMixVideoViewHolder) aLambdaS546S0200000_21.l1).M5(((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc(), true);
        ((SearchMixVideoViewHolder) aLambdaS546S0200000_21.l1).l6("click_panel_button", ((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchMixVideoViewHolder) aLambdaS546S0200000_21.l1).O5(((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc(), true);
        ((SearchMixVideoViewHolder) aLambdaS546S0200000_21.l1).l6("click_panel_button", ((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<C861250Xjk> qLiveData;
        C861500Xk9 c861500Xk9 = (C861500Xk9) ((QContext) aLambdaS546S0200000_21.l0).vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.k) != null) {
            qLiveData.postValue(new C861250Xjk(AIIconType.AI_DESC, ((MaxLinesEllipsizeEndTextView) ((TextView) aLambdaS546S0200000_21.l1)).getMisLongDesc()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<C861250Xjk> qLiveData;
        C861500Xk9 c861500Xk9 = (C861500Xk9) ((QContext) aLambdaS546S0200000_21.l1).vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.k) != null) {
            qLiveData.postValue(new C861250Xjk(AIIconType.SHORT_ANSWER, ((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchLiveReplayViewHolder) aLambdaS546S0200000_21.l1).z = true;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.v0j)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0YFA((FrameLayout) viewInflate, (View) aLambdaS546S0200000_21.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchLiveReplayViewHolder) aLambdaS546S0200000_21.l1).A = true;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.v0k)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0YF9((FrameLayout) viewInflate, (View) aLambdaS546S0200000_21.l0, ((SearchLiveReplayViewHolder) aLambdaS546S0200000_21.l1).f9546t);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchLiveReplayViewHolder) aLambdaS546S0200000_21.l1).C = true;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.o27)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0YFB((FrameLayout) viewInflate, (View) aLambdaS546S0200000_21.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchLiveReplayViewHolder) aLambdaS546S0200000_21.l1).B = true;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.o28)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0YFC((FrameLayout) viewInflate, (View) aLambdaS546S0200000_21.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchLiveViewHolderV2) aLambdaS546S0200000_21.l1).D = true;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.o25)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0YFA((FrameLayout) viewInflate, (View) aLambdaS546S0200000_21.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchLiveViewHolderV2) aLambdaS546S0200000_21.l1).E = true;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.o26)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0YF9((FrameLayout) viewInflate, (View) aLambdaS546S0200000_21.l0, ((SearchLiveViewHolderV2) aLambdaS546S0200000_21.l1).x);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchLiveViewHolderV2) aLambdaS546S0200000_21.l1).G = true;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.o27)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0YFB((FrameLayout) viewInflate, (View) aLambdaS546S0200000_21.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchLiveViewHolderV2) aLambdaS546S0200000_21.l1).F = true;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.o28)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0YFC((FrameLayout) viewInflate, (View) aLambdaS546S0200000_21.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<C861250Xjk> qLiveData;
        C861500Xk9 c861500Xk9 = (C861500Xk9) ((QContext) aLambdaS546S0200000_21.l0).vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.k) != null) {
            qLiveData.postValue(new C861250Xjk(AIIconType.VIDEO_SUMMARY, ((MaxLinesEllipsizeEndTextView) ((TextView) aLambdaS546S0200000_21.l1)).getMisLongDesc()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        SearchAiNativeWrapLayout searchAiNativeWrapLayout = new SearchAiNativeWrapLayout(((CachalotContext) aLambdaS546S0200000_21.l0).LIZJ, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchAiNativeWrapLayout, new FrameLayout.LayoutParams(-1, -2));
        searchAiNativeWrapLayout.addView(((BaseAiWrapContentCard) aLambdaS546S0200000_21.l1).LJJLIIIJJIZ());
        View view = (View) ((BaseAiWrapContentCard) aLambdaS546S0200000_21.l1).g.getValue();
        if (view != null) {
            searchAiNativeWrapLayout.addView(view, new FrameLayout.LayoutParams(-2, -2, 8388691));
        }
        return searchAiNativeWrapLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        RecyclerView recyclerView;
        if (((SearchAiStatusViewModule) aLambdaS546S0200000_21.l1).d.LIZJ) {
            View viewLJJIJL = ((InterfaceC891850Ys0) aLambdaS546S0200000_21.l0).LJJIJL();
            if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
                recyclerView.scrollToPosition(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1).LIZIZ();
        MediaError mediaError = (MediaError) aLambdaS546S0200000_21.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayFailed(mediaError);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1).LIZIZ();
        MediaError mediaError = (MediaError) aLambdaS546S0200000_21.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayFailed(mediaError);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1).LIZIZ();
        PlayerFirstFrameEvent playerFirstFrameEvent = (PlayerFirstFrameEvent) aLambdaS546S0200000_21.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onRenderFirstFrame(playerFirstFrameEvent);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1).LIZIZ();
        PlayerEvent playerEvent = (PlayerEvent) aLambdaS546S0200000_21.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onRenderReady(playerEvent);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1).LIZIZ();
        MediaError mediaError = (MediaError) aLambdaS546S0200000_21.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onRetryOnError(mediaError);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1).LIZIZ();
        SurfaceTexture surfaceTexture = (SurfaceTexture) aLambdaS546S0200000_21.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3F) it.next()).onSurfaceTextureUpdated(surfaceTexture);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1).LIZIZ();
        SearchVideoListenerDelegate searchVideoListenerDelegate = (SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1;
        View view = (View) aLambdaS546S0200000_21.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        for (C0Y3F c0y3f : setLIZIZ) {
            if (!Intrinsics.areEqual(c0y3f, searchVideoListenerDelegate.b)) {
                c0y3f.onViewAttachedToWindow(view);
            }
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1).LIZIZ();
        SearchVideoListenerDelegate searchVideoListenerDelegate = (SearchVideoListenerDelegate) aLambdaS546S0200000_21.l1;
        View view = (View) aLambdaS546S0200000_21.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        for (C0Y3F c0y3f : setLIZIZ) {
            if (!Intrinsics.areEqual(c0y3f, searchVideoListenerDelegate.b)) {
                c0y3f.onViewDetachedFromWindow(view);
            }
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((SearchBaseLiveViewHolder) aLambdaS546S0200000_21.l1).getClass();
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver = new SearchAutoPlayScrollStateObserver();
        C0Y9L c0y9l = (C0Y9L) aLambdaS546S0200000_21.l0;
        SearchBaseLiveViewHolder searchBaseLiveViewHolder = (SearchBaseLiveViewHolder) aLambdaS546S0200000_21.l1;
        searchAutoPlayScrollStateObserver.k = new ALambdaS852S0100000_21(c0y9l, 1005);
        searchAutoPlayScrollStateObserver.p = new ALambdaS852S0100000_21(searchBaseLiveViewHolder, 1006);
        searchAutoPlayScrollStateObserver.f12091m = new ALambdaS852S0100000_21(searchBaseLiveViewHolder, 1007);
        searchAutoPlayScrollStateObserver.l = new ALambdaS852S0100000_21(c0y9l, 1008);
        ((SearchBaseLiveViewHolder) aLambdaS546S0200000_21.l1).h = searchAutoPlayScrollStateObserver;
        return searchAutoPlayScrollStateObserver;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        FixedRatioFrameLayout fixedRatioFrameLayout = new FixedRatioFrameLayout(((View) aLambdaS546S0200000_21.l0).getContext(), null);
        fixedRatioFrameLayout.setMode(1);
        fixedRatioFrameLayout.setWhRatio(0.625f);
        fixedRatioFrameLayout.measure(View.MeasureSpec.makeMeasureSpec((int) ((SearchGridRelatedWordsViewHolder) aLambdaS546S0200000_21.l1).i2(), 1073741824), 0);
        return Integer.valueOf(fixedRatioFrameLayout.getMeasuredHeight());
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0YbX] */
    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        final FragmentActivity fragmentActivity;
        final SearchScrollStateManager searchScrollStateManager = new SearchScrollStateManager((RecyclerView) aLambdaS546S0200000_21.l0, new t() { // from class: X.0Yc3
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZJ() {
            }
        }, (C881940Yc1) aLambdaS546S0200000_21.l1);
        C881940Yc1 c881940Yc1 = (C881940Yc1) aLambdaS546S0200000_21.l1;
        RecyclerView recyclerView = (RecyclerView) aLambdaS546S0200000_21.l0;
        c881940Yc1.getClass();
        Activity activity = ViewUtils.getActivity(recyclerView);
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        final RecyclerView recyclerView2 = c881940Yc1.a;
        final InterfaceC881440YbD interfaceC881440YbD = c881940Yc1.l;
        c881940Yc1.n = new C881420YbB(fragmentActivity, recyclerView2, searchScrollStateManager, interfaceC881440YbD) { // from class: X.0YbX
            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
            public final boolean LJII() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
            public final ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
                Intrinsics.checkNotNullParameter(observers, "observers");
                ScrollStateObserver scrollStateObserverLJIILJJIL = super.LJIILJJIL(observers);
                if (scrollStateObserverLJIILJJIL == null) {
                    return null;
                }
                return scrollStateObserverLJIILJJIL;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
            public final void LJJIJ(final ScrollStateObserver scrollStateObserver) {
                if (scrollStateObserver == 0) {
                    return;
                }
                if (scrollStateObserver instanceof InterfaceC881830Ybq) {
                    InterfaceC881830Ybq interfaceC881830Ybq = (InterfaceC881830Ybq) scrollStateObserver;
                    if (interfaceC881830Ybq.LIZ()) {
                        LJJIIZI(this.h.getLivePlaySession());
                        return;
                    }
                    if (this.h.getVideoPlaySession() > 0) {
                        LJJIIZI(this.h.getVideoPlaySession());
                        return;
                    } else {
                        if (Intrinsics.areEqual(scrollStateObserver, this.n)) {
                            return;
                        }
                        this.n = scrollStateObserver;
                        interfaceC881830Ybq.LJI(new Runnable() { // from class: X.0Ybi
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((InterfaceC881830Ybq) scrollStateObserver).LIZLLL();
                                LJJII(0L);
                            }
                        });
                        return;
                    }
                }
                if (scrollStateObserver instanceof C0Y9H) {
                    if (this.h.getVideoPlaySession() > 0) {
                        LJJIIZI(this.h.getVideoPlaySession());
                        return;
                    }
                    if (Intrinsics.areEqual(scrollStateObserver, this.n)) {
                        return;
                    }
                    this.n = scrollStateObserver;
                    final SearchVideoDataProvider searchVideoDataProvider = ((C0Y9H) scrollStateObserver).u;
                    if (searchVideoDataProvider == null) {
                        return;
                    }
                    searchVideoDataProvider.LIZ(new C0Y3F() { // from class: X.0Y2F
                        @Override // X.C0Y3F, X.InterfaceC873680Y9b
                        public final void LJIIIIZZ() {
                        }

                        @Override // X.C0Y3F, X.InterfaceC873680Y9b
                        public final void LJIIIZ() {
                        }

                        @Override // X.C0Y3F, X.InterfaceC873680Y9b
                        public final void LJJLI() {
                        }

                        @Override // X.C0Y3F, X.InterfaceC873680Y9b
                        public final void LJJLIIIJLJLI() {
                        }

                        @Override // X.InterfaceC873680Y9b
                        public final View LJJLIIIJLLLLLLLZ() {
                            return null;
                        }

                        @Override // X.C0Y3F
                        public final void LJJLJLI(int i) {
                        }

                        @Override // X.InterfaceC873680Y9b
                        public final void LLIFFJFJJ() {
                        }

                        @Override // X.InterfaceC873680Y9b
                        public final String M1() {
                            return "defaultString";
                        }

                        @Override // X.C0Y3F
                        public final boolean S3() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final OnUIPlayListener getWrapperedListener() {
                            return null;
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onBufferedPercent(String str, long j, int i) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onBufferedTimeMs(String str, long j) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onBuffering(String str, boolean z) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        @Deprecated(message = "")
                        public final void onBuffering(boolean z) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onCompleteLoaded(String str, boolean z) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onDecoderBuffering(String str, boolean z) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        @Deprecated(message = "")
                        public final void onDecoderBuffering(boolean z) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPausePlay(String str) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayCompleted(String str, int i) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayCompletedFirstTime(String str) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        @Deprecated(message = "")
                        public final void onPlayFailed(MediaError mediaError) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayFailed(String str, MediaError mediaError) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayPause(String str) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayPrepare(String str) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPrepared(String str) {
                            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        @Deprecated(message = "")
                        public final void onPlayProgressChange(float f) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayProgressChange(String str, long j, long j2) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayRelease(String str) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayStop(String str) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayStop(String str, JSONObject jSONObject) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayStop(String str, boolean z) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlaying(String str) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPreRenderSessionMissed(String str) {
                        }

                        @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPreparePlay(String str) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPreparePlay(String str, PlayerEvent playerEvent) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        @Deprecated(message = "")
                        public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        @Deprecated(message = "")
                        public final void onRenderFirstFrameFromResume(String str) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        @Deprecated(message = "")
                        public final void onRenderReady(PlayerEvent playerEvent) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onResumePlay(String str) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        @Deprecated(message = "")
                        public final void onRetryOnError(MediaError mediaError) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onRetryOnError(String str, MediaError mediaError) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onSeekEnd(String str, boolean z) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onSeekStart(String str, int i, float f) {
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSpeedChanged(String str, float f) {
                            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                        }

                        @Override // X.C0Y3F, X.InterfaceC20176913qO
                        public final void onSurfaceAvailable(int i, int i2) {
                        }

                        @Override // X.C0Y3F, X.InterfaceC20176913qO
                        public final void onSurfaceDestroyed() {
                        }

                        @Override // X.InterfaceC20176913qO
                        public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                        }

                        @Override // X.C0Y3F, X.InterfaceC20176913qO
                        public final void onSurfaceTextureSizeChanged(int i, int i2) {
                        }

                        @Override // X.InterfaceC20176913qO
                        public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                        }

                        @Override // X.InterfaceC20176913qO
                        public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                        }

                        @Override // X.C0Y3F, X.InterfaceC20176913qO
                        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onVideoSizeChanged(String str, int i, int i2) {
                        }

                        @Override // X.C0Y3F, X.InterfaceC873680Y9b
                        public final void releaseMedia() {
                        }

                        @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                        }

                        @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                        }

                        @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayCompleted(String str) {
                            LJJII(0L);
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "SearchMixLynxCommodityHittingArea$tryTriggerNext$2_onPlayCompleted");
                            final SearchVideoDataProvider searchVideoDataProvider2 = searchVideoDataProvider;
                            transmitHandler.post(new Runnable() { // from class: X.0Y2G
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    searchVideoDataProvider2.LIZLLL(this);
                                }
                            });
                        }

                        @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                            C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
                        }

                        @Override // X.InterfaceC20176913qO
                        public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                            onSurfaceAvailable(i, i2);
                        }
                    });
                    return;
                }
                if (scrollStateObserver instanceof C0Y9G) {
                    LJJIIZI(this.h.getLivePlaySession());
                } else {
                    LJJIIZ();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Lifecycle lifecycle;
                super(fragmentActivity, recyclerView2, searchScrollStateManager, interfaceC881440YbD);
                Intrinsics.checkNotNullParameter(recyclerView2, "view");
                Intrinsics.checkNotNullParameter(searchScrollStateManager, "manager");
                Intrinsics.checkNotNullParameter(interfaceC881440YbD, "backFromDetailPositionGetter");
                C881820Ybp c881820Ybp = C881810Ybo.LIZ;
                this.h.setLivePlaySession(c881820Ybp.LIZIZ() * 1000);
                this.h.setVideoPlaySession(c881820Ybp.LIZLLL() * 1000);
                if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver(new WeakReference(this)) { // from class: X.0YX4
                        public final WeakReference<C881640YbX> a;

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_PAUSE) {
                                onPause();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                        public final void onPause() {
                            C881640YbX c881640YbX = this.a.get();
                            if (c881640YbX != null) {
                                c881640YbX.LIZIZ();
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(searchMixLynxCommodityHittingArea, "searchMixLynxCommodityHittingArea");
                            this.a = searchMixLynxCommodityHittingArea;
                        }
                    });
                }
            }
        };
        searchScrollStateManager.LJII = ((C881940Yc1) aLambdaS546S0200000_21.l1).n;
        return searchScrollStateManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        SearchScrollStateManager searchScrollStateManager = new SearchScrollStateManager((RecyclerView) aLambdaS546S0200000_21.l0, new t() { // from class: X.0YhT
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.t
            public final void LIZJ() {
            }
        }, (C885310YhS) aLambdaS546S0200000_21.l1);
        ((C885310YhS) aLambdaS546S0200000_21.l1).LIZJ((RecyclerView) aLambdaS546S0200000_21.l0, searchScrollStateManager);
        searchScrollStateManager.LJII = ((C885310YhS) aLambdaS546S0200000_21.l1).o;
        return searchScrollStateManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        ((C0YAW) ((LynxSearchLongVideo) aLambdaS546S0200000_21.l1).mView).LJIILIIL(((ReadableMap) aLambdaS546S0200000_21.l0).getInt("position", 0), null, ((ReadableMap) aLambdaS546S0200000_21.l0).getBoolean("play", true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<C861570XkG> qLiveData;
        C861140XjZ c861140XjZ = (C861140XjZ) ((DescPresenter) aLambdaS546S0200000_21.l1).getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0;
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.TEXT_INFO);
            c861570XkG.LIZIZ = maxLinesEllipsizeEndTextView.getMisLongDesc();
            c861570XkG.LIZJ = 1;
            qLiveData.postValue(c861570XkG);
        }
        ((DescPresenter) aLambdaS546S0200000_21.l1).d0("click_panel_button", ((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<C861570XkG> qLiveData;
        C861140XjZ c861140XjZ = (C861140XjZ) ((DescPresenter) aLambdaS546S0200000_21.l1).getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0;
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.TEXT_INFO);
            c861570XkG.LIZIZ = maxLinesEllipsizeEndTextView.getMisLongDesc();
            c861570XkG.LJFF = true;
            qLiveData.postValue(c861570XkG);
        }
        ((DescPresenter) aLambdaS546S0200000_21.l1).d0("click_panel_button", ((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        C872240Y3n.LIZ(((SearchVideoMixEnterPresenter) aLambdaS546S0200000_21.l1).getQContext().activity()).al1(((SearchVideoMixEnterPresenter) aLambdaS546S0200000_21.l1).getQContext().getUiManager(), ((SearchVideoMixEnterPresenter) aLambdaS546S0200000_21.l1).getQContext().context(), ((SearchCardParams) aLambdaS546S0200000_21.l0).a.LJIJI(), (KeepSurfaceTextureView) ((SearchVideoMixEnterPresenter) aLambdaS546S0200000_21.l1).getQuery().findViewByIdFromParent(R.id._0ff_res_0x7f0aac3f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        C872240Y3n.LIZ(((SearchVideoRelatedEnterPresenter) aLambdaS546S0200000_21.l1).getQContext().activity()).al1(((SearchVideoRelatedEnterPresenter) aLambdaS546S0200000_21.l1).getQContext().getUiManager(), ((SearchVideoRelatedEnterPresenter) aLambdaS546S0200000_21.l1).getQContext().context(), ((SearchCardParams) aLambdaS546S0200000_21.l0).a.LJIJI(), (KeepSurfaceTextureView) ((SearchVideoRelatedEnterPresenter) aLambdaS546S0200000_21.l1).getQuery().findViewByIdFromParent(R.id._0ff_res_0x7f0aac3f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        SimpleItemAnimator simpleItemAnimator;
        SimpleItemAnimator simpleItemAnimator2;
        C0Y5P c0y5p = new C0Y5P((Context) aLambdaS546S0200000_21.l0);
        c0y5p.setClipToPadding(false);
        c0y5p.setLayoutManager(((SearchChapterView) aLambdaS546S0200000_21.l1).getLayoutManager());
        RecyclerView.ItemAnimator itemAnimator = c0y5p.getItemAnimator();
        if ((itemAnimator instanceof DefaultItemAnimator) && (simpleItemAnimator2 = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator2.setSupportsChangeAnimations(false);
        }
        RecyclerView.ItemAnimator itemAnimator2 = c0y5p.getItemAnimator();
        if ((itemAnimator2 instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator2) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView.ItemAnimator itemAnimator3 = c0y5p.getItemAnimator();
        if (itemAnimator3 != null) {
            itemAnimator3.setChangeDuration(0L);
        }
        return c0y5p;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QmiHandler.removeCallbacksAndMessages2(((CommercialFlowFeedDelegateV2) aLambdaS546S0200000_21.l1).LJFF.LIZIZ, null);
        EventBusWrapper.unregister((CommercialFlowFeedDelegateV2) aLambdaS546S0200000_21.l1);
        if (((CommercialFlowFeedDelegateV2) aLambdaS546S0200000_21.l1).LJIJI()) {
            C874790YDi.LIZ = "";
        }
        Aweme aweme = ((CommercialFlowFeedDelegateV2) aLambdaS546S0200000_21.l1).LJIIJJI;
        if (aweme != null) {
            C879300YUr.LIZIZ.LJFF(aweme);
        }
        ((CommercialFlowFeedDelegateV2) aLambdaS546S0200000_21.l1).LJIILLIIL(new ALambdaS905S0100000_21((View) aLambdaS546S0200000_21.l0, 19));
        CommercializeCrashDataManagerService.INSTANCE.LIZ(((CommercialFlowFeedDelegateV2) aLambdaS546S0200000_21.l1).LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<C861570XkG> qLiveData;
        C861140XjZ c861140XjZ = (C861140XjZ) ((DescPresenter) aLambdaS546S0200000_21.l1).getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            TextView textView = (TextView) aLambdaS546S0200000_21.l0;
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.TEXT_INFO);
            c861570XkG.LIZIZ = ((MaxLinesEllipsizeEndTextView) textView).getMisLongDesc();
            c861570XkG.LIZJ = 1;
            qLiveData.postValue(c861570XkG);
        }
        ((DescPresenter) aLambdaS546S0200000_21.l1).d0("click_panel_button", ((MaxLinesEllipsizeEndTextView) ((TextView) aLambdaS546S0200000_21.l0)).getMisLongDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        QLiveData<C861570XkG> qLiveData;
        C861140XjZ c861140XjZ = (C861140XjZ) ((DescPresenter) aLambdaS546S0200000_21.l1).getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0;
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.TEXT_INFO);
            c861570XkG.LIZIZ = maxLinesEllipsizeEndTextView.getMisLongDesc();
            c861570XkG.LJ = true;
            qLiveData.postValue(c861570XkG);
        }
        ((DescPresenter) aLambdaS546S0200000_21.l1).d0("click_panel_button", ((MaxLinesEllipsizeEndTextView) aLambdaS546S0200000_21.l0).getMisLongDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        C408500FtF c408500FtF;
        EcomInfo eComInfo;
        SearchUser searchUser = ((C875110YEo) aLambdaS546S0200000_21.l1).q;
        if (searchUser != null && (eComInfo = searchUser.getEComInfo()) != null && eComInfo.getShopType() == 4) {
            ((C875110YEo) aLambdaS546S0200000_21.l1).getClass();
            c408500FtF = new C408500FtF(Float.valueOf(10.0f));
        } else {
            c408500FtF = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS546S0200000_21.l0, R.id.rnx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C875160YEt((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c408500FtF, new ALambdaS958S0100000_21((C875110YEo) aLambdaS546S0200000_21.l1, 11));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
        boolean zIsCollected = ((Aweme) aLambdaS546S0200000_21.l0).isCollected();
        IAwemeService iAwemeService = ((SearchMixBulletViewHolder) aLambdaS546S0200000_21.l1).r;
        Aweme aweme = (Aweme) aLambdaS546S0200000_21.l0;
        int i = !zIsCollected ? 1 : 0;
        if (zIsCollected) {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
        } else {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
        }
        iAwemeService.LJIILL(aweme, i, collectEventReason);
        CollectActionPresenter collectActionPresenter = ((SearchMixBulletViewHolder) aLambdaS546S0200000_21.l1).s;
        if (collectActionPresenter != null) {
            collectActionPresenter.sendRequest(2, ((Aweme) aLambdaS546S0200000_21.l0).getAid(), Integer.valueOf(!zIsCollected ? 1 : 0));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        AiDrawerContainerPresenter aiDrawerContainerPresenter = (AiDrawerContainerPresenter) aLambdaS546S0200000_21.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS546S0200000_21.l0;
        C892850Ytc c892850Ytc = aiDrawerContainerPresenter.d;
        Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf("AiDrawerHistoryAbility");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Fragment fragment = aiDrawerContainerPresenter.getQContext().getUiManager().getFragment();
        return new DynamicDocument(fragmentActivity, new C893390YuU(null, "search_ai_history", null, new ALambdaS905S0100000_21(aiDrawerContainerPresenter, 155), c892850Ytc, setMutableSetOf, linkedHashSet, new C893570Yum(false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 268435455), false, fragment, null, null, AFLambdaS379S0000000_21.get$arr$(58), false, null, null, false, null, 2092293));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        if (SearchTool.LJIIJJI() && ((BaseAiWrapContentCard) aLambdaS546S0200000_21.l1).LJJLIIIJLLLLLLLZ()) {
            TextView textView = new TextView(((CachalotContext) aLambdaS546S0200000_21.l0).LIZJ);
            textView.setTextSize(10.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((CachalotContext) aLambdaS546S0200000_21.l0).LIZJ.getResources(), R.color.__res_0x7f060198));
            textView.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((CachalotContext) aLambdaS546S0200000_21.l0).LIZJ.getResources(), R.color.__res_0x7f06001d)));
            return textView;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        C872240Y3n.LIZ(((PressPresenter) aLambdaS546S0200000_21.l1).getQContext().activity()).al1(((PressPresenter) aLambdaS546S0200000_21.l1).getQContext().getUiManager(), ((PressPresenter) aLambdaS546S0200000_21.l1).getQContext().context(), ((SearchCardParams) aLambdaS546S0200000_21.l0).a.LJIJI(), (KeepSurfaceTextureView) ((PressPresenter) aLambdaS546S0200000_21.l1).getQuery().find(R.id._0ff_res_0x7f0aac3f).viewNullable());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
        boolean zIsCollected = ((Aweme) aLambdaS546S0200000_21.l0).isCollected();
        IAwemeService iAwemeService = (IAwemeService) ((CardStatusChangeAbility) aLambdaS546S0200000_21.l1).d.getValue();
        Aweme aweme = (Aweme) aLambdaS546S0200000_21.l0;
        int i = !zIsCollected ? 1 : 0;
        if (zIsCollected) {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
        } else {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
        }
        iAwemeService.LJIILL(aweme, i, collectEventReason);
        CollectActionPresenter collectActionPresenter = ((CardStatusChangeAbility) aLambdaS546S0200000_21.l1).c;
        if (collectActionPresenter != null) {
            collectActionPresenter.sendRequest(2, ((Aweme) aLambdaS546S0200000_21.l0).getAid(), Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        BaseTopicVPContainerFragment baseTopicVPContainerFragment;
        C871010XzU c871010XzU;
        CachalotContext cachalotContext = (CachalotContext) aLambdaS546S0200000_21.l0;
        C0Z7H c0z7h = cachalotContext.LJFF;
        if (c0z7h instanceof BaseTopicVPContainerFragment) {
            baseTopicVPContainerFragment = (BaseTopicVPContainerFragment) c0z7h;
        } else {
            baseTopicVPContainerFragment = null;
        }
        Object objLJFF = cachalotContext.LJFF("IContainerStatusProvider");
        Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.callback.IContainerStatusProvider");
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) objLJFF;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            ecommerceServiceLIZIZ.LJJJ();
            c871010XzU = C871010XzU.a;
        } else {
            c871010XzU = null;
        }
        if (!(c871010XzU instanceof C0Y11)) {
            c871010XzU = null;
        }
        Object objLJFF2 = ((CachalotContext) aLambdaS546S0200000_21.l0).LJFF("ScrollStateManager");
        Intrinsics.checkNotNull(objLJFF2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewScrollStateManager");
        int i = C870470Xyc.v;
        ViewGroup parent = (ViewGroup) aLambdaS546S0200000_21.l1;
        CachalotContext cachalotContext2 = (CachalotContext) aLambdaS546S0200000_21.l0;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext2, "cachalotContext");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C870470Xyc(baseTopicVPContainerFragment, new C866380Xs1(context), interfaceC872300Y3t, (a0) objLJFF2, c871010XzU, cachalotContext2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$36(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        String keyword;
        String originSearchId;
        String enterSearchFrom;
        String enterFromSecond;
        SearchEnterParam searchEnterParam;
        SearchEnterParam searchEnterParam2;
        String searchSource = null;
        try {
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) ((Ref.ObjectRef) aLambdaS546S0200000_21.l0).element;
            if (searchAggregateCommodity == null) {
                return null;
            }
            ((HybridTopSectionManager) aLambdaS546S0200000_21.l1).bl1(searchAggregateCommodity);
            return searchAggregateCommodity;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.topsection.HybridTopSectionManager$setTopSectionData$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HybridTopSectionManager hybridTopSectionManager = (HybridTopSectionManager) aLambdaS546S0200000_21.l1;
            SearchResultParam searchResultParam = hybridTopSectionManager.b;
            if (searchResultParam != null) {
                keyword = searchResultParam.getKeyword();
            } else {
                keyword = null;
            }
            linkedHashMap.put("keyword", keyword);
            SearchResultParam searchResultParam2 = hybridTopSectionManager.b;
            if (searchResultParam2 != null) {
                originSearchId = searchResultParam2.getOriginSearchId();
            } else {
                originSearchId = null;
            }
            linkedHashMap.put("search_id", originSearchId);
            SearchResultParam searchResultParam3 = hybridTopSectionManager.b;
            if (searchResultParam3 != null && (searchEnterParam2 = searchResultParam3.getSearchEnterParam()) != null) {
                enterSearchFrom = searchEnterParam2.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            linkedHashMap.put("enter_from", enterSearchFrom);
            SearchResultParam searchResultParam4 = hybridTopSectionManager.b;
            if (searchResultParam4 != null && (searchEnterParam = searchResultParam4.getSearchEnterParam()) != null) {
                enterFromSecond = searchEnterParam.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            linkedHashMap.put("enter_from_second", enterFromSecond);
            SearchResultParam searchResultParam5 = hybridTopSectionManager.b;
            if (searchResultParam5 != null) {
                searchSource = searchResultParam5.getSearchSource();
            }
            linkedHashMap.put("search_source", searchSource);
            Ensure.ensureNotReachHere(e, "hybrid_top_section_filter_card", linkedHashMap);
            return Unit.INSTANCE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        MutableLiveData<Boolean> mutableLiveData;
        FragmentActivity activity;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCardQuestionnairePresenter.onBindSafe: scene=");
        sb.append(((SearchCardQuestionnairePresenter) aLambdaS546S0200000_21.l1).f9463m);
        sb.append(" model=");
        Aweme aweme = ((SearchCardStaggerModel) aLambdaS546S0200000_21.l0).f8617m;
        String nickname = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(' ');
        StringBuilderCache.release(sb);
        SearchCardQuestionnairePresenter searchCardQuestionnairePresenter = (SearchCardQuestionnairePresenter) aLambdaS546S0200000_21.l1;
        searchCardQuestionnairePresenter.o = new SearchCardQuestionnairePresenter.DetailPageStatusSubscriber();
        SearchCardStaggerModel searchCardStaggerModel = (SearchCardStaggerModel) aLambdaS546S0200000_21.l0;
        searchCardQuestionnairePresenter.p = searchCardStaggerModel;
        Fragment fragment = searchCardStaggerModel.W;
        if (fragment != null && (activity = fragment.getActivity()) != null && !activity.isDestroyed()) {
            ((SearchCardQuestionnairePresenter) aLambdaS546S0200000_21.l1).n = (C883380YeL) ViewModelProviders.of(activity).get(C883380YeL.class);
        }
        SearchCardQuestionnairePresenter searchCardQuestionnairePresenter2 = (SearchCardQuestionnairePresenter) aLambdaS546S0200000_21.l1;
        C883380YeL c883380YeL = searchCardQuestionnairePresenter2.n;
        if (c883380YeL != null && (mutableLiveData = c883380YeL.b) != null) {
            mutableLiveData.observe(searchCardQuestionnairePresenter2.getQContext().lifecycleOwner(), ((SearchCardQuestionnairePresenter) aLambdaS546S0200000_21.l1).q);
        }
        SearchCardQuestionnairePresenter searchCardQuestionnairePresenter3 = (SearchCardQuestionnairePresenter) aLambdaS546S0200000_21.l1;
        SearchCardQuestionnairePresenter.DetailPageStatusSubscriber detailPageStatusSubscriber = searchCardQuestionnairePresenter3.o;
        if (detailPageStatusSubscriber != null) {
            SearchCardStaggerModel searchCardStaggerModel2 = searchCardQuestionnairePresenter3.p;
            String str = searchCardQuestionnairePresenter3.f9463m;
            C883380YeL c883380YeL2 = searchCardQuestionnairePresenter3.n;
            WeakReference<InterfaceC884060YfR> weakReference = searchCardQuestionnairePresenter3.l;
            detailPageStatusSubscriber.a = new WeakReference<>(searchCardStaggerModel2);
            detailPageStatusSubscriber.b = new WeakReference<>(str);
            detailPageStatusSubscriber.c = new WeakReference<>(c883380YeL2);
            detailPageStatusSubscriber.d = weakReference;
        }
        SearchCardQuestionnairePresenter.DetailPageStatusSubscriber detailPageStatusSubscriber2 = ((SearchCardQuestionnairePresenter) aLambdaS546S0200000_21.l1).o;
        if (detailPageStatusSubscriber2 != null) {
            EventCenter.registerJsEventSubscriber("event_search_inner_flow_page", detailPageStatusSubscriber2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        InterfaceC887470Ykw interfaceC887470Ykw;
        C1065003zJ c1065003zJLIZ;
        C887370Ykm c887370Ykm = new C887370Ykm(((SearchCommonCard) aLambdaS546S0200000_21.l1).LJJLJ().LIZ);
        SearchCommonCard searchCommonCard = (SearchCommonCard) aLambdaS546S0200000_21.l1;
        c887370Ykm.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c887370Ykm, new LinearLayout.LayoutParams(-1, -2));
        c887370Ykm.set_moduleContext(searchCommonCard.LJJLJ());
        if ((!((List) ((SearchCommonCard) aLambdaS546S0200000_21.l1).u.getValue()).isEmpty()) || ((SearchCommonCard) aLambdaS546S0200000_21.l1).LJJLIIIJLLLLLLLZ().getUseWrapContentLayout()) {
            if (((SearchCommonCard) aLambdaS546S0200000_21.l1).LJJLIIIJLLLLLLLZ().getEnableShareMaskContainer()) {
                Object objLJFF = ((CachalotContext) aLambdaS546S0200000_21.l0).LJFF("KEY_CARD_SELECTED_SERVICE");
                if ((objLJFF instanceof InterfaceC887470Ykw) && (interfaceC887470Ykw = (InterfaceC887470Ykw) objLJFF) != null && (c1065003zJLIZ = interfaceC887470Ykw.LIZ(((SearchCommonCard) aLambdaS546S0200000_21.l1).LJJLJ().LIZ)) != null) {
                    c1065003zJLIZ.addView(((SearchCommonCard) aLambdaS546S0200000_21.l1).LJJLIIJ());
                    c887370Ykm.addView(c1065003zJLIZ);
                } else {
                    c887370Ykm.addView(((SearchCommonCard) aLambdaS546S0200000_21.l1).LJJLIIJ());
                }
            } else {
                c887370Ykm.addView(((SearchCommonCard) aLambdaS546S0200000_21.l1).LJJLIIJ());
            }
            c887370Ykm.setTag(R.id.xgr, (SearchCommonCard) aLambdaS546S0200000_21.l1);
        }
        return c887370Ykm;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$73(kotlin.jvm.internal.ALambdaS546S0200000_21 r8) {
        /*
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory$MixSearchCachalotCardImpl r0 = (com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory.MixSearchCachalotCardImpl) r0
            com.ss.ugc.android.cachalot.core.CachalotContext r1 = r0.z
            r7 = 0
            if (r1 == 0) goto Lb7
            java.lang.Class<X.0YAt> r0 = X.C874120YAt.class
            java.lang.Object r0 = r1.LIZLLL(r0)
            X.0YAt r0 = (X.C874120YAt) r0
            if (r0 == 0) goto Lb7
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L1b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb4
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC862090Xl6
            if (r0 == 0) goto L1b
        L29:
            boolean r0 = r1 instanceof X.InterfaceC862090Xl6
            if (r0 != 0) goto L2e
            r1 = r7
        L2e:
            X.0Xl6 r1 = (X.InterfaceC862090Xl6) r1
            if (r1 == 0) goto Lb7
            X.0cdB r6 = r1.LJIIZILJ()
        L36:
            int r0 = com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder.T
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory$MixSearchCachalotCardImpl r0 = (com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory.MixSearchCachalotCardImpl) r0
            X.0ZHL r5 = r0.LJJLJ()
            java.lang.Object r1 = r8.l0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.search.utils.SearchDynamicTools r0 = com.ss.android.ugc.aweme.search.utils.SearchDynamicTools.LIZ
            java.lang.String r4 = "SearchMixBulletViewHolder.create"
            com.ss.android.ugc.aweme.search.utils.SearchDynamicTools.LJIIJJI(r4)
            android.content.Context r1 = r1.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 6
            com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView r3 = X.C888920YnH.LIZ(r1, r0)
            X.0YbN r1 = new X.0YbN
            r1.<init>(r5)
            java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder r2 = new com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder
            boolean r0 = com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp.LIZ()
            if (r0 == 0) goto L72
            if (r5 == 0) goto L72
            androidx.fragment.app.Fragment r7 = r5.LIZIZ
        L72:
            r2.<init>(r1, r3, r6, r7)
            java.lang.System.currentTimeMillis()
            boolean r0 = X.C886140Yin.LIZ
            if (r0 == 0) goto L96
            if (r5 == 0) goto L96
            androidx.fragment.app.Fragment r0 = r5.LIZIZ
            if (r0 == 0) goto L96
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.1I0c> r0 = X.C2380391I0c.class
            androidx.lifecycle.ViewModel r1 = r1.get(r0)
            X.1I0c r1 = (X.C2380391I0c) r1
            com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate r0 = r2.w2()
            if (r0 == 0) goto L96
            r0.b1 = r1
        L96:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchEnablePreserveData.LIZ()
            if (r0 == 0) goto La2
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r3.getBulletContainerView()
            r2.y = r0
        La2:
            com.ss.android.ugc.aweme.search.utils.SearchDynamicTools.LJIIL(r4)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory$MixSearchCachalotCardImpl r0 = (com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory.MixSearchCachalotCardImpl) r0
            kotlin.Lazy r0 = r0.B
            java.lang.Object r0 = r0.getValue()
            com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost r0 = (com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost) r0
            r2.a = r0
            return r2
        Lb4:
            r1 = r7
            goto L29
        Lb7:
            r6 = r7
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS546S0200000_21.invoke$73(kotlin.jvm.internal.ALambdaS546S0200000_21):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Context context = ((ViewGroup) aLambdaS546S0200000_21.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SearchWebViewCardFactory.WebViewCachalotCardImpl webViewCachalotCardImpl = (SearchWebViewCardFactory.WebViewCachalotCardImpl) aLambdaS546S0200000_21.l1;
        InterfaceC889500YoD interfaceC889500YoD = webViewCachalotCardImpl.A;
        ArrayList arrayList = new ArrayList();
        InterfaceC892030YsI interfaceC892030YsI = webViewCachalotCardImpl.C;
        if ((interfaceC892030YsI instanceof C1IWY) && interfaceC892030YsI != null) {
            arrayList.add(interfaceC892030YsI);
        }
        final SearchWebViewContainer searchWebViewContainer = new SearchWebViewContainer(context, interfaceC889500YoD, new C788990UqU(arrayList, 1), (DynamicCardContext) ((SearchWebViewCardFactory.WebViewCachalotCardImpl) aLambdaS546S0200000_21.l1).B.getValue());
        SearchWebViewCardFactory.WebViewCachalotCardImpl webViewCachalotCardImpl2 = (SearchWebViewCardFactory.WebViewCachalotCardImpl) aLambdaS546S0200000_21.l1;
        ViewGroup viewGroup = (ViewGroup) aLambdaS546S0200000_21.l0;
        String str = webViewCachalotCardImpl2.z.LIZIZ;
        if (!Intrinsics.areEqual(str, "vision_general") && !Intrinsics.areEqual(str, "vision_question")) {
            if (Intrinsics.areEqual(str, "general_search") || Intrinsics.areEqual(str, "general_abstract") || Intrinsics.areEqual(str, "general_abstract_text") || Intrinsics.areEqual(str, "general_abstract_graphic")) {
                C1214220har c1214220har = searchWebViewContainer.f;
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c1214220har.setStatusView(new C1502205nd(context2));
            }
        } else {
            C1214220har c1214220har2 = searchWebViewContainer.f;
            Context context3 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            c1214220har2.setStatusView(new C1501405nV(context3));
        }
        webViewCachalotCardImpl2.z.LJII(C896870Z0g.class, new InterfaceC894400Yw7<C896870Z0g>() { // from class: X.0YsK
            @Override // X.InterfaceC894400Yw7
            public void onEvent(C896870Z0g event) {
                Intrinsics.checkNotNullParameter(event, "event");
                SearchWebViewContainer searchWebViewContainer2 = searchWebViewContainer;
                searchWebViewContainer2.getClass();
                ((ArrayList) searchWebViewContainer2.h).add(event);
                searchWebViewContainer2.LIZIZ();
            }
        });
        DynamicCardContext dynamicCardContext = searchWebViewContainer.d;
        if (dynamicCardContext != null) {
            String sessionId = searchWebViewContainer.LIZJ().getSessionId();
            Intrinsics.checkNotNullParameter(sessionId, "<set-?>");
            dynamicCardContext.n = sessionId;
        }
        return searchWebViewContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$77(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        String keyword;
        String enterFrom;
        String enterFromSecond;
        String searchSource;
        String string = null;
        try {
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) ((Ref.ObjectRef) aLambdaS546S0200000_21.l0).element;
            if (searchAggregateCommodity == null) {
                return null;
            }
            ((TopSectionManager) aLambdaS546S0200000_21.l1).al1(searchAggregateCommodity);
            return searchAggregateCommodity;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.topsection.TopSectionManager$setTopSectionData$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TopSectionManager topSectionManager = (TopSectionManager) aLambdaS546S0200000_21.l1;
            ECSearchParam eCSearchParam = topSectionManager.c;
            if (eCSearchParam != null) {
                keyword = eCSearchParam.getKeyword();
            } else {
                keyword = null;
            }
            linkedHashMap.put("keyword", keyword);
            linkedHashMap.put("search_id", C1171180gTR.LIZIZ(0));
            ECSearchParam eCSearchParam2 = topSectionManager.c;
            if (eCSearchParam2 != null) {
                enterFrom = eCSearchParam2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            linkedHashMap.put("enter_from", enterFrom);
            ECSearchParam eCSearchParam3 = topSectionManager.c;
            if (eCSearchParam3 != null) {
                enterFromSecond = eCSearchParam3.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            linkedHashMap.put("enter_from_second", enterFromSecond);
            ECSearchParam eCSearchParam4 = topSectionManager.c;
            if (eCSearchParam4 != null) {
                searchSource = eCSearchParam4.getSearchSource();
            } else {
                searchSource = null;
            }
            linkedHashMap.put("search_source", searchSource);
            ECSearchParam eCSearchParam5 = topSectionManager.c;
            if (eCSearchParam5 != null) {
                string = Integer.valueOf(eCSearchParam5.getPageType()).toString();
            }
            linkedHashMap.put("page_type", string);
            Ensure.ensureNotReachHere(e, "top_section_filter_card", linkedHashMap);
            return Unit.INSTANCE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        Uri originalUri;
        String string;
        Uri originalUri2;
        String string2;
        boolean z = false;
        if (((SearchOptimizeAsyncPending) aLambdaS546S0200000_21.l1).getCardListMode() == 0) {
            List<String> cardList = ((SearchOptimizeAsyncPending) aLambdaS546S0200000_21.l1).getCardList();
            if (cardList == null) {
                return Boolean.FALSE;
            }
            AnnieXLynxModel annieXLynxModel = ((C893960YvP) aLambdaS546S0200000_21.l0).LIZ;
            if (annieXLynxModel != null && (originalUri2 = annieXLynxModel.getOriginalUri()) != null && (string2 = originalUri2.toString()) != null) {
                Iterator<T> it = cardList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) next, false, 2, (Object) null)) {
                        if (next != null) {
                        }
                    }
                }
                z = true;
            } else {
                return Boolean.FALSE;
            }
        } else if (((SearchOptimizeAsyncPending) aLambdaS546S0200000_21.l1).getCardListMode() == 1) {
            List<String> cardList2 = ((SearchOptimizeAsyncPending) aLambdaS546S0200000_21.l1).getCardList();
            if (cardList2 == null) {
                return Boolean.TRUE;
            }
            AnnieXLynxModel annieXLynxModel2 = ((C893960YvP) aLambdaS546S0200000_21.l0).LIZ;
            if (annieXLynxModel2 != null && (originalUri = annieXLynxModel2.getOriginalUri()) != null && (string = originalUri.toString()) != null) {
                Iterator<T> it2 = cardList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) next2, false, 2, (Object) null)) {
                        if (next2 == null) {
                            break;
                        }
                    }
                }
                z = true;
            } else {
                return Boolean.TRUE;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        final C893560Yul c893560YulLIZ;
        InterfaceC890160YpH interfaceC890160YpH;
        SearchIntermediateCachalotCard searchIntermediateCachalotCard = (SearchIntermediateCachalotCard) aLambdaS546S0200000_21.l1;
        ViewGroup viewGroup = (ViewGroup) aLambdaS546S0200000_21.l0;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#lazyCreateViewHolder");
        }
        try {
            DynamicDocument dynamicDocument = (DynamicDocument) searchIntermediateCachalotCard.c.LIZLLL(DynamicDocument.class);
            if (dynamicDocument != null) {
                dynamicDocument.LIZIZ(viewGroup, "parentView");
            }
            InterfaceC890160YpH interfaceC890160YpH2 = null;
            if (dynamicDocument == null || (interfaceC890160YpH = dynamicDocument.i) == null) {
                c893560YulLIZ = null;
            } else {
                c893560YulLIZ = interfaceC890160YpH.LIZ();
            }
            if ((c893560YulLIZ instanceof C893560Yul) && c893560YulLIZ != null) {
                searchIntermediateCachalotCard.c.LJII(C894550YwM.class, new InterfaceC894400Yw7<C894550YwM>() { // from class: X.0YvX
                    @Override // X.InterfaceC894400Yw7
                    public void onEvent(C894550YwM event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        c893560YulLIZ.i.sendEvent(event.LIZ.getName(), event.LIZ.getParams());
                    }
                });
                return c893560YulLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dynamicCard is null: dynamicDocument:");
            sb.append(dynamicDocument);
            sb.append(", supplier: ");
            if (dynamicDocument != null) {
                interfaceC890160YpH2 = dynamicDocument.i;
            }
            sb.append(interfaceC890160YpH2);
            sb.append(' ');
            throw new RuntimeException(StringBuilderCache.release(sb));
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#lazyCreateViewHolder");
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
        final AbsSearchViewHolder absSearchViewHolderLIZ;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        boolean z = false;
        AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ2 = null;
        if (Intrinsics.areEqual(((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).c, "search_middle_page")) {
            int i = C890000Yp1.l;
            ViewGroup parent = (ViewGroup) aLambdaS546S0200000_21.l0;
            if (parent instanceof RecyclerView) {
                recyclerView2 = (RecyclerView) parent;
            } else {
                recyclerView2 = null;
            }
            CachalotContext cachalotContext = ((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).b;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            absSearchViewHolderLIZ = new C890000Yp1(recyclerView2, new BulletWrapperView(context, false), cachalotContext, null);
        } else {
            SearchLynxCardFactory.CachalotCardImpl cachalotCardImpl = (SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1;
            if (cachalotCardImpl.LJJLIIIJILLIZJL(cachalotCardImpl.c)) {
                int i2 = TopicBulletViewHolder.x;
                ViewGroup parent2 = (ViewGroup) aLambdaS546S0200000_21.l0;
                if (parent2 instanceof RecyclerView) {
                    recyclerView = (RecyclerView) parent2;
                } else {
                    recyclerView = null;
                }
                InterfaceC890040Yp5 interfaceC890040Yp5 = (InterfaceC890040Yp5) ((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).b.LIZLLL(InterfaceC890040Yp5.class);
                if (interfaceC890040Yp5 != null) {
                    abstractC1023460cdBLJIIZILJ2 = interfaceC890040Yp5.LJIIZILJ();
                }
                CachalotContext cachalotContext2 = ((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).b;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext2, "cachalotContext");
                Context context2 = parent2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                absSearchViewHolderLIZ = new TopicBulletViewHolder(recyclerView, C888920YnH.LIZ(context2, 6), abstractC1023460cdBLJIIZILJ2, cachalotContext2);
            } else {
                if (Intrinsics.areEqual(((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).c, "experience") || (((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).getContext().LIZJ instanceof VisualSearchActivity) || Intrinsics.areEqual(((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).c, UGCMonitor.TYPE_PHOTO)) {
                    z = true;
                }
                int i3 = C889980Yoz.s;
                ViewGroup viewGroup = (ViewGroup) aLambdaS546S0200000_21.l0;
                InterfaceC890040Yp5 interfaceC890040Yp52 = (InterfaceC890040Yp5) ((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).b.LIZLLL(InterfaceC890040Yp5.class);
                if (interfaceC890040Yp52 != null) {
                    abstractC1023460cdBLJIIZILJ = interfaceC890040Yp52.LJIIZILJ();
                } else {
                    abstractC1023460cdBLJIIZILJ = null;
                }
                absSearchViewHolderLIZ = C889990Yp0.LIZ(null, viewGroup, abstractC1023460cdBLJIIZILJ, !z);
                SearchLynxCardFactory.CachalotCardImpl cachalotCardImpl2 = (SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1;
                absSearchViewHolderLIZ.q2((InterfaceC872790Y5q) cachalotCardImpl2.b.LIZLLL(C1074350dxG.class));
                absSearchViewHolderLIZ.a = cachalotCardImpl2.getHost();
            }
        }
        ((SearchLynxCardFactory.CachalotCardImpl) aLambdaS546S0200000_21.l1).b.LJII(C894550YwM.class, new InterfaceC894400Yw7<C894550YwM>() { // from class: X.0YvT
            @Override // X.InterfaceC894400Yw7
            public void onEvent(C894550YwM event) {
                BulletWrapperView bulletWrapperView;
                BulletContainerView bulletContainerView;
                Intrinsics.checkNotNullParameter(event, "event");
                View view = absSearchViewHolderLIZ.itemView;
                if ((view instanceof BulletWrapperView) && (bulletWrapperView = (BulletWrapperView) view) != null && (bulletContainerView = bulletWrapperView.getBulletContainerView()) != null) {
                    bulletContainerView.onEvent(event.LIZ);
                }
            }
        });
        return absSearchViewHolderLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        boolean z;
        Integer numLIZJ;
        ReuseRenderLoader reuseRenderLoader;
        Map<String, ? extends Object> map;
        String url;
        ((DynamicCardEngine) aLambdaS546S0200000_21.l1).g.onViewAttachedToWindow((View) aLambdaS546S0200000_21.l0);
        DynamicCardEngine dynamicCardEngine = (DynamicCardEngine) aLambdaS546S0200000_21.l1;
        Map<String, ? extends Object> map2 = null;
        if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewAttachedToWindow ");
            C893960YvP c893960YvP = dynamicCardEngine.c;
            if (c893960YvP != null) {
                map = c893960YvP.LJ;
            } else {
                map = null;
            }
            sb.append(map);
            sb.append(" schema: ");
            IDynamicServerData iDynamicServerData = dynamicCardEngine.f;
            if (iDynamicServerData != null) {
                url = iDynamicServerData.getUrl();
            } else {
                url = null;
            }
            sb.append(url);
            StringBuilderCache.release(sb);
        }
        boolean z2 = C893630Yus.LIZ;
        if (z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onViewAttachedToWindow mIsDetached = ");
            sb2.append(((DynamicCardEngine) aLambdaS546S0200000_21.l1).o);
            C1181130gjU.LIZJ("DynamicCardEngine", StringBuilderCache.release(sb2));
        }
        DynamicCardEngine dynamicCardEngine2 = (DynamicCardEngine) aLambdaS546S0200000_21.l1;
        if (dynamicCardEngine2.o) {
            InterfaceC894070Yva interfaceC894070Yva = dynamicCardEngine2.i.i;
            if ((interfaceC894070Yva instanceof ReuseRenderLoader) && (reuseRenderLoader = (ReuseRenderLoader) interfaceC894070Yva) != null) {
                z = reuseRenderLoader.b;
            } else {
                z = false;
            }
            if (z) {
                if (z2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onViewAttachedToWindow delay show : sessionId: ");
                    sb3.append(((DynamicCardEngine) aLambdaS546S0200000_21.l1).LJIILLIIL());
                    C1181130gjU.LIZJ("DynamicCardEngine", StringBuilderCache.release(sb3));
                }
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.enableTrace();
                }
                if (((DynamicCardEngine) aLambdaS546S0200000_21.l1).a.j.LJJIII) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onViewAttachedToWindow delay show : sessionId= ");
                    sb4.append(((DynamicCardEngine) aLambdaS546S0200000_21.l1).LJIILLIIL());
                    C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb4));
                }
                ((ArrayList) ((DynamicCardEngine) aLambdaS546S0200000_21.l1).p).add("show");
            } else {
                if (dynamicCardEngine2.a.j.LJJIII) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onViewAttachedToWindow show : pos = ");
                    C893960YvP c893960YvP2 = ((DynamicCardEngine) aLambdaS546S0200000_21.l1).c;
                    if (c893960YvP2 != null) {
                        numLIZJ = C889660YoT.LIZJ(c893960YvP2);
                    } else {
                        numLIZJ = null;
                    }
                    sb5.append(numLIZJ);
                    sb5.append(" sessionId= ");
                    sb5.append(((DynamicCardEngine) aLambdaS546S0200000_21.l1).LJIILLIIL());
                    C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb5));
                }
                DynamicCardEngine dynamicCardEngine3 = (DynamicCardEngine) aLambdaS546S0200000_21.l1;
                dynamicCardEngine3.h.LIZIZ(dynamicCardEngine3, "onViewAttachedToWindow");
                DynamicCardEngine dynamicCardEngine4 = (DynamicCardEngine) aLambdaS546S0200000_21.l1;
                if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("log show pos: ");
                    C893960YvP c893960YvP3 = dynamicCardEngine4.c;
                    if (c893960YvP3 != null) {
                        map2 = c893960YvP3.LJ;
                    }
                    sb6.append(map2);
                    sb6.append(" sessionId: ");
                    sb6.append(dynamicCardEngine4.LJIILLIIL());
                    StringBuilderCache.release(sb6);
                }
            }
        }
        DynamicCardEngine dynamicCardEngine5 = (DynamicCardEngine) aLambdaS546S0200000_21.l1;
        dynamicCardEngine5.o = false;
        InterfaceC894070Yva interfaceC894070Yva2 = dynamicCardEngine5.i.i;
        if (interfaceC894070Yva2 != null) {
            interfaceC894070Yva2.AR();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [X.041I, android.view.View, android.widget.TextView] */
    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS546S0200000_21 aLambdaS546S0200000_21) {
        C0YN5 c0yn5LIZLLL;
        float fLIZ;
        C0YN5 c0yn5;
        int mGap;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((SearchCouponContainer) aLambdaS546S0200000_21.l1);
        SearchCouponContainer searchCouponContainer = (SearchCouponContainer) aLambdaS546S0200000_21.l1;
        searchCouponContainer.setMRemainWidth(searchCouponContainer.getMeasuredWidth());
        ((SearchCouponContainer) aLambdaS546S0200000_21.l1).LIZIZ();
        int size = ((List) aLambdaS546S0200000_21.l0).size();
        SearchCouponContainer searchCouponContainer2 = (SearchCouponContainer) aLambdaS546S0200000_21.l1;
        List list = (List) aLambdaS546S0200000_21.l0;
        searchCouponContainer2.getClass();
        int iLIZJ = SearchCouponContainer.LIZJ(list);
        Iterator it = ((List) aLambdaS546S0200000_21.l0).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i2 = i + 1;
            Coupon coupon = (Coupon) it.next();
            SearchCouponContainer searchCouponContainer3 = (SearchCouponContainer) aLambdaS546S0200000_21.l1;
            searchCouponContainer3.getClass();
            if (coupon.getStyleCompatible() == 4) {
                Context context = searchCouponContainer3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ?? c041i = new C041I(context);
                String firstTagBackgroundColorStart = coupon.getFirstTagBackgroundColorStart();
                if (firstTagBackgroundColorStart != null) {
                    c041i.setBackgroundTintList(ColorStateList.valueOf(ColorUtilsKt.parserColorDefault(firstTagBackgroundColorStart, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c041i.getContext(), R.color.__res_0x7f06183c))));
                }
                String firstTag = coupon.getFirstTag();
                if (firstTag != null) {
                    c041i.setText(firstTag);
                }
                String textColor = coupon.getTextColor();
                c0yn5 = c041i;
                if (textColor != null) {
                    c041i.setTextColor(ColorUtilsKt.parserColorDefault(textColor, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c041i.getContext(), R.color.__res_0x7f061822)));
                    c0yn5 = c041i;
                }
            } else {
                if (coupon.getStyleCompatible() == 2) {
                    if (Intrinsics.areEqual(searchCouponContainer3.j, Boolean.TRUE)) {
                        Context context2 = searchCouponContainer3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        c0yn5LIZLLL = new C0YN7(context2, (int) C938603ev.LIZ(0));
                    } else {
                        Context context3 = searchCouponContainer3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        c0yn5LIZLLL = new C0YN7(context3);
                    }
                } else if (coupon.getStyleCompatible() == 3) {
                    if (Intrinsics.areEqual(searchCouponContainer3.j, Boolean.TRUE)) {
                        Context context4 = searchCouponContainer3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        c0yn5LIZLLL = new C0YN6(context4, (int) C938603ev.LIZ(0));
                    } else {
                        Context context5 = searchCouponContainer3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        c0yn5LIZLLL = new C0YN6(context5);
                    }
                } else {
                    c0yn5LIZLLL = searchCouponContainer3.LIZLLL(searchCouponContainer3.j);
                }
                if (coupon.getStyleCompatible() == 5) {
                    c0yn5LIZLLL.setLeftAndRightPadding(0);
                } else if (searchCouponContainer3.g) {
                    int i3 = searchCouponContainer3.e;
                    int i4 = searchCouponContainer3.h;
                    c0yn5LIZLLL.setPadding(i3, i4, i3, i4);
                } else {
                    c0yn5LIZLLL.setLeftAndRightPadding(searchCouponContainer3.e);
                }
                c0yn5LIZLLL.setCouponInfo(coupon);
                Integer textSize = coupon.getTextSize();
                if (textSize != null) {
                    fLIZ = C938603ev.LIZ(textSize.intValue());
                } else {
                    fLIZ = searchCouponContainer3.c;
                }
                c0yn5LIZLLL.setSubInfoTextSize(fLIZ);
                c0yn5LIZLLL.setLineHeight(Math.max((int) C938603ev.LIZ(4 + iLIZJ), searchCouponContainer3.d));
                c0yn5 = c0yn5LIZLLL;
            }
            C0YN1 c0yn1LJI = C0YN2.LJI(c0yn5);
            int i5 = size - 1;
            if (i < i5) {
                mGap = (int) ((SearchCouponContainer) aLambdaS546S0200000_21.l1).getMGap();
            } else {
                mGap = 0;
            }
            int mRemainWidth = ((SearchCouponContainer) aLambdaS546S0200000_21.l1).getMRemainWidth() - (c0yn1LJI.LIZ + mGap);
            if (mRemainWidth >= 0) {
                SearchCouponContainer searchCouponContainer4 = (SearchCouponContainer) aLambdaS546S0200000_21.l1;
                ((SearchCouponContainer) aLambdaS546S0200000_21.l1).getMatchParent();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                layoutParams.rightMargin = mGap;
                searchCouponContainer4.addView(c0yn5, layoutParams);
                ((SearchCouponContainer) aLambdaS546S0200000_21.l1).setMRemainWidth(mRemainWidth);
                if (i == i5) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    List list2 = (List) aLambdaS546S0200000_21.l0;
                    Iterator<Integer> it2 = RangesKt___RangesKt.until(0, size).iterator();
                    while (it2.hasNext()) {
                        int iNextInt = ((IntIterator) it2).nextInt();
                        String firstTag2 = ((Coupon) list2.get(iNextInt)).getFirstTag();
                        if (firstTag2 != null) {
                            arrayList2.add(firstTag2);
                        }
                        String impression = ((Coupon) list2.get(iNextInt)).getImpression();
                        if (impression != null) {
                            arrayList.add(impression);
                        }
                    }
                    C0YMY listener = ((SearchCouponContainer) aLambdaS546S0200000_21.l1).getListener();
                    if (listener != null) {
                        listener.LIZ(arrayList2, arrayList);
                    }
                }
                i = i2;
            } else {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                List list3 = (List) aLambdaS546S0200000_21.l0;
                Iterator<Integer> it3 = RangesKt___RangesKt.until(0, i).iterator();
                while (it3.hasNext()) {
                    int iNextInt2 = ((IntIterator) it3).nextInt();
                    String firstTag3 = ((Coupon) list3.get(iNextInt2)).getFirstTag();
                    if (firstTag3 != null) {
                        arrayList4.add(firstTag3);
                    }
                    String impression2 = ((Coupon) list3.get(iNextInt2)).getImpression();
                    if (impression2 != null) {
                        arrayList3.add(impression2);
                    }
                }
                C0YMY listener2 = ((SearchCouponContainer) aLambdaS546S0200000_21.l1).getListener();
                if (listener2 != null) {
                    listener2.LIZ(arrayList4, arrayList3);
                }
            }
        }
        ((SearchCouponContainer) aLambdaS546S0200000_21.l1).LIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(C875420YFt c875420YFt, C0Y9L c0y9l, int i) {
        super(0);
        this.$t = i;
        this.l1 = c875420YFt;
        this.l0 = c0y9l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(DynamicCardEngine dynamicCardEngine, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = dynamicCardEngine;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchLiveViewHolderV2 searchLiveViewHolderV2, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchLiveViewHolderV2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(C875450YFw c875450YFw, C0Y9L c0y9l, int i) {
        super(0);
        this.$t = i;
        this.l1 = c875450YFw;
        this.l0 = c0y9l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchCardQuestionnairePresenter searchCardQuestionnairePresenter, SearchCardStaggerModel searchCardStaggerModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchCardQuestionnairePresenter;
        this.l0 = searchCardStaggerModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, PlayerFirstFrameEvent playerFirstFrameEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoListenerDelegate;
        this.l0 = playerFirstFrameEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(DescPresenter descPresenter, MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, int i) {
        super(0);
        this.$t = i;
        this.l1 = descPresenter;
        this.l0 = maxLinesEllipsizeEndTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS546S0200000_21(SearchAdFeedbackElement searchAdFeedbackElement, C0YOX c0yox, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchAdFeedbackElement;
        this.l0 = c0yox;
    }
}
