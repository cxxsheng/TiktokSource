package kotlin.jvm.internal;

import O.O;
import X.AbstractC1128570fMi;
import X.AbstractC1506330pC0;
import X.C02IC;
import X.C032B;
import X.C0LZ6;
import X.C1033403uD;
import X.C1099440ebj;
import X.C1102220egD;
import X.C1102690egy;
import X.C1104580ek1;
import X.C1104590ek2;
import X.C1104680ekB;
import X.C1104740ekH;
import X.C1104860ekT;
import X.C1104870ekU;
import X.C1104920ekZ;
import X.C1104930eka;
import X.C1104940ekb;
import X.C1104950ekc;
import X.C1104960ekd;
import X.C1104970eke;
import X.C1105020ekj;
import X.C1105090ekq;
import X.C1105140ekv;
import X.C1105170eky;
import X.C1107600eot;
import X.C1107940epR;
import X.C1108820eqr;
import X.C1110100esv;
import X.C1115450f1Y;
import X.C1117620f53;
import X.C1117810f5M;
import X.C1121690fBc;
import X.C1121820fBp;
import X.C1125700fI5;
import X.C1125720fI7;
import X.C1126590fJW;
import X.C1126810fJs;
import X.C1127440fKt;
import X.C1127460fKv;
import X.C1127470fKw;
import X.C1127740fLN;
import X.C1128360fMN;
import X.C1128930fNI;
import X.C1128980fNN;
import X.C1129840fOl;
import X.C1132310fSk;
import X.C1132630fTG;
import X.C1132830fTa;
import X.C1132990fTq;
import X.C1133560fUl;
import X.C1133640fUt;
import X.C1133660fUv;
import X.C1133740fV3;
import X.C1133750fV4;
import X.C1135420fXl;
import X.C1136680fZn;
import X.C1136690fZo;
import X.C1137170faa;
import X.C1137290fam;
import X.C1138310fcQ;
import X.C1139240fdv;
import X.C1139270fdy;
import X.C1139710feg;
import X.C1141870fiA;
import X.C1143150fkE;
import X.C1143160fkF;
import X.C1143210fkK;
import X.C1143510fko;
import X.C1143520fkp;
import X.C1143800flH;
import X.C1143870flO;
import X.C1145550fo6;
import X.C1155870g4k;
import X.C1156450g5g;
import X.C1156510g5m;
import X.C1156530g5o;
import X.C1160410gC4;
import X.C1166630gM6;
import X.C1166650gM8;
import X.C1529350pn8;
import X.C1FQA;
import X.C20441514ry;
import X.C2226908hE;
import X.C2325391FtW;
import X.C2338508zE;
import X.C608402It;
import X.C765610Tts;
import X.C817760Vvn;
import X.C818870Vxa;
import X.C824140WEn;
import X.C856600XcF;
import X.C943390aY2;
import X.C962840b3P;
import X.C963110b3q;
import X.C970070bF4;
import X.InterfaceC1101290eei;
import X.InterfaceC1112780exF;
import X.InterfaceC1121460fBF;
import X.InterfaceC1125360fHX;
import X.InterfaceC1126520fJP;
import X.InterfaceC1128610fMm;
import X.InterfaceC1129060fNV;
import X.InterfaceC1131670fRi;
import X.InterfaceC1132230fSc;
import X.InterfaceC1132510fT4;
import X.InterfaceC1141740fhx;
import X.InterfaceC1141750fhy;
import X.InterfaceC1161120gDD;
import X.InterfaceC518780KGb;
import X.ViewOnClickListenerC1143500fkn;
import Y.ACallableS412S0100000_25;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager;
import com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action;
import com.bytedance.android.ug.expore.widget.popview.BackRecordPopViewTrigger;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility;
import com.bytedance.android.ug.legacy.material.model.MaterialSchemaConfigManager;
import com.bytedance.android.ug.legacy.materiallanding.UndertakeNewUser;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.creativex.recorder.beauty.RecordBeautyLogicComponent;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.AwpScene;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.NovelSdkBaseAwp;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.WidgetUIModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.TaskDataModel;
import com.bytedance.ug.sdk.luckycat.api.depend.Dependency;
import com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxService;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.IUgService;
import com.bytedance.ug.sdk.service.UgServiceListener;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.example.ug.explore.api.experiment.CoinWidgetRefreshOptExp;
import com.example.ug.explore.api.widget.guide.init.InitWidgetSDKUtils;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.user.dto.UserInfo;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import com.ss.android.ttve.vealgorithm.VESmartCutAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VESmartCutParam;
import com.ss.android.ttve.vealgorithm.params.VESmartCutResult;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.launch.ProcessBindCoreManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.module.DefaultBridges;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.dylite_assistant.DyTriggerGuideType;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager;
import com.ss.android.ugc.aweme.goldbooster.entrance.IconFrame;
import com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager;
import com.ss.android.ugc.aweme.goldbooster.timertask.WatchTimeTask;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconDataBuilder;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieDataBuilder;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsDataBuilder;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialog;
import com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialogStyle1;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.playlet.model.PlayletDesktopListResponse;
import com.ss.android.ugc.aweme.playlet.model.PlayletDesktopSeries;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager;
import com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetData;
import com.ss.android.ugc.aweme.requestcombine.model.ActivitySettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantApi;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.bean.QuitRecordPageParams;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.f2.KproActivityResponse;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.task.UnLoginAwardTask;
import com.ss.android.ugc.aweme.task.commontask.videotask.setting.VideoTaskSystemNewCache;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.request.RefreshTaskApi;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardServiceImpl;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger;
import com.ss.android.ugc.campaign.coin.incentive.x.UGColdStartApiManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.task.CoinShareTaskResponse;
import com.ss.android.ugc.campaign.coin.task.digg.CoinCollectFriendDiggTaskConnector;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import com.ss.android.ugc.pendant.PendantTipsType;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.core.manager.FloatLayerScheduler;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.feed.EnhanceVideoData;
import com.ss.android.ugc.pendant_base.playlet_tab.PlayletTabCountDownManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class AFLambdaS383S0000000_25 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(652);
    public final int $t;

    public static AFLambdaS383S0000000_25 get$arr$(int i) {
        AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = (AFLambdaS383S0000000_25) arr$.get(i);
        if (aFLambdaS383S0000000_25 != null) {
            return aFLambdaS383S0000000_25;
        }
        arr$.compareAndSet(i, null, new AFLambdaS383S0000000_25(i));
        return (AFLambdaS383S0000000_25) arr$.get(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return aFLambdaS383S0000000_25.invoke$0((Throwable) obj);
    }

    public static final Object invoke$3(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return obj;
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
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            case 348:
                return invoke$348(this, obj);
            case 349:
                return invoke$349(this, obj);
            case 350:
                return invoke$350(this, obj);
            case 351:
                return invoke$351(this, obj);
            case 352:
                return invoke$352(this, obj);
            case 353:
                return invoke$353(this, obj);
            case 354:
                return invoke$354(this, obj);
            case 355:
                return invoke$355(this, obj);
            case 356:
                return invoke$356(this, obj);
            case 357:
                return invoke$357(this, obj);
            case 358:
                return invoke$358(this, obj);
            case 359:
                return invoke$359(this, obj);
            case 360:
                return invoke$360(this, obj);
            case 361:
                return invoke$361(this, obj);
            case 362:
                return invoke$362(this, obj);
            case 363:
                return invoke$363(this, obj);
            case 364:
                return invoke$364(this, obj);
            case 365:
                return invoke$365(this, obj);
            case 366:
                return invoke$366(this, obj);
            case 367:
                return invoke$367(this, obj);
            case 368:
                return invoke$368(this, obj);
            case 369:
                return invoke$369(this, obj);
            case 370:
                return invoke$370(this, obj);
            case 371:
                return invoke$371(this, obj);
            case 372:
                return invoke$372(this, obj);
            case 373:
                return invoke$373(this, obj);
            case 374:
                return invoke$374(this, obj);
            case 375:
                return invoke$375(this, obj);
            case 376:
                return invoke$376(this, obj);
            case 377:
                return invoke$377(this, obj);
            case 378:
                return invoke$378(this, obj);
            case 379:
                return invoke$379(this, obj);
            case 380:
                return invoke$380(this, obj);
            case 381:
                return invoke$381(this, obj);
            case 382:
                return invoke$382(this, obj);
            case 383:
                return invoke$383(this, obj);
            case 384:
                return invoke$384(this, obj);
            case 385:
                return invoke$385(this, obj);
            case 386:
                return invoke$386(this, obj);
            case 387:
                return invoke$387(this, obj);
            case 388:
                return invoke$388(this, obj);
            case 389:
                return invoke$389(this, obj);
            case 390:
                return invoke$390(this, obj);
            case 391:
                return invoke$391(this, obj);
            case 392:
                return invoke$392(this, obj);
            case 393:
                return invoke$393(this, obj);
            case 394:
                return invoke$394(this, obj);
            case 395:
                return invoke$395(this, obj);
            case 396:
                return invoke$396(this, obj);
            case 397:
                return invoke$397(this, obj);
            case 398:
                return invoke$398(this, obj);
            case 399:
                return invoke$399(this, obj);
            case 400:
                return invoke$400(this, obj);
            case 401:
                return invoke$401(this, obj);
            case 402:
                return invoke$402(this, obj);
            case 403:
                return invoke$403(this, obj);
            case 404:
                return invoke$404(this, obj);
            case 405:
                return invoke$405(this, obj);
            case 406:
                return invoke$406(this, obj);
            case 407:
                return invoke$407(this, obj);
            case 408:
                return invoke$408(this, obj);
            case 409:
                return invoke$409(this, obj);
            case 410:
                return invoke$410(this, obj);
            case 411:
                return invoke$411(this, obj);
            case 412:
                return invoke$412(this, obj);
            case 413:
                return invoke$413(this, obj);
            case 414:
                return invoke$414(this, obj);
            case 415:
                return invoke$415(this, obj);
            case 416:
                return invoke$416(this, obj);
            case 417:
                return invoke$417(this, obj);
            case 418:
                return invoke$418(this, obj);
            case 419:
                return invoke$419(this, obj);
            case 420:
                return invoke$420(this, obj);
            case 421:
                return invoke$421(this, obj);
            case 422:
                return invoke$422(this, obj);
            case 423:
                return invoke$423(this, obj);
            case 424:
                return invoke$424(this, obj);
            case 425:
                return invoke$425(this, obj);
            case 426:
                return invoke$426(this, obj);
            case 427:
                return invoke$427(this, obj);
            case 428:
                return invoke$428(this, obj);
            case 429:
                return invoke$429(this, obj);
            case 430:
                return invoke$430(this, obj);
            case 431:
                return invoke$431(this, obj);
            case 432:
                return invoke$432(this, obj);
            case 433:
                return invoke$433(this, obj);
            case 434:
                return invoke$434(this, obj);
            case 435:
                return invoke$435(this, obj);
            case 436:
                return invoke$436(this, obj);
            case 437:
                return invoke$437(this, obj);
            case 438:
                return invoke$438(this, obj);
            case 439:
                return invoke$439(this, obj);
            case 440:
                return invoke$440(this, obj);
            case 441:
                return invoke$441(this, obj);
            case 442:
                return invoke$442(this, obj);
            case 443:
                return invoke$443(this, obj);
            case 444:
                return invoke$444(this, obj);
            case 445:
                return invoke$445(this, obj);
            case 446:
                return invoke$446(this, obj);
            case 447:
                return invoke$447(this, obj);
            case 448:
                return invoke$448(this, obj);
            case 449:
                return invoke$449(this, obj);
            case 450:
                return invoke$450(this, obj);
            case 451:
                return invoke$451(this, obj);
            case 452:
                return invoke$452(this, obj);
            case 453:
                return invoke$453(this, obj);
            case 454:
                return invoke$454(this, obj);
            case 455:
                return invoke$455(this, obj);
            case 456:
                return invoke$456(this, obj);
            case 457:
                return invoke$457(this, obj);
            case 458:
                return invoke$458(this, obj);
            case 459:
                return invoke$459(this, obj);
            case 460:
                return invoke$460(this, obj);
            case 461:
                return invoke$461(this, obj);
            case 462:
                return invoke$462(this, obj);
            case 463:
                return invoke$463(this, obj);
            case 464:
                return invoke$464(this, obj);
            case 465:
                return invoke$465(this, obj);
            case 466:
                return invoke$466(this, obj);
            case 467:
                return invoke$467(this, obj);
            case 468:
                return invoke$468(this, obj);
            case 469:
                return invoke$469(this, obj);
            case 470:
                return invoke$470(this, obj);
            case 471:
                return invoke$471(this, obj);
            case 472:
                return invoke$472(this, obj);
            case 473:
                return invoke$473(this, obj);
            case 474:
                return invoke$474(this, obj);
            case 475:
                return invoke$475(this, obj);
            case 476:
                return invoke$476(this, obj);
            case 477:
                return invoke$477(this, obj);
            case 478:
                return invoke$478(this, obj);
            case 479:
                return invoke$479(this, obj);
            case 480:
                return invoke$480(this, obj);
            case 481:
                return invoke$481(this, obj);
            case 482:
                return invoke$482(this, obj);
            case 483:
                return invoke$483(this, obj);
            case 484:
                return invoke$484(this, obj);
            case 485:
                return invoke$485(this, obj);
            case 486:
                return invoke$486(this, obj);
            case 487:
                return invoke$487(this, obj);
            case 488:
                return invoke$488(this, obj);
            case 489:
                return invoke$489(this, obj);
            case 490:
                return invoke$490(this, obj);
            case 491:
                return invoke$491(this, obj);
            case 492:
                return invoke$492(this, obj);
            case 493:
                return invoke$493(this, obj);
            case 494:
                return invoke$494(this, obj);
            case 495:
                return invoke$495(this, obj);
            case 496:
                return invoke$496(this, obj);
            case 497:
                return invoke$497(this, obj);
            case 498:
                return invoke$498(this, obj);
            case 499:
                return invoke$499(this, obj);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this, obj);
            case 501:
                return invoke$501(this, obj);
            case 502:
                return invoke$502(this, obj);
            case 503:
                return invoke$503(this, obj);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this, obj);
            case 505:
                return invoke$505(this, obj);
            case 506:
                return invoke$506(this, obj);
            case 507:
                return invoke$507(this, obj);
            case 508:
                return invoke$508(this, obj);
            case 509:
                return invoke$509(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this, obj);
            case 512:
                return invoke$512(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this, obj);
            case 515:
                return invoke$515(this, obj);
            case 516:
                return invoke$516(this, obj);
            case 517:
                return invoke$517(this, obj);
            case 518:
                return invoke$518(this, obj);
            case 519:
                return invoke$519(this, obj);
            case 520:
                return invoke$520(this, obj);
            case 521:
                return invoke$521(this, obj);
            case 522:
                return invoke$522(this, obj);
            case 523:
                return invoke$523(this, obj);
            case 524:
                return invoke$524(this, obj);
            case 525:
                return invoke$525(this, obj);
            case 526:
                return invoke$526(this, obj);
            case 527:
                return invoke$527(this, obj);
            case 528:
                return invoke$528(this, obj);
            case 529:
                return invoke$529(this, obj);
            case 530:
                return invoke$530(this, obj);
            case 531:
                return invoke$531(this, obj);
            case 532:
                return invoke$532(this, obj);
            case 533:
                return invoke$533(this, obj);
            case 534:
                return invoke$534(this, obj);
            case 535:
                return invoke$535(this, obj);
            case 536:
                return invoke$536(this, obj);
            case 537:
                return invoke$537(this, obj);
            case 538:
                return invoke$538(this, obj);
            case 539:
                return invoke$539(this, obj);
            case 540:
                return invoke$540(this, obj);
            case 541:
                return invoke$541(this, obj);
            case 542:
                return invoke$542(this, obj);
            case 543:
                return invoke$543(this, obj);
            case 544:
                return invoke$544(this, obj);
            case 545:
                return invoke$545(this, obj);
            case 546:
                return invoke$546(this, obj);
            case 547:
                return invoke$547(this, obj);
            case 548:
                return invoke$548(this, obj);
            case 549:
                return invoke$549(this, obj);
            case 550:
                return invoke$550(this, obj);
            case 551:
                return invoke$551(this, obj);
            case 552:
                return invoke$552(this, obj);
            case 553:
                return invoke$553(this, obj);
            case 554:
                return invoke$554(this, obj);
            case 555:
                return invoke$555(this, obj);
            case 556:
                return invoke$556(this, obj);
            case 557:
                return invoke$557(this, obj);
            case 558:
                return invoke$558(this, obj);
            case 559:
                return invoke$559(this, obj);
            case 560:
                return invoke$560(this, obj);
            case 561:
                return invoke$561(this, obj);
            case 562:
                return invoke$562(this, obj);
            case 563:
                return invoke$563(this, obj);
            case 564:
                return invoke$564(this, obj);
            case 565:
                return invoke$565(this, obj);
            case 566:
                return invoke$566(this, obj);
            case 567:
                return invoke$567(this, obj);
            case 568:
                return invoke$568(this, obj);
            case 569:
                return invoke$569(this, obj);
            case 570:
                return invoke$570(this, obj);
            case 571:
                return invoke$571(this, obj);
            case 572:
                return invoke$572(this, obj);
            case 573:
                return invoke$573(this, obj);
            case 574:
                return invoke$574(this, obj);
            case 575:
                return invoke$575(this, obj);
            case 576:
                return invoke$576(this, obj);
            case 577:
                return invoke$577(this, obj);
            case 578:
                return invoke$578(this, obj);
            case 579:
                return invoke$579(this, obj);
            case 580:
                return invoke$580(this, obj);
            case 581:
                return invoke$581(this, obj);
            case 582:
                return invoke$582(this, obj);
            case 583:
                return invoke$583(this, obj);
            case 584:
                return invoke$584(this, obj);
            case 585:
                return invoke$585(this, obj);
            case 586:
                return invoke$586(this, obj);
            case 587:
                return invoke$587(this, obj);
            case 588:
                return invoke$588(this, obj);
            case 589:
                return invoke$589(this, obj);
            case 590:
                return invoke$590(this, obj);
            case 591:
                return invoke$591(this, obj);
            case 592:
                return invoke$592(this, obj);
            case 593:
                return invoke$593(this, obj);
            case 594:
                return invoke$594(this, obj);
            case 595:
                return invoke$595(this, obj);
            case 596:
                return invoke$596(this, obj);
            case 597:
                return invoke$597(this, obj);
            case 598:
                return invoke$598(this, obj);
            case 599:
                return invoke$599(this, obj);
            case 600:
                return invoke$600(this, obj);
            case 601:
                return invoke$601(this, obj);
            case 602:
                return invoke$602(this, obj);
            case 603:
                return invoke$603(this, obj);
            case 604:
                return invoke$604(this, obj);
            case 605:
                return invoke$605(this, obj);
            case 606:
                return invoke$606(this, obj);
            case 607:
                return invoke$607(this, obj);
            case 608:
                return invoke$608(this, obj);
            case 609:
                return invoke$609(this, obj);
            case 610:
                return invoke$610(this, obj);
            case 611:
                return invoke$611(this, obj);
            case 612:
                return invoke$612(this, obj);
            case 613:
                return invoke$613(this, obj);
            case 614:
                return invoke$614(this, obj);
            case 615:
                return invoke$615(this, obj);
            case 616:
                return invoke$616(this, obj);
            case 617:
                return invoke$617(this, obj);
            case 618:
                return invoke$618(this, obj);
            case 619:
                return invoke$619(this, obj);
            case 620:
                return invoke$620(this, obj);
            case 621:
                return invoke$621(this, obj);
            case 622:
                return invoke$622(this, obj);
            case 623:
                return invoke$623(this, obj);
            case 624:
                return invoke$624(this, obj);
            case 625:
                return invoke$625(this, obj);
            case 626:
                return invoke$626(this, obj);
            case 627:
                return invoke$627(this, obj);
            case 628:
                return invoke$628(this, obj);
            case 629:
                return invoke$629(this, obj);
            case 630:
                return invoke$630(this, obj);
            case 631:
                return invoke$631(this, obj);
            case 632:
                return invoke$632(this, obj);
            case 633:
                return invoke$633(this, obj);
            case 634:
                return invoke$634(this, obj);
            case 635:
                return invoke$635(this, obj);
            case 636:
                return invoke$636(this, obj);
            case 637:
                return invoke$637(this, obj);
            case 638:
                return invoke$638(this, obj);
            case 639:
                return invoke$639(this, obj);
            case 640:
                return invoke$640(this, obj);
            case 641:
                return invoke$641(this, obj);
            case 642:
                return invoke$642(this, obj);
            case 643:
                return invoke$643(this, obj);
            case 644:
                return invoke$644(this, obj);
            case 645:
                return invoke$645(this, obj);
            case 646:
                return invoke$646(this, obj);
            case 647:
                return invoke$647(this, obj);
            case 648:
                return invoke$648(this, obj);
            case 649:
                return invoke$649(this, obj);
            case 650:
                return invoke$650(this, obj);
            case 651:
                return invoke$651(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS383S0000000_25(int i) {
        super(1);
        this.$t = i;
    }

    public final String invoke$0(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringWriter.toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) throws Throwable {
        throw ((Throwable) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        TaskDataModel.LIZ((C1137290fam) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        TaskDataModel.LIZ((C1137290fam) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        TaskDataModel.LIZ((C1137290fam) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        TaskDataModel.LIZ((C1137290fam) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b96);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ALog.e("PublishGuideWidget", "updateWidgetForNormalMode() failed.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ALog.e("PublishGuideWidget", "updateWidgetForNormalMode() failed.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        UndertakeNewUser.UndertakeNewUserAPI undertakeNewUserAPI = UndertakeNewUser.LIZ;
        UndertakeNewUser.LIZ("success", FormatExtensionKtKt.toJSONString((BaseResponse) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        UndertakeNewUser.UndertakeNewUserAPI undertakeNewUserAPI = UndertakeNewUser.LIZ;
        UndertakeNewUser.LIZ("error", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        InterfaceC1121460fBF it = (InterfaceC1121460fBF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onInit();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        WidgetUIModel it = (WidgetUIModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (NovelSdkBaseAwp.LIZ) {
            return NovelSdkBaseAwp.LIZIZ;
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return C1529350pn8.LIZ((Uri) obj, "BDUG_BID");
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Message message = (Message) obj;
        Intrinsics.checkNotNull(message);
        return new C20441514ry(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Message message = (Message) obj;
        Intrinsics.checkNotNull(message);
        return new C20441514ry(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C20441514ry(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Message message = (Message) obj;
        Intrinsics.checkNotNull(message);
        return new C20441514ry(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Message message = (Message) obj;
        Intrinsics.checkNotNull(message);
        return new C20441514ry(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Message message = (Message) obj;
        Intrinsics.checkNotNull(message);
        return new C20441514ry(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Message message = (Message) obj;
        Intrinsics.checkNotNull(message);
        return new C20441514ry(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Message message = (Message) obj;
        Intrinsics.checkNotNull(message);
        return new C20441514ry(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1145550fo6(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1121820fBp(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        InterfaceC1101290eei it = (InterfaceC1101290eei) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C2325391FtW);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CrashlyticsWrapper.log("FollowUpdateWidgetManager", "fetch update data failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        TipsDataBuilder TipsData = (TipsDataBuilder) obj;
        Intrinsics.checkNotNullParameter(TipsData, "$this$TipsData");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1160410gC4.LIZJ("FeedPopupManager", "getLuckDraw response ");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1160410gC4.LIZJ("FeedPopupManager", "feed popup success ");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            BigRedPacketDialogTask.Companion.LIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Dialog dialog = (Dialog) obj;
        if (dialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Map<String, Integer> map = WatchTimeTask.LJI;
        WatchTimeTask.Companion.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Map<String, Integer> map = WatchTimeTask.LJI;
        WatchTimeTask.Companion.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Map<String, Integer> map = WatchTimeTask.LJI;
        WatchTimeTask.Companion.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ALog.e("CameraEntrance", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        SmartImageView it = (SmartImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        SmartImageView it = (SmartImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        EventBusWrapper.post(new C1136680fZn(false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean z;
        if (obj == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ALog.e("MyCollectionWidgetAction", "updateWidgetForNormalMode() failed.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ALog.e("MyCollectionWidgetAction", "updateWidgetForUnLoginModeV2() failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ProfileCollectWidgetManager.LIZIZ = null;
        ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
        ProfileCollectWidgetManager.LJ(5, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ShoppingPendantApi.LIZIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ShoppingPendantApi.LIZIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger.INSTANCE.e("newpendant", "使用InputStream时，发生异常");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ((Boolean) obj).booleanValue();
        ALog.i("VideoTaskLuckyDogHelper", "clearCacheInLuckyDogSdk failure");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ITask task = (ITask) obj;
        Intrinsics.checkNotNullParameter(task, "task");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1033403uD it = (C1033403uD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger.INSTANCE.e("CoinFriendDiggTaskManager", "onFailed getCollectFriendDiggTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger.INSTANCE.e("CoinFollowTaskManager", "onFailed startFollowTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger.INSTANCE.e("CoinShareTaskManager", "onFailed startShareTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger.INSTANCE.e("CoinShareTaskManager", "onFailed startShareTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IncentivePendantPresenter.LIZ.getClass();
        IncentivePendantPresenter.LJFF = zBooleanValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LJII = 30L;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        InterfaceC1129060fNV it = (InterfaceC1129060fNV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AbstractC1128570fMi() { // from class: X.0fNq
            /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r0.get("first_page"), "playlet_center_page_stream") != false) goto L14;
             */
            @Override // X.InterfaceC1129150fNe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZLLL(X.InterfaceC1128610fMm r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "layerContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.ref.WeakReference r0 = r5.getActivity()
                    java.lang.Object r1 = r0.get()
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.main.IMainActivity
                    if (r0 != 0) goto L57
                    boolean r0 = r1 instanceof X.InterfaceC1135470fXq
                    if (r0 != 0) goto L57
                    boolean r0 = r1 instanceof X.InterfaceC1129310fNu
                    r3 = 0
                    if (r0 == 0) goto L56
                    com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder r0 = com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder.INSTANCE
                    r0.getClass()
                    java.util.HashMap r0 = com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder.LIZIZ()
                    if (r0 == 0) goto L56
                    java.util.HashMap r0 = com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder.LIZIZ()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.String r2 = "first_page"
                    java.lang.Object r1 = r0.get(r2)
                    java.lang.String r0 = "homepage_playlet_stream"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L4d
                    java.util.HashMap r0 = com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder.LIZIZ()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Object r1 = r0.get(r2)
                    java.lang.String r0 = "playlet_center_page_stream"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L56
                L4d:
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    boolean r0 = r0.isLogin()
                    return r0
                L56:
                    return r3
                L57:
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    boolean r0 = r0.isLogin()
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1129270fNq.LIZLLL(X.0fMm):boolean");
            }

            @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
            public final void LJJIJL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.LJJIJL(layerContext, viewHolder);
            }

            @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
            public final void LLLLL(C1128120fLz viewHolder, MotionEvent event) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(event, "event");
                super.LLLLL(viewHolder, event);
            }

            @Override // X.AbstractC1128570fMi
            public final boolean LLLLLLIL(C1128120fLz viewHolder, boolean z) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                C1133420fUX c1133420fUXLIZ = C711520Rop.LIZ(UIExtKt.LIZJ(viewHolder.LIZIZ));
                if (c1133420fUXLIZ != null) {
                    c1133420fUXLIZ.bl1();
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
            public final void LLLLLIL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(showCallback, "showCallback");
                super.LLLLLIL(layerContext, viewHolder, showCallback);
            }

            @Override // X.InterfaceC1129150fNe
            public final InterfaceC1128130fM0 LLLLLL(final InterfaceC1128610fMm layerContext, C1129130fNc layerInfo, FloatViewLayout rootView) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                ALog.i("PlayletVideoFloatLayer", "createView is called.");
                return new InterfaceC1128130fM0() { // from class: X.0fNs
                    @Override // X.InterfaceC1128130fM0
                    public final void release() {
                    }

                    @Override // X.InterfaceC1128130fM0
                    public final View getView() {
                        return new C1130390fPe(layerContext.getContext());
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        InterfaceC1129060fNV it = (InterfaceC1129060fNV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AbstractC1128570fMi() { // from class: X.0fNr
            @Override // X.InterfaceC1129150fNe
            public final boolean LIZLLL(InterfaceC1128610fMm layerContext) {
                PlayletVideoParam playletVideoParamM;
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                ComponentCallbacks2 componentCallbacks2 = (Activity) layerContext.getActivity().get();
                if (componentCallbacks2 instanceof InterfaceC1129310fNu) {
                    String previousPage = null;
                    InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) componentCallbacks2;
                    if (interfaceC1129310fNu != null && (playletVideoParamM = interfaceC1129310fNu.M()) != null) {
                        previousPage = playletVideoParamM.getPreviousPage();
                    }
                    if (Intrinsics.areEqual(previousPage, "gold_page")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
            public final void LLLLL(C1128120fLz viewHolder, MotionEvent event) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(event, "event");
                super.LLLLL(viewHolder, event);
            }

            @Override // X.AbstractC1128570fMi
            public final boolean LLLLLLIL(C1128120fLz viewHolder, boolean z) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                C1133420fUX c1133420fUXLIZ = C711520Rop.LIZ(UIExtKt.LIZJ(viewHolder.LIZIZ));
                if (c1133420fUXLIZ != null) {
                    c1133420fUXLIZ.bl1();
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
            public final void LJJIJL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder) {
                C1133420fUX c1133420fUXLIZ;
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.LJJIJL(layerContext, viewHolder);
                Activity activity = layerContext.getActivity().get();
                if ((activity instanceof FragmentActivity) && (c1133420fUXLIZ = C711520Rop.LIZ(activity)) != null && (mutableLiveData = c1133420fUXLIZ.a) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }

            @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
            public final void LLLLLIL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(showCallback, "showCallback");
                super.LLLLLIL(layerContext, viewHolder, showCallback);
            }

            @Override // X.InterfaceC1129150fNe
            public final InterfaceC1128130fM0 LLLLLL(final InterfaceC1128610fMm layerContext, C1129130fNc layerInfo, FloatViewLayout rootView) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                ALog.i("PlayletVideoFloatLayer", "createView is called.");
                return new InterfaceC1128130fM0() { // from class: X.0fNt
                    @Override // X.InterfaceC1128130fM0
                    public final void release() {
                    }

                    @Override // X.InterfaceC1128130fM0
                    public final View getView() {
                        return new C1129510fOE(layerContext.getContext());
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String str;
        if (((Boolean) obj).booleanValue()) {
            Keva keva = C1121690fBc.LIZ;
            str = "go";
        } else {
            Keva keva2 = C1121690fBc.LIZ;
            str = "close";
        }
        C1121690fBc.LIZIZ(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String preloadKey = (String) obj;
        Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        ConcurrentHashMap<String, SceneStrategyData> concurrentHashMap = LoadResourceAbility.LIZ;
        if (concurrentHashMap.containsKey(preloadKey)) {
            return concurrentHashMap.get(preloadKey);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        final InterfaceC1161120gDD interfaceC1161120gDD = (InterfaceC1161120gDD) obj;
        if (UgServiceMgr.get(ILuckyCatLynxService.class) == null) {
            UgServiceMgr.addListener(ILuckyCatLynxService.class, new UgServiceListener<ILuckyCatLynxService>() { // from class: X.0gD1
                @Override // com.bytedance.ug.sdk.service.UgServiceListener
                public final void serviceChange(Class cls, IUgService iUgService) {
                    InterfaceC1161120gDD interfaceC1161120gDD2 = interfaceC1161120gDD;
                    if (interfaceC1161120gDD2 != null) {
                        interfaceC1161120gDD2.onInitSuccess();
                    }
                }
            });
        } else if (interfaceC1161120gDD != null) {
            interfaceC1161120gDD.onInitSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean zBooleanValue;
        Boolean boolLIZJ = ((C1155870g4k) obj).LIZJ();
        if (boolLIZJ != null) {
            zBooleanValue = boolLIZJ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean zBooleanValue;
        Boolean boolLIZIZ = ((C1155870g4k) obj).LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Iterator<InterfaceC1112780exF> it = InitWidgetSDKUtils.LJ.iterator();
        while (it.hasNext()) {
            it.next().onEnterForeground();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Iterator<InterfaceC1112780exF> it = InitWidgetSDKUtils.LJ.iterator();
        while (it.hasNext()) {
            it.next().onEnterBackground();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return new Point();
        }
        return new Point(jSONObject.optInt("center_x"), jSONObject.optInt("center_y"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        return new UserLoginResult(String.valueOf(((Number) obj).longValue()), null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1099440ebj it = (C1099440ebj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserLoginResult(it.LIZIZ, it.LIZ, it.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        BizResponse it = (BizResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt__StringNumberConversionsKt.toLongOrNull((String) it.LJFF.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), "发送成功").show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(CloseFriendsRelationService.LIZIZ.n8());
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        LottieDataBuilder LottieData = (LottieDataBuilder) obj;
        Intrinsics.checkNotNullParameter(LottieData, "$this$LottieData");
        LottieData.setType(LottieData.Type.Asset);
        LottieData.LJIIIIZZ = 8;
        LottieData.LJIIIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1139710feg it = (C1139710feg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL()) {
            return (C1143210fkK) it.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String str = (String) obj;
        ProcessBarManager processBarManager = ProcessBarManager.LIZ;
        if (TextUtils.isEmpty(ProcessBarManager.LJ) && !TextUtils.equals(ProcessBarManager.LJ, str)) {
            ProcessBarManager.LIZ(true, "cold_launch");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Keva keva = RedPacketForLoginManager.LIZ;
        ALog.i("RedPacketForLoginManager", "countDownEndOrError");
        RedPacketForLoginManager.LJI = 0L;
        RedPacketForLoginManager.LIZIZ(false);
        RedPacketForLoginManager.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        TipsDataBuilder TipsData = (TipsDataBuilder) obj;
        Intrinsics.checkNotNullParameter(TipsData, "$this$TipsData");
        TipsData.setContent("开宝箱");
        TipsData.setDuration(Long.MAX_VALUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
        ProfileCollectWidgetData profileCollectWidgetData = ProfileCollectWidgetManager.LIZIZ;
        if (profileCollectWidgetData != null) {
            ProfileCollectWidgetManager.LJ(2, profileCollectWidgetData);
        } else {
            ProfileCollectWidgetManager.LJ(5, null);
        }
        ALog.e("ProfileCollectWidgetManager", "fetch update data failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeLimitedCountDown-> onStart, count down: ");
        sb.append((Long) obj);
        campaignLogger.i("MultiState", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeLimitedCountDown-> onStart, count down exception!\n ");
        sb.append((Throwable) obj);
        campaignLogger.e("MultiState", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        TipsDataBuilder TipsData = (TipsDataBuilder) obj;
        Intrinsics.checkNotNullParameter(TipsData, "$this$TipsData");
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113735);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        TipsData.setContent(strLJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        TipsDataBuilder TipsData = (TipsDataBuilder) obj;
        Intrinsics.checkNotNullParameter(TipsData, "$this$TipsData");
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113735);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        TipsData.setContent(strLJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        if (!VideoTaskSystemNewCache.LIZ()) {
            ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
            AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(501);
            threadPoolUtils.getClass();
            ThreadPoolUtils.LIZJ(aFLambdaS323S0000000_25);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25((C1104740ekH) obj, 367);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS856S0100000_25);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1126590fJW it = (C1126590fJW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BigAwardTaskManger.LIZ.getClass();
        BigAwardTaskManger.LJFF().onNext(new Pair(it, "from_fe_lottery"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1126590fJW it = (C1126590fJW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BigAwardTaskManger.LIZ.getClass();
        BigAwardTaskManger.LJFF().onNext(new Pair(it, "from_fe_lottery"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1126590fJW it = (C1126590fJW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BigAwardTaskManger.LIZ.getClass();
        BigAwardTaskManger.LJFF().onNext(new Pair(it, "from_fe_lottery"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1126590fJW it = (C1126590fJW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BigAwardTaskManger.LIZ.getClass();
        BigAwardTaskManger.LJFF().onNext(new Pair(it, "from_init"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1126590fJW it = (C1126590fJW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BigAwardTaskManger.LIZ.getClass();
        BigAwardTaskManger.LJFF().onNext(new Pair(it, "from_init"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tick ");
        sb.append((Throwable) obj);
        campaignLogger.e("BigAwardTimerSecondTick", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        if (((Activity) obj) instanceof IMainActivity) {
            UGColdStartApiManager.LIZJ.postValue(null);
            UGColdStartApiManager.LIZLLL.set(false);
            ALog.i(UGColdStartApiManager.LIZIZ, "clear resp");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pull friendDiggPanel ");
        sb.append((Exception) obj);
        campaignLogger.e("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed getCoinFriendDiggBottomBarInfo: ");
        sb.append((Exception) obj);
        campaignLogger.e("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed getCoinFriendDiggBottomBarInfo: ");
        sb.append((Exception) obj);
        campaignLogger.e("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed shareTaskDone ");
        sb.append((Exception) obj);
        campaignLogger.e("CoinShareTaskManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1137170faa.LIZ(4, "PendantLifeManager", "1直播间规避挂件数据变更，重新刷新挂件场景");
        LuckyPageSceneServiceImpl.LIZ.getClass();
        LuckyPageSceneServiceImpl.LJIIIZ("live_pendant_data_changed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        C1137170faa.LIZ(4, "PendantLifeManager", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            iGoldBoosterServiceLIZ.showClosingAlienationPendantDialog(context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestEnhanceInfo fail, ");
        sb.append(((Throwable) obj).getMessage());
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LIZLLL = true;
        send.LJFF++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        InterfaceC1131670fRi interfaceC1131670fRi = (InterfaceC1131670fRi) C1128930fNI.LIZ(InterfaceC1131670fRi.class);
        if (interfaceC1131670fRi != null) {
            interfaceC1131670fRi.LJJJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (((C1117620f53) CoinWidgetRefreshOptExp.LIZIZ.getValue()).LIZLLL()) {
                C1117810f5M c1117810f5M = C1117810f5M.a;
                C1117810f5M.LIZJ("onAppBackground");
            }
            C1117810f5M c1117810f5M2 = C1117810f5M.a;
            C1117810f5M.LIZLLL("background_refresh", C1117810f5M.b, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String awpName = AwpScene.Coin.getAwpName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError ");
        sb.append(((Throwable) obj).getMessage());
        ALog.d(awpName, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String awpName = AwpScene.BookAndCoin.getAwpName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError ");
        sb.append(((Throwable) obj).getMessage());
        ALog.d(awpName, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String awpName = AwpScene.Book.getAwpName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError ");
        sb.append(((Throwable) obj).getMessage());
        ALog.d(awpName, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean zBooleanValue;
        C1155870g4k c1155870g4k = (C1155870g4k) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetch ab ");
        sb.append(c1155870g4k.LIZIZ());
        C1160410gC4.LIZ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
        Boolean boolLIZIZ = c1155870g4k.LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String strLJFF;
        C1156510g5m c1156510g5m = (C1156510g5m) obj;
        ArrayList arrayList = new ArrayList();
        arrayList.add("feed");
        arrayList.add("all");
        if (c1156510g5m == null || (strLJFF = c1156510g5m.LJFF()) == null) {
            strLJFF = "";
        }
        return Boolean.valueOf(arrayList.contains(strLJFF));
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String strLIZIZ;
        C1156530g5o c1156530g5oLIZLLL;
        Integer numLIZIZ;
        int iIntValue;
        final C1156510g5m c1156510g5m = (C1156510g5m) obj;
        if (c1156510g5m != null && (numLIZIZ = c1156510g5m.LIZIZ()) != null && (iIntValue = numLIZIZ.intValue()) > 0) {
            C1156450g5g.LIZLLL.postDelayed(new Runnable() { // from class: X.0g5j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z = C1156450g5g.LIZ;
                    C1156450g5g.LIZLLL(c1156510g5m);
                }
            }, iIntValue);
        } else {
            C1156450g5g.LIZLLL(c1156510g5m);
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = C1156450g5g.LIZJ;
        if (c1156510g5m != null && (c1156530g5oLIZLLL = c1156510g5m.LIZLLL()) != null) {
            strLIZIZ = c1156530g5oLIZLLL.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        copyOnWriteArrayList.add(strLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Object objCreateFailure;
        InterfaceC1125360fHX interfaceC1125360fHXLLZLLIL;
        String str = (String) obj;
        Object obj2 = null;
        try {
            IGameCPService gameCPService = GameCPManager.getGameCPService();
            if (gameCPService != null && (interfaceC1125360fHXLLZLLIL = gameCPService.LLZLLIL()) != null) {
                objCreateFailure = interfaceC1125360fHXLLZLLIL.LJIIJ(str);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.GameCenterRouteCertDataUtil$downloadRouteOutCertIdCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (String) obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        UrlModel urlModel;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
        if (seriesStructV2 != null && (urlModel = seriesStructV2.coverUrl) != null) {
            String uri = urlModel.getUri();
            if (uri == null) {
                uri = "";
            }
            return new C2226908hE(uri, urlModel.getUrlList());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CoinReplaceTaskData data;
        Integer numValueOf;
        CoinShareTaskResponse coinShareTaskResponse = (CoinShareTaskResponse) obj;
        if (coinShareTaskResponse != null && (data = coinShareTaskResponse.getData()) != null) {
            if (data.getSearchTask() == null) {
                C1166650gM8.e = true;
            } else {
                C1166650gM8 c1166650gM8 = C1166650gM8.a;
                C1166630gM6 searchTask = data.getSearchTask();
                C1166630gM6 searchTask2 = data.getSearchTask();
                if (searchTask2 != null) {
                    numValueOf = Integer.valueOf(searchTask2.LJIIIIZZ());
                } else {
                    numValueOf = null;
                }
                C1166650gM8.LIZ(searchTask, numValueOf, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        IconDataBuilder IconData = (IconDataBuilder) obj;
        Intrinsics.checkNotNullParameter(IconData, "$this$IconData");
        IconData.LIZJ = ViewOnClickListenerC1143500fkn.j;
        IconData.setWidth(67.5f);
        IconData.setHeight(58.0f);
        IconData.LJII = "packet";
        IconData.LJIIIIZZ = 5.5f;
        IconData.LIZLLL = !C1139240fdv.LIZ();
        IconData.LJIIIZ = AFLambdaS353S0000000_1.get$arr$(296);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        IconDataBuilder IconData = (IconDataBuilder) obj;
        Intrinsics.checkNotNullParameter(IconData, "$this$IconData");
        IconData.LIZJ = R.drawable.__res_0x7f082313;
        IconData.setWidth(60.0f);
        IconData.setHeight(61.0f);
        IconData.LJII = "handle";
        IconData.LJIIIIZZ = 6.0f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String string;
        PopupStruct popupStructLJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getIncentiveFeedPopupData response ");
        C1143210fkK c1143210fkK = (C1143210fkK) ((C1139710feg) obj).LIZ();
        if (c1143210fkK != null && (popupStructLJIIIZ = c1143210fkK.LJIIIZ()) != null) {
            string = popupStructLJIIIZ.toString();
        } else {
            string = null;
        }
        sb.append(string);
        C1160410gC4.LIZJ("FeedPopupManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C824140WEn c824140WEn;
        String strLJIIIZ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL() && (c824140WEn = (C824140WEn) c1139710feg.LIZ()) != null && (strLJIIIZ = c824140WEn.LJIIIZ()) != null && strLJIIIZ.length() != 0) {
            InterfaceC518780KGb.LIZ.getClass();
            InterfaceC518780KGb interfaceC518780KGbLIZ = C1126810fJs.LIZ();
            if (interfaceC518780KGbLIZ != null) {
                ((UgLocalCacheService) interfaceC518780KGbLIZ).LIZIZ("client_local_cache", strLJIIIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean z;
        C1143510fko.LIZIZ(Boolean.TRUE, IconFrame.LJIILIIL);
        Disposable disposable = C1143510fko.LJIIIZ;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Disposable disposable2 = C1143510fko.LJIIIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            C1143510fko.LJIIIZ = null;
        }
        Disposable disposable3 = C1143510fko.LJIIJ;
        if (disposable3 != null && !disposable3.isDisposed()) {
            Disposable disposable4 = C1143510fko.LJIIJ;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            C1143510fko.LJIIJ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean z;
        C1143510fko.LIZIZ(Boolean.TRUE, IconFrame.LJIILIIL);
        Disposable disposable = C1143510fko.LJIIJ;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Disposable disposable2 = C1143510fko.LJIIJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            C1143510fko.LJIIJ = null;
        }
        Disposable disposable3 = C1143510fko.LJIIIZ;
        if (disposable3 != null && !disposable3.isDisposed()) {
            Disposable disposable4 = C1143510fko.LJIIIZ;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            C1143510fko.LJIIIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        IconDataBuilder IconData = (IconDataBuilder) obj;
        Intrinsics.checkNotNullParameter(IconData, "$this$IconData");
        IconData.LIZJ = C1143520fkp.LIZ();
        IconData.setWidth(ExtKt.LIZ().LJI);
        IconData.setHeight(ExtKt.LIZ().LJFF);
        IconData.LJII = ExtKt.LIZ().LJII;
        IconData.LJIIIIZZ = ExtKt.LIZ().LJIIIIZZ;
        IconData.LIZLLL = !C1139240fdv.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        if (ProcessBarManager.LJII && NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            ProcessBarManager.LJII = false;
            ProcessBarManager processBarManager = ProcessBarManager.LIZ;
            ProcessBarManager.LIZIZ(ProcessBarManager.LJIIIIZZ);
            C1160410gC4.LIZJ("processBar", "network onResume, retry Request");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ArrayList arrayList;
        HotSearchListResponse it = (HotSearchListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HotSearchEntity data = it.getData();
        if (data != null) {
            List<HotSearchItem> list = data.getList();
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!((HotSearchItem) obj2).isTop()) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            data.setList(arrayList);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1FQA lastFissionFeedPendantManager;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        final String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        final UniversalPendantManager universalPendantManager = null;
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null) {
            lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager();
        } else {
            lastFissionFeedPendantManager = null;
        }
        if (lastFissionFeedPendantManager instanceof UniversalPendantManager) {
            universalPendantManager = (UniversalPendantManager) lastFissionFeedPendantManager;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UpdateCapsuleText$btnClickAction$1_invoke");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0emy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DuxToast.showText(currentActivity, "胶囊区文案更新");
                }
                UniversalPendantManager universalPendantManager2 = universalPendantManager;
                if (universalPendantManager2 != null) {
                    universalPendantManager2.LJIJJLI(1, 0, Boolean.FALSE, it);
                }
            }
        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1FQA lastFissionFeedPendantManager;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        final String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        final UniversalPendantManager universalPendantManager = null;
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null) {
            lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager();
        } else {
            lastFissionFeedPendantManager = null;
        }
        if (lastFissionFeedPendantManager instanceof UniversalPendantManager) {
            universalPendantManager = (UniversalPendantManager) lastFissionFeedPendantManager;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UpdatePendantBubble$btnClickAction$1_invoke");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0emz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DuxToast.showText(currentActivity, "挂件气泡文案更新");
                }
                UniversalPendantManager universalPendantManager2 = universalPendantManager;
                if (universalPendantManager2 != null) {
                    universalPendantManager2.LJIJJLI(2, 0, Boolean.FALSE, it);
                }
            }
        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        LottieDataBuilder LottieData = (LottieDataBuilder) obj;
        Intrinsics.checkNotNullParameter(LottieData, "$this$LottieData");
        LottieData.setType(LottieData.Type.Asset);
        LottieData.setWidth(121.0f);
        LottieData.setHeight(110.0f);
        LottieData.LIZIZ = "fudai.json";
        LottieData.LIZJ = "images";
        LottieData.setRepeatCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Throwable th = (Throwable) obj;
        String message = th.getMessage();
        if (message == null) {
            message = "request fail";
        }
        C1105090ekq.LIZLLL(-2, message);
        RefreshTaskApi.API api = RefreshTaskApi.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh task list error ");
        sb.append(th);
        ALog.i("RefreshTaskApi", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1127440fKt c1127440fKt = C1127440fKt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actualGetTaskConf-getDataTokens e:");
        sb.append(it);
        c1127440fKt.LIZ("PayTributeTaskManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ArrayList<VESmartCutResult.VESmartCutResult_> arrayList;
        VESmartCutParam param = (VESmartCutParam) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        VESmartCutAlgorithm vESmartCutAlgorithm = new VESmartCutAlgorithm();
        vESmartCutAlgorithm.init(param);
        VESmartCutResult randomResult = vESmartCutAlgorithm.getRandomResult();
        if (randomResult != null) {
            arrayList = randomResult.resultList;
        } else {
            arrayList = null;
        }
        vESmartCutAlgorithm.destroy();
        if (arrayList != null && !arrayList.isEmpty()) {
            return arrayList;
        }
        throw new IllegalStateException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CoinPendantConf coinPendantConfLJFF;
        C1136690fZo c1136690fZo = (C1136690fZo) obj;
        ALog.i("PendantGuideManager", "tryShowPendantGuide success");
        if (c1136690fZo != null && (coinPendantConfLJFF = c1136690fZo.LJFF()) != null) {
            coinPendantConfLJFF.setTriggerType(DyTriggerGuideType.WATCH_VIDEO_STOP.getType());
        }
        C1107940epR.LIZIZ.notifyResponse(c1136690fZo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1102690egy c1102690egy = (C1102690egy) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFriendDiggPanel: onSuccess ");
        sb.append(c1102690egy);
        campaignLogger.d("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb));
        CoinCollectFriendDiggTaskConnector.Companion companion = CoinCollectFriendDiggTaskConnector.LIZ;
        CoinCollectFriendDiggTaskConnector.LIZJ = c1102690egy;
        Iterator<Function1<C1102690egy, Unit>> it = CoinCollectFriendDiggTaskConnector.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().invoke(c1102690egy);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String message;
        Exception exc = (Exception) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFriendDiggPanel: exception ");
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        campaignLogger.d("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb));
        Iterator<Function1<Exception, Unit>> it = CoinCollectFriendDiggTaskConnector.LJ.iterator();
        while (it.hasNext()) {
            it.next().invoke(exc);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed ");
        sb.append(it);
        campaignLogger.e("CoinShareTaskManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryOpenUpgradeLynxPopupInner, success=");
        sb.append(zBooleanValue);
        campaignLogger.i("NormalGoldPopupTask", StringBuilderCache.release(sb));
        if (!zBooleanValue) {
            C856600XcF c856600XcF = C0LZ6.LIZ;
            if (c856600XcF != null) {
                c856600XcF.LIZIZ();
            }
            C0LZ6.LIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        RecordBeautyLogicComponent.ComponentConfigure it = (RecordBeautyLogicComponent.ComponentConfigure) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIJ = AFLambdaS375S0000000_18.get$arr$(347);
        AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(562);
        Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_25, "<set-?>");
        it.LJ = aFLambdaS323S0000000_25;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            LuckyPageSceneServiceImpl luckyPageSceneServiceImpl = LuckyPageSceneServiceImpl.LIZ;
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            luckyPageSceneServiceImpl.getClass();
            LuckyPageSceneServiceImpl.LJIIJJI(currentActivity, "task_page_scene");
        } else {
            LuckyPageSceneServiceImpl luckyPageSceneServiceImpl2 = LuckyPageSceneServiceImpl.LIZ;
            Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
            luckyPageSceneServiceImpl2.getClass();
            LuckyPageSceneServiceImpl.LJIIJ(currentActivity2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1132630fTG c1132630fTG;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null && (c1132630fTG = (C1132630fTG) c1139710feg.LIZ()) != null) {
            C1132310fSk.LJI = c1132630fTG.LIZ();
            String strLJIIIIZZ = null;
            NormalizedExtendData normalizedExtendDataLJI = C1132830fTa.LJI(c1132630fTG.LIZIZ(), null, true);
            C1132990fTq c1132990fTqLIZIZ = c1132630fTG.LIZIZ();
            if (c1132990fTqLIZIZ != null) {
                strLJIIIIZZ = c1132990fTqLIZIZ.LJIIIIZZ();
            }
            C1132310fSk.LIZJ = normalizedExtendDataLJI;
            C1132310fSk.LIZLLL = strLJIIIIZZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1132630fTG c1132630fTG;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null && (c1132630fTG = (C1132630fTG) c1139710feg.LIZ()) != null) {
            C1132310fSk.LJI = c1132630fTG.LIZ();
            if (c1132630fTG.LIZIZ() != null) {
                NormalizedExtendData normalizedExtendDataLJI = C1132830fTa.LJI(c1132630fTG.LIZIZ(), null, true);
                String strLJIIIIZZ = c1132630fTG.LIZIZ().LJIIIIZZ();
                C1132310fSk.LIZJ = normalizedExtendDataLJI;
                C1132310fSk.LIZLLL = strLJIIIIZZ;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        InterfaceC1132230fSc interfaceC1132230fSc;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg != null && c1139710feg.LIZLLL() && (interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class)) != null) {
            interfaceC1132230fSc.LJJJJJL((C1132990fTq) c1139710feg.LIZ(), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual((Boolean) obj, bool)) {
            if (Intrinsics.areEqual(C1133560fUl.LIZ.getValue(), bool)) {
                PlayletTabCountDownManager.LIZ.getClass();
                PlayletTabCountDownManager.LIZIZ();
            }
        } else {
            PlayletTabCountDownManager.LIZ.getClass();
            C1129840fOl.LIZJ("PlayletTabCountDownManager", "cancelTimer is called.");
            CountDownTimer countDownTimer = PlayletTabCountDownManager.LIZIZ;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PlayletTabCountDownManager.LIZ.getClass();
        PlayletTabCountDownManager.LIZLLL(0.0f);
        C1133560fUl.LIZIZ.setValue(Boolean.TRUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed is called, errorMsg = ");
        sb.append(it);
        C1129840fOl.LIZJ("PlayletTabCountDownManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        QuitRecordPageParams quitRecordPageParams = (QuitRecordPageParams) obj;
        PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
        if (quitRecordPageParams != null) {
            try {
                if ((Intrinsics.areEqual(quitRecordPageParams.getExitMethod(), "left_corner") || Intrinsics.areEqual(quitRecordPageParams.getExitMethod(), "key_back")) && (Intrinsics.areEqual(quitRecordPageParams.getShootEnterFrom(), "homepage_follow") || Intrinsics.areEqual(quitRecordPageParams.getShootEnterFrom(), "homepage_hot") || Intrinsics.areEqual(quitRecordPageParams.getShootEnterFrom(), "homepage_video_hotsoon"))) {
                    PublishGuideWidgetManager.LIZIZ.postDelayed(new Runnable() { // from class: X.0f4W
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            PublishGuideWidgetManager publishGuideWidgetManager2 = PublishGuideWidgetManager.LIZ;
                            Activity mainActivity = ActivityStack.getMainActivity();
                            if (mainActivity instanceof FragmentActivity) {
                                ALog.d("PublishGuideWidget", "showWidgetPopViewByQuitRecord trigger");
                                LifecycleOwner lifecycleOwner = (LifecycleOwner) mainActivity;
                                C11BY c11by = C11BY.LIZ;
                                PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{"BackRecordPublishGuideWidgetRegistry"}, AFLambdaS323S0000000_25.get$arr$(34));
                                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, mainActivity, lifecycleOwner), BackRecordPopViewTrigger.LIZ);
                            }
                        }
                    }, 500L);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.pub15", "swidpop1vbqui2rec", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("PublishGuideWidget", "showWidgetPopViewByQuitRecord error:" + e);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ?? EmptyList;
        int i;
        PlayletDesktopListResponse playletDesktopListResponse = (PlayletDesktopListResponse) obj;
        List<PlayletDesktopSeries> desktopSeriesList = playletDesktopListResponse.getDesktopSeriesList();
        if (desktopSeriesList != null) {
            EmptyList = new ArrayList();
            for (Object obj2 : desktopSeriesList) {
                if (((PlayletDesktopSeries) obj2).getSeries() != null) {
                    EmptyList.add(obj2);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int size = EmptyList.size();
        PlayletRankWidget42Action.f.getClass();
        if (PlayletRankWidget42Action.LJJJ(EmptyList)) {
            i = 3;
        } else {
            i = 4;
        }
        if (size >= i) {
            PlayletRankWidget42Action.i = playletDesktopListResponse;
        }
        Disposable disposable = PlayletRankWidget42Action.g;
        if (disposable != null) {
            disposable.dispose();
        }
        PlayletRankWidget42Action.g = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean z;
        String str = (String) obj;
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(MaterialSchemaConfigManager.LIZLLL, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeviceIdChanged, deviceId={");
            sb.append(str);
            sb.append('}');
            CrashlyticsWrapper.log(3, "MaterialSchemaConfigManager", StringBuilderCache.release(sb));
            MaterialSchemaConfigManager.LIZLLL = str;
            synchronized (MaterialSchemaConfigManager.LIZJ) {
                z = !((ArrayList) MaterialSchemaConfigManager.LIZIZ).isEmpty();
            }
            if (z) {
                C1115450f1Y c1115450f1Y = MaterialSchemaConfigManager.LIZ;
                MaterialSchemaConfigManager.LIZJ(0L);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        boolean zBooleanValue;
        final InterfaceC1161120gDD interfaceC1161120gDD = (InterfaceC1161120gDD) obj;
        if (UgServiceMgr.get(ILuckyDogService.class) == null) {
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            luckyCatSettingsManger.getClass();
            Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_auto_load_dog_plugin");
            if (objLJIIJ instanceof Boolean) {
                zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
            } else {
                zBooleanValue = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable auto load dog plugin : ");
            sb.append(zBooleanValue);
            C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
            if (zBooleanValue) {
                LuckyCatConfigManager.getInstance().createEnvListener(Dependency.DOG);
            }
            UgServiceMgr.addListener(ILuckyDogService.class, new UgServiceListener<ILuckyDogService>() { // from class: X.0gD0
                @Override // com.bytedance.ug.sdk.service.UgServiceListener
                public final void serviceChange(Class cls, IUgService iUgService) {
                    InterfaceC1161120gDD interfaceC1161120gDD2 = interfaceC1161120gDD;
                    if (interfaceC1161120gDD2 != null) {
                        interfaceC1161120gDD2.onInitSuccess();
                    }
                }
            });
        } else if (interfaceC1161120gDD != null) {
            interfaceC1161120gDD.onInitSuccess();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$234(kotlin.jvm.internal.AFLambdaS383S0000000_25 r5, java.lang.Object r6) {
        /*
            X.0g5m r6 = (X.C1156510g5m) r6
            r1 = 0
            if (r6 == 0) goto L42
            java.lang.Integer r0 = r6.LIZIZ()
            if (r0 == 0) goto L42
            int r0 = r0.intValue()
            if (r0 >= 0) goto L43
        L11:
            long r2 = X.C1156450g5g.LIZIZ
            long r0 = (long) r1
            long r2 = r2 + r0
            long r4 = java.lang.System.currentTimeMillis()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 < 0) goto L36
            X.C1156450g5g.LIZLLL(r6)
        L20:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.String> r1 = X.C1156450g5g.LIZJ
            if (r6 == 0) goto L34
            X.0g5o r0 = r6.LIZLLL()
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.LIZIZ()
        L2e:
            r1.add(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L34:
            r0 = 0
            goto L2e
        L36:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = X.C1156450g5g.LIZLLL
            X.0g5i r0 = new X.0g5i
            r0.<init>()
            long r2 = r2 - r4
            r1.postDelayed(r0, r2)
            goto L20
        L42:
            r0 = 0
        L43:
            r1 = r0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS383S0000000_25.invoke$234(kotlin.jvm.internal.AFLambdaS383S0000000_25, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String strOptString;
        String strOptString2;
        BizResponse data = (BizResponse) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        String strOptString3 = null;
        if (data.LIZ() == null) {
            return null;
        }
        C1099440ebj c1099440ebj = new C1099440ebj();
        JSONObject jSONObjectLIZ = data.LIZ();
        if (jSONObjectLIZ != null) {
            strOptString3 = jSONObjectLIZ.optString("pigeonShopId");
        }
        String str = "";
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        c1099440ebj.LIZ = strOptString3;
        JSONObject jSONObjectLIZ2 = data.LIZ();
        if (jSONObjectLIZ2 == null || (strOptString = jSONObjectLIZ2.optString("pigeonCid")) == null) {
            strOptString = "";
        }
        c1099440ebj.LIZIZ = strOptString;
        JSONObject jSONObjectLIZ3 = data.LIZ();
        if (jSONObjectLIZ3 != null && (strOptString2 = jSONObjectLIZ3.optString("pigeonServiceEntityID")) != null) {
            str = strOptString2;
        }
        c1099440ebj.LIZJ = str;
        return c1099440ebj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String strOptString;
        long jLongValue;
        String strOptString2;
        Long longOrNull;
        BizResponse data = (BizResponse) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        UserInfo userInfo = new UserInfo();
        JSONObject jSONObjectLIZ = data.LIZ();
        String strOptString3 = null;
        if (jSONObjectLIZ != null) {
            strOptString = jSONObjectLIZ.optString("avatar");
        } else {
            strOptString = null;
        }
        userInfo.LIZIZ = strOptString;
        JSONObject jSONObjectLIZ2 = data.LIZ();
        if (jSONObjectLIZ2 != null && (strOptString2 = jSONObjectLIZ2.optString("pigeonUid")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = -1;
        }
        userInfo.LIZJ = jLongValue;
        JSONObject jSONObjectLIZ3 = data.LIZ();
        if (jSONObjectLIZ3 != null) {
            strOptString3 = jSONObjectLIZ3.optString("nick");
        }
        userInfo.LIZ = strOptString3;
        return userInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Set set;
        if (((Boolean) obj).booleanValue() && AppMonitor.INSTANCE.isAppBackground()) {
            ProcessBindCoreManager.LIZIZ();
        } else {
            int i = ProcessBindCoreManager.LIZ;
            if (ProcessBindCoreManager.LIZJ) {
                ProcessBindCoreManager.LIZJ = false;
                Set<Integer> set2 = ProcessBindCoreManager.LIZLLL;
                synchronized (set2) {
                    set = CollectionsKt___CollectionsKt.toSet(set2);
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (ProcessBindCoreManager.LIZJ(8)) {
                        JatoXL.resetCoreBind(iIntValue);
                    }
                    if (ProcessBindCoreManager.LIZ != Integer.MAX_VALUE) {
                        JatoXL.resetPriority(iIntValue);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1143210fkK c1143210fkK;
        PopupStruct popupStructLJIIIZ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL() && (c1143210fkK = (C1143210fkK) c1139710feg.LIZ()) != null && (popupStructLJIIIZ = c1143210fkK.LJIIIZ()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("phase", "get_popup_data");
            String key = popupStructLJIIIZ.getKey();
            if (key == null) {
                key = "no_key";
            }
            eventMapBuilderNewBuilder.appendParam("key", key);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_popup_show_phase", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.api.ActivityPopupApi", "com.ss.android.ugc.aweme.goldbooster.api.ActivityPopupApi$getActivityPopup$1", "invoke", "(Lcom/ss/android/ugc/aweme/model/LuckyCatResponse;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof HttpResponseException) {
            HttpResponseException httpResponseException = (HttpResponseException) th;
            int statusCode = httpResponseException.getStatusCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HTTP 请求错误 ");
            sb.append(statusCode);
            sb.append(": ");
            sb.append(httpResponseException.getMessage());
            C1160410gC4.LIZIZ("FeedPopupManager", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("网络请求错误: ");
            sb2.append(th.getMessage());
            C1160410gC4.LIZIZ("FeedPopupManager", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        List<PopupStruct> listLIZ;
        Object next;
        C1139710feg response = (C1139710feg) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        int errorCode = response.getErrorCode();
        String errorMsg = response.getErrorMsg();
        C963110b3q c963110b3q = (C963110b3q) response.LIZ();
        C1143210fkK c1143210fkKLIZLLL = null;
        if (c963110b3q != null && (listLIZ = c963110b3q.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    int type = ((PopupStruct) next).getType();
                    if (type == 0 || type == 1 || type == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PopupStruct popupStruct = (PopupStruct) next;
            if (popupStruct != null) {
                C1160410gC4.LIZJ("FeedPopupManager", "getIncentiveFeedPopupData popup item ");
                C963110b3q c963110b3q2 = IncentiveFeedPopupManager.LIZ;
                c1143210fkKLIZLLL = IncentiveFeedPopupManager.LIZLLL(popupStruct);
            }
        }
        return new C1139710feg(errorCode, errorMsg, c1143210fkKLIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            Disposable disposable = RedPacketForLoginManager.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            RedPacketForLoginManager.LIZIZ = null;
        } else {
            RedPacketForLoginManager.LJIIJ();
        }
        boolean z = !bool.booleanValue();
        if (RedPacketForLoginManager.LIZ()) {
            InterfaceC1141740fhx interfaceC1141740fhx = (InterfaceC1141740fhx) GoldPendantService.INSTANCE.query(InterfaceC1141740fhx.class);
            if (interfaceC1141740fhx != null) {
                interfaceC1141740fhx.LJIIIZ(z);
            }
            InterfaceC1141750fhy interfaceC1141750fhy = (InterfaceC1141750fhy) LuckyBirdServiceImpl.LIZ().LJFF(InterfaceC1141750fhy.class, false);
            if (interfaceC1141750fhy != null) {
                interfaceC1141750fhy.LJIIIZ(z);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addBackgroundListener, isAppBackground=");
        sb.append(bool);
        ALog.i("RedPacketForLoginManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        if (!AppMonitor.INSTANCE.isAppBackground()) {
            InterfaceC1141740fhx interfaceC1141740fhx = (InterfaceC1141740fhx) GoldPendantService.INSTANCE.query(InterfaceC1141740fhx.class);
            if (interfaceC1141740fhx != null) {
                interfaceC1141740fhx.LJ(RedPacketForLoginManager.LIZLLL(RedPacketForLoginManager.LJI));
            }
            InterfaceC1141750fhy interfaceC1141750fhy = (InterfaceC1141750fhy) LuckyBirdServiceImpl.LIZ().LJFF(InterfaceC1141750fhy.class, false);
            if (interfaceC1141750fhy != null) {
                interfaceC1141750fhy.LJ(RedPacketForLoginManager.LIZLLL(RedPacketForLoginManager.LJI));
            }
            RedPacketForLoginManager.LJI--;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ActivitySettingCombineModel activitySetting;
        KproActivityResponse activitySetting2;
        C1108820eqr c1108820eqrLJJLIIIJLJLI;
        C1125720fI7 c1125720fI7LJII;
        ActivitySettingCombineModel activitySetting3;
        KproActivityResponse activitySetting4;
        C1108820eqr c1108820eqrLJJLIIIJLJLI2;
        SettingCombineModel it = (SettingCombineModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SettingCombineDataModel data = it.getData();
        C1107600eot c1107600eotLIZLLL = null;
        if (data != null && (activitySetting3 = data.getActivitySetting()) != null && (activitySetting4 = activitySetting3.getActivitySetting()) != null && (c1108820eqrLJJLIIIJLJLI2 = activitySetting4.LJJLIIIJLJLI()) != null) {
            c1107600eotLIZLLL = c1108820eqrLJJLIIIJLJLI2.LIZLLL();
        }
        ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
        if (iCoinStrategyParamsServiceLIZ != null) {
            iCoinStrategyParamsServiceLIZ.eventTfeCoinConf(c1107600eotLIZLLL);
        }
        SettingCombineDataModel data2 = it.getData();
        if (data2 != null && (activitySetting = data2.getActivitySetting()) != null && (activitySetting2 = activitySetting.getActivitySetting()) != null && (c1108820eqrLJJLIIIJLJLI = activitySetting2.LJJLIIIJLJLI()) != null && (c1125720fI7LJII = c1108820eqrLJJLIIIJLJLI.LJII()) != null && c1125720fI7LJII.LJI()) {
            BigAwardServiceImpl.LIZJ().LIZIZ(c1125720fI7LJII, false);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        ActivitySettingCombineModel activitySetting;
        KproActivityResponse activitySetting2;
        C1108820eqr c1108820eqrLJJLIIIJLJLI;
        C1125720fI7 c1125720fI7LJII;
        ActivitySettingCombineModel activitySetting3;
        KproActivityResponse activitySetting4;
        C1108820eqr c1108820eqrLJJLIIIJLJLI2;
        SettingCombineModel it = (SettingCombineModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SettingCombineDataModel data = it.getData();
        C1107600eot c1107600eotLIZLLL = null;
        if (data != null && (activitySetting3 = data.getActivitySetting()) != null && (activitySetting4 = activitySetting3.getActivitySetting()) != null && (c1108820eqrLJJLIIIJLJLI2 = activitySetting4.LJJLIIIJLJLI()) != null) {
            c1107600eotLIZLLL = c1108820eqrLJJLIIIJLJLI2.LIZLLL();
        }
        ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
        if (iCoinStrategyParamsServiceLIZ != null) {
            iCoinStrategyParamsServiceLIZ.eventTfeCoinConf(c1107600eotLIZLLL);
        }
        SettingCombineDataModel data2 = it.getData();
        if (data2 != null && (activitySetting = data2.getActivitySetting()) != null && (activitySetting2 = activitySetting.getActivitySetting()) != null && (c1108820eqrLJJLIIIJLJLI = activitySetting2.LJJLIIIJLJLI()) != null && (c1125720fI7LJII = c1108820eqrLJJLIIIJLJLI.LJII()) != null && c1125720fI7LJII.LJI()) {
            BigAwardServiceImpl.LIZJ().LIZIZ(c1125720fI7LJII, false);
        }
        return it;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        final ContextProviderFactory it = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ?? arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(DefaultBridges.LIZIZ(it));
            arrayList2.addAll(DefaultBridges.LIZLLL(it));
            arrayList2.addAll(DefaultBridges.LIZJ(it));
            arrayList2.addAll(CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1506330pC0(it) { // from class: X.0fqN
                public final String a = "ttcjpay.closeCallback";

                @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final String getName() {
                    return this.a;
                }

                @Override // X.AbstractC1506330pC0
                public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    Context context = getContext();
                    if (context == null) {
                        return;
                    }
                    TTCJPayUtils.Companion.getInstance().executeCloseAndCallback(context, "", params);
                }
            }));
            arrayList.addAll(arrayList2);
            arrayList.add(new AbstractC1506330pC0(it) { // from class: X.0pC5
                public final String a;
                public IBridgeMethod.Access b;
                public final C1552050qNk c;

                @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final IBridgeMethod.Access getAccess() {
                    return this.b;
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final String getName() {
                    return this.a;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
                public final void setAccess(IBridgeMethod.Access access) {
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Type inference failed for: r0v3, types: [X.0qNk] */
                {
                    super(it);
                    Intrinsics.checkNotNullParameter(it, "contextProviderFactory");
                    this.a = "fetch";
                    this.b = IBridgeMethod.Access.PROTECT;
                    this.c = new InterfaceC1507720pEF() { // from class: X.0qNk
                        /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
                        @Override // X.InterfaceC1507720pEF
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(X.C1552090qNo r6, X.C1552080qNn r7) {
                            /*
                                r5 = this;
                                com.ss.android.ugc.aweme.hybrid.monitor.ApiRequest r4 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiRequest
                                java.lang.String r3 = r6.LIZIZ
                                java.lang.String r2 = ""
                                if (r3 != 0) goto L9
                                r3 = r2
                            L9:
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                                java.lang.String r1 = r6.LIZ
                                if (r1 != 0) goto L11
                                r1 = r2
                            L11:
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                                org.json.JSONObject r0 = r6.LIZJ
                                if (r0 == 0) goto L21
                                java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                                java.lang.String r0 = "toString(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                            L21:
                                r4.<init>(r3, r1, r2)
                                java.lang.Exception r0 = r7.LIZIZ
                                if (r0 == 0) goto L3c
                                com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException r2 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException
                                java.lang.Exception r1 = r7.LIZIZ
                                java.lang.String r0 = "e"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                java.lang.String r0 = "network_error"
                                r2.<init>(r0, r1)
                            L36:
                                X.0pC5 r0 = r5.LIZ
                                r0.getClass()
                                return
                            L3c:
                                org.json.JSONObject r0 = r7.LIZ
                                if (r0 == 0) goto L36
                                java.lang.String r1 = "message"
                                boolean r0 = r0.has(r1)
                                if (r0 == 0) goto L69
                                org.json.JSONObject r0 = r7.LIZ
                                java.lang.String r1 = r0.optString(r1)
                                java.lang.String r0 = "success"
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                                if (r0 != 0) goto L69
                            L56:
                                com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException r2 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException
                                java.lang.Exception r1 = new java.lang.Exception
                                org.json.JSONObject r0 = r7.LIZ
                                java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                                r1.<init>(r0)
                                java.lang.String r0 = "api_error"
                                r2.<init>(r0, r1)
                                goto L36
                            L69:
                                org.json.JSONObject r0 = r7.LIZ
                                java.lang.String r1 = "code"
                                boolean r0 = r0.has(r1)
                                if (r0 == 0) goto L7c
                                org.json.JSONObject r0 = r7.LIZ
                                int r0 = r0.optInt(r1)
                            L79:
                                if (r0 == 0) goto L36
                                goto L56
                            L7c:
                                org.json.JSONObject r0 = r7.LIZ
                                java.lang.String r1 = "status_code"
                                boolean r0 = r0.has(r1)
                                if (r0 == 0) goto L8d
                                org.json.JSONObject r0 = r7.LIZ
                                int r0 = r0.optInt(r1)
                                goto L79
                            L8d:
                                org.json.JSONObject r0 = r7.LIZ
                                java.lang.String r1 = "statusCode"
                                boolean r0 = r0.has(r1)
                                if (r0 == 0) goto L36
                                org.json.JSONObject r0 = r7.LIZ
                                int r0 = r0.optInt(r1)
                                goto L79
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1552050qNk.LIZ(X.0qNo, X.0qNn):void");
                        }
                    };
                }

                @Override // X.AbstractC1506330pC0
                public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    try {
                        C1507710pEE.LIZIZ(getWebJsMsg(params), params.optJSONObject("res"), getJsBridge(), new InterfaceC1506450pCC() { // from class: X.0pC6
                            @Override // X.InterfaceC1506450pCC
                            public final void LIZ(JSONObject jSONObject) throws JSONException {
                                if (jSONObject.has("response")) {
                                    jSONObject.put("raw", jSONObject.optJSONObject("response"));
                                }
                                iReturn.onRawSuccess(jSONObject);
                            }
                        }, this.c).execute();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com2.ecf9", "h", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            callResult.value = arrayList;
        }
        return (List) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Function0 _blk = (Function0) obj;
        Intrinsics.checkNotNullParameter(_blk, "_blk");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEPickFrameSceneVEAsyncCallbackConfig: ");
        Setting setting = Setting.INSTANCE;
        Boolean bool = Boolean.FALSE;
        Object obj2 = ExperimentEntityUtiilKt.setting("pick_frame_secene_async_ve_callback", Boolean.class, bool, setting.isSticky());
        if (obj2 == null) {
            Intrinsics.throwNpe();
        }
        sb.append(((Boolean) obj2).booleanValue());
        C765610Tts.LIZ("PickFrameScene", StringBuilderCache.release(sb));
        Object obj3 = ExperimentEntityUtiilKt.setting("pick_frame_secene_async_ve_callback", Boolean.class, bool, setting.isSticky());
        if (obj3 == null) {
            Intrinsics.throwNpe();
        }
        if (((Boolean) obj3).booleanValue()) {
            ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS856S0100000_25(_blk, (Function0<Unit>) 317), 31, null);
        } else {
            _blk.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1143800flH c1143800flHLJIJJ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (UnLoginAwardTask.LIZIZ && !AccountProxyService.userService().isLogin() && !UnLoginAwardTask.LJIIIIZZ) {
            InterfaceC1132510fT4 interfaceC1132510fT4 = (InterfaceC1132510fT4) GoldPendantService.INSTANCE.query(InterfaceC1132510fT4.class);
            if (interfaceC1132510fT4 != null) {
                interfaceC1132510fT4.LLLIZZ(C817760Vvn.LJFF(R.string.__res_0x7f116b44), 2000L, PendantTipsType.DEFAULT, true);
            }
            UnLoginAwardTask.LJIIIZ = true;
            UnLoginAwardTask.LJIIIIZZ = true;
            C1143870flO.LIZ().LIZLLL("key_has_show_coin_tips", true);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "UnLoginAwardTask_checkPendantTips");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0fVT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TransmitHandler transmitHandler2 = UnLoginAwardTask.LIZ;
                    UnLoginAwardTask.LJIIIZ = false;
                }
            }, 2300L);
        }
        C1133640fUt c1133640fUt = (C1133640fUt) c1139710feg.LIZ();
        if (c1133640fUt != null && (c1143800flHLJIJJ = c1133640fUt.LJIJJ()) != null) {
            UnLoginAwardTask.LIZJ(c1143800flHLJIJJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String strLJIJ;
        C1107600eot c1107600eotLIZLLL;
        KproActivityResponse response = (KproActivityResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ALog.i("ActivitySettingsColdLaunchManager", "separateActivitySettingRequest success");
        C1108820eqr c1108820eqrLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI != null && (c1107600eotLIZLLL = c1108820eqrLJJLIIIJLJLI.LIZLLL()) != null) {
            strLJIJ = c1107600eotLIZLLL.LJIJ();
        } else {
            strLJIJ = null;
        }
        if (Intrinsics.areEqual(strLJIJ, "pendant")) {
            CoinGlobalManager.LIZ().eventShowFunnel("get_coin_conf", "activity_settings");
        }
        boolean z = ActivitySettingsColdLaunchManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state_separate_activity_success_count_");
        sb.append(ActivitySettingsColdLaunchManager.LIZLLL);
        ActivitySettingsColdLaunchManager.LIZ(StringBuilderCache.release(sb));
        KproPopupRequestManager.LIZ().onActivitySettingSucceed(response);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        CountDownTimer countDownTimer;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual((Boolean) obj, bool)) {
            if (Intrinsics.areEqual(C1133560fUl.LIZIZ.getValue(), bool)) {
                PlayletTabCountDownManager.LIZ.getClass();
                PlayletTabCountDownManager.LIZIZ();
            }
        } else {
            PlayletTabCountDownManager.LIZ.getClass();
            C1129840fOl.LIZJ("PlayletTabCountDownManager", "pauseTimer is called.");
            CountDownTimer countDownTimer2 = PlayletTabCountDownManager.LIZIZ;
            if (countDownTimer2 == null || !countDownTimer2.isRunning() || ((countDownTimer = PlayletTabCountDownManager.LIZIZ) != null && countDownTimer.isPaused())) {
                C1129840fOl.LIZJ("PlayletTabCountDownManager", "pauseTimer to cancelTimer.");
                C1129840fOl.LIZJ("PlayletTabCountDownManager", "cancelTimer is called.");
                CountDownTimer countDownTimer3 = PlayletTabCountDownManager.LIZIZ;
                if (countDownTimer3 != null) {
                    countDownTimer3.cancel();
                }
            } else {
                CountDownTimer countDownTimer4 = PlayletTabCountDownManager.LIZIZ;
                if (countDownTimer4 != null) {
                    countDownTimer4.pause();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1133660fUv c1133660fUvLIZ;
        C1133750fV4 c1133750fV4LJI;
        C1133660fUv c1133660fUvLIZ2;
        Integer numLJI;
        C943390aY2 c943390aY2 = (C943390aY2) obj;
        PlayletTabCountDownManager.LIZ.getClass();
        PlayletTabCountDownManager.LIZLLL(0.0f);
        if (c943390aY2 != null && (c1133660fUvLIZ2 = c943390aY2.LIZ()) != null) {
            int iLIZIZ = c1133660fUvLIZ2.LIZIZ();
            C1133560fUl.LIZLLL.setValue(Long.valueOf(iLIZIZ * 1000));
            C1138310fcQ c1138310fcQLIZ = c943390aY2.LIZ().LIZ();
            if (c1138310fcQLIZ != null && (numLJI = c1138310fcQLIZ.LJI()) != null) {
                int iIntValue = numLJI.intValue();
                MutableLiveData<Boolean> mutableLiveData = C1133560fUl.LIZIZ;
                boolean z = true;
                if (iIntValue == 1 || iLIZIZ <= 0) {
                    z = false;
                }
                mutableLiveData.setValue(Boolean.valueOf(z));
            }
        }
        C1133560fUl.LJ.setValue(c943390aY2);
        C1133560fUl.LIZ.setValue(Boolean.TRUE);
        C1129840fOl.LIZJ("PlayletTabCountDownManager", "onSuccess is called.");
        if (c943390aY2 != null && (c1133660fUvLIZ = c943390aY2.LIZ()) != null && (c1133750fV4LJI = c1133660fUvLIZ.LJI()) != null) {
            C1133740fV3.LIZ("ug_import_show", c1133750fV4LJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            List<String> listLJFF = PopViewManager.LJFF();
            CrashlyticsWrapper.log(4, "UserDialogReportHelper", "appEnterBackground called with: isBackground = " + bool + ", showingPopupList = " + listLJFF);
            String popupId = (String) CollectionsKt___CollectionsKt.lastOrNull((List) listLJFF);
            if (popupId != null && popupId.length() != 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("action_type", "enter_background");
                    jSONObject.put("scene_type", "alert");
                    jSONObject.put("scene_event_id", popupId);
                    Intrinsics.checkNotNullParameter(popupId, "popupId");
                    jSONObject.put("session_id", C1110100esv.b.get(popupId));
                    jSONObject.put("extra_params", "{}");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.use55.UserDialogReportHelper$init$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(th);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("user_behavior_monitor", jSONObject, "com.bytedance.android.ug.legacy.userdialog.UserDialogReportHelper", "com.bytedance.android.ug.legacy.userdialog.UserDialogReportHelper$init$1", "invoke", "(Ljava/lang/Boolean;)V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:24:0x005a, B:26:0x0066, B:28:0x006e, B:29:0x0072, B:31:0x007e), top: B:59:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ef A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$368(kotlin.jvm.internal.AFLambdaS383S0000000_25 r6, java.lang.Object r7) {
        /*
            X.0feg r7 = (X.C1139710feg) r7
            int r0 = r7.LIZIZ()
            java.lang.String r2 = "FeedPopupManager"
            if (r0 != 0) goto L85
            java.lang.Object r0 = r7.LIZ()
            if (r0 == 0) goto L85
            X.0b3q r0 = com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager.LIZ
            java.lang.Object r0 = r7.LIZ()
            X.0b3q r0 = (X.C963110b3q) r0
            com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager.LIZ = r0
            java.lang.String r0 = "Cold start data saved successfully"
            X.C1160410gC4.LIZJ(r2, r0)
            X.0b3q r0 = com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager.LIZ
            X.0b3q r0 = com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager.LIZ
            java.lang.String r4 = "UniversalPopup"
            r7 = 0
            if (r0 == 0) goto L57
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L57
            java.util.Iterator r2 = r0.iterator()
        L32:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r6 = r2.next()
            r0 = r6
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct r0 = (com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct) r0
            int r1 = r0.getType()
            r0 = 6
            if (r1 != r0) goto L32
        L46:
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct r6 = (com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct) r6
            if (r6 == 0) goto L58
            java.lang.String r0 = r6.getNoStdPopup()
        L4e:
            com.bytedance.ug.sdk.luckydog.api.window.PopupModel r5 = com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager.LJ(r0)
            if (r5 == 0) goto Lb7
            goto L5a
        L55:
            r6 = r7
            goto L46
        L57:
            r6 = r7
        L58:
            r0 = r7
            goto L4e
        L5a:
            com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils$Utils r1 = com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils.Utils.INSTANCE     // Catch: java.lang.Throwable -> L99
            java.lang.String r0 = r5.getExtra()     // Catch: java.lang.Throwable -> L99
            org.json.JSONObject r3 = r1.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> L99
            if (r3 == 0) goto L7e
            org.json.JSONObject r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r3, r4)     // Catch: java.lang.Throwable -> L99
            java.lang.String r1 = "rc_extra"
            if (r6 == 0) goto L83
            java.util.Map r0 = r6.getLogExtra()     // Catch: java.lang.Throwable -> L99
        L72:
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L99
            r3.put(r4, r2)     // Catch: java.lang.Throwable -> L99
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: java.lang.Throwable -> L99
            if (r0 != 0) goto La9
        L7e:
            java.lang.String r0 = r5.getExtra()     // Catch: java.lang.Throwable -> L99
            goto La9
        L83:
            r0 = r7
            goto L72
        L85:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "请求失败 "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1160410gC4.LIZJ(r2, r0)
            goto Lec
        L99:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.go.api.IncentiveFeedPopupManager"
            java.lang.String r0 = "setPolarisLynxModel"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = r5.getExtra()
        La9:
            r5.LIZJ(r0)
            if (r6 == 0) goto Lf1
            java.lang.String r0 = r6.getReportPopUrl()
        Lb2:
            r5.LJJIJL = r0
            X.C204985152u.LIZJ(r5)
        Lb7:
            X.0b3q r0 = com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager.LIZ
            X.0b3q r0 = com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager.LIZ
            if (r0 == 0) goto Le3
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto Le3
            java.util.Iterator r3 = r0.iterator()
        Lc7:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lef
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct r0 = (com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct) r0
            int r1 = r0.getType()
            r0 = 7
            if (r1 != r0) goto Lc7
        Ldb:
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct r2 = (com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct) r2
            if (r2 == 0) goto Le3
            java.lang.String r7 = r2.getNoStdPopup()
        Le3:
            com.bytedance.ug.sdk.luckydog.api.window.PopupModel r0 = com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager.LJ(r7)
            if (r0 == 0) goto Lec
            X.C204986152v.LJ(r0)
        Lec:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lef:
            r2 = r7
            goto Ldb
        Lf1:
            r0 = r7
            goto Lb2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS383S0000000_25.invoke$368(kotlin.jvm.internal.AFLambdaS383S0000000_25, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        List<PopupStruct> listLIZ;
        Object next;
        Map<String, String> linkedHashMap;
        C1139710feg response = (C1139710feg) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        int errorCode = response.getErrorCode();
        String errorMsg = response.getErrorMsg();
        C963110b3q c963110b3q = (C963110b3q) response.LIZ();
        C1141870fiA c1141870fiA = null;
        if (c963110b3q != null && (listLIZ = c963110b3q.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((PopupStruct) next).getType() == 10) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PopupStruct popupStruct = (PopupStruct) next;
            if (popupStruct != null) {
                C963110b3q c963110b3q2 = IncentiveFeedPopupManager.LIZ;
                C1160410gC4.LIZJ("FeedPopupManager", "parseRedPacketData no std popup ");
                if (popupStruct.getNoStdPopup() != null) {
                    try {
                        C1141870fiA c1141870fiA2 = (C1141870fiA) new Gson().fromJson(popupStruct.getNoStdPopup(), C1141870fiA.class);
                        if (c1141870fiA2 != null) {
                            c1141870fiA2.LJJIJL = popupStruct.getReportPopUrl();
                            Map<String, String> mapLJIIJ = c1141870fiA2.LJIIJ();
                            if (mapLJIIJ == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLJIIJ)) == null) {
                                linkedHashMap = new LinkedHashMap<>();
                            }
                            Map<String, String> logExtra = popupStruct.getLogExtra();
                            if (logExtra != null) {
                                linkedHashMap.putAll(logExtra);
                            }
                            c1141870fiA2.LJJIJ(linkedHashMap);
                            c1141870fiA = c1141870fiA2;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.api.IncentiveFeedPopupManager", "parseRedPacketData", "java/lang/Exception", ProfileManager.VERSION);
                        C1160410gC4.LIZJ("FeedPopupManager", O.C("Failed to parse RedPacketData: ", e.getMessage()));
                    }
                }
            }
        }
        return new C1139710feg(errorCode, errorMsg, c1141870fiA);
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1133640fUt c1133640fUt;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL() && (c1133640fUt = (C1133640fUt) c1139710feg.LIZ()) != null && c1133640fUt.LJJI() && c1133640fUt.LJ() >= 0) {
            int iLJ = c1133640fUt.LJ();
            C1143160fkF c1143160fkFLJIIJJI = c1133640fUt.LJIIJJI();
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null && !currentActivity.isFinishing()) {
                C1143150fkE c1143150fkE = new C1143150fkE();
                c1143150fkE.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f116b26);
                c1143150fkE.LIZIZ = C817760Vvn.LJFF(R.string.__res_0x7f116b25);
                c1143150fkE.LIZJ = iLJ;
                if (c1143160fkFLJIIJJI != null && !TextUtils.isEmpty(c1143160fkFLJIIJJI.LIZ())) {
                    c1143150fkE.LJ = c1143160fkFLJIIJJI.LIZ();
                }
                String str = ProcessBarManager.LIZJ;
                c1143150fkE.LIZLLL = str;
                c1143150fkE.LJI = c1143160fkFLJIIJJI;
                if (!TextUtils.isEmpty(str)) {
                    new StringBuilder();
                    c1143150fkE.LIZLLL = O.C(c1143150fkE.LIZLLL, "&enter_from=newbie_dialog&hide_bar=1&profit_type=cash");
                } else {
                    c1143150fkE.LIZLLL = C1139270fdy.LIZLLL(false, false, false);
                }
                c1143150fkE.LJFF = "new_bie_dialog";
                try {
                    if (c1143160fkFLJIIJJI != null) {
                        if (c1143160fkFLJIIJJI.LIZIZ() == 1) {
                            PolarisMoneyAwardDialogStyle1 polarisMoneyAwardDialogStyle1 = new PolarisMoneyAwardDialogStyle1(currentActivity);
                            polarisMoneyAwardDialogStyle1.initDialog(c1143150fkE);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(polarisMoneyAwardDialogStyle1);
                        } else {
                            PolarisMoneyAwardDialog polarisMoneyAwardDialog = new PolarisMoneyAwardDialog(currentActivity);
                            polarisMoneyAwardDialog.initDialog(c1143150fkE);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(polarisMoneyAwardDialog);
                        }
                    } else {
                        PolarisMoneyAwardDialog polarisMoneyAwardDialog2 = new PolarisMoneyAwardDialog(currentActivity);
                        polarisMoneyAwardDialog2.initDialog(c1143150fkE);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(polarisMoneyAwardDialog2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.new71.new72", "snebiedi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092 A[PHI: r3
      0x0092: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:34:0x0090, B:32:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$502(kotlin.jvm.internal.AFLambdaS383S0000000_25 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetResponse r7 = (com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetResponse) r7
            com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager r0 = com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LIZ
            java.util.List r7 = r7.getWidgetInfoList()
            if (r7 == 0) goto L83
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L83
            com.bytedance.keva.Keva r0 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZ
            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZ
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.lang.String r6 = "already_showed_id"
            java.util.Set r5 = r1.getStringSet(r6, r0)
            java.lang.String r0 = "getStringSet(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            int r4 = r7.size()
            r1 = 0
        L29:
            r3 = 0
            if (r1 >= r4) goto L81
            java.lang.Object r2 = r7.get(r1)
            com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetData r2 = (com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetData) r2
            java.lang.String r0 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZJ(r2)
            boolean r0 = r5.contains(r0)
            if (r0 != 0) goto L7e
            int r0 = r7.size()
            int r0 = r0 + (-1)
            if (r1 != r0) goto L71
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            com.bytedance.keva.Keva r0 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZ
            r0.storeStringSet(r6, r1)
        L4e:
            r1 = 2
            if (r2 == 0) goto L64
            com.bytedance.android.live.base.model.ImageModel r0 = r2.getCover()
            if (r0 != 0) goto L5e
            r0 = 6
            com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LJ(r0, r2)
        L5b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5e:
            com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LIZIZ = r2
            com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LJ(r1, r2)
            goto L5b
        L64:
            com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetData r0 = com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LIZIZ
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LJ(r1, r0)
            goto L5b
        L6c:
            r0 = 5
            com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LJ(r0, r3)
            goto L5b
        L71:
            java.lang.String r0 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZJ(r2)
            r5.add(r0)
            com.bytedance.keva.Keva r0 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZ
            r0.storeStringSet(r6, r5)
            goto L4e
        L7e:
            int r1 = r1 + 1
            goto L29
        L81:
            r2 = r3
            goto L4e
        L83:
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C10HR.LIZ
            java.lang.String r4 = ""
            if (r0 == 0) goto L8f
            java.lang.String r3 = r0.getUid()
            if (r3 != 0) goto L92
        L8f:
            r3 = r4
            if (r0 == 0) goto L99
        L92:
            java.lang.String r0 = r0.getSecUid()
            if (r0 == 0) goto L99
            r4 = r0
        L99:
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            com.bytedance.keva.Keva r0 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.profile.api.CollectTabCategorySortApi r1 = (com.ss.android.ugc.aweme.profile.api.CollectTabCategorySortApi) r1
            io.reactivex.Observable r0 = X.C1113910ez4.LIZIZ(r1, r3, r4)
            io.reactivex.Observable r4 = X.C0G0B.LIZ(r0)
            kotlin.jvm.internal.ALambdaS909S0100000_25 r1 = new kotlin.jvm.internal.ALambdaS909S0100000_25
            r0 = 169(0xa9, float:2.37E-43)
            r1.<init>(r2, r0)
            Y.AConsumerS112S0100000_25 r3 = new Y.AConsumerS112S0100000_25
            r0 = 99
            r3.<init>(r1, r0)
            r0 = 501(0x1f5, float:7.02E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r2
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25
            r0 = 99
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS383S0000000_25.invoke$502(kotlin.jvm.internal.AFLambdaS383S0000000_25, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        String str;
        Pair pair = (Pair) obj;
        BigAwardTaskManger bigAwardTaskManger = BigAwardTaskManger.LIZ;
        C1126590fJW c1126590fJW = (C1126590fJW) pair.getFirst();
        String str2 = (String) pair.getSecond();
        bigAwardTaskManger.getClass();
        Task.callInBackground(new ACallableS412S0100000_25(c1126590fJW, 29));
        switch (str2.hashCode()) {
            case -898102402:
                if (str2.equals("from_fe_lottery")) {
                    C1125700fI5 c1125700fI5 = (C1125700fI5) BigAwardTaskManger.LJIIIZ.getValue();
                    c1125700fI5.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1125700fI5.LIZ = (jCurrentTimeMillis - ((28800000 + jCurrentTimeMillis) % 86400000)) / 86400000;
                    if (BigAwardTaskManger.LIZLLL) {
                        bigAwardTaskManger.LIZIZ();
                        break;
                    }
                }
                break;
            case 80216087:
                if (str2.equals("from_down")) {
                    C1125700fI5 c1125700fI52 = (C1125700fI5) BigAwardTaskManger.LJIIIZ.getValue();
                    c1125700fI52.getClass();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    c1125700fI52.LIZ = (jCurrentTimeMillis2 - ((28800000 + jCurrentTimeMillis2) % 86400000)) / 86400000;
                    break;
                }
                break;
            case 80363653:
                if (str2.equals("from_init")) {
                    C1125700fI5 c1125700fI53 = (C1125700fI5) BigAwardTaskManger.LJIIIZ.getValue();
                    c1125700fI53.getClass();
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    c1125700fI53.LIZ = (jCurrentTimeMillis3 - ((28800000 + jCurrentTimeMillis3) % 86400000)) / 86400000;
                    if (BigAwardTaskManger.LIZLLL) {
                        bigAwardTaskManger.LIZIZ();
                        break;
                    }
                }
                break;
            case 417943919:
                str = "from_fe_lottery_actual";
                str2.equals(str);
                break;
            case 1942599304:
                str = "from_init_actual";
                str2.equals(str);
                break;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        C1127460fKv c1127460fKv;
        C1127460fKv c1127460fKvLIZIZ;
        WeakReference<Activity> weakReference;
        C1128980fNN c1128980fNN;
        C1127460fKv c1127460fKv2;
        String str;
        C1127460fKv c1127460fKv3;
        InterfaceC1128610fMm interfaceC1128610fMm = (InterfaceC1128610fMm) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerSchedulerDebounce realTriggerFloatLayerSchedule ");
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        C1128980fNN c1128980fNN2 = FloatLayerScheduler.k;
        C1127740fLN c1127740fLNLIZJ = null;
        if (c1128980fNN2 != null) {
            c1127460fKv = c1128980fNN2.LIZLLL;
        } else {
            c1127460fKv = null;
        }
        sb.append(c1127460fKv);
        sb.append(' ');
        if (interfaceC1128610fMm != null) {
            c1127460fKvLIZIZ = interfaceC1128610fMm.LIZIZ();
        } else {
            c1127460fKvLIZIZ = null;
        }
        sb.append(c1127460fKvLIZIZ);
        C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
        C1128980fNN c1128980fNN3 = FloatLayerScheduler.k;
        if (c1128980fNN3 != null) {
            weakReference = c1128980fNN3.LIZIZ;
        } else {
            weakReference = null;
        }
        if (interfaceC1128610fMm != null && interfaceC1128610fMm.LIZJ() != null && weakReference != null && (c1128980fNN = FloatLayerScheduler.k) != null && c1128980fNN.LIZLLL != null) {
            Application application = FloatLayerScheduler.b;
            Intrinsics.checkNotNull(application);
            C1128980fNN c1128980fNN4 = FloatLayerScheduler.k;
            if (c1128980fNN4 != null) {
                c1127460fKv2 = c1128980fNN4.LIZLLL;
            } else {
                c1127460fKv2 = null;
            }
            Intrinsics.checkNotNull(c1127460fKv2);
            C1127460fKv c1127460fKvLIZJ = interfaceC1128610fMm.LIZJ();
            Intrinsics.checkNotNull(c1127460fKvLIZJ);
            if (C1127470fKw.LIZIZ(c1127460fKv2, c1127460fKvLIZJ)) {
                str = "Trigger";
            } else {
                str = Scene.SCENE_SERVICE;
            }
            C1128980fNN c1128980fNN5 = FloatLayerScheduler.k;
            if (c1128980fNN5 != null) {
                c1127460fKv3 = c1128980fNN5.LIZLLL;
            } else {
                c1127460fKv3 = null;
            }
            C1127460fKv c1127460fKvLIZIZ2 = interfaceC1128610fMm.LIZIZ();
            InterfaceC1126520fJP interfaceC1126520fJP = FloatLayerScheduler.d;
            if (interfaceC1126520fJP != null) {
                c1127740fLNLIZJ = interfaceC1126520fJP.LIZJ();
            }
            FloatLayerScheduler.LJII(new C1128980fNN(application, weakReference, str, c1127460fKv3, c1127460fKvLIZIZ2, c1127740fLNLIZJ));
        } else {
            FloatLayerScheduler.LJII(FloatLayerScheduler.k);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) {
        HashMap<String, C032B> mapLIZ;
        String strLIZ;
        String strLIZ2;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null) {
            C1135420fXl.LIZ("requestEnhanceInfo success");
            C608402It c608402It = (C608402It) c1139710feg.LIZ();
            if (c608402It != null && (mapLIZ = c608402It.LIZ()) != null) {
                for (Map.Entry<String, C032B> entry : mapLIZ.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && entry.getValue() != null) {
                        ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap = EnhanceVideoInfoManager.LIZ;
                        C032B value = entry.getValue();
                        String str = "";
                        if (value == null || (strLIZ = value.LIZ()) == null) {
                            strLIZ = "";
                        }
                        List listLIZ = EnhanceVideoInfoManager.LIZ(strLIZ);
                        if (listLIZ == null) {
                            TypeIntrinsics.asMutableMap(EnhanceVideoInfoManager.LIZ).remove(entry.getKey());
                        } else {
                            String key = entry.getKey();
                            if (key == null) {
                                key = "";
                            }
                            C032B value2 = entry.getValue();
                            if (value2 != null && (strLIZ2 = value2.LIZ()) != null) {
                                str = strLIZ2;
                            }
                            EnhanceVideoInfoManager.LJIIIIZZ(key, str, listLIZ);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.07mQ, java.lang.Long, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS383S0000000_25 aFLambdaS383S0000000_25, Object obj) throws NumberFormatException {
        C1104920ekZ c1104920ekZ;
        String strLJI;
        ArrayList arrayList;
        String strLJI2;
        String strLJIIIIZZ;
        C1104960ekd c1104960ekdLIZ;
        int i;
        float f;
        String strLIZIZ;
        String strLIZ;
        C1104940ekb c1104940ekbLIZLLL;
        C1104970eke c1104970ekeLIZIZ;
        long jLongValue;
        Long lLIZ;
        Long lLIZJ;
        C2338508zE originResponse = (C2338508zE) obj;
        Intrinsics.checkNotNullParameter(originResponse, "originResponse");
        C1104950ekc c1104950ekcLIZ = originResponse.LIZ();
        ?? r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        if (c1104950ekcLIZ != null && (c1104940ekbLIZLLL = c1104950ekcLIZ.LIZLLL()) != null && (c1104970ekeLIZIZ = c1104940ekbLIZLLL.LIZIZ()) != null) {
            String strLIZIZ2 = c1104970ekeLIZIZ.LIZIZ();
            String strLIZJ = c1104970ekeLIZIZ.LIZJ();
            String strLIZ2 = c1104970ekeLIZIZ.LIZ();
            if (strLIZ2 == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1104940ekb c1104940ekbLIZLLL2 = c1104950ekcLIZ.LIZLLL();
                long jLongValue2 = 0;
                if (c1104940ekbLIZLLL2 != null && (lLIZJ = c1104940ekbLIZLLL2.LIZJ()) != null) {
                    jLongValue = lLIZJ.longValue();
                } else {
                    jLongValue = 0;
                }
                linkedHashMap.put("start_time", Long.valueOf(jLongValue));
                C1104940ekb c1104940ekbLIZLLL3 = c1104950ekcLIZ.LIZLLL();
                if (c1104940ekbLIZLLL3 != null && (lLIZ = c1104940ekbLIZLLL3.LIZ()) != null) {
                    jLongValue2 = lLIZ.longValue();
                }
                linkedHashMap.put("end_time", Long.valueOf(jLongValue2));
                strLIZ2 = GsonUtil.toJson(linkedHashMap);
            }
            int i2 = 0;
            long j = 0;
            c1104920ekZ = new C1104920ekZ(strLIZIZ2, null, strLIZJ, new C1104680ekB(i2, i2, r12, r12, 15, r12), new C1104930eka(i2, i2, i2, i2, 15, r12), new C1104930eka(0, 0, 0, 0), new C1104860ekT(j, j, r12, 7, r12), strLIZ2, new C1104870ekU(r12, r12, 3, r12), new C1105020ekj(0, 0), new C1105020ekj(0, 0), false, 1);
        } else {
            c1104920ekZ = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (c1104950ekcLIZ != null && (strLJIIIIZZ = c1104950ekcLIZ.LJIIIIZZ()) != null && StringExtKt.isNotNullOrEmpty(strLJIIIIZZ) && (c1104960ekdLIZ = c1104950ekcLIZ.LIZ()) != null) {
            ?? arrayList2 = new ArrayList();
            Integer numLIZIZ = c1104960ekdLIZ.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 2) {
                i = 10000;
            } else {
                i = 100;
            }
            String strLIZ3 = c1104960ekdLIZ.LIZ();
            if (strLIZ3 != null) {
                f = Float.parseFloat(strLIZ3);
            } else {
                f = 0.0f;
            }
            arrayList2.add(new C1105140ekv(c1104960ekdLIZ.LIZJ(), Integer.valueOf((int) (f * i)), c1104960ekdLIZ.LIZIZ()));
            objectRef.element = arrayList2;
            ?? arrayList3 = new ArrayList();
            String strLJIIIIZZ2 = c1104950ekcLIZ.LJIIIIZZ();
            String strLJII = c1104950ekcLIZ.LJII();
            String strLJ = c1104950ekcLIZ.LJ();
            C02IC c02icLIZJ = c1104950ekcLIZ.LIZJ();
            if (c02icLIZJ != null) {
                strLIZIZ = c02icLIZJ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            C02IC c02icLIZJ2 = c1104950ekcLIZ.LIZJ();
            if (c02icLIZJ2 != null) {
                strLIZ = c02icLIZJ2.LIZ();
            } else {
                strLIZ = null;
            }
            r12 = 0;
            arrayList3.add(new C1105170eky(GsonUtil.toJson(c1104950ekcLIZ.LIZIZ()), new C970070bF4(null, new C962840b3P(strLIZIZ, strLIZ), null, strLJ, null, null, null, strLJII, strLJIIIIZZ2), (ArrayList) objectRef.element, null, null, null));
            objectRef2.element = arrayList3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("instanceList ");
        sb.append(objectRef2.element);
        ALog.i("TaskSubmitter", StringBuilderCache.release(sb));
        if (c1104950ekcLIZ != null) {
            strLJI = c1104950ekcLIZ.LJI();
        } else {
            strLJI = r12;
        }
        if (StringExtKt.isNotNullOrEmpty(strLJI)) {
            arrayList = new ArrayList();
            if (c1104950ekcLIZ != null) {
                strLJI2 = c1104950ekcLIZ.LJI();
            } else {
                strLJI2 = r12;
            }
            Intrinsics.checkNotNull(strLJI2);
            arrayList.add(strLJI2);
        } else {
            arrayList = r12;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("schemaList ");
        sb2.append(arrayList);
        ALog.i("TaskSubmitter", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("provideTask ");
        sb3.append(c1104920ekZ);
        ALog.i("TaskSubmitter", StringBuilderCache.release(sb3));
        ArrayList arrayList4 = (ArrayList) objectRef2.element;
        C1104950ekc c1104950ekcLIZ2 = originResponse.LIZ();
        String strLJFF = r12;
        if (c1104950ekcLIZ2 != null) {
            strLJFF = c1104950ekcLIZ2.LJFF();
        }
        return new C1104580ek1(new C1104590ek2(strLJFF, arrayList, null, arrayList4, null, null, null, c1104920ekZ, null), originResponse.LIZIZ());
    }
}
