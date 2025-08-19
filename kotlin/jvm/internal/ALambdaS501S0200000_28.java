package kotlin.jvm.internal;

import X.AbstractC1306010jyu;
import X.AbstractC1309490k4W;
import X.AbstractC1311060k73;
import X.AbstractC1320090kLc;
import X.AbstractC1335600kkd;
import X.AbstractC1515405pl;
import X.C01NW;
import X.C04YA;
import X.C05VE;
import X.C08C7;
import X.C0G0D;
import X.C0GJ5;
import X.C0MRZ;
import X.C0QWN;
import X.C1259590im2;
import X.C1271860j5p;
import X.C1298460jmj;
import X.C1298940jnV;
import X.C1302200jsl;
import X.C1303540juv;
import X.C1303840jvP;
import X.C1303860jvR;
import X.C1305070jxO;
import X.C1305280jxj;
import X.C1305310jxm;
import X.C1305840jyd;
import X.C1306420jzZ;
import X.C1306550jzm;
import X.C1307700k1d;
import X.C1307750k1i;
import X.C1308050k2C;
import X.C1308170k2O;
import X.C1308400k2l;
import X.C1309060k3p;
import X.C1309070k3q;
import X.C1309110k3u;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1316590kFy;
import X.C1316760kGF;
import X.C1316870kGQ;
import X.C1317490kHQ;
import X.C1317500kHR;
import X.C1318460kIz;
import X.C1319460kKb;
import X.C1319580kKn;
import X.C1319610kKq;
import X.C1319800kL9;
import X.C1319820kLB;
import X.C1319970kLQ;
import X.C1320040kLX;
import X.C1320070kLa;
import X.C1320120kLf;
import X.C1325200kTr;
import X.C1328340kYv;
import X.C1332640kfr;
import X.C1332980kgP;
import X.C1335550kkY;
import X.C1335580kkb;
import X.C1335620kkf;
import X.C1335650kki;
import X.C1336050klM;
import X.C1336080klP;
import X.C1336150klW;
import X.C1337950koQ;
import X.C1338550kpO;
import X.C1338890kpw;
import X.C1338920kpz;
import X.C1339020kq9;
import X.C1339190kqQ;
import X.C1340890ktA;
import X.C1346810l2i;
import X.C1347620l41;
import X.C1347650l44;
import X.C1349460l6z;
import X.C1453030no2;
import X.C1453160noF;
import X.C1906790zbu;
import X.C19434410tv;
import X.C1DRD;
import X.C2002107m4;
import X.C20140813kZ;
import X.C2260271DSc;
import X.C318990CVq;
import X.C549160LYx;
import X.C693630R2o;
import X.C777780UWf;
import X.C788130Up6;
import X.C821360W3v;
import X.C855730Xaq;
import X.InterfaceC1297880jln;
import X.InterfaceC1298960jnX;
import X.InterfaceC1302190jsk;
import X.InterfaceC1304000jvf;
import X.InterfaceC1306000jyt;
import X.InterfaceC1308480k2t;
import X.InterfaceC1317480kHP;
import X.InterfaceC1319930kLM;
import X.InterfaceC1347870l4Q;
import X.InterfaceC1403770mWa;
import X.InterfaceC1678510tfi;
import X.InterfaceC1726300uun;
import Y.ACListenerS28S0300000_28;
import Y.ACListenerS53S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.palette.graphics.Palette;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.component.comp.ShellViewBeforeWidget;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.notification.XrtcNotificationHostActivity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.book.book.share.BookShareToDailyDialog;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.precisefuse.BusinessTagType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor;
import com.ss.android.ugc.aweme.apibean.ShareIdResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod;
import com.ss.android.ugc.aweme.challenge.model.ChallengeCreateResponse;
import com.ss.android.ugc.aweme.challenge.model.LiveChallenge;
import com.ss.android.ugc.aweme.challenge.ui.select.search.ChallengeSearchPresenter;
import com.ss.android.ugc.aweme.choosepopup.ChoosePopupCapcutPanelFragment;
import com.ss.android.ugc.aweme.choosepopup.EventConfig;
import com.ss.android.ugc.aweme.choosepopup.ItemConfig;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.GrayLinearLayout;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptService;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.strategy.SystemRemindStrategy;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeInfo;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.discover.model.HotSpotShootModel;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.discover.model.SearchTimeLineResponse;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.DspMusicChartDataExtension;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartBottomChartAdapter;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailViewModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.creative.LPPCreatorClassFeedbackModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverGuideClickBubbleHelper;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailResponse;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.fund.redpacket.model.FavourRpEffectInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.FeedVideoRedPacketLynxPanelActivity;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.ui.FeedVideoRedPacketLynxTemplateView;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotShootSameAIStyleAB;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo;
import com.ss.android.ugc.aweme.hotspot.feedconfig.medium.MediumFeedConfig;
import com.ss.android.ugc.aweme.hotspot.feedconfig.medium.MediumSearchListResponse;
import com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotCurShowSpotPresenter;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailBottomCommentPresenter;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailPageTypePresenter;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotShootUtils;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationFavouritePresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationShootPresenter;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailInfoPresenter;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicAppendPlaylistStruct;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicInterestData;
import com.ss.android.ugc.aweme.music.model.template.InsertCommonEntranceResponse;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController;
import com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.VideoService_extension;
import com.ss.android.ugc.aweme.panel.music.MusicDetailFeedPanel;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.JumpType;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ISmartVideoAnchorService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigDSL;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.ChangeBanMusicPublishHelper;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecommendWordMob;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailDataExtension;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import com.ss.android.ugc.aweme.sticker.flashmob.FlashMobTypeExtraData;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.teen.BottomBarImage;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.model.TeenAlbumModel;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.EpisodeChoosePanelViewModel;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.TeenAlbumPresenter;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.LandscapeEpisodeChoosePanelHelper;
import com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.more.TeenMoreBehaviorFactory;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenRecommendFallbackFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.services.HomepageServiceProxy;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomeSearchLottieGuideViewModel;
import com.ss.android.ugc.aweme.teen.homepage.ui.proxy.TeenMainFragmentProxy;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.android.ugc.aweme.teen.profile.api.model.DeviceTeenResponse;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserResponse;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.intro.datamodel.TeenGuidePageAgeScopeInfoItem;
import com.ss.android.ugc.aweme.teen.profile.intro.datamodel.TeenGuidePageConfItem;
import com.ss.android.ugc.aweme.teen.profile.intro.viewmodel.Status;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendC2Fragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeFeedFragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.utils.HomeFeedSearchLottieGuideHelper;
import com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectEnhanceResponse;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeList;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailNetworkState;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailTitlePresenter;
import com.ss.android.ugc.aweme.trends.ui.TrendsDetailFragment;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallenge;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMaterial;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class ALambdaS501S0200000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(InterfaceC1298960jnX interfaceC1298960jnX, C1298940jnV c1298940jnV, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1298960jnX;
        this.l0 = c1298940jnV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1308170k2O c1308170k2O, C1308050k2C c1308050k2C, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1308170k2O;
        this.l0 = c1308050k2C;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1309110k3u c1309110k3u, C1311310k7S c1311310k7S, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1309110k3u;
        this.l0 = c1311310k7S;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(AbstractC1309490k4W abstractC1309490k4W, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC1309490k4W;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(AbstractC1311060k73 abstractC1311060k73, BottomBarImage bottomBarImage, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC1311060k73;
        this.l0 = bottomBarImage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(C1316590kFy c1316590kFy, C1316590kFy c1316590kFy2, C1318460kIz<Long, C1317500kHR> c1318460kIz) {
        super(1);
        this.$t = c1318460kIz;
        this.l0 = c1316590kFy;
        this.l1 = c1316590kFy2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(C1319580kKn c1319580kKn, C1319580kKn c1319580kKn2, Function1<? super HotSearchListResponse, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c1319580kKn;
        this.l0 = c1319580kKn2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1319800kL9 c1319800kL9, HotSpotParam hotSpotParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1319800kL9;
        this.l0 = hotSpotParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1319820kLB c1319820kLB, HotSpotDetailBottomCommentPresenter hotSpotDetailBottomCommentPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1319820kLB;
        this.l1 = hotSpotDetailBottomCommentPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1328340kYv c1328340kYv, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1328340kYv;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1332640kfr c1332640kfr, Challenge challenge, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1332640kfr;
        this.l0 = challenge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1332980kgP c1332980kgP, LiveCircleItem liveCircleItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1332980kgP;
        this.l0 = liveCircleItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1335620kkf c1335620kkf, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1335620kkf;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1336050klM c1336050klM, C1338920kpz c1338920kpz, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1336050klM;
        this.l0 = c1338920kpz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1338890kpw c1338890kpw, TrendsDetail trendsDetail, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1338890kpw;
        this.l1 = trendsDetail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1339020kq9 c1339020kq9, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1339020kq9;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C1340890ktA c1340890ktA, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1340890ktA;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(C19434410tv c19434410tv, String[] strArr, int i) {
        super(1);
        this.$t = i;
        this.l1 = c19434410tv;
        this.l0 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(Activity activity, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(Activity activity, EditConfig.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(Context context, LPPCreatorClassFeedbackModule lPPCreatorClassFeedbackModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = lPPCreatorClassFeedbackModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(View view, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(FragmentActivity fragmentActivity, ShellViewBeforeWidget shellViewBeforeWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = shellViewBeforeWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(FragmentActivity fragmentActivity, TeenBaseFallbackFragment teenBaseFallbackFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = teenBaseFallbackFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(FragmentActivity fragmentActivity, TeenRecommendFallbackFragment teenRecommendFallbackFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = teenRecommendFallbackFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(InitScene initScene, InterfaceC1302190jsk interfaceC1302190jsk, int i) {
        super(1);
        this.$t = i;
        this.l0 = initScene;
        this.l1 = interfaceC1302190jsk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(XrtcNotificationHostActivity xrtcNotificationHostActivity, Intent intent, int i) {
        super(1);
        this.$t = i;
        this.l1 = xrtcNotificationHostActivity;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(BookShareToDailyDialog bookShareToDailyDialog, DoubleBallLoadingDialog doubleBallLoadingDialog, int i) {
        super(1);
        this.$t = i;
        this.l1 = bookShareToDailyDialog;
        this.l0 = doubleBallLoadingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(DitoFragment ditoFragment, DitoFragment ditoFragment2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = ditoFragment;
        this.l0 = ditoFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(MovieTagFeedsAnchor movieTagFeedsAnchor, MovieTagFeedsAnchor movieTagFeedsAnchor2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = movieTagFeedsAnchor;
        this.l0 = movieTagFeedsAnchor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(RecordParamMethod recordParamMethod, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordParamMethod;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(ChallengeSearchPresenter challengeSearchPresenter, Challenge challenge, int i) {
        super(1);
        this.$t = i;
        this.l1 = challengeSearchPresenter;
        this.l0 = challenge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(ChoosePopupCapcutPanelFragment choosePopupCapcutPanelFragment, ItemConfig itemConfig, int i) {
        super(1);
        this.$t = i;
        this.l1 = choosePopupCapcutPanelFragment;
        this.l0 = itemConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(SystemRemindStrategy systemRemindStrategy, SystemRemindStrategy systemRemindStrategy2, Lazy<Boolean> lazy) {
        super(1);
        this.$t = lazy;
        this.l1 = systemRemindStrategy;
        this.l0 = systemRemindStrategy2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(BaseUserMaskLayout baseUserMaskLayout, C1316760kGF c1316760kGF, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseUserMaskLayout;
        this.l0 = c1316760kGF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(HotSearchItem hotSearchItem, HotSpotViewHolder hotSpotViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = hotSearchItem;
        this.l1 = hotSpotViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(HotSpotShootModel hotSpotShootModel, HotSpotShootModel hotSpotShootModel2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = hotSpotShootModel;
        this.l1 = hotSpotShootModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(MusicChartDetailViewModel musicChartDetailViewModel, MusicChartBottomChartAdapter musicChartBottomChartAdapter, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicChartDetailViewModel;
        this.l1 = musicChartBottomChartAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(FeedMusicCoverPresenterNew feedMusicCoverPresenterNew, FeedMusicCoverPresenterNew feedMusicCoverPresenterNew2, Observer<Boolean> observer) {
        super(1);
        this.$t = observer;
        this.l1 = feedMusicCoverPresenterNew;
        this.l0 = feedMusicCoverPresenterNew2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(FlashMobDetailBottomSheet flashMobDetailBottomSheet, C05VE c05ve, int i) {
        super(1);
        this.$t = i;
        this.l1 = flashMobDetailBottomSheet;
        this.l0 = c05ve;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(FlashMobDetailBottomSheet flashMobDetailBottomSheet, FlashMobTypeExtraData flashMobTypeExtraData, int i) {
        super(1);
        this.$t = i;
        this.l1 = flashMobDetailBottomSheet;
        this.l0 = flashMobTypeExtraData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(FeedVideoRedPacketLynxPanelActivity feedVideoRedPacketLynxPanelActivity, FeedVideoRedPacketLynxTemplateView feedVideoRedPacketLynxTemplateView, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedVideoRedPacketLynxPanelActivity;
        this.l0 = feedVideoRedPacketLynxTemplateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(HotSpotRepo hotSpotRepo, C1320120kLf c1320120kLf, int i) {
        super(1);
        this.$t = i;
        this.l1 = hotSpotRepo;
        this.l0 = c1320120kLf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(HotSpotCurShowSpotPresenter hotSpotCurShowSpotPresenter, C1319820kLB c1319820kLB, int i) {
        super(1);
        this.$t = i;
        this.l1 = hotSpotCurShowSpotPresenter;
        this.l0 = c1319820kLB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(HotSpotDetailPageTypePresenter hotSpotDetailPageTypePresenter, C1319820kLB c1319820kLB, int i) {
        super(1);
        this.$t = i;
        this.l1 = hotSpotDetailPageTypePresenter;
        this.l0 = c1319820kLB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(HotSpotMainViewModel hotSpotMainViewModel, HotSpotMainViewModel hotSpotMainViewModel2, Function1<? super SearchTimeLineResponse, ? extends CopyOnWriteArrayList<HotSearchItem>> function1) {
        super(1);
        this.$t = function1;
        this.l1 = hotSpotMainViewModel;
        this.l0 = hotSpotMainViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(LACompilationFavouritePresenter lACompilationFavouritePresenter, C20140813kZ c20140813kZ, int i) {
        super(1);
        this.$t = i;
        this.l1 = lACompilationFavouritePresenter;
        this.l0 = c20140813kZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(LACompilationShootPresenter lACompilationShootPresenter, C20140813kZ c20140813kZ, int i) {
        super(1);
        this.$t = i;
        this.l1 = lACompilationShootPresenter;
        this.l0 = c20140813kZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(VideoCutDetailInfoPresenter videoCutDetailInfoPresenter, C1325200kTr c1325200kTr, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoCutDetailInfoPresenter;
        this.l0 = c1325200kTr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(Music music, C1336150klW c1336150klW, int i) {
        super(1);
        this.$t = i;
        this.l0 = music;
        this.l1 = c1336150klW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(Music music, MusicDetailFeedPanel musicDetailFeedPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = music;
        this.l1 = musicDetailFeedPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(MusicDetailBottomController musicDetailBottomController, MusicModel musicModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicDetailBottomController;
        this.l0 = musicModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView, LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = lunaMusicDetailHeadMainMusicView;
        this.l0 = lunaMusicDetailHeadMainMusicView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(MusicDetailHeadPresenter musicDetailHeadPresenter, Music music, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicDetailHeadPresenter;
        this.l0 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(MusicDetailHeadPresenter musicDetailHeadPresenter, MusicDetailPlayerVM musicDetailPlayerVM, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicDetailHeadPresenter;
        this.l0 = musicDetailPlayerVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(MusicDetailInterestViewHolder musicDetailInterestViewHolder, MusicDetailFragmentData musicDetailFragmentData, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicDetailInterestViewHolder;
        this.l0 = musicDetailFragmentData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(IAVServiceProxy iAVServiceProxy, ChangeBanMusicPublishHelper changeBanMusicPublishHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = iAVServiceProxy;
        this.l1 = changeBanMusicPublishHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(FlashMobDetailViewModel flashMobDetailViewModel, FlashMobDetailViewModel flashMobDetailViewModel2, List<String> list) {
        super(1);
        this.$t = list;
        this.l1 = flashMobDetailViewModel;
        this.l0 = flashMobDetailViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(StickerPropDetailFragment stickerPropDetailFragment, StickerPropDetailFragment stickerPropDetailFragment2, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = stickerPropDetailFragment;
        this.l0 = stickerPropDetailFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(HalfStickerPropDetailFragment halfStickerPropDetailFragment, HalfStickerPropDetailFragment halfStickerPropDetailFragment2, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = halfStickerPropDetailFragment;
        this.l0 = halfStickerPropDetailFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(EpisodeChoosePanelViewModel episodeChoosePanelViewModel, C1306550jzm c1306550jzm, int i) {
        super(1);
        this.$t = i;
        this.l1 = episodeChoosePanelViewModel;
        this.l0 = c1306550jzm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TeenAlbumPresenter teenAlbumPresenter, C1306550jzm c1306550jzm, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenAlbumPresenter;
        this.l0 = c1306550jzm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TeenBaseComponentActivity teenBaseComponentActivity, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenBaseComponentActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TeenBaseFeedViewHolder teenBaseFeedViewHolder, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenBaseFeedViewHolder;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TeenMoreBehaviorFactory teenMoreBehaviorFactory, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenMoreBehaviorFactory;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TeenMainFragmentProxy teenMainFragmentProxy, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenMainFragmentProxy;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TeenSubscribeFeedFragment teenSubscribeFeedFragment, C1307700k1d c1307700k1d, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenSubscribeFeedFragment;
        this.l0 = c1307700k1d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(HomeFeedSearchLottieGuideHelper homeFeedSearchLottieGuideHelper, AbstractC1306010jyu abstractC1306010jyu, int i) {
        super(1);
        this.$t = i;
        this.l1 = homeFeedSearchLottieGuideHelper;
        this.l0 = abstractC1306010jyu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TrendsDetailFragment trendsDetailFragment, RecyclerView recyclerView, int i) {
        super(1);
        this.$t = i;
        this.l1 = trendsDetailFragment;
        this.l0 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TrendsDetailViewModel trendsDetailViewModel, TrendsDetailActivityPageData trendsDetailActivityPageData, int i) {
        super(1);
        this.$t = i;
        this.l1 = trendsDetailViewModel;
        this.l0 = trendsDetailActivityPageData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TrendsDetailMusicCardViewHolder trendsDetailMusicCardViewHolder, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = trendsDetailMusicCardViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(TrendsDetailMusicCardViewHolder trendsDetailMusicCardViewHolder, MusicAppendPlaylistStruct musicAppendPlaylistStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = trendsDetailMusicCardViewHolder;
        this.l0 = musicAppendPlaylistStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(SearchSugChallengeList searchSugChallengeList, SearchSugChallenge searchSugChallenge, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchSugChallengeList;
        this.l0 = searchSugChallenge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(Integer num, HashTagMobHelper hashTagMobHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = num;
        this.l1 = hashTagMobHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayList2, HotSpotMainViewModel hotSpotMainViewModel) {
        super(1);
        this.$t = hotSpotMainViewModel;
        this.l0 = copyOnWriteArrayList;
        this.l1 = copyOnWriteArrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(Function1 function1, Function1<? super Boolean, Unit> function12, AbsGuideFillFlowManager absGuideFillFlowManager) {
        super(1);
        this.$t = absGuideFillFlowManager;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(Function1 function1, Function1<? super String, Unit> function12, Function1<? super Throwable, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS501S0200000_28(Function2 function2, Function2<? super List<? extends HotSearchItem>, ? super Boolean, Unit> function22, MediumFeedConfig mediumFeedConfig) {
        super(1);
        this.$t = mediumFeedConfig;
        this.l0 = function2;
        this.l1 = function22;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((AbstractC1309490k4W) aLambdaS501S0200000_28.l1).LJII((Aweme) aLambdaS501S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((InterfaceC1403770mWa) obj).onViewCreated((View) aLambdaS501S0200000_28.l1, (Bundle) aLambdaS501S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((InterfaceC1403770mWa) obj).onViewCreated((View) aLambdaS501S0200000_28.l1, (Bundle) aLambdaS501S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((InterfaceC1403770mWa) obj).onViewCreated((View) aLambdaS501S0200000_28.l1, (Bundle) aLambdaS501S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((InterfaceC1403770mWa) obj).onViewCreated((View) aLambdaS501S0200000_28.l1, (Bundle) aLambdaS501S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbstractC1309490k4W) aLambdaS501S0200000_28.l1).LJIIJ((Aweme) aLambdaS501S0200000_28.l0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        TrendsCollectEnhanceResponse response = (TrendsCollectEnhanceResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return new C1336080klP((C1336050klM) aLambdaS501S0200000_28.l1, (C1338920kpz) aLambdaS501S0200000_28.l0, response);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Throwable th = (Throwable) obj;
        TrendsDetailViewModel trendsDetailViewModel = (TrendsDetailViewModel) aLambdaS501S0200000_28.l1;
        Intrinsics.checkNotNull(th);
        trendsDetailViewModel.Zk1(th, (TrendsDetailActivityPageData) aLambdaS501S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((TrendsDetailMusicCardViewHolder) aLambdaS501S0200000_28.l1).u2(bool.booleanValue(), false, (MusicAppendPlaylistStruct) aLambdaS501S0200000_28.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        boolean z;
        Challenge challenge = (Challenge) obj;
        C1332640kfr c1332640kfr = (C1332640kfr) aLambdaS501S0200000_28.l1;
        if (challenge != null && Intrinsics.areEqual(challenge, (Challenge) aLambdaS501S0200000_28.l0)) {
            z = true;
        } else {
            z = false;
        }
        c1332640kfr.i2(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        boolean z;
        LiveCircleItem liveCircleItem = (LiveCircleItem) obj;
        C1332980kgP c1332980kgP = (C1332980kgP) aLambdaS501S0200000_28.l1;
        if (liveCircleItem != null && Intrinsics.areEqual(liveCircleItem, (LiveCircleItem) aLambdaS501S0200000_28.l0)) {
            z = true;
        } else {
            z = false;
        }
        c1332980kgP.h2(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        Function1<? super Context, Unit> function1 = ((C1328340kYv) aLambdaS501S0200000_28.l1).LJ.LIZIZ;
        if (function1 != null) {
            function1.invoke((Activity) aLambdaS501S0200000_28.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        InterfaceC1317480kHP it = (InterfaceC1317480kHP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ(new C1317490kHQ(new Date(), (C1316590kFy) aLambdaS501S0200000_28.l0, (C1318460kIz) aLambdaS501S0200000_28.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Aweme aweme = (Aweme) obj;
        ALog.i("BaseUserMaskLayout", "request aweme succeed");
        BaseUserMaskLayout baseUserMaskLayout = (BaseUserMaskLayout) aLambdaS501S0200000_28.l1;
        Intrinsics.checkNotNull(aweme);
        baseUserMaskLayout.LJ(aweme, (C1316760kGF) aLambdaS501S0200000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((HotSpotDetailPageTypePresenter) aLambdaS501S0200000_28.l1).V((C1319820kLB) aLambdaS501S0200000_28.l0);
        HotSpotDetailPageTypePresenter hotSpotDetailPageTypePresenter = (HotSpotDetailPageTypePresenter) aLambdaS501S0200000_28.l1;
        C1319820kLB c1319820kLB = (C1319820kLB) aLambdaS501S0200000_28.l0;
        hotSpotDetailPageTypePresenter.getClass();
        HotSpotDetailPageTypePresenter.W(c1319820kLB);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((HotSpotDetailPageTypePresenter) aLambdaS501S0200000_28.l1).V((C1319820kLB) aLambdaS501S0200000_28.l0);
        HotSpotDetailPageTypePresenter hotSpotDetailPageTypePresenter = (HotSpotDetailPageTypePresenter) aLambdaS501S0200000_28.l1;
        C1319820kLB c1319820kLB = (C1319820kLB) aLambdaS501S0200000_28.l0;
        hotSpotDetailPageTypePresenter.getClass();
        HotSpotDetailPageTypePresenter.W(c1319820kLB);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((BookShareToDailyDialog) aLambdaS501S0200000_28.l1).dismissDialog((DoubleBallLoadingDialog) aLambdaS501S0200000_28.l0);
        BookShareToDailyDialog bookShareToDailyDialog = (BookShareToDailyDialog) aLambdaS501S0200000_28.l1;
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        bookShareToDailyDialog.handleFailed(message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        HotSearchListResponse it = (HotSearchListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1319580kKn) aLambdaS501S0200000_28.l1).Zk1(it, (Function1) aLambdaS501S0200000_28.l0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Aweme aweme;
        LACompilationFavouritePresenter lACompilationFavouritePresenter = (LACompilationFavouritePresenter) aLambdaS501S0200000_28.l1;
        C20140813kZ c20140813kZ = (C20140813kZ) aLambdaS501S0200000_28.l0;
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        lACompilationFavouritePresenter.d0(aweme);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        LACompilationShootPresenter lACompilationShootPresenter = (LACompilationShootPresenter) aLambdaS501S0200000_28.l1;
        C20140813kZ c20140813kZ = (C20140813kZ) aLambdaS501S0200000_28.l0;
        if (c20140813kZ != null) {
            c20140813kZ.getAweme();
        }
        lACompilationShootPresenter.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((MaterialStruct) aLambdaS501S0200000_28.l0).LJIIZILJ(Long.valueOf(((Number) obj).longValue()));
        ((MaterialDetailActivity) aLambdaS501S0200000_28.l1).F = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ((MaterialStruct) aLambdaS501S0200000_28.l0).LJIIZILJ(Long.valueOf(((Number) obj).longValue()));
        ((MaterialDetailActivity) aLambdaS501S0200000_28.l1).F = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        IExternalService call = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(call, "$this$call");
        final Activity activity = (Activity) aLambdaS501S0200000_28.l0;
        final EditConfig.Builder builder = (EditConfig.Builder) aLambdaS501S0200000_28.l1;
        call.asyncService(activity, "record_screen", new IExternalService.ServiceLoadCallback() { // from class: X.0l66
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                try {
                    VideoService_extension.startEdit(service.uiService().editService(), activity, builder.build(), new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId()));
                } catch (OfgException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.MiniGameBaseLibDependImpl$videoCut$1$1", "olo", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    if (!activity.isFinishing()) {
                        activity.finish();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startEdit error appid:");
                    sb.append(e.getMessage());
                    BdpLogger.e("BaseLibDependImpl", StringBuilderCache.release(sb));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final MusicDetailBottomController musicDetailBottomController = (MusicDetailBottomController) aLambdaS501S0200000_28.l1;
        final MusicModel musicModel = (MusicModel) aLambdaS501S0200000_28.l0;
        execute.asyncService("MusicDetail", new SimpleServiceLoadCallback() { // from class: X.0knn
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                MusicDetailBottomController musicDetailBottomController2 = musicDetailBottomController;
                MusicModel mergedMusicModel = musicModel;
                if (musicDetailBottomController2.LIZIZ.getUseMergeMusic() && musicDetailBottomController2.LIZIZ.getMergedMusicModel() != null) {
                    mergedMusicModel = musicDetailBottomController2.LIZIZ.getMergedMusicModel();
                    Intrinsics.checkNotNull(mergedMusicModel);
                }
                FragmentActivity fragmentActivity = musicDetailBottomController2.LIZ;
                String str = musicDetailBottomController2.LJFF;
                MusicDetailFragmentData musicDetailFragmentData = musicDetailBottomController2.LIZIZ;
                String strLIZIZ = musicDetailBottomController2.LJIIIZ;
                if (strLIZIZ == null) {
                    strLIZIZ = MusicDetailShootUtils.LIZIZ(0, musicDetailBottomController2.LIZIZ.getStickerIds());
                }
                MusicDetailShootUtils.LIZLLL(service, fragmentActivity, mergedMusicModel, str, musicDetailFragmentData, null, new RecordPresetResource(strLIZIZ, musicDetailBottomController2.LJFF(), null, mergedMusicModel, musicDetailBottomController2.LIZIZ.getAwemeId(), MusicDetailShootUtils.LIZIZ(1, musicDetailBottomController2.LIZIZ.getCustomizedPropInfo()), musicDetailBottomController2.LIZJ.LJ, musicDetailBottomController2.LIZIZ.getImageTemplateId(), musicDetailBottomController2.LJIIJ, null, musicDetailBottomController2.LIZIZ.getEffectSocialData(), null), "click_music_publish", musicDetailBottomController2.LIZJ.LJII, musicDetailBottomController2.LJIIJJI, musicDetailBottomController2.LJIIL);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        C318990CVq c318990CVq = (C318990CVq) obj;
        if (c318990CVq != null) {
            ((LunaMusicDetailHeadMainMusicView) aLambdaS501S0200000_28.l1).F = c318990CVq;
            ((Function0) aLambdaS501S0200000_28.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        MusicDetailHeadPresenter musicDetailHeadPresenter = (MusicDetailHeadPresenter) aLambdaS501S0200000_28.l1;
        if (musicDetailHeadPresenter.LJIILJJIL) {
            musicDetailHeadPresenter.LIZIZ.LIZJ(jLongValue, ((Music) aLambdaS501S0200000_28.l0).trendMusicStartTime);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        MusicDetailInterestViewHolder.l2((MusicDetailInterestViewHolder) aLambdaS501S0200000_28.l1, (MusicDetailFragmentData) aLambdaS501S0200000_28.l0, ((Number) obj).intValue() + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        InsertCommonEntranceResponse insertCommonEntranceResponseLIZ;
        if (((MusicDetail) obj) != null) {
            MusicDetailInterestViewHolder musicDetailInterestViewHolder = (MusicDetailInterestViewHolder) aLambdaS501S0200000_28.l1;
            MusicInterestData musicInterestData = musicDetailInterestViewHolder.f;
            if (musicInterestData != null) {
                insertCommonEntranceResponseLIZ = musicInterestData.LIZ();
            } else {
                insertCommonEntranceResponseLIZ = null;
            }
            musicDetailInterestViewHolder.r2(insertCommonEntranceResponseLIZ, (MusicDetailFragmentData) aLambdaS501S0200000_28.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final MovieTagFeedsAnchor movieTagFeedsAnchor = (MovieTagFeedsAnchor) aLambdaS501S0200000_28.l1;
        Activity activity = movieTagFeedsAnchor.B;
        final Function0 function0 = (Function0) aLambdaS501S0200000_28.l0;
        execute.asyncService(activity, "smart_video_anchor", new IExternalService.ServiceLoadCallback() { // from class: X.0ksN
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                ISmartVideoAnchorService iSmartVideoAnchorServiceSmartVideoAnchorService = execute.smartVideoAnchorService();
                MovieTagFeedsAnchor movieTagFeedsAnchor2 = movieTagFeedsAnchor;
                Activity activity2 = movieTagFeedsAnchor2.B;
                Aweme aweme = movieTagFeedsAnchor2.l;
                String str = movieTagFeedsAnchor2.f8601J;
                String str2 = movieTagFeedsAnchor2.C;
                if (str2 == null) {
                    str2 = "";
                }
                iSmartVideoAnchorServiceSmartVideoAnchorService.clickAnchor(activity2, aweme, str, str2, function0);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        TrendsCollectEnhanceResponse response = (TrendsCollectEnhanceResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return new C1336080klP((C1336050klM) aLambdaS501S0200000_28.l1, (C1338920kpz) aLambdaS501S0200000_28.l0, response);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        Function1<? super Context, Unit> function1 = ((C1340890ktA) aLambdaS501S0200000_28.l1).LJ.LIZIZ;
        if (function1 != null) {
            function1.invoke((Activity) aLambdaS501S0200000_28.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ((TeenBaseComponentActivity) aLambdaS501S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        TeenBaseFeedViewHolder teenBaseFeedViewHolder = (TeenBaseFeedViewHolder) aLambdaS501S0200000_28.l1;
        Aweme aweme = teenBaseFeedViewHolder.x;
        if (aweme != null) {
            C1308400k2l.LIZ((FragmentActivity) aLambdaS501S0200000_28.l0);
            teenBaseFeedViewHolder.LJIIJ(aweme);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS501S0200000_28.l0;
        final TeenBaseFallbackFragment teenBaseFallbackFragment = (TeenBaseFallbackFragment) aLambdaS501S0200000_28.l1;
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0jyW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (zBooleanValue) {
                    String str = TeenPluginManager.LIZ;
                    TeenPluginManager.LIZLLL(fragmentActivity);
                } else {
                    DmtStatusView dmtStatusView = teenBaseFallbackFragment.d;
                    if (dmtStatusView == null) {
                        return;
                    }
                    dmtStatusView.showError();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS501S0200000_28.l0;
        final TeenRecommendFallbackFragment teenRecommendFallbackFragment = (TeenRecommendFallbackFragment) aLambdaS501S0200000_28.l1;
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0jyX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (zBooleanValue) {
                    String str = TeenPluginManager.LIZ;
                    TeenPluginManager.LIZLLL(fragmentActivity);
                } else {
                    teenRecommendFallbackFragment.q.sendEmptyMessageDelayed(1, 15000L);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((InterfaceC1298960jnX) aLambdaS501S0200000_28.l1).LIZLLL(System.currentTimeMillis());
        if (zBooleanValue) {
            C1298940jnV c1298940jnV = (C1298940jnV) aLambdaS501S0200000_28.l0;
            c1298940jnV.a = 1;
            c1298940jnV.post(null, null);
        } else {
            C1298940jnV c1298940jnV2 = (C1298940jnV) aLambdaS501S0200000_28.l0;
            c1298940jnV2.a = 0;
            c1298940jnV2.post(null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        POIModel pOIModel = (POIModel) obj;
        Intrinsics.checkNotNullParameter(pOIModel, "<this>");
        String strOptString = ((JSONObject) aLambdaS501S0200000_28.l0).optString("poi_name");
        pOIModel.setSelectPoiId(pOIModel.getPoiId());
        pOIModel.setSelectPoiName(strOptString);
        pOIModel.setSourcePoiId(pOIModel.getPoiId());
        pOIModel.setSourcePoiName(strOptString);
        pOIModel.setPoiRatingId(((RecordParamMethod) aLambdaS501S0200000_28.l1).e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ChoosePopupCapcutPanelFragment choosePopupCapcutPanelFragment = (ChoosePopupCapcutPanelFragment) aLambdaS501S0200000_28.l1;
        if (!choosePopupCapcutPanelFragment.clickMobReported) {
            choosePopupCapcutPanelFragment.clickMobReported = true;
            EventConfig clickEvent = ((ItemConfig) aLambdaS501S0200000_28.l0).getClickEvent();
            if (clickEvent != null) {
                clickEvent.mob$follow_shot_impl_release();
            }
        }
        ((ChoosePopupCapcutPanelFragment) aLambdaS501S0200000_28.l1).onCapcutClicked();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        List<HotSearchItem> wordList;
        HotSearchItem hotSearchItem;
        MediumSearchListResponse mediumSearchListResponse = (MediumSearchListResponse) obj;
        ((Function2) aLambdaS501S0200000_28.l0).invoke(mediumSearchListResponse.getWordList(), Boolean.valueOf(mediumSearchListResponse.getHasMore()));
        ((MediumFeedConfig) aLambdaS501S0200000_28.l1).LIZIZ = mediumSearchListResponse.getOffset();
        if (!mediumSearchListResponse.getHasMore() && (wordList = mediumSearchListResponse.getWordList()) != null && (hotSearchItem = (HotSearchItem) CollectionsKt___CollectionsKt.lastOrNull((List) wordList)) != null) {
            hotSearchItem.setLastSpotInBoard(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        SearchTimeLineResponse it = (SearchTimeLineResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((HotSpotMainViewModel) aLambdaS501S0200000_28.l1).v = it.getHasMore();
        C1320070kLa c1320070kLa = ((HotSpotMainViewModel) aLambdaS501S0200000_28.l1).c;
        if (c1320070kLa != null) {
            c1320070kLa.ql1((CopyOnWriteArrayList) ((Function1) aLambdaS501S0200000_28.l0).invoke(it), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((VideoCutDetailInfoPresenter) aLambdaS501S0200000_28.l1).getQuery().find(R.id.pkd).view(), new ACListenerS28S0300000_28((User) obj, (C1325200kTr) aLambdaS501S0200000_28.l0, (VideoCutDetailInfoPresenter) aLambdaS501S0200000_28.l1, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        C1906790zbu it = (C1906790zbu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoFragment ditoFragment = (DitoFragment) aLambdaS501S0200000_28.l1;
        Intrinsics.checkNotNullParameter(ditoFragment, "<this>");
        View view = ditoFragment.getView();
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = ditoFragment.getView();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ((Function0) aLambdaS501S0200000_28.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String shareId = ((ShareIdResponse) obj).getShareId();
        if (shareId != null) {
            Function1 function1 = (Function1) aLambdaS501S0200000_28.l1;
            if (function1 != null) {
                function1.invoke(shareId);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS501S0200000_28.l0;
            if (function12 != null) {
                function12.invoke(new Throwable("bad share id response"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final ALambdaS501S0200000_28 aLambdaS501S0200000_282 = new ALambdaS501S0200000_28((LunaMusicDetailHeadMainMusicView) aLambdaS501S0200000_28.l1, (LunaMusicDetailHeadMainMusicView) aLambdaS501S0200000_28.l0, (Function0<Unit>) 52);
        Palette.from(it).LIZJ(new InterfaceC1678510tfi() { // from class: X.0ko9
            @Override // X.InterfaceC1678510tfi
            public final void LIZ(Palette palette) {
                Palette.Swatch dominantSwatch;
                if (palette != null && (dominantSwatch = palette.getDominantSwatch()) != null) {
                    Function1<C318990CVq, Unit> function1 = aLambdaS501S0200000_282;
                    float[] hsl = dominantSwatch.getHsl();
                    Intrinsics.checkNotNullExpressionValue(hsl, "getHsl(...)");
                    float f = hsl[0];
                    float f2 = hsl[1];
                    float f3 = hsl[2];
                    float f4 = 1;
                    float fMin = (f2 * Math.min(f3, f4 - f3)) + f3;
                    float f5 = 0.0f;
                    if (fMin != 0.0f) {
                        f5 = 2 * (f4 - (f3 / fMin));
                    }
                    float[] fArr = {f, f5, fMin};
                    int iHSVToColor = Color.HSVToColor(fArr);
                    if (fArr[1] >= 90.0f) {
                        fArr[1] = 90.0f;
                    }
                    if (fArr[2] >= 70.0f) {
                        fArr[2] = 70.0f;
                    }
                    if (fArr[2] <= 85.0f) {
                        fArr[2] = 85.0f;
                    }
                    Integer numValueOf = Integer.valueOf(Color.HSVToColor(fArr));
                    if (fArr[2] <= 60.0f) {
                        fArr[2] = 60.0f;
                    }
                    function1.invoke(new C318990CVq(Integer.valueOf(Color.HSVToColor(fArr)), numValueOf, Integer.valueOf(iHSVToColor)));
                    return;
                }
                aLambdaS501S0200000_282.invoke(null);
                EnsureManager.ensureNotReachHere("getCalculateColor: palette failed");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Long value;
        long jLongValue = ((Number) obj).longValue();
        if (((MusicDetailHeadPresenter) aLambdaS501S0200000_28.l1).LJIILJJIL && (value = ((MusicDetailPlayerVM) aLambdaS501S0200000_28.l0).c.getValue()) != null) {
            ((MusicDetailHeadPresenter) aLambdaS501S0200000_28.l1).LIZIZ.LIZJ(value.longValue(), jLongValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        MusicDetailInterestViewHolder musicDetailInterestViewHolder = (MusicDetailInterestViewHolder) aLambdaS501S0200000_28.l1;
        MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS501S0200000_28.l0;
        int i = iIntValue + 1;
        Integer num = musicDetailInterestViewHolder.s;
        Intrinsics.checkNotNull(num);
        musicDetailInterestViewHolder.p2("trends_page_mimic_entrance_show", musicDetailFragmentData, num.intValue(), i, MapsKt__MapsKt.emptyMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        MusicDetailInterestViewHolder musicDetailInterestViewHolder = (MusicDetailInterestViewHolder) aLambdaS501S0200000_28.l1;
        musicDetailInterestViewHolder.p2("trends_page_detail_activity_show", (MusicDetailFragmentData) aLambdaS501S0200000_28.l0, 4, iIntValue + 1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", musicDetailInterestViewHolder.n)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        EventBusWrapper.post(new C1335550kkY(1, ((Music) aLambdaS501S0200000_28.l0).convertToMusicModel()));
        ((MusicDetailFeedPanel) aLambdaS501S0200000_28.l1).Q(1, 1, System.currentTimeMillis() - ((MusicDetailFeedPanel) aLambdaS501S0200000_28.l1).u4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        EventBusWrapper.post(new C1335550kkY(0, ((Music) aLambdaS501S0200000_28.l0).convertToMusicModel()));
        ((MusicDetailFeedPanel) aLambdaS501S0200000_28.l1).Q(0, 1, System.currentTimeMillis() - ((MusicDetailFeedPanel) aLambdaS501S0200000_28.l1).u4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        EventBusWrapper.post(new C1335550kkY(1, ((Music) aLambdaS501S0200000_28.l0).convertToMusicModel()));
        ((C1336150klW) aLambdaS501S0200000_28.l1).S(1, 1, System.currentTimeMillis() - ((C1336150klW) aLambdaS501S0200000_28.l1).A4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        EventBusWrapper.post(new C1335550kkY(0, ((Music) aLambdaS501S0200000_28.l0).convertToMusicModel()));
        ((C1336150klW) aLambdaS501S0200000_28.l1).S(0, 1, System.currentTimeMillis() - ((C1336150klW) aLambdaS501S0200000_28.l1).A4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.legacyService().legacyRouterService().provideRouterIntentParser().parserToDraftBox((Activity) aLambdaS501S0200000_28.l0, (Uri) aLambdaS501S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ApiException apiException;
        Throwable th = (Throwable) obj;
        EpisodeChoosePanelViewModel episodeChoosePanelViewModel = (EpisodeChoosePanelViewModel) aLambdaS501S0200000_28.l1;
        int i = ((C1306550jzm) aLambdaS501S0200000_28.l0).LIZJ;
        Integer numValueOf = null;
        if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null) {
            numValueOf = Integer.valueOf(apiException.getErrorCode());
        }
        episodeChoosePanelViewModel.cl1(i, -2, numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ApiException apiException;
        Throwable th = (Throwable) obj;
        TeenAlbumPresenter teenAlbumPresenter = (TeenAlbumPresenter) aLambdaS501S0200000_28.l1;
        int i = ((C1306550jzm) aLambdaS501S0200000_28.l0).LIZJ;
        Integer numValueOf = null;
        if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null) {
            numValueOf = Integer.valueOf(apiException.getErrorCode());
        }
        teenAlbumPresenter.LJI(i, -2, numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS501S0200000_28.l0;
        final Uri uri = (Uri) aLambdaS501S0200000_28.l1;
        execute.asyncService(activity, "deep_link_publish_video", new IExternalService.ServiceLoadCallback() { // from class: X.0l1v
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                execute.legacyService().legacyRouterService().provideRouterIntentParser().handlePublishVideoRouteUri(activity, uri, JumpType.REVIEW_VIDEO);
            }
        });
        String name = execute.classnameService().getVideoPublishActivityClass().getName();
        C1271860j5p.LIZJ((Uri) aLambdaS501S0200000_28.l1, name);
        return name;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Throwable th = (Throwable) obj;
        ((C1309110k3u) aLambdaS501S0200000_28.l1).LJIIZILJ();
        C1311300k7R.LIZ(0, ((C1311310k7S) aLambdaS501S0200000_28.l0).LIZ, th.getMessage());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Throwable th = (Throwable) obj;
        ((C1309110k3u) aLambdaS501S0200000_28.l1).LJIILLIIL(R.string.__res_0x7f118868);
        ((C1309110k3u) aLambdaS501S0200000_28.l1).LJIIZILJ();
        C1311300k7R.LIZ(0, ((C1311310k7S) aLambdaS501S0200000_28.l0).LIZ, th.getMessage());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        int i;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                i = R.string.__res_0x7f118846;
            } else {
                i = R.string.__res_0x7f118881;
            }
            ((TeenMoreBehaviorFactory) aLambdaS501S0200000_28.l1).getClass();
            TeenMoreBehaviorFactory.LJ(i);
            EventBusWrapper.post(new C1305310jxm((Aweme) aLambdaS501S0200000_28.l0, ((TeenMoreBehaviorFactory) aLambdaS501S0200000_28.l1).LIZIZ.LIZLLL));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Integer num = (Integer) obj;
        Bundle bundle = (Bundle) aLambdaS501S0200000_28.l0;
        if (bundle != null && bundle.getBoolean("is_from_recreated")) {
            ((Bundle) aLambdaS501S0200000_28.l0).putBoolean("is_from_recreated", false);
        } else {
            C1305280jxj c1305280jxj = ((TeenRecommendC2Fragment) aLambdaS501S0200000_28.l1).u;
            Intrinsics.checkNotNull(num);
            c1305280jxj.LIZIZ = num.intValue();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Bundle arguments;
        C1453160noF c1453160noF;
        C04YA c04ya;
        C04YA c04ya2;
        C1303540juv c1303540juv = (C1303540juv) obj;
        ALogger.e("LiveBroadcastShellFragment", "On New Intent");
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS501S0200000_28.l0;
        if (fragmentActivity != null) {
            ShellViewBeforeWidget shellViewBeforeWidget = (ShellViewBeforeWidget) aLambdaS501S0200000_28.l1;
            fragmentActivity.setIntent(c1303540juv.LIZ);
            Bundle extras = c1303540juv.LIZ.getExtras();
            C1453030no2 c1453030no2 = shellViewBeforeWidget.a;
            if (c1453030no2 != null && (c04ya2 = c1453030no2.a) != null) {
                arguments = c04ya2.getArguments();
                if (arguments != null) {
                    arguments.putBundle(MiPushMessage.KEY_EXTRA, extras);
                }
            } else {
                arguments = null;
            }
            C1453030no2 c1453030no22 = shellViewBeforeWidget.a;
            if (c1453030no22 != null && (c04ya = c1453030no22.a) != null) {
                c04ya.setArguments(arguments);
            }
            C1453030no2 c1453030no23 = shellViewBeforeWidget.a;
            if (c1453030no23 != null && (c1453160noF = c1453030no23.e) != null) {
                c1453160noF.LJIIJ = extras;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS501S0200000_28 r11, java.lang.Object r12) {
        /*
            com.ss.android.ugc.aweme.services.IExternalService r12 = (com.ss.android.ugc.aweme.services.IExternalService) r12
            java.lang.String r0 = "$this$execute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.Object r0 = r11.l1
            com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod r0 = (com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod) r0
            java.lang.String r0 = r0.e
            int r0 = r0.length()
            r2 = 1
            r4 = 0
            if (r0 <= 0) goto L59
            java.lang.Object r6 = r11.l1
            com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod r6 = (com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod) r6
            java.lang.Object r5 = r11.l0
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            r6.getClass()
            com.ss.android.ugc.aweme.services.IExternalService$Companion r1 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r0 = 0
            com.ss.android.ugc.aweme.services.IExternalService r3 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r1, r0, r2, r0)
            com.ss.android.ugc.aweme.services.external.IAVDraftService r2 = r3.draftService()
            r1 = 2
            java.lang.String r0 = r6.e
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r1 = r2.queryDraft(r1, r0)
            if (r1 == 0) goto L59
            android.content.Context r7 = r6.getContext()
            r8 = 2131847810(0x7f116a82, float:1.9329108E38)
            r9 = 2131823818(0x7f110cca, float:1.9280446E38)
            X.0l3O r10 = new X.0l3O
            r10.<init>()
            r11 = 2131828320(0x7f111e60, float:1.9289578E38)
            Y.ACListenerS101S0300000_9 r12 = new Y.ACListenerS101S0300000_9
            r0 = 0
            r12.<init>(r7, r3, r1, r0)
            androidx.appcompat.app.AlertDialog r0 = X.C0X1W.LIZLLL(r7, r8, r9, r10, r11, r12)
            r0.setCanceledOnTouchOutside(r4)
            r0.setCancelable(r4)
        L56:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L59:
            java.lang.Object r1 = r11.l1
            com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod r1 = (com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod) r1
            java.lang.Object r0 = r11.l0
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r1.LIZLLL(r0)
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS501S0200000_28.invoke$11(kotlin.jvm.internal.ALambdaS501S0200000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) throws JSONException {
        String imprId;
        String imprId2;
        JSONObject sendAppLog = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(sendAppLog, "$this$sendAppLog");
        JSONObject jSONObject = new JSONObject();
        LogPbBean logPbBeanLJJLIIIJLJLI = ((SearchSugChallengeList) aLambdaS501S0200000_28.l1).LJJLIIIJLJLI();
        String str = "";
        if (logPbBeanLJJLIIIJLJLI == null || (imprId = logPbBeanLJJLIIIJLJLI.getImprId()) == null) {
            imprId = "";
        }
        jSONObject.put("impr_id", imprId);
        sendAppLog.put("log_pb", jSONObject);
        LogPbBean logPbBeanLJJLIIIJLJLI2 = ((SearchSugChallengeList) aLambdaS501S0200000_28.l1).LJJLIIIJLJLI();
        if (logPbBeanLJJLIIIJLJLI2 != null && (imprId2 = logPbBeanLJJLIIIJLJLI2.getImprId()) != null) {
            str = imprId2;
        }
        sendAppLog.put("impr_id", str);
        sendAppLog.put("search_keyword", ((SearchSugChallengeList) aLambdaS501S0200000_28.l1).b);
        sendAppLog.put("search_type", "live_challenge");
        sendAppLog.put("enter_method", "search_sug");
        sendAppLog.put("enter_from", "live");
        sendAppLog.put("group_id", ((SearchSugChallenge) aLambdaS501S0200000_28.l0).getGroupId());
        sendAppLog.put("is_success", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            ((Intent) aLambdaS501S0200000_28.l0).putExtras(bundle);
        }
        XrtcNotificationHostActivity xrtcNotificationHostActivity = (XrtcNotificationHostActivity) aLambdaS501S0200000_28.l1;
        Intent intent = (Intent) aLambdaS501S0200000_28.l0;
        xrtcNotificationHostActivity.getClass();
        try {
            XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openTargetActivity, realIntent=");
            sb.append(intent);
            xrALogGlobal.LJFF("_XrtcNotificationHostActivity", StringBuilderCache.release(sb), true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(xrtcNotificationHostActivity, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.xrt.no.xrt11", "optarac", "java/lang/Exception", ProfileManager.VERSION);
            Logger.throwException(e);
        }
        ((XrtcNotificationHostActivity) aLambdaS501S0200000_28.l1).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        C1339190kqQ it = (C1339190kqQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Collection collection = (Collection) ((MusicChartDetailViewModel) aLambdaS501S0200000_28.l0).f.getValue();
        if (collection != null && !collection.isEmpty() && ((MusicChartDetailViewModel) aLambdaS501S0200000_28.l0).d.getValue() != 0 && (((DspMusicChartDataExtension) aLambdaS501S0200000_28.l1).isLoading() || !((DspMusicChartDataExtension) aLambdaS501S0200000_28.l1).jumpMusic(it, (MusicChartDetailViewModel) aLambdaS501S0200000_28.l0))) {
            MusicChartDetailViewModel musicChartDetailViewModel = (MusicChartDetailViewModel) aLambdaS501S0200000_28.l0;
            musicChartDetailViewModel.getClass();
            musicChartDetailViewModel.o.postValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Long lValueOf;
        C1339190kqQ it = (C1339190kqQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((MusicChartDetailViewModel) aLambdaS501S0200000_28.l0).d.getValue() != 0) {
            MusicChartBottomChartAdapter musicChartBottomChartAdapter = (MusicChartBottomChartAdapter) aLambdaS501S0200000_28.l1;
            int i = musicChartBottomChartAdapter.d;
            Iterator<C1339190kqQ> it2 = musicChartBottomChartAdapter.LLLLIL().iterator();
            int i2 = 0;
            while (true) {
                if (it2.hasNext()) {
                    Music music = it2.next().LIZ;
                    Long lValueOf2 = null;
                    if (music != null) {
                        lValueOf = Long.valueOf(music.getId());
                    } else {
                        lValueOf = null;
                    }
                    Music music2 = it.LIZ;
                    if (music2 != null) {
                        lValueOf2 = Long.valueOf(music2.getId());
                    }
                    if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            musicChartBottomChartAdapter.d = i2;
            ((MusicChartBottomChartAdapter) aLambdaS501S0200000_28.l1).notifyItemChanged(i);
            MusicChartBottomChartAdapter musicChartBottomChartAdapter2 = (MusicChartBottomChartAdapter) aLambdaS501S0200000_28.l1;
            musicChartBottomChartAdapter2.notifyItemChanged(musicChartBottomChartAdapter2.d);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String aid;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Activity activity = ViewUtils.getActivity((Context) aLambdaS501S0200000_28.l0);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        Uri uri = (Uri) ((LPPCreatorClassFeedbackModule) aLambdaS501S0200000_28.l1).h.getValue();
        if (uri != null) {
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            Aweme aweme = ((LPPCreatorClassFeedbackModule) aLambdaS501S0200000_28.l1).getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            routerOpenConfig.setGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("item_id", C1349460l6z.LIZ(aid))));
            bulletSdk.open(activity, uri, routerOpenConfig, "default_bid");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        QLiveData<Boolean> qLiveData;
        QLiveData<String> qLiveData2;
        FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = (FeedMusicCoverPresenterNew) aLambdaS501S0200000_28.l1;
        feedMusicCoverPresenterNew.e = null;
        MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper = feedMusicCoverPresenterNew.Q;
        if (musicCoverGuideClickBubbleHelper != null) {
            musicCoverGuideClickBubbleHelper.LIZ = null;
            musicCoverGuideClickBubbleHelper.LIZIZ = null;
        }
        feedMusicCoverPresenterNew.Q = null;
        feedMusicCoverPresenterNew.b1.LIZLLL();
        FeedMusicCoverPresenterNew feedMusicCoverPresenterNew2 = (FeedMusicCoverPresenterNew) aLambdaS501S0200000_28.l1;
        C1347620l41 c1347620l41 = feedMusicCoverPresenterNew2.y;
        if (c1347620l41 != null) {
            feedMusicCoverPresenterNew2.getQuery().LJJ(new ALambdaS859S0100000_28(c1347620l41, 245));
        }
        FeedMusicCoverPresenterNew feedMusicCoverPresenterNew3 = (FeedMusicCoverPresenterNew) aLambdaS501S0200000_28.l1;
        FeedItemFragmentVM feedItemFragmentVM = feedMusicCoverPresenterNew3.L;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.f10066m) != null) {
            qLiveData2.removeObserver(feedMusicCoverPresenterNew3.W);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = ((FeedMusicCoverPresenterNew) aLambdaS501S0200000_28.l1).L;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            qLiveData.removeObserver((Observer) aLambdaS501S0200000_28.l0);
        }
        Context context = ((FeedMusicCoverPresenterNew) aLambdaS501S0200000_28.l1).getQContext().context();
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver((FeedMusicCoverPresenterNew) aLambdaS501S0200000_28.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String enterFrom;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        try {
            FlashMobDetailCommonData commonMobData = ((FlashMobDetailBottomSheet) aLambdaS501S0200000_28.l1).getCommonMobData();
            if (commonMobData != null) {
                enterFrom = commonMobData.getEnterFrom();
            } else {
                enterFrom = null;
            }
            FlashMobTypeExtraData flashMobTypeExtraData = (FlashMobTypeExtraData) aLambdaS501S0200000_28.l0;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            Integer annualMemoryType = execute.memoriesService().dataService().getAnnualMemoryType(flashMobTypeExtraData.LIZ());
            if (annualMemoryType != null) {
                int iIntValue = annualMemoryType.intValue();
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, "activity");
                eventMapBuilderNewBuilder.appendParam("yearbook_flashback_cnt_case", iIntValue);
                eventMapBuilderNewBuilder.appendParam("activity_type", "annual_memory");
            }
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(eventMapBuilderNewBuilder, 193));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fla1.FlashMobDetailBottomSheet$configBottomLayoutActivityStyle$4", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FlashMobDetailBottomSheet) aLambdaS501S0200000_28.l1).getDetailModelImpl$follow_shot_impl_release() != null) {
            Context context = ((C05VE) aLambdaS501S0200000_28.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1337950koQ c1337950koQ = C1337950koQ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("navCommonAction(");
            sb.append(it);
            sb.append(')');
            ToolsLogUtil.d(c1337950koQ, StringBuilderCache.release(sb));
            SmartRouter.buildRoute(context, it).open();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String groupId;
        String enterFrom;
        int iAreEqual;
        EventMapBuilder builder = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        FlashMobDetailCommonData flashMobDetailCommonData = ((C1335620kkf) aLambdaS501S0200000_28.l1).d;
        String enterMethod = null;
        if (flashMobDetailCommonData != null) {
            groupId = flashMobDetailCommonData.getGroupId();
        } else {
            groupId = null;
        }
        builder.appendParam("from_group_id", groupId);
        FlashMobDetailCommonData flashMobDetailCommonData2 = ((C1335620kkf) aLambdaS501S0200000_28.l1).d;
        if (flashMobDetailCommonData2 != null) {
            enterFrom = flashMobDetailCommonData2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        builder.appendParam("previous_page", enterFrom);
        FlashMobDetailCommonData flashMobDetailCommonData3 = ((C1335620kkf) aLambdaS501S0200000_28.l1).d;
        if (flashMobDetailCommonData3 != null) {
            iAreEqual = Intrinsics.areEqual(flashMobDetailCommonData3.isMemeFlash(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        builder.appendParam("is_meme_flash", iAreEqual);
        FlashMobDetailCommonData flashMobDetailCommonData4 = ((C1335620kkf) aLambdaS501S0200000_28.l1).d;
        if (flashMobDetailCommonData4 != null) {
            enterMethod = flashMobDetailCommonData4.getEnterMethod();
        }
        builder.appendParam("enter_method", enterMethod);
        Lazy lazy = AwemeMaterialUtil.LIZ;
        builder.appendParam("item_sucai_type", AwemeMaterialUtil.LIZIZ((Aweme) aLambdaS501S0200000_28.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        IXrtcSdkService it = (IXrtcSdkService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isInit()) {
            XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XrtcSdkProxy # initXRtcIfNeed_2, onSuccess, scene=");
            sb.append((InitScene) aLambdaS501S0200000_28.l0);
            sb.append(", already init");
            xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
            InterfaceC1302190jsk interfaceC1302190jsk = (InterfaceC1302190jsk) aLambdaS501S0200000_28.l1;
            if (interfaceC1302190jsk != null) {
                interfaceC1302190jsk.onSuccess();
            }
        } else {
            InitScene initScene = (InitScene) aLambdaS501S0200000_28.l0;
            it.LJJIZ(initScene, new C1302200jsl(initScene, (InterfaceC1302190jsk) aLambdaS501S0200000_28.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Aweme currentAweme;
        Integer num = (Integer) obj;
        if (num == null || num.intValue() != 1 || ((currentAweme = ((C1319820kLB) aLambdaS501S0200000_28.l0).j.getCurrentAweme()) != null && currentAweme.getAwemeType() == 114)) {
            HotSpotDetailBottomCommentPresenter hotSpotDetailBottomCommentPresenter = (HotSpotDetailBottomCommentPresenter) aLambdaS501S0200000_28.l1;
            C1319820kLB c1319820kLB = (C1319820kLB) aLambdaS501S0200000_28.l0;
            hotSpotDetailBottomCommentPresenter.getClass();
            View viewW = HotSpotDetailBottomCommentPresenter.W(c1319820kLB);
            if (viewW != null) {
                viewW.setVisibility(8);
            }
        } else {
            HotSpotDetailBottomCommentPresenter hotSpotDetailBottomCommentPresenter2 = (HotSpotDetailBottomCommentPresenter) aLambdaS501S0200000_28.l1;
            C1319820kLB c1319820kLB2 = (C1319820kLB) aLambdaS501S0200000_28.l0;
            hotSpotDetailBottomCommentPresenter2.getClass();
            View viewW2 = HotSpotDetailBottomCommentPresenter.W(c1319820kLB2);
            if (viewW2 != null) {
                viewW2.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Aweme aweme = (Aweme) obj;
        Integer value = ((C1319820kLB) aLambdaS501S0200000_28.l0).h.d.getValue();
        if (value != null && value.intValue() == 1) {
            if (aweme != null && aweme.getAwemeType() == 114) {
                HotSpotDetailBottomCommentPresenter hotSpotDetailBottomCommentPresenter = (HotSpotDetailBottomCommentPresenter) aLambdaS501S0200000_28.l1;
                C1319820kLB c1319820kLB = (C1319820kLB) aLambdaS501S0200000_28.l0;
                hotSpotDetailBottomCommentPresenter.getClass();
                View viewW = HotSpotDetailBottomCommentPresenter.W(c1319820kLB);
                if (viewW != null) {
                    viewW.setVisibility(8);
                }
            } else {
                HotSpotDetailBottomCommentPresenter hotSpotDetailBottomCommentPresenter2 = (HotSpotDetailBottomCommentPresenter) aLambdaS501S0200000_28.l1;
                C1319820kLB c1319820kLB2 = (C1319820kLB) aLambdaS501S0200000_28.l0;
                hotSpotDetailBottomCommentPresenter2.getClass();
                View viewW2 = HotSpotDetailBottomCommentPresenter.W(c1319820kLB2);
                if (viewW2 != null) {
                    viewW2.setVisibility(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        GrayLinearLayout grayLinearLayout;
        HotSearchItem hotSearchItem = (HotSearchItem) obj;
        boolean z = false;
        if (hotSearchItem.getDisplayStyle() == 1) {
            GrayLinearLayout grayLinearLayout2 = ((C1319800kL9) aLambdaS501S0200000_28.l1).b;
            if (grayLinearLayout2 != null) {
                grayLinearLayout2.setShouldUseGrayStyle(true);
            }
        } else if (hotSearchItem.getDisplayStyle() == 0 && (grayLinearLayout = ((C1319800kL9) aLambdaS501S0200000_28.l1).b) != null) {
            grayLinearLayout.setShouldUseGrayStyle(false);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (hotSearchItem.getDisplayStyle() == 1) {
            z = true;
        }
        eventMapBuilderNewBuilder.appendParam("status", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
        eventMapBuilderNewBuilder.appendParam("previous_page", ((HotSpotParam) aLambdaS501S0200000_28.l0).getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("word", ((HotSpotParam) aLambdaS501S0200000_28.l0).getKeyword());
        eventMapBuilderNewBuilder.appendParam("sentence_id", ((HotSpotParam) aLambdaS501S0200000_28.l0).getSentenceId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_grayed_out", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailBottomPresenter", "com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailBottomPresenter$initViewModel$4", "invoke", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        SearchTimeLineResponse it = (SearchTimeLineResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aLambdaS501S0200000_28.l0;
        copyOnWriteArrayList.addAll(((HotSpotMainViewModel) aLambdaS501S0200000_28.l1).al1(it.getSearchTimeLineList()));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (hashSet.add(((HotSearchItem) next).getWord())) {
                arrayList.add(next);
            }
        }
        return new CopyOnWriteArrayList(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        AwemeStatus status;
        AwemeStatus.ReviewResult reviewResult;
        String extraStr;
        List<Aweme> list = (List) obj;
        Intrinsics.checkNotNull(list);
        String[] strArr = (String[]) aLambdaS501S0200000_28.l0;
        C19434410tv c19434410tv = (C19434410tv) aLambdaS501S0200000_28.l1;
        for (Aweme aweme : list) {
            Intrinsics.checkNotNull(strArr);
            if (!ArraysKt___ArraysKt.contains(strArr, aweme.getAid()) && ((status = aweme.getStatus()) == null || (reviewResult = status.getReviewResult()) == null || (extraStr = reviewResult.getExtraStr()) == null || new JSONObject(extraStr).optBoolean("snack_bar_valid", false))) {
                C1347650l44.LIZ.getClass();
                if (C1347650l44.LIZIZ(aweme)) {
                    ((ArrayList) c19434410tv.e).add(aweme);
                }
            }
        }
        if (((ArrayList) ((C19434410tv) aLambdaS501S0200000_28.l1).e).isEmpty()) {
            C549160LYx.LIZ((C19434410tv) aLambdaS501S0200000_28.l1, false);
        } else {
            C549160LYx.LIZ((C19434410tv) aLambdaS501S0200000_28.l1, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003f A[EDGE_INSN: B:28:0x003f->B:13:0x003f BREAK  A[LOOP:0: B:17:0x0049->B:30:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.ALambdaS501S0200000_28 r5, java.lang.Object r6) {
        /*
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r2 = r6.booleanValue()
            java.lang.Object r1 = r5.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.invoke(r0)
            if (r2 != 0) goto L42
            java.lang.Object r3 = r5.l1
            com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager r3 = (com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager) r3
            java.util.List r1 = r3.LIZLLL()
            boolean r0 = r1 instanceof java.util.Collection
            r2 = 1
            if (r0 == 0) goto L5d
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5d
        L29:
            r4 = 0
        L2a:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager r0 = (com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager) r0
            java.util.List r1 = r0.LIZLLL()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L45
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L45
        L3f:
            r3.LJ(r4, r2)
        L42:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L45:
            java.util.Iterator r1 = r1.iterator()
        L49:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r1.next()
            X.0kXE r0 = (X.InterfaceC1327290kXE) r0
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto L49
            r2 = 0
            goto L3f
        L5d:
            java.util.Iterator r1 = r1.iterator()
        L61:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r1.next()
            X.0kXE r0 = (X.InterfaceC1327290kXE) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L61
            r4 = 1
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS501S0200000_28.invoke$67(kotlin.jvm.internal.ALambdaS501S0200000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String imprId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("words_num", ((Integer) aLambdaS501S0200000_28.l0).toString());
        creativeMobEvent.appendParam("words_source", "sug");
        creativeMobEvent.appendParam("search_position", "challenge_create");
        creativeMobEvent.appendParam("raw_query", ((HashTagMobHelper) aLambdaS501S0200000_28.l1).d);
        creativeMobEvent.appendParam("rank", GeckoXAdapter.INVALID_BUCKET_ID);
        RecommendWordMob recommendWordMob = ((HashTagMobHelper) aLambdaS501S0200000_28.l1).c;
        String queryId = null;
        if (recommendWordMob != null) {
            queryId = recommendWordMob.getQueryId();
        }
        creativeMobEvent.appendParam("query_id", queryId);
        LogPbBean logPbBean = ((HashTagMobHelper) aLambdaS501S0200000_28.l1).b;
        if (logPbBean == null) {
            imprId = "";
        } else {
            imprId = logPbBean.getImprId();
        }
        creativeMobEvent.appendParam("impr_id", imprId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        BatchDetailList batchDetailList = (BatchDetailList) obj;
        if (batchDetailList.status_code != 0) {
            ((FlashMobDetailViewModel) aLambdaS501S0200000_28.l1).al1().setValue(C1335650kki.LIZ);
        } else {
            List<Aweme> items = batchDetailList.getItems();
            ArrayList arrayList = null;
            if (items != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new FlashMobItem(1, (Aweme) it.next(), null));
                }
                arrayList = arrayList2;
            }
            FlashMobDetailViewModel flashMobDetailViewModel = (FlashMobDetailViewModel) aLambdaS501S0200000_28.l1;
            FlashMobDetailResponse flashMobDetailResponse = new FlashMobDetailResponse();
            List list = (List) aLambdaS501S0200000_28.l0;
            flashMobDetailResponse.setFlashMobList(arrayList);
            flashMobDetailResponse.setCursor(list.size());
            flashMobDetailResponse.setHasMore(true);
            flashMobDetailResponse.combineAwemeListAndFlashMobList();
            flashMobDetailViewModel.el1(flashMobDetailResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Integer width;
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        AbstractC1311060k73 abstractC1311060k73 = (AbstractC1311060k73) aLambdaS501S0200000_28.l1;
        UrlModel urlInfo = ((BottomBarImage) aLambdaS501S0200000_28.l0).getUrlInfo();
        Integer height = null;
        if (urlInfo != null) {
            width = urlInfo.getWidth();
        } else {
            width = null;
        }
        abstractC1311060k73.getClass();
        configMarginLayoutParams.width = AbstractC1311060k73.LIZIZ(28, width);
        AbstractC1311060k73 abstractC1311060k732 = (AbstractC1311060k73) aLambdaS501S0200000_28.l1;
        UrlModel urlInfo2 = ((BottomBarImage) aLambdaS501S0200000_28.l0).getUrlInfo();
        if (urlInfo2 != null) {
            height = urlInfo2.getHeight();
        }
        abstractC1311060k732.getClass();
        configMarginLayoutParams.height = AbstractC1311060k73.LIZIZ(28, height);
        configMarginLayoutParams.setMarginStart(UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getLeft()));
        configMarginLayoutParams.setMarginEnd(UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getRight()));
        configMarginLayoutParams.bottomMargin = UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getBottom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Integer width;
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        AbstractC1311060k73 abstractC1311060k73 = (AbstractC1311060k73) aLambdaS501S0200000_28.l1;
        UrlModel urlInfo = ((BottomBarImage) aLambdaS501S0200000_28.l0).getUrlInfo();
        Integer height = null;
        if (urlInfo != null) {
            width = urlInfo.getWidth();
        } else {
            width = null;
        }
        abstractC1311060k73.getClass();
        configMarginLayoutParams.width = AbstractC1311060k73.LIZIZ(20, width);
        AbstractC1311060k73 abstractC1311060k732 = (AbstractC1311060k73) aLambdaS501S0200000_28.l1;
        UrlModel urlInfo2 = ((BottomBarImage) aLambdaS501S0200000_28.l0).getUrlInfo();
        if (urlInfo2 != null) {
            height = urlInfo2.getHeight();
        }
        abstractC1311060k732.getClass();
        configMarginLayoutParams.height = AbstractC1311060k73.LIZIZ(20, height);
        configMarginLayoutParams.setMarginStart(UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getLeft()));
        configMarginLayoutParams.setMarginEnd(UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getRight()));
        configMarginLayoutParams.bottomMargin = UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getBottom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Integer width;
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        AbstractC1311060k73 abstractC1311060k73 = (AbstractC1311060k73) aLambdaS501S0200000_28.l1;
        UrlModel urlInfo = ((BottomBarImage) aLambdaS501S0200000_28.l0).getUrlInfo();
        Integer height = null;
        if (urlInfo != null) {
            width = urlInfo.getWidth();
        } else {
            width = null;
        }
        abstractC1311060k73.getClass();
        configMarginLayoutParams.width = AbstractC1311060k73.LIZIZ(10, width);
        AbstractC1311060k73 abstractC1311060k732 = (AbstractC1311060k73) aLambdaS501S0200000_28.l1;
        UrlModel urlInfo2 = ((BottomBarImage) aLambdaS501S0200000_28.l0).getUrlInfo();
        if (urlInfo2 != null) {
            height = urlInfo2.getHeight();
        }
        abstractC1311060k732.getClass();
        configMarginLayoutParams.height = AbstractC1311060k73.LIZIZ(20, height);
        configMarginLayoutParams.setMarginStart(UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getLeft()));
        configMarginLayoutParams.setMarginEnd(UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getRight()));
        configMarginLayoutParams.bottomMargin = UnitUtils.dp2px(((BottomBarImage) aLambdaS501S0200000_28.l0).getBottom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        boolean z;
        BaseResponse baseResponse = (BaseResponse) obj;
        int i = 1;
        if (baseResponse != null && baseResponse.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = null;
        C1305070jxO c1305070jxO = null;
        if (z) {
            ((C1309110k3u) aLambdaS501S0200000_28.l1).LJIILLIIL(R.string.__res_0x7f118861);
            Aweme aweme = ((C1309110k3u) aLambdaS501S0200000_28.l1).d;
            if (aweme != null) {
                aweme.teenCollectStatus = 0;
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    statistics.setCollectCount(statistics.getCollectCount() - 1);
                }
            }
            C1309060k3p.LIZ.getClass();
            C1309070k3q.LIZ(false);
            C1309110k3u c1309110k3u = (C1309110k3u) aLambdaS501S0200000_28.l1;
            String str2 = c1309110k3u.f;
            if (str2 != null) {
                c1305070jxO = new C1305070jxO(c1309110k3u.d, false, str2);
            }
            EventBusWrapper.post(c1305070jxO);
            C1311300k7R.LIZIZ(((C1311310k7S) aLambdaS501S0200000_28.l0).LIZ);
        } else {
            ((C1309110k3u) aLambdaS501S0200000_28.l1).LJIIZILJ();
            if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                i = 2;
            }
            String str3 = ((C1311310k7S) aLambdaS501S0200000_28.l0).LIZ;
            Integer numValueOf = Integer.valueOf(i);
            if (baseResponse != null) {
                str = baseResponse.status_msg;
            }
            C1311300k7R.LIZ(numValueOf, str3, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        int iCoerceAtMost;
        int iLJJIIJ;
        C1303860jvR c1303860jvR;
        Integer num = (Integer) obj;
        TeenMainFragmentProxy teenMainFragmentProxy = (TeenMainFragmentProxy) aLambdaS501S0200000_28.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS501S0200000_28.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        teenMainFragmentProxy.getClass();
        int screenWidth = UIUtils.getScreenWidth(fragmentActivity);
        int screenHeight = UIUtils.getScreenHeight(fragmentActivity);
        if (iIntValue == 2) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(screenWidth, screenHeight);
        } else {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(screenWidth, screenHeight);
        }
        float fDip2Px = UIUtils.dip2Px((FragmentActivity) aLambdaS501S0200000_28.l0, 250.0f) / iCoerceAtMost;
        C1303840jvP c1303840jvP = ((TeenMainFragmentProxy) aLambdaS501S0200000_28.l1).LIZIZ;
        if (c1303840jvP != null && fDip2Px <= 1.0f && fDip2Px >= 0.0f && (iLJJIIJ = c1303840jvP.LJJIIJ("teen_page_setting")) >= 0 && iLJJIIJ < ((ArrayList) c1303840jvP.e).size() && (c1303860jvR = (C1303860jvR) ((ArrayList) c1303840jvP.e).get(iLJJIIJ)) != null) {
            c1303860jvR.LIZLLL = fDip2Px;
            c1303840jvP.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        HomeSearchLottieGuideViewModel homeSearchLottieGuideViewModel;
        MutableLiveData<Boolean> showSearchLottie;
        InterfaceC1308480k2t interfaceC1308480k2t;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (((HomeFeedSearchLottieGuideHelper) aLambdaS501S0200000_28.l1).f.add(Integer.valueOf(((AbstractC1306010jyu) aLambdaS501S0200000_28.l0).hashCode()))) {
            AbstractC1306010jyu abstractC1306010jyu = (AbstractC1306010jyu) aLambdaS501S0200000_28.l0;
            ViewModel viewModel = null;
            if (abstractC1306010jyu != null) {
                try {
                    viewModel = new ViewModelProvider(abstractC1306010jyu).get((Class<ViewModel>) C1305840jyd.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.ut.HomeFeedSearchLottieGuideHelper$bindFeedFragment$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C1305840jyd c1305840jyd = (C1305840jyd) viewModel;
            if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
                interfaceC1308480k2t.LIZ((HomeFeedSearchLottieGuideHelper) aLambdaS501S0200000_28.l1);
            }
        }
        if (!zBooleanValue && !HomepageServiceProxy.INSTANCE.isHomepageVisible() && (homeSearchLottieGuideViewModel = ((HomeFeedSearchLottieGuideHelper) aLambdaS501S0200000_28.l1).a) != null && (showSearchLottie = homeSearchLottieGuideViewModel.getShowSearchLottie()) != null) {
            showSearchLottie.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String str;
        int iIntValue;
        String str2;
        String str3;
        String str4;
        boolean zLIZLLL;
        String aid;
        NewFaceStickerBean stickerEntranceInfo;
        NewFaceStickerBean stickerEntranceInfo2;
        NewFaceStickerBean stickerEntranceInfo3;
        NewFaceStickerBean stickerEntranceInfo4;
        NewFaceStickerBean stickerEntranceInfo5;
        AwemeAigcStruct awemeAigcStruct;
        DataConfigDSL dataConfig = (DataConfigDSL) obj;
        Intrinsics.checkNotNullParameter(dataConfig, "$this$dataConfig");
        if (((C1339020kq9) aLambdaS501S0200000_28.l1).a) {
            boolean zLIZJ = C1338550kpO.LIZJ((Aweme) aLambdaS501S0200000_28.l0);
            String strLIZ = C1338550kpO.LIZ((Aweme) aLambdaS501S0200000_28.l0);
            if (zLIZJ && StringExtKt.isNotNullOrEmpty(strLIZ)) {
                Aweme aweme = (Aweme) aLambdaS501S0200000_28.l0;
                String str5 = null;
                if (aweme != null && (awemeAigcStruct = aweme.aigcInfo) != null) {
                    str = awemeAigcStruct.originalStickerId;
                } else {
                    str = null;
                }
                Integer numLIZIZ = C1338550kpO.LIZIZ(aweme);
                if (numLIZIZ != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = -1;
                }
                Aweme aweme2 = (Aweme) aLambdaS501S0200000_28.l0;
                if (aweme2 != null && (stickerEntranceInfo5 = aweme2.getStickerEntranceInfo()) != null) {
                    str2 = stickerEntranceInfo5.extra;
                } else {
                    str2 = null;
                }
                String strLJFF = C1338550kpO.LJFF(str2, "effect_support_input_resource");
                Aweme aweme3 = (Aweme) aLambdaS501S0200000_28.l0;
                if (aweme3 != null && (stickerEntranceInfo4 = aweme3.getStickerEntranceInfo()) != null) {
                    str3 = stickerEntranceInfo4.extra;
                } else {
                    str3 = null;
                }
                Integer numValueOf = Integer.valueOf(C1338550kpO.LJ(str3, "input_min_count"));
                Aweme aweme4 = (Aweme) aLambdaS501S0200000_28.l0;
                if (aweme4 != null && (stickerEntranceInfo3 = aweme4.getStickerEntranceInfo()) != null) {
                    str4 = stickerEntranceInfo3.extra;
                } else {
                    str4 = null;
                }
                Integer numValueOf2 = Integer.valueOf(C1338550kpO.LJ(str4, "input_max_count"));
                Aweme aweme5 = (Aweme) aLambdaS501S0200000_28.l0;
                if (aweme5 != null && (stickerEntranceInfo2 = aweme5.getStickerEntranceInfo()) != null) {
                    zLIZLLL = C1338550kpO.LIZLLL(stickerEntranceInfo2.extra);
                } else {
                    zLIZLLL = false;
                }
                Boolean boolValueOf = Boolean.valueOf(zLIZLLL);
                Aweme aweme6 = (Aweme) aLambdaS501S0200000_28.l0;
                if (aweme6 != null) {
                    aid = aweme6.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme7 = (Aweme) aLambdaS501S0200000_28.l0;
                if (aweme7 != null && (stickerEntranceInfo = aweme7.getStickerEntranceInfo()) != null) {
                    str5 = stickerEntranceInfo.sdkExtra;
                }
                String strLJFF2 = C1338550kpO.LJFF(str5, "initial_navigation");
                boolean z = HomePageStartRecordHelper.LIZIZ;
                dataConfig.setAiCreationStickerInfo(new AICreationStickerInfo(true, strLIZ, str, iIntValue, strLJFF, numValueOf, numValueOf2, boolValueOf, true, aid, strLJFF2, HomePageStartRecordHelper.LIZJ((Aweme) aLambdaS501S0200000_28.l0)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        TrendsDetailNetworkState value;
        Integer numValueOf;
        MutableLiveData<TrendsDetail> mutableLiveData;
        TrendsDetail value2;
        List<TrendsInfo> trendsInfos;
        MutableLiveData<TrendsAwemeList> mutableLiveData2;
        TrendsAwemeList value3;
        List<FlashMobItem> items;
        MutableLiveData<TrendsDetailNetworkState> mutableLiveData3;
        TrendsDetailFragment trendsDetailFragment = (TrendsDetailFragment) aLambdaS501S0200000_28.l1;
        if (trendsDetailFragment.q) {
            TrendsDetailAwemeViewModel trendsDetailAwemeViewModel = trendsDetailFragment.k;
            TrendsInfo trendsInfo = null;
            if (trendsDetailAwemeViewModel != null && (mutableLiveData3 = trendsDetailAwemeViewModel.f) != null) {
                value = mutableLiveData3.getValue();
            } else {
                value = null;
            }
            if (value == TrendsDetailNetworkState.NoMore) {
                TrendsDetailAwemeViewModel trendsDetailAwemeViewModel2 = ((TrendsDetailFragment) aLambdaS501S0200000_28.l1).k;
                if (trendsDetailAwemeViewModel2 != null && (mutableLiveData2 = trendsDetailAwemeViewModel2.e) != null && (value3 = mutableLiveData2.getValue()) != null && (items = value3.getItems()) != null) {
                    numValueOf = Integer.valueOf(items.size());
                } else {
                    numValueOf = null;
                }
                if (C0G0D.LJI(numValueOf) < 15) {
                    RecyclerView.Adapter adapter = ((RecyclerView) aLambdaS501S0200000_28.l0).getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemRangeChanged(0, 1);
                    }
                    TrendsDetailFragment trendsDetailFragment2 = (TrendsDetailFragment) aLambdaS501S0200000_28.l1;
                    TrendsDetailTitlePresenter trendsDetailTitlePresenter = trendsDetailFragment2.f;
                    if (trendsDetailTitlePresenter != null) {
                        TrendsDetailViewModel trendsDetailViewModel = trendsDetailFragment2.j;
                        if (trendsDetailViewModel != null && (mutableLiveData = trendsDetailViewModel.b) != null && (value2 = mutableLiveData.getValue()) != null && (trendsInfos = value2.getTrendsInfos()) != null) {
                            trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos);
                        }
                        trendsDetailTitlePresenter.LIZJ(trendsInfo, false);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        JSONObject jSONObjectLIZIZ;
        TrendsInfo trendsInfo;
        List<TrendsMaterial> list;
        JSONObject jSONObjectLIZIZ2;
        Integer numValueOf;
        String str;
        AbstractC1335600kkd checkEnable = (AbstractC1335600kkd) obj;
        Intrinsics.checkNotNullParameter(checkEnable, "$this$checkEnable");
        JSONObject jSONObjectLJJIII = CommonUtilsKt.LJJIII(CommonUtilsKt.LJIIIZ(((C1338890kpw) aLambdaS501S0200000_28.l0).LIZLLL));
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(checkEnable.LIZ, jSONObjectLJJIII);
        String str2 = checkEnable.LIZIZ;
        String useSameAction = ((TrendsDetail) aLambdaS501S0200000_28.l1).getUseSameAction();
        if (useSameAction != null) {
            jSONObjectLIZIZ = checkEnable.LIZIZ(useSameAction);
        } else {
            jSONObjectLIZIZ = null;
        }
        pairArr[1] = TuplesKt.to(str2, jSONObjectLIZIZ);
        checkEnable.LIZJ("trends_detail", CommonUtilsKt.LJIIZILJ(pairArr));
        List<TrendsInfo> trendsInfos = ((TrendsDetail) aLambdaS501S0200000_28.l1).getTrendsInfos();
        if (trendsInfos != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos)) != null && (list = trendsInfo.trendsMaterials) != null) {
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TrendsMaterial trendsMaterial = (TrendsMaterial) obj2;
                Pair[] pairArr2 = new Pair[3];
                pairArr2[0] = TuplesKt.to(checkEnable.LIZ, jSONObjectLJJIII);
                String str3 = checkEnable.LIZIZ;
                if (trendsMaterial != null && (str = trendsMaterial.buttonSchema) != null) {
                    jSONObjectLIZIZ2 = checkEnable.LIZIZ(str);
                } else {
                    jSONObjectLIZIZ2 = null;
                }
                pairArr2[1] = TuplesKt.to(str3, jSONObjectLIZIZ2);
                String str4 = checkEnable.LIZJ;
                Pair[] pairArr3 = new Pair[2];
                pairArr3[0] = TuplesKt.to(checkEnable.LIZLLL, Integer.valueOf(i2));
                String str5 = checkEnable.LJ;
                if (trendsMaterial != null) {
                    numValueOf = Integer.valueOf(trendsMaterial.materialType);
                } else {
                    numValueOf = null;
                }
                pairArr3[1] = TuplesKt.to(str5, numValueOf);
                pairArr2[2] = TuplesKt.to(str4, CommonUtilsKt.LJIIZILJ(pairArr3));
                checkEnable.LIZJ("trends_detail_cell", CommonUtilsKt.LJIIZILJ(pairArr2));
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        TrendsDetailPlayState trendsDetailPlayState = (TrendsDetailPlayState) obj;
        if (trendsDetailPlayState != null) {
            int i = C1335580kkb.LIZ[trendsDetailPlayState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ImageView imageView = ((TrendsDetailMusicCardViewHolder) aLambdaS501S0200000_28.l1).n;
                        if (imageView != null) {
                            imageView.clearAnimation();
                            imageView.setImageResource(R.drawable.__res_0x7f082950);
                            imageView.setContentDescription("播放");
                        }
                        TrendsDetailMusicCardViewHolder trendsDetailMusicCardViewHolder = (TrendsDetailMusicCardViewHolder) aLambdaS501S0200000_28.l1;
                        ViewGroup viewGroup = trendsDetailMusicCardViewHolder.k;
                        if (viewGroup != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS53S0100000_16(trendsDetailMusicCardViewHolder, 133));
                        }
                    }
                } else {
                    ImageView imageView2 = ((TrendsDetailMusicCardViewHolder) aLambdaS501S0200000_28.l1).n;
                    if (imageView2 != null) {
                        imageView2.clearAnimation();
                        imageView2.setImageResource(R.drawable.__res_0x7f08294f);
                        imageView2.setContentDescription("暂停");
                    }
                    TrendsDetailMusicCardViewHolder trendsDetailMusicCardViewHolder2 = (TrendsDetailMusicCardViewHolder) aLambdaS501S0200000_28.l1;
                    ViewGroup viewGroup2 = trendsDetailMusicCardViewHolder2.k;
                    if (viewGroup2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS53S0100000_16(trendsDetailMusicCardViewHolder2, 132));
                    }
                }
            } else {
                ImageView imageView3 = ((TrendsDetailMusicCardViewHolder) aLambdaS501S0200000_28.l1).n;
                if (imageView3 != null) {
                    View view = (View) aLambdaS501S0200000_28.l0;
                    imageView3.setImageResource(R.drawable.__res_0x7f082953);
                    imageView3.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.__res_0x7f01002e));
                    imageView3.setContentDescription("加载中");
                }
                ViewGroup viewGroup3 = ((TrendsDetailMusicCardViewHolder) aLambdaS501S0200000_28.l1).k;
                if (viewGroup3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, new View.OnClickListener() { // from class: X.04ih
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1216804ih.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1216804ih viewOnClickListenerC1216804ih, View view2) {
                            String simpleName;
                            viewOnClickListenerC1216804ih.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1216804ih.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.TrendsDetailMusicCardViewHolder$5$2", "com_ss_android_ugc_aweme_trends_viewholder_TrendsDetailMusicCardViewHolder$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        final String cid;
        ChallengeCreateResponse response = (ChallengeCreateResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.LIZJ() == 3009003) {
            LiveChallenge liveChallenge = new LiveChallenge();
            Challenge challenge = new Challenge();
            challenge.setCid("-3009003");
            liveChallenge.LIZLLL(challenge);
            Observable observableJust = Observable.just(liveChallenge);
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        if (response.LIZJ() == 0 && response.LIZ() != 0) {
            if (((ChallengeSearchPresenter) aLambdaS501S0200000_28.l1).a.LJIIIZ()) {
                final ChallengeSearchPresenter challengeSearchPresenter = (ChallengeSearchPresenter) aLambdaS501S0200000_28.l1;
                Challenge challenge2 = (Challenge) aLambdaS501S0200000_28.l0;
                if (challenge2 != null) {
                    cid = challenge2.getCid();
                } else {
                    cid = null;
                }
                final String strValueOf = String.valueOf(response.LIZ());
                final String strLIZIZ = response.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                challengeSearchPresenter.getClass();
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0kf8
                    public final /* synthetic */ boolean LJ = true;

                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<LiveChallenge> emitter) {
                        long jLongValue;
                        long jLongValue2;
                        Long longOrNull;
                        Long longOrNull2;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        String strLJIIIIZZ = challengeSearchPresenter.a.LJIIIIZZ();
                        if (strLJIIIIZZ != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJIIIIZZ)) != null) {
                            jLongValue = longOrNull2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String str = cid;
                        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                            jLongValue2 = longOrNull.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        C926650a72 c926650a72 = new C926650a72(jLongValue, jLongValue2, Long.parseLong(strValueOf), strLIZIZ);
                        Object value = challengeSearchPresenter.f.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        final boolean z = this.LJ;
                        final String str2 = strValueOf;
                        final String str3 = strLIZIZ;
                        ((InterfaceC926670a74) value).updateBroadcastRoomHashTag(c926650a72, new InterfaceC1332680kfv() { // from class: X.0kf7
                            @Override // X.InterfaceC1332680kfv
                            public final void LIZIZ() {
                                LiveChallenge liveChallenge2 = new LiveChallenge();
                                Challenge challenge3 = new Challenge();
                                challenge3.setCid("-3009003");
                                liveChallenge2.LIZLLL(challenge3);
                                emitter.onNext(liveChallenge2);
                                emitter.onComplete();
                            }

                            @Override // X.InterfaceC1332680kfv
                            public final void LIZJ() {
                                LiveChallenge liveChallenge2 = new LiveChallenge();
                                liveChallenge2.LIZLLL(new Challenge());
                                emitter.onNext(liveChallenge2);
                                emitter.onComplete();
                            }

                            @Override // X.InterfaceC1332680kfv
                            public final void LIZ() {
                                Challenge challenge3 = new Challenge();
                                String str4 = str2;
                                String str5 = str3;
                                challenge3.setCid(str4);
                                challenge3.setChallengeName(str5);
                                LiveChallenge liveChallenge2 = new LiveChallenge();
                                liveChallenge2.LIZLLL(challenge3);
                                liveChallenge2.LJ(z);
                                emitter.onNext(liveChallenge2);
                                emitter.onComplete();
                            }
                        });
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }
            Challenge challenge3 = new Challenge();
            challenge3.setCid(String.valueOf(response.LIZ()));
            challenge3.setChallengeName(response.LIZIZ());
            LiveChallenge liveChallenge2 = new LiveChallenge();
            liveChallenge2.LJ(true);
            liveChallenge2.LIZLLL(challenge3);
            Observable observableJust2 = Observable.just(liveChallenge2);
            Intrinsics.checkNotNull(observableJust2);
            return observableJust2;
        }
        LiveChallenge liveChallenge3 = new LiveChallenge();
        liveChallenge3.LIZLLL(new Challenge());
        Observable observableJust3 = Observable.just(liveChallenge3);
        Intrinsics.checkNotNull(observableJust3);
        return observableJust3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 10) {
                    return SequencesKt__SequencesKt.emptySequence();
                }
                if (!((Boolean) ((Lazy) aLambdaS501S0200000_28.l0).getValue()).booleanValue()) {
                    return SequencesKt__SequencesKt.emptySequence();
                }
                return SequencesKt___SequencesKt.map(((SystemRemindStrategy) aLambdaS501S0200000_28.l1).LIZ.LIZ(), AFLambdaS386S0000000_28.get$arr$(39));
            }
            C1316870kGQ rulePersistence = ((SystemRemindStrategy) aLambdaS501S0200000_28.l1).LIZIZ;
            Intrinsics.checkNotNullParameter(rulePersistence, "rulePersistence");
            rulePersistence.getClass();
            if (C855730Xaq.LIZJ.LIZ(1, rulePersistence.LIZJ) != 0 && rulePersistence.LIZ() <= 0) {
                return SequencesKt___SequencesKt.map(((SystemRemindStrategy) aLambdaS501S0200000_28.l1).LIZ.LJI(), AFLambdaS386S0000000_28.get$arr$(40));
            }
            return SequencesKt__SequencesKt.emptySequence();
        }
        C1316870kGQ rulePersistence2 = ((SystemRemindStrategy) aLambdaS501S0200000_28.l1).LIZIZ;
        Intrinsics.checkNotNullParameter(rulePersistence2, "rulePersistence");
        rulePersistence2.getClass();
        if (C855730Xaq.LIZJ.LIZ(1, rulePersistence2.LIZJ) != 0 && rulePersistence2.LIZ() <= 0) {
            return SequencesKt___SequencesKt.map(((SystemRemindStrategy) aLambdaS501S0200000_28.l1).LIZ.LIZLLL(), AFLambdaS386S0000000_28.get$arr$(41));
        }
        return SequencesKt__SequencesKt.emptySequence();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String enterFrom;
        String enterMethod;
        String str;
        String id;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        try {
            FlashMobDetailCommonData commonMobData = ((FlashMobDetailBottomSheet) aLambdaS501S0200000_28.l1).getCommonMobData();
            if (commonMobData != null) {
                enterFrom = commonMobData.getEnterFrom();
            } else {
                enterFrom = null;
            }
            FlashMobTypeExtraData flashMobTypeExtraData = (FlashMobTypeExtraData) aLambdaS501S0200000_28.l0;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            Integer annualMemoryType = execute.memoriesService().dataService().getAnnualMemoryType(flashMobTypeExtraData.LIZ());
            if (annualMemoryType != null) {
                int iIntValue = annualMemoryType.intValue();
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, "activity");
                eventMapBuilderNewBuilder.appendParam("yearbook_flashback_cnt_case", iIntValue);
                eventMapBuilderNewBuilder.appendParam("activity_type", "annual_memory");
            }
            IExternalService.Companion companion = IExternalService.Companion;
            companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(eventMapBuilderNewBuilder, 194));
            FlashMobDetailCommonData commonMobData2 = ((FlashMobDetailBottomSheet) aLambdaS501S0200000_28.l1).getCommonMobData();
            if (commonMobData2 != null) {
                enterMethod = commonMobData2.getEnterMethod();
            } else {
                enterMethod = null;
            }
            if (Intrinsics.areEqual(enterMethod, "click_cover")) {
                str = "single_song";
            } else {
                str = "flash_mob_page";
            }
            FlashMobDetailCommonData commonMobData3 = ((FlashMobDetailBottomSheet) aLambdaS501S0200000_28.l1).getCommonMobData();
            if (commonMobData3 != null) {
                id = commonMobData3.getId();
            } else {
                id = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("shoot_way", str);
            eventMapBuilderNewBuilder2.appendParam("flash_mob_id", id);
            companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(eventMapBuilderNewBuilder2, 195));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fla1.FlashMobDetailBottomSheet$configBottomLayoutActivityStyle$linearLayout$1$1$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Boolean boolValueOf;
        String enterFrom;
        String enterMethod;
        String activityVideoType;
        String activityMobJson;
        String shootWay;
        String groupId;
        String str;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FlashMobDetailViewModel detailModelImpl$follow_shot_impl_release = ((FlashMobDetailBottomSheet) aLambdaS501S0200000_28.l1).getDetailModelImpl$follow_shot_impl_release();
        if (detailModelImpl$follow_shot_impl_release != null) {
            Context context = ((C05VE) aLambdaS501S0200000_28.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FlashMobDetailCommonData commonMobData = ((FlashMobDetailBottomSheet) aLambdaS501S0200000_28.l1).getCommonMobData();
            String itemTrendsType = null;
            if (commonMobData != null) {
                boolValueOf = Boolean.valueOf(commonMobData.isFullPage());
                enterFrom = commonMobData.getEnterFrom();
                enterMethod = commonMobData.getEnterMethod();
                activityVideoType = commonMobData.getActivityVideoType();
                activityMobJson = commonMobData.getActivityMobJson();
                shootWay = commonMobData.getShootWay();
                groupId = commonMobData.getGroupId();
            } else {
                boolValueOf = null;
                enterFrom = null;
                enterMethod = null;
                activityVideoType = null;
                activityMobJson = null;
                shootWay = null;
                groupId = null;
            }
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            DetailFeedParam detailFeedParam = new DetailFeedParam();
            detailFeedParam.setAid(it.getAid());
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                str = "flash_mob_detail_fullscreen";
            } else {
                str = "flash_mob_detail";
            }
            detailFeedParam.setEnterFrom(str);
            detailFeedParam.setPreviousPage(enterFrom);
            detailFeedParam.setFromGroupId(groupId);
            HashMap<String, String> logExtra = detailFeedParam.logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
            logExtra.put("enter_from", detailFeedParam.getEnterFrom());
            HashMap<String, String> logExtra2 = detailFeedParam.logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra2, "logExtra");
            logExtra2.put("previous_page", detailFeedParam.getPreviousPage());
            HashMap<String, String> logExtra3 = detailFeedParam.logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra3, "logExtra");
            if (commonMobData != null) {
                itemTrendsType = commonMobData.getItemTrendsType();
            }
            logExtra3.put("item_trends_type", itemTrendsType);
            if (shootWay != null) {
                HashMap<String, String> logExtra4 = detailFeedParam.logExtra;
                Intrinsics.checkNotNullExpressionValue(logExtra4, "logExtra");
                logExtra4.put("shoot_way", shootWay);
            }
            if (activityVideoType != null) {
                HashMap<String, String> logExtra5 = detailFeedParam.logExtra;
                Intrinsics.checkNotNullExpressionValue(logExtra5, "logExtra");
                logExtra5.put("activity_video_type", activityVideoType);
            }
            if (activityMobJson != null) {
                HashMap<String, String> logExtra6 = detailFeedParam.logExtra;
                Intrinsics.checkNotNullExpressionValue(logExtra6, "logExtra");
                logExtra6.put("activity_mob_json", activityMobJson);
            }
            HashMap<String, String> logExtra7 = detailFeedParam.logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra7, "logExtra");
            logExtra7.put("shoot_enter_detail_method", enterMethod);
            detailFeedRouterBuildRoute.feedParam(detailFeedParam);
            detailFeedRouterBuildRoute.dataExtension(FlashMobDetailDataExtension.class, detailModelImpl$follow_shot_impl_release);
            detailFeedRouterBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        final String emojiSourceName;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        final FavourRpEffectInfo favourRpEmojiInfo;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2;
        FavourRpEffectInfo favourRpEmojiInfo2;
        if (((Boolean) obj).booleanValue()) {
            RedPacketInfoResponse redPacketInfoResponse = FeedVideoRedPacketLynxPanelActivity.d;
            if (redPacketInfoResponse != null && (redPacketInfoLJJLIIIJLLLLLLLZ2 = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null && (favourRpEmojiInfo2 = redPacketInfoLJJLIIIJLLLLLLLZ2.getFavourRpEmojiInfo()) != null) {
                emojiSourceName = favourRpEmojiInfo2.getEmojiSourceName();
            } else {
                emojiSourceName = null;
            }
            FeedVideoRedPacketLynxPanelActivity feedVideoRedPacketLynxPanelActivity = (FeedVideoRedPacketLynxPanelActivity) aLambdaS501S0200000_28.l1;
            if (emojiSourceName != null && emojiSourceName.length() != 0) {
                Intrinsics.checkNotNull(emojiSourceName);
                InterfaceC1297880jln interfaceC1297880jln = (InterfaceC1297880jln) feedVideoRedPacketLynxPanelActivity.c.getValue();
                if (interfaceC1297880jln != null) {
                    interfaceC1297880jln.LIZIZ(emojiSourceName, new ALambdaS71S1000000_20(emojiSourceName, 9), new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.FeedVideoRedPacketLynxPanelActivity$onCreate$1$1$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                            boolean zBooleanValue = bool.booleanValue();
                            if (Intrinsics.areEqual(str, emojiSourceName)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(emojiSourceName);
                                sb.append(" retry download succeed: ");
                                sb.append(zBooleanValue);
                                C0MRZ.LIZJ("FeedVideoRedPacketLynxPanelActivity", StringBuilderCache.release(sb));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            final FeedVideoRedPacketLynxPanelActivity feedVideoRedPacketLynxPanelActivity2 = (FeedVideoRedPacketLynxPanelActivity) aLambdaS501S0200000_28.l1;
            final ALambdaS553S0200000_28 aLambdaS553S0200000_28 = new ALambdaS553S0200000_28(feedVideoRedPacketLynxPanelActivity2, (FeedVideoRedPacketLynxTemplateView) aLambdaS501S0200000_28.l0, 48);
            feedVideoRedPacketLynxPanelActivity2.getClass();
            RedPacketInfoResponse redPacketInfoResponse2 = FeedVideoRedPacketLynxPanelActivity.d;
            if (redPacketInfoResponse2 != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse2.LJJLIIIJLLLLLLLZ()) != null && (favourRpEmojiInfo = redPacketInfoLJJLIIIJLLLLLLLZ.getFavourRpEmojiInfo()) != null && favourRpEmojiInfo.isValid()) {
                InterfaceC1297880jln interfaceC1297880jln2 = (InterfaceC1297880jln) feedVideoRedPacketLynxPanelActivity2.c.getValue();
                if (interfaceC1297880jln2 != null) {
                    String emojiSourceName2 = favourRpEmojiInfo.getEmojiSourceName();
                    Intrinsics.checkNotNull(emojiSourceName2);
                    interfaceC1297880jln2.LIZ(emojiSourceName2, new InterfaceC1726300uun() { // from class: X.0jof
                        @Override // X.InterfaceC1726300uun
                        public final void LIZIZ() {
                            ((ViewStub) feedVideoRedPacketLynxPanelActivity2.b.getValue()).setVisibility(0);
                            feedVideoRedPacketLynxPanelActivity2._$_findCachedViewById(R.id.dj__res_0x7f0a1b6e).setVisibility(8);
                        }

                        @Override // X.InterfaceC1726300uun
                        public final void LIZ() {
                            ((ViewStub) feedVideoRedPacketLynxPanelActivity2.b.getValue()).setVisibility(8);
                            feedVideoRedPacketLynxPanelActivity2._$_findCachedViewById(R.id.dj__res_0x7f0a1b6e).setVisibility(0);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("emojiInfo: ");
                            sb.append(favourRpEmojiInfo.getHasFullScreenEmoji());
                            sb.append(", ");
                            sb.append(favourRpEmojiInfo.getEmojiSourceName());
                            sb.append(' ');
                            C0MRZ.LIZ("FeedVideoRedPacketLynxPanelActivity", StringBuilderCache.release(sb));
                            aLambdaS553S0200000_28.invoke();
                        }

                        @Override // X.InterfaceC1726300uun
                        public final void LIZJ() {
                            ((ViewStub) feedVideoRedPacketLynxPanelActivity2.b.getValue()).setVisibility(8);
                            feedVideoRedPacketLynxPanelActivity2._$_findCachedViewById(R.id.dj__res_0x7f0a1b6e).setVisibility(0);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPlayerError emojiInfo: ");
                            sb.append(favourRpEmojiInfo.getHasFullScreenEmoji());
                            sb.append(", ");
                            sb.append(favourRpEmojiInfo.getEmojiSourceName());
                            sb.append(' ');
                            C0MRZ.LIZIZ("FeedVideoRedPacketLynxPanelActivity", StringBuilderCache.release(sb));
                            aLambdaS553S0200000_28.invoke();
                        }
                    });
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("emojiPlayer is null, emojiInfo: ");
                    sb.append(favourRpEmojiInfo.getHasFullScreenEmoji());
                    sb.append(", ");
                    sb.append(favourRpEmojiInfo.getEmojiSourceName());
                    sb.append(' ');
                    C0MRZ.LIZIZ("FeedVideoRedPacketLynxPanelActivity", StringBuilderCache.release(sb));
                    aLambdaS553S0200000_28.invoke();
                }
            } else {
                C0MRZ.LIZIZ("FeedVideoRedPacketLynxPanelActivity", "favourRpEmojiInfo is null or not valid ");
                aLambdaS553S0200000_28.invoke();
            }
            Function2<? super Boolean, ? super RedPacketInfo, Unit> function2 = FeedVideoRedPacketLynxPanelActivity.h;
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, null);
            }
        } else {
            Function2<? super Boolean, ? super RedPacketInfo, Unit> function22 = FeedVideoRedPacketLynxPanelActivity.h;
            if (function22 != null) {
                function22.invoke(Boolean.FALSE, null);
            }
            ((FeedVideoRedPacketLynxPanelActivity) aLambdaS501S0200000_28.l1).onBackPressed();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String strLJIIIZ;
        String strLIZJ;
        String strLIZLLL;
        Map<String, String> mapLJI;
        String str;
        Map<String, String> mapLJI2;
        String str2;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        HotSpotShootModel hotSpotShootModel = (HotSpotShootModel) aLambdaS501S0200000_28.l0;
        if (hotSpotShootModel != null) {
            strLJIIIZ = hotSpotShootModel.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        bizData.setShootWay(strLJIIIZ);
        bizData.setEnterFrom("trending_page");
        HotSpotShootModel hotSpotShootModel2 = (HotSpotShootModel) aLambdaS501S0200000_28.l0;
        if (hotSpotShootModel2 == null || (strLIZJ = hotSpotShootModel2.LIZJ()) == null) {
            strLIZJ = "trends_feed";
        }
        bizData.setShootEnterFrom(strLIZJ);
        Map mapEmptyMap = (Map) aLambdaS501S0200000_28.l1;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        bizData.setCoreTrackParams(MapsKt__MapsKt.toMutableMap(mapEmptyMap));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HotSpotShootModel hotSpotShootModel3 = (HotSpotShootModel) aLambdaS501S0200000_28.l0;
        if (hotSpotShootModel3 != null && (mapLJI2 = hotSpotShootModel3.LJI()) != null && (str2 = mapLJI2.get("hotspot_params")) != null) {
            linkedHashMap.put("hotspot_params", str2);
        }
        HotSpotShootModel hotSpotShootModel4 = (HotSpotShootModel) aLambdaS501S0200000_28.l0;
        if (hotSpotShootModel4 != null && (mapLJI = hotSpotShootModel4.LJI()) != null && (str = mapLJI.get("search_params")) != null) {
            linkedHashMap.put("search_params", str);
        }
        bizData.activity(new ALambdaS893S0100000_9(linkedHashMap, (Map<String, String>) 202));
        HotSpotShootModel hotSpotShootModel5 = (HotSpotShootModel) aLambdaS501S0200000_28.l0;
        if (hotSpotShootModel5 != null && (strLIZLLL = hotSpotShootModel5.LIZLLL()) != null) {
            bizData.mainShoot(new ALambdaS79S1000000_28(strLIZLLL, 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) throws Resources.NotFoundException {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IPublishService publishService = ((IAVServiceProxy) aLambdaS501S0200000_28.l0).getPublishService();
        FragmentActivity fragmentActivity = ((ChangeBanMusicPublishHelper) aLambdaS501S0200000_28.l1).LIZ;
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            fragmentActivity = null;
        }
        publishService.getClass();
        if (fragmentActivity instanceof MainActivity) {
            C788130Up6.LIZ.getClass();
            ((InterfaceC1347870l4Q) C788130Up6.LJFF(InterfaceC1347870l4Q.class, fragmentActivity)).gL0(null, false);
        }
        FragmentActivity fragmentActivity3 = ((ChangeBanMusicPublishHelper) aLambdaS501S0200000_28.l1).LIZ;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        } else {
            fragmentActivity2 = fragmentActivity3;
        }
        C1DRD c1drd = new C1DRD();
        c1drd.LIZIZ(fragmentActivity2.getString(R.string.__res_0x7f1106ba), new DialogInterface.OnClickListener() { // from class: X.0l4P
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        });
        c1drd.LIZ.LIZIZ = fragmentActivity2.getString(R.string.__res_0x7f1106b9);
        c1drd.LIZ.LIZ = fragmentActivity2.getString(R.string.__res_0x7f1106bb);
        Drawable drawable = fragmentActivity2.getResources().getDrawable(R.drawable.__res_0x7f0806e3);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJIJ = drawable;
        c2260271DSc.LJIJI = 1;
        c2260271DSc.LJIILL = false;
        CreativeStyleDialogFactory.LIZ(fragmentActivity2, 1206, c1drd).show();
        ChangeBanMusicPublishHelper changeBanMusicPublishHelper = (ChangeBanMusicPublishHelper) aLambdaS501S0200000_28.l1;
        int i = it.status_code;
        String strValueOf = String.valueOf(it.message);
        ChangeBanMusicPublishHelper changeBanMusicPublishHelper2 = (ChangeBanMusicPublishHelper) aLambdaS501S0200000_28.l1;
        int i2 = changeBanMusicPublishHelper2.LJI;
        String str = changeBanMusicPublishHelper2.LIZJ;
        changeBanMusicPublishHelper.getClass();
        ChangeBanMusicPublishHelper.LIZJ(i, i2, strValueOf, "unknown", str, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) aLambdaS501S0200000_28.l0;
        if (newFaceStickerBean.effectId != null && newFaceStickerBean.extra != null && ((StickerPropDetailFragment) aLambdaS501S0200000_28.l1).getContext() != null) {
            AiPortraitModelListResponse aiPortraitModelListResponsePeekContent = null;
            IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
            IAIGCLoraService.Business business = IAIGCLoraService.Business.IM_GROUP_CHAT;
            Context context = ((StickerPropDetailFragment) aLambdaS501S0200000_28.l1).getContext();
            Intrinsics.checkNotNull(context);
            String str = ((NewFaceStickerBean) aLambdaS501S0200000_28.l0).effectId;
            Intrinsics.checkNotNull(str);
            String str2 = ((NewFaceStickerBean) aLambdaS501S0200000_28.l0).extra;
            Intrinsics.checkNotNull(str2);
            String str3 = ((NewFaceStickerBean) aLambdaS501S0200000_28.l0).name;
            if (str3 == null) {
                str3 = "";
            }
            IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParam = new IAIGCLoraService.MultiPortraitMobParam("homepage_feed", "", "", C0GJ5.LIZ.intValue(), null, "click_anchor");
            StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aLambdaS501S0200000_28.l1;
            StickerPropDetailViewModel viewModel = stickerPropDetailFragment.getViewModel();
            stickerPropDetailFragment.getClass();
            C693630R2o<AiPortraitModelListResponse> multiPortraitDataList = ((StickerPropDetailState) BaseJediView.DefaultImpls.LIZIZ(stickerPropDetailFragment, viewModel)).getMultiPortraitDataList();
            if (multiPortraitDataList != null) {
                aiPortraitModelListResponsePeekContent = multiPortraitDataList.peekContent();
            }
            iAIGCLoraServiceAigcLoraService.shootMultiPortraitWithFriends(business, context, str, str2, false, str3, multiPortraitMobParam, aiPortraitModelListResponsePeekContent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) aLambdaS501S0200000_28.l0;
        if (newFaceStickerBean.effectId != null && newFaceStickerBean.extra != null && ((HalfStickerPropDetailFragment) aLambdaS501S0200000_28.l1).getContext() != null) {
            AiPortraitModelListResponse aiPortraitModelListResponsePeekContent = null;
            IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
            IAIGCLoraService.Business business = IAIGCLoraService.Business.IM_GROUP_CHAT;
            Context context = ((HalfStickerPropDetailFragment) aLambdaS501S0200000_28.l1).getContext();
            Intrinsics.checkNotNull(context);
            String str = ((NewFaceStickerBean) aLambdaS501S0200000_28.l0).effectId;
            Intrinsics.checkNotNull(str);
            String str2 = ((NewFaceStickerBean) aLambdaS501S0200000_28.l0).extra;
            Intrinsics.checkNotNull(str2);
            String str3 = ((NewFaceStickerBean) aLambdaS501S0200000_28.l0).name;
            if (str3 == null) {
                str3 = "";
            }
            IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParam = new IAIGCLoraService.MultiPortraitMobParam("homepage_feed", "", "", C0GJ5.LIZ.intValue(), null, "click_anchor");
            HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aLambdaS501S0200000_28.l1;
            C693630R2o<AiPortraitModelListResponse> multiPortraitDataList = ((StickerPropDetailState) halfStickerPropDetailFragment.getState(halfStickerPropDetailFragment.getViewModel())).getMultiPortraitDataList();
            if (multiPortraitDataList != null) {
                aiPortraitModelListResponsePeekContent = multiPortraitDataList.peekContent();
            }
            iAIGCLoraServiceAigcLoraService.shootMultiPortraitWithFriends(business, context, str, str2, false, str3, multiPortraitMobParam, aiPortraitModelListResponsePeekContent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        int i;
        LinearLayoutManager linearLayoutManager;
        int iIntValue;
        int iIntValue2;
        Integer numValueOf;
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumStatus status;
        Integer currentEpisode;
        TeenAlbumInfo teenAlbumInfo2;
        TeenAlbumStatus status2;
        Integer currentEpisode2;
        int iIntValue3 = ((Number) obj).intValue();
        int selectedTabPosition = ((DmtTabLayout) aLambdaS501S0200000_28.l0).getSelectedTabPosition();
        if (((LandscapeEpisodeChoosePanelHelper) aLambdaS501S0200000_28.l1).LJIILL == null) {
            int i2 = (selectedTabPosition * 30) + 1;
            if (selectedTabPosition == ((DmtTabLayout) aLambdaS501S0200000_28.l0).getTabCount() - 1) {
                i = ((LandscapeEpisodeChoosePanelHelper) aLambdaS501S0200000_28.l1).LJIIL;
            } else {
                i = (selectedTabPosition + 1) * 30;
            }
            RecyclerView recyclerView = ((LandscapeEpisodeChoosePanelHelper) aLambdaS501S0200000_28.l1).LJIIIIZZ;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                LandscapeEpisodeChoosePanelHelper landscapeEpisodeChoosePanelHelper = (LandscapeEpisodeChoosePanelHelper) aLambdaS501S0200000_28.l1;
                DmtTabLayout dmtTabLayout = (DmtTabLayout) aLambdaS501S0200000_28.l0;
                int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                if (iFindFirstCompletelyVisibleItemPosition == 0) {
                    iFindFirstCompletelyVisibleItemPosition = 0;
                } else if (landscapeEpisodeChoosePanelHelper.LIZJ().al1()) {
                    iFindFirstCompletelyVisibleItemPosition--;
                }
                Aweme awemeLLLLLL = landscapeEpisodeChoosePanelHelper.LJ.LLLLLL(iFindFirstCompletelyVisibleItemPosition);
                if (awemeLLLLLL != null && (teenAlbumInfo2 = awemeLLLLLL.teenAlbumInfo) != null && (status2 = teenAlbumInfo2.getStatus()) != null && (currentEpisode2 = status2.getCurrentEpisode()) != null) {
                    iIntValue = currentEpisode2.intValue();
                } else {
                    iIntValue = 0;
                }
                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                if (iFindLastCompletelyVisibleItemPosition == 0) {
                    iFindLastCompletelyVisibleItemPosition = 0;
                } else if (landscapeEpisodeChoosePanelHelper.LIZJ().al1()) {
                    iFindLastCompletelyVisibleItemPosition--;
                }
                Aweme awemeLLLLLL2 = landscapeEpisodeChoosePanelHelper.LJ.LLLLLL(iFindLastCompletelyVisibleItemPosition);
                if (awemeLLLLLL2 != null && (teenAlbumInfo = awemeLLLLLL2.teenAlbumInfo) != null && (status = teenAlbumInfo.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
                    iIntValue2 = currentEpisode.intValue();
                } else {
                    iIntValue2 = landscapeEpisodeChoosePanelHelper.LJIIL + 1;
                }
                if (i <= iIntValue3 && iIntValue3 < iIntValue) {
                    numValueOf = Integer.valueOf(selectedTabPosition + 1);
                } else if (iIntValue2 + 1 <= iIntValue3 && iIntValue3 <= i2) {
                    numValueOf = Integer.valueOf(selectedTabPosition - 1);
                }
                if (numValueOf != null) {
                    int iIntValue4 = numValueOf.intValue();
                    DmtTabLayout.Tab tabAt = dmtTabLayout.getTabAt(iIntValue4);
                    if (tabAt != null) {
                        tabAt.LIZIZ();
                    }
                    C1306420jzZ.LJFF(landscapeEpisodeChoosePanelHelper.LIZIZ, "scroll", landscapeEpisodeChoosePanelHelper.LIZIZ(), iIntValue4);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        boolean z;
        BaseResponse baseResponse = (BaseResponse) obj;
        int i = 1;
        if (baseResponse != null && baseResponse.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = null;
        C1305070jxO c1305070jxO = null;
        if (z) {
            ((C1309110k3u) aLambdaS501S0200000_28.l1).LJIILLIIL(R.string.__res_0x7f118869);
            Aweme aweme = ((C1309110k3u) aLambdaS501S0200000_28.l1).d;
            if (aweme != null) {
                aweme.teenCollectStatus = 1;
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    statistics.setCollectCount(statistics.getCollectCount() + 1);
                }
            }
            C1309060k3p.LIZ.getClass();
            C1309070k3q.LIZ(true);
            C1309110k3u c1309110k3u = (C1309110k3u) aLambdaS501S0200000_28.l1;
            String str2 = c1309110k3u.f;
            if (str2 != null) {
                c1305070jxO = new C1305070jxO(c1309110k3u.d, true, str2);
            }
            EventBusWrapper.post(c1305070jxO);
            C1311300k7R.LIZIZ(((C1311310k7S) aLambdaS501S0200000_28.l0).LIZ);
        } else {
            ((C1309110k3u) aLambdaS501S0200000_28.l1).LJIILLIIL(R.string.__res_0x7f118868);
            ((C1309110k3u) aLambdaS501S0200000_28.l1).LJIIZILJ();
            if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                i = 2;
            }
            String str3 = ((C1311310k7S) aLambdaS501S0200000_28.l0).LIZ;
            Integer numValueOf = Integer.valueOf(i);
            if (baseResponse != null) {
                str = baseResponse.status_msg;
            }
            C1311300k7R.LIZ(numValueOf, str3, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.publishService().addNationalTask(C1346810l2i.LIZIZ((NationalTask) aLambdaS501S0200000_28.l0));
        RecordParamMethod recordParamMethod = (RecordParamMethod) aLambdaS501S0200000_28.l1;
        String str = recordParamMethod.a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = recordParamMethod.b;
        if (str3 != null) {
            str2 = str3;
        }
        recordParamMethod.getClass();
        int publishTaskSize = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().getPublishTaskSize();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_id", str);
        eventMapBuilderNewBuilder.appendParam("shoot_way", "task_platform");
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("creation_id", string);
        eventMapBuilderNewBuilder.appendParam("publish_cnt", publishTaskSize);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod", "com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod", "sendShootFromTaskPlatformPEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        execute.publishService().addAVNationalTaskTips(((RecordParamMethod) aLambdaS501S0200000_28.l1).LJII(C1346810l2i.LIZIZ((NationalTask) aLambdaS501S0200000_28.l0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        TeenBaseFeedViewHolder teenBaseFeedViewHolder;
        Boolean bool = (Boolean) obj;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = ((TeenSubscribeFeedFragment) aLambdaS501S0200000_28.l1).RV().LLIIIL();
        if (interfaceC1306000jytLLIIIL instanceof TeenBaseFeedViewHolder) {
            teenBaseFeedViewHolder = (TeenBaseFeedViewHolder) interfaceC1306000jytLLIIIL;
        } else {
            teenBaseFeedViewHolder = null;
        }
        if (bool.booleanValue()) {
            C1307700k1d c1307700k1d = (C1307700k1d) aLambdaS501S0200000_28.l0;
            if (!c1307700k1d.LIZIZ) {
                c1307700k1d.LIZIZ = true;
                c1307700k1d.LIZ.setVisibility(0);
                ObjectAnimator.ofFloat(c1307700k1d.LIZ, "alpha", 0.0f, 1.0f).setDuration(200L).start();
                Keva.getRepo("check_guide_showed").storeString("last_show_date", C1307700k1d.LIZJ);
                C1307700k1d.LIZLLL = C1307700k1d.LIZJ;
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
                eventMapBuilderNewBuilder.appendParam("to_page", "homepage_hot");
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("teen_page_enter_guide_button_popup", mapBuilder);
            }
            if (teenBaseFeedViewHolder != null) {
                teenBaseFeedViewHolder.LIZIZ();
            }
        } else {
            final C1307700k1d c1307700k1d2 = (C1307700k1d) aLambdaS501S0200000_28.l0;
            if (c1307700k1d2.LIZIZ) {
                ObjectAnimator duration = ObjectAnimator.ofFloat(c1307700k1d2.LIZ, "alpha", 1.0f, 0.0f).setDuration(200L);
                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0k1G
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c1307700k1d2.LIZ.setVisibility(8);
                    }
                });
                duration.start();
                c1307700k1d2.LIZIZ = false;
            }
            if (teenBaseFeedViewHolder != null) {
                teenBaseFeedViewHolder.LJFF();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String cityCode;
        List<HotSearchItem> trendingList;
        List<HotSearchItem> list;
        int mBoardType;
        List<HotSearchItem> trendingList2;
        List<HotSearchItem> listDistinct;
        List<HotSearchItem> list2;
        HotSearchEntity data;
        List<HotSearchItem> list3;
        HotSearchListResponse it = (HotSearchListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HotSpotRepo hotSpotRepo = (HotSpotRepo) aLambdaS501S0200000_28.l1;
        C1320120kLf c1320120kLf = (C1320120kLf) aLambdaS501S0200000_28.l0;
        hotSpotRepo.getClass();
        HotSearchEntity data2 = it.getData();
        if (data2 != null && (list2 = data2.getList()) != null && (!list2.isEmpty()) && (data = it.getData()) != null && (list3 = data.getList()) != null) {
            int i = 0;
            for (HotSearchItem hotSearchItem : list3) {
                if (hotSearchItem.isAd()) {
                    hotSearchItem.setPosition(0);
                } else if (hotSearchItem.getPosition() > 0) {
                    i++;
                    hotSearchItem.setPosition(i);
                }
            }
        }
        HotSearchEntity data3 = it.getData();
        String mBoardSubType = null;
        if (data3 != null && (trendingList2 = data3.getTrendingList()) != null && trendingList2.size() >= 5) {
            HotSearchEntity data4 = it.getData();
            Intrinsics.checkNotNull(data4);
            if (!TextUtils.isEmpty(data4.getTrendingDesc())) {
                String str = HotSpotUtils.LIZ;
                HotSearchEntity data5 = it.getData();
                Intrinsics.checkNotNull(data5);
                String trendingDesc = data5.getTrendingDesc();
                if (trendingDesc == null) {
                    trendingDesc = "";
                }
                HotSpotUtils.LIZ = trendingDesc;
            }
            HotSearchEntity data6 = it.getData();
            Intrinsics.checkNotNull(data6);
            List<HotSearchItem> trendingList3 = data6.getTrendingList();
            if (trendingList3 != null) {
                Iterator<T> it2 = trendingList3.iterator();
                while (it2.hasNext()) {
                    ((HotSearchItem) it2.next()).setTrending(true);
                }
            }
            HotSearchEntity data7 = it.getData();
            Intrinsics.checkNotNull(data7);
            List<HotSearchItem> list4 = data7.getList();
            if (list4 != null) {
                list4.addAll(trendingList2);
            }
            HotSearchEntity data8 = it.getData();
            Intrinsics.checkNotNull(data8);
            HotSearchEntity data9 = it.getData();
            Intrinsics.checkNotNull(data9);
            List<HotSearchItem> list5 = data9.getList();
            if (list5 != null) {
                listDistinct = CollectionsKt___CollectionsKt.distinct(list5);
            } else {
                listDistinct = null;
            }
            data8.setList(listDistinct);
        }
        HotSpotBoardTabStruct hotSpotBoardTabStruct = c1320120kLf.LJ;
        HotSearchEntity data10 = it.getData();
        if (data10 != null) {
            cityCode = data10.getCityCode();
        } else {
            cityCode = null;
        }
        List<HotSpotBoardTabStruct> boardTabs = it.getBoardTabs();
        if (boardTabs != null && !boardTabs.isEmpty()) {
            List<HotSpotBoardTabStruct> boardTabs2 = it.getBoardTabs();
            HotSpotBoardTabStruct hotSpotBoardTabStruct2 = c1320120kLf.LJ;
            if (hotSpotBoardTabStruct2 != null) {
                mBoardType = hotSpotBoardTabStruct2.getMBoardType();
            } else {
                mBoardType = 0;
            }
            HotSpotBoardTabStruct hotSpotBoardTabStruct3 = c1320120kLf.LJ;
            if (hotSpotBoardTabStruct3 != null) {
                mBoardSubType = hotSpotBoardTabStruct3.getMBoardSubType();
            }
            int iLIZ = C1319460kKb.LIZ(mBoardType, mBoardSubType, boardTabs2);
            List<HotSpotBoardTabStruct> boardTabs3 = it.getBoardTabs();
            Intrinsics.checkNotNull(boardTabs3);
            HotSpotBoardTabStruct hotSpotBoardTabStruct4 = boardTabs3.get(iLIZ);
            if (hotSpotBoardTabStruct != null) {
                String mBoardSubType2 = hotSpotBoardTabStruct.getMBoardSubType();
                if (mBoardSubType2 == null) {
                    mBoardSubType2 = hotSpotBoardTabStruct4.getMBoardSubType();
                }
                hotSpotBoardTabStruct.setMBoardSubType(mBoardSubType2);
                String mTabName = hotSpotBoardTabStruct.getMTabName();
                if (mTabName == null) {
                    mTabName = hotSpotBoardTabStruct4.getMTabName();
                }
                hotSpotBoardTabStruct.setMTabName(mTabName);
                String mHeader = hotSpotBoardTabStruct.getMHeader();
                if (mHeader == null) {
                    mHeader = hotSpotBoardTabStruct4.getMHeader();
                }
                hotSpotBoardTabStruct.setMHeader(mHeader);
                UrlModel mIcon = hotSpotBoardTabStruct.getMIcon();
                if (mIcon == null) {
                    mIcon = hotSpotBoardTabStruct4.getMIcon();
                }
                hotSpotBoardTabStruct.setMIcon(mIcon);
                UrlModel mIconLight = hotSpotBoardTabStruct.getMIconLight();
                if (mIconLight == null) {
                    mIconLight = hotSpotBoardTabStruct4.getMIconLight();
                }
                hotSpotBoardTabStruct.setMIconLight(mIconLight);
            }
        }
        HotSearchEntity data11 = it.getData();
        if (data11 != null && (list = data11.getList()) != null) {
            for (HotSearchItem hotSearchItem2 : list) {
                hotSearchItem2.channelInfo = hotSpotBoardTabStruct;
                if (hotSpotBoardTabStruct != null && hotSpotBoardTabStruct.getMBoardType() == 1) {
                    hotSearchItem2.cityCode = cityCode;
                }
            }
        }
        HotSearchEntity data12 = it.getData();
        if (data12 != null && (trendingList = data12.getTrendingList()) != null) {
            for (HotSearchItem hotSearchItem3 : trendingList) {
                hotSearchItem3.channelInfo = hotSpotBoardTabStruct;
                if (hotSpotBoardTabStruct != null && hotSpotBoardTabStruct.getMBoardType() == 1) {
                    hotSearchItem3.cityCode = cityCode;
                }
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        Integer numValueOf;
        String word;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        String fromGroupId;
        String strLJFF;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HotSearchItem hotSearchItem = (HotSearchItem) aLambdaS501S0200000_28.l0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
        String fromGroupId2 = null;
        HotSpotShootModel hotSpotShootModel = null;
        if (hotSearchItem != null) {
            numValueOf = Integer.valueOf(hotSearchItem.getPosition());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("rank", numValueOf);
        if (hotSearchItem != null) {
            word = hotSearchItem.getWord();
        } else {
            word = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", word);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_challenge_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.MobUtils", "com.ss.android.ugc.aweme.hotspot.utils.MobUtils", "mobItemChallengeClick", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;)V", "0");
        if (HotSpotShootSameAIStyleAB.LIZ()) {
            Map<String, String> mapI2 = ((HotSpotViewHolder) aLambdaS501S0200000_28.l1).i2();
            Context context = ((HotSpotViewHolder) aLambdaS501S0200000_28.l1).itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Activity activity = (Activity) context;
            HotSearchItem hotSearchItem2 = (HotSearchItem) aLambdaS501S0200000_28.l0;
            Context context2 = ((HotSpotViewHolder) aLambdaS501S0200000_28.l1).itemView.getContext();
            if (context2 instanceof FragmentActivity) {
                fragmentActivity2 = (FragmentActivity) context2;
            } else {
                fragmentActivity2 = null;
            }
            Aweme awemeAl1 = C2002107m4.al1(fragmentActivity2);
            if (awemeAl1 != null) {
                fromGroupId = awemeAl1.getFromGroupId();
            } else {
                fromGroupId = null;
            }
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (hotSearchItem2 != null) {
                HotSpotShootModel hotSpotShootModel2 = new HotSpotShootModel(null);
                hotSpotShootModel2.LJJ("trending_challenge_more");
                hotSpotShootModel2.LJIILL("trending_more_board");
                hotSpotShootModel2.LJIILLIIL(fromGroupId);
                hotSpotShootModel2.LJIJ(hotSearchItem2.getWord());
                hotSpotShootModel2.LJIIZILJ(hotSearchItem2.getSentenceId());
                hotSpotShootModel2.LJIJI(mapI2);
                String strLJIIJ = hotSpotShootModel2.LJIIJ();
                if ((strLJIIJ == null || strLJIIJ.length() == 0) && (strLJFF = hotSpotShootModel2.LJFF()) != null && strLJFF.length() != 0) {
                    hotSpotShootModel2.LJJI(hotSpotShootModel2.LJFF());
                }
                ChallengeInfo challengeInfo = hotSearchItem2.getChallengeInfo();
                if (challengeInfo != null) {
                    hotSpotShootModel2.LJIILJJIL(challengeInfo.getStickerId());
                    hotSpotShootModel2.LJIJJLI(challengeInfo.getAnchorId());
                    hotSpotShootModel2.LJIL(challengeInfo.isImageTemplate());
                    String musicId = hotSearchItem2.parseMusicId(hotSearchItem2.getChallengeInfo().getMusicIds(), AppContextManager.INSTANCE.getAppId());
                    if (musicId != null) {
                        hotSpotShootModel2.LJIJJ(musicId);
                    }
                    hotSpotShootModel2.LJIIL(challengeInfo.isAiEffect());
                }
                String challengeId = hotSearchItem2.getChallengeId();
                if (challengeId == null) {
                    challengeId = "";
                }
                hotSpotShootModel2.LJIILIIL(challengeId);
                hotSpotShootModel = hotSpotShootModel2;
            }
            HotSpotShootUtils.LJ(activity, hotSpotShootModel, true, false);
        } else {
            Map<String, String> mapI22 = ((HotSpotViewHolder) aLambdaS501S0200000_28.l1).i2();
            Context context3 = ((HotSpotViewHolder) aLambdaS501S0200000_28.l1).itemView.getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity3 = (FragmentActivity) context3;
            HotSearchItem hotSearchItem3 = (HotSearchItem) aLambdaS501S0200000_28.l0;
            Context context4 = ((HotSpotViewHolder) aLambdaS501S0200000_28.l1).itemView.getContext();
            if (context4 instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context4;
            } else {
                fragmentActivity = null;
            }
            Aweme awemeAl12 = C2002107m4.al1(fragmentActivity);
            if (awemeAl12 != null) {
                fromGroupId2 = awemeAl12.getFromGroupId();
            }
            HotSpotShootUtils.LIZJ(fragmentActivity3, hotSearchItem3, null, "trending_challenge_more", "trending_more_board", fromGroupId2, false, null, mapI22, 396);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        String word;
        String strRelease;
        CopyOnWriteArrayList copyOnWriteArrayList;
        String word2;
        String word3;
        HotSearchItem hotSearchItem = (HotSearchItem) obj;
        HotSpotCurShowSpotPresenter hotSpotCurShowSpotPresenter = (HotSpotCurShowSpotPresenter) aLambdaS501S0200000_28.l1;
        Intrinsics.checkNotNull(hotSearchItem);
        C1319820kLB c1319820kLB = (C1319820kLB) aLambdaS501S0200000_28.l0;
        hotSpotCurShowSpotPresenter.getClass();
        String word4 = null;
        if (hotSearchItem == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            String word5 = hotSearchItem.getWord();
            HotSearchItem parentWord = hotSearchItem.getParentWord();
            if (parentWord != null) {
                word = parentWord.getWord();
            } else {
                word = null;
            }
            sb.append(C1320040kLX.LIZIZ(word5, word));
            sb.append(0);
            strRelease = StringBuilderCache.release(sb);
        }
        AbstractC1320090kLc abstractC1320090kLcGl1 = c1319820kLB.g.gl1(strRelease);
        C1319610kKq c1319610kKq = c1319820kLB.h;
        if (abstractC1320090kLcGl1 == null) {
            c1319610kKq.getClass();
        } else {
            C0QWN.LIZIZ(c1319610kKq.x, abstractC1320090kLcGl1);
        }
        FragmentActivity context = ((HotSpotCurShowSpotPresenter) aLambdaS501S0200000_28.l1).getQContext().activity();
        String word6 = hotSearchItem.getWord();
        HotSearchItem parentWord2 = hotSearchItem.getParentWord();
        if (parentWord2 != null) {
            word4 = parentWord2.getWord();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        C1319970kLQ.LIZIZ(context).b.setValue(word4);
        C1319970kLQ.LIZIZ(context).a.setValue(word6);
        C1259590im2.LIZIZ(BusinessTagType.HOTSPOT_ID.getName(), hotSearchItem.getSentenceId());
        InterfaceC1319930kLM interfaceC1319930kLM = ((C1319820kLB) aLambdaS501S0200000_28.l0).f.A;
        if (interfaceC1319930kLM != null) {
            interfaceC1319930kLM.LJIIJJI();
            if (!Intrinsics.areEqual(hotSearchItem.getWord(), ((C1319820kLB) aLambdaS501S0200000_28.l0).d.getKeyword()) && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((C1319820kLB) aLambdaS501S0200000_28.l0).g.s.getValue()) != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    HotSearchItem hotSearchItem2 = (HotSearchItem) it.next();
                    if (TextUtils.equals(hotSearchItem2.getWord(), hotSearchItem.getWord())) {
                        HotSearchItem parentWord3 = hotSearchItem2.getParentWord();
                        if (parentWord3 == null || (word2 = parentWord3.getWord()) == null) {
                            word2 = "";
                        }
                        HotSearchItem parentWord4 = hotSearchItem.getParentWord();
                        if (parentWord4 == null || (word3 = parentWord4.getWord()) == null) {
                            word3 = "";
                        }
                        if (TextUtils.equals(word2, word3)) {
                            if (i > 0 && i > copyOnWriteArrayList.size() - 8) {
                                ((C1319820kLB) aLambdaS501S0200000_28.l0).f.hl1();
                            }
                        }
                    }
                    i++;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011a A[PHI: r3
      0x011a: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:34:0x0116, B:16:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$72(kotlin.jvm.internal.ALambdaS501S0200000_28 r43, java.lang.Object r44) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS501S0200000_28.invoke$72(kotlin.jvm.internal.ALambdaS501S0200000_28, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011f A[PHI: r2
      0x011f: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:34:0x011b, B:16:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$74(kotlin.jvm.internal.ALambdaS501S0200000_28 r41, java.lang.Object r42) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS501S0200000_28.invoke$74(kotlin.jvm.internal.ALambdaS501S0200000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        int iIntValue;
        int iIntValue2;
        boolean z;
        String imprId;
        int i;
        String imprId2;
        int iIntValue3;
        int iIntValue4;
        boolean z2;
        TeenAlbumModel teenAlbumModel = (TeenAlbumModel) obj;
        EpisodeChoosePanelViewModel episodeChoosePanelViewModel = (EpisodeChoosePanelViewModel) aLambdaS501S0200000_28.l1;
        int i2 = ((C1306550jzm) aLambdaS501S0200000_28.l0).LIZJ;
        episodeChoosePanelViewModel.getClass();
        if (teenAlbumModel != null && teenAlbumModel.status_code == 0) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        Integer maxCursor = teenAlbumModel.getMaxCursor();
                        if (maxCursor != null) {
                            iIntValue4 = maxCursor.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        episodeChoosePanelViewModel.i = iIntValue4;
                        Integer hasMore = teenAlbumModel.getHasMore();
                        if (hasMore != null && hasMore.intValue() == 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        episodeChoosePanelViewModel.j = z2;
                    }
                } else {
                    Integer minCursor = teenAlbumModel.getMinCursor();
                    if (minCursor != null) {
                        iIntValue3 = minCursor.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    episodeChoosePanelViewModel.h = iIntValue3;
                }
            } else {
                Integer minCursor2 = teenAlbumModel.getMinCursor();
                if (minCursor2 != null) {
                    iIntValue = minCursor2.intValue();
                } else {
                    iIntValue = 0;
                }
                episodeChoosePanelViewModel.h = iIntValue;
                Integer maxCursor2 = teenAlbumModel.getMaxCursor();
                if (maxCursor2 != null) {
                    iIntValue2 = maxCursor2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                episodeChoosePanelViewModel.i = iIntValue2;
                Integer hasMore2 = teenAlbumModel.getHasMore();
                if (hasMore2 != null && hasMore2.intValue() == 0) {
                    z = false;
                } else {
                    z = true;
                }
                episodeChoosePanelViewModel.j = z;
            }
            List<Aweme> listLIZ = C01NW.LIZ(teenAlbumModel.getItems(), false);
            if (listLIZ.isEmpty()) {
                episodeChoosePanelViewModel.cl1(i2, -1, 0);
            } else {
                com.ss.android.ugc.aweme.feed.model.LogPbBean logPb = teenAlbumModel.getLogPb();
                Integer numValueOf = null;
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(imprId)) {
                    for (Aweme aweme : listLIZ) {
                        com.ss.android.ugc.aweme.feed.model.LogPbBean logPb2 = teenAlbumModel.getLogPb();
                        if (logPb2 != null) {
                            imprId2 = logPb2.getImprId();
                        } else {
                            imprId2 = null;
                        }
                        aweme.setRequestId(imprId2);
                    }
                }
                C821360W3v.LIZ("album", listLIZ);
                Integer minCursor3 = teenAlbumModel.getMinCursor();
                Integer maxCursor3 = teenAlbumModel.getMaxCursor();
                if (maxCursor3 != null) {
                    numValueOf = Integer.valueOf(maxCursor3.intValue() - 1);
                }
                episodeChoosePanelViewModel.Yk1(minCursor3, numValueOf, listLIZ);
                ArrayList arrayList = new ArrayList();
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            arrayList.addAll(episodeChoosePanelViewModel.b);
                            arrayList.addAll(listLIZ);
                        }
                    } else {
                        arrayList.addAll(listLIZ);
                        arrayList.addAll(episodeChoosePanelViewModel.b);
                    }
                } else {
                    arrayList.addAll(listLIZ);
                }
                episodeChoosePanelViewModel.b = arrayList;
                episodeChoosePanelViewModel.cl1(i2, 0, 0);
                if (i2 == 0) {
                    MutableLiveData<Integer> mutableLiveData = episodeChoosePanelViewModel.c;
                    if (episodeChoosePanelViewModel.al1()) {
                        i = (episodeChoosePanelViewModel.f12892m - episodeChoosePanelViewModel.h) + 1;
                    } else {
                        i = episodeChoosePanelViewModel.f12892m - episodeChoosePanelViewModel.h;
                    }
                    mutableLiveData.setValue(Integer.valueOf(i));
                }
            }
        } else {
            episodeChoosePanelViewModel.cl1(i2, -2, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS501S0200000_28 aLambdaS501S0200000_28, Object obj) {
        int i;
        final C1308050k2C c1308050k2CLIZ;
        MutableLiveData<TeenGuidePageConfItem> mutableLiveData;
        TeenGuidePageConfItem value;
        TeenGuidePageAgeScopeInfoItem teenAgeScopeInfo;
        final int ageScope;
        String title;
        TeenGuidePageAgeScopeInfoItem teenAgeScopeInfo2;
        ViewGroup viewGroup;
        Status status = (Status) obj;
        if (status == null) {
            i = -1;
        } else {
            i = C777780UWf.LIZ[status.ordinal()];
            if (i == 1) {
                ViewGroup viewGroup2 = ((C1308170k2O) aLambdaS501S0200000_28.l1).f;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                C1307750k1i c1307750k1i = ((C1308170k2O) aLambdaS501S0200000_28.l1).c;
                if (c1307750k1i != null && (c1308050k2CLIZ = C08C7.LIZ(c1307750k1i.LIZIZ.get())) != null && (mutableLiveData = c1308050k2CLIZ.b) != null && (value = mutableLiveData.getValue()) != null && (teenAgeScopeInfo = value.getTeenAgeScopeInfo()) != null && (ageScope = teenAgeScopeInfo.getAgeScope()) > 0) {
                    if (AccountProxyService.userService().isLogin()) {
                        HashMap<String, String> map = new HashMap<>();
                        map.put("age_scope", String.valueOf(ageScope));
                        c1307750k1i.LIZ.postEditProfile(4, map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<TeenUserResponse>() { // from class: X.0k28
                            @Override // X.AbstractC1515405pl, io.reactivex.Observer
                            public final void onError(Throwable e) {
                                MutableLiveData<Status> mutableLiveData2;
                                Intrinsics.checkNotNullParameter(e, "e");
                                C1308050k2C c1308050k2C = c1308050k2CLIZ;
                                if (c1308050k2C != null && (mutableLiveData2 = c1308050k2C.c) != null) {
                                    mutableLiveData2.setValue(Status.RESP_ERR);
                                }
                            }

                            @Override // X.AbstractC1515405pl, io.reactivex.Observer
                            public final void onNext(Object obj2) {
                                MutableLiveData<Status> mutableLiveData2;
                                Status status2;
                                TeenUserResponse t2 = (TeenUserResponse) obj2;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                TeenUserSelf teenUserSelfLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                                if (teenUserSelfLJJLIIIJLJLI != null) {
                                    teenUserSelfLJJLIIIJLJLI.setHasLogin(true);
                                    C1305620jyH.LIZIZ.updateCurrentUser(teenUserSelfLJJLIIIJLJLI);
                                }
                                C1308050k2C c1308050k2C = c1308050k2CLIZ;
                                if (c1308050k2C != null && (mutableLiveData2 = c1308050k2C.c) != null) {
                                    if (t2.status_code == 0) {
                                        TeenModeEnterOptService.INSTANCE.setCurrentAgeScope(ageScope);
                                        status2 = Status.SUCCESS;
                                    } else {
                                        status2 = Status.RESP_ERR;
                                    }
                                    mutableLiveData2.setValue(status2);
                                }
                            }
                        });
                    } else {
                        c1307750k1i.LIZ.postUpdateDeviceTeen(null, Integer.valueOf(ageScope)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<DeviceTeenResponse>() { // from class: X.0k29
                            @Override // X.AbstractC1515405pl, io.reactivex.Observer
                            public final void onError(Throwable e) {
                                MutableLiveData<Status> mutableLiveData2;
                                Intrinsics.checkNotNullParameter(e, "e");
                                C1308050k2C c1308050k2C = c1308050k2CLIZ;
                                if (c1308050k2C != null && (mutableLiveData2 = c1308050k2C.c) != null) {
                                    mutableLiveData2.setValue(Status.RESP_ERR);
                                }
                            }

                            @Override // X.AbstractC1515405pl, io.reactivex.Observer
                            public final void onNext(Object obj2) {
                                MutableLiveData<Status> mutableLiveData2;
                                Status status2;
                                DeviceTeenResponse t2 = (DeviceTeenResponse) obj2;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                C1305620jyH.LIZIZ.updateCurrentUser(C1314160kC3.LIZJ(t2));
                                C1308050k2C c1308050k2C = c1308050k2CLIZ;
                                if (c1308050k2C != null && (mutableLiveData2 = c1308050k2C.c) != null) {
                                    if (t2.status_code == 0) {
                                        TeenModeEnterOptService.INSTANCE.setCurrentAgeScope(ageScope);
                                        status2 = Status.SUCCESS;
                                    } else {
                                        status2 = Status.RESP_ERR;
                                    }
                                    mutableLiveData2.setValue(status2);
                                }
                            }
                        });
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 2) {
            if (i != 3 && (viewGroup = ((C1308170k2O) aLambdaS501S0200000_28.l1).f) != null) {
                viewGroup.setVisibility(8);
            }
        } else {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            TeenGuidePageConfItem value2 = ((C1308050k2C) aLambdaS501S0200000_28.l0).b.getValue();
            if (value2 == null || (teenAgeScopeInfo2 = value2.getTeenAgeScopeInfo()) == null || (title = teenAgeScopeInfo2.getTitle()) == null) {
                title = "";
            }
            eventMapBuilderNewBuilder.appendParam("selected_age", title);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_content_landing_page_next", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.intro.TeenNewUserIntroAgeFragment", "com.ss.android.ugc.aweme.teen.profile.intro.TeenNewUserIntroAgeFragment$initViewModel$2", "invoke", "(Lcom/ss/android/ugc/aweme/teen/profile/intro/viewmodel/Status;)V", "0");
            ViewGroup viewGroup3 = ((C1308170k2O) aLambdaS501S0200000_28.l1).f;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            FragmentActivity activity = ((C1308170k2O) aLambdaS501S0200000_28.l1).getActivity();
            if (activity != null) {
                activity.finish();
            }
            FragmentActivity activity2 = ((C1308170k2O) aLambdaS501S0200000_28.l1).getActivity();
            if (activity2 != null) {
                DuxToast.showText(activity2, "设置成功");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(Bundle bundle, TeenRecommendC2Fragment teenRecommendC2Fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = teenRecommendC2Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(NewFaceStickerBean newFaceStickerBean, HalfStickerPropDetailFragment halfStickerPropDetailFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = newFaceStickerBean;
        this.l1 = halfStickerPropDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(NationalTask nationalTask, RecordParamMethod recordParamMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = nationalTask;
        this.l1 = recordParamMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(JSONObject jSONObject, RecordParamMethod recordParamMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = recordParamMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(DmtTabLayout dmtTabLayout, LandscapeEpisodeChoosePanelHelper landscapeEpisodeChoosePanelHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = dmtTabLayout;
        this.l1 = landscapeEpisodeChoosePanelHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(NewFaceStickerBean newFaceStickerBean, StickerPropDetailFragment stickerPropDetailFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = newFaceStickerBean;
        this.l1 = stickerPropDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(MaterialStruct materialStruct, MaterialDetailActivity materialDetailActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = materialStruct;
        this.l1 = materialDetailActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS501S0200000_28(MusicChartDetailViewModel musicChartDetailViewModel, DspMusicChartDataExtension dspMusicChartDataExtension, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicChartDetailViewModel;
        this.l1 = dspMusicChartDataExtension;
    }
}
