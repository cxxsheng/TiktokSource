package kotlin.jvm.internal;

import O.O;
import X.C01BD;
import X.C0Y11;
import X.C0Y3W;
import X.C0Y3X;
import X.C0Y9L;
import X.C0YCE;
import X.C0YDM;
import X.C0YDQ;
import X.C0YQ7;
import X.C0Z0P;
import X.C0Z1J;
import X.C0Z4V;
import X.C0Z65;
import X.C0Z6C;
import X.C0Z8B;
import X.C0Z8C;
import X.C0Z9M;
import X.C0ZAF;
import X.C0ZAN;
import X.C0ZDW;
import X.C0ZHL;
import X.C1063303z2;
import X.C1172390gVO;
import X.C1181130gjU;
import X.C1183890gnw;
import X.C1205140hMD;
import X.C19818112Zc;
import X.C20140813kZ;
import X.C21400218iD;
import X.C864810XpU;
import X.C864820XpV;
import X.C864830XpW;
import X.C873750Y9i;
import X.C874120YAt;
import X.C875420YFt;
import X.C875450YFw;
import X.C877570YOa;
import X.C883510YeY;
import X.C886100Yij;
import X.C886260Yiz;
import X.C888640Ymp;
import X.C893570Yum;
import X.C897930Z4i;
import X.C898510Z6o;
import X.C898710Z7i;
import X.C898760Z7n;
import X.InterfaceC1203780hK1;
import X.InterfaceC1204180hKf;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC894640YwV;
import X.InterfaceC898080Z4x;
import X.InterfaceC909240Zex;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchSlidesPhotosPresenter;
import com.ss.android.ugc.aweme.base.module.player.filings.SeriesFilingsPresenter;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.base.Reducer;
import com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityLiveScrollStateObserver;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchCommodityLiveViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchCommodityAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.discover.discuss.ui.header.HeaderModule;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerRefactorFirstExp;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardQuestionnairePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mob.MobUtilsKt;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchStage;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchState;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.PatchRequestIdOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixChunkDataHandleModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixDataHandleModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status.ExpStatusViewModule;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenSearchVideoDetailMethod;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationDescPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.phone.SearchMultiColumnUtils;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardfold.SearchAiCardFoldModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiStatusViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAIGenerateHolderUtils;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlyDoubleViewHolder;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlySingleViewHolder;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchMediaItemPlayHelper;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.intermediate.AbsSearchIntermediateCachalotCard;
import com.ss.android.ugc.aweme.search.mob.EnterPersonalDetailMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFastSlowSlideMonitor;
import com.ss.android.ugc.aweme.search.optimize.ResponseStatus;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchTabModuleFragment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tc21.video.ShareVideoDialog;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.android.ugc.aweme.topic.container.card.impl.AbsTopicVideoCardImpl;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.xsearch.commoditylist.SearchCommodityListForLynx;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalForLynx;
import com.ss.android.ugc.aweme.xsearch.stacklist.SearchStackForLynx;
import com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.NodeEditTransaction;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.SeriesIcpStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class ALambdaS494S0200000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C864810XpU c864810XpU, CollectView collectView, int i) {
        super(1);
        this.$t = i;
        this.l1 = c864810XpU;
        this.l0 = collectView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(InterfaceC872040Y2t interfaceC872040Y2t, C0Y3X c0y3x, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC872040Y2t;
        this.l1 = c0y3x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C0Y9L c0y9l, C875450YFw c875450YFw, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y9l;
        this.l1 = c875450YFw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C0Y9L c0y9l, BaseSearchCommodityLiveViewHolder baseSearchCommodityLiveViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y9l;
        this.l1 = baseSearchCommodityLiveViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C873750Y9i c873750Y9i, HeaderModule headerModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = c873750Y9i;
        this.l1 = headerModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(C0YDQ c0ydq, C0YDQ c0ydq2, Class<Object> cls) {
        super(1);
        this.$t = cls;
        this.l1 = c0ydq;
        this.l0 = c0ydq2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C875450YFw c875450YFw, C0Y11 c0y11, int i) {
        super(1);
        this.$t = i;
        this.l1 = c875450YFw;
        this.l0 = c0y11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C886260Yiz c886260Yiz, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l1 = c886260Yiz;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C0ZAF c0zaf, C0ZAN c0zan, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zaf;
        this.l1 = c0zan;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C1183890gnw c1183890gnw, C0Z0P c0z0p, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1183890gnw;
        this.l0 = c0z0p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(Context context, ShareVideoDialog shareVideoDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = shareVideoDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(Uri uri, AnnieXLynxView annieXLynxView, int i) {
        super(1);
        this.$t = i;
        this.l1 = uri;
        this.l0 = annieXLynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(View view, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(View view, VisualSearchTabModuleFragment visualSearchTabModuleFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = visualSearchTabModuleFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(AnnieXLynxView annieXLynxView, LynxError lynxError, int i) {
        super(1);
        this.$t = i;
        this.l1 = annieXLynxView;
        this.l0 = lynxError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(Room room, SearchLiveCoreOld searchLiveCoreOld, int i) {
        super(1);
        this.$t = i;
        this.l0 = room;
        this.l1 = searchLiveCoreOld;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(SearchSlidesPhotosPresenter searchSlidesPhotosPresenter, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchSlidesPhotosPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(SeriesFilingsPresenter seriesFilingsPresenter, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l1 = seriesFilingsPresenter;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(HeaderModule headerModule, C0YCE c0yce, int i) {
        super(1);
        this.$t = i;
        this.l1 = headerModule;
        this.l0 = c0yce;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(SearchLiveCoreOld searchLiveCoreOld, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchLiveCoreOld;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(SearchLiveView searchLiveView, SearchLiveView searchLiveView2, Function0<? extends InterfaceC872300Y3t> function0) {
        super(1);
        this.$t = function0;
        this.l1 = searchLiveView;
        this.l0 = searchLiveView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(SearchCardQuestionnairePresenter.DetailPageStatusSubscriber detailPageStatusSubscriber, Js2NativeEvent js2NativeEvent, int i) {
        super(1);
        this.$t = i;
        this.l1 = detailPageStatusSubscriber;
        this.l0 = js2NativeEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(StaggerRecommendWordsBlock staggerRecommendWordsBlock, C886100Yij c886100Yij, int i) {
        super(1);
        this.$t = i;
        this.l1 = staggerRecommendWordsBlock;
        this.l0 = c886100Yij;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(GuideSearchWord guideSearchWord, C0ZDW c0zdw, int i) {
        super(1);
        this.$t = i;
        this.l0 = guideSearchWord;
        this.l1 = c0zdw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(GuideSearchWord guideSearchWord, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = guideSearchWord;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(GuideSearchWord guideSearchWord, GuideSearchWord guideSearchWord2, SearchFragment<D> searchFragment) {
        super(1);
        this.$t = searchFragment;
        this.l0 = guideSearchWord;
        this.l1 = guideSearchWord2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(RelatedSearchWordItem relatedSearchWordItem, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = relatedSearchWordItem;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(RelatedSearchWordItem relatedSearchWordItem, SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder relatedSearchViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = relatedSearchWordItem;
        this.l1 = relatedSearchViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(SearchAggregateCommodity searchAggregateCommodity, SearchUser searchUser, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAggregateCommodity;
        this.l1 = searchUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(CachalotFeedViewModule cachalotFeedViewModule, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = cachalotFeedViewModule;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(CachalotFeedViewModule cachalotFeedViewModule, CachalotFeedViewModule cachalotFeedViewModule2, Function1<? super FeedModel, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = cachalotFeedViewModule;
        this.l0 = cachalotFeedViewModule2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(ModuleFeedFragment moduleFeedFragment, ModuleFeedFragment<T, CONFIG> moduleFeedFragment2, C1063303z2 c1063303z2) {
        super(1);
        this.$t = c1063303z2;
        this.l1 = moduleFeedFragment;
        this.l0 = moduleFeedFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(MixChunkDataHandleModule mixChunkDataHandleModule, C898510Z6o c898510Z6o, int i) {
        super(1);
        this.$t = i;
        this.l1 = mixChunkDataHandleModule;
        this.l0 = c898510Z6o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(OpenSearchVideoDetailMethod openSearchVideoDetailMethod, OpenSearchVideoDetailMethod openSearchVideoDetailMethod2, Class<Object> cls) {
        super(1);
        this.$t = cls;
        this.l1 = openSearchVideoDetailMethod;
        this.l0 = openSearchVideoDetailMethod2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(AwemeRawAd awemeRawAd, AwemeRawAd awemeRawAd2, List<? extends Challenge> list) {
        super(1);
        this.$t = list;
        this.l1 = awemeRawAd;
        this.l0 = awemeRawAd2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(LACompilationDescPresenter lACompilationDescPresenter, C20140813kZ c20140813kZ, int i) {
        super(1);
        this.$t = i;
        this.l1 = lACompilationDescPresenter;
        this.l0 = c20140813kZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(AiCardClientDataHolder aiCardClientDataHolder, SearchAiDynamicModule searchAiDynamicModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = aiCardClientDataHolder;
        this.l1 = searchAiDynamicModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(SearchAiCardFoldModule searchAiCardFoldModule, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchAiCardFoldModule;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(SearchAiStatusViewModule searchAiStatusViewModule, SearchAiStatusViewModule searchAiStatusViewModule2, Function1<? super FeedStructModel, Boolean> function1) {
        super(1);
        this.$t = function1;
        this.l1 = searchAiStatusViewModule;
        this.l0 = searchAiStatusViewModule2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(ECSearchProductOnlyDoubleViewHolder eCSearchProductOnlyDoubleViewHolder, ECSearchMobParam eCSearchMobParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCSearchProductOnlyDoubleViewHolder;
        this.l0 = eCSearchMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(ECSearchProductOnlySingleViewHolder eCSearchProductOnlySingleViewHolder, ECSearchMobParam eCSearchMobParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCSearchProductOnlySingleViewHolder;
        this.l0 = eCSearchMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(DynamicCardContext dynamicCardContext, C893570Yum c893570Yum, int i) {
        super(1);
        this.$t = i;
        this.l0 = dynamicCardContext;
        this.l1 = c893570Yum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(ResponseStatus responseStatus, C898710Z7i c898710Z7i, int i) {
        super(1);
        this.$t = i;
        this.l0 = responseStatus;
        this.l1 = c898710Z7i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(AbsTopicVideoCardImpl absTopicVideoCardImpl, TopicVideoCardStruct topicVideoCardStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = absTopicVideoCardImpl;
        this.l0 = topicVideoCardStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(SearchCommodityListForLynx searchCommodityListForLynx, SearchCommodityListForLynx searchCommodityListForLynx2, Class<T> cls) {
        super(1);
        this.$t = cls;
        this.l1 = searchCommodityListForLynx;
        this.l0 = searchCommodityListForLynx2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(SearchHorizontalForLynx searchHorizontalForLynx, SearchHorizontalForLynx searchHorizontalForLynx2, Class<T> cls) {
        super(1);
        this.$t = cls;
        this.l1 = searchHorizontalForLynx;
        this.l0 = searchHorizontalForLynx2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(SearchStackForLynx searchStackForLynx, SearchStackForLynx searchStackForLynx2, Class<T> cls) {
        super(1);
        this.$t = cls;
        this.l1 = searchStackForLynx;
        this.l0 = searchStackForLynx2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(SearchVideoComponentFrameLayout searchVideoComponentFrameLayout, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchVideoComponentFrameLayout;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(FeedStructModel feedStructModel, FeedStructModel feedStructModel2, AbstractCachalotCard<Data> abstractCachalotCard) {
        super(1);
        this.$t = abstractCachalotCard;
        this.l0 = feedStructModel;
        this.l1 = feedStructModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(NodeEditTransaction nodeEditTransaction, ConversationLoadHistoryModule conversationLoadHistoryModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = nodeEditTransaction;
        this.l1 = conversationLoadHistoryModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(Object obj, C898760Z7n c898760Z7n, int i) {
        super(1);
        this.$t = i;
        this.l0 = obj;
        this.l1 = c898760Z7n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(ArrayList arrayList, ArrayList<BusinessDataItem> arrayList2, ArrayList<RenderInfoItem> arrayList3) {
        super(1);
        this.$t = arrayList3;
        this.l0 = arrayList;
        this.l1 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(List list, List<String> list2, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList<BusinessDataItem> copyOnWriteArrayList2, FeedModel feedModel) {
        super(1);
        this.$t = feedModel;
        this.l0 = copyOnWriteArrayList;
        this.l1 = copyOnWriteArrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(Function1 function1, Function1<? super FeedModel, Unit> function12, CachalotFeedViewModule cachalotFeedViewModule) {
        super(1);
        this.$t = cachalotFeedViewModule;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(Function1 function1, Function1<? super Exception, Unit> function12, Function2<? super List<Word>, ? super SuggestWordResponse, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(JSONObject jSONObject, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = aweme;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        SeriesIcpStruct seriesIcpStruct;
        SeriesStructV2 seriesStructV2;
        Aweme aweme = (Aweme) obj;
        SeriesFilingsHolder seriesFilingsHolder = ((SeriesFilingsPresenter) aLambdaS494S0200000_21.l1).i;
        TextView textView = (TextView) aLambdaS494S0200000_21.l0;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            seriesIcpStruct = seriesStructV2.seriesIcp;
        } else {
            seriesIcpStruct = null;
        }
        seriesFilingsHolder.LIZJ(textView, seriesIcpStruct);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ((View) aLambdaS494S0200000_21.l1, (Aweme) aLambdaS494S0200000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS494S0200000_21.l0).invoke(it);
        C0Z65 c0z65 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f;
        if (c0z65 != null) {
            c0z65.D(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        ModuleFeedFragment moduleFeedFragment = (ModuleFeedFragment) aLambdaS494S0200000_21.l1;
        C1063303z2 c1063303z2 = (C1063303z2) aLambdaS494S0200000_21.l0;
        moduleFeedFragment.getClass();
        ModuleFeedFragment.vV(v, c1063303z2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        ModuleFeedFragment moduleFeedFragment = (ModuleFeedFragment) aLambdaS494S0200000_21.l1;
        C1063303z2 c1063303z2 = (C1063303z2) aLambdaS494S0200000_21.l0;
        moduleFeedFragment.getClass();
        ModuleFeedFragment.vV(v, c1063303z2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        JSONObject jSONObject = (JSONObject) aLambdaS494S0200000_21.l1;
        Lazy lazy = SearchCardMobHelper.LIZ;
        String strLIZJ = SearchCardMobHelper.LIZJ((Aweme) aLambdaS494S0200000_21.l0);
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        return jSONObject.optString("search_result_id", strLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Aweme aweme;
        LACompilationDescPresenter lACompilationDescPresenter = (LACompilationDescPresenter) aLambdaS494S0200000_21.l1;
        C20140813kZ c20140813kZ = (C20140813kZ) aLambdaS494S0200000_21.l0;
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        lACompilationDescPresenter.d0(aweme);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Map requestParamsMap = (Map) obj;
        Intrinsics.checkNotNullParameter(requestParamsMap, "requestParamsMap");
        ((C1183890gnw) aLambdaS494S0200000_21.l1).LIZIZ = System.currentTimeMillis();
        C0Z0P c0z0p = (C0Z0P) aLambdaS494S0200000_21.l0;
        if (c0z0p != null) {
            C1172390gVO.LIZ(requestParamsMap, c0z0p);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchAIGenerateHolderUtils.LIZ(it, (LinkedHashMap) aLambdaS494S0200000_21.l0, ((SearchAiLoadHistoryModule) aLambdaS494S0200000_21.l1).B0());
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        FeedStructModel model = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        SearchAIGenerateHolderUtils.LIZIZ(model, (LinkedHashMap) aLambdaS494S0200000_21.l0, (C0ZHL) aLambdaS494S0200000_21.l1);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        if (C01BD.LIZ()) {
            String strU2 = ((ECSearchProductOnlyDoubleViewHolder) aLambdaS494S0200000_21.l1).u2();
            if (strU2 == null) {
                return "";
            }
            return strU2;
        }
        return ((ECSearchMobParam) aLambdaS494S0200000_21.l0).LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        if (C01BD.LIZ()) {
            String strU2 = ((ECSearchProductOnlySingleViewHolder) aLambdaS494S0200000_21.l1).u2();
            if (strU2 == null) {
                return "";
            }
            return strU2;
        }
        return ((ECSearchMobParam) aLambdaS494S0200000_21.l0).LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        LynxViewBuilder copy = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter(copy, "$this$copy");
        copy.registerContextData("__search_card_context__", (DynamicCardContext) aLambdaS494S0200000_21.l0);
        copy.setEnablePreUpdateData(((C893570Yum) aLambdaS494S0200000_21.l1).LJIJJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLoadUriSuccess((Uri) aLambdaS494S0200000_21.l1, (AnnieXLynxView) aLambdaS494S0200000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onReceivedError((AnnieXLynxView) aLambdaS494S0200000_21.l1, (LynxError) aLambdaS494S0200000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0Z8B it = (C0Z8B) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJJIL(aLambdaS494S0200000_21.l0, (C898760Z7n) aLambdaS494S0200000_21.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0Z8B it = (C0Z8B) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ((ResponseStatus) aLambdaS494S0200000_21.l0, (C898710Z7i) aLambdaS494S0200000_21.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            View view = (View) aLambdaS494S0200000_21.l0;
            final VisualSearchTabModuleFragment visualSearchTabModuleFragment = (VisualSearchTabModuleFragment) aLambdaS494S0200000_21.l1;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Z6Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC898280Z5r interfaceC898280Z5r;
                    InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) visualSearchTabModuleFragment.G.getValue();
                    InterfaceC896970Z0q interfaceC896970Z0qA0 = null;
                    if (interfaceC891850Ys0 != null) {
                        interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
                    }
                    if ((interfaceC896970Z0qA0 instanceof InterfaceC898280Z5r) && (interfaceC898280Z5r = (InterfaceC898280Z5r) interfaceC896970Z0qA0) != null) {
                        interfaceC898280Z5r.scrollToTop();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        JavaOnlyMap it = (JavaOnlyMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchCommodityListForLynx searchCommodityListForLynx = (SearchCommodityListForLynx) aLambdaS494S0200000_21.l1;
        Class cls = (Class) aLambdaS494S0200000_21.l0;
        searchCommodityListForLynx.LIZLLL(it);
        return GsonUtil.fromJson(GsonUtil.toJson(it), cls);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        JavaOnlyMap it = (JavaOnlyMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchHorizontalForLynx searchHorizontalForLynx = (SearchHorizontalForLynx) aLambdaS494S0200000_21.l1;
        Class cls = (Class) aLambdaS494S0200000_21.l0;
        searchHorizontalForLynx.LJII(it);
        return GsonUtil.fromJson(GsonUtil.toJson(it), cls);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        JavaOnlyMap it = (JavaOnlyMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchStackForLynx searchStackForLynx = (SearchStackForLynx) aLambdaS494S0200000_21.l1;
        Class cls = (Class) aLambdaS494S0200000_21.l0;
        searchStackForLynx.LJ(it);
        return GsonUtil.fromJson(GsonUtil.toJson(it), cls);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchSwipeBackViewModel searchSwipeBackViewModelO0 = ((SearchSlidesPhotosPresenter) aLambdaS494S0200000_21.l1).o0();
        if (searchSwipeBackViewModelO0 != null) {
            searchSwipeBackViewModelO0.f = ((Aweme) aLambdaS494S0200000_21.l0).getAid();
        }
        SearchSwipeBackViewModel searchSwipeBackViewModelO02 = ((SearchSlidesPhotosPresenter) aLambdaS494S0200000_21.l1).o0();
        if (searchSwipeBackViewModelO02 != null) {
            ((LiveData) searchSwipeBackViewModelO02.b.getValue()).setValue(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS494S0200000_21.l1).getId();
        String str = "";
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ((FragmentActivity) aLambdaS494S0200000_21.l0).c;
        if (str2 != null) {
            str = str2;
        }
        it.put("recommend_word_session_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS494S0200000_21.l1).getId();
        String str = "";
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ((FragmentActivity) aLambdaS494S0200000_21.l0).c;
        if (str2 != null) {
            str = str2;
        }
        it.put("recommend_word_session_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS494S0200000_21.l1).getId();
        String str = "";
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ((FragmentActivity) aLambdaS494S0200000_21.l0).c;
        if (str2 != null) {
            str = str2;
        }
        it.put("recommend_word_session_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        String uid;
        Map<String, Object> logInfo = ((SearchAggregateCommodity) aLambdaS494S0200000_21.l0).getLogInfo();
        Object obj2 = null;
        if (logInfo != null && logInfo.get("search_result_id") != null) {
            Map<String, Object> logInfo2 = ((SearchAggregateCommodity) aLambdaS494S0200000_21.l0).getLogInfo();
            if (logInfo2 != null) {
                obj2 = logInfo2.get("search_result_id");
            }
            return String.valueOf(obj2);
        }
        User user = ((SearchUser) aLambdaS494S0200000_21.l1).getUser();
        if (user != null && (uid = user.getUid()) != null) {
            return uid;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C886260Yiz) aLambdaS494S0200000_21.l1).LIZLLL(TrendingSource.CLICK_VIDEO_BACK);
            ((C886260Yiz) aLambdaS494S0200000_21.l1).LIZIZ.Oo0();
        } else {
            C886260Yiz c886260Yiz = (C886260Yiz) aLambdaS494S0200000_21.l1;
            c886260Yiz.LIZIZ.wj(new ALambdaS494S0200000_21(c886260Yiz, (Boolean) aLambdaS494S0200000_21.l0, 16));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0YCE c0yce;
        QModel qModel = (QModel) obj;
        if ((qModel instanceof C0YCE) && (c0yce = (C0YCE) qModel) != null) {
            ((C873750Y9i) aLambdaS494S0200000_21.l0).d = new ALambdaS494S0200000_21((HeaderModule) aLambdaS494S0200000_21.l1, c0yce, 18);
            ((C873750Y9i) aLambdaS494S0200000_21.l0).e = c0yce.f;
        } else {
            C873750Y9i c873750Y9i = (C873750Y9i) aLambdaS494S0200000_21.l0;
            c873750Y9i.d = null;
            c873750Y9i.e = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        QLiveData<C864830XpW> qLiveData;
        C864810XpU c864810XpU = (C864810XpU) aLambdaS494S0200000_21.l1;
        c864810XpU.g = !c864810XpU.g;
        C864820XpV c864820XpV = c864810XpU.f;
        if (c864820XpV != null && (qLiveData = c864820XpV.a) != null) {
            qLiveData.postValue(new C864830XpW((CollectView) aLambdaS494S0200000_21.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        String str;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS494S0200000_21.l0).getId();
        String str2 = "";
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        C0ZDW c0zdwUV = ((SearchFragment) aLambdaS494S0200000_21.l1).UV();
        if (c0zdwUV != null && (str = c0zdwUV.c) != null) {
            str2 = str;
        }
        it.put("recommend_word_session_id", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0ZAF c0zaf = (C0ZAF) aLambdaS494S0200000_21.l0;
        if (c0zaf.LJ == ((TabInfo) obj).LIZ) {
            List<String> list = c0zaf.LIZIZ.c;
            if (list != null && !list.isEmpty() && ((ExpStatusViewModule) ((C0ZAN) aLambdaS494S0200000_21.l1)).n) {
                ((C0ZAF) aLambdaS494S0200000_21.l0).LIZIZ.c = CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            c0zaf.LIZJ.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS494S0200000_21.l1).getId();
        String str = "";
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ((FragmentActivity) aLambdaS494S0200000_21.l0).c;
        if (str2 != null) {
            str = str2;
        }
        it.put("recommend_word_session_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Challenge it = (Challenge) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", (AwemeRawAd) aLambdaS494S0200000_21.l1, "othershow", null);
        c19818112ZcLJ.LIZLLL("topic_order", "refer");
        c19818112ZcLJ.LIZJ(Integer.valueOf(((List) aLambdaS494S0200000_21.l0).indexOf(it) + 1), "index");
        c19818112ZcLJ.LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        FeedModel data;
        FeedModel data2;
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0Z65 c0z65 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f;
        if (c0z65 != null && (data2 = c0z65.getData()) != null) {
            data2.merge(it);
        }
        C0Z65 c0z652 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f;
        if (c0z652 != null && (data = c0z652.getData()) != null) {
            ((Function1) aLambdaS494S0200000_21.l0).invoke(data);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        String str;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS494S0200000_21.l0).getId();
        String str2 = "";
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        C0ZDW c0zdw = (C0ZDW) aLambdaS494S0200000_21.l1;
        if (c0zdw != null && (str = c0zdw.c) != null) {
            str2 = str;
        }
        it.put("recommend_word_session_id", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        String cardTypeName;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null && (cardTypeName = renderInfoItem.getCardTypeName()) != null) {
            if (((List) aLambdaS494S0200000_21.l0).contains(cardTypeName)) {
                ((Ref.BooleanRef) aLambdaS494S0200000_21.l1).element = true;
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        OpenSearchVideoDetailMethod openSearchVideoDetailMethod = (OpenSearchVideoDetailMethod) aLambdaS494S0200000_21.l1;
        Class cls = (Class) aLambdaS494S0200000_21.l0;
        openSearchVideoDetailMethod.getClass();
        try {
            return GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(it), cls);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.de.ope147", "tra5fma", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Challenge it = (Challenge) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", (AwemeRawAd) aLambdaS494S0200000_21.l1, "otherclick", null);
        c19818112ZcLJ.LIZLLL("topic_order", "refer");
        c19818112ZcLJ.LIZJ(Integer.valueOf(((List) aLambdaS494S0200000_21.l0).indexOf(it) + 1), "index");
        c19818112ZcLJ.LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0YDM it = (C0YDM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0YDQ c0ydq = (C0YDQ) aLambdaS494S0200000_21.l1;
        JSONObject json = it.toJSON();
        Class cls = (Class) aLambdaS494S0200000_21.l0;
        c0ydq.getClass();
        try {
            return GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json), cls);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xop8", "tra5fma", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0Y9L searchLiveVideoPlayHelper = (C0Y9L) obj;
        Intrinsics.checkNotNullParameter(searchLiveVideoPlayHelper, "$this$searchLiveVideoPlayHelper");
        searchLiveVideoPlayHelper.LIZJ(new ALambdaS852S0100000_21((SearchLiveView) aLambdaS494S0200000_21.l1, 765));
        searchLiveVideoPlayHelper.LIZ(new ALambdaS852S0100000_21((Function0) aLambdaS494S0200000_21.l0, (Function0<? extends InterfaceC872300Y3t>) 766));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        FeedStructModel newStruct1 = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(newStruct1, "newStruct1");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aLambdaS494S0200000_21.l0;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((BusinessDataItem) next).getDataId(), newStruct1.getDataId())) {
                    if (next != null && (businessData = ((FeedModel) aLambdaS494S0200000_21.l1).getBusinessData()) != 0) {
                        businessData.add(next);
                    }
                }
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        String str;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS494S0200000_21.l0).getId();
        String str2 = "";
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        C0ZDW c0zdw = (C0ZDW) ((SearchBaseCommodityFragment) aLambdaS494S0200000_21.l1).H.getValue();
        if (c0zdw != null && (str = c0zdw.c) != null) {
            str2 = str;
        }
        it.put("recommend_word_session_id", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.LLF((FeedStructModel) aLambdaS494S0200000_21.l0, ((AbsSearchIntermediateCachalotCard) aLambdaS494S0200000_21.l1).getView(), Integer.valueOf(((AbsSearchIntermediateCachalotCard) aLambdaS494S0200000_21.l1).getBindPosition()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Integer num = (Integer) obj;
        String strLJIIJ = C897930Z4i.LJIIJ((C0ZHL) aLambdaS494S0200000_21.l0);
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        if (C0Z9M.LIZ(strLJIIJ)) {
            if (num != null && num.intValue() == 0) {
                ((SearchFastSlowSlideMonitor) aLambdaS494S0200000_21.l1).LIZ();
            } else {
                SearchFastSlowSlideMonitor searchFastSlowSlideMonitor = (SearchFastSlowSlideMonitor) aLambdaS494S0200000_21.l1;
                if (searchFastSlowSlideMonitor.LJ == 0) {
                    searchFastSlowSlideMonitor.LJ = System.currentTimeMillis();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Activity activity = (Activity) obj;
        Context context = (Context) aLambdaS494S0200000_21.l0;
        if ((context instanceof Activity) && Intrinsics.areEqual(context, activity)) {
            CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, dismiss dialog on activity destroyed");
            try {
                ((ShareVideoDialog) aLambdaS494S0200000_21.l1).dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.vi.ShareVideoDialog$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "ShareActivity", O.C("ShareVideoDialog, dismiss Exception: ", e.getMessage()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Aweme aweme;
        String aid;
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object objLJFF = ((AbsTopicVideoCardImpl) aLambdaS494S0200000_21.l1).e.LJFF("refreshSearchId");
        if (!(objLJFF instanceof String)) {
            objLJFF = null;
        }
        String str = "";
        if (objLJFF == null) {
            objLJFF = "";
        }
        it.put("search_id", objLJFF);
        TopicVideoCardStruct topicVideoCardStruct = (TopicVideoCardStruct) aLambdaS494S0200000_21.l0;
        if (topicVideoCardStruct != null && (aweme = topicVideoCardStruct.getAweme()) != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        it.put("search_result_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.LLF((FeedStructModel) aLambdaS494S0200000_21.l0, ((AbstractCachalotCard) aLambdaS494S0200000_21.l1).getView(), Integer.valueOf(((AbstractCachalotCard) aLambdaS494S0200000_21.l1).getBindPosition()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        SearchCommodityAutoPlayScrollStateObserver searchCommodityAutoPlayScrollStateObserver = (SearchCommodityAutoPlayScrollStateObserver) obj;
        Intrinsics.checkNotNullParameter(searchCommodityAutoPlayScrollStateObserver, "$this$searchCommodityAutoPlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((C0Y9L) aLambdaS494S0200000_21.l0, 237);
        searchCommodityAutoPlayScrollStateObserver.getClass();
        searchCommodityAutoPlayScrollStateObserver.j = aLambdaS852S0100000_21;
        searchCommodityAutoPlayScrollStateObserver.f9381m = new ALambdaS852S0100000_21((BaseSearchCommodityLiveViewHolder) aLambdaS494S0200000_21.l1, 238);
        searchCommodityAutoPlayScrollStateObserver.l = new ALambdaS852S0100000_21((BaseSearchCommodityLiveViewHolder) aLambdaS494S0200000_21.l1, 239);
        searchCommodityAutoPlayScrollStateObserver.k = new ALambdaS852S0100000_21((C0Y9L) aLambdaS494S0200000_21.l0, ReportExperiment.MASK_REPORT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        User user;
        EcomInfo eComInfo;
        Map<String, Object> logInfo = ((SearchAggregateCommodity) aLambdaS494S0200000_21.l0).getLogInfo();
        Object uid = null;
        if (logInfo != null && logInfo.get("search_result_id") != null) {
            Map<String, Object> logInfo2 = ((SearchAggregateCommodity) aLambdaS494S0200000_21.l0).getLogInfo();
            if (logInfo2 != null) {
                uid = logInfo2.get("search_result_id");
            }
            return String.valueOf(uid);
        }
        if (((SearchAggregateCommodity) aLambdaS494S0200000_21.l0).getDocType() == 290) {
            SearchUser searchUser = (SearchUser) aLambdaS494S0200000_21.l1;
            if (searchUser != null && (eComInfo = searchUser.getEComInfo()) != null) {
                uid = eComInfo.getShopId();
            }
            return String.valueOf(uid);
        }
        SearchUser searchUser2 = (SearchUser) aLambdaS494S0200000_21.l1;
        if (searchUser2 != null && (user = searchUser2.getUser()) != null) {
            uid = user.getUid();
        }
        return String.valueOf(uid);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        RecomWordFetchState recomWordFetchState = (RecomWordFetchState) obj;
        if (recomWordFetchState == null || recomWordFetchState.LIZ() != ((C886260Yiz) aLambdaS494S0200000_21.l1).LIZJ.LJIIZILJ() || recomWordFetchState.LIZJ() == RecomWordFetchStage.FINISHED) {
            if (Intrinsics.areEqual((Boolean) aLambdaS494S0200000_21.l0, Boolean.TRUE)) {
                C886260Yiz c886260Yiz = (C886260Yiz) aLambdaS494S0200000_21.l1;
                c886260Yiz.LIZIZ.Eh1(c886260Yiz.LIZJ.LJIIZILJ());
                C886260Yiz c886260Yiz2 = (C886260Yiz) aLambdaS494S0200000_21.l1;
                c886260Yiz2.LJ.post(c886260Yiz2.LJFF);
            } else {
                C886260Yiz c886260Yiz3 = (C886260Yiz) aLambdaS494S0200000_21.l1;
                c886260Yiz3.LIZIZ.Eh1(c886260Yiz3.LIZJ.LJIIZILJ());
                C886260Yiz c886260Yiz4 = (C886260Yiz) aLambdaS494S0200000_21.l1;
                c886260Yiz4.LJ.postDelayed(c886260Yiz4.LJFF, c886260Yiz4.LJI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        ItemMobParam itemMobParam;
        Map<String, Object> dcmExtra;
        Comment commentLIZ;
        User user;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HeaderModule headerModule = (HeaderModule) aLambdaS494S0200000_21.l1;
        C0YCE c0yce = (C0YCE) aLambdaS494S0200000_21.l0;
        headerModule.getClass();
        if (c0yce != null && (itemMobParam = c0yce.c) != null) {
            DcmInfo dcmInfo = itemMobParam.LJJZZIII;
            EnterPersonalDetailMobEvent enterPersonalDetailMobEvent = new EnterPersonalDetailMobEvent(itemMobParam);
            MobUtilsKt.LIZ(enterPersonalDetailMobEvent, itemMobParam);
            enterPersonalDetailMobEvent.LJJIJ(dcmInfo, false);
            String uid = null;
            if (dcmInfo != null) {
                dcmExtra = dcmInfo.getDcmExtra();
            } else {
                dcmExtra = null;
            }
            enterPersonalDetailMobEvent.LJL(dcmExtra);
            C0YQ7 c0yq7 = c0yce.a;
            if (c0yq7 != null && (commentLIZ = c0yq7.LIZ()) != null && (user = commentLIZ.getUser()) != null) {
                uid = user.getUid();
            }
            enterPersonalDetailMobEvent.LJJI("to_user_id", uid);
            enterPersonalDetailMobEvent.post();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS494S0200000_21 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.live.feedpage.LiveStateResponse r7 = (com.ss.android.ugc.aweme.live.feedpage.LiveStateResponse) r7
            java.util.Map r2 = r7.LJJLIIIJLJLI()
            com.bytedance.android.live.base.model.user.UserIdCompat$Companion r1 = com.bytedance.android.live.base.model.user.UserIdCompat.Companion
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L57
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.getIdString()
        L18:
            long r0 = r1.toAwemeUserId(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r5 = r2.get(r0)
            java.lang.Long r5 = (java.lang.Long) r5
            if (r5 == 0) goto L42
            r3 = 0
            long r1 = r5.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L42
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r3 = r0.getId()
            long r1 = r5.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L54
        L42:
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld r0 = (com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld) r0
            r0.LJIIJ()
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld r0 = (com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld) r0
            X.0YBO r0 = r0.h
            if (r0 == 0) goto L54
            r0.J1()
        L54:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L57:
            r0 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS494S0200000_21.invoke$21(kotlin.jvm.internal.ALambdaS494S0200000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C886100Yij c886100Yij;
        RecomWordData recomWordData = (RecomWordData) obj;
        if (recomWordData != null && recomWordData.LIZJ() == ((StaggerRecommendWordsBlock) aLambdaS494S0200000_21.l1).LIZJ.LLLLLL()) {
            if (recomWordData.LIZJ() == ((StaggerRecommendWordsBlock) aLambdaS494S0200000_21.l1).LIZJ.LLLLLL() && recomWordData.LIZIZ() == 2) {
                ((StaggerRecommendWordsBlock) aLambdaS494S0200000_21.l1).LJIIJ(null);
            }
        } else if (SearchCardStatusTriggerRefactorFirstExp.LIZ() && (c886100Yij = (C886100Yij) aLambdaS494S0200000_21.l0) != null && c886100Yij.LIZ) {
            ((StaggerRecommendWordsBlock) aLambdaS494S0200000_21.l1).LJIIIIZZ(c886100Yij.LIZIZ, c886100Yij.LIZJ);
        } else {
            ((StaggerRecommendWordsBlock) aLambdaS494S0200000_21.l1).LJ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        FeedModel model = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        ((Function1) aLambdaS494S0200000_21.l0).invoke(model);
        FeedModel feedModel = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).s;
        if (feedModel != null) {
            ((Function1) aLambdaS494S0200000_21.l0).invoke(feedModel);
        }
        CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) aLambdaS494S0200000_21.l1;
        if (cachalotFeedViewModule.f9510t == null) {
            cachalotFeedViewModule.f9510t = cachalotFeedViewModule.N0();
        }
        FeedModel feedModel2 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f9510t;
        if (feedModel2 != null) {
            ((Function1) aLambdaS494S0200000_21.l0).invoke(feedModel2);
        }
        C0Z65 c0z65 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f;
        if (c0z65 != null) {
            c0z65.D(model);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!((Boolean) PatchRequestIdOpt.LIZ.getValue()).booleanValue()) {
            ((MixChunkDataHandleModule) aLambdaS494S0200000_21.l1).M0(false, (C898510Z6o) aLambdaS494S0200000_21.l0);
        }
        IAwemeService iAwemeService = Reducer.LIZ;
        Reducer.LIZIZ(((C898510Z6o) aLambdaS494S0200000_21.l0).getFlatList());
        if (zBooleanValue) {
            MixChunkDataHandleModule mixChunkDataHandleModule = (MixChunkDataHandleModule) aLambdaS494S0200000_21.l1;
            C898510Z6o c898510Z6o = (C898510Z6o) aLambdaS494S0200000_21.l0;
            LogPbBean logPb = c898510Z6o.getLogPb();
            mixChunkDataHandleModule.getClass();
            MixDataHandleModule.X0(c898510Z6o, logPb);
            ((MixChunkDataHandleModule) aLambdaS494S0200000_21.l1).W0((C898510Z6o) aLambdaS494S0200000_21.l0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Object obj2;
        Object next;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        List<AiCardClientDataHolder> listLLIILII;
        AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) obj;
        C0Z4V c0z4v = ((SearchAiCardFoldModule) aLambdaS494S0200000_21.l1).e;
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (listLLIILII = interfaceC1203780hK1LJ.LLIILII()) != null) {
            SearchAiCardFoldModule searchAiCardFoldModule = (SearchAiCardFoldModule) aLambdaS494S0200000_21.l1;
            for (AiCardClientDataHolder aiCardClientDataHolder2 : listLLIILII) {
                if (aiCardClientDataHolder == null || !Intrinsics.areEqual(aiCardClientDataHolder, aiCardClientDataHolder2)) {
                    searchAiCardFoldModule.n(aiCardClientDataHolder2);
                }
            }
        }
        Iterator<T> it = ((C0ZHL) aLambdaS494S0200000_21.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            obj2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1204180hKf) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1204180hKf) {
            obj2 = next;
        }
        InterfaceC1204180hKf interfaceC1204180hKf = (InterfaceC1204180hKf) obj2;
        if (interfaceC1204180hKf != null) {
            interfaceC1204180hKf.LLIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        List<FeedStructModel> flatList;
        C898510Z6o c898510Z6oJ0;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        C898510Z6o c898510Z6oJ02 = ((SearchAiStatusViewModule) aLambdaS494S0200000_21.l1).J0();
        if (c898510Z6oJ02 != null && (flatList = c898510Z6oJ02.getFlatList()) != null) {
            Function1 function1 = (Function1) aLambdaS494S0200000_21.l0;
            SearchAiStatusViewModule searchAiStatusViewModule = (SearchAiStatusViewModule) aLambdaS494S0200000_21.l1;
            for (FeedStructModel feedStructModel : flatList) {
                if (((Boolean) function1.invoke(feedStructModel)).booleanValue() && (c898510Z6oJ0 = searchAiStatusViewModule.J0()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oJ0)) != null) {
                    FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = flatFeedModelToListHelperLJIIIIZZ.LIZ(feedStructModel);
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.commit();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Integer type;
        SearchAiQueryData searchAiQueryData;
        AiCardClientDataHolder localData;
        FeedStructModel feedStructModel;
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        BusinessDataItem businessDataItem = struct.getBusinessDataItem();
        if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
            ((NodeEditTransaction) aLambdaS494S0200000_21.l0).LJ(struct);
            BusinessDataItem businessDataItem2 = struct.getBusinessDataItem();
            Object data = null;
            if (businessDataItem2 != null) {
                data = businessDataItem2.getData();
            }
            if ((data instanceof SearchAiQueryData) && (searchAiQueryData = (SearchAiQueryData) data) != null && (localData = searchAiQueryData.getLocalData()) != null && (feedStructModel = localData.h) != null) {
                ((NodeEditTransaction) aLambdaS494S0200000_21.l0).LJ(feedStructModel);
            } else {
                NodeEditTransaction nodeEditTransaction = (NodeEditTransaction) aLambdaS494S0200000_21.l0;
                FeedStructModel feedStructModelLIZLLL = FlatFeedModelToListHelperKt.LIZLLL(struct, AFLambdaS379S0000000_21.get$arr$(68));
                if (feedStructModelLIZLLL != null) {
                    nodeEditTransaction.LJ(feedStructModelLIZLLL.copyTree(AFLambdaS379S0000000_21.get$arr$(69)));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Integer type;
        SearchAiQueryData searchAiQueryData;
        AiCardClientDataHolder localData;
        FeedStructModel feedStructModel;
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        BusinessDataItem businessDataItem = struct.getBusinessDataItem();
        if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
            ((NodeEditTransaction) aLambdaS494S0200000_21.l0).LJ(struct);
            BusinessDataItem businessDataItem2 = struct.getBusinessDataItem();
            Object data = null;
            if (businessDataItem2 != null) {
                data = businessDataItem2.getData();
            }
            if ((data instanceof SearchAiQueryData) && (searchAiQueryData = (SearchAiQueryData) data) != null && (localData = searchAiQueryData.getLocalData()) != null && (feedStructModel = localData.h) != null) {
                ((NodeEditTransaction) aLambdaS494S0200000_21.l0).LJ(feedStructModel);
            } else {
                NodeEditTransaction nodeEditTransaction = (NodeEditTransaction) aLambdaS494S0200000_21.l0;
                FeedStructModel feedStructModelLIZLLL = FlatFeedModelToListHelperKt.LIZLLL(struct, AFLambdaS379S0000000_21.get$arr$(71));
                if (feedStructModelLIZLLL != null) {
                    nodeEditTransaction.LJ(feedStructModelLIZLLL.copyTree(AFLambdaS379S0000000_21.get$arr$(72)));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        SearchVideoDataProvider dataProvider;
        SearchVideoDataProvider dataProvider2;
        SearchVideoDataProvider dataProvider3;
        C0Y3W searchVideoPlayHelper = (C0Y3W) obj;
        Intrinsics.checkNotNullParameter(searchVideoPlayHelper, "$this$searchVideoPlayHelper");
        InterfaceC872040Y2t interfaceC872040Y2t = (InterfaceC872040Y2t) aLambdaS494S0200000_21.l0;
        C0Y3X c0y3x = (C0Y3X) aLambdaS494S0200000_21.l1;
        InterfaceC872040Y2t interfaceC872040Y2t2 = c0y3x.c;
        if (interfaceC872040Y2t2 != null && (dataProvider3 = interfaceC872040Y2t2.getDataProvider()) != null) {
            dataProvider3.LIZ(c0y3x);
        }
        searchVideoPlayHelper.a = interfaceC872040Y2t;
        SearchMediaItemPlayHelper searchMediaItemPlayHelper = new SearchMediaItemPlayHelper(interfaceC872040Y2t, interfaceC872040Y2t.getDataProvider());
        searchVideoPlayHelper.b = searchMediaItemPlayHelper;
        interfaceC872040Y2t.getDataProvider().o = searchMediaItemPlayHelper;
        InterfaceC872040Y2t interfaceC872040Y2t3 = searchVideoPlayHelper.a;
        if (interfaceC872040Y2t3 != null && (dataProvider2 = interfaceC872040Y2t3.getDataProvider()) != null) {
            dataProvider2.LJ(c0y3x.a.invoke());
        }
        ALambdaS295S0300000_21 aLambdaS295S0300000_21 = new ALambdaS295S0300000_21(c0y3x, interfaceC872040Y2t, searchVideoPlayHelper, 13);
        InterfaceC872040Y2t interfaceC872040Y2t4 = searchVideoPlayHelper.a;
        if (interfaceC872040Y2t4 != null && (dataProvider = interfaceC872040Y2t4.getDataProvider()) != null) {
            dataProvider.n = (ScrollStateObserver) aLambdaS295S0300000_21.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        FragmentActivity fragmentActivity;
        MultiColumnViewModel multiColumnViewModel;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        Integer numValueOf;
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (SearchMultiColumnOptV1.LIZ()) {
            DynamicCardContext dynamicCardContext = (DynamicCardContext) aLambdaS494S0200000_21.l0;
            if (SearchMultiColumnUtils.LIZJ(dynamicCardContext.a, dynamicCardContext.d) != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        ((GenericCardLayoutProvider) aLambdaS494S0200000_21.l1).getClass();
        if (!(it instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) it) == null || (multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class)) == null || (nextLiveDataFl1 = multiColumnViewModel.fl1()) == null || (value = nextLiveDataFl1.getValue()) == null || (numValueOf = Integer.valueOf(value.LIZ)) == null) {
            return null;
        }
        if (numValueOf.intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        Function1 function1;
        List<TypeWords> listLIZ;
        TypeWords typeWords;
        ?? LIZLLL;
        Task it = (Task) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        if (it.isCompleted() && !it.isFaulted() && !it.isCancelled()) {
            SuggestWordResponse suggestWordResponse = (SuggestWordResponse) it.getResult();
            if (suggestWordResponse != null && (listLIZ = suggestWordResponse.LIZ()) != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (LIZLLL = typeWords.LIZLLL()) != 0) {
                arrayList = LIZLLL;
            }
        } else if (it.isFaulted() && (function1 = (Function1) aLambdaS494S0200000_21.l1) != null) {
            Exception error = it.getError();
            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
            function1.invoke(error);
        }
        ((Function2) aLambdaS494S0200000_21.l0).invoke(arrayList, it.getResult());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        String id;
        Boolean forceUpdateRank;
        Word word;
        String productId;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Word word2 = ((RelatedSearchWordItem) aLambdaS494S0200000_21.l0).getWord();
        String str = "";
        if (word2 == null || (id = word2.getId()) == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ(((SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder) aLambdaS494S0200000_21.l1).i2()).c;
        if (str2 == null) {
            str2 = "";
        }
        it.put("recommend_word_session_id", str2);
        Word word3 = ((RelatedSearchWordItem) aLambdaS494S0200000_21.l0).getWord();
        if (word3 != null) {
            forceUpdateRank = word3.getForceUpdateRank();
        } else {
            forceUpdateRank = null;
        }
        if (forceUpdateRank != null && (word = ((RelatedSearchWordItem) aLambdaS494S0200000_21.l0).getWord()) != null && Intrinsics.areEqual(word.getForceUpdateRank(), Boolean.TRUE)) {
            Word word4 = ((RelatedSearchWordItem) aLambdaS494S0200000_21.l0).getWord();
            if (word4 != null && (productId = word4.getProductId()) != null) {
                str = productId;
            }
            it.put("fromProductId", str);
        } else {
            it.put("fromProductId", "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        String id;
        Boolean forceUpdateRank;
        Word word;
        String productId;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Word word2 = ((RelatedSearchWordItem) aLambdaS494S0200000_21.l1).getWord();
        String str = "";
        if (word2 == null || (id = word2.getId()) == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ((FragmentActivity) aLambdaS494S0200000_21.l0).c;
        if (str2 == null) {
            str2 = "";
        }
        it.put("recommend_word_session_id", str2);
        Word word3 = ((RelatedSearchWordItem) aLambdaS494S0200000_21.l1).getWord();
        if (word3 != null) {
            forceUpdateRank = word3.getForceUpdateRank();
        } else {
            forceUpdateRank = null;
        }
        if (forceUpdateRank != null && (word = ((RelatedSearchWordItem) aLambdaS494S0200000_21.l1).getWord()) != null && Intrinsics.areEqual(word.getForceUpdateRank(), Boolean.TRUE)) {
            Word word4 = ((RelatedSearchWordItem) aLambdaS494S0200000_21.l1).getWord();
            if (word4 != null && (productId = word4.getProductId()) != null) {
                str = productId;
            }
            it.put("fromProductId", str);
        } else {
            it.put("fromProductId", "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        SearchAdCommodityLiveScrollStateObserver searchBrandLivePlayScrollStateObserver = (SearchAdCommodityLiveScrollStateObserver) obj;
        Intrinsics.checkNotNullParameter(searchBrandLivePlayScrollStateObserver, "$this$searchBrandLivePlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((C0Y9L) aLambdaS494S0200000_21.l0, 216);
        searchBrandLivePlayScrollStateObserver.getClass();
        searchBrandLivePlayScrollStateObserver.j = aLambdaS852S0100000_21;
        searchBrandLivePlayScrollStateObserver.f9367m = new ALambdaS852S0100000_21((C875420YFt) aLambdaS494S0200000_21.l1, 217);
        searchBrandLivePlayScrollStateObserver.l = new ALambdaS852S0100000_21((C875420YFt) aLambdaS494S0200000_21.l1, 218);
        searchBrandLivePlayScrollStateObserver.k = new ALambdaS852S0100000_21((C0Y9L) aLambdaS494S0200000_21.l0, 219);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        SearchCardParams it = (SearchCardParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[bindInner][pendingRun4bindAweme][invoke] params:");
        sb.append(it.hashCode());
        sb.append(' ');
        sb.append(((SearchVideoComponentFrameLayout) aLambdaS494S0200000_21.l1).c);
        sb.append(' ');
        sb.append(((SearchVideoComponentFrameLayout) aLambdaS494S0200000_21.l1).getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        SearchVideoComponentFrameLayout searchVideoComponentFrameLayout = (SearchVideoComponentFrameLayout) aLambdaS494S0200000_21.l1;
        SearchVideoComponentFrameLayout.LIZIZ(searchVideoComponentFrameLayout, it, (Aweme) aLambdaS494S0200000_21.l0, searchVideoComponentFrameLayout.g);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        SearchAdCommodityLiveScrollStateObserver searchBrandLivePlayScrollStateObserver = (SearchAdCommodityLiveScrollStateObserver) obj;
        Intrinsics.checkNotNullParameter(searchBrandLivePlayScrollStateObserver, "$this$searchBrandLivePlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((C0Y9L) aLambdaS494S0200000_21.l0, 226);
        searchBrandLivePlayScrollStateObserver.getClass();
        searchBrandLivePlayScrollStateObserver.j = aLambdaS852S0100000_21;
        searchBrandLivePlayScrollStateObserver.f9367m = new ALambdaS852S0100000_21((C875450YFw) aLambdaS494S0200000_21.l1, 227);
        searchBrandLivePlayScrollStateObserver.l = new ALambdaS852S0100000_21((C875450YFw) aLambdaS494S0200000_21.l1, 228);
        searchBrandLivePlayScrollStateObserver.k = new ALambdaS852S0100000_21((C0Y9L) aLambdaS494S0200000_21.l0, 229);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        C0Y9L searchLiveVideoPlayHelper = (C0Y9L) obj;
        Intrinsics.checkNotNullParameter(searchLiveVideoPlayHelper, "$this$searchLiveVideoPlayHelper");
        searchLiveVideoPlayHelper.LIZJ(new ALambdaS852S0100000_21((C875450YFw) aLambdaS494S0200000_21.l1, 222));
        ((C875450YFw) aLambdaS494S0200000_21.l1).w2().setOutCorner(true);
        a0 a0Var = ((C875450YFw) aLambdaS494S0200000_21.l1).j;
        if (a0Var != null) {
            searchLiveVideoPlayHelper.LIZLLL(new ALambdaS852S0100000_21(a0Var, 223));
        }
        searchLiveVideoPlayHelper.LIZ(new ALambdaS852S0100000_21((C875450YFw) aLambdaS494S0200000_21.l1, 224));
        searchLiveVideoPlayHelper.LIZIZ(new ALambdaS852S0100000_21((C0Y11) aLambdaS494S0200000_21.l0, 225));
        searchLiveVideoPlayHelper.LJ(new ALambdaS546S0200000_21((C875450YFw) aLambdaS494S0200000_21.l1, searchLiveVideoPlayHelper, 25));
        ((C875450YFw) aLambdaS494S0200000_21.l1).w2().getLiveCore().LIZ(new ALambdaS852S0100000_21((C875450YFw) aLambdaS494S0200000_21.l1, 230));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        IPaidLivePresenter iPaidLivePresenter;
        long roomId;
        LivePlayerView playerView2;
        ILivePlayerClient client2;
        IRoomEventHub eventHub;
        LifecycleOwner owner = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(owner, "owner");
        SearchLiveCoreOld searchLiveCoreOld = (SearchLiveCoreOld) aLambdaS494S0200000_21.l1;
        InterfaceC909240Zex interfaceC909240Zex = searchLiveCoreOld.f9429t;
        if (interfaceC909240Zex != null && (playerView2 = interfaceC909240Zex.getPlayerView()) != null && (client2 = playerView2.getClient()) != null && (eventHub = client2.getEventHub()) != null) {
            eventHub.getVideoSizeChanged().observe(owner, new AObjectS159S0100000_21(searchLiveCoreOld, 194));
            eventHub.getSeiUpdate().observe(owner, new AObjectS159S0100000_21(searchLiveCoreOld, 195));
            eventHub.getPlayComplete().observe(owner, new AObjectS159S0100000_21(searchLiveCoreOld, 196));
            eventHub.getFirstFrame().observe(owner, new AObjectS159S0100000_21(searchLiveCoreOld, 197));
            eventHub.getStopped().observe(owner, new AObjectS159S0100000_21(searchLiveCoreOld, 198));
            eventHub.getPlaying().observe(owner, new AObjectS159S0100000_21(searchLiveCoreOld, 199));
        }
        SearchLiveCoreOld searchLiveCoreOld2 = (SearchLiveCoreOld) aLambdaS494S0200000_21.l1;
        searchLiveCoreOld2.LJ();
        ILiveService liveService = TTLiveService.getLiveService();
        IMessageManager searchPreviewMessageManager = null;
        Context context = null;
        long roomId2 = 0;
        if (liveService != null) {
            Room room = searchLiveCoreOld2.D;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            View view = searchLiveCoreOld2.a;
            if (view != null) {
                context = view.getContext();
            }
            searchPreviewMessageManager = liveService.getSearchPreviewMessageManager(roomId, context, new HashMap());
        }
        searchLiveCoreOld2.n = searchPreviewMessageManager;
        if (searchPreviewMessageManager != null) {
            searchPreviewMessageManager.addMessageListener(MessageType.ROOM_STATS.getWsMethod(), searchLiveCoreOld2.o);
            IMessageManager iMessageManager = searchLiveCoreOld2.n;
            if (iMessageManager != null) {
                iMessageManager.startMessage();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init and start message manager,roomId is ");
            Room room2 = searchLiveCoreOld2.D;
            if (room2 != null) {
                roomId2 = room2.getRoomId();
            }
            sb.append(roomId2);
            StringBuilderCache.release(sb);
        }
        InterfaceC909240Zex interfaceC909240Zex2 = ((SearchLiveCoreOld) aLambdaS494S0200000_21.l1).f9429t;
        if (interfaceC909240Zex2 != null && (playerView = interfaceC909240Zex2.getPlayerView()) != null && (client = playerView.getClient()) != null) {
            Room room3 = (Room) aLambdaS494S0200000_21.l0;
            SearchLiveCoreOld searchLiveCoreOld3 = (SearchLiveCoreOld) aLambdaS494S0200000_21.l1;
            if (room3.isPaidRoom() && (iPaidLivePresenter = searchLiveCoreOld3.u) != null) {
                iPaidLivePresenter.LJFF(client, Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        String searchSource;
        Object next;
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0Z65 c0z65 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f;
        if (c0z65 != null) {
            c0z65.LIZ();
        }
        C0Z65 c0z652 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f;
        if (c0z652 != null) {
            c0z652.c(it);
        }
        Iterator<T> it2 = ((C0ZHL) aLambdaS494S0200000_21.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            searchSource = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof C0Z6C) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z6C)) {
            next = null;
        }
        C0Z6C c0z6c = (C0Z6C) next;
        if (c0z6c != null) {
            String strLJ = C897930Z4i.LJ((C0ZHL) aLambdaS494S0200000_21.l0);
            SearchResultParam searchResultParamLJIIIZ = C897930Z4i.LJIIIZ((C0ZHL) aLambdaS494S0200000_21.l0);
            if (searchResultParamLJIIIZ != null) {
                searchSource = searchResultParamLJIIIZ.getSearchSource();
            }
            c0z6c.LJJJIL(it, new C898760Z7n(strLJ, searchSource, C897930Z4i.LJIIJ((C0ZHL) aLambdaS494S0200000_21.l0), C897930Z4i.LJIIIIZZ((C0ZHL) aLambdaS494S0200000_21.l0), 16));
        }
        C0Z65 c0z653 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f;
        if (c0z653 != null) {
            c0z653.n(it);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$46(kotlin.jvm.internal.ALambdaS494S0200000_21 r4, java.lang.Object r5) {
        /*
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r5 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r5
            java.lang.String r0 = "answerStruct"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r5.getBusinessDataItem()
            r1 = 0
            if (r0 == 0) goto Lb3
            java.lang.Object r2 = r0.getData()
        L12:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r2 = (com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData) r2
        L18:
            r3 = 1
            if (r2 == 0) goto L62
            boolean r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJIIL(r2)
            if (r0 != r3) goto L62
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder) r0
            java.lang.String r2 = r5.getId()
            if (r2 != 0) goto L55
            r0.getClass()
            r2 = r1
        L2f:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L62
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule) r0
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule r0 = r0.f
            if (r0 == 0) goto L52
            X.0Z6o r0 = r0.K0()
            if (r0 == 0) goto L52
            com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper r0 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJIIIIZZ(r0)
            if (r0 == 0) goto L52
            com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1 r0 = r0.LIZ(r5)
            r0.remove()
        L52:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L55:
            kotlin.Lazy r0 = r0.y
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r2 = r0.get(r2)
            goto L2f
        L62:
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r5.getBusinessDataItem()
            if (r0 == 0) goto Lae
            java.lang.Object r2 = r0.getData()
        L6c:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r2 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r2
        L72:
            if (r2 == 0) goto L8d
            java.lang.String r0 = r2.getCardTypeName()
            boolean r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJIIIZ(r0)
            if (r0 != r3) goto L8d
        L7e:
            kotlin.jvm.internal.ALambdaS905S0100000_21 r2 = new kotlin.jvm.internal.ALambdaS905S0100000_21
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule r1 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule) r1
            r0 = 159(0x9f, float:2.23E-43)
            r2.<init>(r1, r0)
            X.C893150Yu6.LIZ(r5, r2)
            goto L52
        L8d:
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r5.getBusinessDataItem()
            if (r0 == 0) goto L97
            java.lang.Object r1 = r0.getData()
        L97:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r1 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r1
            if (r1 == 0) goto L52
            java.lang.String r1 = r1.getCardTypeName()
            java.lang.String r0 = "ai_chat_super_agent_entrance"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != r3) goto L52
            goto L7e
        Lac:
            r2 = r1
            goto L72
        Lae:
            r2 = r1
            goto L6c
        Lb0:
            r2 = r1
            goto L18
        Lb3:
            r2 = r1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS494S0200000_21.invoke$46(kotlin.jvm.internal.ALambdaS494S0200000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        boolean z;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = (ArrayList) aLambdaS494S0200000_21.l0;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Iterator it2 = ((ArrayList) aLambdaS494S0200000_21.l0).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                BusinessDataItem businessDataItem = (BusinessDataItem) next;
                if (Intrinsics.areEqual(businessDataItem.getDataId(), it.getDataId())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dataItem found, dataId: ");
                    sb.append(it.getDataId());
                    CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
                    it.setBusinessDataItem(businessDataItem);
                    break;
                }
            }
        }
        ArrayList arrayList2 = (ArrayList) aLambdaS494S0200000_21.l1;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it3 = ((ArrayList) aLambdaS494S0200000_21.l1).iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next2 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                RenderInfoItem renderInfoItem = (RenderInfoItem) next2;
                if (Intrinsics.areEqual(renderInfoItem.LIZIZ(), it.getRenderId())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("renderInfo found, renderId: ");
                    sb2.append(it.getRenderId());
                    CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2));
                    it.setRenderInfoItem(renderInfoItem);
                    break;
                }
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS494S0200000_21 aLambdaS494S0200000_21, Object obj) {
        int multiMod;
        FeedModel feedModel;
        FeedModel feedModel2;
        FeedModel data;
        C898510Z6o c898510Z6o;
        BusinessConfig businessConfig;
        Map<String, FeedStructModel> extraFreshStruct;
        FeedStructModel feedStructModel;
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6o2;
        InterfaceC898080Z4x flatListHelper;
        C898510Z6o c898510Z6o3;
        BusinessConfig businessConfig2;
        FeedModel data2 = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(data2, "data");
        boolean z = data2 instanceof C898510Z6o;
        Object obj2 = null;
        if (z && (c898510Z6o3 = (C898510Z6o) data2) != null && (businessConfig2 = c898510Z6o3.c) != null) {
            multiMod = businessConfig2.getMultiMod();
        } else {
            multiMod = 0;
        }
        CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) aLambdaS494S0200000_21.l1;
        if (multiMod == cachalotFeedViewModule.r) {
            feedModel = cachalotFeedViewModule.s;
            feedModel2 = cachalotFeedViewModule.f9510t;
        } else {
            C0Z8C.LIZ("CachalotFeedViewModule_multiModeChanged", "");
            CachalotFeedViewModule cachalotFeedViewModule2 = (CachalotFeedViewModule) aLambdaS494S0200000_21.l1;
            feedModel = cachalotFeedViewModule2.f9510t;
            feedModel2 = cachalotFeedViewModule2.s;
        }
        if (feedModel != null && (flatListHelper = feedModel.getFlatListHelper()) != null) {
            flatListHelper.LIZIZ(data2);
        }
        if (feedModel2 != null) {
            CachalotFeedViewModule cachalotFeedViewModule3 = (CachalotFeedViewModule) aLambdaS494S0200000_21.l1;
            if (z && (c898510Z6o = (C898510Z6o) data2) != null && (businessConfig = c898510Z6o.c) != null && (extraFreshStruct = businessConfig.getExtraFreshStruct()) != null && (feedStructModel = extraFreshStruct.get("second_layout")) != null) {
                ConcurrentHashSet<String> concurrentHashSet = C0Z8C.LIZ;
                String simpleName = cachalotFeedViewModule3.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                C0Z8C.LIZ("CachalotFeedViewModule_handleSecordLayout", simpleName);
                C898510Z6o c898510Z6o4 = (C898510Z6o) data2;
                FeedModel feedModelCopy = c898510Z6o4.copy();
                if ((feedModelCopy instanceof C898510Z6o) && (c898510Z6o2 = (C898510Z6o) feedModelCopy) != null) {
                    c898510Z6o2.a = c898510Z6o4.a;
                }
                feedModelCopy.setStruct(feedStructModel);
                C0Z65 c0z65 = cachalotFeedViewModule3.f;
                if (c0z65 != null) {
                    c0z65.V(feedModelCopy);
                }
                C0ZHL c0zhlB0 = cachalotFeedViewModule3.B0();
                if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC894640YwV) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC894640YwV) {
                        obj2 = next;
                    }
                    InterfaceC894640YwV interfaceC894640YwV = (InterfaceC894640YwV) obj2;
                    if (interfaceC894640YwV != null) {
                        interfaceC894640YwV.Y(feedModelCopy);
                    }
                }
                feedModel2.getFlatListHelper().LIZIZ(feedModelCopy);
            }
        }
        C0Z65 c0z652 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f;
        if (c0z652 != null && (data = c0z652.getData()) != null) {
            ((Function1) aLambdaS494S0200000_21.l0).invoke(data);
        }
        FeedModel feedModel3 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).s;
        if (feedModel3 != null) {
            ((Function1) aLambdaS494S0200000_21.l0).invoke(feedModel3);
        }
        FeedModel feedModel4 = ((CachalotFeedViewModule) aLambdaS494S0200000_21.l1).f9510t;
        if (feedModel4 != null) {
            ((Function1) aLambdaS494S0200000_21.l0).invoke(feedModel4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x027e A[Catch: all -> 0x02b4, TryCatch #0 {all -> 0x02b4, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x001c, B:9:0x0024, B:11:0x0028, B:12:0x002e, B:14:0x0041, B:16:0x0049, B:18:0x004d, B:20:0x0055, B:21:0x0057, B:26:0x0062, B:28:0x006a, B:30:0x0072, B:32:0x0076, B:34:0x007e, B:35:0x0080, B:37:0x0084, B:39:0x00a1, B:41:0x00a9, B:43:0x00ad, B:45:0x00b3, B:46:0x00b7, B:48:0x00c7, B:50:0x00cf, B:52:0x00d3, B:53:0x00d7, B:55:0x00e5, B:57:0x00ed, B:62:0x00f8, B:64:0x00fc, B:66:0x0104, B:68:0x010c, B:69:0x010e, B:71:0x0112, B:72:0x0114, B:74:0x0125, B:76:0x012d, B:78:0x0133, B:79:0x0135, B:81:0x0145, B:83:0x014d, B:85:0x0153, B:86:0x0155, B:92:0x0166, B:94:0x0176, B:96:0x0182, B:97:0x0188, B:99:0x0192, B:100:0x0198, B:102:0x01a2, B:103:0x01a8, B:105:0x01b3, B:106:0x01b9, B:108:0x01c8, B:109:0x01ce, B:111:0x01d8, B:112:0x01de, B:114:0x01e8, B:115:0x01ee, B:117:0x01f8, B:118:0x01fe, B:120:0x020b, B:121:0x0215, B:131:0x022f, B:133:0x0236, B:135:0x023c, B:137:0x0244, B:139:0x024c, B:141:0x0250, B:142:0x0254, B:144:0x025a, B:146:0x0262, B:148:0x026a, B:150:0x0272, B:151:0x0278, B:153:0x027e, B:155:0x029b, B:157:0x02a3, B:159:0x02a7, B:160:0x02ad), top: B:165:0x0002 }] */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.0YeH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$23(kotlin.jvm.internal.ALambdaS494S0200000_21 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS494S0200000_21.invoke$23(kotlin.jvm.internal.ALambdaS494S0200000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(FeedStructModel feedStructModel, AbsSearchIntermediateCachalotCard absSearchIntermediateCachalotCard, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedStructModel;
        this.l1 = absSearchIntermediateCachalotCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C0ZHL c0zhl, SearchFastSlowSlideMonitor searchFastSlowSlideMonitor, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zhl;
        this.l1 = searchFastSlowSlideMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(NodeEditTransaction nodeEditTransaction, SearchAiLoadHistoryModule searchAiLoadHistoryModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = nodeEditTransaction;
        this.l1 = searchAiLoadHistoryModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(LinkedHashMap linkedHashMap, LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap2, SearchAiLoadHistoryModule searchAiLoadHistoryModule) {
        super(1);
        this.$t = searchAiLoadHistoryModule;
        this.l0 = linkedHashMap;
        this.l1 = linkedHashMap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(C0Y9L c0y9l, C875420YFt c875420YFt, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y9l;
        this.l1 = c875420YFt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS494S0200000_21(DynamicCardContext dynamicCardContext, GenericCardLayoutProvider genericCardLayoutProvider, int i) {
        super(1);
        this.$t = i;
        this.l0 = dynamicCardContext;
        this.l1 = genericCardLayoutProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(GuideSearchWord guideSearchWord, GuideSearchWord guideSearchWord2, SearchBaseCommodityFragment<D> searchBaseCommodityFragment) {
        super(1);
        this.$t = searchBaseCommodityFragment;
        this.l0 = guideSearchWord;
        this.l1 = guideSearchWord2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS494S0200000_21(LinkedHashMap linkedHashMap, LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap2, C0ZHL c0zhl) {
        super(1);
        this.$t = c0zhl;
        this.l0 = linkedHashMap;
        this.l1 = linkedHashMap2;
    }
}
