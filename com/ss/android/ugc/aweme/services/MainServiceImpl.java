package com.ss.android.ugc.aweme.services;

import X.AbstractC1270880j4F;
import X.AbstractC2236041CWx;
import X.AbstractC675602db;
import X.AbstractC922680a0d;
import X.C01FG;
import X.C029F;
import X.C029G;
import X.C0LKR;
import X.C0M1D;
import X.C1094780eUD;
import X.C1109640esB;
import X.C1110070ess;
import X.C1123030fDm;
import X.C1144030fle;
import X.C11FS;
import X.C1223860hqP;
import X.C1257160ii7;
import X.C1259950imc;
import X.C1280830jKI;
import X.C1301950jsM;
import X.C1492960oqR;
import X.C1494520osx;
import X.C14VX;
import X.C1506490pCG;
import X.C1554290qRM;
import X.C1555120qSh;
import X.C1558280qXn;
import X.C1671190tTu;
import X.C16EX;
import X.C18MY;
import X.C19283410Pl;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C19858712gA;
import X.C19859312gG;
import X.C19WL;
import X.C1B2O;
import X.C1BBK;
import X.C1BGJ;
import X.C1BQH;
import X.C1BQP;
import X.C1BUK;
import X.C1CXX;
import X.C1CXY;
import X.C1CXZ;
import X.C1F6L;
import X.C1IMO;
import X.C20234413zf;
import X.C20234513zg;
import X.C20786416Fn;
import X.C21596819Xf;
import X.C2205791BEo;
import X.C2236081CXb;
import X.C2249061Cth;
import X.C337610D5g;
import X.C404960FnX;
import X.C455790HnK;
import X.C523301u8;
import X.C620150ODy;
import X.C638202Uf;
import X.C802802y7;
import X.C809930VjA;
import X.C812400Vn9;
import X.C818660VxF;
import X.C818670VxG;
import X.C818910Vxe;
import X.C876010YIa;
import X.C923160a1P;
import X.C930890aDs;
import X.C937470aOU;
import X.C937670aOo;
import X.C960530azg;
import X.C997103oM;
import X.InterfaceC1057950dWo;
import X.InterfaceC1555200qSp;
import X.InterfaceC2209291BSa;
import X.InterfaceC942810aX6;
import X.RunnableC455770HnI;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeWithContextInterface;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ug.attribution.AttributionDefaultImpl;
import com.bytedance.android.ug.attribution.AttributionService;
import com.bytedance.android.ug.legacy.material.MaterialSchemaLauncher;
import com.bytedance.android.ug.legacy.materiallanding.UndertakeNewUser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.antiburn.MiuiAntiBurnDelegate;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.tabhost.AwemeFragmentTabHost;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.Obey;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.AbsNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.api.TtlType;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.MiuiAntiBurnInvalidateOpt;
import com.ss.android.ugc.aweme.ab.MiuiAntiBurnInvalidateOptV2;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.router.RouterOpenService;
import com.ss.android.ugc.aweme.app.router.RouterOpenServiceDefaultImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.base.component.EventActivityComponent;
import com.ss.android.ugc.aweme.bullet.bridge.jsdownload.JSDownloadMethodsRegistry;
import com.ss.android.ugc.aweme.bullet.business.ShareBusiness;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.module.DefaultBridges;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2ReplaceRecommendTabNitaViewExp;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallOpenService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.experiment.CommonStackTraceExp;
import com.ss.android.ugc.aweme.experiment.DegradeViewInflateAB;
import com.ss.android.ugc.aweme.experiment.HpLazyLoadLaunchDrawableExp;
import com.ss.android.ugc.aweme.experiment.NPreCreateAB;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.NitaStartupPreloadOpt;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.feed.ui.VideoPlayActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.WsMessageServiceImpl;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.globalgray.MAGrayComponent;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.homepage.tab.ab.BottomTabNitaViewOptAB;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService;
import com.ss.android.ugc.aweme.hotsearch.RankingLiveListActivity;
import com.ss.android.ugc.aweme.hubble.api.ab.NitaPreloadOpt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.PushType;
import com.ss.android.ugc.aweme.im.sdk.service.PublishImShare;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IMGuideToMayaServiceImpl;
import com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.CJPayInitTask;
import com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.LocationInitializer;
import com.ss.android.ugc.aweme.login.PushLoginActivity;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.KevaCleanAB;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.main.MainActivityPreloadTask;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import com.ss.android.ugc.aweme.miniapp.MiniAppRouter;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileSlideUserViewPreloadExp;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.qmi.QmiIdleOptV1;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.experiment.SearchLongBarOptExperiment;
import com.ss.android.ugc.aweme.search.hubble.util.UgBehaviorPostbackHelper;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.AbTestManager;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeServiceImpl;
import com.ss.android.ugc.aweme.splash.SplashActivity;
import com.ss.android.ugc.aweme.statistic.StatisticLoggerIniterKt;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.publish.ToolsPublishServiceImpl;
import com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthDialog;
import com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class MainServiceImpl implements IMainService {
    public static MainServiceImpl createNewServiceImplInstanceForSPI() {
        return new MainServiceImpl();
    }

    public static /* synthetic */ void lambda$addDyliteHomePageNitaView$7() {
    }

    public static /* synthetic */ void lambda$addHubbleHomePageNitaView$4() {
    }

    public static /* synthetic */ void lambda$addJingxuanPageNitaView$1() {
    }

    public static /* synthetic */ void lambda$addMallHomePageNitaView$10() {
    }

    public static /* synthetic */ void lambda$onPrivacyDialogShow$30() {
    }

    public static /* synthetic */ void lambda$preCreateDyliteHomePageNitaView$16() {
    }

    public static /* synthetic */ void lambda$preCreateHubbleHomePageNitaView$13() {
    }

    public static /* synthetic */ void lambda$preCreateMallHomePageNitaView$19() {
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String AdsConstants_TOAST() {
        return "toast";
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String CommerceUrlMegaDataUtils_RIFLE_MEGA_OBJECT() {
        return "rifle_mega_object";
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean LivePushHelper_enterFeedLiveShareRoom(Context context, String str, String str2) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String PushLoginActivity_DELAY_PAUSE_MAIN() {
        return "should_pause_main";
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String PushLoginActivity_NEXT_STEP() {
        return "next_step";
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String PushLoginActivity_NEXT_STEPS() {
        return "next_steps";
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_anim_business_slide_left_to_right_slow() {
        return R.anim.business_slide_left_to_right_slow;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_anim_business_slide_right_to_left_medium() {
        return R.anim.business_slide_right_to_left_medium;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_anim_business_slide_right_to_left_slow() {
        return R.anim.business_slide_right_to_left_slow;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_anim_legacy_slide_left_to_right_medium() {
        return R.anim.__res_0x7f0101d7;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_anim_legacy_slide_right_to_left_quick() {
        return R.anim.__res_0x7f0101d9;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_cancel() {
        return R.string.__res_0x7f110cca;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_confirm() {
        return R.string.__res_0x7f111e60;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_error_unknown() {
        return R.string.__res_0x7f112c3b;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_forbin_live_when_avcall_float_window() {
        return R.string.__res_0x7f1132d9;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_forbin_live_when_feedshare_float_window() {
        return R.string.__res_0x7f1132da;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_network_unavailable() {
        return R.string.network_unavailable;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_push_multiple_accounts2() {
        return R.string.__res_0x7f117285;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_replace_music_request_fail() {
        return R.string.__res_0x7f1175ee;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_string_target_user_error_tip() {
        return R.string.__res_0x7f1187c6;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int R_style_alert_dialog_theme() {
        return R.style.__res_0x7f1205e6;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String RankingLiveListActivity_PARAMS_RANK_VIEW_TYPE() {
        return "rank_view_type";
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String TileServiceConstants_BUNDLE_FROM_TILE_SERVICE() {
        return "from_tile_service";
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int getAppThemeBackgroundResID() {
        return R.color.BGPrimary;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int getAppThemeResID() {
        return R.style.AppTheme;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int getFeedAnchorMicroGameLayout() {
        return R.layout.__res_0x7f0d252f;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isShowPublishDialog(Aweme aweme, CanShowPopupWindow canShowPopupWindow, AbsActivity absActivity, C16EX c16ex) {
        return (aweme == null || canShowPopupWindow == null || absActivity == null || c16ex == null) ? false : true;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean liveNoticeStickerCanBeSubscribe() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void openGuestMode() {
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void preloadLiveAwesomeSplashJson() {
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Class<?> PushLoginActivity_class() {
        return PushLoginActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Class<?> RankingLiveListActivity_class() {
        return RankingLiveListActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Class getMainActivityClass() {
        return MainActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Class<?> getSplashActivityClass() {
        return SplashActivity.class;
    }

    public static /* synthetic */ void lambda$addJingxuanPageNitaView$0() {
        MLVideoChannelImpl.LJJIL().preloadNitaView();
    }

    public static /* synthetic */ void lambda$preloadView$23() {
        C1BUK.LIZIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String MainActivity_class_getName() {
        return MainActivity.class.getName();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String SplashActivity_class_getName() {
        return SplashActivity.class.getName();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public BaseComponent<ViewModel> getMAGrayComponent() {
        return new MAGrayComponent();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public LegoTask getMainActivityPreloadTask() {
        return new MainActivityPreloadTask();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public LegoTask getMainGroupPreloadTask() {
        return new MainActivityPreloadTask.MAGroupPreloadTask();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public IInterceptor getMiniAppInterceptor() {
        return new MiniAppRouter();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String getSessionId() {
        return C818660VxF.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void initECBullet() {
        ECBulletInitializer.INSTANCE.init();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void initStatisticLogger() {
        StatisticLoggerIniterKt.LIZ(ApplicationHolder.getApplication());
    }

    private void addDyliteHomePageNitaView() {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CX7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$addDyliteHomePageNitaView$8((CallScope) obj);
            }
        });
    }

    private void addHubbleHomePageNitaView() {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CX4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$addHubbleHomePageNitaView$5((CallScope) obj);
            }
        });
    }

    private void addJingxuanPageNitaView() {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CX6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$addJingxuanPageNitaView$2((CallScope) obj);
            }
        });
    }

    private void addMallHomePageNitaView() {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CX0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$addMallHomePageNitaView$11((CallScope) obj);
            }
        });
    }

    public static void lambda$onPrivacyDialogShow$29() throws Throwable {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("feed_total", true);
        c1259950imc.LJIILIIL();
        C1259950imc.LJJIIZI = true;
    }

    public static /* synthetic */ Boolean lambda$preCreateTopView$25() {
        LegouExperimentServiceDefault.LJIJJ().LJIIZILJ();
        return Boolean.FALSE;
    }

    public static /* synthetic */ void lambda$preCreateTopView$28() {
        Nita nita = Nita.INSTANCE;
        nita.LJIILJJIL("HomeTopTabContainerNitaView");
        nita.LJIILJJIL("HomeTopTabNitaView");
    }

    public static /* synthetic */ void lambda$preloadView$21() {
        Nita.INSTANCE.LJIILIIL(1, "HomeBottomTabContainerNitaView");
    }

    public static /* synthetic */ void lambda$preloadView$22() {
        Nita.INSTANCE.LJIILIIL(1, "HomeBottomTabNitaView");
    }

    private void preCreateDyliteHomePageNitaView() {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CWz
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$preCreateDyliteHomePageNitaView$17((CallScope) obj);
            }
        });
    }

    private void preCreateHubbleHomePageNitaView() {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CX5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$preCreateHubbleHomePageNitaView$14((CallScope) obj);
            }
        });
    }

    private void preCreateMallHomePageNitaView() {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CX1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$preCreateMallHomePageNitaView$20((CallScope) obj);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean AwemeAppData_isNotNull() {
        if (AbstractC1270880j4F.LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int QRCodeScanPresenter_UCODE_RADIX() {
        return QrCodeScanImpl.LJIIL().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean checkUMADialogCondition() {
        UserMaterialAuthManager.LIZ.getClass();
        return UserMaterialAuthManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isContainsKeyWithLruEntries() {
        return AbTestManager.getInstance().isContainsKeyWithLruEntries();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isReplaceAwemeCache() {
        return AbTestManager.getInstance().isReplaceAwemeCache();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void onPrivacyDialogShow() {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CX2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$onPrivacyDialogShow$31((CallScope) obj);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void requestPermission() {
        EventBusWrapper.postSticky(new C1671190tTu(null));
    }

    public static Boolean lambda$preCreateTopView$24() {
        boolean z = true;
        if (((C960530azg) NitaPreloadOpt.LIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void closeGuestMode() {
        List<Function0<Unit>> list = C1257160ii7.LIZ;
        EventBusWrapper.post(new Object() { // from class: X.1BTf
        });
        HashMap<String, ArrayList<AbstractC675602db>> map = Obey.LIZ;
        Obey.LIZIZ(C1094780eUD.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public IInterceptor getRouterOpenServiceInterceptor() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(RouterOpenService.class, false);
        if (serviceFromMap != null) {
            return (IInterceptor) serviceFromMap;
        }
        return RouterOpenServiceDefaultImpl.LIZ();
    }

    public static /* synthetic */ void lambda$addDyliteHomePageNitaView$6() {
        AbsGlobalNitaView iconFrameNitaView;
        AbsGlobalNitaView videoCountPendantNitaView;
        IHomePageOptService iHomePageOptService = C1144030fle.LIZJ;
        if (iHomePageOptService.isOpenOptPendant() && (videoCountPendantNitaView = PendantConfigImpl.LIZ().getVideoCountPendantNitaView()) != null) {
            Nita.INSTANCE.addNitaView(videoCountPendantNitaView);
        }
        if (iHomePageOptService.isOpenOptLuckyBag() && (iconFrameNitaView = iHomePageOptService.getIconFrameNitaView()) != null) {
            Nita.INSTANCE.addNitaView(iconFrameNitaView);
        }
    }

    public static void lambda$addMallHomePageNitaView$9() {
        IECMallOpenService iECMallOpenServiceLIZ = ECMallOpenService.LIZ();
        if (iECMallOpenServiceLIZ != null) {
            List<C802802y7> listLIZIZ = iECMallOpenServiceLIZ.LIZIZ();
            for (int i = 0; i < listLIZIZ.size(); i++) {
                Nita nita = Nita.INSTANCE;
                listLIZIZ.get(i).getClass();
                nita.addNitaView(null);
            }
        }
    }

    public static /* synthetic */ void lambda$preCreateDyliteHomePageNitaView$15() {
        IHomePageOptService iHomePageOptService = C1144030fle.LIZJ;
        if (iHomePageOptService.isOpenOptPendant()) {
            String videoCountPendantNitaViewTag = PendantConfigImpl.LIZ().getVideoCountPendantNitaViewTag();
            if (!TextUtils.isEmpty(videoCountPendantNitaViewTag)) {
                Nita.INSTANCE.LJIILJJIL(videoCountPendantNitaViewTag);
            }
        }
        if (iHomePageOptService.isOpenOptLuckyBag()) {
            String iconFrameNitaViewTag = iHomePageOptService.getIconFrameNitaViewTag();
            if (!TextUtils.isEmpty(iconFrameNitaViewTag)) {
                Nita.INSTANCE.LJIILJJIL(iconFrameNitaViewTag);
            }
        }
    }

    public static void lambda$preCreateMallHomePageNitaView$18() {
        IECMallOpenService iECMallOpenServiceLIZ = ECMallOpenService.LIZ();
        if (iECMallOpenServiceLIZ != null) {
            List<C802802y7> listLIZIZ = iECMallOpenServiceLIZ.LIZIZ();
            for (int i = 0; i < listLIZIZ.size(); i++) {
                C802802y7 c802802y7 = listLIZIZ.get(i);
                Nita nita = Nita.INSTANCE;
                c802802y7.getClass();
                nita.LJIILIIL(0, null);
            }
        }
    }

    public static void preCreateTopView() {
        if (!((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CX3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainServiceImpl.lambda$preCreateTopView$27((CallScope) obj);
            }
        })).booleanValue()) {
            Nita nita = Nita.INSTANCE;
            nita.LJIILIIL(1, "MainFragmentNitaView");
            nita.LJIILIIL(1, "FeedFragmentNitaView");
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIIJJI(new Runnable() { // from class: X.1CXH
                @Override // java.lang.Runnable
                public final void run() {
                    MainServiceImpl.lambda$preCreateTopView$28();
                }
            }, "top_tab");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public List<Class<? extends IDLXBridgeMethod>> provideIDLMethods() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1492960oqR.class);
        arrayList.add(C1494520osx.class);
        arrayList.add(C1123030fDm.class);
        arrayList.add(C1223860hqP.class);
        arrayList.add(C18MY.class);
        arrayList.add(C1555120qSh.class);
        return arrayList;
    }

    public static void lambda$addHubbleHomePageNitaView$3() {
        if (((C960530azg) NitaPreloadOpt.LIZ.getValue()).LIZIZ() == 1) {
            IC2CardService.LIZ.getClass();
            List<C2205791BEo> listLJFF = IC2CardService.Companion.LIZ().LJFF();
            for (int i = 0; i < listLJFF.size(); i++) {
                Nita.INSTANCE.addNitaView(listLJFF.get(i).LIZ);
            }
        }
        if (((C960530azg) NitaPreloadOpt.LIZ.getValue()).LIZJ() == 1) {
            List<C01FG> listLIZIZ = C1BBK.LIZ().LIZIZ();
            for (int i2 = 0; i2 < listLIZIZ.size(); i2++) {
                Nita nita = Nita.INSTANCE;
                listLIZIZ.get(i2).getClass();
                nita.addNitaView(null);
            }
        }
    }

    public static void lambda$preCreateHubbleHomePageNitaView$12() {
        if (((C960530azg) NitaPreloadOpt.LIZ.getValue()).LIZIZ() == 1) {
            IC2CardService.LIZ.getClass();
            List<C2205791BEo> listLJFF = IC2CardService.Companion.LIZ().LJFF();
            for (int i = 0; i < listLJFF.size(); i++) {
                Nita.INSTANCE.LJIILIIL(listLJFF.get(i).LIZJ, listLJFF.get(i).LIZIZ);
            }
        }
        if (((C960530azg) NitaPreloadOpt.LIZ.getValue()).LIZJ() == 1) {
            List<C01FG> listLIZIZ = C1BBK.LIZ().LIZIZ();
            for (int i2 = 0; i2 < listLIZIZ.size(); i2++) {
                Nita nita = Nita.INSTANCE;
                listLIZIZ.get(i2).getClass();
                listLIZIZ.get(i2).getClass();
                nita.LJIILIIL(0, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void LoginUtils_restartApp(Bundle bundle) {
        C809930VjA.LIZJ(bundle);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isCurrentDetailPage(Activity activity) {
        return activity instanceof DetailActivity;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isMainPage(Context context) {
        return context instanceof MainActivity;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isSplashAdActivity(Activity activity) {
        return activity instanceof InterfaceC942810aX6;
    }

    private JSONObject jsonObjectToJSONObject(JsonObject jsonObject) {
        return FastJSONObject.LIZIZ(jsonObject);
    }

    public static /* synthetic */ Boolean lambda$isCurrentRecommendPage$33(C1B2O c1b2o) {
        return Boolean.valueOf(c1b2o instanceof C20234413zf);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void AwemeAppData_setStartWithoutSplash(boolean z) {
        SplashAdServices.LJFF().setStartWithoutSplash(z);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String CommerceUrlMegaDataUtils_checkHandleMegaDataWithUrl(String str) {
        return C337610D5g.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Object createFetchMethod(ContextProviderFactory contextProviderFactory) {
        return new C1506490pCG(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public C11FS createHomePageCommerceHelper(FragmentActivity fragmentActivity) {
        return new C19WL(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public List<IBridgeMethod> createJSDownloadMethods(ContextProviderFactory contextProviderFactory) {
        return JSDownloadMethodsRegistry.LIZ(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public List<IBridgeMethod> createNonIDLBridges(ContextProviderFactory contextProviderFactory) {
        return DefaultBridges.LIZ(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Object createOpenSchemaMethod(ContextProviderFactory contextProviderFactory) {
        return new C1558280qXn(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public InterfaceC1555200qSp createShareBusiness(IBulletBusiness iBulletBusiness) {
        return new ShareBusiness(iBulletBusiness);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isPhotoTextNotNeedShowDialog(C16EX c16ex) {
        return EventActivityComponent.LIZIZ(c16ex);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void needHandleAfterPrivacy(boolean z) {
        HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJJI();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void notifyRnAndH5(JSONObject jSONObject) {
        C20786416Fn.LJIIIIZZ(jSONObject, null);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void requestFansToolUserFlowInfo(Function1<Boolean, Unit> function1) {
        C1301950jsM.LIZ.requestFansToolUserFlowInfo(function1);
    }

    public static IMainService createIMainServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainService.class, z);
        if (serviceFromMap != null) {
            return (IMainService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    private JSONArray jsonArrayToJSONArray(JsonArray jsonArray) {
        return new JSONArray(jsonArray.toString());
    }

    public static /* synthetic */ Boolean lambda$isCurrentRecommendPage$32(C1B2O c1b2o) {
        return Boolean.valueOf(IMLVideoChannelService.CC.get().LJIJ(c1b2o));
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isFromBarragePlayer(JSONObject jSONObject) {
        C19283410Pl.LIZ.getClass();
        return C19283410Pl.LIZJ(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void removeUserAgreePrivacyCallback(Function0 userAgreePrivacyPolicyListener) {
        List<Function0<Unit>> list = C1257160ii7.LIZ;
        Intrinsics.checkNotNullParameter(userAgreePrivacyPolicyListener, "userAgreePrivacyPolicyListener");
        C1257160ii7.LIZ.remove(userAgreePrivacyPolicyListener);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void requestUserMaterialAuthSetting(Context context) {
        UserMaterialAuthManager.LIZ.getClass();
        UserMaterialAuthManager.LIZJ(context, null);
    }

    private InterfaceC2209291BSa getMainFragment(Activity activity) {
        if (activity instanceof MainActivity) {
            ActivityResultCaller curFragment = ((MainActivity) activity).getCurFragment();
            if (curFragment instanceof InterfaceC2209291BSa) {
                return (InterfaceC2209291BSa) curFragment;
            }
            return null;
        }
        return null;
    }

    public static /* synthetic */ CallResult lambda$addDyliteHomePageNitaView$8(CallScope callScope) {
        callScope.on(2, new Runnable() { // from class: X.1CXD
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$addDyliteHomePageNitaView$6();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.1CXE
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$addDyliteHomePageNitaView$7();
            }
        });
    }

    public static /* synthetic */ CallResult lambda$addHubbleHomePageNitaView$5(CallScope callScope) {
        callScope.on(6, new Runnable() { // from class: X.1CXL
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$addHubbleHomePageNitaView$3();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.1CXR
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$addHubbleHomePageNitaView$4();
            }
        });
    }

    public static /* synthetic */ CallResult lambda$addJingxuanPageNitaView$2(CallScope callScope) {
        callScope.on(4, new Runnable() { // from class: X.1CXN
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$addJingxuanPageNitaView$0();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.1CXP
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$addJingxuanPageNitaView$1();
            }
        });
    }

    public static /* synthetic */ CallResult lambda$addMallHomePageNitaView$11(CallScope callScope) {
        callScope.on(5, new Runnable() { // from class: X.1CXF
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$addMallHomePageNitaView$9();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.1CXG
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$addMallHomePageNitaView$10();
            }
        });
    }

    public static /* synthetic */ CallResult lambda$onPrivacyDialogShow$31(CallScope callScope) {
        callScope.on(6, new Runnable() { // from class: X.1CXK
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                MainServiceImpl.lambda$onPrivacyDialogShow$29();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.1CXM
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$onPrivacyDialogShow$30();
            }
        });
    }

    public static /* synthetic */ CallResult lambda$preCreateDyliteHomePageNitaView$17(CallScope callScope) {
        callScope.on(2, new Runnable() { // from class: X.1CXA
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$preCreateDyliteHomePageNitaView$15();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.1CXB
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$preCreateDyliteHomePageNitaView$16();
            }
        });
    }

    public static /* synthetic */ CallResult lambda$preCreateHubbleHomePageNitaView$14(CallScope callScope) {
        callScope.on(6, new Runnable() { // from class: X.1CX8
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$preCreateHubbleHomePageNitaView$12();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.1CX9
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$preCreateHubbleHomePageNitaView$13();
            }
        });
    }

    public static /* synthetic */ CallResult lambda$preCreateMallHomePageNitaView$20(CallScope callScope) {
        callScope.on(5, new Runnable() { // from class: X.1CXI
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$preCreateMallHomePageNitaView$18();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.1CXJ
            @Override // java.lang.Runnable
            public final void run() {
                MainServiceImpl.lambda$preCreateMallHomePageNitaView$19();
            }
        });
    }

    public static /* synthetic */ CallResult lambda$preCreateTopView$27(CallScope callScope) {
        callScope.on(6, new Function0() { // from class: X.1CXU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainServiceImpl.lambda$preCreateTopView$24();
            }
        });
        callScope.on(5, new Function0() { // from class: X.1CXV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainServiceImpl.lambda$preCreateTopView$25();
            }
        });
        return callScope.onDefault(new Function0() { // from class: X.1CXW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.FALSE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void addUserAgreePrivacyListener(Function0 userAgreePrivacyPolicyListener) {
        List<Function0<Unit>> list = C1257160ii7.LIZ;
        Intrinsics.checkNotNullParameter(userAgreePrivacyPolicyListener, "userAgreePrivacyPolicyListener");
        List<Function0<Unit>> list2 = C1257160ii7.LIZ;
        if (!list2.contains(userAgreePrivacyPolicyListener)) {
            list2.add(userAgreePrivacyPolicyListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public String getStoryEnterFromForMain(Activity activity) {
        if (activity instanceof IMainActivity) {
            if (MainActivityTabServiceImpl.LJI().isUnderMainTab(activity)) {
                return "homepage_hot";
            }
            return "homepage_friends";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isGrootPage(C16EX c16ex) {
        String shootEnterFrom;
        Object obj;
        if (c16ex != null && (obj = c16ex.LIZLLL) != null && (obj instanceof BaseShortVideoContext)) {
            shootEnterFrom = ((BaseShortVideoContext) obj).getEditReportModel().getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        return "groot_page".equals(shootEnterFrom);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isMainPage(String str) {
        if (!MainActivity.class.getName().equals(str) && !TextUtils.equals("com.ss.android.ugc.aweme.splash.SplashActivity", str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Dialog showUMADialog(Context context) {
        UserMaterialAuthDialog.Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        UserMaterialAuthDialog userMaterialAuthDialog = new UserMaterialAuthDialog(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(userMaterialAuthDialog);
        return userMaterialAuthDialog;
    }

    private List<String> mergeKeys(List<String> list) {
        HashSet hashSet = new HashSet();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = it.next().split("\\.");
            if (strArrSplit.length > 0) {
                hashSet.add(strArrSplit[0]);
            }
        }
        return new ArrayList(hashSet);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean canShowAvatarPendant(C16EX c16ex) {
        CreateBaseAwemeResponse createBaseAwemeResponse;
        if (c16ex != null && (createBaseAwemeResponse = c16ex.LJI) != null) {
            if (TextUtils.isEmpty(createBaseAwemeResponse.getActivityH5Url())) {
                if (c16ex.LJI.getPostLottieInfo() != null) {
                    if (c16ex.LJI.getPostLottieInfo().getType() != 1 && c16ex.LJI.getPostLottieInfo().getType() != 2) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int getFeedAnchorRealVisibilityByQModel(Object obj) {
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin;
        if (!(obj instanceof VideoItemParams)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        if (videoItemParams.getAweme() == null || (iMainServiceCreateIMainServicebyMonsterPlugin = createIMainServicebyMonsterPlugin(false)) == null) {
            return 8;
        }
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        if (!iMainServiceCreateIMainServicebyMonsterPlugin.isAnchorShow(aweme, eventType, videoItemParams.getPageType(), AppContextManager.INSTANCE.getApplicationContext())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public AbsActivity getMainActivity(AbsActivity absActivity) {
        for (Activity activity : ActivityStack.getActivityStack()) {
            Class<?> cls = activity.getClass();
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService().getClass();
            if (cls == MainActivity.class) {
                return (AbsActivity) activity;
            }
        }
        return absActivity;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isCurrentFeedPage(Activity activity) {
        if (getMainFragment(activity) != null && (activity instanceof FragmentActivity)) {
            IMFPageAbility.LLZ.getClass();
            Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ((FragmentActivity) activity);
            if ((fragmentLIZ instanceof C20234413zf) || (fragmentLIZ instanceof C20234513zg)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isCurrentRecommendPage(Activity activity) {
        if (getMainFragment(activity) != null && (activity instanceof FragmentActivity)) {
            IMFPageAbility.LLZ.getClass();
            final C1B2O c1b2o = (C1B2O) IMFPageAbility.Companion.LIZ((FragmentActivity) activity);
            return ((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CWy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainServiceImpl.lambda$isCurrentRecommendPage$34(c1b2o, (CallScope) obj);
                }
            })).booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void RankHelper_goToStarRank(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = "";
        if (C876010YIa.LIZ()) {
            if (C876010YIa.LIZIZ == null) {
                C1IMO c1imo = C818910Vxe.LIZ;
                if (c1imo.LJIJI == null) {
                    c1imo.LJIJI = new SharePrefCacheItem<>("is_hot_search_star_billboard_enable", Boolean.FALSE);
                }
                C876010YIa.LIZIZ = c1imo.LJIJI.getCache();
            }
            if (C876010YIa.LIZIZ.booleanValue()) {
                C2249061Cth.LIZLLL();
                C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                String cache = SharePrefCache.inst().getBillboardStarScheme().getCache();
                if (!TextUtils.isEmpty(cache)) {
                    Intrinsics.checkNotNull(cache);
                    C029F c029fLIZ = C029G.LIZ(cache);
                    if (!TextUtils.isEmpty("")) {
                        Intrinsics.checkNotNull("");
                        c029fLIZ.LIZ("star_uid", "");
                    }
                    if (!TextUtils.isEmpty("")) {
                        Intrinsics.checkNotNull("");
                        c029fLIZ.LIZ("sec_star_uid", "");
                    }
                    c029fLIZ.LIZ("from", "");
                    string = c029fLIZ.LIZIZ().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                c2249061Cth.LJIIIZ(string);
                return;
            }
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f118c1a).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Map<String, Object> getSettings(List<String> list) {
        try {
            Map mapLIZLLL = C523301u8.LIZLLL(mergeKeys(list));
            HashMap map = new HashMap();
            for (Map.Entry entry : mapLIZLLL.entrySet()) {
                if (entry.getValue() != null) {
                    if (entry.getValue() instanceof JsonObject) {
                        map.put((String) entry.getKey(), jsonObjectToJSONObject((JsonObject) entry.getValue()));
                    } else if (entry.getValue() instanceof JsonArray) {
                        map.put((String) entry.getKey(), jsonArrayToJSONArray((JsonArray) entry.getValue()));
                    } else {
                        map.put((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            HashMap map2 = new HashMap();
            for (String str : list) {
                Object objRetrieveSettingValue = retrieveSettingValue(str, map);
                if (objRetrieveSettingValue != null) {
                    map2.put(str, objRetrieveSettingValue);
                }
            }
            return map2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.mai20", "gset1", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void kevaCleanFix(Context context) {
        if (!((Boolean) KevaCleanAB.LIZ.getValue()).booleanValue()) {
            CrashlyticsWrapper.log("keva_fix_clean", "ab is disable");
            return;
        }
        if (Build.VERSION.SDK_INT == 30 && (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || !AccountProxyService.userService().isLogin())) {
            CrashlyticsWrapper.log("keva_fix_clean", "need fix: !isUserAgreePrivacyPolicy || !isLogin");
            try {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "keva_clean_flag");
                String path = file.getPath();
                if (!TextUtils.isEmpty(path) && new File(path).exists()) {
                    CrashlyticsWrapper.log("keva_fix_clean", "keva repo is already clean up");
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("config_center_repo", 1).clear();
                C638202Uf.LIZ(file.getPath());
                CrashlyticsWrapper.log("keva_fix_clean", "clean keva repo done");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.kev4", "fix", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException("keva_fix_clean", e);
                return;
            }
        }
        CrashlyticsWrapper.log("keva_fix_clean", "not need fix");
    }

    /* JADX WARN: Type inference failed for: r0v59, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void actionAfterAgreePrivacyPolicy(Context context) {
        AttributionService attributionServiceLIZJ;
        List<Function0<Unit>> list = C1257160ii7.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        StatisticLoggerIniterKt.LIZ(application);
        synchronized (C455790HnK.LIZ) {
            RunnableC455770HnI runnableC455770HnI = C455790HnK.LIZIZ;
            if (runnableC455770HnI != null) {
                runnableC455770HnI.run();
            }
        }
        LocationInitializer.LJ(AppContextManager.INSTANCE.getApplicationContext()).getClass();
        Lego lego = Lego.INSTANCE;
        Lego.TaskTransaction taskTransaction = lego.taskTransaction();
        taskTransaction.addTask((LegoTask) new CJPayInitTask());
        taskTransaction.commit();
        FreeFlowMemberServiceImpl.LJIJI().LJIILL();
        C1257160ii7.LIZ();
        TrackMacUtils trackMacUtils = TrackMacUtils.LIZ;
        TrackMacUtils.LIZIZ();
        SecApiImpl.LIZ().setParams();
        C1109640esB.LIZ.storeLong("KEVA_KEY_IS_NEWLY_INSTALLED", System.currentTimeMillis());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            MaterialSchemaLauncher.LIZ.getClass();
            MaterialSchemaLauncher.LIZIZ(context);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult2 = callScope2.getCallResult();
        UndertakeNewUser.UndertakeNewUserAPI undertakeNewUserAPI = UndertakeNewUser.LIZ;
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = Unit.INSTANCE;
        }
        callScope3.getCallResult();
        Task.delay(2000L).continueWith(new Continuation() { // from class: X.0elG
            @Override // bolts.Continuation
            public final Object then(Task task) {
                UndertakeNewUser.LIZ("start", null);
                return UndertakeNewUser.LIZ.requestNewUser().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(196), 15), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(197), 15));
            }
        });
        ?? r1 = Unit.INSTANCE;
        callResult2.value = r1;
        callScope2.setHasMatched(true);
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = r1;
        }
        callScope2.getCallResult();
        GoldBoosterDowngradeImpl.LIZ().actionAfterAgreePrivacyPolicy();
        C1110070ess c1110070ess = C1110070ess.LIZJ;
        c1110070ess.getClass();
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            c1110070ess.LIZIZ.setValue(Boolean.TRUE);
        } else {
            c1110070ess.LIZIZ.postValue(Boolean.TRUE);
        }
        final Context applicationContext = context.getApplicationContext();
        if ("OPPO".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT <= 28 && NetworkTypeHelper.LIZLLL(applicationContext) == 3 && !KevaSpAopHook.getSharedPreferences(applicationContext, "bd_onekey_special_operate", 0).getBoolean("pure_data_requested", false)) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0H9H
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean b = true;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C0H9G.LIZ(applicationContext, this.b);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.OppoSpecialOperation$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }));
        }
        RelationService.INSTANCE.appArchService().LIZ();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().agreePrivacyPolicy();
        UnderTakeServiceImpl.LIZLLL().LIZIZ();
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LJJIIJ();
        }
        HomepageComplexServiceImpl.LIZ().LJIILL();
        Lego.Transaction transaction = lego.transaction();
        transaction.add(WsMessageServiceImpl.createWsMessageServicebyMonsterPlugin(false).getWebSocketTask());
        transaction.commit();
        Iterator it = Collections.synchronizedList(new ArrayList(C1257160ii7.LIZ)).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        MiraPluginInternalServiceImpl.LJIIL().LJI();
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            iLuckyDogServiceProviderLJIILJJIL.agreePrivacyPolicy();
        }
        IIMGuideToMayaService iIMGuideToMayaServiceLJFF = IMGuideToMayaServiceImpl.LJFF();
        if (iIMGuideToMayaServiceLJFF != null) {
            iIMGuideToMayaServiceLJFF.agreePrivacyPolicy();
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AttributionService.class, false);
        if (serviceFromMap != null) {
            attributionServiceLIZJ = (AttributionService) serviceFromMap;
        } else {
            attributionServiceLIZJ = AttributionDefaultImpl.LIZJ();
        }
        attributionServiceLIZJ.LIZ(context);
        ((Keva) UgBehaviorPostbackHelper.LIZ.getValue()).storeLong("key_active_date", System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean shareToInsIfNeed(CreateBaseAwemeResponse createBaseAwemeResponse, Activity activity) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Dialog showPrivacyPolicyDialog(Activity activity, boolean z) {
        return new PrivacyPolicyDialog(activity, z);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void ChangeBanMusicHelper_new_goChangeBanMusicActivity(Aweme aweme, Activity activity) {
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIJIIJI(aweme, activity, null, null);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void setLastPublishRecord(String str, List<User> list) {
        PublishImShare publishImShare = PublishImShare.LIZ;
        PublishImShare.LIZJ = new C404960FnX(str, list);
    }

    public static /* synthetic */ CallResult lambda$isCurrentRecommendPage$34(final C1B2O c1b2o, CallScope callScope) {
        callScope.on(4, new Function0() { // from class: X.1CXT
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainServiceImpl.lambda$isCurrentRecommendPage$32(c1b2o);
            }
        });
        return callScope.onDefault(new Function0() { // from class: X.1CXS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainServiceImpl.lambda$isCurrentRecommendPage$33(c1b2o);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void requestUserMaterialAuthSetting(Context context, Function1<Boolean, Unit> function1) {
        UserMaterialAuthManager.LIZ.getClass();
        UserMaterialAuthManager.LIZJ(context, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void setPublishDialogShowState(FragmentActivity fragmentActivity, boolean z) {
        if (z) {
            ToolsPublishServiceImpl.LIZIZ().tryShowPublishView(fragmentActivity);
        } else {
            ToolsPublishServiceImpl.LIZIZ().hidePublishView(fragmentActivity);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object retrieveSettingValue(java.lang.String r7, java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "\\."
            java.lang.String[] r5 = r7.split(r0)
            int r0 = r5.length
            r4 = 0
            if (r0 != 0) goto Lb
            return r4
        Lb:
            r3 = 0
        Lc:
            if (r8 == 0) goto L39
            int r0 = r5.length
            if (r3 >= r0) goto L39
            r2 = r5[r3]
            boolean r0 = r8 instanceof java.util.Map
            if (r0 == 0) goto L27
            r1 = r8
            java.util.Map r1 = (java.util.Map) r1
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L27
            java.lang.Object r8 = r1.get(r2)
        L24:
            int r3 = r3 + 1
            goto Lc
        L27:
            boolean r0 = r8 instanceof org.json.JSONObject
            if (r0 == 0) goto L38
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            java.lang.Object r0 = r8.opt(r2)
            if (r0 == 0) goto L38
            java.lang.Object r8 = r8.opt(r2)
            goto L24
        L38:
            return r4
        L39:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.MainServiceImpl.retrieveSettingValue(java.lang.String, java.util.Map):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void jumpStoryPublishJumper(FragmentActivity activity, Object obj) {
        if (obj instanceof TabRouteConfig) {
            TabRouteConfig routeConfig = (TabRouteConfig) obj;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
            C1BQH c1bqhLIZ = C0M1D.LIZ(activity);
            c1bqhLIZ.GW("USER", routeConfig);
            ActivityResultCaller curFragment = c1bqhLIZ.getCurFragment();
            if (curFragment instanceof C1CXY) {
                ((C1CXY) curFragment).LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void requestUserMaterialAuthSetting(Context context, Aweme aweme) {
        UserMaterialAuthManager.LIZ.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (Intrinsics.areEqual((Object) null, aweme.getAid())) {
            UserMaterialAuthManager.LIZJ(context, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void startChat(Context context, User user) {
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && iIMService.canIm()) {
            IExternalConversationService conversationService = iIMService.getConversationService();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZIZ = user.getUid();
            conversationService.LJIILL(context, c0lkr.LIZ(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void CJOpenSchemaMethod_openH5BySchemeFromZLink(Activity activity, String schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
        companion.getInstance().setOpenSchemeWithContextCallback(new TTCJPayOpenSchemeWithContextInterface() { // from class: X.0jWX
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeWithContextInterface
            public final void openScheme(Context context, String str) {
                ILiveHostOuterService iLiveHostOuterServiceLJ;
                Intent intentLJJJLZIJ;
                if (str != null && str.length() != 0 && context != null) {
                    if (context instanceof Activity) {
                        C2249061Cth.LIZLLL();
                        Activity activity2 = (Activity) context;
                        if (!C2249061Cth.LJFF.LJI(activity2, str) && (iLiveHostOuterServiceLJ = LiveHostOuterService.LJ()) != null && (intentLJJJLZIJ = iLiveHostOuterServiceLJ.LJJJLZIJ(context)) != null) {
                            intentLJJJLZIJ.setData(Uri.parse(str));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intentLJJJLZIJ);
                            return;
                        }
                        return;
                    }
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(str);
                }
            }
        });
        TTCJPayUtils companion2 = companion.getInstance();
        companion2.setContext(activity.getApplicationContext());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        companion2.setAid(String.valueOf(appContextManager.getAppId()));
        companion2.setDid(TeaAgent.getServerDeviceId());
        companion2.setLoginToken(C818670VxG.LIZ());
        HashMap map = new HashMap();
        map.put("did", DeviceRegisterManager.getDeviceId());
        map.put("channel", appContextManager.getChannel());
        map.put("iid", DeviceRegisterManager.getInstallId());
        companion2.setRiskInfoParams(map);
        companion2.openH5ByScheme(schema);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    @Override // com.ss.android.ugc.aweme.services.IMainService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldShowFansToolsDialog(X.C16EX r5, com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r4 = this;
            boolean r0 = r6.isMeteor()
            r3 = 0
            if (r0 != 0) goto L4f
            boolean r0 = X.C21629519e6.LJIILLIIL(r6)
            if (r0 != 0) goto L4f
            boolean r0 = com.ss.android.ugc.aweme.base.component.EventActivityComponent.LIZ(r5)
            if (r0 != 0) goto L4f
            boolean r0 = com.ss.android.ugc.aweme.base.component.EventActivityComponent.LIZIZ(r5)
            if (r0 != 0) goto L4f
            if (r5 == 0) goto L50
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LIZ(r6)
            if (r0 != 0) goto L50
            boolean r0 = r1.LJIIJJI(r6)
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r6.getStatus()
            int r0 = r0.getExcludeStatus()
            if (r0 != 0) goto L50
            r2 = 1
        L34:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getCurUser()
            if (r2 == 0) goto L4f
            com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService r0 = X.C1301950jsM.LIZ
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto L4f
            if (r1 == 0) goto L4f
            int r0 = r1.getIsFansToolBasicMode()
            if (r0 != 0) goto L4f
            r3 = 1
        L4f:
            return r3
        L50:
            r2 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.MainServiceImpl.shouldShowFansToolsDialog(X.16EX, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    @Override // com.ss.android.ugc.aweme.services.IMainService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean tryShowShareGuideWindow(final X.C16EX r16, final androidx.fragment.app.FragmentActivity r17) {
        /*
            r15 = this;
            r10 = 0
            r9 = r16
            if (r9 == 0) goto Lf5
            r8 = r17
            if (r8 == 0) goto Lf5
            X.01Z8 r0 = X.C01Z8.LIZIZ     // Catch: com.bytedance.ies.NullValueException -> L12
            com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy r0 = r0.LIZ     // Catch: com.bytedance.ies.NullValueException -> L12
            java.lang.Boolean r0 = r0.getSilentShareConfigurable()     // Catch: com.bytedance.ies.NullValueException -> L12
            goto L20
        L12:
            r4 = move-exception
            java.lang.String r3 = "com/bytedance/ies/NullValueException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sha.avs3"
            java.lang.String r0 = "enasil1shenh1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
        L20:
            boolean r0 = r0.booleanValue()
            r5 = 1
            if (r0 == 0) goto Lf5
            int r0 = X.C19R7.LIZ
            if (r0 != 0) goto Lf5
            com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse r0 = r9.LJI
            com.ss.ugc.aweme.creative.UploadSaveModel r6 = r0.getSaveModel()
            if (r6 == 0) goto Lf5
            com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse r0 = r9.LJI
            com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse r0 = (com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.aweme
            if (r2 == 0) goto Led
            int r0 = r2.getDistributeType()
            if (r0 == r5) goto Led
            java.lang.String r4 = "long"
        L43:
            boolean r0 = com.ss.android.ugc.aweme.base.component.EventActivityComponent.b
            if (r0 != 0) goto L5e
            boolean r0 = r6.isSaveLocal()
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.share.ShareExtService r7 = com.ss.android.ugc.aweme.share.ShareProxyService.extService()
            java.lang.String r3 = r2.getAid()
            java.lang.String r1 = "download"
            boolean r0 = r6.isWaterMark()
            r7.LJIILIIL(r0, r3, r1, r4)
        L5e:
            int r11 = r6.getSaveType()
            java.util.List r0 = com.ss.android.ugc.aweme.refactor.douyin.share.SilentShareChannel.supportChannels(r8)
            java.util.Iterator r3 = r0.iterator()
        L6a:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto Lf3
            java.lang.Object r7 = r3.next()
            com.ss.android.ugc.aweme.refactor.douyin.share.SilentShareChannel r7 = (com.ss.android.ugc.aweme.refactor.douyin.share.SilentShareChannel) r7
            int r0 = r7.getSaveType()
            if (r0 != r11) goto L6a
            com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse r0 = r9.LJI
            com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse r0 = (com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.aweme
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getCover()
            java.util.List r0 = r3.getUrlList()
            java.lang.Object r0 = r0.get(r10)
            java.lang.String r0 = (java.lang.String) r0
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIJJ(r0, r1)
            X.0Wbu r1 = new X.0Wbu
            java.lang.String r0 = r7.getLabel()
            r1.<init>(r8, r0, r3)
            X.1BMX r0 = new X.1BMX
            r0.<init>()
            r1.setOnDismissListener(r0)
            java.lang.String r8 = "share_notice_after_post"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "video_post_page"
            r3.appendParam(r1, r0)
            java.lang.String r1 = "platform"
            java.lang.String r0 = r7.getKey()
            r3.appendParam(r1, r0)
            java.util.Map r9 = r3.builder()
            java.lang.String r10 = "com.ss.android.ugc.aweme.base.component.EventActivityComponent"
            java.lang.String r11 = "com.ss.android.ugc.aweme.base.component.EventActivityComponent"
            java.lang.String r12 = "tryShowShareGuideWindow"
            java.lang.String r13 = "(Lcom/ss/android/ugc/aweme/shortvideo/event/PublishStatus;Landroidx/fragment/app/FragmentActivity;)Z"
            java.lang.String r14 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            if (r2 == 0) goto Leb
            boolean r0 = com.ss.android.ugc.aweme.base.component.EventActivityComponent.b
            if (r0 != 0) goto Leb
            com.ss.android.ugc.aweme.share.ShareExtService r3 = com.ss.android.ugc.aweme.share.ShareProxyService.extService()
            java.lang.String r2 = r2.getAid()
            java.lang.String r1 = r7.getKey()
            boolean r0 = r6.isWaterMark()
            r3.LJIILIIL(r0, r2, r1, r4)
            com.ss.android.ugc.aweme.base.component.EventActivityComponent.b = r5
        Leb:
            r10 = 1
            return r10
        Led:
            java.lang.String r4 = "short"
            if (r2 == 0) goto L5e
            goto L43
        Lf3:
            com.ss.android.ugc.aweme.base.component.EventActivityComponent.b = r5
        Lf5:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.MainServiceImpl.tryShowShareGuideWindow(X.16EX, androidx.fragment.app.FragmentActivity):boolean");
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public int getAnchorType(Context context, Aweme aweme, String str) {
        return C21596819Xf.LIZ(context, aweme, str, 0).a;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Dialog showCouponGotDialogIfAvailable(Activity activity, CreateBaseAwemeResponse createBaseAwemeResponse, Runnable runnable) {
        return EventActivityComponent.LIZJ(activity, createBaseAwemeResponse, runnable);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Intent PreLoginCommandsHandler_handlerPreLoginCommand(Activity activity, Intent intent, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C812400Vn9.LIZ(activity, intent, str);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean showTipsOnSearchIcon(Activity activity, String str, long j) {
        if (getMainFragment(activity) != null) {
            InterfaceC1057950dWo searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility();
            if (searchEntranceAbility != null) {
                searchEntranceAbility.se1();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void adLogGrouponPayClick(Aweme aweme, String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLIZ = C19818012Zb.LIZ(awemeRawAdLIZIZ, "draw_ad", "click");
        c19818112ZcLIZ.LIZLLL("group_buying_button", "refer");
        c19818112ZcLIZ.LIZJ(str, "group_buying_id");
        c19818112ZcLIZ.LIZJ(str2, "group_buying_price");
        c19818112ZcLIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void toPayPoiGrouponOrder(Activity activity, String str, final IMainService.PoiGrouponPayCallback poiGrouponPayCallback) throws JSONException {
        try {
            WeakReference<Context> weakReference = new WeakReference<>(activity);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", new JSONObject(str));
            C19859312gG.LIZ().LIZIZ(weakReference, new C19858712gA(new BaseCommonJavaMethod.IReturn() { // from class: com.ss.android.ugc.aweme.services.MainServiceImpl.1
                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                public void onFailed(int i, String str2) {
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                public void onRawSuccess(JSONObject jSONObject2) {
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                public void onSuccess(Object obj) {
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                public void onSuccess(Object obj, int i, String str2) {
                    IMainService.PoiGrouponPayCallback poiGrouponPayCallback2 = poiGrouponPayCallback;
                    if (poiGrouponPayCallback2 != null) {
                        poiGrouponPayCallback2.onSuccess(i);
                    }
                }
            })).LIZIZ(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.mai20", "tpaypoigro1ord", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void openPayLaterLynxDialog(Context context, String str, final Function1<Integer, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (context != null && str != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("schema", str);
            TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
            companion.setContext(context);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            companion.setAid(String.valueOf(appContextManager.getAppId()));
            companion.setDid(DeviceRegisterManager.getDeviceId());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("channel", appContextManager.getChannel());
            linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
            companion.setRiskInfoParams(linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("sessionid", C1280830jKI.LIZLLL());
            companion.setLoginToken(linkedHashMap2);
            companion.setObserver(new TTCJPayObserver() { // from class: X.0WAB
                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onMonitor(String str2, int i, JSONObject jSONObject2) {
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onPayCallback(TTCJPayResult tTCJPayResult) {
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onWebViewInit(WeakReference<WebView> weakReference) {
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public void onEvent(String str2, Map<String, String> map) {
                    Map<String, String> linkedHashMap3 = map;
                    if (str2 != null) {
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap<>();
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, linkedHashMap3, "com.ss.android.ugc.aweme.util.TTPayUtil", "com.ss.android.ugc.aweme.util.TTPayUtil$openPayLaterLynxDialog$1", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                    }
                }
            });
            companion.pay(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 98, "", "", "", new IH5PayCallback() { // from class: X.0IUH
                @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
                public final void onResult(int i, String str2) {
                    callback.invoke(Integer.valueOf(i));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean addNitaView(FragmentActivity fragmentActivity, int i, int i2) {
        if (NPreCreateAB.LIZ()) {
            if (NPreCreateV2AB.LIZLLL()) {
                Nita.INSTANCE.addNitaView(new C1BGJ() { // from class: X.0jqo
                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final void onAllContextReplaced(View view, Activity activity, int i3) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "MainHomeNitaView";
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return new int[]{R.layout.__res_0x7f0d1533};
                    }
                });
            }
            Nita nita = Nita.INSTANCE;
            nita.addNitaView(new C1BGJ() { // from class: X.1BGK
                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "MainRootFragmentNitaView";
                }

                @Override // X.C1BGJ, com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final NitaViewFactory viewFactory() {
                    return C1BGI.LIZ(C934170aJA.LIZ);
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d1565};
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final void onAllContextReplaced(View view, Activity activity, int i3) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    ((DisLikeAwemeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f8x)).setActivity((Activity) view.getContext());
                }
            });
            C2236081CXb c2236081CXb = C2236081CXb.LIZIZ;
            nita.addNitaView(c2236081CXb.LIZ());
            if (BottomTabNitaViewOptAB.LIZ()) {
                c2236081CXb.LJIIIIZZ();
            } else {
                nita.addNitaView(c2236081CXb.LIZIZ());
            }
            addDyliteHomePageNitaView();
            addHubbleHomePageNitaView();
            addMallHomePageNitaView();
            nita.addNitaView(new C1BGJ() { // from class: X.1BTT
                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final void onAllContextReplaced(View view, Activity activity, int i3) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "MainFragmentPageNitaView";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{C3214016j.LIZ()};
                }
            });
            nita.addNitaView(new C1BGJ() { // from class: X.1BTZ
                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "MainFragmentNitaView";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    if (DegradeViewInflateAB.LIZ()) {
                        return new int[]{R.layout.__res_0x7f0d153d};
                    }
                    return new int[]{R.layout.__res_0x7f0d153d, R.layout.__res_0x7f0d154a};
                }
            });
            nita.addNitaView(new AbsGlobalNitaView() { // from class: X.1BKd
                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d0870};
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int theme() {
                    return R.style.__res_0x7f1200b0;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "FeedFragmentNitaView";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final NitaSchdulerType schdulerType() {
                    return NitaSchdulerType.AT_ONCE;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final NitaViewFactory viewFactory() {
                    final NitaViewFactory nitaViewFactoryLIZ = C1BGI.LIZ(C934170aJA.LIZ);
                    return new NitaViewFactory(nitaViewFactoryLIZ) { // from class: X.1BKe
                        public final NitaViewFactory LIZ;

                        @Override // com.bytedance.nita.view.NitaViewFactory
                        public final String name() {
                            return this.LIZ.name();
                        }

                        {
                            Intrinsics.checkNotNullParameter(nitaViewFactoryLIZ, "factory");
                            this.LIZ = nitaViewFactoryLIZ;
                        }

                        @Override // com.bytedance.nita.view.NitaViewFactory
                        public final View inflate(Context context, ViewGroup parent, int i3) {
                            DraweeView draweeView;
                            GenericDraweeHierarchy genericDraweeHierarchy;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            View viewInflate = this.LIZ.inflate(context, parent, i3);
                            if (!HpLazyLoadLaunchDrawableExp.LIZ() && (draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lvo)) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                                genericDraweeHierarchy.setPlaceholderImage(R.drawable.__res_0x7f08423d, ScalingUtils.ScaleType.CENTER_CROP);
                            }
                            return viewInflate;
                        }
                    };
                }
            });
            nita.addNitaView(new AbsNitaView() { // from class: X.1BKg
                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d0888};
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int theme() {
                    return R.style.__res_0x7f1200b0;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "CommonFeedItemNitaView";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final NitaSchdulerType schdulerType() {
                    return NitaSchdulerType.AT_ONCE;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final TtlType ttlType() {
                    return TtlType.ACTIVITY_DESTORY;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final NitaViewFactory viewFactory() {
                    return C1BGI.LIZ(C934170aJA.LIZ);
                }
            });
            nita.addNitaView(c2236081CXb.LJI());
            nita.addNitaView(c2236081CXb.LJIIJ());
            nita.addNitaView(C14VX.LIZIZ.LIZIZ());
            if (NitaStartupPreloadOpt.LIZ()) {
                nita.addNitaView(new AbsGlobalNitaView() { // from class: X.1BKl
                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return new int[]{R.layout.__res_0x7f0d1ff9};
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int theme() {
                        return R.style.__res_0x7f1200b0;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "main_bottom_dmt_status_nita_view";
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final NitaSchdulerType schdulerType() {
                        return NitaSchdulerType.AT_ONCE;
                    }
                });
            }
            if (FeedC2RecommendServiceImpl.LIZ().c2PreloadContainer()) {
                nita.addNitaView(new C1BGJ() { // from class: X.1BQC
                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return new int[]{R.layout.__res_0x7f0d157b};
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "RecommendTabNitaView";
                    }
                });
            }
            if (C2FeedSwitchPreviewEntry.LIZ() || C2RecommendFeedNewEntryExp.LJII()) {
                nita.addNitaView(new C1BGJ() { // from class: X.1BQB
                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return new int[]{R.layout.__res_0x7f0d157c};
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "PreviewRecommendTabNitaView";
                    }
                });
            }
        }
        if (NPreCreateV2AB.LJFF()) {
            Nita.INSTANCE.addNitaView(new AbsGlobalNitaView() { // from class: X.11AO
                @Override // com.bytedance.nita.api.INitaView
                public final int theme() {
                    return R.style.__res_0x7f1200b0;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "ProfilePageNitaView";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final NitaSchdulerType schdulerType() {
                    return NitaSchdulerType.AT_ONCE;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final NitaViewFactory viewFactory() {
                    return C934170aJA.LIZ;
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    if (!DegradeViewInflateAB.LIZ() && !ProfileSlideUserViewPreloadExp.LIZ()) {
                        return new int[]{R.layout.__res_0x7f0d217e};
                    }
                    return new int[0];
                }
            });
        }
        if (NPreCreateV2AB.LIZ().LIZIZ()) {
            Nita.INSTANCE.addNitaView(new AbsGlobalNitaView() { // from class: X.1BGt
                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d0b17};
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int theme() {
                    return R.style.__res_0x7f1200b0;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "DetailActNitaView";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final NitaSchdulerType schdulerType() {
                    return NitaSchdulerType.AT_ONCE;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final NitaViewFactory viewFactory() {
                    return C934170aJA.LIZ;
                }
            });
        }
        Nita.INSTANCE.addNitaView(new AbsGlobalNitaView() { // from class: X.1BKf
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return R.style.__res_0x7f1200b0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "SearchLongBarNitaView";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                return C934170aJA.LIZ;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{R.layout.__res_0x7f0d116f, R.layout.__res_0x7f0d116e};
            }
        });
        if (((Boolean) QmiIdleOptV1.LIZ.getValue()).booleanValue()) {
            C1F6L.f = false;
        }
        if (((Boolean) MiuiAntiBurnInvalidateOpt.LIZ.getValue()).booleanValue()) {
            MiuiAntiBurnDelegate.e = true;
        }
        if (((Boolean) MiuiAntiBurnInvalidateOptV2.LIZ.getValue()).booleanValue()) {
            MiuiAntiBurnDelegate.f = true;
        }
        addJingxuanPageNitaView();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00e3  */
    @Override // com.ss.android.ugc.aweme.services.IMainService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.Intent AdsUriJumper_getWebContainerIntentForDeeplink(android.content.Context r30, android.net.Uri r31, boolean r32) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.MainServiceImpl.AdsUriJumper_getWebContainerIntentForDeeplink(android.content.Context, android.net.Uri, boolean):android.content.Intent");
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void showShareDialogAfterPublish(int i, Aweme aweme, Bundle bundle, Function1<Integer, Unit> function1) {
        PublishImShare publishImShare = PublishImShare.LIZ;
        PublishImShare.LIZJ(i, aweme, bundle, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void changeBanMusic(Aweme aweme, Activity activity, boolean z, String str) {
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIJIIJI(aweme, activity, Boolean.valueOf(z), str);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isAnchorShow(Aweme aweme, String str, int i, Context context) {
        return C21596819Xf.LIZIZ(aweme, str, C21596819Xf.LIZ(context, aweme, str, i), QUIModuleBusinessScene.FEED);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean isShowSchoolAnchor(Aweme aweme, String str, int i, Context context) {
        if (C21596819Xf.LIZ(context, aweme, str, i).a == 32) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean shouldShowIMShareDialog(AbsActivity absActivity, C16EX c16ex, Aweme aweme, boolean z) {
        if (!aweme.isMeteor()) {
            EventActivityComponent.LIZ(c16ex);
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void startBulletActivity(Context context, String str, String str2, Bundle bundle) {
        BulletService.createIBulletServicebyMonsterPlugin(false).open(context, str, str2, bundle);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void TTCJPayUtils_openH5(Context context, Map<String, String> map, String str, String str2) {
        String strLIZ = C818660VxF.LIZ();
        HashMap map2 = new HashMap();
        map2.put("sessionid", strLIZ);
        TTCJPayUtils tTCJPayUtils = TTCJPayUtils.getInstance();
        tTCJPayUtils.setContext(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getAppId());
        sb.append("");
        tTCJPayUtils.setAid(StringBuilderCache.release(sb));
        tTCJPayUtils.setDid(AppLog.getServerDeviceId());
        tTCJPayUtils.setRiskInfoParams(map);
        tTCJPayUtils.setLoginToken(map2);
        tTCJPayUtils.openH5(str, str2, "0", null);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public boolean preloadView(FragmentActivity fragmentActivity, int i, int i2, Context context) {
        if (CommonStackTraceExp.getEnable()) {
            AwemeFragmentTabHost.a = true;
        }
        if (NPreCreateAB.LIZ()) {
            if (NPreCreateV2AB.LIZLLL()) {
                Nita.INSTANCE.LJIILIIL(1, "MainHomeNitaView");
            }
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIIJJI(new Runnable() { // from class: X.1CXC
                @Override // java.lang.Runnable
                public final void run() {
                    MainServiceImpl.lambda$preloadView$21();
                }
            }, "bottom_tab");
            if (BottomTabNitaViewOptAB.LIZ()) {
                try {
                    ViewConfiguration.get(AppContextManager.INSTANCE.getApplicationContext());
                    ILegouExperimentService iLegouExperimentServiceLJIJJ = LegouExperimentServiceDefault.LJIJJ();
                    if (iLegouExperimentServiceLJIJJ != null) {
                        iLegouExperimentServiceLJIJJ.LJIILIIL();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.mai20", "prev", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "pre create ViewConfiguration error");
                }
                C2236081CXb.LIZIZ.LJ();
            } else if (BootHomeStyleService.Companion.LIZ().LJIIJJI(new Runnable() { // from class: X.1CXO
                @Override // java.lang.Runnable
                public final void run() {
                    MainServiceImpl.lambda$preloadView$22();
                }
            }, "bottom_tab")) {
                LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.1CXQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainServiceImpl.lambda$preloadView$23();
                    }
                });
            }
            preCreateDyliteHomePageNitaView();
            preCreateHubbleHomePageNitaView();
            Nita nita = Nita.INSTANCE;
            nita.LJIILIIL(1, "MainFragmentPageNitaView");
            preCreateMallHomePageNitaView();
            preCreateTopView();
            nita.LJIILJJIL("TopCornerEntranceNitaView");
            if (NitaStartupPreloadOpt.LIZ()) {
                nita.LJIILJJIL("main_bottom_dmt_status_nita_view");
            }
            if (((Boolean) C2ReplaceRecommendTabNitaViewExp.LIZ.getValue()).booleanValue() && (C2FeedSwitchPreviewEntry.LIZ() || C2RecommendFeedNewEntryExp.LJII())) {
                nita.LJIILJJIL("PreviewRecommendTabNitaView");
            } else if (FeedC2RecommendServiceImpl.LIZ().c2PreloadContainer()) {
                nita.LJIILJJIL("RecommendTabNitaView");
            }
            com.ss.android.ugc.aweme.awemepaas_adapt.douyin.DefaultMainFlavorService.LJIILIIL().preloadNitaView();
        }
        if (NPreCreateV2AB.LJFF()) {
            Nita.INSTANCE.LJIILIIL(1, "ProfilePageNitaView");
        }
        if (((Boolean) SearchLongBarOptExperiment.LIZ.getValue()).booleanValue()) {
            Nita.INSTANCE.LJIILJJIL("SearchLongBarNitaView");
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void openAdWebUrl(Context context, String str, String str2, boolean z, Map<String, String> map) {
        IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
        C1554290qRM c1554290qRM = new C1554290qRM();
        c1554290qRM.LIZ = context;
        c1554290qRM.LJIIIZ = str;
        c1554290qRM.LIZIZ = str2;
        c1554290qRM.LIZJ = z;
        c1554290qRM.LIZLLL = map;
        iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void adLogGrouponPaySuccess(Aweme aweme, String str, String str2, String str3, String str4) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLIZ = C19818012Zb.LIZ(awemeRawAdLIZIZ, "landing_page", "convert");
        c19818112ZcLIZ.LIZLLL("group_buying", "event_type");
        c19818112ZcLIZ.LIZJ(str3, "group_buying_id");
        c19818112ZcLIZ.LIZJ(str4, "group_buying_price");
        c19818112ZcLIZ.LIZJ(str, "order_id");
        c19818112ZcLIZ.LIZJ(str2, "timestamp");
        c19818112ZcLIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Intent UrlHandleManager_handleUrl(Context context, Uri uri, boolean z, boolean z2, PushType pushType) {
        C1CXZ c1cxz = C1CXX.LIZ;
        c1cxz.getClass();
        String host = uri.getHost();
        Iterator it = ((ArrayList) c1cxz.LIZ).iterator();
        while (it.hasNext()) {
            AbstractC2236041CWx abstractC2236041CWx = (AbstractC2236041CWx) it.next();
            if (TextUtils.equals(host, abstractC2236041CWx.LIZJ())) {
                abstractC2236041CWx.LIZ = uri;
                uri.getHost();
                abstractC2236041CWx.LIZIZ = uri.getPath();
                abstractC2236041CWx.LIZJ = z2;
                abstractC2236041CWx.LIZLLL = pushType;
                Intent intentLIZIZ = abstractC2236041CWx.LIZIZ(context);
                C1BQP.LJIIJ(intentLIZIZ, uri, "UrlHandleManager_");
                return intentLIZIZ;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public Intent UrlHandleManager_handleUrl(Activity activity, Uri uri, boolean z, boolean z2, PushType pushType) {
        C1CXZ c1cxz = C1CXX.LIZ;
        c1cxz.getClass();
        String host = uri.getHost();
        Iterator it = ((ArrayList) c1cxz.LIZ).iterator();
        while (it.hasNext()) {
            AbstractC2236041CWx abstractC2236041CWx = (AbstractC2236041CWx) it.next();
            if (TextUtils.equals(host, abstractC2236041CWx.LIZJ())) {
                abstractC2236041CWx.LIZ = uri;
                uri.getHost();
                abstractC2236041CWx.LIZIZ = uri.getPath();
                abstractC2236041CWx.LIZJ = z2;
                abstractC2236041CWx.LIZLLL = pushType;
                Intent intentLIZ = abstractC2236041CWx.LIZ(activity);
                C1BQP.LJIIJ(intentLIZ, uri, "UrlHandleManager_");
                return intentLIZ;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void startVideoPlayActivity(Context context, String playAddrString, String coverImageString, boolean z, String videoId, String md5, String str, String str2, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playAddrString, "playAddrString");
        Intrinsics.checkNotNullParameter(coverImageString, "coverImageString");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intent intent = new Intent(context, (Class<?>) VideoPlayActivity.class);
        intent.putExtra("play_addr_string", playAddrString);
        intent.putExtra("cover_image_string", coverImageString);
        intent.putExtra("loop", z);
        intent.putExtra("video_id", videoId);
        intent.putExtra("video_md5", md5);
        intent.putExtra("enter_from", str);
        intent.putExtra("video_type", str2);
        intent.putExtra("progress", f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainService
    public void LivePushHelper_new_startLive(Context context, String str, String str2, long j, String str3, String str4, String str5, final String str6, final String str7, String str8, boolean z, String str9, Bundle bundle) {
        final C937670aOo c937670aOo = new C937670aOo(context);
        c937670aOo.LIZLLL = str;
        c937670aOo.LIZJ = str2;
        c937670aOo.LJ = j;
        c937670aOo.LJI = str3;
        c937670aOo.LJII = str5;
        c937670aOo.LJIIIZ = str9;
        c937670aOo.LJIIJ = bundle;
        try {
            c937670aOo.LJIIIIZZ = Integer.parseInt(str4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.liv691", "separ", "java/lang/Exception", ProfileManager.VERSION);
        }
        final Long lValueOf = Long.valueOf(j);
        c937670aOo.LIZIZ = str8;
        c937670aOo.LIZ = z;
        if (z) {
            C930890aDs.LJIILL(String.valueOf(c937670aOo.LJ), str6);
        }
        LiveOuterService.LLLLLLIL().LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        C923160a1P c923160a1P = new C923160a1P(c937670aOo.LJFF, -3L);
        c923160a1P.LIZIZ.LJ = c937670aOo.LIZ();
        String strLIZIZ = c937670aOo.LIZIZ();
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJFF = strLIZIZ;
        abstractC922680a0d.LJIILLIIL = true;
        Bundle bundle2 = c937670aOo.LJIIJ;
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c923160a1P.LIZIZ.LJII = bundle2;
        c937470aOU.LIZJ(c923160a1P);
        LiveOuterService.LLLLLLIL().getLive().queryRoomId(str6, str7).subscribe(new Consumer<Long>() { // from class: X.0aOm
            @Override // io.reactivex.functions.Consumer
            public final void accept(Long l) {
                boolean z2;
                String str10;
                Long lValueOf2 = l;
                if ((lValueOf2 instanceof Long) && lValueOf2.longValue() != 0) {
                    z2 = false;
                } else {
                    lValueOf2 = Long.valueOf(c937670aOo.LJ);
                    z2 = true;
                }
                User user = new User();
                user.setUid(str6);
                user.setSecUid(str7);
                user.roomId = lValueOf2.longValue();
                if (z2) {
                    str10 = "live_finish";
                } else {
                    str10 = "live_on";
                }
                if (c937670aOo.LIZ) {
                    String uid = user.getUid();
                    long j2 = user.roomId;
                    if (j2 <= 0) {
                        j2 = c937670aOo.LJ;
                    }
                    C930890aDs.LJIILJJIL(j2, uid, str10);
                }
                C937670aOo c937670aOo2 = c937670aOo;
                String str11 = str6;
                long jLongValue = lValueOf2.longValue();
                if (!TextUtils.equals(c937670aOo2.LIZLLL, "webview") && !TextUtils.isEmpty("jsbridge")) {
                    C930890aDs.LJIILIIL(AppContextManager.INSTANCE.getApplicationContext(), 1, str11, jLongValue, C930890aDs.LIZIZ("push", "push", null));
                }
                if (!TextUtils.isEmpty(c937670aOo2.LIZJ)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", c937670aOo2.LIZJ);
                    eventMapBuilderNewBuilder.appendParam("anchor_id", str11);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("live_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.LivePushHelper", "com.ss.android.ugc.aweme.app.LivePushHelper", "mob", "(Ljava/lang/String;Ljava/lang/String;J)V", "0");
                }
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU2 = C620150ODy.LIZ;
                C923160a1P c923160a1P2 = new C923160a1P(c937670aOo.LJFF, user);
                C937670aOo c937670aOo3 = c937670aOo;
                c923160a1P2.LIZIZ.LIZLLL = c937670aOo3.LIZIZ;
                c923160a1P2.LIZIZ.LJ = c937670aOo3.LIZ();
                String strLIZIZ2 = c937670aOo.LIZIZ();
                AbstractC922680a0d abstractC922680a0d2 = c923160a1P2.LIZIZ;
                abstractC922680a0d2.LJFF = strLIZIZ2;
                C937670aOo c937670aOo4 = c937670aOo;
                abstractC922680a0d2.LJIILLIIL = true;
                abstractC922680a0d2.LJIIL = c937670aOo4.LJI;
                Bundle bundle3 = new Bundle();
                Bundle bundle4 = c937670aOo.LJIIJ;
                if (bundle4 != null) {
                    bundle3.putAll(bundle4);
                }
                C937670aOo c937670aOo5 = c937670aOo;
                if (c937670aOo5.LIZ) {
                    if (!TextUtils.isEmpty(c937670aOo5.LJIIIZ)) {
                        bundle3.putString("push_type", c937670aOo.LJIIIZ);
                    }
                    bundle3.putString("livesdk_live_push_status", str10);
                    bundle3.putString("from_push_room_id", lValueOf.toString());
                }
                c923160a1P2.LIZIZ.LJII = bundle3;
                c937470aOU2.LIZJ(c923160a1P2);
            }
        }, new Consumer<Throwable>() { // from class: X.0aOn
            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                if (c937670aOo.LIZ) {
                    C930890aDs.LJIILJJIL(0L, str6, "live_query_api_error");
                }
                User user = new User();
                user.setUid(str6);
                user.setSecUid(str7);
                user.roomId = c937670aOo.LJ;
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU2 = C620150ODy.LIZ;
                Bundle bundle3 = new Bundle();
                if (c937670aOo.LIZ) {
                    bundle3.putString("livesdk_live_push_status", "live_query_api_error");
                }
                Bundle bundle4 = c937670aOo.LJIIJ;
                if (bundle4 != null) {
                    bundle3.putAll(bundle4);
                }
                C923160a1P c923160a1P2 = new C923160a1P(c937670aOo.LJFF, user);
                C937670aOo c937670aOo2 = c937670aOo;
                c923160a1P2.LIZIZ.LIZLLL = c937670aOo2.LIZIZ;
                c923160a1P2.LIZIZ.LJ = c937670aOo2.LIZ();
                String strLIZIZ2 = c937670aOo.LIZIZ();
                AbstractC922680a0d abstractC922680a0d2 = c923160a1P2.LIZIZ;
                abstractC922680a0d2.LJFF = strLIZIZ2;
                abstractC922680a0d2.LJIIL = c937670aOo.LJI;
                abstractC922680a0d2.LJII = bundle3;
                c937470aOU2.LIZJ(c923160a1P2);
            }
        });
    }
}
