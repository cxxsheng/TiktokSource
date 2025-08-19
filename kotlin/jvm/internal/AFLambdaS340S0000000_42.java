package kotlin.jvm.internal;

import X.C01O3;
import X.C037G;
import X.C0AA1;
import X.C0T5W;
import X.C0USM;
import X.C0W7D;
import X.C1087750eIs;
import X.C1108130epk;
import X.C1378505Ky;
import X.C1527260pjl;
import X.C1566205xx;
import X.C15AS;
import X.C15BT;
import X.C15G8;
import X.C15HP;
import X.C15HQ;
import X.C15IL;
import X.C15L4;
import X.C15LE;
import X.C15NG;
import X.C15OS;
import X.C15X2;
import X.C15XZ;
import X.C16BA;
import X.C16IT;
import X.C16IU;
import X.C16IV;
import X.C16IY;
import X.C16M7;
import X.C16NF;
import X.C1740710vI2;
import X.C1831510xeU;
import X.C1838840xqJ;
import X.C1886380z4z;
import X.C1900440zRf;
import X.C1902970zVk;
import X.C1909210zfo;
import X.C1914050znc;
import X.C19588611dh;
import X.C197301121g;
import X.C2009007nB;
import X.C20539915Is;
import X.C20540015It;
import X.C20548115Lw;
import X.C20549215Mh;
import X.C20577115Xa;
import X.C20605015dF;
import X.C2061607vf;
import X.C20618015fL;
import X.C20618515fQ;
import X.C20632215hd;
import X.C20640015it;
import X.C20642415jH;
import X.C20642515jI;
import X.C20643715jU;
import X.C20662015mR;
import X.C20670015nj;
import X.C20687615qZ;
import X.C20708515tw;
import X.C20834716Yc;
import X.C20845116as;
import X.C20861516dW;
import X.C778902uG;
import X.C779480Ub9;
import X.InterfaceC1014830cPG;
import X.InterfaceC1488670ojW;
import X.InterfaceC1492840oqF;
import X.InterfaceC1511230pJu;
import X.InterfaceC1527280pjn;
import X.InterfaceC20522815Cd;
import X.InterfaceC20659715m4;
import X.InterpolatorC300840Bjz;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper;
import com.bytedance.android.ug.expore.cleartips.CacheClearTipsView;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingManagerSubSwitchExperiment;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.store.statement.BusinessStatements;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.aweme.slides.ab.PhotoFlowSupportAnchorTypeConfig;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.ILifeBulletService;
import com.bytedance.locallife.host.ILifeGeckoInitService;
import com.bytedance.locallife.host.ILifeHostPerfService;
import com.bytedance.locallife.host.ILifeHostService;
import com.bytedance.locallife.host.ILifeLiveHostService;
import com.bytedance.locallife.host.LifeHostLiveService;
import com.bytedance.locallife.host.LifeHostPerfService;
import com.bytedance.locallife.host.LifeHostService;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.pdp.container.GoodsDetailFragmentInstanceUtil;
import com.bytedance.locallife.pdp.img.GDImagePreloadOptions;
import com.bytedance.locallife.pdp.settings.GoodsDetailImagePreloadToMemAB;
import com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.fragment.PoiFragmentDelegate;
import com.bytedance.locallife.poi.utils.backtopage.PageStackLifecycle;
import com.bytedance.locallife.poi.utils.backtopage.PoiPageControl;
import com.bytedance.locallife.sdk.LocalLifeSdk;
import com.bytedance.locallife.service.LocalLifePdpService;
import com.bytedance.locallife.service.LocalLifeRateService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.backflow.command.task.ToolsPluginServiceTask;
import com.ss.android.ugc.aweme.backflow.experiment.ShareTokenSettings;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.base.NearbyUgcDetailApi;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryApi;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.ab.AIGuideLynxFullPageExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.ab.ECAIGuideABExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.IGuideNetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.OpType;
import com.ss.android.ugc.aweme.commerce.sdk.share.ECShareMonitorService;
import com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeReturnService;
import com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeShareService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.experiment.CreativeStickerDefaultAnchorTag;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.ab.GuideMayaMainMangoSetting;
import com.ss.android.ugc.aweme.im.ab.IMMayaColdLaunchPushGuideExp;
import com.ss.android.ugc.aweme.im.abtest.AbTestOpenPushPopupWindow;
import com.ss.android.ugc.aweme.im.abtest.ImChatTogetherReportSettings;
import com.ss.android.ugc.aweme.im.abtest.ImPresentStateConfig;
import com.ss.android.ugc.aweme.im.api.GuideMayaApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net.ReservationApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatActionStatusReport;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ImContinuesChatOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneUnreadTipsBubbleIntervalSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.CloseFriendPushDialogExitSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCFConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContinuesChatReportSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushGuideBannerSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingFriendRemindOpenConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.api.LiveAdvancedNoticeApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsAuthorityApi;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.ImTabBannerConfig;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetMonitorInterceptor;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.IImSkyEyeApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.chatbar.IImSkyEyeChatBarApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.IImSkyEyeGlobalApi;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsStyle1;
import com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsStyle2;
import com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsStyle3;
import com.ss.android.ugc.aweme.im.streak.fake.net.StreakFakeNetApi;
import com.ss.android.ugc.aweme.im.streak.net.StreakApi;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetSetting;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakShowReportSettings;
import com.ss.android.ugc.aweme.im.streak.settings.StreakLabelClickSettings;
import com.ss.android.ugc.aweme.im.zoom.Field;
import com.ss.android.ugc.aweme.innerpush.pull.PsortPushApi;
import com.ss.android.ugc.aweme.innerpush.pull.PsortPushApiHelper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legou.biz.api.FontModeSyncServiceDefaultImpl;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.map.impl.MapService;
import com.ss.android.ugc.aweme.memories.cloudAlbum.LocalAlbumEntranceRequest;
import com.ss.android.ugc.aweme.message.widget.popview.IMMayaNoticePermissionApplyRetrieveSettings;
import com.ss.android.ugc.aweme.music.network.MusicAPIServiceImpl;
import com.ss.android.ugc.aweme.music.network.SearchMusicApiRx;
import com.ss.android.ugc.aweme.music.network.TeenMusicInterceptor;
import com.ss.android.ugc.aweme.music.network.api.MusicNetworkApi;
import com.ss.android.ugc.aweme.openplatform.model.CustomUserModel;
import com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment;
import com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper;
import com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiDitoTranslucentSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiFixAutoOpenLynxPopupSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiPublishLynxSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiRequestRecommendSetting;
import com.ss.android.ugc.aweme.poi.player.photo.SlidesPhotosViewConfig;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.utils.PoiBusinessAreaAwemeCacheController;
import com.ss.android.ugc.aweme.qrcode.web.ImplicitCodeParserApi;
import com.ss.android.ugc.aweme.routercheck.SchemaCheckPoiMapper;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService;
import com.ss.android.ugc.aweme.setting.AlgorithmReportData;
import com.ss.android.ugc.aweme.setting.AlgorithmReportSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.DetailCameraFilterSceneSetting;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.LocalQrChannel;
import com.ss.android.ugc.aweme.share.social.relation.UserShareQRHelper;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPageChoosePanelItemTextConfig;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPageChosenItemTextConfig;
import com.ss.android.ugc.aweme.tc21.api.TCShareCommandApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.awemepushapi.settings.PushMediaGuideExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.large_font_mode_impl.cache.ColdBootAbReader;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontHotSwitchExp;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontStatus;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import okhttp3.MediaType;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AFLambdaS340S0000000_42 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(361);
    public final int $t;

    public static AFLambdaS340S0000000_42 get$arr$(int i) {
        AFLambdaS340S0000000_42 aFLambdaS340S0000000_42 = (AFLambdaS340S0000000_42) arr$.get(i);
        if (aFLambdaS340S0000000_42 != null) {
            return aFLambdaS340S0000000_42;
        }
        arr$.compareAndSet(i, null, new AFLambdaS340S0000000_42(i));
        return (AFLambdaS340S0000000_42) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        Lazy lazy = BusinessStatements.LIZ;
        return MapsKt__MapsKt.mapOf(TuplesKt.to("bpea-account_login_aweme_authorize", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.ss.android.ugc.aweme.lite\", \"com.ss.android.ugc.aweme\"]}}")), TuplesKt.to("bpea-account_login_qq_authorize", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mobileqq\"]}}")), TuplesKt.to("bpea-account_login_toutiao_authorize", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.ss.android.article.news\"]}}")), TuplesKt.to("bpea-account_login_wechat_authorize", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\"]}}")), TuplesKt.to("bpea-account_login_weibo_authorize", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.sina.weibo\"]}}")), TuplesKt.to("bpea-account_login_xigua_authorize", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.ss.android.article.video\"]}}")), TuplesKt.to("bpea-ad_alipay_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-ad_download_amplans", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"market\", \"mimarket\"], \"action\": [\"android.intent.action.VIEW\"], \"target_pkg\": [\"com.heytap.browser\"]}}")), TuplesKt.to("bpea-ad_download_applink", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-ad_download_market", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"market\", \"appmarket\", \"mimarket\", \"vivomarket\", \"gomarket\", \"oppomarket\", \"opos\", \"samsungapps\", \"mstore\"]}}")), TuplesKt.to("bpea-ad_open_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-ad_open_browser_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-ad_two_jump_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-ad_web_open_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-app-downloader-appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-appjump_search_synthesis", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-appjump_search_synthesis_no_reconfirm", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-auth_response", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-auto_create_com_alibaba_alibclinkpartner_simple_AppLinkCenter_openUrl_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.taobao.taobao\"]}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_app_APayEntranceActivity_onCreate_android_app_Activity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.eg.android.AlipayGphone\"]}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_app_AuthTask_a_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_app_H5OpenAuthActivity_startActivity_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_app_OpenAuthTask_a_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_app_PayResultActivity_a_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_app_PayTask_a_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_j_d_a_android_app_Activity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.taobao.taobao\"]}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_u_h$d_run_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_u_h$d_run_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_u_h$e_startActivity_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_u_h_a_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.eg.android.AlipayGphone\"]}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_u_h_b_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_u_h_b_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_u_n_a_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_x_d_a_android_app_Activity_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_alipay_sdk_m_x_e$b_onDownloadStart_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"host\": [\"https://t.alipayobjects.com\"], \"target_pkg\": [\"com.eg.android.AlipayGphone\"]}}")), TuplesKt.to("bpea-auto_create_com_amap_api_maps2d_AMapUtils_b_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_amap_api_maps2d_AMapUtils_getLatestAMapApp_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_amap_api_maps2d_AMapUtils_openAMapNavi_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_amap_api_maps2d_AMapUtils_openAMapPoiNearbySearch_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_huawei_hms_kit_awareness_b_HHF_b_android_app_Activity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.huawei.hwid\"]}}")), TuplesKt.to("bpea-auto_create_com_sina_weibo_sdk_auth_BaseSsoHandler_startClientAuth_android_app_Activity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.sina.weibo\"]}}")), TuplesKt.to("bpea-auto_create_com_sina_weibo_sdk_share_WbShareHandler_shareToStory_android_app_Activity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_sina_weibo_sdk_share_WbShareHandler_startClientShare_android_app_Activity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_sina_weibo_sdk_share_WbShareHandler_startWebShare_android_app_Activity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_sina_weibo_sdk_web_client_AuthWebViewClient_needOverLoad_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_sina_weibo_sdk_web_client_ShareWebViewClient_sendSdkResponse_android_app_Activity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_tencent_connect_auth_a$a_shouldOverrideUrlLoading_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_tencent_connect_common_AssistActivity_onCreate_com_tencent_connect_common_AssistActivity_startActivityForResult", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mobileqq\"]}}")), TuplesKt.to("bpea-auto_create_com_tencent_mm_opensdk_channel_MMessageActV2_sendUsingPendingIntent_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"internal\"}}")), TuplesKt.to("bpea-auto_create_com_tencent_mm_opensdk_channel_MMessageActV2_send_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\"]}}")), TuplesKt.to("bpea-auto_create_com_tencent_mm_opensdk_openapi_BaseWXApiImplV10_openWXApp_android_content_Context_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\"]}}")), TuplesKt.to("bpea-awe_jump_to_videocut_template_detail", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"videocut\"], \"path\": [\"videocut://template/detail\", \"videocut://topic/detail\"]}}")), TuplesKt.to("bpea-aweme_hotsoon_draft_external_storage", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-bda_app_link_sdk", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-bpea-cjpay_android_alipay", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.eg.android.AlipayGphone\"]}}")), TuplesKt.to("bpea-bpea-cjpay_android_camera", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"action\": [\"android.intent.action.PICK\", \"android.media.action.IMAGE_CAPTURE\", \"android.media.action.VIDEO_CAPTURE\"]}}")), TuplesKt.to("bpea-bpea-cjpay_android_cmb", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"cmbmobilebank\"]}}")), TuplesKt.to("bpea-bpea-cjpay_android_weixin", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"weixin\"]}}")), TuplesKt.to("bpea-bpea-cjpay_android_xbridge_openschema", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-bullet_open_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-campaign_open_app_jsb", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-cjpay_risk_control_phone_state", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_PHONE_STATE\"]}}")), TuplesKt.to("bpea-cloudgame_xground_audio_new_request_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.RECORD_AUDIO\"]}}")), TuplesKt.to("bpea-detail_back_to", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-enterprise_UploadBusinessLicenseActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-familiar_jump_to_home", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"action\": [\"android.intent.action.MAIN\"]}}")), TuplesKt.to("bpea-familiar_scan_permission_read_storage", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-familiar_tab_moment_save_storage_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.WRITE_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-feed_related_article_bottombar_jump_toutiao", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"snssdk143detail\", \"snssdk143video\"], \"host\": [\"snssdk143://search\"]}}")), TuplesKt.to("bpea-feed_related_video_bottombar_jump_xigua", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"snssdk32\"]}}")), TuplesKt.to("bpea-flow_launch_app", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.larus.nova\"]}}")), TuplesKt.to("bpea-gamecp_privacy_url_jump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-im_exchange_location_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.ACCESS_FINE_LOCATION\"]}}")), TuplesKt.to("bpea-im_open_location_navigation", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"path\": [\"amapuri://route/plan\", \"baidumap://map/direction\", \"qqmap://map/routeplan\", \"http://maps.google.com/maps\", \"amapuri://route/plan/\"]}}")), TuplesKt.to("bpea-im_open_random_album", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.WRITE_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-im_open_third_party_share", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mobileqq\", \"com.sina.weibo\", \"com.ss.android.article.news\", \"com.tencent.mm\"]}}")), TuplesKt.to("bpea-im_save_edit_image", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.WRITE_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-in_app_update_apk_install", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"action\": [\"com.android.filemanager.FILE_OPEN\", \"oppo.intent.action.FILE_MEDIA_VIEW\"], \"target_pkg\": [\"com.google.android.packageinstaller\", \"com.android.packageinstaller\", \"com.samsung.android.packageinstaller\", \"com.miui.packageinstaller\"]}}")), TuplesKt.to("bpea-legacy_ad_open_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-likeegg_request_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-live_anchor_preview_camera_and_audio_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.CAMERA\", \"android.permission.RECORD_AUDIO\"]}}")), TuplesKt.to("bpea-live_quick_record_request_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.RECORD_AUDIO\"]}}")), TuplesKt.to("bpea-live_saveHighlightVideoMethod_jsb_storage_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.WRITE_EXTERNAL_STORAGE\", \"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-mgl_storage_com", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-miniapp_ChooseMediaMenu_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_EXTERNAL_STORAGE\", \"android.permission.CAMERA\"]}}")), TuplesKt.to("bpea-miniapp_MIUIPermissionUtils_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"action\": [\"miui.intent.action.APP_PERM_EDITOR\"]}}")), TuplesKt.to("bpea-miniapp_ad_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-miniapp_jumpToBaiduMap_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"path\": [\"baidumap://map/direction\"]}}")), TuplesKt.to("bpea-miniapp_jumpToGaodeMap_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"path\": [\"amapuri://route/plan/\"]}}")), TuplesKt.to("bpea-miniapp_jumpToTencentMap_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"path\": [\"qqmap://map/routeplan\"]}}")), TuplesKt.to("bpea-miniapp_launchApp_startActivity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-minigame_ad_start_activity", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-minigame_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-musician_upload_jsb", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.CAMERA\", \"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-open_common_response", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-permission_tools_moment_camera_storage", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-poi_jump_to_baidu_map", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"path\": [\"baidumap://map/direction\"]}}")), TuplesKt.to("bpea-poi_jump_to_gaode_map", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"path\": [\"androidamap://route/plan\"]}}")), TuplesKt.to("bpea-poi_jump_to_google_map", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"path\": [\"https://maps.google.com/maps\"]}}")), TuplesKt.to("bpea-poi_jump_to_tencent_map", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"path\": [\"qqmap://map/routeplan\"]}}")), TuplesKt.to("bpea-poi_screenshot_share_to_open_wechat", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\"]}}")), TuplesKt.to("bpea-praise_dialog_jump_app_store", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"host\": [\"market://details\", \"samsungapps://ProductDetail\", \"market://comments\", \"oaps://mk/developer/comment\", \"hiapplink://com.huawei.appmarket\"], \"target_pkg\": [\"com.sec.android.app.samsungapps\", \"com.bbk.appstore\", \"com.xiaomi.market\", \"com.oppo.market\", \"com.heytap.market\", \"com.android.vending\", \"com.google.android.gms\", \"com.huawei.appmarket\"]}}")), TuplesKt.to("bpea-praise_dialog_sdk_jump_app_store", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"host\": [\"market://details\", \"samsungapps://ProductDetail\", \"market://comments\", \"oaps://mk/developer/comment\", \"hiapplink://com.huawei.appmarket\"], \"target_pkg\": [\"com.sec.android.app.samsungapps\", \"com.bbk.appstore\", \"com.xiaomi.market\", \"com.oppo.market\", \"com.heytap.market\", \"com.android.vending\", \"com.google.android.gms\", \"com.huawei.appmarket\"]}}")), TuplesKt.to("bpea-related_video_download_xigua_app", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"snssdk32\"]}}")), TuplesKt.to("bpea-related_video_download_xigua_jump_app_store", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"host\": [\"market://details\", \"samsungapps://productDetail\", \"market://comments\", \"oaps://mk/developer/comment\", \"hiapplink://com.huawei.appmarket\"], \"target_pkg\": [\"com.sec.android.app.samsungapps\", \"com.bbk.appstore\", \"com.xiaomi.market\", \"com.oppo.market\", \"com.heytap.market\", \"com.android.vending\", \"com.google.android.gms\", \"com.huawei.appmarket\"]}}")), TuplesKt.to("bpea-related_video_jump_qingtao_app", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"snssdk392139\"]}}")), TuplesKt.to("bpea-rifle_open_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-screen_share_open_third_app", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mobileqq\", \"com.tencent.mm\", \"com.sina.weibo\"]}}")), TuplesKt.to("bpea-share_response", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-third_app_open_url_appjump", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-ttdownloader_sdk", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-ug_appjump_out_app_share_image", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\", \"com.ss.android.article.news\", \"com.sina.weibo\", \"com.tencent.mobileqq\"]}}")), TuplesKt.to("bpea-ug_appjump_out_app_share_image_token", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\", \"com.ss.android.article.news\", \"com.sina.weibo\", \"com.tencent.mobileqq\"]}}")), TuplesKt.to("bpea-ug_appjump_out_app_share_token", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\", \"com.ss.android.article.news\", \"com.sina.weibo\", \"com.tencent.mobileqq\"]}}")), TuplesKt.to("bpea-ug_appjump_out_app_share_video", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\", \"com.ss.android.article.news\", \"com.tencet.mobileqq\", \"com.sina.weibo\"]}}")), TuplesKt.to("bpea-ug_appjump_share_jsb", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"target_pkg\": [\"com.tencent.mm\", \"com.ss.android.article.news\", \"com.tencet.mobileqq\", \"com.sina.weibo\"]}}")), TuplesKt.to("bpea-ug_appjump_share_praise", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"fixed\", \"scheme\": [\"market\"], \"target_pkg\": [\"com.oppo.market\", \"com.tencent.android.qqdownloader\", \"com.qihoo.appstore\", \"com.wandoujia.phoenix2\", \"com.baidu.appsearch\", \"com.sogou.androidtool\", \"com.huawei.appmarket\", \"com.bbk.appstore\", \"com.xiaomi.market\", \"com.meizu.mstore\", \"com.sec.android.app.samsungapps\", \"com.yingyonghui.market\", \"cn.goapk.market\"]}}")), TuplesKt.to("bpea-ug_export_other_app", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")), TuplesKt.to("bpea-upload_business_license_permission", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("permission"), CollectionsKt__CollectionsJVMKt.listOf("permission"), "{\"permission\": {\"permissions\": [\"android.permission.READ_EXTERNAL_STORAGE\"]}}")), TuplesKt.to("bpea-vendor_app_deeplink_jump_back", new C0USM(CollectionsKt__CollectionsJVMKt.listOf("appjump"), CollectionsKt__CollectionsJVMKt.listOf("appjump"), "{\"appjump\": {\"control\": \"dynamic\"}}")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return ColorEffectManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return ColorEffectManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return "-----bindRootView-------";
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return "-----clearInMainThread-------";
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return "-----bindRootView-------";
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return "-----clearInMainThread-------";
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS340S0000000_42(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        CommentPublishHelper.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return NumberFormat.getInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C20708515tw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        Lazy lazy = IMMayaColdLaunchPushGuideExp.LIZ;
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new UserChatActionStatusReport();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new OpenPushContinuesChatStrategy() { // from class: X.15Hx
            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
            public final String LJI() {
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                OpenPushContinuesChatStrategy.LIZ.getClass();
                sb.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb.append(" notShowOpenPushContinuesChatStrategy get getShowReason is invoke !");
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return "empty_chat_streak";
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
            public final void LIZJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                OpenPushContinuesChatStrategy.LIZ.getClass();
                sb.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb.append(" notShowOpenPushContinuesChatStrategy get getBgHeight is invoke !");
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
            public final float LIZLLL(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                OpenPushContinuesChatStrategy.LIZ.getClass();
                sb.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb.append(" notShowOpenPushContinuesChatStrategy get getBgWidth is invoke !");
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return 32.0f;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
            public final Drawable LJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                OpenPushContinuesChatStrategy.LIZ.getClass();
                sb.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb.append(" notShowOpenPushContinuesChatStrategy get getNoticeBg is invoke !");
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return ContextCompat.getDrawable(context, R.drawable.im_continues_chat_push_guide_flame_bg_oval);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
            public final String LJII(Context context) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                OpenPushContinuesChatStrategy.LIZ.getClass();
                sb.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb.append(" notShowOpenPushContinuesChatStrategy get subtittle is invoke !");
                IMLog.LIZJ(StringBuilderCache.release(sb));
                String string = context.getResources().getString(R.string.__res_0x7f114876);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
            public final String LJIIIIZZ(Context context) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                OpenPushContinuesChatStrategy.LIZ.getClass();
                sb.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb.append(" notShowOpenPushContinuesChatStrategy get tittle is invoke !");
                IMLog.LIZJ(StringBuilderCache.release(sb));
                String string = context.getResources().getString(R.string.__res_0x7f114877);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
            public final boolean LIZ(Context context, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                OpenPushContinuesChatStrategy.LIZ.getClass();
                sb.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb.append(" strategy is notShowOpenPushContinuesChatStrategy, so not show ");
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
            public final String LJFF(Context context, Conversation conversation) {
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                OpenPushContinuesChatStrategy.LIZ.getClass();
                sb.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb.append(" notShowOpenPushContinuesChatStrategy get getNoticeText is invoke !");
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return "";
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("fans_group_live_announcement_record", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Keva.getRepo("im_push_guide_banner_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Keva.getRepo("im_push_guide_banner_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return MapService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C16BA();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return LiveHostOuterService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C20618015fL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ml_channel_card_click_guide", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new CustomUserModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Keva.getRepo("pad_continue_play_prompt");
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new RequestLocationPermissionHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C20618515fQ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return C20687615qZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return C20687615qZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return C20687615qZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return C20687615qZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C15X2() { // from class: X.15X3
            @Override // X.C15X2
            public final void LIZ() {
            }

            @Override // X.C15X2
            public final void checkNextEnabled() {
            }

            @Override // X.C15X2
            public final void checkRepeatEnabled() {
            }

            @Override // X.C15X2
            public final void checkTaskEnable() {
            }

            @Override // X.C15X2
            public final void onPlayCompleted() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new PoiBusinessAreaAwemeCacheController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new SchemaCheckPoiMapper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        CacheClearTipsView.b.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        CacheClearTipsView.b.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        UserShareQRHelper.LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new Bundle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C19588611dh();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return MediaType.parse("Content-Type, application/json");
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return LargeFontModeService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Keva.getRepo("ab_repo_cold_boot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return FontModeSyncServiceDefaultImpl.LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return SystemFontScaleHelper.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new Bundle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new Bundle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C16M7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return AccountProxyService.userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new GoodsDetailDialogFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return MediaType.parse("Content-Type, application/json");
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C1087750eIs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C15BT() { // from class: X.15B9
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C15OS(C15OS.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C15OS(C15OS.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ToolsPluginServiceTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C20632215hd("ecom_follow_store_monitor");
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ECShareMonitorService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ECShareBeforeReturnService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new ECShareBeforeShareService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C20662015mR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new InterfaceC20659715m4() { // from class: X.15mG
            @Override // X.InterfaceC20659715m4
            public final void LIZ(SharePackage sharePackage, C20660015m7 c20660015m7, Function1<? super SharePackage, Unit> function1) {
                String string;
                C20661015mH c20661015mHLIZ;
                C20661715mO c20661715mOLIZLLL;
                C20661515mM c20661515mMLIZ;
                String strLIZIZ;
                JSONObject jSONObjectLJ;
                C20661015mH c20661015mHLIZ2;
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("composeSharePackageAfterBeforeShare(),");
                Integer numLIZJ = null;
                if (c20660015m7 != null && (c20661015mHLIZ2 = c20660015m7.LIZ()) != null) {
                    string = c20661015mHLIZ2.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                StringBuilderCache.release(sb);
                Bundle extras = sharePackage.getExtras();
                if (c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null && (c20661715mOLIZLLL = c20661015mHLIZ.LIZLLL()) != null && (c20661515mMLIZ = c20661715mOLIZLLL.LIZ()) != null && (strLIZIZ = c20661515mMLIZ.LIZIZ()) != null && (jSONObjectLJ = C1027390cjW.LJ(strLIZIZ)) != null) {
                    Pair[] pairArr = new Pair[2];
                    C20661515mM c20661515mMLIZ2 = c20660015m7.LIZ().LIZLLL().LIZ();
                    if (c20661515mMLIZ2 != null) {
                        numLIZJ = c20661515mMLIZ2.LIZJ();
                    }
                    pairArr[0] = TuplesKt.to("msgType", numLIZJ);
                    pairArr[1] = TuplesKt.to("msgContent", jSONObjectLJ);
                    extras.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(pairArr))));
                }
                extras.putBoolean("data_ready", true);
                if (function1 != null) {
                    function1.invoke(sharePackage);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new InterfaceC20659715m4() { // from class: X.15m2
            @Override // X.InterfaceC20659715m4
            public final void LIZ(SharePackage sharePackage, C20660015m7 c20660015m7, Function1<? super SharePackage, Unit> function1) throws JSONException {
                C20661015mH c20661015mHLIZ;
                String strLIZ;
                String strLIZ2;
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Bundle extras = sharePackage.getExtras();
                if (c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null && (strLIZ = c20661015mHLIZ.LIZ()) != null && (strLIZ2 = C550160Lb9.LIZ(strLIZ)) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("bcm_share_id", strLIZ2);
                    extras.putString("bcm", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                if (function1 != null) {
                    function1.invoke(sharePackage);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new InterfaceC20659715m4() { // from class: X.15m3
            @Override // X.InterfaceC20659715m4
            public final void LIZ(SharePackage sharePackage, C20660015m7 c20660015m7, Function1<? super SharePackage, Unit> function1) throws JSONException {
                C20661015mH c20661015mHLIZ;
                String strLIZ;
                String strLIZ2;
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Bundle extras = sharePackage.getExtras();
                if (c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null && (strLIZ = c20661015mHLIZ.LIZ()) != null && (strLIZ2 = C550160Lb9.LIZ(strLIZ)) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("bcm_share_id", strLIZ2);
                    extras.putString("bcm", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                if (function1 != null) {
                    function1.invoke(sharePackage);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C20632215hd("ec_tag_detail");
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return IMProxy.get().getFeedPushGuideService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return IMProxy.get().getFeedPushGuideService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audio_text_ui_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_action_bar_mini_app_union", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_download_and_view_doc_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new InterpolatorC300840Bjz(0.22f, 0.0f, 0.2f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        RecyclerView.RecycledViewPool recycledViewPool = new RecyclerView.RecycledViewPool();
        recycledViewPool.setMaxRecycledViews(1, 2);
        recycledViewPool.setMaxRecycledViews(2, 9);
        return recycledViewPool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_message_link_native_page_landing", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (LiveAdvancedNoticeApi) C1831510xeU.LIZIZ(LiveAdvancedNoticeApi.class, Constants.LIZ, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (LiveAdvancedNoticeApi) C1831510xeU.LIZIZ(LiveAdvancedNoticeApi.class, "https://webcast.amemv.com", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (EnterpriseMarketingToolsAuthorityApi) C1831510xeU.LIZIZ(EnterpriseMarketingToolsAuthorityApi.class, Constants.LIZ, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C1108130epk c1108130epk = ImTabBannerConfig.LIZ;
        C1108130epk c1108130epk2 = (C1108130epk) ImTabBannerConfig.LIZIZ.getValue();
        if (c1108130epk2 == null) {
            return ImTabBannerConfig.LIZ;
        }
        return c1108130epk2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_sky_eye_byte_sync_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("share_multi_image_loading_sender_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_social_scene_mob_repair_2", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new LocalQrChannel(C1900440zRf.LJFF(R.string.__res_0x7f1148c4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new DecorateQrChannel(new WechatChannel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new SimpleDateFormat("该抖音码将于yyyy年M月d号HH:mm到期", Locale.getDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new SimpleDateFormat("该抖音码将于yyyy年M月d号到期", Locale.getDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new SimpleDateFormat("该抖音码将于yyyy年M月d号HH:mm到期", Locale.getDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new InterpolatorC300840Bjz(0.37f, 0.0f, 0.63f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_streak_root_view_params_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(IMStreakPetWidgetSetting.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(IMStreakPetWidgetSetting.LIZ().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_large_font_view_zoom_opt_local_class_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new Field(Activity.class, "mApplication");
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new Field(ContextWrapper.class, "mBase");
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new Field(ContextThemeWrapper.class, "mThemeResource");
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20605015dF c20605015dF = new C20605015dF();
        c20605015dF.LIZ = 3;
        return c20605015dF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20605015dF c20605015dF = new C20605015dF();
        c20605015dF.LIZ = 7;
        return c20605015dF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20605015dF c20605015dF = new C20605015dF();
        c20605015dF.LIZ = 2;
        return c20605015dF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20605015dF c20605015dF = new C20605015dF();
        c20605015dF.LIZ = 1;
        return c20605015dF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (LocalAlbumEntranceRequest) MusicAPIServiceImpl.LIZJ().LIZ(LocalAlbumEntranceRequest.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(C20834716Yc.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(C20834716Yc.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (SearchMusicApiRx.API) MusicAPIServiceImpl.LIZJ().LIZ(SearchMusicApiRx.API.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_continued_broadcast", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(C0W7D.LIZ("#0D161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        RecyclerView.RecycledViewPool recycledViewPool = new RecyclerView.RecycledViewPool();
        recycledViewPool.setMaxRecycledViews(0, 30);
        return recycledViewPool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("qrcode_scan_fail_toast", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("visual_close_after_scan", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        EventBusWrapper.post(new C16NF());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (IPublishAnchorExtensionMobService) ServiceManagerExt.getOrNull(IPublishAnchorExtensionMobService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_voip_push_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("push_setting_page_permission_guide", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ColorEffectResManager colorEffectResManager = ColorEffectResManager.LIZ;
        return ColorEffectResManager.LIZIZ(ColorEffectType.EFFECT_BLUE_WEAK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ColorEffectResManager colorEffectResManager = ColorEffectResManager.LIZ;
        return ColorEffectResManager.LIZIZ(ColorEffectType.EFFECT_GREEN_WEAK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ColorEffectResManager colorEffectResManager = ColorEffectResManager.LIZ;
        return ColorEffectResManager.LIZIZ(ColorEffectType.EFFECT_RED_WEAK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ColorEffectResManager colorEffectResManager = ColorEffectResManager.LIZ;
        return ColorEffectResManager.LIZIZ(ColorEffectType.EFFECT_EYE_PROTECTION);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20642415jH c20642415jH = C20642515jI.LIZ;
        return C20642515jI.LIZIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20642415jH c20642415jH = C20642515jI.LIZ;
        return C20642515jI.LIZIZ.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20642415jH c20642415jH = C20642515jI.LIZ;
        return C20642515jI.LIZIZ.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (InterfaceC20522815Cd) C1566205xx.LIZ.LIZIZ(InterfaceC20522815Cd.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("poi_extension_paas_target_control_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
        if (iPoiCreateInstanceServiceLJJJJIZL != null) {
            return iPoiCreateInstanceServiceLJJJJIZL.LJIILLIIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(C20834716Yc.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return ABManager.getInstance().getStringValue(true, "push_setting_receive_whose_notification_mutual_friends_title_key", 31744, "来自朋友");
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return ABManager.getInstance().getStringValue(true, "push_setting_not_receive_notification_confirm_popup_confirm_button_key", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return ABManager.getInstance().getStringValue(true, "push_setting_not_receive_notification_confirm_popup_content_key", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return ABManager.getInstance().getStringValue(true, "push_setting_not_receive_notification_confirm_popup_title_key", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return ABManager.getInstance().getStringValue(true, "push_setting_receive_mutual_friends_notification_confirm_popup_content_key", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        AnchorListService.LJIIIIZZ().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return LargeFontModeService.LIZ().getViewZoomImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return LargeFontModeService.LIZ().getFontMode();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(LargeFontModeService.LIZ().isViewZoomEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Float.valueOf(SystemFontStatus.LIZLLL(SystemFontStatus.LIZJ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Float.valueOf(SystemFontScaleHelper.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(EComABUtils.getControllerCacheCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return LiveLifeSaaSUtil.LIZLLL().getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        HostServiceUtilsKt.LJIIZILJ().LIZJ();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return HostServiceUtilsKt.LJII().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        return (InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        return (InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(BusinessSample.getEC_ANCHOR_V3_PERFORMANCE_OPT());
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return TokenCert.Companion.with("bpea-ug_flower_access_dog_request_permission");
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_share_reflow_qrcode_report", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        NewMusicDiscoveryApi.LIZ.getClass();
        return NewMusicDiscoveryApi.Companion.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_live_save_opt_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_save_image_npe", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20845116as c20845116as = IGuideNetAPI.LIZ;
        OpType opType = OpType.DEFAULT;
        c20845116as.getClass();
        return C20845116as.LIZ(null, opType, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20845116as c20845116as = IGuideNetAPI.LIZ;
        OpType opType = OpType.DEFAULT;
        c20845116as.getClass();
        return C20845116as.LIZ(null, opType, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new C1886380z4z("ec_comment", "ec_comment_default");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        RecyclerView.RecycledViewPool recycledViewPool = new RecyclerView.RecycledViewPool();
        recycledViewPool.setMaxRecycledViews(1, 2);
        recycledViewPool.setMaxRecycledViews(2, 9);
        return recycledViewPool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (IPublishAnchorExtensionMobService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IPublishAnchorExtensionMobService.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
        if (iPoiCreateInstanceServiceLJJJJIZL != null) {
            return iPoiCreateInstanceServiceLJJJJIZL.LJIILLIIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("compliance_alpha_player_engine_type", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_bugfix_settings_for_poi_click", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "share_panel_adapt_big_font_opt_2", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "share_panel_big_font_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "share_panel_elder_mode_supervision", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "double_like_render_node_animation", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_video_mob_bugfix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_enable_screen_shot_qrcode_detect", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView").getDeclaredMethod("findViewByName", String.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView").getDeclaredMethod("findViewByName", String.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = GuideMayaMainMangoSetting.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("guide_maya_main_mango_source", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        AbTestOpenPushPopupWindow.Data data = AbTestOpenPushPopupWindow.LIZ;
        AbTestOpenPushPopupWindow.Data data2 = (AbTestOpenPushPopupWindow.Data) aBManager.getValueSafely(true, "im_message_tab_alert_push_guide", 31744, AbTestOpenPushPopupWindow.Data.class, data);
        if (data2 != null) {
            return data2;
        }
        return data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_blue_link_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_big_font_mode_lock_and_mem_opt_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0AA1 c0aa1 = ImChatTogetherReportSettings.LIZ;
        C0AA1 c0aa12 = (C0AA1) settingsManager.getValueSafely("im_chatting_status_report_settings", C0AA1.class, c0aa1);
        if (c0aa12 == null) {
            C0AA1 c0aa13 = ImChatTogetherReportSettings.LIZ;
            return c0aa1;
        }
        return c0aa12;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C15LE c15le = ImPresentStateConfig.LIZ;
        C15LE c15le2 = (C15LE) settingsManager.getValueSafely("im_chatting_status_popup_settings", C15LE.class, c15le);
        if (c15le2 == null) {
            C15LE c15le3 = ImPresentStateConfig.LIZ;
            return c15le;
        }
        return c15le2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (GuideMayaApi) network.LJFF(GuideMayaApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio_asr_keva_repo");
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (ReservationApi) network.LJFF(ReservationApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new InterpolatorC300840Bjz(0.48f, 0.03f, 0.52f, 0.97f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return new InterpolatorC300840Bjz(0.48f, 0.04f, 0.52f, 0.96f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20640015it c20640015it = (C20640015it) SettingsManager.getInstance().getValueSafely("show_im_plane_unread_tips_bubble_setting", C20640015it.class, ImPlaneUnreadTipsBubbleIntervalSetting.LIZ);
        if (c20640015it == null) {
            return new C20640015it();
        }
        return c20640015it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_group_fold_box_exp", 31744, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C15HQ c15hq = CloseFriendPushDialogExitSetting.LIZ;
        C15HQ c15hq2 = (C15HQ) settingsManager.getValueSafely("im_close_friend_push_guide_setting", C15HQ.class, c15hq);
        if (c15hq2 != null) {
            return c15hq2;
        }
        return c15hq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20549215Mh c20549215Mh = IMCFConfigSetting.LIZ;
        C20549215Mh c20549215Mh2 = (C20549215Mh) settingsManager.getValueSafely("im_close_friend_config", C20549215Mh.class, c20549215Mh);
        if (c20549215Mh2 == null) {
            C20549215Mh c20549215Mh3 = IMCFConfigSetting.LIZ;
            return c20549215Mh;
        }
        return c20549215Mh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("im_fix_talk_back_detail_page_setting", 1);
        Lazy lazy = IMFixTalkBackDetailPageSetting.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "im_group_support_exchange_image", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("im_chat_days_upload", 1);
        Lazy lazy = ImContinuesChatReportSetting.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (((Number) ImEnterChatFragmentExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (((Number) ImEnterChatFragmentExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_enter_chat_use_fragment", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("expand_view_bugfix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C15IL c15il = SettingFriendRemindOpenConfig.LIZ;
        C15IL c15il2 = (C15IL) settingsManager.getValueSafely("im_messagelist_pushguide_alert_psort_setting", C15IL.class, c15il);
        if (c15il2 != null) {
            return c15il2;
        }
        return c15il;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(Intrinsics.areEqual(PlatformAbility.LIZIZ.getLive().LJII(Boolean.FALSE), Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        C779480Ub9 c779480Ub9 = AwemePreloadMemoryOptExperiment.LIZ;
        C779480Ub9 c779480Ub92 = (C779480Ub9) aBManager.getValueSafely(true, "aweme_cache_optimize_experiment", 31744, C779480Ub9.class, c779480Ub9);
        if (c779480Ub92 == null) {
            C779480Ub9 c779480Ub93 = AwemePreloadMemoryOptExperiment.LIZ;
            return c779480Ub9;
        }
        return c779480Ub92;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (C1108130epk) SettingsManager.getInstance().getValueSafely("im_tab_banner_config", C1108130epk.class, ImTabBannerConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_streak_label_view_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        return (IImSkyEyeApi) platformAbility.getNetwork().LJFF(IImSkyEyeApi.class, platformAbility.getLegacy().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        return (IImSkyEyeChatBarApi) platformAbility.getNetwork().LJFF(IImSkyEyeChatBarApi.class, platformAbility.getLegacy().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("im_sky_eye_min_chat_bar_time_settings", 60000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        return (IImSkyEyeGlobalApi) platformAbility.getNetwork().LJFF(IImSkyEyeGlobalApi.class, platformAbility.getLegacy().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_message_tab_bigfont_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        ImPushGuideUnificationExp.ImPushGuideUnificationExpConfig imPushGuideUnificationExpConfig = ImPushGuideUnificationExp.LIZ;
        ImPushGuideUnificationExp.ImPushGuideUnificationExpConfig imPushGuideUnificationExpConfig2 = (ImPushGuideUnificationExp.ImPushGuideUnificationExpConfig) aBManager.getValueSafely(true, "im_push_guide_unification", 31744, ImPushGuideUnificationExp.ImPushGuideUnificationExpConfig.class, imPushGuideUnificationExpConfig);
        if (imPushGuideUnificationExpConfig2 != null) {
            return imPushGuideUnificationExpConfig2;
        }
        return imPushGuideUnificationExpConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        C15HP c15hp = ImPushGuideUnificationSetting.LIZ;
        C15HP c15hp2 = (C15HP) aBManager.getValueSafely(true, "im_push_guide_unification_setting", 31744, C15HP.class, c15hp);
        if (c15hp2 != null) {
            return c15hp2;
        }
        return c15hp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        C20861516dW c20861516dW = ImUserRecommendLightInteractionExperiment.LIZIZ;
        C20861516dW c20861516dW2 = (C20861516dW) aBManager.getValueSafely(true, "im_user_recommend_light_interaction", 31744, C20861516dW.class, c20861516dW);
        if (c20861516dW2 == null) {
            ImUserRecommendLightInteractionExperiment.LIZ.getClass();
            return c20861516dW;
        }
        return c20861516dW2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_feed_quick_share_button_inside_app_recom_strategy", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "push_guide_migrate_switch", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_push_banner_psort_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "first_show_push_banner", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "push_guide_reverse_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_streak_no_filter_fans_group", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (StreakFakeNetApi) network.LIZJ(StreakFakeNetApi.class, API_HOST, CollectionsKt__CollectionsJVMKt.listOf(new ImNetMonitorInterceptor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (StreakApi) network.LJFF(StreakApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20548115Lw c20548115Lw = IMStreakPetWidgetSetting.LIZ;
        C20548115Lw c20548115Lw2 = (C20548115Lw) settingsManager.getValueSafely("im_streak_pet_widget_settings", C20548115Lw.class, c20548115Lw);
        if (c20548115Lw2 == null) {
            C20548115Lw c20548115Lw3 = IMStreakPetWidgetSetting.LIZ;
            return c20548115Lw;
        }
        return c20548115Lw2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C15NG c15ng = IMStreakShowReportSettings.LIZ;
        C15NG c15ng2 = (C15NG) settingsManager.getValueSafely("im_streak_show_report_settings", C15NG.class, c15ng);
        if (c15ng2 != null) {
            return c15ng2;
        }
        return c15ng;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = StreakLabelClickSettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("im_streak_label_click_config", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        IRetrofit iRetrofitCreate;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iRetrofitCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(PsortPushApiHelper.PSORT_API_HOST)) != null) {
            return (PsortPushApi) iRetrofitCreate.create(PsortPushApi.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        C20539915Is c20539915Is = new C20539915Is();
        c20539915Is.LJIILIIL();
        c20539915Is.LJIIL();
        c20539915Is.LJIIIIZZ();
        c20539915Is.LJIIIZ();
        c20539915Is.LJIIJ();
        return c20539915Is;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        C20540015It c20540015It = IMMayaNoticePermissionApplyRetrieveSettings.LIZ;
        C20540015It c20540015It2 = (C20540015It) aBManager.getValueSafely(true, "ds_push_guide_fullscreen_exit_back_config", 31744, C20540015It.class, c20540015It);
        if (c20540015It2 == null) {
            C20540015It c20540015It3 = IMMayaNoticePermissionApplyRetrieveSettings.LIZ;
            return c20540015It;
        }
        return c20540015It2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (MusicNetworkApi) MusicAPIServiceImpl.LIZJ().LIZIZ(MusicNetworkApi.class, CollectionsKt__CollectionsJVMKt.listOf(new TeenMusicInterceptor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(C1378505Ky.LIZ(330)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(C1378505Ky.LIZ(375)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(C1378505Ky.LIZ(330)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(C1378505Ky.LIZ(375)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (C15XZ) ABManager.getInstance().getValueSafely(true, "continued_broadcast_guide_strategy", 31744, C15XZ.class, ContinuedBroadcastGuideExperiment.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (C20577115Xa) ABManager.getInstance().getValueSafely(true, "chunjie_find_device_config", 31744, C20577115Xa.class, PadDeviceScanExperiment.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_poi_anchor_show_event_on_show_call", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "poi_anchor_modelview_router", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "poi_anchor_v2_minor_tags_json_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "goods_inner_video_channel_prefetch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_poi_anchor_single_creation", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (AnchorRepository.TalentApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(AnchorRepository.TalentApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = PoiDitoTranslucentSetting.LIZ;
        return (C01O3) settingsManager.getValueSafely("poi_dito_translucent_setting", C01O3.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = PoiFixAutoOpenLynxPopupSetting.LIZ;
        return (C037G) settingsManager.getValueSafely("poi_fix_auto_open_lynx_popup_setting", C037G.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = PoiPublishLynxSetting.LIZ;
        return (C2009007nB) settingsManager.getValueSafely("poi_publish_lynx_settings", C2009007nB.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = PoiRequestRecommendSetting.LIZ;
        return (C2061607vf) settingsManager.getValueSafely("poi_request_recommend_new_setting", C2061607vf.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "poi_location_enable_inapp_dialog_guide_anim", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SlidesPhotosViewConfig.Builder builder = new SlidesPhotosViewConfig.Builder();
        builder.showProgressBar(true);
        builder.enableDrag(true);
        builder.stopByDrag(true);
        builder.enableAutoPlay(true);
        return builder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (ImplicitCodeParserApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ImplicitCodeParserApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("detail_camera_entrance_filter", String[].class, DetailCameraFilterSceneSetting.defaultValue);
        if (strArr == null) {
            return DetailCameraFilterSceneSetting.INSTANCE.getDefaultValue();
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        String stringValue = SettingsManager.getInstance().getStringValue("csr_color_test_schema", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "nunki_timing_trigger_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "timing_manager_config_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_search_token", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        return iAnchorListManagerLJIIIIZZ.LIZ(curUserId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        C15G8 c15g8 = TimingManagerSubSwitchExperiment.LIZ;
        C15G8 c15g82 = (C15G8) aBManager.getValueSafely(true, "timing_manager_sub_switch_config", 31744, C15G8.class, c15g8);
        if (c15g82 == null) {
            C15G8 c15g83 = TimingManagerSubSwitchExperiment.LIZ;
            return c15g8;
        }
        return c15g82;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_page_camera_position", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_creative_auto_recommend_anchor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView").getDeclaredMethod("findViewByName", String.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (String[]) ABManager.getInstance().getValueSafely(true, "push_setting_receive_whose_notification_inner_item_key", 31744, NoticeSettingsPageChoosePanelItemTextConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (String[]) ABManager.getInstance().getValueSafely(true, "push_setting_receive_whose_notification_outlined_item_key", 31744, NoticeSettingsPageChosenItemTextConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (TCShareCommandApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(TCShareCommandApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "life_distri_good_detail_common_extra", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "push_guide_failed_migrate_switch", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(false, "push_guide_migrate_by_pop_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(false, "push_guide_trigger_by_pitaya", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_click_quick_share_show_share_panel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        C15L4 c15l4 = PushMediaGuideExperiment.LIZ;
        C15L4 c15l42 = (C15L4) aBManager.getValueSafely(true, "push_guide_media_guide_config", 31744, C15L4.class, c15l4);
        if (c15l42 == null) {
            C15L4 c15l43 = PushMediaGuideExperiment.LIZ;
            return c15l4;
        }
        return c15l42;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(((Keva) ColdBootAbReader.LIZ.getValue()).getInt("large_font_homepage_zoom_type", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(((Keva) ColdBootAbReader.LIZ.getValue()).getInt("small_screen_device_scale_limit_ab", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(((Keva) ColdBootAbReader.LIZ.getValue()).getInt("scale_limit_screen_size_height_dp", -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(((Keva) ColdBootAbReader.LIZ.getValue()).getInt("scale_limit_screen_size_dp", 360));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(((Keva) ColdBootAbReader.LIZ.getValue()).getBoolean("large_font_scale_map_optimize_ab", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return (IPublishAnchorExtensionMobService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IPublishAnchorExtensionMobService.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z;
        if (((Number) LargeFontHotSwitchExp.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "large_font_setting_hot_switch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "elder_mode_upload_opt", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        Lazy lazy = ColdBootAbReader.LIZ;
        float fFloatValue = ((Number) SystemFontStatus.LIZLLL.getValue()).floatValue();
        if (fFloatValue > 1.3f) {
            fFloatValue = 1.3f;
        }
        return Float.valueOf(fFloatValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        int[] iArr = PhotoFlowSupportAnchorTypeConfig.LIZ;
        int[] iArr2 = (int[]) settingsManager.getValueSafely("AWEAlbumDetailAnchorTypeWhiteListConfig", int[].class, iArr);
        if (iArr2 == null) {
            int[] iArr3 = PhotoFlowSupportAnchorTypeConfig.LIZ;
            return iArr;
        }
        return iArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        GDImagePreloadOptions gDImagePreloadOptions = (GDImagePreloadOptions) HostServiceUtilsKt.LJIJJ().LIZJ("life_goods_detail_image_prefetch_to_mem", GDImagePreloadOptions.class, null);
        if (gDImagePreloadOptions == null) {
            return GoodsDetailImagePreloadToMemAB.LIZ;
        }
        return gDImagePreloadOptions;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        PoiSetting poiSetting = (PoiSetting) HostServiceUtilsKt.LJJJJLI().LIZ(PoiSetting.class, null, "poi_setting");
        if (poiSetting == null) {
            return new PoiSetting();
        }
        return poiSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView").getDeclaredMethod("findViewByName", String.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_search_x_screen_enter_im_add_query", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = ShareTokenSettings.LIZ;
        C20670015nj c20670015nj = (C20670015nj) aBManager.getValueSafely(true, "share_token_config", 31744, C20670015nj.class, null);
        if (c20670015nj == null) {
            return new C20670015nj();
        }
        return c20670015nj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (NearbyUgcDetailApi.RetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(NearbyUgcDetailApi.RetrofitApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return (NewMusicDiscoveryApi) MusicAPIServiceImpl.LIZJ().LIZIZ(NewMusicDiscoveryApi.class, CollectionsKt__CollectionsJVMKt.listOf(new TeenMusicInterceptor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        C778902uG c778902uG = AIGuideLynxFullPageExperiment.LIZ;
        C778902uG c778902uG2 = (C778902uG) aBManager.getValueSafely(true, "commerce_llm_shopping_lynx_page_config", 31744, C778902uG.class, c778902uG);
        if (c778902uG2 != null) {
            return c778902uG2;
        }
        return c778902uG;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ABManager aBManager = ABManager.getInstance();
        Object obj = ECAIGuideABExperiment.LIZ;
        Object valueSafely = aBManager.getValueSafely(false, "commerce_llm_shopping_guide_ab_params", 31744, JsonObject.class, obj);
        if (valueSafely != null) {
            obj = valueSafely;
        }
        return FormatExtensionKtKt.toJSONObject(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_general_anchor_single_creation", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        String stringValue = ABManager.getInstance().getStringValue(true, "awe_creative_sticker_search_default_anchor_tag", 31744, "拍同款");
        if (stringValue == null) {
            Lazy lazy = CreativeStickerDefaultAnchorTag.LIZ;
            return "拍同款";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ug_reflow_opt_all_in_one", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "remove_long_press_favorite_btn", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "remove_share_panel_favorite_btn", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        Map<String, Integer> map = ImPushGuideBannerSettings.LIZ;
        PushGuideMessage pushGuideMessage = new PushGuideMessage();
        pushGuideMessage.setSelectionTitle(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1146ce));
        PushGuideSelection pushGuideSelection = new PushGuideSelection();
        pushGuideSelection.setIconUrl("");
        pushGuideSelection.setActionMap(ImPushGuideBannerSettings.LIZ);
        pushGuideSelection.setSelectionType("only_friend");
        pushGuideMessage.setSelections(CollectionsKt__CollectionsJVMKt.listOf(pushGuideSelection));
        return pushGuideMessage;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        int iLJIILIIL = C1838840xqJ.LIZIZ.create().LJIILIIL();
        if (iLJIILIIL != 1) {
            if (iLJIILIIL != 2) {
                return new CreateGroupShareQrCodeParamsStyle3();
            }
            return new CreateGroupShareQrCodeParamsStyle2();
        }
        return new CreateGroupShareQrCodeParamsStyle1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z;
        if (Keva.getRepo("poi_publish_permission_keva").getLong("poi_exif_permission_request_time", 0L) != 0 && Keva.getRepo("poi_publish_permission_keva").getLong("poi_exif_permission_request_time", 0L) <= 172800000) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("isGrouponAnchor");
        arrayList.add("isMiniShowAnchor");
        arrayList.add("adParams");
        arrayList.add("isPreviewMode");
        arrayList.add("hasActivity");
        arrayList.add("enterMethod");
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        try {
            AlgorithmReportData algorithmReportData = (AlgorithmReportData) SettingsManager.getInstance().getValueSafely("algorithm_report_settings", AlgorithmReportData.class, AlgorithmReportSettings.DEFAULT);
            if (algorithmReportData == null) {
                return AlgorithmReportSettings.INSTANCE.getDEFAULT();
            }
            return algorithmReportData;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.AlgorithmReportSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "AlgorithmReportSettings");
            return AlgorithmReportSettings.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ColorEffectResManager colorEffectResManager = ColorEffectResManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        if (ColorEffectResManager.LIZJ.length() == 0) {
            ColorEffectResManager.LIZJ = ColorEffectResManager.LIZ(colorEffectResManager, (String) ColorEffectResManager.LIZIZ.getValue());
        }
        sb.append(ColorEffectResManager.LIZJ);
        sb.append("/video_csr_eye_protect_demo.mp4");
        String strRelease = StringBuilderCache.release(sb);
        if (!ColorEffectResManager.LJ(strRelease)) {
            return "";
        }
        return strRelease;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        ColorEffectResManager colorEffectResManager = ColorEffectResManager.LIZ;
        C197301121g.LIZ((String) ColorEffectResManager.LJFF.getValue(), C20642515jI.LIZIZ.LIZJ(), get$arr$(299), AFLambdaS397S0000000_39.get$arr$(238));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z;
        boolean z2 = false;
        boolean zIsIMAirplaneEnable = IMCoreService.createIIMCoreServicebyMonsterPlugin(false).isIMAirplaneEnable();
        if ((ABImGlobalPlaneExp.LIZIZ().LIZIZ() >= 1 || ABImGlobalPlaneExp.LIZIZ().LIZ() >= 1) && zIsIMAirplaneEnable) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ABImGlobalPlaneExp entranceOpen=");
        sb.append(z);
        sb.append(" s1=");
        sb.append(zIsIMAirplaneEnable);
        sb.append(" s2=");
        if (ABImGlobalPlaneExp.LIZIZ().LIZIZ() >= 1 || ABImGlobalPlaneExp.LIZIZ().LIZ() >= 1) {
            z2 = true;
        }
        sb.append(z2);
        sb.append(' ');
        sb.append(ABImGlobalPlaneExp.LIZIZ().LIZIZ());
        Log.getStackTraceString(new Throwable(StringBuilderCache.release(sb)));
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$356(kotlin.jvm.internal.AFLambdaS340S0000000_42 r4) {
        /*
            kotlin.Lazy r4 = com.ss.ugc.aweme.large_font_mode_impl.cache.ColdBootAbReader.LIZLLL
            java.lang.Object r0 = r4.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r3 = 0
            r0 = 2
            if (r1 != r0) goto L3a
            kotlin.Lazy r2 = com.ss.ugc.aweme.large_font_mode_impl.cache.ColdBootAbReader.LIZJ
            java.lang.Object r0 = r2.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L32
            android.content.res.Configuration r0 = com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper.LIZ()
            if (r0 == 0) goto L69
            int r1 = r0.screenHeightDp
        L26:
            java.lang.Object r0 = r2.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 >= r0) goto L67
        L32:
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isFoldDevice()
            if (r0 != 0) goto L67
        L3a:
            r2 = 1
        L3b:
            java.lang.Object r0 = r4.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L60
            android.content.res.Configuration r0 = com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper.LIZ()
            if (r0 == 0) goto L65
            int r1 = r0.screenWidthDp
        L4f:
            kotlin.Lazy r0 = com.ss.ugc.aweme.large_font_mode_impl.cache.ColdBootAbReader.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 >= r0) goto L60
            if (r2 == 0) goto L60
            r3 = 1
        L60:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L65:
            r1 = 0
            goto L4f
        L67:
            r2 = 0
            goto L3b
        L69:
            r1 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS340S0000000_42.invoke$356(kotlin.jvm.internal.AFLambdaS340S0000000_42):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        float f;
        float fLJFF = SystemFontScaleHelper.LJFF();
        Keva keva = SystemFontScaleHelper.LIZIZ;
        keva.getFloat("mockSystemViewZoom", -1.0f);
        float f2 = keva.getFloat("systemViewZoom", -1.0f);
        if (fLJFF <= 1.05f && fLJFF == 0.0f) {
            if (f2 == -1.0f) {
                C0T5W.LIZ(2, "system_font_scale", "can not getSystemViewZoom");
                f = 1.0f;
            } else {
                f = f2;
            }
        } else {
            f = fLJFF;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zoomReal:");
        sb.append(fLJFF);
        sb.append(", zoomCache:");
        sb.append(f2);
        sb.append(", result:");
        sb.append(f);
        C20643715jU.LIZ(StringBuilderCache.release(sb));
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        boolean z = LocalLifeSdk.LIZ;
        LocalLifeSdk.LIZIZ(ILifeHostService.class, new LifeHostService());
        LocalLifeSdk.LIZIZ(ILifeLiveHostService.class, new LifeHostLiveService());
        LocalLifeSdk.LIZIZ(ILifeHostPerfService.class, new LifeHostPerfService());
        LocalLifeSdk.LIZIZ(C16IU.class, C1902970zVk.LIZ);
        LocalLifeSdk.LIZIZ(InterfaceC1488670ojW.class, LocalLifePdpService.LIZ);
        LocalLifeSdk.LIZIZ(C16IT.class, LocalLifeRateService.LIZ);
        LocalLifeSdk.LIZIZ(ILifeBulletService.class, new ILifeBulletService() { // from class: X.16IW
            public static final boolean LIZIZ;

            @Override // com.bytedance.locallife.host.ILifeBulletService
            public final String getBid() {
                return "";
            }

            @Override // com.bytedance.locallife.host.ILifeBulletService
            public final void initialize(Function0<Unit> function0) {
            }

            @Override // com.bytedance.locallife.host.ILifeBulletService
            public final void initializeCrossPlatform() {
            }

            @Override // com.bytedance.locallife.host.ILifeBulletService
            public final Map<String, String> getBulletGlobalProps() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (LIZIZ) {
                    linkedHashMap.put("lifesdk_app_id", "505741");
                }
                return linkedHashMap;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
            static {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                LIZIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
            }

            @Override // com.bytedance.locallife.host.ILifeBulletService
            public final InitializeConfig getBulletConfig(Application ap, String bid) {
                Intrinsics.checkNotNullParameter(ap, "ap");
                Intrinsics.checkNotNullParameter(bid, "bid");
                return new InitializeConfig(ap, bid);
            }

            @Override // com.bytedance.locallife.host.ILifeBulletService
            public final void open(Context context, String schema, Bundle bundle, final Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(schema, "schema");
                IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                RouteIntent.Builder builder = new RouteIntent.Builder();
                builder.withUrl(schema);
                iBulletServiceCreateIBulletServicebyMonsterPlugin.open(context, schema, (String) null, builder.build().getExtra().getExtras(), (InterfaceC1526750piw) null, new C543870LEo() { // from class: X.16IX
                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onClose(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
            }
        });
        LocalLifeSdk.LIZIZ(ILifeGeckoInitService.class, new ILifeGeckoInitService() { // from class: X.16IS
            @Override // com.bytedance.locallife.host.ILifeGeckoInitService
            public final void checkLifeGeckoUpdate() {
            }

            @Override // com.bytedance.locallife.host.ILifeGeckoInitService
            public final void registerLifeGecko() {
            }
        });
        LocalLifeSdk.LIZIZ(InterfaceC1014830cPG.class, new InterfaceC1014830cPG() { // from class: X.0cQT
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.InterfaceC1014830cPG
            public final List<InterfaceC1015310cQ2> LIZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1015310cQ2() { // from class: X.0cQS
                    @Override // X.InterfaceC1015310cQ2
                    public final void LIZ(Context context, C1014730cP6 trackModel) {
                        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                        C909303aC.LIZ();
                    }
                });
            }
        });
        LocalLifeSdk.LIZIZ(InterfaceC1527280pjn.class, C1527260pjl.LIZ);
        LocalLifeSdk.LIZIZ(InterfaceC1511230pJu.class, C16IY.LIZ);
        Lazy<Integer> lazy = PoiPageControl.b;
        Map<? extends String, ? extends Class<?>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("poi_goodsdetail", C16M7.class));
        if (mapMapOf != null) {
            PageStackLifecycle.f.putAll(mapMapOf);
        }
        C16IV<GoodsDetailDialogFragment> c16iv = GoodsDetailFragmentInstanceUtil.LIZ;
        String name = C16M7.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String simpleName = C16M7.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AFLambdaS340S0000000_42 getIns = get$arr$(39);
        Intrinsics.checkNotNullParameter(getIns, "getIns");
        if (!Intrinsics.areEqual(GoodsDetailFragmentInstanceUtil.LIZ.LIZ, name)) {
            synchronized (GoodsDetailFragmentInstanceUtil.LIZ) {
                if (!Intrinsics.areEqual(GoodsDetailFragmentInstanceUtil.LIZ.LIZ, name)) {
                    GoodsDetailFragmentInstanceUtil.LIZ = new C16IV<>(name, simpleName, getIns);
                }
            }
        }
        C1909210zfo<PoiDetailBizContainerFragment> c1909210zfo = PoiFragmentDelegate.LIZ;
        String name2 = C1914050znc.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        PoiFragmentDelegate.LIZIZ(name2, AFLambdaS457S0000000_42.get$arr$(5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS340S0000000_42 aFLambdaS340S0000000_42) {
        HashMap map = new HashMap();
        map.put("realAwemeId", "aweme_id");
        map.put("awemeid", "source_aid||group_id");
        map.put("poiId", "id");
        map.put("from", "enter_from");
        map.put("previousEnterFrom", "previous_enter_from");
        map.put("previousEnterMethod", "previous_enter_method");
        map.put("contentSource", "content_source");
        map.put("enterMethod", "enter_method");
        map.put("enterSource", "enter_source");
        map.put("authorId", "author_id");
        map.put("searchParams", "search_params");
        map.put("extraSessionParams", "extra_session_params");
        map.put("fromRoomId", "from_room_id");
        map.put("forwardParams", "forward_params");
        map.put("isGrouponAnchor", "show_groupon_model_view");
        map.put("modalViewUrl", "groupon_modal_url");
        map.put("isMiniShowAnchor", "show_ironman_modal_view");
        map.put("grouponProductId", "groupon_product_id||product_id");
        map.put("spuPlatformSources", "spu_platform_sources||spu_platform_source");
        map.put("serviceIcon", "service_icon");
        map.put("replyCommentId", "reply_comment_id");
        map.put("outerGroupId", "outer_group_id");
        map.put("outGroupType", "outer_group_type");
        map.put("poiMapSessionId", "poi_map_trace_session_id");
        map.put("poiMapCardShowId", "poi_map_card_show_id");
        map.put("poiMapPageCardDistanceM", "poi_map_page_card_distance_m");
        map.put("backendType", "poi_backend_type");
        map.put("tabId", "tab_id");
        map.put("tabScene", "tab_scene");
        map.put("scrollToComponent", "scroll_to_component");
        map.put("scrollOffset", "scroll_offset");
        map.put("tabName", "tab_name");
        map.put("tabRank", "tab_rank");
        map.put("prePageEnterId", "trace_session_id");
        map.put("lifeShareExt", "life_share_ext");
        map.put("externalBdpLog", "external_bdp_log");
        map.put("bizCode", "biz_code");
        map.put("lifeExtraInfo", "life_extra_info");
        map.put("activityId", "attached_activity_id");
        map.put("toUserId", "to_user_id");
        map.put("fromUserId", "from_user_id");
        map.put("couponId", "coupon_id");
        map.put("adExtraData", "ad_extra_data");
        map.put("adLogExtra", "ad_logextra");
        map.put("adCreativeId", "ad_creativeid");
        map.put("adGroupId", "ad_groupid");
        map.put("adParams", "log_extra||creative_id||ad_isOtherChannel||ad_type||ad_entrance");
        map.put("isPreviewMode", "preview");
        map.put("hasActivity", "card_source");
        map.put("challengeId", "challenge_id");
        map.put("sticker", "sticker_id");
        map.put("prePoiEnterId", "pre_poi_enter_id");
        map.put("sortId", "sort_id");
        map.put("serviceType", "service_type");
        map.put("anchorContentJson", "anchor_content_json");
        map.put("tagShow", "tag_show");
        map.put("fromGroupId", "from_group_id");
        map.put("poiType", "poi_type");
        map.put("anchorId", "anchor_id");
        map.put("previousFromPage", "from_page");
        map.put("requestParams", "request_params");
        map.put("lifeBdxTag", "life_bdx_tag");
        map.put("carryExtraParams", "carry_extra_params");
        return map;
    }
}
