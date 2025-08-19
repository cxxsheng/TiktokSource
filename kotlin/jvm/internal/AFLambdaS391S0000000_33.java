package kotlin.jvm.internal;

import X.AbstractC1630430sQA;
import X.AbstractC1663820tI1;
import X.AbstractC1680730tjI;
import X.AbstractC1680750tjK;
import X.C03B7;
import X.C0I92;
import X.C0XNL;
import X.C0ZRB;
import X.C1079290e5E;
import X.C1135460fXp;
import X.C1170670gSc;
import X.C1218010hgy;
import X.C1224800hrv;
import X.C1230240i0h;
import X.C1653710t1i;
import X.C1656880t6p;
import X.C1658250t92;
import X.C1660850tDE;
import X.C1663150tGw;
import X.C1663590tHe;
import X.C1663740tHt;
import X.C1663750tHu;
import X.C1668470tPW;
import X.C1673270tXG;
import X.C1673460tXZ;
import X.C1673470tXa;
import X.C1673480tXb;
import X.C1673570tXk;
import X.C1673710tXy;
import X.C1673730tY0;
import X.C1676090tbo;
import X.C1676200tbz;
import X.C1676310tcA;
import X.C1678740tg5;
import X.C1678750tg6;
import X.C1678930tgO;
import X.C1680550tj0;
import X.C1680630tj8;
import X.C1680890tjY;
import X.C1680990tji;
import X.C1682500tm9;
import X.C1682790tmc;
import X.C1683830toI;
import X.C1683860toL;
import X.C1683920toR;
import X.C1683940toT;
import X.C1683950toU;
import X.C1683980toX;
import X.C1686040trr;
import X.C1689530txU;
import X.C1689580txZ;
import X.C1689850ty0;
import X.C1690690tzM;
import X.C1697460uAH;
import X.C1697470uAI;
import X.C1697810uAq;
import X.C1698890uCa;
import X.C1700300uEr;
import X.C1700730uFY;
import X.C1702050uHg;
import X.C19343610fH;
import X.C195J;
import X.C21629519e6;
import X.C2247371Cqy;
import X.C2266291DgO;
import X.C2286851EWi;
import X.C569080MDn;
import X.C786302vS;
import X.C938403et;
import X.C951690alQ;
import X.InterfaceC1067450dm8;
import X.InterfaceC1652860t0L;
import X.InterfaceC1655650t4q;
import X.InterfaceC1659530tB6;
import X.InterfaceC1660690tCy;
import X.InterfaceC1661380tE5;
import X.InterfaceC1680580tj3;
import X.InterfaceC1685040tqF;
import X.InterfaceC1685910tre;
import X.InterfaceC1690430tyw;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardClickEvent;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.SubscribeStatus;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.view.DirectPlayCGCardPagerView;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.viewmodel.DirectPlayCGCardViewModel;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.adapter.HorizonProviderConfig;
import com.bytedance.android.horizon.adapter.IHorizonProvider;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.horizon.feed.player.NormalPhotosListPlayer;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterVideoCoverConfigSettings;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesDetailAutoPlayOptAB;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.PageMutePresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.slides.utils.PhotoUrlSelector;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.VerifyStyleParams;
import com.ss.android.ugc.aweme.aggregation.api.StoryFeedResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserPagerViewV2;
import com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentAudioViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentLivePhotoViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPagePhotosViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPageVideoViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentTutorialViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root.MomentAudioRootModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root.MomentPageLivePhotoRootModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root.MomentPagePhotosRootModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root.MomentPageVideoRootModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root.MomentTutorialRootModule;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.detail.ui.DetailFeedImageViewHolder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixState;
import com.ss.android.ugc.aweme.feed.adapter.ForwardFeedVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationResponse;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareReversionVideoViewHolder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSurfaceViewExperiment;
import com.ss.android.ugc.aweme.horizon.holder.FeedHorizonHolderExt;
import com.ss.android.ugc.aweme.horizon.holder.FeedHorizonHolderExtKt;
import com.ss.android.ugc.aweme.horizon.holder.FeedHorizonPresenterHolderExt;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.hubble.feed.utils.C2MiddlePageRounterKt;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardSingleUserPagerView;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.IMGreetCardComponent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameUiConfigSettings;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku.PlayableCardDanmakuModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardSeekbarPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.abtest.PlayableVideoNewArchSurfaceViewExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.seekbar.PlayableCardSeekbarModuleV2;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.payment.util.EntertainmentLabelType;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import com.ss.android.ugc.aweme.playlet.model.SeriesPopupStruct;
import com.ss.android.ugc.aweme.playlet.preload.SeriesDataPrefetchManager;
import com.ss.android.ugc.aweme.playlet.setting.PlayletAdDuplicateExperiment;
import com.ss.android.ugc.aweme.playlet.setting.PlayletEnterPagePreloadExpV2;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import com.ss.ugc.aweme.FeedCardActionButtonInfo;
import com.ss.ugc.aweme.FeedCardLynxConfig;
import com.ss.ugc.aweme.FeedCardSubscribeConfig;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.SeriesContentStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class AFLambdaS391S0000000_33 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(252);
    public final int $t;

    public static AFLambdaS391S0000000_33 get$arr$(int i) {
        AFLambdaS391S0000000_33 aFLambdaS391S0000000_33 = (AFLambdaS391S0000000_33) arr$.get(i);
        if (aFLambdaS391S0000000_33 != null) {
            return aFLambdaS391S0000000_33;
        }
        arr$.compareAndSet(i, null, new AFLambdaS391S0000000_33(i));
        return (AFLambdaS391S0000000_33) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS391S0000000_33(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return "继续游戏";
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return "行动按钮";
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return "不感兴趣";
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return new C1673270tXG((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return new C1673470tXa(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1661380tE5 it = (InterfaceC1661380tE5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1700300uEr getOnCommentTransYStartListener = (C1700300uEr) obj;
        Intrinsics.checkNotNullParameter(getOnCommentTransYStartListener, "$this$getOnCommentTransYStartListener");
        getOnCommentTransYStartListener.LJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromAweme = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromAweme, "$this$getAccountVerifyInfoFromAweme");
        getAccountVerifyInfoFromAweme.setNeedCircleBg(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromUser = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromUser, "$this$getAccountVerifyInfoFromUser");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        DClientConfig it = (DClientConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1689850ty0(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        DClientConfig it = (DClientConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1689850ty0(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonPagerAdapter.Holder it = (HorizonPagerAdapter.Holder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "image";
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1700300uEr getOnCommentTransYStartListener = (C1700300uEr) obj;
        Intrinsics.checkNotNullParameter(getOnCommentTransYStartListener, "$this$getOnCommentTransYStartListener");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        coverParams.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromUser = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromUser, "$this$getAccountVerifyInfoFromUser");
        getAccountVerifyInfoFromUser.setNeedCircleBg(true);
        getAccountVerifyInfoFromUser.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FeedShareReversionVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromCertInfo = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromCertInfo, "$this$getAccountVerifyInfoFromCertInfo");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1700300uEr getOnCommentTransYStartListener = (C1700300uEr) obj;
        Intrinsics.checkNotNullParameter(getOnCommentTransYStartListener, "$this$getOnCommentTransYStartListener");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZJ = SlidesSurfaceViewExperiment.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZJ = SlidesSurfaceViewExperiment.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonPagerAdapter.Holder it = (HorizonPagerAdapter.Holder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return UGCMonitor.TYPE_VIDEO;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZJ = SlidesSurfaceViewExperiment.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onConfigChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.reset();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        IHorizonViewPresenter it = (IHorizonViewPresenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.unbind();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        LruCache<String, String> lruCache = HorizonPhotoUrlSelector.LIZ;
        HorizonPhotoUrlSelector.LIZ.evictAll();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonParams params = (HorizonParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new C1660850tDE(params);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FeedIMGreetCardSingleUserPagerView(it, "homepage_hot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        coverParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683950toU volumeBrightnessParams = (C1683950toU) obj;
        Intrinsics.checkNotNullParameter(volumeBrightnessParams, "$this$volumeBrightnessParams");
        volumeBrightnessParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        AbstractC1663820tI1 receiver = (AbstractC1663820tI1) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Boolean.valueOf(receiver instanceof C1663750tHu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        AbstractC1663820tI1 receiver = (AbstractC1663820tI1) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Boolean.valueOf(receiver instanceof C1663740tHt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        generalConfig.LIZIZ = R.id.c6f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        coverParams.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        AbstractC1663820tI1 receiver = (AbstractC1663820tI1) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Boolean.valueOf(receiver instanceof C1663750tHu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        MLChannelPlayableCardModel appendIfFieldDiff = (MLChannelPlayableCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return Boolean.valueOf(appendIfFieldDiff.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        MLChannelPlayableCardModel appendIfFieldDiff = (MLChannelPlayableCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return Boolean.valueOf(appendIfFieldDiff.d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        MLChannelStaticCardModel appendIfFieldDiff = (MLChannelStaticCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return Integer.valueOf(appendIfFieldDiff.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        MLChannelStaticCardModel appendIfFieldDiff = (MLChannelStaticCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return Boolean.valueOf(appendIfFieldDiff.c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        MLChannelStaticCardModel appendIfFieldDiff = (MLChannelStaticCardModel) obj;
        Intrinsics.checkNotNullParameter(appendIfFieldDiff, "$this$appendIfFieldDiff");
        return Boolean.valueOf(appendIfFieldDiff.d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        generalConfig.LIZIZ = R.id.c6f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        coverParams.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        AbstractC1663820tI1 receiver = (AbstractC1663820tI1) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Boolean.valueOf(receiver instanceof C1663750tHu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLJJIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLJJIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJJJLI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLJJIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLJJIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJJJLI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        AbstractC1663820tI1 receiver = (AbstractC1663820tI1) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Boolean.valueOf(receiver instanceof C1663740tHt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        Log.i("PreloadAdUtils", "preloadAD success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        Log.i("auto_slide_inner", "preloadAD success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String str = ((SeriesContentStruct) obj).name;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        SmartImageView it = (SmartImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        SmartImageView it = (SmartImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        SmartImageView it = (SmartImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        System.currentTimeMillis();
        ALog.e("SeriesPaymentAnniexPresenter", "onFirstScreenFun");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIILIIL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIILIIL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ALog.i("SeriesPreloadRequest", "preloadDetailObservable subscribe");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ALog.i("SeriesPreloadRequest", "preloadSeriesListObservable subscribe");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ALog.i("SeriesPreloadRequest", "preloadSeriesListObservable error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromCertInfo = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromCertInfo, "$this$getAccountVerifyInfoFromCertInfo");
        getAccountVerifyInfoFromCertInfo.setNeedCircleBg(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String hashtagName;
        HashtagStruct hashtagStruct = ((TextInteractionStickerStruct) obj).hashtagInfo;
        if (hashtagStruct != null && (hashtagName = hashtagStruct.getHashtagName()) != null) {
            return hashtagName;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String userId;
        MentionStruct mentionStruct = ((TextInteractionStickerStruct) obj).mentionInfo;
        if (mentionStruct != null && (userId = mentionStruct.getUserId()) != null) {
            return userId;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InteractStickerStruct it = (InteractStickerStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getIndex());
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromUser = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromUser, "$this$getAccountVerifyInfoFromUser");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1700300uEr getOnCommentTransYStartListener = (C1700300uEr) obj;
        Intrinsics.checkNotNullParameter(getOnCommentTransYStartListener, "$this$getOnCommentTransYStartListener");
        getOnCommentTransYStartListener.LJFF = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1700300uEr getOnCommentTransYStartListener = (C1700300uEr) obj;
        Intrinsics.checkNotNullParameter(getOnCommentTransYStartListener, "$this$getOnCommentTransYStartListener");
        getOnCommentTransYStartListener.LJFF = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        coverParams.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromCertInfo = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromCertInfo, "$this$getAccountVerifyInfoFromCertInfo");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromUser = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromUser, "$this$getAccountVerifyInfoFromUser");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonParams it = (HorizonParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new NormalPhotosListPlayer((CommonHorizonParams) it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        PageMutePresenter.j = Boolean.valueOf(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1668470tPW.LIZ = Boolean.valueOf(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ConstraintLayout.LayoutParams updateConstraint = (ConstraintLayout.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateConstraint, "$this$updateConstraint");
        updateConstraint.topToTop = 0;
        updateConstraint.bottomToBottom = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        ConstraintLayout.LayoutParams updateConstraint = (ConstraintLayout.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateConstraint, "$this$updateConstraint");
        updateConstraint.topToTop = 0;
        updateConstraint.bottomToBottom = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Intrinsics.checkNotNullParameter((ArrayList) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        PhotoUrlSelector.LIZ.evictAll();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1655650t4q it = (InterfaceC1655650t4q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.bind();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1655650t4q it = (InterfaceC1655650t4q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1655650t4q it = (InterfaceC1655650t4q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDestroyView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1655650t4q it = (InterfaceC1655650t4q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.unbind();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        coverParams.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DirectPlayCGCardPagerView(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        coverParams.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        coverParams.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromUser = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromUser, "$this$getAccountVerifyInfoFromUser");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromUser = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromUser, "$this$getAccountVerifyInfoFromUser");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        renderParams.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Integer num = (Integer) obj;
        Intrinsics.checkNotNull(num);
        return new C1673480tXb(num.intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Integer num = (Integer) obj;
        Intrinsics.checkNotNull(num);
        return new C1673710tXy(num.intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Integer num = (Integer) obj;
        Intrinsics.checkNotNull(num);
        return new C1673460tXZ(num.intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        return new C1673570tXk(bool.booleanValue(), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        return new C1673570tXk(bool.booleanValue(), 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNull(pair);
        return new C1673730tY0(pair);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        return new C1673570tXk(bool.booleanValue(), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        return new C1673570tXk(bool.booleanValue(), 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DetailFeedImageViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VerifyStyleParams getAccountVerifyInfoFromCertInfo = (VerifyStyleParams) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromCertInfo, "$this$getAccountVerifyInfoFromCertInfo");
        getAccountVerifyInfoFromCertInfo.setNeedCircleBg(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        final ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MediaMixBaseViewHolder(it) { // from class: X.0uCa
            @Override // com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "parent");
            }

            @Override // com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(Object item) throws Resources.NotFoundException {
                String string;
                Intrinsics.checkNotNullParameter(item, "item");
                if (item instanceof SeriesStructV2) {
                    final SeriesStructV2 seriesStructV2 = (SeriesStructV2) item;
                    FrescoHelper.LJIIJJI(seriesStructV2.coverUrl, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover));
                    String str = seriesStructV2.seriesName;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    i2(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0857a2), str);
                    SeriesStatsStruct seriesStatsStruct = seriesStructV2.stats;
                    if (seriesStatsStruct == null) {
                        string = "";
                    } else {
                        string = this.itemView.getResources().getString(R.string.__res_0x7f115789, C1HGI.LIZ(seriesStatsStruct.playVv), C1HGI.LIZ(seriesStatsStruct.updatedToEpisode));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    j2(string);
                    k2(0L);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fdv);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rfi);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rf__res_0x7f0a7396);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    if (seriesStructV2.enableUseNewEntData) {
                        IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
                        seriesStructV2.author.getUid();
                        iMixPaymentTagServiceLIZIZ.LJFF(duxTextView, seriesStructV2);
                    } else {
                        C1698990uCk.LIZIZ().LJ(duxTextView, seriesStructV2.chargeInfo, seriesStructV2.author.getUid(), true);
                    }
                    if (seriesStructV2.preAccessData != null && !AccountProxyService.get().userService().isMe(seriesStructV2.author.getUid())) {
                        C1693110u3G c1693110u3G = C1693110u3G.LIZIZ;
                        EntertainmentItemLabel entertainmentItemLabel = new EntertainmentItemLabel();
                        entertainmentItemLabel.type = EntertainmentLabelType.SERIES_PLAY_AHEAD_COVER_LABEL_NOT_UNLOCKED.getValue();
                        entertainmentItemLabel.text = this.itemView.getContext().getString(R.string.__res_0x7f111b90);
                        c1693110u3G.LIZIZ(duxTextView, entertainmentItemLabel, true);
                    }
                    Lazy lazy = ProfileDarkBgExp.LIZ;
                    ProfileDarkBgExp.LIZJ(this.itemView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.favorites.viewholder.MediaNewMixViewHolder$bindNewMix$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, MediaNewMixViewHolder$bindNewMix$2.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(MediaNewMixViewHolder$bindNewMix$2 mediaNewMixViewHolder$bindNewMix$2, View view) {
                            String simpleName;
                            C1698890uCa c1698890uCa = mediaNewMixViewHolder$bindNewMix$2.a;
                            c1698890uCa.withState((JediViewModel) c1698890uCa.b.getValue(), new ALambdaS506S0200000_33(mediaNewMixViewHolder$bindNewMix$2.a, seriesStructV2, 17));
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(mediaNewMixViewHolder$bindNewMix$2.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediaNewMixViewHolder$bindNewMix$2", "com_ss_android_ugc_aweme_favorites_viewholder_MediaNewMixViewHolder$bindNewMix$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = (MediaMixAndNewMixListViewModel) this.b.getValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strValueOf = String.valueOf(seriesStructV2.contentSubType);
                    if (strValueOf != null) {
                        str2 = strValueOf;
                    }
                    linkedHashMap.put("ce_content_subtype", str2);
                    mediaMixAndNewMixListViewModel.bl1(seriesStructV2, linkedHashMap);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        MediaMixState it = (MediaMixState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEnterFrom();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ForwardFeedVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedCardActionButtonInfo feedCardActionButtonInfo;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) != null && (feedCardActionButtonInfo = feedCardLynxConfig.actionButton) != null) {
            return feedCardActionButtonInfo.text;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardSubscribeConfig feedCardSubscribeConfig;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardSubscribeConfig = feedCardTemplateInfo.subscribeCardConfig) != null && feedCardSubscribeConfig.isUserSubscribed) {
            return "取消订阅";
        }
        return "不感兴趣";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonPagerAdapter.Holder holder = (HorizonPagerAdapter.Holder) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC1660690tCy) {
            ((InterfaceC1660690tCy) holder).onViewHolderSelected(holder.f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Object holder = (HorizonPagerAdapter.Holder) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC1660690tCy) {
            ((InterfaceC1660690tCy) holder).onViewHolderUnSelected();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        SubtitleAndTranslationResponse subtitleAndTranslationResponse = (SubtitleAndTranslationResponse) obj;
        if (subtitleAndTranslationResponse.getStatusCode() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change language failed: ");
            sb.append(subtitleAndTranslationResponse.getStatusMsg());
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689580txZ innerDefaultConfig = (C1689580txZ) obj;
        Intrinsics.checkNotNullParameter(innerDefaultConfig, "$this$innerDefaultConfig");
        innerDefaultConfig.LIZ = false;
        innerDefaultConfig.LIZIZ = false;
        innerDefaultConfig.LIZJ = false;
        innerDefaultConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689530txU replaceProvider = (C1689530txU) obj;
        Intrinsics.checkNotNullParameter(replaceProvider, "$this$replaceProvider");
        replaceProvider.LIZ = C1689850ty0.class;
        replaceProvider.LIZIZ = get$arr$(135);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689580txZ innerDefaultConfig = (C1689580txZ) obj;
        Intrinsics.checkNotNullParameter(innerDefaultConfig, "$this$innerDefaultConfig");
        innerDefaultConfig.LIZ = false;
        innerDefaultConfig.LIZIZ = false;
        innerDefaultConfig.LIZJ = false;
        innerDefaultConfig.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689530txU replaceProvider = (C1689530txU) obj;
        Intrinsics.checkNotNullParameter(replaceProvider, "$this$replaceProvider");
        replaceProvider.LIZ = C1689850ty0.class;
        replaceProvider.LIZIZ = get$arr$(138);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689580txZ innerDefaultConfig = (C1689580txZ) obj;
        Intrinsics.checkNotNullParameter(innerDefaultConfig, "$this$innerDefaultConfig");
        innerDefaultConfig.LIZ = false;
        innerDefaultConfig.LIZIZ = false;
        innerDefaultConfig.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689580txZ innerDefaultConfig = (C1689580txZ) obj;
        Intrinsics.checkNotNullParameter(innerDefaultConfig, "$this$innerDefaultConfig");
        innerDefaultConfig.LIZ = false;
        innerDefaultConfig.LIZIZ = false;
        innerDefaultConfig.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689580txZ innerDefaultConfig = (C1689580txZ) obj;
        Intrinsics.checkNotNullParameter(innerDefaultConfig, "$this$innerDefaultConfig");
        innerDefaultConfig.LIZ = false;
        innerDefaultConfig.LIZIZ = false;
        innerDefaultConfig.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689580txZ innerDefaultConfig = (C1689580txZ) obj;
        Intrinsics.checkNotNullParameter(innerDefaultConfig, "$this$innerDefaultConfig");
        innerDefaultConfig.LIZ = false;
        innerDefaultConfig.LIZIZ = false;
        innerDefaultConfig.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683980toX gestureParams = (C1683980toX) obj;
        Intrinsics.checkNotNullParameter(gestureParams, "$this$gestureParams");
        gestureParams.LIZ = true;
        gestureParams.LIZIZ = false;
        gestureParams.LJIIIIZZ = true;
        gestureParams.LJFF = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        boolean z;
        C1683860toL renderParams = (C1683860toL) obj;
        Intrinsics.checkNotNullParameter(renderParams, "$this$renderParams");
        if (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && !IPadCommonServiceDelegate.INSTANCE.LJII()) {
            z = false;
        } else {
            z = true;
        }
        renderParams.LIZLLL = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String strLJJII = FeedDirectPlayGameUiConfigSettings.LIZ().LJJII();
        if (TextUtils.isEmpty(strLJJII)) {
            return null;
        }
        return strLJJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        QLiveData<AlienCardClickEventType> qLiveData;
        FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
        if (feedDirectPlayCardViewModelLJIIL != null && (qLiveData = feedDirectPlayCardViewModelLJIIL.b) != null) {
            qLiveData.setValue(AlienCardClickEventType.COMMON_TITLE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        QLiveData<AlienCardClickEventType> qLiveData;
        FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
        if (feedDirectPlayCardViewModelLJIIL != null && (qLiveData = feedDirectPlayCardViewModelLJIIL.b) != null) {
            qLiveData.setValue(AlienCardClickEventType.COMMON_TITLE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1686040trr it = (C1686040trr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2266291DgO.LIZIZ(it.LIZ.getAid(), 40000, it.LIZ.getAwemeType(), it.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1689530txU it = (C1689530txU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Class<?> cls = it.LIZ;
        if (cls != null) {
            return cls.getSimpleName();
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        SubtitleAndTranslationResponse subtitleAndTranslationResponse = (SubtitleAndTranslationResponse) obj;
        if (subtitleAndTranslationResponse.getStatusCode() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change language failed: ");
            sb.append(subtitleAndTranslationResponse.getStatusMsg());
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Boolean intercept = (Boolean) obj;
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        return Boolean.valueOf(!intercept.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String bizInfo;
        SeriesPopupStruct popupInfo = ((PlayletTabPopupResponse) obj).getPopupInfo();
        if (popupInfo != null) {
            bizInfo = popupInfo.getBizInfo();
        } else {
            bizInfo = null;
        }
        C1678750tg6 c1678750tg6LIZLLL = C1678740tg5.LIZLLL(bizInfo);
        if (c1678750tg6LIZLLL != null) {
            C1678740tg5.LJ(c1678750tg6LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Boolean intercept = (Boolean) obj;
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        return Boolean.valueOf(!intercept.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C2286851EWi configSlidesParams = (C2286851EWi) obj;
        Intrinsics.checkNotNullParameter(configSlidesParams, "$this$configSlidesParams");
        float f = C1656880t6p.LIZ;
        if (C1656880t6p.LIZIZ) {
            configSlidesParams.LJI = C1656880t6p.LIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIILJJIL = PhotoScaleScene.COMMENT;
        getOnShowHeightChangeListener.LJII = true;
        getOnShowHeightChangeListener.LJIIIIZZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIILJJIL = PhotoScaleScene.COMMENT;
        getOnShowHeightChangeListener.LJII = true;
        getOnShowHeightChangeListener.LJIIIIZZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        configProvider.imageHolderAbility(new C1663150tGw() { // from class: X.0tFx
            @Override // X.C1663270tH8, com.bytedance.android.horizon.holder.image.ImageHolderAbility
            public final AbstractC1662360tFf LIZIZ(C1662890tGW vhContext) {
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                return new C1662380tFh(vhContext);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683940toT coverParams = (C1683940toT) obj;
        Intrinsics.checkNotNullParameter(coverParams, "$this$coverParams");
        Lazy lazy = HunterVideoCoverConfigSettings.LIZ;
        coverParams.LJFF = ((Boolean) HunterVideoCoverConfigSettings.LIZ.getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Throwable th = (Throwable) obj;
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadProfileStoryList error ");
        sb.append(th);
        c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Throwable th = (Throwable) obj;
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadProfileStoryList error ");
        sb.append(th);
        c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String aid;
        GameInfo gameInfo;
        String gameName;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        if (directPlayCloudGameInfoLIZIZ == null || (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) == null || (gameName = gameInfo.getGameName()) == null) {
            return "";
        }
        return gameName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Throwable th = (Throwable) obj;
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadProfileStoryList error ");
        sb.append(th);
        c1658250t92.log(" StoryListPlayerView", StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Throwable th = (Throwable) obj;
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadProfileStoryList error ");
        sb.append(th);
        c1658250t92.log(" StoryListPlayerView", StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String aid;
        GameInfo gameInfo;
        String feedCardDesc;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        if (directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null && (feedCardDesc = gameInfo.getFeedCardDesc()) != null) {
            return feedCardDesc;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C786302vS.LIZ()) {
            return new MateSingleUserPagerViewV2(context, "homepage_hot");
        }
        return new FeedRecommendSingleUserPagerView(context, "homepage_hot", false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setSpeed(1.0f);
        build.setLoop(false);
        build.LJIILJJIL(true);
        build.LJJIJIIJIL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0t0f] */
    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MomentTutorialViewHolder(it, new C1653710t1i(), new InterfaceC1652860t0L<MomentTutorialRootModule>() { // from class: X.0t0f
            @Override // X.InterfaceC1652860t0L
            public final Class<MomentTutorialRootModule> LIZ() {
                return MomentTutorialRootModule.class;
            }

            @Override // X.InterfaceC1652860t0L
            public final QUIModule LIZIZ(View rootView, LegacyParams legacyParam, VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(legacyParam, "legacyParam");
                return new MomentTutorialRootModule(rootView, legacyParam);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0t0i] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0t1j] */
    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MomentAudioViewHolder(it, new DefaultFeedPlayerAbilityProvider() { // from class: X.0t1j
            @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
            public final InterfaceC1653560t1T LJIILJJIL() {
                return new C1653690t1g();
            }

            @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
            public final void LJIJJ() {
                Fragment fragment;
                super.LJIJJ();
                VideoViewHolderProducerParams videoViewHolderProducerParams = this.LIZ;
                if (videoViewHolderProducerParams != null && (fragment = videoViewHolderProducerParams.LJ) != null) {
                    QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
                    qGroupPresenter2.add(new C1656410t64(fragment));
                    qGroupPresenter2.add(FamiliarFeedService.INSTANCE.getFamiliarFeedPlayPresenter(fragment));
                    this.LJII = qGroupPresenter2;
                }
            }
        }, new InterfaceC1652860t0L<MomentAudioRootModule>() { // from class: X.0t0i
            @Override // X.InterfaceC1652860t0L
            public final Class<MomentAudioRootModule> LIZ() {
                return MomentAudioRootModule.class;
            }

            @Override // X.InterfaceC1652860t0L
            public final QUIModule LIZIZ(View rootView, LegacyParams legacyParam, VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(legacyParam, "legacyParam");
                return new MomentAudioRootModule(rootView, legacyParam, videoItemParams);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0t0j] */
    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MomentLivePhotoViewHolder(it, new C1653710t1i(), new InterfaceC1652860t0L<MomentPageLivePhotoRootModule>() { // from class: X.0t0j
            @Override // X.InterfaceC1652860t0L
            public final Class<MomentPageLivePhotoRootModule> LIZ() {
                return MomentPageLivePhotoRootModule.class;
            }

            @Override // X.InterfaceC1652860t0L
            public final QUIModule LIZIZ(View rootView, LegacyParams legacyParam, VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(legacyParam, "legacyParam");
                return new MomentPageLivePhotoRootModule(rootView, legacyParam, videoItemParams);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MomentPagePhotosViewHolder(it, new C1653710t1i(), new InterfaceC1652860t0L<MomentPagePhotosRootModule>() { // from class: X.0t0g
            @Override // X.InterfaceC1652860t0L
            public final Class<MomentPagePhotosRootModule> LIZ() {
                return MomentPagePhotosRootModule.class;
            }

            @Override // X.InterfaceC1652860t0L
            public final QUIModule LIZIZ(View rootView, LegacyParams legacyParam, VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(legacyParam, "legacyParam");
                return new MomentPagePhotosRootModule(rootView, legacyParam, videoItemParams);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MomentPageVideoViewHolder(it, new C1653710t1i(), new InterfaceC1652860t0L<MomentPageVideoRootModule>() { // from class: X.0t0h
            @Override // X.InterfaceC1652860t0L
            public final Class<MomentPageVideoRootModule> LIZ() {
                return MomentPageVideoRootModule.class;
            }

            @Override // X.InterfaceC1652860t0L
            public final QUIModule LIZIZ(View rootView, LegacyParams legacyParam, VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(legacyParam, "legacyParam");
                return new MomentPageVideoRootModule(rootView, legacyParam, videoItemParams);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setMute(false);
        build.setLoop(true);
        build.LJJJJL(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C195J c195j;
        Fragment fragment = (Fragment) obj;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ == null || (c195j = (C195J) viewModelProviderLIZ.get(C195J.class)) == null) {
            return null;
        }
        return c195j.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C19343610fH.LIZIZ.LJIIJJI().LIZJ(it.LIZIZ, it.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        String str;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) == null || (str = feedCardLynxConfig.slideColor) == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 3075958) {
            if (iHashCode != 102970646 || !str.equals("light")) {
                return null;
            }
            return Boolean.FALSE;
        }
        if (!str.equals("dark")) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$103(kotlin.jvm.internal.AFLambdaS391S0000000_33 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            r5 = 0
            if (r6 == 0) goto L6
            goto L8
        L6:
            r0 = r5
            goto L1a
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardLynxConfig r0 = r0.lynxConfig     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardActionButtonInfo r0 = r0.actionButton     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            java.lang.String r0 = r0.bgColor     // Catch: java.lang.Exception -> L23
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L23
            return r5
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.tem.tes.InHouseTestFactory$getACTInteractionConfig$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS391S0000000_33.invoke$103(kotlin.jvm.internal.AFLambdaS391S0000000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$104(kotlin.jvm.internal.AFLambdaS391S0000000_33 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            r5 = 0
            if (r6 == 0) goto L6
            goto L8
        L6:
            r0 = r5
            goto L1a
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardLynxConfig r0 = r0.lynxConfig     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardActionButtonInfo r0 = r0.actionButton     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            java.lang.String r0 = r0.color     // Catch: java.lang.Exception -> L23
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L23
            return r5
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.tem.tes.InHouseTestFactory$getACTInteractionConfig$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS391S0000000_33.invoke$104(kotlin.jvm.internal.AFLambdaS391S0000000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$106(kotlin.jvm.internal.AFLambdaS391S0000000_33 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            r5 = 0
            if (r6 == 0) goto L6
            goto L8
        L6:
            r0 = r5
            goto L1a
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardLynxConfig r0 = r0.lynxConfig     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardDislikeButtonInfo r0 = r0.dislikeButton     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            java.lang.String r0 = r0.bgColor     // Catch: java.lang.Exception -> L23
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L23
            return r5
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.tem.tes.InHouseTestFactory$getACTInteractionConfig$5"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS391S0000000_33.invoke$106(kotlin.jvm.internal.AFLambdaS391S0000000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$107(kotlin.jvm.internal.AFLambdaS391S0000000_33 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            r5 = 0
            if (r6 == 0) goto L6
            goto L8
        L6:
            r0 = r5
            goto L1a
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardLynxConfig r0 = r0.lynxConfig     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardDislikeButtonInfo r0 = r0.dislikeButton     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            java.lang.String r0 = r0.color     // Catch: java.lang.Exception -> L23
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L23
            return r5
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.tem.tes.InHouseTestFactory$getACTInteractionConfig$6"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS391S0000000_33.invoke$107(kotlin.jvm.internal.AFLambdaS391S0000000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        String str;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) == null || (str = feedCardLynxConfig.slideColor) == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 3075958) {
            if (iHashCode != 102970646 || !str.equals("light")) {
                return null;
            }
            return Boolean.FALSE;
        }
        if (!str.equals("dark")) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$111(kotlin.jvm.internal.AFLambdaS391S0000000_33 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            r5 = 0
            if (r6 == 0) goto L6
            goto L8
        L6:
            r0 = r5
            goto L1a
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardLynxConfig r0 = r0.lynxConfig     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardActionButtonInfo r0 = r0.actionButton     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            java.lang.String r0 = r0.bgColor     // Catch: java.lang.Exception -> L23
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L23
            return r5
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.tem.tes.InHouseTestSubscribeFactory$getActionConfig$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS391S0000000_33.invoke$111(kotlin.jvm.internal.AFLambdaS391S0000000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$112(kotlin.jvm.internal.AFLambdaS391S0000000_33 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            r5 = 0
            if (r6 == 0) goto L6
            goto L8
        L6:
            r0 = r5
            goto L1a
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardLynxConfig r0 = r0.lynxConfig     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardActionButtonInfo r0 = r0.actionButton     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            java.lang.String r0 = r0.color     // Catch: java.lang.Exception -> L23
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L23
            return r5
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.tem.tes.InHouseTestSubscribeFactory$getActionConfig$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS391S0000000_33.invoke$112(kotlin.jvm.internal.AFLambdaS391S0000000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardSubscribeConfig feedCardSubscribeConfig;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedCardActionButtonInfo feedCardActionButtonInfo;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardSubscribeConfig = feedCardTemplateInfo.subscribeCardConfig) != null && feedCardSubscribeConfig.isUserSubscribed) {
            FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
            if (feedEventCardInfo2 != null && (feedCardTemplateInfo2 = feedEventCardInfo2.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo2.lynxConfig) != null && (feedCardActionButtonInfo = feedCardLynxConfig.actionButton) != null) {
                return feedCardActionButtonInfo.text;
            }
            return null;
        }
        return "订阅";
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$114(kotlin.jvm.internal.AFLambdaS391S0000000_33 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            r5 = 0
            if (r6 == 0) goto L6
            goto L8
        L6:
            r0 = r5
            goto L1a
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardLynxConfig r0 = r0.lynxConfig     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardDislikeButtonInfo r0 = r0.dislikeButton     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            java.lang.String r0 = r0.bgColor     // Catch: java.lang.Exception -> L23
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L23
            return r5
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.tem.tes.InHouseTestSubscribeFactory$getDislikeConfig$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS391S0000000_33.invoke$114(kotlin.jvm.internal.AFLambdaS391S0000000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$115(kotlin.jvm.internal.AFLambdaS391S0000000_33 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            r5 = 0
            if (r6 == 0) goto L6
            goto L8
        L6:
            r0 = r5
            goto L1a
        L8:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardLynxConfig r0 = r0.lynxConfig     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            com.ss.ugc.aweme.FeedCardDislikeButtonInfo r0 = r0.dislikeButton     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L6
            java.lang.String r0 = r0.color     // Catch: java.lang.Exception -> L23
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L23
            return r5
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.tem.tes.InHouseTestSubscribeFactory$getDislikeConfig$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS391S0000000_33.invoke$115(kotlin.jvm.internal.AFLambdaS391S0000000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        C1663590tHe.LIZ(configProvider);
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.LJIIIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LIZIZ(it);
        ConcurrentLinkedDeque<Aweme> concurrentLinkedDeque = IMGreetCardComponent.i;
        concurrentLinkedDeque.add(it);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchCardIfNeeded: fetch card success  im aid = ");
        sb.append(it.getAid());
        sb.append(", cardTickets.size=");
        sb.append(concurrentLinkedDeque.size());
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        try {
            return Integer.valueOf(ColorUtil.getColorWithAlpha(FeedDirectPlayGameUiConfigSettings.LIZ().LJIILJJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(FeedDirectPlayGameUiConfigSettings.LIZ().LJIILL())));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        try {
            return Integer.valueOf(ColorUtil.getColorWithAlpha(FeedDirectPlayGameUiConfigSettings.LIZ().LJIILLIIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(FeedDirectPlayGameUiConfigSettings.LIZ().LJIIZILJ())));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String strLJIJI;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        Aweme aweme = (Aweme) obj;
        try {
            strLJIJI = FeedDirectPlayGameUiConfigSettings.LIZ().LJIJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$4", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(strLJIJI)) {
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
                return JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "game_info").optString("joy_stick_url", "");
            }
            return null;
        }
        return strLJIJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        try {
            return Integer.valueOf(ColorUtil.getColorWithAlpha(FeedDirectPlayGameUiConfigSettings.LIZ().LJIJJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(FeedDirectPlayGameUiConfigSettings.LIZ().LJIJJLI())));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$7", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        try {
            return Integer.valueOf(ColorUtil.getColorWithAlpha(FeedDirectPlayGameUiConfigSettings.LIZ().LJJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(FeedDirectPlayGameUiConfigSettings.LIZ().LJJI())));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$8", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJJJJL(0);
        build.setMute(true);
        build.setSpeed(1.0f);
        build.setLoop(true);
        build.LJIILJJIL(true);
        build.LJJIFFI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("action_type", "cover_auto_play")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJJJJL(0);
        build.setMute(true);
        build.setSpeed(1.0f);
        build.setLoop(true);
        build.LJIILJJIL(true);
        build.LJJIFFI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("action_type", "cover_auto_play")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String aid;
        GameInfo gameInfo;
        Aweme aweme = (Aweme) obj;
        if (aweme == null) {
            aid = null;
        } else {
            try {
                aid = aweme.getAid();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$4", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        if (directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null) {
            String feedCardIconUrl = gameInfo.getFeedCardIconUrl();
            if (feedCardIconUrl != null) {
                return feedCardIconUrl;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION)) {
            ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
            if (chanFeedVideoStruct == null) {
                return null;
            }
            return chanFeedVideoStruct.bigCardUrl;
        }
        ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
        if (chanFeedVideoStruct2 == null) {
            return null;
        }
        return chanFeedVideoStruct2.smallCardUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetch aweme failed: ");
        sb.append((Throwable) obj);
        ALog.e("SeriesDataPrefetchManager", StringBuilderCache.release(sb));
        SeriesDataPrefetchManager.LIZIZ = null;
        Disposable disposable = SeriesDataPrefetchManager.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        SeriesDataPrefetchManager.LIZLLL = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String aid;
        GameInfo gameInfo;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        if (directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null && gameInfo.getSubscribeStatus() == SubscribeStatus.SUBSCRIBED.getValue()) {
            return "取消订阅";
        }
        return "不感兴趣";
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Aweme story;
        StoryFeedResponse it = (StoryFeedResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StoryGroupStruct storyGroupStructLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        if (storyGroupStructLJJLIIIJLJLI != null) {
            List<StoryStruct> storyList = storyGroupStructLJJLIIIJLJLI.getStoryList();
            if (storyList != null) {
                for (StoryStruct storyStruct : storyList) {
                    if (storyStruct != null && (story = storyStruct.getStory()) != null) {
                        story.setRequestId(it.getRequestId());
                    }
                }
                return storyGroupStructLJJLIIIJLJLI;
            }
            return storyGroupStructLJJLIIIJLJLI;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        LiveData liveData;
        Aweme aweme;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = C1680550tj0.LIZLLL();
        if (directPlayCGCardViewModelLIZLLL != null && (liveData = (LiveData) directPlayCGCardViewModelLIZLLL.b.getValue()) != null && (aweme = (Aweme) liveData.getValue()) != null) {
            C1680550tj0.LIZ(DirectCardClickEvent.ENTER_GAME, aweme.getAid());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        String strLJIJ;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        Aweme aweme = (Aweme) obj;
        try {
            strLJIJ = FeedDirectPlayGameUiConfigSettings.LIZ().LJIJ();
            if (TextUtils.isEmpty(strLJIJ)) {
                if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
                    strLJIJ = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "game_info").optString("enter_button_title", "立即去玩");
                } else {
                    strLJIJ = null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTInteractionConfig$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (strLJIJ == null) {
            return "立即去玩";
        }
        return strLJIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        Aweme aweme = (Aweme) obj;
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(aid);
        if (c1676200tbzLJIILL != null && (feedDirectPlayCardInfo = c1676200tbzLJIILL.LIZJ) != null) {
            Integer feedGameChannel = feedDirectPlayCardInfo.getFeedGameChannel();
            if (feedGameChannel != null && feedGameChannel.intValue() == 2) {
                feedDirectPlayCardInfo.setSubscribed(Boolean.FALSE);
            }
            if (Intrinsics.areEqual(feedDirectPlayCardInfo.isSubscribed(), Boolean.TRUE)) {
                return FeedDirectPlayGameUiConfigSettings.LIZ().LJIL();
            }
        }
        return FeedDirectPlayGameUiConfigSettings.LIZ().LJJIFFI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final C1676090tbo c1676090tbo = new C1676090tbo(it);
        c1676090tbo.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        View view = new View(c1676090tbo.getContext());
        c1676090tbo.d = view;
        view.setVisibility(8);
        View view2 = c1676090tbo.d;
        C0ZRB c0zrb = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
            view2 = null;
        }
        c1676090tbo.addView(view2, 0, new FrameLayout.LayoutParams(-1, -1));
        Context context = c1676090tbo.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0ZRB c0zrb2 = new C0ZRB(context);
        c1676090tbo.c = c0zrb2;
        c0zrb2.setLayerType(2, null);
        C0ZRB c0zrb3 = c1676090tbo.c;
        if (c0zrb3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderView");
            c0zrb3 = null;
        }
        c0zrb3.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0tbn
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                c1676090tbo.getClass();
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                C1676090tbo c1676090tbo2 = c1676090tbo;
                int i = c1676090tbo2.h;
                if (i < 100) {
                    c1676090tbo2.h = i + 1;
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                C1676090tbo c1676090tbo2 = c1676090tbo;
                c1676090tbo2.f = i;
                c1676090tbo2.g = i2;
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r5, int r6, int r7) {
                /*
                    r4 = this;
                    java.lang.String r0 = "surfaceTexture"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    X.0tbo r0 = r1
                    android.view.Surface r0 = r0.getSurface()
                    java.lang.String r2 = "renderView"
                    r3 = 0
                    if (r0 == 0) goto L3a
                    X.0tbo r0 = r1
                    X.0ZRB r0 = r0.c
                    if (r0 != 0) goto L1a
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r0 = r3
                L1a:
                    android.view.Surface r0 = r0.getSurface()
                    if (r0 == 0) goto L79
                    X.0tbo r0 = r1
                    X.0ZRB r0 = r0.c
                    if (r0 != 0) goto L2a
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r0 = r3
                L2a:
                    android.view.Surface r1 = r0.getSurface()
                    X.0tbo r0 = r1
                    android.view.Surface r0 = r0.getSurface()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L79
                L3a:
                    X.0tbo r1 = r1
                    X.0ZRB r0 = r1.c
                    if (r0 != 0) goto L44
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r0 = r3
                L44:
                    android.view.Surface r0 = r0.getSurface()
                    r1.e = r0
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel r0 = X.C1676310tcA.LJIIL()
                    if (r0 == 0) goto L59
                    com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.a
                    if (r1 == 0) goto L59
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r1.postValue(r0)
                L59:
                    r2 = 1
                L5a:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onSurfaceTextureAvailable setSurface="
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C1676310tcA.LJIIZILJ(r3, r0)
                    X.0tbo r0 = r1
                    r0.getClass()
                    X.0tbo r0 = r1
                    r0.f = r6
                    r0.g = r7
                    return
                L79:
                    r2 = 0
                    goto L5a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC1676080tbn.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1676090tbo, new View.OnClickListener() { // from class: X.0WE5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewEventTracker.onViewClick(view3);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view3);
                } else {
                    OperateMonitor.onClick(view3, C0WE5.class.getName());
                    LIZ(this, view3);
                }
            }

            public static void LIZ(C0WE5 c0we5, View view3) {
                String simpleName;
                QLiveData<AlienCardClickEventType> qLiveData;
                c0we5.getClass();
                FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
                if (feedDirectPlayCardViewModelLJIIL != null && (qLiveData = feedDirectPlayCardViewModelLJIIL.b) != null) {
                    qLiveData.setValue(AlienCardClickEventType.COMMON_ENTER_CARD);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0we5.toString());
                        sb.append(',');
                        if (view3 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view3.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardPagerView$initView$2", "com_ss_android_ugc_aweme_minigame_impl_merge_feed_directplay_FeedDirectPlayCardPagerView$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C0ZRB c0zrb4 = c1676090tbo.c;
        if (c0zrb4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderView");
        } else {
            c0zrb = c0zrb4;
        }
        c1676090tbo.addView(c0zrb, 1, new FrameLayout.LayoutParams(-1, -1));
        return c1676090tbo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1683830toI lazy = (C1683830toI) obj;
        Intrinsics.checkNotNullParameter(lazy, "$this$lazy");
        lazy.LIZJ(CollectionsKt__CollectionsKt.mutableListOf(new PlayableCardDanmakuModule(), new PlayableCardSeekbarModuleV2()));
        C1683920toR c1683920toR = new C1683920toR();
        c1683920toR.LIZ = false;
        c1683920toR.LIZIZ = true;
        lazy.LIZ.LJIILIIL = c1683920toR;
        lazy.LJI(RenderType.FIT_CROP);
        C1683860toL c1683860toL = new C1683860toL();
        c1683860toL.LIZJ = ((Boolean) PlayableVideoNewArchSurfaceViewExp.LIZ.getValue()).booleanValue();
        lazy.LJFF(c1683860toL);
        lazy.LIZ.LJIILL.LIZ = false;
        C1690690tzM.LIZJ().getClass();
        ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
        Intrinsics.checkNotNullExpressionValue(iSimPlayerLJI, "getSimPlayer(...)");
        lazy.LJII(iSimPlayerLJI);
        lazy.LJ(CollectionsKt__CollectionsJVMKt.listOf(new PlayableCardSeekbarPresenter()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            VideoPlayManager.LIZ.getClass();
            AbstractC1630430sQA<Long> abstractC1630430sQA = VideoPlayManager.LJ;
            if (abstractC1630430sQA != null) {
                Intrinsics.checkNotNull(abstractC1630430sQA);
                abstractC1630430sQA.dispose();
                VideoPlayManager.LJ = null;
            }
            Observable<Long> observableObserveOn = Observable.timer(VideoPlayManager.LIZLLL, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
            AbstractC1630430sQA<Long> abstractC1630430sQA2 = new AbstractC1630430sQA<Long>() { // from class: X.0tUc
                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    ISimPlayer.IVideoInfoProvider videoInfoProvider;
                    PrepareData prepareDataLJJIJIIJI;
                    if (AppMonitor.INSTANCE.isAppBackground()) {
                        VideoPlayManager.LIZ.getClass();
                        if (!VideoPlayManager.LJFF) {
                            C357401Kf.LIZ.getClass();
                            if (C357401Kf.LIZJ) {
                                C1690690tzM.LIZJ().getClass();
                                ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                                String str = null;
                                if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null && (prepareDataLJJIJIIJI = videoInfoProvider.LJJIJIIJI()) != null) {
                                    str = prepareDataLJJIJIIJI.LJI;
                                }
                                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                                if (iAwemeServiceLJIJI != null && iAwemeServiceLJIJI.LJI(str) != null) {
                                    return;
                                }
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIJ();
                                return;
                            }
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).release();
                        }
                    }
                }

                @Override // io.reactivex.Observer
                public final /* bridge */ /* synthetic */ void onNext(Object obj2) {
                    ((Number) obj2).longValue();
                }
            };
            observableObserveOn.subscribeWith(abstractC1630430sQA2);
            VideoPlayManager.LJ = abstractC1630430sQA2;
        } else {
            VideoPlayManager videoPlayManager = VideoPlayManager.LIZ;
            videoPlayManager.getClass();
            if (VideoPlayManager.LJ != null) {
                videoPlayManager.getClass();
                AbstractC1630430sQA<Long> abstractC1630430sQA3 = VideoPlayManager.LJ;
                Intrinsics.checkNotNull(abstractC1630430sQA3);
                abstractC1630430sQA3.dispose();
                videoPlayManager.getClass();
                VideoPlayManager.LJ = null;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = PlayletAdDuplicateExperiment.LIZIZ;
        String str = "";
        if (((C1697460uAH) lazy.getValue()).LIZ() && it.isAd()) {
            if (((C1697460uAH) lazy.getValue()).LIZIZ() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                String aid = it.getAid();
                if (aid != null) {
                    str = aid;
                }
                sb.append(str);
                sb.append(System.identityHashCode(it));
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            String aid2 = it.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            sb2.append(str);
            int i = C1697470uAI.LIZ;
            C1697470uAI.LIZ = i + 1;
            sb2.append(i);
            return StringBuilderCache.release(sb2);
        }
        String aid3 = it.getAid();
        if (aid3 == null) {
            return "";
        }
        return aid3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        Aweme aweme;
        String imprId;
        PlayletList playletList = (PlayletList) obj;
        List<Aweme> list = playletList.awemeList;
        if (list != null) {
            aweme = list.get(0);
        } else {
            aweme = null;
        }
        if (aweme == null) {
            SeriesDataPrefetchManager.LIZIZ = null;
            ALog.e("SeriesDataPrefetchManager", "prefetch aweme failed: awemeList is Empty");
        } else {
            LogPbBean logPbBean = playletList.logPb;
            String str = "";
            if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                imprId = "";
            }
            aweme.setRequestId(imprId);
            AwemeService.LJIJI().LLIIIZ(aweme);
            HashMap<String, String> map = SeriesDataPrefetchManager.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            SeriesDataPrefetchManager.LIZJ = aid;
            HashMap<String, String> map2 = SeriesDataPrefetchManager.LIZ;
            String seriesId = aweme.getSeriesId();
            if (seriesId == null) {
                seriesId = "";
            }
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            map2.put(seriesId, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefetch aweme success, aid: ");
            sb.append(SeriesDataPrefetchManager.LIZJ);
            ALog.i("SeriesDataPrefetchManager", StringBuilderCache.release(sb));
            if (PlayletEnterPagePreloadExpV2.LIZ()) {
                C1697810uAq.LIZIZ(aweme, 819200L, Boolean.FALSE);
            }
        }
        Disposable disposable = SeriesDataPrefetchManager.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        SeriesDataPrefetchManager.LIZLLL = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CI
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CJ
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CZ
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CS
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        final FragmentActivity fragmentActivity;
        final Aweme aweme;
        final String previousPage;
        boolean zBooleanValue;
        final C2CardContext it = (C2CardContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = it.c.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (aweme = it.l) != null) {
            aweme.getAid();
            SearchEnterParam searchEnterParamLIZJ = C1230240i0h.LIZJ(fragmentActivity);
            if (searchEnterParamLIZJ == null || (previousPage = searchEnterParamLIZJ.getPreviousPage()) == null) {
                previousPage = "deeplink";
            }
            if (C21629519e6.LJJJIL(aweme)) {
                InterfaceC1067450dm8 interfaceC1067450dm8 = new InterfaceC1067450dm8() { // from class: com.ss.android.ugc.aweme.hubble.feed.router.OpenPhotoRouter$onEnterPhoto$trackNode$1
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
                        String shareUrl;
                        Intrinsics.checkNotNullParameter(params, "params");
                        params.LIZJ(ProfileManager.VERSION, "is_outer", false, "default");
                        String str = C1224800hrv.LIZLLL;
                        int iLIZ = it.LIZ();
                        String strLIZJ = C2MiddlePageRounterKt.LIZJ(it.j);
                        Aweme aweme2 = it.l;
                        String str2 = "";
                        if (aweme2 == null || (shareUrl = aweme2.getShareUrl()) == null) {
                            shareUrl = "";
                        }
                        String str3 = C1224800hrv.LJ;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        C1218010hgy c1218010hgy = new C1218010hgy("search_middle_page", "first", str, Integer.valueOf(iLIZ), strLIZJ, str2, shareUrl, previousPage, new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(406))).toString());
                        params.LIZJ(C1230240i0h.LIZIZ(it.l), "search_dual_params", false, "default");
                        String json = GsonProtectorUtils.toJson(new Gson(), c1218010hgy);
                        json.toString();
                        params.LIZJ(json, "search_params", false, "default");
                    }
                };
                C1079290e5E c1079290e5E = C1079290e5E.LIZIZ;
                String strLIZ = C569080MDn.LIZ(it.c);
                SlidesDetailParamsProxy.Companion.getClass();
                SlidesDetailParamsProxy.Builder builderLIZIZ = C1678930tgO.LIZIZ();
                builderLIZIZ.LJI("click");
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                builderLIZIZ.LIZLLL(aid);
                builderLIZIZ.LJIILIIL(interfaceC1067450dm8);
                builderLIZIZ.LJIILJJIL(1);
                Bundle bundle = new Bundle();
                bundle.putString("from_gid", aweme.getAid());
                builderLIZIZ.setOptExtraBundle(bundle);
                if (SlidesDetailAutoPlayOptAB.LJ) {
                    if (SlidesDetailAutoPlayOptAB.LIZLLL) {
                        Boolean bool = PageMutePresenter.j;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else if (!SlidesDetailAutoPlayOptAB.LIZJ) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        boolean z = true ^ zBooleanValue;
                        builderLIZIZ.LJFF(z);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("跟随、同步: isAutoLoop=");
                        sb.append(z);
                        sb.append("  shouldMute=true");
                        StringBuilderCache.release(sb);
                    } else {
                        boolean z2 = SlidesDetailAutoPlayOptAB.LIZIZ;
                        builderLIZIZ.LJFF(z2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("跟随、不同步: isAutoLoop=");
                        sb2.append(z2);
                        sb2.append("  shouldMute=true");
                        StringBuilderCache.release(sb2);
                    }
                } else {
                    boolean z3 = true ^ SlidesDetailAutoPlayOptAB.LIZJ;
                    builderLIZIZ.setOptMuteBGM(Boolean.valueOf(z3));
                    boolean z4 = SlidesDetailAutoPlayOptAB.LIZIZ;
                    builderLIZIZ.LJFF(z4);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("不跟随: isAutoLoop=");
                    sb3.append(z4);
                    sb3.append("  shouldMute=");
                    sb3.append(z3);
                    StringBuilderCache.release(sb3);
                }
                builderLIZIZ.LIZIZ(SlidesDetailAutoPlayOptAB.LIZLLL);
                c1079290e5E.LIZ(new SlidesStartContext(fragmentActivity, aweme, strLIZ, builderLIZIZ), new IEnterResultHandler() { // from class: X.0M2g
                    @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
                    public final void onEnterFail() {
                        DetailFeedParam detailFeedParam = new DetailFeedParam();
                        Aweme aweme2 = aweme;
                        detailFeedParam.setAid(aweme2.getAid());
                        detailFeedParam.setEnterFrom("search_middle_page");
                        detailFeedParam.setEnterMethodValue("click");
                        detailFeedParam.setFromAwemeType(aweme2.getAwemeType());
                        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(fragmentActivity);
                        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                        detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, CollectionsKt__CollectionsJVMKt.listOf(aweme));
                        detailFeedRouterBuildRoute.open();
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CU
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CV
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        InterfaceC1690430tyw interfaceC1690430tyw;
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        boolean z = C0I92.LJJIIZI;
        C1700730uFY.LIZ.getClass();
        C1700730uFY.LIZ().edit().putBoolean("swipeUpGuideIsNewUserRequestState", zBooleanValue).apply();
        C1700730uFY.LIZ().edit().putBoolean("swipeUpGuideIsNewUser", z).apply();
        C1700730uFY.LIZ().edit().putBoolean("swipeUpGuideAfterDeviceRegister", true).apply();
        WeakReference<InterfaceC1690430tyw> weakReference = C1135460fXp.LIZ;
        if (weakReference != null && (interfaceC1690430tyw = weakReference.get()) != null) {
            interfaceC1690430tyw.LJIIIZ(0L);
        }
        CrashlyticsWrapper.log(4, "SwipeUpGuideDelay", "deviceRegisterCallback, success: " + zBooleanValue + ", isNewUser: " + z);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("success", Boolean.valueOf(zBooleanValue));
        eventMapBuilderNewBuilder.appendParam("new_user", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("device_register_callback", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.experiment.SwipeUpGuideDelayDisplayExperiment", "com.ss.android.ugc.aweme.feed.experiment.SwipeUpGuideDelayDisplayExperiment", "deviceRegisterCallback", "(Z)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        C1680990tji<String, AbstractC1680730tjI> c1680990tji;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        LiveData liveData;
        HashMap map = new HashMap();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1680550tj0.LIZ;
        if (!concurrentHashMap.isEmpty()) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                InterfaceC1680580tj3 interfaceC1680580tj3 = (InterfaceC1680580tj3) entry.getValue();
                if (interfaceC1680580tj3 != null) {
                    if (interfaceC1680580tj3.LJIIJ() && !interfaceC1680580tj3.LJI()) {
                        interfaceC1680580tj3.LIZIZ().LIZLLL(new AbstractC1680750tjK() { // from class: X.0tj4
                        });
                        C1680890tjY.LIZJ(-10009, "other cloud game launch", interfaceC1680580tj3.LIZLLL().LIZJ.getGameInfo());
                    }
                    if (interfaceC1680580tj3.LJI()) {
                        map.put(key, new C1680630tj8(true));
                        if (interfaceC1680580tj3 != null) {
                            interfaceC1680580tj3.LJIIIIZZ();
                        }
                    }
                }
                interfaceC1680580tj3.release();
                Aweme aweme = interfaceC1680580tj3.LIZLLL().LIZIZ;
                if (aweme != null) {
                    DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = C1680550tj0.LIZLLL();
                    if (directPlayCGCardViewModelLIZLLL != null && (liveData = (LiveData) directPlayCGCardViewModelLIZLLL.a.getValue()) != null) {
                        interfaceC1659530tB6 = (InterfaceC1659530tB6) liveData.getValue();
                    } else {
                        interfaceC1659530tB6 = null;
                    }
                    C1680550tj0.LJI(aweme, interfaceC1659530tB6);
                }
                it.remove();
            }
        }
        DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL2 = C1680550tj0.LIZLLL();
        if (directPlayCGCardViewModelLIZLLL2 != null && (c1680990tji = directPlayCGCardViewModelLIZLLL2.d) != null) {
            int i = C1680990tji.LIZIZ;
            c1680990tji.LIZ = map;
            c1680990tji.postValue(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CQ
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CW
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CX
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.LJIIIZ());
        configProvider.LIZ(AFLambdaS482S0000000_21.get$arr$(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, Object obj) {
        HorizonProviderConfig configProvider = (HorizonProviderConfig) obj;
        Intrinsics.checkNotNullParameter(configProvider, "$this$configProvider");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CR
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            configProvider.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
        PhotosService photosService = PhotosService.LIZIZ;
        configProvider.videoHolderAbility(photosService.LJJJ().getFeedVideoHolderAbility());
        configProvider.imageHolderAbility(photosService.getFeedImageHolderAbility());
        return Unit.INSTANCE;
    }
}
