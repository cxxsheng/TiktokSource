package com.ss.android.ugc.aweme.sticker.prop.fragment.half;

import O.O;
import X.AbstractC1023460cdB;
import X.C08SH;
import X.C098S;
import X.C0GIK;
import X.C0GOI;
import X.C0GOK;
import X.C0GU1;
import X.C0GY1;
import X.C0GY3;
import X.C0JX5;
import X.C0R1K;
import X.C1044620dBJ;
import X.C10XR;
import X.C1104390eji;
import X.C1281390jLC;
import X.C1298610jmy;
import X.C1315604yd;
import X.C1328340kYv;
import X.C1331690keK;
import X.C1331810keW;
import X.C1331960kel;
import X.C1332060kev;
import X.C1332300kfJ;
import X.C1333020kgT;
import X.C1333890khs;
import X.C1337920koN;
import X.C1338050koa;
import X.C1338580kpR;
import X.C1338760kpj;
import X.C1339010kq8;
import X.C1341480ku7;
import X.C1342060kv3;
import X.C1342300kvR;
import X.C1342790kwE;
import X.C1342830kwI;
import X.C1343040kwd;
import X.C1343050kwe;
import X.C1343770kxo;
import X.C1344010kyC;
import X.C2257308m8;
import X.C2258008mF;
import X.C290530BKe;
import X.C304200zt;
import X.C417570GIu;
import X.C433060Grl;
import X.C504330JjQ;
import X.C5603020g;
import X.C562600LvD;
import X.C693630R2o;
import X.C699860RQn;
import X.InterfaceC1327150kX0;
import X.InterfaceC1330760kcp;
import X.InterfaceC1330820kcv;
import X.InterfaceC1331770keS;
import X.InterfaceC1342010kuy;
import X.InterfaceC1342480kvj;
import X.InterfaceC1343290kx2;
import X.InterfaceC1343580kxV;
import X.InterfaceC1343590kxW;
import X.InterfaceC1343610kxY;
import X.InterfaceC433050Grk;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS115S0100000_28;
import Y.AContinuationS300S0200000_12;
import Y.AObjectS165S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.MtEmptyView;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment;
import com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.image.ImageAlbumStickerDetailShootName;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.services.recording.ILandingRecordService;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.HtsStickerInspireModel;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailPageRecordBtnShowOpt;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailPageRequestOpt;
import com.ss.android.ugc.aweme.sticker.ab.StickerDetailPageRefreshCreationId;
import com.ss.android.ugc.aweme.sticker.ab.StickerHeaderOptAndQingyanExp;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.sticker.model.CommerceSticker;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerDetailAwemeListProvider;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.presenter.LiteStickerPropDetailViewModel;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.sticker.prop.widget.AICreationDetailStyle;
import com.ss.android.ugc.aweme.sticker.prop.widget.DefaultStickerRecordWidget;
import com.ss.android.ugc.aweme.sticker.prop.widget.StickerSelectorWidget;
import com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailMusicCutAB;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.PitayaRedPacketStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.sticker.QuickFlashStickerStyleType;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS1S3310000_9;
import kotlin.jvm.internal.ALambdaS37S0200100_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS604S0200000_28;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class HalfStickerPropDetailFragment extends BaseDetailHalfFragment implements InterfaceC433050Grk, BaseJediView, InterfaceC1331770keS, InterfaceC1343610kxY {
    public String activityExtraJson;
    public String activityMobJson;
    public Integer activityVideoType;
    public String aigcEffectExtraJson;
    public String anchorTitle;
    public String authorId;
    public AVMusic avMusic;
    public String awemeId;
    public final Lazy cameraService$delegate;
    public String coinBottomDesc;
    public boolean collectSuccessed;
    public boolean collectTextChanged;
    public CountDownTimer countDownTimer;
    public String creationId;
    public C2257308m8 creationPopupWindow;
    public final MutableLiveData<NewFaceStickerBean> currentSticker;
    public String customizedPropInfo;
    public String directToDetailFeed;
    public String dynamicRecordSchema;
    public final List<String> effectReady;
    public String effectSocialData;
    public String enterDetailMethod;
    public long enterTimestamp;
    public final Lazy externalService$delegate;
    public ArrayList<String> extraStickerIdList;
    public String featuresJson;
    public long firstFrameTime;
    public boolean firstRequestAwemeList;
    public InteractStickerStruct flashMobSticker;
    public String followMaterialInfo;
    public FollowShotDetailParam followShotDetailParam;
    public String fromAnchorPropId;
    public String fromGroupId;
    public AIGCUgcFusionToolsData.Flow fusionFlow;
    public String goldShootWay;
    public C1343040kwd halfStickerHeaderInfoWidget;
    public HtsStickerInspireModel htsStickerInspireModel;
    public boolean isAICreationSticker;
    public boolean isFromAnchor;
    public boolean isImageTemplateSticker;
    public int isNote;
    public boolean isTextToImage;
    public LiteStickerPropDetailViewModel liteStickerPropDetailViewModel;
    public String logPb;
    public String logPublishReason;
    public String mActivityMobJson;
    public String mChallengeTaskKey;
    public C1328340kYv mCollectSuccessSnackBar;
    public NewFaceStickerBean mCurStickerBean;
    public C0GU1 mEffectPlatform;
    public final Lazy mEffectPlatformLoader$delegate;
    public String mEventType;
    public String mFirstStickerId;
    public final Lazy mHeadLayout$delegate;
    public float mMaxScrollHeight;
    public C1333020kgT mPresenter;
    public String mPropSearchParams;
    public long mSelfStartTime;
    public final Lazy mStatusView$delegate;
    public JSONObject mStickerGoldCoinJson;
    public NewFaceStickerListBean mStickerList;
    public String mStickerPropIdConnectStr;
    public String mStyleInfoExtra;
    public String mTaskId;
    public String mTaskName;
    public float mTitleMaxScrollHeight;
    public InterfaceC1327150kX0 mWidgetInstaller;
    public String musicFrom;
    public Serializable musicModel;
    public boolean needCustomKeywords;
    public boolean needGenerateSticker;
    public String newSelectedMethod;
    public int originalAwemeMusicStart;
    public String originalPropId;
    public final MutableLiveData<NewFaceStickerListBean> pageInfo;
    public Effect preloadEffect;
    public String presetTrackParamsForEvents;
    public String previousPage;
    public String previousPropId;
    public int propCreator;
    public String propCreatorPush;
    public Integer propProvider;
    public String propReqId;
    public final Lazy reuseMobParamModel$delegate;
    public String shootPreviousPage;
    public String shootWay;
    public boolean showEmptyView;
    public boolean showOnRefresh;
    public String stickerFrom;
    public C1343050kwe stickerHeaderInfoWidget;
    public InterfaceC1342010kuy stickerHelper;
    public String templateType;
    public String trackingParams;
    public final Lazy viewModel$delegate;
    public final Lazy welfareBubbleHelper$delegate;
    public static final C1342790kwE Companion = new C1342790kwE();
    public static final int ANIMATE_SPACE = C08SH.LIZ(16);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String curDetailPage = "prop_page";
    public boolean halfDetailPageOpt = true;

    @JvmStatic
    public static final HalfStickerPropDetailFragment newInstance(Bundle bundle, Function0<Unit> function0) {
        Companion.getClass();
        return C1342790kwE.LIZ(bundle, function0);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public String getLabelName(int i) {
        return "prop_page";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public int getResId() {
        return R.layout.__res_0x7f0d3727;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/prop/fragment/half/HalfStickerPropDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HalfStickerPropDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public String getShootWayLabel() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public boolean mobStayTimeOnPause() {
        return false;
    }

    @Override // X.InterfaceC1331770keS
    public /* bridge */ /* synthetic */ void onFirstLoadCount(int i) {
    }

    @Override // X.InterfaceC1331770keS
    public void onLoadResult(boolean z, int i) {
    }

    private final void delayInitData() throws Resources.NotFoundException {
        super.initData();
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment
    public String getCurDetailPage() {
        return this.curDetailPage;
    }

    public final MutableLiveData<NewFaceStickerBean> getCurrentSticker() {
        return this.currentSticker;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final AIGCUgcFusionToolsData.Flow getFusionFlow() {
        return this.fusionFlow;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment
    public boolean getHalfDetailPageOpt() {
        return this.halfDetailPageOpt;
    }

    public final LiteStickerPropDetailViewModel getLiteStickerPropDetailViewModel() {
        return this.liteStickerPropDetailViewModel;
    }

    public final String getPresetTrackParamsForEvents() {
        return this.presetTrackParamsForEvents;
    }

    public final String getTrackingParams() {
        return this.trackingParams;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final void clearCreationPopup() {
        C2257308m8 c2257308m8 = this.creationPopupWindow;
        if (c2257308m8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c2257308m8);
        }
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        pauseCameraAppWidgetGuideTimer();
    }

    private final IAVCameraService getCameraService() {
        return (IAVCameraService) this.cameraService$delegate.getValue();
    }

    private final View getMHeadLayout() {
        return (View) this.mHeadLayout$delegate.getValue();
    }

    private final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.mStatusView$delegate.getValue();
    }

    private final ReuseMobParamModel getReuseMobParamModel() {
        return (ReuseMobParamModel) this.reuseMobParamModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public String getCurId() {
        String str;
        NewFaceStickerBean newFaceStickerBean = this.mCurStickerBean;
        if (newFaceStickerBean == null || (str = newFaceStickerBean.id) == null) {
            return "";
        }
        return str;
    }

    public final IExternalService getExternalService() {
        return (IExternalService) this.externalService$delegate.getValue();
    }

    public final IAVEffectService.EffectPlatformLoader getMEffectPlatformLoader() {
        return (IAVEffectService.EffectPlatformLoader) this.mEffectPlatformLoader$delegate.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final StickerPropDetailViewModel getViewModel() {
        return (StickerPropDetailViewModel) this.viewModel$delegate.getValue();
    }

    public final C1344010kyC getWelfareBubbleHelper() {
        return (C1344010kyC) this.welfareBubbleHelper$delegate.getValue();
    }

    @Override // X.InterfaceC433050Grk
    public void onLoadMultiPortraitListFailed() {
        if (getActivity() == null) {
            return;
        }
        getViewModel().cl1(null);
    }

    public final void preLoadBeauty() {
        AwemeAdRankUtilsKt.LIZJ(AFLambdaS309S0000000_12.get$arr$(473));
    }

    public final void preLoadEffectUGC() {
        AwemeAdRankUtilsKt.LIZJ(new ALambdaS843S0100000_12(this, 327));
    }

    public final void resetCameraAppWidgetGuideTimer() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countDownTimer = null;
    }

    private final String getShootPreviousPage() {
        if (isFromPitaya()) {
            return getEnterFrom();
        }
        if (StringExtKt.isNotNullOrEmpty(this.shootPreviousPage)) {
            return this.shootPreviousPage;
        }
        return "";
    }

    private final boolean isPropAsTemplateMode() {
        NewFaceStickerListBean newFaceStickerListBean;
        List<NewFaceStickerBean> list;
        NewFaceStickerBean newFaceStickerBean;
        if (!this.isFromAnchor || (newFaceStickerListBean = this.mStickerList) == null || (list = newFaceStickerListBean.mStickers) == null || (newFaceStickerBean = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || !newFaceStickerBean.stickerAsTemplate) {
            return false;
        }
        return true;
    }

    private final void pauseCameraAppWidgetGuideTimer() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2 = this.countDownTimer;
        if (countDownTimer2 != null && countDownTimer2.isRunning()) {
            CountDownTimer countDownTimer3 = this.countDownTimer;
            if ((countDownTimer3 != null && countDownTimer3.isPaused()) || (countDownTimer = this.countDownTimer) == null) {
                return;
            }
            countDownTimer.pause();
        }
    }

    private final void resumeCameraAppWidgetGuideTimer() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2 = this.countDownTimer;
        if (countDownTimer2 != null && countDownTimer2.isPaused() && (countDownTimer = this.countDownTimer) != null) {
            countDownTimer.resume();
        }
    }

    private final void retryFetchAwemeList() throws Resources.NotFoundException {
        List<NewFaceStickerBean> list;
        if (!PropDetailPageRequestOpt.LIZ()) {
            return;
        }
        NewFaceStickerListBean newFaceStickerListBean = this.mStickerList;
        if (newFaceStickerListBean != null && (list = newFaceStickerListBean.mStickers) != null && list.size() == 1) {
            return;
        }
        clearFragmentCache();
        delayInitData();
    }

    private final boolean supportImageTemplate() {
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.isInjected() && IExternalService.Companion.getOrDefault$default(companion, null, 1, null).imageTemplateService("sticker_detail").enableImageTemplateAnchor()) {
            return true;
        }
        return false;
    }

    public final boolean isImageTemplateSticker() {
        if (supportImageTemplate()) {
            if (this.isImageTemplateSticker || isNoteSticker()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0GU1 c0gu1 = this.mEffectPlatform;
        if (c0gu1 != null) {
            c0gu1.destroy();
        }
        this.creationPopupWindow = null;
        EventBus.getDefault().unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mSelfStartTime = System.currentTimeMillis();
        if (isExpandable()) {
            C1338580kpR.LJ().step("prop_page", "onResume");
        }
        resumeCameraAppWidgetGuideTimer();
    }

    public final void prepareForAILoraUgc() {
        C1343050kwe c1343050kwe;
        NewFaceStickerBean newFaceStickerBean = this.mCurStickerBean;
        if (newFaceStickerBean != null && C0GY1.LJIIJ(newFaceStickerBean) && (c1343050kwe = this.stickerHeaderInfoWidget) != null) {
            c1343050kwe.LJFF(new ACListenerS40S0100000_2(this, 4052));
        }
    }

    private final void clearFragmentCache() {
        C290530BKe c290530BKe;
        ViewPager viewPager = this.mViewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            PagerAdapter adapter = this.mViewPager.getAdapter();
            if ((adapter instanceof C290530BKe) && (c290530BKe = (C290530BKe) adapter) != null && c290530BKe.b != null) {
                for (Fragment fragment : c290530BKe.c.getFragments()) {
                    if (fragment != null) {
                        c290530BKe.b.remove(fragment);
                    }
                }
                c290530BKe.b.commitNowAllowingStateLoss();
            }
        }
    }

    private final List<Aweme> getCurrentAwemeList() {
        boolean z;
        InterfaceC1330760kcp interfaceC1330760kcp;
        C1331690keK c1331690keK;
        List<InterfaceC1330760kcp> list = this.mFragments;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || this.mCurPos >= this.mFragments.size()) {
            return null;
        }
        List<InterfaceC1330760kcp> list2 = this.mFragments;
        if (list2 != null) {
            interfaceC1330760kcp = list2.get(this.mCurPos);
        } else {
            interfaceC1330760kcp = null;
        }
        if (!(interfaceC1330760kcp instanceof DetailAwemeListFragment) || (c1331690keK = ((DetailAwemeListFragment) interfaceC1330760kcp).r) == null) {
            return null;
        }
        return c1331690keK.mItems;
    }

    private final boolean isNoteSticker() {
        List<NewFaceStickerBean> list;
        NewFaceStickerBean newFaceStickerBean;
        String str;
        boolean zOptBoolean = false;
        try {
            NewFaceStickerListBean newFaceStickerListBean = this.mStickerList;
            if (newFaceStickerListBean == null || (list = newFaceStickerListBean.mStickers) == null || (newFaceStickerBean = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str = newFaceStickerBean.extra) == null) {
                return false;
            }
            zOptBoolean = new JSONObject(str).optBoolean("is_note_image_template_sticker");
            return zOptBoolean;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.hal1.hal2", "isnot4sti", "java/lang/Exception", ProfileManager.VERSION);
            return zOptBoolean;
        }
    }

    private final void startCameraAppWidgetGuideTimer() {
        Integer afterEnteringEffectDetailsPageSpecifiedSeconds;
        resetCameraAppWidgetGuideTimer();
        if (checkIfCanAddCameraWidgetPop("enter_effect_details") && (afterEnteringEffectDetailsPageSpecifiedSeconds = AvOutsideServiceImpl.LIZ().abTestService().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterEnteringEffectDetailsPageSpecifiedSeconds()) != null) {
            long jIntValue = afterEnteringEffectDetailsPageSpecifiedSeconds.intValue() * 1000;
            CountDownTimer countDownTimer = new CountDownTimer(jIntValue, jIntValue, new CountDownTimer.CountDownTimerListener() { // from class: X.0kvX
                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onTick(long j) {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onFinish() {
                    this.a.requestPinCameraAppWidget("enter_effect_details");
                    this.a.resetCameraAppWidgetGuideTimer();
                }
            });
            this.countDownTimer = countDownTimer;
            countDownTimer.start();
        }
    }

    public final void createLite() {
        MutableLiveData<C1104390eji> mutableLiveData;
        if (getActivity() != null && getActivity() != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.liteStickerPropDetailViewModel = C5603020g.LIZ(fragmentActivityRequireActivity);
        }
        LiteStickerPropDetailViewModel liteStickerPropDetailViewModel = this.liteStickerPropDetailViewModel;
        if (liteStickerPropDetailViewModel != null && (mutableLiveData = liteStickerPropDetailViewModel.b) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 101));
        }
    }

    public final String getEnterDetailMethod() {
        String str;
        if (this.isFromAnchor) {
            return "anchor";
        }
        if (Intrinsics.areEqual("trends_page", getEnterFrom())) {
            return "trends_page_banner";
        }
        if (!TextUtils.isEmpty(this.enterDetailMethod) && (str = this.enterDetailMethod) != null) {
            return str;
        }
        return "";
    }

    public final String getPreviousPage() {
        String enterFrom = this.propCreatorPush;
        if (((((enterFrom == null || enterFrom.length() == 0) && (enterFrom = this.previousPage) == null) || enterFrom.length() == 0) && (enterFrom = getEnterFrom()) == null) || enterFrom.length() == 0) {
            return "general_search";
        }
        return enterFrom;
    }

    public final boolean isFromPitaya() {
        if (!TextUtils.equals(getEnterFrom(), "pitaya24_bigdragon") && !TextUtils.equals(getEnterFrom(), "pitaya24_dragonball") && !TextUtils.equals(getEnterFrom(), "pitaya24_luckycards")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        InterfaceC1342010kuy interfaceC1342010kuy = this.stickerHelper;
        if (interfaceC1342010kuy != null) {
            interfaceC1342010kuy.release();
        }
        C1343050kwe c1343050kwe = this.stickerHeaderInfoWidget;
        if (c1343050kwe != null) {
            ((LinkedHashMap) c1343050kwe.V0).clear();
        }
        C1343040kwd c1343040kwd = this.halfStickerHeaderInfoWidget;
        if (c1343040kwd != null) {
            ((LinkedHashMap) c1343040kwd.M).clear();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // X.InterfaceC1343610kxY
    public void onNotifyRefreshCreationId() {
        Lazy lazy = StickerDetailPageRefreshCreationId.LIZ;
        if (((Boolean) StickerDetailPageRefreshCreationId.LIZ.getValue()).booleanValue()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            setCreationId(string);
        }
    }

    public void refresh() {
        boolean zShowOnRefresh = getMStatusView().showOnRefresh(true);
        this.showOnRefresh = zShowOnRefresh;
        if (zShowOnRefresh) {
            C1333020kgT c1333020kgT = this.mPresenter;
            if (c1333020kgT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                c1333020kgT = null;
            }
            c1333020kgT.sendRequest(this.mStickerPropIdConnectStr, 0);
        }
    }

    public final void startShare() {
        SecApiImpl.LIZ().reportData("share");
        ShareService shareService = ShareProxyService.shareService();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        shareService.shareSticker(fragmentActivityRequireActivity, this.mCurStickerBean, this.awemeId, getCurrentAwemeList(), this.logPb, getEnterFrom());
    }

    private final void updateFusionToolsData() {
        AIGCUgcFusionToolsData.ContentType contentType;
        NewFaceStickerBean value = this.currentSticker.getValue();
        if (value == null) {
            return;
        }
        if (C0GY3.LIZ() && !C504330JjQ.LIZ && C0GY1.LJII(value) && !C0GY1.LJIIIZ(value) && !C0GY1.LJIIJ(value)) {
            C0GY1.LIZ(value);
        }
        if (!C0GY1.LJIIIZ(value) && !C0GY1.LJIIJ(value)) {
            contentType = AIGCUgcFusionToolsData.ContentType.Medias;
        } else {
            contentType = AIGCUgcFusionToolsData.ContentType.Portrait;
        }
        AIGCUgcFusionToolsData aIGCUgcFusionToolsDataLJIILJJIL = C0GY1.LJIILJJIL(value, this.fusionFlow, contentType, AwemeService.LJIJI().getAwemeById(this.awemeId));
        InterfaceC1342010kuy interfaceC1342010kuy = this.stickerHelper;
        if (interfaceC1342010kuy != null) {
            interfaceC1342010kuy.LJJII(aIGCUgcFusionToolsDataLJIILJJIL);
        }
        this.fusionFlow = null;
        if (!C0GY3.LIZ() && (!this.needCustomKeywords || C0GY3.LIZ == 0)) {
            return;
        }
        updateNeedCustomKeywords(value);
    }

    public final void clickAiCreationEnretace() {
        ArrayList<NewFaceStickerBean> stickerBeanList = getStickerBeanList();
        if (stickerBeanList == null || stickerBeanList.isEmpty() || !AICreationDetailStyle.LIZ()) {
            return;
        }
        ArrayList<NewFaceStickerBean> stickerBeanList2 = getStickerBeanList();
        Intrinsics.checkNotNull(stickerBeanList2);
        NewFaceStickerBean newFaceStickerBean = stickerBeanList2.get(0);
        Intrinsics.checkNotNullExpressionValue(newFaceStickerBean, "get(...)");
        if (C0GY1.LJII(newFaceStickerBean)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//tools/ai_creation/add");
            smartRouteBuildRoute.withParam("force_dark", false);
            smartRouteBuildRoute.withParam("aigc_create_way", "prop_page_button");
            smartRouteBuildRoute.withParam("enter_from", getEnterFrom());
            smartRouteBuildRoute.withParam("shoot_way", this.shootWay);
            smartRouteBuildRoute.withParam("activity_video_type", this.activityVideoType);
            smartRouteBuildRoute.withParam("activity_extra_json", this.activityExtraJson);
            smartRouteBuildRoute.withParam("activity_mob_json", this.activityMobJson);
            smartRouteBuildRoute.withParam("flash_mob_model", (Serializable) this.flashMobSticker);
            smartRouteBuildRoute.open();
        }
    }

    public final void clickMultiAiCreationEnretace() {
        ArrayList<NewFaceStickerBean> stickerBeanList = getStickerBeanList();
        if (stickerBeanList != null && !stickerBeanList.isEmpty()) {
            ArrayList<NewFaceStickerBean> stickerBeanList2 = getStickerBeanList();
            Intrinsics.checkNotNull(stickerBeanList2);
            NewFaceStickerBean newFaceStickerBean = stickerBeanList2.get(0);
            if (newFaceStickerBean.effectId != null && newFaceStickerBean.extra != null && getContext() != null) {
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                asyncServiceAsyncSpi.withDialog(context);
                asyncServiceAsyncSpi.execute(new ALambdaS501S0200000_28(newFaceStickerBean, this, 73));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("aigc_create_way", "prop_page_button");
                eventMapBuilderNewBuilder.appendParam("enter_from", "prop_page");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("lora_ai_shoot_invite_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment", "com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment", "clickMultiAiCreationEnretace", "()V", "0");
            }
        }
    }

    public DmtStatusView.Builder createStatusViewBuilder() {
        int i;
        int i2;
        MtEmptyView mtEmptyViewLIZ = MtEmptyView.LIZ(getContext());
        if (mtEmptyViewLIZ != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            if (isImageTemplateSticker()) {
                i = R.string.__res_0x7f114dae;
            } else {
                i = R.string.__res_0x7f112a89;
            }
            builder.title(i);
            if (isImageTemplateSticker()) {
                i2 = R.string.__res_0x7f114dad;
            } else {
                i2 = R.string.__res_0x7f112a88;
            }
            builder.desc(i2);
            mtEmptyViewLIZ.setStatus(builder.build());
        }
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 4051));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(mtEmptyViewLIZ);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        return builderCreateDefaultBuilder;
    }

    public final Pair<String, String> getCustomizedPropInfo() {
        String[] strArr;
        String str;
        String str2;
        String str3;
        String str4 = this.customizedPropInfo;
        String str5 = null;
        if (str4 != null) {
            Intrinsics.checkNotNull(str4);
            strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]);
        } else {
            strArr = null;
        }
        if (strArr != null && strArr.length == 2) {
            str5 = strArr[0];
            str3 = strArr[1];
        } else {
            NewFaceStickerBean value = this.currentSticker.getValue();
            if (value != null) {
                str = value.extra;
            } else {
                str = null;
            }
            if (C699860RQn.LJIILJJIL(str, "half_customized")) {
                NewFaceStickerBean value2 = this.currentSticker.getValue();
                if (value2 != null) {
                    str3 = value2.effectId;
                } else {
                    str3 = null;
                }
            } else {
                str2 = null;
                return new Pair<>(str2, str5);
            }
        }
        str2 = str5;
        str5 = str3;
        if (str5 != null && str5.length() == 0) {
            return new Pair<>(str2, str2);
        }
        return new Pair<>(str2, str5);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public FragmentPagerAdapter getFragmentPagerAdapter() {
        ArrayList<String> stickerIdList;
        if (PropDetailPageRequestOpt.LIZ()) {
            if (this.firstRequestAwemeList) {
                stickerIdList = this.extraStickerIdList;
            } else {
                stickerIdList = getStickerIdList();
            }
            getFragments(stickerIdList);
            this.firstRequestAwemeList = false;
        } else {
            getFragments(this.mStickerList);
        }
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1330760kcp interfaceC1330760kcp : this.mFragments) {
            Intrinsics.checkNotNull(interfaceC1330760kcp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment");
            arrayList.add(interfaceC1330760kcp);
        }
        return new C290530BKe(getChildFragmentManager(), arrayList);
    }

    public final ArrayList<NewFaceStickerBean> getStickerBeanList() {
        List<NewFaceStickerBean> list;
        NewFaceStickerListBean newFaceStickerListBean = this.mStickerList;
        if (newFaceStickerListBean == null || (list = newFaceStickerListBean.mStickers) == null || list.isEmpty()) {
            return null;
        }
        NewFaceStickerListBean newFaceStickerListBean2 = this.mStickerList;
        Intrinsics.checkNotNull(newFaceStickerListBean2);
        ArrayList<NewFaceStickerBean> arrayList = new ArrayList<>(newFaceStickerListBean2.mStickers.size());
        NewFaceStickerListBean newFaceStickerListBean3 = this.mStickerList;
        Intrinsics.checkNotNull(newFaceStickerListBean3);
        for (NewFaceStickerBean newFaceStickerBean : newFaceStickerListBean3.mStickers) {
            if (!newFaceStickerBean.mIsSelect) {
                arrayList.add(newFaceStickerBean);
            } else {
                arrayList.add(0, newFaceStickerBean);
            }
        }
        return arrayList;
    }

    public final ArrayList<String> getStickerIdList() {
        List<NewFaceStickerBean> list;
        NewFaceStickerListBean newFaceStickerListBean = this.mStickerList;
        if (newFaceStickerListBean != null && (list = newFaceStickerListBean.mStickers) != null && !list.isEmpty()) {
            NewFaceStickerListBean newFaceStickerListBean2 = this.mStickerList;
            Intrinsics.checkNotNull(newFaceStickerListBean2);
            ArrayList<String> arrayList = new ArrayList<>(newFaceStickerListBean2.mStickers.size());
            NewFaceStickerListBean newFaceStickerListBean3 = this.mStickerList;
            Intrinsics.checkNotNull(newFaceStickerListBean3);
            for (NewFaceStickerBean newFaceStickerBean : newFaceStickerListBean3.mStickers) {
                if (!newFaceStickerBean.mIsSelect) {
                    arrayList.add(newFaceStickerBean.id);
                } else {
                    arrayList.add(0, newFaceStickerBean.id);
                }
            }
            return arrayList;
        }
        return this.extraStickerIdList;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        String str;
        NewFaceStickerBean newFaceStickerBean = this.mCurStickerBean;
        if (newFaceStickerBean != null) {
            str = newFaceStickerBean.id;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.mStartTime = -1L;
        super.onStop();
        mobStayTime();
        if (this.mSelfStartTime != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mSelfStartTime;
            String enterFrom = getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "prop_page";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jCurrentTimeMillis);
            sb.append("");
            C1339010kq8.LJIILL(str, enterFrom, StringBuilderCache.release(sb), this.awemeId, this.logPb);
            mobLeaveBmRelatedLandingPageEvent();
            this.mSelfStartTime = -1L;
        }
    }

    public HalfStickerPropDetailFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.creationId = string;
        this.mHeadLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 646));
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 647));
        this.effectReady = new ArrayList();
        this.externalService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(472));
        this.reuseMobParamModel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(527));
        this.cameraService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(471));
        this.fromAnchorPropId = "";
        this.anchorTitle = "";
        this.firstRequestAwemeList = true;
        this.mEffectPlatformLoader$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 252));
        this.pageInfo = new MutableLiveData<>();
        this.currentSticker = new MutableLiveData<>();
        this.viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, Reflection.getOrCreateKotlinClass(StickerPropDetailViewModel.class), 94));
        this.welfareBubbleHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(528));
        this.mSelfStartTime = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f5 A[PHI: r2
      0x00f5: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:31:0x00f2, B:19:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void goToTextEditing() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment.goToTextEditing():void");
    }

    private final void mobLeaveBmRelatedLandingPageEvent() {
        String str;
        NewFaceStickerBean value;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mSelfStartTime;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("parent_enter_from", this.previousPage);
        eventMapBuilderNewBuilder.appendParam("enter_from", "special_effect_anchor");
        eventMapBuilderNewBuilder.appendParam("author_id", this.authorId);
        eventMapBuilderNewBuilder.appendParam("group_id", this.awemeId);
        eventMapBuilderNewBuilder.appendParam("stay_time", jCurrentTimeMillis);
        if (AppMonitor.INSTANCE.isAppBackground()) {
            str = "other";
        } else {
            str = "douyin_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_to", str);
        int i = 0;
        if ((((Boolean) StickerHeaderOptAndQingyanExp.LIZIZ.getValue()).booleanValue() || ((Boolean) StickerHeaderOptAndQingyanExp.LIZJ.getValue()).booleanValue()) && (value = this.currentSticker.getValue()) != null && value.effectSource == 6) {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("if_redirect", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bm_related_landing_page_stay", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment", "com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment", "mobLeaveBmRelatedLandingPageEvent", "()V", "0");
    }

    private final void observerState() {
        EventBus.getDefault().register(this);
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment.observerState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getShareClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 38));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment.observerState.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getFavoriteClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 39));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment.observerState.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getFavoriteStateChangedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 40));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment.observerState.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getCurrentSelectedSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS604S0200000_28(this, booleanRef, 9));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment.observerState.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getStickerMakerEntranceClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 36));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment.observerState.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getCustomButtonClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 37));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void tryDirectJump() {
        String str;
        String str2;
        if (Intrinsics.areEqual(ProfileManager.VERSION, this.directToDetailFeed) && (str = this.mFirstStickerId) != null && !StringsKt__StringsKt.isBlank(str) && (str2 = this.awemeId) != null && !StringsKt__StringsKt.isBlank(str2)) {
            BaseListPresenter baseListPresenter = new BaseListPresenter();
            baseListPresenter.bindModel(new C1332300kfJ(this.previousPage, this.propReqId, this.firstFrameTime, this.stickerFrom));
            baseListPresenter.sendRequest(1, this.mFirstStickerId, 15);
            T model = baseListPresenter.getModel();
            Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>");
            C562600LvD.LIZ = (AbstractC1023460cdB) model;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://aweme/detail/");
            smartRouteBuildRoute.withParam("id", this.awemeId);
            smartRouteBuildRoute.withParam("sticker_id", this.mFirstStickerId);
            smartRouteBuildRoute.withParam("from_group_id", this.awemeId);
            smartRouteBuildRoute.withParam("video_from", "from_sticker");
            smartRouteBuildRoute.withParam("track_params", this.trackingParams);
            smartRouteBuildRoute.withParam("preset_track_params_for_events", this.presetTrackParamsForEvents);
            String str3 = this.awemeId;
            if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                smartRouteBuildRoute.withParam("feed_data_sticker_group_id", this.awemeId);
                smartRouteBuildRoute.withParam("from_group_id", this.awemeId);
            }
            smartRouteBuildRoute.open(10086);
            this.directToDetailFeed = null;
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                activity.finish();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPropAnchorType() {
        JSONObject jSONObjectString2JSONObject;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        String str = (String) callScope.getCallResult().value;
        if (str != null) {
            return str;
        }
        if (Intrinsics.areEqual(this.mEventType, "homepage_hot") && !TextUtils.isEmpty(this.mStyleInfoExtra)) {
            try {
                Json json = Json.INSTANCE;
                JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(this.mStyleInfoExtra);
                if (jSONObjectString2JSONObject2 != null && jSONObjectString2JSONObject2.has("sticker_gold_coin") && (jSONObjectString2JSONObject = json.string2JSONObject(JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject2, "sticker_gold_coin"))) != null && jSONObjectString2JSONObject.has("shoot_way") && !TextUtils.isEmpty(JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "shoot_way"))) {
                    return JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "shoot_way");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.hal1.hal2", "gpro4ancty", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("StickerPropDetailFragment", e.getMessage());
            }
        } else if (Intrinsics.areEqual(this.stickerFrom, "coin_task")) {
            this.shootWay = this.stickerFrom;
        }
        return this.shootWay;
    }

    public final void startRecord() {
        NewFaceStickerBean newFaceStickerBean;
        if (StringUtilsKt.isNonNullOrEmpty(this.dynamicRecordSchema)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.dynamicRecordSchema);
            sb.append("&dynamic_record_schema=");
            sb.append(URLEncoder.encode(this.dynamicRecordSchema, "UTF-8"));
            LegacyCommercializeServiceImpl.LIZ().LJIIIZ().startAdsAppActivity(getContext(), StringBuilderCache.release(sb), "");
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        String string = null;
        if (!AccountProxyService.userService().isLogin() && !getExternalService().abTestService().isRecordNotLoginEnabled("prop_page")) {
            AccountProxyService.showLogin(getActivity(), "prop_page", "prop_reuse_icon", null, null);
            return;
        }
        boolean zIsImageTemplateSticker = isImageTemplateSticker();
        if (this.isTextToImage || ((newFaceStickerBean = this.mCurStickerBean) != null && C0GY1.LJIIJJI(newFaceStickerBean))) {
            goToTextEditing();
            return;
        }
        if (!isPropAsTemplateMode() && !zIsImageTemplateSticker) {
            startRecordInternal(activity, new C1281390jLC(C1338580kpR.LJI(this.propCreatorPush, this.previousPage, getEnterFrom()), "startRecord", "特效详情页"));
            return;
        }
        String enterFrom = getEnterFrom();
        Integer num = this.activityVideoType;
        if (num != null) {
            string = num.toString();
        }
        startAlbumInternal(activity, enterFrom, zIsImageTemplateSticker, string, this.activityExtraJson, this.activityMobJson);
    }

    /* JADX WARN: Type inference failed for: r14v2, types: [X.0kus] */
    public void installWidgets() throws Resources.NotFoundException {
        FlashMobInfoStruct flashMobInfoStruct;
        PitayaRedPacketStruct pitayaRedPacketStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        int dimensionPixelSize;
        Resources resources;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1342060kv3 c1342060kv3 = new C1342060kv3(fragmentActivityRequireActivity, lifecycle);
        if (RomUtils.isHarmony()) {
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id._0l9_res_0x7f0aad51).getLayoutParams();
            Context context = c1342060kv3.a;
            if (context != null && (resources = context.getResources()) != null) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070e87);
            } else {
                dimensionPixelSize = 0;
            }
            layoutParams.height = dimensionPixelSize;
        }
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._0l9_res_0x7f0aad51);
        MutableLiveData<NewFaceStickerBean> currentSticker = getCurrentSticker();
        Bundle bundle = new Bundle();
        bundle.putBoolean("extra_is_image_template_sticker", isImageTemplateSticker());
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        StickerTitleBarWidget stickerTitleBarWidget = new StickerTitleBarWidget(fragmentActivityRequireActivity2, getViewModel(), c1342060kv3.b, this, bundle, new ALambdaS859S0100000_28(this, 644));
        C1342300kvR.LIZ(c1342060kv3, viewGroup, stickerTitleBarWidget);
        currentSticker.observe(c1342060kv3, new AObjectS165S0100000_28(stickerTitleBarWidget, 243));
        C1342300kvR.LIZ(c1342060kv3, (ViewGroup) _$_findCachedViewById(R.id._0us_res_0x7f0aaebb), new C1298610jmy(new ALambdaS912S0100000_28(c1342060kv3, 375)));
        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.klr);
        MutableLiveData<NewFaceStickerListBean> mutableLiveData = this.pageInfo;
        Bundle bundle2 = new Bundle();
        bundle2.putString("from_anchor_prop_id", this.fromAnchorPropId);
        bundle2.putString("sticker_id", this.mStickerPropIdConnectStr);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        StickerSelectorWidget stickerSelectorWidget = new StickerSelectorWidget(fragmentActivityRequireActivity3, getViewModel(), true, bundle2);
        C1342300kvR.LIZ(c1342060kv3, viewGroup2, stickerSelectorWidget);
        mutableLiveData.observe(c1342060kv3, new AObjectS165S0100000_28(stickerSelectorWidget, 243));
        ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id.bottom_layout);
        MutableLiveData<NewFaceStickerBean> currentSticker2 = getCurrentSticker();
        Bundle bundle3 = new Bundle();
        bundle3.putLong("first_frame_time", this.firstFrameTime);
        bundle3.putString("sticker_id", this.mStickerPropIdConnectStr);
        bundle3.putBoolean("extra_is_ai_creation_sticker", this.isAICreationSticker);
        bundle3.putBoolean("extra_is_image_template_sticker", isImageTemplateSticker());
        bundle3.putBoolean("extra_is_text_to_image", this.isTextToImage);
        bundle3.putString("previous_page", this.previousPage);
        bundle3.putString("group_id", getFromGroupId());
        String enterFrom = getEnterFrom();
        if (enterFrom != null) {
            bundle3.putString("enter_from", enterFrom);
        }
        InteractStickerStruct interactStickerStruct = this.flashMobSticker;
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            bundle3.putInt("flash_mob_type", flashMobInfoStruct2.type);
        }
        InteractStickerStruct interactStickerStruct2 = this.flashMobSticker;
        if (interactStickerStruct2 != null && (flashMobInfoStruct = interactStickerStruct2.flashMobInfo) != null && (pitayaRedPacketStruct = flashMobInfoStruct.pitayaRedPacketInfo) != null) {
            bundle3.putInt("flash_mob_red_packet_status", pitayaRedPacketStruct.status);
        }
        Integer num = this.activityVideoType;
        if (num != null) {
            bundle3.putInt("activity_video_type", num.intValue());
        }
        String str = this.activityExtraJson;
        if (str != null) {
            bundle3.putString("activity_extra_json", str);
        }
        if (Intrinsics.areEqual("personal_homepage", getEnterFrom()) || Intrinsics.areEqual("others_homepage", getEnterFrom())) {
            this.activityMobJson = appendParamsToMobJson(this.activityMobJson);
        }
        String str2 = this.activityMobJson;
        if (str2 != null) {
            bundle3.putString("activity_mob_json", str2);
        }
        bundle3.putString("anchor_title", this.anchorTitle);
        bundle3.putString("shoot_way", this.shootWay);
        bundle3.putString("aweme_id", getAwemeId());
        DefaultStickerRecordWidget defaultStickerRecordWidget = new DefaultStickerRecordWidget(c1342060kv3.a, bundle3, c1342060kv3.b, getViewModel(), new InterfaceC1342480kvj() { // from class: X.0kvb
            @Override // X.InterfaceC1342480kvj
            public final void LIZ() {
                this.LIZ.clickAiCreationEnretace();
            }

            @Override // X.InterfaceC1342480kvj
            public final void LIZIZ() {
                this.LIZ.clickMultiAiCreationEnretace();
            }
        }, true, new ALambdaS859S0100000_28(this, 645));
        C1342300kvR.LIZ(c1342060kv3, viewGroup3, defaultStickerRecordWidget);
        currentSticker2.observe(c1342060kv3, new AObjectS165S0100000_28(defaultStickerRecordWidget, 243));
        getPreviousPage();
        ViewGroup viewGroup4 = (ViewGroup) _$_findCachedViewById(R.id.klr);
        MutableLiveData<NewFaceStickerBean> currentSticker3 = getCurrentSticker();
        Bundle bundle4 = new Bundle();
        bundle4.putBoolean("extra_is_image_template_sticker", isImageTemplateSticker());
        bundle4.putString("previous_page", this.previousPage);
        FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
        StickerPropDetailViewModel viewModel = getViewModel();
        Lifecycle lifecycle2 = c1342060kv3.b;
        ?? r14 = new InterfaceC1343290kx2() { // from class: X.0kus
            @Override // X.InterfaceC1343290kx2
            public final void LIZ() {
                String strLIZIZ;
                List<NewFaceStickerBean> list;
                NewFaceStickerBean newFaceStickerBean;
                List<NewFaceStickerBean> list2;
                NewFaceStickerBean newFaceStickerBean2;
                HalfStickerPropDetailFragment halfStickerPropDetailFragment = this.LIZ;
                halfStickerPropDetailFragment.needCustomKeywords = true;
                halfStickerPropDetailFragment.needGenerateSticker = true;
                if (C0GY3.LIZ != 0) {
                    halfStickerPropDetailFragment.setFusionFlow(AIGCUgcFusionToolsData.Flow.TO_TOOLS);
                }
                NewFaceStickerListBean newFaceStickerListBean = this.LIZ.mStickerList;
                String strLJII = null;
                if (newFaceStickerListBean != null && (list2 = newFaceStickerListBean.mStickers) != null && (newFaceStickerBean2 = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    strLIZIZ = C0GY1.LIZIZ(newFaceStickerBean2);
                } else {
                    strLIZIZ = null;
                }
                NewFaceStickerListBean newFaceStickerListBean2 = this.LIZ.mStickerList;
                if (newFaceStickerListBean2 != null && (list = newFaceStickerListBean2.mStickers) != null && (newFaceStickerBean = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    strLJII = C699860RQn.LJII(newFaceStickerBean.extra, "lora_resource_type");
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("aigc_type", strLIZIZ);
                eventMapBuilderNewBuilder.appendParam("lora_ai_ugc_type", strLJII);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("lora_ai_edit_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobLoraAIEditClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                this.LIZ.startRecord();
            }
        };
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        C1343040kwd c1343040kwd = new C1343040kwd(fragmentActivityRequireActivity4, viewModel, lifecycle2, bundle4, r14, viewRequireView);
        this.halfStickerHeaderInfoWidget = c1343040kwd;
        Intrinsics.checkNotNull(c1343040kwd);
        C1342300kvR.LIZ(c1342060kv3, viewGroup4, c1343040kwd);
        currentSticker3.observe(c1342060kv3, new AObjectS165S0100000_28(c1343040kwd, 243));
        ViewGroup viewGroup5 = (ViewGroup) _$_findCachedViewById(R.id.l4k);
        MutableLiveData<NewFaceStickerBean> currentSticker4 = getCurrentSticker();
        Bundle bundle5 = new Bundle();
        bundle5.putString("previous_page", this.previousPage);
        bundle5.putString("group_id", getFromGroupId());
        FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity5, "requireActivity(...)");
        C1342830kwI c1342830kwI = new C1342830kwI(fragmentActivityRequireActivity5, getViewModel(), c1342060kv3.b, bundle5, true);
        C1342300kvR.LIZ(c1342060kv3, viewGroup5, c1342830kwI);
        currentSticker4.observe(c1342060kv3, new AObjectS165S0100000_28(c1342830kwI, 243));
        this.mWidgetInstaller = c1342060kv3;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setFromGroupId(String str) {
        this.fromGroupId = str;
    }

    public final void setFusionFlow(AIGCUgcFusionToolsData.Flow flow) {
        this.fusionFlow = flow;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment
    public void setHalfDetailPageOpt(boolean z) {
        this.halfDetailPageOpt = z;
    }

    public final void setLiteStickerPropDetailViewModel(LiteStickerPropDetailViewModel liteStickerPropDetailViewModel) {
        this.liteStickerPropDetailViewModel = liteStickerPropDetailViewModel;
    }

    public final void setPresetTrackParamsForEvents(String str) {
        this.presetTrackParamsForEvents = str;
    }

    public final void setTrackingParams(String str) {
        this.trackingParams = str;
    }

    public <VM1 extends JediViewModel<S1>, S1 extends State> S1 getState(VM1 vm1) {
        return (S1) BaseJediView.DefaultImpls.LIZIZ(this, vm1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        observerState();
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment
    public void setCurDetailPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.curDetailPage = str;
    }

    @Override // X.InterfaceC433050Grk
    public void onLoadMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().cl1(aiPortraitModelListResponse);
    }

    @Override // X.InterfaceC433050Grk
    public void onLoadProfilePortraitFailed(C433060Grl c433060Grl) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().dl1(c433060Grl);
    }

    @Override // X.InterfaceC433050Grk
    public void onLoadProfilePortraitSuccess(C433060Grl c433060Grl) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().dl1(c433060Grl);
    }

    public final QuickFlashStickerStyleType toQuickFlashStickerStyleType(int i) {
        if (i != 2) {
            if (i != 3) {
                return QuickFlashStickerStyleType.QUICKFLASHSTICKERSTYLETYPE_DEFAULT;
            }
            return QuickFlashStickerStyleType.QUICKFLASHSTICKERSTYLETYPE_RED_PACKET;
        }
        return QuickFlashStickerStyleType.QUICKFLASHSTICKERSTYLETYPE_MEMORY;
    }

    private final boolean checkIfCanAddCameraWidgetPop(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return getCameraService().canAddCameraWidgetPop(activity, "prop_page", "effect", str);
        }
        return false;
    }

    private final void registerOnClickListener(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewLIZ = C1338760kpj.LIZ(view);
        if (viewLIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.yy3)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new DebounceOnClickListener() { // from class: X.0knQ
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    ILandingRecordService iLandingRecordServiceLandingRecordService;
                    if (ToolsDetailServiceImpl.LJJIJIIJI().LJIILJJIL(this.a.getActivity(), "prop_page")) {
                        return;
                    }
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (iLandingRecordServiceLandingRecordService = orNull.landingRecordService()) != null && iLandingRecordServiceLandingRecordService.needLegoExecutionDegrade()) {
                        PageExecutionHelper.INSTANCE.toggle(PageExecutionType.RECORD_PAGE_ENTER);
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PageExecution", "enter record page start degrade");
                    }
                    this.a.clearCreationPopup();
                    HalfStickerPropDetailFragment halfStickerPropDetailFragment = this.a;
                    halfStickerPropDetailFragment.needCustomKeywords = false;
                    halfStickerPropDetailFragment.needGenerateSticker = false;
                    halfStickerPropDetailFragment.startRecord();
                }
            });
        }
    }

    private final void registerOnPreDrawListener(final View view) {
        ViewTreeObserver viewTreeObserver;
        View rootView = view.getRootView();
        if (rootView != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0kvF
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2;
                    HalfStickerPropDetailFragment halfStickerPropDetailFragment = this.a;
                    long j = halfStickerPropDetailFragment.firstFrameTime;
                    if (j > 0) {
                        C1339010kq8.LJIIJJI(j, halfStickerPropDetailFragment.mStickerPropIdConnectStr);
                    }
                    View rootView2 = view.getRootView();
                    if (rootView2 != null && (viewTreeObserver2 = rootView2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateNeedCustomKeywords(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r3) {
        /*
            r2 = this;
            boolean r0 = r2.needCustomKeywords
            if (r0 != 0) goto L16
            java.lang.String r0 = "stickerBean"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = X.C0GY3.LIZ()
            r1 = 0
            if (r0 == 0) goto L17
            boolean r0 = X.C0GY1.LIZ(r3)
            if (r0 == 0) goto L17
        L16:
            r1 = 1
        L17:
            r2.needCustomKeywords = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment.updateNeedCustomKeywords(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean):void");
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1333890khs((ViewGroup) _$_findCachedViewById(R.id.bottom_layout), Boolean.TRUE);
    }

    @Subscribe
    public final void onEvent(C1332060kev event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.currentSticker.setValue(event.LIZ);
        this.mCurStickerBean = event.LIZ;
        getViewModel().bl1(event.LIZ);
        prepareForAILoraUgc();
    }

    @Override // X.InterfaceC433050Grk
    public void onLoadStickPropDetailFail(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        CrashlyticsWrapper.logException(e);
        if (isViewValid()) {
            getMStatusView().showError(true);
        }
        getViewModel().gl1(false);
    }

    public final void requestPinCameraAppWidget(String str) {
        FragmentActivity activity;
        if (checkIfCanAddCameraWidgetPop(str) && (activity = getActivity()) != null) {
            getCameraService().openAddCameraWidgetPop(activity, "prop_page", "effect", str);
        }
    }

    private final boolean isAICreationToAlbum(NewFaceStickerBean newFaceStickerBean) {
        String str;
        if (newFaceStickerBean != null) {
            str = newFaceStickerBean.extra;
        } else {
            str = null;
        }
        if (C699860RQn.LIZJ(str, "isAI", false)) {
            if (newFaceStickerBean != null) {
                if (!C0GY1.LJIIIZ(newFaceStickerBean) && !C0GY1.LJIIJ(newFaceStickerBean)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    private final void preloadIfNeeded(View view) {
        String str = this.dynamicRecordSchema;
        if (str != null) {
            AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS63S1000000_12(str, 151));
        }
        String str2 = this.dynamicRecordSchema;
        if (str2 == null || str2.length() == 0) {
            getExternalService().abilityService().cameraService().onUIFirstFrameListener(view, new ALambdaS859S0100000_28(this, 649));
        }
    }

    private final void setCreationId(String str) {
        this.creationId = str;
        List<InterfaceC1330760kcp> list = this.mFragments;
        if (list != null) {
            for (InterfaceC1330760kcp interfaceC1330760kcp : list) {
                if (interfaceC1330760kcp instanceof DetailAwemeListFragment) {
                    DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = ((DetailAwemeListFragment) interfaceC1330760kcp).M;
                    if (detailAwemeListProvider instanceof StickerDetailAwemeListProvider) {
                        ((StickerDetailAwemeListProvider) detailAwemeListProvider).setCreationId(str);
                    }
                }
            }
        }
        InterfaceC1342010kuy interfaceC1342010kuy = this.stickerHelper;
        if (interfaceC1342010kuy != null) {
            interfaceC1342010kuy.setCreationId(str);
        }
    }

    private final void setStickerInfoRequestSuccess(boolean z) {
        C1331810keW c1331810keW;
        DetailAwemeListFragment detailAwemeListFragment;
        List<InterfaceC1330760kcp> list = this.mFragments;
        if (list != null && !list.isEmpty()) {
            for (InterfaceC1330760kcp interfaceC1330760kcp : this.mFragments) {
                BaseListPresenter baseListPresenter = null;
                if ((interfaceC1330760kcp instanceof C1331960kel) && (detailAwemeListFragment = (DetailAwemeListFragment) interfaceC1330760kcp) != null) {
                    baseListPresenter = detailAwemeListFragment.g;
                }
                if ((baseListPresenter instanceof C1331810keW) && (c1331810keW = (C1331810keW) baseListPresenter) != null) {
                    c1331810keW.LJJJJZI(z);
                }
            }
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC433050Grk
    public void onCollectStickerSuccess(NewFaceStickerBean stickerBean) {
        Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
        EventBusWrapper.post(new C1341480ku7());
        EventBus.getDefault().post(new C1332060kev(stickerBean));
        if (stickerBean.isFavorite) {
            this.collectSuccessed = true;
            showCollectSnackBar(getActivity());
            requestPinCameraAppWidget("collect_effect");
        } else {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            DuxToast.showText(activity, activity.getString(R.string.__res_0x7f110fa2));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(LoraPortraitChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof LoraPortraitChangeEvent.PortraitResetEvent) || (event instanceof LoraPortraitChangeEvent.PortraitDeleteEvent)) {
            getViewModel().dl1(null);
        }
    }

    private final void initViews(View view) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        Resources resources;
        Resources resources2;
        Resources resources3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.okd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            int fullScreenHeight = ScreenUtils.getFullScreenHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext());
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context != null && (resources3 = context.getResources()) != null) {
                dimensionPixelSize = resources3.getDimensionPixelSize(R.dimen.__res_0x7f070e86);
            } else {
                dimensionPixelSize = 0;
            }
            Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context2 != null && (resources2 = context2.getResources()) != null) {
                dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.__res_0x7f070e88);
            } else {
                dimensionPixelSize2 = 0;
            }
            Context context3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context3 != null && (resources = context3.getResources()) != null) {
                dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070e83);
            } else {
                dimensionPixelSize3 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = ((fullScreenHeight - dimensionPixelSize) - dimensionPixelSize2) + dimensionPixelSize3;
        }
    }

    public final String appendParamsToMobJson(String str) {
        if (str == null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("prop_from_origin_source", getEnterFrom()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.pro10.fra.hal1.hal2", "apptmj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return str;
            }
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(str).put("prop_from_origin_source", getEnterFrom()));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.pro10.fra.hal1.hal2", "apptmj", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
            return str;
        }
    }

    public final void showBubble(final String str) {
        Object next;
        View view;
        if (getActivity() == null) {
            return;
        }
        if (this.creationPopupWindow == null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.creationPopupWindow = new C2257308m8(fragmentActivityRequireActivity);
        }
        InterfaceC1327150kX0 interfaceC1327150kX0 = this.mWidgetInstaller;
        Object obj = null;
        if (interfaceC1327150kX0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWidgetInstaller");
            interfaceC1327150kX0 = null;
        }
        Iterator<T> it = interfaceC1327150kX0.A5().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof DefaultStickerRecordWidget) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof DefaultStickerRecordWidget) {
            obj = next;
        }
        final DefaultStickerRecordWidget defaultStickerRecordWidget = (DefaultStickerRecordWidget) obj;
        if (defaultStickerRecordWidget != null && (view = defaultStickerRecordWidget.LJI().LJII) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kvD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2257308m8 c2257308m8 = this.a.creationPopupWindow;
                    if (c2257308m8 != null) {
                        String str2 = str;
                        DmtTextView dmtTextView = c2257308m8.LIZJ;
                        if (dmtTextView != null) {
                            dmtTextView.setText(str2);
                        }
                        c2257308m8.LIZ(defaultStickerRecordWidget.LJI().LJII);
                    }
                }
            });
        }
    }

    public final void showCollectSnackBar(Activity activity) {
        C1328340kYv c1328340kYv;
        if (this.collectSuccessed && this.collectTextChanged) {
            if (this.mCollectSuccessSnackBar == null) {
                AFLambdaS386S0000000_28 aFLambdaS386S0000000_28 = AFLambdaS386S0000000_28.get$arr$(150);
                ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(activity, 377);
                String str = null;
                String strBubbleTipAfterCollecting = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().bubbleTipAfterCollecting();
                if (strBubbleTipAfterCollecting.length() != 0) {
                    str = strBubbleTipAfterCollecting;
                }
                this.mCollectSuccessSnackBar = new C1328340kYv(aFLambdaS386S0000000_28, aLambdaS912S0100000_28, str);
            }
            if (activity != null && (c1328340kYv = this.mCollectSuccessSnackBar) != null) {
                c1328340kYv.LIZ(activity, NoticeBizProxy.INSTANCE.LJIIIZ());
            }
            this.collectTextChanged = false;
            this.collectSuccessed = false;
        }
    }

    private final void requestVideoFeatures(NewFaceStickerBean newFaceStickerBean) {
        boolean z;
        String str;
        Long longOrNull;
        C1331960kel c1331960kel;
        if (!getExternalService().abTestService().enableMaterialFollowupSupportAlbumRecommend()) {
            return;
        }
        String str2 = this.featuresJson;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            List<InterfaceC1330760kcp> mFragments = this.mFragments;
            Intrinsics.checkNotNullExpressionValue(mFragments, "mFragments");
            for (InterfaceC1330760kcp interfaceC1330760kcp : mFragments) {
                if ((interfaceC1330760kcp instanceof C1331960kel) && (c1331960kel = (C1331960kel) interfaceC1330760kcp) != null) {
                    c1331960kel.V = this.featuresJson;
                }
            }
            return;
        }
        if (isAICreationToAlbum(newFaceStickerBean) && (str = this.awemeId) != null && str.length() != 0) {
            C0JX5 c0jx5VideoFeaturesService = getExternalService().videoFeaturesService();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = this.awemeId;
            if (str3 != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3);
            } else {
                longOrNull = null;
            }
            c0jx5VideoFeaturesService.getVideoFeatures(longOrNull, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS37S0200100_28(this, c0jx5VideoFeaturesService, jCurrentTimeMillis, 6), 96), new AConsumerS115S0100000_28((Function1) new ALambdaS37S0200100_28(c0jx5VideoFeaturesService, this, jCurrentTimeMillis, 7), 96));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        String str;
        UrlStruct coverImpl;
        List<String> urlListImpl;
        Intrinsics.checkNotNullParameter(event, "event");
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent: ");
        sb.append(event.LIZ);
        ToolsLogUtil.i(c0gik, "StickerPropDetailFragment", StringBuilderCache.release(sb));
        SimpleDraweeView simpleDraweeView = null;
        C1333020kgT c1333020kgT = null;
        if (event instanceof C417570GIu) {
            C1333020kgT c1333020kgT2 = this.mPresenter;
            if (c1333020kgT2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            } else {
                c1333020kgT = c1333020kgT2;
            }
            c1333020kgT.LJJJJL();
            return;
        }
        if (!(event instanceof C0GOI)) {
            return;
        }
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().aiPortraitDisplayAdjust()) {
            getViewModel().dl1(new C433060Grl(new AiProfileModelResponse(0, null, ((C0GOI) event).LIZIZ, -1), true));
            return;
        }
        C1343040kwd c1343040kwd = this.halfStickerHeaderInfoWidget;
        if (c1343040kwd == null) {
            return;
        }
        AiPortraitModelStruct aiPortraitModelStruct = ((C0GOI) event).LIZIZ;
        ViewGroup viewGroup = c1343040kwd.u;
        if (viewGroup != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.y4__res_0x7f0aa3b7);
        }
        if (aiPortraitModelStruct == null || (coverImpl = aiPortraitModelStruct.getCoverImpl()) == null || (urlListImpl = coverImpl.getUrlListImpl()) == null || (str = urlListImpl.get(0)) == null) {
            str = "";
        }
        FrescoHelper.bindImage(simpleDraweeView, str);
    }

    @Override // X.InterfaceC433050Grk
    public void onLoadStickPropDetailSuccess(NewFaceStickerListBean newFaceStickerListBean) throws Resources.NotFoundException {
        List<NewFaceStickerBean> list;
        Object next;
        View view;
        int i;
        NewFaceStickerBean newFaceStickerBean;
        NewFaceStickerBean newFaceStickerBean2;
        if (!isViewValid()) {
            return;
        }
        Object obj = null;
        str = null;
        String str = null;
        if (newFaceStickerListBean != null) {
            list = newFaceStickerListBean.mStickers;
        } else {
            list = null;
        }
        if (list != null && newFaceStickerListBean.mStickers.size() != 0) {
            this.showEmptyView = false;
            this.mStickerList = newFaceStickerListBean;
            this.pageInfo.setValue(newFaceStickerListBean);
            if (!PropDetailPageRequestOpt.LIZ()) {
                delayInitData();
            } else {
                retryFetchAwemeList();
                setStickerInfoRequestSuccess(true);
            }
            getMStatusView().reset(true);
            getViewModel().gl1(true);
            String str2 = this.propCreatorPush;
            String str3 = this.trackingParams;
            String str4 = this.presetTrackParamsForEvents;
            String str5 = this.previousPage;
            String str6 = this.mFirstStickerId;
            String str7 = this.originalPropId;
            String str8 = this.logPb;
            String str9 = this.mPropSearchParams;
            String enterFrom = getEnterFrom();
            ArrayList<NewFaceStickerBean> stickerBeanList = getStickerBeanList();
            if (stickerBeanList != null && (newFaceStickerBean2 = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) stickerBeanList)) != null) {
                str = newFaceStickerBean2.commonBusinessMob;
            }
            ArrayList<NewFaceStickerBean> stickerBeanList2 = getStickerBeanList();
            if (stickerBeanList2 != null && (newFaceStickerBean = stickerBeanList2.get(0)) != null && C0GY1.LJII(newFaceStickerBean)) {
                i = 1;
            } else {
                i = 0;
            }
            C1339010kq8.LJIILLIIL(str2, str3, str4, str5, str6, str7, str8, str9, enterFrom, str, i, isImageTemplateSticker());
            startCameraAppWidgetGuideTimer();
            return;
        }
        getMStatusView().reset(false);
        getMStatusView().showEmpty();
        this.showEmptyView = true;
        InterfaceC1327150kX0 interfaceC1327150kX0 = this.mWidgetInstaller;
        if (interfaceC1327150kX0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWidgetInstaller");
            interfaceC1327150kX0 = null;
        }
        Iterator<T> it = interfaceC1327150kX0.A5().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof DefaultStickerRecordWidget) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof DefaultStickerRecordWidget) {
            obj = next;
        }
        DefaultStickerRecordWidget defaultStickerRecordWidget = (DefaultStickerRecordWidget) obj;
        if (defaultStickerRecordWidget != null && defaultStickerRecordWidget.e && (view = defaultStickerRecordWidget.LJI().LJIIIIZZ) != null) {
            view.setVisibility(0);
        }
    }

    private final void isShowFlameIconAndText(View view) {
        JSONObject jSONObjectString2JSONObject;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        ALog.i("StickerPropDetailFragment", O.C("isShowFlameIconAndText is called. styleInfoExtra = ", this.mStyleInfoExtra));
        if (TextUtils.isEmpty(this.mStyleInfoExtra)) {
            return;
        }
        try {
            Json json = Json.INSTANCE;
            JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(this.mStyleInfoExtra);
            if (jSONObjectString2JSONObject2 == null || (jSONObjectString2JSONObject = json.string2JSONObject(jSONObjectString2JSONObject2.optString("sticker_flame"))) == null) {
                return;
            }
            this.mStickerGoldCoinJson = jSONObjectString2JSONObject;
            String strOptString6 = jSONObjectString2JSONObject.optString("task_name");
            if (strOptString6 == null || C1343770kxo.LIZIZ.LJIIL(strOptString6)) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j5l);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.ImageView");
            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6f);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_m_res_0x7f0a9eb6).setVisibility(0);
            JSONObject jSONObject = this.mStickerGoldCoinJson;
            if (jSONObject != null && (strOptString5 = jSONObject.optString("icon_url")) != null) {
                C1044620dBJ.LJJJZ(imageView, (int) UIUtils.dip2Px(getContext(), 12.0f));
                C1044620dBJ.LJJJLL(imageView, (int) UIUtils.dip2Px(getContext(), 12.0f));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strOptString5);
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            }
            JSONObject jSONObject2 = this.mStickerGoldCoinJson;
            if (jSONObject2 != null && (strOptString4 = jSONObject2.optString("tag_msg")) != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060256));
                textView.setText(strOptString4);
                textView.setContentDescription(strOptString4);
            }
            HtsStickerInspireModel htsStickerInspireModel = new HtsStickerInspireModel();
            htsStickerInspireModel.setTaskName(strOptString6);
            JSONObject jSONObject3 = this.mStickerGoldCoinJson;
            Integer numValueOf = null;
            if (jSONObject3 != null) {
                strOptString = jSONObject3.optString("token");
            } else {
                strOptString = null;
            }
            htsStickerInspireModel.setToken(strOptString);
            JSONObject jSONObject4 = this.mStickerGoldCoinJson;
            if (jSONObject4 != null) {
                strOptString2 = jSONObject4.optString("icon_url");
            } else {
                strOptString2 = null;
            }
            htsStickerInspireModel.setButtonIcon(strOptString2);
            JSONObject jSONObject5 = this.mStickerGoldCoinJson;
            if (jSONObject5 != null) {
                strOptString3 = jSONObject5.optString("publish_button_text");
            } else {
                strOptString3 = null;
            }
            htsStickerInspireModel.setButtonText(strOptString3);
            JSONObject jSONObject6 = this.mStickerGoldCoinJson;
            if (jSONObject6 != null) {
                numValueOf = Integer.valueOf(jSONObject6.optInt("landing_strategy"));
            }
            htsStickerInspireModel.setLandingStrategy(numValueOf);
            this.htsStickerInspireModel = htsStickerInspireModel;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.hal1.hal2", "issfla2icandte", "org/json/JSONException", ProfileManager.VERSION);
            ALog.e("StickerPropDetailFragment", e.getMessage());
        }
    }

    private final void isShowGoldIconAndText(View view) {
        ImageView imageView;
        TextView textView;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        ALog.i("StickerPropDetailFragment", O.C("isShowGoldIconAndText is called. eventType = ", this.mEventType, ", styleInfoExtra = ", this.mStyleInfoExtra));
        View viewLIZ = C1338760kpj.LIZ(view);
        if (viewLIZ == null) {
            ALog.e("StickerPropDetailFragment", "HalfStickerPropDetailFragment.kt getContent is null");
            return;
        }
        String string8 = null;
        if (Intrinsics.areEqual(this.mEventType, "homepage_hot") && !TextUtils.isEmpty(this.mStyleInfoExtra)) {
            try {
                Json json = Json.INSTANCE;
                JSONObject jSONObjectString2JSONObject = json.string2JSONObject(this.mStyleInfoExtra);
                if (jSONObjectString2JSONObject != null) {
                    JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "sticker_gold_coin"));
                    this.mStickerGoldCoinJson = jSONObjectString2JSONObject2;
                    if (jSONObjectString2JSONObject2 != null) {
                        try {
                            string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject2, "publish_reason");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.hal1.hal2", "issgolicandte", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("StickerPropDetailFragment", e.getMessage());
                            string = null;
                        }
                        this.logPublishReason = string;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.j5l);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.ImageView");
                        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.j6f);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        JSONObject jSONObject = this.mStickerGoldCoinJson;
                        if (jSONObject != null) {
                            string2 = JSONObjectProtectorUtils.getString(jSONObject, "gold_icon");
                        } else {
                            string2 = null;
                        }
                        JSONObject jSONObject2 = this.mStickerGoldCoinJson;
                        if (jSONObject2 != null) {
                            string3 = JSONObjectProtectorUtils.getString(jSONObject2, "reward_text");
                        } else {
                            string3 = null;
                        }
                        JSONObject jSONObject3 = this.mStickerGoldCoinJson;
                        if (jSONObject3 != null) {
                            string4 = JSONObjectProtectorUtils.getString(jSONObject3, "challenge_task_key");
                        } else {
                            string4 = null;
                        }
                        this.mChallengeTaskKey = string4;
                        JSONObject jSONObject4 = this.mStickerGoldCoinJson;
                        if (jSONObject4 != null) {
                            string5 = JSONObjectProtectorUtils.getString(jSONObject4, "task_id");
                        } else {
                            string5 = null;
                        }
                        this.mTaskId = string5;
                        JSONObject jSONObject5 = this.mStickerGoldCoinJson;
                        if (jSONObject5 != null) {
                            string6 = JSONObjectProtectorUtils.getString(jSONObject5, "task_name");
                        } else {
                            string6 = null;
                        }
                        this.mTaskName = string6;
                        JSONObject jSONObject6 = this.mStickerGoldCoinJson;
                        if (jSONObject6 != null) {
                            string7 = JSONObjectProtectorUtils.getString(jSONObject6, "shoot_way");
                        } else {
                            string7 = null;
                        }
                        this.goldShootWay = string7;
                        JSONObject jSONObject7 = this.mStickerGoldCoinJson;
                        if (jSONObject7 != null) {
                            string8 = JSONObjectProtectorUtils.getString(jSONObject7, "activity_mob_json");
                        }
                        this.mActivityMobJson = string8;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.x_m_res_0x7f0a9eb6).setVisibility(0);
                        if (string2 != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(string2);
                            lightenImageRequestBuilderLoad.intoImageView(imageView2);
                            lightenImageRequestBuilderLoad.display();
                        }
                        dmtTextView.setText(string3);
                        dmtTextView.setContentDescription(string3);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.pro10.fra.hal1.hal2", "issgolicandte", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("StickerPropDetailFragment", e2.getMessage());
                return;
            }
        }
        if (StringExtKt.isNotNullOrEmpty(this.coinBottomDesc)) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", this.stickerFrom);
            bundle.putString("prop_id", this.mFirstStickerId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_prop_detail", bundle, "com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment", "com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment", "isShowGoldIconAndText", "(Landroid/view/View;)V", "0");
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f084959);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.j5l);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof ImageView) {
                imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            } else {
                imageView = null;
            }
            lightenImageRequestBuilderLoad2.intoImageView(imageView);
            lightenImageRequestBuilderLoad2.display();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.j6f);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof DmtTextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) != null) {
                textView.setText(this.coinBottomDesc);
                textView.setContentDescription(this.coinBottomDesc);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.x_m_res_0x7f0a9eb6).setVisibility(0);
        }
    }

    public final void downloadSticker(final boolean z) {
        int i;
        String str;
        String str2;
        JediPairEvent<Integer, NewFaceStickerBean> currentSelectedSticker;
        Pair pairPeekContent;
        NewFaceStickerBean newFaceStickerBean;
        ArrayList<NewFaceStickerBean> stickerBeanList;
        JediPairEvent<Integer, NewFaceStickerBean> currentSelectedSticker2;
        Pair pairPeekContent2;
        NewFaceStickerBean newFaceStickerBean2;
        LoraUgcPrompt loraUgcPromptLJIILL;
        String strLJFF;
        NewFaceStickerBean newFaceStickerBean3;
        InterfaceC1342010kuy interfaceC1342010kuy;
        createStickerHelper(this.creationId);
        Pair<String, String> customizedPropInfo = getCustomizedPropInfo();
        String first = customizedPropInfo.getFirst();
        String second = customizedPropInfo.getSecond();
        long jCurrentTimeMillis = System.currentTimeMillis();
        final ArrayList<String> stickerIdList = getStickerIdList();
        boolean z2 = true;
        if (stickerIdList != null && !stickerIdList.isEmpty()) {
            AiPortraitModelListResponse aiPortraitModelListResponsePeekContent = null;
            if ((!false) && stickerIdList != null) {
                Serializable serializable = this.musicModel;
                if ((serializable instanceof Music) && (interfaceC1342010kuy = this.stickerHelper) != null) {
                    Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.model.Music");
                    interfaceC1342010kuy.LIZ((Music) serializable);
                }
                Bundle bundle = new Bundle();
                int i2 = this.propCreator;
                if (TextUtils.equals(this.propCreatorPush, "prop_creator_push")) {
                    i = 1;
                } else if (i2 == 1) {
                    i = 2;
                } else {
                    i = 0;
                }
                bundle.putInt("prop_creator", i);
                if (second != null && Intrinsics.areEqual(first, stickerIdList.get(0))) {
                    bundle.putString("extra_customized_prop_id", second);
                }
                String str3 = this.effectSocialData;
                if (str3 != null) {
                    bundle.putString("extra_effect_social_data", str3);
                }
                ReuseMobParamModel reuseMobParamModel = getReuseMobParamModel();
                List<String> list = this.effectReady;
                NewFaceStickerBean newFaceStickerBean4 = this.mCurStickerBean;
                if (newFaceStickerBean4 != null) {
                    str = newFaceStickerBean4.effectId;
                } else {
                    str = null;
                }
                reuseMobParamModel.setEffectReady(CollectionsKt___CollectionsKt.contains(list, str));
                getReuseMobParamModel().setStartPreloadTime(jCurrentTimeMillis);
                getReuseMobParamModel().setStayTime(this.enterTimestamp);
                getExternalService().getEffectFetchService().fetchEffectModelTask(getReuseMobParamModel());
                InterfaceC1342010kuy interfaceC1342010kuy2 = this.stickerHelper;
                if (interfaceC1342010kuy2 != null) {
                    interfaceC1342010kuy2.LJIILIIL(getReuseMobParamModel());
                }
                ArrayList<NewFaceStickerBean> stickerBeanList2 = getStickerBeanList();
                if (stickerBeanList2 != null && (newFaceStickerBean3 = stickerBeanList2.get(0)) != null && C0GY1.LJII(newFaceStickerBean3)) {
                    InterfaceC1342010kuy interfaceC1342010kuy3 = this.stickerHelper;
                    if (interfaceC1342010kuy3 != null) {
                        interfaceC1342010kuy3.LJIIJ(true);
                    }
                    InterfaceC1342010kuy interfaceC1342010kuy4 = this.stickerHelper;
                    if (interfaceC1342010kuy4 != null) {
                        interfaceC1342010kuy4.LJIILLIIL(true);
                    }
                } else {
                    InterfaceC1342010kuy interfaceC1342010kuy5 = this.stickerHelper;
                    if (interfaceC1342010kuy5 != null) {
                        interfaceC1342010kuy5.LJIIJ(false);
                    }
                    InterfaceC1342010kuy interfaceC1342010kuy6 = this.stickerHelper;
                    if (interfaceC1342010kuy6 != null) {
                        interfaceC1342010kuy6.LJIILLIIL(false);
                    }
                }
                if (this.fusionFlow == AIGCUgcFusionToolsData.Flow.TO_TOOLS) {
                    str2 = "prop_page_edit";
                } else {
                    str2 = "prop_page";
                }
                updateFusionToolsData();
                InterfaceC1342010kuy interfaceC1342010kuy7 = this.stickerHelper;
                if (interfaceC1342010kuy7 != null) {
                    boolean z3 = this.needCustomKeywords;
                    NewFaceStickerBean newFaceStickerBean5 = this.mCurStickerBean;
                    if (newFaceStickerBean5 == null || (loraUgcPromptLJIILL = C0GY1.LJI(newFaceStickerBean5)) == null) {
                        NewFaceStickerBean newFaceStickerBean6 = this.mCurStickerBean;
                        if (newFaceStickerBean6 != null) {
                            loraUgcPromptLJIILL = C0GY1.LJIILL(newFaceStickerBean6);
                        } else {
                            loraUgcPromptLJIILL = null;
                        }
                    }
                    NewFaceStickerBean newFaceStickerBean7 = this.mCurStickerBean;
                    if (newFaceStickerBean7 != null) {
                        strLJFF = C0GY1.LJFF(newFaceStickerBean7);
                    } else {
                        strLJFF = null;
                    }
                    interfaceC1342010kuy7.LJJ(z3, z3, loraUgcPromptLJIILL, strLJFF, str2, str2);
                }
                InterfaceC1342010kuy interfaceC1342010kuy8 = this.stickerHelper;
                if (interfaceC1342010kuy8 != null) {
                    C693630R2o<AiPortraitModelListResponse> multiPortraitDataList = ((StickerPropDetailState) getState(getViewModel())).getMultiPortraitDataList();
                    if (multiPortraitDataList != null) {
                        aiPortraitModelListResponsePeekContent = multiPortraitDataList.peekContent();
                    }
                    interfaceC1342010kuy8.LJIJI(aiPortraitModelListResponsePeekContent);
                }
                InterfaceC1342010kuy interfaceC1342010kuy9 = this.stickerHelper;
                if (interfaceC1342010kuy9 != null) {
                    ArrayList<NewFaceStickerBean> stickerBeanList3 = getStickerBeanList();
                    if ((((stickerBeanList3 == null || (newFaceStickerBean = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) stickerBeanList3)) == null) && ((currentSelectedSticker = ((StickerPropDetailState) getState(getViewModel())).getCurrentSelectedSticker()) == null || (pairPeekContent = currentSelectedSticker.peekContent()) == null || (newFaceStickerBean = (NewFaceStickerBean) pairPeekContent.getSecond()) == null)) || !C0GY1.LJIIIZ(newFaceStickerBean)) && ((((stickerBeanList = getStickerBeanList()) == null || (newFaceStickerBean2 = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) stickerBeanList)) == null) && ((currentSelectedSticker2 = ((StickerPropDetailState) getState(getViewModel())).getCurrentSelectedSticker()) == null || (pairPeekContent2 = currentSelectedSticker2.peekContent()) == null || (newFaceStickerBean2 = (NewFaceStickerBean) pairPeekContent2.getSecond()) == null)) || !C0GY1.LJIIIZ(newFaceStickerBean2))) {
                        z2 = false;
                    }
                    interfaceC1342010kuy9.LJII(z2);
                }
                InterfaceC1342010kuy interfaceC1342010kuy10 = this.stickerHelper;
                if (interfaceC1342010kuy10 != null) {
                    interfaceC1342010kuy10.LJ(this);
                }
                InterfaceC1342010kuy interfaceC1342010kuy11 = this.stickerHelper;
                if (interfaceC1342010kuy11 != null) {
                    interfaceC1342010kuy11.LIZLLL(this.featuresJson);
                }
                InterfaceC1342010kuy interfaceC1342010kuy12 = this.stickerHelper;
                if (interfaceC1342010kuy12 != null) {
                    String str4 = this.stickerFrom;
                    if (str4 == null) {
                        str4 = "";
                    }
                    interfaceC1342010kuy12.LIZJ(stickerIdList, "prop_page", str4, z, 0, bundle, new InterfaceC1343580kxV() { // from class: X.0kv0
                        @Override // X.InterfaceC1343580kxV
                        public final void onFail() {
                            C1DWT c1dwt = C1DWT.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload sticker: ");
                            sb.append(stickerIdList.get(0));
                            sb.append(" onFail");
                            ToolsLogUtil.e(c1dwt, "StickerPropDetail", StringBuilderCache.release(sb));
                        }

                        @Override // X.InterfaceC1343580kxV
                        public final void LIZ(Effect effect) {
                            Object next;
                            C1DWT c1dwt = C1DWT.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload sticker: ");
                            sb.append(stickerIdList.get(0));
                            sb.append(" onSuccess");
                            ToolsLogUtil.e(c1dwt, "StickerPropDetail", StringBuilderCache.release(sb));
                            if (effect == null) {
                                return;
                            }
                            if (z) {
                                HalfStickerPropDetailFragment halfStickerPropDetailFragment = this;
                                halfStickerPropDetailFragment.preloadEffect = effect;
                                InterfaceC1327150kX0 interfaceC1327150kX0 = halfStickerPropDetailFragment.mWidgetInstaller;
                                Object obj = null;
                                if (interfaceC1327150kX0 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mWidgetInstaller");
                                    interfaceC1327150kX0 = null;
                                }
                                Iterator<T> it = interfaceC1327150kX0.A5().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (next instanceof DefaultStickerRecordWidget) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                if (next instanceof DefaultStickerRecordWidget) {
                                    obj = next;
                                }
                                DefaultStickerRecordWidget defaultStickerRecordWidget = (DefaultStickerRecordWidget) obj;
                                if (defaultStickerRecordWidget != null) {
                                    defaultStickerRecordWidget.LIZLLL();
                                }
                            }
                            this.propProvider = Integer.valueOf(effect.getProvider());
                            this.getMEffectPlatformLoader().load(new AContinuationS300S0200000_12(effect, this, 8));
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, X.0kel, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment] */
    public List<InterfaceC1330760kcp> getFragments(ArrayList<String> arrayList) {
        boolean z;
        String str;
        boolean z2;
        String string;
        String enterFrom;
        int i;
        FragmentActivity activity;
        Context applicationContext;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || ((str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null && str.length() == 0)) {
            List<InterfaceC1330760kcp> mFragments = CollectionsKt__CollectionsKt.emptyList();
            this.mFragments = mFragments;
            Intrinsics.checkNotNullExpressionValue(mFragments, "mFragments");
            return mFragments;
        }
        this.mFragments = new ArrayList(arrayList.size() - 1);
        Iterator<String> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FragmentManager childFragmentManager = getChildFragmentManager();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AbstractDetailHalfFragment.FRAGMENT_TAG);
            sb.append(next);
            ?? FindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
            objectRef.element = FindFragmentByTag;
            if (FindFragmentByTag == 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("detail_aweme_list_type", 15);
                bundle.putString("event_label", "sticker_prop_detail");
                bundle.putString("detail_id", next);
                bundle.putString("detail_aweme_from", this.musicFrom);
                bundle.putString("track_params", this.trackingParams);
                bundle.putString("preset_track_params_for_events", this.presetTrackParamsForEvents);
                Bundle arguments = getArguments();
                if (arguments != null) {
                    string = arguments.getString("tab_name");
                } else {
                    string = null;
                }
                bundle.putString("tab_name", string);
                if (isPropAsTemplateMode()) {
                    bundle.putString("panel_single_btn", ProfileManager.VERSION);
                    String strLIZ = C304200zt.LIZ();
                    if (TextUtils.isEmpty(strLIZ) && ((activity = getActivity()) == null || (applicationContext = activity.getApplicationContext()) == null || (strLIZ = applicationContext.getString(R.string.__res_0x7f111bcc)) == null)) {
                        strLIZ = "";
                    }
                    bundle.putString("prefered_pick_btn_title", strLIZ);
                    bundle.putString("prop_as_template_style", ProfileManager.VERSION);
                } else if (isImageTemplateSticker()) {
                    bundle.putString("prefered_pick_btn_title", (String) ImageAlbumStickerDetailShootName.LIZ.getValue());
                    bundle.putString("prop_as_template_style", "2");
                }
                TrendsDetailMusicCutAB.Config config = TrendsDetailMusicCutAB.LIZ;
                if (TrendsDetailMusicCutAB.LIZIZ(this.awemeId)) {
                    Bundle arguments2 = getArguments();
                    if (arguments2 != null) {
                        i = arguments2.getInt("music_start", 0);
                    } else {
                        i = 0;
                    }
                    bundle.putInt("music_start", i);
                }
                Integer num = this.activityVideoType;
                if (num != null) {
                    bundle.putString("activity_video_type", String.valueOf(num.intValue()));
                }
                String str2 = this.activityExtraJson;
                if (str2 != null) {
                    bundle.putString("activity_extra_json", str2);
                }
                String str3 = this.activityMobJson;
                if (str3 != null) {
                    bundle.putString("activity_mob_json", str3);
                }
                bundle.putString("anchor_title", this.anchorTitle);
                bundle.putString("shoot_way", this.shootWay);
                StickerDetailAwemeListProvider stickerDetailAwemeListProvider = new StickerDetailAwemeListProvider();
                stickerDetailAwemeListProvider.setPropId(next);
                stickerDetailAwemeListProvider.setCreationId(this.creationId);
                stickerDetailAwemeListProvider.setFirstFrameTime(this.firstFrameTime);
                String enterFrom2 = getEnterFrom();
                if (enterFrom2 != null && enterFrom2.length() != 0) {
                    enterFrom = getEnterFrom();
                } else {
                    enterFrom = "prop_page";
                }
                stickerDetailAwemeListProvider.setEnterFrom(enterFrom);
                stickerDetailAwemeListProvider.setStickerFrom(this.stickerFrom);
                stickerDetailAwemeListProvider.setSearchParams(C1338580kpR.LIZLLL(this.mPropSearchParams));
                ?? c1331960kel = new C1331960kel();
                c1331960kel.setArguments(bundle);
                c1331960kel.M = stickerDetailAwemeListProvider;
                c1331960kel.v = this;
                objectRef.element = c1331960kel;
            }
            T t2 = objectRef.element;
            InterfaceC1330760kcp interfaceC1330760kcp = (InterfaceC1330760kcp) t2;
            if (interfaceC1330760kcp != null && (interfaceC1330760kcp instanceof C1331960kel)) {
                DetailAwemeListFragment detailAwemeListFragment = (DetailAwemeListFragment) interfaceC1330760kcp;
                if (this.mCurPos == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                detailAwemeListFragment.D = z2;
                detailAwemeListFragment.E = true;
            }
            this.mFragments.add(t2);
        }
        List<InterfaceC1330760kcp> mFragments2 = this.mFragments;
        Intrinsics.checkNotNullExpressionValue(mFragments2, "mFragments");
        return mFragments2;
    }

    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v70, types: [T, kotlin.Unit] */
    private final void createStickerHelper(String str) {
        String trendsPassThroughJson;
        String strOptString;
        String trendsPassThroughJson2;
        JSONObject jsonObject;
        List<NewFaceStickerBean> list;
        NewFaceStickerBean newFaceStickerBean;
        CommerceSticker commerceSticker;
        String flashId;
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootPreviousPage(this.shootPreviousPage);
        String str2 = this.awemeId;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            builder.lastGroupId(this.awemeId);
        }
        String str3 = this.trackingParams;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            builder.trackingParams(this.trackingParams);
        }
        String str4 = this.presetTrackParamsForEvents;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            builder.presetTrackParamsForEvents(this.presetTrackParamsForEvents);
        }
        if (Intrinsics.areEqual(getEnterFrom(), "prop_card")) {
            builder.shootWay("prop_card_detail");
        }
        String str5 = this.mPropSearchParams;
        if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
            builder.propSearchParams(this.mPropSearchParams);
        }
        Integer num = this.activityVideoType;
        if (num != null) {
            builder.activityVideoType(num.intValue());
        }
        String str6 = this.activityExtraJson;
        if (str6 != null) {
            builder.activityExtraJsonContent(str6);
        }
        if (Intrinsics.areEqual("personal_homepage", getEnterFrom()) || Intrinsics.areEqual("others_homepage", getEnterFrom())) {
            this.activityMobJson = appendParamsToMobJson(this.activityMobJson);
        }
        String str7 = this.activityMobJson;
        if (str7 != null) {
            builder.activityMobContent(str7);
        }
        if (isFromPitaya()) {
            builder.shootPreviousPage(getShootPreviousPage());
        }
        NewFaceStickerListBean newFaceStickerListBean = this.mStickerList;
        if (newFaceStickerListBean != null && (list = newFaceStickerListBean.mStickers) != null && (newFaceStickerBean = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (commerceSticker = newFaceStickerBean.commerceSticker) != null && (flashId = commerceSticker.getFlashId()) != null && flashId.length() > 0) {
            StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
            FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
            flashMobExtraData.setMode(2);
            flashMobExtraData.setFlashMobId(flashId);
            flashMobExtraData.setAutoTitle(Boolean.FALSE);
            stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
            builder.stickerVideoConfig(stickerVideoConfig);
        } else {
            InteractStickerStruct interactStickerStruct = this.flashMobSticker;
            if (interactStickerStruct != null) {
                RecordConfig.Companion.flashMobStickerJoinMode(builder, interactStickerStruct);
            }
        }
        TrendsDetailMusicCutAB.Config config = TrendsDetailMusicCutAB.LIZ;
        if (TrendsDetailMusicCutAB.LIZIZ(this.awemeId)) {
            builder.musicCutStart(this.originalAwemeMusicStart);
        }
        String str8 = this.followMaterialInfo;
        if (str8 != null) {
            builder.followMaterialInfo(str8);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        HashMap map = new HashMap();
        map.put("is_half_screen", Integer.valueOf(C098S.LIZIZ(isHalfScreen().getValue()) ? 1 : 0));
        String str9 = "";
        if (Intrinsics.areEqual("personal_homepage", getEnterFrom()) || Intrinsics.areEqual("others_homepage", getEnterFrom())) {
            String enterFrom = getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            map.put("prop_from_origin_source", enterFrom);
        }
        builder.activityMobContent(FormatExtensionKtKt.toJSONString(map));
        final HashMap map2 = new HashMap();
        FollowShotDetailParam followShotDetailParam = this.followShotDetailParam;
        if (followShotDetailParam != null) {
            trendsPassThroughJson = followShotDetailParam.getTrendsPassThroughJson();
        } else {
            trendsPassThroughJson = null;
        }
        CommonUtilsKt.LIZ(map2, trendsPassThroughJson);
        try {
            String str10 = this.trackingParams;
            if (str10 != null && (jsonObject = JsonUtilKt.toJsonObject(str10)) != null) {
                strOptString = jsonObject.optString("sucai_type");
            } else {
                strOptString = null;
            }
            String strLJII = C1338580kpR.LJII(this.templateType);
            if (strOptString == null) {
                strOptString = "";
            }
            map2.put("trends_page_sucai_type", strOptString);
            map2.put("shoot_enter_method", strLJII);
            FollowShotDetailParam followShotDetailParam2 = this.followShotDetailParam;
            if (followShotDetailParam2 != null) {
                trendsPassThroughJson2 = followShotDetailParam2.getTrendsPassThroughJson();
            } else {
                trendsPassThroughJson2 = null;
            }
            CommonUtilsKt.LIZ(map2, trendsPassThroughJson2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.hal1.hal2", "cstihel", "java/lang/Exception", ProfileManager.VERSION);
        }
        builder.passThroughMobParams(map2);
        if (this.stickerHelper == null) {
            ShareExtService shareExtServiceLJJIJL = ShareExtServiceImpl.LJJIJL();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            InterfaceC1342010kuy interfaceC1342010kuyLIZIZ = shareExtServiceLJJIJL.LIZIZ(fragmentActivityRequireActivity, getPropAnchorType(), null);
            String enterFrom2 = getEnterFrom();
            if (enterFrom2 != null && (!isFromPitaya())) {
                interfaceC1342010kuyLIZIZ.LJIIIIZZ(enterFrom2);
            }
            interfaceC1342010kuyLIZIZ.LJJI(getEnterDetailMethod());
            interfaceC1342010kuyLIZIZ.setCreationId(str);
            interfaceC1342010kuyLIZIZ.LJIIJJI("prop_auto");
            interfaceC1342010kuyLIZIZ.LJIL(builder.build());
            interfaceC1342010kuyLIZIZ.setAweme(AwemeService.LJIJI().getAwemeById(this.awemeId));
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
            this.stickerHelper = interfaceC1342010kuyLIZIZ;
        }
        InterfaceC1342010kuy interfaceC1342010kuy = this.stickerHelper;
        if (interfaceC1342010kuy != null) {
            interfaceC1342010kuy.LJI(this.propReqId);
            interfaceC1342010kuy.LIZIZ(this.newSelectedMethod);
            String shootPreviousPage = getShootPreviousPage();
            if (shootPreviousPage == null) {
                shootPreviousPage = "";
            }
            interfaceC1342010kuy.LJIJJ(shootPreviousPage);
            String str11 = this.templateType;
            if (str11 != null) {
                str9 = str11;
            }
            interfaceC1342010kuy.LJIILL(str9);
            String str12 = this.followMaterialInfo;
            if (str12 != null) {
                interfaceC1342010kuy.LJJIFFI(str12);
            }
            String str13 = this.aigcEffectExtraJson;
            if (str13 != null) {
                interfaceC1342010kuy.LJIJ(str13);
            }
            interfaceC1342010kuy.LJIL(builder.build());
            interfaceC1342010kuy.LJIIIZ(new InterfaceC1343590kxW() { // from class: X.0kuv
                /* JADX WARN: Removed duplicated region for block: B:46:0x00c6 A[PHI: r20
                  0x00c6: PHI (r20v2 java.lang.String) = (r20v0 java.lang.String), (r20v3 java.lang.String) binds: [B:45:0x00c4, B:43:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:74:0x01a0  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x01a6 A[PHI: r5
                  0x01a6: PHI (r5v5 java.lang.String) = (r5v4 java.lang.String), (r5v7 java.lang.String) binds: [B:76:0x01a3, B:64:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.InterfaceC1343590kxW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.ss.android.ugc.effectmanager.effect.model.Effect r46, java.lang.String r47) {
                    /*
                        Method dump skipped, instructions count: 458
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1341980kuv.LIZ(com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String):void");
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r0v50, types: [T, X.0kel, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment] */
    public List<InterfaceC1330760kcp> getFragments(NewFaceStickerListBean newFaceStickerListBean) {
        List<NewFaceStickerBean> list;
        boolean z;
        String string;
        String enterFrom;
        int i;
        FragmentActivity activity;
        Context applicationContext;
        if (newFaceStickerListBean != null && (list = newFaceStickerListBean.mStickers) != null && !list.isEmpty()) {
            this.mFragments = new ArrayList(newFaceStickerListBean.mStickers.size() - 1);
            for (NewFaceStickerBean newFaceStickerBean : newFaceStickerListBean.mStickers) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                FragmentManager childFragmentManager = getChildFragmentManager();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AbstractDetailHalfFragment.FRAGMENT_TAG);
                sb.append(newFaceStickerBean.id);
                ?? FindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
                objectRef.element = FindFragmentByTag;
                if (FindFragmentByTag == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("detail_aweme_list_type", 15);
                    bundle.putString("event_label", "sticker_prop_detail");
                    bundle.putString("detail_id", newFaceStickerBean.id);
                    bundle.putString("detail_aweme_from", this.musicFrom);
                    bundle.putString("track_params", this.trackingParams);
                    bundle.putString("preset_track_params_for_events", this.presetTrackParamsForEvents);
                    Bundle arguments = getArguments();
                    if (arguments != null) {
                        string = arguments.getString("tab_name");
                    } else {
                        string = null;
                    }
                    bundle.putString("tab_name", string);
                    if (isPropAsTemplateMode()) {
                        bundle.putString("panel_single_btn", ProfileManager.VERSION);
                        String strLIZ = C304200zt.LIZ();
                        if (TextUtils.isEmpty(strLIZ) && ((activity = getActivity()) == null || (applicationContext = activity.getApplicationContext()) == null || (strLIZ = applicationContext.getString(R.string.__res_0x7f111bcc)) == null)) {
                            strLIZ = "";
                        }
                        bundle.putString("prefered_pick_btn_title", strLIZ);
                        bundle.putString("prop_as_template_style", ProfileManager.VERSION);
                    } else if (isImageTemplateSticker()) {
                        bundle.putString("prefered_pick_btn_title", (String) ImageAlbumStickerDetailShootName.LIZ.getValue());
                        bundle.putString("prop_as_template_style", "2");
                    }
                    TrendsDetailMusicCutAB.Config config = TrendsDetailMusicCutAB.LIZ;
                    if (TrendsDetailMusicCutAB.LIZIZ(this.awemeId)) {
                        Bundle arguments2 = getArguments();
                        if (arguments2 != null) {
                            i = arguments2.getInt("music_start", 0);
                        } else {
                            i = 0;
                        }
                        bundle.putInt("music_start", i);
                    }
                    Integer num = this.activityVideoType;
                    if (num != null) {
                        bundle.putString("activity_video_type", String.valueOf(num.intValue()));
                    }
                    String str = this.activityExtraJson;
                    if (str != null) {
                        bundle.putString("activity_extra_json", str);
                    }
                    String str2 = this.activityMobJson;
                    if (str2 != null) {
                        bundle.putString("activity_mob_json", str2);
                    }
                    bundle.putString("anchor_title", this.anchorTitle);
                    bundle.putString("shoot_way", this.shootWay);
                    StickerDetailAwemeListProvider stickerDetailAwemeListProvider = new StickerDetailAwemeListProvider();
                    stickerDetailAwemeListProvider.setPropId(newFaceStickerBean.id);
                    stickerDetailAwemeListProvider.setCreationId(this.creationId);
                    stickerDetailAwemeListProvider.setFirstFrameTime(this.firstFrameTime);
                    String enterFrom2 = getEnterFrom();
                    if (enterFrom2 != null && enterFrom2.length() != 0) {
                        enterFrom = getEnterFrom();
                    } else {
                        enterFrom = "prop_page";
                    }
                    stickerDetailAwemeListProvider.setEnterFrom(enterFrom);
                    stickerDetailAwemeListProvider.setStickerFrom(this.stickerFrom);
                    stickerDetailAwemeListProvider.setSearchParams(C1338580kpR.LIZLLL(this.mPropSearchParams));
                    ?? c1331960kel = new C1331960kel();
                    c1331960kel.setArguments(bundle);
                    c1331960kel.M = stickerDetailAwemeListProvider;
                    c1331960kel.v = this;
                    objectRef.element = c1331960kel;
                }
                T t2 = objectRef.element;
                InterfaceC1330760kcp interfaceC1330760kcp = (InterfaceC1330760kcp) t2;
                if (interfaceC1330760kcp != null && (interfaceC1330760kcp instanceof C1331960kel)) {
                    C1331960kel c1331960kel2 = (C1331960kel) interfaceC1330760kcp;
                    if (this.mCurPos == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1331960kel2.D = z;
                    c1331960kel2.E = true;
                    c1331960kel2.V = this.featuresJson;
                }
                this.mFragments.add(t2);
            }
            List<InterfaceC1330760kcp> mFragments = this.mFragments;
            Intrinsics.checkNotNullExpressionValue(mFragments, "mFragments");
            return mFragments;
        }
        List<InterfaceC1330760kcp> mFragments2 = CollectionsKt__CollectionsKt.emptyList();
        this.mFragments = mFragments2;
        Intrinsics.checkNotNullExpressionValue(mFragments2, "mFragments");
        return mFragments2;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public void initArguments(Bundle bundle) {
        AVMusic aVMusic;
        FollowShotDetailParam followShotDetailParam;
        String stringExtra;
        String strLJIIIIZZ;
        InteractStickerStruct flashMobSticker;
        FlashMobInfoStruct flashMobInfoStruct;
        Boolean boolValueOf;
        FlashMobInfoStruct flashMobInfoStruct2;
        String str;
        Intent intent;
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("aweme_id");
        this.awemeId = string;
        this.fromGroupId = bundle.getString("from_group_id", string);
        this.logPb = bundle.getString("extra_log_pb");
        this.musicFrom = bundle.getString("extra_music_from");
        this.stickerFrom = bundle.getString("extra_sticker_from");
        this.isFromAnchor = Intrinsics.areEqual(ProfileManager.VERSION, bundle.getString("from_anchor"));
        this.mStickerIds = bundle.getString("sticker_id");
        Serializable serializable = bundle.getSerializable("sticker_music");
        String authorUid = null;
        if (serializable instanceof AVMusic) {
            aVMusic = (AVMusic) serializable;
        } else {
            aVMusic = null;
        }
        this.avMusic = aVMusic;
        this.musicModel = bundle.getSerializable("music_model");
        Serializable serializable2 = bundle.getSerializable("follow_shot_detail_param");
        if (serializable2 instanceof FollowShotDetailParam) {
            followShotDetailParam = (FollowShotDetailParam) serializable2;
        } else {
            followShotDetailParam = null;
        }
        this.followShotDetailParam = followShotDetailParam;
        this.newSelectedMethod = bundle.getString("new_selected_method");
        this.previousPage = bundle.getString("previous_page");
        this.shootPreviousPage = bundle.getString("shoot_previous_page");
        this.trackingParams = bundle.getString("track_params");
        this.presetTrackParamsForEvents = bundle.getString("preset_track_params_for_events");
        this.directToDetailFeed = bundle.getString("direct_to_detail_feed");
        this.propCreator = bundle.getInt("is_prop_creator", 0);
        this.propCreatorPush = bundle.getString("prop_creator_push");
        this.mStyleInfoExtra = bundle.getString("style_info_extra", null);
        this.mEventType = bundle.getString("previous_page");
        this.customizedPropInfo = bundle.getString("extra_customized_prop");
        this.isAICreationSticker = bundle.getBoolean("extra_is_ai_creation_sticker", false);
        this.isTextToImage = bundle.getBoolean("extra_is_text_to_image", false);
        this.isImageTemplateSticker = bundle.getBoolean("extra_is_image_template_sticker", false);
        this.isNote = bundle.getInt("extra_is_note", 0);
        this.activityVideoType = Integer.valueOf(bundle.getInt("activity_video_type"));
        this.activityExtraJson = bundle.getString("activity_extra_json");
        this.activityMobJson = bundle.getString("activity_mob_json");
        this.coinBottomDesc = bundle.getString("desc_text");
        this.mPropSearchParams = bundle.getString("prop_search_params", null);
        setEnterFrom(bundle.getString("enter_from", null));
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("shoot_enter_prop_detail_method");
        } else {
            stringExtra = null;
        }
        this.enterDetailMethod = stringExtra;
        this.previousPropId = bundle.getString("previous_prop_id");
        this.originalPropId = bundle.getString("original_prop_id");
        if (isImageTemplateSticker()) {
            strLJIIIIZZ = "template_page";
        } else {
            strLJIIIIZZ = C1338580kpR.LJIIIIZZ(getEnterFrom(), null);
        }
        this.shootWay = strLJIIIIZZ;
        String str2 = "";
        this.dynamicRecordSchema = bundle.getString("dynamic_record_schema", "");
        this.templateType = bundle.getString("template_type", "");
        this.propReqId = bundle.getString("extra_prop_req_id", "");
        String string2 = bundle.getString("from_anchor_prop_id", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.fromAnchorPropId = string2;
        this.enterTimestamp = bundle.getLong("enter_timestamp", System.currentTimeMillis());
        this.originalAwemeMusicStart = bundle.getInt("music_start", 0);
        this.effectSocialData = bundle.getString("extra_effect_social_data", null);
        this.followMaterialInfo = bundle.getString("follow_material_info", null);
        this.aigcEffectExtraJson = bundle.getString("effect_extra", null);
        String string3 = bundle.getString("anchor_title", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.anchorTitle = string3;
        this.featuresJson = bundle.getString("extra_features_json");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("extra_stickers");
        this.extraStickerIdList = stringArrayList;
        StringBuilder sb = new StringBuilder();
        if (stringArrayList != null && !stringArrayList.isEmpty()) {
            this.mFirstStickerId = stringArrayList.get(0);
            Iterator<String> it = stringArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(next);
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        String string4 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        if (StringsKt__StringsJVMKt.endsWith$default(string4, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            String string5 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            String strSubstring = string5.substring(0, sb.toString().length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.mStickerPropIdConnectStr = strSubstring;
        }
        if (Intrinsics.areEqual(ProfileManager.VERSION, bundle.getString("from_anchor"))) {
            str2 = "click_anchor";
        }
        setEnterMethod(str2);
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.awemeId);
        if (awemeById != null) {
            flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(awemeById);
        } else {
            flashMobSticker = null;
        }
        this.flashMobSticker = flashMobSticker;
        if (flashMobSticker != null && (flashMobInfoStruct2 = flashMobSticker.flashMobInfo) != null) {
            if (awemeById != null) {
                str = awemeById.flashMobSpeakId;
            } else {
                str = null;
            }
            flashMobInfoStruct2.setSpeakId(str);
        }
        InteractStickerStruct interactStickerStruct = this.flashMobSticker;
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null) {
            if (awemeById != null) {
                boolValueOf = Boolean.valueOf(awemeById.isUseMusic);
            } else {
                boolValueOf = null;
            }
            flashMobInfoStruct.setIsUseMusic(boolValueOf);
        }
        if (this.flashMobSticker == null && C1337920koN.LIZ()) {
            if (awemeById != null) {
                this.flashMobSticker = C1338050koa.LIZ(awemeById);
                authorUid = awemeById.getAuthorUid();
            }
        } else if (awemeById != null) {
            authorUid = awemeById.getAuthorUid();
        }
        this.authorId = authorUid;
        this.mHasRecordHideAnim = false;
        getViewModel().a = this.followShotDetailParam;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, X.InterfaceC1323930kRo
    public void onScroll(int i, int i2) {
        super.onScroll(i, i2);
        C10XR c10xr = getWelfareBubbleHelper().LIZ;
        if (c10xr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
        }
    }

    @Override // X.InterfaceC433050Grk
    public void onCollectStickerFailed(NewFaceStickerBean stickerBean, ExceptionResult result) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
        Intrinsics.checkNotNullParameter(result, "result");
        if (getActivity() == null) {
            return;
        }
        getViewModel().bl1(stickerBean);
        EventBus.getDefault().post(new C1332060kev(stickerBean));
        int errorCode = result.getErrorCode();
        if ((errorCode != 2002 && errorCode != 2004) || (activity = getActivity()) == null) {
            return;
        }
        DuxToast.showText(activity, R.string.__res_0x7f112c91);
    }

    private final void startRecordInternal(Context context, C1281390jLC c1281390jLC) {
        String trendsPassThroughJson;
        String strLIZIZ;
        NewFaceStickerBean newFaceStickerBean;
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.plugin.tools_plugin"}, c1281390jLC);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("shoot_enter_prop_detail_method", getEnterDetailMethod()));
        FollowShotDetailParam followShotDetailParam = this.followShotDetailParam;
        if (followShotDetailParam != null) {
            trendsPassThroughJson = followShotDetailParam.getTrendsPassThroughJson();
        } else {
            trendsPassThroughJson = null;
        }
        CommonUtilsKt.LIZ(mapHashMapOf, trendsPassThroughJson);
        String str = this.aigcEffectExtraJson;
        if (str != null) {
            mapHashMapOf.put("effect_extra", str);
        }
        IAICreationService iAICreationServiceAiCreationService = getExternalService().aiCreationService();
        ArrayList<NewFaceStickerBean> stickerBeanList = getStickerBeanList();
        if (stickerBeanList == null || (newFaceStickerBean = stickerBeanList.get(0)) == null || (strLIZIZ = C0GY1.LIZIZ(newFaceStickerBean)) == null) {
            strLIZIZ = "";
        }
        String defaultLoraGenerationType = iAICreationServiceAiCreationService.getDefaultLoraGenerationType(strLIZIZ);
        if (defaultLoraGenerationType != null) {
            mapHashMapOf.put("lora_ai_ugc_type", defaultLoraGenerationType);
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(context);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.execute(new ALambdaS501S0200000_28(this, (HalfStickerPropDetailFragment) mapHashMapOf, (HashMap<String, String>) 74)).onFailure(new ALambdaS888S0100000_4(context, 711));
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String str;
        NewFaceStickerBean stickerEntranceInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        installWidgets();
        initViews(view);
        registerOnPreDrawListener(view);
        super.onViewCreated(view, bundle);
        getMStatusView().setBuilder(createStatusViewBuilder());
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.awemeId);
        NewFaceStickerBean stickerEntranceInfo2 = null;
        if (NetworkUtils.isNetworkAvailable(getActivity()) && ((Boolean) PropDetailPageRecordBtnShowOpt.LIZ.getValue()).booleanValue() && awemeById != null && awemeById.getStickerEntranceInfo() != null && (awemeById == null || (stickerEntranceInfo = awemeById.getStickerEntranceInfo()) == null || !C0GY1.LJII(stickerEntranceInfo))) {
            NewFaceStickerBean stickerEntranceInfo3 = awemeById.getStickerEntranceInfo();
            this.mCurStickerBean = stickerEntranceInfo3;
            if (stickerEntranceInfo3 != null) {
                stickerEntranceInfo3.userCount = -1;
            }
            this.currentSticker.setValue(stickerEntranceInfo3);
            getMStatusView().reset(true);
        }
        ((ScrollableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scroll_layout)).setCanScrollUp(false);
        createLite();
        C1333020kgT c1333020kgT = new C1333020kgT(getMEffectPlatformLoader());
        this.mPresenter = c1333020kgT;
        c1333020kgT.a = this.stickerFrom;
        c1333020kgT.c = this.mFirstStickerId;
        C1333020kgT c1333020kgT2 = this.mPresenter;
        if (c1333020kgT2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1333020kgT2 = null;
        }
        c1333020kgT2.getClass();
        C1333020kgT c1333020kgT3 = this.mPresenter;
        if (c1333020kgT3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1333020kgT3 = null;
        }
        c1333020kgT3.LJJ(this);
        ViewGroup.LayoutParams layoutParams = getMStatusView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = UnitUtils.dp2px(90.0d);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            isShowGoldIconAndText(view);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        registerOnClickListener(view);
        refresh();
        if (awemeById != null) {
            stickerEntranceInfo2 = awemeById.getStickerEntranceInfo();
        }
        requestVideoFeatures(stickerEntranceInfo2);
        tryDirectJump();
        preloadIfNeeded(view);
        isHalfScreen().observe(getViewLifecycleOwner(), new C1315604yd(new ALambdaS912S0100000_28(this, 376)));
        if (this.isImageTemplateSticker) {
            str = "click_photo_template_anchor";
        } else {
            str = "click_prop_publish";
        }
        C1339010kq8.LJIIJ(str, getEnterFrom());
        prepareForAILoraUgc();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.firstFrameTime = System.currentTimeMillis();
        if (isExpandable()) {
            C1338580kpR.LJ().start("prop_page", "onCreate_start");
        }
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (isExpandable()) {
            C1338580kpR.LJ().step("prop_page", "onCreate_end");
        }
        return viewOnCreateView;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    private final void startAlbumInternal(Context context, String str, boolean z, String str2, String str3, String str4) {
        Music music;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.awemeId);
        if (awemeById != null) {
            music = awemeById.getMusic();
        } else {
            music = null;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(context);
        asyncServiceAsyncSpi.execute(new ALambdaS1S3310000_9(awemeById, this, z, str2, str3, str4, music, 1));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
