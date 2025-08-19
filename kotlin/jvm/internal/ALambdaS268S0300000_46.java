package kotlin.jvm.internal;

import X.AbstractC1790870waw;
import X.AbstractC2193511AmI;
import X.AbstractC2198771Aum;
import X.C0JX0;
import X.C0M4N;
import X.C0ME3;
import X.C0MFC;
import X.C1335550kkY;
import X.C1341480ku7;
import X.C1701930uHU;
import X.C1701950uHW;
import X.C1893940zHB;
import X.C1918790zvG;
import X.C1919400zwF;
import X.C19249110Cg;
import X.C1B35;
import X.C1B38;
import X.C1B3L;
import X.C1B3M;
import X.C1B3O;
import X.C1B3Q;
import X.C1B3S;
import X.C1B3W;
import X.C1B52;
import X.C1B5T;
import X.C1B6Z;
import X.C1B7P;
import X.C20207613vL;
import X.C21293218El;
import X.C21331418Td;
import X.C2184761AVr;
import X.C2187861AdB;
import X.C2188001AdP;
import X.C2188011AdQ;
import X.C2188161Adf;
import X.C2188271Adq;
import X.C2188331Adw;
import X.C2190471AhO;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2197501Asj;
import X.C2197711At4;
import X.C2198221Att;
import X.C2198281Atz;
import X.C2198551AuQ;
import X.C2198741Auj;
import X.C2202171B0q;
import X.C2204301B8v;
import X.C2204311B8w;
import X.C2210601BXb;
import X.C2210671BXi;
import X.C23655098o;
import X.C2384211IEu;
import X.C414070G5i;
import X.C576640Mcl;
import X.C685560Qo3;
import X.C806920VeJ;
import X.C819590Vyk;
import X.C962050b28;
import X.InterfaceC2193731Ame;
import X.InterfaceC2202871B3i;
import X.InterfaceC2208021BNd;
import X.InterfaceC2210721BXn;
import X.InterfaceC411250Fxg;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.fluent.datasource.FluentDataSource;
import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.FeedDislikeParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.FeedActionViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.AddToPlaylistResponse;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.PageConfig;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.FloatSideBarPresenter;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragment;
import com.ss.android.ugc.aweme.dsp.collect.CollectViewModel;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.eventbus.CollectStatusChanged;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.RecommendPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoEntranceFragment;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoLogParams;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicFeedGuideUseLunaController;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.favorites.ui.MusicCollectListFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketService;
import com.ss.android.ugc.aweme.guide.collect.ICollectMusicDiversionBanner;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.im.sdk.chat.cardrequest.DspMusicCardHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.image.experiment.ABMLVideoImageCustomCache;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.miniluna.share.SharedMediaType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.SentenceType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsLiveDataController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LyricViewType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedPerfOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InsertType;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoConfigExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.ComplexCardStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.ui.MLVideoChannelListViewKt$MLVideoChannelListView$1$1;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.CollectDiversionReportData;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.experiment.LaunchOptimizationExperiment;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoPreRenderExperiments;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes42.dex */
public class ALambdaS268S0300000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(C1B38 c1b38, C0M4N c0m4n, C1701930uHU c1701930uHU, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1b38;
        this.l2 = c0m4n;
        this.l1 = c1701930uHU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(C1B38 c1b38, C0M4N c0m4n, C1B35 c1b35, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1b38;
        this.l1 = c0m4n;
        this.l2 = c1b35;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(Activity activity, Activity activity2, Function2<? super Boolean, ? super String, Unit> function2, Message message) {
        super(1);
        this.$t = message;
        this.l0 = activity;
        this.l1 = activity2;
        this.l2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(Context context, FeedActionViewModel feedActionViewModel, FeedDislikeParam feedDislikeParam, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = feedActionViewModel;
        this.l1 = feedDislikeParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = layoutInflater;
        this.l2 = viewGroup;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(View view, View view2, MDMusicFeedGuideUseLunaController mDMusicFeedGuideUseLunaController, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = view2;
        this.l2 = mDMusicFeedGuideUseLunaController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(View view, MDMusicFeedGuideUseLunaController mDMusicFeedGuideUseLunaController, View view2, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l2 = mDMusicFeedGuideUseLunaController;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(LifecycleOwner lifecycleOwner, C1B52 c1b52, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = lifecycleOwner;
        this.l2 = c1b52;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(FluentDataSource fluentDataSource, FluentDataSource<RequestParam, Item, Response> fluentDataSource2, RequestType requestType, RequestParam requestparam) {
        super(1);
        this.$t = requestparam;
        this.l2 = fluentDataSource;
        this.l1 = fluentDataSource2;
        this.l0 = requestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment, MusicPlaylistCreateResponse musicPlaylistCreateResponse, C0JX0 c0jx0, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedCreateMusicPlaylistFragment;
        this.l1 = musicPlaylistCreateResponse;
        this.l0 = c0jx0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(RecommendPlaylist recommendPlaylist, C2188001AdP c2188001AdP, RecommendPlaylist.RecommendDataLoader recommendDataLoader, int i) {
        super(1);
        this.$t = i;
        this.l1 = recommendPlaylist;
        this.l0 = c2188001AdP;
        this.l2 = recommendDataLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(RecommendPlaylist recommendPlaylist, RecommendPlaylist.RecommendDataLoader recommendDataLoader, C2188001AdP c2188001AdP, int i) {
        super(1);
        this.$t = i;
        this.l1 = recommendPlaylist;
        this.l2 = recommendDataLoader;
        this.l0 = c2188001AdP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel, MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel2, C2187861AdB c2187861AdB, Function3<? super Boolean, ? super Boolean, ? super Integer, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = musicPlaylistAddSongViewModel;
        this.l1 = musicPlaylistAddSongViewModel2;
        this.l0 = c2187861AdB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(PlaylistVideoEntranceFragment playlistVideoEntranceFragment, C2188161Adf c2188161Adf, C0JX0 c0jx0, int i) {
        super(1);
        this.$t = i;
        this.l2 = playlistVideoEntranceFragment;
        this.l1 = c2188161Adf;
        this.l0 = c0jx0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(MDMusicInfoView mDMusicInfoView, CollectStatus collectStatus, C2194521Anv c2194521Anv, int i) {
        super(1);
        this.$t = i;
        this.l2 = mDMusicInfoView;
        this.l1 = collectStatus;
        this.l0 = c2194521Anv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(MusicCollectListFragment musicCollectListFragment, CollectDiversionReportData collectDiversionReportData, CollectDiversion collectDiversion, int i) {
        super(1);
        this.$t = i;
        this.l2 = musicCollectListFragment;
        this.l1 = collectDiversionReportData;
        this.l0 = collectDiversion;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS268S0300000_46(com.ss.android.ugc.aweme.im.sdk.chat.cardrequest.DspMusicCardHandler r3, com.ss.android.ugc.aweme.im.sdk.chat.cardrequest.DspMusicCardHandler r4, java.util.List<com.bytedance.im.core.model.Message> r5, kotlin.jvm.internal.Ref.ObjectRef<java.util.List<X.C2197711At4>> r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 23 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS268S0300000_46.<init>(com.ss.android.ugc.aweme.im.sdk.chat.cardrequest.DspMusicCardHandler, java.util.List, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(LyricsLiveDataController lyricsLiveDataController, Integer num, Integer num2, int i) {
        super(1);
        this.$t = i;
        this.l2 = lyricsLiveDataController;
        this.l1 = num;
        this.l0 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(PlayletCinemaLoadDataMiddleware playletCinemaLoadDataMiddleware, PlayletCinemaRequestType playletCinemaRequestType, C0M4N c0m4n, int i) {
        super(1);
        this.$t = i;
        this.l2 = playletCinemaLoadDataMiddleware;
        this.l1 = playletCinemaRequestType;
        this.l0 = c0m4n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(GoldInteractionBaseViewModel goldInteractionBaseViewModel, GoldInteractionBaseViewModel goldInteractionBaseViewModel2, C2184761AVr c2184761AVr, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = goldInteractionBaseViewModel;
        this.l1 = goldInteractionBaseViewModel2;
        this.l0 = c2184761AVr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(List list, List<? extends Pair<? extends InterfaceC411250Fxg, Object>> list2, AbstractC2193511AmI<Object, Object> abstractC2193511AmI, InterfaceC2193731Ame interfaceC2193731Ame) {
        super(1);
        this.$t = interfaceC2193731Ame;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = abstractC2193511AmI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(Function0 function0, Function0<Boolean> function02, RedPacketService redPacketService, Activity activity) {
        super(1);
        this.$t = activity;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = redPacketService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(Ref.ObjectRef objectRef, Ref.ObjectRef<Disposable> objectRef2, HomeDataServiceImpl homeDataServiceImpl, C21293218El c21293218El) {
        super(1);
        this.$t = c21293218El;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = homeDataServiceImpl;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        PublishSubject produce = (PublishSubject) obj;
        Intrinsics.checkNotNullParameter(produce, "$this$produce");
        C414070G5i c414070G5iLIZIZ = ((FluentDataSource) aLambdaS268S0300000_46.l2).LJFF.LIZIZ((RequestType) aLambdaS268S0300000_46.l1, aLambdaS268S0300000_46.l0);
        Intrinsics.checkNotNull(c414070G5iLIZIZ);
        produce.onNext(c414070G5iLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        ICollectMusicDiversionBanner iCollectMusicDiversionBanner;
        if (((Number) obj).intValue() == 0 && (iCollectMusicDiversionBanner = ((MusicCollectListFragment) aLambdaS268S0300000_46.l2).F) != null) {
            iCollectMusicDiversionBanner.logCollectMusicDiversionBannerShow("personal_homepage", (CollectDiversionReportData) aLambdaS268S0300000_46.l1, (CollectDiversion) aLambdaS268S0300000_46.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        C819590Vyk.LJFF((Context) aLambdaS268S0300000_46.l0, (Throwable) obj, R.string.__res_0x7f11853d);
        FeedActionViewModel feedActionViewModel = (FeedActionViewModel) aLambdaS268S0300000_46.l2;
        FeedDislikeParam feedDislikeParam = (FeedDislikeParam) aLambdaS268S0300000_46.l1;
        feedActionViewModel.getClass();
        FeedActionViewModel.Zk1(feedDislikeParam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJIILJJIL((LayoutInflater) aLambdaS268S0300000_46.l1, (ViewGroup) aLambdaS268S0300000_46.l2, (Bundle) aLambdaS268S0300000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        DmtToast.makeNeutralToast((Context) aLambdaS268S0300000_46.l0, R.string.__res_0x7f113874).show();
        FeedActionViewModel feedActionViewModel = (FeedActionViewModel) aLambdaS268S0300000_46.l2;
        FeedDislikeParam feedDislikeParam = (FeedDislikeParam) aLambdaS268S0300000_46.l1;
        feedActionViewModel.getClass();
        FeedActionViewModel.Zk1(feedDislikeParam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        C2210671BXi verifyBadgeV2 = (C2210671BXi) obj;
        Intrinsics.checkNotNullParameter(verifyBadgeV2, "$this$verifyBadgeV2");
        ALambdaS518S0200000_46 aLambdaS518S0200000_46 = new ALambdaS518S0200000_46((BadgeTask) aLambdaS268S0300000_46.l2, (AbstractC1790870waw) aLambdaS268S0300000_46.l0, 111);
        verifyBadgeV2.getClass();
        aLambdaS518S0200000_46.invoke(verifyBadgeV2.LIZ);
        final BadgeTask badgeTask = (BadgeTask) aLambdaS268S0300000_46.l2;
        final Function2 function2 = (Function2) aLambdaS268S0300000_46.l1;
        verifyBadgeV2.LIZIZ = new InterfaceC2210721BXn() { // from class: X.1BXZ
            @Override // X.InterfaceC2210721BXn
            public final void LIZ(C2210601BXb pzResult) {
                Intrinsics.checkNotNullParameter(pzResult, "pzResult");
                if (!badgeTask.LIZIZ()) {
                    Function2<C2210601BXb, Boolean, Unit> function22 = function2;
                    C1791600wc7 pzResult2 = C1791610wc8.LIZ("");
                    InterfaceC1790950wb4 interfaceC1790950wb4 = pzResult.LIZIZ;
                    InterfaceC1790950wb4 interfaceC1790950wb42 = pzResult.LIZJ;
                    Intrinsics.checkNotNullParameter(pzResult2, "pzResult");
                    function22.invoke(new C2210601BXb(pzResult2, interfaceC1790950wb4, interfaceC1790950wb42), Boolean.TRUE);
                    return;
                }
                badgeTask.LJII = 2;
                function2.invoke(pzResult, Boolean.FALSE);
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        PageConfig.Builder pageConfig = (PageConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(pageConfig, "$this$pageConfig");
        ALambdaS518S0200000_46 aLambdaS518S0200000_46 = new ALambdaS518S0200000_46((C962050b28) aLambdaS268S0300000_46.l0, (C0ME3) aLambdaS268S0300000_46.l1, 144);
        pageConfig.getClass();
        pageConfig.LIZIZ = aLambdaS518S0200000_46;
        pageConfig.LIZJ = new ALambdaS930S0100000_46((MLVideoChannelType) aLambdaS268S0300000_46.l2, 652);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        if (((PlayletCinemaRequestType) aLambdaS268S0300000_46.l1) == PlayletCinemaRequestType.INIT) {
            ((C0M4N) aLambdaS268S0300000_46.l0).wM(new C2202171B0q(true));
        }
        Disposable disposable = ((PlayletCinemaLoadDataMiddleware) aLambdaS268S0300000_46.l2).LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        ((PlayletCinemaLoadDataMiddleware) aLambdaS268S0300000_46.l2).LJFF = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        Throwable th = (Throwable) obj;
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115738);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (th instanceof ApiServerException) {
            string = ((ApiServerException) th).getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(string, "getErrorMsg(...)");
        }
        ((MusicPlaylistAddSongViewModel) aLambdaS268S0300000_46.l2).p.postValue(string);
        MutableLiveData<Boolean> mutableLiveData = ((MusicPlaylistAddSongViewModel) aLambdaS268S0300000_46.l2).n;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        C2187861AdB c2187861AdB = (C2187861AdB) aLambdaS268S0300000_46.l1;
        c2187861AdB.LIZ = false;
        ((MusicPlaylistAddSongViewModel) aLambdaS268S0300000_46.l2).q.postValue(c2187861AdB);
        ((Function3) aLambdaS268S0300000_46.l0).invoke(bool, bool, Integer.valueOf(C2188271Adq.LIZ(0, th)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        C2197501Asj together = (C2197501Asj) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.LIZ(new ALambdaS518S0200000_46((View) aLambdaS268S0300000_46.l1, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 88));
        together.LIZ(new ALambdaS518S0200000_46((View) aLambdaS268S0300000_46.l1, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 89));
        together.LIZ(new ALambdaS518S0200000_46((View) aLambdaS268S0300000_46.l0, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 90));
        together.LIZ(new ALambdaS518S0200000_46((View) aLambdaS268S0300000_46.l0, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 91));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        C2197501Asj quickAnimate = (C2197501Asj) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.LIZLLL = new ALambdaS319S0300000_46((View) aLambdaS268S0300000_46.l1, (View) aLambdaS268S0300000_46.l0, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 10);
        quickAnimate.LIZIZ(new ALambdaS268S0300000_46((View) aLambdaS268S0300000_46.l1, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, (View) aLambdaS268S0300000_46.l0, 13));
        quickAnimate.LJ = new ALambdaS319S0300000_46((MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, (View) aLambdaS268S0300000_46.l1, (View) aLambdaS268S0300000_46.l0, 11);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        C2197501Asj together = (C2197501Asj) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.LIZ(new ALambdaS518S0200000_46((View) aLambdaS268S0300000_46.l1, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 92));
        together.LIZ(new ALambdaS518S0200000_46((View) aLambdaS268S0300000_46.l1, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 93));
        together.LIZ(new ALambdaS518S0200000_46((View) aLambdaS268S0300000_46.l0, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 94));
        together.LIZ(new ALambdaS518S0200000_46((View) aLambdaS268S0300000_46.l0, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 95));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        C2197501Asj quickAnimate = (C2197501Asj) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.LIZLLL = new ALambdaS571S0200000_46((View) aLambdaS268S0300000_46.l1, (View) aLambdaS268S0300000_46.l0, 43);
        quickAnimate.LIZIZ(new ALambdaS268S0300000_46((View) aLambdaS268S0300000_46.l1, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, (View) aLambdaS268S0300000_46.l0, 15));
        quickAnimate.LJ = new ALambdaS319S0300000_46((View) aLambdaS268S0300000_46.l1, (View) aLambdaS268S0300000_46.l0, (MDMusicFeedGuideUseLunaController) aLambdaS268S0300000_46.l2, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        String str = (String) obj;
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("device is ");
        sb.append(str);
        sb.append(". ");
        sb.append(((Ref.ObjectRef) aLambdaS268S0300000_46.l0).element);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c806920VeJ.getClass();
            PLog.LJFF("getDiviceIdChangedOb", strRelease);
        }
        if (!TextUtils.isEmpty(str)) {
            ((HomeDataServiceImpl) aLambdaS268S0300000_46.l2).LJIIIIZZ(new C21293218El(((C21293218El) aLambdaS268S0300000_46.l1).LIZ, null, null, null, null, null, null, null, null, null, 8190));
        }
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS268S0300000_46.l0).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS268S0300000_46 r5, java.lang.Object r6) {
        /*
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.Object r0 = r5.l0
            X.1Ame r0 = (X.InterfaceC2193731Ame) r0
            if (r0 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            boolean r0 = r0.LIZ(r6)
            if (r0 != 0) goto L20
        L11:
            java.lang.Object r0 = r5.l0
            X.1Ame r0 = (X.InterfaceC2193731Ame) r0
            if (r0 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r0.onFailed(r6)
        L1d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L20:
            java.lang.Object r4 = r5.l1
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L11
            java.lang.Object r3 = r5.l2
            X.1AmI r3 = (X.AbstractC2193511AmI) r3
            java.util.Iterator r2 = r4.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r0 = r2.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.getFirst()
            X.0Fxg r1 = (X.InterfaceC411250Fxg) r1
            java.lang.Object r0 = r0.getSecond()
            r3.LJFF(r1, r0)
            goto L2e
        L48:
            r3.LIZIZ(r4)
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS268S0300000_46.invoke$25(kotlin.jvm.internal.ALambdaS268S0300000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        List<Pair> list = (List) aLambdaS268S0300000_46.l1;
        AbstractC2193511AmI abstractC2193511AmI = (AbstractC2193511AmI) aLambdaS268S0300000_46.l2;
        for (Pair pair : list) {
            abstractC2193511AmI.LJFF((InterfaceC411250Fxg) pair.getFirst(), pair.getSecond());
        }
        AbstractC2193511AmI abstractC2193511AmI2 = (AbstractC2193511AmI) aLambdaS268S0300000_46.l2;
        abstractC2193511AmI2.LIZIZ(abstractC2193511AmI2.LIZLLL(obj, (List) aLambdaS268S0300000_46.l1));
        InterfaceC2193731Ame interfaceC2193731Ame = (InterfaceC2193731Ame) aLambdaS268S0300000_46.l0;
        if (interfaceC2193731Ame != null) {
            interfaceC2193731Ame.onSuccess();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS268S0300000_46 r4, java.lang.Object r5) {
        /*
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r0 = r4.l0
            X.1Ame r0 = (X.InterfaceC2193731Ame) r0
            if (r0 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            boolean r0 = r0.LIZ(r5)
            if (r0 != 0) goto L20
        L11:
            java.lang.Object r0 = r4.l0
            X.1Ame r0 = (X.InterfaceC2193731Ame) r0
            if (r0 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r0.onFailed(r5)
        L1d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L20:
            java.lang.Object r0 = r4.l1
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L48
            java.lang.Object r3 = r4.l2
            X.1AmI r3 = (X.AbstractC2193511AmI) r3
            java.util.Iterator r2 = r0.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r0 = r2.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.getFirst()
            X.0Fxg r1 = (X.InterfaceC411250Fxg) r1
            java.lang.Object r0 = r0.getSecond()
            r3.LJFF(r1, r0)
            goto L2e
        L48:
            java.lang.Object r1 = r4.l2
            X.1AmI r1 = (X.AbstractC2193511AmI) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.Object r0 = r4.l1
            java.util.List r0 = (java.util.List) r0
            java.util.List r0 = r1.LIZJ(r5, r0)
            r1.LIZIZ(r0)
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS268S0300000_46.invoke$27(kotlin.jvm.internal.ALambdaS268S0300000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C21331418Td.LIZIZ("network : Error loadingFinish ");
        C1B38 c1b38 = (C1B38) aLambdaS268S0300000_46.l0;
        if (c1b38 != null && c1b38.LIZ) {
            ((C0M4N) aLambdaS268S0300000_46.l2).Ej0(C1B3L.LIZ, false);
        }
        if (((C1701930uHU) aLambdaS268S0300000_46.l1).LIZJ.isEmpty()) {
            ((C0M4N) aLambdaS268S0300000_46.l2).wM(C1B3O.LIZ);
        } else {
            ((C0M4N) aLambdaS268S0300000_46.l2).wM(new C1B3Q(false));
        }
        ((C0M4N) aLambdaS268S0300000_46.l2).Ej0(C1B3M.LIZ, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C21331418Td.LIZIZ("network : Error loadingFinish ");
        C1B38 c1b38 = (C1B38) aLambdaS268S0300000_46.l0;
        if (c1b38 != null && c1b38.LIZ) {
            ((C0M4N) aLambdaS268S0300000_46.l2).Ej0(C1B3L.LIZ, false);
        }
        if (((C1701930uHU) aLambdaS268S0300000_46.l1).LIZJ.isEmpty()) {
            ((C0M4N) aLambdaS268S0300000_46.l2).wM(C1B3O.LIZ);
        } else {
            ((C0M4N) aLambdaS268S0300000_46.l2).wM(new C1B3Q(false));
        }
        ((C0M4N) aLambdaS268S0300000_46.l2).Ej0(C1B3M.LIZ, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        String message;
        Long uid;
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116fc2);
                Intrinsics.checkNotNullExpressionValue(errorMsg, "getString(...)");
            }
            ((ProfileNaviEditorViewModel) aLambdaS268S0300000_46.l2).ll1(apiServerException.getErrorCode(), errorMsg);
        } else {
            C685560Qo3.LIZ();
        }
        ((Function1) aLambdaS268S0300000_46.l0).invoke(Boolean.FALSE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUserConfig: onFailed ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        StringBuilderCache.release(sb);
        String message2 = th.getMessage();
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = (ProfileNaviUserConfigureModel) aLambdaS268S0300000_46.l1;
        if (profileNaviUserConfigureModel != null) {
            uid = profileNaviUserConfigureModel.getUid();
        } else {
            uid = null;
        }
        EventHelper.LJ(null, message2, uid, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        String aid;
        GoldInteractionBaseViewModel goldInteractionBaseViewModel = (GoldInteractionBaseViewModel) aLambdaS268S0300000_46.l2;
        Aweme aweme = goldInteractionBaseViewModel.g;
        C2184761AVr c2184761AVr = (C2184761AVr) aLambdaS268S0300000_46.l1;
        User userLJFF = c2184761AVr.LJFF();
        Intrinsics.checkNotNull(userLJFF);
        String uid = userLJFF.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        goldInteractionBaseViewModel.fl1(aweme, c2184761AVr, uid, false, 1);
        ((GoldInteractionBaseViewModel) aLambdaS268S0300000_46.l2).b.postValue(Boolean.FALSE);
        ((C2184761AVr) aLambdaS268S0300000_46.l1).LJIIIIZZ(4);
        Function1 function1 = (Function1) aLambdaS268S0300000_46.l0;
        if (function1 != null) {
            function1.invoke(4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guestReceiveGold success, aid=");
        Aweme aweme2 = ((GoldInteractionBaseViewModel) aLambdaS268S0300000_46.l2).g;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        sb.append(str);
        ALog.i("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        String aid;
        Throwable th = (Throwable) obj;
        GoldInteractionBaseViewModel goldInteractionBaseViewModel = (GoldInteractionBaseViewModel) aLambdaS268S0300000_46.l2;
        Aweme aweme = goldInteractionBaseViewModel.g;
        C2184761AVr c2184761AVr = (C2184761AVr) aLambdaS268S0300000_46.l1;
        User userLJFF = c2184761AVr.LJFF();
        Intrinsics.checkNotNull(userLJFF);
        String uid = userLJFF.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        goldInteractionBaseViewModel.el1(aweme, c2184761AVr, uid, false, 1);
        ((GoldInteractionBaseViewModel) aLambdaS268S0300000_46.l2).b.postValue(Boolean.FALSE);
        Function1 function1 = (Function1) aLambdaS268S0300000_46.l0;
        if (function1 != null) {
            function1.invoke(3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guestReceiveGold fail, aid=");
        Aweme aweme2 = ((GoldInteractionBaseViewModel) aLambdaS268S0300000_46.l2).g;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        sb.append(str);
        sb.append(", error=");
        sb.append(th.getMessage());
        ALog.e("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        CollectStatusChanged collectStatusChanged;
        if (((BaseResponse) obj).status_code == 0) {
            C2194521Anv c2194521Anv = (C2194521Anv) aLambdaS268S0300000_46.l0;
            CollectStatus collectStatus = c2194521Anv.LJIILJJIL;
            if (collectStatus == CollectStatus.COLLECTED) {
                MusicLoggerUtil.LJJI(c2194521Anv, (PageContext) aLambdaS268S0300000_46.l1);
            } else if (collectStatus == CollectStatus.UNCOLLECTED) {
                MusicLoggerUtil.LJIL(c2194521Anv, (PageContext) aLambdaS268S0300000_46.l1);
            }
            C2194521Anv c2194521Anv2 = (C2194521Anv) aLambdaS268S0300000_46.l0;
            CollectStatus collectStatus2 = c2194521Anv2.LJIILJJIL;
            if (collectStatus2 == null) {
                collectStatus2 = CollectStatus.UNCOLLECTED;
            }
            c2194521Anv2.LIZIZ(collectStatus2);
            MDMediaStruct mDMediaStruct = ((C2194521Anv) aLambdaS268S0300000_46.l0).LIZ;
            if (mDMediaStruct != null) {
                CollectViewModel collectViewModel = (CollectViewModel) aLambdaS268S0300000_46.l2;
                collectStatusChanged = new CollectStatusChanged(mDMediaStruct);
                collectStatusChanged.LIZIZ = "SEND_FROM_NATIVE_PLAY_PAGE";
                collectStatusChanged.LIZ = Integer.valueOf(collectViewModel.hashCode());
            } else {
                collectStatusChanged = null;
            }
            EventBusWrapper.post(collectStatusChanged);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        int size;
        boolean zBooleanValue;
        C2188331Adw it = (C2188331Adw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecommendPlaylist recommendPlaylist = (RecommendPlaylist) aLambdaS268S0300000_46.l1;
        ArrayList<C2194521Anv> arrayList = it.LIZIZ;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        recommendPlaylist.LJ = size;
        RecommendPlaylist recommendPlaylist2 = (RecommendPlaylist) aLambdaS268S0300000_46.l1;
        Boolean bool = it.LIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        recommendPlaylist2.setHasMore(zBooleanValue);
        ArrayList<C2194521Anv> arrayList2 = it.LIZIZ;
        if (arrayList2 != null) {
            C2188001AdP c2188001AdP = (C2188001AdP) aLambdaS268S0300000_46.l0;
            RecommendPlaylist recommendPlaylist3 = (RecommendPlaylist) aLambdaS268S0300000_46.l1;
            if (c2188001AdP.LIZIZ == DspScene.MUSIC_DETAIL_FULL_SONG) {
                recommendPlaylist3.filter2AddPlayListSong(arrayList2, false);
            } else {
                recommendPlaylist3.LJFF(arrayList2);
            }
        }
        ((RecommendPlaylist.RecommendDataLoader) aLambdaS268S0300000_46.l2).LIZ().onNext(((RecommendPlaylist) aLambdaS268S0300000_46.l1).LIZIZ);
        return ((RecommendPlaylist) aLambdaS268S0300000_46.l1).LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        int size;
        boolean zBooleanValue;
        C2188331Adw it = (C2188331Adw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecommendPlaylist recommendPlaylist = (RecommendPlaylist) aLambdaS268S0300000_46.l1;
        ArrayList<C2194521Anv> arrayList = it.LIZIZ;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        recommendPlaylist.LJ = size;
        RecommendPlaylist recommendPlaylist2 = (RecommendPlaylist) aLambdaS268S0300000_46.l1;
        Boolean bool = it.LIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        recommendPlaylist2.setHasMore(zBooleanValue);
        ArrayList<C2194521Anv> arrayList2 = it.LIZIZ;
        if (arrayList2 != null) {
            C2188001AdP c2188001AdP = (C2188001AdP) aLambdaS268S0300000_46.l0;
            RecommendPlaylist recommendPlaylist3 = (RecommendPlaylist) aLambdaS268S0300000_46.l1;
            if (c2188001AdP.LIZIZ == DspScene.MUSIC_DETAIL_FULL_SONG) {
                recommendPlaylist3.filter2AddPlayListSong(arrayList2, false);
            } else {
                recommendPlaylist3.LJFF(arrayList2);
            }
        }
        ArrayList<C2194521Anv> arrayList3 = it.LIZIZ;
        if (arrayList3 != null) {
            ((RecommendPlaylist.RecommendDataLoader) aLambdaS268S0300000_46.l2).LIZ().onNext(arrayList3);
        }
        return it.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115738);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (it instanceof ApiServerException) {
            string = ((ApiServerException) it).getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(string, "getErrorMsg(...)");
        }
        ((MusicPlaylistAddSongViewModel) aLambdaS268S0300000_46.l2).p.postValue(string);
        MutableLiveData<Boolean> mutableLiveData = ((MusicPlaylistAddSongViewModel) aLambdaS268S0300000_46.l2).n;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        C2187861AdB c2187861AdB = (C2187861AdB) aLambdaS268S0300000_46.l1;
        c2187861AdB.LIZ = false;
        ((MusicPlaylistAddSongViewModel) aLambdaS268S0300000_46.l2).q.postValue(c2187861AdB);
        ((Function3) aLambdaS268S0300000_46.l0).invoke(Boolean.TRUE, bool, Integer.valueOf(C2188271Adq.LIZ(0, it)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        ?? EmptyList;
        List list = (List) obj;
        C2190471AhO c2190471AhO = (C2190471AhO) aLambdaS268S0300000_46.l2;
        List<DspMusicItemStruct> list2 = (List) aLambdaS268S0300000_46.l0;
        c2190471AhO.getClass();
        if (list != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(((InterfaceC411250Fxg) it.next()).getId());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (DspMusicItemStruct dspMusicItemStruct : list2) {
            if (CollectionsKt___CollectionsKt.contains(EmptyList, dspMusicItemStruct.getOriginalId())) {
                c2190471AhO.Yk1(dspMusicItemStruct, true, 0);
            } else {
                arrayList.add(dspMusicItemStruct);
                c2190471AhO.Yk1(dspMusicItemStruct, false, 0);
            }
        }
        MutableLiveData<Triple<SongListInfo, List<String>, Boolean>> mutableLiveData = ((C2190471AhO) aLambdaS268S0300000_46.l2).f;
        SongListInfo songListInfo = (SongListInfo) aLambdaS268S0300000_46.l1;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String originalId = ((DspMusicItemStruct) it2.next()).getOriginalId();
            if (originalId != null) {
                arrayList2.add(originalId);
            }
        }
        mutableLiveData.postValue(new Triple<>(songListInfo, arrayList2, Boolean.FALSE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        String str;
        String string;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(0);
        PlaylistVideoEntranceFragment playlistVideoEntranceFragment = (PlaylistVideoEntranceFragment) aLambdaS268S0300000_46.l2;
        C2188161Adf c2188161Adf = (C2188161Adf) aLambdaS268S0300000_46.l1;
        album.setNonCommerceAnchor(playlistVideoEntranceFragment.uV(c2188161Adf.LIZ, c2188161Adf.LIZIZ));
        PageContext pageContext = ((PlaylistVideoEntranceFragment) aLambdaS268S0300000_46.l2).e;
        if (pageContext == null || (str = pageContext.a) == null) {
            str = "feed_anchor_playlist_video_create_page";
        }
        album.setEnterMethodAlbum(str);
        album.setImageRatio(new AlbumImageRatio(((C0JX0) aLambdaS268S0300000_46.l0).getAlbumImportConfig().getImageRatio(), null));
        HashMap mapLIZJ = C2188011AdQ.LIZJ();
        PlaylistVideoEntranceFragment playlistVideoEntranceFragment2 = (PlaylistVideoEntranceFragment) aLambdaS268S0300000_46.l2;
        C2188161Adf c2188161Adf2 = (C2188161Adf) aLambdaS268S0300000_46.l1;
        PlaylistVideoLogParams playlistVideoLogParams = playlistVideoEntranceFragment2.f;
        if (playlistVideoLogParams == null || (num = playlistVideoLogParams.f) == null || (string = num.toString()) == null) {
            string = ProfileManager.VERSION;
        }
        mapLIZJ.put("is_from_shoot_guide", string);
        PlaylistVideoLogParams playlistVideoLogParams2 = playlistVideoEntranceFragment2.f;
        String str6 = "";
        if (playlistVideoLogParams2 == null || (str2 = playlistVideoLogParams2.a) == null) {
            str2 = "";
        }
        mapLIZJ.put("from_item_id", str2);
        PlaylistVideoLogParams playlistVideoLogParams3 = playlistVideoEntranceFragment2.f;
        if (playlistVideoLogParams3 == null || (str3 = playlistVideoLogParams3.b) == null) {
            str3 = "";
        }
        mapLIZJ.put("from_playlist_id", str3);
        PlaylistVideoLogParams playlistVideoLogParams4 = playlistVideoEntranceFragment2.f;
        if (playlistVideoLogParams4 == null || (str4 = playlistVideoLogParams4.c) == null) {
            str4 = "";
        }
        mapLIZJ.put("from_author_id", str4);
        mapLIZJ.put("playlist_id", c2188161Adf2.LIZ);
        PlaylistVideoLogParams playlistVideoLogParams5 = playlistVideoEntranceFragment2.f;
        if (playlistVideoLogParams5 != null && (str5 = playlistVideoLogParams5.d) != null) {
            str6 = str5;
        }
        mapLIZJ.put("shoot_previous_page", str6);
        album.setShootPlaylistAnchorConfig(new ShootPlaylistAnchorConfig(mapLIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        CollectStatusChanged collectStatusChanged;
        MDMusic music;
        Integer numValueOf;
        if (((BaseResponse) obj).status_code == 0) {
            ((MDMusicInfoView) aLambdaS268S0300000_46.l2).LJIIIZ((CollectStatus) aLambdaS268S0300000_46.l1);
            ((MDMusicInfoView) aLambdaS268S0300000_46.l2).LIZJ((C2194521Anv) aLambdaS268S0300000_46.l0, (CollectStatus) aLambdaS268S0300000_46.l1);
            ((MDMusicInfoView) aLambdaS268S0300000_46.l2).LJIIJ((CollectStatus) aLambdaS268S0300000_46.l1);
            C2194581Ao1 c2194581Ao1 = ((MDMusicInfoView) aLambdaS268S0300000_46.l2).a;
            Intrinsics.checkNotNull(c2194581Ao1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
            MDMediaStruct mDMediaStruct = ((C2194521Anv) c2194581Ao1).LIZ;
            MusicModel musicModelConvertToMusicModel = null;
            if (mDMediaStruct != null) {
                MDMusicInfoView mDMusicInfoView = (MDMusicInfoView) aLambdaS268S0300000_46.l2;
                collectStatusChanged = new CollectStatusChanged(mDMediaStruct);
                collectStatusChanged.LIZIZ = "SEND_FROM_NATIVE_PLAY_PAGE";
                if (mDMusicInfoView != null) {
                    numValueOf = Integer.valueOf(mDMusicInfoView.hashCode());
                } else {
                    numValueOf = null;
                }
                collectStatusChanged.LIZ = numValueOf;
            } else {
                collectStatusChanged = null;
            }
            EventBusWrapper.post(collectStatusChanged);
            int statusValue = ((CollectStatus) aLambdaS268S0300000_46.l1).getStatusValue();
            C2194581Ao1 c2194581Ao12 = ((MDMusicInfoView) aLambdaS268S0300000_46.l2).a;
            Intrinsics.checkNotNull(c2194581Ao12, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
            MDMediaStruct mDMediaStruct2 = ((C2194521Anv) c2194581Ao12).LIZ;
            if (mDMediaStruct2 != null && (music = mDMediaStruct2.getMusic()) != null) {
                musicModelConvertToMusicModel = music.convertToMusicModel();
            }
            C1335550kkY c1335550kkY = new C1335550kkY(statusValue, musicModelConvertToMusicModel);
            c1335550kkY.LIZJ = String.valueOf(((MDMusicInfoView) aLambdaS268S0300000_46.l2).hashCode());
            EventBusWrapper.post(c1335550kkY);
            EventBusWrapper.post(new C1341480ku7());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS268S0300000_46 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse r6 = (com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo r3 = r6.LJJLIIIJLLLLLLLZ()
            if (r3 == 0) goto L78
            java.lang.Object r2 = r5.l1
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r1 = r5.l2
            com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketService r1 = (com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketService) r1
            java.lang.Object r4 = r5.l0
            android.app.Activity r4 = (android.app.Activity) r4
            boolean r0 = r3.isAllReceived()
            if (r0 != 0) goto L84
            boolean r0 = r3.isOverDue()
            if (r0 != 0) goto L84
            r1.getClass()
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder r3 = new com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder
            r3.<init>(r4)
            r0 = 2131840200(0x7f114cc8, float:1.9313673E38)
            java.lang.String r0 = X.C23435090c.LIZJ(r0)
            r3.title(r0)
            r0 = 2131840199(0x7f114cc7, float:1.9313671E38)
            java.lang.String r0 = X.C23435090c.LIZJ(r0)
            r3.message(r0)
            r0 = 2131838974(0x7f1147fe, float:1.9311186E38)
            java.lang.String r1 = X.C23435090c.LIZJ(r0)
            r0 = 58
            kotlin.jvm.internal.AFLambdaS417S0000000_4 r0 = kotlin.jvm.internal.AFLambdaS417S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS417S0000000_4 r0 = (kotlin.jvm.internal.AFLambdaS417S0000000_4) r0
            r3.negativeButton(r1, r0)
            r0 = 2131840196(0x7f114cc4, float:1.9313665E38)
            java.lang.String r2 = X.C23435090c.LIZJ(r0)
            kotlin.jvm.internal.ALambdaS960S0100000_23 r1 = new kotlin.jvm.internal.ALambdaS960S0100000_23
            r0 = 19
            r1.<init>(r4, r0)
            r3.positiveButton(r2, r1)
            com.bytedance.dux.dialog.base.AbstractDialog r0 = r3.build()
            X.C0X1W.LIZJ(r0)
            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
            java.lang.String r1 = "selfvideo_page"
            java.lang.String r0 = "红包未领完dialog"
            X.C1AYN.LJIILIIL(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L76:
            if (r0 != 0) goto L7f
        L78:
            java.lang.Object r0 = r5.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
        L7f:
            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L84:
            java.lang.Object r0 = r2.invoke()
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS268S0300000_46.invoke$19(kotlin.jvm.internal.ALambdaS268S0300000_46, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$20(kotlin.jvm.internal.ALambdaS268S0300000_46 r8, java.lang.Object r9) throws android.content.res.Resources.NotFoundException {
        /*
            com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse r9 = (com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse) r9
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9.isValid()
            r5 = 1
            if (r0 != 0) goto L3a
            java.lang.String r0 = r9.getBizMsg()
            if (r0 == 0) goto L2a
            int r0 = r0.length()
            if (r0 == 0) goto L2a
            java.lang.String r2 = r9.getBizMsg()
        L1e:
            java.lang.Object r1 = r8.l1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.invoke(r0, r2)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            java.lang.Object r0 = r8.l0
            android.app.Activity r0 = (android.app.Activity) r0
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131838906(0x7f1147ba, float:1.9311048E38)
            java.lang.String r2 = r1.getString(r0)
            goto L1e
        L3a:
            com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo r9 = r9.LJJLIIIJLLLLLLLZ()
            if (r9 == 0) goto L27
            java.lang.Object r4 = r8.l2
            com.bytedance.im.core.model.Message r4 = (com.bytedance.im.core.model.Message) r4
            java.lang.Object r3 = r8.l1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            java.util.Map r6 = r4.getLocalExt()
            java.lang.String r0 = "getLocalExt(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            long r7 = r9.getCurUserReceivedAmount()
            r1 = 0
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 > 0) goto L75
            boolean r0 = r9.isAllReceived()
            if (r0 == 0) goto La3
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r4.getConversationId()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            if (r0 == 0) goto La0
            boolean r0 = r0.isSingleChat()
            if (r0 != r5) goto La0
        L75:
            java.lang.String r1 = "opened"
        L77:
            java.lang.String r0 = "a:s_awe_red_packet_state"
            r6.put(r0, r1)
            com.bytedance.ies.im.core.client.MessageOperatorImpl r2 = X.C1745320vPT.LIZ()
            X.0v7R r1 = new X.0v7R
            r1.<init>()
            com.bytedance.im.core.model.UpdateMessageParam$Companion r0 = com.bytedance.im.core.model.UpdateMessageParam.LJIIIIZZ
            r0.getClass()
            com.bytedance.im.core.model.UpdateMessageParam$Builder r0 = new com.bytedance.im.core.model.UpdateMessageParam$Builder
            r0.<init>()
            r0.LIZLLL = r5
            com.bytedance.im.core.model.UpdateMessageParam r0 = r0.LIZ()
            r2.LJIILIIL(r4, r1, r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.String r0 = ""
            r3.invoke(r1, r0)
            goto L27
        La0:
            java.lang.String r1 = "none_left"
            goto L77
        La3:
            boolean r0 = r9.isOverDue()
            if (r0 == 0) goto Lac
            java.lang.String r1 = "expired"
            goto L77
        Lac:
            java.lang.String r1 = "unopened"
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS268S0300000_46.invoke$20(kotlin.jvm.internal.ALambdaS268S0300000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        DspMusicContent dspMusicContent;
        String str;
        SharedMediaType sharedMediaType;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DspMusicCardHandler dspMusicCardHandler = (DspMusicCardHandler) aLambdaS268S0300000_46.l2;
        List<Message> list = (List) aLambdaS268S0300000_46.l0;
        dspMusicCardHandler.getClass();
        for (Message message : list) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            Long longOrNull = null;
            if ((baseContentLIZ instanceof DspMusicContent) && (dspMusicContent = (DspMusicContent) baseContentLIZ) != null && dspMusicContent.getType() == 0) {
                String musicId = dspMusicContent.getMusicId();
                if (musicId != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(musicId);
                }
                C2197711At4 c2197711At4 = (C2197711At4) it.get(longOrNull);
                if (c2197711At4 != null && (str = c2197711At4.LIZ) != null && (sharedMediaType = c2197711At4.LIZIZ) != null) {
                    int iLJIILL = DspMusicCardHandler.LJIILL(sharedMediaType);
                    Intrinsics.checkNotNullParameter(message, "<this>");
                    Map<String, String> localExt = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("dsp_converted_id", str);
                    Map<String, String> localExt2 = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                    localExt2.put("dsp_converted_type", String.valueOf(iLJIILL));
                }
            }
        }
        List list2 = (List) ((Ref.ObjectRef) aLambdaS268S0300000_46.l1).element;
        list2.addAll(it.values());
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        DspMusicContent dspMusicContent;
        String str;
        SharedMediaType sharedMediaType;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DspMusicCardHandler dspMusicCardHandler = (DspMusicCardHandler) aLambdaS268S0300000_46.l2;
        List<Message> list = (List) aLambdaS268S0300000_46.l1;
        dspMusicCardHandler.getClass();
        for (Message message : list) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            Long longOrNull = null;
            if ((baseContentLIZ instanceof DspMusicContent) && (dspMusicContent = (DspMusicContent) baseContentLIZ) != null && dspMusicContent.getType() != 0) {
                String musicId = dspMusicContent.getMusicId();
                if (musicId != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(musicId);
                }
                C2197711At4 c2197711At4 = (C2197711At4) it.get(longOrNull);
                if (c2197711At4 != null && (str = c2197711At4.LIZ) != null && (sharedMediaType = c2197711At4.LIZIZ) != null) {
                    int iLJIILL = DspMusicCardHandler.LJIILL(sharedMediaType);
                    Intrinsics.checkNotNullParameter(message, "<this>");
                    Map<String, String> localExt = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("dsp_converted_id", str);
                    Map<String, String> localExt2 = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                    localExt2.put("dsp_converted_type", String.valueOf(iLJIILL));
                }
            }
        }
        ((List) ((Ref.ObjectRef) aLambdaS268S0300000_46.l0).element).addAll(it.values());
        Iterable iterable = (Iterable) ((Ref.ObjectRef) aLambdaS268S0300000_46.l0).element;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList.add(((C2197711At4) it2.next()).LIZ);
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        T t2;
        C1B3W result = (C1B3W) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C1B38 c1b38 = (C1B38) aLambdaS268S0300000_46.l0;
        if (c1b38 != null && c1b38.LIZ) {
            ((C0M4N) aLambdaS268S0300000_46.l1).Ej0(C1B3L.LIZ, false);
        }
        C21331418Td.LIZIZ("    refresh in ContinueLoadDataMiddleware");
        ProcessType processType = result.LIZ;
        if (processType == ProcessType.NEW_USER_INSERT) {
            ((C0M4N) aLambdaS268S0300000_46.l1).Ej0(new C1B5T(InsertType.NEW_USER_DID_INSERT, result.LIZIZ, result.LJ), false);
            C21331418Td.LIZIZ("emit event new user did insert");
        } else {
            ((C0M4N) aLambdaS268S0300000_46.l1).wM(new C1B3S(result.LIZIZ, processType));
        }
        ((C0M4N) aLambdaS268S0300000_46.l1).wM(new C1B3Q(true ^ result.LIZJ));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (PreloadSetting.LIZ().LJ()) {
            C1B35 c1b35 = (C1B35) aLambdaS268S0300000_46.l2;
            if (c1b35.LJ && !result.LIZLLL) {
                c1b35.LJ = false;
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    CallResult callResult = callScope2.getCallResult();
                    MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsJvmKt.filterIsInstance(result.LIZIZ, MLChannelPlayableCardModel.class));
                    if (mLChannelPlayableCardModel != null) {
                        t2 = mLChannelPlayableCardModel.a;
                    } else {
                        t2 = 0;
                    }
                    callResult.value = t2;
                }
                ((C0M4N) aLambdaS268S0300000_46.l1).wM(new C23655098o((Aweme) callScope2.getCallResult().value));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        T t2;
        C1B3W result = (C1B3W) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C1B38 c1b38 = (C1B38) aLambdaS268S0300000_46.l0;
        if (c1b38 != null && c1b38.LIZ) {
            ((C0M4N) aLambdaS268S0300000_46.l1).Ej0(C1B3L.LIZ, false);
        }
        C21331418Td.LIZIZ("    refresh in LoadDataMiddleware");
        ProcessType processType = result.LIZ;
        if (processType == ProcessType.NEW_USER_INSERT) {
            ((C0M4N) aLambdaS268S0300000_46.l1).Ej0(new C1B5T(InsertType.NEW_USER_DID_INSERT, result.LIZIZ, result.LJ), false);
            C21331418Td.LIZIZ("emit event new user did insert");
        } else {
            ((C0M4N) aLambdaS268S0300000_46.l1).wM(new C1B3S(result.LIZIZ, processType));
        }
        ((C0M4N) aLambdaS268S0300000_46.l1).wM(new C1B3Q(true ^ result.LIZJ));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (PreloadSetting.LIZ().LJ()) {
            LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1 = (LoadDataMiddlewareKt$LoadDataMiddleware$1) aLambdaS268S0300000_46.l2;
            if (loadDataMiddlewareKt$LoadDataMiddleware$1.LIZLLL && !result.LIZLLL) {
                loadDataMiddlewareKt$LoadDataMiddleware$1.LIZLLL = false;
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    CallResult callResult = callScope2.getCallResult();
                    MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsJvmKt.filterIsInstance(result.LIZIZ, MLChannelPlayableCardModel.class));
                    if (mLChannelPlayableCardModel != null) {
                        t2 = mLChannelPlayableCardModel.a;
                    } else {
                        t2 = 0;
                    }
                    callResult.value = t2;
                }
                ((C0M4N) aLambdaS268S0300000_46.l1).wM(new C23655098o((Aweme) callScope2.getCallResult().value));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        String title;
        String str;
        String str2;
        String str3;
        String str4;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(0);
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment = (FeedCreateMusicPlaylistFragment) aLambdaS268S0300000_46.l2;
        String playListId = ((MusicPlaylistCreateResponse) aLambdaS268S0300000_46.l1).getPlayListId();
        SongListInfo songListInfo = ((MusicPlaylistCreateResponse) aLambdaS268S0300000_46.l1).getSongListInfo();
        if (songListInfo != null) {
            title = songListInfo.getTitle();
        } else {
            title = null;
        }
        album.setNonCommerceAnchor(feedCreateMusicPlaylistFragment.GV(playListId, title));
        PageContext pageContext = ((FeedCreateMusicPlaylistFragment) aLambdaS268S0300000_46.l2).e;
        if (pageContext == null || (str = pageContext.a) == null) {
            str = "feed_anchor_playlist_video_create_page";
        }
        album.setEnterMethodAlbum(str);
        album.setImageRatio(new AlbumImageRatio(((C0JX0) aLambdaS268S0300000_46.l0).getAlbumImportConfig().getImageRatio(), null));
        HashMap mapLIZJ = C2188011AdQ.LIZJ();
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment2 = (FeedCreateMusicPlaylistFragment) aLambdaS268S0300000_46.l2;
        MusicPlaylistCreateResponse musicPlaylistCreateResponse = (MusicPlaylistCreateResponse) aLambdaS268S0300000_46.l1;
        mapLIZJ.put("is_from_shoot_guide", String.valueOf(feedCreateMusicPlaylistFragment2.H));
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = feedCreateMusicPlaylistFragment2.I;
        String str5 = "";
        if (feedAnchorPlaylistVideoCreatePageReportData == null || (str2 = feedAnchorPlaylistVideoCreatePageReportData.a) == null) {
            str2 = "";
        }
        mapLIZJ.put("from_item_id", str2);
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData2 = feedCreateMusicPlaylistFragment2.I;
        if (feedAnchorPlaylistVideoCreatePageReportData2 == null || (str3 = feedAnchorPlaylistVideoCreatePageReportData2.b) == null) {
            str3 = "";
        }
        mapLIZJ.put("from_playlist_id", str3);
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData3 = feedCreateMusicPlaylistFragment2.I;
        if (feedAnchorPlaylistVideoCreatePageReportData3 == null || (str4 = feedAnchorPlaylistVideoCreatePageReportData3.c) == null) {
            str4 = "";
        }
        mapLIZJ.put("from_author_id", str4);
        String playListId2 = musicPlaylistCreateResponse.getPlayListId();
        if (playListId2 != null) {
            str5 = playListId2;
        }
        mapLIZJ.put("playlist_id", str5);
        mapLIZJ.put("shoot_previous_page", "playlist_anchor_detail");
        album.setShootPlaylistAnchorConfig(new ShootPlaylistAnchorConfig(mapLIZJ));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        int iIntValue;
        Object second;
        C2194521Anv c2194521Anv;
        String id;
        AddToPlaylistResponse addToPlaylistResponse = (AddToPlaylistResponse) obj;
        MutableLiveData<Boolean> mutableLiveData = ((MusicPlaylistAddSongViewModel) aLambdaS268S0300000_46.l2).n;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel = (MusicPlaylistAddSongViewModel) aLambdaS268S0300000_46.l2;
        Intrinsics.checkNotNull(addToPlaylistResponse);
        C2187861AdB c2187861AdB = (C2187861AdB) aLambdaS268S0300000_46.l1;
        musicPlaylistAddSongViewModel.getClass();
        if (addToPlaylistResponse.status_code != 0) {
            c2187861AdB.LIZ = false;
            musicPlaylistAddSongViewModel.q.postValue(c2187861AdB);
        } else {
            if (musicPlaylistAddSongViewModel.e && (c2194521Anv = c2187861AdB.LIZIZ) != null && (id = c2194521Anv.getId()) != null) {
                CopyOnWriteArrayList<String> copyOnWriteArrayList = musicPlaylistAddSongViewModel.B;
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    musicPlaylistAddSongViewModel.B = copyOnWriteArrayList;
                }
                copyOnWriteArrayList.add(id);
            }
            MutableLiveData<Integer> mutableLiveData2 = musicPlaylistAddSongViewModel.f9604t;
            Integer value = mutableLiveData2.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            mutableLiveData2.postValue(Integer.valueOf(iIntValue + 1));
            Pair pair = new Pair(musicPlaylistAddSongViewModel.c, c2187861AdB.LIZIZ);
            Object first = pair.getFirst();
            if (first != null && (second = pair.getSecond()) != null) {
                List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
                MusicPlaylistSongChangeDispatcher.LIZLLL((String) first, CollectionsKt__CollectionsKt.mutableListOf(second));
            }
            SongListInfo songListInfo = addToPlaylistResponse.b;
            if (songListInfo != null) {
                Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                String str = musicPlaylistAddSongViewModel.c;
                if (str == null) {
                    str = "";
                }
                MusicPlaylistChangeDispatcher.LIZ(str, songListInfo, PlaylistChangeActionEnum.BASE_INFO);
            }
        }
        ((Function3) aLambdaS268S0300000_46.l0).invoke(bool, Boolean.TRUE, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        int i;
        C2198221Att c2198221Att;
        float f;
        Sentence sentence;
        ArrayList<Sentence> arrayList;
        List<Sentence> list;
        C2198281Atz it = (C2198281Atz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LyricsLiveDataController lyricsLiveDataController = (LyricsLiveDataController) aLambdaS268S0300000_46.l2;
        int iIntValue = ((Integer) aLambdaS268S0300000_46.l1).intValue();
        int iIntValue2 = ((Integer) aLambdaS268S0300000_46.l0).intValue();
        lyricsLiveDataController.getClass();
        C2198221Att c2198221Att2 = it.LIZ;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 10;
        if (c2198221Att2 != null && (list = c2198221Att2.LIZ) != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i3 = 0;
            for (Object obj2 : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList3.add(lyricsLiveDataController.LJ(iIntValue, (Sentence) obj2, SentenceType.LYRIC_SONG_MAKER, null, i3));
                i2 = 10;
                i3 = i4;
            }
            i = 10;
            arrayList2.addAll(arrayList3);
        } else {
            i = 10;
        }
        Map<NetLyricsLanguage, C2198221Att> map = it.LIZIZ;
        if (map != null) {
            NetLyricsLanguage.Companion.getClass();
            c2198221Att = map.get(NetLyricsLanguage.TRANSLATION_DEFAULT_LANGUAGE);
        } else {
            c2198221Att = null;
        }
        if (c2198221Att2 != null) {
            ArrayList<Sentence> arrayList4 = c2198221Att2.LIZIZ;
            if (arrayList4 != null) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, i2));
                Iterator<Sentence> it2 = arrayList4.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    Sentence next = it2.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Sentence sentence2 = next;
                    if (c2198221Att != null && (arrayList = c2198221Att.LIZIZ) != null) {
                        sentence = (Sentence) CollectionsKt___CollectionsKt.getOrNull(arrayList, i5);
                    } else {
                        sentence = null;
                    }
                    arrayList5.add(lyricsLiveDataController.LJ(iIntValue, sentence2, SentenceType.LYRIC_ORIGIN_CONTENT, sentence, i5 + arrayList2.size()));
                    i5 = i6;
                }
                arrayList2.addAll(arrayList5);
            }
            List<Sentence> list2 = c2198221Att2.LIZJ;
            if (list2 != null) {
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, i));
                int i7 = 0;
                for (Object obj3 : list2) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    arrayList6.add(lyricsLiveDataController.LJ(iIntValue, (Sentence) obj3, SentenceType.LYRIC_CONTRIBUTOR, null, i7 + arrayList2.size()));
                    i7 = i8;
                }
                arrayList2.addAll(arrayList6);
            }
        }
        if (((AbstractC2198771Aum) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2)) != null) {
            LongLyricsTheme longLyricsTheme = lyricsLiveDataController.f11284m;
            float f2 = longLyricsTheme.v * iIntValue2;
            int i9 = C2198551AuQ.LIZ[longLyricsTheme.y.ordinal()];
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                f2 -= r4.LIZJ * 0.5f;
            }
            if (f2 > 0.0f) {
                arrayList2.add(0, new C2198741Auj(LyricViewType.TOP_PLACEHOLDER_VIEW, (int) f2));
            }
        }
        AbstractC2198771Aum abstractC2198771Aum = (AbstractC2198771Aum) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList2);
        if (abstractC2198771Aum != null) {
            LongLyricsTheme longLyricsTheme2 = lyricsLiveDataController.f11284m;
            float f3 = (1 - longLyricsTheme2.v) * iIntValue2;
            int i10 = C2198551AuQ.LIZ[longLyricsTheme2.y.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    f = abstractC2198771Aum.LIZJ;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                f = abstractC2198771Aum.LIZJ * 0.5f;
            }
            float f4 = f3 - f;
            if (f4 > 0.0f) {
                arrayList2.add(new C2198741Auj(LyricViewType.BOTTOM_PLACEHOLDER_VIEW, (int) f4));
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0135  */
    /* JADX WARN: Type inference failed for: r0v46, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS268S0300000_46 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS268S0300000_46.invoke$3(kotlin.jvm.internal.ALambdaS268S0300000_46, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.1B7H] */
    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS268S0300000_46 aLambdaS268S0300000_46, Object obj) {
        String str;
        Object next;
        int loopCount;
        C2FeedConfig withConfig = (C2FeedConfig) obj;
        Intrinsics.checkNotNullParameter(withConfig, "$this$withConfig");
        withConfig.LJIIJJI = true;
        withConfig.LJIIL = true;
        MLVideoChannelListViewKt$MLVideoChannelListView$1$1 mLVideoChannelListViewKt$MLVideoChannelListView$1$1 = MLVideoChannelListViewKt$MLVideoChannelListView$1$1.INSTANCE;
        Intrinsics.checkNotNullParameter(mLVideoChannelListViewKt$MLVideoChannelListView$1$1, "<set-?>");
        withConfig.LJIILLIIL = mLVideoChannelListViewKt$MLVideoChannelListView$1$1;
        int iLJIJ = 8;
        withConfig.LJIILJJIL = 8;
        withConfig.LJIJ = true;
        withConfig.LJIIZILJ = false;
        withConfig.LJI = PreloadSetting.LIZ().LJIIJ();
        withConfig.LJIIJ = false;
        int iIntValue = ((Number) LaunchOptimizationExperiment.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                withConfig.LJJJJJL = true;
                withConfig.LJJJJJ = true;
                withConfig.LJJJJLI = true;
                withConfig.LJJJJLL = true;
            }
        } else {
            withConfig.LJJJJL = true;
        }
        if (MLChannelPerfOpt1.LIZ().LIZ() == 1) {
            withConfig.setEnableLoadingView(false);
            withConfig.setEnableEmptyView(false);
            withConfig.setEnableErrorView(false);
            withConfig.setEnableDmtEmptyView(false);
            withConfig.setEnableDmtErrorView(false);
            withConfig.LJJJZ = Integer.valueOf(R.layout.__res_0x7f0d25f4);
        } else {
            withConfig.setEnableLoadingView(false);
            withConfig.setEnableEmptyView(false);
            withConfig.setEnableErrorView(false);
            withConfig.setEnableDmtEmptyView(true);
            withConfig.setEnableDmtErrorView(true);
        }
        withConfig.setEnablePullToRefresh(true);
        withConfig.LJJJI = (LifecycleOwner) aLambdaS268S0300000_46.l1;
        withConfig.LJFF = true;
        withConfig.setDmtRefreshClickListener(new ALambdaS930S0100000_46((C1B52) aLambdaS268S0300000_46.l2, 658));
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy = MonsterSingleTon.com_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy, "getServices(...)");
        Iterator it = CollectionsKt___CollectionsKt.toList(setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy).iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                if (((PageLayoutStrategy) next).getStyle() == PageLayoutSetting.LIZLLL().LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PageLayoutStrategy complexCardStrategy = (PageLayoutStrategy) next;
        if (complexCardStrategy == null) {
            complexCardStrategy = new ComplexCardStrategy();
        }
        List<C2Model> listLJIIIIZZ = complexCardStrategy.LJIIIIZZ();
        Intrinsics.checkNotNullParameter(listLJIIIIZZ, "<set-?>");
        withConfig.LJIILL = listLJIIIIZZ;
        List<? extends C2Model> listLJIILL = MLChannelFirstBannerUtils.LJIILL(listLJIIIIZZ);
        Intrinsics.checkNotNullParameter(listLJIILL, "<set-?>");
        withConfig.LJIILL = listLJIILL;
        MLVideoChannelType mLVideoChannelTypeBl1 = ((C1B52) aLambdaS268S0300000_46.l2).bl1();
        MLVideoChannelType mLVideoChannelType = MLVideoChannelType.PAD_LONG_VIDEO_MAIN_PAGE;
        if (mLVideoChannelTypeBl1 != mLVideoChannelType && ((C1B52) aLambdaS268S0300000_46.l2).bl1() != MLVideoChannelType.PAD_HISTORY_SECOND_PAGE) {
            if (((C1B52) aLambdaS268S0300000_46.l2).bl1() == MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE) {
                withConfig.setLayoutManagerType(2);
                withConfig.LJJIJ = false;
                withConfig.LJIIL = false;
                withConfig.setEnableLoadingView(true);
                AFLambdaS436S0000000_23 aFLambdaS436S0000000_23 = AFLambdaS436S0000000_23.get$arr$(33);
                Intrinsics.checkNotNullParameter(aFLambdaS436S0000000_23, "<set-?>");
                withConfig.LJJLIIIJLJLI = aFLambdaS436S0000000_23;
            } else if (PageLayoutSetting.LIZ()) {
                withConfig.LJJJJ = new C2204311B8w();
                withConfig.setPadding(0);
                withConfig.setLayoutManagerType(2);
            } else {
                int i = 4;
                if (PageLayoutSetting.LJFF()) {
                    if (!CardUIOpt2.LIZ()) {
                        i = 8;
                    }
                    withConfig.setPadding(i);
                    withConfig.setLayoutManagerType(0);
                    withConfig.LJJIJ = false;
                } else if (PageLayoutSetting.LIZJ()) {
                    if (!CardUIOpt2.LIZ()) {
                        i = 8;
                    }
                    withConfig.setPadding(i);
                    withConfig.LJJJJ = new C2204301B8v();
                    withConfig.setLayoutManagerType(0);
                    withConfig.LJJIJ = false;
                } else {
                    if (!CardUIOpt2.LIZ()) {
                        i = 8;
                    }
                    withConfig.setPadding(i);
                    withConfig.LJJJJ = new C2204301B8v();
                    withConfig.setLayoutManagerType(1);
                    withConfig.LJJIJ = false;
                }
            }
        } else {
            withConfig.setLayoutManagerType(3);
            withConfig.LJJIJ = false;
            DuxWindowAdaptManager.INSTANCE.getClass();
            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
            if (((C1B52) aLambdaS268S0300000_46.l2).bl1() == mLVideoChannelType) {
                C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
                InterfaceC2202871B3i interfaceC2202871B3iLIZIZ = c2384211IEu.LIZIZ((int) DuxWindowAdaptManager.LJI(null).getWidth(), ((C1B52) aLambdaS268S0300000_46.l2).bl1().getValue());
                if (interfaceC2202871B3iLIZIZ != null) {
                    loopCount = interfaceC2202871B3iLIZIZ.getLoopCount();
                } else {
                    loopCount = 7;
                }
                c2384211IEu.LJIILJJIL(loopCount);
            }
            C2384211IEu c2384211IEu2 = C2384211IEu.LIZIZ;
            withConfig.LJJIL = c2384211IEu2.LJIIL(((Fragment) aLambdaS268S0300000_46.l0).getContext(), new InterfaceC2208021BNd<InterfaceC2202871B3i>() { // from class: X.1B7H
                @Override // X.InterfaceC2208021BNd
                public final C2208011BNc LIZ(int i2, InterfaceC2202871B3i interfaceC2202871B3i) {
                    C2208011BNc c2208011BNcLIZIZ;
                    InterfaceC2202871B3i interfaceC2202871B3i2 = interfaceC2202871B3i;
                    if (interfaceC2202871B3i2 == null || (c2208011BNcLIZIZ = interfaceC2202871B3i2.LIZIZ(i2)) == null) {
                        return C2208011BNc.LIZJ;
                    }
                    return c2208011BNcLIZIZ;
                }
            }, new C19249110Cg(breakPointClassLJIIIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new ALambdaS930S0100000_46((C1B52) aLambdaS268S0300000_46.l2, 659)));
            withConfig.LJJLIIIJLJLI = new ALambdaS960S0100000_23((C1B52) aLambdaS268S0300000_46.l2, 20);
            withConfig.LJI = c2384211IEu2.LJIJJ();
            withConfig.LJIIL = false;
            withConfig.setEnableLoadingView(true);
        }
        withConfig.LJJJJZI = MLChannelVideoPreRenderExperiments.LIZ();
        int iLIZIZ = PreloadSetting.LIZ().LIZIZ();
        if (!PageLayoutSetting.LIZ()) {
            iLJIJ = PreloadSetting.LIZ().LJIJ();
        }
        long jLJIIZILJ = PreloadSetting.LIZ().LJIIZILJ();
        boolean zLJIILLIIL = PreloadSetting.LIZ().LJIILLIIL();
        boolean zLJIJI = PreloadSetting.LIZ().LJIJI();
        boolean zLJIILJJIL = PreloadSetting.LIZ().LJIILJJIL();
        String strLJIIL = PreloadSetting.LIZ().LJIIL();
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        C1919400zwF c1919400zwF = new C1919400zwF(zLJIILJJIL, strLJIIL, PreloadSetting.LIZ().LJIIJJI(), PreloadSetting.LIZ().LJIILL(), PreloadSetting.LIZ().LJIILIIL());
        boolean zLIZ = MLScrollPreloadAllCardVideoExperiments.LIZ();
        long jLJ = MLScrollPreloadAllCardVideoConfigExperiments.LIZ().LJ();
        if (((C1893940zHB) ABMLVideoImageCustomCache.LIZIZ.getValue()).LIZIZ()) {
            str = "ml_video_image_cache";
        }
        withConfig.LJJJLIIL = new C20207613vL(true, iLIZIZ, iLJIJ, zLJIJI, jLJIIZILJ, zLJIILLIIL, 3, 0L, false, c1919400zwF, zLIZ, jLJ, new C1918790zvG(str, null), MLChannelFeedPerfOpt.LIZ().LJI(), null, false);
        withConfig.LJJJJZ = true;
        withConfig.LJJJ = "ml_video_channel";
        List<? extends AbsCard> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbsCard[]{new C1701950uHW(), new C1B7P()});
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        withConfig.LJJLIIIJILLIZJL = listListOf;
        if (CardUIOpt2.LIZ()) {
            withConfig.LJJJZ = Integer.valueOf(R.layout.__res_0x7f0d25f5);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(BadgeTask badgeTask, BadgeTask badgeTask2, AbstractC1790870waw abstractC1790870waw, Function2<? super C2210601BXb, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = badgeTask;
        this.l0 = badgeTask2;
        this.l1 = abstractC1790870waw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(FloatSideBarPresenter floatSideBarPresenter, FloatSideBarPresenter floatSideBarPresenter2, Ref.BooleanRef booleanRef, Ref.ObjectRef<C0MFC> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = floatSideBarPresenter;
        this.l0 = floatSideBarPresenter2;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(ProfileNaviEditorViewModel profileNaviEditorViewModel, ProfileNaviEditorViewModel profileNaviEditorViewModel2, Function1<? super Boolean, Unit> function1, ProfileNaviUserConfigureModel profileNaviUserConfigureModel) {
        super(1);
        this.$t = profileNaviUserConfigureModel;
        this.l2 = profileNaviEditorViewModel;
        this.l0 = profileNaviEditorViewModel2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(C2190471AhO c2190471AhO, C2190471AhO c2190471AhO2, List<DspMusicItemStruct> list, SongListInfo songListInfo) {
        super(1);
        this.$t = songListInfo;
        this.l2 = c2190471AhO;
        this.l0 = c2190471AhO2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(C962050b28 c962050b28, C0ME3 c0me3, MLVideoChannelType mLVideoChannelType, int i) {
        super(1);
        this.$t = i;
        this.l0 = c962050b28;
        this.l1 = c0me3;
        this.l2 = mLVideoChannelType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(C2194521Anv c2194521Anv, PageContext pageContext, CollectViewModel collectViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2194521Anv;
        this.l1 = pageContext;
        this.l2 = collectViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS268S0300000_46(InterfaceC2193731Ame interfaceC2193731Ame, InterfaceC2193731Ame interfaceC2193731Ame2, List<? extends Pair<? extends InterfaceC411250Fxg, Object>> list, AbstractC2193511AmI<Object, Object> abstractC2193511AmI) {
        super(1);
        this.$t = abstractC2193511AmI;
        this.l0 = interfaceC2193731Ame;
        this.l1 = interfaceC2193731Ame2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS268S0300000_46(C1B38 c1b38, C0M4N c0m4n, LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1b38;
        this.l1 = c0m4n;
        this.l2 = loadDataMiddlewareKt$LoadDataMiddleware$1;
    }
}
