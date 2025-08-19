package kotlin.jvm.internal;

import X.AbstractC893690Yuy;
import X.C0OC6;
import X.C0W41;
import X.C0Y4M;
import X.C0Y4R;
import X.C0Y4Z;
import X.C0Y7D;
import X.C0Y7E;
import X.C0Y7G;
import X.C0Y7H;
import X.C0Y7K;
import X.C0Y7O;
import X.C0Y7P;
import X.C0Y7U;
import X.C0Y8E;
import X.C0Y8L;
import X.C0Y8U;
import X.C0Y9B;
import X.C0Y9G;
import X.C0Y9H;
import X.C0Y9L;
import X.C0YB1;
import X.C0YBY;
import X.C0YC6;
import X.C0YCE;
import X.C0YD0;
import X.C0YDN;
import X.C0YG4;
import X.C0YHR;
import X.C0YOT;
import X.C0YWY;
import X.C0YYE;
import X.C0Z1H;
import X.C0Z1J;
import X.C0Z4V;
import X.C0Z65;
import X.C0Z8S;
import X.C0ZAP;
import X.C0ZAQ;
import X.C0ZB2;
import X.C0ZC7;
import X.C0ZDU;
import X.C0ZER;
import X.C0ZF3;
import X.C0ZG8;
import X.C0ZGV;
import X.C0ZHL;
import X.C1102804Cx;
import X.C1170560gSR;
import X.C1171180gTR;
import X.C1176290gbg;
import X.C1181120gjT;
import X.C1181130gjU;
import X.C1183260gmv;
import X.C1183890gnw;
import X.C1192580h1x;
import X.C1196090h7c;
import X.C1197400h9j;
import X.C1205140hMD;
import X.C1214790hbm;
import X.C1311720k87;
import X.C1516500pSP;
import X.C1660070tBy;
import X.C1682790tmc;
import X.C1690690tzM;
import X.C19818112Zc;
import X.C1CVL;
import X.C20140813kZ;
import X.C20202313uU;
import X.C21400218iD;
import X.C405220Fnx;
import X.C408010FsS;
import X.C798550VEc;
import X.C860660Xin;
import X.C861330Xjs;
import X.C862710Xm6;
import X.C865370XqO;
import X.C865460XqX;
import X.C865600Xql;
import X.C865800Xr5;
import X.C867670Xu6;
import X.C870490Xye;
import X.C873300Y7p;
import X.C873800Y9n;
import X.C874120YAt;
import X.C875420YFt;
import X.C876030YIc;
import X.C877570YOa;
import X.C881520YbL;
import X.C881940Yc1;
import X.C881980Yc5;
import X.C883090Yds;
import X.C883110Ydu;
import X.C883120Ydv;
import X.C883510YeY;
import X.C884340Yft;
import X.C884810Yge;
import X.C885070Yh4;
import X.C885090Yh6;
import X.C885100Yh7;
import X.C885140YhB;
import X.C885200YhH;
import X.C885260YhN;
import X.C885310YhS;
import X.C885510Yhm;
import X.C886260Yiz;
import X.C887910Yle;
import X.C888630Ymo;
import X.C888640Ymp;
import X.C890170YpI;
import X.C891640Yrf;
import X.C892190YsY;
import X.C893310YuM;
import X.C893960YvP;
import X.C894320Yvz;
import X.C895480Yxr;
import X.C896980Z0r;
import X.C897600Z3b;
import X.C897930Z4i;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C899440ZAd;
import X.C899760ZBj;
import X.C899770ZBk;
import X.C899820ZBp;
import X.C900380ZDt;
import X.C900400ZDv;
import X.C900420ZDx;
import X.InterfaceC1041550d6M;
import X.InterfaceC1178520gfH;
import X.InterfaceC1203340hJJ;
import X.InterfaceC1203780hK1;
import X.InterfaceC1204960hLv;
import X.InterfaceC1205100hM9;
import X.InterfaceC862100Xl7;
import X.InterfaceC870590Xyo;
import X.InterfaceC872110Y3a;
import X.InterfaceC887610YlA;
import X.InterfaceC887880Ylb;
import X.InterfaceC888040Ylr;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import X.InterfaceC899220Z9h;
import X.ViewOnClickListenerC873160Y7b;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchSlidesPhotosPresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter;
import com.ss.android.ugc.aweme.base.module.player.cover.IaaPaidCoverPresenter;
import com.ss.android.ugc.aweme.base.module.player.cover.PaidCoverPresenter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdSingleVideoCard;
import com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.discover.absettings.SearchStaggerRecomShowMomentFixSettings;
import com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment;
import com.ss.android.ugc.aweme.discover.discuss.card.TopicCommentCard;
import com.ss.android.ugc.aweme.discover.discuss.card.TopicCommentCardV1;
import com.ss.android.ugc.aweme.discover.discuss.ui.content.DescPresenter;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.CommonAladdin;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.photo.PhotoAlbumPlayPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchLiveWithCommoditySubCard;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.commercialize.SearchStaggerAdAlbumViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardQuestionnaireModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mob.MobUtilsKt;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CompilationEntranceParam;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchStage;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchState;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsExperiment;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchNestedRefreshLayout;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.autoplay.SearchAutoPlayModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.pad.PagePadHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.DeconstructAutoPlayerManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.GeneralAutoPlayModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.bottombar.SearchMixMultiColumnBottomBarModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.PoiCachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor.ScreenshotMonitorModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.LiveTabMultiColumnAutoPlayModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.VideoTabMultiColumnModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardInsertManagerModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.video.VideoPreloadModule;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveReplayViewHolder;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2;
import com.ss.android.ugc.aweme.discover.ui.live.user.reserve.SearchLiveForcastHolder;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBar;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchAdImmersiveDelegate;
import com.ss.android.ugc.aweme.homepage.tab.container.MFDarkMaskComponent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.player.PlaySpeedMode;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationUpdateAwemePresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemeFastForwardPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.video.ListenAwemePreRenderPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitlePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.MuteSwitchPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.module.MLChannelSmallWindowModule;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowPresenter;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.partshow.helper.SearchPartShowPlayHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.videocover.presenter.VideoPlayButtonPresenter;
import com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowVideoCardHolder;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.SearchMultiColumnTouchHittingArea;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.source.SearchAiDataUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.bottom.SearchAiChatFeedViewBottom;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer.AiDrawerContainerPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalLoadModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.hubble.module.AiDoubleSkeletonCardHideModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiWebViewPrerenderModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiChatFeedViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationStatusViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchLiveShopCardViewHolder;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.media.longvideo.SearchLVAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.longvideov2.SearchLongVideoV2PlayCore;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchSimpleVideoView;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.intermediate.AbsSearchIntermediateCachalotCard;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchTextTimeMobEvent2;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.module.ClickToLoadMoreModule;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicModel;
import com.ss.android.ugc.aweme.search.mute.SearchMutePresenter;
import com.ss.android.ugc.aweme.search.optimize.preload.SearchPreloadOptimize;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.SearchPreloadForecastOptimize;
import com.ss.android.ugc.aweme.search.relatedword.ShowSearchVideoRecommendWordsCoverHelper;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchTestEnv;
import com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter;
import com.ss.android.ugc.aweme.search.view.SearchRecommendWordsCover;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextPageState;
import com.ss.android.ugc.aweme.search.visualsearch.module.VisualDeleteEcomLoadMoreModule;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment;
import com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.xsearch.cityhorizontal.SearchHorizontalViewV2;
import com.ss.android.ugc.aweme.xsearch.commoditylist.ILynxSearchCommodityList$HorizontalStyle;
import com.ss.android.ugc.aweme.xsearch.commoditylist.ILynxSearchCommodityList$ScrollAnchorInfo;
import com.ss.android.ugc.aweme.xsearch.commoditylist.SearchCommodityListForLynx;
import com.ss.android.ugc.aweme.xsearch.horizontal.SearchVideoHorizontalViewHolder;
import com.ss.android.ugc.aweme.xsearch.horizontallist.ILynxSearchHorizontal;
import com.ss.android.ugc.aweme.xsearch.horizontallist.LynxSearchHorizontalCardData;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalForLynx;
import com.ss.android.ugc.aweme.xsearch.longvideo.SearchLongVideoV2ForLynx;
import com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx;
import com.ss.android.ugc.aweme.xsearch.stacklist.ILynxSearchStack;
import com.ss.android.ugc.aweme.xsearch.stacklist.SearchStackForLynx;
import com.ss.android.ugc.aweme.xsearch.stacklist.SearchStackSubHolder;
import com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager;
import com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx;
import com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.api.DetailPageStatus;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.SeriesIcpStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS905S0100000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C862710Xm6 c862710Xm6, int i) {
        super(1);
        this.$t = i;
        this.l0 = c862710Xm6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C865600Xql c865600Xql, int i) {
        super(1);
        this.$t = i;
        this.l0 = c865600Xql;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Y7D c0y7d, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y7d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Y7G c0y7g, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y7g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Y7K c0y7k, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y7k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Y7O c0y7o, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y7o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Y7U c0y7u, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y7u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ViewOnClickListenerC873160Y7b viewOnClickListenerC873160Y7b, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewOnClickListenerC873160Y7b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Y8E c0y8e, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y8e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Y8L c0y8l, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y8l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Y9B c0y9b, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0y9b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C873800Y9n c873800Y9n, int i) {
        super(1);
        this.$t = i;
        this.l0 = c873800Y9n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0YB1 c0yb1, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0yb1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C875420YFt c875420YFt, int i) {
        super(1);
        this.$t = i;
        this.l0 = c875420YFt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0YHR c0yhr, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0yhr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C881940Yc1 c881940Yc1, int i) {
        super(1);
        this.$t = i;
        this.l0 = c881940Yc1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C881980Yc5 c881980Yc5, int i) {
        super(1);
        this.$t = i;
        this.l0 = c881980Yc5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C883110Ydu c883110Ydu, int i) {
        super(1);
        this.$t = i;
        this.l0 = c883110Ydu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C885070Yh4 c885070Yh4, int i) {
        super(1);
        this.$t = i;
        this.l0 = c885070Yh4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C885260YhN c885260YhN, int i) {
        super(1);
        this.$t = i;
        this.l0 = c885260YhN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C885310YhS c885310YhS, int i) {
        super(1);
        this.$t = i;
        this.l0 = c885310YhS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C886260Yiz c886260Yiz, int i) {
        super(1);
        this.$t = i;
        this.l0 = c886260Yiz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C892190YsY c892190YsY, int i) {
        super(1);
        this.$t = i;
        this.l0 = c892190YsY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C893960YvP c893960YvP, int i) {
        super(1);
        this.$t = i;
        this.l0 = c893960YvP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C898510Z6o c898510Z6o, int i) {
        super(1);
        this.$t = i;
        this.l0 = c898510Z6o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0Z8S c0z8s, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0z8s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0ZAP c0zap, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0ZAQ c0zaq, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zaq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0ZB2 c0zb2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zb2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C899760ZBj c899760ZBj, int i) {
        super(1);
        this.$t = i;
        this.l0 = c899760ZBj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C899770ZBk c899770ZBk, int i) {
        super(1);
        this.$t = i;
        this.l0 = c899770ZBk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0ZGV c0zgv, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zgv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C1183890gnw c1183890gnw, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1183890gnw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C1197400h9j c1197400h9j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1197400h9j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(InterfaceC1203340hJJ interfaceC1203340hJJ, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1203340hJJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C1311720k87 c1311720k87, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1311720k87;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C20202313uU c20202313uU, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20202313uU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(RecyclerView.ViewHolder viewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(AnnieXLynxView annieXLynxView, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieXLynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(Response response, int i) {
        super(1);
        this.$t = i;
        this.l0 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS905S0100000_21(CompletionBlock completionBlock, CompletionBlock<C0YDN> completionBlock2) {
        super(1);
        this.$t = completionBlock2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ECAiSearchResultListPresenter eCAiSearchResultListPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCAiSearchResultListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchCardParams searchCardParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchCardParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchSlidesPhotosPresenter searchSlidesPhotosPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchSlidesPhotosPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchVideoPlayerPresenter searchVideoPlayerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchVideoPlayerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(IaaPaidCoverPresenter iaaPaidCoverPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = iaaPaidCoverPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(PaidCoverPresenter paidCoverPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = paidCoverPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAdMixStaggerVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAdSingleVideoCard searchAdSingleVideoCard, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAdSingleVideoCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchMixAdVideoViewHolder searchMixAdVideoViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchMixAdVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(IDetailFeedListener iDetailFeedListener, int i) {
        super(1);
        this.$t = i;
        this.l0 = iDetailFeedListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(VideoViewLocation videoViewLocation, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoViewLocation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAwemeCardViewHolder searchAwemeCardViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAwemeCardViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchGridCommodityFragment searchGridCommodityFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchGridCommodityFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(KiwiBulletFragment kiwiBulletFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = kiwiBulletFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(TopicCommentCard topicCommentCard, int i) {
        super(1);
        this.$t = i;
        this.l0 = topicCommentCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(TopicCommentCardV1 topicCommentCardV1, int i) {
        super(1);
        this.$t = i;
        this.l0 = topicCommentCardV1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(DescPresenter descPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = descPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS905S0100000_21(PhotoAlbumPlayPresenter photoAlbumPlayPresenter, PhotoAlbumPlayPresenter<Object> photoAlbumPlayPresenter2) {
        super(1);
        this.$t = photoAlbumPlayPresenter2;
        this.l0 = photoAlbumPlayPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLiveCore searchLiveCore, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLiveCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLiveCoreOld searchLiveCoreOld, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLiveCoreOld;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(PaidCover paidCover, int i) {
        super(1);
        this.$t = i;
        this.l0 = paidCover;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = accurateQuestionAnswerViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchGameWeakCardViewHolder searchGameWeakCardViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchGameWeakCardViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLiveWithCommoditySubCard searchLiveWithCommoditySubCard, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLiveWithCommoditySubCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchMixVideoViewHolder searchMixVideoViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchMixVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchMixVideoViewHolderExperiment1 searchMixVideoViewHolderExperiment1, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchMixVideoViewHolderExperiment1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchMixVideoViewHolderMusic searchMixVideoViewHolderMusic, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchMixVideoViewHolderMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchStaggerAdAlbumViewHolder searchStaggerAdAlbumViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchStaggerAdAlbumViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(StaggerCardQuestionnaireModule staggerCardQuestionnaireModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = staggerCardQuestionnaireModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(StaggerRecommendWordsBlock staggerRecommendWordsBlock, int i) {
        super(1);
        this.$t = i;
        this.l0 = staggerRecommendWordsBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(CompilationEntranceParam compilationEntranceParam, int i) {
        super(1);
        this.$t = i;
        this.l0 = compilationEntranceParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(GuideSearchWord guideSearchWord, int i) {
        super(1);
        this.$t = i;
        this.l0 = guideSearchWord;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(RelatedSearchWordItem relatedSearchWordItem, int i) {
        super(1);
        this.$t = i;
        this.l0 = relatedSearchWordItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLiveUserStruct searchLiveUserStruct, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLiveUserStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchUser searchUser, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchNestedRefreshLayout searchNestedRefreshLayout, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchNestedRefreshLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS905S0100000_21(SearchCommonCard searchCommonCard, SearchCommonCard<T> searchCommonCard2) {
        super(1);
        this.$t = searchCommonCard2;
        this.l0 = searchCommonCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(CachalotFeedViewModule cachalotFeedViewModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = cachalotFeedViewModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAutoPlayModule searchAutoPlayModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAutoPlayModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(CachalotViewModule cachalotViewModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = cachalotViewModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(PagePadHelper pagePadHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = pagePadHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAmbientModule searchAmbientModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAmbientModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(DeconstructAutoPlayerManager deconstructAutoPlayerManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = deconstructAutoPlayerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(GeneralAutoPlayModule generalAutoPlayModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalAutoPlayModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchMixMultiColumnBottomBarModule searchMixMultiColumnBottomBarModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchMixMultiColumnBottomBarModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(PoiCachalotFeedViewModule poiCachalotFeedViewModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiCachalotFeedViewModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ScreenshotMonitorModule screenshotMonitorModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = screenshotMonitorModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(LiveTabMultiColumnAutoPlayModule liveTabMultiColumnAutoPlayModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveTabMultiColumnAutoPlayModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(MultiColumnModule multiColumnModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiColumnModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(VideoTabMultiColumnModule videoTabMultiColumnModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoTabMultiColumnModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(TopOneCardInsertManagerModule topOneCardInsertManagerModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = topOneCardInsertManagerModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLiveReplayViewHolder searchLiveReplayViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLiveReplayViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLiveViewHolderV2 searchLiveViewHolderV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLiveViewHolderV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLiveForcastHolder searchLiveForcastHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLiveForcastHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(OpenDetailData openDetailData, int i) {
        super(1);
        this.$t = i;
        this.l0 = openDetailData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchWebViewContainer searchWebViewContainer, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchWebViewContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(AwemeRawAd awemeRawAd, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeRawAd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(MusicTimeView musicTimeView, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicTimeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(AmbientBackgroundHelper ambientBackgroundHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = ambientBackgroundHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ScrollHeadBgHelper scrollHeadBgHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = scrollHeadBgHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAdImmersiveDelegate searchAdImmersiveDelegate, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAdImmersiveDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(MFDarkMaskComponent mFDarkMaskComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mFDarkMaskComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(LACompilationUpdateAwemePresenter lACompilationUpdateAwemePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = lACompilationUpdateAwemePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ListenAwemeFastForwardPresenter listenAwemeFastForwardPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = listenAwemeFastForwardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ListenAwemePreRenderPresenter listenAwemePreRenderPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = listenAwemePreRenderPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(OPaymentPreviewVideoProgressPresenter oPaymentPreviewVideoProgressPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = oPaymentPreviewVideoProgressPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(LandscapeSubtitlePresenter landscapeSubtitlePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = landscapeSubtitlePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(MuteSwitchPresenter muteSwitchPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = muteSwitchPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(MLChannelSmallWindowPresenter mLChannelSmallWindowPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = mLChannelSmallWindowPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(VideoPlayButtonPresenter videoPlayButtonPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPlayButtonPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SchoolDetailFlowVideoCardHolder schoolDetailFlowVideoCardHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = schoolDetailFlowVideoCardHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAiChatFeedViewBottom searchAiChatFeedViewBottom, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAiChatFeedViewBottom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(AiDrawerContainerPresenter aiDrawerContainerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = aiDrawerContainerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAiOriginalLoadModule searchAiOriginalLoadModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAiOriginalLoadModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(AiDoubleSkeletonCardHideModule aiDoubleSkeletonCardHideModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = aiDoubleSkeletonCardHideModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAiDynamicModule searchAiDynamicModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAiDynamicModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAiWebViewPrerenderModule searchAiWebViewPrerenderModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAiWebViewPrerenderModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchAiChatFeedViewModule searchAiChatFeedViewModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchAiChatFeedViewModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ConversationStatusViewModule conversationStatusViewModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversationStatusViewModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ECSearchMobParam eCSearchMobParam, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCSearchMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment kiwiBulletFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = kiwiBulletFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ECSearchResultListPresenter eCSearchResultListPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCSearchResultListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ECSearchLiveShopCardViewHolder eCSearchLiveShopCardViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCSearchLiveShopCardViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchPlayerCore searchPlayerCore, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchPlayerCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchVideoDataProvider searchVideoDataProvider, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchVideoDataProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLongVideoV2PlayCore searchLongVideoV2PlayCore, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLongVideoV2PlayCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchSimpleVideoView searchSimpleVideoView, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchSimpleVideoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchVideoMob searchVideoMob, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchVideoMob;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(AbsSearchIntermediateCachalotCard absSearchIntermediateCachalotCard, int i) {
        super(1);
        this.$t = i;
        this.l0 = absSearchIntermediateCachalotCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ItemMobParam itemMobParam, int i) {
        super(1);
        this.$t = i;
        this.l0 = itemMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ClickToLoadMoreModule clickToLoadMoreModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = clickToLoadMoreModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchChooseMusicFragment searchChooseMusicFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchChooseMusicFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchChooseMusicModel searchChooseMusicModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchChooseMusicModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchMutePresenter searchMutePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchMutePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchPreloadOptimize searchPreloadOptimize, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchPreloadOptimize;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchPreloadForecastOptimize searchPreloadForecastOptimize, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchPreloadForecastOptimize;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ShowSearchVideoRecommendWordsCoverHelper showSearchVideoRecommendWordsCoverHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = showSearchVideoRecommendWordsCoverHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoSummaryBottomBtnPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(PhotoSearchResultFragment photoSearchResultFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = photoSearchResultFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(VisualDeleteEcomLoadMoreModule visualDeleteEcomLoadMoreModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = visualDeleteEcomLoadMoreModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(BaseTopicVPContainerFragment baseTopicVPContainerFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseTopicVPContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(TopicDetailHeaderFragment topicDetailHeaderFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = topicDetailHeaderFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchCommodityListForLynx searchCommodityListForLynx, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchCommodityListForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchHorizontalForLynx searchHorizontalForLynx, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchHorizontalForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchLongVideoV2ForLynx searchLongVideoV2ForLynx, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchLongVideoV2ForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchPhotosAlbumForLynx searchPhotosAlbumForLynx, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchPhotosAlbumForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchStackForLynx searchStackForLynx, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchStackForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchStackSubHolder searchStackSubHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchStackSubHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchVideoForLynx searchVideoForLynx, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchVideoForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchVideoComponentFrameLayout searchVideoComponentFrameLayout, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchVideoComponentFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(GeneralFeedContainerCore generalFeedContainerCore, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalFeedContainerCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS905S0100000_21(AbstractCachalotCard abstractCachalotCard, AbstractCachalotCard<Data> abstractCachalotCard2) {
        super(1);
        this.$t = abstractCachalotCard2;
        this.l0 = abstractCachalotCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(FeedStructModel feedStructModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedStructModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(FlatFeedModelToListHelper flatFeedModelToListHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = flatFeedModelToListHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(Object obj, int i) {
        super(1);
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS905S0100000_21(ArrayList arrayList, ArrayList<FeedStructModel> arrayList2) {
        super(1);
        this.$t = arrayList2;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS905S0100000_21(Function0 function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS905S0100000_21(Function1 function1, Function1<? super Bitmap, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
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
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C1176290gbg c1176290gbg, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1176290gbg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).p0(aweme);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((C0YHR) aLambdaS905S0100000_21.l0).LIZJ(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((SearchLiveForcastHolder) aLambdaS905S0100000_21.l0).LIZIZ(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).p0(aweme);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((ListenAwemeFastForwardPresenter) aLambdaS905S0100000_21.l0).d0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((SearchAiWebViewPrerenderModule) aLambdaS905S0100000_21.l0).getClass();
        boolean z = C896980Z0r.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((ECSearchMobParam) aLambdaS905S0100000_21.l0).LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((ECSearchMobParam) aLambdaS905S0100000_21.l0).LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((ECSearchMobParam) aLambdaS905S0100000_21.l0).LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((ECSearchMobParam) aLambdaS905S0100000_21.l0).LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((ECSearchMobParam) aLambdaS905S0100000_21.l0).LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((ECSearchMobParam) aLambdaS905S0100000_21.l0).LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((SearchPlayerCore) aLambdaS905S0100000_21.l0).LJFF((Aweme) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((SearchVideoDataProvider) aLambdaS905S0100000_21.l0).z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((SearchVideoDataProvider) aLambdaS905S0100000_21.l0).y;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((SearchChooseMusicModel) aLambdaS905S0100000_21.l0).dl1((SearchMusicList) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((SearchChooseMusicModel) aLambdaS905S0100000_21.l0).dl1((SearchMusicList) obj, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((C0Y7U) aLambdaS905S0100000_21.l0).q2().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((C0Y7K) aLambdaS905S0100000_21.l0).q2().LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ReadableMap it = (ReadableMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((SearchHorizontalForLynx) aLambdaS905S0100000_21.l0).LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((SearchAwemeCardViewHolder) aLambdaS905S0100000_21.l0).LJIILLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((AwemeRawAd) aLambdaS905S0100000_21.l0).getCreativeIdStr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        return ((C865600Xql) aLambdaS905S0100000_21.l0).Y5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((StaggerCardQuestionnaireModule) aLambdaS905S0100000_21.l0).LJJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((StaggerRecommendWordsBlock) aLambdaS905S0100000_21.l0).LJ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).p0(aweme);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((SearchAutoPlayModule) aLambdaS905S0100000_21.l0).LJIJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((CachalotViewModule) aLambdaS905S0100000_21.l0).LJJIFFI(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        CorrectViewAmbientHelper correctViewAmbientHelper = ((C0ZB2) aLambdaS905S0100000_21.l0).f;
        if (correctViewAmbientHelper != null) {
            correctViewAmbientHelper.LJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(SearchMultiColumnTouchHittingArea searchMultiColumnTouchHittingArea, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchMultiColumnTouchHittingArea;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C0Y4Z.LIZIZ(((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).getAweme()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1183890gnw) aLambdaS905S0100000_21.l0).LIZIZ = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1183890gnw) aLambdaS905S0100000_21.l0).LIZIZ = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchResultParam searchResultParamLJIIIZ;
        String s = (String) obj;
        Intrinsics.checkNotNullParameter(s, "s");
        C0ZHL c0zhlB0 = ((C0ZAQ) aLambdaS905S0100000_21.l0).B0();
        if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
            searchResultParamLJIIIZ.setEnterMethod(s);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchResultParam searchResultParamLJIIIZ;
        String s = (String) obj;
        Intrinsics.checkNotNullParameter(s, "s");
        C0ZHL c0zhlB0 = ((C0ZAQ) aLambdaS905S0100000_21.l0).B0();
        if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
            searchResultParamLJIIIZ.setEnterMethod(s);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchResultParam searchResultParamLJIIIZ;
        String s = (String) obj;
        Intrinsics.checkNotNullParameter(s, "s");
        C0ZHL c0zhlB0 = ((C0ZAP) aLambdaS905S0100000_21.l0).B0();
        if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
            searchResultParamLJIIIZ.setEnterMethod(s);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchResultParam searchResultParamLJIIIZ;
        String s = (String) obj;
        Intrinsics.checkNotNullParameter(s, "s");
        C0ZHL c0zhlB0 = ((C0ZAP) aLambdaS905S0100000_21.l0).B0();
        if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
            searchResultParamLJIIIZ.setEnterMethod(s);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((C899820ZBp) aLambdaS905S0100000_21.l0).LIZ(null, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String groupId;
        Aweme aweme = ((SearchLiveReplayViewHolder) aLambdaS905S0100000_21.l0).k;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String groupId;
        Aweme aweme = ((SearchLiveViewHolderV2) aLambdaS905S0100000_21.l0).k;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        User userInfo;
        String uid;
        SearchLiveUserStruct searchLiveUserStruct = (SearchLiveUserStruct) aLambdaS905S0100000_21.l0;
        if (searchLiveUserStruct == null || (userInfo = searchLiveUserStruct.getUserInfo()) == null || (uid = userInfo.getUid()) == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String strOptString = ((JSONObject) aLambdaS905S0100000_21.l0).optString("search_result_page");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        JSONObject jsonObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
        c1192580h1x.put(jsonObj, PushMessageHelper.ERROR_TYPE, "catch error");
        return c1192580h1x.put(jsonObj, "detailData", c1192580h1x.anyToJsonObject((OpenDetailData) aLambdaS905S0100000_21.l0, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchWebViewContainer searchWebViewContainer = (SearchWebViewContainer) aLambdaS905S0100000_21.l0;
        if (!searchWebViewContainer.s) {
            searchWebViewContainer.f.LIZ("resizeTimeout");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        final String str = (String) obj;
        final MusicTimeView musicTimeView = (MusicTimeView) aLambdaS905S0100000_21.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView$mRunnable$1$run$1$a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                musicTimeView.setText(str);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        View view = (View) obj;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            AmbientBackgroundHelper ambientBackgroundHelper = (AmbientBackgroundHelper) aLambdaS905S0100000_21.l0;
            layoutParams.width = -1;
            layoutParams.height = ambientBackgroundHelper.w;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        View view = (View) obj;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            AmbientBackgroundHelper ambientBackgroundHelper = (AmbientBackgroundHelper) aLambdaS905S0100000_21.l0;
            layoutParams.width = -1;
            layoutParams.height = ambientBackgroundHelper.w;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        View view = (View) obj;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ScrollHeadBgHelper scrollHeadBgHelper = (ScrollHeadBgHelper) aLambdaS905S0100000_21.l0;
            layoutParams.width = -1;
            layoutParams.height = scrollHeadBgHelper.z;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        View view = (View) obj;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ScrollHeadBgHelper scrollHeadBgHelper = (ScrollHeadBgHelper) aLambdaS905S0100000_21.l0;
            layoutParams.width = -1;
            layoutParams.height = scrollHeadBgHelper.z;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme aweme;
        String creativeIdStr;
        SearchImmersiveConfig searchImmersiveConfig = ((SearchAdImmersiveDelegate) aLambdaS905S0100000_21.l0).LIZ;
        if (searchImmersiveConfig != null) {
            aweme = searchImmersiveConfig.getAweme();
        } else {
            aweme = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme aweme;
        String creativeIdStr;
        SearchImmersiveConfig searchImmersiveConfig = ((SearchAdImmersiveDelegate) aLambdaS905S0100000_21.l0).LIZ;
        if (searchImmersiveConfig != null) {
            aweme = searchImmersiveConfig.getAweme();
        } else {
            aweme = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        DetailFeedRouter detailFeedRouter;
        SmartRoute it = (SmartRoute) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof DetailFeedRouter) && (detailFeedRouter = (DetailFeedRouter) it) != null) {
            detailFeedRouter.listener((IDetailFeedListener) aLambdaS905S0100000_21.l0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) obj;
        QUIManager qUIManager = ((MLChannelSmallWindowPresenter) aLambdaS905S0100000_21.l0).h;
        if (qUIManager != null) {
            qUIManager.bind(MLChannelSmallWindowModule.class, mLChannelPlayableCardModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((SchoolDetailFlowVideoCardHolder) aLambdaS905S0100000_21.l0).t2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((SchoolDetailFlowVideoCardHolder) aLambdaS905S0100000_21.l0).t2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Integer num = (Integer) obj;
        SearchMultiColumnTouchHittingArea searchMultiColumnTouchHittingArea = (SearchMultiColumnTouchHittingArea) aLambdaS905S0100000_21.l0;
        Intrinsics.checkNotNull(num);
        searchMultiColumnTouchHittingArea.f11995t = num.intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        InterfaceC1041550d6M interfaceC1041550d6M;
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = (RecyclerView.ViewHolder) aLambdaS905S0100000_21.l0;
        if ((obj2 instanceof InterfaceC1041550d6M) && (interfaceC1041550d6M = (InterfaceC1041550d6M) obj2) != null) {
            interfaceC1041550d6M.D0(new CommentItemViewState(it));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C1196090h7c c1196090h7c;
        if (((Boolean) obj).booleanValue() && (c1196090h7c = ((C0Z8S) aLambdaS905S0100000_21.l0).e) != null) {
            c1196090h7c.reset();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C877570YOa scheduleLazyJob = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(scheduleLazyJob, "$this$scheduleLazyJob");
        scheduleLazyJob.LJIILL((Aweme) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String string;
        SearchAggregateCommodity searchAggregateCommodity = ((ECSearchLiveShopCardViewHolder) aLambdaS905S0100000_21.l0).i;
        if (searchAggregateCommodity == null || (string = Long.valueOf(searchAggregateCommodity.getDocId()).toString()) == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((Boolean) obj).booleanValue();
        SearchLongVideoV2PlayCore searchLongVideoV2PlayCore = (SearchLongVideoV2PlayCore) aLambdaS905S0100000_21.l0;
        HashMap map = new HashMap();
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = searchLongVideoV2PlayCore.getDataProvider().LJIIL;
        if (function2 != null) {
            function2.invoke("previewend", map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIILL((Aweme) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String str;
        SearchVideoDataProvider searchVideoDataProvider = ((SearchVideoMob) aLambdaS905S0100000_21.l0).a;
        if (searchVideoDataProvider == null || (str = searchVideoDataProvider.y) == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        it.LJ((C893960YvP) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDataUpdated((AnnieXLynxView) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onFirstScreen((AnnieXLynxView) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIIZ((AnnieXLynxView) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageUpdate((AnnieXLynxView) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        it.LJFF((C893960YvP) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onViewAttachedToWindow((View) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onViewDetachedFromWindow((View) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onViewDetachedFromWindow((View) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C894320Yvz c894320Yvz;
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof C894320Yvz) || (c894320Yvz = (C894320Yvz) it) == null) {
            return null;
        }
        c894320Yvz.LIZIZ((Response) aLambdaS905S0100000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.v(((AbsSearchIntermediateCachalotCard) aLambdaS905S0100000_21.l0).getModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.LLLLZI(((AbsSearchIntermediateCachalotCard) aLambdaS905S0100000_21.l0).getModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.LLJLLIL(((AbsSearchIntermediateCachalotCard) aLambdaS905S0100000_21.l0).getModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.LLJIJIL(((AbsSearchIntermediateCachalotCard) aLambdaS905S0100000_21.l0).getModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ClickToLoadMoreModule) aLambdaS905S0100000_21.l0).I0();
            ((ClickToLoadMoreModule) aLambdaS905S0100000_21.l0).K0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C867670Xu6 c867670Xu6 = ((SearchAdMixStaggerVideoViewHolder) aLambdaS905S0100000_21.l0).g1;
        if (zBooleanValue) {
            str = "click_like";
        } else {
            str = "click_cancel_like";
        }
        c867670Xu6.LIZLLL(str).post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C1181120gjT.LIZJ("SearchChooseMusicModel", "loadmore list error", (Throwable) obj);
        SearchChooseMusicModel searchChooseMusicModel = (SearchChooseMusicModel) aLambdaS905S0100000_21.l0;
        searchChooseMusicModel.e.LJFF = false;
        searchChooseMusicModel.cl1().setValue(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C0ZGV) aLambdaS905S0100000_21.l0).v2();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        ((SearchPreloadForecastOptimize) aLambdaS905S0100000_21.l0).LJ("asyncBindCard error", e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z = SearchTestEnv.LIZ;
        SearchTestEnv.LIZIZ = zBooleanValue;
        ((Function0) aLambdaS905S0100000_21.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((SearchAdSingleVideoCard) aLambdaS905S0100000_21.l0).j);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C1311720k87) aLambdaS905S0100000_21.l0).T();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) throws JSONException {
        Map<String, C900380ZDt> map = C900400ZDv.LIZ;
        C900400ZDv.LIZIZ(C900420ZDx.LIZIZ(((BaseTopicVPContainerFragment) aLambdaS905S0100000_21.l0).getActivity()), 1).LIZJ((Exception) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((SearchAdSingleVideoCard) aLambdaS905S0100000_21.l0).j);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) throws JSONException {
        Map<String, C900380ZDt> map = C900400ZDv.LIZ;
        C900400ZDv.LIZIZ(C900420ZDx.LIZIZ(((TopicDetailHeaderFragment) aLambdaS905S0100000_21.l0).getActivity()), 0).LIZJ((Exception) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String s = (String) obj;
        Intrinsics.checkNotNullParameter(s, "s");
        Fragment fragment = (Fragment) aLambdaS905S0100000_21.l0;
        if (fragment instanceof C0ZC7) {
            SearchBaseFragment searchBaseFragment = (SearchBaseFragment) fragment;
            searchBaseFragment.getClass();
            searchBaseFragment.h = s;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        final ArrayList arrayList = (ArrayList) obj;
        final C0Y8L c0y8l = (C0Y8L) aLambdaS905S0100000_21.l0;
        c0y8l.g = false;
        ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0Y7T
            public CallbackRunnable _d_p;

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0132  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01c1  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 736
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0Y7T.run():void");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String str = ((ItemMobParam) aLambdaS905S0100000_21.l0).LJJIIJZLJL.get("search_result_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchMixAdVideoViewHolder searchMixAdVideoViewHolder = (SearchMixAdVideoViewHolder) aLambdaS905S0100000_21.l0;
        CollectHelper collectHelper = searchMixAdVideoViewHolder.H0;
        Aweme aweme = searchMixAdVideoViewHolder.b;
        Intrinsics.checkNotNullExpressionValue(aweme, "access$getMAweme$p$s-1174706219(...)");
        collectHelper.LIZ(aweme, new ALambdaS852S0100000_21((SearchMixAdVideoViewHolder) aLambdaS905S0100000_21.l0, 148));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Y7E c0y7e = ((C0Y7D) aLambdaS905S0100000_21.l0).v;
        if (c0y7e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e = null;
        }
        return c0y7e.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Y9L searchLiveVideoPlayHelper = (C0Y9L) obj;
        Intrinsics.checkNotNullParameter(searchLiveVideoPlayHelper, "$this$searchLiveVideoPlayHelper");
        searchLiveVideoPlayHelper.LIZJ(new ALambdaS852S0100000_21((C0Y9B) aLambdaS905S0100000_21.l0, 1077));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C0Y4Z.LIZIZ(((SearchLongVideoV2ForLynx) aLambdaS905S0100000_21.l0).getMAweme()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Y7P c0y7p = ((ViewOnClickListenerC873160Y7b) aLambdaS905S0100000_21.l0).l;
        if (c0y7p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7p = null;
        }
        return c0y7p.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Y7P c0y7p = ((C0Y7O) aLambdaS905S0100000_21.l0).z;
        if (c0y7p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7p = null;
        }
        return c0y7p.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SlidesPhotosView slidesPhotosView;
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = ((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0).e;
        if (searchSlidesPhotosAlbum == null || (slidesPhotosView = searchSlidesPhotosAlbum.LIZLLL) == null) {
            return null;
        }
        return Integer.valueOf(slidesPhotosView.hashCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C1660070tBy c1660070tBy = ((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0).f;
        if (c1660070tBy != null) {
            return c1660070tBy.LJII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String str;
        SearchVideoDataProvider dataProvider = ((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0).getDataProvider();
        if (dataProvider == null || (str = dataProvider.z) == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C0Y4Z.LIZIZ(((SearchVideoForLynx) aLambdaS905S0100000_21.l0).getMAweme()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((Boolean) obj).booleanValue();
        ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).LJIILLIIL("previewendIaa", new HashMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedModel feedModel = ((GeneralFeedContainerCore) aLambdaS905S0100000_21.l0).s;
        if (feedModel != null) {
            feedModel.merge(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((GeneralFeedContainerCore) aLambdaS905S0100000_21.l0).LIZ();
        ((GeneralFeedContainerCore) aLambdaS905S0100000_21.l0).n(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((GeneralFeedContainerCore) aLambdaS905S0100000_21.l0).D(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.v(((AbstractCachalotCard) aLambdaS905S0100000_21.l0).getModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.LLLLZI(((AbstractCachalotCard) aLambdaS905S0100000_21.l0).getModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.LLJLLIL(((AbstractCachalotCard) aLambdaS905S0100000_21.l0).getModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z1J c0z1j = (C0Z1J) obj;
        if (c0z1j != null) {
            c0z1j.LLJIJIL(((AbstractCachalotCard) aLambdaS905S0100000_21.l0).getModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ICachalotDowngrade iCachalotDowngrade = C0Z1H.LIZ;
        C0Z1H.LIZIZ((C0ZER) aLambdaS905S0100000_21.l0, 201, 1, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            return Integer.valueOf(((SearchGridCommodityFragment) aLambdaS905S0100000_21.l0).OW().LLZIL(aweme));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SlidesPhotosView slidesPhotosView;
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = ((SearchSlidesPhotosPresenter) aLambdaS905S0100000_21.l0).i;
        if (searchSlidesPhotosAlbum == null || (slidesPhotosView = searchSlidesPhotosAlbum.LIZLLL) == null) {
            return null;
        }
        return Integer.valueOf(slidesPhotosView.hashCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0YG4.LJIIIZ(((C875420YFt) aLambdaS905S0100000_21.l0).k, "othershow", "product_detail", ((Number) obj).intValue() + 1, 0L, 224);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0YG4.LJIIIZ(((C875420YFt) aLambdaS905S0100000_21.l0).k, "othershow_fail", "product_detail", ((Number) obj).intValue() + 1, 0L, 224);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = C888640Ymp.LIZ((FragmentActivity) aLambdaS905S0100000_21.l0).c;
        if (str == null) {
            str = "";
        }
        it.put("recommend_word_session_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String shopId;
        EcomInfo eComInfo = ((SearchUser) aLambdaS905S0100000_21.l0).getEComInfo();
        if (eComInfo == null || (shopId = eComInfo.getShopId()) == null) {
            return "";
        }
        return shopId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String shopId;
        EcomInfo eComInfo = ((SearchUser) aLambdaS905S0100000_21.l0).getEComInfo();
        if (eComInfo == null || (shopId = eComInfo.getShopId()) == null) {
            return "";
        }
        return shopId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C860660Xin c860660XinN0 = ((SearchSlidesPhotosPresenter) aLambdaS905S0100000_21.l0).n0();
        if (c860660XinN0 != null) {
            c860660XinN0.f.setValue(Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0YCE c0yce;
        QModel qModel = (QModel) obj;
        if ((qModel instanceof C0YCE) && (c0yce = (C0YCE) qModel) != null) {
            ((C873800Y9n) aLambdaS905S0100000_21.l0).d = c0yce.f;
        } else {
            ((C873800Y9n) aLambdaS905S0100000_21.l0).d = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C1660070tBy c1660070tBy = ((PhotoAlbumPlayPresenter) aLambdaS905S0100000_21.l0).e;
        if (c1660070tBy != null) {
            return c1660070tBy.LJII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C1660070tBy c1660070tBy = ((SearchSlidesPhotosPresenter) aLambdaS905S0100000_21.l0).j;
        if (c1660070tBy != null) {
            return c1660070tBy.LJII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((C899770ZBk) aLambdaS905S0100000_21.l0).setVisibility(8);
            ((C899770ZBk) aLambdaS905S0100000_21.l0).j = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((C899770ZBk) aLambdaS905S0100000_21.l0).setVisibility(8);
            ((C899770ZBk) aLambdaS905S0100000_21.l0).j = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C899770ZBk) aLambdaS905S0100000_21.l0).setVisibility(8);
            ((C899770ZBk) aLambdaS905S0100000_21.l0).j = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((C899760ZBj) aLambdaS905S0100000_21.l0).LIZLLL(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((C899760ZBj) aLambdaS905S0100000_21.l0).LIZLLL(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C899760ZBj) aLambdaS905S0100000_21.l0).LIZLLL(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C860660Xin c860660XinN0 = ((SearchSlidesPhotosPresenter) aLambdaS905S0100000_21.l0).n0();
        if (c860660XinN0 != null) {
            c860660XinN0.f.setValue(Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String docId;
        SearchMixFeed searchMixFeed = ((SearchGameWeakCardViewHolder) aLambdaS905S0100000_21.l0).f9449m;
        if (searchMixFeed == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            searchMixFeed = null;
        }
        CommonAladdin commonAladdin = searchMixFeed.getCommonAladdin();
        if (commonAladdin == null || (docId = commonAladdin.getDocId()) == null) {
            return "";
        }
        return docId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchCommodityAwemeExtra commodity = (SearchCommodityAwemeExtra) obj;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        ((SearchLiveWithCommoditySubCard) aLambdaS905S0100000_21.l0).z2(commodity);
        ((SearchLiveWithCommoditySubCard) aLambdaS905S0100000_21.l0).C2(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SlidesPhotosView slidesPhotosView;
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = ((SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0).k6;
        if (searchSlidesPhotosAlbum == null || (slidesPhotosView = searchSlidesPhotosAlbum.LIZLLL) == null) {
            return null;
        }
        return Integer.valueOf(slidesPhotosView.hashCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C1660070tBy c1660070tBy = ((SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0).l6;
        if (c1660070tBy != null) {
            return c1660070tBy.LJII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SearchMixVideoViewHolderMusic) aLambdaS905S0100000_21.l0).pauseVideo();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C0Y4Z.LIZIZ(((SearchMixVideoViewHolderMusic) aLambdaS905S0100000_21.l0).b));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C867670Xu6 c867670Xu6 = ((SearchStaggerAdAlbumViewHolder) aLambdaS905S0100000_21.l0).u1;
        if (zBooleanValue) {
            str = "click_like";
        } else {
            str = "click_cancel_like";
        }
        c867670Xu6.LIZLLL(str).post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((C885070Yh4) aLambdaS905S0100000_21.l0).LJIJJ.setVisibility(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Integer num = (Integer) obj;
        SearchNestedRefreshLayout searchNestedRefreshLayout = (SearchNestedRefreshLayout) aLambdaS905S0100000_21.l0;
        Intrinsics.checkNotNull(num);
        searchNestedRefreshLayout.a = num.intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Integer num = (Integer) obj;
        PagePadHelper pagePadHelper = (PagePadHelper) aLambdaS905S0100000_21.l0;
        Intrinsics.checkNotNull(num);
        pagePadHelper.LIZIZ(num.intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) ((SearchAmbientModule) aLambdaS905S0100000_21.l0).g.getValue();
        if (interfaceC891850Ys0 != null) {
            return interfaceC891850Ys0.LIZJ(iIntValue);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String fp = (String) obj;
        Intrinsics.checkNotNullParameter(fp, "fp");
        ((Function1) aLambdaS905S0100000_21.l0).invoke(fp);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C888630Ymo.LIZ(it)) {
            ((ArrayList) aLambdaS905S0100000_21.l0).add(it);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Object data;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(data, aLambdaS905S0100000_21.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        LogPbBean logPb;
        SearchMobEvent it = (SearchMobEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Gson gson = C898070Z4w.LIZ;
        C898510Z6o c898510Z6o = (C898510Z6o) aLambdaS905S0100000_21.l0;
        if (c898510Z6o != null) {
            logPb = c898510Z6o.getLogPb();
        } else {
            logPb = null;
        }
        it.LJJLIIIJL(GsonProtectorUtils.toJson(gson, logPb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        boolean z;
        Integer num = (Integer) obj;
        ScreenshotMonitorModule screenshotMonitorModule = (ScreenshotMonitorModule) aLambdaS905S0100000_21.l0;
        if (num != null && num.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        screenshotMonitorModule.e = z;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C897600Z3b c897600Z3b, int i) {
        super(1);
        this.$t = i;
        this.l0 = c897600Z3b;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        JSONObject jsonObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
        c1192580h1x.put(jsonObj, PushMessageHelper.ERROR_TYPE, "catch error");
        return c1192580h1x.put(jsonObj, "detailData", c1192580h1x.anyToJsonObject((OpenDetailData) aLambdaS905S0100000_21.l0, GsonUtil.getGson()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        JSONObject jsonObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
        c1192580h1x.put(jsonObj, PushMessageHelper.ERROR_TYPE, "catch error");
        return c1192580h1x.put(jsonObj, "detailData", c1192580h1x.anyToJsonObject((OpenDetailData) aLambdaS905S0100000_21.l0, GsonUtil.getGson()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        JSONObject jsonObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
        c1192580h1x.put(jsonObj, PushMessageHelper.ERROR_TYPE, "catch error");
        return c1192580h1x.put(jsonObj, "detailData", c1192580h1x.anyToJsonObject((OpenDetailData) aLambdaS905S0100000_21.l0, GsonUtil.getGson()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        JSONObject jsonObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
        c1192580h1x.put(jsonObj, PushMessageHelper.ERROR_TYPE, "catch error");
        return c1192580h1x.put(jsonObj, "detailData", c1192580h1x.anyToJsonObject((OpenDetailData) aLambdaS905S0100000_21.l0, GsonUtil.getGson()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transAsync error. ");
        sb.append(it.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        C1181120gjT.LIZJ("openSearchVideoDetail", strRelease, it);
        CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aLambdaS905S0100000_21.l0, 0, strRelease, null, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Float f = (Float) obj;
        if (f.floatValue() <= 0.0f || f.floatValue() >= 1.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topTabAlpha:");
            sb.append(f);
            Log.i("MFDarkMaskComponent", StringBuilderCache.release(sb));
            ((MFDarkMaskComponent) aLambdaS905S0100000_21.l0).LLIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topTabVisible:");
        sb.append((Boolean) obj);
        Log.i("MFDarkMaskComponent", StringBuilderCache.release(sb));
        ((MFDarkMaskComponent) aLambdaS905S0100000_21.l0).LLIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        float fFloatValue;
        float fFloatValue2 = ((Number) obj).floatValue();
        Float f = (Float) ((LinkedHashMap) ((C20202313uU) aLambdaS905S0100000_21.l0).LJ).get(Float.valueOf(fFloatValue2));
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        PlaySpeedMode.Companion.getClass();
        return C1CVL.LIZIZ(fFloatValue).getTips();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String aid;
        Aweme aweme;
        String str = (String) obj;
        C20140813kZ c20140813kZ = ((ListenAwemePreRenderPresenter) aLambdaS905S0100000_21.l0).b;
        if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            ((ListenAwemePreRenderPresenter) aLambdaS905S0100000_21.l0).d0(5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Aweme aweme;
        if (((Boolean) obj).booleanValue()) {
            LandscapeSubtitlePresenter landscapeSubtitlePresenter = (LandscapeSubtitlePresenter) aLambdaS905S0100000_21.l0;
            LandscapeFeedItem landscapeFeedItem = landscapeSubtitlePresenter.l;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            if (landscapeSubtitlePresenter.LLLILZ(aweme)) {
                ((LandscapeSubtitlePresenter) aLambdaS905S0100000_21.l0).LLLIZZ(true, false);
            }
        } else {
            ((LandscapeSubtitlePresenter) aLambdaS905S0100000_21.l0).LLLIZZ(false, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SmartRoute it = (SmartRoute) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DetailFeedRouter detailFeedRouter = (DetailFeedRouter) it;
        VideoViewLocation videoViewLocation = (VideoViewLocation) aLambdaS905S0100000_21.l0;
        detailFeedRouter.continuePlay(C1690690tzM.LIZJ(), -1L);
        detailFeedRouter.withParam("override_transition", true);
        detailFeedRouter.withParam("video_view_location", videoViewLocation);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        MLChannelPlayableCardModel mLChannelPlayableCardModelLJIIJ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MuteSwitchPresenter muteSwitchPresenter = (MuteSwitchPresenter) aLambdaS905S0100000_21.l0;
        MLChannelPlayableCardModel mLChannelPlayableCardModel = muteSwitchPresenter.f;
        if (mLChannelPlayableCardModel != null) {
            mLChannelPlayableCardModelLJIIJ = MLChannelPlayableCardModel.LJIIJ(mLChannelPlayableCardModel, null, zBooleanValue, false, 0, 29);
        } else {
            mLChannelPlayableCardModelLJIIJ = null;
        }
        muteSwitchPresenter.f = mLChannelPlayableCardModelLJIIJ;
        ((MuteSwitchPresenter) aLambdaS905S0100000_21.l0).Y();
        ((MuteSwitchPresenter) aLambdaS905S0100000_21.l0).Z();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ViewGroup viewGroup = ((VideoPlayButtonPresenter) aLambdaS905S0100000_21.l0).c;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
        } else {
            ViewGroup viewGroup2 = ((VideoPlayButtonPresenter) aLambdaS905S0100000_21.l0).c;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        CopyOnWriteArrayList<FeedStructModel> children;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isLeafNodeNew() && ((children = it.getChildren()) == null || children.isEmpty())) {
            ((ArrayList) aLambdaS905S0100000_21.l0).add(it);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchAiChatFeedViewBottom searchAiChatFeedViewBottom;
        C0Z65 c0z65;
        int bottom;
        int bottom2;
        C0Z65 c0z652;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE) && (c0z65 = (searchAiChatFeedViewBottom = (SearchAiChatFeedViewBottom) aLambdaS905S0100000_21.l0).LIZ) != null) {
            View viewFindViewByPosition = c0z65.findViewByPosition(c0z65.getItemCount() - 1);
            if (viewFindViewByPosition != null) {
                bottom = viewFindViewByPosition.getBottom();
            } else {
                bottom = 0;
            }
            RecyclerView recyclerView = c0z65.getRecyclerView();
            if (recyclerView != null) {
                bottom2 = recyclerView.getBottom();
            } else {
                bottom2 = 0;
            }
            if (bottom != 0 && (c0z652 = searchAiChatFeedViewBottom.LIZ) != null) {
                c0z652.scrollBy(0, bottom - bottom2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        ((AiDrawerContainerPresenter) aLambdaS905S0100000_21.l0).getClass();
        if (!SearchAiFoldAndPadUtils.LIZIZ() && !SearchAiFoldAndPadUtils.LIZJ()) {
            return new MixDynamicCardFactory(document);
        }
        return new C893310YuM(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        boolean zBooleanValue;
        CopyOnWriteArrayList<FeedStructModel> children;
        Object objFirstOrNull;
        C898510Z6o it = (C898510Z6o) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedStructModel struct = it.getStruct();
        if (struct != null && (children = struct.getChildren()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) children)) != null) {
            zBooleanValue = ((Boolean) ((Function1) aLambdaS905S0100000_21.l0).invoke(objFirstOrNull)).booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        AbstractC893690Yuy abstractC893690Yuy;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL = ((InterfaceC1203340hJJ) aLambdaS905S0100000_21.l0).LJIILIIL();
        ICachalotCard iCachalotCardLLZLLIL = null;
        if (interfaceC891850Ys0LJIILIIL != null) {
            iCachalotCardLLZLLIL = interfaceC891850Ys0LJIILIIL.LLZLLIL(it);
        }
        if ((iCachalotCardLLZLLIL instanceof AbstractC893690Yuy) && (abstractC893690Yuy = (AbstractC893690Yuy) iCachalotCardLLZLLIL) != null) {
            abstractC893690Yuy.LJJLIIIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((SearchCommodityAggregateResponse) obj) != null && ((ECSearchResultListPresenter) aLambdaS905S0100000_21.l0).getFragment().getActivity() != null) {
            DmtToast.makeNeutralToast(((ECSearchResultListPresenter) aLambdaS905S0100000_21.l0).getFragment().getActivity(), ((ECSearchResultListPresenter) aLambdaS905S0100000_21.l0).getFragment().getString(R.string.__res_0x7f1179ab)).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        long currentPosition;
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IPlayerManager iPlayerManager = ((SearchSimpleVideoView) aLambdaS905S0100000_21.l0).getMDataProvider().r;
        if (iPlayerManager != null) {
            currentPosition = iPlayerManager.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        it.LJJIZ((int) currentPosition);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C1181120gjT.LIZJ("SearchChooseMusicModel", "refresh list error", (Throwable) obj);
        SearchChooseMusicModel searchChooseMusicModel = (SearchChooseMusicModel) aLambdaS905S0100000_21.l0;
        C0ZG8 c0zg8 = searchChooseMusicModel.e;
        c0zg8.LJFF = false;
        c0zg8.LJIIIZ = false;
        searchChooseMusicModel.cl1().setValue(0);
        ((SearchChooseMusicModel) aLambdaS905S0100000_21.l0).cl1().setValue(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int i;
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        ((SearchMutePresenter) aLambdaS905S0100000_21.l0).getClass();
        if (SearchMutePresenter.LIZ()) {
            i = R.drawable.__res_0x7f082edf;
        } else {
            i = R.drawable.__res_0x7f082ee4;
        }
        imageView.setImageResource(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String strValueOf;
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        ((SearchPreloadOptimize) aLambdaS905S0100000_21.l0).LJ("bindCard error", e);
        C891640Yrf c891640Yrf = ((SearchPreloadOptimize) aLambdaS905S0100000_21.l0).LJ;
        if (c891640Yrf != null && (strValueOf = String.valueOf(e.hashCode())) != null) {
            c891640Yrf.LIZIZ.add(strValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int i;
        C884810Yge c884810Yge = (C884810Yge) obj;
        int iLJIIZILJ = ((C0YBY) ((ShowSearchVideoRecommendWordsCoverHelper) aLambdaS905S0100000_21.l0).LIZIZ).LJIIZILJ();
        if (c884810Yge != null && (i = c884810Yge.LIZ) == iLJIIZILJ) {
            if (i == iLJIIZILJ) {
                ((ShowSearchVideoRecommendWordsCoverHelper) aLambdaS905S0100000_21.l0).LIZIZ();
            }
        } else {
            SearchRecommendWordsCover searchRecommendWordsCover = ((ShowSearchVideoRecommendWordsCoverHelper) aLambdaS905S0100000_21.l0).LIZJ;
            if (searchRecommendWordsCover != null) {
                searchRecommendWordsCover.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter = (VideoSummaryBottomBtnPresenter) aLambdaS905S0100000_21.l0;
        Runnable runnable = videoSummaryBottomBtnPresenter.r;
        Integer numValueOf = null;
        videoSummaryBottomBtnPresenter.r = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onFirstFrame] onFirstFrameRunnable:");
        if (runnable != null) {
            numValueOf = Integer.valueOf(runnable.hashCode());
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(it);
        C1181120gjT.LIZ("VideoSummaryBottomBtnPr", StringBuilderCache.release(sb));
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        final ArrayList arrayList = (ArrayList) obj;
        final SearchCommodityListForLynx searchCommodityListForLynx = (SearchCommodityListForLynx) aLambdaS905S0100000_21.l0;
        searchCommodityListForLynx.getClass();
        if (searchCommodityListForLynx.b && searchCommodityListForLynx.c && searchCommodityListForLynx.d) {
            C885100Yh7 c885100Yh7 = searchCommodityListForLynx.e;
            Intrinsics.checkNotNull(arrayList);
            c885100Yh7.t2(arrayList);
        } else {
            ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0Yhd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C885100Yh7 c885100Yh72 = searchCommodityListForLynx.e;
                    ArrayList<C885200YhH> arrayList2 = arrayList;
                    Intrinsics.checkNotNull(arrayList2);
                    c885100Yh72.t2(arrayList2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ILynxSearchCommodityList$ScrollAnchorInfo info = (ILynxSearchCommodityList$ScrollAnchorInfo) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        C881940Yc1 c881940Yc1 = (C881940Yc1) aLambdaS905S0100000_21.l0;
        c881940Yc1.getClass();
        Integer index = info.getIndex();
        if (index != null) {
            int iIntValue = index.intValue();
            RecyclerView.LayoutManager layoutManager = c881940Yc1.a.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPosition(iIntValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        final ArrayList arrayList = (ArrayList) obj;
        final C0Y8E c0y8e = (C0Y8E) aLambdaS905S0100000_21.l0;
        c0y8e.getClass();
        if (c0y8e.c && c0y8e.d) {
            SearchVideoHorizontalViewHolder searchVideoHorizontalViewHolder = c0y8e.a;
            Intrinsics.checkNotNull(arrayList);
            searchVideoHorizontalViewHolder.t2(arrayList);
        } else {
            ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0Y8F
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchVideoHorizontalViewHolder searchVideoHorizontalViewHolder2 = c0y8e.a;
                    ArrayList<Aweme> arrayList2 = arrayList;
                    Intrinsics.checkNotNull(arrayList2);
                    searchVideoHorizontalViewHolder2.t2(arrayList2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ILynxSearchHorizontal.ActiveArea it = (ILynxSearchHorizontal.ActiveArea) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C885310YhS c885310YhS = (C885310YhS) aLambdaS905S0100000_21.l0;
        C881520YbL c881520YbL = c885310YhS.o;
        if (c881520YbL != null) {
            c881520YbL.LJJI(it.getX(), it.getY(), it.getWidth(), it.getHeight());
        }
        c885310YhS.p = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        final ArrayList arrayList = (ArrayList) obj;
        final SearchHorizontalForLynx searchHorizontalForLynx = (SearchHorizontalForLynx) aLambdaS905S0100000_21.l0;
        searchHorizontalForLynx.d = true;
        if (searchHorizontalForLynx.b && searchHorizontalForLynx.c) {
            C885090Yh6 c885090Yh6 = searchHorizontalForLynx.f;
            Intrinsics.checkNotNull(arrayList);
            c885090Yh6.t2(arrayList);
        } else {
            ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0Yhg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C885090Yh6 c885090Yh62 = searchHorizontalForLynx.f;
                    ArrayList<C885200YhH> arrayList2 = arrayList;
                    Intrinsics.checkNotNull(arrayList2);
                    c885090Yh62.t2(arrayList2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchAlbumParams searchAlbumParams;
        int iIntValue = ((Number) obj).intValue();
        SearchMixAdVideoViewHolder searchMixAdVideoViewHolder = (SearchMixAdVideoViewHolder) aLambdaS905S0100000_21.l0;
        searchMixAdVideoViewHolder.t6 = iIntValue + 1;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(searchMixAdVideoViewHolder.b);
        if (awemeRawAdLIZIZ != null && (searchAlbumParams = awemeRawAdLIZIZ.searchAlbumParams) != null) {
            searchAlbumParams.setSearchAlbumImageClickStyle(0);
        }
        ((SearchMixAdVideoViewHolder) aLambdaS905S0100000_21.l0).I3();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        RenderType renderType;
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        C0Y4M dataProvider = ((SearchLongVideoV2ForLynx) aLambdaS905S0100000_21.l0).getDataProvider();
        if (dataProvider == null || (renderType = dataProvider.LJIIJJI) == null) {
            renderType = RenderType.FIT_CROP;
        }
        generalConfig.LJI = renderType;
        Lazy lazy = SearchPartShowPlayHelper.LIZ;
        ISimPlayer iSimPlayerLIZIZ = SearchPartShowPlayHelper.LIZIZ(((SearchLongVideoV2ForLynx) aLambdaS905S0100000_21.l0).getContext());
        if (C1170560gSR.LIZIZ(((SearchLongVideoV2ForLynx) aLambdaS905S0100000_21.l0).getContext()) && iSimPlayerLIZIZ != null) {
            generalConfig.LJFF = iSimPlayerLIZIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Y4M c0y4m;
        C0Y4R c0y4r;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((SearchLongVideoV2ForLynx) aLambdaS905S0100000_21.l0).LIZ("previewend", new HashMap());
        if (zBooleanValue && (c0y4m = ((SearchLongVideoV2ForLynx) aLambdaS905S0100000_21.l0).b) != null && (c0y4r = c0y4m.LJ) != null) {
            c0y4r.LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Y7H c0y7h = ((C0Y7G) aLambdaS905S0100000_21.l0).z;
        if (c0y7h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7h = null;
        }
        String str = c0y7h.LIZ.LJJIIJZLJL.get("search_result_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String aid;
        String str;
        SearchVideoDataProvider dataProvider = ((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0).getDataProvider();
        if (dataProvider == null || (str = dataProvider.y) == null) {
            Aweme mAweme = ((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0).getMAweme();
            if (mAweme == null || (aid = mAweme.getAid()) == null) {
                return "";
            }
            return aid;
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        final ArrayList arrayList = (ArrayList) obj;
        final SearchStackForLynx searchStackForLynx = (SearchStackForLynx) aLambdaS905S0100000_21.l0;
        searchStackForLynx.getClass();
        if (searchStackForLynx.b && searchStackForLynx.c && searchStackForLynx.d) {
            C885140YhB c885140YhB = searchStackForLynx.e;
            Intrinsics.checkNotNull(arrayList);
            c885140YhB.t2(arrayList);
        } else {
            ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0Yhn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C885140YhB c885140YhB2 = searchStackForLynx.e;
                    ArrayList<C885200YhH> arrayList2 = arrayList;
                    Intrinsics.checkNotNull(arrayList2);
                    c885140YhB2.t2(arrayList2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ILynxSearchStack.ScrollAnchorInfo info = (ILynxSearchStack.ScrollAnchorInfo) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        C885260YhN c885260YhN = (C885260YhN) aLambdaS905S0100000_21.l0;
        c885260YhN.getClass();
        Integer index = info.getIndex();
        if (index != null) {
            int iIntValue = index.intValue();
            RecyclerView.LayoutManager layoutManager = c885260YhN.a.getLayoutManager();
            if ((layoutManager instanceof StackCardLayoutManager) && layoutManager != null) {
                layoutManager.scrollToPosition(iIntValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).LJIILLIIL("previewend", new HashMap());
        if (zBooleanValue) {
            ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).LJIJJ();
        }
        SeriesFilingsHolder seriesFilingsHolder = ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).R;
        if (seriesFilingsHolder != null) {
            seriesFilingsHolder.LIZ("previewEnd");
            seriesFilingsHolder.LIZLLL = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) throws JSONException {
        boolean z;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(((SearchVideoComponentFrameLayout) aLambdaS905S0100000_21.l0).e);
        it.put("aweme_index", ((SearchVideoComponentFrameLayout) aLambdaS905S0100000_21.l0).d);
        it.put("element_session_id", ((SearchVideoComponentFrameLayout) aLambdaS905S0100000_21.l0).e);
        if (c0yd0LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        it.put("has_lynx_data", z);
        return c0yd0LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        boolean z;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        Object first = pair.getFirst();
        SearchResultParam searchResultParam = (SearchResultParam) pair.getSecond();
        if (Intrinsics.areEqual(first, ((SearchGridCommodityFragment) aLambdaS905S0100000_21.l0).getTabType())) {
            ((SearchGridCommodityFragment) aLambdaS905S0100000_21.l0).uu(searchResultParam, null);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((SearchCommodityAggregateResponse) obj) != null && ((SearchGridCommodityFragment) aLambdaS905S0100000_21.l0).getActivity() != null) {
            DmtToast.makeNeutralToast(((SearchGridCommodityFragment) aLambdaS905S0100000_21.l0).getActivity(), ((SearchGridCommodityFragment) aLambdaS905S0100000_21.l0).getString(R.string.__res_0x7f1179ab)).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS905S0100000_21.l0).getId();
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        it.put("recommend_word_session_id", C1171180gTR.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = ((GuideSearchWord) aLambdaS905S0100000_21.l0).getId();
        if (id == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        it.put("recommend_word_session_id", C1171180gTR.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        DcmInfo dcmInfo;
        String buttonType = (String) obj;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        ItemMobParam itemMobParam = ((TopicCommentCard) aLambdaS905S0100000_21.l0).g.c;
        if (itemMobParam != null) {
            dcmInfo = itemMobParam.LJJZZIII;
        } else {
            dcmInfo = null;
        }
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParam);
        MobUtilsKt.LIZ(searchResultClickMobEvent, itemMobParam);
        searchResultClickMobEvent.LJJIJ(dcmInfo, false);
        searchResultClickMobEvent.LJZI(buttonType);
        searchResultClickMobEvent.post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        DcmInfo dcmInfo;
        long jLongValue = ((Number) obj).longValue();
        ItemMobParam itemMobParam = ((TopicCommentCard) aLambdaS905S0100000_21.l0).g.c;
        if (itemMobParam != null) {
            dcmInfo = itemMobParam.LJJZZIII;
        } else {
            dcmInfo = null;
        }
        SearchTextTimeMobEvent2 searchTextTimeMobEvent2 = new SearchTextTimeMobEvent2(itemMobParam);
        MobUtilsKt.LIZ(searchTextTimeMobEvent2, itemMobParam);
        searchTextTimeMobEvent2.LJJIJ(dcmInfo, false);
        searchTextTimeMobEvent2.LJJJLIIL(jLongValue);
        return searchTextTimeMobEvent2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        DcmInfo dcmInfo;
        String buttonType = (String) obj;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        ItemMobParam itemMobParam = ((TopicCommentCardV1) aLambdaS905S0100000_21.l0).A.c;
        if (itemMobParam != null) {
            dcmInfo = itemMobParam.LJJZZIII;
        } else {
            dcmInfo = null;
        }
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParam);
        MobUtilsKt.LIZ(searchResultClickMobEvent, itemMobParam);
        searchResultClickMobEvent.LJJIJ(dcmInfo, false);
        searchResultClickMobEvent.LJZI(buttonType);
        searchResultClickMobEvent.post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        DcmInfo dcmInfo;
        long jLongValue = ((Number) obj).longValue();
        ItemMobParam itemMobParam = ((TopicCommentCardV1) aLambdaS905S0100000_21.l0).A.c;
        if (itemMobParam != null) {
            dcmInfo = itemMobParam.LJJZZIII;
        } else {
            dcmInfo = null;
        }
        SearchTextTimeMobEvent2 searchTextTimeMobEvent2 = new SearchTextTimeMobEvent2(itemMobParam);
        MobUtilsKt.LIZ(searchTextTimeMobEvent2, itemMobParam);
        searchTextTimeMobEvent2.LJJIJ(dcmInfo, false);
        searchTextTimeMobEvent2.LJJJLIIL(jLongValue);
        return searchTextTimeMobEvent2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        UiInfo uiInfoLIZLLL;
        Integer numLJFF;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        int iIntValue = 0;
        if (renderInfoItem != null && (uiInfoLIZLLL = renderInfoItem.LIZLLL()) != null && (numLJFF = uiInfoLIZLLL.LJFF()) != null && numLJFF.intValue() == 1) {
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS905S0100000_21.l0;
            Integer indexInFlatList = it.getIndexInFlatList();
            if (indexInFlatList != null) {
                iIntValue = indexInFlatList.intValue();
            }
            intRef.element = iIntValue;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0YCE c0yce;
        QModel qModel = (QModel) obj;
        if ((qModel instanceof C0YCE) && (c0yce = (C0YCE) qModel) != null) {
            ((DescPresenter) aLambdaS905S0100000_21.l0).e = new ALambdaS890S0100000_6(c0yce, 677);
            ((DescPresenter) aLambdaS905S0100000_21.l0).f = c0yce.f;
        } else {
            DescPresenter descPresenter = (DescPresenter) aLambdaS905S0100000_21.l0;
            descPresenter.e = null;
            descPresenter.f = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Number) obj).intValue() == 1) {
            SearchLiveCore searchLiveCore = (SearchLiveCore) aLambdaS905S0100000_21.l0;
            if (!searchLiveCore.f9426m) {
                searchLiveCore.LJJIJ(false);
            }
        } else {
            SearchLiveCore searchLiveCore2 = (SearchLiveCore) aLambdaS905S0100000_21.l0;
            if (searchLiveCore2.f9426m) {
                searchLiveCore2.LJIILLIIL(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Number) obj).intValue() == 1) {
            SearchLiveCoreOld searchLiveCoreOld = (SearchLiveCoreOld) aLambdaS905S0100000_21.l0;
            if (!searchLiveCoreOld.l) {
                searchLiveCoreOld.LJII();
            }
        } else {
            SearchLiveCoreOld searchLiveCoreOld2 = (SearchLiveCoreOld) aLambdaS905S0100000_21.l0;
            if (searchLiveCoreOld2.l) {
                searchLiveCoreOld2.LIZJ(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        SearchProgressBar searchProgressBar = ((SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0).o6;
        if (searchProgressBar != null) {
            searchProgressBar.LIZLLL(iIntValue, !r0.S5(), true);
        }
        SearchMixVideoViewHolder searchMixVideoViewHolder = (SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0;
        searchMixVideoViewHolder.b.photosCurPos = iIntValue;
        C861330Xjs c861330Xjs = searchMixVideoViewHolder.W6;
        if (c861330Xjs != null) {
            c861330Xjs.LIZJ(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        SearchProgressBar searchProgressBar = ((SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0).o6;
        if (searchProgressBar != null) {
            searchProgressBar.LIZLLL(iIntValue, !r0.S5(), true);
        }
        SearchMixVideoViewHolder searchMixVideoViewHolder = (SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0;
        searchMixVideoViewHolder.b.photosCurPos = iIntValue;
        C861330Xjs c861330Xjs = searchMixVideoViewHolder.W6;
        if (c861330Xjs != null) {
            c861330Xjs.LIZJ(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String aid;
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchSwipeBackViewModel searchSwipeBackViewModelY5 = ((SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0).Y5();
        if (searchSwipeBackViewModelY5 != null) {
            Aweme aweme = ((SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0).b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            searchSwipeBackViewModelY5.f = aid;
        }
        SearchSwipeBackViewModel searchSwipeBackViewModelY52 = ((SearchMixVideoViewHolder) aLambdaS905S0100000_21.l0).Y5();
        if (searchSwipeBackViewModelY52 != null) {
            ((LiveData) searchSwipeBackViewModelY52.b.getValue()).setValue(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SearchMixVideoViewHolderMusic) aLambdaS905S0100000_21.l0).pauseVideo();
        }
        SeriesFilingsHolder seriesFilingsHolder = ((SearchMixVideoViewHolderMusic) aLambdaS905S0100000_21.l0).Q7;
        if (seriesFilingsHolder != null) {
            seriesFilingsHolder.LIZ("previewEnd");
            seriesFilingsHolder.LIZLLL = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            StaggerRecommendWordsBlock staggerRecommendWordsBlock = (StaggerRecommendWordsBlock) aLambdaS905S0100000_21.l0;
            staggerRecommendWordsBlock.getClass();
            staggerRecommendWordsBlock.LJIIJ(TrendingSource.CLICK_VIDEO_BACK);
            if (SearchStaggerRecomShowMomentFixSettings.LIZ()) {
                ((StaggerRecommendWordsBlock) aLambdaS905S0100000_21.l0).LIZIZ.Oo0();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Function1 function1;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && (function1 = (Function1) aLambdaS905S0100000_21.l0) != null) {
            Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), bitmap.isMutable());
            Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
            function1.invoke(bitmapCopy);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ((C883510YeY) obj).getClass();
        C1176290gbg c1176290gbg = (C1176290gbg) aLambdaS905S0100000_21.l0;
        if (c1176290gbg.LIZIZ.getContext() instanceof FragmentActivity) {
            Context context = c1176290gbg.LIZIZ.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) ViewModelProviders.of((FragmentActivity) context).get(MusicPlayHelper.class);
            if (musicPlayHelper != null) {
                musicPlayHelper.sl1();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Object obj2;
        Object next;
        int iIntValue = ((Number) obj).intValue();
        Iterator<T> it = ((C0ZHL) aLambdaS905S0100000_21.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            obj2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof VideoPreloadModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof VideoPreloadModule) {
            obj2 = next;
        }
        VideoPreloadModule videoPreloadModule = (VideoPreloadModule) obj2;
        if (videoPreloadModule != null) {
            videoPreloadModule.P0(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        boolean z;
        if (((VisualTextPageState) obj) == VisualTextPageState.RESULT) {
            z = true;
            SearchScrollStateManager searchScrollStateManager = ((DeconstructAutoPlayerManager) aLambdaS905S0100000_21.l0).e;
            if (searchScrollStateManager != null) {
                searchScrollStateManager.LJIJ();
            }
        } else {
            z = false;
            MusicPlayHelper musicPlayHelper = ((DeconstructAutoPlayerManager) aLambdaS905S0100000_21.l0).q;
            if (musicPlayHelper != null) {
                musicPlayHelper.sl1();
            }
            ((DeconstructAutoPlayerManager) aLambdaS905S0100000_21.l0).pauseVideo();
        }
        ((DeconstructAutoPlayerManager) aLambdaS905S0100000_21.l0).LJIILIIL(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        QLiveData<Boolean> qLiveData;
        SearchVideoPlayer searchVideoPlayer;
        if (((Boolean) obj).booleanValue() && (searchVideoPlayer = ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).p) != null) {
            searchVideoPlayer.LJFF();
        }
        C865370XqO c865370XqOU = ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.K) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            SearchMixMultiColumnBottomBarModule searchMixMultiColumnBottomBarModule = (SearchMixMultiColumnBottomBarModule) aLambdaS905S0100000_21.l0;
            searchMixMultiColumnBottomBarModule.f.clear();
            searchMixMultiColumnBottomBarModule.g = false;
            searchMixMultiColumnBottomBarModule.h = false;
            InterfaceC899220Z9h interfaceC899220Z9h = searchMixMultiColumnBottomBarModule.d;
            if (interfaceC899220Z9h != null) {
                interfaceC899220Z9h.onDetach();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C899820ZBp c899820ZBp, int i) {
        super(1);
        this.$t = i;
        this.l0 = c899820ZBp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int i;
        String aid;
        String aid2;
        List<Aweme> awemeList;
        Aweme aweme;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1183260gmv c1183260gmv = ((ECAiSearchResultListPresenter) aLambdaS905S0100000_21.l0).b;
        if (c1183260gmv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv = null;
        }
        List<SearchAggregateCommodity> items = c1183260gmv.getItems();
        if (items != null) {
            i = 0;
            for (SearchAggregateCommodity searchAggregateCommodity : items) {
                Aweme aweme2 = searchAggregateCommodity.getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, it.getAid())) {
                    break;
                }
                Integer resultType = searchAggregateCommodity.getResultType();
                if (resultType != null && resultType.intValue() == 99) {
                    SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity.getDynamicPatch();
                    if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0)) != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (TextUtils.equals(aid2, it.getAid())) {
                        break;
                    }
                }
                i++;
            }
            i = -1;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Integer numValueOf;
        String str;
        String str2;
        Map<String, String> map;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        long jLongValue = ((Number) obj).longValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performMob:  rank=");
        SearchCardParams searchCardParams = (SearchCardParams) aLambdaS905S0100000_21.l0;
        String str3 = null;
        if (searchCardParams != null && (interfaceC862100Xl7 = searchCardParams.a) != null) {
            numValueOf = Integer.valueOf(interfaceC862100Xl7.getDisplayPosition());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        ItemMobParam itemMobParamLIZJ = ((SearchCardParams) aLambdaS905S0100000_21.l0).LIZJ();
        SearchTextTimeMobEvent2 searchTextTimeMobEvent2 = new SearchTextTimeMobEvent2(itemMobParamLIZJ);
        searchTextTimeMobEvent2.LJJLIIJ(Integer.valueOf(((SearchCardParams) aLambdaS905S0100000_21.l0).a.getDisplayPosition()));
        searchTextTimeMobEvent2.LJJIJIIJI("general_search");
        searchTextTimeMobEvent2.LJJJLIIL(jLongValue);
        if (itemMobParamLIZJ != null) {
            str = itemMobParamLIZJ.LJIIL;
        } else {
            str = null;
        }
        searchTextTimeMobEvent2.LJJLL(str);
        if (itemMobParamLIZJ != null && (map = itemMobParamLIZJ.LJJJIL) != null) {
            str2 = (String) ((LinkedHashMap) map).get("search_result_id");
        } else {
            str2 = null;
        }
        searchTextTimeMobEvent2.LJLI(str2);
        if (itemMobParamLIZJ != null) {
            str3 = itemMobParamLIZJ.LJFF;
        }
        searchTextTimeMobEvent2.LJJZ(str3);
        searchTextTimeMobEvent2.LJZ("aweme_image");
        return searchTextTimeMobEvent2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C865460XqX c865460XqX = (C865460XqX) ((IaaPaidCoverPresenter) aLambdaS905S0100000_21.l0).getQContext().vmOfManager(C865460XqX.class);
        Integer numValueOf = null;
        if (c865460XqX != null) {
            mutableLiveData = c865460XqX.b;
        } else {
            mutableLiveData = null;
        }
        String str = ((IaaPaidCoverPresenter) aLambdaS905S0100000_21.l0).i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onChanged][previewEndLv] previewEndLv:");
        if (mutableLiveData != null) {
            numValueOf = Integer.valueOf(mutableLiveData.hashCode());
        }
        sb.append(numValueOf);
        sb.append(" blockPlay:");
        sb.append(zBooleanValue);
        sb.append(' ');
        IaaPaidCoverPresenter iaaPaidCoverPresenter = (IaaPaidCoverPresenter) aLambdaS905S0100000_21.l0;
        sb.append(iaaPaidCoverPresenter.T(iaaPaidCoverPresenter.getAweme()));
        C1181130gjU.LIZ(str, StringBuilderCache.release(sb));
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.valueOf(zBooleanValue));
        }
        C865370XqO c865370XqOU = ((IaaPaidCoverPresenter) aLambdaS905S0100000_21.l0).U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.L) != null) {
            qLiveData.setValue(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) throws JSONException {
        ((Number) obj).longValue();
        LACompilationUpdateAwemePresenter lACompilationUpdateAwemePresenter = (LACompilationUpdateAwemePresenter) aLambdaS905S0100000_21.l0;
        Iterator<QUIModule> it = lACompilationUpdateAwemePresenter.j.iterator();
        while (it.hasNext()) {
            QUIModule next = it.next();
            C20140813kZ c20140813kZ = lACompilationUpdateAwemePresenter.b;
            if ((c20140813kZ instanceof ListenFeedCompilationItem) && c20140813kZ != null) {
                lACompilationUpdateAwemePresenter.getQContext().getUiManager().unbind(next.getClass());
                lACompilationUpdateAwemePresenter.getQContext().getUiManager().bind(next.getClass(), c20140813kZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Integer numValueOf;
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        int iIntValue = ((Number) obj).intValue();
        ((PaidCoverPresenter) aLambdaS905S0100000_21.l0).getClass();
        C865370XqO c865370XqOU = ((PaidCoverPresenter) aLambdaS905S0100000_21.l0).U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.I) != null) {
            numValueOf = Integer.valueOf(qLiveData2.hashCode());
        } else {
            numValueOf = null;
        }
        String str = ((PaidCoverPresenter) aLambdaS905S0100000_21.l0).a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[playBtnVisibilityCb] playBtnVisibility:");
        sb.append(iIntValue);
        sb.append(" paidIapPlayBtnVisibilityLv:");
        sb.append(numValueOf);
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        C865370XqO c865370XqOU2 = ((PaidCoverPresenter) aLambdaS905S0100000_21.l0).U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.I) != null) {
            qLiveData.setValue(Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        FragmentActivity fragmentActivity;
        MultiColumnViewModel multiColumnViewModel;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        Integer numValueOf;
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (SearchMultiColumnOptV1.LIZ()) {
            if (((C892190YsY) aLambdaS905S0100000_21.l0).LIZIZ != 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        ((C892190YsY) aLambdaS905S0100000_21.l0).getClass();
        if (!(it instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) it) == null || (multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class)) == null || (nextLiveDataFl1 = multiColumnViewModel.fl1()) == null || (value = nextLiveDataFl1.getValue()) == null || (numValueOf = Integer.valueOf(value.LIZ)) == null) {
            return null;
        }
        if (numValueOf.intValue() == 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String nickname;
        Aweme aweme;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchVideoTagPresenter.: do unbind nick=");
        SearchCardParams searchCardParams = ((C862710Xm6) aLambdaS905S0100000_21.l0).h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        C865800Xr5 c865800Xr5 = ((C862710Xm6) aLambdaS905S0100000_21.l0).j;
        if (c865800Xr5 != null && c865800Xr5.LIZ.indexOfChild(c865800Xr5.LJFF) >= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c865800Xr5.LIZ, c865800Xr5.LJFF);
        }
        ((C862710Xm6) aLambdaS905S0100000_21.l0).j = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        RenderInfoItem renderInfoItem;
        InterfaceC1204960hLv interfaceC1204960hLv;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem2 = it.getRenderInfoItem();
        Object data = null;
        if ((renderInfoItem2 == null || renderInfoItem2.LIZLLL() == null) && (renderInfoItem = it.getRenderInfoItem()) != null) {
            renderInfoItem.LJII(new UiInfo());
        }
        SearchAiDataUtil.LIZIZ(it, (C897600Z3b) aLambdaS905S0100000_21.l0);
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        }
        if ((data instanceof InterfaceC1204960hLv) && (interfaceC1204960hLv = (InterfaceC1204960hLv) data) != null) {
            interfaceC1204960hLv.setUseClientStyle(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        UiInfo uiInfoLIZLLL;
        UiInfo uiInfoLIZLLL2;
        boolean z;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        boolean z2 = false;
        if (renderInfoItem != null && (uiInfoLIZLLL2 = renderInfoItem.LIZLLL()) != null) {
            C897600Z3b c897600Z3b = (C897600Z3b) aLambdaS905S0100000_21.l0;
            if (c897600Z3b != null && c897600Z3b.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            uiInfoLIZLLL2.LJIJJLI(!z);
        }
        RenderInfoItem renderInfoItem2 = it.getRenderInfoItem();
        if (renderInfoItem2 != null && (uiInfoLIZLLL = renderInfoItem2.LIZLLL()) != null) {
            C897600Z3b c897600Z3b2 = (C897600Z3b) aLambdaS905S0100000_21.l0;
            if (c897600Z3b2 != null && c897600Z3b2.LIZJ) {
                z2 = true;
            }
            uiInfoLIZLLL.LJIILL(!z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C897600Z3b config;
        Integer leafCount;
        C1205140hMD c1205140hMD;
        InterfaceC1205100hM9 interfaceC1205100hM9LIZIZ;
        FeedStructModel node = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(node, "node");
        if (AnswerUtilsKt.LJII(node)) {
            SearchAiOriginalLoadModule searchAiOriginalLoadModule = (SearchAiOriginalLoadModule) aLambdaS905S0100000_21.l0;
            C0Z4V c0z4v = (C0Z4V) searchAiOriginalLoadModule.e.getValue();
            if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1205100hM9LIZIZ = c1205140hMD.LIZIZ()) != null) {
                config = interfaceC1205100hM9LIZIZ.getConfig();
            } else {
                config = null;
            }
            if (AnswerUtilsKt.LJII(node) && ((config == null || config.LIZ != 0) && (leafCount = node.getLeafCount()) != null && leafCount.intValue() > 1)) {
                node.traverseLeafNode(new ALambdaS244S0300000_21(new Ref.IntRef(), config, searchAiOriginalLoadModule, 11));
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C874120YAt c874120YAt;
        Object obj2;
        Object next;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0ZHL c0zhlB0 = ((SearchAiDynamicModule) aLambdaS905S0100000_21.l0).B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj2 = null;
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof C895480Yxr) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C895480Yxr) {
                obj2 = next;
            }
            C895480Yxr c895480Yxr = (C895480Yxr) obj2;
            if (c895480Yxr != null) {
                c895480Yxr.I0(CollectionsKt__CollectionsJVMKt.listOf(it));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Z65 c0z65;
        FeedStructModel feedStructModel;
        RenderInfoItem renderInfoItem;
        List<FeedStructModel> flatList;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE) && (c0z65 = ((SearchAiChatFeedViewModule) aLambdaS905S0100000_21.l0).f) != null) {
            try {
                FeedModel data = c0z65.getData();
                String cardTypeName = null;
                if (data != null && (flatList = data.getFlatList()) != null) {
                    feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) flatList);
                } else {
                    feedStructModel = null;
                }
                if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
                    cardTypeName = renderInfoItem.getCardTypeName();
                }
                if (Intrinsics.areEqual("douyin_ai_search_extra_panel", cardTypeName)) {
                    c0z65.h(feedStructModel);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.fee36.sea221", "doScrollLastNodeToTop", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C874120YAt c874120YAt;
        Object next;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (AnswerUtilsKt.LJII(it)) {
            C0ZHL c0zhlB0 = ((ConversationLoadHistoryModule) aLambdaS905S0100000_21.l0).B0();
            C897600Z3b config = null;
            if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next instanceof InterfaceC1205100hM9) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC1205100hM9)) {
                    next = null;
                }
                InterfaceC1205100hM9 interfaceC1205100hM9 = (InterfaceC1205100hM9) next;
                if (interfaceC1205100hM9 != null) {
                    config = interfaceC1205100hM9.getConfig();
                }
            }
            SearchAiDataUtil.LIZJ(it, config);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        List<FeedStructModel> flatList;
        C899440ZAd c899440ZAd = (C899440ZAd) obj;
        if (!c899440ZAd.LJ) {
            int i = C884340Yft.LIZ[c899440ZAd.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ((ConversationStatusViewModule) aLambdaS905S0100000_21.l0).reset();
                        }
                    } else {
                        ((ConversationStatusViewModule) aLambdaS905S0100000_21.l0).reset();
                        C898510Z6o c898510Z6o = c899440ZAd.LIZIZ;
                        if (c898510Z6o == null || (flatList = c898510Z6o.getFlatList()) == null || flatList.isEmpty()) {
                            ((ConversationStatusViewModule) aLambdaS905S0100000_21.l0).R0();
                        }
                    }
                } else {
                    ((ConversationStatusViewModule) aLambdaS905S0100000_21.l0).S0();
                }
            } else {
                ((ConversationStatusViewModule) aLambdaS905S0100000_21.l0).showLoading();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007e A[PHI: r0
      0x007e: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v16 java.lang.String) binds: [B:32:0x0077, B:28:0x006e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$166(kotlin.jvm.internal.ALambdaS905S0100000_21 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment r0 = (com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment) r0
            com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r0 = r0.uV()
            X.0hXl r0 = r0.Yk1()
            r4 = 0
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct r0 = r0.LJFF
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = r0.getDynamicPatch()
            if (r0 == 0) goto L7c
            java.util.List r0 = r0.getAwemeList()
            if (r0 == 0) goto L7c
            java.util.Iterator r3 = r0.iterator()
        L25:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r6 == 0) goto L25
            java.lang.String r1 = r6.getAid()
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L25
        L42:
            java.lang.String r1 = ""
            if (r2 == 0) goto L71
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment r0 = (com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment) r0
            com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r0 = r0.uV()
            X.0hXl r0 = r0.Yk1()
            if (r0 == 0) goto L71
            java.lang.String r0 = r0.LIZLLL
            if (r0 == 0) goto L71
            int r0 = r0.length()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment r0 = (com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment) r0
            com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r0 = r0.uV()
            X.0hXl r0 = r0.Yk1()
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.LIZLLL
            if (r0 != 0) goto L7e
        L70:
            return r1
        L71:
            if (r6 == 0) goto L70
            java.lang.String r0 = r6.getAid()
            if (r0 != 0) goto L7e
            return r1
        L7a:
            r2 = r4
            goto L42
        L7c:
            r2 = r4
            goto L42
        L7e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$166(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Pair pair = (Pair) obj;
        if (((Boolean) pair.getFirst()).booleanValue()) {
            RecyclerView recyclerView = ((SearchChooseMusicFragment) aLambdaS905S0100000_21.l0).f;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
            ((SearchChooseMusicFragment) aLambdaS905S0100000_21.l0).c.LJ(true);
            C890170YpI c890170YpI = ((SearchChooseMusicFragment) aLambdaS905S0100000_21.l0).e;
            if (c890170YpI != null) {
                c890170YpI.setData((List) pair.getSecond());
            }
        } else {
            C890170YpI c890170YpI2 = ((SearchChooseMusicFragment) aLambdaS905S0100000_21.l0).e;
            if (c890170YpI2 != null) {
                c890170YpI2.LLLLZI((List) pair.getSecond());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$197(kotlin.jvm.internal.ALambdaS905S0100000_21 r2, java.lang.Object r3) {
        /*
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L3e
            int r0 = r3.intValue()
            if (r0 != 0) goto L18
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            X.0YpI r0 = r0.e
            if (r0 == 0) goto L15
            r0.resetLoadMoreState()
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L2b
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            X.0YpI r0 = r0.e
            if (r0 == 0) goto L15
            r0.LLLLLLLLLL()
            goto L15
        L2b:
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L3e
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            X.0YpI r0 = r0.e
            if (r0 == 0) goto L15
            r0.showLoadMoreLoading()
            goto L15
        L3e:
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            X.0YpI r0 = r0.e
            if (r0 == 0) goto L15
            r0.resetLoadMoreState()
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$197(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String str;
        String str2;
        Map<String, String> map;
        long jLongValue = ((Number) obj).longValue();
        ItemMobParam itemMobParamLIZJ = ((SearchCardParams) aLambdaS905S0100000_21.l0).LIZJ();
        SearchTextTimeMobEvent2 searchTextTimeMobEvent2 = new SearchTextTimeMobEvent2(itemMobParamLIZJ);
        searchTextTimeMobEvent2.LJJLIIJ(Integer.valueOf(((SearchCardParams) aLambdaS905S0100000_21.l0).a.getDisplayPosition()));
        searchTextTimeMobEvent2.LJJIJIIJI("general_search");
        searchTextTimeMobEvent2.LJJJLIIL(jLongValue);
        String str3 = null;
        if (itemMobParamLIZJ != null) {
            str = itemMobParamLIZJ.LJIIL;
        } else {
            str = null;
        }
        searchTextTimeMobEvent2.LJJLL(str);
        if (itemMobParamLIZJ != null && (map = itemMobParamLIZJ.LJJJIL) != null) {
            str2 = (String) ((LinkedHashMap) map).get("search_result_id");
        } else {
            str2 = null;
        }
        searchTextTimeMobEvent2.LJLI(str2);
        if (itemMobParamLIZJ != null) {
            str3 = itemMobParamLIZJ.LJFF;
        }
        searchTextTimeMobEvent2.LJJZ(str3);
        searchTextTimeMobEvent2.LJZ("aweme_image");
        return searchTextTimeMobEvent2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SmartRoute it = (SmartRoute) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = null;
        if ((it instanceof DetailFeedRouter) && it != null) {
            CompilationEntranceParam compilationEntranceParam = (CompilationEntranceParam) aLambdaS905S0100000_21.l0;
            if (compilationEntranceParam.LJIIJJI() != null) {
                it.withParam("override_transition", true);
                it.withParam("video_view_location", compilationEntranceParam.LJIIJJI());
            }
            Aweme awemeLIZIZ = compilationEntranceParam.LIZIZ();
            if (awemeLIZIZ != null) {
                aid = awemeLIZIZ.getAid();
            }
            it.withParam("id", aid);
            it.withParam("photos_position", compilationEntranceParam.LIZLLL());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ReadableMap it = (ReadableMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        ReadableMap map = it.getMap("common_data");
        if (it.hasKey("card_list")) {
            Iterator<Object> it2 = it.getArray("card_list").toArrayList().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof JavaOnlyMap) {
                    JavaOnlyMap javaOnlyMap = (JavaOnlyMap) next;
                    ((SearchCommodityListForLynx) aLambdaS905S0100000_21.l0).LIZLLL(javaOnlyMap);
                    C885200YhH c885200YhH = new C885200YhH((LynxSearchHorizontalCardData) GsonUtil.fromJson(GsonUtil.toJson(javaOnlyMap), LynxSearchHorizontalCardData.class));
                    c885200YhH.LIZIZ = map;
                    arrayList.add(c885200YhH);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C881940Yc1 c881940Yc1;
        Context context;
        ILynxSearchCommodityList$HorizontalStyle it = (ILynxSearchCommodityList$HorizontalStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C881980Yc5 c881980Yc5 = (C881980Yc5) aLambdaS905S0100000_21.l0;
        if (c881980Yc5.LJIIZILJ().getContext() != null) {
            SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = c881980Yc5.LJIJ();
            if ((searchMultiVideoSubHolderLJIJ instanceof C881940Yc1) && (c881940Yc1 = (C881940Yc1) searchMultiVideoSubHolderLJIJ) != null && (context = c881940Yc1.a.getContext()) != null) {
                c881940Yc1.a.setPadding(C1102804Cx.LIZ(context, it.getLeftMargin()), c881940Yc1.a.getPaddingTop(), C1102804Cx.LIZ(context, it.getRightMargin()), c881940Yc1.a.getPaddingBottom());
                if (c881940Yc1.a.getItemDecorationCount() <= 0) {
                    c881940Yc1.a.addItemDecoration((RecyclerView.ItemDecoration) c881940Yc1.o.getValue());
                }
                C0OC6 c0oc6 = (C0OC6) c881940Yc1.o.getValue();
                float itemHorizontalSpace = it.getItemHorizontalSpace();
                float itemVerticalSpace = it.getItemVerticalSpace();
                c0oc6.a = itemHorizontalSpace;
                c0oc6.b = itemVerticalSpace;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ReadableArray it = (ReadableArray) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList<Object> arrayList = it.toArrayList();
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next instanceof JavaOnlyMap) {
                C0Y8E c0y8e = (C0Y8E) aLambdaS905S0100000_21.l0;
                JavaOnlyMap javaOnlyMap = (JavaOnlyMap) next;
                c0y8e.getClass();
                Gson gson = GsonHolder.LIZIZ().getGson();
                c0y8e.LIZIZ(javaOnlyMap);
                Object objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, javaOnlyMap), new TypeToken<Aweme>() { // from class: X.0Y8M
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                arrayList2.add(objFromJson);
            }
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ILynxSearchHorizontal.HorizontalStyle it = (ILynxSearchHorizontal.HorizontalStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C885310YhS c885310YhS = (C885310YhS) aLambdaS905S0100000_21.l0;
        Context context = c885310YhS.a.getContext();
        if (context != null) {
            c885310YhS.a.setPadding(C1102804Cx.LIZ(context, it.getLeftMargin()), c885310YhS.a.getPaddingTop(), C1102804Cx.LIZ(context, it.getRightMargin()), c885310YhS.a.getPaddingBottom());
            if (c885310YhS.a.getItemDecorationCount() <= 0) {
                c885310YhS.a.addItemDecoration((RecyclerView.ItemDecoration) c885310YhS.q.getValue());
            }
            ((C887910Yle) c885310YhS.q.getValue()).a = UIUtils.dip2Px(context, it.getItemSpace());
            c885310YhS.l.LJJIJIL((int) UIUtils.dip2Px(context, it.getPreferItemWidth()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C0Y9G searchLiveAutoPlayScrollStateObserver = (C0Y9G) obj;
        Intrinsics.checkNotNullParameter(searchLiveAutoPlayScrollStateObserver, "$this$searchLiveAutoPlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((C0Y9B) aLambdaS905S0100000_21.l0, 1074);
        searchLiveAutoPlayScrollStateObserver.getClass();
        searchLiveAutoPlayScrollStateObserver.k = aLambdaS852S0100000_21;
        searchLiveAutoPlayScrollStateObserver.p = new ALambdaS852S0100000_21((C0Y9B) aLambdaS905S0100000_21.l0, 1075);
        searchLiveAutoPlayScrollStateObserver.f12091m = new ALambdaS852S0100000_21((C0Y9B) aLambdaS905S0100000_21.l0, 1076);
        searchLiveAutoPlayScrollStateObserver.l = new ALambdaS852S0100000_21((C0Y9B) aLambdaS905S0100000_21.l0, 1078);
        searchLiveAutoPlayScrollStateObserver.o = new ALambdaS852S0100000_21((C0Y9B) aLambdaS905S0100000_21.l0, 1079);
        searchLiveAutoPlayScrollStateObserver.n = new ALambdaS852S0100000_21((C0Y9B) aLambdaS905S0100000_21.l0, 1080);
        ((C0Y9B) aLambdaS905S0100000_21.l0).getDataProvider();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchLVAutoPlayScrollStateObserver searchLVAutoPlayScrollStateObserver = (SearchLVAutoPlayScrollStateObserver) obj;
        Intrinsics.checkNotNullParameter(searchLVAutoPlayScrollStateObserver, "$this$searchLVAutoPlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((C883110Ydu) aLambdaS905S0100000_21.l0, 1088);
        searchLVAutoPlayScrollStateObserver.getClass();
        searchLVAutoPlayScrollStateObserver.f12096m = aLambdaS852S0100000_21;
        C883090Yds c883090Yds = new C883090Yds(((C883110Ydu) aLambdaS905S0100000_21.l0).getCore(), ((C883110Ydu) aLambdaS905S0100000_21.l0).getDataProvider());
        C883120Ydv dataProvider = ((C883110Ydu) aLambdaS905S0100000_21.l0).getDataProvider();
        if (dataProvider != null) {
            dataProvider.LIZLLL = c883090Yds;
        }
        searchLVAutoPlayScrollStateObserver.k = new ALambdaS852S0100000_21(c883090Yds, 1089);
        searchLVAutoPlayScrollStateObserver.l = new ALambdaS852S0100000_21((C883110Ydu) aLambdaS905S0100000_21.l0, 1090);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Object objCreateFailure;
        int iIntValue = ((Number) obj).intValue();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("index", iIntValue + 1);
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.SearchMixAdVideoViewHolder$bindShowCaseLayout$1$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrDefault(...)");
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", AwemeRawAdExtensions.LIZIZ(((SearchMixAdVideoViewHolder) aLambdaS905S0100000_21.l0).b), "othershow", null);
        c19818112ZcLJ.LIZLLL("image", "refer");
        c19818112ZcLJ.LIZLLL(objCreateFailure, "ad_extra_data");
        c19818112ZcLJ.LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ReadableMap it = (ReadableMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        ReadableMap map = it.getMap("common_data");
        if (it.hasKey("card_list")) {
            Iterator<Object> it2 = it.getArray("card_list").toArrayList().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof JavaOnlyMap) {
                    JavaOnlyMap javaOnlyMap = (JavaOnlyMap) next;
                    ((SearchStackForLynx) aLambdaS905S0100000_21.l0).LJ(javaOnlyMap);
                    C885200YhH c885200YhH = new C885200YhH((LynxSearchHorizontalCardData) GsonUtil.fromJson(GsonUtil.toJson(javaOnlyMap), LynxSearchHorizontalCardData.class));
                    c885200YhH.LIZIZ = map;
                    arrayList.add(c885200YhH);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        ILynxSearchStack.HorizontalStyle it = (ILynxSearchStack.HorizontalStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchStackSubHolder searchStackSubHolder = (SearchStackSubHolder) aLambdaS905S0100000_21.l0;
        Context context = searchStackSubHolder.LJIIZILJ().getContext();
        if (context != null) {
            ((C885510Yhm) searchStackSubHolder.v.getValue()).LIZ = UIUtils.dip2Px(context, it.getItemSpace());
            ((C885510Yhm) searchStackSubHolder.v.getValue()).LIZLLL = UIUtils.dip2Px(context, it.getLeftMargin());
            ((C885510Yhm) searchStackSubHolder.v.getValue()).LIZJ = it.getItemScale();
            ((C885510Yhm) searchStackSubHolder.v.getValue()).LJ = UIUtils.dip2Px(context, it.getPreferItemWidth());
            searchStackSubHolder.u = UIUtils.dip2Px(context, it.getPreferItemWidth() + (it.getItemSpace() * 2) + it.getLeftMargin() + it.getBounceViewMargin());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) throws JSONException {
        boolean z;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(((SearchVideoForLynx) aLambdaS905S0100000_21.l0).h);
        it.put("log_extra", ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).getMLogExtra());
        it.put("aweme_index", ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).f13738t);
        it.put("element_session_id", ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).h);
        if (c0yd0LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        it.put("has_lynx_data", z);
        return it.put("old_session_id", ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).g);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String dataId;
        String fp;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String id = it.getId();
        boolean z = false;
        if ((id != null && id.length() != 0 && Intrinsics.areEqual(it.getId(), ((FeedStructModel) aLambdaS905S0100000_21.l0).getId())) || (((dataId = it.getDataId()) != null && dataId.length() != 0 && Intrinsics.areEqual(it.getDataId(), ((FeedStructModel) aLambdaS905S0100000_21.l0).getDataId())) || ((fp = it.getFp()) != null && fp.length() != 0 && Intrinsics.areEqual(it.getFp(), ((FeedStructModel) aLambdaS905S0100000_21.l0).getFp())))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        if (businessDataItem != null) {
            CopyOnWriteArrayList<BusinessDataItem> businessData = ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).a.getBusinessData();
            if (businessData != null) {
                businessData.remove(businessDataItem);
            }
            String dataId = businessDataItem.getDataId();
            if (dataId != null) {
                ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIIZ().remove(dataId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove record from dataMap, dataId: ");
                sb.append(dataId);
                CachalotALog.LJII("FlatFeedModelToListHelper", StringBuilderCache.release(sb), null);
            }
        }
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null) {
            CopyOnWriteArrayList<RenderInfoItem> renderInfo = ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).a.getRenderInfo();
            if (renderInfo != null) {
                renderInfo.remove(renderInfoItem);
            }
            String strLIZIZ = renderInfoItem.LIZIZ();
            if (strLIZIZ != null) {
                ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIJJI().remove(strLIZIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("remove record from renderInfoMap, renderId: ");
                sb2.append(strLIZIZ);
                CachalotALog.LJII("FlatFeedModelToListHelper", StringBuilderCache.release(sb2), null);
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String id;
        Boolean forceUpdateRank;
        Word word;
        String productId;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Word word2 = ((RelatedSearchWordItem) aLambdaS905S0100000_21.l0).getWord();
        String str = "";
        if (word2 == null || (id = word2.getId()) == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        it.put("recommend_word_session_id", C1171180gTR.LIZ());
        Word word3 = ((RelatedSearchWordItem) aLambdaS905S0100000_21.l0).getWord();
        if (word3 != null) {
            forceUpdateRank = word3.getForceUpdateRank();
        } else {
            forceUpdateRank = null;
        }
        if (forceUpdateRank != null && (word = ((RelatedSearchWordItem) aLambdaS905S0100000_21.l0).getWord()) != null && Intrinsics.areEqual(word.getForceUpdateRank(), Boolean.TRUE)) {
            Word word4 = ((RelatedSearchWordItem) aLambdaS905S0100000_21.l0).getWord();
            if (word4 != null && (productId = word4.getProductId()) != null) {
                str = productId;
            }
            it.put("fromProductId", str);
        } else {
            it.put("fromProductId", "");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044 A[PHI: r0
      0x0044: PHI (r0v8 java.lang.String) = (r0v7 java.lang.String), (r0v13 java.lang.String) binds: [B:23:0x003f, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$39(kotlin.jvm.internal.ALambdaS905S0100000_21 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.discover.model.SearchUser r0 = (com.ss.android.ugc.aweme.discover.model.SearchUser) r0
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getLiveInfo()
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L12:
            java.lang.String r1 = ""
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.discover.model.SearchUser r0 = (com.ss.android.ugc.aweme.discover.model.SearchUser) r0
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getLiveInfo()
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto L2e
            java.lang.String r0 = r0.getCreativeIdStr()
            if (r0 != 0) goto L44
        L2e:
            return r1
        L2f:
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.discover.model.SearchUser r0 = (com.ss.android.ugc.aweme.discover.model.SearchUser) r0
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.discover.model.EcomInfo r0 = r0.getEComInfo()
            if (r0 == 0) goto L2e
            java.lang.String r0 = r0.getShopId()
            if (r0 != 0) goto L44
            return r1
        L42:
            r0 = 0
            goto L12
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$39(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007e A[PHI: r0
      0x007e: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v16 java.lang.String) binds: [B:32:0x0077, B:28:0x006e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.ALambdaS905S0100000_21 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment r0 = (com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment) r0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r0 = r0.uV()
            X.0hXm r0 = r0.getKiwiState()
            r4 = 0
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct r0 = r0.LJFF
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = r0.getDynamicPatch()
            if (r0 == 0) goto L7c
            java.util.List r0 = r0.getAwemeList()
            if (r0 == 0) goto L7c
            java.util.Iterator r3 = r0.iterator()
        L25:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r6 == 0) goto L25
            java.lang.String r1 = r6.getAid()
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L25
        L42:
            java.lang.String r1 = ""
            if (r2 == 0) goto L71
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment r0 = (com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment) r0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r0 = r0.uV()
            X.0hXm r0 = r0.getKiwiState()
            if (r0 == 0) goto L71
            java.lang.String r0 = r0.LIZLLL
            if (r0 == 0) goto L71
            int r0 = r0.length()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment r0 = (com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment) r0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r0 = r0.uV()
            X.0hXm r0 = r0.getKiwiState()
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.LIZLLL
            if (r0 != 0) goto L7e
        L70:
            return r1
        L71:
            if (r6 == 0) goto L70
            java.lang.String r0 = r6.getAid()
            if (r0 != 0) goto L7e
            return r1
        L7a:
            r2 = r4
            goto L42
        L7c:
            r2 = r4
            goto L42
        L7e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$40(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        RecomWordFetchState recomWordFetchState = (RecomWordFetchState) obj;
        if (recomWordFetchState != null && recomWordFetchState.LIZJ() == RecomWordFetchStage.TIMING && recomWordFetchState.LIZ() == ((C886260Yiz) aLambdaS905S0100000_21.l0).LIZJ.LJIIZILJ()) {
            C886260Yiz c886260Yiz = (C886260Yiz) aLambdaS905S0100000_21.l0;
            QmiHandler.removeCallbacks2(c886260Yiz.LJ, c886260Yiz.LJFF);
            C886260Yiz c886260Yiz2 = (C886260Yiz) aLambdaS905S0100000_21.l0;
            c886260Yiz2.LIZIZ.f70(c886260Yiz2.LIZJ.LJIIZILJ());
            ((C886260Yiz) aLambdaS905S0100000_21.l0).LIZLLL(TrendingSource.VIDEO_AUTOPLAY);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ItemMobParam itemMobParamLJJJIL = ((SearchMixVideoViewHolderExperiment1) aLambdaS905S0100000_21.l0).LJJJIL();
        SearchTextTimeMobEvent2 searchTextTimeMobEvent2 = new SearchTextTimeMobEvent2(itemMobParamLJJJIL);
        searchTextTimeMobEvent2.LJJLIIJ(Integer.valueOf(((SearchMixVideoViewHolderExperiment1) aLambdaS905S0100000_21.l0).l5()));
        searchTextTimeMobEvent2.LJJIJIIJI("general_search");
        searchTextTimeMobEvent2.LJJJLIIL(jLongValue);
        searchTextTimeMobEvent2.LJJLL(itemMobParamLJJJIL.LJIIL);
        searchTextTimeMobEvent2.LJLI((String) ((LinkedHashMap) itemMobParamLJJJIL.LJJJIL).get("search_result_id"));
        searchTextTimeMobEvent2.LJJZ(itemMobParamLJJJIL.LJFF);
        searchTextTimeMobEvent2.LJZ("aweme_image");
        return searchTextTimeMobEvent2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SeriesIcpStruct seriesIcpStruct;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SeriesStructV2 seriesStructV2;
        Aweme aweme = (Aweme) obj;
        SearchMixVideoViewHolderMusic searchMixVideoViewHolderMusic = (SearchMixVideoViewHolderMusic) aLambdaS905S0100000_21.l0;
        TextView textViewLIZIZ = null;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            seriesIcpStruct = seriesStructV2.seriesIcp;
            if (seriesIcpStruct != null) {
                ViewGroup viewGroup = searchMixVideoViewHolderMusic.n4;
                if (viewGroup != null) {
                    searchMixVideoViewHolderMusic.Q7.getClass();
                    textViewLIZIZ = SeriesFilingsHolder.LIZIZ(viewGroup);
                }
            }
            searchMixVideoViewHolderMusic.Q7.LIZJ(textViewLIZIZ, seriesIcpStruct);
            return Unit.INSTANCE;
        }
        seriesIcpStruct = null;
        ViewGroup viewGroup2 = searchMixVideoViewHolderMusic.n4;
        if (viewGroup2 != null) {
            searchMixVideoViewHolderMusic.Q7.getClass();
            if (SeriesFilingsExperiment.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.xib)) != null) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8);
            }
        }
        searchMixVideoViewHolderMusic.Q7.LIZJ(textViewLIZIZ, seriesIcpStruct);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        QLiveData<Integer> qLiveData;
        IPlayerManager iPlayerManager;
        String s = (String) obj;
        Intrinsics.checkNotNullParameter(s, "s");
        if (Intrinsics.areEqual("on_ear_phone_unplug", s)) {
            SearchVideoPlayer searchVideoPlayer = ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).p;
            boolean z = false;
            if (searchVideoPlayer != null && (iPlayerManager = searchVideoPlayer.LJIIIIZZ) != null && iPlayerManager.isPlaying()) {
                z = true;
            }
            String eventType = null;
            if (z) {
                ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).pauseVideo();
                C865370XqO c865370XqOU = ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).U();
                if (c865370XqOU != null && (qLiveData = c865370XqOU.w) != null) {
                    qLiveData.postValue(2);
                }
                SearchCardParams searchCardParams = ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).h;
                if (searchCardParams != null) {
                    eventType = searchCardParams.getEventType();
                }
                C0YC6.LIZIZ(((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).getAweme(), "play", eventType);
            } else {
                SearchCardParams searchCardParams2 = ((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).h;
                if (searchCardParams2 != null) {
                    eventType = searchCardParams2.getEventType();
                }
                C0YC6.LIZIZ(((SearchVideoPlayerPresenter) aLambdaS905S0100000_21.l0).getAweme(), "pause", eventType);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Object next;
        Object data;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        BusinessDataItem businessDataItem;
        int iIntValue = ((Number) obj).intValue();
        Iterator<T> it = ((SearchCommonCard) aLambdaS905S0100000_21.l0).LJJLL().LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, iIntValue)) != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (!(data instanceof C0YYE)) {
            return null;
        }
        return (C0YYE) data;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$90(kotlin.jvm.internal.ALambdaS905S0100000_21 r3, java.lang.Object r4) {
        /*
            java.lang.Number r4 = (java.lang.Number) r4
            int r2 = r4.intValue()
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1.LIZ()
            r1 = 2
            if (r0 == 0) goto L26
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.GeneralAutoPlayModule r0 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.GeneralAutoPlayModule) r0
            X.0Ya5 r0 = r0.d
            if (r0 == 0) goto L1f
            X.0YfX r0 = r0.f
            if (r0 == 0) goto L1f
            int r0 = r0.LJI(r2)
        L1d:
            if (r0 != r1) goto L4b
        L1f:
            boolean r0 = com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerRefactorFirstExp.LIZ()
            if (r0 != 0) goto L4b
            goto L2f
        L26:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.GeneralAutoPlayModule r0 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.GeneralAutoPlayModule) r0
            int r0 = r0.P0()
            goto L1d
        L2f:
            java.lang.Object r0 = r3.l0     // Catch: java.lang.Exception -> L37
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.GeneralAutoPlayModule r0 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.GeneralAutoPlayModule) r0     // Catch: java.lang.Exception -> L37
            r0.L0(r2)     // Catch: java.lang.Exception -> L37
            goto L4b
        L37:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.autoplay.GeneralAutoPlayModule$onAllModulesAttached$1"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0YaY r2 = X.C881030YaY.LIZ
            java.lang.String r1 = "cachalot"
            r0 = 0
            r2.report(r1, r0, r4)
        L4b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$90(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        SearchResultActivity searchResultActivity;
        String type = (String) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        final PoiCachalotFeedViewModule poiCachalotFeedViewModule = (PoiCachalotFeedViewModule) aLambdaS905S0100000_21.l0;
        poiCachalotFeedViewModule.getClass();
        List<String> listLIZJ = C408010FsS.LIZ.LIZJ();
        if (listLIZJ != null && listLIZJ.contains(type)) {
            poiCachalotFeedViewModule.x = DetailPageStatus.SHOW.getValue();
            C0ZHL c0zhlB0 = poiCachalotFeedViewModule.B0();
            Context context = null;
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            }
            if ((context instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) context) != null) {
                searchResultActivity.LLJJIJIL(new InterfaceC1178520gfH() { // from class: X.0Yuh
                    @Override // X.InterfaceC1178520gfH
                    public final void onWindowFocusChanged(boolean z) {
                        SearchResultActivity searchResultActivity2;
                        if (z) {
                            C0ZHL c0zhlB02 = poiCachalotFeedViewModule.B0();
                            Context context2 = null;
                            if (c0zhlB02 != null) {
                                context2 = c0zhlB02.LIZ;
                            }
                            if ((context2 instanceof SearchResultActivity) && (searchResultActivity2 = (SearchResultActivity) context2) != null) {
                                searchResultActivity2.H0(this);
                            }
                            poiCachalotFeedViewModule.x = DetailPageStatus.HIDE.getValue();
                            PoiCachalotFeedViewModule poiCachalotFeedViewModule2 = poiCachalotFeedViewModule;
                            Iterator<InterfaceC893530Yui> it = poiCachalotFeedViewModule2.y.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ(DetailPageStatus.valueOf(poiCachalotFeedViewModule2.x));
                            }
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C874120YAt c874120YAt;
        Object obj2;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        Pair pair = (Pair) obj;
        C0ZHL c0zhl = (C0ZHL) aLambdaS905S0100000_21.l0;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj2 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj2 = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj2;
            if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ((FeedStructModel) pair.getFirst())) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LJIIIZ((BusinessDataItem) pair.getSecond());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C874120YAt c874120YAt;
        Object obj2;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        Pair pair = (Pair) obj;
        C0ZHL c0zhl = (C0ZHL) aLambdaS905S0100000_21.l0;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj2 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj2 = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj2;
            if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ((FeedStructModel) pair.getFirst())) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LJIIIZ((BusinessDataItem) pair.getSecond());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(ConversationLoadHistoryModule conversationLoadHistoryModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversationLoadHistoryModule;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Object data;
        CopyOnWriteArrayList<FeedStructModel> children;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        FlatFeedModelToListHelper flatFeedModelToListHelperI0;
        GeneralFeedContainerCore generalFeedContainerCore;
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        BusinessDataItem businessDataItem = struct.getBusinessDataItem();
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof SearchMixFeed) {
            SearchMixFeed searchMixFeed = (SearchMixFeed) data;
            C1214790hbm.LIZ.getClass();
            Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
            if (searchMixFeed.getFeedType() == 996 && searchMixFeed.foldableData != null) {
                TopOneCardInsertManagerModule topOneCardInsertManagerModule = (TopOneCardInsertManagerModule) aLambdaS905S0100000_21.l0;
                topOneCardInsertManagerModule.g = struct;
                topOneCardInsertManagerModule.e = true;
                CopyOnWriteArrayList<FeedStructModel> children2 = struct.getChildren();
                if (children2 != null && !children2.isEmpty() && (children = struct.getChildren()) != null) {
                    Iterator<FeedStructModel> it = children.iterator();
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = topOneCardInsertManagerModule.h;
                        if (interfaceC891850Ys0 != null) {
                            interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
                        } else {
                            interfaceC896970Z0qA0 = null;
                        }
                        if ((interfaceC896970Z0qA0 instanceof GeneralFeedContainerCore) && (generalFeedContainerCore = (GeneralFeedContainerCore) interfaceC896970Z0qA0) != null) {
                            Intrinsics.checkNotNull(next);
                            Integer numLLZZJLIL = generalFeedContainerCore.LLZZJLIL(next);
                            if (numLLZZJLIL == null || numLLZZJLIL.intValue() != 0) {
                            }
                        }
                        C898510Z6o c898510Z6oJ0 = topOneCardInsertManagerModule.J0();
                        if (c898510Z6oJ0 != null && (flatFeedModelToListHelperI0 = TopOneCardInsertManagerModule.I0(c898510Z6oJ0)) != null) {
                            Intrinsics.checkNotNull(next);
                            FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = flatFeedModelToListHelperI0.LIZ(next);
                            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
                            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.commit();
                        }
                        if (!topOneCardInsertManagerModule.i.contains(next)) {
                            topOneCardInsertManagerModule.i.add(next);
                        }
                    }
                }
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        RenderInfoItem renderInfoItem;
        UiInfo uiInfoLIZLLL;
        UiInfo uiInfoLIZLLL2;
        UiInfo uiInfoLIZLLL3;
        int i;
        UiInfo uiInfoLIZLLL4;
        UiInfo uiInfoLIZLLL5;
        int iValueOf;
        UiInfo uiInfoLIZLLL6;
        int i2;
        InterfaceC1204960hLv interfaceC1204960hLv;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem2 = it.getRenderInfoItem();
        Object data = null;
        if ((renderInfoItem2 == null || renderInfoItem2.LIZLLL() == null) && (renderInfoItem = it.getRenderInfoItem()) != null) {
            renderInfoItem.LJII(new UiInfo());
        }
        Integer layoutType = it.getLayoutType();
        if (layoutType != null && layoutType.intValue() == 2) {
            SearchAiDataUtil.LIZIZ(it, (C897600Z3b) aLambdaS905S0100000_21.l0);
        } else {
            RenderInfoItem renderInfoItem3 = it.getRenderInfoItem();
            if (renderInfoItem3 != null && (uiInfoLIZLLL6 = renderInfoItem3.LIZLLL()) != null) {
                C897600Z3b c897600Z3b = (C897600Z3b) aLambdaS905S0100000_21.l0;
                if (c897600Z3b != null) {
                    i2 = c897600Z3b.LIZLLL;
                } else {
                    i2 = R.color.__res_0x7f060114;
                }
                uiInfoLIZLLL6.LJIILJJIL(Integer.valueOf(i2));
            }
            RenderInfoItem renderInfoItem4 = it.getRenderInfoItem();
            int i3 = 8;
            if (renderInfoItem4 != null && (uiInfoLIZLLL5 = renderInfoItem4.LIZLLL()) != null) {
                C897600Z3b c897600Z3b2 = (C897600Z3b) aLambdaS905S0100000_21.l0;
                if (c897600Z3b2 != null) {
                    iValueOf = Integer.valueOf(c897600Z3b2.LJFF);
                } else {
                    iValueOf = 8;
                }
                uiInfoLIZLLL5.LJIJ(iValueOf);
            }
            RenderInfoItem renderInfoItem5 = it.getRenderInfoItem();
            if (renderInfoItem5 != null && (uiInfoLIZLLL4 = renderInfoItem5.LIZLLL()) != null) {
                C897600Z3b c897600Z3b3 = (C897600Z3b) aLambdaS905S0100000_21.l0;
                if (c897600Z3b3 != null) {
                    i3 = c897600Z3b3.LJI;
                }
                uiInfoLIZLLL4.LJIIZILJ(Integer.valueOf(i3));
            }
            RenderInfoItem renderInfoItem6 = it.getRenderInfoItem();
            if (renderInfoItem6 != null && (uiInfoLIZLLL3 = renderInfoItem6.LIZLLL()) != null) {
                C897600Z3b c897600Z3b4 = (C897600Z3b) aLambdaS905S0100000_21.l0;
                if (c897600Z3b4 != null) {
                    i = c897600Z3b4.LIZ;
                } else {
                    i = 12;
                }
                uiInfoLIZLLL3.LJIJI(Integer.valueOf(i));
            }
            RenderInfoItem renderInfoItem7 = it.getRenderInfoItem();
            if (renderInfoItem7 != null && (uiInfoLIZLLL2 = renderInfoItem7.LIZLLL()) != null) {
                uiInfoLIZLLL2.LJIJJLI(false);
            }
            RenderInfoItem renderInfoItem8 = it.getRenderInfoItem();
            if (renderInfoItem8 != null && (uiInfoLIZLLL = renderInfoItem8.LIZLLL()) != null) {
                uiInfoLIZLLL.LJIILL(false);
            }
        }
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        }
        if ((data instanceof InterfaceC1204960hLv) && (interfaceC1204960hLv = (InterfaceC1204960hLv) data) != null) {
            interfaceC1204960hLv.setUseClientStyle(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6oH;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        ArrayList arrayList;
        String asString;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C0ZHL c0zhlB0 = ((AiDoubleSkeletonCardHideModule) aLambdaS905S0100000_21.l0).B0();
        Integer numValueOf = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC887880Ylb)) {
                next = null;
            }
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oH)) != null) {
                flatFeedModelToListHelperLJIIIIZZ.i = true;
                List<FeedStructModel> flatList = c898510Z6oH.getFlatList();
                if (flatList != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : flatList) {
                        FeedStructModel feedStructModel = (FeedStructModel) obj2;
                        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null) {
                            asString = jsonElement.getAsString();
                        } else {
                            asString = null;
                        }
                        if (Intrinsics.areEqual(asString, "504403")) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("需要移除的双列骨架屏卡数量：");
                if (arrayList != null) {
                    numValueOf = Integer.valueOf(arrayList.size());
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        flatFeedModelToListHelperLJIIIIZZ.LIZ((FeedStructModel) it2.next()).remove();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$198(kotlin.jvm.internal.ALambdaS905S0100000_21 r3, java.lang.Object r4) {
        /*
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L82
            int r0 = r4.intValue()
            if (r0 != 0) goto L24
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.h
            if (r0 == 0) goto L15
            r0.reset()
        L15:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            androidx.recyclerview.widget.RecyclerView r1 = r0.f
            if (r1 == 0) goto L21
            r0 = 0
            r1.setVisibility(r0)
        L21:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L24:
            r2 = 8
            if (r4 == 0) goto L82
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto L46
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.h
            if (r0 == 0) goto L3a
            r0.showError()
        L3a:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f
            if (r0 == 0) goto L21
            r0.setVisibility(r2)
            goto L21
        L46:
            int r1 = r4.intValue()
            r0 = 1
            if (r1 != r0) goto L64
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.h
            if (r0 == 0) goto L58
            r0.showLoading()
        L58:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f
            if (r0 == 0) goto L21
            r0.setVisibility(r2)
            goto L21
        L64:
            int r1 = r4.intValue()
            r0 = 3
            if (r1 != r0) goto L82
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.h
            if (r0 == 0) goto L76
            r0.showEmpty()
        L76:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f
            if (r0 == 0) goto L21
            r0.setVisibility(r2)
            goto L21
        L82:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment r0 = (com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.h
            if (r0 == 0) goto L21
            r0.reset()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$198(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        InterfaceC888040Ylr interfaceC888040Ylr;
        C874120YAt c874120YAt;
        Object next;
        List<FeedStructModel> listY;
        JsonObject log;
        JsonElement jsonElement;
        String asString;
        C874120YAt c874120YAt2;
        Object next2;
        if (((Boolean) obj).booleanValue()) {
            VisualDeleteEcomLoadMoreModule visualDeleteEcomLoadMoreModule = (VisualDeleteEcomLoadMoreModule) aLambdaS905S0100000_21.l0;
            C0ZHL c0zhlB0 = visualDeleteEcomLoadMoreModule.B0();
            if (c0zhlB0 != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2 == null || (next2 instanceof InterfaceC888040Ylr)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC888040Ylr)) {
                    next2 = null;
                }
                interfaceC888040Ylr = (InterfaceC888040Ylr) next2;
            } else {
                interfaceC888040Ylr = null;
            }
            C0ZHL c0zhlB02 = visualDeleteEcomLoadMoreModule.B0();
            if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next == null || (next instanceof InterfaceC887610YlA)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC887610YlA)) {
                    next = null;
                }
                InterfaceC887610YlA interfaceC887610YlA = (InterfaceC887610YlA) next;
                if (interfaceC887610YlA != null && (listY = interfaceC887610YlA.y(AFLambdaS379S0000000_21.get$arr$(109))) != null) {
                    Iterator<T> it3 = listY.iterator();
                    while (it3.hasNext()) {
                        BusinessDataItem businessDataItem = ((FeedStructModel) it3.next()).getBusinessDataItem();
                        if (businessDataItem != null && (log = businessDataItem.getLog()) != null && (jsonElement = log.get("search_result_id")) != null && (asString = jsonElement.getAsString()) != null && asString.length() != 0 && interfaceC888040Ylr != null) {
                            interfaceC888040Ylr.LLLFF(asString, null, null);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$216(kotlin.jvm.internal.ALambdaS905S0100000_21 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.topic.base.LoadState r4 = (com.ss.android.ugc.aweme.topic.base.LoadState) r4
            if (r4 == 0) goto La1
            int[] r1 = X.C1215300hcb.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            r4 = 1
            if (r1 == r4) goto L62
            r0 = 2
            if (r1 == r0) goto L35
            r0 = 3
            if (r1 == r0) goto L2d
            r0 = 4
            if (r1 == r0) goto L25
            r0 = 5
            if (r1 != r0) goto La1
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment r0 = (com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment) r0
            r0.FV()
        L22:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L25:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment r0 = (com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment) r0
            r0.GV()
            goto L22
        L2d:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment r0 = (com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment) r0
            r0.onLoadSuccess()
            goto L22
        L35:
            java.lang.Object r1 = r3.l0
            com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment r1 = (com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment) r1
            boolean r0 = r1.isViewValid()
            if (r0 == 0) goto L22
            java.util.Map<java.lang.String, X.0ZDt> r0 = X.C900400ZDv.LIZ
            androidx.fragment.app.FragmentActivity r0 = r1.getActivity()
            com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam r0 = X.C900420ZDx.LIZIZ(r0)
            X.0ZDt r4 = X.C900400ZDv.LIZIZ(r0, r4)
            r4.getClass()
            X.0ZDt r0 = X.C900400ZDv.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L22
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r4.LIZLLL
            long r2 = r2 - r0
            r4.LJI = r2
            goto L22
        L62:
            java.lang.Object r3 = r3.l0
            com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment r3 = (com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment) r3
            boolean r0 = r3.isViewValid()
            if (r0 == 0) goto L22
            java.util.Map<java.lang.String, X.0ZDt> r0 = X.C900400ZDv.LIZ
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam r0 = X.C900420ZDx.LIZIZ(r0)
            X.0ZDt r2 = X.C900400ZDv.LIZIZ(r0, r4)
            r2.getClass()
            X.0ZDt r0 = X.C900400ZDv.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L8b
            long r0 = java.lang.System.currentTimeMillis()
            r2.LIZLLL = r0
        L8b:
            r3.h = r4
            int r0 = r3.j
            if (r0 != r4) goto L99
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f13635m
            if (r0 == 0) goto L22
            r0.showLoading()
            goto L22
        L99:
            X.0ZF3 r0 = r3.e
            if (r0 == 0) goto L22
            r0.showLoadMoreLoading()
            goto L22
        La1:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment r0 = (com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment) r0
            r0.GV()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$216(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$219(kotlin.jvm.internal.ALambdaS905S0100000_21 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.topic.base.LoadState r4 = (com.ss.android.ugc.aweme.topic.base.LoadState) r4
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r0 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r0
            boolean r0 = r0.isViewValid()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r0 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r0
            boolean r0 = r0.isAdded()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r0 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r0
            boolean r0 = r0.getUserVisibleHint()
            if (r0 == 0) goto L41
            if (r4 == 0) goto La5
            int[] r1 = X.C1215310hcc.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            r0 = 1
            r2 = 0
            if (r1 == r0) goto L7e
            r0 = 2
            if (r1 == r0) goto L54
            r0 = 3
            if (r1 == r0) goto L4c
            r0 = 4
            if (r1 == r0) goto L44
            r0 = 5
            if (r1 != r0) goto La5
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r0 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r0
            r0.getClass()
        L41:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L44:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r0 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r0
            r0.getClass()
            goto L41
        L4c:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r0 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r0
            r0.onLoadSuccess()
            goto L41
        L54:
            java.lang.Object r1 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r1 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r1
            r1.getClass()
            java.util.Map<java.lang.String, X.0ZDt> r0 = X.C900400ZDv.LIZ
            androidx.fragment.app.FragmentActivity r0 = r1.getActivity()
            com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam r0 = X.C900420ZDx.LIZIZ(r0)
            X.0ZDt r4 = X.C900400ZDv.LIZIZ(r0, r2)
            r4.getClass()
            X.0ZDt r0 = X.C900400ZDv.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L41
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r4.LIZLLL
            long r2 = r2 - r0
            r4.LJI = r2
            goto L41
        L7e:
            java.lang.Object r1 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r1 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r1
            r1.getClass()
            java.util.Map<java.lang.String, X.0ZDt> r0 = X.C900400ZDv.LIZ
            androidx.fragment.app.FragmentActivity r0 = r1.getActivity()
            com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam r0 = X.C900420ZDx.LIZIZ(r0)
            X.0ZDt r2 = X.C900400ZDv.LIZIZ(r0, r2)
            r2.getClass()
            X.0ZDt r0 = X.C900400ZDv.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L41
            long r0 = java.lang.System.currentTimeMillis()
            r2.LIZLLL = r0
            goto L41
        La5:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment r0 = (com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment) r0
            r0.getClass()
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$219(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        ReadableMap it = (ReadableMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0Y8L c0y8l = (C0Y8L) aLambdaS905S0100000_21.l0;
        ArrayList<Object> arrayList = null;
        c0y8l.e = null;
        if (it instanceof JavaOnlyMap) {
            c0y8l.e = C1516500pSP.LIZIZ((JavaOnlyMap) it, "data_list", "type");
        }
        String string = it.getString("type");
        SearchHorizontalViewV2 searchHorizontalViewV2 = ((C0Y8L) aLambdaS905S0100000_21.l0).a;
        searchHorizontalViewV2.o = string;
        if (Intrinsics.areEqual(string, "music_horizontal_card")) {
            C0Y8U c0y8uS2 = searchHorizontalViewV2.s2();
            Intrinsics.checkNotNull(c0y8uS2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder");
            ((SearchMultiVideoHolder) c0y8uS2).f = true;
        }
        ReadableArray array = it.getArray("data_list");
        if (array != null) {
            arrayList = array.toArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator<Object> it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof JavaOnlyMap) {
                    JavaOnlyMap javaOnlyMap = (JavaOnlyMap) next;
                    ((C0Y8L) aLambdaS905S0100000_21.l0).getClass();
                    Gson gson = GsonHolder.LIZIZ().getGson();
                    C1516500pSP.LIZ(javaOnlyMap);
                    Object objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, javaOnlyMap), new TypeToken<SearchHorizontalData>() { // from class: X.0Y7m
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    SearchHorizontalData searchHorizontalData = (SearchHorizontalData) objFromJson;
                    Integer num = ((C0Y8L) aLambdaS905S0100000_21.l0).c;
                    if (num != null) {
                        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(num.intValue());
                        if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                            int awemeIndex = searchHorizontalData.getAwemeIndex();
                            if (awemeIndex >= awemeList.size()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("awemeIndex: ");
                                sb.append(awemeIndex);
                                sb.append(", list size: ");
                                sb.append(awemeList.size());
                                C1181120gjT.LIZLLL("SearchHorizontalV2ForLynx", StringBuilderCache.release(sb));
                            } else {
                                searchHorizontalData.setAweme(awemeList.get(awemeIndex));
                            }
                        }
                    }
                    arrayList2.add(searchHorizontalData);
                }
            }
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        int anchorMargin;
        ILynxSearchHorizontal.ScrollAnchorInfo info = (ILynxSearchHorizontal.ScrollAnchorInfo) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        final C885310YhS c885310YhS = (C885310YhS) aLambdaS905S0100000_21.l0;
        c885310YhS.getClass();
        Integer index = info.getIndex();
        if (index != null) {
            int iIntValue = index.intValue();
            RecyclerView.LayoutManager layoutManager = c885310YhS.a.getLayoutManager();
            if (layoutManager != null) {
                String anchorType = info.getAnchorType();
                final String str = "none";
                if (anchorType == null) {
                    int i = c885310YhS.LIZIZ().LIZ;
                    if (i == 0) {
                        anchorType = "left";
                    } else if (i == 1) {
                        anchorType = "center";
                    } else if (i != 2) {
                        anchorType = "none";
                    } else {
                        anchorType = "right";
                    }
                }
                if (Integer.valueOf(info.getAnchorMargin()) != null) {
                    anchorMargin = info.getAnchorMargin();
                } else {
                    anchorMargin = c885310YhS.LIZIZ().LIZIZ;
                }
                int i2 = c885310YhS.LIZIZ().LIZ;
                if (i2 == 0) {
                    str = "left";
                } else if (i2 == 1) {
                    str = "center";
                } else if (i2 == 2) {
                    str = "right";
                }
                final int i3 = c885310YhS.LIZIZ().LIZIZ;
                c885310YhS.LJ(anchorType);
                c885310YhS.LIZLLL(Integer.valueOf(anchorMargin));
                final Context context = c885310YhS.a.getContext();
                LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0Yhl
                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int calculateDtToFit(int i4, int i5, int i6, int i7, int i8) {
                        return (i6 + ((i7 - i6) / 2)) - (i4 + ((i5 - i4) / 2));
                    }
                };
                c885310YhS.a.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0Yha
                    public final int a = 2;
                    public int b;

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView, int i4) {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        if (i4 == 0) {
                            this.b++;
                        }
                        if (this.b == this.a || i4 == 1) {
                            final C885310YhS c885310YhS2 = c885310YhS;
                            final String str2 = str;
                            final int i5 = i3;
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YhZ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c885310YhS2.LJ(str2);
                                    c885310YhS2.LIZLLL(Integer.valueOf(i5));
                                }
                            });
                            recyclerView.removeOnScrollListener(this);
                        }
                    }
                });
                linearSmoothScroller.setTargetPosition(iIntValue);
                layoutManager.startSmoothScroll(linearSmoothScroller);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver = (SearchAutoPlayScrollStateObserver) obj;
        Intrinsics.checkNotNullParameter(searchAutoPlayScrollStateObserver, "$this$searchAutoPlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0, 1102);
        searchAutoPlayScrollStateObserver.getClass();
        searchAutoPlayScrollStateObserver.k = aLambdaS852S0100000_21;
        searchAutoPlayScrollStateObserver.p = new ALambdaS852S0100000_21((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0, 1103);
        searchAutoPlayScrollStateObserver.n = new ALambdaS852S0100000_21((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0, 1104);
        searchAutoPlayScrollStateObserver.o = new ALambdaS852S0100000_21((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0, 1105);
        searchAutoPlayScrollStateObserver.f12091m = new ALambdaS852S0100000_21((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0, 1106);
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0;
        C873300Y7p c873300Y7p = new C873300Y7p(searchPhotosAlbumForLynx.g, searchPhotosAlbumForLynx.getDataProvider());
        SearchVideoDataProvider dataProvider = ((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0).getDataProvider();
        if (dataProvider != null) {
            dataProvider.o = c873300Y7p;
        }
        SearchVideoDataProvider dataProvider2 = ((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0).getDataProvider();
        if (dataProvider2 != null && (interfaceC872110Y3a = dataProvider2.o) != null) {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(((SearchPhotosAlbumForLynx) aLambdaS905S0100000_21.l0).getLynxSessionId());
            if (c0yd0LIZIZ != null) {
                c0yd0LIZIZ.LJI = new WeakReference<>(interfaceC872110Y3a);
            }
        }
        searchAutoPlayScrollStateObserver.l = new ALambdaS852S0100000_21(c873300Y7p, 1107);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0Y9H searchVideoAutoPlayScrollStateObserver = (C0Y9H) obj;
        Intrinsics.checkNotNullParameter(searchVideoAutoPlayScrollStateObserver, "$this$searchVideoAutoPlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((SearchVideoForLynx) aLambdaS905S0100000_21.l0, 1112);
        searchVideoAutoPlayScrollStateObserver.getClass();
        searchVideoAutoPlayScrollStateObserver.k = aLambdaS852S0100000_21;
        searchVideoAutoPlayScrollStateObserver.p = new ALambdaS852S0100000_21((SearchVideoForLynx) aLambdaS905S0100000_21.l0, 1113);
        searchVideoAutoPlayScrollStateObserver.n = new ALambdaS852S0100000_21((SearchVideoForLynx) aLambdaS905S0100000_21.l0, 1114);
        searchVideoAutoPlayScrollStateObserver.o = new ALambdaS852S0100000_21((SearchVideoForLynx) aLambdaS905S0100000_21.l0, com.bytedance.sysoptimizer.fdleak.BuildConfig.VERSION_CODE);
        searchVideoAutoPlayScrollStateObserver.f12091m = new ALambdaS852S0100000_21((SearchVideoForLynx) aLambdaS905S0100000_21.l0, 1116);
        C873300Y7p c873300Y7p = new C873300Y7p(((SearchVideoForLynx) aLambdaS905S0100000_21.l0).getCore(), ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).getDataProvider());
        SearchVideoDataProvider dataProvider = ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).getDataProvider();
        if (dataProvider != null) {
            dataProvider.o = c873300Y7p;
        }
        SearchVideoDataProvider dataProvider2 = ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).getDataProvider();
        if (dataProvider2 != null && (interfaceC872110Y3a = dataProvider2.o) != null) {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(((SearchVideoForLynx) aLambdaS905S0100000_21.l0).h);
            if (c0yd0LIZIZ != null) {
                c0yd0LIZIZ.LJI = new WeakReference<>(interfaceC872110Y3a);
            }
        }
        searchVideoAutoPlayScrollStateObserver.l = new ALambdaS852S0100000_21(c873300Y7p, 1117);
        searchVideoAutoPlayScrollStateObserver.u = ((SearchVideoForLynx) aLambdaS905S0100000_21.l0).getDataProvider();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        if (businessDataItem != null) {
            CopyOnWriteArrayList<BusinessDataItem> businessData = ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).a.getBusinessData();
            if (businessData != null && !businessData.contains(businessDataItem)) {
                businessData.add(businessDataItem);
            }
            String dataId = businessDataItem.getDataId();
            if (dataId != null) {
                if (((LinkedHashMap) ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIIZ()).get(dataId) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dataMap overwrite! dataId: ");
                    sb.append(dataId);
                    CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb), null);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("put to dataMap, dataId: ");
                sb2.append(dataId);
                CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2));
                ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIIZ().put(dataId, businessDataItem);
            }
        }
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null) {
            CopyOnWriteArrayList<RenderInfoItem> renderInfo = ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).a.getRenderInfo();
            if (renderInfo != null && !renderInfo.contains(renderInfoItem)) {
                renderInfo.add(renderInfoItem);
            }
            String strLIZIZ = renderInfoItem.LIZIZ();
            if (strLIZIZ != null) {
                if (((LinkedHashMap) ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIJJI()).get(strLIZIZ) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("renderInfoMap overwrite! renderId: ");
                    sb3.append(strLIZIZ);
                    CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb3), null);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("put to renderInfoMap, renderId: ");
                sb4.append(strLIZIZ);
                CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb4));
                ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIJJI().put(strLIZIZ, renderInfoItem);
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        if (businessDataItem != null) {
            CopyOnWriteArrayList<BusinessDataItem> businessData = ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).a.getBusinessData();
            if (businessData != null && !businessData.contains(businessDataItem)) {
                businessData.add(businessDataItem);
            }
            String dataId = businessDataItem.getDataId();
            if (dataId != null) {
                if (((LinkedHashMap) ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIIZ()).get(dataId) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dataMap overwrite! dataId: ");
                    sb.append(dataId);
                    CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb), null);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("put to dataMap, dataId: ");
                sb2.append(dataId);
                CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2));
                ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIIZ().put(dataId, businessDataItem);
            }
        }
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null) {
            CopyOnWriteArrayList<RenderInfoItem> renderInfo = ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).a.getRenderInfo();
            if (renderInfo != null && !renderInfo.contains(renderInfoItem)) {
                renderInfo.add(renderInfoItem);
            }
            String strLIZIZ = renderInfoItem.LIZIZ();
            if (strLIZIZ != null) {
                if (((LinkedHashMap) ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIJJI()).get(strLIZIZ) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("renderInfoMap overwrite! renderId: ");
                    sb3.append(strLIZIZ);
                    CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb3), null);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("put to renderInfoMap, renderId: ");
                sb4.append(strLIZIZ);
                CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb4));
                ((FlatFeedModelToListHelper) aLambdaS905S0100000_21.l0).LJIIJJI().put(strLIZIZ, renderInfoItem);
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Integer numValueOf;
        int iIntValue = ((Number) obj).intValue();
        View viewLJ = ((PaidCover) aLambdaS905S0100000_21.l0).LJ();
        if (viewLJ != null) {
            int visibility = viewLJ.getVisibility();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[setPlayBtnVisibility] new:");
            sb.append(iIntValue);
            sb.append(" cur:");
            sb.append(visibility);
            sb.append(" playBtnVisibilityCb:");
            Function1<? super Integer, Unit> function1 = ((PaidCover) aLambdaS905S0100000_21.l0).LJIIL;
            if (function1 != null) {
                numValueOf = Integer.valueOf(function1.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(' ');
            PaidCover paidCover = (PaidCover) aLambdaS905S0100000_21.l0;
            sb.append(paidCover.LIZJ(paidCover.LJIILL));
            C1181120gjT.LIZ("PaidCover", StringBuilderCache.release(sb));
            if (visibility != iIntValue) {
                Function1<? super Integer, Unit> function12 = ((PaidCover) aLambdaS905S0100000_21.l0).LJIIL;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(iIntValue));
                }
                viewLJ.setVisibility(iIntValue);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[setPlayBtnVisibility] playBtn==null! ");
            PaidCover paidCover2 = (PaidCover) aLambdaS905S0100000_21.l0;
            sb2.append(paidCover2.LIZJ(paidCover2.LJIILL));
            C1181120gjT.LJFF("PaidCover", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        PlayStatusHelper playStatusHelper;
        Video video;
        long jLongValue = ((Number) obj).longValue();
        AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder = (AccurateQuestionAnswerViewHolder) aLambdaS905S0100000_21.l0;
        Aweme aweme = accurateQuestionAnswerViewHolder.b;
        if (aweme != null) {
            C405220Fnx.LJ(aweme);
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                Context context = accurateQuestionAnswerViewHolder.getContext();
                if (context != null) {
                    DmtToast dmtToast = accurateQuestionAnswerViewHolder.l6;
                    if (dmtToast != null) {
                        dmtToast.cancel();
                    }
                    DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast(context, context.getResources().getText(R.string.network_unavailable).toString());
                    accurateQuestionAnswerViewHolder.l6 = dmtToastMakeNeutralToast;
                    if (dmtToastMakeNeutralToast != null) {
                        dmtToastMakeNeutralToast.show();
                    }
                }
            } else if (aweme.getVideo() != null) {
                PlayStatusHelper playStatusHelper2 = accurateQuestionAnswerViewHolder.V4;
                if (playStatusHelper2 != null && (playStatusHelper2.LIZ == 2 || playStatusHelper2.LIZ == 1)) {
                    AccurateQuestionAnswerViewHolder.I5(aweme, accurateQuestionAnswerViewHolder, jLongValue);
                } else {
                    C0YWY c0ywy = accurateQuestionAnswerViewHolder.U4;
                    if (c0ywy != null && c0ywy.LJI == null && c0ywy != null) {
                        c0ywy.LJIILJJIL(accurateQuestionAnswerViewHolder.q4());
                    }
                    if (!accurateQuestionAnswerViewHolder.C1 && (playStatusHelper = accurateQuestionAnswerViewHolder.V4) != null && ((playStatusHelper.LIZ == 3 || playStatusHelper.LIZ == 0) && (video = aweme.getVideo()) != null && video.getProperPlayAddr() != null)) {
                        accurateQuestionAnswerViewHolder.Y4 = false;
                        IFollowStatisticsService iFollowStatisticsServiceLJJI = FollowStatisticsServiceImpl.LJJI();
                        if (iFollowStatisticsServiceLJJI != null) {
                            iFollowStatisticsServiceLJJI.LJIIJJI(aweme);
                        }
                        Video video2 = aweme.getVideo();
                        if (video2 != null) {
                            video2.setRationAndSourceId(aweme.getAid());
                        }
                        C0YWY c0ywy2 = accurateQuestionAnswerViewHolder.U4;
                        if (c0ywy2 != null) {
                            c0ywy2.LJIILJJIL(accurateQuestionAnswerViewHolder.q4());
                        }
                        AccurateQuestionAnswerViewHolder.I5(aweme, accurateQuestionAnswerViewHolder, jLongValue);
                        C0YWY c0ywy3 = accurateQuestionAnswerViewHolder.U4;
                        if (c0ywy3 != null) {
                            c0ywy3.LJIIJ();
                        }
                        accurateQuestionAnswerViewHolder.I4();
                        p pVarF3 = accurateQuestionAnswerViewHolder.f3();
                        if (pVarF3 != null) {
                            pVarF3.LIZIZ = 4;
                        }
                    }
                }
            }
        }
        ((AccurateQuestionAnswerViewHolder) aLambdaS905S0100000_21.l0).B5("spread");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(PhotoSearchResultV1Fragment photoSearchResultV1Fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = photoSearchResultV1Fragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Integer num;
        int i;
        List<VideoAbstractSections> sections;
        int i2;
        Aweme aweme = (Aweme) obj;
        C0YB1 c0yb1 = (C0YB1) aLambdaS905S0100000_21.l0;
        ((ArrayList) c0yb1.LJI).clear();
        ((ArrayList) c0yb1.LJII).clear();
        if (C0W41.LIZ(aweme) && aweme != null && (num = aweme.duration) != null) {
            int iIntValue = num.intValue();
            if (C798550VEc.LIZ(aweme)) {
                VideoAbstract videoAbstract = aweme.videoAbstract;
                if (videoAbstract != null && (sections = videoAbstract.getSections()) != null) {
                    Iterator<VideoAbstractSections> it = sections.iterator();
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (it.hasNext()) {
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt((it.next().getJumpTime() / iIntValue) * c0yb1.LIZIZ);
                        int i6 = iRoundToInt + i4;
                        int i7 = c0yb1.LJ;
                        int i8 = (i7 * 2) + i6;
                        int i9 = c0yb1.LJFF;
                        if (iRoundToInt < i9) {
                            i8 -= i7;
                        }
                        if (iRoundToInt > c0yb1.LIZIZ - i9) {
                            i8 -= i7;
                        }
                        i4 += i8 - i6;
                        int i10 = i6 - 1;
                        if (i10 >= i3 && iRoundToInt - 1 >= i5) {
                            ((ArrayList) c0yb1.LJI).add(new Triple(Integer.valueOf(i3), Integer.valueOf(i10), 0));
                            ((ArrayList) c0yb1.LJII).add(new Triple(Integer.valueOf(i5), Integer.valueOf(i2), 0));
                        }
                        ((ArrayList) c0yb1.LJI).add(new Triple(Integer.valueOf(i6), Integer.valueOf(i8), 1));
                        ((ArrayList) c0yb1.LJII).add(new Triple(Integer.valueOf(iRoundToInt), Integer.valueOf(iRoundToInt), 1));
                        i3 = i8 + 1;
                        i5 = iRoundToInt + 1;
                    }
                    if (c0yb1.LIZIZ >= i3) {
                        ((ArrayList) c0yb1.LJI).add(new Triple(Integer.valueOf(i3), Integer.valueOf(c0yb1.LIZIZ + i4), 0));
                        ((ArrayList) c0yb1.LJII).add(new Triple(Integer.valueOf(i5), Integer.valueOf(c0yb1.LIZIZ), 0));
                    }
                    c0yb1.LIZJ = c0yb1.LIZIZ + i4;
                }
            } else {
                if (aweme.videoAbstract != null) {
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt((r0.getJumpTime() / iIntValue) * c0yb1.LIZIZ);
                    int i11 = c0yb1.LJ;
                    int i12 = (i11 * 2) + iRoundToInt2;
                    int i13 = c0yb1.LJFF;
                    if (iRoundToInt2 < i13) {
                        i12 -= i11;
                    }
                    if (iRoundToInt2 > c0yb1.LIZIZ - i13) {
                        i12 -= i11;
                    }
                    int i14 = i12 - iRoundToInt2;
                    int i15 = iRoundToInt2 - 1;
                    if (i15 >= 0 && iRoundToInt2 - 1 >= 0) {
                        ((ArrayList) c0yb1.LJI).add(new Triple(0, Integer.valueOf(i15), 0));
                        ((ArrayList) c0yb1.LJII).add(new Triple(0, Integer.valueOf(i), 0));
                    }
                    ((ArrayList) c0yb1.LJI).add(new Triple(Integer.valueOf(iRoundToInt2), Integer.valueOf(i12), 1));
                    ((ArrayList) c0yb1.LJII).add(new Triple(Integer.valueOf(iRoundToInt2), Integer.valueOf(iRoundToInt2), 1));
                    int i16 = i12 + 1;
                    int i17 = iRoundToInt2 + 1;
                    if (c0yb1.LIZIZ >= i16) {
                        ((ArrayList) c0yb1.LJI).add(new Triple(Integer.valueOf(i16), Integer.valueOf(c0yb1.LIZIZ + i14), 0));
                        ((ArrayList) c0yb1.LJII).add(new Triple(Integer.valueOf(i17), Integer.valueOf(c0yb1.LIZIZ), 0));
                    }
                    c0yb1.LIZJ = c0yb1.LIZIZ + i14;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$139(kotlin.jvm.internal.ALambdaS905S0100000_21 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$139(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        List<AiCardClientDataHolder> listI;
        C1205140hMD c1205140hMD2;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ2;
        C898510Z6o containerInfo;
        FeedStructModel struct;
        CopyOnWriteArrayList<FeedStructModel> children;
        String strLIZJ;
        Object data;
        SearchDynamicPatch searchDynamicPatch;
        String str;
        Object data2;
        SearchDynamicPatch searchDynamicPatch2;
        Object data3;
        C0Z4V c0z4v = (C0Z4V) ((SearchAiDynamicModule) aLambdaS905S0100000_21.l0).e.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (listI = interfaceC1203780hK1LJ.i()) != null) {
            SearchAiDynamicModule searchAiDynamicModule = (SearchAiDynamicModule) aLambdaS905S0100000_21.l0;
            for (AiCardClientDataHolder aiCardClientDataHolder : listI) {
                C0Z4V c0z4v2 = (C0Z4V) searchAiDynamicModule.e.getValue();
                if (c0z4v2 != null && (c1205140hMD2 = c0z4v2.b) != null && (interfaceC1203780hK1LJ2 = c1205140hMD2.LJ()) != null && !interfaceC1203780hK1LJ2.LJIILJJIL(aiCardClientDataHolder, true)) {
                    FeedStructModel feedStructModel = aiCardClientDataHolder.h;
                    if (feedStructModel != null) {
                        feedStructModel.traverseLeafNode(new ALambdaS494S0200000_21(aiCardClientDataHolder, searchAiDynamicModule, 46));
                    }
                    List<AiStreamCommand> listLJI = aiCardClientDataHolder.LJI();
                    if (!listLJI.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listLJI) {
                            if (Intrinsics.areEqual(((AiStreamCommand) obj2).getCmd(), "NewCard")) {
                                arrayList.add(obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                AiStreamCommand aiStreamCommand = (AiStreamCommand) it.next();
                                ALambdaS244S0300000_21 aLambdaS244S0300000_21 = new ALambdaS244S0300000_21(searchAiDynamicModule, aiCardClientDataHolder, aiStreamCommand, 12);
                                Intrinsics.checkNotNullParameter(aiStreamCommand, "<this>");
                                if (1 == ABManager.getInstance().getIntValue(true, "search_ai_web_to_lynx", 31744, 1) && (containerInfo = aiStreamCommand.getContainerInfo()) != null && (struct = containerInfo.getStruct()) != null && (children = struct.getChildren()) != null) {
                                    Iterator<FeedStructModel> it2 = children.iterator();
                                    while (it2.hasNext()) {
                                        FeedStructModel next = it2.next();
                                        RenderInfoItem renderInfoItem = next.getRenderInfoItem();
                                        if (renderInfoItem != null) {
                                            strLIZJ = renderInfoItem.LIZJ();
                                        } else {
                                            strLIZJ = null;
                                        }
                                        if (!Intrinsics.areEqual(strLIZJ, "2")) {
                                            BusinessDataItem businessDataItem = next.getBusinessDataItem();
                                            if (businessDataItem != null) {
                                                data3 = businessDataItem.getData();
                                            } else {
                                                data3 = null;
                                            }
                                            if (!(data3 instanceof DynamicCardData)) {
                                                continue;
                                            }
                                        }
                                        BusinessDataItem businessDataItem2 = next.getBusinessDataItem();
                                        if (businessDataItem2 != null) {
                                            data = businessDataItem2.getData();
                                        } else {
                                            data = null;
                                        }
                                        if (!(data instanceof DynamicCardData) || (searchDynamicPatch = (SearchDynamicPatch) data) == null || (str = searchDynamicPatch.fallbackLynxSchema) == null) {
                                            break;
                                        }
                                        next.store().clear();
                                        BusinessDataItem businessDataItem3 = next.getBusinessDataItem();
                                        if (businessDataItem3 != null) {
                                            data2 = businessDataItem3.getData();
                                        } else {
                                            data2 = null;
                                        }
                                        if ((data2 instanceof DynamicCardData) && (searchDynamicPatch2 = (SearchDynamicPatch) data2) != null) {
                                            searchDynamicPatch2.setSchema(str);
                                            searchDynamicPatch2.setWaterfallLayoutSingleSchema(str);
                                        }
                                        RenderInfoItem renderInfoItem2 = next.getRenderInfoItem();
                                        if (renderInfoItem2 != null) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(renderInfoItem2.LIZIZ());
                                            sb.append("_lynx");
                                            renderInfoItem2.LJFF(StringBuilderCache.release(sb));
                                            renderInfoItem2.LJI(ProfileManager.VERSION);
                                            JsonObject jsonObjectLIZ = renderInfoItem2.LIZ();
                                            if (jsonObjectLIZ == null) {
                                                jsonObjectLIZ = new JsonObject();
                                            }
                                            JsonObject jsonObjectDeepCopy = jsonObjectLIZ.deepCopy();
                                            jsonObjectDeepCopy.addProperty("schema", str);
                                            renderInfoItem2.LJ(jsonObjectDeepCopy);
                                        }
                                        Intrinsics.checkNotNull(next);
                                        aLambdaS244S0300000_21.invoke(next);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$211(kotlin.jvm.internal.ALambdaS905S0100000_21 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$211(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$212(kotlin.jvm.internal.ALambdaS905S0100000_21 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$212(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$213(kotlin.jvm.internal.ALambdaS905S0100000_21 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$213(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        TopicDetailViewModel topicDetailViewModelLIZ;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String asString;
        String asString2;
        int size;
        JsonObject asJsonObject2;
        JsonElement jsonElement2;
        final C898510Z6o c898510Z6o = (C898510Z6o) obj;
        if (c898510Z6o != null) {
            final BaseTopicVPContainerFragment baseTopicVPContainerFragment = (BaseTopicVPContainerFragment) aLambdaS905S0100000_21.l0;
            boolean z = true;
            final String str = "";
            if (baseTopicVPContainerFragment.j == 1) {
                JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
                if (businessConfigJson == null || (asJsonObject2 = businessConfigJson.getAsJsonObject("next_page")) == null || (jsonElement2 = asJsonObject2.get("search_id")) == null || (asString2 = jsonElement2.getAsString()) == null) {
                    asString2 = "";
                }
                C0ZF3 c0zf3 = baseTopicVPContainerFragment.e;
                if (c0zf3 != null) {
                    CachalotContext cachalotContext = c0zf3.k;
                    Intrinsics.checkNotNull(cachalotContext);
                    if (cachalotContext != null) {
                        cachalotContext.LIZJ("refreshSearchId", asString2);
                    }
                }
                C0ZF3 c0zf32 = baseTopicVPContainerFragment.e;
                if (c0zf32 != null) {
                    CachalotContext cachalotContext2 = c0zf32.k;
                    Intrinsics.checkNotNull(cachalotContext2);
                    if (cachalotContext2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("topic_");
                        sb.append(baseTopicVPContainerFragment.o2());
                        cachalotContext2.LIZJ(Scene.SCENE_SERVICE, StringBuilderCache.release(sb));
                    }
                }
                Map<String, C900380ZDt> map = C900400ZDv.LIZ;
                C900380ZDt c900380ZDtLIZIZ = C900400ZDv.LIZIZ(C900420ZDx.LIZIZ(baseTopicVPContainerFragment.getActivity()), 1);
                c900380ZDtLIZIZ.LIZIZ(c898510Z6o);
                C900380ZDt c900380ZDt = C900400ZDv.LIZIZ;
                if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
                    c900380ZDtLIZIZ.LJIIZILJ = asString2;
                }
                if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
                    c900380ZDtLIZIZ.LJ = System.currentTimeMillis();
                }
                CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6o.getBusinessData();
                if (businessData != null) {
                    size = businessData.size();
                } else {
                    size = -1;
                }
                if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
                    c900380ZDtLIZIZ.LJIILIIL = size;
                    if (size > 0) {
                        c900380ZDtLIZIZ.LJIJ = 0;
                    } else {
                        c900380ZDtLIZIZ.LJIJ = 6;
                        c900380ZDtLIZIZ.LJIJI = 1;
                    }
                }
                C870490Xye.v = 0;
                C0ZF3 c0zf33 = baseTopicVPContainerFragment.e;
                if (c0zf33 != null) {
                    c0zf33.t(c898510Z6o);
                }
                if (C0ZDU.LIZ != 1) {
                    z = false;
                }
                if (z) {
                    C0ZF3 c0zf34 = baseTopicVPContainerFragment.e;
                    if (c0zf34 != null) {
                        CachalotContext cachalotContext3 = c0zf34.k;
                        Intrinsics.checkNotNull(cachalotContext3);
                        if (cachalotContext3 != null) {
                            cachalotContext3.LIZJ("ChangeFormat", "single_column");
                        }
                    }
                    baseTopicVPContainerFragment.KV("single_column", baseTopicVPContainerFragment.n);
                } else if (C0ZDU.LIZ()) {
                    C0ZF3 c0zf35 = baseTopicVPContainerFragment.e;
                    if (c0zf35 != null) {
                        CachalotContext cachalotContext4 = c0zf35.k;
                        Intrinsics.checkNotNull(cachalotContext4);
                        if (cachalotContext4 != null) {
                            cachalotContext4.LIZJ("ChangeFormat", "double");
                        }
                    }
                    baseTopicVPContainerFragment.KV("double", baseTopicVPContainerFragment.n);
                }
            } else {
                C0ZF3 c0zf36 = baseTopicVPContainerFragment.e;
                if (c0zf36 != null) {
                    c0zf36.K(c898510Z6o);
                }
            }
            baseTopicVPContainerFragment.r = c898510Z6o.hasMore();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BaseTopicVPContainerFragment_afterSetData");
            transmitHandler.post(new Runnable() { // from class: X.0ZDr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    androidx.core.util.Pair<Integer, Integer> pairLIZIZ;
                    int iIntValue;
                    int iIntValue2;
                    C0ZF3 c0zf37 = baseTopicVPContainerFragment.e;
                    if (c0zf37 != null) {
                        pairLIZIZ = C0MF9.LIZIZ(c0zf37.LJJIIZI());
                        Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getVisibleItemRange(...)");
                    } else {
                        pairLIZIZ = null;
                    }
                    int iIntValue3 = 0;
                    if (C0ZDU.LIZ()) {
                        if (pairLIZIZ != null) {
                            Integer num = pairLIZIZ.second;
                            if (num != null) {
                                iIntValue2 = num.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            Integer num2 = pairLIZIZ.first;
                            if (num2 != null) {
                                iIntValue3 = num2.intValue();
                            }
                            iIntValue3 = iIntValue2 - iIntValue3;
                        }
                    } else if (pairLIZIZ != null) {
                        Integer num3 = pairLIZIZ.second;
                        if (num3 != null) {
                            iIntValue = num3.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer num4 = pairLIZIZ.first;
                        if (num4 != null) {
                            iIntValue3 = num4.intValue();
                        }
                        iIntValue3 = (iIntValue - iIntValue3) + 1;
                    }
                    Map<String, C900380ZDt> map2 = C900400ZDv.LIZ;
                    C900380ZDt c900380ZDtLIZIZ2 = C900400ZDv.LIZIZ(C900420ZDx.LIZIZ(baseTopicVPContainerFragment.getActivity()), 1);
                    c900380ZDtLIZIZ2.LIZLLL();
                    C900380ZDt c900380ZDt2 = C900400ZDv.LIZIZ;
                    if (!Intrinsics.areEqual(c900380ZDtLIZIZ2, c900380ZDt2)) {
                        c900380ZDtLIZIZ2.LJIILJJIL = iIntValue3;
                    }
                    BaseTopicVPContainerFragment baseTopicVPContainerFragment2 = baseTopicVPContainerFragment;
                    C898510Z6o c898510Z6o2 = c898510Z6o;
                    baseTopicVPContainerFragment2.getClass();
                    int iWV = AbstractC900370ZDs.wV(iIntValue3, c898510Z6o2);
                    if (!Intrinsics.areEqual(c900380ZDtLIZIZ2, c900380ZDt2)) {
                        c900380ZDtLIZIZ2.LJIILL = iWV;
                    }
                    c900380ZDtLIZIZ2.LIZ();
                }
            });
            C0ZF3 c0zf37 = baseTopicVPContainerFragment.e;
            if (c0zf37 != null) {
                CachalotContext cachalotContext5 = c0zf37.k;
                Intrinsics.checkNotNull(cachalotContext5);
                if (cachalotContext5 != null) {
                    cachalotContext5.LIZIZ(LogPbBean.class, new ALambdaS852S0100000_21(c898510Z6o, 1040));
                }
            }
            baseTopicVPContainerFragment.l = c898510Z6o;
            TopicDetailViewModel topicDetailViewModelLIZ2 = C900420ZDx.LIZ(baseTopicVPContainerFragment.getActivity());
            final Map<String, String> map2 = null;
            if (topicDetailViewModelLIZ2 != null) {
                map2 = topicDetailViewModelLIZ2.e;
            }
            JsonObject businessConfigJson2 = c898510Z6o.getBusinessConfigJson();
            if (businessConfigJson2 != null && (asJsonObject = businessConfigJson2.getAsJsonObject("next_page")) != null && (jsonElement = asJsonObject.get("search_id")) != null && (asString = jsonElement.getAsString()) != null) {
                str = asString;
            }
            TopicDetailViewModel topicDetailViewModelLIZ3 = C900420ZDx.LIZ(baseTopicVPContainerFragment.getActivity());
            if ((topicDetailViewModelLIZ3 == null || topicDetailViewModelLIZ3.f == null) && (topicDetailViewModelLIZ = C900420ZDx.LIZ(baseTopicVPContainerFragment.getActivity())) != null) {
                topicDetailViewModelLIZ.f = str;
            }
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0Ycl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String imprId;
                    FeedModel feedModel;
                    List<FeedStructModel> flatList;
                    Integer type;
                    BusinessDataItem businessDataItem;
                    Object data;
                    String json;
                    TopicVideoCardStruct topicVideoCardStruct;
                    JsonObject jsonObjectLIZ;
                    JsonElement jsonElement3;
                    ArrayList arrayList = new ArrayList();
                    C0ZF3 c0zf38 = baseTopicVPContainerFragment.e;
                    String imprId2 = null;
                    int i = 0;
                    if (c0zf38 != null && (feedModel = c0zf38.s) != null && (flatList = feedModel.getFlatList()) != null) {
                        Map<String, String> map3 = map2;
                        String str2 = str;
                        for (FeedStructModel feedStructModel : flatList) {
                            BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                            if (businessDataItem2 != null && (type = businessDataItem2.getType()) != null) {
                                boolean z2 = true;
                                if (type.intValue() == 1 && (businessDataItem = feedStructModel.getBusinessDataItem()) != null && (data = businessDataItem.getData()) != null && (json = GsonUtil.toJson(data)) != null && json.length() > 0 && (topicVideoCardStruct = (TopicVideoCardStruct) GsonUtil.fromJson(json, TopicVideoCardStruct.class)) != null) {
                                    RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                                    if (renderInfoItem == null || (jsonObjectLIZ = renderInfoItem.LIZ()) == null || (jsonElement3 = jsonObjectLIZ.get("type")) == null || jsonElement3.getAsInt() != 999) {
                                        z2 = false;
                                    }
                                    String str3 = "";
                                    if (z2) {
                                        List<Aweme> awemeList = topicVideoCardStruct.getAwemeList();
                                        if (awemeList != null) {
                                            for (Aweme aweme : awemeList) {
                                                arrayList.add(aweme);
                                                if (map3 != null) {
                                                    String aid = aweme.getAid();
                                                    if (aid == null) {
                                                        aid = "";
                                                    }
                                                    map3.put(aid, str2);
                                                }
                                            }
                                        }
                                    } else {
                                        Aweme aweme2 = topicVideoCardStruct.getAweme();
                                        if (aweme2 != null) {
                                            arrayList.add(aweme2);
                                            if (map3 != null) {
                                                String aid2 = aweme2.getAid();
                                                if (aid2 != null) {
                                                    str3 = aid2;
                                                }
                                                map3.put(str3, str2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C898510Z6o c898510Z6o2 = c898510Z6o;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme3 = (Aweme) next;
                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                        if (iAwemeServiceLJIJI != null) {
                            iAwemeServiceLJIJI.LLIIIZ(aweme3);
                        }
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(aweme3.getAid());
                        sb2.append('5');
                        String strRelease = StringBuilderCache.release(sb2);
                        LogPbBean logPb = c898510Z6o2.getLogPb();
                        if (logPb != null) {
                            imprId = logPb.getImprId();
                        } else {
                            imprId = null;
                        }
                        iRequestIdServiceLJ.LIZJ(i, strRelease, imprId);
                        i = i2;
                    }
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    LogPbBean logPb2 = c898510Z6o.getLogPb();
                    if (logPb2 != null) {
                        imprId2 = logPb2.getImprId();
                    }
                    c882420Ycn.LJII(c898510Z6o.getLogPb(), imprId2);
                    C0ZF3 c0zf39 = baseTopicVPContainerFragment.e;
                    if (c0zf39 != null) {
                        CachalotContext cachalotContext6 = c0zf39.k;
                        Intrinsics.checkNotNull(cachalotContext6);
                        if (cachalotContext6 != null) {
                            cachalotContext6.LIZJ("current_aweme_list", arrayList);
                        }
                    }
                }
            });
            C0ZF3 c0zf38 = baseTopicVPContainerFragment.e;
            if (c0zf38 != null) {
                CachalotContext cachalotContext6 = c0zf38.k;
                Intrinsics.checkNotNull(cachalotContext6);
                if (cachalotContext6 != null) {
                    cachalotContext6.LIZJ("lastFeedModel", c898510Z6o);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        String asString;
        int size;
        TopicDetailViewModel topicDetailViewModelLIZ;
        String imprId;
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        String string;
        Object objFromJson;
        TopicDetailViewModel topicDetailViewModelLIZ2;
        MutableLiveData mutableLiveDataYk1;
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        JsonObject businessConfigJson2;
        JsonObject asJsonObject2;
        JsonElement jsonElement;
        final C898510Z6o c898510Z6o = (C898510Z6o) obj;
        if (((TopicDetailHeaderFragment) aLambdaS905S0100000_21.l0).isViewValid() && ((TopicDetailHeaderFragment) aLambdaS905S0100000_21.l0).isAdded() && ((TopicDetailHeaderFragment) aLambdaS905S0100000_21.l0).getUserVisibleHint()) {
            String str = "";
            if (c898510Z6o == null || (businessConfigJson2 = c898510Z6o.getBusinessConfigJson()) == null || (asJsonObject2 = businessConfigJson2.getAsJsonObject("next_page")) == null || (jsonElement = asJsonObject2.get("search_id")) == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            Map<String, C900380ZDt> map = C900400ZDv.LIZ;
            C900380ZDt c900380ZDtLIZIZ = C900400ZDv.LIZIZ(C900420ZDx.LIZIZ(((TopicDetailHeaderFragment) aLambdaS905S0100000_21.l0).getActivity()), 0);
            c900380ZDtLIZIZ.getClass();
            C900380ZDt c900380ZDt = C900400ZDv.LIZIZ;
            if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
                c900380ZDtLIZIZ.LJ = System.currentTimeMillis();
            }
            c900380ZDtLIZIZ.LIZIZ(c898510Z6o);
            if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
                c900380ZDtLIZIZ.LJIIZILJ = asString;
            }
            if (c898510Z6o != null && (businessData = c898510Z6o.getBusinessData()) != null) {
                size = businessData.size();
            } else {
                size = -1;
            }
            if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
                c900380ZDtLIZIZ.LJIILIIL = size;
                if (size > 0) {
                    c900380ZDtLIZIZ.LJIJ = 0;
                } else {
                    c900380ZDtLIZIZ.LJIJ = 6;
                    c900380ZDtLIZIZ.LJIJI = 1;
                }
            }
            FragmentActivity activity = ((TopicDetailHeaderFragment) aLambdaS905S0100000_21.l0).getActivity();
            if (activity != null) {
                TopicDetailHeaderFragment topicDetailHeaderFragment = (TopicDetailHeaderFragment) aLambdaS905S0100000_21.l0;
                TopicDetailViewModel topicDetailViewModelLIZ3 = C900420ZDx.LIZ(activity);
                if ((topicDetailViewModelLIZ3 == null || topicDetailViewModelLIZ3.f == null) && (topicDetailViewModelLIZ = C900420ZDx.LIZ(activity)) != null) {
                    LogPbBean logPb = c898510Z6o.getLogPb();
                    if (logPb != null && (imprId = logPb.getImprId()) != null) {
                        str = imprId;
                    }
                    topicDetailViewModelLIZ.f = str;
                }
                topicDetailHeaderFragment.getClass();
                if (c898510Z6o != null && (businessConfigJson = c898510Z6o.getBusinessConfigJson()) != null && (asJsonObject = businessConfigJson.getAsJsonObject(MiPushMessage.KEY_EXTRA)) != null && (string = asJsonObject.toString()) != null && string.length() != 0 && (objFromJson = GsonUtil.fromJson(string, (Class<Object>) Challenge.class)) != null && (topicDetailViewModelLIZ2 = C900420ZDx.LIZ(activity)) != null && (mutableLiveDataYk1 = topicDetailViewModelLIZ2.Yk1()) != null) {
                    mutableLiveDataYk1.setValue(objFromJson);
                }
            }
            c898510Z6o.LJIIL();
            final TopicDetailHeaderFragment topicDetailHeaderFragment2 = (TopicDetailHeaderFragment) aLambdaS905S0100000_21.l0;
            C0ZF3 c0zf3 = topicDetailHeaderFragment2.e;
            if (c0zf3 != null) {
                c0zf3.t(c898510Z6o);
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TopicDetailHeaderFragment$onViewCreated$3_invoke");
            transmitHandler.post(new Runnable() { // from class: X.0ZDu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    androidx.core.util.Pair<Integer, Integer> pairLIZIZ;
                    int i;
                    int iIntValue;
                    int iIntValue2;
                    C0ZF3 c0zf32 = topicDetailHeaderFragment2.e;
                    if (c0zf32 != null) {
                        pairLIZIZ = C0MF9.LIZIZ(c0zf32.LJJIIZI());
                        Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getVisibleItemRange(...)");
                    } else {
                        pairLIZIZ = null;
                    }
                    if (pairLIZIZ != null) {
                        Integer num = pairLIZIZ.second;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer num2 = pairLIZIZ.first;
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        i = (iIntValue - iIntValue2) + 1;
                    } else {
                        i = 0;
                    }
                    Map<String, C900380ZDt> map2 = C900400ZDv.LIZ;
                    C900380ZDt c900380ZDtLIZIZ2 = C900400ZDv.LIZIZ(C900420ZDx.LIZIZ(topicDetailHeaderFragment2.getActivity()), 0);
                    c900380ZDtLIZIZ2.getClass();
                    C900380ZDt c900380ZDt2 = C900400ZDv.LIZIZ;
                    if (!Intrinsics.areEqual(c900380ZDtLIZIZ2, c900380ZDt2)) {
                        c900380ZDtLIZIZ2.LJIILJJIL = i;
                    }
                    TopicDetailHeaderFragment topicDetailHeaderFragment3 = topicDetailHeaderFragment2;
                    C898510Z6o c898510Z6o2 = c898510Z6o;
                    topicDetailHeaderFragment3.getClass();
                    int iWV = AbstractC900370ZDs.wV(i, c898510Z6o2);
                    if (!Intrinsics.areEqual(c900380ZDtLIZIZ2, c900380ZDt2)) {
                        c900380ZDtLIZIZ2.LJIILL = iWV;
                    }
                    c900380ZDtLIZIZ2.LIZLLL();
                    c900380ZDtLIZIZ2.LIZ();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS905S0100000_21 aLambdaS905S0100000_21, Object obj) {
        Object data;
        SearchCardUiInfo searchCardUiInfoObtainUiInfo;
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        Object data2;
        Object data3;
        C0YYE c0yye;
        BusinessDataItem businessDataItem;
        FeedModel feedModel = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        FeedStructModel feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) feedModel.getFlatList());
        if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof C0YYE) && (c0yye = (C0YYE) data) != null) {
            searchCardUiInfoObtainUiInfo = c0yye.obtainUiInfo();
        } else {
            searchCardUiInfoObtainUiInfo = null;
        }
        List<FeedStructModel> flatList = feedModel.getFlatList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = flatList.iterator();
        while (it.hasNext()) {
            BusinessDataItem businessDataItem2 = ((FeedStructModel) it.next()).getBusinessDataItem();
            if (businessDataItem2 != null) {
                data3 = businessDataItem2.getData();
            } else {
                data3 = null;
            }
            if ((data3 instanceof C0YYE) && data3 != null) {
                arrayList.add(data3);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            }
            C0YYE item = (C0YYE) it2.next();
            Intrinsics.checkNotNullParameter(item, "item");
            if (C0YOT.LIZ(item.obtainUiInfo())) {
                if (searchCardUiInfoObtainUiInfo != null && searchCardUiInfoObtainUiInfo.getAlignStyleLayout() == 1) {
                    item.setAlignStyleLayout(2);
                } else {
                    item.setAlignStyleLayout(1);
                }
            } else {
                item.setAlignStyleLayout(0);
            }
            searchCardUiInfoObtainUiInfo = item.obtainUiInfo();
        }
        List<FeedStructModel> flatList2 = feedModel.getFlatList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it3 = flatList2.iterator();
        while (it3.hasNext()) {
            BusinessDataItem businessDataItem3 = ((FeedStructModel) it3.next()).getBusinessDataItem();
            if (businessDataItem3 != null) {
                data2 = businessDataItem3.getData();
            } else {
                data2 = null;
            }
            if ((data2 instanceof C0YYE) && data2 != null) {
                arrayList2.add(data2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0YYE c0yye2 = (C0YYE) next;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableMultiColumn:index=");
            sb.append(i);
            sb.append(", layout=");
            SearchCardUiInfo searchCardUiInfoObtainUiInfo2 = c0yye2.obtainUiInfo();
            if (searchCardUiInfoObtainUiInfo2 != null) {
                numValueOf = Integer.valueOf(searchCardUiInfoObtainUiInfo2.getAlignStyleLayout());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", waterfall=");
            SearchCardUiInfo searchCardUiInfoObtainUiInfo3 = c0yye2.obtainUiInfo();
            if (searchCardUiInfoObtainUiInfo3 != null) {
                numValueOf2 = Integer.valueOf(searchCardUiInfoObtainUiInfo3.isWaterfallLayout());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            StringBuilderCache.release(sb);
            i = i2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(C0ZER c0zer, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zer;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[PHI: r0
      0x0053: PHI (r0v116 java.lang.Integer) = (r0v44 java.lang.Integer), (r0v51 java.lang.Integer), (r0v117 java.lang.Integer) binds: [B:198:0x0292, B:180:0x025b, B:17:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$102(kotlin.jvm.internal.ALambdaS905S0100000_21 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS905S0100000_21.invoke$102(kotlin.jvm.internal.ALambdaS905S0100000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS905S0100000_21(Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
    }
}
