package kotlin.jvm.internal;

import X.AbstractC21352718aY;
import X.AbstractC21360818br;
import X.AnonymousClass0195;
import X.C03CW;
import X.C03VX;
import X.C1075280dyl;
import X.C1138460fcf;
import X.C1729700v0H;
import X.C18G0;
import X.C18G1;
import X.C18I2;
import X.C18I4;
import X.C18OD;
import X.C18OE;
import X.C18Y5;
import X.C18YQ;
import X.C192R;
import X.C192Y;
import X.C193I;
import X.C19818112Zc;
import X.C19AO;
import X.C19BE;
import X.C19IJ;
import X.C19VI;
import X.C19XI;
import X.C1GPY;
import X.C1IUN;
import X.C21292118Ea;
import X.C21292218Eb;
import X.C21313518Mg;
import X.C21365218cZ;
import X.C21505818zF;
import X.C215161192e;
import X.C21588719Uc;
import X.C21589719Um;
import X.C21631219eN;
import X.C2382191I7a;
import X.C448601i5;
import X.C545990LMs;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1659530tB6;
import X.InterfaceC1681770tky;
import X.InterfaceC215158192b;
import X.InterfaceC21579719Qq;
import X.InterfaceC2209508eQ;
import X.InterfaceC537170KvI;
import X.InterfaceC877700YOn;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.ButtonIconTransitAnime;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.GoodsDisplayTransitAnime;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.ugc.aweme.novelapi.flavorpaas_adapt.NovelDefaultFlavorService;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ad.splash.core.model.compliance.GoodsCardStyle;
import com.ss.android.ad.splash.goods.card.SplashGoodsCardsContainerView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdHintPersonalRecommendService;
import com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrRefineExperiment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeTiming;
import com.ss.android.ugc.aweme.bullet.bridge.common.CalendarMethod;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.service.AdAnchorLandPageService;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils.MannorAnchorUtils$provideViewPosition$1;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.pitaya.utils.RetryTaskWorker$attemptTask$1;
import com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.statistics.BulletGetDeviceIdQueryStatsMethod;
import com.ss.android.ugc.aweme.compliance.business.statistics.GetDeviceIdQueryStatsMethod;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter;
import com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService;
import com.ss.android.ugc.aweme.dylite_homepage_setting.setting.DyLiteHomePageSettingDialog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction;
import com.ss.android.ugc.aweme.feed.experiment.FeedAdCleanModeSetting;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.LongPressPanelHardAdFeedbackModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.playable.MaskModel;
import com.ss.android.ugc.aweme.feed.model.playable.RewardInfoModel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.feed.visual_speech.constant.VisualSpeechPanelLifecycle;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.general.VisualSpeechContainerPresenter;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.general.VisualSpeechVideoTransPresenter;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.highlight.VisualSpeechHighlightPresenter;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.VisualSpeechTextView;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.streak.bridge.ImSaveBase64DataToClientAndUploadMethod;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.metrics.DislikeEvent;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.PadMultiScreenServiceImpl;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableDownloadBarView;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v3.GrandRewardDelegate;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.FeedRewardVideoPendantManager;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.RewardVideoDualWidgetInfo;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.web.jsbridge.CalendarJsMethod;
import com.ss.android.ugc.aweme.wechattask.WeChatTaskPresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.nle.CloudCompilerTask;
import com.ss.android.ugc.gamora.editor.nle.http.CloudCompilerAuthenticationResponse;
import com.ss.android.ugc.gamora.editor.nle.http.CloudCompilerTokenBean;
import com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ALambdaS517S0200000_44 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(C18G1 c18g1, C18G1 c18g12, CompletionBlock<C18G0> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l1 = c18g1;
        this.l0 = c18g12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(C18I4 c18i4, C18I4 c18i42, com.bytedance.ies.xbridge.model.idl.CompletionBlock<C18I2> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l1 = c18i4;
        this.l0 = c18i42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(C21505818zF c21505818zF, C21505818zF c21505818zF2, Map.Entry<String, ComponentData> entry) {
        super(1);
        this.$t = entry;
        this.l1 = c21505818zF;
        this.l0 = c21505818zF2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(C192R c192r, InterfaceC215158192b interfaceC215158192b, int i) {
        super(1);
        this.$t = i;
        this.l1 = c192r;
        this.l0 = interfaceC215158192b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(C192Y c192y, InterfaceC215158192b interfaceC215158192b, int i) {
        super(1);
        this.$t = i;
        this.l1 = c192y;
        this.l0 = interfaceC215158192b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(C19AO c19ao, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c19ao;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(C19BE c19be, C19BE c19be2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c19be;
        this.l0 = c19be2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(Context context, IRoomState iRoomState, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = iRoomState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(ButtonIconTransitAnime buttonIconTransitAnime, C18Y5 c18y5, int i) {
        super(1);
        this.$t = i;
        this.l1 = buttonIconTransitAnime;
        this.l0 = c18y5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(GoodsDisplayTransitAnime goodsDisplayTransitAnime, C18Y5 c18y5, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodsDisplayTransitAnime;
        this.l0 = c18y5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(SplashGoodsCardsContainerView splashGoodsCardsContainerView, GoodsCardStyle goodsCardStyle, int i) {
        super(1);
        this.$t = i;
        this.l1 = splashGoodsCardsContainerView;
        this.l0 = goodsCardStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(CalendarMethod calendarMethod, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(1);
        this.$t = i;
        this.l1 = calendarMethod;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(AdAnchorLandPageService adAnchorLandPageService, AdAnchorLandPageService adAnchorLandPageService2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = adAnchorLandPageService;
        this.l0 = adAnchorLandPageService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(BaseNativeButtonView baseNativeButtonView, ViewGroup.LayoutParams layoutParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseNativeButtonView;
        this.l0 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(MannorAnchorUtils$provideViewPosition$1 mannorAnchorUtils$provideViewPosition$1, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = mannorAnchorUtils$provideViewPosition$1;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(BulletGetDeviceIdQueryStatsMethod bulletGetDeviceIdQueryStatsMethod, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(1);
        this.$t = i;
        this.l1 = bulletGetDeviceIdQueryStatsMethod;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(GetDeviceIdQueryStatsMethod getDeviceIdQueryStatsMethod, BaseCommonJavaMethod.IReturn iReturn, int i) {
        super(1);
        this.$t = i;
        this.l1 = getDeviceIdQueryStatsMethod;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(FeedDislikeBasePresenter feedDislikeBasePresenter, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedDislikeBasePresenter;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(CoCreateActionPresenter coCreateActionPresenter, CoCreatorInvitationAction coCreatorInvitationAction, int i) {
        super(1);
        this.$t = i;
        this.l1 = coCreateActionPresenter;
        this.l0 = coCreatorInvitationAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(LongPressPanelHardAdFeedbackModule longPressPanelHardAdFeedbackModule, LongPressPanelHardAdFeedbackModule longPressPanelHardAdFeedbackModule2, Ref.ObjectRef<Aweme> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = longPressPanelHardAdFeedbackModule;
        this.l0 = longPressPanelHardAdFeedbackModule2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(FeedComponentsRoot feedComponentsRoot, IFeedComponent iFeedComponent, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedComponentsRoot;
        this.l0 = iFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(FeedSearchBaseBarPresenter feedSearchBaseBarPresenter, AsyncQuery asyncQuery, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedSearchBaseBarPresenter;
        this.l0 = asyncQuery;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(VisualSpeechContainerPresenter visualSpeechContainerPresenter, C19VI c19vi, int i) {
        super(1);
        this.$t = i;
        this.l1 = visualSpeechContainerPresenter;
        this.l0 = c19vi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(VisualSpeechVideoTransPresenter visualSpeechVideoTransPresenter, C19VI c19vi, int i) {
        super(1);
        this.$t = i;
        this.l1 = visualSpeechVideoTransPresenter;
        this.l0 = c19vi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(VisualSpeechHighlightPresenter visualSpeechHighlightPresenter, C19VI c19vi, int i) {
        super(1);
        this.$t = i;
        this.l1 = visualSpeechHighlightPresenter;
        this.l0 = c19vi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod, ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod2, com.bytedance.ies.xbridge.model.idl.CompletionBlock<C18I2> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l1 = imSaveBase64DataToClientAndUploadMethod;
        this.l0 = imSaveBase64DataToClientAndUploadMethod2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(GrandRewardDelegate grandRewardDelegate, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = grandRewardDelegate;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(CalendarJsMethod calendarJsMethod, BaseCommonJavaMethod.IReturn iReturn, int i) {
        super(1);
        this.$t = i;
        this.l1 = calendarJsMethod;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(WeChatTaskPresenter weChatTaskPresenter, VideoItemParams videoItemParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = weChatTaskPresenter;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(SocialGoldPresenter socialGoldPresenter, VideoItemParams videoItemParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = socialGoldPresenter;
        this.l0 = videoItemParams;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS517S0200000_44.l0;
        final C19XI c19xi = (C19XI) aLambdaS517S0200000_44.l1;
        execute.asyncService(activity, c19xi.LIZ, new SimpleServiceLoadCallback() { // from class: X.19XJ
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerToolsService iComposerToolsService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().toolsService();
                Activity activity2 = activity;
                C19XI c19xi2 = c19xi;
                String str = c19xi2.LIZ;
                Bitmap bitmap = c19xi2.LIZIZ;
                String str2 = c19xi2.LIZJ;
                boolean z = c19xi2.LIZLLL;
                IComposerToolsService.VideoConfig videoConfig = new IComposerToolsService.VideoConfig(c19xi2.LJ.LIZ, 1.7777778f, 30, 1048576, 11000);
                C19XI c19xi3 = c19xi;
                Float f = c19xi3.LJ.LIZLLL;
                if (f != null) {
                    videoConfig.setAspectRatio(f.floatValue());
                }
                Integer num = c19xi3.LJ.LIZIZ;
                if (num != null) {
                    videoConfig.setFps(num.intValue());
                }
                Integer num2 = c19xi3.LJ.LIZJ;
                if (num2 != null) {
                    videoConfig.setBitrate(num2.intValue());
                }
                Integer num3 = c19xi3.LJ.LJ;
                if (num3 != null) {
                    videoConfig.setScrollTimePerPage(num3.intValue());
                }
                C1727150uwA c1727150uwA = c19xi.LJFF;
                IComposerToolsService.MonitorParams monitorParams = new IComposerToolsService.MonitorParams(c1727150uwA.LIZ, c1727150uwA.LIZIZ);
                final C19XI c19xi4 = c19xi;
                iComposerToolsService.produceVideoWithPicture(activity2, str, bitmap, str2, z, videoConfig, monitorParams, new IComposerToolsService.ProduceVideoCallback() { // from class: X.19XL
                    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService.ProduceVideoCallback
                    public final void onProgress(float f2) {
                        c19xi4.LJI.LIZIZ(f2);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService.ProduceVideoCallback
                    public final void onFail(String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        c19xi4.LJI.LIZ(errorMsg);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService.ProduceVideoCallback
                    public final void onSuccess(String videoPath, String imagePath) {
                        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
                        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                        c19xi4.LJI.LIZJ(videoPath, imagePath);
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ButtonIconTransitAnime buttonIconTransitAnime = (ButtonIconTransitAnime) aLambdaS517S0200000_44.l1;
        C18Y5 c18y5 = (C18Y5) aLambdaS517S0200000_44.l0;
        buttonIconTransitAnime.getClass();
        AbstractC21352718aY.LJI(c18y5, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ICalendarManager.ErrorCode errorCode = (ICalendarManager.ErrorCode) obj;
        if (errorCode != null) {
            CalendarMethod calendarMethod = (CalendarMethod) aLambdaS517S0200000_44.l1;
            InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aLambdaS517S0200000_44.l0;
            if (interfaceC537170KvI == null) {
                calendarMethod.getClass();
            } else {
                calendarMethod.LIZIZ(interfaceC537170KvI, errorCode, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final C19BE c19be = (C19BE) aLambdaS517S0200000_44.l1;
        TransmitHandler transmitHandler = c19be.LJ;
        final Function1 function1 = (Function1) aLambdaS517S0200000_44.l0;
        transmitHandler.post(new Runnable() { // from class: X.19BF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (zBooleanValue) {
                    function1.invoke(Boolean.TRUE);
                    C19BE c19be2 = c19be;
                    QmiHandler.removeCallbacksAndMessages2(c19be2.LJ, null);
                    c19be2.LIZLLL.quitSafely();
                    return;
                }
                final C19BE c19be3 = c19be;
                if (c19be3.LJFF < c19be3.LIZ) {
                    TransmitHandler transmitHandler2 = c19be3.LJ;
                    final Function1<Boolean, Unit> function12 = function1;
                    transmitHandler2.postDelayed(new Runnable() { // from class: X.19BG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            long j;
                            C19BE c19be4 = c19be3;
                            Function1<Boolean, Unit> function13 = function12;
                            int i = c19be4.LJFF + 1;
                            c19be4.LJFF = i;
                            if (i == 1) {
                                j = c19be4.LIZIZ;
                            } else {
                                j = 0;
                            }
                            c19be4.LJ.postDelayed(new RetryTaskWorker$attemptTask$1(c19be4, function13), j);
                        }
                    }, c19be3.LIZIZ);
                } else {
                    function1.invoke(Boolean.FALSE);
                    C19BE c19be4 = c19be;
                    QmiHandler.removeCallbacksAndMessages2(c19be4.LJ, null);
                    c19be4.LIZLLL.quitSafely();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ((FeedDislikeBasePresenter) aLambdaS517S0200000_44.l1).LJJJLL((Context) aLambdaS517S0200000_44.l0, null, R.string.network_unavailable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GoodsDisplayTransitAnime goodsDisplayTransitAnime = (GoodsDisplayTransitAnime) aLambdaS517S0200000_44.l1;
        C18Y5 c18y5 = (C18Y5) aLambdaS517S0200000_44.l0;
        goodsDisplayTransitAnime.getClass();
        AbstractC21352718aY.LJI(c18y5, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ((FeedDislikeBasePresenter) aLambdaS517S0200000_44.l1).LJJJLL((Context) aLambdaS517S0200000_44.l0, null, R.string.network_unavailable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        CoCreateActionPresenter coCreateActionPresenter = (CoCreateActionPresenter) aLambdaS517S0200000_44.l1;
        Intrinsics.checkNotNull(baseResponse);
        coCreateActionPresenter.LJFF(baseResponse, (CoCreatorInvitationAction) aLambdaS517S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Float f = (Float) obj;
        VisualSpeechContainerPresenter visualSpeechContainerPresenter = (VisualSpeechContainerPresenter) aLambdaS517S0200000_44.l1;
        Intrinsics.checkNotNull(f);
        visualSpeechContainerPresenter.LJJIJLIJ(1 + f.floatValue(), (C19VI) aLambdaS517S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Integer num = (Integer) obj;
        VisualSpeechVideoTransPresenter visualSpeechVideoTransPresenter = (VisualSpeechVideoTransPresenter) aLambdaS517S0200000_44.l1;
        Intrinsics.checkNotNull(num);
        visualSpeechVideoTransPresenter.LJJIJLIJ(num.intValue(), (C19VI) aLambdaS517S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        if (((VisualSpeechPanelLifecycle) obj) == VisualSpeechPanelLifecycle.HIDDEN) {
            ((VisualSpeechVideoTransPresenter) aLambdaS517S0200000_44.l1).LJJIJLIJ(0, (C19VI) aLambdaS517S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.LJII((Context) aLambdaS517S0200000_44.l0, (IRoomState) aLambdaS517S0200000_44.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ICalendarManager.ErrorCode errorCode = (ICalendarManager.ErrorCode) obj;
        CalendarJsMethod calendarJsMethod = (CalendarJsMethod) aLambdaS517S0200000_44.l1;
        BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS517S0200000_44.l0;
        Intrinsics.checkNotNull(errorCode);
        if (iReturn == null) {
            calendarJsMethod.getClass();
        } else {
            calendarJsMethod.LJIIIIZZ(iReturn, errorCode, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ICalendarManager.ErrorCode errorCode = (ICalendarManager.ErrorCode) obj;
        if (errorCode != null) {
            CalendarJsMethod calendarJsMethod = (CalendarJsMethod) aLambdaS517S0200000_44.l1;
            BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS517S0200000_44.l0;
            if (iReturn == null) {
                calendarJsMethod.getClass();
            } else {
                calendarJsMethod.LJIIIIZZ(iReturn, errorCode, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ((C21505818zF) aLambdaS517S0200000_44.l1).LIZLLL.put(((Map.Entry) aLambdaS517S0200000_44.l0).getKey(), Result.m1865boximpl(((Result) obj).m1875unboximpl()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ICalendarManager.ErrorCode errorCode = (ICalendarManager.ErrorCode) obj;
        CalendarMethod calendarMethod = (CalendarMethod) aLambdaS517S0200000_44.l1;
        InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aLambdaS517S0200000_44.l0;
        Intrinsics.checkNotNull(errorCode);
        if (interfaceC537170KvI == null) {
            calendarMethod.getClass();
        } else {
            calendarMethod.LIZIZ(interfaceC537170KvI, errorCode, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            CalendarMethod calendarMethod = (CalendarMethod) aLambdaS517S0200000_44.l1;
            calendarMethod.LIZIZ((InterfaceC537170KvI) aLambdaS517S0200000_44.l0, (ICalendarManager.ErrorCode) pair.getFirst(), GsonProtectorUtils.toJsonTree(calendarMethod.a, pair.getSecond()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        AdAnchorLandPageService adAnchorLandPageService = (AdAnchorLandPageService) aLambdaS517S0200000_44.l1;
        String str = (String) ((Ref.ObjectRef) aLambdaS517S0200000_44.l0).element;
        adAnchorLandPageService.getClass();
        adAnchorLandPageService.LIZLLL(0, Integer.valueOf(((AdAnchorLandPageService) aLambdaS517S0200000_44.l1).LJI), str, ((Throwable) obj).toString());
        AdALogHelper.LJIIIIZZ(((AdAnchorLandPageService) aLambdaS517S0200000_44.l1).LIZ, "request onError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS517S0200000_44.l0).invoke();
        ((DyLiteHomePageSettingDialog) aLambdaS517S0200000_44.l1).getClass();
        DyLiteHomePageSettingDialog.LIZJ();
        ((IDyliteHomePageSettingService) ((DyLiteHomePageSettingDialog) aLambdaS517S0200000_44.l1).LIZLLL.getValue()).notifySettingDialogEditUpload(false, null, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        C1075280dyl it = (C1075280dyl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Disposable disposable = ChapterUtil.LIZ;
        if (ChapterUtil.LJFF((Aweme) aLambdaS517S0200000_44.l0)) {
            ((Function0) aLambdaS517S0200000_44.l1).invoke();
            ChapterUtil.LJI(1, it.LIZ, (Aweme) aLambdaS517S0200000_44.l0);
            ((Aweme) aLambdaS517S0200000_44.l0).recommendChapterInfo = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[PHI: r1
      0x0017: PHI (r1v2 com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) = 
      (r1v1 com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException)
      (r1v6 com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException)
     binds: [B:9:0x0015, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS517S0200000_44 r3, java.lang.Object r4) {
        /*
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto Lb
            r1 = r4
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
            if (r1 != 0) goto L17
        Lb:
            java.lang.Throwable r1 = r4.getCause()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
            if (r1 == 0) goto L2c
        L17:
            java.lang.Object r2 = r1.getRawResponse()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.base.api.BaseResponse
            if (r0 == 0) goto L2c
            java.lang.Object r1 = r3.l1
            com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter r1 = (com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter) r1
            com.ss.android.ugc.aweme.base.api.BaseResponse r2 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r2
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction r0 = (com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction) r0
            r1.LJFF(r2, r0)
        L2c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS517S0200000_44.invoke$24(kotlin.jvm.internal.ALambdaS517S0200000_44, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Map.Entry life = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(life, "life");
        List list = (List) ((LinkedHashMap) ((FeedComponentsRoot) aLambdaS517S0200000_44.l1).k).get(life.getKey());
        if (list != null) {
            list.add((IFeedComponent) aLambdaS517S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        String aid;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ISearchGoldService iSearchGoldServiceLLLLZI = C1IUN.LIZJ.LLLLZI();
        Aweme awemeLJJIJLIJ = ((FeedSearchBaseBarPresenter) aLambdaS517S0200000_44.l1).LJJIJLIJ();
        String wordOfOneWord = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        InterfaceC21579719Qq interfaceC21579719Qq = ((FeedSearchBaseBarPresenter) aLambdaS517S0200000_44.l1).s;
        if (interfaceC21579719Qq != null) {
            wordOfOneWord = interfaceC21579719Qq.getWordOfOneWord();
        }
        if (!iSearchGoldServiceLLLLZI.isShowCoinIcon("bottom_search_bar", null, wordOfOneWord, aid)) {
            ((AsyncQuery) aLambdaS517S0200000_44.l0).LJIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((GoodsDisplayTransitAnime) aLambdaS517S0200000_44.l1).LJI = true;
        SplashAdLogger.TRANSIT.i("GoodsDisplayTransitAnime", "transitAnimator cancelled");
        GoodsDisplayTransitAnime goodsDisplayTransitAnime = (GoodsDisplayTransitAnime) aLambdaS517S0200000_44.l1;
        C18Y5 c18y5 = (C18Y5) aLambdaS517S0200000_44.l0;
        goodsDisplayTransitAnime.getClass();
        AbstractC21352718aY.LJI(c18y5, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        final VisualSpeechHighlightPresenter visualSpeechHighlightPresenter = (VisualSpeechHighlightPresenter) aLambdaS517S0200000_44.l1;
        final C19VI c19vi = (C19VI) aLambdaS517S0200000_44.l0;
        if (visualSpeechHighlightPresenter.k == null) {
            visualSpeechHighlightPresenter.LJJIJLIJ(visualSpeechHighlightPresenter.getView());
        }
        VisualSpeechTextView visualSpeechTextView = visualSpeechHighlightPresenter.k;
        if (visualSpeechTextView != null) {
            visualSpeechTextView.setText(c19vi.g, TextView.BufferType.SPANNABLE);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(visualSpeechHighlightPresenter.getView(), R.id.oj6).setVisibility(0);
        VisualSpeechTextView visualSpeechTextView2 = visualSpeechHighlightPresenter.k;
        if (visualSpeechTextView2 != null) {
            TimonTransmit.android_view_View_post(visualSpeechTextView2, new Runnable() { // from class: X.19VC
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 668
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19VC.run():void");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        String strLIZIZ;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            strLIZIZ = C1729700v0H.LIZIZ(iMUser, ((C18G1) aLambdaS517S0200000_44.l1).getConvId());
        } else {
            strLIZIZ = "";
        }
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS517S0200000_44.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C18G0.class);
        ((C18G0) xBaseModelCreateXModel).setDisplayName(strLIZIZ);
        completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        INovelService execute = (INovelService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ((Function1) aLambdaS517S0200000_44.l0).invoke(execute);
        C21292118Ea c21292118Ea = (C21292118Ea) aLambdaS517S0200000_44.l1;
        c21292118Ea.LIZLLL = true;
        C21292218Eb.LIZ(c21292118Ea);
        ALog.i(NovelDefaultFlavorService.LIZ.getValue(), "load execute");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            CalendarJsMethod calendarJsMethod = (CalendarJsMethod) aLambdaS517S0200000_44.l1;
            calendarJsMethod.LJIIIIZZ((BaseCommonJavaMethod.IReturn) aLambdaS517S0200000_44.l0, (ICalendarManager.ErrorCode) pair.getFirst(), GsonProtectorUtils.toJsonTree(calendarJsMethod.a, pair.getSecond()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Aweme aweme;
        String eventType;
        C21631219eN c21631219eN = C21631219eN.LIZIZ;
        Context context = ((WeChatTaskPresenter) aLambdaS517S0200000_44.l1).getQContext().context();
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS517S0200000_44.l0;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = (VideoItemParams) aLambdaS517S0200000_44.l0;
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        c21631219eN.onWechatBottomClick(context, aweme, eventType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        WebView webView;
        if (((Boolean) obj).booleanValue()) {
            View viewRealView = ((IKitViewService) aLambdaS517S0200000_44.l0).realView();
            if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("window.__sj_async_content_parse({type:'video', timing: '");
                sb.append(((VideoTranscodeTiming) aLambdaS517S0200000_44.l1).getValue());
                sb.append("'})");
                webView.evaluateJavascript(StringBuilderCache.release(sb), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Activity activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Integer num = ((MannorAnchorUtils$provideViewPosition$1) aLambdaS517S0200000_44.l1).LIZ.get(tag);
        if (num == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS517S0200000_44.l0, num.intValue())) == null) {
            Integer num2 = ((MannorAnchorUtils$provideViewPosition$1) aLambdaS517S0200000_44.l1).LIZIZ.get(tag);
            if (num2 == null) {
                return null;
            }
            View view = (View) aLambdaS517S0200000_44.l0;
            int iIntValue = num2.intValue();
            Context context = view.getContext();
            if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
                return null;
            }
            return activity.findViewById(iIntValue);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) throws JSONException {
        ArrayList arrayList = (ArrayList) obj;
        BulletGetDeviceIdQueryStatsMethod bulletGetDeviceIdQueryStatsMethod = (BulletGetDeviceIdQueryStatsMethod) aLambdaS517S0200000_44.l1;
        InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aLambdaS517S0200000_44.l0;
        Intrinsics.checkNotNull(arrayList);
        bulletGetDeviceIdQueryStatsMethod.getClass();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C18OD c18od = (C18OD) next;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", c18od.LIZ);
                jSONObject.put("query_count", c18od.LIZJ);
                jSONObject.put("value", c18od.LIZIZ);
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("stats", jSONArray);
            interfaceC537170KvI.onSuccess(jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.sta1.bul4", "fir2res14", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC537170KvI.onFailed(0, e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) throws JSONException {
        ArrayList arrayList = (ArrayList) obj;
        GetDeviceIdQueryStatsMethod getDeviceIdQueryStatsMethod = (GetDeviceIdQueryStatsMethod) aLambdaS517S0200000_44.l1;
        BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS517S0200000_44.l0;
        Intrinsics.checkNotNull(arrayList);
        getDeviceIdQueryStatsMethod.getClass();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C18OE c18oe = (C18OE) next;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", c18oe.LIZ);
                jSONObject.put("query_count", c18oe.LIZJ);
                jSONObject.put("value", c18oe.LIZIZ);
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("stats", jSONArray);
            if (iReturn != null) {
                iReturn.onSuccess(jSONObject2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.sta1.get1", "fir2res14", "java/lang/Exception", ProfileManager.VERSION);
            if (iReturn != null) {
                iReturn.onFailed(-1, e.getMessage());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Float f = (Float) obj;
        VisualSpeechVideoTransPresenter visualSpeechVideoTransPresenter = (VisualSpeechVideoTransPresenter) aLambdaS517S0200000_44.l1;
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        C19VI c19vi = (C19VI) aLambdaS517S0200000_44.l0;
        visualSpeechVideoTransPresenter.getClass();
        if (Float.isNaN(fFloatValue)) {
            fFloatValue = 0.0f;
        }
        float f2 = c19vi.c;
        float f3 = (1 + fFloatValue) * f2;
        if (GeneralVideoScalingSettings.LIZ()) {
            C21588719Uc c21588719Uc = new C21588719Uc(f3, f2, PanelType.VISUAL_SPEECH);
            c21588719Uc.LJ = false;
            InterfaceC1058130dX6 interfaceC1058130dX6 = (InterfaceC1058130dX6) visualSpeechVideoTransPresenter.n.getValue();
            if (interfaceC1058130dX6 != null) {
                interfaceC1058130dX6.LIZ(c21588719Uc);
            }
        } else {
            OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) visualSpeechVideoTransPresenter.l.getValue();
            if (onShowHeightChangeListener != null) {
                onShowHeightChangeListener.onShowHeightChange(f3, f2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Pair pair = (Pair) obj;
        VisualSpeechVideoTransPresenter visualSpeechVideoTransPresenter = (VisualSpeechVideoTransPresenter) aLambdaS517S0200000_44.l1;
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        visualSpeechVideoTransPresenter.getClass();
        if (GeneralVideoScalingSettings.LIZ()) {
            C21589719Um c21589719Um = new C21589719Um(fFloatValue, fFloatValue2, 0, PanelType.VISUAL_SPEECH, false);
            InterfaceC1058140dX7 interfaceC1058140dX7 = (InterfaceC1058140dX7) visualSpeechVideoTransPresenter.o.getValue();
            if (interfaceC1058140dX7 != null) {
                interfaceC1058140dX7.LIZ(c21589719Um);
            }
        } else {
            InterfaceC2209508eQ interfaceC2209508eQ = (InterfaceC2209508eQ) visualSpeechVideoTransPresenter.f10128m.getValue();
            if (interfaceC2209508eQ != null) {
                interfaceC2209508eQ.LIZIZ(fFloatValue, fFloatValue2, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Throwable th = (Throwable) obj;
        ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod = (ImSaveBase64DataToClientAndUploadMethod) aLambdaS517S0200000_44.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload error ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        imSaveBase64DataToClientAndUploadMethod.getClass();
        ImSaveBase64DataToClientAndUploadMethod.LIZLLL(5, strRelease);
        com.bytedance.ies.xbridge.model.idl.CompletionBlock completionBlock = (com.bytedance.ies.xbridge.model.idl.CompletionBlock) aLambdaS517S0200000_44.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("upload error ");
        sb2.append(th.getMessage());
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb2), null, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Throwable th = (Throwable) obj;
        int i = C21313518Mg.LIZ;
        String scene = ((C18I4) aLambdaS517S0200000_44.l1).getScene();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload error ");
        sb.append(th.getMessage());
        C21313518Mg.LIZ(5, scene, StringBuilderCache.release(sb));
        com.bytedance.ies.xbridge.model.idl.CompletionBlock completionBlock = (com.bytedance.ies.xbridge.model.idl.CompletionBlock) aLambdaS517S0200000_44.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("upload error ");
        sb2.append(th.getMessage());
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb2), null, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Disposable disposable = ((GrandRewardDelegate) aLambdaS517S0200000_44.l1).i;
        if (disposable != null) {
            disposable.dispose();
        }
        GrandRewardDelegate grandRewardDelegate = (GrandRewardDelegate) aLambdaS517S0200000_44.l1;
        grandRewardDelegate.i = null;
        if (!grandRewardDelegate.h.getAndSet(true)) {
            Function0<Unit> function0 = ((GrandRewardDelegate) aLambdaS517S0200000_44.l1).b;
            if (function0 != null) {
                function0.invoke();
            }
            GrandRewardDelegate grandRewardDelegate2 = (GrandRewardDelegate) aLambdaS517S0200000_44.l1;
            grandRewardDelegate2.b = null;
            grandRewardDelegate2.LIZIZ(false);
            C1138460fcf c1138460fcf = C1138460fcf.LIZ;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS517S0200000_44.l0;
            c1138460fcf.LIZIZ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f1126a3), ((FragmentActivity) aLambdaS517S0200000_44.l0).getString(R.string.__res_0x7f1126a4, Integer.valueOf(((GrandRewardDelegate) aLambdaS517S0200000_44.l1).e.getRewardAmount())));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        CloudCompilerAuthenticationResponse cloudCompilerAuthenticationResponse = (CloudCompilerAuthenticationResponse) obj;
        if (cloudCompilerAuthenticationResponse.getAuthenticationInfo() == null) {
            CancellableContinuation.DefaultImpls.cancel$default((CancellableContinuation) aLambdaS517S0200000_44.l0, null, 1, null);
        } else {
            CloudCompilerTask cloudCompilerTask = (CloudCompilerTask) aLambdaS517S0200000_44.l1;
            CloudCompilerTokenBean cache = cloudCompilerAuthenticationResponse.getAuthenticationInfo();
            Intrinsics.checkNotNull(cache);
            cloudCompilerTask.getClass();
            Intrinsics.checkNotNullParameter(cache, "cache");
            Keva repo = Keva.getRepo("repo_could_compiler");
            if (repo != null) {
                repo.clear();
                repo.storeString("key_cloud_compiler_expired", cache.getExpired());
                repo.storeString("key_cloud_compiler_access_key_id", cache.getAccessKeyId());
                repo.storeString("key_cloud_compiler_secret_access", cache.getSecretAccessKey());
                repo.storeString("key_cloud_compiler_session_token", cache.getSessionToken());
            }
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS517S0200000_44.l0;
            CloudCompilerTokenBean authenticationInfo = cloudCompilerAuthenticationResponse.getAuthenticationInfo();
            Intrinsics.checkNotNull(authenticationInfo);
            Result.m1866constructorimpl(authenticationInfo);
            cancellableContinuation.resumeWith(authenticationInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (!((SplashGoodsCardsContainerView) aLambdaS517S0200000_44.l1).e) {
            List<C21365218cZ> list = ((GoodsCardStyle) aLambdaS517S0200000_44.l0).LIZLLL;
            if (iIntValue < list.size()) {
                C21365218cZ c21365218cZ = list.get(iIntValue);
                AbstractC21360818br mEventCallBack = ((SplashGoodsCardsContainerView) aLambdaS517S0200000_44.l1).getMEventCallBack();
                if (mEventCallBack != null) {
                    C18YQ c18yq = new C18YQ(c21365218cZ.LIZJ, c21365218cZ.LIZLLL, c21365218cZ.LJ, c21365218cZ.LJI, c21365218cZ.LJFF);
                    PointF pointF = new PointF(0.0f, 0.0f);
                    HashMap<String, Object> map = new HashMap<>();
                    map.put("refer", "product_card");
                    HashMap<String, Object> map2 = new HashMap<>();
                    map2.put("number", Integer.valueOf(iIntValue + 1));
                    mEventCallBack.LJI(c18yq, pointF, map, map2, 0);
                }
            }
            ((SplashGoodsCardsContainerView) aLambdaS517S0200000_44.l1).e = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        int iMin = (int) Math.min((int) UIUtils.dip2Px(((BaseNativeButtonView) aLambdaS517S0200000_44.l1).LJIJI(), ((Number) obj).intValue() - 100), UIUtils.dip2Px(((BaseNativeButtonView) aLambdaS517S0200000_44.l1).LJIJI(), 500.0f));
        if ((((BaseNativeButtonView) aLambdaS517S0200000_44.l1).LJIJI() instanceof FragmentActivity) && PadMultiScreenServiceImpl.LJJIJIL().isMultiSplitScreenOpen((FragmentActivity) ((BaseNativeButtonView) aLambdaS517S0200000_44.l1).LJIJI())) {
            iMin = -1;
        }
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aLambdaS517S0200000_44.l0;
        if (iMin != layoutParams.width) {
            layoutParams.width = iMin;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((BaseNativeButtonView) aLambdaS517S0200000_44.l1).LJIL(), (ViewGroup.LayoutParams) aLambdaS517S0200000_44.l0);
            ViewGroup viewGroupLJIJ = ((BaseNativeButtonView) aLambdaS517S0200000_44.l1).LJIJ();
            ViewGroup.LayoutParams layoutParams2 = ((BaseNativeButtonView) aLambdaS517S0200000_44.l1).LJIJ().getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = ((ViewGroup.LayoutParams) aLambdaS517S0200000_44.l0).width;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJIJ, layoutParams2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        InterfaceC1659530tB6 feedContext;
        IFeedDataContext iFeedDataContextFeedDataContext;
        C2382191I7a c2382191I7a;
        View view;
        View view2;
        List<Aweme> listV3;
        ActivityResultCaller activityResultCaller = (Fragment) aLambdaS517S0200000_44.l0;
        Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.IBaseFeedListFragment");
        IBaseListFragmentPanel iBaseListFragmentPanelLl = ((InterfaceC1681770tky) activityResultCaller).Ll();
        Aweme aweme = null;
        if (iBaseListFragmentPanelLl != null && (feedContext = iBaseListFragmentPanelLl.getFeedContext()) != null && (iFeedDataContextFeedDataContext = feedContext.feedDataContext()) != null) {
            int itemCount = iFeedDataContextFeedDataContext.getItemCount();
            int currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition() + 1;
            if (currentPosition < itemCount) {
                if (iFeedDataContextFeedDataContext != null && (listV3 = iFeedDataContextFeedDataContext.v3()) != null) {
                    aweme = listV3.get(currentPosition);
                }
                if (C03VX.LIZ(aweme) && (c2382191I7a = ((MFSwipeRefreshComponent) aLambdaS517S0200000_44.l1).v) != null && (view = c2382191I7a.LIZ) != null && view.getVisibility() == 0) {
                    Animator animator = c2382191I7a.LIZIZ;
                    if (animator != null && animator.isRunning()) {
                        animator.end();
                    }
                    Animator animator2 = c2382191I7a.LIZJ;
                    if (animator2 != null && animator2.isRunning()) {
                        animator2.end();
                    }
                    Runnable runnable = c2382191I7a.LIZLLL;
                    if (runnable != null && (view2 = c2382191I7a.LIZ) != null) {
                        TimonTransmit.android_view_View_removeCallbacks(view2, runnable);
                    }
                    View view3 = c2382191I7a.LIZ;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        RewardInfoModel rewardInfo;
        Integer rewardType;
        ObjectAnimator objectAnimatorLJ;
        ((Number) obj).intValue();
        MaskModel maskModel = (MaskModel) aLambdaS517S0200000_44.l0;
        if (maskModel != null && (rewardInfo = maskModel.getRewardInfo()) != null && (rewardType = rewardInfo.getRewardType()) != null) {
            rewardType.intValue();
            PlayableDownloadBarView downloadBar = ((PlayableMaskView) aLambdaS517S0200000_44.l1).getDownloadBar();
            if (downloadBar != null && downloadBar.getDownloadStatus() == 0) {
                View bubbleView = ((PlayableMaskView) aLambdaS517S0200000_44.l1).getBubbleView();
                if (bubbleView == null || bubbleView.getVisibility() != 0) {
                    View bubbleView2 = ((PlayableMaskView) aLambdaS517S0200000_44.l1).getBubbleView();
                    if (bubbleView2 != null) {
                        bubbleView2.startAnimation(C19IJ.LIZ());
                    }
                    PlayableMaskView playableMaskView = (PlayableMaskView) aLambdaS517S0200000_44.l1;
                    View bubbleView3 = playableMaskView.getBubbleView();
                    if (bubbleView3 != null) {
                        objectAnimatorLJ = C19IJ.LJ(bubbleView3);
                    } else {
                        objectAnimatorLJ = null;
                    }
                    playableMaskView.H0 = objectAnimatorLJ;
                    View bubbleView4 = ((PlayableMaskView) aLambdaS517S0200000_44.l1).getBubbleView();
                    if (bubbleView4 != null) {
                        bubbleView4.setVisibility(0);
                    }
                }
            } else {
                ObjectAnimator objectAnimator = ((PlayableMaskView) aLambdaS517S0200000_44.l1).H0;
                if (objectAnimator != null) {
                    objectAnimator.end();
                }
                View bubbleView5 = ((PlayableMaskView) aLambdaS517S0200000_44.l1).getBubbleView();
                if (bubbleView5 != null) {
                    bubbleView5.setVisibility(8);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Object objCreateFailure;
        C448601i5 c448601i5 = (C448601i5) obj;
        Integer numLIZ = c448601i5.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0 && c448601i5.LIZIZ() != null && ((C19AO) aLambdaS517S0200000_44.l1).a.getAndIncrement() < AnonymousClass0195.LIZ().LIZLLL()) {
            try {
                objCreateFailure = (RewardVideoDualWidgetInfo) GsonUtil.getGson().fromJson((JsonElement) ((JsonObject) c448601i5.LIZIZ()).getAsJsonObject("dual_widget_info"), RewardVideoDualWidgetInfo.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rew.f.nonad.FeedRewardVideoViewModel$tryFetchRewardData$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            RewardVideoDualWidgetInfo rewardVideoDualWidgetInfo = (RewardVideoDualWidgetInfo) objCreateFailure;
            if (rewardVideoDualWidgetInfo != null && rewardVideoDualWidgetInfo.isValid()) {
                rewardVideoDualWidgetInfo.setRawData(((JsonElement) c448601i5.LIZIZ()).toString());
                C19AO c19ao = (C19AO) aLambdaS517S0200000_44.l1;
                c19ao.d = rewardVideoDualWidgetInfo;
                c19ao.e = new FeedRewardVideoPendantManager(rewardVideoDualWidgetInfo, (FragmentActivity) aLambdaS517S0200000_44.l0);
            }
        }
        AtomicReference<Boolean> atomicReference = ((C19AO) aLambdaS517S0200000_44.l1).f;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        while (!atomicReference.compareAndSet(bool, bool2) && atomicReference.get() == bool) {
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        Aweme aweme;
        String eventType;
        Aweme aweme2;
        String authorUid;
        C1GPY c1gpy = C1GPY.LIZIZ;
        Context context = ((SocialGoldPresenter) aLambdaS517S0200000_44.l1).getQContext().context();
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS517S0200000_44.l0;
        String eventType2 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = (VideoItemParams) aLambdaS517S0200000_44.l0;
        String str = "";
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        c1gpy.onGoldBottomClick(context, aweme, eventType);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoItemParams videoItemParams3 = (VideoItemParams) aLambdaS517S0200000_44.l0;
        if (videoItemParams3 != null) {
            eventType2 = videoItemParams3.getEventType();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
        eventMapBuilderNewBuilder.appendParam("show_type", "quick_share");
        VideoItemParams videoItemParams4 = (VideoItemParams) aLambdaS517S0200000_44.l0;
        if (videoItemParams4 != null && (aweme2 = videoItemParams4.getAweme()) != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        eventMapBuilderNewBuilder.appendParam("button_style", "share_to_more");
        eventMapBuilderNewBuilder.appendParam("is_gold_coins_show", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_friend_section_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter", "com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter$bind$1$1", "invoke", "(Lkotlin/Unit;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) throws Resources.NotFoundException {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C192Y c192y = (C192Y) aLambdaS517S0200000_44.l1;
        InterfaceC215158192b interfaceC215158192b = (InterfaceC215158192b) aLambdaS517S0200000_44.l0;
        c192y.getClass();
        Lazy lazy = FeedAdCleanModeSetting.LIZ;
        Aweme aweme = c192y.c;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (FeedAdCleanModeSetting.LIZ(aweme)) {
            C215161192e c215161192e = c192y.e;
            if (c215161192e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adMaskParams");
                c215161192e = null;
            }
            c215161192e.LIZ().LIZ(true);
        } else {
            RelativeLayout relativeLayout = c192y.f;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(4);
        }
        interfaceC215158192b.pausePlay();
        c192y.a.setVisibility(0);
        BaseMaskLayoutDelegate baseMaskLayoutDelegate = c192y.d;
        if (baseMaskLayoutDelegate != null) {
            baseMaskLayoutDelegate.LJIIIZ();
        }
        c192y.a.animate().alpha(1.0f).setDuration(150L).start();
        Aweme aweme3 = c192y.c;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme3;
        }
        EventBusWrapper.post(new C545990LMs(true, aweme2.getAid()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        List<AdQpons> adQpons;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C192R c192r = (C192R) aLambdaS517S0200000_44.l1;
        InterfaceC215158192b interfaceC215158192b = (InterfaceC215158192b) aLambdaS517S0200000_44.l0;
        c192r.getClass();
        Lazy lazy = FeedAdCleanModeSetting.LIZ;
        Aweme aweme = c192r.e;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (FeedAdCleanModeSetting.LIZ(aweme)) {
            C215161192e c215161192e = c192r.f;
            if (c215161192e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adMaskParams");
                c215161192e = null;
            }
            c215161192e.LIZ().LIZ(true);
        } else {
            RelativeLayout relativeLayout = c192r.g;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(4);
        }
        interfaceC215158192b.pausePlay();
        View view = c192r.h;
        if (view != null) {
            view.setVisibility(0);
        }
        FrameLayout frameLayout = c192r.i;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        Context context = c192r.d;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061728);
        Aweme aweme3 = c192r.e;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme3 = null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C193I.LIZ(AwemeRawAdExtensions.LIZIZ(aweme3)));
        InterfaceC877700YOn interfaceC877700YOn = c192r.j;
        if (interfaceC877700YOn != null) {
            interfaceC877700YOn.sendEvent("mannor.onMaskShow", new JSONObject().put("startColor", iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2).put("endColor", iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
        }
        Aweme aweme4 = c192r.e;
        if (aweme4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme4 = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
        if (awemeRawAdLIZIZ != null && (adQpons = awemeRawAdLIZIZ.getAdQpons()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) adQpons) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme5 = c192r.e;
            if (aweme5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme5 = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("background_ad", AwemeRawAdExtensions.LIZIZ(aweme5), "othershow", null);
            c19818112ZcLJ.LIZLLL("pic_draw", "refer");
            c19818112ZcLJ.LIZJ("bonus", "click_type");
            c19818112ZcLJ.LJIIIZ();
        }
        View view2 = c192r.h;
        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null) {
            duration.start();
        }
        Aweme aweme6 = c192r.e;
        if (aweme6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme6;
        }
        EventBusWrapper.post(new C545990LMs(true, aweme2.getAid()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS517S0200000_44 aLambdaS517S0200000_44, Object obj) throws JSONException {
        String string;
        ArrayList arrayList;
        String aid;
        List list = (List) obj;
        ((LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1).LJJII();
        Bundle extras = ((LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1).LJIL().getExtras();
        String authorUid = null;
        if (extras != null) {
            string = extras.getString("tag");
        } else {
            string = null;
        }
        if (list != null) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        if ((arrayList == null || arrayList.isEmpty()) && StringsKt__StringsJVMKt.equals$default(string, "result_ad", false, 2, null)) {
            LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
            Aweme aweme = (Aweme) ((Ref.ObjectRef) aLambdaS517S0200000_44.l0).element;
            longPressPanelUtils.getClass();
            if (LongPressPanelUtils.LJIILIIL(aweme) && SearchAdCCrRefineExperiment.LIZ()) {
                arrayList = new ArrayList();
                AdFeedbackTag adFeedbackTag = new AdFeedbackTag();
                adFeedbackTag.setId("4:3");
                adFeedbackTag.setPositive(-1);
                adFeedbackTag.setName("不感兴趣");
                arrayList.add(adFeedbackTag);
            }
        }
        LongPressPanelHardAdFeedbackModule longPressPanelHardAdFeedbackModule = (LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1;
        longPressPanelHardAdFeedbackModule.LJJJIL(arrayList, false, longPressPanelHardAdFeedbackModule.LJJIZ());
        AwemeRawAd awemeRawAd = ((LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1).h;
        if (awemeRawAd != null && awemeRawAd.isHardAd()) {
            AdHintPersonalRecommendService.LJ().LIZ(((LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1).h);
        }
        DuxToast.showText(((LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1).LJIJJLI().LIZIZ.LIZIZ(), R.string.__res_0x7f11198d);
        HardAdFeedbackMobHelper hardAdFeedbackMobHelper = HardAdFeedbackMobHelper.LIZ;
        Aweme aweme2 = (Aweme) ((Ref.ObjectRef) aLambdaS517S0200000_44.l0).element;
        String str = ((LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1).LJIL().b;
        String strLIZJ = ((LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1).LJIL().LIZJ();
        hardAdFeedbackMobHelper.getClass();
        DislikeEvent dislikeEvent = new DislikeEvent();
        dislikeEvent.LJJJJIZL(aweme2);
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        dislikeEvent.LJJIIJZLJL = aid;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        dislikeEvent.LJJJJZ = authorUid;
        dislikeEvent.LJJLJ = CommonAdDataBaseUtils.LJIIIZ(aweme2);
        dislikeEvent.LIZJ = str;
        dislikeEvent.LJJJJZI = strLIZJ;
        dislikeEvent.LIZ(new C03CW(aweme2));
        dislikeEvent.post();
        LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
        Aweme aweme3 = (Aweme) ((Ref.ObjectRef) aLambdaS517S0200000_44.l0).element;
        longPressPanelUtils2.getClass();
        if (LongPressPanelUtils.LJIILIIL(aweme3)) {
            ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZIL((Aweme) ((Ref.ObjectRef) aLambdaS517S0200000_44.l0).element);
            if (SearchAdCCrRefineExperiment.LIZ()) {
                SearchAdCCRServiceImpl.LIZ().handleAdCcrFromLongClick((Aweme) ((Ref.ObjectRef) aLambdaS517S0200000_44.l0).element, arrayList);
            }
        } else {
            Aweme aweme4 = (Aweme) ((Ref.ObjectRef) aLambdaS517S0200000_44.l0).element;
            if (aweme4 != null && aweme4.isAd()) {
                LongPressPanelHardAdFeedbackModule longPressPanelHardAdFeedbackModule2 = (LongPressPanelHardAdFeedbackModule) aLambdaS517S0200000_44.l1;
                longPressPanelHardAdFeedbackModule2.LJJIL((Aweme) ((Ref.ObjectRef) aLambdaS517S0200000_44.l0).element, longPressPanelHardAdFeedbackModule2.LJIL().b, "hardad-feedback.submit");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(MaskModel maskModel, PlayableMaskView playableMaskView, int i) {
        super(1);
        this.$t = i;
        this.l0 = maskModel;
        this.l1 = playableMaskView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(IKitViewService iKitViewService, VideoTranscodeTiming videoTranscodeTiming, int i) {
        super(1);
        this.$t = i;
        this.l0 = iKitViewService;
        this.l1 = videoTranscodeTiming;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(Function1 function1, Function1<? super INovelService, Unit> function12, C21292118Ea c21292118Ea) {
        super(1);
        this.$t = c21292118Ea;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(Fragment fragment, MFSwipeRefreshComponent mFSwipeRefreshComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = mFSwipeRefreshComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS517S0200000_44(Activity activity, C19XI c19xi, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = c19xi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(CancellableContinuation cancellableContinuation, CancellableContinuation<? super CloudCompilerTokenBean> cancellableContinuation2, CloudCompilerTask cloudCompilerTask) {
        super(1);
        this.$t = cloudCompilerTask;
        this.l0 = cancellableContinuation;
        this.l1 = cancellableContinuation2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(Function0 function0, Function0<Unit> function02, DyLiteHomePageSettingDialog dyLiteHomePageSettingDialog) {
        super(1);
        this.$t = dyLiteHomePageSettingDialog;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS517S0200000_44(Aweme aweme, Aweme aweme2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = aweme;
        this.l1 = aweme2;
    }
}
