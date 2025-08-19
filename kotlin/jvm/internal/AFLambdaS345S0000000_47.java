package kotlin.jvm.internal;

import X.C0MYS;
import X.C0OTT;
import X.C109X;
import X.C1740710vI2;
import X.C1791070wbG;
import X.C1C0E;
import X.C1CM3;
import X.C1CMW;
import X.C1CMX;
import X.C2213141Bcr;
import X.C2219501Bn7;
import X.C2220921BpP;
import X.C2223361BtL;
import X.C2227011BzE;
import X.C2254331D5g;
import X.C442650HHg;
import X.C472780IZd;
import X.C625320OXv;
import X.InterfaceC2298331Eqy;
import android.app.Application;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.GlobalProxyLancet;
import com.aweme.storage.experiments.CleanByAvailableStorageAB;
import com.byted.cast.common.bean.DeviceOfflineDetectSettings;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.castscreen.pad.config.PadPlayConfig;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc;
import com.bytedance.bdp.app.miniapp.lynx.handler.OpenBulletContainer;
import com.bytedance.bdp.app.miniapp.lynx.service.BulletContextService;
import com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletCard;
import com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletPopup;
import com.bytedance.bdp.app.miniapp.reader.util.PerformanceMonitor;
import com.bytedance.bdp.app.minigame.lynx.GameBullet;
import com.bytedance.bdp.app.minigame.lynx.handler.UpdateGameContainerFrameApiHandler;
import com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.impl.handler.innerability.LoadOfflineScriptResultCallback;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteDxppModel;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.ParamCheckModel;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.api.IDuxEmojiService;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.BannerAdShowFrequencyController;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.InterstitialAdShowFrequencyController;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.open.common.cpapi.device.UserCaptureScreenApiHandler;
import com.bytedance.open.common.cpapi.innerability.InnerLoadOfflineScriptService;
import com.bytedance.oscar.filecache.strategy.TriggerType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.minigame.merge.miniapp.lynx.BdpGameBulletService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bullet.MoreOptionsSupportLargeTextSize;
import com.ss.android.ugc.aweme.bullet.SearchNovelPanelFix;
import com.ss.android.ugc.aweme.bullet.SearchNovelReaderAB;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.transcode.ab.CloseTranscodePageWhenHitScc;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeHideDomain;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchWebMovieSiteUseNAPlayer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchWebPornClassifyHelperInitCheck;
import com.ss.android.ugc.aweme.bullet.transcode.ab.ServerStoreTranscodeData;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeAllLogUpload;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimize;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimizeNotHideShowPage;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimizeShowStatusView;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimizeTag;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeTypeSignalSupport;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeExperiment;
import com.ss.android.ugc.aweme.bullet.transcode.net.TranscodingApi;
import com.ss.android.ugc.aweme.discover.absettings.SearchTranscodeDialogSettings;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.emoji.systememoji.DuxEmojiServiceImpl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.abtest.IMBlueLinkExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LeakObjectRemoveAB;
import com.ss.android.ugc.aweme.life_service.im.LsImSetting;
import com.ss.android.ugc.aweme.life_service.im.PoiImConfig;
import com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider;
import com.ss.android.ugc.aweme.pad_impl.screen_cast.setting.PadCastConfigSetting;
import com.ss.android.ugc.aweme.rewarded_ad.ab.PangolinAdSdkConfigAb;
import com.ss.android.ugc.aweme.rewarded_ad.model.PangolinAdSdkConfig;
import com.ss.android.ugc.aweme.search.DownGradeSearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.NovelTranscodeDefaultEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebTranscodingOptimizeEnableAB;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.LinkRuleConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.LinkRules;
import com.ss.android.ugc.aweme.search.smart.feature.DefaultSearchSmartFeatureService;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.exview.drawable.DrawableCreator$Shape;
import com.ss.cast.sink.api.ByteCastSink;
import com.ss.cast.source.api.ByteCastSource;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.guide.entity.GuideConditionStore;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.report.preload.PreloadTimelineImpl;
import com.tt.miniapp.report.preload.PreloadTimelineProvider;
import com.tt.miniapp.report.preload.PreloadTimelineProviderImpl;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper;
import com.tt.miniapp.trust.order.OrderCommentConfig;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.util.SystemInfoUtil;
import com.tt.miniapp.video.precreate.TTVideoPreCreateSurface;
import com.tt.miniapp.video.report.NaVideoInfo;
import com.tt.miniapp.view.webcore.WebViewWarmUpHelper;
import com.tt.miniapp.window.utils.BdpLargeScreenConfig;
import com.tt.miniapphost.ad.flow.util.FlowAdSettingsHelper;
import com.tt.miniapphost.ad.mannor.LivePlayerTimer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Cache;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AFLambdaS345S0000000_47 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(159);
    public final int $t;

    public static AFLambdaS345S0000000_47 get$arr$(int i) {
        AFLambdaS345S0000000_47 aFLambdaS345S0000000_47 = (AFLambdaS345S0000000_47) arr$.get(i);
        if (aFLambdaS345S0000000_47 != null) {
            return aFLambdaS345S0000000_47;
        }
        arr$.compareAndSet(i, null, new AFLambdaS345S0000000_47(i));
        return (AFLambdaS345S0000000_47) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new IDragonPage[3];
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS345S0000000_47(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new WeakHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        C2254331D5g.LIZIZ.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new C625320OXv();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new DownGradeSearchService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new InterfaceC2298331Eqy() { // from class: X.1Bop
            @Override // X.InterfaceC2298331Eqy
            public final boolean LIZLLL(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                C2220571Boq.LIZ.getClass();
                LinkRuleConfig linkRuleConfig = C2220571Boq.LIZIZ;
                if (!linkRuleConfig.getValidate()) {
                    return false;
                }
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                LinkRules rules = linkRuleConfig.getRules();
                Iterator<T> it = rules.getFull().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsJVMKt.startsWith$default(string, (String) next, false, 2, null)) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                for (Object obj : rules.getProtocol()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(string, (String) obj, false, 2, null)) {
                        if (obj == null) {
                            return false;
                        }
                        for (Object obj2 : rules.getSurl()) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) obj2, false, 2, (Object) null)) {
                                if (obj2 == null) {
                                    return false;
                                }
                                return true;
                            }
                        }
                        return false;
                    }
                }
                return false;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(15:(2:53|5)|8|(1:10)|11|(11:18|(1:20)|17|51|21|24|(1:26)|27|(1:43)(7:33|(4:36|(3:56|38|59)(1:58)|57|34)|55|39|(2:42|40)|60|44)|45|(1:62)(2:49|50))(1:15)|16|17|51|21|24|(0)|27|(2:29|43)(0)|45|(2:47|62)(1:61)) */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
            
                r2 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.sea.ai.commonbiz.mar4.AiLinkResolverWithStyleKt", "getOpenSchema", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                r6 = kotlin.ResultKt.createFailure(r2);
                kotlin.Result.m1866constructorimpl(r6);
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x010b  */
            @Override // X.InterfaceC2298131Eqe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(android.view.View r11, java.lang.String r12) {
                /*
                    Method dump skipped, instructions count: 306
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2220561Bop.LIZIZ(android.view.View, java.lang.String):void");
            }

            @Override // X.InterfaceC2298331Eqy
            public final void LIZ(View view, String link, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(link, "link");
                if (z) {
                    LIZIZ(view, link);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new IECJsEventSubscriber() { // from class: X.1Bf8
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2214541Bf7.LIZ("receive event:ecom.anchor.continue_push_stream");
                int iOptInt = params.optInt("is_open", 1);
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LynxAnchorPromotionListUtils");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isOpen = ");
                sb.append(iOptInt);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (iOptInt == 1) {
                    C0OP7.LJIIIZ(1);
                } else {
                    C0OP7.LJIIIZ(4);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new DefaultSearchSmartFeatureService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new GradientDrawable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new GuideConditionStore();
    }

    public static final Object invoke$129(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Object();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return UUID.randomUUID();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new NaVideoInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return LivePlayerTimer.Companion.getInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new BdpPoolUtils.BdpTaskQueueProxy() { // from class: X.1C4K
            @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils.BdpTaskQueueProxy
            public final long getWaitingMs() {
                return 20L;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new MiniAppBulletCard();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new MiniAppBulletPopup() { // from class: X.1ByW
            public final String LIZIZ = "OneBullet_MiniAppBulletPage";

            @Override // com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletPopup
            public final String LIZIZ() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletPopup, X.InterfaceC2226711Byk
            public final void LIZ(C2226651Bye openBulletConfig) {
                Intrinsics.checkNotNullParameter(openBulletConfig, "openBulletConfig");
                BdpLogger.d(this.LIZIZ, "show");
                String strLIZIZ = C2226341By9.LIZIZ(openBulletConfig.LIZIZ.LJFF, "ironman_page_in_multi_process", ProfileManager.VERSION);
                C2226501ByP c2226501ByP = openBulletConfig.LIZIZ;
                c2226501ByP.getClass();
                Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
                c2226501ByP.LJFF = strLIZIZ;
                super.LIZ(openBulletConfig);
            }

            @Override // com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletPopup
            public final boolean LIZJ(Context context, C2226651Bye openBulletConfig, RouterOpenConfig routerOpenConfig) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(openBulletConfig, "openBulletConfig");
                Intrinsics.checkNotNullParameter(routerOpenConfig, "routerOpenConfig");
                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                Uri uri = Uri.parse(openBulletConfig.LIZIZ.LJFF);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(openBulletConfig.bdpBulletContext.schema)");
                return bulletSdk.open(context, uri, routerOpenConfig, "miniapp");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new MiniAppBulletPopup();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new IApiHandlerFetcher() { // from class: X.1Bz0
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
                return Collections.emptyMap();
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final AbsApiHandler fetchApiHandler(final IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
                String apiName = apiInvokeInfo.getApiName();
                apiName.getClass();
                switch (apiName.hashCode()) {
                    case -1292630048:
                        if (!apiName.equals("disableBulletTransmitEvent")) {
                            return null;
                        }
                        return new AbstractC2226821Byv(iApiRuntime, C2226881Bz1.LJFF) { // from class: X.1Byy
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1Byv
                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        CopyOnWriteArraySet<String> copyOnWriteArraySet;
                                        CopyOnWriteArraySet<String> copyOnWriteArraySet2;
                                        C2226841Byx c2226841Byx = new C2226841Byx(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2226841Byx.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        JSONArray jSONArray = c2226841Byx.LIZJ;
                                        if (jSONArray != null && jSONArray.length() != 0) {
                                            String str = c2226841Byx.LIZIZ;
                                            Intrinsics.checkNotNullExpressionValue(str, "paramParser.containerId");
                                            C2226501ByP c2226501ByPLIZJ = C2226341By9.LIZJ(str);
                                            if (c2226501ByPLIZJ != null && (copyOnWriteArraySet2 = c2226501ByPLIZJ.LJIILL) != null) {
                                                JSONArray jSONArray2 = c2226841Byx.LIZJ;
                                                Intrinsics.checkNotNullExpressionValue(jSONArray2, "paramParser.events");
                                                copyOnWriteArraySet2.removeAll(C396001Zb.LIZ(jSONArray2));
                                            }
                                        } else {
                                            String str2 = c2226841Byx.LIZIZ;
                                            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.containerId");
                                            C2226501ByP c2226501ByPLIZJ2 = C2226341By9.LIZJ(str2);
                                            if (c2226501ByPLIZJ2 != null && (copyOnWriteArraySet = c2226501ByPLIZJ2.LJIILL) != null) {
                                                copyOnWriteArraySet.clear();
                                            }
                                        }
                                        callbackOk();
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -550521721:
                        if (!apiName.equals("closeBulletContainer")) {
                            return null;
                        }
                        return new C2226261By1(iApiRuntime, C2226881Bz1.LIZIZ);
                    case -45706907:
                        if (!apiName.equals("enableBulletTransmitEvent")) {
                            return null;
                        }
                        return new AbstractC2226811Byu(iApiRuntime, C2226881Bz1.LJ) { // from class: X.1Byz
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1Byu
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C2226831Byw c2226831Byw = new C2226831Byw(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2226831Byw.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        if (c2226831Byw.LIZJ.length() > 0) {
                                            String str = c2226831Byw.LIZIZ;
                                            Intrinsics.checkNotNullExpressionValue(str, "paramParser.containerId");
                                            C2226501ByP c2226501ByPLIZJ = C2226341By9.LIZJ(str);
                                            if (c2226501ByPLIZJ != null) {
                                                if (c2226501ByPLIZJ.LJIILL == null) {
                                                    c2226501ByPLIZJ.LJIILL = new CopyOnWriteArraySet<>();
                                                }
                                                CopyOnWriteArraySet<String> copyOnWriteArraySet = c2226501ByPLIZJ.LJIILL;
                                                if (copyOnWriteArraySet != null) {
                                                    JSONArray jSONArray = c2226831Byw.LIZJ;
                                                    Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.events");
                                                    copyOnWriteArraySet.addAll(C396001Zb.LIZ(jSONArray));
                                                }
                                                BdpAppContext bdpAppContext = this.LIZ;
                                                String schema = c2226501ByPLIZJ.LJFF;
                                                String string = c2226831Byw.LIZJ.toString();
                                                Intrinsics.checkNotNullExpressionValue(string, "paramParser.events.toString()");
                                                Intrinsics.checkNotNullParameter(schema, "schema");
                                                Event.Builder builder = Event.builder("mp_dynamic_container_event_listen", bdpAppContext, null, null);
                                                builder.kv("schema", schema);
                                                builder.kv("events", string);
                                                builder.flush();
                                            }
                                        }
                                        callbackOk();
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -33456651:
                        if (!apiName.equals("openBulletContainer")) {
                            return null;
                        }
                        return new OpenBulletContainer(iApiRuntime, C2226881Bz1.LIZ);
                    case 436963881:
                        if (!apiName.equals("publishBulletEvent")) {
                            return null;
                        }
                        return new AbstractC2226271By2(iApiRuntime, C2226881Bz1.LIZJ) { // from class: X.1By4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1By2
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C2226281By3 c2226281By3 = new C2226281By3(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2226281By3.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
                                        String str = c2226281By3.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
                                        bdpBulletService.publishBulletEvent(true, str, c2226281By3.LIZJ);
                                        callbackOk();
                                        BdpAppContext bdpAppContext = this.LIZ;
                                        JSONObject jSONObject = c2226281By3.LIZJ;
                                        String strOptString = null;
                                        if (jSONObject != null) {
                                            strOptString = jSONObject.optString("containerId", null);
                                        }
                                        C2226341By9.LIZ(bdpAppContext, strOptString);
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 580817110:
                        if (!apiName.equals("getContainersInfo")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity = C2226881Bz1.LIZLLL;
                        return new AbstractC2226941Bz7(iApiRuntime, apiInfoEntity) { // from class: X.1Bz6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1Bz7
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        JSONArray jSONArrayPublishContainersInfo;
                                        BulletContextService bulletContextService;
                                        C2226951Bz8 c2226951Bz8 = new C2226951Bz8(apiInvokeInfo2);
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        String appId = this.LIZ.getAppInfo().getAppId();
                                        String str = c2226951Bz8.LIZ;
                                        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
                                        if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
                                            jSONArrayPublishContainersInfo = bulletContextService.publishContainersInfo(str, true, "GetContainersInfo");
                                        } else {
                                            jSONArrayPublishContainersInfo = null;
                                        }
                                        C2226961Bz9 c2226961Bz9 = new C2226961Bz9();
                                        c2226961Bz9.LIZ.put("info", jSONArrayPublishContainersInfo);
                                        callbackOk(c2226961Bz9.LIZ);
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 970609146:
                        if (!apiName.equals("preloadBulletResources")) {
                            return null;
                        }
                        return new C2226231Bxy(iApiRuntime, C2226881Bz1.LJI);
                    default:
                        return null;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new C2223361BtL("");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new PerformanceMonitor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new MiniGameBulletCard();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new IApiHandlerFetcher() { // from class: X.1Bz4
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
                return Collections.emptyMap();
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final AbsApiHandler fetchApiHandler(final IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
                String apiName = apiInvokeInfo.getApiName();
                apiName.getClass();
                switch (apiName.hashCode()) {
                    case -1752296793:
                        if (!apiName.equals("updateGameContainerFrame")) {
                            return null;
                        }
                        return new UpdateGameContainerFrameApiHandler(iApiRuntime, C2226921Bz5.LJ);
                    case -1265026473:
                        if (!apiName.equals("publishGameBulletEvent")) {
                            return null;
                        }
                        return new AbstractC2225781BxF(iApiRuntime, C2226921Bz5.LIZJ) { // from class: X.1BxG
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1BxF
                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                                        C2225771BxE c2225771BxE = new C2225771BxE(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2225771BxE.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("data", c2225771BxE.LIZJ);
                                        jSONObject.put("eventName", c2225771BxE.LIZIZ);
                                        ((BdpGameBulletService) BdpManager.getInst().getService(BdpGameBulletService.class)).publishBulletEvent(true, "mg_tmg_publish_to_lynx_event", jSONObject);
                                        callbackOk();
                                        String strOptString = c2225771BxE.LIZJ.optString("containerId", null);
                                        if (strOptString != null) {
                                            C2226371ByC.LIZ(strOptString);
                                        }
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 253151797:
                        if (!apiName.equals("closeGameBulletContainer")) {
                            return null;
                        }
                        return new AbstractC2226301By5(iApiRuntime, C2226921Bz5.LIZIZ) { // from class: X.1By7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1By5
                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C2226311By6 c2226311By6 = new C2226311By6(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2226311By6.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        Lazy lazy = GameBullet.LIZ;
                                        String str = c2226311By6.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.containerId");
                                        GameBullet.LIZ(str);
                                        String str2 = c2226311By6.LIZIZ;
                                        if (str2 != null) {
                                            C2226371ByC.LIZ(str2);
                                        }
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 828730984:
                        if (!apiName.equals("getGameContainersInfo")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity = C2226921Bz5.LIZLLL;
                        return new AbstractC2226981BzB(iApiRuntime, apiInfoEntity) { // from class: X.1BzA
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1BzB
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                                        JSONArray jSONArrayPublishContainersInfo;
                                        com.bytedance.bdp.app.minigame.lynx.service.BulletContextService bulletContextService;
                                        C2226991BzC c2226991BzC = new C2226991BzC(apiInvokeInfo2);
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        String appId = this.LIZ.getAppInfo().getAppId();
                                        String str = c2226991BzC.LIZ;
                                        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
                                        if (appContextByAppId != null && (bulletContextService = (com.bytedance.bdp.app.minigame.lynx.service.BulletContextService) appContextByAppId.getService(com.bytedance.bdp.app.minigame.lynx.service.BulletContextService.class)) != null) {
                                            jSONArrayPublishContainersInfo = bulletContextService.publishContainersInfo(str, true, "GetContainersInfo");
                                        } else {
                                            jSONArrayPublishContainersInfo = null;
                                        }
                                        C2227001BzD c2227001BzD = new C2227001BzD();
                                        c2227001BzD.LIZ.put("info", jSONArrayPublishContainersInfo);
                                        callbackOk(c2227001BzD.LIZ);
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1944726691:
                        if (!apiName.equals("openGameBulletContainer")) {
                            return null;
                        }
                        return new C2226181Bxt(iApiRuntime, C2226921Bz5.LIZ);
                    default:
                        return null;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new C1C0E() { // from class: X.1C0F
            @Override // X.C1C0E, java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                if (runnable == null) {
                    return;
                }
                BdpPool.executeQuickly(runnable);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new C1C0E();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new IApiHandlerFetcher() { // from class: X.1BzL
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
                return Collections.emptyMap();
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final AbsApiHandler fetchApiHandler(final IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
                String apiName = apiInvokeInfo.getApiName();
                apiName.getClass();
                switch (apiName.hashCode()) {
                    case -1317783337:
                        if (!apiName.equals("dxppAd")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity = C2227091BzM.LIZIZ;
                        return new AbstractC2227181BzV(iApiRuntime, apiInfoEntity) { // from class: X.1BzO
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1BzV
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        ApiCallbackData apiCallbackData = new C2395051Iia(apiInvokeInfo2).LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C2227111BzO c2227111BzO = (C2227111BzO) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        AdSiteService adSiteService = (AdSiteService) c2227111BzO.LIZ.getService(AdSiteService.class);
                                        if (!adSiteService.isSupportDxppManager()) {
                                            c2227111BzO.callbackFeatureNotSupport();
                                            return;
                                        }
                                        JSONObject json = apiInvokeInfo2.getJsonParams().toJson();
                                        ParamCheckModel paramCheckModelCheckParams = AdSiteDxppModel.checkParams(json);
                                        if (paramCheckModelCheckParams != null) {
                                            if (paramCheckModelCheckParams.required) {
                                                AbsApiHandler.Companion companion = AbsApiHandler.Companion;
                                                String apiName2 = c2227111BzO.getApiName();
                                                String str = paramCheckModelCheckParams.name;
                                                Intrinsics.checkNotNullExpressionValue(str, "invalidResult.name");
                                                c2227111BzO.callbackData(companion.buildParamsIsRequired(apiName2, str));
                                                return;
                                            }
                                            AbsApiHandler.Companion companion2 = AbsApiHandler.Companion;
                                            String apiName3 = c2227111BzO.getApiName();
                                            String str2 = paramCheckModelCheckParams.name;
                                            Intrinsics.checkNotNullExpressionValue(str2, "invalidResult.name");
                                            String simpleName = paramCheckModelCheckParams.type.getSimpleName();
                                            Intrinsics.checkNotNullExpressionValue(simpleName, "invalidResult.type.simpleName");
                                            c2227111BzO.callbackData(companion2.buildParamTypeInvalid(apiName3, str2, simpleName));
                                            return;
                                        }
                                        AdSiteDxppModel model = AdSiteDxppModel.fromJson(json);
                                        Intrinsics.checkNotNullExpressionValue(model, "model");
                                        adSiteService.dxppAd(model, new AdSiteCallback<Object>() { // from class: X.1BzY
                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback
                                            public final void onSuccess(Object obj) {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback
                                            public final void onFailure(int i, String str3, Throwable th) {
                                                if (i != -2) {
                                                    if (i != -1) {
                                                        if (th != null) {
                                                            callbackNativeException(th);
                                                            return;
                                                        } else {
                                                            callbackUnknownError("dxppAd");
                                                            return;
                                                        }
                                                    }
                                                    callbackFeatureNotSupport();
                                                    return;
                                                }
                                                callbackInternalError("ipc failure");
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1023873614:
                        if (!apiName.equals("openAdLandPageLinks")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity2 = C2227091BzM.LJ;
                        return new AbstractC2227161BzT(iApiRuntime, apiInfoEntity2) { // from class: X.1BzP
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity2) { // from class: X.1BzT
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        ApiCallbackData apiCallbackData = new C1801990wss(apiInvokeInfo2).LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C2227121BzP c2227121BzP = (C2227121BzP) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        AdSiteService adSiteService = (AdSiteService) c2227121BzP.LIZ.getService(AdSiteService.class);
                                        if (!adSiteService.isSupportDxppManager()) {
                                            c2227121BzP.callbackFeatureNotSupport();
                                            return;
                                        }
                                        JSONObject json = apiInvokeInfo2.getJsonParams().toJson();
                                        ParamCheckModel paramCheckModelCheckParams = AdSiteOpenModel.checkParams(json);
                                        if (paramCheckModelCheckParams != null) {
                                            if (paramCheckModelCheckParams.required) {
                                                AbsApiHandler.Companion companion = AbsApiHandler.Companion;
                                                String apiName2 = c2227121BzP.getApiName();
                                                String str = paramCheckModelCheckParams.name;
                                                Intrinsics.checkNotNullExpressionValue(str, "invalidResult.name");
                                                c2227121BzP.callbackData(companion.buildParamsIsRequired(apiName2, str));
                                                return;
                                            }
                                            AbsApiHandler.Companion companion2 = AbsApiHandler.Companion;
                                            String apiName3 = c2227121BzP.getApiName();
                                            String str2 = paramCheckModelCheckParams.name;
                                            Intrinsics.checkNotNullExpressionValue(str2, "invalidResult.name");
                                            String simpleName = paramCheckModelCheckParams.type.getSimpleName();
                                            Intrinsics.checkNotNullExpressionValue(simpleName, "invalidResult.type.simpleName");
                                            c2227121BzP.callbackData(companion2.buildParamTypeInvalid(apiName3, str2, simpleName));
                                            return;
                                        }
                                        final AdSiteOpenModel adSiteOpenModelFromJson = AdSiteOpenModel.fromJson(json);
                                        if (TextUtils.isEmpty(adSiteOpenModelFromJson.type)) {
                                            if (adSiteOpenModelFromJson.getDataJson() == null) {
                                                c2227121BzP.callbackData(ApiCallbackData.Builder.createFail(c2227121BzP.getApiName(), "data is invalid", 20000, 99, "D").build());
                                                return;
                                            }
                                        } else if (TextUtils.isEmpty(adSiteOpenModelFromJson.schema)) {
                                            c2227121BzP.callbackData(ApiCallbackData.Builder.createFail(c2227121BzP.getApiName(), "schema is invalid", 20000, 99, "D").build());
                                            return;
                                        }
                                        adSiteService.openAdLandPageLinks(adSiteOpenModelFromJson, new AdSiteOpenListener() { // from class: X.1BzS
                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenListener
                                            public final void onSuccess() {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenListener
                                            public final void onFailure() {
                                                if (TextUtils.isEmpty(adSiteOpenModelFromJson.type)) {
                                                    C2227121BzP c2227121BzP2 = c2227121BzP;
                                                    c2227121BzP2.callbackData(ApiCallbackData.Builder.createFail(c2227121BzP2.getApiName(), "open fail", 21102, 2, "F").build());
                                                } else {
                                                    C2227121BzP c2227121BzP3 = c2227121BzP;
                                                    c2227121BzP3.callbackData(ApiCallbackData.Builder.createFail(c2227121BzP3.getApiName(), String.format("open schema fail, schema is %s", adSiteOpenModelFromJson.schema), 21101, 1, "F").build());
                                                }
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity2);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity2, "apiInfoEntity");
                            }
                        };
                    case -1491591:
                        if (!apiName.equals("sendAdLog")) {
                            return null;
                        }
                        return new AbstractC1796070wjK(iApiRuntime, C2227091BzM.LJII) { // from class: X.0wjM
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0wjK
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        ApiCallbackData apiCallbackData = new C1796080wjL(apiInvokeInfo2).LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        if (((AdSiteService) this.LIZ.getService(AdSiteService.class)).sendAdLog(apiInvokeInfo2.getJsonParams().toJson())) {
                                            callbackOk();
                                        } else {
                                            callbackFeatureNotSupport();
                                        }
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 9019959:
                        if (!apiName.equals("sendLogV1")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity3 = C2227091BzM.LJI;
                        return new AbstractC2227231Bza(iApiRuntime, apiInfoEntity3) { // from class: X.1BzQ
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity3) { // from class: X.1Bza
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        long jLongValue;
                                        C2227241Bzb c2227241Bzb = new C2227241Bzb(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2227241Bzb.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        String str = c2227241Bzb.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.tag");
                                        String str2 = c2227241Bzb.LIZJ;
                                        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.label");
                                        Long l = c2227241Bzb.LIZLLL;
                                        long jLongValue2 = 0;
                                        if (l != null) {
                                            Intrinsics.checkNotNull(l);
                                            jLongValue = l.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        Long l2 = c2227241Bzb.LJ;
                                        if (l2 != null) {
                                            Intrinsics.checkNotNull(l2);
                                            jLongValue2 = l2.longValue();
                                        }
                                        if (((AdSiteService) this.LIZ.getService(AdSiteService.class)).sendLogV1("umeng", str, str2, jLongValue, jLongValue2, c2227241Bzb.LJFF)) {
                                            callbackOk();
                                        } else {
                                            callbackFeatureNotSupport();
                                        }
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity3);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity3, "apiInfoEntity");
                            }
                        };
                    case 9019961:
                        if (!apiName.equals("sendLogV3")) {
                            return null;
                        }
                        return new AbstractC2225711Bx8(iApiRuntime, C2227091BzM.LJFF) { // from class: X.1Bx9
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1Bx8
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C2225701Bx7 c2225701Bx7 = new C2225701Bx7(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2225701Bx7.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        AdSiteService adSiteService = (AdSiteService) this.LIZ.getService(AdSiteService.class);
                                        String str = c2225701Bx7.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
                                        if (adSiteService.sendLogV3(str, c2225701Bx7.LIZJ)) {
                                            callbackOk();
                                        } else {
                                            callbackFeatureNotSupport();
                                        }
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 196312531:
                        if (!apiName.equals("unsubscribeAppAd")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity4 = C2227091BzM.LIZLLL;
                        return new AbstractC2227191BzW(iApiRuntime, apiInfoEntity4) { // from class: X.1BzR
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity4) { // from class: X.1BzW
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                                        ApiCallbackData apiCallbackData = new C2395071Iic(apiInvokeInfo2).LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C2227141BzR c2227141BzR = (C2227141BzR) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        AdSiteService adSiteService = (AdSiteService) c2227141BzR.LIZ.getService(AdSiteService.class);
                                        if (!adSiteService.isSupportDxppManager()) {
                                            c2227141BzR.callbackFeatureNotSupport();
                                            return;
                                        }
                                        JSONObject json = apiInvokeInfo2.getJsonParams().toJson();
                                        ParamCheckModel paramCheckModelCheckParams = AdSiteDxppModel.checkParams(json);
                                        if (paramCheckModelCheckParams != null) {
                                            if (paramCheckModelCheckParams.required) {
                                                AbsApiHandler.Companion companion = AbsApiHandler.Companion;
                                                String apiName2 = c2227141BzR.getApiName();
                                                String str = paramCheckModelCheckParams.name;
                                                Intrinsics.checkNotNullExpressionValue(str, "invalidResult.name");
                                                c2227141BzR.callbackData(companion.buildParamsIsRequired(apiName2, str));
                                                return;
                                            }
                                            AbsApiHandler.Companion companion2 = AbsApiHandler.Companion;
                                            String apiName3 = c2227141BzR.getApiName();
                                            String str2 = paramCheckModelCheckParams.name;
                                            Intrinsics.checkNotNullExpressionValue(str2, "invalidResult.name");
                                            String simpleName = paramCheckModelCheckParams.type.getSimpleName();
                                            Intrinsics.checkNotNullExpressionValue(simpleName, "invalidResult.type.simpleName");
                                            c2227141BzR.callbackData(companion2.buildParamTypeInvalid(apiName3, str2, simpleName));
                                            return;
                                        }
                                        AdSiteDxppModel model = AdSiteDxppModel.fromJson(json);
                                        Intrinsics.checkNotNullExpressionValue(model, "model");
                                        adSiteService.unsubscribeAppAd(model, new AdSiteCallback<Object>() { // from class: X.1C0J
                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback
                                            public final void onSuccess(Object obj) {
                                                callbackOk();
                                                C2227141BzR c2227141BzR2 = c2227141BzR;
                                                ApiInvokeInfo apiInvokeInfo3 = apiInvokeInfo2;
                                                c2227141BzR2.getClass();
                                                IApiRuntimeBase apiRuntime = apiInvokeInfo3.getApiRuntime();
                                                ApiInvokeInfo.Builder.Companion companion3 = ApiInvokeInfo.Builder.Companion;
                                                IApiRuntimeBase currentApiRuntime = c2227141BzR2.getCurrentApiRuntime();
                                                C1C0M c1c0m = new C1C0M();
                                                c1c0m.LIZ.put("appad", apiInvokeInfo3.getJsonParams().toJson());
                                                c1c0m.LIZ.put("status", "unsubscribed");
                                                c1c0m.LIZ.put("message", "success");
                                                apiRuntime.handleApiInvoke(companion3.create(currentApiRuntime, "onDxppAdStatusChange", new BdpCpApiInvokeParam(c1c0m.LIZ)).build());
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback
                                            public final void onFailure(int i, String str3, Throwable th) {
                                                if (i != -2) {
                                                    if (i != -1) {
                                                        if (th != null) {
                                                            callbackNativeException(th);
                                                            return;
                                                        } else {
                                                            callbackUnknownError("unsubscribeAppAd");
                                                            return;
                                                        }
                                                    }
                                                    callbackFeatureNotSupport();
                                                    return;
                                                }
                                                callbackInternalError("ipc failure");
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity4);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity4, "apiInfoEntity");
                            }
                        };
                    case 213265471:
                        if (!apiName.equals("getAdSiteBaseInfo")) {
                            return null;
                        }
                        return new AbstractC497300JVl(iApiRuntime, C2227091BzM.LJIIIZ) { // from class: X.0JVk
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                HostInfoService hostInfoService = (HostInfoService) this.LIZ.getService(HostInfoService.class);
                                DeviceInfoService deviceInfoService = (DeviceInfoService) this.LIZ.getService(DeviceInfoService.class);
                                DeviceService deviceService = (DeviceService) this.LIZ.getService(DeviceService.class);
                                SandboxAppService sandboxAppService = (SandboxAppService) this.LIZ.getService(SandboxAppService.class);
                                AdSiteService adSiteService = (AdSiteService) this.LIZ.getService(AdSiteService.class);
                                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                                RegularHostAppInfo regularHostAppInfo = hostInfoService.getRegularHostAppInfo();
                                RegularDeviceInfo regularDeviceInfo = deviceInfoService.getRegularDeviceInfo();
                                RealtimeDeviceInfo realtimeDeviceInfo = deviceInfoService.getRealtimeDeviceInfo();
                                HostAppUserInfo hostAppUserInfo = hostInfoService.getHostAppUserInfo();
                                sandboxJsonObject.put("page_type", Integer.valueOf(adSiteService.getPageType()));
                                sandboxJsonObject.put(Constants.APP_ID, regularHostAppInfo.getAppId());
                                sandboxJsonObject.put("app_name", regularHostAppInfo.getAppName());
                                sandboxJsonObject.put("channel", regularHostAppInfo.getChannel());
                                sandboxJsonObject.put(Constants.EXTRA_KEY_APP_VERSION, regularHostAppInfo.getVersionCode());
                                sandboxJsonObject.put("version_code", regularHostAppInfo.getUpdateVersionCode());
                                sandboxJsonObject.put("device_type", regularDeviceInfo.getModel());
                                sandboxJsonObject.put("os_version", regularDeviceInfo.getOsVersion());
                                String osName = regularDeviceInfo.getOsName();
                                Locale ROOT = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                String lowerCase = osName.toLowerCase(ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                sandboxJsonObject.put("os", lowerCase);
                                sandboxJsonObject.put("m_app_id", sandboxAppService.getAppId());
                                sandboxJsonObject.put("load_duration", Long.valueOf(sandboxAppService.getLoadDuration()));
                                sandboxJsonObject.put("net_type", deviceService.getNetworkManager().getNetworkType());
                                sandboxJsonObject2.put("user_id", hostAppUserInfo.getUserId());
                                sandboxJsonObject2.put("device_id", realtimeDeviceInfo.getDeviceId());
                                sandboxJsonObject2.put("is_login", Boolean.valueOf(hostAppUserInfo.isLogin()));
                                C497310JVm c497310JVm = new C497310JVm();
                                c497310JVm.LIZ.put("adInfo", adSiteService.getAdParams());
                                c497310JVm.LIZ.put("appInfo", sandboxJsonObject.toJson());
                                c497310JVm.LIZ.put("userInfo", sandboxJsonObject2.toJson());
                                callbackOk(c497310JVm.LIZ);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1472294650:
                        if (!apiName.equals("subscribeAppAd")) {
                            return null;
                        }
                        return new C1C0K(iApiRuntime, C2227091BzM.LIZ);
                    case 2050035697:
                        if (!apiName.equals("cancelDxppAd")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity5 = C2227091BzM.LIZJ;
                        return new AbstractC2227171BzU(iApiRuntime, apiInfoEntity5) { // from class: X.1BzN
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity5) { // from class: X.1BzU
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                                        ApiCallbackData apiCallbackData = new C2395041IiZ(apiInvokeInfo2).LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C2227101BzN c2227101BzN = (C2227101BzN) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        AdSiteService adSiteService = (AdSiteService) c2227101BzN.LIZ.getService(AdSiteService.class);
                                        if (!adSiteService.isSupportDxppManager()) {
                                            c2227101BzN.callbackFeatureNotSupport();
                                            return;
                                        }
                                        JSONObject json = apiInvokeInfo2.getJsonParams().toJson();
                                        ParamCheckModel paramCheckModelCheckParams = AdSiteDxppModel.checkParams(json);
                                        if (paramCheckModelCheckParams != null) {
                                            if (paramCheckModelCheckParams.required) {
                                                AbsApiHandler.Companion companion = AbsApiHandler.Companion;
                                                String apiName2 = c2227101BzN.getApiName();
                                                String str = paramCheckModelCheckParams.name;
                                                Intrinsics.checkNotNullExpressionValue(str, "invalidResult.name");
                                                c2227101BzN.callbackData(companion.buildParamsIsRequired(apiName2, str));
                                                return;
                                            }
                                            AbsApiHandler.Companion companion2 = AbsApiHandler.Companion;
                                            String apiName3 = c2227101BzN.getApiName();
                                            String str2 = paramCheckModelCheckParams.name;
                                            Intrinsics.checkNotNullExpressionValue(str2, "invalidResult.name");
                                            String simpleName = paramCheckModelCheckParams.type.getSimpleName();
                                            Intrinsics.checkNotNullExpressionValue(simpleName, "invalidResult.type.simpleName");
                                            c2227101BzN.callbackData(companion2.buildParamTypeInvalid(apiName3, str2, simpleName));
                                            return;
                                        }
                                        AdSiteDxppModel model = AdSiteDxppModel.fromJson(json);
                                        Intrinsics.checkNotNullExpressionValue(model, "model");
                                        adSiteService.cancelDxppAd(model, new AdSiteCallback<Object>() { // from class: X.1C0I
                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback
                                            public final void onSuccess(Object obj) {
                                                callbackOk();
                                                C2227101BzN c2227101BzN2 = c2227101BzN;
                                                ApiInvokeInfo apiInvokeInfo3 = apiInvokeInfo2;
                                                c2227101BzN2.getClass();
                                                IApiRuntimeBase apiRuntime = apiInvokeInfo3.getApiRuntime();
                                                ApiInvokeInfo.Builder.Companion companion3 = ApiInvokeInfo.Builder.Companion;
                                                IApiRuntimeBase currentApiRuntime = c2227101BzN2.getCurrentApiRuntime();
                                                C1C0M c1c0m = new C1C0M();
                                                c1c0m.LIZ.put("appad", apiInvokeInfo3.getJsonParams().toJson());
                                                c1c0m.LIZ.put("status", "cancel_download");
                                                c1c0m.LIZ.put("message", "success");
                                                apiRuntime.handleApiInvoke(companion3.create(currentApiRuntime, "onDxppAdStatusChange", new BdpCpApiInvokeParam(c1c0m.LIZ)).build());
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback
                                            public final void onFailure(int i, String str3, Throwable th) {
                                                if (i != -2) {
                                                    if (i != -1) {
                                                        if (th != null) {
                                                            callbackNativeException(th);
                                                            return;
                                                        } else {
                                                            callbackUnknownError("cancelDxppAd");
                                                            return;
                                                        }
                                                    }
                                                    callbackFeatureNotSupport();
                                                    return;
                                                }
                                                callbackInternalError("ipc failure");
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity5);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity5, "apiInfoEntity");
                            }
                        };
                    case 2051718124:
                        if (!apiName.equals("adTrackUrls")) {
                            return null;
                        }
                        return new AbstractC1796030wjG(iApiRuntime, C2227091BzM.LJIIIIZZ) { // from class: X.0wjI
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0wjG
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C1796040wjH c1796040wjH = new C1796040wjH(apiInvokeInfo2);
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        ArrayList arrayList = new ArrayList();
                                        JSONArray jSONArray = c1796040wjH.LIZ;
                                        if (jSONArray != null) {
                                            Intrinsics.checkNotNull(jSONArray);
                                            int length = jSONArray.length();
                                            for (int i = 0; i < length; i++) {
                                                try {
                                                    JSONArray jSONArray2 = c1796040wjH.LIZ;
                                                    Intrinsics.checkNotNull(jSONArray2);
                                                    String string = JSONArrayProtectorUtils.getString(jSONArray2, i);
                                                    Intrinsics.checkNotNullExpressionValue(string, "paramParser.urls!!.getString(i)");
                                                    arrayList.add(string);
                                                } catch (JSONException e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.com2.adc8.ha.adt8", "hapi", "org/json/JSONException", ProfileManager.VERSION);
                                                    BdpLogger.e("AdTrackUrlsApiHandler", e);
                                                }
                                            }
                                        }
                                        AdSiteService adSiteService = (AdSiteService) this.LIZ.getService(AdSiteService.class);
                                        JSONObject jSONObject = c1796040wjH.LIZIZ;
                                        Intrinsics.checkNotNull(jSONObject);
                                        if (adSiteService.adTrackUrls(arrayList, jSONObject)) {
                                            callbackOk();
                                        } else {
                                            callbackFeatureNotSupport();
                                        }
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    default:
                        return null;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new float[8];
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new float[8];
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new IApiHandlerFetcher() { // from class: X.1BzF
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
                return Collections.emptyMap();
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final AbsApiHandler fetchApiHandler(IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
                String apiName = apiInvokeInfo.getApiName();
                apiName.getClass();
                switch (apiName.hashCode()) {
                    case 250848584:
                        if (!apiName.equals("loadOfflineScript")) {
                            return null;
                        }
                        return new AbstractC1802050wsy(iApiRuntime, C2227031BzG.LIZJ) { // from class: X.0wt0
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0wsy
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        String str;
                                        C1802060wsz c1802060wsz = new C1802060wsz(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c1802060wsz.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C1802070wt0 c1802070wt0 = (C1802070wt0) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        LoadOfflineScriptResultCallback loadOfflineScriptResultCallback = new LoadOfflineScriptResultCallback() { // from class: X.0wsx
                                            @Override // com.bytedance.bdp.cpapi.impl.handler.innerability.LoadOfflineScriptResultCallback
                                            public final void onSuccess() {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.cpapi.impl.handler.innerability.LoadOfflineScriptResultCallback
                                            public final void LIZ(String msg) {
                                                Intrinsics.checkNotNullParameter(msg, "msg");
                                                callbackInternalError(msg);
                                            }

                                            @Override // com.bytedance.bdp.cpapi.impl.handler.innerability.LoadOfflineScriptResultCallback
                                            public final void LIZIZ(LoadOfflineScriptResultCallback.LoadOfflineScriptError loadOfflineScriptError, String str2) {
                                                int i;
                                                if (loadOfflineScriptError == null) {
                                                    i = -1;
                                                } else {
                                                    i = C1802030wsw.LIZ[loadOfflineScriptError.ordinal()];
                                                }
                                                if (i != 1) {
                                                    if (i != 2) {
                                                        C1802070wt0 c1802070wt02 = c1802070wt0;
                                                        if (str2 == null) {
                                                            str2 = "";
                                                        }
                                                        c1802070wt02.callbackInternalError(str2);
                                                        return;
                                                    }
                                                    C1802070wt0 c1802070wt03 = c1802070wt0;
                                                    ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(c1802070wt03.getApiName(), String.format("%s", str2), 21102, 2, "F");
                                                    builderCreateFail.responseData(null);
                                                    c1802070wt03.callbackData(builderCreateFail.build());
                                                    return;
                                                }
                                                C1802070wt0 c1802070wt04 = c1802070wt0;
                                                ApiCallbackData.Builder builderCreateFail2 = ApiCallbackData.Builder.createFail(c1802070wt04.getApiName(), String.format("%s", str2), 21101, 1, "F");
                                                builderCreateFail2.responseData(null);
                                                c1802070wt04.callbackData(builderCreateFail2.build());
                                            }
                                        };
                                        int length = c1802060wsz.LIZIZ.length();
                                        String str2 = null;
                                        for (int i = 0; i < length; i++) {
                                            String string = c1802060wsz.LIZIZ.get(i).toString();
                                            String separator = File.separator;
                                            Intrinsics.checkNotNullExpressionValue(separator, "separator");
                                            if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) separator, false, 2, (Object) null)) {
                                                break;
                                            }
                                            if (str2 == null) {
                                                str2 = (String) StringsKt__StringsKt.split$default((CharSequence) string, new String[]{separator}, false, 0, 6, (Object) null).get(0);
                                            } else if (!Intrinsics.areEqual(str2, StringsKt__StringsKt.split$default((CharSequence) string, new String[]{separator}, false, 0, 6, (Object) null).get(0))) {
                                                str = "packageNames' prefixes are different";
                                                break;
                                            }
                                        }
                                        str = "";
                                        if (TextUtils.isEmpty(str2)) {
                                            str = "packageNames' prefixes is / or empty";
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            loadOfflineScriptResultCallback.LIZ(str);
                                            return;
                                        }
                                        InnerLoadOfflineScriptService innerLoadOfflineScriptService = (InnerLoadOfflineScriptService) c1802070wt0.LIZ.getService(InnerLoadOfflineScriptService.class);
                                        Intrinsics.checkNotNull(str2);
                                        JSONArray jSONArray = c1802060wsz.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.packageNames");
                                        innerLoadOfflineScriptService.loadOfflineScript(str2, jSONArray, loadOfflineScriptResultCallback);
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1819162920:
                        if (!apiName.equals("onUserCaptureScreen")) {
                            return null;
                        }
                        return new UserCaptureScreenApiHandler(iApiRuntime, C2227031BzG.LIZ);
                    case 2081270680:
                        if (!apiName.equals("offUserCaptureScreen")) {
                            return null;
                        }
                        return new UserCaptureScreenApiHandler(iApiRuntime, C2227031BzG.LIZIZ);
                    default:
                        return null;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new C2227011BzE();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_transcode_novel", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_transcode_video", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return AccountProxyService.userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_synthesis_dialog", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return SettingsManager.getInstance().getStringValue("search_web_search_bar_default_content", "搜你想看的");
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new C1CMW(new C1CMX(new float[0]));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return SystemInfoUtil.getDeviceScores(BdpBaseApp.getApplication());
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return WebImageCachePool.newProxyCache(WebImageCachePool.getCacheFile(), WorkerPrefetchSetting.imageCacheSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        CookieManager.getInstance();
        WebViewWarmUpHelper.INSTANCE.setWarmupLibLoadCpuTime(SystemClock.elapsedRealtime());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_TTREQUEST_CONFIG});
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return C2220921BpP.LIZIZ(TriggerType.BOTH, 10, false, 12);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return C2220921BpP.LIZIZ(TriggerType.BOTH, 10, true, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return C2220921BpP.LIZJ(TriggerType.BOTH, 10485760L, false, 12);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return C2220921BpP.LIZJ(TriggerType.BOTH, 10L, true, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_TTREQUEST_CONFIG});
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        if (SearchNovelReaderAB.LIZ()) {
            return new SearchNovelHelper();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Boolean.valueOf(SearchTool.LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return (TranscodingApi) SearchApi.LJFF().create(TranscodingApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        ABManager aBManager = ABManager.getInstance();
        C1791070wbG c1791070wbG = CleanByAvailableStorageAB.LIZ;
        C1791070wbG c1791070wbG2 = (C1791070wbG) aBManager.getValueSafely(true, "storage_clean_by_available_storage", 31744, C1791070wbG.class, c1791070wbG);
        if (c1791070wbG2 != null) {
            return c1791070wbG2;
        }
        return c1791070wbG;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("debug : ");
        sb.append(BtmHostDependManager.INSTANCE.getDebug());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return (C2219501Bn7) ABManager.getInstance().getValueSafely(true, "leak_object_remove_ab", 31744, C2219501Bn7.class, LeakObjectRemoveAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PoiImConfig poiImConfig = LsImSetting.LIZ;
        PoiImConfig poiImConfig2 = (PoiImConfig) settingsManager.getValueSafely("poi_im_settings", PoiImConfig.class, poiImConfig);
        if (poiImConfig2 == null) {
            LsImSetting.INSTANCE.getClass();
            return poiImConfig;
        }
        return poiImConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return (IMannorDownloaderIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(IMannorDownloaderIpcProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        ABManager aBManager = ABManager.getInstance();
        PangolinAdSdkConfig pangolinAdSdkConfig = PangolinAdSdkConfigAb.LIZ;
        PangolinAdSdkConfig pangolinAdSdkConfig2 = (PangolinAdSdkConfig) aBManager.getValueSafely(true, "pangolin_ad_sdk_config", 31744, PangolinAdSdkConfig.class, pangolinAdSdkConfig);
        if (pangolinAdSdkConfig2 == null) {
            PangolinAdSdkConfigAb.INSTANCE.getClass();
            return pangolinAdSdkConfig;
        }
        return pangolinAdSdkConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_transcoding_can_skip_dialog", 31744, 0);
        Lazy lazy = NovelTranscodeDefaultEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_landing_page_optimize", 31744, 0);
        Lazy lazy = SearchLandingPageOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_web_transcoding_optimize_enable", 31744, 0);
        Lazy lazy = SearchWebTranscodingOptimizeEnableAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(WebImageCachePool.application), "preload_cache/images");
        file.mkdirs();
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return (PreloadTimelineProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(PreloadTimelineProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject config = PreloadTimelineProviderImpl.Companion.getConfig();
        if (config != null) {
            return config.optJSONObject("entry_type_config");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ProcessManager.getApplication()), "bdp/miniAppLaunchInfo/preload");
        file.mkdirs();
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Integer.valueOf(BdpDynamicContainerSettingsHelper.INSTANCE.getBdpDynamicContainerConfig().optInt("enableLynxInitAgain", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Integer.valueOf(BdpDynamicContainerSettingsHelper.INSTANCE.getBdpDynamicContainerConfig().optInt("enableLynxMonitorInitAgain", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getProcessSafeSp(OrderCommentConfig.Companion.getApplicationContext(), OrderCommentConfig.SP_NAME);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        BdpLogger.i("WebViewWarmUpHelper", "warm up browser process in main process");
        WebStorage.getInstance();
        WebViewWarmUpHelper.INSTANCE.setWarmupBrowserProcessCpuTime(SystemClock.elapsedRealtime());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        BdpLogger.i("WebViewWarmUpHelper", "warm up browser process in mini process");
        WebStorage.getInstance();
        WebViewWarmUpHelper.INSTANCE.setWarmupBrowserProcessCpuTime(SystemClock.elapsedRealtime());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        double overall = SystemInfoUtil.getDeviceScores(BdpBaseApp.getApplication()).getOverall();
        if (overall == 0.0d) {
            overall = 6.5d;
        }
        return Double.valueOf(overall);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject largeScreenConfig = BdpLargeScreenConfig.INSTANCE.getLargeScreenConfig();
        boolean zOptBoolean = false;
        if (largeScreenConfig != null) {
            zOptBoolean = largeScreenConfig.optBoolean("ad", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject largeScreenConfig = BdpLargeScreenConfig.INSTANCE.getLargeScreenConfig();
        boolean zOptBoolean = true;
        if (largeScreenConfig != null) {
            zOptBoolean = largeScreenConfig.optBoolean("followHost", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject largeScreenConfig = BdpLargeScreenConfig.INSTANCE.getLargeScreenConfig();
        boolean zOptBoolean = false;
        if (largeScreenConfig != null) {
            zOptBoolean = largeScreenConfig.optBoolean("foreground", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject largeScreenConfig = BdpLargeScreenConfig.INSTANCE.getLargeScreenConfig();
        boolean zOptBoolean = true;
        if (largeScreenConfig != null) {
            zOptBoolean = largeScreenConfig.optBoolean("listenerConfigChange", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject largeScreenConfig = BdpLargeScreenConfig.INSTANCE.getLargeScreenConfig();
        long jOptLong = 1000;
        if (largeScreenConfig != null) {
            jOptLong = largeScreenConfig.optLong("isResizableTimeOut", 1000L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        FlowAdSettingsHelper flowAdSettingsHelper = FlowAdSettingsHelper.INSTANCE;
        JSONObject settings = MiniAppSettingsHelper.getSettings(flowAdSettingsHelper.getAB_KEY());
        boolean zOptBoolean = false;
        if (settings != null) {
            zOptBoolean = settings.optBoolean(flowAdSettingsHelper.getOPEN_KEY(), false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return (MiniAppStatusListenerIpc) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MiniAppStatusListenerIpc.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        IDuxToastOperation iDuxToastOperation;
        WeakReference<IDuxToastOperation> weakReference = DuxToastV2.LIZ;
        if (weakReference != null && (iDuxToastOperation = weakReference.get()) != null) {
            iDuxToastOperation.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuxEmojiService.class, false);
        if (serviceFromMap != null) {
            return (IDuxEmojiService) serviceFromMap;
        }
        return DuxEmojiServiceImpl.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuxEmojiService.class, false);
        if (serviceFromMap != null) {
            return (IDuxEmojiService) serviceFromMap;
        }
        return DuxEmojiServiceImpl.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuxEmojiService.class, false);
        if (serviceFromMap != null) {
            return (IDuxEmojiService) serviceFromMap;
        }
        return DuxEmojiServiceImpl.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return Integer.valueOf(ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(applicationContext)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return Integer.valueOf(ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(applicationContext)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return C2220921BpP.LIZLLL(TriggerType.BOTH, TimeUnit.DAYS.toMillis(3L), false, 12);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return C2220921BpP.LIZLLL(TriggerType.BOTH, TimeUnit.DAYS.toMillis(3L), true, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "more_options_support_large_text_size", 31744, 1);
        Lazy lazy = MoreOptionsSupportLargeTextSize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_transcoding_blank_view", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_transcoding_blank_view", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "aweme_native_novel_reader_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_native_novel_reader_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        if (ByteCastSink.LIZJ == null) {
            synchronized (ByteCastSink.class) {
                if (ByteCastSink.LIZJ == null) {
                    ByteCastSink.LIZJ = new ByteCastSink();
                }
            }
        }
        return ByteCastSink.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_novel_panel_fix", 31744, 1);
        Lazy lazy = SearchNovelPanelFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_novel_reader_opt_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_novel_reader_opt_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "close_transcode_page_when_hit_scc", 31744, 1);
        Lazy lazy = CloseTranscodePageWhenHitScc.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_transcode_novel_tooltip_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "server_store_transcode_data_novel", 31744, 0);
        Lazy lazy = NovelTranscodeFromServer.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_web_novel_transcode_hide_domain", 31744, 1);
        Lazy lazy = NovelTranscodeHideDomain.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_web_movie_site_use_na_player", 31744, 1);
        Lazy lazy = SearchWebMovieSiteUseNAPlayer.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_web_porn_classify_helper_init_check", 31744, 2);
        Lazy lazy = SearchWebPornClassifyHelperInitCheck.LIZ;
        if (intValue == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_web_porn_classify_helper_init_check", 31744, 2);
        Lazy lazy = SearchWebPornClassifyHelperInitCheck.LIZ;
        if (intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "server_store_transcode_data", 31744, 0);
        Lazy lazy = ServerStoreTranscodeData.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_transcode_all_log_upload", 31744, 0);
        Lazy lazy = TranscodeAllLogUpload.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_transcode_scc_optimize", 31744, 0);
        Lazy lazy = TranscodeSccOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_transcode_scc_optimize_not_hide_show_page", 31744, 1);
        Lazy lazy = TranscodeSccOptimizeNotHideShowPage.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_transcode_scc_optimize_show_status_view", 31744, 1);
        Lazy lazy = TranscodeSccOptimizeShowStatusView.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        if (ECSettingKeys.getEC_LIVE_EVENT_CENTER_SWITCH()) {
            return new LiveEventCenter();
        }
        return new C0OTT() { // from class: X.1Bf6
            @Override // X.C0OTT
            public final void LIZ(C0OTO listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.C0OTT
            public final void sendEvent(String eventName, Object obj) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        String stringValue = SettingsManager.getInstance().getStringValue("search_transcode_scc_optimize_tag", "default");
        if (stringValue == null) {
            Lazy lazy = TranscodeSccOptimizeTag.LIZ;
            return "default";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_novel_transcode_signal_enable", 31744, 0);
        Lazy lazy = TranscodeTypeSignalSupport.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_transcode_video_tooltip_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_transcode_for_video_site", 31744, 0);
        Lazy lazy = VideoTranscodeExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Integer.valueOf(SettingsDAO.getInt(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 5, Settings.BDP_PAYMENT_CONFIG, Settings.BdpPaymentConfig.BDP_LYNXMODAL_PAYMENT_TIMEOUT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return Integer.valueOf(SettingsDAO.getInt(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 5, Settings.BDP_PAYMENT_CONFIG, Settings.BdpPaymentConfig.BDP_OPENLYNXMODAL_MAX_COUNT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        C2213141Bcr c2213141Bcr = PadCastConfigSetting.LIZ;
        try {
            return (C2213141Bcr) SettingsManager.getInstance().getValueSafely("pad_cast_config", C2213141Bcr.class, c2213141Bcr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.scr29.set.PadCastConfigSetting$padCastConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C109X.LIZIZ("PadCastConfigSetting", "get pad cast config error");
            return c2213141Bcr;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONArray jSONArray = PreloadTimelineImpl.mUsedPoints;
        PreloadTimelineImpl.mUsedPoints = new JSONArray();
        Event.Builder builder = Event.builder("mp_preload_resource_used", null, null, null);
        builder.kv("_param_for_special", "micro_app");
        builder.kv("points", jSONArray.toString());
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject libraConfig = PreloadTimelineProviderImpl.Companion.getLibraConfig();
        if (libraConfig != null || ((libraConfig = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_preload_resource_config")) != null && !Double.isNaN(libraConfig.optDouble("rate")))) {
            return libraConfig;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_tma_host_experiment_5");
        boolean z = false;
        if (TTVideoPreCreateSurface.INSTANCE.isEnable() && settingJson != null && settingJson.optBoolean("enable_opt_bind_pre_create_surface", false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_tma_host_experiment_5");
        boolean z = false;
        if (TTVideoPreCreateSurface.INSTANCE.isEnable() && settingJson != null && settingJson.optBoolean("enable_opt_pre_create_plugin_destroy", false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        FlowAdSettingsHelper flowAdSettingsHelper = FlowAdSettingsHelper.INSTANCE;
        JSONObject settingJson = bdpHostSettingService.getSettingJson(flowAdSettingsHelper.getFLOW_AD_OPTIMIZE_AD_KEY());
        boolean zOptBoolean = false;
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean(flowAdSettingsHelper.getENABLE_PLAY_WHEN_DISPLAY_KEY(), false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        FlowAdSettingsHelper flowAdSettingsHelper = FlowAdSettingsHelper.INSTANCE;
        JSONObject settings = MiniAppSettingsHelper.getSettings(flowAdSettingsHelper.getAD_SETTINGS_KEY());
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject(flowAdSettingsHelper.getFLOW_AD_KEY())) != null) {
            iOptInt = jSONObjectOptJSONObject.optInt(flowAdSettingsHelper.getFLOW_AD_TIMEOUT_KEY());
        } else {
            iOptInt = 10;
        }
        return Long.valueOf(iOptInt * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new Cache(bdpRequestHelper.getHttpCacheDir(context, "web_view_resource"), 83886080L);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$52(kotlin.jvm.internal.AFLambdaS345S0000000_47 r6) {
        /*
            android.app.Application r0 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo$DeviceScore r0 = com.tt.miniapp.util.SystemInfoUtil.getDeviceScores(r0)
            double r5 = r0.getOverall()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 == 0) goto L39
            r0 = 0
            r3 = 4619004367821864960(0x401a000000000000, double:6.5)
            if (r0 != 0) goto L39
            r1 = 4620693217682128896(0x4020000000000000, double:8.0)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L32
            r2 = 1200(0x4b0, double:5.93E-321)
        L1f:
            java.lang.String r0 = "bdp_launch_task"
            org.json.JSONObject r1 = com.tt.miniapp.settings.data.MiniAppSettingsHelper.getSettings(r0)
            if (r1 == 0) goto L2d
            java.lang.String r0 = "delay_millis"
            long r2 = r1.optLong(r0, r2)
        L2d:
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            return r0
        L32:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L39
            r2 = 2000(0x7d0, double:9.88E-321)
            goto L1f
        L39:
            r2 = 1500(0x5dc, double:7.41E-321)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS345S0000000_47.invoke$52(kotlin.jvm.internal.AFLambdaS345S0000000_47):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject jSONObjectLIZLLL;
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("bdp_banner_frequency_config");
        if ((jSONObjectLIZ == null && ((jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.BDP_AD_FREQUENCY_CONFIG.toString())) == null || (jSONObjectLIZ = jSONObjectLIZLLL.optJSONObject("banner")) == null)) || !jSONObjectLIZ.optBoolean("enable", false)) {
            return null;
        }
        return new BannerAdShowFrequencyController.BannerADFrequency(jSONObjectLIZ.optInt("temp_close_times", 0), jSONObjectLIZ.optInt("temp_fre_time", 0), jSONObjectLIZ.optInt("perm_close_times", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfig = SearchTranscodeDialogSettings.LIZ;
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfig2 = (SearchTranscodeDialogSettings.TranscodeDialogConfig) settingsManager.getValueSafely("search_web_transcode_dialog", SearchTranscodeDialogSettings.TranscodeDialogConfig.class, transcodeDialogConfig);
            if (transcodeDialogConfig2 == null) {
                SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfig3 = SearchTranscodeDialogSettings.LIZ;
                return transcodeDialogConfig;
            }
            return transcodeDialogConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.abs1.SearchTranscodeDialogSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfig4 = SearchTranscodeDialogSettings.LIZ;
            return SearchTranscodeDialogSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        Lazy lazy = MessageCellStyleHelper.LIZ;
        C1CM3 c1cm3 = new C1CM3();
        c1cm3.LIZ = DrawableCreator$Shape.Rectangle;
        c1cm3.LIZIZ = R.color.__res_0x7f061007;
        c1cm3.LIZJ = UIUtils.dip2Px(C1740710vI2.LIZJ(), 20.0f);
        c1cm3.LJIJI = R.color.__res_0x7f061009;
        c1cm3.LJIJ = 0.0f;
        GradientDrawable gradientDrawableLIZ = c1cm3.LIZ();
        Intrinsics.checkNotNullExpressionValue(gradientDrawableLIZ, "build(...)");
        return new C0MYS(R.drawable.im_bg_msg_exp1_text_bg_send_opt, R.drawable.im_bg_msg_exp1_text_bg_send_opt, R.color.ConstTextInverse, R.color.__res_0x7f060096, R.color.__res_0x7f060187, R.color.__res_0x7f060097, R.drawable.im_bg_msg_exp1_text_bg_send_opt, R.color.__res_0x7f060095, R.drawable.im_icon_thread_msg_avatar_placeholder_image_self, R.color.__res_0x7f060095, true, R.drawable.im_ic_im_voice_white_three_bubble_exp, R.drawable.im_animate_play_voice_white_bubble_exp, R.drawable.im_ic_im_chat_call_exp1_send, R.color.__res_0x7f060095, R.color.__res_0x7f06009d, R.color.__res_0x7f060f72, R.color.__res_0x7f060ef0, R.color.__res_0x7f06110b, R.drawable.im_bg_live_disable_tag2, R.color.__res_0x7f060095, R.drawable.im_bg_msg_exp1_text_bg_send_opt, R.color.__res_0x7f060096, R.drawable.im_bg_ref_msg_line_night, R.drawable.im_ic_im_voice_white_three_bubble_exp, R.drawable.im_animate_play_voice_white_bubble_exp, R.drawable.im_bg_msg_audio_text_bg_send, gradientDrawableLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        double dOptDouble;
        boolean z;
        if (ProcessUtils.isMainProcess()) {
            PreloadTimelineProviderImpl.Companion companion = PreloadTimelineProviderImpl.Companion;
            JSONObject config = companion.getConfig();
            if (config != null) {
                dOptDouble = config.optDouble("rate");
            } else if (DebugUtil.DEBUG) {
                dOptDouble = 1.0d;
            } else {
                dOptDouble = 0.0d;
            }
            int iRound = (int) Math.round(Math.max(0.0d, Math.min(1.0d, dOptDouble)) * 100);
            if (Math.round(Random.Default.nextFloat() * 100) < iRound) {
                z = true;
            } else {
                z = false;
            }
            companion.cleanAndSavePreloadRate(Process.myPid(), iRound, z);
            return TuplesKt.to(Integer.valueOf(iRound), Boolean.valueOf(z));
        }
        return PreloadTimelineProviderImpl.Companion.findPreloadRateAndHitSample();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        long jOptLong;
        long jOptLong2;
        long jOptLong3;
        long jOptLong4;
        JSONObject jSONObject = SettingsDAO.getJSONObject(OrderCommentConfig.Companion.getApplicationContext(), Settings.BDP_ORDER_COMMENT_CONFIG);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("order");
        if (jSONObjectOptJSONObject != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("interval");
            jOptLong2 = jSONObjectOptJSONObject.optLong("times");
        } else {
            jOptLong = 30;
            jOptLong2 = 3;
        }
        if (jSONObjectOptJSONObject2 != null) {
            jOptLong3 = jSONObjectOptJSONObject2.optLong("within");
            jOptLong4 = jSONObjectOptJSONObject2.optLong("every");
        } else {
            jOptLong3 = 30;
            jOptLong4 = 15;
        }
        return new OrderCommentConfig.Companion.SettingModel(jOptLong, jOptLong2, jOptLong3, jOptLong4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        boolean z;
        TTVideoPreCreateSurface tTVideoPreCreateSurface = TTVideoPreCreateSurface.INSTANCE;
        boolean zIsTurnOn = tTVideoPreCreateSurface.isTurnOn();
        boolean zIsSupport = tTVideoPreCreateSurface.isSupport();
        boolean zIsSupportSoVersion = tTVideoPreCreateSurface.isSupportSoVersion();
        boolean zIsMatchDeviceScoreLimit = tTVideoPreCreateSurface.isMatchDeviceScoreLimit();
        boolean zIsBlackScreenIssueResolved = tTVideoPreCreateSurface.isBlackScreenIssueResolved();
        if (zIsTurnOn && zIsSupport && zIsSupportSoVersion && zIsMatchDeviceScoreLimit && zIsBlackScreenIssueResolved) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnable = ");
        sb.append(z);
        sb.append(" (");
        sb.append(zIsTurnOn);
        sb.append(", ");
        sb.append(zIsSupport);
        sb.append(", ");
        sb.append(zIsSupportSoVersion);
        sb.append(", ");
        sb.append(zIsMatchDeviceScoreLimit);
        sb.append(", ");
        sb.append(zIsBlackScreenIssueResolved);
        sb.append(')');
        BdpLogger.i("TTVideoPreCreateSurface", StringBuilderCache.release(sb));
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        JSONObject jSONObjectLIZLLL;
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("bdp_interstitial_frequency_config");
        if ((jSONObjectLIZ == null && ((jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.BDP_AD_FREQUENCY_CONFIG.toString())) == null || (jSONObjectLIZ = jSONObjectLIZLLL.optJSONObject("interstitial")) == null)) || !jSONObjectLIZ.optBoolean("enable", false)) {
            return null;
        }
        return new InterstitialAdShowFrequencyController.InterstitialADFrequency(jSONObjectLIZ.optInt("temp_close_times", 0), jSONObjectLIZ.optInt("temp_fre_time", 0), jSONObjectLIZ.optInt("perm_close_times", 0), jSONObjectLIZ.optInt("perm_fre_time", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        String serverDeviceId;
        ByteCastSource byteCastSource = new ByteCastSource();
        Config.Builder builder = new Config.Builder();
        builder.setLicensePath("bytecast/auth.license");
        builder.setLocalProtocols("BDLink");
        DeviceOfflineDetectSettings deviceOfflineDetectSettings = new DeviceOfflineDetectSettings();
        deviceOfflineDetectSettings.setEnableDetect(true);
        builder.setDeviceOfflineDetectSettings(deviceOfflineDetectSettings);
        Lazy lazy = PadPlayConfig.LIZ;
        builder.setAppId((String) PadPlayConfig.LIZ.getValue());
        builder.setPrivateChannel("searchPad");
        builder.setProjectId("ada3d258-0913-4eee-ad60-c40b882556b2");
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null) {
            serverDeviceId = iHostContext.getServerDeviceId();
        } else {
            serverDeviceId = null;
        }
        builder.setDeviceId(serverDeviceId);
        builder.enableDebug(false);
        byteCastSource.init(C442650HHg.LIZ(), builder.build(), new IInitListener() { // from class: X.1Bcy
            @Override // com.byted.cast.common.config.IInitListener
            public final /* synthetic */ void onError(int i, String str) {
                IInitListener.CC.$default$onError(this, i, str);
            }

            @Override // com.byted.cast.common.config.IInitListener
            public final void onSuccess() {
                ALogger.i("LivePadPlayController", "init ByteCast success");
            }

            @Override // com.byted.cast.common.config.IInitListener
            public final void onFail(int i, String str, Exception exc) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init ByteCast fail, code:");
                sb.append(i);
                sb.append(", msg:");
                sb.append(str);
                ALogger.i("LivePadPlayController", StringBuilderCache.release(sb));
            }
        });
        return byteCastSource;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        return new C0MYS(R.drawable.im_bg_msg_card_with_wallpaper, R.drawable.im_bg_msg_card_with_wallpaper, R.color.TextPrimary, R.color.__res_0x7f060198, R.color.__res_0x7f061019, R.color.__res_0x7f060198, R.drawable.im_bg_msg_card_with_wallpaper, R.color.__res_0x7f060095, R.drawable.im_icon_thread_msg_avatar_placeholder_image, R.color.TextPrimary, true, R.drawable.im_ic_im_voice_three, R.drawable.im_animate_play_voice, R.drawable.im_ic_im_chat_call_exp1_receive, R.color.TextPrimary, R.color.__res_0x7f0600f2, R.color.__res_0x7f060198, R.color.__res_0x7f060198, R.color.__res_0x7f060116, R.drawable.im_bg_live_disable_tag1, R.color.TextPrimary, R.drawable.im_bg_msg_exp1_owner_msg_text_highlight_receive, R.color.__res_0x7f060198, R.drawable.im_bg_ref_msg_line_opt, R.drawable.im_ic_im_voice_three, R.drawable.im_animate_play_voice, R.drawable.im_bg_msg_audio_text_bg_receive, MessageCellStyleHelper.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS345S0000000_47 aFLambdaS345S0000000_47) {
        int i;
        Lazy lazy = MessageCellStyleHelper.LIZ;
        if (IMBlueLinkExp.LIZ()) {
            i = R.color.__res_0x7f060f02;
        } else {
            i = R.color.TextPrimary;
        }
        C0MYS c0mys = new C0MYS(R.drawable.im_bg_msg_exp1_text_bg_receive_opt, R.drawable.im_bg_msg_card_with_wallpaper, R.color.TextPrimary, R.color.__res_0x7f060198, R.color.__res_0x7f061019, R.color.__res_0x7f060198, R.drawable.im_bg_msg_exp1_text_bg_receive_opt, R.color.TextSecondary, R.drawable.im_icon_thread_msg_avatar_placeholder_image, i, !IMBlueLinkExp.LIZ(), R.drawable.im_ic_im_voice_three, R.drawable.im_animate_play_voice, R.drawable.im_ic_im_chat_call_exp1_receive, R.color.TextPrimary, R.color.__res_0x7f0600f2, R.color.__res_0x7f060198, R.color.__res_0x7f060198, R.color.__res_0x7f060116, R.drawable.im_bg_live_disable_tag1, R.color.TextPrimary, R.drawable.im_bg_msg_exp1_owner_msg_text_highlight_receive, R.color.__res_0x7f060198, R.drawable.im_bg_ref_msg_line_opt, R.drawable.im_ic_im_voice_three, R.drawable.im_animate_play_voice, R.drawable.im_bg_msg_audio_text_bg_receive, MessageCellStyleHelper.LIZJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cellBgFix textBg: ");
        sb.append(c0mys.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        return c0mys;
    }
}
