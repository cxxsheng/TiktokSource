package kotlin.jvm.internal;

import X.C03ID;
import X.C03IG;
import X.C0W7D;
import X.C119B;
import X.C1554950qSQ;
import X.C155R;
import X.C1GMM;
import X.C1GMN;
import X.C1GMP;
import X.C1GMS;
import X.C1GMZ;
import X.C1GND;
import X.C1GRX;
import X.C1GRY;
import X.C1GT7;
import X.C1GT8;
import X.C1GU0;
import X.C1GU2;
import X.C1GU3;
import X.C1GU4;
import X.C1GU5;
import X.C1GU6;
import X.C1GU7;
import X.C1GU8;
import X.C1GU9;
import X.C1GUA;
import X.C1GUB;
import X.C1GUC;
import X.C1GUF;
import X.C1GUG;
import X.C1GUH;
import X.C1GUI;
import X.C1GUJ;
import X.C1GV8;
import X.C1GV9;
import X.C1GXB;
import X.C1GXJ;
import X.C1GYI;
import X.C1GYU;
import X.C1HH8;
import X.C1HHA;
import X.C1HHB;
import X.C1HHC;
import X.C1HHG;
import X.C1HOC;
import X.C1HQV;
import X.C1I1R;
import X.C1I1S;
import X.C2029907qY;
import X.C20300514Oq;
import X.C2201911Azq;
import X.C2236491CYq;
import X.C2335101GLx;
import X.C2335141GMb;
import X.C2335231GMk;
import X.C2335951GPe;
import X.C2335961GPf;
import X.C2337031GTi;
import X.C2337811GWi;
import X.C2343131Gh2;
import X.C2348821GqD;
import X.C2349791Grm;
import X.C2352701GwT;
import X.C2360111HKc;
import X.C2360451HLk;
import X.C2360501HLp;
import X.C2361191HOg;
import X.C524120KaF;
import X.C624810OVw;
import X.C779860Ubl;
import X.C857640Xdv;
import X.C857650Xdw;
import X.CallableC2337041GTj;
import X.InterfaceC1236270iAQ;
import X.InterfaceC1236280iAR;
import X.InterfaceC1291870jc6;
import X.InterfaceC1291880jc7;
import X.InterfaceC1671830tUw;
import Y.AObjectS141S0000000_51;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.text.style.RelativeSizeSpan;
import android.view.VelocityTracker;
import android.view.animation.AccelerateInterpolator;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.impl.messagev2.MessageManagerService;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.AddressSDKLightLocateAB;
import com.bytedance.android.ec.core.address.AddressSDKLog;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.host.api.account.IECAccountChangeListener;
import com.bytedance.android.ec.host.api.account.IHostAccountService;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.platformplayer.panel.GamePanelEventConsumer;
import com.bytedance.android.live.platformplayer.panel.NormalPanelEventConsumer;
import com.bytedance.android.live.platformplayer.panel.StreamAutoAdapterService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.clearscreen.IClearScreenManager;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.platform.business.effect.CommonPlayerControllerManager;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryConfig;
import com.bytedance.android.livesdk.livecommerce.room.store.ECContextContainer;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.trace.LiveReportLiveTraceAbility;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.trace.LiveTraceMonitorDelegate;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.model.GameOpenPanelContentAdapterConfig;
import com.bytedance.android.livesdkapi.model.StreamAutoAdapterConfig;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameStickerSetting;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.LiveAppLoggerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.android.marketing.sdk.impl.data.ECMarketingDataCenter;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.motion.SensitivityParam;
import com.bytedance.ies.motion.config.MotionGlobalAlgorithmSetting;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.router.ClassroomHostRouter;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostAction;
import com.bytedance.ies.xelement.XElementInitializer;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.queue.AudioQueueController;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.queue.AudioQueueListenerDispatcher;
import com.bytedance.locallife.biz.common.utils.HostServiceManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.ILifeBulletService;
import com.bytedance.locallife.host.ILifeHostPerfService;
import com.bytedance.locallife.host.ILifeHostService;
import com.bytedance.locallife.host.ILifeLiveHostService;
import com.bytedance.locallife.live.anchor.LifeAnchorDynamicIconManager;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeRoomLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.qss.logger.LLog;
import com.lynx.tasm.service.async.LynxAsyncManager;
import com.lynx.tasm.service.async.LynxAsyncService;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentQualityOptConfig;
import com.ss.android.ugc.aweme.experiment.AnrMglPreloadAB;
import com.ss.android.ugc.aweme.experiment.AnrMglPreloadConfig;
import com.ss.android.ugc.aweme.experiment.AnrReasonAB;
import com.ss.android.ugc.aweme.experiment.AnrReasonConfig;
import com.ss.android.ugc.aweme.experiment.AnrThreadPriorityOptAB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ThreadPriortyWhiteListConfig;
import com.ss.android.ugc.aweme.hybrid.monitor.StatelessMonitor;
import com.ss.android.ugc.aweme.im.abtest.ABIMDanmuEmojiOptSetting;
import com.ss.android.ugc.aweme.im.abtest.AudioRecordLogSetting;
import com.ss.android.ugc.aweme.im.abtest.DanmuEmojiOptSettingData;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMGapTaskSchedulerSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABGsonParseAsyncExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.GsonParseAsyncScene;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaDownloadCommonSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeDialogSkyEyeSetting;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.block.BlockCheckBootAB;
import com.ss.android.ugc.aweme.legoImp.task.block.BlockCheckGlobalAB;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheHelper;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheConfigSettings;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoExp;
import com.ss.android.ugc.aweme.memories.component.playcontrol.ui.PlayStatus;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.BdpPreloadMiniAppAfterBootFinishAB;
import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthManager;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.qrcode.secure.ScanSeclinkSettings;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAppSlidesDetailAutoPlayExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAppSlidesDetailMuteBGMExp;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchCommonFallbackSettings;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.ImPrivacyToastSetting;
import com.ss.android.ugc.aweme.setting.OptionConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AITemplateLeftBackWindowText;
import com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.cpu.JatoController;
import com.xiaomi.camera.sdk.BuildConfig;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class AFLambdaS349S0000000_51 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(241);
    public final int $t;

    public static AFLambdaS349S0000000_51 get$arr$(int i) {
        AFLambdaS349S0000000_51 aFLambdaS349S0000000_51 = (AFLambdaS349S0000000_51) arr$.get(i);
        if (aFLambdaS349S0000000_51 != null) {
            return aFLambdaS349S0000000_51;
        }
        arr$.compareAndSet(i, null, new AFLambdaS349S0000000_51(i));
        return (AFLambdaS349S0000000_51) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS349S0000000_51(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C1GND();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        StreamAutoAdapterService streamAutoAdapterService = StreamAutoAdapterService.a;
        return new C1HHC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new NormalPanelEventConsumer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        StreamAutoAdapterService streamAutoAdapterService = StreamAutoAdapterService.a;
        return new C1HHB();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        StreamAutoAdapterService streamAutoAdapterService = StreamAutoAdapterService.a;
        return new C1HH8();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Calendar.getInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new LiveLocalLifeRoomLifecycleOwner();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        LiveGoodShelvesShowAndClickTrackerKt.sendShelfShowErrorLog("201");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new LifeAnchorDynamicIconManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return VelocityTracker.obtain();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return VelocityTracker.obtain();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new StatelessMonitor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new CommonPlayerControllerManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return VelocityTracker.obtain();
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Calendar.getInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeRoomLifecycleOwner();
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C2343131Gh2.LJIILJJIL("201");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new com.ss.android.ugc.aweme.live.anchor.LifeAnchorDynamicIconManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new MessageManagerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C2335101GLx(PlayStatus.PLAY);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new RelationAuthManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C2360501HLp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return 1000;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C2352701GwT(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return VelocityTracker.obtain();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C2335951GPe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C2335961GPf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        JatoController.lightJitBlockStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        JatoController.getInitJitBlockSuccess();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new CategoryConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new ECContextContainer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new IECJsEventSubscriber() { // from class: X.1Gb0
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2214541Bf7.LIZ("receive event:ecom.anchor.pickedViewClose");
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null) {
                    iAdapterService.notifyShowBubble();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Calendar.getInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C624810OVw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C624810OVw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new LiveTraceMonitorDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new LiveReportLiveTraceAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new Object() { // from class: X.1GRP
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ECMarketingDataCenter.LIZLLL(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ECMarketingDataCenter.LIZLLL(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new SensitivityParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new ClassroomHostAction();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new ClassroomHostRouter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new XElementInitializer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new AudioQueueController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C2201911Azq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new AudioQueueListenerDispatcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C2349791Grm();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new C2201911Azq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new GamePanelEventConsumer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        StreamAutoAdapterService streamAutoAdapterService = StreamAutoAdapterService.a;
        return new C1HHG() { // from class: X.1HH7
            public final StreamAutoAdapterService LIZ;
            public final float LIZIZ;
            public LivePlayerView LIZJ;
            public float LIZLLL;
            public float LJ;
            public final float LJFF;
            public Animator LJI;
            public float LJII;
            public float LJIIIIZZ;
            public float LJIIIZ;
            public float LJIIJ;
            public boolean LJIIJJI;
            public final C06WN LJIIL;
            public final Lazy LJIILIIL;

            {
                StreamAutoAdapterService adapterService = StreamAutoAdapterService.a;
                Intrinsics.checkNotNullParameter(adapterService, "adapterService");
                this.LIZ = adapterService;
                this.LIZIZ = 0.999f;
                this.LIZLLL = 0.999f;
                this.LJFF = 0.5f;
                this.LJII = 1.0f;
                this.LJIIIIZZ = 1.0f;
                this.LJIIIZ = 1.0f;
                this.LJIIL = new C06WN();
                this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(6));
            }

            @Override // X.C1HHG
            public final void LJZL() {
                LivePlayerView livePlayerView;
                if (this.LIZLLL != this.LIZIZ) {
                    this.LIZ.getClass();
                    StreamAutoAdapterConfig streamAutoAdapterConfigLIZIZ = StreamAutoAdapterService.LIZIZ();
                    if (streamAutoAdapterConfigLIZIZ != null && streamAutoAdapterConfigLIZIZ.getSearchSceneFix() && (livePlayerView = this.LIZJ) != null) {
                        livePlayerView.setScrollY((int) this.LIZLLL);
                    }
                }
                float f = this.LIZIZ;
                this.LIZLLL = f;
                this.LJ = 0.0f;
                this.LIZJ = null;
                this.LJI = null;
                this.LJII = f;
                this.LJIIIIZZ = f;
                this.LJIIIZ = f;
            }

            @Override // X.C1HHG
            public final void LIZIZ(LivePlayerView view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZJ = view;
            }

            public static boolean LJ(C2571509vi c2571509vi) {
                if (c2571509vi == null || c2571509vi.a != 4) {
                    return false;
                }
                float f = c2571509vi.d;
                float f2 = c2571509vi.e;
                if (f >= f2 || f < 0.0f || f > 1.0f || f2 < 0.0f || f2 > 1.0f) {
                    return false;
                }
                return true;
            }

            @Override // X.C1HHG
            public final void LIZJ(float f) {
                LivePlayerView livePlayerView;
                if (!Float.isNaN(f) && (livePlayerView = this.LIZJ) != null) {
                    float f2 = this.LJ + (f * this.LJFF);
                    StreamAutoAdapterService streamAutoAdapterService2 = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPanelScroll, newScrollY : ");
                    sb.append(f2);
                    streamAutoAdapterService2.LJ(StringBuilderCache.release(sb));
                    livePlayerView.scrollTo(livePlayerView.getScrollX(), (int) f2);
                }
            }

            @Override // X.C1HHG
            public final void LIZ(LivePanelEvent panelEvent, Boolean bool) {
                Animator animator;
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                StreamAutoAdapterService streamAutoAdapterService2 = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("adapterStreamOnClose ,panelEvent = ");
                sb.append(panelEvent.LIZ);
                sb.append(' ');
                streamAutoAdapterService2.LJ(StringBuilderCache.release(sb));
                LivePlayerView livePlayerView = this.LIZJ;
                if (livePlayerView == null) {
                    this.LIZ.LJ("adaptStream failed. playerView is null");
                    return;
                }
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    this.LIZ.LJ("restoreHorizontalScale, ");
                    if (this.LJIIJJI) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(livePlayerView, "scaleX", this.LJII, this.LJIIIIZZ);
                        objectAnimatorOfFloat.setDuration(200L);
                        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(livePlayerView, "scaleY", this.LJII, this.LJIIIZ);
                        objectAnimatorOfFloat2.setDuration(200L);
                        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
                        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(livePlayerView) - this.LJIIJ;
                        Animator animator2 = this.LJI;
                        if (animator2 != null && animator2.isRunning() && (animator = this.LJI) != null) {
                            animator.cancel();
                        }
                        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(livePlayerView, "scrollY", (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, (int) this.LJIIJ);
                        objectAnimatorOfInt.setDuration(0L);
                        objectAnimatorOfInt.start();
                        this.LJI = objectAnimatorOfInt;
                        this.LIZ.LJ("run restore animator");
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.start();
                        this.LJIIJJI = false;
                        return;
                    }
                    return;
                }
                StreamAutoAdapterService streamAutoAdapterService3 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("restoreVerticalScroll ,panelEvent = ");
                sb2.append(panelEvent.LIZ);
                sb2.append(' ');
                streamAutoAdapterService3.LJ(StringBuilderCache.release(sb2));
                if (this.LJIIJJI && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(livePlayerView) != 0) {
                    float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(livePlayerView) - this.LIZLLL;
                    StreamAutoAdapterService streamAutoAdapterService4 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("restoreStream. scroll y : ");
                    sb3.append(fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2);
                    sb3.append(", origin y ");
                    sb3.append(this.LIZLLL);
                    streamAutoAdapterService4.LJ(StringBuilderCache.release(sb3));
                    Animator animator3 = this.LJI;
                    if (animator3 != null && animator3.isRunning()) {
                        this.LIZ.LJ("cancel running animator");
                        Animator animator4 = this.LJI;
                        if (animator4 != null) {
                            animator4.cancel();
                        }
                    }
                    ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(livePlayerView, "scrollY", (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, (int) this.LIZLLL);
                    objectAnimatorOfInt2.setDuration(0L);
                    objectAnimatorOfInt2.start();
                    this.LJI = objectAnimatorOfInt2;
                    this.LIZ.LJ("run restore animator");
                    if (((GameOpenPanelContentAdapterConfig) this.LJIILIIL.getValue()).getHideInteract() && panelEvent.LIZ != LivePanelType.INPUT) {
                        IClearScreenManager inst = IClearScreenManager.Companion.getInst();
                        if (inst != null) {
                            inst.LIZ(this.LJIIL.LIZ);
                        }
                        RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(false, true));
                    }
                    this.LJIIJJI = false;
                    return;
                }
                this.LIZ.LJ("no need restoreStream.");
            }

            /* JADX WARN: Removed duplicated region for block: B:187:0x050d  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01f2  */
            @Override // X.C1HHG
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(X.C2571509vi r19, com.bytedance.android.live.platformplayer.model.LivePanelEvent r20, java.lang.Boolean r21) {
                /*
                    Method dump skipped, instructions count: 1297
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1HH7.LIZLLL(X.09vi, com.bytedance.android.live.platformplayer.model.LivePanelEvent, java.lang.Boolean):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return LynxAsyncService.getInstance().generateLynxAsyncManager(new LynxAsyncManager.Builder());
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeFpsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeGeckoxService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LIZLLL().getLifeGoodsDetailService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeHostAppInfoService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LIZLLL().getLifeLiveAdaptService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LIZLLL().getLifeLiveDslService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LIZLLL().getLifeLivedebugService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeLocationService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeLogPbService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeLynxService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeMiniAppService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeNearbyService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeNetworkService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LIZLLL().getLifeNitaService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifePhotoService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifePoiBottomBarService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().mo591getLifePoiDebugService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifePoiService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeRouterService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeSaasService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeScreenShotService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeSearchService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeSessionService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeSettingsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeShareService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeSPService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeTTCJPayService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeTempoService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeTrackerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeTradeService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LIZLLL().getLifeUserGrowthService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeUtilsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeVideoService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LIZLLL().getLifeVirgoService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LIZLLL().getLiveFloatWindowService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getNpthService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new SSettingKey<C2361191HOg>() { // from class: X.1HOf
            {
                new C2361191HOg();
                new C2361191HOg();
            }
        }.getValue().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new SSettingKey<GameStickerSetting>() { // from class: X.1HOd
            {
                new GameStickerSetting();
                new GameStickerSetting();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting gameStickerSetting = com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting.LIZ;
        return ((GameStickerSetting) com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting.LIZJ.getValue()).getStickers();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        DanmuEmojiOptSettingData danmuEmojiOptSettingData = ABIMDanmuEmojiOptSetting.LIZ;
        return (DanmuEmojiOptSettingData) ABIMDanmuEmojiOptSetting.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Long.valueOf(LandscapeCacheHelper.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Boolean.valueOf(LandscapeCacheHelper.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C1GMZ c1gmz = LandscapeFeedCacheConfigSettings.LIZ;
        return (C1GMZ) LandscapeFeedCacheConfigSettings.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Boolean.valueOf(LandscapeCacheHelper.LIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Boolean.valueOf(LandscapeCacheHelper.LIZ().LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Integer.valueOf(LandscapeCacheHelper.LIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Boolean.valueOf(LandscapeCacheHelper.LIZ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return LandscapeCacheHelper.LIZ().LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return LandscapeCacheHelper.LIZ().LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        decimalFormat.setRoundingMode(RoundingMode.UP);
        return decimalFormat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new RelativeSizeSpan(0.8f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        decimalFormat.setRoundingMode(RoundingMode.UP);
        return decimalFormat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new RelativeSizeSpan(0.8f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Integer.valueOf(C0W7D.LIZ("#000000"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Integer.valueOf(C0W7D.LIZ("#BF161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        decimalFormat.setRoundingMode(RoundingMode.UP);
        return decimalFormat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new RelativeSizeSpan(0.8f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C2360111HKc c2360111HKc = C2360111HKc.LIZ;
        C2360451HLk.LIZIZ.LIZ("ScanAssistServiceImpl init");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        String string;
        C20300514Oq c20300514Oq = TaskManagerImpl.LJFF;
        if (c20300514Oq == null || (string = c20300514Oq.toString()) == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C779860Ubl.LIZIZ("DyliteGoldWechatTaskServiceImpl", "onWechatBottomClick jump fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C779860Ubl.LIZIZ("DyliteGoldWechatTaskServiceImpl", "onWechatPanelIconClick jump fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Boolean.valueOf(EComABUtils.isEnableCartAnimControl());
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return Boolean.valueOf(EComABUtils.webpAnimOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C524120KaF.LIZ(C524120KaF.LIZ, "triggerLiveSDKInitialized() >>> SUCCESS callback.");
        LiveTraceMonitorDelegate.LIZLLL.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return C1HHA.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return new SSettingKey<LiveAppLoggerConfig>() { // from class: X.1HGv
            {
                new LiveAppLoggerConfig();
                new LiveAppLoggerConfig();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HybridMultiMonitor.getInstance().getHybridSettingManager().getCheckFilter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return C1HHA.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        MotionGlobalAlgorithmSetting motionGlobalAlgorithmSettingLIZIZ = C1HQV.LIZIZ();
        if (motionGlobalAlgorithmSettingLIZIZ == null) {
            return C1HQV.LIZJ;
        }
        return motionGlobalAlgorithmSettingLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return C1HHA.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        return (ILifeBulletService) LifeServiceManager.LIZ(ILifeBulletService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        return (ILifeHostPerfService) LifeServiceManager.LIZ(ILifeHostPerfService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        return (ILifeHostService) LifeServiceManager.LIZ(ILifeHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        return (ILifeLiveHostService) LifeServiceManager.LIZ(ILifeLiveHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getCrashlyticsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getFeedsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Lazy lazy = HostServiceManager.LIZ;
        return (ILifeBulletService) HostServiceManager.LIZLLL.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        return (ILifeLiveHostService) LifeServiceManager.LIZ(ILifeLiveHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Lazy lazy = HostServiceManager.LIZ;
        return (ILifeHostPerfService) HostServiceManager.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getHostResourceService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Lazy lazy = HostServiceManager.LIZ;
        return (ILifeHostService) HostServiceManager.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeAccountService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeAdService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeAlogService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getApmService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeAsyncLayoutInflaterService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeAwemeService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeBtmService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeBulletBroadcastService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeCityService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeCollectService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeDebugService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeDeviceService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeEventService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeExperimentService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeFileService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return HostServiceUtilsKt.LJFF().getLifeFontScaleService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return ((ILifeHostPerfService) get$arr$(80).invoke()).getLifeJatoOptService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return ((ILifeHostPerfService) get$arr$(80).invoke()).getLifeLynxOptService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return ((ILifeHostPerfService) get$arr$(80).invoke()).getLifePerformanceService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return ((ILifeHostPerfService) get$arr$(80).invoke()).getLifeTempoOptService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(C1GU2.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof C1GU2)) {
                objInvoke = null;
            }
            return (C1GU2) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1671830tUw.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1671830tUw)) {
                objInvoke = null;
            }
            return (InterfaceC1671830tUw) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1236270iAQ.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1236270iAQ)) {
                objInvoke = null;
            }
            return (InterfaceC1236270iAQ) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(C1GU3.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof C1GU3)) {
                objInvoke = null;
            }
            return (C1GU3) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1236280iAR.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1236280iAR)) {
                objInvoke = null;
            }
            return (InterfaceC1236280iAR) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(C03ID.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof C03ID)) {
                objInvoke = null;
            }
            return (C03ID) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1291870jc6.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1291870jc6)) {
                objInvoke = null;
            }
            return (InterfaceC1291870jc6) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1291880jc7.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1291880jc7)) {
                objInvoke = null;
            }
            return (InterfaceC1291880jc7) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(C1GU0.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof C1GU0)) {
                objInvoke = null;
            }
            return (C1GU0) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C1GV9 c1gv8 = C119B.LJIIIZ;
        if (c1gv8 == null) {
            c1gv8 = new C1GV8();
        }
        return Boolean.valueOf(c1gv8.getSetting().optBoolean("smart_phone_new_depend_impl", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C1GV9 c1gv8 = C119B.LJIIIZ;
        if (c1gv8 == null) {
            c1gv8 = new C1GV8();
        }
        return Boolean.valueOf(c1gv8.getSetting().optBoolean("smart_phone_request_read_phone_state", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return (CommentQualityOptConfig) ABManager.getInstance().getValueSafely(true, "comment_list_quality_opt_exp", 31744, CommentQualityOptConfig.class, CommentListQualityOptExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        AnrMglPreloadConfig anrMglPreloadConfig = AnrMglPreloadAB.LIZIZ;
        AnrMglPreloadConfig anrMglPreloadConfig2 = (AnrMglPreloadConfig) aBManager.getValueSafely(true, "MglPreloadAB", 31744, AnrMglPreloadConfig.class, anrMglPreloadConfig);
        if (anrMglPreloadConfig2 != null) {
            return anrMglPreloadConfig2;
        }
        return anrMglPreloadConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        AnrReasonConfig anrReasonConfig = AnrReasonAB.LIZIZ;
        AnrReasonConfig anrReasonConfig2 = (AnrReasonConfig) aBManager.getValueSafely(true, "AnrReasonAB", 31744, AnrReasonConfig.class, anrReasonConfig);
        if (anrReasonConfig2 != null) {
            return anrReasonConfig2;
        }
        return anrReasonConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        ThreadPriortyWhiteListConfig threadPriortyWhiteListConfig = AnrThreadPriorityOptAB.LIZIZ;
        ThreadPriortyWhiteListConfig threadPriortyWhiteListConfig2 = (ThreadPriortyWhiteListConfig) aBManager.getValueSafely(true, "AnrThreadPriortyOpt", 31744, ThreadPriortyWhiteListConfig.class, threadPriortyWhiteListConfig);
        if (threadPriortyWhiteListConfig2 != null) {
            return threadPriortyWhiteListConfig2;
        }
        return threadPriortyWhiteListConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(173), get$arr$(174));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2348821GqD c2348821GqD = AudioRecordLogSetting.LIZ;
        C2348821GqD c2348821GqD2 = (C2348821GqD) settingsManager.getValueSafely("im_audio_record_report_config", C2348821GqD.class, c2348821GqD);
        if (c2348821GqD2 == null) {
            C2348821GqD c2348821GqD3 = AudioRecordLogSetting.LIZ;
            return c2348821GqD;
        }
        return c2348821GqD2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2029907qY c2029907qY = IMGapTaskSchedulerSettings.LIZ;
        C2029907qY c2029907qY2 = (C2029907qY) settingsManager.getValueSafely("im_fluency_task_gap_worker_settings", C2029907qY.class, c2029907qY);
        if (c2029907qY2 == null) {
            C2029907qY c2029907qY3 = IMGapTaskSchedulerSettings.LIZ;
            return c2029907qY;
        }
        return c2029907qY2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GsonParseAsyncScene gsonParseAsyncScene = ABGsonParseAsyncExp.LIZ;
        GsonParseAsyncScene gsonParseAsyncScene2 = (GsonParseAsyncScene) settingsManager.getValueSafely("im_gson_parses_async", GsonParseAsyncScene.class, gsonParseAsyncScene);
        if (gsonParseAsyncScene2 == null) {
            GsonParseAsyncScene gsonParseAsyncScene3 = ABGsonParseAsyncExp.LIZ;
            return gsonParseAsyncScene;
        }
        return gsonParseAsyncScene2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1GMP c1gmp = ImMediaDownloadCommonSetting.LIZ;
        C1GMP c1gmp2 = (C1GMP) settingsManager.getValueSafely("im_media_download_common_setting", C1GMP.class, c1gmp);
        if (c1gmp2 != null) {
            return c1gmp2;
        }
        return c1gmp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1GMS c1gms = UnderAgeDialogSkyEyeSetting.LIZ;
        C1GMS c1gms2 = (C1GMS) settingsManager.getValueSafely("im_under_age_dialog_style_skyeye", C1GMS.class, c1gms);
        if (c1gms2 != null) {
            return c1gms2;
        }
        return c1gms;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return (C1HOC) ABManager.getInstance().getValueSafely(true, "im_share_panel_text_config", 31744, C1HOC.class, ImSharePanelTextConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return (C2335231GMk) ABManager.getInstance().getValueSafely(true, "jx_homepage_ui_double_column_card_config", 31744, C2335231GMk.class, JXHomePageC2UIExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        C1I1R c1i1r = BlockCheckBootAB.LIZ;
        C1I1R c1i1r2 = (C1I1R) aBManager.getValueSafely(true, "block_check_boot_config", 31744, C1I1R.class, c1i1r);
        if (c1i1r2 == null) {
            C1I1R c1i1r3 = BlockCheckBootAB.LIZ;
            return c1i1r;
        }
        return c1i1r2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        C1I1S c1i1s = BlockCheckGlobalAB.LIZ;
        C1I1S c1i1s2 = (C1I1S) aBManager.getValueSafely(true, "block_check_config", 31744, C1I1S.class, c1i1s);
        if (c1i1s2 == null) {
            C1I1S c1i1s3 = BlockCheckGlobalAB.LIZ;
            return c1i1s;
        }
        return c1i1s2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        C1GMZ c1gmz = LandscapeFeedCacheConfigSettings.LIZ;
        C1GMZ c1gmz2 = (C1GMZ) aBManager.getValueSafely(true, "landscape_feed_cache_config", 31744, C1GMZ.class, c1gmz);
        if (c1gmz2 == null) {
            C1GMZ c1gmz3 = LandscapeFeedCacheConfigSettings.LIZ;
            return c1gmz;
        }
        return c1gmz2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return (C1GMN) ABManager.getInstance().getValueSafely(true, "long_video_plus_feed_style_new_exp", 31744, C1GMN.class, LongVideoExp.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        BdpPreloadMiniAppAfterBootFinishAB.a aVar = BdpPreloadMiniAppAfterBootFinishAB.LIZIZ;
        BdpPreloadMiniAppAfterBootFinishAB.a aVar2 = (BdpPreloadMiniAppAfterBootFinishAB.a) aBManager.getValueSafely(true, "bdp_preload_miniapp_after_boot_finish", 31744, BdpPreloadMiniAppAfterBootFinishAB.a.class, aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        return aVar;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ScanSeclinkSettings.LIZ;
        return (C2360501HLp) settingsManager.getValueSafely("scan_seclink_config", C2360501HLp.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        SearchAppSlidesDetailAutoPlayExp.SearchAppSlidesDetailAutoPlayConfig searchAppSlidesDetailAutoPlayConfig = SearchAppSlidesDetailAutoPlayExp.LIZ;
        SearchAppSlidesDetailAutoPlayExp.SearchAppSlidesDetailAutoPlayConfig searchAppSlidesDetailAutoPlayConfig2 = (SearchAppSlidesDetailAutoPlayExp.SearchAppSlidesDetailAutoPlayConfig) aBManager.getValueSafely(true, "search_app_slides_detail_AutoPlay", 31744, SearchAppSlidesDetailAutoPlayExp.SearchAppSlidesDetailAutoPlayConfig.class, searchAppSlidesDetailAutoPlayConfig);
        if (searchAppSlidesDetailAutoPlayConfig2 == null) {
            SearchAppSlidesDetailAutoPlayExp.SearchAppSlidesDetailAutoPlayConfig searchAppSlidesDetailAutoPlayConfig3 = SearchAppSlidesDetailAutoPlayExp.LIZ;
            return searchAppSlidesDetailAutoPlayConfig;
        }
        return searchAppSlidesDetailAutoPlayConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        ABManager aBManager = ABManager.getInstance();
        SearchAppSlidesDetailMuteBGMExp.SearchAppSlidesDetailMuteBGMConfig searchAppSlidesDetailMuteBGMConfig = SearchAppSlidesDetailMuteBGMExp.LIZ;
        SearchAppSlidesDetailMuteBGMExp.SearchAppSlidesDetailMuteBGMConfig searchAppSlidesDetailMuteBGMConfig2 = (SearchAppSlidesDetailMuteBGMExp.SearchAppSlidesDetailMuteBGMConfig) aBManager.getValueSafely(true, "search_app_slides_detail_MuteBGM", 31744, SearchAppSlidesDetailMuteBGMExp.SearchAppSlidesDetailMuteBGMConfig.class, searchAppSlidesDetailMuteBGMConfig);
        if (searchAppSlidesDetailMuteBGMConfig2 == null) {
            SearchAppSlidesDetailMuteBGMExp.SearchAppSlidesDetailMuteBGMConfig searchAppSlidesDetailMuteBGMConfig3 = SearchAppSlidesDetailMuteBGMExp.LIZ;
            return searchAppSlidesDetailMuteBGMConfig;
        }
        return searchAppSlidesDetailMuteBGMConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2335141GMb c2335141GMb = SearchCommonFallbackSettings.LIZ;
        C2335141GMb c2335141GMb2 = (C2335141GMb) settingsManager.getValueSafely("search_common_fallback_settings", C2335141GMb.class, c2335141GMb);
        if (c2335141GMb2 == null) {
            C2335141GMb c2335141GMb3 = SearchCommonFallbackSettings.LIZ;
            return c2335141GMb;
        }
        return c2335141GMb2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        String everyone;
        OptionConfig optionConfig = (OptionConfig) SettingsManager.getInstance().getValueSafely("im_privacy_setting_underage_disable_toast", OptionConfig.class, ImPrivacyToastSetting.f60default);
        if (optionConfig == null || (everyone = optionConfig.getEveryone()) == null) {
            return "根据实名认证信息，本选项暂未开放";
        }
        return everyone;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C1GMM c1gmm = (C1GMM) ABManager.getInstance().getValueSafely(true, "tools_ai_template_left_back_window", 31744, C1GMM.class, AITemplateLeftBackWindowText.LIZ);
        if (c1gmm == null) {
            return new C1GMM("取消并返回", "完成后通知我");
        }
        return c1gmm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        int i = JatoController.config.jitBlock;
        if (i > 0) {
            BdpCpuSetService bdpCpuSetService = JatoController.service;
            if (bdpCpuSetService != null) {
                bdpCpuSetService.initJitBlock(false);
                bdpCpuSetService.setJitCompileInterval(i);
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        if (!C2236491CYq.LIZJ) {
            ECSdk.INSTANCE.getService(IAdapterService.class, new AObjectS141S0000000_51(0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_enter_room_info_state_");
        sb.append(ECUserService.INSTANCE.getCurrentUserId());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C1GYU c1gyu;
        C1554950qSQ c1554950qSQ = C2337811GWi.LIZIZ;
        if (c1554950qSQ == null || (c1gyu = (C1GYU) c1554950qSQ.LIZ(C1GYU.class)) == null) {
            return C1GYU.LIZJ;
        }
        return c1gyu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C1GYI c1gyi;
        C1554950qSQ c1554950qSQ = C2337811GWi.LIZIZ;
        if (c1554950qSQ == null || (c1gyi = (C1GYI) c1554950qSQ.LIZ(C1GYI.class)) == null) {
            return C1GYI.LJI;
        }
        return c1gyi;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        boolean zLIZIZ;
        C155R c155r;
        C1554950qSQ c1554950qSQ = C2337811GWi.LIZIZ;
        if (c1554950qSQ != null && (c155r = (C155R) c1554950qSQ.LIZ(C155R.class)) != null) {
            zLIZIZ = c155r.LIZIZ();
        } else {
            zLIZIZ = true;
        }
        return Boolean.valueOf(zLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        return ((ILifeHostPerfService) get$arr$(80).invoke()).getLifeCacheOptService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            DanmuEmojiOptSettingData danmuEmojiOptSettingData = ABIMDanmuEmojiOptSetting.LIZ;
            DanmuEmojiOptSettingData danmuEmojiOptSettingData2 = (DanmuEmojiOptSettingData) settingsManager.getValueSafely("im_danmu_emoji_opt_settings", DanmuEmojiOptSettingData.class, danmuEmojiOptSettingData);
            if (danmuEmojiOptSettingData2 == null) {
                DanmuEmojiOptSettingData danmuEmojiOptSettingData3 = ABIMDanmuEmojiOptSetting.LIZ;
                return danmuEmojiOptSettingData;
            }
            return danmuEmojiOptSettingData2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ABIMDanmuEmojiOptSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            DanmuEmojiOptSettingData danmuEmojiOptSettingData4 = ABIMDanmuEmojiOptSetting.LIZ;
            return ABIMDanmuEmojiOptSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C1GXJ c1gxj = LynxViewDataManager.j;
        Unit unit = null;
        LynxViewDataManager lynxViewDataManager = new LynxViewDataManager(null);
        try {
            LynxViewNavigationDataManager lynxViewNavigationDataManager = new LynxViewNavigationDataManager(lynxViewDataManager);
            lynxViewDataManager.d = lynxViewNavigationDataManager;
            C1GXB c1gxb = lynxViewNavigationDataManager.k;
            if (c1gxb != null) {
                c1gxb.LIZIZ();
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return lynxViewDataManager;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.im.lyn81", "cdeflyvdman", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return lynxViewDataManager;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        C1GU4 c1gu4 = new Callable<C1GUB>() { // from class: X.1GU4
            @Override // java.util.concurrent.Callable
            public final C1GUB call() {
                return new C1GUB();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(C1GU3.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.director.business.DirectorModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(C1GU3.class, "com.bytedance.qss.module.director.business.DirectorModule", c1gu4);
            objLIZJ = C857650Xdw.LIZJ(C1GU3.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.director.business.DirectorModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C1GUB();
            }
        }
        return (C1GU3) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        C1GU5 c1gu5 = new Callable<C1GUF>() { // from class: X.1GU5
            @Override // java.util.concurrent.Callable
            public final C1GUF call() {
                return new C1GUF();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(C1GU2.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.actor.business.ActorModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(C1GU2.class, "com.bytedance.qss.module.actor.business.ActorModule", c1gu5);
            objLIZJ = C857650Xdw.LIZJ(C1GU2.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.actor.business.ActorModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C1GUF();
            }
        }
        return (C1GU2) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        C1GU6 c1gu6 = new Callable<C1GUC>() { // from class: X.1GU6
            @Override // java.util.concurrent.Callable
            public final C1GUC call() {
                return new C1GUC();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1236280iAR.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.exception.business.ExceptionModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(InterfaceC1236280iAR.class, "com.bytedance.qss.module.exception.business.ExceptionModule", c1gu6);
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1236280iAR.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.exception.business.ExceptionModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C1GUC();
            }
        }
        return (InterfaceC1236280iAR) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        C1GU7 c1gu7 = new Callable<C1GUH>() { // from class: X.1GU7
            @Override // java.util.concurrent.Callable
            public final C1GUH call() {
                return new C1GUH();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1291870jc6.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.net_code.business.NetCodeModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(InterfaceC1291870jc6.class, "com.bytedance.qss.module.net_code.business.NetCodeModule", c1gu7);
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1291870jc6.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.net_code.business.NetCodeModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C1GUH();
            }
        }
        return (InterfaceC1291870jc6) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        C1GU8 c1gu8 = new Callable<C1GUI>() { // from class: X.1GU8
            @Override // java.util.concurrent.Callable
            public final C1GUI call() {
                return new C1GUI();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1291880jc7.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.net_res.business.NetResModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(InterfaceC1291880jc7.class, "com.bytedance.qss.module.net_res.business.NetResModule", c1gu8);
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1291880jc7.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.net_res.business.NetResModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C1GUI();
            }
        }
        return (InterfaceC1291880jc7) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        C1GU9 c1gu9 = new Callable<C1GUJ>() { // from class: X.1GU9
            @Override // java.util.concurrent.Callable
            public final C1GUJ call() {
                return new C1GUJ();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(C1GU0.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.toast.business.ToastModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(C1GU0.class, "com.bytedance.qss.module.toast.business.ToastModule", c1gu9);
            objLIZJ = C857650Xdw.LIZJ(C1GU0.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.toast.business.ToastModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C1GUJ();
            }
        }
        return (C1GU0) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        C1GT8 c1gt8 = new Callable<C1GT7>() { // from class: X.1GT8
            @Override // java.util.concurrent.Callable
            public final C1GT7 call() {
                return new C1GT7();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(C03ID.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.move_event.business.MoveEventModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(C03ID.class, "com.bytedance.qss.module.move_event.business.MoveEventModule", c1gt8);
            objLIZJ = C857650Xdw.LIZJ(C03ID.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.move_event.business.MoveEventModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C1GT7();
            }
        }
        return (C03ID) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        CallableC2337041GTj callableC2337041GTj = new Callable<C2337031GTi>() { // from class: X.1GTj
            @Override // java.util.concurrent.Callable
            public final C2337031GTi call() {
                return new C2337031GTi();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1671830tUw.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.black_detector.business.BlackDetectorModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(InterfaceC1671830tUw.class, "com.bytedance.qss.module.black_detector.business.BlackDetectorModule", callableC2337041GTj);
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1671830tUw.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.black_detector.business.BlackDetectorModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C2337031GTi();
            }
        }
        return (InterfaceC1671830tUw) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        Object objLIZJ;
        C1GUA c1gua = new Callable<C1GUG>() { // from class: X.1GUA
            @Override // java.util.concurrent.Callable
            public final C1GUG call() {
                return new C1GUG();
            }
        };
        try {
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1236270iAQ.class);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchSpear] No ");
            sb.append("com.bytedance.qss.module.childthread_doview.business.ChildThreadDoViewModule");
            sb.append(" registered");
            LLog.LIZIZ("SpearHelper", StringBuilderCache.release(sb), new Object[0]);
        }
        if (objLIZJ == null) {
            C857640Xdv.LIZ(InterfaceC1236270iAQ.class, "com.bytedance.qss.module.childthread_doview.business.ChildThreadDoViewModule", c1gua);
            objLIZJ = C857650Xdw.LIZJ(InterfaceC1236270iAQ.class);
            if (objLIZJ != null) {
                LLog.LJ.getClass();
                if (LLog.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[fetchSpear] register ");
                    sb2.append("com.bytedance.qss.module.childthread_doview.business.ChildThreadDoViewModule");
                    LLog.LIZ("SpearHelper", StringBuilderCache.release(sb2), new Object[0]);
                }
            } else {
                LLog.LJ.getClass();
                LLog.LJ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C1GUG();
            }
        }
        return (InterfaceC1236270iAQ) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        int iLIZIZ = AddressSDKLightLocateAB.LJ.getValue().LIZIZ();
        if (iLIZIZ > 0) {
            try {
                Thread.sleep(iLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.AddressService$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(th);
            }
        }
        try {
            AddressSDK addressSDK = AddressSDK.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start init isEnableSDK=");
            sb.append(AddressSDK.LJ);
            AddressSDKLog.LIZ(StringBuilderCache.release(sb), true);
            IHostAccountService accountService = ECBaseHostService.INSTANCE.getAccountService();
            if (accountService != null) {
                accountService.addAccountChangeListener(new IECAccountChangeListener() { // from class: X.1Gb1
                    @Override // com.bytedance.android.ec.host.api.account.IECAccountChangeListener
                    public final void onAccountResult(int i, boolean z) throws JSONException {
                        boolean z2;
                        boolean z3 = true;
                        if (i != 1 && i != 2 && i != 3) {
                            return;
                        }
                        boolean zIsLogin = ECUserService.INSTANCE.isLogin();
                        if (BusinessSample.LJIIIIZZ() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        AddressSDK addressSDK2 = AddressSDK.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("account change=");
                        sb2.append(i);
                        sb2.append(" hasInit=");
                        C2339441Gb5 c2339441Gb5 = AddressSDK.LIZIZ;
                        sb2.append(c2339441Gb5.LJIIIZ);
                        sb2.append(" enableSDK=");
                        sb2.append(z2);
                        sb2.append(" isLogin=");
                        sb2.append(zIsLogin);
                        AddressSDKLog.LIZ(StringBuilderCache.release(sb2), false);
                        if (!z2 || !zIsLogin) {
                            z3 = false;
                        }
                        AddressSDK.LJ = z3;
                        synchronized (addressSDK2) {
                            c2339441Gb5.LIZIZ.LIZ();
                            c2339441Gb5.LIZJ.LIZ();
                            c2339441Gb5.LIZLLL.LIZ();
                            ((LinkedHashMap) c2339441Gb5.LIZ).clear();
                        }
                        if (c2339441Gb5.LJIIIZ) {
                            AddressSDK.LJFF(addressSDK2, "cool_start", null, false, null, 30);
                        } else {
                            c2339441Gb5.LJII = false;
                            addressSDK2.LJIL();
                        }
                    }
                });
            }
            addressSDK.LJIL();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.add.AddressService$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS349S0000000_51 aFLambdaS349S0000000_51) {
        C524120KaF c524120KaF = C524120KaF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pluginLoadSuccessCallback() >>> try acquire lock[");
        Class<LiveTraceMonitorDelegate> cls = LiveTraceMonitorDelegate.LIZ;
        sb.append(cls.hashCode());
        sb.append("].");
        C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb));
        synchronized (cls) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pluginLoadSuccessCallback() >>> acquire lock[");
            sb2.append(cls.hashCode());
            sb2.append("] SUCCESS.");
            C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("pluginLoadSuccessCallback() >>> flush dataList, size=");
            List<C1GRY> list = LiveTraceMonitorDelegate.LIZIZ;
            sb3.append(((ArrayList) list).size());
            sb3.append('.');
            C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb3));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1GRX.LIZ((C1GRY) it.next());
            }
            ((ArrayList) LiveTraceMonitorDelegate.LIZIZ).clear();
        }
        C524120KaF c524120KaF2 = C524120KaF.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("pluginLoadSuccessCallback() >>> unAcquire lock[");
        sb4.append(LiveTraceMonitorDelegate.LIZ.hashCode());
        sb4.append("].");
        C524120KaF.LIZ(c524120KaF2, StringBuilderCache.release(sb4));
        return Unit.INSTANCE;
    }
}
