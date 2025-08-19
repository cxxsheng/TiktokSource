package kotlin.jvm.internal;

import X.C036Z;
import X.C0LOG;
import X.C0MEK;
import X.C1004350c8M;
import X.C1013680cNP;
import X.C1067260dlp;
import X.C10FP;
import X.C1139170fdo;
import X.C1139710feg;
import X.C1230020i0L;
import X.C1230070i0Q;
import X.C1230110i0U;
import X.C1230310i0o;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C15CB;
import X.C15CC;
import X.C1685470tqw;
import X.C1686070tru;
import X.C1686110try;
import X.C1686120trz;
import X.C1686860ttB;
import X.C1688430tvi;
import X.C1758560vkp;
import X.C18ED;
import X.C1919420zwH;
import X.C1920320zxj;
import X.C1ADH;
import X.C1ADI;
import X.C1ADL;
import X.C1ADM;
import X.C1ADN;
import X.C1ADO;
import X.C1ADP;
import X.C1ADX;
import X.C1AF7;
import X.C1AGK;
import X.C1AGL;
import X.C1AGW;
import X.C1AI5;
import X.C1AIX;
import X.C1AKS;
import X.C1AKT;
import X.C1AKV;
import X.C1AWQ;
import X.C1B1I;
import X.C1B3V;
import X.C1B4Q;
import X.C1B6Z;
import X.C1B7K;
import X.C1B7T;
import X.C1B88;
import X.C1B8D;
import X.C1B8E;
import X.C1B8J;
import X.C1B8L;
import X.C1B9M;
import X.C1BA0;
import X.C1BA2;
import X.C1BB1;
import X.C1BB2;
import X.C1BB3;
import X.C1BB5;
import X.C1BBG;
import X.C1BHJ;
import X.C1BIW;
import X.C1BIY;
import X.C1BKR;
import X.C1BTA;
import X.C1DWK;
import X.C20018613Ef;
import X.C20222813xn;
import X.C21629519e6;
import X.C2178271A6s;
import X.C2179271AAo;
import X.C2179831ACs;
import X.C2180231AEg;
import X.C2185311AXu;
import X.C2185781AZp;
import X.C2186041AaF;
import X.C2186741AbN;
import X.C2187041Abr;
import X.C2187151Ac2;
import X.C2187251AcC;
import X.C2188271Adq;
import X.C2188301Adt;
import X.C2190661Ahh;
import X.C2190731Aho;
import X.C2193771Ami;
import X.C2194301AnZ;
import X.C2195261Ap7;
import X.C2202071B0g;
import X.C2203431B5m;
import X.C2204121B8d;
import X.C2204221B8n;
import X.C2204291B8u;
import X.C2204831BAw;
import X.C2204841BAx;
import X.C2204851BAy;
import X.C2205141BCb;
import X.C2206971BJc;
import X.C2207491BLc;
import X.C2207671BLu;
import X.C2208391BOo;
import X.C2259771DQe;
import X.C2259781DQf;
import X.C2384211IEu;
import X.C2401111IsM;
import X.C320300CaH;
import X.C3253017w;
import X.C408870Ftq;
import X.C547260LRp;
import X.C552230LeU;
import X.C569020MDh;
import X.C784070UiY;
import X.C789390Ur8;
import X.C806920VeJ;
import X.InterfaceC2186311Aag;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199861AwX;
import X.InterfaceC2199991Awk;
import X.InterfaceC2201931Azs;
import X.InterfaceC2202081B0h;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.gamestickerv2.config.AlignMode;
import com.bytedance.android.livesdkapi.gamestickerv2.config.LogEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.CoverLoadComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutMainComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutQuestionCacheComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutRepoComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.PageRefreshComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.TopSearchBarComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutRouteService;
import com.bytedance.ies.ugc.aweme.interest.album.list.InterestAwemeFragment$setUpFluent$1$1$1;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.LearningCommonLynxCardHolder;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseNormalCardHolder;
import com.bytedance.ies.ugc.aweme.learning.model.CommonResponse;
import com.bytedance.ies.ugc.aweme.learning.utils.PageJumper;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviGuideState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviVirtualRoleState;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.AddToPlaylistResponse;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedLoadingAnimationOptExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFeedListFpsOpt;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFirstCacheReplaceOpt;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecUseCacheOpt;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2feed.exp.PreviewAutoRefreshExp;
import com.ss.android.ugc.aweme.c2page.api.IC2ComponentService;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.config.C2CoverStrategy;
import com.ss.android.ugc.aweme.c2page.common.exp.C2CoverBaseColorExp;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterReplaceExp;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.PageConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.PresenterAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.dislike.DislikeConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.FirstFetchMode;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PageStyleConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PreloadType;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability.MobClickPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability.SightPresenter;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EnterMethodQuickInitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2LivePreviewExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2NitaPreloadExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecActionPanelBackOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecDiskCacheCountExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2TraitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2VideoSurfaceOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.CoverDraweeHolderOpt;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.OrderCountResponse;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.bubble.OrderSideBarEntranceState;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB;
import com.ss.android.ugc.aweme.dsp.collect.MixCollectionInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.DspSearchMusicResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicPlaylistSortResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.SearchResultStruct;
import com.ss.android.ugc.aweme.dsp.entrance.DspPageShowHelper;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditResponse;
import com.ss.android.ugc.aweme.exp.C2PreCreateWhenIdleExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailUserViewHolder;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.hubble.feed.ab.ClickAvatarJumpPersonalPageExp;
import com.ss.android.ugc.aweme.hubble.feed.ab.DetailDragExitEnable;
import com.ss.android.ugc.aweme.hubble.feed.ab.DetailFeedRouterUseV2;
import com.ss.android.ugc.aweme.hubble.feed.ab.DoubleDualEnterDetailAnimUseV2;
import com.ss.android.ugc.aweme.hubble.feed.ab.MiddlePageCardBackgroundColorExp;
import com.ss.android.ugc.aweme.hubble.feed.ab.MiddlePageFeedDefaultGenreTypeExp;
import com.ss.android.ugc.aweme.hubble.feed.ab.MiddlePageFeedSupportDigg;
import com.ss.android.ugc.aweme.hubble.feed.ab.SearchHubbleDoubleListElementConfig;
import com.ss.android.ugc.aweme.hubble.feed.fixWrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerState;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.media.CollectMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.DeleteCollectedMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.CreatePlaylistResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.DeletePlaylistMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetCreatedPlaylistsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetMixCollectionResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetRecommendPlaylistResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.NetPlaylist;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.PlaylistDetailResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.SortPlaylistTracksResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.UpdatePlaylistResponse;
import com.ss.android.ugc.aweme.miniluna.idl.search.NetSearchEntity;
import com.ss.android.ugc.aweme.miniluna.idl.search.NetSearchResultGroup;
import com.ss.android.ugc.aweme.miniluna.idl.search.NetSearchResultItem;
import com.ss.android.ugc.aweme.miniluna.idl.search.SearchResponse;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshOptSetting;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.CacheType;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.InnerCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live.LiveCardUtilsForJingXuan;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MediaPreloadComponent$initStateObserver$2$1$1;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.layout.MLChannelLayoutConfig;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.OutFlowFastLoadMoreCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.model.LuckyCatRequestException;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDetailList;
import com.ss.android.ugc.aweme.music.model.SimpleMusicDetail;
import com.ss.android.ugc.aweme.music.network.bean.MusicList;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.clonex.IFriendsFetcher;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewState;
import com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectViewModel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes42.dex */
public class AFLambdaS405S0000000_46 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(322);
    public final int $t;

    public static AFLambdaS405S0000000_46 get$arr$(int i) {
        AFLambdaS405S0000000_46 aFLambdaS405S0000000_46 = (AFLambdaS405S0000000_46) arr$.get(i);
        if (aFLambdaS405S0000000_46 != null) {
            return aFLambdaS405S0000000_46;
        }
        arr$.compareAndSet(i, null, new AFLambdaS405S0000000_46(i));
        return (AFLambdaS405S0000000_46) arr$.get(i);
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
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS405S0000000_46(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PopupToast customToastShow = (PopupToast) obj;
        Intrinsics.checkNotNullParameter(customToastShow, "$this$customToastShow");
        return customToastShow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PopupToast customToastShow = (PopupToast) obj;
        Intrinsics.checkNotNullParameter(customToastShow, "$this$customToastShow");
        return customToastShow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PopupToast customToastShow = (PopupToast) obj;
        Intrinsics.checkNotNullParameter(customToastShow, "$this$customToastShow");
        return customToastShow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        State initialize = (State) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return initialize;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PlayletTabDataPreload.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        State initialize = (State) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return initialize;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADO c1ado = (C1ADO) obj;
        Intrinsics.checkNotNull(c1ado);
        return c1ado.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        State it = (State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADO c1ado = (C1ADO) obj;
        if (c1ado == null) {
            return null;
        }
        return c1ado.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        if (Intrinsics.areEqual((C1BIY) obj, C1BIW.LIZ)) {
            C2206971BJc.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        OrderSideBarEntranceState initialize = (OrderSideBarEntranceState) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return new OrderSideBarEntranceState(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADO it = (C1ADO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2188301Adt.LIZIZ.LIZIZ("PublishPlayListVM#fetchPlaylistInfo fail", null, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PlaylistDetailResponse it = (PlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PlaylistDetailResponse it = (PlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        containerConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204851BAy interactive = (C2204851BAy) obj;
        Intrinsics.checkNotNullParameter(interactive, "$this$interactive");
        interactive.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C2205141BCb.LIZ(aweme);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        containerConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204851BAy interactive = (C2204851BAy) obj;
        Intrinsics.checkNotNullParameter(interactive, "$this$interactive");
        interactive.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C2205141BCb.LIZ(aweme);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        containerConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2FeedConfig c2FeedConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(c2FeedConfig, "<this>");
        c2FeedConfig.LJJJIL = false;
        c2FeedConfig.setLayoutManagerType(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        DislikeConfig.Builder dislike = (DislikeConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(dislike, "$this$dislike");
        dislike.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        containerConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B8D refreshConfig = (C1B8D) obj;
        Intrinsics.checkNotNullParameter(refreshConfig, "$this$refreshConfig");
        refreshConfig.LIZJ = C2FeedLoadingAnimationOptExp.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204121B8d sightConfig = (C2204121B8d) obj;
        Intrinsics.checkNotNullParameter(sightConfig, "$this$sightConfig");
        sightConfig.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = RedPacketSpringDetailHeaderViewHolder.P;
        return C2185311AXu.LIZ(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = RedPacketSpringDetailUserViewHolder.p;
        return C1AKV.LIZ(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C2202071B0g.LIZ(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C569020MDh cacheConfig = (C569020MDh) obj;
        Intrinsics.checkNotNullParameter(cacheConfig, "$this$cacheConfig");
        cacheConfig.LIZLLL = true;
        cacheConfig.LJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB2 title = (C1BB2) obj;
        Intrinsics.checkNotNullParameter(title, "$this$title");
        title.LIZLLL = 2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        containerConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        NetArtistLink it = (NetArtistLink) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        GetCreatedPlaylistsResponse it = (GetCreatedPlaylistsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        GetMixCollectionResponse it = (GetMixCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        GetCreatedPlaylistsResponse it = (GetCreatedPlaylistsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        GetMixCollectionResponse it = (GetMixCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        GetCreatedPlaylistsResponse it = (GetCreatedPlaylistsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        AlignMode.Companion.getClass();
        return C2179831ACs.LIZ((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PlaylistDetailResponse it = (PlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PlaylistDetailResponse it = (PlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PlaylistDetailResponse it = (PlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C2190661Ahh.LJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2193771Ami.LIZIZ.LIZIZ("LyricsLiveDataController#updateLongLyricsRecyclerView failed", null, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJIILL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onCreate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1230310i0o event = (C1230310i0o) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        C789390Ur8.LIZJ.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        return Boolean.valueOf(((C1ADX) obj) instanceof C1ADH);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return C2384211IEu.LIZIZ.LJIJ(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB3 routeConfig = (C1BB3) obj;
        Intrinsics.checkNotNullParameter(routeConfig, "$this$routeConfig");
        LiveCardUtilsForJingXuan.LJFF(routeConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2Model it = (C2Model) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C1B7T);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C10FP it = (C10FP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1ADI.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2259781DQf it = (C2259781DQf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204221B8n it = (C2204221B8n) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204291B8u it = (C2204291B8u) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        InterfaceC2199861AwX interfaceC2199861AwX = (InterfaceC2199861AwX) obj;
        if (interfaceC2199861AwX != null) {
            interfaceC2199861AwX.onUnRegister();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        InterfaceC2199061AvF it = (InterfaceC2199061AvF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onCompletion();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C10FP it = (C10FP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1ADI.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        InterfaceC2199061AvF it = (InterfaceC2199061AvF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPrepare();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        InterfaceC2199061AvF it = (InterfaceC2199061AvF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPrepared();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        InterfaceC2199061AvF it = (InterfaceC2199061AvF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onRenderStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        InterfaceC2199991Awk it = (InterfaceC2199991Awk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.seek());
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B1I eachComponent = (C1B1I) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B1I eachComponent = (C1B1I) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B1I eachComponent = (C1B1I) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ALog.i("PlayletCustomPushUtil", "req success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADX it = (C1ADX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!(it instanceof C1ADH));
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditEffectViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1ADH(RequestType.REFRESH);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        InterfaceC2201931Azs it = (InterfaceC2201931Azs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onAppBackground();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        InterfaceC2201931Azs it = (InterfaceC2201931Azs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onAppForeground();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADX it = (C1ADX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C1ADH);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        containerConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204851BAy interactive = (C2204851BAy) obj;
        Intrinsics.checkNotNullParameter(interactive, "$this$interactive");
        interactive.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C2205141BCb.LIZ(aweme);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviGuideState setStateImmediate = (ProfileNaviGuideState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviGuideState setStateImmediate = (ProfileNaviGuideState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        UserStruct it = (UserStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSecUid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2Card it = (C2Card) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Intrinsics.checkNotNullParameter((CardConfig.Builder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADO c1ado = (C1ADO) obj;
        if (c1ado == null) {
            return null;
        }
        return c1ado.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Intrinsics.checkNotNullParameter((PageConfig.Builder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Intrinsics.checkNotNullParameter((C1B8E) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Intrinsics.checkNotNullParameter((PageStyleConfig.Builder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Intrinsics.checkNotNullParameter((C2FeedConfig) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Intrinsics.checkNotNullParameter((C2FeedConfig) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADO c1ado = (C1ADO) obj;
        if (c1ado == null) {
            return null;
        }
        return c1ado.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204121B8d sightConfig = (C2204121B8d) obj;
        Intrinsics.checkNotNullParameter(sightConfig, "$this$sightConfig");
        sightConfig.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BBG it = (C1BBG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Keva keva = C2207491BLc.LIZ;
        C2207671BLu.LIZIZ.getClass();
        C2207491BLc.LIZLLL(C2207671BLu.LIZJ, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.AFLambdaS405S0000000_46 r1, java.lang.Object r2) {
        /*
            X.1AFH r2 = (X.C1AFH) r2
            if (r2 != 0) goto L1b
            r0 = 0
        L5:
            boolean r0 = r0 instanceof X.C2180031ADm
            if (r0 == 0) goto L19
            com.bytedance.ies.fluent2.net.RequestType r1 = r2.LIZIZ
            com.bytedance.ies.fluent2.net.RequestType r0 = com.bytedance.ies.fluent2.net.RequestType.PREPEND
            if (r1 != r0) goto L19
            int r1 = r2.LIZLLL
            r0 = 1
            if (r1 != r0) goto L19
        L14:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L19:
            r0 = 0
            goto L14
        L1b:
            java.lang.Object r0 = r2.LIZ
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS405S0000000_46.invoke$11(kotlin.jvm.internal.AFLambdaS405S0000000_46, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.AFLambdaS405S0000000_46 r1, java.lang.Object r2) {
        /*
            X.1AFH r2 = (X.C1AFH) r2
            if (r2 != 0) goto L1b
            r0 = 0
        L5:
            boolean r0 = r0 instanceof X.C2180031ADm
            if (r0 == 0) goto L19
            com.bytedance.ies.fluent2.net.RequestType r1 = r2.LIZIZ
            com.bytedance.ies.fluent2.net.RequestType r0 = com.bytedance.ies.fluent2.net.RequestType.APPEND
            if (r1 != r0) goto L19
            int r1 = r2.LIZLLL
            r0 = 1
            if (r1 != r0) goto L19
        L14:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L19:
            r0 = 0
            goto L14
        L1b:
            java.lang.Object r0 = r2.LIZ
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS405S0000000_46.invoke$12(kotlin.jvm.internal.AFLambdaS405S0000000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        DspPageShowHelper.LIZ.getClass();
        intent.putExtra("intent_key_is_root", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        AddToPlaylistResponse addToPlaylistResponse = new AddToPlaylistResponse();
        if ((throwable instanceof ApiServerException) && (apiException = (ApiException) throwable) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        addToPlaylistResponse.status_code = errorCode;
        return addToPlaylistResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        AddToPlaylistResponse addToPlaylistResponse = new AddToPlaylistResponse();
        if ((throwable instanceof ApiServerException) && (apiException = (ApiException) throwable) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        addToPlaylistResponse.status_code = errorCode;
        return addToPlaylistResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204851BAy interactive = (C2204851BAy) obj;
        Intrinsics.checkNotNullParameter(interactive, "$this$interactive");
        interactive.LIZ(new String[]{"relate_recommend_long_video"}, AFLambdaS331S0000000_33.get$arr$(249));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2FeedConfig c2FeedConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(c2FeedConfig, "<this>");
        c2FeedConfig.LJJJIL = false;
        c2FeedConfig.setLayoutManagerType(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204851BAy interactive = (C2204851BAy) obj;
        Intrinsics.checkNotNullParameter(interactive, "$this$interactive");
        interactive.LIZ(new String[]{"relate_recommend_playlet"}, AFLambdaS331S0000000_33.get$arr$(251));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2208391BOo tab = (C2208391BOo) obj;
        Intrinsics.checkNotNullParameter(tab, "tab");
        return Boolean.valueOf(Intrinsics.areEqual(tab.LIZ, "homepage_square"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        containerConfig.LIZ = R.layout.__res_0x7f0d3147;
        containerConfig.LIZLLL = false;
        containerConfig.LIZIZ = R.id.cxt;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204831BAw cover = (C2204831BAw) obj;
        Intrinsics.checkNotNullParameter(cover, "$this$cover");
        cover.LJI = true;
        C1BA0 c1ba0LIZ = C1BA2.LIZ(C1BA2.LIZIZ());
        Intrinsics.checkNotNullParameter(c1ba0LIZ, "<set-?>");
        cover.LJFF = c1ba0LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204851BAy interactive = (C2204851BAy) obj;
        Intrinsics.checkNotNullParameter(interactive, "$this$interactive");
        Lazy lazy = MiddlePageFeedSupportDigg.LIZ;
        interactive.LIZLLL = ((Boolean) MiddlePageFeedSupportDigg.LIZ.getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B8D refreshConfig = (C1B8D) obj;
        Intrinsics.checkNotNullParameter(refreshConfig, "$this$refreshConfig");
        FirstFetchMode firstFetchMode = FirstFetchMode.ON_RESUMED;
        refreshConfig.getClass();
        Intrinsics.checkNotNullParameter(firstFetchMode, "<set-?>");
        refreshConfig.LIZIZ = firstFetchMode;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B8E ability = (C1B8E) obj;
        Intrinsics.checkNotNullParameter(ability, "$this$ability");
        ability.LIZIZ(AFLambdaS384S0000000_26.get$arr$(52));
        ability.LIZJ(get$arr$(181));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2FeedConfig c2FeedConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(c2FeedConfig, "<this>");
        c2FeedConfig.setNoMoreTvText(R.string.__res_0x7f11391f);
        c2FeedConfig.LJJLIIIJLLLLLLLZ = false;
        c2FeedConfig.getExtraConfig().setEnableEmptyToInitWhenRetry(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        CollectMediaResponse it = (CollectMediaResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        DeleteCollectedMediaResponse it = (DeleteCollectedMediaResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        VideoModel videoModel;
        Track it = (Track) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerInfo playerInfo = it.getPlayerInfo();
        if (playerInfo != null && (videoModel = playerInfo.getVideoModel()) != null) {
            return videoModel;
        }
        throw new IllegalArgumentException("get playerInfo from server failed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        VideoModel videoModel;
        Video it = (Video) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerInfo playerInfo = it.getPlayerInfo();
        if (playerInfo != null && (videoModel = playerInfo.getVideoModel()) != null) {
            return videoModel;
        }
        throw new IllegalArgumentException("get playerInfo from server failed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB1 genre = (C1BB1) obj;
        Intrinsics.checkNotNullParameter(genre, "$this$genre");
        genre.LIZLLL = true;
        genre.LJ = false;
        genre.LJFF = true;
        boolean z = C3253017w.LIZ;
        genre.LJI = C3253017w.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1686860ttB it = (C1686860ttB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C036Z.c.a.LIZ(Integer.valueOf(it.LIZ ? 1 : 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B3V it = (C1B3V) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1013680cNP.LIZ()) {
            C1013680cNP.LJFF = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B3V it = (C1B3V) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EventBusWrapper.post(new C20222813xn());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2203431B5m it = (C2203431B5m) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MediumVideoBannerStruct mediumVideoBannerStruct = it.LJ;
        if (it.LIZLLL) {
            Keva keva = RealTimeBannerUtils.LIZ;
            RealTimeBannerUtils.LIZJ(mediumVideoBannerStruct.confId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        RefreshStatus it = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == RefreshStatus.Refreshing) {
            synchronized (OutFlowFastLoadMoreCacheManager.LIZ) {
                ((ArrayList) OutFlowFastLoadMoreCacheManager.LIZIZ).clear();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1686110try event = (C1686110try) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (MLScrollPreloadAllCardVideoExperiments.LIZ() && ItemImgDisplayManager.LIZ()) {
            ItemImgDisplayManager.LIZLLL(event.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1686070tru event = (C1686070tru) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LJIIJ(event.LIZ, PageMonitor.ShowEventType.NEW_ARCH_PLAY);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C0LOG event = (C0LOG) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LIZ(event.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        RefreshStatus it = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == RefreshStatus.Refreshing) {
            C789390Ur8.LIZJ.LIZIZ = 1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1685470tqw it = (C1685470tqw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C036Z.c.a.LIZ(Integer.valueOf(it.LIZ ? 1 : 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Bundle extra = (Bundle) obj;
        Intrinsics.checkNotNullParameter(extra, "$this$extra");
        extra.putInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", 74);
        extra.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", C2Scene.HOMEPAGE_MEDIUM_VIDEO.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB2 title = (C1BB2) obj;
        Intrinsics.checkNotNullParameter(title, "$this$title");
        if (MLChannelLayoutConfig.LIZJ.getValue() == LayoutConfig.Alignment.GRID) {
            title.LJ = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GetTrackResponse getTrackResponse = new GetTrackResponse();
        getTrackResponse.status_code = C2188271Adq.LIZ(-1, throwable);
        return getTrackResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        MusicPlaylistDetailResponse musicPlaylistDetailResponse = new MusicPlaylistDetailResponse();
        musicPlaylistDetailResponse.status_code = C2188271Adq.LIZ(-1, throwable);
        return musicPlaylistDetailResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z = PlayletCinemaTabDataPreload.LIZ;
        PlayletCinemaTabDataPreload.LIZIZ = System.currentTimeMillis() + (PlayletTabColdStartFetchExp.LIZ().getPlayletTabCacheDuration() * 1000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2178271A6s.LIZIZ("enter_compilation_list_monitor", (Throwable) obj, null, null, null, null, 124);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2178271A6s.LIZIZ("enter_compilation_list_monitor", (Throwable) obj, null, null, null, null, 124);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1AI5 setState = (C1AI5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1AI5.LIZ(setState, null, null, false, 0, -1, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1AI5 setState = (C1AI5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1AI5.LIZ(setState, null, null, true, 0, 0, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        CutVideoEditState setState = (CutVideoEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.updatePlayBoundaryEvent, setState.editEnable, setState.changeStickPointSlideModeEvent, new JediUnitEvent(), setState.isEditVideoLength);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        CutVideoEditState setState = (CutVideoEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediUnitEvent(), setState.editEnable, setState.changeStickPointSlideModeEvent, setState.refreshFrameMapEvent, setState.isEditVideoLength);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        CutVideoPreviewState setState = (CutVideoPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediUnitEvent(), setState.surfaceEnable, setState.resetSurfaceSizeEvent, setState.updateBottomMarginEvent, setState.updateVEDisplayEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        CutVideoPreviewState setState = (CutVideoPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.restartProgress, setState.surfaceEnable, setState.resetSurfaceSizeEvent, setState.updateBottomMarginEvent, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        C1AGW it = (C1AGW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.learningCardType == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1AGW it = (C1AGW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        boolean z = true;
        if (aweme.learningCardType != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1AGW it = (C1AGW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        return Boolean.valueOf(C21629519e6.LJJJIL(aweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        C1AGW it = (C1AGW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.learningCardType == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        C1AGW it = (C1AGW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.getAwemeType() != 68) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADO c1ado = (C1ADO) obj;
        boolean z = true;
        if (c1ado == null || c1ado.LIZLLL || c1ado.LIZ.LIZ() != RequestType.REFRESH) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        DislikeConfig.Builder dislike = (DislikeConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(dislike, "$this$dislike");
        dislike.LIZJ = true;
        AFLambdaS405S0000000_46 items = get$arr$(46);
        Intrinsics.checkNotNullParameter(items, "items");
        dislike.LJIIIZ = items;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        EventHelper.LIZLLL(null, message, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviOnboardingState setStateImmediate = (ProfileNaviOnboardingState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.starterAvatarList, setStateImmediate.starterAvatarSelected, true, setStateImmediate.currGender, setStateImmediate.selectedPosition);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviOnboardingState setStateImmediate = (ProfileNaviOnboardingState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.starterAvatarList, setStateImmediate.starterAvatarSelected, false, setStateImmediate.currGender, setStateImmediate.selectedPosition);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviVirtualRoleState setStateImmediate = (ProfileNaviVirtualRoleState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.videoPath, setStateImmediate.userName, setStateImmediate.userState, setStateImmediate.interactList, true, setStateImmediate.changeEmotions, setStateImmediate.isMyself);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviVirtualRoleState setStateImmediate = (ProfileNaviVirtualRoleState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.videoPath, setStateImmediate.userName, setStateImmediate.userState, setStateImmediate.interactList, false, setStateImmediate.changeEmotions, setStateImmediate.isMyself);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviVirtualRoleState setStateImmediate = (ProfileNaviVirtualRoleState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.videoPath, setStateImmediate.userName, setStateImmediate.userState, setStateImmediate.interactList, setStateImmediate.changeClothes, true, setStateImmediate.isMyself);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviVirtualRoleState setStateImmediate = (ProfileNaviVirtualRoleState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.videoPath, setStateImmediate.userName, setStateImmediate.userState, setStateImmediate.interactList, setStateImmediate.changeClothes, false, setStateImmediate.isMyself);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        if (System.currentTimeMillis() - ((C1BHJ) obj).f > PageSessionHandleDelay.DEFAULT) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        if (C2TopHeaderRefactor.LIZ()) {
            containerConfig.LIZ = R.layout.__res_0x7f0d116d;
        } else {
            containerConfig.LIZ = R.layout.__res_0x7f0d116c;
        }
        containerConfig.LIZIZ = R.id.ifl;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB3 routeConfig = (C1BB3) obj;
        Intrinsics.checkNotNullParameter(routeConfig, "$this$routeConfig");
        C1BB3.LIZ(routeConfig, true, DetailDragExitAB.LIZLLL(), null, null, 25);
        EntranceTag entranceTag = EntranceTag.TAG_HOMEPAGE_SQUARE;
        Intrinsics.checkNotNullParameter(entranceTag, "<set-?>");
        routeConfig.LIZLLL = entranceTag;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        DislikeConfig.Builder dislike = (DislikeConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(dislike, "$this$dislike");
        Lazy lazy = C2RecActionPanelBackOpt.LIZ;
        dislike.LJIIJJI = ((Boolean) C2RecActionPanelBackOpt.LIZ.getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB1 genre = (C1BB1) obj;
        Intrinsics.checkNotNullParameter(genre, "$this$genre");
        genre.LJFF = true;
        boolean z = C3253017w.LIZ;
        genre.LJI = C3253017w.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204831BAw cover = (C2204831BAw) obj;
        Intrinsics.checkNotNullParameter(cover, "$this$cover");
        boolean z = true;
        if (((Number) C2CoverBaseColorExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        cover.LJI = z;
        cover.LJII = ((Boolean) CoverDraweeHolderOpt.LIZ.getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        OrderCountResponse it = (OrderCountResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C2185781AZp(it.getStatusCode(), it.LIZJ(), it.LIZLLL(), it.LIZIZ(), it.LJ(), it.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String id;
        long songCount;
        MusicPlaylistDetailResponse it = (MusicPlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SongListInfo playlistInfo = it.getPlaylistInfo();
        String title = null;
        if (playlistInfo != null) {
            id = playlistInfo.getId();
        } else {
            id = null;
        }
        SongListInfo playlistInfo2 = it.getPlaylistInfo();
        if (playlistInfo2 != null) {
            title = playlistInfo2.getTitle();
        }
        SongListInfo playlistInfo3 = it.getPlaylistInfo();
        if (playlistInfo3 != null) {
            songCount = playlistInfo3.getSongCount();
        } else {
            songCount = 0;
        }
        return new C408870Ftq(songCount, it.getCursor(), it.getHasMore(), id, title, it.getMediaList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String id;
        CreatePlaylistResponse it = (CreatePlaylistResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MusicPlaylistCreateResponse musicPlaylistCreateResponse = new MusicPlaylistCreateResponse();
        musicPlaylistCreateResponse.status_code = it.status_code;
        musicPlaylistCreateResponse.message = it.message;
        NetPlaylist netPlaylistLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        SongListInfo songListInfoLJII = null;
        if (netPlaylistLJJLIIIJLJLI != null) {
            id = netPlaylistLJJLIIIJLJLI.getId();
        } else {
            id = null;
        }
        musicPlaylistCreateResponse.setPlayListId(id);
        NetPlaylist netPlaylistLJJLIIIJLJLI2 = it.LJJLIIIJLJLI();
        if (netPlaylistLJJLIIIJLJLI2 != null) {
            songListInfoLJII = C2190661Ahh.LJII(netPlaylistLJJLIIIJLJLI2);
        }
        musicPlaylistCreateResponse.setSongListInfo(songListInfoLJII);
        musicPlaylistCreateResponse.setPlaylistStatus(musicPlaylistCreateResponse.getPlaylistStatus());
        return musicPlaylistCreateResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        DeletePlaylistMediaResponse it = (DeletePlaylistMediaResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AddToPlaylistResponse addToPlaylistResponse = new AddToPlaylistResponse();
        addToPlaylistResponse.status_code = it.status_code;
        addToPlaylistResponse.message = it.message;
        SongListInfo songListInfoLJII = null;
        addToPlaylistResponse.LJJLIIIJLLLLLLLZ(null);
        NetPlaylist netPlaylistLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        if (netPlaylistLJJLIIIJLJLI != null) {
            songListInfoLJII = C2190661Ahh.LJII(netPlaylistLJJLIIIJLJLI);
        }
        addToPlaylistResponse.b = songListInfoLJII;
        return addToPlaylistResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        SongListInfo songListInfoLJII;
        SortPlaylistTracksResponse it = (SortPlaylistTracksResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MusicPlaylistSortResponse musicPlaylistSortResponse = new MusicPlaylistSortResponse();
        musicPlaylistSortResponse.status_code = it.status_code;
        musicPlaylistSortResponse.message = it.message;
        NetPlaylist netPlaylistLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        if (netPlaylistLJJLIIIJLJLI != null) {
            songListInfoLJII = C2190661Ahh.LJII(netPlaylistLJJLIIIJLJLI);
        } else {
            songListInfoLJII = null;
        }
        musicPlaylistSortResponse.setSongListInfo(songListInfoLJII);
        return musicPlaylistSortResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        UpdatePlaylistResponse it = (UpdatePlaylistResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MusicPlaylistEditResponse musicPlaylistEditResponse = new MusicPlaylistEditResponse();
        musicPlaylistEditResponse.status_code = it.status_code;
        musicPlaylistEditResponse.message = it.message;
        NetPlaylist netPlaylistLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        SongListStatusInfo songListStatusInfo = null;
        if (netPlaylistLJJLIIIJLJLI != null) {
            songListStatusInfo = new SongListStatusInfo(C2190731Aho.LIZ(netPlaylistLJJLIIIJLJLI.getReviewStatus()), null);
        }
        musicPlaylistEditResponse.LJJLIIIJLLLLLLLZ(songListStatusInfo);
        return musicPlaylistEditResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        VideoModel videoModel;
        Observable observableJust;
        Track it = (Track) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerInfo playerInfo = it.getPlayerInfo();
        if (playerInfo != null && (videoModel = playerInfo.getVideoModel()) != null && (observableJust = Observable.just(videoModel)) != null) {
            return observableJust;
        }
        return Observable.error(new Exception("LunaPreloadManager#Preload, vm is null"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        VideoModel videoModel;
        Observable observableJust;
        Video it = (Video) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerInfo playerInfo = it.getPlayerInfo();
        if (playerInfo != null && (videoModel = playerInfo.getVideoModel()) != null && (observableJust = Observable.just(videoModel)) != null) {
            return observableJust;
        }
        return Observable.error(new Exception("LunaPreloadManager#Preload, vm is null"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2FeedConfig c2FeedConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(c2FeedConfig, "<this>");
        c2FeedConfig.LJJJIL = false;
        c2FeedConfig.setEnableDmtEmptyView(false);
        c2FeedConfig.setEnableDmtErrorView(false);
        c2FeedConfig.setEnableEmptyView(true);
        c2FeedConfig.setEnableErrorView(true);
        c2FeedConfig.LJJIIZ = AFLambdaS367S0000000_13.get$arr$(67);
        c2FeedConfig.LJJIIZI = AFLambdaS367S0000000_13.get$arr$(68);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2FeedConfig c2FeedConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(c2FeedConfig, "<this>");
        c2FeedConfig.LJJJIL = false;
        c2FeedConfig.setEnableDmtEmptyView(false);
        c2FeedConfig.setEnableDmtErrorView(false);
        c2FeedConfig.setEnableEmptyView(true);
        c2FeedConfig.setEnableErrorView(true);
        c2FeedConfig.LJJIIZ = AFLambdaS367S0000000_13.get$arr$(69);
        c2FeedConfig.LJJIIZI = AFLambdaS367S0000000_13.get$arr$(70);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C569020MDh cacheConfig = (C569020MDh) obj;
        Intrinsics.checkNotNullParameter(cacheConfig, "$this$cacheConfig");
        cacheConfig.LIZJ = false;
        cacheConfig.LIZ = false;
        HangoutRouteService hangoutRouteService = HangoutRouteService.a;
        Bundle bundle = HangoutRouteService.e.LIZ;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString("insert_items");
        if (string == null || string.length() == 0) {
            cacheConfig.LIZLLL = true;
            cacheConfig.LJ = false;
            cacheConfig.LJIIIIZZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB1 genre = (C1BB1) obj;
        Intrinsics.checkNotNullParameter(genre, "$this$genre");
        AFLambdaS320S0000000_22 presenter = AFLambdaS320S0000000_22.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT);
        genre.getClass();
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        genre.LIZ.LIZ(new String[]{"relate_recommend_long_video"}, presenter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB2 title = (C1BB2) obj;
        Intrinsics.checkNotNullParameter(title, "$this$title");
        AFLambdaS300S0000000_4 presenter = AFLambdaS300S0000000_4.get$arr$(353);
        title.getClass();
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        title.LIZ.LIZ(new String[]{"relate_recommend_long_video"}, presenter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB5 reason = (C1BB5) obj;
        Intrinsics.checkNotNullParameter(reason, "$this$reason");
        AFLambdaS344S0000000_46 presenter = AFLambdaS344S0000000_46.get$arr$(276);
        reason.getClass();
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        reason.LIZ.LIZ(new String[]{"relate_recommend_long_video"}, presenter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204831BAw cover = (C2204831BAw) obj;
        Intrinsics.checkNotNullParameter(cover, "$this$cover");
        cover.LIZIZ("relate_recommend_long_video", new C1BA0(C2CoverStrategy.FIXED, 0.5625f, 0.5625f));
        cover.LIZ(new String[]{"relate_recommend_long_video"}, AFLambdaS367S0000000_13.get$arr$(71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB1 genre = (C1BB1) obj;
        Intrinsics.checkNotNullParameter(genre, "$this$genre");
        AFLambdaS331S0000000_33 presenter = AFLambdaS331S0000000_33.get$arr$(250);
        genre.getClass();
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        genre.LIZ.LIZ(new String[]{"relate_recommend_playlet"}, presenter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB2 title = (C1BB2) obj;
        Intrinsics.checkNotNullParameter(title, "$this$title");
        AFLambdaS300S0000000_4 presenter = AFLambdaS300S0000000_4.get$arr$(354);
        title.getClass();
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        title.LIZ.LIZ(new String[]{"relate_recommend_playlet"}, presenter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204831BAw cover = (C2204831BAw) obj;
        Intrinsics.checkNotNullParameter(cover, "$this$cover");
        C1BA0 c1ba0 = new C1BA0(C2CoverStrategy.FIXED, 1.3333334f, 1.3333334f);
        cover.getClass();
        cover.LJFF = c1ba0;
        cover.LIZ(new String[]{"relate_recommend_playlet"}, AFLambdaS383S0000000_25.get$arr$(332));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C1AKS.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e7d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1AKS(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C1AKT.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e7c, parent, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(8);
        return new C1AKT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C806920VeJ.LIZIZ.LIZLLL("MPFFragmentRecyclePitayaComponent", "cleanSideBarFragment success");
            C20018613Ef.LIZIZ("homepage_left_sidebar", 0, "side_bar", "", null, null);
        } else {
            C806920VeJ.LIZIZ.LIZLLL("MPFFragmentRecyclePitayaComponent", "cleanSideBarFragment failed");
            C20018613Ef.LIZIZ("homepage_left_sidebar", 1, "side_bar", "", "tab_clean_failed", 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        boolean zIsPublishNearbyDialogShowing = execute.modelService().publishModelService().isPublishNearbyDialogShowing();
        if (zIsPublishNearbyDialogShowing) {
            C2401111IsM.LIZIZ.LLLJL();
        }
        EventBusWrapper.post(new C1004350c8M(Boolean.valueOf(zIsPublishNearbyDialogShowing)));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        List<C320300CaH> list = (List) obj;
        Intrinsics.checkNotNull(list);
        C2202071B0g.LIZIZ = list;
        C2202071B0g.LJ = System.currentTimeMillis();
        C2202071B0g.LIZJ = null;
        Iterator it = ((ArrayList) C2202071B0g.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC2202081B0h) it.next()).LIZ(C2202071B0g.LIZLLL, C2202071B0g.LJ, list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2FeedConfig c2FeedConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(c2FeedConfig, "<this>");
        c2FeedConfig.getExtraConfig().setEnableEmptyToInitWhenRetry(true);
        c2FeedConfig.LJIILJJIL = ((C1919420zwH) SearchHubbleDoubleListElementConfig.LIZIZ.getValue()).LIZJ();
        c2FeedConfig.LJIIJJI = true;
        c2FeedConfig.LJIIL = true;
        c2FeedConfig.LJIIZILJ = false;
        c2FeedConfig.LJJIL = new fixWrapStaggeredGridLayoutManager();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PageStyleConfig.Builder style = (PageStyleConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(style, "$this$style");
        style.LIZ(get$arr$(167));
        style.LIZIZ(get$arr$(168));
        style.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B8E ability = (C1B8E) obj;
        Intrinsics.checkNotNullParameter(ability, "$this$ability");
        ability.LIZ(get$arr$(170));
        ability.LIZJ = new C2179271AAo(null, ((C1919420zwH) SearchHubbleDoubleListElementConfig.LIZIZ.getValue()).LIZIZ(), false, false, 29);
        ability.LIZIZ(AFLambdaS384S0000000_26.get$arr$(49));
        ability.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PageConfig.Builder pageConfig = (PageConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(pageConfig, "$this$pageConfig");
        AFLambdaS405S0000000_46 styleConfigBuilder = get$arr$(169);
        pageConfig.getClass();
        Intrinsics.checkNotNullParameter(styleConfigBuilder, "styleConfigBuilder");
        pageConfig.LIZIZ = styleConfigBuilder;
        AFLambdaS405S0000000_46 abilityConfigBuilder = get$arr$(171);
        Intrinsics.checkNotNullParameter(abilityConfigBuilder, "abilityConfigBuilder");
        pageConfig.LIZJ = abilityConfigBuilder;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB1 genre = (C1BB1) obj;
        Intrinsics.checkNotNullParameter(genre, "$this$genre");
        genre.LJ = ((Boolean) MiddlePageFeedDefaultGenreTypeExp.LIZ.getValue()).booleanValue();
        genre.LJI = C3253017w.LIZ;
        genre.LIZLLL = !((Boolean) r1.getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        EditPreviewStickerState setState = (EditPreviewStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectImage, setState.useSticker, setState.startCutoutSticker, setState.finishCutoutSticker, setState.mediaModel, setState.cutoutError, new JediUnitEvent(), setState.cutoutData, setState.cutoutDataV2, setState.compressBitmapEvent, setState.compressOriginalImageSuccess, setState.compressOriginalImageFailed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        EditPreviewStickerState setState = (EditPreviewStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectImage, setState.useSticker, setState.startCutoutSticker, setState.finishCutoutSticker, setState.mediaModel, setState.cutoutError, setState.cancel, setState.cutoutData, setState.cutoutDataV2, setState.compressBitmapEvent, setState.compressOriginalImageSuccess, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PageStyleConfig.Builder style = (PageStyleConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(style, "$this$style");
        style.LIZLLL = true;
        style.LIZ(get$arr$(183));
        style.LIZIZ(get$arr$(184));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PageConfig.Builder pageConfig = (PageConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(pageConfig, "$this$pageConfig");
        AFLambdaS405S0000000_46 abilityConfigBuilder = get$arr$(182);
        pageConfig.getClass();
        Intrinsics.checkNotNullParameter(abilityConfigBuilder, "abilityConfigBuilder");
        pageConfig.LIZJ = abilityConfigBuilder;
        AFLambdaS405S0000000_46 styleConfigBuilder = get$arr$(185);
        Intrinsics.checkNotNullParameter(styleConfigBuilder, "styleConfigBuilder");
        pageConfig.LIZIZ = styleConfigBuilder;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2FeedConfig withConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(withConfig, "$this$withConfig");
        withConfig.setEnableLoadMore(true);
        withConfig.setEnablePreloadMore(false);
        withConfig.LJIIJ = false;
        withConfig.setLayoutManagerType(2);
        withConfig.setPadding(0);
        withConfig.setNoMoreTvText(R.string.__res_0x7f115593);
        withConfig.setNoMoreTvColor(R.color.__res_0x7f060098);
        withConfig.setNoMoreTvTextSize(13.0f);
        withConfig.setEnableDmtErrorView(false);
        withConfig.setEnableDmtEmptyView(false);
        withConfig.setEnableErrorView(false);
        withConfig.setEnableEmptyView(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PlaylistDetailResponse it = (PlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList<NetMediaResource> arrayListLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        ArrayList arrayList = new ArrayList();
        Iterator<NetMediaResource> it2 = arrayListLJJLIIIJLJLI.iterator();
        while (it2.hasNext()) {
            String id = it2.next().getId();
            if (id != null) {
                arrayList.add(id);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204851BAy interactive = (C2204851BAy) obj;
        Intrinsics.checkNotNullParameter(interactive, "$this$interactive");
        interactive.LIZLLL = true;
        AFLambdaS344S0000000_46 presenter = AFLambdaS344S0000000_46.get$arr$(10);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        C2204841BAx c2204841BAx = interactive.LIZ;
        c2204841BAx.getClass();
        c2204841BAx.LIZ.add(new C1B9M(PresenterAction.ADD, presenter, ArraysKt___ArraysKt.toSet(new String[0])));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        MLViewChannelResponse result = (MLViewChannelResponse) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        List<Aweme> feedList = result.getFeedList();
        if (feedList != null && !feedList.isEmpty()) {
            List<? extends Aweme> list = InnerCacheManager.LIZ;
            InnerCacheManager.LIZ(CacheType.Horizontal, CollectionsKt___CollectionsKt.take(feedList, PreloadSetting.LIZ().LIZLLL()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        DislikeConfig.Builder dislike = (DislikeConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(dislike, "$this$dislike");
        dislike.LJ = false;
        dislike.LJI = Integer.valueOf(R.string.__res_0x7f113874);
        AFLambdaS398S0000000_40 aFLambdaS398S0000000_40 = AFLambdaS398S0000000_40.get$arr$(11);
        Intrinsics.checkNotNullParameter(aFLambdaS398S0000000_40, "<set-?>");
        dislike.LJII = aFLambdaS398S0000000_40;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        MLViewChannelResponse result = (MLViewChannelResponse) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        List<Aweme> feedList = result.getFeedList();
        if (feedList != null && !feedList.isEmpty()) {
            List<? extends Aweme> list = InnerCacheManager.LIZ;
            InnerCacheManager.LIZ(CacheType.Normal, CollectionsKt___CollectionsKt.take(feedList, PreloadSetting.LIZ().LIZLLL()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B88 containerConfig = (C1B88) obj;
        Intrinsics.checkNotNullParameter(containerConfig, "$this$containerConfig");
        containerConfig.LIZ = R.layout.__res_0x7f0d25ca;
        containerConfig.LIZIZ = R.id.e77;
        CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, -1);
        layoutParams.setBehavior(new AppBarLayout.ScrollingViewBehavior());
        containerConfig.LIZJ = layoutParams;
        containerConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B7K layoutConfig = (C1B7K) obj;
        Intrinsics.checkNotNullParameter(layoutConfig, "$this$layoutConfig");
        C1B4Q c1b4qLIZ = MLChannelLayoutConfig.LIZ();
        layoutConfig.getClass();
        Intrinsics.checkNotNullParameter(c1b4qLIZ, "<set-?>");
        layoutConfig.LIZJ = c1b4qLIZ;
        LayoutConfig.Alignment alignment = (LayoutConfig.Alignment) MLChannelLayoutConfig.LIZJ.getValue();
        Intrinsics.checkNotNullParameter(alignment, "<set-?>");
        layoutConfig.LIZIZ = alignment;
        layoutConfig.LIZ = ((Number) MLChannelLayoutConfig.LIZIZ.getValue()).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        List<C2195261Ap7> list = ((C2194301AnZ) obj).LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((C2195261Ap7) obj2).LIZ == MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC) {
                arrayList.add(obj2);
            }
        }
        return Integer.valueOf(arrayList.size());
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1ADP c1adm;
        C1ADL it = (C1ADL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1ADX c1adxLIZ = C1ADI.LIZ(it.LIZ);
        RequestParam requestparam = it.LIZIZ;
        C10FP c10fp = it.LIZ;
        Intrinsics.checkNotNullParameter(c10fp, "<this>");
        if (c10fp.LIZ() == com.bytedance.ies.fluent.net.RequestType.REFRESH) {
            c1adm = new C1ADN();
        } else {
            c1adm = new C1ADM();
        }
        return new C1ADO(c1adxLIZ, requestparam, c1adm, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PlayletTabDataPreload playletTabDataPreload = PlayletTabDataPreload.LIZ;
        PlayletTabDataPreload.LIZLLL = System.currentTimeMillis() + (PlayletTabColdStartFetchExp.LIZ().getPlayletTabCacheDuration() * 1000);
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
        if (c1297660jlRLIZIZ.LJIILIIL == null) {
            c1297660jlRLIZIZ.LJIILIIL = Boolean.TRUE;
        }
        PlayletTabDataPreload.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediUnitEvent(), setState.updateSpeedCheckEvent, setState.saveEnable, setState.cancelEnable, setState.showSegAnimateEvent, setState.dismissSegAnimateEvent, setState.showSingleAnimateEvent, setState.dismissSingleAnimateEvent, setState.singleVideoEditVisible, setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2259781DQf res = (C2259781DQf) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        List<MusicBuzModel> list = res.LIZ;
        Intrinsics.checkNotNullExpressionValue(list, "getMusicList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MusicBuzModel musicBuzModel : list) {
            Intrinsics.checkNotNull(musicBuzModel);
            arrayList.add(C1DWK.LIZ(musicBuzModel));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2259781DQf res = (C2259781DQf) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        List<MusicBuzModel> list = res.LIZ;
        Intrinsics.checkNotNullExpressionValue(list, "getMusicList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MusicBuzModel musicBuzModel : list) {
            Intrinsics.checkNotNull(musicBuzModel);
            arrayList.add(C1DWK.LIZ(musicBuzModel));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2259781DQf it = (C2259781DQf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<MusicBuzModel> list = it.LIZ;
        Intrinsics.checkNotNullExpressionValue(list, "getMusicList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MusicBuzModel musicBuzModel : list) {
            Intrinsics.checkNotNull(musicBuzModel);
            arrayList.add(C1DWK.LIZ(musicBuzModel));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1AGK registryAppendViewHolder = (C1AGK) obj;
        Intrinsics.checkNotNullParameter(registryAppendViewHolder, "$this$registryAppendViewHolder");
        C1AGL.LJ(registryAppendViewHolder, R.id.ek7);
        C1AGL.LIZLLL(registryAppendViewHolder, R.id.pwe);
        registryAppendViewHolder.LIZJ = new C784070UiY<>(R.id.pwf, 3, AFLambdaS415S0000000_2.get$arr$(12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String str = (String) obj;
        LogEvent.Companion.getClass();
        for (LogEvent logEvent : LogEvent.values()) {
            if (Intrinsics.areEqual(logEvent.getEvent(), str)) {
                return logEvent;
            }
        }
        return LogEvent.UNKNOWN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1AGK registryAppendViewHolder = (C1AGK) obj;
        Intrinsics.checkNotNullParameter(registryAppendViewHolder, "$this$registryAppendViewHolder");
        C1AGL.LJ(registryAppendViewHolder, R.id.ek7);
        C1AGL.LIZLLL(registryAppendViewHolder, R.id.pwe);
        registryAppendViewHolder.LIZJ = new C784070UiY<>(R.id.pwf, 3, AFLambdaS415S0000000_2.get$arr$(13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2180231AEg registryItemViewHolder = (C2180231AEg) obj;
        Intrinsics.checkNotNullParameter(registryItemViewHolder, "$this$registryItemViewHolder");
        InterestAwemeFragment$setUpFluent$1$1$1 dsl = (InterestAwemeFragment$setUpFluent$1$1$1) new Function2<Aweme, Integer, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.interest.album.list.InterestAwemeFragment$setUpFluent$1$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(aweme, "<unused var>");
                return Boolean.TRUE;
            }
        };
        registryItemViewHolder.getClass();
        Intrinsics.checkNotNullParameter(dsl, "dsl");
        registryItemViewHolder.LIZ = dsl;
        AFLambdaS426S0000000_13 dsl2 = AFLambdaS426S0000000_13.get$arr$(6);
        Intrinsics.checkNotNullParameter(dsl2, "dsl");
        registryItemViewHolder.LIZIZ = dsl2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws LuckyCatRequestException {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (!c1139710feg.LIZLLL()) {
            int iLIZIZ = c1139710feg.LIZIZ();
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            throw new LuckyCatRequestException(iLIZIZ, strLIZJ, 0, "", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws LuckyCatRequestException {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (!c1139710feg.LIZLLL()) {
            int iLIZIZ = c1139710feg.LIZIZ();
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            throw new LuckyCatRequestException(iLIZIZ, strLIZJ, 0, "", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Activity currentActivity;
        Throwable th = (Throwable) obj;
        if (th instanceof LuckyCatRequestException) {
            LuckyCatRequestException luckyCatRequestException = (LuckyCatRequestException) th;
            luckyCatRequestException.getErrorNumber();
            String errorTips = luckyCatRequestException.getErrorTips();
            if (errorTips != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                C1139170fdo c1139170fdo = new C1139170fdo();
                c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
                c1139170fdo.LIZLLL = 0;
                c1139170fdo.LIZIZ = errorTips;
                c1139170fdo.LIZJ(currentActivity);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws LuckyCatRequestException {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (!c1139710feg.LIZLLL()) {
            int iLIZIZ = c1139710feg.LIZIZ();
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            throw new LuckyCatRequestException(iLIZIZ, strLIZJ, 0, "", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String errorTips;
        Activity currentActivity;
        Throwable th = (Throwable) obj;
        if ((th instanceof LuckyCatRequestException) && (errorTips = ((LuckyCatRequestException) th).getErrorTips()) != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            C1139170fdo c1139170fdo = new C1139170fdo();
            c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
            c1139170fdo.LIZLLL = 0;
            c1139170fdo.LIZIZ = errorTips;
            c1139170fdo.LIZJ(currentActivity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws Throwable {
        C1AF7 it = (C1AF7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = it.LIZ;
        C1AIX c1aix = new C1AIX(it.LIZIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2160, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new LearningCommonLynxCardHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1aix);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws Throwable {
        C1AF7 it = (C1AF7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = it.LIZ;
        final C1AIX c1aix = new C1AIX(it.LIZIZ);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2170, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new LearningBaseNormalCardHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1aix) { // from class: X.1AIK
            @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseNormalCardHolder
            public final List<C14N3> q2() {
                return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC19258810Fz(this.g, this.h) { // from class: X.10Fv
                    public final ViewStub l;

                    @Override // X.AbstractC19258810Fz
                    public final void LIZLLL() {
                        if (this.c.LIZJ()) {
                            ViewExtensionsKt.LJIIIIZZ(this.l);
                        } else {
                            ViewExtensionsKt.makeGone(this.l);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView, vhContext);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._422_res_0x7f0ac939);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        this.l = viewStub;
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d2169);
                    }
                });
            }

            @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseNormalCardHolder
            public final void p2(C14MQ params) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(params, "params");
                Integer numYk1 = k2().Yk1();
                FeedScene feedScene = params.LIZIZ;
                Context context = this.g.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C19258310Fu c19258310Fu = new C19258310Fu(LearningScene.ID.LEARNING);
                String str = feedScene.LIZIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c19258310Fu.LIZJ = str;
                c19258310Fu.LIZLLL = feedScene.LIZJ;
                if (numYk1 != null) {
                    iIntValue = numYk1.intValue();
                } else {
                    iIntValue = 0;
                }
                c19258310Fu.LJ = iIntValue;
                LearningScene scene = c19258310Fu.LIZ();
                Aweme aweme = params.LIZJ;
                Intrinsics.checkNotNullParameter(scene, "scene");
                PageJumper.LIZIZ(context, scene, aweme);
                LearningMob.LJ(feedScene, params.LIZJ, numYk1, k2().Zk1(), "small_card", LearningMob.LIZIZ(j2(), params.LIZLLL));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1aix);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                Intrinsics.checkNotNullParameter(c1aix, "vhContext");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws Throwable {
        C1AF7 it = (C1AF7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = it.LIZ;
        final C1AIX c1aix = new C1AIX(it.LIZIZ);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2170, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new LearningBaseNormalCardHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1aix) { // from class: X.1AIJ
            @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseNormalCardHolder
            public final List<C14N3> q2() {
                return new ArrayList();
            }

            @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseNormalCardHolder
            public final void p2(C14MQ params) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(params, "params");
                FeedScene feedScene = params.LIZIZ;
                Integer numYk1 = k2().Yk1();
                Context context = this.g.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C19258310Fu c19258310Fu = new C19258310Fu(LearningScene.ID.LEARNING);
                String str = feedScene.LIZIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c19258310Fu.LIZJ = str;
                c19258310Fu.LIZLLL = feedScene.LIZJ;
                if (numYk1 != null) {
                    iIntValue = numYk1.intValue();
                } else {
                    iIntValue = 0;
                }
                c19258310Fu.LJ = iIntValue;
                c19258310Fu.LIZIZ.put("outer_type", "small_card");
                LearningScene scene = c19258310Fu.LIZ();
                Aweme aweme = params.LIZJ;
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (aweme != null) {
                    PageJumper.LIZIZ(context, scene, aweme);
                }
                LearningMob.LJ(feedScene, params.LIZJ, numYk1, k2().Zk1(), "small_card", LearningMob.LIZIZ(j2(), params.LIZLLL));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1aix);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                Intrinsics.checkNotNullParameter(c1aix, "vhContext");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String imprId;
        CommonResponse commonResponse = (CommonResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status_code=");
        sb.append(commonResponse.status_code);
        sb.append(" status_msg=");
        sb.append(commonResponse.status_msg);
        sb.append(" log_pb=");
        LogPbBean logPB = commonResponse.getLogPB();
        if (logPB != null) {
            imprId = logPB.getImprId();
        } else {
            imprId = null;
        }
        sb.append(imprId);
        C1758560vkp.LIZ("PlayVideoAndTriggerActivity Success", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String imprId;
        CommonResponse commonResponse = (CommonResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status_code=");
        sb.append(commonResponse.status_code);
        sb.append(" status_msg=");
        sb.append(commonResponse.status_msg);
        sb.append(" log_pb=");
        LogPbBean logPB = commonResponse.getLogPB();
        if (logPB != null) {
            imprId = logPB.getImprId();
        } else {
            imprId = null;
        }
        sb.append(imprId);
        C1758560vkp.LIZ("PlayVideoAndTriggerActivity Success", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2FeedConfig c2FeedConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(c2FeedConfig, "<this>");
        c2FeedConfig.LJJJIL = false;
        c2FeedConfig.setEnableDmtEmptyView(false);
        c2FeedConfig.setEnableDmtErrorView(false);
        c2FeedConfig.setEnableEmptyView(true);
        c2FeedConfig.setEnableErrorView(true);
        c2FeedConfig.LJJIIZ = AFLambdaS367S0000000_13.get$arr$(35);
        c2FeedConfig.LJJIIZI = AFLambdaS367S0000000_13.get$arr$(36);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$63(kotlin.jvm.internal.AFLambdaS405S0000000_46 r1, java.lang.Object r2) {
        /*
            X.1AaL r2 = (X.InterfaceC2186101AaL) r2
            java.lang.String r0 = "selectable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.1Abr r0 = X.C2186741AbN.LIZJ
            if (r0 == 0) goto L32
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.1Ac1> r1 = r0.LIZLLL
            if (r1 == 0) goto L32
            X.1Ac0 r0 = r2.getCategory()
            if (r0 == 0) goto L30
            java.lang.String r0 = r0.getKey()
        L19:
            java.lang.Object r0 = r1.get(r0)
            X.1Ac1 r0 = (X.C2187141Ac1) r0
            if (r0 == 0) goto L32
            java.lang.String r1 = r2.getKey()
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L2b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L30:
            r0 = 0
            goto L19
        L32:
            r0 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS405S0000000_46.invoke$63(kotlin.jvm.internal.AFLambdaS405S0000000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState it = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isEditorFinish()) {
            EventHelper.LJIIJ("enter_avatar_duet_edit_page", MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", it.getEnterFrom()), TuplesKt.to("enter_method", it.getEnterMethod())), EventHelper.LIZJ)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviState setState = (ProfileNaviState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.users, new ProfileNaviUserConfigureModel(null, null, null, null), CollectionsKt__CollectionsKt.emptyList(), setState.autoSwitchAvatar, setState.isNightMode, setState.isFirstCreate, setState.userStuffResponse, setState.fontEndSchema, setState.skipCreatedRedirection, setState.enterFrom, setState.applyKey);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2Card card = (C2Card) obj;
        Intrinsics.checkNotNullParameter(card, "card");
        MobClickPresenter mobClickPresenter = new MobClickPresenter();
        card.getClass();
        ((ArrayList) card.k.getValue()).add(mobClickPresenter);
        ((ArrayList) card.k.getValue()).add(new SightPresenter());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PageStyleConfig.Builder style = (PageStyleConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(style, "$this$style");
        style.LJ = true;
        style.LIZ(get$arr$(88));
        style.LIZIZ(get$arr$(89));
        if (C2TopHeaderRefactor.LIZ()) {
            style.LJIIJ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        FirstFetchMode firstFetchMode;
        C1B8D refreshConfig = (C1B8D) obj;
        Intrinsics.checkNotNullParameter(refreshConfig, "$this$refreshConfig");
        if (!C2FeedLoadingAnimationOptExp.LIZ() && !PreviewAutoRefreshExp.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        refreshConfig.LIZJ = z;
        if (C2PreCreateWhenIdleExp.LIZ() && ((Boolean) C2EnterMethodQuickInitExp.LIZ.getValue()).booleanValue()) {
            firstFetchMode = FirstFetchMode.CUSTOM;
        } else {
            firstFetchMode = FirstFetchMode.ON_VIEW_CREATED;
        }
        Intrinsics.checkNotNullParameter(firstFetchMode, "<set-?>");
        refreshConfig.LIZIZ = firstFetchMode;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        PageConfig.Builder pageConfig = (PageConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(pageConfig, "$this$pageConfig");
        AFLambdaS405S0000000_46 styleConfigBuilder = get$arr$(90);
        pageConfig.getClass();
        Intrinsics.checkNotNullParameter(styleConfigBuilder, "styleConfigBuilder");
        pageConfig.LIZIZ = styleConfigBuilder;
        AFLambdaS405S0000000_46 abilityConfigBuilder = get$arr$(95);
        Intrinsics.checkNotNullParameter(abilityConfigBuilder, "abilityConfigBuilder");
        pageConfig.LIZJ = abilityConfigBuilder;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C408870Ftq it = (C408870Ftq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MusicList musicList = new MusicList();
        ArrayList arrayList = new ArrayList();
        List<MDMediaStruct> list = it.LIZLLL;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                MDMusic music = ((MDMediaStruct) it2.next()).getMusic();
                if (music != null) {
                    arrayList.add(music);
                }
            }
        }
        musicList.setItems(arrayList);
        musicList.setCursor((int) it.LJFF);
        musicList.setHasMore(Intrinsics.areEqual(it.LJ, Boolean.TRUE) ? 1 : 0);
        return musicList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        CardConfig.Builder cardConfig = (CardConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(cardConfig, "$this$cardConfig");
        cardConfig.LJIILLIIL = true;
        cardConfig.LJIIJ(CollectionsKt__CollectionsKt.emptyList());
        cardConfig.LJI(AFLambdaS344S0000000_46.get$arr$(277));
        cardConfig.LIZLLL(get$arr$(150));
        cardConfig.LJIIJJI(get$arr$(151));
        cardConfig.LJ(get$arr$(152));
        cardConfig.LIZIZ(get$arr$(153));
        cardConfig.LIZ(new String[]{"relate_recommend_playlet"}, AFLambdaS331S0000000_33.get$arr$(252));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B8J c1b8j;
        C1230020i0L components = (C1230020i0L) obj;
        Intrinsics.checkNotNullParameter(components, "$this$components");
        components.LIZ(new HangoutMainComponent());
        components.LIZ(new HangoutRepoComponent());
        components.LIZ(new TopSearchBarComponent());
        components.LIZ(new PageRefreshComponent());
        components.LIZ(new HangoutQuestionCacheComponent());
        components.LIZ(new CoverLoadComponent());
        Object objLJIIIIZZ = C1BKR.LIZIZ.LJIIIIZZ();
        if ((objLJIIIIZZ instanceof C1B8J) && (c1b8j = (C1B8J) objLJIIIIZZ) != null) {
            components.LIZ(c1b8j);
        }
        IC2ComponentService.LIZ.getClass();
        components.LIZIZ(IC2ComponentService.Companion.LIZ().LIZLLL(), C2TraitExp.LIZ());
        components.LIZIZ(IC2ComponentService.Companion.LIZ().LIZ(), C2CommonParamExp.LIZ());
        components.LIZIZ(IC2ComponentService.Companion.LIZ().LIZIZ(), C2CommonParamExp.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1BB3 routeConfig = (C1BB3) obj;
        Intrinsics.checkNotNullParameter(routeConfig, "$this$routeConfig");
        AFLambdaS446S0000000_33 injector = AFLambdaS446S0000000_33.get$arr$(32);
        routeConfig.getClass();
        Intrinsics.checkNotNullParameter(injector, "injector");
        routeConfig.LIZJ = new C15CB(injector, true);
        boolean zBooleanValue = ((Boolean) DoubleDualEnterDetailAnimUseV2.LIZ.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) DetailDragExitEnable.LIZ.getValue()).booleanValue();
        AFLambdaS439S0000000_26 aFLambdaS439S0000000_26 = AFLambdaS439S0000000_26.get$arr$(2);
        AFLambdaS439S0000000_26 aFLambdaS439S0000000_262 = AFLambdaS439S0000000_26.get$arr$(3);
        AFLambdaS439S0000000_26 aFLambdaS439S0000000_263 = null;
        if (aFLambdaS439S0000000_26 == null) {
            aFLambdaS439S0000000_26 = null;
        }
        if (aFLambdaS439S0000000_262 != null) {
            aFLambdaS439S0000000_263 = aFLambdaS439S0000000_262;
        }
        routeConfig.LIZ = new C15CC(false, zBooleanValue, zBooleanValue2, aFLambdaS439S0000000_26, aFLambdaS439S0000000_263);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C1B8E ability = (C1B8E) obj;
        Intrinsics.checkNotNullParameter(ability, "$this$ability");
        ability.LIZ(get$arr$(14));
        ability.LIZJ(get$arr$(15));
        ability.LIZLLL(get$arr$(16));
        ability.LIZJ = new C2179271AAo(PreloadType.NONE, C1920320zxj.LIZLLL, false, false, 28);
        ability.LIZIZ(get$arr$(17));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C2204831BAw cover = (C2204831BAw) obj;
        Intrinsics.checkNotNullParameter(cover, "$this$cover");
        boolean z = true;
        if (((Number) C2CoverBaseColorExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        cover.LJI = z;
        C1BA0 c1ba0LIZ = C1BA2.LIZ(new C1BA0(C2CoverStrategy.ADAPTION, 1.3333334f, 0.75f));
        Intrinsics.checkNotNullParameter(c1ba0LIZ, "<set-?>");
        cover.LJFF = c1ba0LIZ;
        AFLambdaS338S0000000_40 presenter = AFLambdaS338S0000000_40.get$arr$(52);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        C2204841BAx c2204841BAx = cover.LIZ;
        c2204841BAx.getClass();
        c2204841BAx.LIZ.add(new C1B9M(PresenterAction.ADD, presenter, ArraysKt___ArraysKt.toSet(new String[0])));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ArrayList arrayList;
        long size;
        GetRecommendPlaylistResponse it = (GetRecommendPlaylistResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<NetPlaylist> listLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        ArrayList<MixCollectionInfo> arrayList2 = null;
        if (listLJJLIIIJLJLI != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
            Iterator<T> it2 = listLJJLIIIJLJLI.iterator();
            while (it2.hasNext()) {
                arrayList.add(new MixCollectionInfo("playlist", null, C2190661Ahh.LJII((NetPlaylist) it2.next())));
            }
        } else {
            arrayList = null;
        }
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = new MusicMixedCollectionsResponse();
        musicMixedCollectionsResponse.status_code = it.status_code;
        musicMixedCollectionsResponse.message = it.message;
        if (arrayList != null) {
            arrayList2 = new ArrayList<>(arrayList);
        }
        musicMixedCollectionsResponse.setAiList(arrayList2);
        musicMixedCollectionsResponse.setAiHasMore(Boolean.valueOf(it.getHasMore()));
        musicMixedCollectionsResponse.setAiCursor(Long.valueOf(C2190661Ahh.LIZ(it.getNextCursor())));
        List<NetPlaylist> listLJJLIIIJLJLI2 = it.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 != null) {
            size = listLJJLIIIJLJLI2.size();
        } else {
            size = 0;
        }
        musicMixedCollectionsResponse.setAiTotalCount(Long.valueOf(size));
        return musicMixedCollectionsResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        Aweme aweme;
        Object next;
        C547260LRp it = (C547260LRp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (PreloadSetting.LIZ().LJ()) {
            if (PreloadSetting.LIZ().LJI()) {
                Iterator<T> it2 = it.LIZ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (C1688430tvi.LIZJ((Aweme) next)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                aweme = (Aweme) next;
            } else {
                aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) it.LIZ);
            }
            if (aweme != null) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MediaPreloadComponent$initStateObserver$2$1$1(aweme, null), 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String str;
        String str2;
        C1686120trz event = (C1686120trz) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = PageMonitor.LIZ;
        Aweme aweme = event.LIZ;
        if (PageMonitor.LJIIIZ == 0) {
            PageMonitor.LJIIIZ = System.currentTimeMillis();
        }
        if (aweme != null && MLChannelNewArchExp.LIZ()) {
            String str3 = "";
            if (PageMonitor.LJIIJ == 0) {
                ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
                if (chanFeedVideoStruct == null || (str2 = chanFeedVideoStruct.source) == null) {
                    str2 = "";
                }
                if (str2.length() > 0 && Intrinsics.areEqual(str2, "client_cache")) {
                    PageMonitor.LJIIJ = System.currentTimeMillis();
                }
            }
            if (PageMonitor.LJIIJJI == 0) {
                ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
                if (chanFeedVideoStruct2 != null && (str = chanFeedVideoStruct2.source) != null) {
                    str3 = str;
                }
                if (str3.length() > 0 && !Intrinsics.areEqual(str3, "client_cache")) {
                    PageMonitor.LJIIJJI = System.currentTimeMillis();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        C0MEK c0mek;
        long jLongValue;
        C1B8D refreshConfig = (C1B8D) obj;
        Intrinsics.checkNotNullParameter(refreshConfig, "$this$refreshConfig");
        FirstFetchMode firstFetchMode = FirstFetchMode.CUSTOM;
        refreshConfig.getClass();
        Intrinsics.checkNotNullParameter(firstFetchMode, "<set-?>");
        refreshConfig.LIZIZ = firstFetchMode;
        if (((Boolean) RefreshOptSetting.LIZJ.getValue()).booleanValue()) {
            Long lLIZIZ = RefreshOptSetting.LIZ().LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 250;
            }
            c0mek = new C0MEK(5, jLongValue);
        } else {
            c0mek = null;
        }
        refreshConfig.LIZLLL = c0mek;
        refreshConfig.LJ = new C552230LeU(0, false, 14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        MusicDetailList detailList = (MusicDetailList) obj;
        Intrinsics.checkNotNullParameter(detailList, "detailList");
        ArrayList arrayList = new ArrayList();
        List<SimpleMusicDetail> simpleMusicDetailList = detailList.getSimpleMusicDetailList();
        if (simpleMusicDetailList != null) {
            Iterator<T> it = simpleMusicDetailList.iterator();
            while (it.hasNext()) {
                Music music = ((SimpleMusicDetail) it.next()).getMusic();
                if (music != null) {
                    MusicBuzModel.Companion.getClass();
                    MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
                    if (MusicAbilityServiceImpl.LJ().LIZLLL(musicBuzModelLIZ, null, false)) {
                        arrayList.add(musicBuzModelLIZ);
                    }
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) throws LuckyCatRequestException {
        String strLIZ;
        Activity currentActivity;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (!c1139710feg.LIZLLL()) {
            int iLIZIZ = c1139710feg.LIZIZ();
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            throw new LuckyCatRequestException(iLIZIZ, strLIZJ, 0, "", false);
        }
        C1AWQ c1awq = (C1AWQ) c1139710feg.LIZ();
        if (c1awq != null && (strLIZ = c1awq.LIZ()) != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            C1139170fdo c1139170fdo = new C1139170fdo();
            c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
            c1139170fdo.LIZLLL = 0;
            c1139170fdo.LIZIZ = strLIZ;
            c1139170fdo.LIZJ(currentActivity);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$62(kotlin.jvm.internal.AFLambdaS405S0000000_46 r5, java.lang.Object r6) {
        /*
            X.1AaL r6 = (X.InterfaceC2186101AaL) r6
            java.lang.String r0 = "selectable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.1Ac0 r0 = r6.getCategory()
            X.1Abr r5 = X.C2186741AbN.LIZJ
            if (r5 != 0) goto L12
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L12:
            r4 = 0
            if (r0 == 0) goto L47
            java.lang.String r3 = r0.getGroupId()
            if (r3 != 0) goto L1f
            java.lang.String r3 = r0.getKey()
        L1f:
            X.1Aag r0 = r5.LIZIZ(r3)
            r2 = 0
            if (r0 == 0) goto L4c
            java.lang.String r1 = r0.getKey()
        L2a:
            java.lang.String r0 = r6.getKey()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L46
            X.1AaO r0 = r5.LJFF(r3)
            if (r0 == 0) goto L3c
            java.lang.String r2 = r0.LIZ
        L3c:
            java.lang.String r0 = r6.getKey()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L47
        L46:
            r4 = 1
        L47:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L4c:
            r1 = r2
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS405S0000000_46.invoke$62(kotlin.jvm.internal.AFLambdaS405S0000000_46, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$89(kotlin.jvm.internal.AFLambdaS405S0000000_46 r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r2 = (com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig) r2
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt r0 = com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt.LIZLLL
            if (r0 == 0) goto L2b
            X.101C r0 = com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt.LIZIZ()
            java.lang.Integer r0 = r0.LIZJ()
            if (r0 == 0) goto L2b
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L2b
            X.13vP r0 = new X.13vP
            r0.<init>()
        L26:
            r2.LJJLIIIJJIZ = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.exp.C2ChunkRequestExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2FallChunkImgOpt r0 = com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2FallChunkImgOpt.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2FallChunkImgOpt.LIZLLL
            if (r0 != 0) goto L48
            com.ss.android.ugc.aweme.c2feed.helper.FallFeedChunkPreloader r0 = new com.ss.android.ugc.aweme.c2feed.helper.FallFeedChunkPreloader
            r0.<init>()
            goto L26
        L48:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS405S0000000_46.invoke$89(kotlin.jvm.internal.AFLambdaS405S0000000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        C1B8E ability = (C1B8E) obj;
        Intrinsics.checkNotNullParameter(ability, "$this$ability");
        ability.LIZJ(get$arr$(91));
        ability.LIZLLL(get$arr$(92));
        ability.LIZ(get$arr$(93));
        ability.LIZIZ(get$arr$(94));
        if (C2RecFeedListFpsOpt.LIZ().LIZ() && C2RecFeedListFpsOpt.LIZ().LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        ability.LIZJ = new C2179271AAo(null, 0, ((Boolean) C2NitaPreloadExp.LIZ.getValue()).booleanValue(), z, 11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        NetSearchResultGroup netSearchResultGroup;
        long jLIZ;
        String nextCursor;
        List<NetSearchResultItem> data;
        NetTrack track;
        SearchResponse it = (SearchResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<NetSearchResultGroup> listLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        ArrayList arrayList = null;
        if (listLJJLIIIJLJLI != null) {
            netSearchResultGroup = (NetSearchResultGroup) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLIIIJLJLI);
        } else {
            netSearchResultGroup = null;
        }
        int iAreEqual = 0;
        if (netSearchResultGroup != null && (data = netSearchResultGroup.getData()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : data) {
                NetSearchEntity entity = ((NetSearchResultItem) obj2).getEntity();
                if (entity != null && entity.getTrack() != null) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                NetSearchResultItem netSearchResultItem = (NetSearchResultItem) it2.next();
                SearchResultStruct searchResultStruct = new SearchResultStruct(null);
                NetSearchEntity entity2 = netSearchResultItem.getEntity();
                if (entity2 != null) {
                    track = entity2.getTrack();
                } else {
                    track = null;
                }
                searchResultStruct.setTrack(track);
                arrayList3.add(searchResultStruct);
            }
            arrayList = arrayList3;
        }
        if (netSearchResultGroup != null && (nextCursor = netSearchResultGroup.getNextCursor()) != null) {
            jLIZ = C2190661Ahh.LIZ(nextCursor);
        } else {
            jLIZ = 0;
            if (netSearchResultGroup != null) {
            }
            DspSearchMusicResponse dspSearchMusicResponse = new DspSearchMusicResponse(jLIZ, iAreEqual, arrayList);
            dspSearchMusicResponse.setStatusInfo(it.getStatusInfo());
            dspSearchMusicResponse.status_code = it.status_code;
            dspSearchMusicResponse.message = it.message;
            return dspSearchMusicResponse;
        }
        iAreEqual = Intrinsics.areEqual(netSearchResultGroup.getHasMore(), Boolean.TRUE);
        DspSearchMusicResponse dspSearchMusicResponse2 = new DspSearchMusicResponse(jLIZ, iAreEqual, arrayList);
        dspSearchMusicResponse2.setStatusInfo(it.getStatusInfo());
        dspSearchMusicResponse2.status_code = it.status_code;
        dspSearchMusicResponse2.message = it.message;
        return dspSearchMusicResponse2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$125(kotlin.jvm.internal.AFLambdaS405S0000000_46 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.miniluna.idl.media.FeedResponse r8 = (com.ss.android.ugc.aweme.miniluna.idl.media.FeedResponse) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.dsp.common.api.bean.MDBaseResponse r5 = new com.ss.android.ugc.aweme.dsp.common.api.bean.MDBaseResponse
            r5.<init>()
            int r0 = r8.status_code
            r5.status_code = r0
            java.lang.String r0 = r8.message
            r5.message = r0
            java.lang.Boolean r0 = r8.getHasMore()
            r5.setHasMore(r0)
            java.util.List r0 = r8.getItems()
            r6 = 0
            if (r0 == 0) goto L87
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r7 = r0.iterator()
        L2b:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r2 = r7.next()
            com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItem r2 = (com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItem) r2
            if (r2 == 0) goto L2b
            com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource r3 = new com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource
            r3.<init>()
            com.luna.biz.playing.net.NetFeedItemEntity r1 = r2.getEntity()
            if (r1 == 0) goto L84
            com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack r0 = r1.getTrack()
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto L5a
        L50:
            com.ss.android.ugc.aweme.miniluna.idl.media.NetVideo r0 = r1.getVideo()
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.getVideoId()
        L5a:
            r3.setId(r0)
            java.lang.String r0 = r2.getType()
            r3.setType(r0)
            com.luna.biz.playing.net.NetFeedItemEntity r2 = r2.getEntity()
            if (r2 == 0) goto L80
            com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaEntity r1 = new com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaEntity
            r1.<init>()
            com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack r0 = r2.getTrack()
            r1.setTrack(r0)
            com.ss.android.ugc.aweme.miniluna.idl.media.NetVideo r0 = r2.getVideo()
            r1.setVideo(r0)
            r3.setEntity(r1)
        L80:
            r4.add(r3)
            goto L2b
        L84:
            r0 = r6
            goto L5a
        L86:
            r6 = r4
        L87:
            r5.setMediaResources(r6)
            com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo r0 = r8.getStatusInfo()
            r5.setStatusInfo(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS405S0000000_46.invoke$125(kotlin.jvm.internal.AFLambdaS405S0000000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, null, Boolean.FALSE, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, null, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, true, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, false, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(false, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        UserStruct userStruct;
        User userFetchUserInfo;
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        Set<UserStruct> selectedRoles = setStateImmediate.getSelectedRoles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectedRoles, 10));
        for (UserStruct userStruct2 : selectedRoles) {
            ProfileNaviService profileNaviService = ProfileNaviService.LIZ;
            IFriendsFetcher iFriendsFetcher = ProfileNaviService.LJIIJJI;
            if (iFriendsFetcher != null && (userFetchUserInfo = iFriendsFetcher.fetchUserInfo(userStruct2.getSecUid(), userStruct2.getUid())) != null) {
                userStruct = new UserStruct(userFetchUserInfo);
            } else {
                userStruct = new UserStruct();
            }
            arrayList.add(userStruct);
        }
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, CollectionsKt___CollectionsKt.toSet(arrayList), setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, false, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, true, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, new C2186041AaF(null, 7), setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.getEnterRoles(), setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, setState.searchedRoles, setState.selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.getSelectedRoles(), setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, setState.changeBackgroundVisible, setState.switchDefaultActionToast, setState.exclusiveGroups, setState.mentions, setState.hashtags, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviPublishState setStateImmediate = (ProfileNaviPublishState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.avatarPicLocalPath, setStateImmediate.bodyPicBitmap, setStateImmediate.videoPath, setStateImmediate.emotionIconUrl, setStateImmediate.emotionText, setStateImmediate.otherUserId, setStateImmediate.otherUserSecId, setStateImmediate.otherNickname, setStateImmediate.backgroundName, setStateImmediate.actionName, setStateImmediate.musicId, setStateImmediate.enterFrom, true, setStateImmediate.effectList, setStateImmediate.activityVideoType, setStateImmediate.landingFriendPageFlag, setStateImmediate.anchorInfo, setStateImmediate.actionPoseApplyKey, setStateImmediate.activityExtraJson, setStateImmediate.hidePublishToDaily, setStateImmediate.missionInfoJson, setStateImmediate.publishButtonTitle, setStateImmediate.dailyHint, setStateImmediate.checkDaily, setStateImmediate.autoSave, setStateImmediate.previewHint, setStateImmediate.enableDailyForce);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviPublishState setStateImmediate = (ProfileNaviPublishState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.avatarPicLocalPath, setStateImmediate.bodyPicBitmap, setStateImmediate.videoPath, setStateImmediate.emotionIconUrl, setStateImmediate.emotionText, setStateImmediate.otherUserId, setStateImmediate.otherUserSecId, setStateImmediate.otherNickname, setStateImmediate.backgroundName, setStateImmediate.actionName, setStateImmediate.musicId, setStateImmediate.enterFrom, false, setStateImmediate.effectList, setStateImmediate.activityVideoType, setStateImmediate.landingFriendPageFlag, setStateImmediate.anchorInfo, setStateImmediate.actionPoseApplyKey, setStateImmediate.activityExtraJson, setStateImmediate.hidePublishToDaily, setStateImmediate.missionInfoJson, setStateImmediate.publishButtonTitle, setStateImmediate.dailyHint, setStateImmediate.checkDaily, setStateImmediate.autoSave, setStateImmediate.previewHint, setStateImmediate.enableDailyForce);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        boolean z;
        int iLIZJ;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        long j;
        Integer numLIZ;
        C569020MDh cacheConfig = (C569020MDh) obj;
        Intrinsics.checkNotNullParameter(cacheConfig, "$this$cacheConfig");
        cacheConfig.LIZJ = !IPadCommonServiceDelegate.INSTANCE.isPad();
        Lazy lazy = C2RecUseCacheOpt.LIZ;
        boolean z5 = false;
        if (((Number) lazy.getValue()).intValue() != 3) {
            z = true;
        } else {
            z = false;
        }
        cacheConfig.LIZ = z;
        Lazy lazy2 = C2RecDiskCacheCountExp.LIZIZ;
        Integer numLIZIZ = ((C1B8L) lazy2.getValue()).LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 1 && (numLIZ = ((C1B8L) lazy2.getValue()).LIZ()) != null) {
            iLIZJ = numLIZ.intValue();
        } else {
            iLIZJ = DCPadHelper.LIZJ();
        }
        cacheConfig.LIZIZ = iLIZJ;
        Lazy lazy3 = C2RecFirstCacheReplaceOpt.LIZ;
        int iIntValue = ((Number) lazy3.getValue()).intValue();
        if (1 <= iIntValue && iIntValue < 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        cacheConfig.LIZLLL = !z2;
        int iIntValue2 = ((Number) lazy3.getValue()).intValue();
        if (1 <= iIntValue2 && iIntValue2 < 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        cacheConfig.LJ = z3;
        int iIntValue3 = ((Number) lazy3.getValue()).intValue();
        if (iIntValue3 != 1) {
            if (iIntValue3 != 2) {
                if (iIntValue3 != 3) {
                    i = -1;
                } else {
                    i = 6;
                }
            } else {
                i = 4;
            }
        } else {
            i = 2;
        }
        cacheConfig.LJFF = i;
        if (((Number) lazy3.getValue()).intValue() == 4) {
            z4 = true;
        } else {
            z4 = false;
        }
        cacheConfig.LJIIIIZZ = z4;
        if (((Number) lazy.getValue()).intValue() == 2) {
            z5 = true;
        }
        cacheConfig.LJI = z5;
        if (((Number) lazy.getValue()).intValue() == 1) {
            j = 604800000;
        } else {
            j = -1;
        }
        cacheConfig.LJII = j;
        cacheConfig.LJIIIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        CardConfig.Builder cardConfig = (CardConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(cardConfig, "$this$cardConfig");
        cardConfig.LJIILLIIL = true;
        cardConfig.LIZLLL(get$arr$(99));
        if (C1067260dlp.LIZ()) {
            try {
                ISearchService iSearchService = (ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady();
                cardConfig.LJII(new ALambdaS913S0100000_29(iSearchService, 111), new ALambdaS917S0100000_33(iSearchService, 170));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.new8.C2FeedForRecommendFragmentKt$C2FeedForRecommendFragment$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.getMessage());
                CrashlyticsWrapper.log("SearchAiOriginalPage", "插件加载未完成,无法进入新版AI搜原文页");
            }
        }
        cardConfig.LIZIZ(get$arr$(100));
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder.add("static_video");
        listCreateListBuilder.add("static_photo");
        listCreateListBuilder.add("common_lynx");
        listCreateListBuilder.add("long_article");
        Lazy lazy = C2LivePreviewExp.LIZ;
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            listCreateListBuilder.add("static_live");
        }
        if (((Boolean) lazy.getValue()).booleanValue()) {
            listCreateListBuilder.add("playable_live");
        }
        listCreateListBuilder.add("playable_video");
        listCreateListBuilder.add("playable_photos");
        listCreateListBuilder.add("ad");
        cardConfig.LJIIJ(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(193));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(194));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(195));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(196));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(197));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(192));
        if (((Boolean) C2VideoSurfaceOpt.LIZ.getValue()).booleanValue()) {
            cardConfig.LIZ(new String[]{"playable_video"}, AFLambdaS331S0000000_33.get$arr$(87));
        }
        if (C2RouterReplaceExp.LIZ()) {
            cardConfig.LJIIIZ(get$arr$(97));
        }
        cardConfig.LIZJ(get$arr$(98));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        CardConfig.Builder cardConfig = (CardConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(cardConfig, "$this$cardConfig");
        cardConfig.LJIILLIIL = true;
        if (((Boolean) MiddlePageCardBackgroundColorExp.LIZ.getValue()).booleanValue() && TiktokSkinHelper.isNightMode()) {
            cardConfig.LJIJ = false;
            cardConfig.LJIJI = R.drawable.__res_0x7f084742;
        }
        cardConfig.LIZIZ(get$arr$(174));
        cardConfig.LIZLLL(get$arr$(175));
        if (C1067260dlp.LIZ()) {
            try {
                ISearchService iSearchService = (ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady();
                cardConfig.LJII(new ALambdaS913S0100000_29(iSearchService, 356), new ALambdaS917S0100000_33(iSearchService, 328));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.C2ConfigForMiddlePageKt$c2HubbleComposerForMiddlePage$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.getMessage());
                CrashlyticsWrapper.log("SearchAiOriginalPage", "插件加载未完成,无法进入新版AI搜原文页");
            }
        }
        cardConfig.LJIIJJI(get$arr$(176));
        cardConfig.LJ(get$arr$(177));
        cardConfig.LJFF(AFLambdaS403S0000000_44.get$arr$(164));
        cardConfig.LIZ(new String[0], AFLambdaS324S0000000_26.get$arr$(396));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(351));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(352));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(348));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(349));
        cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(350));
        if (((Boolean) ClickAvatarJumpPersonalPageExp.LIZ.getValue()).booleanValue()) {
            cardConfig.LIZ(new String[0], AFLambdaS324S0000000_26.get$arr$(393));
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder.add("static_video");
        listCreateListBuilder.add("static_photo");
        listCreateListBuilder.add("static_live");
        listCreateListBuilder.add("common_lynx");
        cardConfig.LJIIJ(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
        if (!((Boolean) DetailFeedRouterUseV2.LIZ.getValue()).booleanValue()) {
            cardConfig.LJIIIIZZ(new String[]{"static_video"}, AFLambdaS384S0000000_26.get$arr$(50));
            cardConfig.LJIIIIZZ(new String[]{"static_photo"}, AFLambdaS391S0000000_33.get$arr$(158));
        } else {
            cardConfig.LJIIIZ(get$arr$(173));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String str;
        boolean z;
        ChanFeedVideoStruct chanFeedVideoStruct;
        C1230110i0U event = (C1230110i0U) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = 1;
        if (C1230070i0Q.LIZ[event.LIZIZ.ordinal()] == 1) {
            Lazy lazy = PageMonitor.LIZ;
            Aweme aweme = event.LIZJ;
            PageMonitor.LJJJJZI = true;
            int i2 = 2;
            if (PageMonitor.LJJII) {
                if (PageMonitor.LJ()) {
                    if (aweme == null || (chanFeedVideoStruct = aweme.chanFeedVideo) == null || (str = chanFeedVideoStruct.source) == null) {
                        str = "";
                    }
                    if (str.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && Intrinsics.areEqual(str, "client_cache")) {
                        if (PageMonitor.LJIILL == 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            PageMonitor.LJIILL = jCurrentTimeMillis;
                            if (PageMonitor.LJIILLIIL == 0) {
                                PageMonitor.LJIILLIIL = jCurrentTimeMillis;
                                PageMonitor.LJIIZILJ = SystemClock.uptimeMillis();
                            }
                            if (MLChannelFirstBannerUtils.LJIIJ(aweme)) {
                                i2 = 3;
                            } else if (C1688430tvi.LIZJ(aweme)) {
                                i2 = 1;
                            }
                            PageMonitor.LJIL = i2;
                            PageMonitor.LIZJ();
                            C1BTA.LIZIZ.LJFF("homepage_mediumvideo", true, true);
                        }
                    } else if (str.length() > 0 && !Intrinsics.areEqual(str, "client_cache")) {
                        if (PageMonitor.LJIILL == 0) {
                            PageMonitor.LJIILL = System.currentTimeMillis();
                            PageMonitor.LIZJ();
                        }
                        if (PageMonitor.LJIJ == 0) {
                            PageMonitor.LJIJ = System.currentTimeMillis();
                            PageMonitor.LJIJI = SystemClock.uptimeMillis();
                            if (MLChannelFirstBannerUtils.LJIIJ(aweme)) {
                                i2 = 3;
                            } else if (C1688430tvi.LIZJ(aweme)) {
                                i2 = 1;
                            }
                            PageMonitor.LJIJJLI = i2;
                            PageMonitor.LJJ = i2;
                            PageMonitor.LIZLLL(PageMonitor.ShowEventType.NEW_ARCH_SHOW);
                            C1BTA.LIZIZ.LJFF("homepage_mediumvideo", false, true);
                        }
                    }
                } else if (PageMonitor.LJIILL == 0) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    PageMonitor.LJIILL = jCurrentTimeMillis2;
                    if (PageMonitor.LJIILLIIL == 0) {
                        PageMonitor.LJIILLIIL = jCurrentTimeMillis2;
                        PageMonitor.LJIIZILJ = SystemClock.uptimeMillis();
                    }
                    PageMonitor.LIZJ();
                    if (MLChannelFirstBannerUtils.LJIIJ(aweme)) {
                        i = 3;
                    } else if (!C1688430tvi.LIZJ(aweme)) {
                        i = 2;
                    }
                    PageMonitor.LJIJJLI = i;
                    PageMonitor.LJIL = i;
                    PageMonitor.LIZLLL(PageMonitor.ShowEventType.NEW_ARCH_SHOW);
                }
            } else if (PageMonitor.LJIILL == 0) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                PageMonitor.LJIILL = jCurrentTimeMillis3;
                if (PageMonitor.LJIJ == 0) {
                    PageMonitor.LJIJ = jCurrentTimeMillis3;
                    PageMonitor.LJIJI = SystemClock.uptimeMillis();
                }
                PageMonitor.LIZJ();
                if (MLChannelFirstBannerUtils.LJIIJ(aweme)) {
                    i = 3;
                } else if (!C1688430tvi.LIZJ(aweme)) {
                    i = 2;
                }
                PageMonitor.LJIJJLI = i;
                PageMonitor.LJJ = i;
                PageMonitor.LIZLLL(PageMonitor.ShowEventType.NEW_ARCH_SHOW);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, true, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        Boolean bool = Boolean.FALSE;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, bool, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, true, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, true, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, false, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, null, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, null, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, 2, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, false, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZJ = C2187151Ac2.LIZJ(0, 0, 66694, "");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZJ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, 2, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, 0, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        String key;
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        ProfileNaviEditorState setState = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null && (interfaceC2186311AagLIZJ = c2187041Abr.LIZJ()) != null) {
            key = interfaceC2186311AagLIZJ.getKey();
        } else {
            key = null;
        }
        List<? extends ProfileNaviTab> list = setState.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setState.highTabList;
        int i = setState.curSecondTabIndex;
        int i2 = setState.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setState.parentCategoryList;
        C2187251AcC c2187251AcC = setState.currentMessage;
        String str = setState.headStickerPath;
        String str2 = setState.pluginPath;
        List<C18ED> list4 = setState.prePluginPaths;
        String str3 = setState.avatarPictureKey;
        String str4 = setState.bodyPictureKey;
        setState.getClass();
        return setState.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setState.userConfig, setState.naviDoneLoading, setState.animationStarted, setState.setUpConfigChanged, setState.isHeadEffectLoaded, setState.isEditorFinish, setState.isEmotionTab, setState.hasEdited, setState.hasEditedEmotion, setState.enterFrom, setState.isNightMode, setState.isVirtualRolePage, setState.loadFinish, setState.collections, setState.fontEndItemMap, setState.fontInspirationMap, setState.effectLoadingFinish, key, setState.isShowSummerActivityButton, setState.isDisableCompleteButton, setState.isForceToDisableCompleteButton, setState.curDownloadFinishEffectId, setState.isNaviModelReady, setState.isDownLoading, setState.updateCategoryKey, setState.landingFriendPageFlag, setState.curBusinessScene, setState.starterAvatarSelected, setState.editorFrom, setState.customBgmId, setState.updateConfigTime, setState.editorPlaceHolderKey, setState.editorPlaceHolderWithEmotionKey, setState.publishPlaceHolderKey, setState.publishPlaceHolderWithEmotionKey, setState.isClosePageAfterDone, setState.ignoreHiddens, setState.necessaryEffects, setState.necessaryToast, setState.lastSelectedCollectionKey, setState.lastSelectedHeadKey, setState.lastSelectedMakeupKey, setState.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, 1, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, null, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, null, null, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, null, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, false, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, true, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, true, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZJ = C2187151Ac2.LIZJ(0, 0, 66694, "");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZJ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZJ = C2187151Ac2.LIZJ(0, 0, 66694, "");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZJ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZJ = C2187151Ac2.LIZJ(0, 0, 66694, "");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZJ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, 2, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, null, null, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, null, null, null, null, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZJ = C2187151Ac2.LIZJ(0, 0, 66692, "");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZJ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, true, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZ = C2187151Ac2.LIZ(2);
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, true, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, false, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, null, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, "collection", setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, "facekind", setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, "eye_brow", setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, true, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, true, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS405S0000000_46 aFLambdaS405S0000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, lValueOf, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0364  */
    /* JADX WARN: Type inference failed for: r0v150, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$94(kotlin.jvm.internal.AFLambdaS405S0000000_46 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS405S0000000_46.invoke$94(kotlin.jvm.internal.AFLambdaS405S0000000_46, java.lang.Object):java.lang.Object");
    }
}
