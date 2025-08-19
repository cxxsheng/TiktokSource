package kotlin.jvm.internal;

import X.AbstractC21352718aY;
import X.AbstractC2228708hW;
import X.C03CV;
import X.C09DG;
import X.C09DH;
import X.C09DI;
import X.C09DR;
import X.C09HI;
import X.C09HX;
import X.C09HY;
import X.C0G0D;
import X.C0WV9;
import X.C165W;
import X.C18Y5;
import X.C20118413gx;
import X.C20453114tq;
import X.C207595165e;
import X.C207613165w;
import X.C20981083s;
import X.C2217108fe;
import X.C2220608gD;
import X.C2227308hI;
import X.C2227408hJ;
import X.C2247908kc;
import X.C2261108mk;
import X.C2294508s8;
import X.C2301708tI;
import X.C2330708xy;
import X.C23438090f;
import X.C2389109Hq;
import X.C422001dn;
import X.C575520Max;
import X.InterfaceC1684230tow;
import X.InterfaceC679930Qey;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.shopping.anchorv3.matchpurchase.view.FloatingTagLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.GoodsDisplayTransitAnime;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.challenge.model.SearchChallenge;
import com.ss.android.ugc.aweme.challenge.model.SearchChallengeList;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.SimilarChallengeExposedWidget;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel;
import com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionComponent;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.ActivityShareCardResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.webinvite.WebInviteCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.UserLabelInfoViewModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.interaction.quick.FeedStoryCommentListPresenter;
import com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryCommentBarrageTextView;
import com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryCommentListTextView;
import com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryMultiDiggView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.uimodule.CastFeedbackIconModule2;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.uimodule.LandscapeCastPlayIconModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OEpisodePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.DanmakuEntranceModule2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeResolutionIconModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeSpeedIconModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.center.LandscapeCenterModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandScapeFeedShareBtnModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeCastIconModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeFormatIconModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeMoreIconModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.BackgroundPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.bottombar.LandscapeChapterEntranceControlPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterSkinConfig;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageSkinPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter.LongVideoEpisodeAdapter;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiImageUploaderStruct;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImgPreviewAdapter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.CoroutineHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.XiguaGuide;
import com.ss.ugc.aweme.XiguaGuidePopup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineDispatcher;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS227S0300000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(C2294508s8 c2294508s8, View view, QModel qModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2294508s8;
        this.l1 = view;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(View view, Challenge challenge, SimilarChallengeExposedWidget similarChallengeExposedWidget, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = challenge;
        this.l2 = similarChallengeExposedWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(ViewGroup viewGroup, C2220608gD c2220608gD, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l2 = viewGroup;
        this.l1 = c2220608gD;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(GoodsDisplayTransitAnime goodsDisplayTransitAnime, C18Y5 c18y5, DuxTextView duxTextView, int i) {
        super(1);
        this.$t = i;
        this.l2 = goodsDisplayTransitAnime;
        this.l1 = c18y5;
        this.l0 = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(SmartImageView smartImageView, View view, TheaterPageSkinPresenter theaterPageSkinPresenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = smartImageView;
        this.l0 = view;
        this.l2 = theaterPageSkinPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(SmartImageView smartImageView, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, int i) {
        super(1);
        this.$t = i;
        this.l2 = smartImageView;
        this.l0 = floatRef;
        this.l1 = floatRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(CertificateTaskViewModel certificateTaskViewModel, CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1 certificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = certificateTaskViewModel;
        this.l2 = certificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(FeedManualResolutionComponent feedManualResolutionComponent, FeedManualResolutionComponent feedManualResolutionComponent2, ManualResolution manualResolution, List<? extends ManualResolution> list) {
        super(1);
        this.$t = list;
        this.l2 = feedManualResolutionComponent;
        this.l0 = feedManualResolutionComponent2;
        this.l1 = manualResolution;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(UserLabelInfoViewModel userLabelInfoViewModel, C09DI c09di, C09DG c09dg, int i) {
        super(1);
        this.$t = i;
        this.l2 = userLabelInfoViewModel;
        this.l1 = c09di;
        this.l0 = c09dg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(FeedStoryCommentListTextView feedStoryCommentListTextView, Activity activity, VideoCommentPageParam videoCommentPageParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedStoryCommentListTextView;
        this.l0 = activity;
        this.l1 = videoCommentPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(FeedStoryMultiDiggView feedStoryMultiDiggView, Aweme aweme, VideoCommentPageParam videoCommentPageParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedStoryMultiDiggView;
        this.l0 = aweme;
        this.l1 = videoCommentPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(LandscapePiPPresenter landscapePiPPresenter, IPadPIPService iPadPIPService, AbstractC2228708hW abstractC2228708hW, int i) {
        super(1);
        this.$t = i;
        this.l2 = landscapePiPPresenter;
        this.l1 = iPadPIPService;
        this.l0 = abstractC2228708hW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(BackgroundPlayPresenter backgroundPlayPresenter, MorePanelCommonItemView morePanelCommonItemView, IKeepBgPlayService iKeepBgPlayService, int i) {
        super(1);
        this.$t = i;
        this.l2 = backgroundPlayPresenter;
        this.l1 = morePanelCommonItemView;
        this.l0 = iKeepBgPlayService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(LandscapeBgPlayPresenter landscapeBgPlayPresenter, MorePanelCommonItemView morePanelCommonItemView, IKeepBgPlayService iKeepBgPlayService, int i) {
        super(1);
        this.$t = i;
        this.l2 = landscapeBgPlayPresenter;
        this.l1 = morePanelCommonItemView;
        this.l0 = iKeepBgPlayService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(TheaterPageSkinPresenter theaterPageSkinPresenter, SmartImageView smartImageView, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = theaterPageSkinPresenter;
        this.l1 = smartImageView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(PoiUploadImgPreviewAdapter poiUploadImgPreviewAdapter, View view, PoiUploadImgPreviewAdapter.PoiUploadImgPreviewViewHolder poiUploadImgPreviewViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiUploadImgPreviewAdapter;
        this.l0 = view;
        this.l2 = poiUploadImgPreviewViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(EpisodeInfoStructNew episodeInfoStructNew, EpisodeInfoStructNew episodeInfoStructNew2, Function0<Unit> function0, OEpisodePanelPresenter oEpisodePanelPresenter) {
        super(1);
        this.$t = oEpisodePanelPresenter;
        this.l0 = episodeInfoStructNew;
        this.l1 = episodeInfoStructNew2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(EpisodeInfoStructNew episodeInfoStructNew, EpisodeInfoStructNew episodeInfoStructNew2, Function0<Unit> function0, LongVideoEpisodeAdapter longVideoEpisodeAdapter) {
        super(1);
        this.$t = longVideoEpisodeAdapter;
        this.l0 = episodeInfoStructNew;
        this.l1 = episodeInfoStructNew2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(List list, List<Integer> list2, LandscapeChapterEntranceControlPresenter landscapeChapterEntranceControlPresenter, Ref.ObjectRef<List<ChapterInfo>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = landscapeChapterEntranceControlPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(List list, List<Message> list2, List<C20453114tq> list3, WebInviteCardHandler webInviteCardHandler) {
        super(1);
        this.$t = webInviteCardHandler;
        this.l0 = list;
        this.l1 = list2;
        this.l2 = list3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(Function0 function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        super(1);
        this.$t = function04;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, InterfaceC679930Qey interfaceC679930Qey, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l0 = interfaceC679930Qey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, InterfaceC679930Qey interfaceC679930Qey, Function1<? super List<Bundle>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
        this.l2 = interfaceC679930Qey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, MediatorLiveData<Boolean> mediatorLiveData, Ref.BooleanRef booleanRef3) {
        super(1);
        this.$t = booleanRef3;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l0 = mediatorLiveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, MediatorLiveData<Object> mediatorLiveData, Ref.ObjectRef<Object> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l0 = mediatorLiveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<Object> objectRef, MediatorLiveData<Object> mediatorLiveData) {
        super(1);
        this.$t = mediatorLiveData;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.l2 = objectRef;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ((MediatorLiveData) aLambdaS227S0300000_4.l2).setValue(((Function2) aLambdaS227S0300000_4.l0).invoke(obj, ((LiveData) aLambdaS227S0300000_4.l1).getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ((Boolean) obj).booleanValue();
        ((Function0) aLambdaS227S0300000_4.l1).invoke();
        ((Function0) aLambdaS227S0300000_4.l0).invoke();
        ((Function0) aLambdaS227S0300000_4.l2).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        if (((Ref.BooleanRef) aLambdaS227S0300000_4.l1).element) {
            ((MediatorLiveData) aLambdaS227S0300000_4.l2).setValue(obj);
        } else {
            ((Ref.ObjectRef) aLambdaS227S0300000_4.l0).element = obj;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ((Ref.BooleanRef) aLambdaS227S0300000_4.l1).element = true;
        T t2 = ((Ref.ObjectRef) aLambdaS227S0300000_4.l0).element;
        if (t2 != 0) {
            ((MediatorLiveData) aLambdaS227S0300000_4.l2).setValue(t2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        QmiHandler.removeCallbacks2(((CertificateTaskViewModel) aLambdaS227S0300000_4.l1).bl1(), (CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1) aLambdaS227S0300000_4.l2);
        ((Ref.BooleanRef) aLambdaS227S0300000_4.l0).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ((MediatorLiveData) aLambdaS227S0300000_4.l2).setValue(((Function2) aLambdaS227S0300000_4.l0).invoke(((LiveData) aLambdaS227S0300000_4.l1).getValue(), obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        final float fFloatValue = ((Number) obj).floatValue();
        final C2261108mk c2261108mk = (C2261108mk) aLambdaS227S0300000_4.l0;
        final FloatingTagLayout floatingTagLayout = (FloatingTagLayout) aLambdaS227S0300000_4.l2;
        final Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS227S0300000_4.l1;
        TimonTransmit.android_view_View_post(c2261108mk, new Runnable() { // from class: X.08mm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                C2261108mk c2261108mk2 = c2261108mk;
                FloatingTagLayout floatingTagLayout2 = floatingTagLayout;
                Ref.FloatRef floatRef2 = floatRef;
                float f = fFloatValue;
                ViewGroup.LayoutParams layoutParams = c2261108mk2.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = (int) (floatRef2.element + ((ScreenUtils.getScreenWidth2(floatingTagLayout2.getContext()) * f) / 6));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2261108mk2, marginLayoutParams);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        String str = (String) obj;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS227S0300000_4.l0;
        T t2 = str;
        if (str == null) {
            t2 = "";
        }
        objectRef.element = t2;
        ((MediatorLiveData) aLambdaS227S0300000_4.l2).setValue(TuplesKt.to(t2, ((Ref.ObjectRef) aLambdaS227S0300000_4.l1).element));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        List list = (List) obj;
        if (!((Ref.BooleanRef) aLambdaS227S0300000_4.l0).element) {
            ((InterfaceC679930Qey) aLambdaS227S0300000_4.l1).dismiss();
            Function1 function1 = (Function1) aLambdaS227S0300000_4.l2;
            Intrinsics.checkNotNull(list);
            function1.invoke(list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        if (!((Ref.BooleanRef) aLambdaS227S0300000_4.l1).element) {
            ((InterfaceC679930Qey) aLambdaS227S0300000_4.l2).dismiss();
            ((Function0) aLambdaS227S0300000_4.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ((MediatorLiveData) aLambdaS227S0300000_4.l2).setValue(((Function2) aLambdaS227S0300000_4.l0).invoke(obj, ((LiveData) aLambdaS227S0300000_4.l1).getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ((MediatorLiveData) aLambdaS227S0300000_4.l2).setValue(((Function2) aLambdaS227S0300000_4.l0).invoke(((LiveData) aLambdaS227S0300000_4.l1).getValue(), obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) aLambdaS227S0300000_4.l0;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (coroutineDispatcher.isDispatchNeeded(emptyCoroutineContext)) {
            CoroutineDispatcher coroutineDispatcher2 = (CoroutineDispatcher) aLambdaS227S0300000_4.l0;
            final Lifecycle lifecycle = (Lifecycle) aLambdaS227S0300000_4.l2;
            final C23438090f c23438090f = (C23438090f) aLambdaS227S0300000_4.l1;
            CoroutineHook.dispatch(coroutineDispatcher2, emptyCoroutineContext, new Runnable() { // from class: X.09Gz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    lifecycle.removeObserver(c23438090f);
                }
            });
        } else {
            ((Lifecycle) aLambdaS227S0300000_4.l2).removeObserver((C23438090f) aLambdaS227S0300000_4.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS227S0300000_4.l1;
        Intrinsics.checkNotNull((List) obj);
        boolean z = true;
        booleanRef.element = !r4.isEmpty();
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aLambdaS227S0300000_4.l2;
        if (!((Ref.BooleanRef) aLambdaS227S0300000_4.l0).element || !((Ref.BooleanRef) aLambdaS227S0300000_4.l1).element) {
            z = false;
        }
        mediatorLiveData.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ManualResolution manualResolution = (ManualResolution) obj;
        if (manualResolution != null) {
            FeedManualResolutionComponent feedManualResolutionComponent = (FeedManualResolutionComponent) aLambdaS227S0300000_4.l2;
            ManualResolution manualResolution2 = (ManualResolution) aLambdaS227S0300000_4.l0;
            List list = (List) aLambdaS227S0300000_4.l1;
            feedManualResolutionComponent.LJJZ(manualResolution2, manualResolution);
            C20118413gx.LIZJ(feedManualResolutionComponent, manualResolution2, manualResolution, C2330708xy.LIZIZ(list), C2330708xy.LIZ(feedManualResolutionComponent.getCurrentAweme()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        C09DR player;
        XiguaGuidePopup xiguaGuidePopup;
        ((Boolean) obj).booleanValue();
        XiguaGuide xiguaGuide = ((EpisodeInfoStructNew) aLambdaS227S0300000_4.l0).xiguaGuide;
        if (xiguaGuide != null && (xiguaGuidePopup = xiguaGuide.guidePopup) != null && xiguaGuidePopup.closeControl == 1) {
            ((Function0) aLambdaS227S0300000_4.l1).invoke();
        } else {
            InterfaceC1684230tow interfaceC1684230tow = ((OEpisodePanelPresenter) aLambdaS227S0300000_4.l2).h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.resume();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            final C2294508s8 c2294508s8 = (C2294508s8) aLambdaS227S0300000_4.l2;
            c2294508s8.u = true;
            TimonTransmit.android_view_View_post((View) aLambdaS227S0300000_4.l1, new Runnable() { // from class: X.08s6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c2294508s8.getQContext().getUiManager().setVisibility(CastFeedbackIconModule2.class, 0);
                    c2294508s8.getQContext().getUiManager().setVisibility(LandscapeCastPlayIconModule.class, 0);
                    c2294508s8.getQContext().getUiManager().setVisibility(LandscapeCenterModule.class, 8);
                    c2294508s8.getQContext().getUiManager().setVisibility(LandScapeFeedShareBtnModule.class, 8);
                    c2294508s8.getQContext().getUiManager().setVisibility(LandscapeCastIconModule.class, 8);
                    c2294508s8.getQContext().getUiManager().setVisibility(LandscapeMoreIconModule.class, 8);
                    c2294508s8.getQContext().getUiManager().setVisibility(DanmakuEntranceModule2.class, 8);
                    c2294508s8.getQContext().getUiManager().setVisibility(LandscapeSpeedIconModule.class, 8);
                    c2294508s8.getQContext().getUiManager().setVisibility(LandscapeResolutionIconModule.class, 8);
                    c2294508s8.getQContext().getUiManager().setVisibility(LandscapeFormatIconModule.class, 8);
                }
            });
        } else {
            final C2294508s8 c2294508s82 = (C2294508s8) aLambdaS227S0300000_4.l2;
            if (c2294508s82.u) {
                c2294508s82.u = false;
                View view = (View) aLambdaS227S0300000_4.l1;
                final QModel qModel = (QModel) aLambdaS227S0300000_4.l0;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08s7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Aweme aweme;
                        c2294508s82.getQContext().getUiManager().setVisibility(CastFeedbackIconModule2.class, 8);
                        c2294508s82.getQContext().getUiManager().setVisibility(LandscapeCastPlayIconModule.class, 8);
                        c2294508s82.getQContext().getUiManager().setVisibility(LandscapeCenterModule.class, 0);
                        if (FlsExpServiceImpl.LJIIJ().LJIIL() && (aweme = ((LandscapeFeedItem) qModel).getAweme()) != null && C1693090u3E.LJIIJJI(aweme) && (!C2315108vS.LJIIIIZZ(qModel))) {
                            c2294508s82.getQContext().getUiManager().setVisibility(LandScapeFeedShareBtnModule.class, 0);
                        }
                        if (C1D7C.LIZ() && C2294608s9.LIZ(qModel)) {
                            c2294508s82.getQContext().getUiManager().setVisibility(LandscapeCastIconModule.class, 0);
                        }
                        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                        if (iDanmakuServiceLIZ.v0(((LandscapeFeedItem) qModel).getAweme())) {
                            c2294508s82.getQContext().getUiManager().setVisibility(DanmakuEntranceModule2.class, 0);
                        }
                        QModel qModel2 = qModel;
                        if (!((C2294708sA) LandscapeLayoutStrategyExp.LIZIZ.getValue()).LIZLLL() || C2315108vS.LJ(qModel2)) {
                            c2294508s82.getQContext().getUiManager().setVisibility(LandscapeMoreIconModule.class, 0);
                        }
                        c2294508s82.getQContext().getUiManager().setVisibility(LandscapeSpeedIconModule.class, 0);
                        c2294508s82.getQContext().getUiManager().setVisibility(LandscapeResolutionIconModule.class, 0);
                        c2294508s82.getQContext().getUiManager().setVisibility(LandscapeFormatIconModule.class, C2294808sB.LIZ(qModel));
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((LandscapePiPPresenter) aLambdaS227S0300000_4.l2).b = ((IPadPIPService) aLambdaS227S0300000_4.l1).LIZ();
            ((AbstractC2228708hW) aLambdaS227S0300000_4.l0).LIZ(((LandscapePiPPresenter) aLambdaS227S0300000_4.l2).b);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        XiguaGuidePopup xiguaGuidePopup;
        ((Boolean) obj).booleanValue();
        XiguaGuide xiguaGuide = ((EpisodeInfoStructNew) aLambdaS227S0300000_4.l0).xiguaGuide;
        if (xiguaGuide != null && (xiguaGuidePopup = xiguaGuide.guidePopup) != null && xiguaGuidePopup.closeControl == 1) {
            ((Function0) aLambdaS227S0300000_4.l1).invoke();
        } else {
            ((LongVideoEpisodeAdapter) aLambdaS227S0300000_4.l2).d.i.postValue(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        ((SmartImageView) aLambdaS227S0300000_4.l2).setTranslationY(((Ref.FloatRef) aLambdaS227S0300000_4.l0).element);
        ((SmartImageView) aLambdaS227S0300000_4.l2).setScaleX(((Ref.FloatRef) aLambdaS227S0300000_4.l1).element);
        ((SmartImageView) aLambdaS227S0300000_4.l2).setScaleY(((Ref.FloatRef) aLambdaS227S0300000_4.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GoodsDisplayTransitAnime goodsDisplayTransitAnime = (GoodsDisplayTransitAnime) aLambdaS227S0300000_4.l2;
        C18Y5 c18y5 = (C18Y5) aLambdaS227S0300000_4.l1;
        goodsDisplayTransitAnime.getClass();
        AbstractC21352718aY.LJI(c18y5, true);
        DuxTextView duxTextView = (DuxTextView) aLambdaS227S0300000_4.l0;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ?? it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload error ");
        sb.append(((CubeConfig) aLambdaS227S0300000_4.l0).getScene());
        sb.append(", ");
        sb.append(((CubeInternalSchemaModel) aLambdaS227S0300000_4.l2).getSchema());
        ALog.e("Cube", StringBuilderCache.release(sb), it);
        ((Ref.ObjectRef) aLambdaS227S0300000_4.l1).element = it;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        ?? it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload error ");
        sb.append(((CubeConfig) aLambdaS227S0300000_4.l0).getScene());
        sb.append(", ");
        sb.append(((CubeInternalSchemaModel) aLambdaS227S0300000_4.l2).getSchema());
        ALog.e("Cube", StringBuilderCache.release(sb), it);
        ((Ref.ObjectRef) aLambdaS227S0300000_4.l1).element = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        String str;
        Message message = (Message) obj;
        if (message != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the result message is ");
            sb.append(message);
            IMLog.i(StringBuilderCache.release(sb));
            ((UserLabelInfoViewModel) aLambdaS227S0300000_4.l2).d.setValue(message);
            Map<String, String> localExt = ((C09DH) ((C09DI) aLambdaS227S0300000_4.l1)).LIZJ.getLocalExt();
            if (localExt != null) {
                str = localExt.get("a:s_first_show_label_card");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                ((C09DG) aLambdaS227S0300000_4.l0).onMessageCardCreated(message, (UserLabelInfoViewModel) aLambdaS227S0300000_4.l2, true);
            } else {
                ConversationExtKt.LLLFZ(((C09DH) ((C09DI) aLambdaS227S0300000_4.l1)).LIZJ, "a:s_first_show_label_card", ProfileManager.VERSION, null);
            }
        } else {
            IMLog.i("the result message is null");
            ((C09DG) aLambdaS227S0300000_4.l0).onMessageCardCreatedFail((UserLabelInfoViewModel) aLambdaS227S0300000_4.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        String eventType;
        Aweme aweme;
        Aweme aweme2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedStoryCommentListPresenter feedStoryCommentListPresenter = (FeedStoryCommentListPresenter) aLambdaS227S0300000_4.l2;
        feedStoryCommentListPresenter.getClass();
        C03CV c03cv = C03CV.LIZIZ;
        VideoItemParams videoItemParams = feedStoryCommentListPresenter.videoItemParams;
        Aweme aweme3 = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = feedStoryCommentListPresenter.videoItemParams;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        c03cv.LIZ(aweme, null, eventType, "comment_detail", "click");
        ICommonFeedService iCommonFeedService = (ICommonFeedService) ((FeedStoryCommentListPresenter) aLambdaS227S0300000_4.l2).g.getValue();
        Activity activity = (Activity) aLambdaS227S0300000_4.l0;
        VideoItemParams videoItemParams3 = ((FeedStoryCommentListPresenter) aLambdaS227S0300000_4.l2).videoItemParams;
        if (videoItemParams3 != null) {
            aweme2 = videoItemParams3.getAweme();
        } else {
            aweme2 = null;
        }
        iCommonFeedService.LJIJJLI(activity, videoItemParams3, aweme2, (VideoCommentPageParam) aLambdaS227S0300000_4.l1, null, true);
        Object value = ((FeedStoryCommentListPresenter) aLambdaS227S0300000_4.l2).f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        CommentService commentService = (CommentService) value;
        Activity activity2 = (Activity) aLambdaS227S0300000_4.l0;
        VideoItemParams videoItemParams4 = ((FeedStoryCommentListPresenter) aLambdaS227S0300000_4.l2).videoItemParams;
        if (videoItemParams4 != null) {
            aweme3 = videoItemParams4.getAweme();
        }
        commentService.LJJJJ(activity2, aweme3, (VideoCommentPageParam) aLambdaS227S0300000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        Integer num = (Integer) obj;
        List list = (List) aLambdaS227S0300000_4.l1;
        Intrinsics.checkNotNull(num);
        int iLIZ = C422001dn.LIZ(num.intValue(), list);
        Pair<Integer, ChapterInfo> value = ((LandscapeChapterEntranceControlPresenter) aLambdaS227S0300000_4.l2).LLJZIJLIL().V1.getValue();
        if (value == null || value.getFirst().intValue() != iLIZ) {
            ((LandscapeChapterEntranceControlPresenter) aLambdaS227S0300000_4.l2).LLJZIJLIL().V1.postValue(TuplesKt.to(Integer.valueOf(iLIZ), CollectionsKt___CollectionsKt.getOrNull((List) ((Ref.ObjectRef) aLambdaS227S0300000_4.l0).element, iLIZ)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        float f;
        Float f2 = (Float) obj;
        double dFloatValue = f2.floatValue();
        if (0.0d <= dFloatValue && dFloatValue <= 1.0d && ViewExtensionsKt.isVisibile((SmartImageView) aLambdaS227S0300000_4.l1)) {
            SmartImageView smartImageView = (SmartImageView) aLambdaS227S0300000_4.l1;
            Intrinsics.checkNotNull(f2);
            smartImageView.setAlpha(f2.floatValue());
            View view = (View) aLambdaS227S0300000_4.l0;
            float fFloatValue = f2.floatValue();
            ((TheaterPageSkinPresenter) aLambdaS227S0300000_4.l2).getClass();
            if (TiktokSkinHelper.isNightMode()) {
                f = 0.08f;
            } else {
                f = 0.03f;
            }
            view.setAlpha(fFloatValue * f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        RecommendVideoVH recommendVideoVH = (RecommendVideoVH) aLambdaS227S0300000_4.l2;
        AlbumInfoStruct albumInfoStruct = (AlbumInfoStruct) aLambdaS227S0300000_4.l0;
        Aweme aweme = recommendVideoVH.k;
        Intrinsics.checkNotNull(aweme);
        boolean z = false;
        InfoPanelModuleKt.LIZLLL(recommendVideoVH, false, albumInfoStruct, aweme, false);
        if (((RecommendVideoVH) aLambdaS227S0300000_4.l2).e.isAdded()) {
            C09HI c09hiJ2 = ((RecommendVideoVH) aLambdaS227S0300000_4.l2).j2();
            String aid = ((Aweme) aLambdaS227S0300000_4.l1).getAid();
            if (aid == null) {
                aid = String.valueOf(((Aweme) aLambdaS227S0300000_4.l1).hashCode());
            }
            if (c09hiJ2.dl1(aid, "finish")) {
                z = true;
            }
        }
        ((RecommendVideoVH) aLambdaS227S0300000_4.l2).m2(z, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (((ViewGroup) aLambdaS227S0300000_4.l2).indexOfChild((C2220608gD) aLambdaS227S0300000_4.l1) == -1) {
                ((ViewGroup) aLambdaS227S0300000_4.l2).addView((C2220608gD) aLambdaS227S0300000_4.l1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((FragmentActivity) aLambdaS227S0300000_4.l0, "已启动触发线，综搜下滑到双列后展示", 0));
            }
        } else if (((ViewGroup) aLambdaS227S0300000_4.l2).indexOfChild((C2220608gD) aLambdaS227S0300000_4.l1) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) aLambdaS227S0300000_4.l2, (C2220608gD) aLambdaS227S0300000_4.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        String schema;
        ?? it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrCreateDelegate error ");
        sb.append(((CubeConfig) aLambdaS227S0300000_4.l0).getScene());
        sb.append(", ");
        CubeInternalSchemaModel cubeInternalSchemaModel = (CubeInternalSchemaModel) aLambdaS227S0300000_4.l2;
        if (cubeInternalSchemaModel != null) {
            schema = cubeInternalSchemaModel.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        ALog.e("Cube", StringBuilderCache.release(sb), it);
        ((Ref.ObjectRef) aLambdaS227S0300000_4.l1).element = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        String challengeName;
        SearchChallengeList searchChallengeList = (SearchChallengeList) obj;
        if (searchChallengeList.status_code == 0 && (!C0G0D.LIZ(searchChallengeList.getItems()).isEmpty())) {
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS227S0300000_4.l1, R.id.yb7);
            final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Challenge());
            String[] strArr = new String[1];
            String challengeName2 = ((Challenge) aLambdaS227S0300000_4.l0).getChallengeName();
            if (challengeName2 == null) {
                challengeName2 = "";
            }
            strArr[0] = challengeName2;
            Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(strArr);
            List<SearchChallenge> items = searchChallengeList.getItems();
            if (items != null) {
                for (SearchChallenge searchChallenge : items) {
                    Challenge challengeLIZ = searchChallenge.LIZ();
                    String challengeName3 = null;
                    if (challengeLIZ != null) {
                        challengeName3 = challengeLIZ.getChallengeName();
                    }
                    if (!CollectionsKt___CollectionsKt.contains(setMutableSetOf, challengeName3)) {
                        Challenge challengeLIZ2 = searchChallenge.LIZ();
                        if (challengeLIZ2 == null || (challengeName = challengeLIZ2.getChallengeName()) == null) {
                            challengeName = "";
                        }
                        setMutableSetOf.add(challengeName);
                        Challenge challengeLIZ3 = searchChallenge.LIZ();
                        if (challengeLIZ3 != null) {
                            listMutableListOf.add(challengeLIZ3);
                        }
                    }
                }
            }
            if (listMutableListOf.size() == 1) {
                ((SimilarChallengeExposedWidget) aLambdaS227S0300000_4.l2).b.setVisibility(4);
            } else {
                recyclerView.setAdapter(new RecyclerView.Adapter<C2247908kc>(listMutableListOf) { // from class: X.08kb
                    public final List<Challenge> a;

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        return this.a.size();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(listMutableListOf, "similarChallenges");
                        this.a = listMutableListOf;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0659, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C2247908kc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                        C2247908kc holder = (C2247908kc) viewHolder;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if (i == 0) {
                            holder.a.setText("相似话题：");
                            DmtTextView dmtTextView = holder.a;
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextPrimary));
                            return;
                        }
                        Challenge challenge = this.a.get(i);
                        DmtTextView dmtTextView2 = holder.a;
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f0601f2));
                        DmtTextView dmtTextView3 = holder.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('#');
                        sb.append(challenge.getChallengeName());
                        dmtTextView3.setText(StringBuilderCache.release(sb));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS18S0200000_4(challenge, this, 96));
                    }
                });
                recyclerView.setLayoutManager(new LinearLayoutManager(((View) aLambdaS227S0300000_4.l1).getContext(), 0, false));
                ((SimilarChallengeExposedWidget) aLambdaS227S0300000_4.l2).b.setVisibility(0);
            }
        } else {
            ((SimilarChallengeExposedWidget) aLambdaS227S0300000_4.l2).b.setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        Map<Long, C575520Max> mapLIZ;
        ActivityShareCardResponse ret = (ActivityShareCardResponse) obj;
        Intrinsics.checkNotNullParameter(ret, "ret");
        C20981083s c20981083sLJJLIIIJLJLI = ret.LJJLIIIJLJLI();
        if (c20981083sLJJLIIIJLJLI != null && (mapLIZ = c20981083sLJJLIIIJLJLI.LIZ()) != null) {
            List list = (List) aLambdaS227S0300000_4.l0;
            List list2 = (List) aLambdaS227S0300000_4.l1;
            WebInviteCardHandler webInviteCardHandler = (WebInviteCardHandler) aLambdaS227S0300000_4.l2;
            for (Map.Entry<Long, C575520Max> entry : mapLIZ.entrySet()) {
                long jLongValue = entry.getKey().longValue();
                C575520Max value = entry.getValue();
                if (value != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((Message) obj2).getMsgId() == jLongValue) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Boolean.valueOf(list2.add(new C20453114tq(webInviteCardHandler, (Message) it.next(), value, true, 0L, 56))));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        Aweme aweme;
        String cid;
        Aweme aweme2;
        String eventType;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ICommonFeedService commonFeedService = ((FeedStoryCommentBarrageTextView) aLambdaS227S0300000_4.l2).getCommonFeedService();
        Activity activityLIZ = C0WV9.LIZ((Context) aLambdaS227S0300000_4.l0);
        VideoItemParams videoItemParams = ((FeedStoryCommentBarrageTextView) aLambdaS227S0300000_4.l2).j;
        Aweme aweme3 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) aLambdaS227S0300000_4.l1;
        Comment comment = ((FeedStoryCommentBarrageTextView) aLambdaS227S0300000_4.l2).i;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        commonFeedService.LJIJJLI(activityLIZ, videoItemParams, aweme, videoCommentPageParam, cid, true);
        CommentService commentService = ((FeedStoryCommentBarrageTextView) aLambdaS227S0300000_4.l2).getCommentService();
        Activity activityLIZ2 = C0WV9.LIZ((Context) aLambdaS227S0300000_4.l0);
        VideoItemParams videoItemParams2 = ((FeedStoryCommentBarrageTextView) aLambdaS227S0300000_4.l2).j;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        } else {
            aweme2 = null;
        }
        commentService.LJJJJ(activityLIZ2, aweme2, (VideoCommentPageParam) aLambdaS227S0300000_4.l1);
        FeedStoryCommentBarrageTextView feedStoryCommentBarrageTextView = (FeedStoryCommentBarrageTextView) aLambdaS227S0300000_4.l2;
        feedStoryCommentBarrageTextView.getClass();
        C03CV c03cv = C03CV.LIZIZ;
        VideoItemParams videoItemParams3 = feedStoryCommentBarrageTextView.j;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams4 = feedStoryCommentBarrageTextView.j;
        if (videoItemParams4 != null) {
            aweme3 = videoItemParams4.getAweme();
        }
        c03cv.LIZ(aweme3, null, eventType, "comment_detail", "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        String cid;
        String cid2;
        Aweme aweme;
        Aweme aweme2;
        String eventType;
        Comment comment;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Comment comment2 = ((FeedStoryCommentListTextView) aLambdaS227S0300000_4.l2).i;
        Aweme aweme3 = null;
        if (comment2 != null) {
            cid = comment2.getCid();
        } else {
            cid = null;
        }
        if (!Intrinsics.areEqual(cid, GeckoXAdapter.INVALID_BUCKET_ID) && (comment = ((FeedStoryCommentListTextView) aLambdaS227S0300000_4.l2).i) != null) {
            cid2 = comment.getCid();
        } else {
            cid2 = null;
        }
        ICommonFeedService commonFeedService = ((FeedStoryCommentListTextView) aLambdaS227S0300000_4.l2).getCommonFeedService();
        Activity activity = (Activity) aLambdaS227S0300000_4.l0;
        VideoItemParams videoItemParams = ((FeedStoryCommentListTextView) aLambdaS227S0300000_4.l2).k;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        commonFeedService.LJIJJLI(activity, videoItemParams, aweme, (VideoCommentPageParam) aLambdaS227S0300000_4.l1, cid2, true);
        CommentService commentService = ((FeedStoryCommentListTextView) aLambdaS227S0300000_4.l2).getCommentService();
        Activity activity2 = (Activity) aLambdaS227S0300000_4.l0;
        VideoItemParams videoItemParams2 = ((FeedStoryCommentListTextView) aLambdaS227S0300000_4.l2).k;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        } else {
            aweme2 = null;
        }
        commentService.LJJJJ(activity2, aweme2, (VideoCommentPageParam) aLambdaS227S0300000_4.l1);
        FeedStoryCommentListTextView feedStoryCommentListTextView = (FeedStoryCommentListTextView) aLambdaS227S0300000_4.l2;
        feedStoryCommentListTextView.getClass();
        C03CV c03cv = C03CV.LIZIZ;
        VideoItemParams videoItemParams3 = feedStoryCommentListTextView.k;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams4 = feedStoryCommentListTextView.k;
        if (videoItemParams4 != null) {
            aweme3 = videoItemParams4.getAweme();
        }
        c03cv.LIZ(aweme3, null, eventType, "comment_detail", "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        String eventType;
        int diggCount;
        Aweme aweme;
        AwemeStatistics statistics;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme2 = null;
        ((FeedStoryMultiDiggView) aLambdaS227S0300000_4.l2).getCommonFeedService().LJIJJLI(C0WV9.LIZ(((FeedStoryMultiDiggView) aLambdaS227S0300000_4.l2).getContext()), ((FeedStoryMultiDiggView) aLambdaS227S0300000_4.l2).b, (Aweme) aLambdaS227S0300000_4.l0, (VideoCommentPageParam) aLambdaS227S0300000_4.l1, null, true);
        ((FeedStoryMultiDiggView) aLambdaS227S0300000_4.l2).getCommentService().LJJJJ(C0WV9.LIZ(((FeedStoryMultiDiggView) aLambdaS227S0300000_4.l2).getContext()), (Aweme) aLambdaS227S0300000_4.l0, (VideoCommentPageParam) aLambdaS227S0300000_4.l1);
        FeedStoryMultiDiggView feedStoryMultiDiggView = (FeedStoryMultiDiggView) aLambdaS227S0300000_4.l2;
        feedStoryMultiDiggView.getClass();
        C03CV c03cv = C03CV.LIZIZ;
        VideoItemParams videoItemParams = feedStoryMultiDiggView.b;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = feedStoryMultiDiggView.b;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        }
        VideoItemParams videoItemParams3 = feedStoryMultiDiggView.b;
        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = (int) statistics.getDiggCount();
        } else {
            diggCount = 1;
        }
        c03cv.LIZ(aweme2, Integer.valueOf(diggCount), eventType, "like_list", "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        Aweme aweme;
        String str;
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        BackgroundPlayPresenter backgroundPlayPresenter = (BackgroundPlayPresenter) aLambdaS227S0300000_4.l2;
        if (backgroundPlayPresenter.c != zBooleanValue) {
            LandscapeFeedItem landscapeFeedItem = backgroundPlayPresenter.b;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            EventMapBuilder eventMapBuilderLIZ = C2301708tI.LIZ(aweme, 1, ((LandscapeActivityVM) backgroundPlayPresenter.getQContext().vmOfActivity(LandscapeActivityVM.class)).g1, "more_set", "landscape");
            if (zBooleanValue) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderLIZ.appendParam("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_entrance_click", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.BackgroundPlayPresenter", "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.BackgroundPlayPresenter", "mobKeepBGPlaySwitchChange", "(Z)V", "0");
            Function0<Boolean> function0 = ((MorePanelCommonItemView) aLambdaS227S0300000_4.l1).f11113m;
            if (function0 != null) {
                function0.invoke().booleanValue();
            }
            ((IKeepBgPlayService) aLambdaS227S0300000_4.l0).LIZ(zBooleanValue);
            Context context = ((MorePanelCommonItemView) aLambdaS227S0300000_4.l1).getContext();
            if (BgAudioPlayOptConfig.LIZIZ()) {
                if (zBooleanValue) {
                    i = R.string.__res_0x7f11553d;
                } else {
                    i = R.string.__res_0x7f11553c;
                }
            } else if (zBooleanValue) {
                i = R.string.__res_0x7f11553f;
            } else {
                i = R.string.__res_0x7f11553e;
            }
            DuxToast.showText(context, i);
            DuxSwitch switchTail = ((MorePanelCommonItemView) aLambdaS227S0300000_4.l1).getSwitchTail();
            if (switchTail != null) {
                switchTail.setChecked(zBooleanValue);
            }
            ((BackgroundPlayPresenter) aLambdaS227S0300000_4.l2).c = zBooleanValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        Aweme aweme;
        String str;
        String mob;
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LandscapeBgPlayPresenter landscapeBgPlayPresenter = (LandscapeBgPlayPresenter) aLambdaS227S0300000_4.l2;
        if (landscapeBgPlayPresenter.c != zBooleanValue) {
            LandscapeFeedItem landscapeFeedItem = landscapeBgPlayPresenter.b;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            EventMapBuilder eventMapBuilderLIZ = C2301708tI.LIZ(aweme, 1, ((LandscapeActivityVM) landscapeBgPlayPresenter.getQContext().vmOfActivity(LandscapeActivityVM.class)).g1, "more_set", "landscape");
            if (zBooleanValue) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderLIZ.appendParam("to_status", str);
            if (BgAudioPlaybackModeConfig.LIZLLL()) {
                mob = BgPlaybackModeHelper.LIZIZ().getMob();
            } else {
                mob = "";
            }
            eventMapBuilderLIZ.appendParam("play_mode", mob);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_entrance_click", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeBgPlayPresenter", "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeBgPlayPresenter", "mobKeepBGPlaySwitchChange", "(Z)V", "0");
            Function0<Boolean> function0 = ((MorePanelCommonItemView) aLambdaS227S0300000_4.l1).f11113m;
            if (function0 != null) {
                function0.invoke().booleanValue();
            }
            ((IKeepBgPlayService) aLambdaS227S0300000_4.l0).LIZ(zBooleanValue);
            Context context = ((MorePanelCommonItemView) aLambdaS227S0300000_4.l1).getContext();
            if (zBooleanValue) {
                i = R.string.__res_0x7f11553d;
            } else {
                i = R.string.__res_0x7f11553c;
            }
            DuxToast.showText(context, i);
            DuxSwitch switchTail = ((MorePanelCommonItemView) aLambdaS227S0300000_4.l1).getSwitchTail();
            if (switchTail != null) {
                switchTail.setChecked(zBooleanValue);
            }
            LandscapeBgPlayPresenter landscapeBgPlayPresenter2 = (LandscapeBgPlayPresenter) aLambdaS227S0300000_4.l2;
            landscapeBgPlayPresenter2.c = zBooleanValue;
            landscapeBgPlayPresenter2.T(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        float f;
        PageState pageState = (PageState) obj;
        if (pageState != null && C2389109Hq.LIZ[pageState.ordinal()] == 1) {
            if (((C09HY) ((TheaterPageSkinPresenter) aLambdaS227S0300000_4.l2).a.getValue()).bl1() != null) {
                EntTheaterSkinConfig entTheaterSkinConfigBl1 = ((C09HY) ((TheaterPageSkinPresenter) aLambdaS227S0300000_4.l2).a.getValue()).bl1();
                if (entTheaterSkinConfigBl1 != null) {
                    SmartImageView smartImageView = (SmartImageView) aLambdaS227S0300000_4.l1;
                    TheaterPageSkinPresenter theaterPageSkinPresenter = (TheaterPageSkinPresenter) aLambdaS227S0300000_4.l2;
                    View view = (View) aLambdaS227S0300000_4.l0;
                    if (C09HX.LIZ(entTheaterSkinConfigBl1)) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(entTheaterSkinConfigBl1.getTopBgImg()));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                        ViewExtensionsKt.LJIIIIZZ(smartImageView);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", theaterPageSkinPresenter.LLJJL().g);
                        eventMapBuilderNewBuilder.appendParam("previous_page", theaterPageSkinPresenter.LLJJL().h);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_map_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageSkinPresenter", "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageSkinPresenter$onBind$1", "invoke", "(Lcom/ss/android/ugc/aweme/lvideo/theater/api/model/PageState;)V", "0");
                    } else {
                        ViewExtensionsKt.makeGone(smartImageView);
                    }
                    try {
                        String bgColor = entTheaterSkinConfigBl1.getBgColor();
                        if (bgColor != null && bgColor.length() != 0) {
                            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(entTheaterSkinConfigBl1.getBgColor()));
                            ViewExtensionsKt.LJIIIIZZ(view);
                            theaterPageSkinPresenter.getClass();
                            if (TiktokSkinHelper.isNightMode()) {
                                f = 0.08f;
                            } else {
                                f = 0.03f;
                            }
                            view.setAlpha(f);
                        } else {
                            ViewExtensionsKt.makeGone(view);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.pre.TheaterPageSkinPresenter$onBind$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS6S0300000_4(smartImageView, entTheaterSkinConfigBl1, theaterPageSkinPresenter, 55));
                }
            } else {
                ViewExtensionsKt.makeGone((SmartImageView) aLambdaS227S0300000_4.l1);
                ViewExtensionsKt.makeGone((View) aLambdaS227S0300000_4.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS227S0300000_4 aLambdaS227S0300000_4, Object obj) {
        PoiImageUploaderStruct poiImageUploaderStruct;
        String uploaderName;
        String uid;
        List<String> urlList;
        String uploaderName2;
        List<PoiImageUploaderStruct> list;
        PoiImageUrlModel poiImageUrlModel;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        String str = null;
        if (((PoiUploadImgPreviewAdapter) aLambdaS227S0300000_4.l1).b) {
            String nickname = iAccountUserServiceUserService.getCurUser().getNickname();
            UrlModel avatarThumb = iAccountUserServiceUserService.getCurUser().getAvatarThumb();
            if (avatarThumb != null) {
                poiImageUrlModel = new PoiImageUrlModel(null, avatarThumb.getUri(), avatarThumb.getUrlList(), 0, 0);
            } else {
                poiImageUrlModel = null;
            }
            PoiImageUploaderStruct poiImageUploaderStruct2 = new PoiImageUploaderStruct(nickname, 0, poiImageUrlModel, iAccountUserServiceUserService.getCurUserId(), iAccountUserServiceUserService.getCurSecUserId());
            int size = ((ArrayList) ((PoiUploadImgPreviewAdapter) aLambdaS227S0300000_4.l1).c).size();
            for (int i = 0; i < size; i++) {
                arrayList.add(poiImageUploaderStruct2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((ArrayList) ((PoiUploadImgPreviewAdapter) aLambdaS227S0300000_4.l1).c).iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C207595165e(0, 0L, (String) it2.next(), 0, 0, null, null, null, 508));
        }
        Context context = ((View) aLambdaS227S0300000_4.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, new C165W(arrayList2, null, null, null, false, null, null, null, 2046), true, R.drawable.__res_0x7f084d2d, null, null);
        PoiUploadImgPreviewAdapter poiUploadImgPreviewAdapter = (PoiUploadImgPreviewAdapter) aLambdaS227S0300000_4.l1;
        PoiUploadImgPreviewAdapter.PoiUploadImgPreviewViewHolder poiUploadImgPreviewViewHolder = (PoiUploadImgPreviewAdapter.PoiUploadImgPreviewViewHolder) aLambdaS227S0300000_4.l2;
        Context context2 = poiPreviewDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C2217108fe c2217108fe = new C2217108fe(context2);
        PoiBundle poiBundle = poiUploadImgPreviewAdapter.a;
        int position = poiUploadImgPreviewViewHolder.getPosition();
        c2217108fe.c = arrayList;
        c2217108fe.b = poiBundle;
        int size2 = arrayList.size();
        if (size2 <= 0) {
            c2217108fe.setVisibility(8);
        } else {
            int i2 = position % size2;
            if (i2 >= 0 && i2 < size2 && (list = c2217108fe.c) != null) {
                poiImageUploaderStruct = list.get(i2);
            } else {
                poiImageUploaderStruct = null;
            }
            c2217108fe.d = poiImageUploaderStruct;
            if (poiImageUploaderStruct != null) {
                int type = poiImageUploaderStruct.getType();
                if (type != 0) {
                    if ((type == 1 || type == 2) && (uploaderName2 = poiImageUploaderStruct.getUploaderName()) != null && uploaderName2.length() != 0) {
                        c2217108fe.setVisibility(0);
                        ImageView imageView = (ImageView) c2217108fe.LIZ(R.id.avatar);
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        TextView textView = (TextView) c2217108fe.LIZ(R.id.r_5_res_0x7f0a7879);
                        if (textView != null) {
                            textView.setText(poiImageUploaderStruct.getUploaderName());
                        }
                    } else {
                        c2217108fe.setVisibility(8);
                    }
                } else {
                    String uid2 = poiImageUploaderStruct.getUid();
                    if (uid2 != null && uid2.length() != 0 && (uploaderName = poiImageUploaderStruct.getUploaderName()) != null && uploaderName.length() != 0) {
                        c2217108fe.setVisibility(0);
                        PoiBundle poiBundle2 = c2217108fe.b;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("enter_from", "poi_cover_page");
                        PoiImageUploaderStruct poiImageUploaderStruct3 = c2217108fe.d;
                        if (poiImageUploaderStruct3 == null || (uid = poiImageUploaderStruct3.getUid()) == null) {
                            uid = "";
                        }
                        pairArr[1] = TuplesKt.to("to_user_id", uid);
                        PoiBundle poiBundle3 = c2217108fe.b;
                        if (poiBundle3 != null) {
                            str = poiBundle3.poiId;
                        }
                        pairArr[2] = TuplesKt.to("poi_id", str);
                        eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
                        C207613165w.LIZLLL(poiBundle2, "show_user_info", eventMapBuilderNewBuilder);
                        PoiImageUrlModel avatar = poiImageUploaderStruct.getAvatar();
                        if (avatar != null && (urlList = avatar.getUrlList()) != null && urlList.size() > 0) {
                            ImageView imageView2 = (ImageView) c2217108fe.LIZ(R.id.avatar);
                            if (imageView2 != null) {
                                imageView2.setVisibility(0);
                            }
                            FrescoHelper.LJIIJJI(C2227408hJ.LIZ(poiImageUploaderStruct.getAvatar()), (RemoteImageView) c2217108fe.LIZ(R.id.avatar));
                        } else {
                            ImageView imageView3 = (ImageView) c2217108fe.LIZ(R.id.avatar);
                            if (imageView3 != null) {
                                imageView3.setVisibility(8);
                            }
                        }
                        TextView textView2 = (TextView) c2217108fe.LIZ(R.id.r_5_res_0x7f0a7879);
                        if (textView2 != null) {
                            textView2.setText(poiImageUploaderStruct.getUploaderName());
                        }
                    } else {
                        c2217108fe.setVisibility(8);
                    }
                }
            } else {
                c2217108fe.setVisibility(8);
            }
        }
        View viewLIZ = c2217108fe.LIZ(R.id.avatar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS18S0200000_4(viewLIZ, c2217108fe, 291));
        View viewLIZ2 = c2217108fe.LIZ(R.id.r_5_res_0x7f0a7879);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS18S0200000_4(viewLIZ2, c2217108fe, 292));
        poiPreviewDialog.addIndicatorView(c2217108fe);
        poiPreviewDialog.show(((PoiUploadImgPreviewAdapter.PoiUploadImgPreviewViewHolder) aLambdaS227S0300000_4.l2).getPosition());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(CoroutineDispatcher coroutineDispatcher, Lifecycle lifecycle, C23438090f c23438090f, int i) {
        super(1);
        this.$t = i;
        this.l0 = coroutineDispatcher;
        this.l2 = lifecycle;
        this.l1 = c23438090f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, MediatorLiveData<Pair<String, String>> mediatorLiveData, Ref.ObjectRef<String> objectRef3) {
        super(1);
        this.$t = objectRef3;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = mediatorLiveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(C2261108mk c2261108mk, FloatingTagLayout floatingTagLayout, Ref.FloatRef floatRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2261108mk;
        this.l2 = floatingTagLayout;
        this.l1 = floatRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(CubeConfig cubeConfig, CubeConfig cubeConfig2, CubeInternalSchemaModel cubeInternalSchemaModel, Ref.ObjectRef<Throwable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = cubeConfig;
        this.l2 = cubeConfig2;
        this.l1 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(FeedStoryCommentListPresenter feedStoryCommentListPresenter, Activity activity, VideoCommentPageParam videoCommentPageParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedStoryCommentListPresenter;
        this.l0 = activity;
        this.l1 = videoCommentPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(FeedStoryCommentBarrageTextView feedStoryCommentBarrageTextView, Context context, VideoCommentPageParam videoCommentPageParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedStoryCommentBarrageTextView;
        this.l0 = context;
        this.l1 = videoCommentPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S0300000_4(RecommendVideoVH recommendVideoVH, AlbumInfoStruct albumInfoStruct, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = recommendVideoVH;
        this.l0 = albumInfoStruct;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS227S0300000_4(MediatorLiveData mediatorLiveData, MediatorLiveData<Object> mediatorLiveData2, Function2<Object, Object, Object> function2, LiveData<Object> liveData) {
        super(1);
        this.$t = liveData;
        this.l2 = mediatorLiveData;
        this.l0 = mediatorLiveData2;
        this.l1 = function2;
    }
}
