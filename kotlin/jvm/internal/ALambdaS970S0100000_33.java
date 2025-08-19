package kotlin.jvm.internal;

import X.AbstractC1673680tXv;
import X.C09B3;
import X.C09DR;
import X.C09EG;
import X.C0M4N;
import X.C1025120cfr;
import X.C146D;
import X.C14BU;
import X.C14HE;
import X.C1656320t5v;
import X.C1660600tCp;
import X.C1660610tCq;
import X.C1663750tHu;
import X.C1664500tJ7;
import X.C1664810tJc;
import X.C1668970tQK;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1675190taM;
import X.C1675200taN;
import X.C1676200tbz;
import X.C1676310tcA;
import X.C1676390tcI;
import X.C1682020tlN;
import X.C1686390tsQ;
import X.C1687160ttf;
import X.C1688600tvz;
import X.C1688800twJ;
import X.C1688830twM;
import X.C1689430txK;
import X.C1693360u3f;
import X.C191Z;
import X.C21401518iQ;
import X.C21621719cq;
import X.C21629519e6;
import X.C2203401B5j;
import X.C952460amf;
import X.InterfaceC1067450dm8;
import X.InterfaceC1652660t01;
import X.InterfaceC1654910t3e;
import X.InterfaceC1659530tB6;
import X.InterfaceC1673490tXc;
import X.InterfaceC1684230tow;
import X.InterfaceC1687060ttV;
import X.InterfaceC1688850twO;
import X.InterfaceC21510018zv;
import X.InterfaceC2373109Bm;
import X.ViewOnClickListenerC1206704h4;
import Y.ACListenerS18S0200000_4;
import Y.AConsumerS89S0100000_1;
import Y.ARunnableS369S0100000_33;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.image.ImageHolderAbility;
import com.bytedance.android.horizon.holder.image.ImageLoadPresenter;
import com.bytedance.android.horizon.holder.video.VideoCoverPresenter;
import com.bytedance.android.horizon.holder.video.VideoHolderAbility;
import com.bytedance.android.horizon.progress.view.RectListProgressBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosDetailContainerFragment;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.locallife.tempo2.view.TempoImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.adinnovation.loki.manager.AdInnovationContainerManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.feed.miniapp.MiniAppCardComponent;
import com.ss.android.ugc.aweme.aggregation.component.FeedStoryComponent;
import com.ss.android.ugc.aweme.aggregation.ui.FeedAggregatedPlayerView;
import com.ss.android.ugc.aweme.aggregation.ui.FeedStoryHorizontalListPlayerView;
import com.ss.android.ugc.aweme.aggregation.viewholder.extend.AggregatedListHolderExtend;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer;
import com.ss.android.ugc.aweme.bullet.transcode.video.viewmodel.VideoStatusViewModel;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncAnchorSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.builder.AlienCardUnsubscribePanelBuilder;
import com.ss.android.ugc.aweme.feed.chapter.FeedChapterDetailPresenter;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPDisableLongPressEntranceExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.keva.PadPIPKeva;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.chapter.FeedChapterTagPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagView;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardSingleUserPagerView;
import com.ss.android.ugc.aweme.interest.tab.CommonInterestTab;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewpager.QDataChangeType;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLoadingType;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.LandscapeMLVideoMidAdsPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsBottomGroupPresenter;
import com.ss.android.ugc.aweme.miniapp.card.CardAnimationUtils;
import com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppDataUtils;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameUiConfigSettings;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.LandscapeSwitchPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.HorizontalInnerFlowLoadMore;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.CacheType;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.InnerCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.landscape.LandscapePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowClosePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.pad_impl.feed.seekbar.PadSeekbarBaselineCalculator;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.TagBean;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ALambdaS970S0100000_33 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(C1663750tHu c1663750tHu, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1663750tHu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(C1687160ttf c1687160ttf, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1687160ttf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(InterfaceC1688850twO interfaceC1688850twO, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1688850twO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(ImageLoadPresenter imageLoadPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageLoadPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(PhotosDetailContainerFragment photosDetailContainerFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = photosDetailContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(TempoImageView tempoImageView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(FeedStoryComponent feedStoryComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedStoryComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(FeedAggregatedPlayerView feedAggregatedPlayerView, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedAggregatedPlayerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedStoryHorizontalListPlayerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(SlidesPhotosView slidesPhotosView, int i) {
        super(2);
        this.$t = i;
        this.l0 = slidesPhotosView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(FeedChapterDetailPresenter feedChapterDetailPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedChapterDetailPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(MixStruct mixStruct, int i) {
        super(2);
        this.$t = i;
        this.l0 = mixStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(VideoItemParams videoItemParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(PadPIPComponent padPIPComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = padPIPComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(FeedChapterTagPresenter feedChapterTagPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedChapterTagPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(FeedIMGreetCardSingleUserPagerView feedIMGreetCardSingleUserPagerView, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedIMGreetCardSingleUserPagerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(CommonInterestTab commonInterestTab, int i) {
        super(2);
        this.$t = i;
        this.l0 = commonInterestTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(LandscapeMLVideoMidAdsPresenter landscapeMLVideoMidAdsPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = landscapeMLVideoMidAdsPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(LandscapePiPPresenter landscapePiPPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = landscapePiPPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(VideoSeekBarControlV1.LayoutInfo layoutInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = layoutInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(FeedDirectPlayCardTemplateHolderFactory feedDirectPlayCardTemplateHolderFactory, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedDirectPlayCardTemplateHolderFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(LandscapeSwitchPresenter landscapeSwitchPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = landscapeSwitchPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(LandscapePresenter landscapePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = landscapePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(MLChannelSmallWindowClosePresenter mLChannelSmallWindowClosePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = mLChannelSmallWindowClosePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(PadSeekbarBaselineCalculator padSeekbarBaselineCalculator, int i) {
        super(2);
        this.$t = i;
        this.l0 = padSeekbarBaselineCalculator;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(VideoTranscodePlayer videoTranscodePlayer, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoTranscodePlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(C1660600tCp c1660600tCp, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1660600tCp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(InteractTagViewGroup interactTagViewGroup, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactTagViewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(MiniAppCardComponent miniAppCardComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(AdInnovationContainerManager adInnovationContainerManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = adInnovationContainerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(FeedMLVideoMidAdsBottomGroupPresenter feedMLVideoMidAdsBottomGroupPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedMLVideoMidAdsBottomGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS970S0100000_33(Function1 function1, Function1<? super InterfaceC21510018zv, Boolean> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS970S0100000_33(VideoCoverPresenter videoCoverPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoCoverPresenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        VideoHolderAbility videoHolderAbility = ((VideoCoverPresenter) aLambdaS970S0100000_33.l0).n;
        if (videoHolderAbility != null) {
            videoHolderAbility.LJI(builder);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        return new AsyncOtherPageStateController(provider, lokiProvider, (Function1) aLambdaS970S0100000_33.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        return new AsyncLokiCommonController(provider, lokiProvider, (Function1) aLambdaS970S0100000_33.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((SlidesPhotosView) aLambdaS970S0100000_33.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((SlidesPhotosView) aLambdaS970S0100000_33.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        TagBean tb = (TagBean) obj;
        TagView tv = (TagView) obj2;
        Intrinsics.checkNotNullParameter(tb, "tb");
        Intrinsics.checkNotNullParameter(tv, "tv");
        Function2<TagBean, TagView, Unit> onTagViewShowSuccessCallback = ((InteractTagViewGroup) aLambdaS970S0100000_33.l0).getOnTagViewShowSuccessCallback();
        if (onTagViewShowSuccessCallback != null) {
            onTagViewShowSuccessCallback.invoke(tb, tv);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ((FeedIMGreetCardSingleUserPagerView) aLambdaS970S0100000_33.l0).LJIIJ(((Number) obj).intValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((VideoSeekBarControlV1.LayoutInfo) aLambdaS970S0100000_33.l0).LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((VideoSeekBarControlV1.LayoutInfo) aLambdaS970S0100000_33.l0).LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((VideoSeekBarControlV1.LayoutInfo) aLambdaS970S0100000_33.l0).LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((VideoSeekBarControlV1.LayoutInfo) aLambdaS970S0100000_33.l0).LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ((VideoSeekBarControlV1.LayoutInfo) aLambdaS970S0100000_33.l0).LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        super/*com.facebook.drawee.view.DraweeView*/.onMeasure(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ILokiBus iLokiBusLIZ;
        String event = (String) obj;
        JSONObject jSONObject = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        C191Z c191z = ((AdInnovationContainerManager) aLambdaS970S0100000_33.l0).LJI;
        if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
            iLokiBusLIZ.LJ(event, jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        String storyWrappedAwemeId;
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (((FeedAggregatedPlayerView) aLambdaS970S0100000_33.l0).LJIIJ == iIntValue) {
            String aid = null;
            if (aweme != null) {
                storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
            } else {
                storyWrappedAwemeId = null;
            }
            Aweme aweme2 = ((FeedAggregatedPlayerView) aLambdaS970S0100000_33.l0).LJIIL;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            if (Intrinsics.areEqual(storyWrappedAwemeId, aid)) {
                ((FeedAggregatedPlayerView) aLambdaS970S0100000_33.l0).LIZIZ(iIntValue);
            }
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        String storyWrappedAwemeId;
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (((FeedStoryHorizontalListPlayerView) aLambdaS970S0100000_33.l0).n == iIntValue) {
            String aid = null;
            if (aweme != null) {
                storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
            } else {
                storyWrappedAwemeId = null;
            }
            Aweme aweme2 = ((FeedStoryHorizontalListPlayerView) aLambdaS970S0100000_33.l0).l;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            if (Intrinsics.areEqual(storyWrappedAwemeId, aid)) {
                ((FeedStoryHorizontalListPlayerView) aLambdaS970S0100000_33.l0).LJJJJ(iIntValue);
            }
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter((LandscapeListData) obj, "<unused var>");
        VideoStatusViewModel videoStatusViewModel = (VideoStatusViewModel) ((VideoTranscodePlayer) aLambdaS970S0100000_33.l0).LJIIJJI.getValue();
        if (videoStatusViewModel != null && (liveData = (LiveData) videoStatusViewModel.a.getValue()) != null) {
            liveData.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (!C21629519e6.LJJJIL(provider.getAweme())) {
            return new AsyncFeedVideoSubLokiController(provider, lokiProvider, (Function1) aLambdaS970S0100000_33.l0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (C21629519e6.LJJJIL(provider.getAweme())) {
            return new AsyncFeedPhotoSubLokiController(provider, lokiProvider, (Function1) aLambdaS970S0100000_33.l0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (CommonAdDataBaseUtils.LJJJ(provider.getAweme())) {
            return new AsyncTopViewCommonSubLokiController(provider, lokiProvider, (Function1) aLambdaS970S0100000_33.l0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (CommonAdDataBaseUtils.LJJJZ(provider.getAweme())) {
            return new AsyncTopViewSubLokiController(provider, lokiProvider, (Function1) aLambdaS970S0100000_33.l0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (C14BU.LIZ(provider.getAweme(), provider.getEventType()) != null) {
            return new AsyncAnchorSubLokiController(provider, lokiProvider, (Function1) aLambdaS970S0100000_33.l0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        final C146D provider = (C146D) obj;
        final InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (C14BU.LIZIZ(provider.getAweme()) != null && (!r0.isEmpty())) {
            final Function1 function1 = (Function1) aLambdaS970S0100000_33.l0;
            return new AbstractC1673680tXv(provider, lokiProvider, function1) { // from class: X.0tXX
                @Override // X.AbstractC1673680tXv
                public final void LJFF(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                }

                @Override // X.AbstractC1673680tXv
                public final boolean LJIIIIZZ(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    Map<String, Object> hostData = lokiComponent.LJIIIZ().getHostData();
                    if (hostData != null && Intrinsics.areEqual(hostData.get("is_universal_effect"), Boolean.TRUE)) {
                        return true;
                    }
                    return false;
                }

                @Override // X.AbstractC1673680tXv
                public final void LIZJ(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    Intrinsics.checkNotNullParameter(error, "error");
                    super.LIZJ(lokiComponent, error);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(provider, lokiProvider, function1);
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
                    Intrinsics.checkNotNullParameter(function1, "isEnterClearedProvider");
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        JediSimpleViewHolder selectSubscribe = (JediSimpleViewHolder) obj;
        C1656320t5v it = (C1656320t5v) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(((MixStruct) aLambdaS970S0100000_33.l0).mixId, it.LIZ)) {
            MixStruct mixStruct = (MixStruct) aLambdaS970S0100000_33.l0;
            long j = mixStruct.watchedEpisode;
            long j2 = it.LIZJ;
            if (j != j2 && j2 > 0) {
                mixStruct.watchedItem = it.LIZIZ;
                mixStruct.watchedEpisode = j2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        JediSimpleViewHolder selectSubscribe = (JediSimpleViewHolder) obj;
        C1656320t5v it = (C1656320t5v) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(((MixStruct) aLambdaS970S0100000_33.l0).mixId, it.LIZ)) {
            MixStruct mixStruct = (MixStruct) aLambdaS970S0100000_33.l0;
            long j = mixStruct.watchedEpisode;
            long j2 = it.LIZJ;
            if (j != j2 && j2 > 0) {
                mixStruct.watchedItem = it.LIZIZ;
                mixStruct.watchedEpisode = j2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        Aweme aweme = ((VideoItemParams) aLambdaS970S0100000_33.l0).getAweme();
        InterfaceC1659530tB6 mFeedContext = ((VideoItemParams) aLambdaS970S0100000_33.l0).mFeedContext;
        Intrinsics.checkNotNullExpressionValue(mFeedContext, "mFeedContext");
        C1675200taN.LIZJ(aweme, mFeedContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        int i;
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1663750tHu c1663750tHu = (C1663750tHu) aLambdaS970S0100000_33.l0;
        C1660610tCq c1660610tCq = c1663750tHu.LIZIZ.LIZIZ().LJJIJL;
        Function3<? super Integer, ? super HorizonStruct, ? super Boolean, Boolean> function3 = c1660610tCq.LJII;
        if ((function3 == null || function3.invoke(0, c1663750tHu.LIZ, Boolean.TRUE).booleanValue()) && (i = c1660610tCq.LIZLLL) > 0) {
            builder.LJJJJZ = new C1664500tJ7(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((PadPIPComponent) aLambdaS970S0100000_33.l0).LJLJL(null);
        Context context = ((PadPIPComponent) aLambdaS970S0100000_33.l0).getContext();
        if (context != null) {
            DuxToast.showText(context, "可在抖音「长按面板」开启小窗", 0);
        }
        PadPIPKeva.LIZLLL();
        PadPIPKeva.LJ("pad_pip_enable_key", false);
        C1668970tQK.LJI("close");
        ALog.i("PadPIPComponent", "show BgGuideDialog, click close btn");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((PadPIPComponent) aLambdaS970S0100000_33.l0).LLILZIL();
        C1668970tQK.LJI("later");
        ALog.i("PadPIPComponent", "show BgGuideDialog, click later btn");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((PadPIPComponent) aLambdaS970S0100000_33.l0).LLILZIL();
        PadPIPKeva.LIZLLL();
        C1668970tQK.LJI("open");
        ALog.i("PadPIPComponent", "show BgGuideDialog, click open btn");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        SlidesDetailParamsProxy.Builder photoRouteConfig = (SlidesDetailParamsProxy.Builder) obj;
        C2CardContext it = (C2CardContext) obj2;
        Intrinsics.checkNotNullParameter(photoRouteConfig, "$this$photoRouteConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        final CommonInterestTab commonInterestTab = (CommonInterestTab) aLambdaS970S0100000_33.l0;
        photoRouteConfig.LJIILIIL(new InterfaceC1067450dm8() { // from class: X.0i2s
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                for (Map.Entry<String, String> entry : C1231620i2v.LIZ(commonInterestTab.LIZ).entrySet()) {
                    params.LIZJ(entry.getValue(), entry.getKey(), false, "default");
                }
            }
        });
        photoRouteConfig.LJI("enter_next_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        String aid;
        Aweme aweme;
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        LandscapeActivityVM landscapeActivityVMLLJZ = ((LandscapeMLVideoMidAdsPresenter) aLambdaS970S0100000_33.l0).LLJZ();
        LandscapeFeedItem landscapeFeedItem = ((LandscapeMLVideoMidAdsPresenter) aLambdaS970S0100000_33.l0).l;
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        landscapeActivityVMLLJZ.Rl1((jLongValue * 100.0f) / jLongValue2, aid);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C09DR player;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        InterfaceC1684230tow interfaceC1684230towLIZLLL = ((LandscapePiPPresenter) aLambdaS970S0100000_33.l0).e0().LIZLLL();
        if (interfaceC1684230towLIZLLL != null && (player = interfaceC1684230towLIZLLL.getPlayer()) != null) {
            player.resume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C09DR player;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        InterfaceC1684230tow interfaceC1684230towLIZLLL = ((LandscapePiPPresenter) aLambdaS970S0100000_33.l0).e0().LIZLLL();
        if (interfaceC1684230towLIZLLL != null && (player = interfaceC1684230towLIZLLL.getPlayer()) != null) {
            player.resume();
        }
        ((LandscapePiPPresenter) aLambdaS970S0100000_33.l0).d0().LJJIFFI();
        ((LandscapePiPPresenter) aLambdaS970S0100000_33.l0).e0().LJJI(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        Aweme aweme;
        String eventType;
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        VideoItemParams videoItemParams = ((FeedMLVideoMidAdsBottomGroupPresenter) aLambdaS970S0100000_33.l0).b;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = ((FeedMLVideoMidAdsBottomGroupPresenter) aLambdaS970S0100000_33.l0).b;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        C1693360u3f.LJIIJ(eventType, aweme, null, jLongValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        LandscapeListData listData = (LandscapeListData) obj;
        Intrinsics.checkNotNullParameter(listData, "listData");
        C2203401B5j.LIZIZ("landscape");
        C952460amf c952460amf = C952460amf.LIZ;
        Context context = ((LandscapeSwitchPresenter) aLambdaS970S0100000_33.l0).getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c952460amf.getClass();
        C952460amf.LIZ(context, "2");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        Aweme aweme;
        int iIntValue = ((Number) obj2).intValue();
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
            C1687160ttf c1687160ttf = (C1687160ttf) aLambdaS970S0100000_33.l0;
            C0M4N c0m4n = c1687160ttf.i;
            if (c0m4n != null) {
                Integer numValueOf = Integer.valueOf(c1687160ttf.getAdapterPosition());
                Context context = c1687160ttf.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c0m4n.Ej0(new C1688600tvz(aweme, numValueOf, context, null, null, false, null, ReportExperiment.MASK_REPORT), false);
            }
            C1689430txK.LIZJ(iIntValue, aweme, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        QArchLiveData<Boolean> qArchLiveData;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C1686390tsQ c1686390tsQY = ((MLChannelSmallWindowClosePresenter) aLambdaS970S0100000_33.l0).Y();
        if (c1686390tsQY != null && (qArchLiveData = c1686390tsQY.i) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        QArchLiveData<Boolean> qArchLiveData;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        MLChannelKevaHelper.LJI();
        C1686390tsQ c1686390tsQY = ((MLChannelSmallWindowClosePresenter) aLambdaS970S0100000_33.l0).Y();
        if (c1686390tsQY != null && (qArchLiveData = c1686390tsQY.i) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        PadSeekbarBaselineCalculator padSeekbarBaselineCalculator = (PadSeekbarBaselineCalculator) aLambdaS970S0100000_33.l0;
        C1682020tlN c1682020tlN = PadSeekbarBaselineCalculator.e;
        int i = padSeekbarBaselineCalculator.a;
        Boolean boolLIZIZ = padSeekbarBaselineCalculator.LIZIZ();
        Boolean boolLIZ = ((PadSeekbarBaselineCalculator) aLambdaS970S0100000_33.l0).LIZ();
        c1682020tlN.getClass();
        padSeekbarBaselineCalculator.b = C1682020tlN.LIZ(boolLIZIZ, i, boolLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        PadSeekbarBaselineCalculator padSeekbarBaselineCalculator = (PadSeekbarBaselineCalculator) aLambdaS970S0100000_33.l0;
        C1682020tlN c1682020tlN = PadSeekbarBaselineCalculator.e;
        int i = padSeekbarBaselineCalculator.a;
        Boolean boolLIZIZ = padSeekbarBaselineCalculator.LIZIZ();
        Boolean boolLIZ = ((PadSeekbarBaselineCalculator) aLambdaS970S0100000_33.l0).LIZ();
        c1682020tlN.getClass();
        padSeekbarBaselineCalculator.b = C1682020tlN.LIZ(boolLIZIZ, i, boolLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        boolean z;
        float fFloatValue = ((Number) obj).floatValue();
        int iIntValue = ((Number) obj2).intValue();
        PhotosService photosService = PhotosService.LIZIZ;
        if (!photosService.LJFF(fFloatValue) && photosService.LJJIIZI() && iIntValue == 0 && !((PhotosDetailContainerFragment) aLambdaS970S0100000_33.l0).wV().j) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        ViewGroup parent = (ViewGroup) obj;
        HorizonParams params = (HorizonParams) obj2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(params, "params");
        Object parent2 = parent.getParent();
        if (parent2 != null) {
            RectListProgressBar progressBar = (RectListProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent2, R.id.kqc);
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            progressBar.setVisibility(0);
            progressBar.setProgressBarConfig((C1660600tCp) aLambdaS970S0100000_33.l0);
            if (((C1660600tCp) aLambdaS970S0100000_33.l0).LIZLLL) {
                progressBar.setClickEnabled(true);
                progressBar.setOnProgressBarSelected(new ALambdaS917S0100000_33(params, 11));
            }
            return progressBar;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        Function3<? super Integer, ? super HorizonStruct, ? super Boolean, Boolean> function3;
        Function3<? super Integer, ? super HorizonStruct, ? super Boolean, Boolean> function32;
        int i;
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        ImageLoadPresenter imageLoadPresenter = (ImageLoadPresenter) aLambdaS970S0100000_33.l0;
        ImageHolderAbility imageHolderAbility = imageLoadPresenter.q;
        if (imageHolderAbility != null) {
            imageHolderAbility.LJIIIIZZ(builder, imageLoadPresenter.h, imageLoadPresenter.i, imageLoadPresenter.c);
        }
        ImageLoadPresenter imageLoadPresenter2 = (ImageLoadPresenter) aLambdaS970S0100000_33.l0;
        C1660610tCq c1660610tCq = imageLoadPresenter2.o;
        if (c1660610tCq.LIZLLL <= 0 || (((function32 = c1660610tCq.LJII) != null && !function32.invoke(0, imageLoadPresenter2.i, Boolean.FALSE).booleanValue()) || (i = imageLoadPresenter2.o.LIZLLL) <= 0)) {
            C1660610tCq c1660610tCq2 = imageLoadPresenter2.o;
            if (c1660610tCq2.LJ && ((function3 = c1660610tCq2.LJII) == null || function3.invoke(1, imageLoadPresenter2.i, Boolean.FALSE).booleanValue())) {
                builder.LJJIII = new C1664810tJc(32768);
            }
        } else {
            builder.LJJJJZ = new C1664500tJ7(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        boolean zBooleanValue;
        C09B3<Boolean> c09b3Yk1;
        Boolean value;
        C09EG landscapeParams = (C09EG) obj;
        Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1688800twJ c1688800twJ = new C1688800twJ(landscapeParams);
        boolean z = true;
        c1688800twJ.LIZIZ.putParcelable("landscape_enter_params", new LandscapeEnterParams(z, z, z, z, z, z, z, 128));
        boolean z2 = !((VideoTranscodePlayer) aLambdaS970S0100000_33.l0).LIZJ().getPlayer().isPlaying();
        VideoStatusViewModel videoStatusViewModel = (VideoStatusViewModel) ((VideoTranscodePlayer) aLambdaS970S0100000_33.l0).LJIIJJI.getValue();
        if (videoStatusViewModel != null && (c09b3Yk1 = videoStatusViewModel.Yk1()) != null && (value = c09b3Yk1.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, z2, zBooleanValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        VideoScalingParams videoScalingParams = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
        videoScalingParams.LIZ = iIntValue;
        videoScalingParams.LIZIZ = iIntValue2;
        videoScalingParams.LJIJ = 0.0f;
        videoScalingParams.LIZJ = C14HE.LJIJ;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIIZILJ = true;
        videoScalingParams.LIZLLL = ((VideoItemParams) aLambdaS970S0100000_33.l0).getFeedPlayerAbility().getVideoView();
        C1025120cfr c1025120cfr = ((VideoItemParams) aLambdaS970S0100000_33.l0).feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).d5.postValue(videoScalingParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        VideoScalingParams videoScalingParams = new VideoScalingParams(((Number) obj).intValue(), ((Number) obj2).intValue(), C14HE.LJIJ, ((FeedChapterDetailPresenter) aLambdaS970S0100000_33.l0).videoItemParams.getFeedPlayerAbility().getVideoView(), 96);
        videoScalingParams.LJIJ = 0.0f;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIIZILJ = true;
        C1025120cfr c1025120cfr = ((FeedChapterDetailPresenter) aLambdaS970S0100000_33.l0).videoItemParams.feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).d5.postValue(videoScalingParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        VideoScalingParams videoScalingParams = new VideoScalingParams(((Number) obj).intValue(), ((Number) obj2).intValue(), C14HE.LJIJ, ((VideoItemParams) aLambdaS970S0100000_33.l0).getFeedPlayerAbility().getVideoView(), 96);
        videoScalingParams.LJIJ = 0.0f;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIIZILJ = true;
        C1025120cfr c1025120cfr = ((VideoItemParams) aLambdaS970S0100000_33.l0).feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).d5.postValue(videoScalingParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        VideoScalingParams videoScalingParams = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
        videoScalingParams.LIZ = iIntValue;
        videoScalingParams.LIZIZ = iIntValue2;
        videoScalingParams.LJIJ = 0.0f;
        videoScalingParams.LIZJ = C14HE.LJIJ;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIIZILJ = true;
        videoScalingParams.LIZLLL = ((VideoItemParams) aLambdaS970S0100000_33.l0).getFeedPlayerAbility().getVideoView();
        C1025120cfr c1025120cfr = ((VideoItemParams) aLambdaS970S0100000_33.l0).feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).d5.postValue(videoScalingParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        VideoScalingParams videoScalingParams = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
        videoScalingParams.LIZ = iIntValue;
        videoScalingParams.LIZIZ = iIntValue2;
        videoScalingParams.LJIJ = 0.0f;
        videoScalingParams.LIZJ = C14HE.LJIJ;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIIZILJ = true;
        videoScalingParams.LIZLLL = ((VideoItemParams) aLambdaS970S0100000_33.l0).getFeedPlayerAbility().getVideoView();
        C1025120cfr c1025120cfr = ((VideoItemParams) aLambdaS970S0100000_33.l0).feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).d5.postValue(videoScalingParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        C1668970tQK.LJII("open");
        if (((Boolean) PIPDisableLongPressEntranceExperiment.LIZ.getValue()).booleanValue()) {
            SmartRouter.buildRoute(((PadPIPComponent) aLambdaS970S0100000_33.l0).getContext(), "//setting/player_manager").open();
        } else {
            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
            builder.LIZJ(((PadPIPComponent) aLambdaS970S0100000_33.l0).getCurrentAweme());
            builder.LJII("pad_pip_open_float_win");
            LongPressPanelLauncher.LIZIZ(((PadPIPComponent) aLambdaS970S0100000_33.l0).getContext(), new LongPressDialogConfig(builder), LongPressPanelOccasion.STANDARD);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        VideoScalingParams videoScalingParams = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
        videoScalingParams.LIZ = iIntValue;
        videoScalingParams.LIZIZ = iIntValue2;
        videoScalingParams.LJIJ = 0.0f;
        videoScalingParams.LIZJ = C14HE.LJIJ;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIIZILJ = true;
        videoScalingParams.LIZLLL = ((FeedChapterTagPresenter) aLambdaS970S0100000_33.l0).videoItemParams.getFeedPlayerAbility().getVideoView();
        C1025120cfr c1025120cfr = ((FeedChapterTagPresenter) aLambdaS970S0100000_33.l0).videoItemParams.feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).d5.postValue(videoScalingParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        boolean zBooleanValue;
        C09EG landscapeParams = (C09EG) obj;
        Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1688800twJ c1688800twJ = new C1688800twJ(landscapeParams);
        c1688800twJ.LIZJ("can_scroll", false);
        c1688800twJ.LIZIZ("from_page", ((InterfaceC1688850twO) aLambdaS970S0100000_33.l0).getEventType());
        HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
        String cacheKey = ((InterfaceC1688850twO) aLambdaS970S0100000_33.l0).getCacheKey();
        int iIntValue = ((InterfaceC1688850twO) aLambdaS970S0100000_33.l0).getAwemeIndex().intValue();
        hunterDataManager.getClass();
        c1688800twJ.LIZJ = HunterDataManager.LIZLLL(iIntValue, cacheKey);
        Boolean pausePlay = ((InterfaceC1688850twO) aLambdaS970S0100000_33.l0).getPausePlay();
        if (pausePlay != null) {
            zBooleanValue = pausePlay.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, zBooleanValue, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) throws JSONException {
        LandscapeListData landscapeListData = (LandscapeListData) obj;
        Intrinsics.checkNotNullParameter(landscapeListData, "landscapeListData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        InterfaceC1688850twO interfaceC1688850twO = (InterfaceC1688850twO) aLambdaS970S0100000_33.l0;
        jSONObject.put("sessionId", interfaceC1688850twO.getSessionId());
        jSONObject.put("pausePlay", landscapeListData.LIZJ);
        HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
        String cacheKey = interfaceC1688850twO.getCacheKey();
        int iIntValue = interfaceC1688850twO.getAwemeIndex().intValue();
        hunterDataManager.getClass();
        jSONObject.put("playSpeed", Float.valueOf(HunterDataManager.LIZLLL(iIntValue, cacheKey).getVideoInfoProvider().getSpeed()));
        EventCenter.enqueueEvent(new Event("exitHunterVideoFullScreen", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C1673740tY1 c1673740tY1;
        AdFeedUIControlVM adFeedUIControlVM;
        C1673830tYA<C21401518iQ> c1673830tYA;
        C21401518iQ value;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        ((Number) obj2).longValue();
        C1673740tY1 c1673740tY12 = ((MiniAppCardComponent) aLambdaS970S0100000_33.l0).b;
        if ((c1673740tY12 == null || (c1673830tYA3 = c1673740tY12.q) == null || !Intrinsics.areEqual(c1673830tYA3.getValue(), Boolean.TRUE)) && (((c1673740tY1 = ((MiniAppCardComponent) aLambdaS970S0100000_33.l0).b) == null || (c1673830tYA2 = c1673740tY1.p) == null || !Intrinsics.areEqual(c1673830tYA2.getValue(), Boolean.TRUE)) && ((adFeedUIControlVM = ((MiniAppCardComponent) aLambdaS970S0100000_33.l0).c) == null || (c1673830tYA = adFeedUIControlVM.f) == null || (value = c1673830tYA.getValue()) == null || !value.LIZ))) {
            final MiniAppCardComponent miniAppCardComponent = (MiniAppCardComponent) aLambdaS970S0100000_33.l0;
            if (!miniAppCardComponent.B && MiniAppDataUtils.LIZIZ(miniAppCardComponent.a.getAweme())) {
                miniAppCardComponent.a.LJIIIIZZ(2, null).post(new Runnable() { // from class: X.0tao
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup viewGroup = miniAppCardComponent.A;
                        C2128408Fj.LIZIZ(viewGroup, 150L, 1.0f, 0.0f);
                        TimonTransmit.android_view_View_postDelayed(viewGroup, new ARunnableS369S0100000_33(viewGroup, 8), 150L);
                        Handler handlerLJIIIIZZ = miniAppCardComponent.a.LJIIIIZZ(2, null);
                        final MiniAppCardComponent miniAppCardComponent2 = miniAppCardComponent;
                        handlerLJIIIIZZ.postDelayed(new Runnable() { // from class: X.19AB
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i;
                                String aid;
                                String str;
                                int iLJ;
                                FragmentActivity activity;
                                MicroAppVideoCardView microAppVideoCardView = miniAppCardComponent2.C;
                                if (microAppVideoCardView != null && !microAppVideoCardView.b) {
                                    microAppVideoCardView.setVisibility(0);
                                }
                                MiniAppCardComponent miniAppCardComponent3 = miniAppCardComponent2;
                                MicroAppVideoCardView microAppVideoCardView2 = miniAppCardComponent3.C;
                                if (microAppVideoCardView2 != null) {
                                    Context context = miniAppCardComponent3.a.getContext();
                                    ViewGroup.LayoutParams layoutParams = microAppVideoCardView2.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    int i2 = C14HE.LJIIL;
                                    FragmentActivity activity2 = null;
                                    if (C920003bv.LIZ.LJIIIIZZ) {
                                        Fragment fragment = miniAppCardComponent3.a.getFragment();
                                        if (fragment != null) {
                                            activity = fragment.getActivity();
                                        } else {
                                            activity = null;
                                        }
                                        iLJ = C14HE.LJ(activity);
                                    } else {
                                        iLJ = 0;
                                    }
                                    int iLIZ = C1102804Cx.LIZ(context, miniAppCardComponent3.E) - iLJ;
                                    if (C14HE.LJIILIIL) {
                                        Fragment fragment2 = miniAppCardComponent3.a.getFragment();
                                        if (fragment2 != null) {
                                            activity2 = fragment2.getActivity();
                                        }
                                        iLIZ += C14HE.LJII(activity2);
                                    }
                                    marginLayoutParams.bottomMargin = iLIZ;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(microAppVideoCardView2, marginLayoutParams);
                                }
                                MicroAppVideoCardView microAppVideoCardView3 = miniAppCardComponent2.C;
                                if (microAppVideoCardView3 != null) {
                                    microAppVideoCardView3.a = true;
                                    if (!microAppVideoCardView3.b) {
                                        microAppVideoCardView3.setVisibility(0);
                                    }
                                    CardAnimationUtils.LIZ(-(microAppVideoCardView3.getWidth() + ((ViewGroup.MarginLayoutParams) microAppVideoCardView3.getLayoutParams()).leftMargin), 0.0f, microAppVideoCardView3);
                                    microAppVideoCardView3.animate().alpha(1.0f).withStartAction(new ARunnableS380S0100000_44(microAppVideoCardView3, 84)).setDuration(200L).withEndAction(new ARunnableS380S0100000_44(microAppVideoCardView3, 84)).start();
                                }
                                MicroAppVideoCardView microAppVideoCardView4 = miniAppCardComponent2.C;
                                if (microAppVideoCardView4 != null) {
                                    Aweme aweme = microAppVideoCardView4.i.getAweme();
                                    IMiniAppService service = MiniAppServiceProxy.inst().getService();
                                    String strLIZ = MiniAppDataUtils.LIZ(aweme);
                                    String appId = BdpApiUtils.getAppId(strLIZ);
                                    if (BdpApiUtils.isMicroAppSchema(strLIZ)) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    service.preloadMiniApp(appId, i);
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("mp_id", BdpApiUtils.getAppId(strLIZ));
                                    if (aweme != null) {
                                        aid = aweme.getAid();
                                    } else {
                                        aid = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                                    eventMapBuilderNewBuilder.appendParam("position", "transform_card");
                                    eventMapBuilderNewBuilder.appendParam("enter_from", microAppVideoCardView4.i.getEventType());
                                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, com.ss.android.ugc.aweme.miniapp_api.model.Scene.FEED_DETAIL);
                                    if (BdpApiUtils.isMicroGameSchema(strLIZ)) {
                                        str = "micro_game";
                                    } else {
                                        str = "micro_app";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView", "com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView", "mobShow", "()V", "0");
                                }
                                miniAppCardComponent2.B = true;
                            }
                        }, 180L);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        String aid;
        String aid2;
        InterfaceC1652660t01 interfaceC1652660t01LJIIZILJ;
        BaseListFragmentPanel baseListFragmentPanel;
        AggregatedListHolderExtend aggregatedListHolderExtend;
        InterfaceC1654910t3e interfaceC1654910t3eLJIL;
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        Aweme wrappedOriginalAweme;
        BaseListFragmentPanel baseListFragmentPanel2;
        String aid3;
        Aweme aweme = (Aweme) obj2;
        IFeedViewHolder currentViewHolder = null;
        if (((Boolean) obj).booleanValue()) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = ((FeedStoryComponent) aLambdaS970S0100000_33.l0).a;
            if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel2 = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
                if (aweme != null) {
                    aid3 = aweme.getAid();
                } else {
                    aid3 = null;
                }
                baseListFragmentPanel2.onItemDeleteSuccess(aid3, null);
            }
        } else {
            IFeedViewHolder currentViewHolderP = ((FeedStoryComponent) aLambdaS970S0100000_33.l0).a.getCurrentViewHolderP();
            if (C21621719cq.LJJ(currentViewHolderP)) {
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (currentViewHolderP != null && (wrappedOriginalAweme = currentViewHolderP.getWrappedOriginalAweme()) != null) {
                    aid2 = wrappedOriginalAweme.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.equals(aid, aid2)) {
                    if (currentViewHolderP != null) {
                        currentViewHolderP.bind(aweme, ((FeedStoryComponent) aLambdaS970S0100000_33.l0).a.feedViewPagerContext().LJIIIIZZ());
                    }
                    if ((currentViewHolderP instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolderP) != null) {
                        interfaceC1652660t01LJIIZILJ = baseFeedVideoViewHolder.LJIIZILJ(AggregatedListHolderExtend.class);
                    } else {
                        interfaceC1652660t01LJIIZILJ = null;
                    }
                    if ((interfaceC1652660t01LJIIZILJ instanceof AggregatedListHolderExtend) && (aggregatedListHolderExtend = (AggregatedListHolderExtend) interfaceC1652660t01LJIIZILJ) != null && (interfaceC1654910t3eLJIL = aggregatedListHolderExtend.LJIL()) != null) {
                        currentViewHolder = interfaceC1654910t3eLJIL.getCurrentViewHolder();
                    }
                    if ((currentViewHolder instanceof IFeedViewHolder) && currentViewHolder != null && !((FeedStoryComponent) aLambdaS970S0100000_33.l0).a.feedPlayerContext().LIZ.LJIILJJIL(currentViewHolder)) {
                        InterfaceC1659530tB6 interfaceC1659530tB62 = ((FeedStoryComponent) aLambdaS970S0100000_33.l0).a;
                        if ((interfaceC1659530tB62 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB62) != null) {
                            baseListFragmentPanel.pauseCurrentPlayerWithListener();
                        }
                        ((FeedStoryComponent) aLambdaS970S0100000_33.l0).a.feedPlayerContext().LJJIJL(currentViewHolder.getOriginalAweme(), true, currentViewHolderP);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        C09EG landscapeParams = (C09EG) obj;
        final Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LandscapeInnerFlowDataSource landscapeInnerFlowDataSource = new LandscapeInnerFlowDataSource(aweme);
        List<? extends Aweme> list = InnerCacheManager.LIZ;
        landscapeInnerFlowDataSource.LIZ = new LandscapeListData(false, false, 0, InnerCacheManager.LJ(CacheType.Horizontal, aweme), 24);
        landscapeParams.getClass();
        landscapeParams.LIZLLL = landscapeInnerFlowDataSource;
        FragmentBundleDataDelegateKt.put(landscapeParams.LJII, "enter_from", "homepage_mediumvideo_landscape_mode");
        if (((InterfaceC1687060ttV) ((LandscapePresenter) aLambdaS970S0100000_33.l0).a.getValue()).LIZ()) {
            FragmentBundleDataDelegateKt.put(landscapeParams.LJII, "forceLandscape", Boolean.FALSE);
        }
        Map<String, String> mapLJFF = MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) mapLJFF;
        linkedHashMap.put("from_data_type", linkedHashMap2.get("data_type"));
        linkedHashMap.put("from_id", linkedHashMap2.get("id"));
        landscapeParams.LJII.putString("tracker_params", FormatExtensionKtKt.toJSONString(linkedHashMap));
        landscapeParams.LJ = new InterfaceC2373109Bm() { // from class: X.0uG3
            @Override // X.InterfaceC2373109Bm
            public final void LIZ(QLoadingType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.InterfaceC2373109Bm
            public final void LIZLLL(QLoadingType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2373109Bm
            public final List<C0YX2> LIZJ(QDataChangeType type, List<? extends C0YX2> newList, List<? extends C0YX2> oldList) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(newList, "newList");
                Intrinsics.checkNotNullParameter(oldList, "oldList");
                return newList;
            }

            @Override // X.InterfaceC2373109Bm
            public final void LIZIZ(LandscapeFeedItem from, LandscapeFeedItem to, Bundle extra) throws NumberFormatException {
                String aid;
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                Intrinsics.checkNotNullParameter(extra, "extra");
                Aweme landscapeAweme = to.getLandscapeAweme();
                if (landscapeAweme != null) {
                    List<? extends Aweme> list2 = InnerCacheManager.LIZ;
                    InnerCacheManager.LIZJ(CacheType.Horizontal, landscapeAweme);
                }
                float f = extra.getFloat("video_progress");
                Aweme landscapeAweme2 = from.getLandscapeAweme();
                String aid2 = null;
                if (landscapeAweme2 != null) {
                    aid = landscapeAweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, aweme.getAid())) {
                    CoroutineScope coroutineScope = RecommendByPlayProgressStrategy.LIZ;
                    Aweme landscapeAweme3 = from.getLandscapeAweme();
                    if (landscapeAweme3 != null) {
                        aid2 = landscapeAweme3.getAid();
                    }
                    RecommendByPlayProgressStrategy.LIZLLL(f / 100.0f, aid2);
                    return;
                }
                CoroutineScope coroutineScope2 = RecommendByPlayProgressStrategy.LIZ;
                Aweme landscapeAweme4 = from.getLandscapeAweme();
                if (landscapeAweme4 != null) {
                    aid2 = landscapeAweme4.getAid();
                }
                RecommendByPlayProgressStrategy.LIZJ(f / 100.0f, aid2);
            }
        };
        LandscapePresenter landscapePresenter = (LandscapePresenter) aLambdaS970S0100000_33.l0;
        landscapePresenter.getClass();
        landscapeParams.LJII.putString("landscape_enter_type", "click");
        landscapeParams.LJII.putString("landscape_source_page", "homepage_mediumvideo");
        landscapeParams.LJII.putString("ancestor_page", "homepage_mediumvideo");
        Bundle bundle = landscapeParams.LJII;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        bundle.putString("entrance_aweme_id", aid);
        landscapeParams.LJII.putInt("show_order", landscapePresenter.getCardContext().LJFF());
        if (((Boolean) HorizontalInnerFlowLoadMore.LIZ.getValue()).booleanValue()) {
            landscapeParams.LJII.putBoolean("can_scroll", true);
        }
        landscapeParams.LJII.putInt("landscape_play_mode", 0);
        return landscapeParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS970S0100000_33 aLambdaS970S0100000_33, Object obj, Object obj2) {
        String aid;
        final FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        boolean zAreEqual;
        boolean z;
        Aweme aweme;
        String str;
        String logExtra;
        Long creativeId;
        String string;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Fragment fragmentP;
        FragmentManager childFragmentManager;
        FeedParam feedParamP;
        Aweme aweme2;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        Object objCreateFailure;
        JSONObject jSONObject;
        boolean zAreEqual2;
        String str2;
        boolean zAreEqual3;
        String str3;
        Aweme aweme3;
        final VideoItemParams videoItemParams = (VideoItemParams) obj;
        final AlienCardTemplateInteractionView alienCardTemplateInteractionView = (AlienCardTemplateInteractionView) obj2;
        Aweme aweme4 = null;
        eventType = null;
        String eventType = null;
        if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(aid);
        if (c1676200tbzLJIILL != null) {
            feedDirectPlayCardInfo = c1676200tbzLJIILL.LIZJ;
        } else {
            feedDirectPlayCardInfo = null;
        }
        boolean z2 = false;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) != null) {
            try {
                String str4 = feedCardEventTrackInfo.businessInfo;
                if (str4 != null) {
                    jSONObject = new JSONObject(str4);
                } else {
                    jSONObject = new JSONObject();
                }
                if (feedDirectPlayCardInfo != null) {
                    zAreEqual2 = Intrinsics.areEqual(feedDirectPlayCardInfo.isSubscribed(), Boolean.TRUE);
                } else {
                    zAreEqual2 = false;
                }
                if (!zAreEqual2) {
                    str2 = "discover_card";
                } else {
                    str2 = "subscribe_card";
                }
                jSONObject.put("main_card_type", str2);
                if (feedDirectPlayCardInfo != null) {
                    zAreEqual3 = Intrinsics.areEqual(feedDirectPlayCardInfo.isSubscribed(), Boolean.TRUE);
                } else {
                    zAreEqual3 = false;
                }
                if (zAreEqual3) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                jSONObject.put("main_is_subscribed", str3);
                feedCardEventTrackInfo.businessInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$11", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        if (feedDirectPlayCardInfo != null) {
            zAreEqual = Intrinsics.areEqual(feedDirectPlayCardInfo.isSubscribed(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        boolean z3 = true;
        if (zAreEqual) {
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null && (childFragmentManager = fragmentP.getChildFragmentManager()) != null) {
                AlienCardUnsubscribePanelBuilder alienCardUnsubscribePanelBuilder = new AlienCardUnsubscribePanelBuilder(videoItemParams.getAweme(), videoItemParams.getEventType());
                alienCardUnsubscribePanelBuilder.LIZJ = "是否取消「游戏进度提醒」的订阅";
                alienCardUnsubscribePanelBuilder.LIZLLL = new Function2<View, DialogFragment, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$11$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(View view, DialogFragment dialogFragment) {
                        int iIntValue;
                        Intrinsics.checkNotNullParameter(view, "<unused var>");
                        Intrinsics.checkNotNullParameter(dialogFragment, "<unused var>");
                        final String appId = feedDirectPlayCardInfo.getAppId();
                        if (appId != null) {
                            final AlienCardTemplateInteractionView alienCardTemplateInteractionView2 = alienCardTemplateInteractionView;
                            final FeedDirectPlayCardInfo feedDirectPlayCardInfo2 = feedDirectPlayCardInfo;
                            final VideoItemParams videoItemParams2 = videoItemParams;
                            C1676390tcI c1676390tcILJIILJJIL = C1676310tcA.LJIILJJIL(appId);
                            if (c1676390tcILJIILJJIL != null) {
                                final Function2<Integer, String, Unit> function2 = new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$11$2$1$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str5) {
                                        final int iIntValue2 = num.intValue();
                                        final String msg = str5;
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        final AlienCardTemplateInteractionView alienCardTemplateInteractionView3 = alienCardTemplateInteractionView2;
                                        final FeedDirectPlayCardInfo feedDirectPlayCardInfo3 = feedDirectPlayCardInfo2;
                                        final VideoItemParams videoItemParams3 = videoItemParams2;
                                        final String str6 = appId;
                                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tat
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String eventType2;
                                                InterfaceC1659530tB6 interfaceC1659530tB62;
                                                Context contextP;
                                                FeedParam feedParamP2;
                                                if (iIntValue2 == 0) {
                                                    AlienCardTemplateInteractionView alienCardTemplateInteractionView4 = alienCardTemplateInteractionView3;
                                                    if (alienCardTemplateInteractionView4 != null) {
                                                        alienCardTemplateInteractionView4.setText(FeedDirectPlayGameUiConfigSettings.LIZ().LJJIFFI());
                                                    }
                                                    feedDirectPlayCardInfo3.setSubscribed(Boolean.FALSE);
                                                    Aweme aweme5 = videoItemParams3.getAweme();
                                                    InterfaceC1659530tB6 interfaceC1659530tB63 = videoItemParams3.mFeedContext;
                                                    Aweme aweme6 = null;
                                                    if (interfaceC1659530tB63 != null && (feedParamP2 = interfaceC1659530tB63.getFeedParamP()) != null) {
                                                        eventType2 = feedParamP2.getEventType();
                                                    } else {
                                                        eventType2 = null;
                                                    }
                                                    C1675190taM.LJIIJJI(aweme5, eventType2, "main_cancel_subscribe_success");
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("unSubscribeGame: ");
                                                    sb.append(str6);
                                                    String strRelease = StringBuilderCache.release(sb);
                                                    VideoItemParams videoItemParams4 = videoItemParams3;
                                                    if (videoItemParams4 != null) {
                                                        aweme6 = videoItemParams4.getAweme();
                                                    }
                                                    C1676310tcA.LJIIZILJ(aweme6, strRelease);
                                                    VideoItemParams videoItemParams5 = videoItemParams3;
                                                    if (videoItemParams5 != null && (interfaceC1659530tB62 = videoItemParams5.mFeedContext) != null && (contextP = interfaceC1659530tB62.getContextP()) != null) {
                                                        DuxToast.showText(contextP, msg);
                                                    }
                                                }
                                            }
                                        });
                                        return Unit.INSTANCE;
                                    }
                                };
                                IBdpAppInstance iBdpAppInstance = c1676390tcILJIILJJIL.LIZIZ;
                                if (iBdpAppInstance != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("subscribe", false);
                                    Integer gameScene = c1676390tcILJIILJJIL.LJIIJJI.getGameScene();
                                    if (gameScene != null) {
                                        iIntValue = gameScene.intValue();
                                    } else {
                                        iIntValue = 1;
                                    }
                                    bundle.putInt("game_scene", iIntValue);
                                    bundle.putStringArrayList("content_ids", c1676390tcILJIILJJIL.LJIIJJI.getContentList());
                                    iBdpAppInstance.executeCommandAsync("command_subscribe_direct_play", bundle, new BdpResultListener() { // from class: X.08Dn
                                        @Override // com.bytedance.bdp.bdpbase.core.BdpResultListener
                                        public final void onResult(int i, String str5, Object obj3) {
                                            Function2<Integer, String, Unit> function22 = function2;
                                            Integer numValueOf = Integer.valueOf(i);
                                            Intrinsics.checkNotNull(str5);
                                            function22.invoke(numValueOf, str5);
                                        }
                                    });
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                ViewOnClickListenerC1206704h4 listener = new View.OnClickListener() { // from class: X.04h4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1206704h4.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1206704h4 viewOnClickListenerC1206704h4, View view) {
                        String simpleName;
                        viewOnClickListenerC1206704h4.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1206704h4.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$11$2$1$2", "com_ss_android_ugc_aweme_minigame_impl_merge_feed_directplay_FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$11$2$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(listener, "listener");
                alienCardUnsubscribePanelBuilder.LJ = new ACListenerS18S0200000_4(alienCardUnsubscribePanelBuilder, listener, 134);
                alienCardUnsubscribePanelBuilder.LIZ().show(childFragmentManager, "FeedDirectPlayCardTemplateHolderFactory");
                Aweme aweme5 = videoItemParams.getAweme();
                InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB62 != null && (feedParamP = interfaceC1659530tB62.getFeedParamP()) != null) {
                    eventType = feedParamP.getEventType();
                }
                C1675190taM.LJIIJJI(aweme5, eventType, "main_cancel_subscribe");
            }
            z2 = true;
        } else {
            ((FeedDirectPlayCardTemplateHolderFactory) aLambdaS970S0100000_33.l0).getClass();
            if (videoItemParams != null) {
                aweme4 = videoItemParams.getAweme();
            }
            if (aweme4 != null && aweme4.isAd()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1676200tbz c1676200tbzLJIILL2 = C1676310tcA.LJIILL(aweme4.getAid());
                if (c1676200tbzLJIILL2 == null || !c1676200tbzLJIILL2.LIZIZ()) {
                    z3 = false;
                }
                if (z3) {
                    str = "background_ad";
                } else {
                    str = "draw_ad";
                }
                HashMap map = new HashMap();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
                if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null && (string = creativeId.toString()) != null) {
                    map.put("creative_id", string);
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4);
                if (awemeRawAdLIZIZ2 != null && (logExtra = awemeRawAdLIZIZ2.getLogExtra()) != null) {
                    map.put("log_extra", logExtra);
                }
                map.put("dislike_list", "[{\"dislike_id\":\"4:3\",\"dislike_name\":\"不感兴趣\"}]");
                map.put("tag", str);
                map.put("label", "dislike");
                map.put("event", "dislike");
                FeedDislikeApi.LIZ.getClass();
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://ad.zijieapi.com").create(FeedDislikeApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                ((FeedDislikeApi) objCreate).adDislikeAweme(0, map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(new ALambdaS917S0100000_33(aweme4, 376), 16), new AConsumerS89S0100000_1(new ALambdaS904S0100000_20(aweme4, 256), 16));
            }
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                C1676310tcA.LJFF(DeleteCardType.NO_INTERESTED, aweme, videoItemParams.mFeedContext, null, null, null, 56);
            }
        }
        return Boolean.valueOf(z2);
    }
}
