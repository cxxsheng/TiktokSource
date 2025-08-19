package kotlin.jvm.internal;

import X.AbstractC1023460cdB;
import X.AbstractC1069060doj;
import X.AbstractC1082920eB5;
import X.AbstractC1206910hP4;
import X.C039M;
import X.C03AR;
import X.C03AV;
import X.C03O0;
import X.C05WE;
import X.C0ME3;
import X.C0YN2;
import X.C0Z4H;
import X.C0Z4V;
import X.C0Z9Y;
import X.C0ZHL;
import X.C1068860doP;
import X.C1070760drT;
import X.C1071660dsv;
import X.C1084170eD6;
import X.C1104540ejx;
import X.C1163450gGy;
import X.C1163460gGz;
import X.C1163470gH0;
import X.C1164450gIa;
import X.C1166630gM6;
import X.C1166650gM8;
import X.C1167880gO7;
import X.C1172030gUo;
import X.C1181120gjT;
import X.C1181950gko;
import X.C1181960gkp;
import X.C1181970gkq;
import X.C1184050goC;
import X.C1189180gwT;
import X.C1189780gxR;
import X.C1189990gxm;
import X.C1190120gxz;
import X.C1191120gzb;
import X.C1197400h9j;
import X.C1200500hEj;
import X.C1200530hEm;
import X.C1200700hF3;
import X.C1201970hH6;
import X.C1202540hI1;
import X.C1202560hI3;
import X.C1202670hIE;
import X.C1203130hIy;
import X.C1203310hJG;
import X.C1203440hJT;
import X.C1203740hJx;
import X.C1203750hJy;
import X.C1203820hK5;
import X.C1204130hKa;
import X.C1205140hMD;
import X.C1205550hMs;
import X.C1205590hMw;
import X.C1206590hOY;
import X.C1208060hQv;
import X.C1211450hWO;
import X.C1211460hWP;
import X.C1213590hZq;
import X.C1219660hjd;
import X.C1219670hje;
import X.C1219720hjj;
import X.C1220030hkE;
import X.C1220130hkO;
import X.C1223360hpb;
import X.C1223510hpq;
import X.C1225560ht9;
import X.C1225570htA;
import X.C1225580htB;
import X.C1227770hwi;
import X.C1229100hyr;
import X.C1229400hzL;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1230020i0L;
import X.C1230060i0P;
import X.C1230080i0R;
import X.C1230110i0U;
import X.C1230170i0a;
import X.C1230350i0s;
import X.C1230400i0x;
import X.C1230420i0z;
import X.C1230580i1F;
import X.C1230950i1q;
import X.C1290650ja8;
import X.C158400cN;
import X.C1BCP;
import X.C1BH7;
import X.C1IUN;
import X.C2139408Jp;
import X.C2360451HLk;
import X.C3121012u;
import X.C519620KJh;
import X.C562600LvD;
import X.C817000VuZ;
import X.C817010Vua;
import X.C8398039t;
import X.C874120YAt;
import X.C877210YMq;
import X.C888640Ymp;
import X.C894550YwM;
import X.C895680YyB;
import X.C898510Z6o;
import X.C901950ZJu;
import X.InterfaceC1181730gkS;
import X.InterfaceC1183310gn0;
import X.InterfaceC1189960gxj;
import X.InterfaceC1197140h9J;
import X.InterfaceC1197390h9i;
import X.InterfaceC1200350hEU;
import X.InterfaceC1203780hK1;
import X.InterfaceC1203810hK4;
import X.InterfaceC1204300hKr;
import X.InterfaceC1204510hLC;
import X.InterfaceC1204520hLD;
import X.InterfaceC1206880hP1;
import X.InterfaceC1213620hZt;
import X.InterfaceC1222090hnY;
import X.InterfaceC1230530i1A;
import X.InterfaceC1231300i2P;
import X.InterfaceC1659530tB6;
import X.InterfaceC1992507kW;
import X.InterfaceC537170KvI;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import X.InterfaceC898280Z5r;
import X.InterpolatorC836940Wld;
import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.related_recommend.RelatedRecUIComponent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ai.viewmodel.ECAiSearchRequestViewModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.ISearchLuckyService;
import com.ss.android.ugc.aweme.deeplink.Task;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.viewmodel.SearchActionViewModel;
import com.ss.android.ugc.aweme.discover.model.AISearchBarStateViewModel;
import com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.FeedBoxBanner;
import com.ss.android.ugc.aweme.discover.model.FeedBoxBannerBackground;
import com.ss.android.ugc.aweme.discover.model.GradientStruct;
import com.ss.android.ugc.aweme.discover.model.ImgTextContent;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.SearchTaskDataResult;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryDTO;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPO;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugTabOrder;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedEnableFollowAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedFixedPanelAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.impl.DetailPagePanelFragmentV2;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.DPPC2FeedPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DPPC2FeedMonitorComponent;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DppFeatureUploadComponent;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPStickBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelRemoveRightArrowExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter.RelatedRecommendRecyclerAdapter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.FakeLoadingView;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant.SearchLongBarScene;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SuperellipseAlienationSearchBarView;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.AnimatedConstraintLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper;
import com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnairePresenter;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.DebugComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.DebugComponent$onViewCreated$2$invoke$$inlined$delayOnLifecycle$default$1;
import com.ss.android.ugc.aweme.qrcode.data.TargetFragment;
import com.ss.android.ugc.aweme.qrcode.ecom.ScanCommodityActivity;
import com.ss.android.ugc.aweme.qrcode.ecom.ScanCommodityNewActivity;
import com.ss.android.ugc.aweme.qrcode.view.QRCodeScanActivity;
import com.ss.android.ugc.aweme.qrcode.view.ScanFragment;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.LifeChannelGoldTaskExp;
import com.ss.android.ugc.aweme.search.ai.basecore.component.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent;
import com.ss.android.ugc.aweme.search.ai.data.AiPerformanceMobTrigger;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.SearchAiShareService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareLinkChannelModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareLinkParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareQrChannelModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareQrChannelPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiWebShareQrCodeParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiFragmentsSwitchPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiInputParamPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiSharePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.AiConversationDefaultViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiCommandHandleViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$onAllModulesAttached$2$1;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationHistoryViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.mob.SearchAiMobEventModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.performance.AiChatPerformanceModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream.AiStreamTypingStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.tts.AiTTSModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.api.back.SearchBackData;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.input.SearchAiFeedPauseEntrancePresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchPictureModule;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup;
import com.ss.android.ugc.aweme.search.experiment.SearchLongBarExperienceOpt;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardDialog;
import com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment;
import com.ss.android.ugc.aweme.search.halfscreen.DisplayUtils;
import com.ss.android.ugc.aweme.search.halfscreen.SearchResultCommodityFragmentForDialog;
import com.ss.android.ugc.aweme.search.halfscreen.SearchResultFragmentForDialog;
import com.ss.android.ugc.aweme.search.halfscreen.SlideUpMobEvent;
import com.ss.android.ugc.aweme.search.halfscreen.ViewStatus;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateSuggestDataAbility;
import com.ss.android.ugc.aweme.search.mob.SimilarCommodityMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagPitayaConfig;
import com.ss.android.ugc.aweme.search.vision.FindSimilarSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchDialogFragment;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.FindSimilarSearchFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.FindSimilarSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.FindSimilarSearchV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchDialogV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.ui.gs.DeconstructGuideSearchModule;
import com.ss.android.ugc.aweme.search.voice.module.VosTrackerModule;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import defpackage.SearchAiStreamControlVM;
import defpackage.SearchComponent;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ALambdaS499S0200000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchAiStreamControlVM searchAiStreamControlVM, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchAiStreamControlVM;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(SearchAiStreamControlVM searchAiStreamControlVM, SearchAiStreamControlVM searchAiStreamControlVM2, Ref.ObjectRef<FeedStructModel> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = searchAiStreamControlVM;
        this.l0 = searchAiStreamControlVM2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchComponent searchComponent, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchComponent;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C2139408Jp c2139408Jp, SearchLongBarBaseView searchLongBarBaseView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2139408Jp;
        this.l1 = searchLongBarBaseView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C0ZHL c0zhl, SearchAiLegacyFeedViewModule searchAiLegacyFeedViewModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zhl;
        this.l1 = searchAiLegacyFeedViewModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C0ZHL c0zhl, ConversationLoadHistoryModule conversationLoadHistoryModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zhl;
        this.l1 = conversationLoadHistoryModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C0ZHL c0zhl, AiTTSModule aiTTSModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0zhl;
        this.l1 = aiTTSModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1068860doP c1068860doP, C1071660dsv c1071660dsv, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1068860doP;
        this.l1 = c1071660dsv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1071660dsv c1071660dsv, C1068860doP c1068860doP, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1071660dsv;
        this.l0 = c1068860doP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(C1164450gIa c1164450gIa, C1164450gIa c1164450gIa2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = c1164450gIa;
        this.l0 = c1164450gIa2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1191120gzb c1191120gzb, C1200700hF3 c1200700hF3, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1191120gzb;
        this.l1 = c1200700hF3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1197400h9j c1197400h9j, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1197400h9j;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1200530hEm c1200530hEm, C1203130hIy c1203130hIy, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1200530hEm;
        this.l0 = c1203130hIy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1200530hEm c1200530hEm, AiFragmentsSwitchPresenter aiFragmentsSwitchPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1200530hEm;
        this.l1 = aiFragmentsSwitchPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1220030hkE c1220030hkE, SearchAiShareLinkChannelModel searchAiShareLinkChannelModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1220030hkE;
        this.l0 = searchAiShareLinkChannelModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(InterfaceC1222090hnY interfaceC1222090hnY, DuxPopover duxPopover, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1222090hnY;
        this.l1 = duxPopover;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1225570htA c1225570htA, SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1225570htA;
        this.l1 = superellipseAlienationSearchBarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1230350i0s c1230350i0s, C1223510hpq c1223510hpq, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1230350i0s;
        this.l0 = c1223510hpq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(C1230420i0z c1230420i0z, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1230420i0z;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(InterfaceC1659530tB6 interfaceC1659530tB6, SearchLongBarComponent searchLongBarComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
        this.l1 = searchLongBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(Context context, RouteIntent routeIntent, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = routeIntent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(Context context, LPPSearchPictureModule lPPSearchPictureModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = lPPSearchPictureModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(View view, SearchResultCommodityFragmentForDialog searchResultCommodityFragmentForDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = searchResultCommodityFragmentForDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ImageView imageView, PhotoSearchDialogFragment photoSearchDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = imageView;
        this.l1 = photoSearchDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ImageView imageView, PhotoSearchDialogV1Fragment photoSearchDialogV1Fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = imageView;
        this.l1 = photoSearchDialogV1Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(Call call, Call<C1290650ja8> call2, InterfaceC1230530i1A interfaceC1230530i1A) {
        super(1);
        this.$t = interfaceC1230530i1A;
        this.l1 = call;
        this.l0 = call2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SmartRoute smartRoute, SearchAiFeedPauseEntrancePresenter searchAiFeedPauseEntrancePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = smartRoute;
        this.l1 = searchAiFeedPauseEntrancePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SmartRefreshLayout smartRefreshLayout, RelatedRecUIComponent relatedRecUIComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = smartRefreshLayout;
        this.l1 = relatedRecUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ECAiSearchRequestViewModel eCAiSearchRequestViewModel, SearchResultParam searchResultParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCAiSearchRequestViewModel;
        this.l0 = searchResultParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ISearchLuckyService iSearchLuckyService, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = iSearchLuckyService;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(AISearchBarStateViewModel aISearchBarStateViewModel, SearchResultFragment searchResultFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = aISearchBarStateViewModel;
        this.l1 = searchResultFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(AbsCrossDeviceSearchHistoryManager absCrossDeviceSearchHistoryManager, SearchHistoryDTO searchHistoryDTO, int i) {
        super(1);
        this.$t = i;
        this.l1 = absCrossDeviceSearchHistoryManager;
        this.l0 = searchHistoryDTO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(AbsCrossDeviceSearchHistoryManager absCrossDeviceSearchHistoryManager, AbsCrossDeviceSearchHistoryManager absCrossDeviceSearchHistoryManager2, List<SearchHistoryPO> list) {
        super(1);
        this.$t = list;
        this.l1 = absCrossDeviceSearchHistoryManager;
        this.l0 = absCrossDeviceSearchHistoryManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(FeedBoxBanner feedBoxBanner, SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedBoxBanner;
        this.l1 = searchCommodityFeedBoxBannerViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchIntermediateViewModel searchIntermediateViewModel, SearchNewGoldTaskViewModel searchNewGoldTaskViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchIntermediateViewModel;
        this.l1 = searchNewGoldTaskViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchSugEntity searchSugEntity, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchSugEntity;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchResultFragment searchResultFragment, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchResultFragment;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(FoldCardManager foldCardManager, FoldCardManager foldCardManager2, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l1 = foldCardManager;
        this.l0 = foldCardManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(DetailPagePanelFragmentV2 detailPagePanelFragmentV2, DetailPagePanelLayout detailPagePanelLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = detailPagePanelFragmentV2;
        this.l0 = detailPagePanelLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(DetailPagePanelParams detailPagePanelParams, DPPStickBarPresenter dPPStickBarPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = detailPagePanelParams;
        this.l1 = dPPStickBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(DPPC2FeedPresenter dPPC2FeedPresenter, InterfaceC1231300i2P interfaceC1231300i2P, int i) {
        super(1);
        this.$t = i;
        this.l1 = dPPC2FeedPresenter;
        this.l0 = interfaceC1231300i2P;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(Aweme aweme, C2FeedQuestionnairePresenter c2FeedQuestionnairePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = c2FeedQuestionnairePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter, DetailPagePanelFlow detailPagePanelFlow, int i) {
        super(1);
        this.$t = i;
        this.l1 = relatedRecommendRecyclerAdapter;
        this.l0 = detailPagePanelFlow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchLongBarComponent searchLongBarComponent, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchLongBarComponent;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchLongBarBaseView searchLongBarBaseView, C2139408Jp c2139408Jp, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchLongBarBaseView;
        this.l0 = c2139408Jp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ScanCommodityActivity scanCommodityActivity, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = scanCommodityActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(QRCodeScanActivity qRCodeScanActivity, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = qRCodeScanActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(AiCardClientDataHolder aiCardClientDataHolder, SearchAiStreamControlManageVM searchAiStreamControlManageVM, int i) {
        super(1);
        this.$t = i;
        this.l0 = aiCardClientDataHolder;
        this.l1 = searchAiStreamControlManageVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(AiCardClientDataHolder aiCardClientDataHolder, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = aiCardClientDataHolder;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter, SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter2, Function0<Boolean> function0) {
        super(1);
        this.$t = function0;
        this.l1 = searchAiShareQrChannelPresenter;
        this.l0 = searchAiShareQrChannelPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(AiInputParamPresenter aiInputParamPresenter, C1202670hIE c1202670hIE, int i) {
        super(1);
        this.$t = i;
        this.l1 = aiInputParamPresenter;
        this.l0 = c1202670hIE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(AiSharePresenter aiSharePresenter, C1203130hIy c1203130hIy, int i) {
        super(1);
        this.$t = i;
        this.l1 = aiSharePresenter;
        this.l0 = c1203130hIy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(AiConversationDefaultViewModule aiConversationDefaultViewModule, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = aiConversationDefaultViewModule;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchAiCommandHandleViewModule searchAiCommandHandleViewModule, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchAiCommandHandleViewModule;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchAiLegacyFeedViewModule searchAiLegacyFeedViewModule, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchAiLegacyFeedViewModule;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ConversationHistoryViewModule conversationHistoryViewModule, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = conversationHistoryViewModule;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ConversationLoadHistoryModule conversationLoadHistoryModule, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = conversationLoadHistoryModule;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(ConversationLoadHistoryModule conversationLoadHistoryModule, ConversationLoadHistoryModule conversationLoadHistoryModule2, LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap) {
        super(1);
        this.$t = linkedHashMap;
        this.l1 = conversationLoadHistoryModule;
        this.l0 = conversationLoadHistoryModule2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchAiMobEventModule searchAiMobEventModule, C0ZHL c0zhl, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchAiMobEventModule;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(AiChatPerformanceModule aiChatPerformanceModule, AiPerformanceMobTrigger aiPerformanceMobTrigger, int i) {
        super(1);
        this.$t = i;
        this.l1 = aiChatPerformanceModule;
        this.l0 = aiPerformanceMobTrigger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchBackServiceImpl searchBackServiceImpl, SearchBackData searchBackData, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchBackServiceImpl;
        this.l0 = searchBackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(ECSearchParam eCSearchParam, ECSearchParam eCSearchParam2, Function1<? super C1181970gkq, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = eCSearchParam;
        this.l0 = eCSearchParam2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ECSearchRequestViewModel eCSearchRequestViewModel, SearchResultParam searchResultParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCSearchRequestViewModel;
        this.l0 = searchResultParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(GoodFilterBoardDialog goodFilterBoardDialog, GoodFilterBoardDialog goodFilterBoardDialog2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = goodFilterBoardDialog;
        this.l0 = goodFilterBoardDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(SearchGeneralAbstractFragment searchGeneralAbstractFragment, SearchGeneralAbstractFragment searchGeneralAbstractFragment2, InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0) {
        super(1);
        this.$t = interfaceC891850Ys0;
        this.l1 = searchGeneralAbstractFragment;
        this.l0 = searchGeneralAbstractFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchResultFragmentForDialog searchResultFragmentForDialog, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchResultFragmentForDialog;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(SearchIntermediateSuggestDataAbility searchIntermediateSuggestDataAbility, AnnieXLynxView annieXLynxView, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchIntermediateSuggestDataAbility;
        this.l0 = annieXLynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(FindSimilarSearchResultFragment findSimilarSearchResultFragment, CommodityResultParam commodityResultParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = findSimilarSearchResultFragment;
        this.l0 = commodityResultParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(PhotoSearchResultFragment photoSearchResultFragment, CommodityResultParam commodityResultParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = photoSearchResultFragment;
        this.l0 = commodityResultParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(FindSimilarSearchResultV1Fragment findSimilarSearchResultV1Fragment, CommodityResultParam commodityResultParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = findSimilarSearchResultV1Fragment;
        this.l0 = commodityResultParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(PhotoSearchResultV1Fragment photoSearchResultV1Fragment, CommodityResultParam commodityResultParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = photoSearchResultV1Fragment;
        this.l0 = commodityResultParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(DeconstructGuideSearchModule deconstructGuideSearchModule, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = deconstructGuideSearchModule;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(VosTrackerModule vosTrackerModule, VosTrackerModule vosTrackerModule2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = vosTrackerModule;
        this.l0 = vosTrackerModule2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(Function1 function1, Function1<? super Pair<String, ? extends SearchResultParam>, Boolean> function12, SearchActionViewModel searchActionViewModel) {
        super(1);
        this.$t = searchActionViewModel;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = interfaceC537170KvI;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ((AiInputParamPresenter) aLambdaS499S0200000_26.l1).LLJJL((C1202670hIE) aLambdaS499S0200000_26.l0, (C1202560hI3) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ((SearchIntermediateSuggestDataAbility) aLambdaS499S0200000_26.l1).LJIJI((C1167880gO7) obj, (AnnieXLynxView) aLambdaS499S0200000_26.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.ugc.android.cachalot.core.model.FeedStructModel, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ?? it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getId(), ((SearchAiStreamControlVM) aLambdaS499S0200000_26.l1).LIZJ)) {
            ((Ref.ObjectRef) aLambdaS499S0200000_26.l0).element = it;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        if (((C1200530hEm) aLambdaS499S0200000_26.l0).c) {
            C519620KJh.LIZ(((AiFragmentsSwitchPresenter) aLambdaS499S0200000_26.l1).getQContext().activity());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        C1203130hIy c1203130hIy;
        if (((C1200530hEm) aLambdaS499S0200000_26.l1).c && (c1203130hIy = (C1203130hIy) aLambdaS499S0200000_26.l0) != null) {
            c1203130hIy.Yk1(null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        AiCardClientDataHolder data = (AiCardClientDataHolder) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        AiChatPerformanceModule aiChatPerformanceModule = (AiChatPerformanceModule) aLambdaS499S0200000_26.l1;
        AiPerformanceMobTrigger aiPerformanceMobTrigger = (AiPerformanceMobTrigger) aLambdaS499S0200000_26.l0;
        aiChatPerformanceModule.getClass();
        C1205550hMs.LJII(data.LIZIZ(), data, aiPerformanceMobTrigger, null, 4);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Activity activity = (Activity) obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        SearchBackServiceImpl searchBackServiceImpl = (SearchBackServiceImpl) aLambdaS499S0200000_26.l1;
        SearchBackData searchBackData = (SearchBackData) aLambdaS499S0200000_26.l0;
        searchBackServiceImpl.getClass();
        return new C1230950i1q(activity, searchBackData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ICommonSearchService execute = (ICommonSearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return Boolean.valueOf(C1189780gxR.LIZJ.onInterceptRoute((Context) aLambdaS499S0200000_26.l0, (RouteIntent) aLambdaS499S0200000_26.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return Boolean.valueOf(C1189780gxR.LIZJ.LIZLLL((Context) aLambdaS499S0200000_26.l0, (RouteIntent) aLambdaS499S0200000_26.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((GoodFilterBoardDialog) aLambdaS499S0200000_26.l1).curAnimator = null;
        ((Function0) aLambdaS499S0200000_26.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!AnswerUtilsKt.LJIIIIZZ(it) || Intrinsics.areEqual(((SearchAiStreamControlVM) aLambdaS499S0200000_26.l1).LIZ.LIZLLL().get(it.getId()), Boolean.TRUE)) {
            ((Ref.BooleanRef) aLambdaS499S0200000_26.l0).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null && ((Boolean) ((Function1) aLambdaS499S0200000_26.l0).invoke(pair)).booleanValue()) {
            ((SearchActionViewModel) aLambdaS499S0200000_26.l1).a.setValue(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ((AbsCrossDeviceSearchHistoryManager) aLambdaS499S0200000_26.l1).LJIILL((List) aLambdaS499S0200000_26.l0);
        String strLJIJJLI = ((AbsCrossDeviceSearchHistoryManager) aLambdaS499S0200000_26.l1).LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbsCrossDeviceSearchHistoryManager) aLambdaS499S0200000_26.l1).currentUserId);
        sb.append(" clearCloudSearchHistory success");
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ((AbsCrossDeviceSearchHistoryManager) aLambdaS499S0200000_26.l1).LJIILL((List) aLambdaS499S0200000_26.l0);
        String strLJIJJLI = ((AbsCrossDeviceSearchHistoryManager) aLambdaS499S0200000_26.l1).LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbsCrossDeviceSearchHistoryManager) aLambdaS499S0200000_26.l1).currentUserId);
        sb.append(" deleteCloudSearchHistory success, deletedList: ");
        sb.append((List) aLambdaS499S0200000_26.l0);
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String strLJIJJLI = ((AbsCrossDeviceSearchHistoryManager) aLambdaS499S0200000_26.l1).LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbsCrossDeviceSearchHistoryManager) aLambdaS499S0200000_26.l1).currentUserId);
        sb.append(" pushSearchHistory ");
        sb.append((SearchHistoryDTO) aLambdaS499S0200000_26.l0);
        sb.append(" fail msg: ");
        sb.append((String) obj);
        C1181120gjT.LIZJ(strLJIJJLI, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String id;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Word wordLJI = ((SearchSugEntity) aLambdaS499S0200000_26.l1).LJI();
        String str = "";
        if (wordLJI == null || (id = wordLJI.getId()) == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ((FragmentActivity) aLambdaS499S0200000_26.l0).c;
        if (str2 != null) {
            str = str2;
        }
        it.put("recommend_word_session_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0 && !Intrinsics.areEqual(((AISearchBarStateViewModel) aLambdaS499S0200000_26.l0).al1(), num)) {
            ((SearchResultFragment) aLambdaS499S0200000_26.l1).fW();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) throws Throwable {
        List<Aweme> items;
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SsResponse<FeedItemList> ssResponseLIZ = C1BH7.LIZ((Call) aLambdaS499S0200000_26.l1, it, (InterfaceC1230530i1A) aLambdaS499S0200000_26.l0);
        FeedItemList feedItemListBody = null;
        if (ssResponseLIZ != null && (feedItemListBody = ssResponseLIZ.body()) != null && (((items = feedItemListBody.getItems()) == null || items.isEmpty()) && feedItemListBody != null && feedItemListBody.getHasMore() == 1)) {
            throw new Throwable("chunk items is null");
        }
        return feedItemListBody;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DPPC2FeedPresenter dPPC2FeedPresenter = (DPPC2FeedPresenter) aLambdaS499S0200000_26.l1;
            if (!dPPC2FeedPresenter.f9850t) {
                DPPC2FeedPresenter.LJJJLL((InterfaceC1231300i2P) aLambdaS499S0200000_26.l0, dPPC2FeedPresenter, new C1229730hzs(new C1BCP((String) null, (String) null, (String) null, 15)));
                ((DPPC2FeedPresenter) aLambdaS499S0200000_26.l1).f9850t = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        DetailPagePausePanelLayout.DetailPagePausePanelState detailPagePausePanelState = (DetailPagePausePanelLayout.DetailPagePausePanelState) obj;
        if (detailPagePausePanelState != null && C1229100hyr.LIZ[detailPagePausePanelState.ordinal()] == 1) {
            DPPC2FeedPresenter dPPC2FeedPresenter = (DPPC2FeedPresenter) aLambdaS499S0200000_26.l1;
            if (dPPC2FeedPresenter.f9850t) {
                DPPC2FeedPresenter.LJJJLL((InterfaceC1231300i2P) aLambdaS499S0200000_26.l0, dPPC2FeedPresenter, new C1229680hzn(new C1230080i0R(null, 3)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            View view = ((C1230580i1F) aLambdaS499S0200000_26.l1).y;
            if (view != null) {
                view.setVisibility(8);
            }
            if (!((BaseDataFlowViewModel.a) aLambdaS499S0200000_26.l0).LIZ()) {
                RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter = ((C1230580i1F) aLambdaS499S0200000_26.l1).x;
                if (relatedRecommendRecyclerAdapter != null) {
                    relatedRecommendRecyclerAdapter.LLLLLLLLLL();
                }
            } else {
                RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter2 = ((C1230580i1F) aLambdaS499S0200000_26.l1).x;
                if (relatedRecommendRecyclerAdapter2 != null) {
                    relatedRecommendRecyclerAdapter2.resetLoadMoreState();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        C0ME3 loadMoreFooter = (C0ME3) obj;
        Intrinsics.checkNotNullParameter(loadMoreFooter, "$this$loadMoreFooter");
        Context context = loadMoreFooter.getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        C1068860doP c1068860doP = (C1068860doP) aLambdaS499S0200000_26.l0;
        return new C1229400hzL(context, c1068860doP.LIZIZ, c1068860doP.LIZ.getEventType(), ((C1071660dsv) aLambdaS499S0200000_26.l1).F);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        DetailPagePanelFlow detailPagePanelFlow;
        List<Aweme> listNl1;
        Aweme aweme;
        if (((Boolean) obj).booleanValue() && (detailPagePanelFlow = ((C1230350i0s) aLambdaS499S0200000_26.l1).j) != null && (listNl1 = detailPagePanelFlow.nl1()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl1, 0)) != null) {
            C1223510hpq c1223510hpq = (C1223510hpq) aLambdaS499S0200000_26.l0;
            c1223510hpq.getClass();
            c1223510hpq.c = aweme;
            c1223510hpq.notifyItemInserted(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SearchLongBarComponent searchLongBarComponent = (SearchLongBarComponent) aLambdaS499S0200000_26.l1;
            if (searchLongBarComponent.o == 0) {
                searchLongBarComponent.o = AppMonitor.INSTANCE.getLastTimeEnterBackground();
            }
        } else {
            SearchLongBarComponent searchLongBarComponent2 = (SearchLongBarComponent) aLambdaS499S0200000_26.l1;
            searchLongBarComponent2.LJL(new ALambdaS499S0200000_26((InterfaceC1659530tB6) aLambdaS499S0200000_26.l0, searchLongBarComponent2, 33));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        C1230020i0L components = (C1230020i0L) obj;
        Intrinsics.checkNotNullParameter(components, "$this$components");
        components.LIZ(new RelatedRecUIComponent((C1071660dsv) aLambdaS499S0200000_26.l1));
        components.LIZ(new DPPC2FeedMonitorComponent(0));
        components.LIZIZ(new DppFeatureUploadComponent(((C1068860doP) aLambdaS499S0200000_26.l0).LIZIZ, true), SearchEntranceService.INSTANCE.getSearchC2VariableCollector().isEnable());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        FragmentTransaction fragmentTransactionBeginTransaction = ((ScanCommodityActivity) aLambdaS499S0200000_26.l1).getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        ((ScanCommodityActivity) aLambdaS499S0200000_26.l1).b.setArguments((Bundle) aLambdaS499S0200000_26.l0);
        fragmentTransactionBeginTransaction.replace(R.id.wuw, ((ScanCommodityActivity) aLambdaS499S0200000_26.l1).b);
        return Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        FragmentTransaction fragmentTransactionBeginTransaction = ((ScanCommodityNewActivity) aLambdaS499S0200000_26.l1).getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        ((ScanCommodityNewActivity) aLambdaS499S0200000_26.l1).b.setArguments((Bundle) aLambdaS499S0200000_26.l0);
        fragmentTransactionBeginTransaction.replace(R.id.wuw, ((ScanCommodityNewActivity) aLambdaS499S0200000_26.l1).b);
        return Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ((SmartRefreshLayout) aLambdaS499S0200000_26.l0).LJIL(UIUtils.px2dip(((RelatedRecUIComponent) aLambdaS499S0200000_26.l1).LJIILIIL().getContext(), ((Number) obj).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
            SearchAiShareService searchAiShareService = ((AiSharePresenter) aLambdaS499S0200000_26.l1).a;
            if (searchAiShareService != null) {
                searchAiShareService.LIZIZ(new ALambdaS857S0100000_26((C1203130hIy) aLambdaS499S0200000_26.l0, 587));
            }
        } else {
            SearchAiShareService searchAiShareService2 = ((AiSharePresenter) aLambdaS499S0200000_26.l1).a;
            if (searchAiShareService2 != null) {
                searchAiShareService2.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        FragmentActivity fragmentActivity;
        if (Intrinsics.areEqual(((ISearchLuckyService) aLambdaS499S0200000_26.l1).getTimerTaskStatus(), "0")) {
            C1200500hEj.LIZIZ("SearchAiLuckModule", "开启倒计时");
            ISearchLuckyService iSearchLuckyService = (ISearchLuckyService) aLambdaS499S0200000_26.l1;
            if (iSearchLuckyService != null) {
                Task task = Task.SEARCH_AI_TASK;
                C0ZHL c0zhl = (C0ZHL) aLambdaS499S0200000_26.l0;
                if (c0zhl != null) {
                    fragmentActivity = c0zhl.LIZJ;
                } else {
                    fragmentActivity = null;
                }
                iSearchLuckyService.showPendant(task, fragmentActivity);
            }
            ISearchLuckyService iSearchLuckyService2 = (ISearchLuckyService) aLambdaS499S0200000_26.l1;
            if (iSearchLuckyService2 != null) {
                iSearchLuckyService2.startTimingPendant(Task.SEARCH_AI_TASK);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        AiCardRenderInfo aiCardRenderInfoLIZ;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1205590hMw c1205590hMwLIZIZ = ((AiCardClientDataHolder) aLambdaS499S0200000_26.l0).LIZIZ();
        if (c1205590hMwLIZIZ != null && (aiCardRenderInfoLIZ = c1205590hMwLIZIZ.LIZ(it)) != null) {
            aiCardRenderInfoLIZ.setSub_card_rank(Integer.valueOf(((Ref.IntRef) aLambdaS499S0200000_26.l1).element));
        }
        ((Ref.IntRef) aLambdaS499S0200000_26.l1).element++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        AiCardRenderInfo aiCardRenderInfoLIZ;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1205590hMw c1205590hMwLIZIZ = ((AiCardClientDataHolder) aLambdaS499S0200000_26.l0).LIZIZ();
        if (c1205590hMwLIZIZ != null && (aiCardRenderInfoLIZ = c1205590hMwLIZIZ.LIZ(it)) != null) {
            aiCardRenderInfoLIZ.setSub_card_rank(Integer.valueOf(((Ref.IntRef) aLambdaS499S0200000_26.l1).element));
        }
        ((Ref.IntRef) aLambdaS499S0200000_26.l1).element++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1183310gn0 interfaceC1183310gn0 = ((ECAiSearchRequestViewModel) aLambdaS499S0200000_26.l1).l;
        if (interfaceC1183310gn0 != null) {
            th.getMessage();
            interfaceC1183310gn0.LJIIJ(2, (SearchResultParam) aLambdaS499S0200000_26.l0);
        }
        ((ECAiSearchRequestViewModel) aLambdaS499S0200000_26.l1).i.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1181730gkS interfaceC1181730gkS = ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).j;
        if (interfaceC1181730gkS != null) {
            interfaceC1181730gkS.LJI(2, -10086, th.getMessage(), null, (SearchResultParam) aLambdaS499S0200000_26.l0, th);
        }
        ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).h.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1181730gkS interfaceC1181730gkS = ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).j;
        if (interfaceC1181730gkS != null) {
            interfaceC1181730gkS.LJI(1, -10086, th.getMessage(), null, (SearchResultParam) aLambdaS499S0200000_26.l0, th);
        }
        ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).f.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String id;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Word wordLJI = ((SearchSugEntity) aLambdaS499S0200000_26.l1).LJI();
        String str = "";
        if (wordLJI == null || (id = wordLJI.getId()) == null) {
            id = "";
        }
        it.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ((FragmentActivity) aLambdaS499S0200000_26.l0).c;
        if (str2 != null) {
            str = str2;
        }
        it.put("recommend_word_session_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALog.d("ISearchLuckyService", "click close popover tip");
        InterfaceC1222090hnY interfaceC1222090hnY = (InterfaceC1222090hnY) aLambdaS499S0200000_26.l0;
        if (interfaceC1222090hnY != null) {
            interfaceC1222090hnY.LIZ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((DuxPopover) aLambdaS499S0200000_26.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Integer num = (Integer) obj;
        VideoItemParams videoItemParams = ((SearchGeneralAbstractFragment) aLambdaS499S0200000_26.l1).getVideoItemParams();
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && feedPlayerContext.LJIJ()) {
            SearchGeneralAbstractFragment searchGeneralAbstractFragment = (SearchGeneralAbstractFragment) aLambdaS499S0200000_26.l1;
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) aLambdaS499S0200000_26.l0;
            long jIntValue = num.intValue();
            searchGeneralAbstractFragment.getClass();
            SearchGeneralAbstractFragment.FV(interfaceC891850Ys0, jIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        CrashlyticsWrapper.log("SearchInterceptor", "syncLoadPlugin load success.");
        return Boolean.valueOf(C1IUN.LIZJ.onInterceptRoute((Context) aLambdaS499S0200000_26.l0, (RouteIntent) aLambdaS499S0200000_26.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String id;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        Word wordLJI = ((SearchSugEntity) aLambdaS499S0200000_26.l1).LJI();
        String str = "";
        if (wordLJI == null || (id = wordLJI.getId()) == null) {
            id = "";
        }
        map.put("recommend_word_id", id);
        String str2 = C888640Ymp.LIZ((FragmentActivity) aLambdaS499S0200000_26.l0).c;
        if (str2 != null) {
            str = str2;
        }
        map.put("recommend_word_session_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        FindSimilarSearchFragment findSimilarSearchFragment;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ImageView) aLambdaS499S0200000_26.l0).getAlpha() >= 0.5d && ((findSimilarSearchFragment = ((PhotoSearchDialogFragment) aLambdaS499S0200000_26.l1).fragment) == null || !findSimilarSearchFragment.uV().isAdded() || !findSimilarSearchFragment.uV().handleBackPressed())) {
            ((PhotoSearchDialogFragment) aLambdaS499S0200000_26.l1).back(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        FindSimilarSearchV1Fragment findSimilarSearchV1Fragment;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ImageView) aLambdaS499S0200000_26.l0).getAlpha() >= 0.5d && ((findSimilarSearchV1Fragment = ((PhotoSearchDialogV1Fragment) aLambdaS499S0200000_26.l1).fragment) == null || !findSimilarSearchV1Fragment.uV().isAdded() || !findSimilarSearchV1Fragment.uV().handleBackPressed())) {
            ((PhotoSearchDialogV1Fragment) aLambdaS499S0200000_26.l1).back(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1 && !((VosTrackerModule) aLambdaS499S0200000_26.l1).LIZ.LIZLLL().Cl1()) {
            ((Function0) aLambdaS499S0200000_26.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SugTabOrder sugTabOrder;
        SearchResultParam requestParam = (SearchResultParam) obj;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Function1 function1 = (Function1) aLambdaS499S0200000_26.l1;
        if (function1 != null) {
            function1.invoke(requestParam);
        }
        SugExtraInfo sugExtraInfoLJ = ((SearchSugEntity) aLambdaS499S0200000_26.l0).LJ();
        if (sugExtraInfoLJ != null && (sugTabOrder = sugExtraInfoLJ.getSugTabOrder()) != null) {
            String tabType = sugTabOrder.getTabType();
            if (tabType != null) {
                requestParam.targetTab = tabType;
            }
            Integer newIndex = sugTabOrder.getNewIndex();
            if (newIndex != null && newIndex.intValue() >= 0) {
                requestParam.dynamicTabSort = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(newIndex, sugTabOrder.getTabType()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchIntermediateViewModel searchIntermediateViewModel;
        SearchIntermediateViewModel searchIntermediateViewModel2;
        if (((Boolean) obj).booleanValue() && (((searchIntermediateViewModel = ((SearchResultFragment) aLambdaS499S0200000_26.l1).A) != null && searchIntermediateViewModel.Bl1()) || ((searchIntermediateViewModel2 = ((SearchResultFragment) aLambdaS499S0200000_26.l1).A) != null && searchIntermediateViewModel2.Gl1()))) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((FragmentActivity) aLambdaS499S0200000_26.l0).getWindow());
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS499S0200000_26.l0;
            final SearchResultFragment searchResultFragment = (SearchResultFragment) aLambdaS499S0200000_26.l1;
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0gFe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow());
                    final SearchResultFragment searchResultFragment2 = searchResultFragment;
                    TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, new Runnable() { // from class: X.0gFd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            searchResultFragment2.setSoftInputMode(5);
                        }
                    });
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        DetailPagePausePanelLayout.DetailPagePausePanelState value;
        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData;
        if (((Boolean) obj).booleanValue()) {
            DPPC2FeedPresenter dPPC2FeedPresenter = (DPPC2FeedPresenter) aLambdaS499S0200000_26.l1;
            if (dPPC2FeedPresenter.f9850t) {
                DPPC2FeedPresenter.LJJJLL((InterfaceC1231300i2P) aLambdaS499S0200000_26.l0, dPPC2FeedPresenter, new C1229680hzn(new C1230080i0R(null, 3)));
            }
        } else {
            DetailPagePausePanelLayout.DetailPagePausePanelState detailPagePausePanelState = DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_EXPANDED;
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((DPPC2FeedPresenter) aLambdaS499S0200000_26.l1).LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.u) != null) {
                value = qArchLiveData.getValue();
            } else {
                value = null;
            }
            if (detailPagePausePanelState == value) {
                DPPC2FeedPresenter.LJJJLL((InterfaceC1231300i2P) aLambdaS499S0200000_26.l0, (DPPC2FeedPresenter) aLambdaS499S0200000_26.l1, new C1229730hzs(new C1BCP((String) null, (String) null, (String) null, 15)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            TextView textView = ((C1230580i1F) aLambdaS499S0200000_26.l1).w;
            if (textView != null) {
                textView.setVisibility(0);
            }
            View view = ((C1230580i1F) aLambdaS499S0200000_26.l1).y;
            if (view != null) {
                view.setVisibility(8);
            }
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            final C1230580i1F c1230580i1F = (C1230580i1F) aLambdaS499S0200000_26.l1;
            alphaAnimation.setDuration(1000L);
            alphaAnimation.setInterpolator(new InterpolatorC836940Wld(9));
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0i1G
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    FakeLoadingView fakeLoadingView = c1230580i1F.u;
                    if (fakeLoadingView != null) {
                        fakeLoadingView.setVisibility(8);
                    }
                }
            });
            FakeLoadingView fakeLoadingView = c1230580i1F.u;
            if (fakeLoadingView != null) {
                fakeLoadingView.startAnimation(alphaAnimation);
            }
            if (!((BaseDataFlowViewModel.a) aLambdaS499S0200000_26.l0).LIZ()) {
                RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter = ((C1230580i1F) aLambdaS499S0200000_26.l1).x;
                if (relatedRecommendRecyclerAdapter != null) {
                    relatedRecommendRecyclerAdapter.LLLLLLLLLL();
                }
            } else {
                RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter2 = ((C1230580i1F) aLambdaS499S0200000_26.l1).x;
                if (relatedRecommendRecyclerAdapter2 != null) {
                    relatedRecommendRecyclerAdapter2.resetLoadMoreState();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        List<? extends Object> arrayList;
        Collection collection;
        FlowAwemeSet flowAwemeSet = (FlowAwemeSet) obj;
        if (flowAwemeSet == null || (collection = flowAwemeSet.LIZIZ) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList(collection)) == null) {
            arrayList = new ArrayList<>();
        }
        RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter = (RelatedRecommendRecyclerAdapter) aLambdaS499S0200000_26.l1;
        relatedRecommendRecyclerAdapter.A = relatedRecommendRecyclerAdapter.D;
        relatedRecommendRecyclerAdapter.D = arrayList;
        DiffUtil.calculateDiff(relatedRecommendRecyclerAdapter.E).dispatchUpdatesTo(relatedRecommendRecyclerAdapter);
        int size = arrayList.size();
        RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter2 = (RelatedRecommendRecyclerAdapter) aLambdaS499S0200000_26.l1;
        if (size != relatedRecommendRecyclerAdapter2.C) {
            relatedRecommendRecyclerAdapter2.C = arrayList.size();
            ((RelatedRecommendRecyclerAdapter) aLambdaS499S0200000_26.l1).B = 0;
        } else {
            relatedRecommendRecyclerAdapter2.C = arrayList.size();
            if (((RelatedRecommendRecyclerAdapter) aLambdaS499S0200000_26.l1).C != 0) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RelatedRecommendRecyclerAdapter$1$1_invoke");
                final RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter3 = (RelatedRecommendRecyclerAdapter) aLambdaS499S0200000_26.l1;
                final DetailPagePanelFlow detailPagePanelFlow = (DetailPagePanelFlow) aLambdaS499S0200000_26.l0;
                transmitHandler.post(new Runnable() { // from class: X.0i14
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter4 = relatedRecommendRecyclerAdapter3;
                        int i = relatedRecommendRecyclerAdapter4.B + 1;
                        relatedRecommendRecyclerAdapter4.B = i;
                        if (i < 2) {
                            detailPagePanelFlow.rl1(null);
                        } else {
                            detailPagePanelFlow.xl1();
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        int iAreEqual;
        String str;
        QLiveData<Boolean> qLiveData;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1230400i0x c1230400i0x = ((C1230420i0z) aLambdaS499S0200000_26.l1).q;
        if (c1230400i0x != null && (qLiveData = c1230400i0x.e) != null) {
            iAreEqual = Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        it.appendParam("is_window_show", iAreEqual);
        it.appendParam("displayed_title", ((C1230420i0z) aLambdaS499S0200000_26.l1).r.LIZJ());
        if (((C1230420i0z) aLambdaS499S0200000_26.l1).r.LIZIZ() > 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        it.appendParam("is_title_cut", str);
        it.appendParam("aweme_type", ((Aweme) aLambdaS499S0200000_26.l0).getAwemeType());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchLongBarViewModel it = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int feedType = ((InterfaceC1659530tB6) aLambdaS499S0200000_26.l0).getFeedParamP().getFeedType();
        it.getClass();
        if (C03AV.LIZ() && feedType == 0) {
            long lastTimeEnterForeground = AppMonitor.INSTANCE.getLastTimeEnterForeground();
            long j = ((SearchLongBarComponent) aLambdaS499S0200000_26.l1).o;
            if (j != 0 && lastTimeEnterForeground != 0 && lastTimeEnterForeground - j > ((C1225560ht9) SearchLongBarExperienceOpt.LIZIZ.getValue()).LIZ() * 1000 && C03O0.LIZ()) {
                it.e = Integer.valueOf(((SearchLongBarComponent) aLambdaS499S0200000_26.l1).LJJLIL());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchLongBarViewModel viewModel = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        int i = ((C2139408Jp) aLambdaS499S0200000_26.l0).LIZ;
        C1225580htB c1225580htB = new C1225580htB(false, i);
        SearchLongBarBaseView searchLongBarBaseView = (SearchLongBarBaseView) aLambdaS499S0200000_26.l1;
        viewModel.l.setValue(c1225580htB);
        EventBusWrapper.postSticky(c1225580htB);
        String tag = searchLongBarBaseView.getTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(searchLongBarBaseView.getClass()).getSimpleName());
        sb.append(", showing: false, event: ");
        sb.append(i);
        CrashlyticsWrapper.log(4, tag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchLongBarViewModel viewModel = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String str = ((C1225570htA) aLambdaS499S0200000_26.l0).LIZJ;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(((C1225570htA) aLambdaS499S0200000_26.l0).LIZJ, viewModel.Yk1())) {
            SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView = (SuperellipseAlienationSearchBarView) aLambdaS499S0200000_26.l1;
            C1225570htA c1225570htA = (C1225570htA) aLambdaS499S0200000_26.l0;
            String str2 = c1225570htA.LIZLLL;
            String wordsContent = c1225570htA.LIZJ;
            String str3 = c1225570htA.LJ;
            String str4 = c1225570htA.LJFF;
            superellipseAlienationSearchBarView.getClass();
            Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", superellipseAlienationSearchBarView.LIZJ(str2, wordsContent, str3, str4), "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView", "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView", "trendingWordsShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        viewModel.al1(((C1225570htA) aLambdaS499S0200000_26.l0).LIZ.getCode());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) throws JSONException {
        Pair<Integer, Integer> pairInvoke;
        SearchTaskDataResult searchTaskDataResult = (SearchTaskDataResult) obj;
        C1166630gM6 c1166630gM6 = C1166650gM8.d;
        if (searchTaskDataResult == null) {
            if (c1166630gM6 != null) {
                c1166630gM6.LJJII(-1);
            }
        } else {
            C1166630gM6 c1166630gM6LIZ = searchTaskDataResult.LIZ();
            if (c1166630gM6LIZ != null) {
                SearchIntermediateViewModel searchIntermediateViewModel = (SearchIntermediateViewModel) aLambdaS499S0200000_26.l0;
                SearchNewGoldTaskViewModel searchNewGoldTaskViewModel = (SearchNewGoldTaskViewModel) aLambdaS499S0200000_26.l1;
                C1166650gM8 c1166650gM8 = C1166650gM8.a;
                C1166650gM8.LIZ(c1166630gM6LIZ, Integer.valueOf(c1166630gM6LIZ.LJIIIIZZ()), true);
                c1166630gM6LIZ.LJJII(c1166630gM6LIZ.LJIIIIZZ());
                if (!C1104540ejx.LIZ()) {
                    JSONObject jSONObjectLIZJ = SearchRefactorGoldHelper.LIZJ(null, c1166630gM6LIZ, null, 5);
                    if (LifeChannelGoldTaskExp.enable() && (pairInvoke = searchIntermediateViewModel.kl1().invoke()) != null) {
                        jSONObjectLIZJ.put("search_tv_left", pairInvoke.getFirst().intValue());
                        jSONObjectLIZJ.put("search_tv_right", pairInvoke.getSecond().intValue());
                    }
                    Function1<JSONObject, Unit> function1Al1 = searchNewGoldTaskViewModel.al1();
                    if (function1Al1 != null) {
                        function1Al1.invoke(jSONObjectLIZJ);
                    }
                }
                searchNewGoldTaskViewModel.getClass();
                SearchNewGoldTaskViewModel.Yk1(searchIntermediateViewModel);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        C1230110i0U event = (C1230110i0U) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1230060i0P.LIZ[event.LIZIZ.ordinal()] == 1) {
            DebugComponent debugComponent = (DebugComponent) aLambdaS499S0200000_26.l1;
            if (!debugComponent.b) {
                debugComponent.b = true;
                C05WE c05we = (C05WE) aLambdaS499S0200000_26.l0;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(c05we);
                if (lifecycleOwner != null) {
                    BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycleOwner.getLifecycle()), main, null, new DebugComponent$onViewCreated$2$invoke$$inlined$delayOnLifecycle$default$1(1000L, null, c05we), 2, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchAiShareLinkParams searchAiShareLinkParams;
        AbstractC1082920eB5 abstractC1082920eB5;
        C1084170eD6 c1084170eD6;
        C1211450hWO c1211450hWO = (C1211450hWO) obj;
        if (c1211450hWO == null) {
            AbstractC1069060doj abstractC1069060doj = ((C1220030hkE) aLambdaS499S0200000_26.l1).a0().l;
            if ((abstractC1069060doj instanceof AbstractC1082920eB5) && (abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj) != null && (c1084170eD6 = abstractC1082920eB5.LJI) != null) {
                c1084170eD6.LIZ(((C1220030hkE) aLambdaS499S0200000_26.l1).d, false);
            }
        } else {
            SearchAiShareLinkChannelModel searchAiShareLinkChannelModel = (SearchAiShareLinkChannelModel) aLambdaS499S0200000_26.l0;
            if (searchAiShareLinkChannelModel != null && (searchAiShareLinkParams = searchAiShareLinkChannelModel.y) != null) {
                searchAiShareLinkParams.LIZ = c1211450hWO;
            }
            AbstractC1069060doj abstractC1069060doj2 = ((C1220030hkE) aLambdaS499S0200000_26.l1).a0().l;
            if (abstractC1069060doj2 != null) {
                LinkDefaultSharePackage linkDefaultSharePackageLIZ = C1211460hWP.LIZ(c1211450hWO, ((C1220030hkE) aLambdaS499S0200000_26.l1).d);
                Intrinsics.checkNotNullParameter(linkDefaultSharePackageLIZ, "<set-?>");
                abstractC1069060doj2.LIZIZ = linkDefaultSharePackageLIZ;
            }
            super/*X.0hkI*/.X();
            ((C1220030hkE) aLambdaS499S0200000_26.l1).getClass();
            Dialog dialog = ((C1220030hkE) aLambdaS499S0200000_26.l1).a0().e;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchAiStreamControlVM streamControl = (SearchAiStreamControlVM) obj;
        Intrinsics.checkNotNullParameter(streamControl, "streamControl");
        AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) aLambdaS499S0200000_26.l0;
        if (aiCardClientDataHolder == null || !Intrinsics.areEqual(streamControl.LIZ, aiCardClientDataHolder)) {
            SearchAiStreamViewModel searchAiStreamViewModelDl1 = ((SearchAiStreamControlManageVM) aLambdaS499S0200000_26.l1).dl1();
            Integer numValueOf = Integer.valueOf(streamControl.LIZ.a);
            MutableLiveData<AiStreamState> mutableLiveDataYk1 = searchAiStreamViewModelDl1.Yk1(numValueOf);
            if (mutableLiveDataYk1.getValue() == AiStreamState.TOKEN_ANALYZE || mutableLiveDataYk1.getValue() == AiStreamState.GENERATE_CONTENT) {
                searchAiStreamViewModelDl1.bl1(numValueOf, AiStreamState.PAUSE_FINISHED);
            }
            streamControl.LJI(false, true);
            streamControl.LIZ.LJI().clear();
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        C1203310hJG c1203310hJG;
        Object obj2;
        Object next;
        C1203310hJG c1203310hJG2;
        C1203740hJx c1203740hJxI0 = ((AiConversationDefaultViewModule) aLambdaS499S0200000_26.l1).I0();
        if (c1203740hJxI0 != null && (c1203310hJG = c1203740hJxI0.b) != null && !c1203310hJG.LIZJ((AiContextViewModel) ((AiConversationDefaultViewModule) aLambdaS499S0200000_26.l1).i.getValue(), Boolean.TRUE)) {
            Iterator<T> it = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
            while (true) {
                obj2 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1203810hK4) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1203810hK4) {
                obj2 = next;
            }
            InterfaceC1203810hK4 interfaceC1203810hK4 = (InterfaceC1203810hK4) obj2;
            if (interfaceC1203810hK4 != null) {
                interfaceC1203810hK4.resetData();
            }
            C1203740hJx c1203740hJxI02 = ((AiConversationDefaultViewModule) aLambdaS499S0200000_26.l1).I0();
            if (c1203740hJxI02 != null && (c1203310hJG2 = c1203740hJxI02.b) != null) {
                c1203310hJG2.LIZLLL(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchAiStreamControlManageVM searchAiStreamControlManageVML0;
        SearchAiStreamControlVM searchAiStreamControlVMCl1;
        Object obj2;
        Object next;
        String str = (String) obj;
        if (str != null && (searchAiStreamControlManageVML0 = ((SearchAiCommandHandleViewModule) aLambdaS499S0200000_26.l1).L0()) != null && (searchAiStreamControlVMCl1 = searchAiStreamControlManageVML0.cl1(str)) != null) {
            SearchAiCommandHandleViewModule searchAiCommandHandleViewModule = (SearchAiCommandHandleViewModule) aLambdaS499S0200000_26.l1;
            C0ZHL c0zhl = (C0ZHL) aLambdaS499S0200000_26.l0;
            InterfaceC1203780hK1 interfaceC1203780hK1J0 = searchAiCommandHandleViewModule.J0();
            if (interfaceC1203780hK1J0 != null && interfaceC1203780hK1J0.s0(Integer.valueOf(searchAiStreamControlVMCl1.LIZ.a))) {
                Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj2 = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC1204510hLC) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC1204510hLC) {
                    obj2 = next;
                }
                InterfaceC1204510hLC interfaceC1204510hLC = (InterfaceC1204510hLC) obj2;
                if (interfaceC1204510hLC != null) {
                    interfaceC1204510hLC.LJJZZI(searchAiStreamControlVMCl1.LIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        Object next;
        InterfaceC898280Z5r interfaceC898280Z5r;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            Iterator<T> it = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
            while (true) {
                interfaceC896970Z0qA0 = null;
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
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null) {
                interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
            }
            if ((interfaceC896970Z0qA0 instanceof InterfaceC898280Z5r) && (interfaceC898280Z5r = (InterfaceC898280Z5r) interfaceC896970Z0qA0) != null) {
                interfaceC898280Z5r.o(new SearchAiLegacyFeedViewModule$onAllModulesAttached$2$1((SearchAiLegacyFeedViewModule) aLambdaS499S0200000_26.l1));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Object next;
        Object next2;
        SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) ((ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1).e.getValue();
        Object obj2 = null;
        if (searchAiStreamControlManageVM != null) {
            SearchAiStreamControlManageVM.el1(searchAiStreamControlManageVM, null, true, 1);
        }
        Iterator<T> it = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1197140h9J)) {
            next = null;
        }
        InterfaceC1197390h9i interfaceC1197390h9i = (InterfaceC1197390h9i) next;
        if (interfaceC1197390h9i != null) {
            interfaceC1197390h9i.LJIJJ();
        }
        Iterator<T> it2 = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof InterfaceC1200350hEU) {
            obj2 = next2;
        }
        InterfaceC1200350hEU interfaceC1200350hEU = (InterfaceC1200350hEU) obj2;
        if (interfaceC1200350hEU != null) {
            interfaceC1200350hEU.cancelAll();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String str;
        Object next;
        AiTTSViewModel aiTTSViewModelI0;
        InterfaceC1204520hLD interfaceC1204520hLD;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        AbstractC1206910hP4 abstractC1206910hP4;
        C1206590hOY c1206590hOY;
        String str2 = ((C1203440hJT) obj).LIZIZ;
        Iterator<T> it = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            str = null;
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
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 != null && (interfaceC1206880hP1 = (InterfaceC1206880hP1) interfaceC891850Ys0.LLZLI(InterfaceC1206880hP1.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.VOICE_BROADCAST)) != null && (c1206590hOY = (C1206590hOY) abstractC1206910hP4.LIZ) != null) {
            str = c1206590hOY.LIZIZ;
        }
        if (Intrinsics.areEqual(str, str2) && (aiTTSViewModelI0 = ((AiTTSModule) aLambdaS499S0200000_26.l1).I0()) != null && (interfaceC1204520hLD = aiTTSViewModelI0.a) != null) {
            interfaceC1204520hLD.LIZIZ(PlayingStatusStopEvent.Code.STOP_INTERRUPT_BY_DELETE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Object objLIZ = (BaseResponse) obj;
        if (objLIZ instanceof ECSearchCommodityResponse) {
            objLIZ = C901950ZJu.LIZ((ECSearchCommodityResponse) objLIZ);
        }
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse");
        SearchCommodityAggregateResponse searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) objLIZ;
        int i = searchCommodityAggregateResponse.status_code;
        if (i == 0) {
            ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).cl1(searchCommodityAggregateResponse, (SearchResultParam) aLambdaS499S0200000_26.l0);
            InterfaceC1181730gkS interfaceC1181730gkS = ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).j;
            if (interfaceC1181730gkS != null) {
                interfaceC1181730gkS.LJFF(1, searchCommodityAggregateResponse, (SearchResultParam) aLambdaS499S0200000_26.l0, false);
            }
        } else {
            InterfaceC1181730gkS interfaceC1181730gkS2 = ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).j;
            if (interfaceC1181730gkS2 != null) {
                interfaceC1181730gkS2.LJI(1, i, searchCommodityAggregateResponse.status_msg, searchCommodityAggregateResponse, (SearchResultParam) aLambdaS499S0200000_26.l0, null);
            }
        }
        ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).f.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String strLIZ;
        String enterFrom;
        C1181960gkp c1181960gkp = (C1181960gkp) obj;
        if (c1181960gkp.LIZIZ() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestEcomTool success link = ");
            C1181970gkq c1181970gkqLIZ = c1181960gkp.LIZ();
            if (c1181970gkqLIZ != null) {
                strLIZ = c1181970gkqLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            Logger.d("EcomToolDebug", StringBuilderCache.release(sb));
            Map<String, C1181970gkq> map = C1181950gko.LIZ;
            ECSearchParam eCSearchParam = (ECSearchParam) aLambdaS499S0200000_26.l1;
            if (eCSearchParam == null || (enterFrom = eCSearchParam.getEnterFrom()) == null) {
                enterFrom = "";
            }
            map.put(enterFrom, c1181960gkp.LIZ());
            ((Function1) aLambdaS499S0200000_26.l0).invoke(c1181960gkp.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            SmartRoute smartRoute = (SmartRoute) aLambdaS499S0200000_26.l0;
            ((SearchAiFeedPauseEntrancePresenter) aLambdaS499S0200000_26.l1).getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 100;
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            while (byteArray.length > 512000 && i > 0) {
                byteArrayOutputStream.reset();
                i -= 5;
                bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
            }
            Intrinsics.checkNotNull(byteArray);
            smartRoute.withParam("feed_pause_info_bitmap", byteArray);
            smartRoute.open();
        } else {
            ((SmartRoute) aLambdaS499S0200000_26.l0).open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Bitmap bitmap;
        int iIntValue;
        Integer numLIZIZ;
        final Function1 canAddViewCallback = (Function1) obj;
        Intrinsics.checkNotNullParameter(canAddViewCallback, "canAddViewCallback");
        final HorizonSearchTagPresenter horizonSearchTagPresenter = (HorizonSearchTagPresenter) aLambdaS499S0200000_26.l1;
        IImageContext iImageContext = ((HolderAbilityVM) aLambdaS499S0200000_26.l0).imageContext;
        if (iImageContext != null) {
            bitmap = iImageContext.getBitmap();
        } else {
            bitmap = null;
        }
        horizonSearchTagPresenter.C = true;
        C1223360hpb c1223360hpb = (C1223360hpb) SearchVisionTagPitayaConfig.LIZIZ.getValue();
        if (c1223360hpb != null && (numLIZIZ = c1223360hpb.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = CameraPositionSearchWaitTime.DEFAULT;
        }
        final long j = iIntValue;
        CountDownTimer countDownTimer = new CountDownTimer(j, horizonSearchTagPresenter, canAddViewCallback) { // from class: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter$startRaceForFindSameTag$timer$1
            public final /* synthetic */ HorizonSearchTagPresenter LIZ;
            public final /* synthetic */ Function1<Boolean, Unit> LIZIZ;
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HorizonSearchTagPresenter horizonSearchTagPresenter2 = this.LIZ;
                    horizonSearchTagPresenter2.LJJJI("timeout", new ALambdaS551S0200000_26((Function1) this.LIZIZ, (Function1<? super Boolean, Unit>) horizonSearchTagPresenter2, (HorizonSearchTagPresenter) 54));
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(j, j);
                this.LIZ = horizonSearchTagPresenter;
                this.LIZIZ = canAddViewCallback;
            }
        };
        CallbackContextCarrier.captureAndSet(countDownTimer);
        countDownTimer.start();
        ISearchService.Companion companion = ISearchService.LIZ;
        companion.getClass();
        if (ISearchService.Companion.LIZJ()) {
            ISearchService.Companion.LIZ(companion).LLLLLLLLL(bitmap, new ALambdaS602S0200000_26(horizonSearchTagPresenter, (HorizonSearchTagPresenter) canAddViewCallback, (Function1<? super Boolean, Unit>) 10));
        } else {
            horizonSearchTagPresenter.LJJJI("plugin_error", new ALambdaS551S0200000_26(canAddViewCallback, (Function1<? super Boolean, Unit>) horizonSearchTagPresenter, (HorizonSearchTagPresenter) 53));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        if (!((Boolean) obj).booleanValue() || ((HorizonSearchTagPresenter) aLambdaS499S0200000_26.l1).LJJJIL()) {
            ((SearchTagViewGroup) aLambdaS499S0200000_26.l0).LIZ(Float.valueOf(((HorizonSearchTagPresenter) aLambdaS499S0200000_26.l1).q));
            if (((SearchTagViewGroup) aLambdaS499S0200000_26.l0).getCurrentTagNum() > 0) {
                C039M.LIZ(((HorizonSearchTagPresenter) aLambdaS499S0200000_26.l1).getAweme(), Integer.valueOf(((HorizonSearchTagPresenter) aLambdaS499S0200000_26.l1).q), ((HorizonSearchTagPresenter) aLambdaS499S0200000_26.l1).getParams().getEventType());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        ViewStatus viewStatus = (ViewStatus) obj;
        C1164450gIa c1164450gIa = (C1164450gIa) aLambdaS499S0200000_26.l1;
        FrameLayout frameLayout = c1164450gIa.LIZJ;
        if (frameLayout != null) {
            Function0 function0 = (Function0) aLambdaS499S0200000_26.l0;
            if (viewStatus != null) {
                int i = C1163470gH0.LIZ[viewStatus.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        C0YN2.LJIIJ(frameLayout, 16, true, true, false, false);
                    }
                } else {
                    C0YN2.LJIIJ(frameLayout, 0, true, true, false, false);
                    View view = c1164450gIa.LJ;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    c1164450gIa.LJIIJ = true;
                    function0.invoke();
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        SearchEnterParam searchEnterParamLJJJZ;
        SearchPhotoRequest searchPhotoRequest;
        SearchPhotoRequest searchPhotoRequest2;
        SearchPhotoRequest searchPhotoRequest3;
        SearchPhotoRequest searchPhotoRequest4;
        byte[] bArr = (byte[]) obj;
        PhotoSearchModel photoSearchModel = ((FindSimilarSearchResultFragment) aLambdaS499S0200000_26.l1).g;
        if (photoSearchModel != null) {
            SearchPhotoRequest searchPhotoRequest5 = new SearchPhotoRequest();
            FindSimilarSearchResultFragment findSimilarSearchResultFragment = (FindSimilarSearchResultFragment) aLambdaS499S0200000_26.l1;
            searchPhotoRequest5.LIZ = bArr;
            PhotoSearchModel photoSearchModel2 = findSimilarSearchResultFragment.g;
            String enterFromSecond = null;
            if (photoSearchModel2 != null && (searchPhotoRequest4 = photoSearchModel2.h) != null) {
                str = searchPhotoRequest4.LIZIZ;
            } else {
                str = null;
            }
            searchPhotoRequest5.LIZIZ = str;
            if (photoSearchModel2 != null && (searchPhotoRequest3 = photoSearchModel2.h) != null) {
                str2 = searchPhotoRequest3.LIZLLL;
            } else {
                str2 = null;
            }
            searchPhotoRequest5.LIZLLL = str2;
            searchPhotoRequest5.LJ = 0;
            PhotoSearchModel photoSearchModel3 = findSimilarSearchResultFragment.g;
            if (photoSearchModel3 != null && (searchPhotoRequest2 = photoSearchModel3.h) != null) {
                str3 = searchPhotoRequest2.LJI;
            } else {
                str3 = null;
            }
            searchPhotoRequest5.LJI = str3;
            if (photoSearchModel3 != null && (searchPhotoRequest = photoSearchModel3.h) != null) {
                str4 = searchPhotoRequest.LJFF;
            } else {
                str4 = null;
            }
            searchPhotoRequest5.LJFF = str4;
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(findSimilarSearchResultFragment.getContext())) != null) {
                enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
            }
            searchPhotoRequest5.LJIIIZ = enterFromSecond;
            photoSearchModel.ol1(searchPhotoRequest5, (CommodityResultParam) aLambdaS499S0200000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String str;
        SearchEnterParam searchEnterParamLJJJZ;
        SearchPhotoRequest searchPhotoRequest;
        byte[] bArr = (byte[]) obj;
        PhotoSearchModel photoSearchModel = ((PhotoSearchResultFragment) aLambdaS499S0200000_26.l1).g;
        if (photoSearchModel != null) {
            SearchPhotoRequest searchPhotoRequest2 = new SearchPhotoRequest();
            PhotoSearchResultFragment photoSearchResultFragment = (PhotoSearchResultFragment) aLambdaS499S0200000_26.l1;
            searchPhotoRequest2.LIZ = bArr;
            String enterFromSecond = null;
            searchPhotoRequest2.LIZIZ = null;
            searchPhotoRequest2.LIZLLL = null;
            searchPhotoRequest2.LJ = null;
            PhotoSearchModel photoSearchModel2 = photoSearchResultFragment.g;
            if (photoSearchModel2 != null && (searchPhotoRequest = photoSearchModel2.h) != null) {
                str = searchPhotoRequest.LJI;
            } else {
                str = null;
            }
            searchPhotoRequest2.LJI = str;
            searchPhotoRequest2.LJFF = null;
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(photoSearchResultFragment.getContext())) != null) {
                enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
            }
            searchPhotoRequest2.LJIIIZ = enterFromSecond;
            photoSearchModel.ol1(searchPhotoRequest2, (CommodityResultParam) aLambdaS499S0200000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        SearchEnterParam searchEnterParamLJJJZ;
        SearchPhotoRequest searchPhotoRequest;
        SearchPhotoRequest searchPhotoRequest2;
        SearchPhotoRequest searchPhotoRequest3;
        SearchPhotoRequest searchPhotoRequest4;
        byte[] bArr = (byte[]) obj;
        C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendRetryRequest Bitmap Subscribe");
        PhotoSearchModelV1 photoSearchModelV1 = ((FindSimilarSearchResultV1Fragment) aLambdaS499S0200000_26.l1).g;
        if (photoSearchModelV1 != null) {
            SearchPhotoRequest searchPhotoRequest5 = new SearchPhotoRequest();
            FindSimilarSearchResultV1Fragment findSimilarSearchResultV1Fragment = (FindSimilarSearchResultV1Fragment) aLambdaS499S0200000_26.l1;
            searchPhotoRequest5.LIZ = bArr;
            PhotoSearchModelV1 photoSearchModelV12 = findSimilarSearchResultV1Fragment.g;
            String enterFromSecond = null;
            if (photoSearchModelV12 != null && (searchPhotoRequest4 = photoSearchModelV12.i) != null) {
                str = searchPhotoRequest4.LIZIZ;
            } else {
                str = null;
            }
            searchPhotoRequest5.LIZIZ = str;
            if (photoSearchModelV12 != null && (searchPhotoRequest3 = photoSearchModelV12.i) != null) {
                str2 = searchPhotoRequest3.LIZLLL;
            } else {
                str2 = null;
            }
            searchPhotoRequest5.LIZLLL = str2;
            searchPhotoRequest5.LJ = 0;
            PhotoSearchModelV1 photoSearchModelV13 = findSimilarSearchResultV1Fragment.g;
            if (photoSearchModelV13 != null && (searchPhotoRequest2 = photoSearchModelV13.i) != null) {
                str3 = searchPhotoRequest2.LJI;
            } else {
                str3 = null;
            }
            searchPhotoRequest5.LJI = str3;
            if (photoSearchModelV13 != null && (searchPhotoRequest = photoSearchModelV13.i) != null) {
                str4 = searchPhotoRequest.LJFF;
            } else {
                str4 = null;
            }
            searchPhotoRequest5.LJFF = str4;
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(findSimilarSearchResultV1Fragment.getContext())) != null) {
                enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
            }
            searchPhotoRequest5.LJIIIZ = enterFromSecond;
            PhotoSearchModelV1.nl1(photoSearchModelV1, searchPhotoRequest5, (CommodityResultParam) aLambdaS499S0200000_26.l0, 0, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String str;
        SearchEnterParam searchEnterParamLJJJZ;
        SearchPhotoRequest searchPhotoRequest;
        byte[] bArr = (byte[]) obj;
        PhotoSearchModelV1 photoSearchModelV1 = ((PhotoSearchResultV1Fragment) aLambdaS499S0200000_26.l1).g;
        if (photoSearchModelV1 != null) {
            SearchPhotoRequest searchPhotoRequest2 = new SearchPhotoRequest();
            PhotoSearchResultV1Fragment photoSearchResultV1Fragment = (PhotoSearchResultV1Fragment) aLambdaS499S0200000_26.l1;
            searchPhotoRequest2.LIZ = bArr;
            String enterFromSecond = null;
            searchPhotoRequest2.LIZIZ = null;
            searchPhotoRequest2.LIZLLL = null;
            searchPhotoRequest2.LJ = null;
            PhotoSearchModelV1 photoSearchModelV12 = photoSearchResultV1Fragment.g;
            if (photoSearchModelV12 != null && (searchPhotoRequest = photoSearchModelV12.i) != null) {
                str = searchPhotoRequest.LJI;
            } else {
                str = null;
            }
            searchPhotoRequest2.LJI = str;
            searchPhotoRequest2.LJFF = null;
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(photoSearchResultV1Fragment.getContext())) != null) {
                enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
            }
            searchPhotoRequest2.LJIIIZ = enterFromSecond;
            PhotoSearchModelV1.nl1(photoSearchModelV1, searchPhotoRequest2, (CommodityResultParam) aLambdaS499S0200000_26.l0, 0, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String searchEnterFrom;
        String strLIZIZ;
        PhotoEnterModel photoEnterModel;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1197400h9j c1197400h9j = (C1197400h9j) aLambdaS499S0200000_26.l1;
        String str = c1197400h9j.F;
        C1189180gwT c1189180gwT = c1197400h9j.g;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            searchEnterFrom = photoEnterModel.getSearchEnterFrom();
        } else {
            searchEnterFrom = null;
        }
        SimilarCommodityMobEvent.IntroduceIconClick introduceIconClick = new SimilarCommodityMobEvent.IntroduceIconClick();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        introduceIconClick.LJ("group_id", str, c8398039t);
        introduceIconClick.LJ("search_position", searchEnterFrom, c8398039t);
        introduceIconClick.LJ("photo_source", "comment_find_similar", c8398039t);
        introduceIconClick.post();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS499S0200000_26.l0;
        C817010Vua c817010Vua = C817000VuZ.LIZIZ;
        if (c817010Vua == null || (strLIZIZ = c817010Vua.LIZIZ()) == null) {
            strLIZIZ = C817000VuZ.LIZ.LIZIZ();
        }
        SmartRouter.buildRoute(fragmentActivity, strLIZIZ).open();
        Function0<Unit> function0 = ((C1197400h9j) aLambdaS499S0200000_26.l1).H;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String startColor;
        FeedBoxBannerBackground background;
        GradientStruct backgroundGradientColor;
        String endColor;
        FeedBoxBannerBackground background2;
        GradientStruct backgroundGradientColor2;
        GradientDrawable it = (GradientDrawable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImgTextContent imgTextContent = ((FeedBoxBanner) aLambdaS499S0200000_26.l0).getImgTextContent();
        String str = "";
        if (imgTextContent == null || (background2 = imgTextContent.getBackground()) == null || (backgroundGradientColor2 = background2.getBackgroundGradientColor()) == null || (startColor = backgroundGradientColor2.getStartColor()) == null) {
            startColor = "";
        }
        ImgTextContent imgTextContent2 = ((FeedBoxBanner) aLambdaS499S0200000_26.l0).getImgTextContent();
        if (imgTextContent2 != null && (background = imgTextContent2.getBackground()) != null && (backgroundGradientColor = background.getBackgroundGradientColor()) != null && (endColor = backgroundGradientColor.getEndColor()) != null) {
            str = endColor;
        }
        it.setGradientType(0);
        it.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(startColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str)});
        if (((SearchCommodityFeedBoxBannerViewHolder) aLambdaS499S0200000_26.l1).a3()) {
            it.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
        } else {
            it.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        }
        it.setCornerRadius(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        InterfaceC1213620hZt interfaceC1213620hZt;
        InterfaceC1213620hZt interfaceC1213620hZt2;
        List<Aweme> list = (List) obj;
        try {
            String string = JSONObjectProtectorUtils.getString((JSONObject) aLambdaS499S0200000_26.l1, "message");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = JSONObjectProtectorUtils.getString((JSONObject) aLambdaS499S0200000_26.l1, "type");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!TextUtils.equals("success", string)) {
                AbstractC1023460cdB abstractC1023460cdB = C562600LvD.LIZ;
                if (abstractC1023460cdB instanceof C1213590hZq) {
                    if (TextUtils.equals("loadMore", string2)) {
                        InterfaceC1213620hZt interfaceC1213620hZt3 = ((C1213590hZq) abstractC1023460cdB).a.LIZ;
                        if (interfaceC1213620hZt3 != null) {
                            interfaceC1213620hZt3.onFail();
                        }
                    } else if (TextUtils.equals("loadLatest", string2) && (interfaceC1213620hZt2 = ((C1213590hZq) abstractC1023460cdB).a.LIZIZ) != null) {
                        interfaceC1213620hZt2.onFail();
                    }
                }
            } else {
                boolean z = JSONObjectProtectorUtils.getBoolean((JSONObject) aLambdaS499S0200000_26.l1, "hasMore");
                AbstractC1023460cdB abstractC1023460cdB2 = C562600LvD.LIZ;
                if (abstractC1023460cdB2 instanceof C1213590hZq) {
                    if (TextUtils.equals("loadMore", string2)) {
                        InterfaceC1213620hZt interfaceC1213620hZt4 = ((C1213590hZq) abstractC1023460cdB2).a.LIZ;
                        if (interfaceC1213620hZt4 != null) {
                            interfaceC1213620hZt4.LIZ(list, z);
                        }
                    } else if (TextUtils.equals("loadLatest", string2) && (interfaceC1213620hZt = ((C1213590hZq) abstractC1023460cdB2).a.LIZIZ) != null) {
                        interfaceC1213620hZt.LIZ(list, z);
                    }
                }
            }
            JSONArray jSONArray = new JSONArray();
            InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aLambdaS499S0200000_26.l0;
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onSuccess(jSONArray);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.OnLoadMoreRequestMethod$handle$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC537170KvI interfaceC537170KvI2 = (InterfaceC537170KvI) aLambdaS499S0200000_26.l0;
            if (interfaceC537170KvI2 != null) {
                interfaceC537170KvI2.onFailed(0, "");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        InterfaceC1213620hZt interfaceC1213620hZt;
        InterfaceC1213620hZt interfaceC1213620hZt2;
        List<Aweme> list = (List) obj;
        try {
            String string = JSONObjectProtectorUtils.getString((JSONObject) aLambdaS499S0200000_26.l1, "message");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = JSONObjectProtectorUtils.getString((JSONObject) aLambdaS499S0200000_26.l1, "type");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!TextUtils.equals("success", string)) {
                AbstractC1023460cdB abstractC1023460cdB = C562600LvD.LIZ;
                if (abstractC1023460cdB instanceof C1213590hZq) {
                    if (TextUtils.equals("loadMore", string2)) {
                        InterfaceC1213620hZt interfaceC1213620hZt3 = ((C1213590hZq) abstractC1023460cdB).a.LIZ;
                        if (interfaceC1213620hZt3 != null) {
                            interfaceC1213620hZt3.onFail();
                        }
                    } else if (TextUtils.equals("loadLatest", string2) && (interfaceC1213620hZt2 = ((C1213590hZq) abstractC1023460cdB).a.LIZIZ) != null) {
                        interfaceC1213620hZt2.onFail();
                    }
                }
            } else {
                boolean z = JSONObjectProtectorUtils.getBoolean((JSONObject) aLambdaS499S0200000_26.l1, "hasMore");
                AbstractC1023460cdB abstractC1023460cdB2 = C562600LvD.LIZ;
                if (abstractC1023460cdB2 instanceof C1213590hZq) {
                    if (TextUtils.equals("loadMore", string2)) {
                        InterfaceC1213620hZt interfaceC1213620hZt4 = ((C1213590hZq) abstractC1023460cdB2).a.LIZ;
                        if (interfaceC1213620hZt4 != null) {
                            interfaceC1213620hZt4.LIZ(list, z);
                        }
                    } else if (TextUtils.equals("loadLatest", string2) && (interfaceC1213620hZt = ((C1213590hZq) abstractC1023460cdB2).a.LIZIZ) != null) {
                        interfaceC1213620hZt.LIZ(list, z);
                    }
                }
            }
            JSONArray jSONArray = new JSONArray();
            BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS499S0200000_26.l0;
            if (iReturn != null) {
                iReturn.onSuccess(jSONArray);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.de.OnLoadMoreRequestMethod$handle$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BaseCommonJavaMethod.IReturn iReturn2 = (BaseCommonJavaMethod.IReturn) aLambdaS499S0200000_26.l0;
            if (iReturn2 != null) {
                iReturn2.onFailed(0, "");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        int iRoundToInt;
        int height;
        int iUV;
        int iIntValue = ((Number) obj).intValue();
        if (DetailPagePanelC2FeedFixedPanelAB.LIZ()) {
            DetailPagePanelParams detailPagePanelParams = ((DetailPagePanelFragmentV2) aLambdaS499S0200000_26.l1).f;
            if (detailPagePanelParams != null) {
                detailPagePanelParams.g = iIntValue;
            }
        } else if (DetailPagePanelC2FeedEnableFollowAB.LIZ()) {
            DetailPagePanelParams detailPagePanelParams2 = ((DetailPagePanelFragmentV2) aLambdaS499S0200000_26.l1).f;
            if (detailPagePanelParams2 != null) {
                iRoundToInt = detailPagePanelParams2.LLIILZL();
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            int i = iIntValue - iRoundToInt;
            DetailPagePanelParams detailPagePanelParams3 = ((DetailPagePanelFragmentV2) aLambdaS499S0200000_26.l1).f;
            if (detailPagePanelParams3 != null) {
                height = detailPagePanelParams3.LLIIIJ();
            } else {
                height = ((DetailPagePanelLayout) aLambdaS499S0200000_26.l0).getHeight();
            }
            int i2 = i + height;
            DetailPagePanelFragmentV2 detailPagePanelFragmentV2 = (DetailPagePanelFragmentV2) aLambdaS499S0200000_26.l1;
            if (detailPagePanelFragmentV2.k <= 0) {
                DetailPagePanelParams detailPagePanelParams4 = detailPagePanelFragmentV2.f;
                if (detailPagePanelParams4 != null) {
                    iUV = detailPagePanelParams4.LLIIIJ() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iUV = detailPagePanelFragmentV2.uV();
                }
                detailPagePanelFragmentV2.k = iUV;
            }
            if (i2 != detailPagePanelFragmentV2.k) {
                C1070760drT.LIZIZ("onRecycleViewCalc: " + i2, true);
                DetailPagePanelFragmentV2 detailPagePanelFragmentV22 = (DetailPagePanelFragmentV2) aLambdaS499S0200000_26.l1;
                detailPagePanelFragmentV22.k = i2;
                AnimatedConstraintLayout animatedConstraintLayout = detailPagePanelFragmentV22.c;
                if (animatedConstraintLayout != null) {
                    animatedConstraintLayout.setFixedHeightValue(i2);
                }
                ((DetailPagePanelLayout) aLambdaS499S0200000_26.l0).setPanelExpandHeight(i2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        Integer enableStickyBar;
        Aweme aweme;
        List<String> list;
        int iLLIILZL = ((DetailPagePanelParams) aLambdaS499S0200000_26.l0).LLIILZL();
        View view = ((DPPStickBarPresenter) aLambdaS499S0200000_26.l1).f9860t;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickyBar");
            view = null;
        }
        DetailPagePanelLayout detailPagePanelLayout = ((DPPStickBarPresenter) aLambdaS499S0200000_26.l1).s;
        if (detailPagePanelLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dppLayout");
            detailPagePanelLayout = null;
        }
        int i = C1227770hwi.LIZIZ(view, detailPagePanelLayout)[1];
        if (i < iLLIILZL) {
            DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
            if (DppAIPanelExp.LJFF(((DetailPagePanelParams) aLambdaS499S0200000_26.l0).getEventType()) && (enableStickyBar = DppAIPanelExp.LJ().getEnableStickyBar()) != null && enableStickyBar.intValue() == 1 && (aweme = ((DetailPagePanelParams) aLambdaS499S0200000_26.l0).getAweme()) != null && (list = aweme.relatedSuggestWord) != null && !list.isEmpty()) {
                View view3 = ((DPPStickBarPresenter) aLambdaS499S0200000_26.l1).f9860t;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickyBar");
                } else {
                    view2 = view3;
                }
                view2.setTranslationY(iLLIILZL - i);
            }
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((DPPStickBarPresenter) aLambdaS499S0200000_26.l1).LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ.x) != null) {
                qArchLiveData2.setValue(Boolean.TRUE);
            }
        } else {
            View view4 = ((DPPStickBarPresenter) aLambdaS499S0200000_26.l1).f9860t;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickyBar");
            } else {
                view2 = view4;
            }
            view2.setTranslationY(0.0f);
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = ((DPPStickBarPresenter) aLambdaS499S0200000_26.l1).LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ2.x) != null) {
                qArchLiveData.setValue(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchLongBarScene searchLongBarScene;
        SearchLongBarViewModel it = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = ((C2139408Jp) aLambdaS499S0200000_26.l0).LIZ;
        it.getClass();
        switch (i) {
            case 1:
                searchLongBarScene = SearchLongBarScene.COLD_LAUNCH;
                break;
            case 2:
            case 3:
            case 16:
            case 18:
            default:
                searchLongBarScene = null;
                break;
            case 4:
                searchLongBarScene = SearchLongBarScene.REFRESH;
                break;
            case 5:
                searchLongBarScene = SearchLongBarScene.SWIPE_UP;
                break;
            case 6:
                searchLongBarScene = SearchLongBarScene.SWIPE_RIGHT;
                break;
            case 7:
                searchLongBarScene = SearchLongBarScene.PAGE_VISIBILITY_CHANGE;
                break;
            case 8:
            case 9:
                searchLongBarScene = SearchLongBarScene.TITLE_BAR_VISIBILITY;
                break;
            case 10:
                searchLongBarScene = SearchLongBarScene.VIEWPAGER_POSITION_CHANGE;
                break;
            case 11:
                searchLongBarScene = SearchLongBarScene.SEARCH_TIPS;
                break;
            case 12:
            case 13:
            case 14:
                searchLongBarScene = SearchLongBarScene.TOP_VIEW_SPLASH;
                break;
            case 15:
                searchLongBarScene = SearchLongBarScene.TOP_VIEW_AWEME;
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                searchLongBarScene = SearchLongBarScene.ANTI_ADDICTION;
                break;
            case 19:
                searchLongBarScene = SearchLongBarScene.HOMEPAGE_BUBBLE;
                break;
            case 20:
                searchLongBarScene = SearchLongBarScene.AWEME_STRATEGY;
                break;
        }
        boolean zFl1 = it.fl1(searchLongBarScene, ((C2139408Jp) aLambdaS499S0200000_26.l0).LIZIZ);
        C2139408Jp c2139408Jp = (C2139408Jp) aLambdaS499S0200000_26.l0;
        if (c2139408Jp.LIZJ) {
            if (c2139408Jp.LIZLLL && zFl1) {
                SearchLongBarBaseView searchLongBarBaseView = (SearchLongBarBaseView) aLambdaS499S0200000_26.l1;
                Intrinsics.checkNotNull(c2139408Jp);
                searchLongBarBaseView.LJIIIZ(c2139408Jp);
            } else {
                SearchLongBarBaseView searchLongBarBaseView2 = (SearchLongBarBaseView) aLambdaS499S0200000_26.l1;
                Intrinsics.checkNotNull(c2139408Jp);
                searchLongBarBaseView2.LJIILIIL(c2139408Jp);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        SearchLongBarViewModel viewModel = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (((SearchLongBarBaseView) aLambdaS499S0200000_26.l1).getVisibility() != 0 && viewModel.i.isEmpty()) {
            SearchLongBarBaseView searchLongBarBaseView = (SearchLongBarBaseView) aLambdaS499S0200000_26.l1;
            searchLongBarBaseView.setScaleX(1.0f);
            searchLongBarBaseView.setScaleY(1.0f);
            searchLongBarBaseView.setTranslationY(0.0f);
            searchLongBarBaseView.setAlpha(1.0f);
            super/*android.widget.FrameLayout*/.setVisibility(0);
            viewModel.k.setValue((C2139408Jp) aLambdaS499S0200000_26.l0);
            int i = ((C2139408Jp) aLambdaS499S0200000_26.l0).LIZ;
            C1225580htB c1225580htB = new C1225580htB(true, i);
            SearchLongBarBaseView searchLongBarBaseView2 = (SearchLongBarBaseView) aLambdaS499S0200000_26.l1;
            viewModel.l.setValue(c1225580htB);
            EventBusWrapper.postSticky(c1225580htB);
            String tag = searchLongBarBaseView2.getTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Reflection.getOrCreateKotlinClass(searchLongBarBaseView2.getClass()).getSimpleName());
            sb.append(", showing: true, event: ");
            sb.append(i);
            CrashlyticsWrapper.log(4, tag, StringBuilderCache.release(sb));
            Keva keva = C03O0.LIZ;
            if (((C2139408Jp) aLambdaS499S0200000_26.l0).LIZ == 20) {
                int i2 = C03O0.LJ + 1;
                C03O0.LJ = i2;
                C03O0.LIZ.storeInt("show_times_today", i2);
            }
            ((SearchLongBarBaseView) aLambdaS499S0200000_26.l1).LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) throws JSONException {
        String message;
        Throwable th;
        Throwable th2;
        C1230170i0a it = (C1230170i0a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.LIZ;
        if (i == 1) {
            JSONObject jSONObjectLIZIZ = C03AR.LIZIZ((Aweme) aLambdaS499S0200000_26.l0);
            jSONObjectLIZIZ.put("error_code", 0);
            jSONObjectLIZIZ.put("error_msg", "");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_lynx_load_result", jSONObjectLIZIZ, "com.ss.android.ugc.aweme.groot.questionnaire.common.QuestionnaireAppLog", "com.ss.android.ugc.aweme.groot.questionnaire.common.QuestionnaireAppLog", "onSurveyLoadResult", "(Lorg/json/JSONObject;)V", "0");
            if (C158400cN.LIZ) {
                ((C2FeedQuestionnairePresenter) aLambdaS499S0200000_26.l1).LIZ("", (Aweme) aLambdaS499S0200000_26.l0, 0);
            }
        } else if (i == 2) {
            JSONObject jSONObjectLIZIZ2 = C03AR.LIZIZ((Aweme) aLambdaS499S0200000_26.l0);
            jSONObjectLIZIZ2.put("error_code", -3);
            Object obj2 = it.LIZIZ;
            String message2 = null;
            if ((obj2 instanceof Throwable) && (th2 = (Throwable) obj2) != null) {
                message = th2.getMessage();
            } else {
                message = null;
            }
            jSONObjectLIZIZ2.put("error_msg", message);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_lynx_load_result", jSONObjectLIZIZ2, "com.ss.android.ugc.aweme.groot.questionnaire.common.QuestionnaireAppLog", "com.ss.android.ugc.aweme.groot.questionnaire.common.QuestionnaireAppLog", "onSurveyLoadResult", "(Lorg/json/JSONObject;)V", "0");
            if (C158400cN.LIZ) {
                C2FeedQuestionnairePresenter c2FeedQuestionnairePresenter = (C2FeedQuestionnairePresenter) aLambdaS499S0200000_26.l1;
                Aweme aweme = (Aweme) aLambdaS499S0200000_26.l0;
                Object obj3 = it.LIZIZ;
                if ((obj3 instanceof Throwable) && (th = (Throwable) obj3) != null) {
                    message2 = th.getMessage();
                }
                c2FeedQuestionnairePresenter.LIZ(message2, aweme, -3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ((QRCodeScanActivity) aLambdaS499S0200000_26.l1).getClass();
        C2360451HLk.LIZIZ.getClass();
        C2360451HLk.LIZJ.LIZJ("相机服务加载完成");
        QRCodeScanActivity qRCodeScanActivity = (QRCodeScanActivity) aLambdaS499S0200000_26.l1;
        qRCodeScanActivity.c = TargetFragment.SCAN;
        FragmentTransaction fragmentTransactionBeginTransaction = qRCodeScanActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (C3121012u.LIZ) {
            if (((QRCodeScanActivity) aLambdaS499S0200000_26.l1).getSupportFragmentManager().getBackStackEntryCount() == 2) {
                ((QRCodeScanActivity) aLambdaS499S0200000_26.l1).getSupportFragmentManager().popBackStackImmediate();
            } else {
                fragmentTransactionBeginTransaction.addToBackStack(null);
                Bundle bundle = (Bundle) aLambdaS499S0200000_26.l0;
                ScanFragment scanFragment = new ScanFragment();
                scanFragment.setArguments(bundle);
                fragmentTransactionBeginTransaction.replace(R.id.u_7, scanFragment, "scan_fragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } else {
            QRCodeScanActivity qRCodeScanActivity2 = (QRCodeScanActivity) aLambdaS499S0200000_26.l1;
            ScanFragment scanFragment2 = qRCodeScanActivity2.e;
            if (scanFragment2 != null) {
                fragmentTransactionBeginTransaction.show(scanFragment2);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                Bundle bundle2 = (Bundle) aLambdaS499S0200000_26.l0;
                ScanFragment scanFragment3 = new ScanFragment();
                scanFragment3.setArguments(bundle2);
                fragmentTransactionBeginTransaction.add(R.id.u_7, scanFragment3, "scan_fragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                qRCodeScanActivity2.e = scanFragment3;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        boolean z;
        AbstractC1082920eB5 abstractC1082920eB5;
        C1084170eD6 c1084170eD6;
        C1219720hjj c1219720hjj;
        Map<String, String> map;
        ViewGroup viewGroup;
        C1211450hWO c1211450hWO = (C1211450hWO) obj;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiShareQrChannelPresenter) aLambdaS499S0200000_26.l1).g;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            z = true;
        } else {
            z = false;
        }
        PageFinder pageFinder = null;
        if (!z && c1211450hWO != null) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 1;
            AbstractC1069060doj abstractC1069060doj = ((SearchAiShareQrChannelPresenter) aLambdaS499S0200000_26.l1).a0().l;
            if (abstractC1069060doj != null) {
                LinkDefaultSharePackage linkDefaultSharePackageLIZ = C1211460hWP.LIZ(c1211450hWO, ((SearchAiShareQrChannelPresenter) aLambdaS499S0200000_26.l1).d);
                Intrinsics.checkNotNullParameter(linkDefaultSharePackageLIZ, "<set-?>");
                abstractC1069060doj.LIZIZ = linkDefaultSharePackageLIZ;
            }
            SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter = (SearchAiShareQrChannelPresenter) aLambdaS499S0200000_26.l1;
            C1219660hjd c1219660hjd = new C1219660hjd();
            String strLJI = c1211450hWO.LJI();
            String str = "";
            if (strLJI == null) {
                strLJI = "";
            }
            c1219660hjd.LIZ = strLJI;
            String strLJFF = c1211450hWO.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            c1219660hjd.LIZIZ = strLJFF;
            String strLJII = c1211450hWO.LJII();
            if (strLJII != null) {
                str = strLJII;
            }
            c1219660hjd.LIZJ = str;
            searchAiShareQrChannelPresenter.j = c1219660hjd;
            SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter2 = (SearchAiShareQrChannelPresenter) aLambdaS499S0200000_26.l1;
            SearchAiShareQrChannelModel searchAiShareQrChannelModel = searchAiShareQrChannelPresenter2.h;
            if (searchAiShareQrChannelModel != null && (viewGroup = searchAiShareQrChannelModel.z) != null) {
                searchAiShareQrChannelPresenter2.k = viewGroup;
            }
            C1219660hjd c1219660hjd2 = searchAiShareQrChannelPresenter2.j;
            if (c1219660hjd2 != null) {
                Function0 function0 = (Function0) aLambdaS499S0200000_26.l0;
                ViewGroup viewGroup2 = searchAiShareQrChannelPresenter2.k;
                if (viewGroup2 != null && (c1219720hjj = searchAiShareQrChannelPresenter2.f) != null) {
                    ALambdaS602S0200000_26 aLambdaS602S0200000_26 = new ALambdaS602S0200000_26(searchAiShareQrChannelPresenter2, (SearchAiShareQrChannelPresenter) function0, (Function0<Boolean>) 6);
                    ALambdaS963S0100000_26 aLambdaS963S0100000_26 = new ALambdaS963S0100000_26(searchAiShareQrChannelPresenter2, 32);
                    SearchAiShareQrChannelModel searchAiShareQrChannelModel2 = searchAiShareQrChannelPresenter2.h;
                    if (searchAiShareQrChannelModel2 != null) {
                        map = searchAiShareQrChannelModel2.B;
                        pageFinder = searchAiShareQrChannelModel2.C;
                    } else {
                        map = null;
                    }
                    c1219720hjj.LIZ(viewGroup2, c1219660hjd2, new C1219670hje(false, map, pageFinder, 7), aLambdaS602S0200000_26, aLambdaS963S0100000_26);
                }
            }
        } else {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiShareQrChannelPresenter) aLambdaS499S0200000_26.l1).g;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            AbstractC1069060doj abstractC1069060doj2 = ((SearchAiShareQrChannelPresenter) aLambdaS499S0200000_26.l1).a0().l;
            if ((abstractC1069060doj2 instanceof AbstractC1082920eB5) && (abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj2) != null && (c1084170eD6 = abstractC1082920eB5.LJI) != null) {
                c1084170eD6.LIZ(((SearchAiShareQrChannelPresenter) aLambdaS499S0200000_26.l1).d, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        InterfaceC1203780hK1 interfaceC1203780hK1J0;
        Integer numValueOf;
        Object next;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        C1205140hMD c1205140hMD2;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ2;
        AiCardClientDataHolder aiCardClientDataHolderLJLJLJ;
        C1201970hH6 c1201970hH6 = (C1201970hH6) obj;
        if ((c1201970hH6 == null || c1201970hH6.LIZ == null) && (interfaceC1203780hK1J0 = ((SearchAiCommandHandleViewModule) aLambdaS499S0200000_26.l1).J0()) != null) {
            C0Z4V c0z4vI0 = ((SearchAiCommandHandleViewModule) aLambdaS499S0200000_26.l1).I0();
            if (c0z4vI0 != null && (c1205140hMD2 = c0z4vI0.b) != null && (interfaceC1203780hK1LJ2 = c1205140hMD2.LJ()) != null && (aiCardClientDataHolderLJLJLJ = interfaceC1203780hK1LJ2.LJLJLJ()) != null) {
                numValueOf = Integer.valueOf(aiCardClientDataHolderLJLJLJ.a);
            } else {
                numValueOf = null;
            }
            if (interfaceC1203780hK1J0.s0(numValueOf)) {
                Iterator<T> it = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC1197140h9J) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC1197140h9J)) {
                    next = null;
                }
                C0Z4H c0z4h = (C0Z4H) next;
                if (c0z4h != null) {
                    c0z4h.cancelAll();
                }
                SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = ((SearchAiCommandHandleViewModule) aLambdaS499S0200000_26.l1).L0();
                if (searchAiStreamControlManageVML0 != null) {
                    searchAiStreamControlManageVML0.gl1(null);
                }
                C0Z4V c0z4vI02 = ((SearchAiCommandHandleViewModule) aLambdaS499S0200000_26.l1).I0();
                if (c0z4vI02 != null && (c1205140hMD = c0z4vI02.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                    interfaceC1203780hK1LJ.LLFF();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        boolean z;
        Object next;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        AbstractC1206910hP4 abstractC1206910hP4;
        Object next2;
        InterfaceC1206880hP1 interfaceC1206880hP12;
        AbstractC1206910hP4 abstractC1206910hP42;
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj2 = null;
        if (z) {
            InterfaceC1203810hK4 interfaceC1203810hK4L0 = ((SearchAiLegacyFeedViewModule) aLambdaS499S0200000_26.l1).L0();
            if (interfaceC1203810hK4L0 != null) {
                final String str2 = "resumeType";
                interfaceC1203810hK4L0.LLLLZ(new C894550YwM(new IEvent() { // from class: X.01aQ
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return str2;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        return jSONObject;
                    }
                }));
            }
            Iterator<T> it = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (next2 instanceof InterfaceC891850Ys0) {
                obj2 = next2;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj2;
            if (interfaceC891850Ys0 != null && (interfaceC1206880hP12 = (InterfaceC1206880hP1) interfaceC891850Ys0.LLZLI(InterfaceC1206880hP1.class)) != null && (abstractC1206910hP42 = (AbstractC1206910hP4) interfaceC1206880hP12.LIZ(StateType.STREAM_TYPING)) != null) {
                C1204130hKa c1204130hKa = new C1204130hKa();
                AiStreamTypingStateValue aiStreamTypingStateValue = AiStreamTypingStateValue.RESUME;
                Intrinsics.checkNotNullParameter(aiStreamTypingStateValue, "<set-?>");
                c1204130hKa.LIZ = aiStreamTypingStateValue;
                abstractC1206910hP42.LIZIZ(c1204130hKa);
            }
        } else {
            InterfaceC1203810hK4 interfaceC1203810hK4L02 = ((SearchAiLegacyFeedViewModule) aLambdaS499S0200000_26.l1).L0();
            if (interfaceC1203810hK4L02 != null) {
                final String str3 = "pauseType";
                interfaceC1203810hK4L02.LLLLZ(new C894550YwM(new IEvent() { // from class: X.01aQ
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return str3;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        return jSONObject;
                    }
                }));
            }
            Iterator<T> it2 = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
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
            InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) obj2;
            if (interfaceC891850Ys02 != null && (interfaceC1206880hP1 = (InterfaceC1206880hP1) interfaceC891850Ys02.LLZLI(InterfaceC1206880hP1.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.STREAM_TYPING)) != null) {
                C1204130hKa c1204130hKa2 = new C1204130hKa();
                AiStreamTypingStateValue aiStreamTypingStateValue2 = AiStreamTypingStateValue.PAUSE;
                Intrinsics.checkNotNullParameter(aiStreamTypingStateValue2, "<set-?>");
                c1204130hKa2.LIZ = aiStreamTypingStateValue2;
                abstractC1206910hP4.LIZIZ(c1204130hKa2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Object obj2;
        Object next;
        Object next2;
        Object next3;
        Iterator<T> it = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            obj2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1197140h9J)) {
            next = null;
        }
        InterfaceC1197390h9i interfaceC1197390h9i = (InterfaceC1197390h9i) next;
        if (interfaceC1197390h9i != null) {
            interfaceC1197390h9i.LJIJJ();
        }
        Iterator<T> it2 = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC1200350hEU)) {
            next2 = null;
        }
        InterfaceC1200350hEU interfaceC1200350hEU = (InterfaceC1200350hEU) next2;
        if (interfaceC1200350hEU != null) {
            interfaceC1200350hEU.cancelAll();
        }
        Iterator<T> it3 = ((C0ZHL) aLambdaS499S0200000_26.l0).LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof InterfaceC1203780hK1) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof InterfaceC1203780hK1) {
            obj2 = next3;
        }
        InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) obj2;
        if (interfaceC1203780hK1 != null) {
            interfaceC1203780hK1.clear();
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) ((ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1).e.getValue();
        if (searchAiStreamControlManageVM != null) {
            searchAiStreamControlManageVM.Yk1();
        }
        C1203750hJy c1203750hJyL0 = ((ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1).L0();
        if (c1203750hJyL0 != null) {
            c1203750hJyL0.Yk1(null, null, null, true, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String value;
        Object next;
        AiContextViewModel aiContextViewModel;
        AiConversationInfo aiConversationInfoAl1;
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        C1200530hEm c1200530hEmLIZ;
        C1202560hI3 c1202560hI3Yk1;
        C1202540hI1 c1202540hI1;
        boolean z;
        C1203820hK5 c1203820hK5 = (C1203820hK5) obj;
        boolean z2 = true;
        Boolean boolValueOf = null;
        if (c1203820hK5.LIZLLL && (c0zhlB0 = ((ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1).B0()) != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (c1200530hEmLIZ = C895680YyB.LIZ(fragmentActivity)) != null && (c1202560hI3Yk1 = c1200530hEmLIZ.Yk1()) != null && (c1202540hI1 = c1202560hI3Yk1.LIZIZ) != null && !c1202540hI1.LIZ()) {
            ((ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1).J0();
            C1203750hJy c1203750hJyL0 = ((ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1).L0();
            if (c1203750hJyL0 != null) {
                String str = c1203820hK5.LIZ;
                if (str == null) {
                    z = true;
                } else {
                    z = false;
                }
                c1203750hJyL0.Yk1(c1203820hK5.LIZJ, str, c1203820hK5.LIZIZ, z, false);
            }
        } else {
            String conversationId = c1203820hK5.LIZ;
            if (conversationId == null) {
                if (!c1203820hK5.LJ && (aiContextViewModel = (AiContextViewModel) ((ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1).f.getValue()) != null && (aiConversationInfoAl1 = AiContextViewModel.al1(aiContextViewModel)) != null) {
                    conversationId = aiConversationInfoAl1.getConversationId();
                } else {
                    conversationId = null;
                }
            }
            C1203750hJy c1203750hJyL02 = ((ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1).L0();
            if (c1203750hJyL02 != null) {
                value = c1203750hJyL02.g.getValue();
            } else {
                value = null;
            }
            if (conversationId != null && Intrinsics.areEqual(value, conversationId)) {
                String str2 = c1203820hK5.LIZIZ;
                if (str2 != null) {
                    C0ZHL c0zhl = (C0ZHL) aLambdaS499S0200000_26.l0;
                    ConversationLoadHistoryModule conversationLoadHistoryModule = (ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1;
                    Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC1204300hKr) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC1204300hKr)) {
                        next = null;
                    }
                    InterfaceC1204300hKr interfaceC1204300hKr = (InterfaceC1204300hKr) next;
                    if (interfaceC1204300hKr != null) {
                        boolValueOf = Boolean.valueOf(interfaceC1204300hKr.n0(str2));
                    }
                    if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        conversationLoadHistoryModule.I0(value, conversationId, false, c1203820hK5);
                    }
                }
            } else {
                ConversationLoadHistoryModule conversationLoadHistoryModule2 = (ConversationLoadHistoryModule) aLambdaS499S0200000_26.l1;
                if (!c1203820hK5.LJ) {
                    z2 = false;
                }
                conversationLoadHistoryModule2.I0(value, conversationId, z2, c1203820hK5);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        Integer numValueOf;
        String tabType;
        int i;
        Object objLIZ = (BaseResponse) obj;
        if (objLIZ instanceof ECSearchCommodityResponse) {
            objLIZ = C901950ZJu.LIZ((ECSearchCommodityResponse) objLIZ);
        }
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse");
        SearchCommodityAggregateResponse searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) objLIZ;
        int i2 = searchCommodityAggregateResponse.status_code;
        if (i2 == 0) {
            ECSearchRequestViewModel eCSearchRequestViewModel = (ECSearchRequestViewModel) aLambdaS499S0200000_26.l1;
            eCSearchRequestViewModel.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadMore response returned, new cursor = ");
            sb.append(searchCommodityAggregateResponse.getCursor());
            sb.append(", hasMore = ");
            sb.append(searchCommodityAggregateResponse.getHasMore());
            sb.append(", shownCount = ");
            GlobalDoodleConfig globalDoodleConfig = searchCommodityAggregateResponse.getGlobalDoodleConfig();
            ECSearchRequestParam eCSearchRequestParam = null;
            if (globalDoodleConfig != null) {
                numValueOf = Integer.valueOf(globalDoodleConfig.shownCount);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            Logger.d("ECSearchRequest", StringBuilderCache.release(sb));
            ECSearchRequestParam eCSearchRequestParam2 = eCSearchRequestViewModel.c;
            if (eCSearchRequestParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                eCSearchRequestParam2 = null;
            }
            ECSearchResultFragment eCSearchResultFragment = eCSearchRequestViewModel.e;
            if (eCSearchResultFragment != null) {
                tabType = eCSearchResultFragment.getTabType();
            } else {
                tabType = null;
            }
            C0Z9Y.LIZ(eCSearchRequestParam2, tabType, searchCommodityAggregateResponse, eCSearchRequestViewModel.e);
            ECSearchRequestParam eCSearchRequestParam3 = eCSearchRequestViewModel.c;
            if (eCSearchRequestParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                eCSearchRequestParam3 = null;
            }
            eCSearchRequestParam3.cursor = searchCommodityAggregateResponse.getCursor();
            ECSearchRequestParam eCSearchRequestParam4 = eCSearchRequestViewModel.c;
            if (eCSearchRequestParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                eCSearchRequestParam4 = null;
            }
            eCSearchRequestParam4.setHasMore(searchCommodityAggregateResponse.getHasMore());
            ECSearchRequestParam eCSearchRequestParam5 = eCSearchRequestViewModel.c;
            if (eCSearchRequestParam5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            } else {
                eCSearchRequestParam = eCSearchRequestParam5;
            }
            GlobalDoodleConfig globalDoodleConfig2 = searchCommodityAggregateResponse.getGlobalDoodleConfig();
            if (globalDoodleConfig2 != null) {
                i = globalDoodleConfig2.shownCount;
            } else {
                i = 0;
            }
            eCSearchRequestParam.shownCount = i;
            InterfaceC1181730gkS interfaceC1181730gkS = ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).j;
            if (interfaceC1181730gkS != null) {
                interfaceC1181730gkS.LJFF(2, searchCommodityAggregateResponse, (SearchResultParam) aLambdaS499S0200000_26.l0, false);
            }
        } else {
            InterfaceC1181730gkS interfaceC1181730gkS2 = ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).j;
            if (interfaceC1181730gkS2 != null) {
                interfaceC1181730gkS2.LJI(2, i2, searchCommodityAggregateResponse.status_msg, searchCommodityAggregateResponse, (SearchResultParam) aLambdaS499S0200000_26.l0, null);
            }
        }
        ((ECSearchRequestViewModel) aLambdaS499S0200000_26.l1).h.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) throws Throwable {
        int i;
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS499S0200000_26.l0), R.layout.__res_0x7f0d0945, customTail, true);
        ((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wia);
        ((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).f12114m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wh__res_0x7f0a936b);
        ((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2m8_res_0x7f0aba1f);
        ((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).j = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m9__res_0x7f0a58e3);
        ((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).k = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m9__res_0x7f0a58e5);
        ((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).o = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m_a_res_0x7f0a58e6);
        DuxImageView duxImageView = ((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).o;
        if (duxImageView != null) {
            if (LongPressPanelRemoveRightArrowExp.LIZ()) {
                i = 8;
            } else {
                i = 0;
            }
            duxImageView.setVisibility(i);
        }
        if (((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).LJIL().LIZ()) {
            ((LPPSearchPictureModule) aLambdaS499S0200000_26.l1).LJJIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String str;
        String enterSearchFrom;
        String enterFromSecond;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        ViewStatus viewStatus = (ViewStatus) obj;
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS499S0200000_26.l0, R.id.jww);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS499S0200000_26.l0, R.id._0x3_res_0x7f0aaf41);
        if (frameLayout != null) {
            View view = (View) aLambdaS499S0200000_26.l0;
            final SearchResultCommodityFragmentForDialog searchResultCommodityFragmentForDialog = (SearchResultCommodityFragmentForDialog) aLambdaS499S0200000_26.l1;
            if (viewStatus != null) {
                int i = C1163450gGy.LIZ[viewStatus.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                        frameLayout.getLayoutParams().height = DuxUnitExtensionKt.dp2px(14);
                        if (view != null) {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            DisplayUtils.ScreenType screenType = DisplayUtils.LIZ;
                            layoutParams.height = DisplayUtils.LIZ(view.getContext());
                        }
                        ImageView imageView = searchResultCommodityFragmentForDialog.f9480m;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        searchResultCommodityFragmentForDialog.cY(true);
                    }
                } else {
                    ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0gGu
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                FragmentActivity fragmentActivity;
                                ViewTreeObserver viewTreeObserver2 = frameLayout.getViewTreeObserver();
                                if (viewTreeObserver2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                                }
                                Context context = searchResultCommodityFragmentForDialog.getContext();
                                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                    if (SearchAmbientRefactorAB.LIZ()) {
                                        AmbientBackgroundHelper ambientBackgroundHelper = C0ZIJ.LIZIZ(fragmentActivity).f;
                                        if (ambientBackgroundHelper != null) {
                                            ambientBackgroundHelper.zl1();
                                            return;
                                        }
                                        return;
                                    }
                                    ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ(fragmentActivity).e;
                                    if (scrollHeadBgHelper == null) {
                                        return;
                                    }
                                    scrollHeadBgHelper.Bl1();
                                }
                            }
                        });
                    }
                    C1220130hkO.LIZLLL(frameLayout);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                    if (view != null) {
                        view.getLayoutParams().height = -1;
                    }
                    ImageView imageView2 = searchResultCommodityFragmentForDialog.f9480m;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    searchResultCommodityFragmentForDialog.cY(false);
                    SlideUpMobEvent slideUpMobEvent = new SlideUpMobEvent();
                    SearchIntermediateViewModel searchIntermediateViewModel = searchResultCommodityFragmentForDialog.A;
                    if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    slideUpMobEvent.LJJI("is_searchbar", str);
                    SearchEnterParam searchEnterParamCX = searchResultCommodityFragmentForDialog.cX();
                    String searchFrom = null;
                    if (searchEnterParamCX != null) {
                        enterSearchFrom = searchEnterParamCX.getEnterSearchFrom();
                    } else {
                        enterSearchFrom = null;
                    }
                    slideUpMobEvent.LJJIJIIJI(enterSearchFrom);
                    SearchEnterParam searchEnterParamCX2 = searchResultCommodityFragmentForDialog.cX();
                    if (searchEnterParamCX2 != null) {
                        enterFromSecond = searchEnterParamCX2.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    slideUpMobEvent.LJJJLL(enterFromSecond);
                    SearchResultParam searchResultParamLJJ = searchResultCommodityFragmentForDialog.LJJ();
                    if (searchResultParamLJJ != null) {
                        searchFrom = searchResultParamLJJ.getSearchFrom();
                    }
                    slideUpMobEvent.LJJJLZIJ(searchFrom);
                    slideUpMobEvent.post();
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        String str;
        String enterSearchFrom;
        String enterFromSecond;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        ViewStatus viewStatus = (ViewStatus) obj;
        final FrameLayout frameLayout = (FrameLayout) ((SearchResultFragmentForDialog) aLambdaS499S0200000_26.l1)._$_findCachedViewById(R.id.jww);
        if (frameLayout != null) {
            final SearchResultFragmentForDialog searchResultFragmentForDialog = (SearchResultFragmentForDialog) aLambdaS499S0200000_26.l1;
            View view = (View) aLambdaS499S0200000_26.l0;
            if (viewStatus != null) {
                int i = C1163460gGz.LIZ[viewStatus.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        View view_$_findCachedViewById = searchResultFragmentForDialog._$_findCachedViewById(R.id._0x3_res_0x7f0aaf41);
                        if (view_$_findCachedViewById != null) {
                            view_$_findCachedViewById.setVisibility(0);
                        }
                        frameLayout.getLayoutParams().height = DuxUnitExtensionKt.dp2px(14);
                        if (view != null) {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            DisplayUtils.ScreenType screenType = DisplayUtils.LIZ;
                            layoutParams.height = DisplayUtils.LIZ(view.getContext());
                        }
                        ImageView imageView = searchResultFragmentForDialog.f9480m;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        searchResultFragmentForDialog.bY(true);
                    }
                } else {
                    ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0gGv
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                FragmentActivity fragmentActivity;
                                ViewTreeObserver viewTreeObserver2 = frameLayout.getViewTreeObserver();
                                if (viewTreeObserver2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                                }
                                Context context = searchResultFragmentForDialog.getContext();
                                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                    if (SearchAmbientRefactorAB.LIZ()) {
                                        AmbientBackgroundHelper ambientBackgroundHelper = C0ZIJ.LIZIZ(fragmentActivity).f;
                                        if (ambientBackgroundHelper != null) {
                                            ambientBackgroundHelper.zl1();
                                            return;
                                        }
                                        return;
                                    }
                                    ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ(fragmentActivity).e;
                                    if (scrollHeadBgHelper == null) {
                                        return;
                                    }
                                    scrollHeadBgHelper.Bl1();
                                }
                            }
                        });
                    }
                    C1220130hkO.LIZLLL(frameLayout);
                    View view_$_findCachedViewById2 = searchResultFragmentForDialog._$_findCachedViewById(R.id._0x3_res_0x7f0aaf41);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.setVisibility(8);
                    }
                    if (view != null) {
                        view.getLayoutParams().height = -1;
                    }
                    ImageView imageView2 = searchResultFragmentForDialog.f9480m;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    searchResultFragmentForDialog.bY(false);
                    SlideUpMobEvent slideUpMobEvent = new SlideUpMobEvent();
                    SearchIntermediateViewModel searchIntermediateViewModel = searchResultFragmentForDialog.A;
                    if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    slideUpMobEvent.LJJI("is_searchbar", str);
                    SearchEnterParam searchEnterParamCX = searchResultFragmentForDialog.cX();
                    String searchFrom = null;
                    if (searchEnterParamCX != null) {
                        enterSearchFrom = searchEnterParamCX.getEnterSearchFrom();
                    } else {
                        enterSearchFrom = null;
                    }
                    slideUpMobEvent.LJJIJIIJI(enterSearchFrom);
                    SearchEnterParam searchEnterParamCX2 = searchResultFragmentForDialog.cX();
                    if (searchEnterParamCX2 != null) {
                        enterFromSecond = searchEnterParamCX2.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    slideUpMobEvent.LJJJLL(enterFromSecond);
                    SearchResultParam searchResultParamLJJ = searchResultFragmentForDialog.LJJ();
                    if (searchResultParamLJJ != null) {
                        searchFrom = searchResultParamLJJ.getSearchFrom();
                    }
                    slideUpMobEvent.LJJJLZIJ(searchFrom);
                    slideUpMobEvent.post();
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS499S0200000_26 aLambdaS499S0200000_26, Object obj) {
        int childCount;
        C874120YAt c874120YAt;
        Object next;
        String strLJIIJ;
        InterfaceC1189960gxj interfaceC1189960gxj;
        String strLJIIJ2;
        InterfaceC1189960gxj interfaceC1189960gxj2;
        int childCount2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        RecyclerView.ViewHolder childViewHolder;
        final DeconstructEntity deconstructEntity = (DeconstructEntity) obj;
        List<DeconstructEntity> listI0 = ((DeconstructGuideSearchModule) aLambdaS499S0200000_26.l1).I0();
        if (listI0 != null) {
            Iterator<T> it = listI0.iterator();
            while (it.hasNext()) {
                ((DeconstructEntity) it.next()).setSelected(false);
            }
        }
        deconstructEntity.setSelected(true);
        DeconstructGuideSearchModule deconstructGuideSearchModule = (DeconstructGuideSearchModule) aLambdaS499S0200000_26.l1;
        AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(103);
        RecyclerView recyclerView = deconstructGuideSearchModule.f;
        if (recyclerView != null) {
            childCount = recyclerView.getChildCount();
        } else {
            childCount = 0;
        }
        Object obj2 = null;
        if (childCount > 0) {
            RecyclerView recyclerView2 = deconstructGuideSearchModule.f;
            if (recyclerView2 != null) {
                childCount2 = recyclerView2.getChildCount();
                if (childCount2 >= 0) {
                }
            } else {
                childCount2 = 0;
            }
            int i = 0;
            while (true) {
                RecyclerView recyclerView3 = deconstructGuideSearchModule.f;
                if (recyclerView3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView3, i)) != null) {
                    RecyclerView recyclerView4 = deconstructGuideSearchModule.f;
                    if (recyclerView4 != null) {
                        childViewHolder = recyclerView4.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    } else {
                        childViewHolder = null;
                    }
                    if ((childViewHolder instanceof C1190120gxz) && childViewHolder != null) {
                        aFLambdaS384S0000000_26.invoke(childViewHolder);
                    }
                }
                if (i == childCount2) {
                    break;
                }
                i++;
            }
        }
        final DeconstructGuideSearchModule deconstructGuideSearchModule2 = (DeconstructGuideSearchModule) aLambdaS499S0200000_26.l1;
        RecyclerView recyclerView5 = deconstructGuideSearchModule2.f;
        if (recyclerView5 != null) {
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS499S0200000_26.l0;
            TimonTransmit.android_view_View_post(recyclerView5, new Runnable() { // from class: X.0gxx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Fragment fragment;
                    List<DeconstructEntity> listI02;
                    C0ZHL c0zhlB0 = deconstructGuideSearchModule2.B0();
                    if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && !fragment.isDetached() && !fragmentActivity.isFinishing() && (listI02 = deconstructGuideSearchModule2.I0()) != null) {
                        int iIndexOf = listI02.indexOf(deconstructEntity);
                        RecyclerView recyclerView6 = deconstructGuideSearchModule2.f;
                        if (recyclerView6 != null) {
                            recyclerView6.smoothScrollToPosition(iIndexOf);
                        }
                    }
                }
            });
        }
        C0ZHL c0zhlB0 = ((DeconstructGuideSearchModule) aLambdaS499S0200000_26.l1).B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C0Z4H) {
                obj2 = next;
            }
            C0Z4H c0z4h = (C0Z4H) obj2;
            if (c0z4h != null) {
                Pair[] pairArr = new Pair[1];
                C1189990gxm c1189990gxm = ((DeconstructGuideSearchModule) aLambdaS499S0200000_26.l1).e;
                String str = "";
                if (c1189990gxm == null || (interfaceC1189960gxj2 = c1189990gxm.g) == null || (strLJIIJ = interfaceC1189960gxj2.LJIIJ()) == null) {
                    strLJIIJ = "";
                }
                pairArr[0] = new Pair("search_source", strLJIIJ);
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.CLICK_GUIDE_SEARCH_WORD);
                C1189990gxm c1189990gxm2 = ((DeconstructGuideSearchModule) aLambdaS499S0200000_26.l1).e;
                if (c1189990gxm2 != null && (interfaceC1189960gxj = c1189990gxm2.g) != null && (strLJIIJ2 = interfaceC1189960gxj.LJIIJ()) != null) {
                    str = strLJIIJ2;
                }
                c1172030gUo.LJ(str);
                c0z4h.LJJLIIIJL(c1172030gUo.LIZIZ(), mapHashMapOf);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$52(kotlin.jvm.internal.ALambdaS499S0200000_26 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$52(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0152  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.ref.SoftReference] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.ss.android.ugc.aweme.base.model.UrlModel] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$59(kotlin.jvm.internal.ALambdaS499S0200000_26 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$59(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS499S0200000_26 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$6(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$60(kotlin.jvm.internal.ALambdaS499S0200000_26 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$60(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$65(kotlin.jvm.internal.ALambdaS499S0200000_26 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$65(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS499S0200000_26 r11, java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$19(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$90(kotlin.jvm.internal.ALambdaS499S0200000_26 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$90(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(61:0|2|(1:90)(1:10)|11|(1:13)|14|(1:16)(1:89)|17|(2:19|(2:27|(1:29)))(1:88)|(3:31|(1:33)|34)(1:87)|35|(2:37|(1:39)(1:86))(0)|40|(1:42)|43|(1:47)|48|(1:85)(1:52)|53|(8:55|(1:83)(1:59)|60|(1:82)(1:64)|65|(1:81)(1:69)|70|(2:72|(1:80))(0))(1:84)|74|(1:76)|77|(3:79|244|91)|(3:246|94|95)|(33:97|(5:99|(3:102|(2:251|104)(1:252)|100)|250|107|105)(2:107|105)|115|(1:117)|118|(1:120)|121|(1:160)(1:126)|127|(6:129|(1:131)|132|(1:136)|137|(4:(1:144)|145|(1:147)(1:154)|148))(2:155|(1:159))|(1:153)|152|242|161|164|(10:166|(1:168)|169|240|170|(3:174|(1:176)(1:179)|177)|178|182|(6:185|248|186|258|257|183)|256)|189|(3:(3:238|192|(1:194))|195|198)|199|(3:201|(1:224)(1:205)|206)(2:225|(1:229))|207|(3:209|(1:211)|212)|213|(1:215)|216|(4:219|(1:265)(3:262|223|266)|263|217)|260|230|(1:232)|233|(1:235)|236|237)|106|(3:109|(2:111|254)(1:255)|112)|253|113|115|(0)|118|(0)|121|(1:160)(0)|127|(0)(0)|(2:150|153)(0)|152|242|161|164|(0)|189|(0)|199|(0)(0)|207|(0)|213|(0)|216|(1:217)|260|230|(0)|233|(0)|236|237) */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0446, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0447, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS499S0200000_26 r24, java.lang.Object r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$2(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0231 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$58(kotlin.jvm.internal.ALambdaS499S0200000_26 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS499S0200000_26.invoke$58(kotlin.jvm.internal.ALambdaS499S0200000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(HorizonSearchTagPresenter horizonSearchTagPresenter, HolderAbilityVM holderAbilityVM, int i) {
        super(1);
        this.$t = i;
        this.l1 = horizonSearchTagPresenter;
        this.l0 = holderAbilityVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(C1230580i1F c1230580i1F, C1230580i1F c1230580i1F2, BaseDataFlowViewModel<Aweme, FlowAwemeSet>.a aVar) {
        super(1);
        this.$t = aVar;
        this.l1 = c1230580i1F;
        this.l0 = c1230580i1F2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(Function1 function1, Function1<? super SearchResultParam, Unit> function12, SearchSugEntity searchSugEntity) {
        super(1);
        this.$t = searchSugEntity;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(ScanCommodityNewActivity scanCommodityNewActivity, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = scanCommodityNewActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS499S0200000_26(C1208060hQv c1208060hQv, C1208060hQv c1208060hQv2, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l1 = c1208060hQv;
        this.l0 = c1208060hQv2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(DebugComponent debugComponent, C05WE c05we, int i) {
        super(1);
        this.$t = i;
        this.l1 = debugComponent;
        this.l0 = c05we;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(HorizonSearchTagPresenter horizonSearchTagPresenter, SearchTagViewGroup searchTagViewGroup, int i) {
        super(1);
        this.$t = i;
        this.l1 = horizonSearchTagPresenter;
        this.l0 = searchTagViewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS499S0200000_26(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = iReturn;
    }
}
