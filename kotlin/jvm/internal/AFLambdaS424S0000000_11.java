package kotlin.jvm.internal;

import X.AbstractC484120Irv;
import X.C0IXI;
import X.C0J68;
import X.C0J6U;
import X.C0JRY;
import X.C1IWZ;
import X.C472780IZd;
import X.C473260IaP;
import X.C475820IeX;
import X.C475830IeY;
import X.C476450IfY;
import X.C476460IfZ;
import X.C476480Ifb;
import X.C476900IgH;
import X.C477890Ihs;
import X.C478280IiV;
import X.C478310IiY;
import X.C478430Iik;
import X.C479320IkB;
import X.C479440IkN;
import X.C479470IkQ;
import X.C480910Imk;
import X.C480980Imr;
import X.C484140Irx;
import X.C484880It9;
import X.C485450Iu4;
import X.C488380Iyn;
import X.C491740JAb;
import X.RunnableC475980Ien;
import X.RunnableC486290IvQ;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySdkDao;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$pageOpenDependAllPkgUsable$1$1$3;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.se.account.NetworkError;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.MultiResult;
import com.bytedance.bdp.appbase.chain.NotThrowException;
import com.bytedance.bdp.appbase.chain.TimeoutEvent;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.settings.BdpSdkSettingsOptV1AB;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.MicroGameReportDataCreator;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.ScGameReportDataCreator;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetCollectListModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.QueryHealthModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoModel;
import com.bytedance.minigame.stark.container.utils.JsonConverter;
import com.bytedance.minigame.webglgame.config.StarkWebGLConfig;
import com.bytedance.minigame.webglgame.event.UnityWebGLErrorEvent;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResComm;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.bytedance.minigame.webglgame.model.StarkWebGLFileInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.jsbridge.GameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache$preloadAppJsc$4;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.settings.IMMangoSharePanelGroupCheckCountSettings;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ttm.player.MediaPlayer;
import com.tt.frontendapiinterface.ApiResult;
import com.tt.miniapp.MiniAppPreload;
import com.tt.miniapp.event.remedy.InnerEventHandler;
import com.tt.miniapp.jsbridge.DataBuffer;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.manager.netapi.impl.RobotAuditPathRequest;
import com.tt.miniapp.preload.ChainPreloader;
import com.tt.miniapp.preload.PreloadInfoRecorder;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.MiniGameSettings;
import com.tt.miniapp.trade.MicroAppCommentOverviewModel;
import com.tt.miniapp.util.GsonUtil;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AFLambdaS424S0000000_11 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(234);
    public final int $t;

    public static AFLambdaS424S0000000_11 get$arr$(int i) {
        AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = (AFLambdaS424S0000000_11) arr$.get(i);
        if (aFLambdaS424S0000000_11 != null) {
            return aFLambdaS424S0000000_11;
        }
        arr$.compareAndSet(i, null, new AFLambdaS424S0000000_11(i));
        return (AFLambdaS424S0000000_11) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            case 113:
                return invoke$113(this, obj, obj2);
            case 114:
                return invoke$114(this, obj, obj2);
            case 115:
                return invoke$115(this, obj, obj2);
            case 116:
                return invoke$116(this, obj, obj2);
            case 117:
                return invoke$117(this, obj, obj2);
            case 118:
                return invoke$118(this, obj, obj2);
            case 119:
                return invoke$119(this, obj, obj2);
            case 120:
                return invoke$120(this, obj, obj2);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj, obj2);
            case 122:
                return invoke$122(this, obj, obj2);
            case 123:
                return invoke$123(this, obj, obj2);
            case 124:
                return invoke$124(this, obj, obj2);
            case 125:
                return invoke$125(this, obj, obj2);
            case 126:
                return invoke$126(this, obj, obj2);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj, obj2);
            case 128:
                return invoke$128(this, obj, obj2);
            case 129:
                return invoke$129(this, obj, obj2);
            case 130:
                return invoke$130(this, obj, obj2);
            case 131:
                return invoke$131(this, obj, obj2);
            case 132:
                return invoke$132(this, obj, obj2);
            case 133:
                return invoke$133(this, obj, obj2);
            case 134:
                return invoke$134(this, obj, obj2);
            case 135:
                return invoke$135(this, obj, obj2);
            case 136:
                return invoke$136(this, obj, obj2);
            case 137:
                return invoke$137(this, obj, obj2);
            case 138:
                return invoke$138(this, obj, obj2);
            case 139:
                return invoke$139(this, obj, obj2);
            case 140:
                return invoke$140(this, obj, obj2);
            case 141:
                return invoke$141(this, obj, obj2);
            case 142:
                return invoke$142(this, obj, obj2);
            case 143:
                return invoke$143(this, obj, obj2);
            case 144:
                return invoke$144(this, obj, obj2);
            case 145:
                return invoke$145(this, obj, obj2);
            case 146:
                return invoke$146(this, obj, obj2);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj, obj2);
            case 148:
                return invoke$148(this, obj, obj2);
            case 149:
                return invoke$149(this, obj, obj2);
            case 150:
                return invoke$150(this, obj, obj2);
            case 151:
                return invoke$151(this, obj, obj2);
            case 152:
                return invoke$152(this, obj, obj2);
            case 153:
                return invoke$153(this, obj, obj2);
            case 154:
                return invoke$154(this, obj, obj2);
            case 155:
                return invoke$155(this, obj, obj2);
            case 156:
                return invoke$156(this, obj, obj2);
            case 157:
                return invoke$157(this, obj, obj2);
            case 158:
                return invoke$158(this, obj, obj2);
            case 159:
                return invoke$159(this, obj, obj2);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj, obj2);
            case 161:
                return invoke$161(this, obj, obj2);
            case 162:
                return invoke$162(this, obj, obj2);
            case 163:
                return invoke$163(this, obj, obj2);
            case 164:
                return invoke$164(this, obj, obj2);
            case 165:
                return invoke$165(this, obj, obj2);
            case 166:
                return invoke$166(this, obj, obj2);
            case 167:
                return invoke$167(this, obj, obj2);
            case 168:
                return invoke$168(this, obj, obj2);
            case 169:
                return invoke$169(this, obj, obj2);
            case 170:
                return invoke$170(this, obj, obj2);
            case 171:
                return invoke$171(this, obj, obj2);
            case 172:
                return invoke$172(this, obj, obj2);
            case 173:
                return invoke$173(this, obj, obj2);
            case 174:
                return invoke$174(this, obj, obj2);
            case 175:
                return invoke$175(this, obj, obj2);
            case 176:
                return invoke$176(this, obj, obj2);
            case 177:
                return invoke$177(this, obj, obj2);
            case 178:
                return invoke$178(this, obj, obj2);
            case 179:
                return invoke$179(this, obj, obj2);
            case 180:
                return invoke$180(this, obj, obj2);
            case 181:
                return invoke$181(this, obj, obj2);
            case 182:
                return invoke$182(this, obj, obj2);
            case 183:
                return invoke$183(this, obj, obj2);
            case 184:
                return invoke$184(this, obj, obj2);
            case 185:
                return invoke$185(this, obj, obj2);
            case 186:
                return invoke$186(this, obj, obj2);
            case 187:
                return invoke$187(this, obj, obj2);
            case 188:
                return invoke$188(this, obj, obj2);
            case 189:
                return invoke$189(this, obj, obj2);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj, obj2);
            case 191:
                return invoke$191(this, obj, obj2);
            case 192:
                return invoke$192(this, obj, obj2);
            case 193:
                return invoke$193(this, obj, obj2);
            case 194:
                return invoke$194(this, obj, obj2);
            case 195:
                return invoke$195(this, obj, obj2);
            case 196:
                return invoke$196(this, obj, obj2);
            case 197:
                return invoke$197(this, obj, obj2);
            case 198:
                return invoke$198(this, obj, obj2);
            case 199:
                return invoke$199(this, obj, obj2);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj, obj2);
            case 201:
                return invoke$201(this, obj, obj2);
            case 202:
                return invoke$202(this, obj, obj2);
            case 203:
                return invoke$203(this, obj, obj2);
            case 204:
                return invoke$204(this, obj, obj2);
            case 205:
                return invoke$205(this, obj, obj2);
            case 206:
                return invoke$206(this, obj, obj2);
            case 207:
                return invoke$207(this, obj, obj2);
            case 208:
                return invoke$208(this, obj, obj2);
            case 209:
                return invoke$209(this, obj, obj2);
            case 210:
                return invoke$210(this, obj, obj2);
            case 211:
                return invoke$211(this, obj, obj2);
            case 212:
                return invoke$212(this, obj, obj2);
            case 213:
                return invoke$213(this, obj, obj2);
            case 214:
                return invoke$214(this, obj, obj2);
            case 215:
                return invoke$215(this, obj, obj2);
            case 216:
                return invoke$216(this, obj, obj2);
            case 217:
                return invoke$217(this, obj, obj2);
            case 218:
                return invoke$218(this, obj, obj2);
            case 219:
                return invoke$219(this, obj, obj2);
            case 220:
                return invoke$220(this, obj, obj2);
            case 221:
                return invoke$221(this, obj, obj2);
            case 222:
                return invoke$222(this, obj, obj2);
            case 223:
                return invoke$223(this, obj, obj2);
            case 224:
                return invoke$224(this, obj, obj2);
            case 225:
                return invoke$225(this, obj, obj2);
            case 226:
                return invoke$226(this, obj, obj2);
            case 227:
                return invoke$227(this, obj, obj2);
            case 228:
                return invoke$228(this, obj, obj2);
            case 229:
                return invoke$229(this, obj, obj2);
            case 230:
                return invoke$230(this, obj, obj2);
            case 231:
                return invoke$231(this, obj, obj2);
            case 232:
                return invoke$232(this, obj, obj2);
            case 233:
                return invoke$233(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS424S0000000_11(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new Event("v8 is isReleased");
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniGamePreload.preloadApplySettings();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniGamePreload.preloadApplySettings();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C480910Imk.LIZ("");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return map.canceled();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new Event("onAppLaunchTask must set schemaInfo to appContext");
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppPreload.preloadApplySettings();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppPreload.preloadApplySettings();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new Event("v8 is isReleased");
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            return null;
        }
        throw event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            return null;
        }
        throw event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new Event("onAppLaunchTask must set schemaInfo to appContext");
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new Event("v8 is isReleased");
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return miniAppMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new CancelEvent("not meeting the screenshot criteria!");
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (errorCodeEvent == null) {
            return null;
        }
        throw errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return MiniAppIndustrySdkManager.getCurIndustrySdkDao();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PkgFileData it = (PkgFileData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        ArrayList it = (ArrayList) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return PluginFileManager.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws NotThrowException {
        Flow map = (Flow) obj;
        NotThrowException notThrowException = (NotThrowException) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (notThrowException == null) {
            return Unit.INSTANCE;
        }
        throw notThrowException;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return BaseOperateResult.Companion.createInternalError("common env error");
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PkgReader pkgReader = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pkgReader, "pkgReader");
        return pkgReader.waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        InteractGameView interactGameView = (InteractGameView) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (interactGameView != null) {
            interactGameView.onResume();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 result = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(result, "result");
        Throwable th = (Throwable) result.getP2();
        if (th == null) {
            return null;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        InteractGameView interactGameView = (InteractGameView) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (interactGameView != null) {
            interactGameView.onPause();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return new MicroGameReportDataCreator().getReportModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return new ScGameReportDataCreator().getReportModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PkgReader pkgReader = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pkgReader, "pkgReader");
        return pkgReader.waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return (AppConfig) it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PkgReader pkgReader = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pkgReader, "pkgReader");
        return pkgReader.waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i(UnityGameWebGLLauncher.TAG, "launchWebGL...");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return (AppConfig) it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        return BaseOperateResult.Companion.createNativeException(tr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        DataFetchResult.Companion companion = DataFetchResult.Companion;
        String message = it.getMessage();
        if (message == null) {
            message = "";
        }
        return companion.createInternalError(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BaseOperateResult.Companion companion = BaseOperateResult.Companion;
        String message = tr.getMessage();
        if (message == null) {
            message = "";
        }
        return companion.createInternalError(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        DataFetchResult.Companion companion = DataFetchResult.Companion;
        String message = tr.getMessage();
        if (message == null) {
            message = "";
        }
        return companion.createInternalError(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BaseOperateResult.Companion companion = BaseOperateResult.Companion;
        String message = tr.getMessage();
        if (message == null) {
            message = "";
        }
        return companion.createInternalError(message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        Throwable th = (Throwable) multi.getP1();
        if (th == null) {
            return (JsRuntime) multi.getP2();
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getP2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getMainPkgInfoDepend());
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getP2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        Throwable th = (Throwable) multi.getP1();
        if (th == null) {
            return (JsRuntime) multi.getP2();
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PkgReader it = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return Chain.Companion.simple(fileDao);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Surface surface = (Surface) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (surface != null) {
            return null;
        }
        throw new IllegalStateException("bind FrameReader surface error");
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        Flow flow = (Flow) obj;
        Event it = (Event) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        NetResult netResult = (NetResult) flow.get("check_reject");
        if (netResult != null) {
            return netResult;
        }
        throw it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return new NetResult(it.data, it.headers, it.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return (AppConfig) it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached();
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppSettingsHelper.updateSettings("init_mini_process", false, false, BdpSdkSettingsOptV1AB.LIZ("upt_app_from_app_init_on_app"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Chain<Object> checkAndReportSavedEventsTask = InnerEventHandler.getCheckAndReportSavedEventsTask();
        Intrinsics.checkNotNullExpressionValue(checkAndReportSavedEventsTask, "getCheckAndReportSavedEventsTask()");
        return checkAndReportSavedEventsTask;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Event it = (Event) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.flushCodeCache();
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return (DataBuffer) it.getP2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return (JSONObject) it.getP2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return (Void) it.getP1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ArrayList urls = (ArrayList) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(urls, "urls");
        return WebImageCachePool.downloadImages(null, urls);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZLLL(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpLogger.e(RobotAuditPathRequest.TAG, tr.getMessage());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable err = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(err, "err");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow each = (Flow) obj;
        PreloadInfoRecorder.PreloadRecord record = (PreloadInfoRecorder.PreloadRecord) obj2;
        Intrinsics.checkNotNullParameter(each, "$this$each");
        Intrinsics.checkNotNullParameter(record, "record");
        PreloadInfoRecorder.INSTANCE.reportPreloadRecordEvent(null, System.currentTimeMillis(), record, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        TMARuntime tMARuntime;
        Flow map = (Flow) obj;
        JsRuntime runtime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        if (!(runtime instanceof TMARuntime) || (tMARuntime = (TMARuntime) runtime) == null) {
            return null;
        }
        tMARuntime.loadLynxCoreIfNeeded();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return (C0J68) it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return Chain.Companion.simple(bitmap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return Chain.Companion.simple(bitmap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return (AppConfig) it.getP1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (errorCodeEvent == null) {
            return null;
        }
        throw new ErrorCodeEvent(ErrorCode.WEBVIEW.APPEND_PAGE_FRAME, "trigger pageFrame error", errorCodeEvent, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        TimeoutEvent it = (TimeoutEvent) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        JsonFieldConstraintException it = (JsonFieldConstraintException) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.resultParseError;
        return new NetResult(null, new ErrorInfo(errorCode.code, errorCode.msg));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return (DataBuffer) it.getP2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JSONObject jSONObject = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (jSONObject != null) {
            return Integer.valueOf(jSONObject.optInt("tech_type", 0));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new ErrorCodeEvent(ErrorCode.META.INVALID_APP_ID, "appList is empty", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            return miniAppMetaInfo;
        }
        throw new ErrorCodeEvent(ErrorCode.META.SAVE_META_FAILED, "save app meta failed", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new ErrorCodeEvent(ErrorCode.META.META_REQUEST_INVALID_APP_ID, "appId is empty", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo newMeta = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(newMeta, "newMeta");
        newMeta.getVersionType();
        return newMeta;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        PkgReader it = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao it = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPkgReaderAndCached();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        PkgReader pkgReader = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgReader, "pkgReader");
        return pkgReader.waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        PkgReader loader = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(loader, "loader");
        return loader.waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getMainPkgInfoDepend());
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao it = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.loadAppConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw new ErrorCodeEvent(ErrorCode.META.PLUGIN_ID_NULL, "pluginId is null", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        PluginMetaInfo pluginMetaInfo = (PluginMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (pluginMetaInfo != null) {
            return pluginMetaInfo;
        }
        throw new ErrorCodeEvent(ErrorCode.META.SAVE_META_FAILED, "save meta failed", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i("LaunchSchedulerServiceI", "interact game wait sonicViewReady");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        MiniAppMetaInfo it = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        throw new CancelEvent("aweme_deep_clean_degrade");
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Event it = (Event) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i("InteractGameView", "waitSonicViewCreated finish:", (Throwable) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        JSONException it = (JSONException) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.resultParseError;
        return new NetResult(null, new ErrorInfo(errorCode.code, errorCode.msg));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        C475820IeX c475820IeX;
        List<String> list;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C475830IeY c475830IeY = (C475830IeY) param.data;
        if (c475830IeY != null && (c475820IeX = c475830IeY.LIZ) != null && (list = c475820IeX.LIZ) != null) {
            InnerHostProcessBridge.updateFavoriteSet(list);
        }
        return param;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        return BaseOperateResult.Companion.createNativeException(tr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpLogger.e("checkSchema", tr.getMessage());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpLogger.e("SonicRenderServiceImpl", "destroySonicApp error", tr);
        return tr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult input = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(input, "input");
        return new NetResult(input.data, input.headers, input.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        return new NetResult(null, null, new ErrorInfo(errorCode.code, errorCode.msg));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        return new NetResult(netResult.data, netResult.headers, netResult.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        return new NetResult(null, null, new ErrorInfo(errorCode.code, errorCode.msg));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$null");
        Intrinsics.checkNotNull(null);
        throw new KotlinNothingValueException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpLogger.e("SonicRenderServiceImpl", "Sonic Engine getSonicViewSnapShot error", tr);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$null");
        Intrinsics.checkNotNull(null);
        throw new KotlinNothingValueException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$null");
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(null);
        throw new KotlinNothingValueException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return (AppConfig) it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return (AppConfig) it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData it = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniGamePreload", "activityOnCreateInit failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniGamePreload", "childServiceCreated failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniGameSettings.INSTANCE.updateSettings(true, "init_minigame_process", false, BdpSdkSettingsOptV1AB.LIZ("upt_game_from_game_init_on_game"));
        MiniAppSettingsHelper.updateSettings("game_init_minigame_process", false, false, BdpSdkSettingsOptV1AB.LIZ("upt_app_from_game_init_on_game"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        AppBrandLogger.d("InnerEventHandler", "checkAndReportSavedEvents");
        BdpPool.execute(new RunnableC486290IvQ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniGameSettings.INSTANCE.updateSettings(true, "init_maingame_process", false, BdpSdkSettingsOptV1AB.LIZ("upt_game_from_game_init_on_main"));
        MiniAppSettingsHelper.updateSettings("game_init_main_process", true, false, BdpSdkSettingsOptV1AB.LIZ("upt_app_from_game_init_on_main"));
        ChainPreloader.preload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniGamePreload", "sdkInitFromOuter failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniGamePreload", "sdkInitFromPreload failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniGamePreload", "sdkInitFromPreloadNext failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi3 it = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) it.getP1());
        linkedHashMap.putAll((Map) it.getP2());
        linkedHashMap.putAll((Map) it.getP3());
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi3 it = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) it.getP1());
        linkedHashMap.putAll((Map) it.getP2());
        linkedHashMap.putAll((Map) it.getP3());
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi3 it = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) it.getP1());
        linkedHashMap.putAll((Map) it.getP2());
        linkedHashMap.putAll((Map) it.getP3());
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        C491740JAb c491740JAb = (C491740JAb) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (c491740JAb == null) {
            return BaseOperateResult.Companion.createInternalError("common env error");
        }
        if (c491740JAb.LIZ) {
            return BaseOperateResult.Companion.createOK();
        }
        BaseOperateResult.Companion companion = BaseOperateResult.Companion;
        String str = c491740JAb.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "result.message");
        return companion.createInternalError(str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        String strOptString;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        JSONObject jSONObject = result.origin;
        if (jSONObject == null || (strOptString = jSONObject.optString("err_msg")) == null) {
            strOptString = "";
        }
        return new NetResult(null, result.headers, new ErrorInfo(result.errInfo.errCode, strOptString));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Exception e = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set pkg to v8 error:");
        sb.append(Log.getStackTraceString(e));
        BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        GetCollectListModel.DataModel dataModel;
        List<String> list;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        GetCollectListModel getCollectListModel = (GetCollectListModel) param.data;
        if (getCollectListModel != null && (dataModel = getCollectListModel.data) != null && (list = dataModel.list) != null) {
            BdpPool.runOnAsyncIfMain(new RunnableC475980Ien(list));
        }
        return param;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        HashMap map2 = new HashMap();
        HostAppInfoUtil hostAppInfoUtil = HostAppInfoUtil.getInstance();
        map2.put("aid", "1234567891");
        String deviceId = hostAppInfoUtil.getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "hostApp.deviceId");
        map2.put("device_id", deviceId);
        map2.put("appkey", "microgame-android");
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List<MetaInfo> list = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (list != null) {
            BdpLogger.i("_MG_MGDataManager", "requestBatchMeta: succeed");
            HashMap map2 = new HashMap();
            for (MetaInfo metaInfo : list) {
                map2.put(metaInfo.appId, metaInfo);
            }
            return map2;
        }
        BdpLogger.w("_MG_MGDataManager", "requestBatchMeta: failed.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Throwable {
        Flow combine = (Flow) obj;
        C1IWZ result = (C1IWZ) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(result, "result");
        Throwable th = (Throwable) result.LIZIZ;
        if (th == null) {
            Throwable th2 = (Throwable) result.LIZJ;
            if (th2 == null) {
                return (JsRuntime) result.LIZLLL;
            }
            throw th2;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("NormalGameRuntimeCache", "#preloadPackage (catch error)", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = e;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = e;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = e;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpLogger.e("InteractBlankDetector", "interact game report blank screen event error", tr.getMessage());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchOnPreloadPkg:");
        sb.append(Log.getStackTraceString(it));
        BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        boolean z;
        int i;
        C476480Ifb c476480Ifb;
        C476480Ifb c476480Ifb2;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        T t2 = it.data;
        C476460IfZ c476460IfZ = (C476460IfZ) t2;
        if (c476460IfZ != null && (c476480Ifb2 = c476460IfZ.LIZ) != null) {
            z = c476480Ifb2.LIZ;
        } else {
            z = false;
        }
        C476460IfZ c476460IfZ2 = (C476460IfZ) t2;
        if (c476460IfZ2 != null && (c476480Ifb = c476460IfZ2.LIZ) != null) {
            i = (int) c476480Ifb.LIZIZ;
        } else {
            i = -1;
        }
        return new C476450IfY(z, i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        List queriedList = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(queriedList, "queriedList");
        boolean zIsEmpty = queriedList.isEmpty();
        boolean z = true;
        if (!(!zIsEmpty)) {
            Lazy lazy = IMMangoSharePanelGroupCheckCountSettings.LIZ;
            if (iIntValue <= ((Number) IMMangoSharePanelGroupCheckCountSettings.LIZ.getValue()).intValue()) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniAppPreload", "activityOnCreateInit failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniAppPreload", "afterFirstLaunchPreload failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniAppPreload", "childServiceCreated failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniAppPreload", "mainCloudInitPreload failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniAppPreload", "mainPreloadApp failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniAppPreload", "outerSdkInitPreload failed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniAppCloudClear", "cloudCleanAppTask error:", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchOnPreloadPkg:");
        sb.append(Log.getStackTraceString(it));
        BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        C476900IgH c476900IgH = (C476900IgH) result.data;
        if (c476900IgH != null && c476900IgH.LIZ != 200) {
            BdpLogger.e(RobotAuditPathRequest.TAG, c476900IgH.LIZIZ);
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        C0IXI state = (C0IXI) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LIZ == 0) {
            BdpLogger.i("AppbrandViewWindowBase", "hot reload ttwebview success");
            return state;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fallback native webview ");
        sb.append(state);
        BdpLogger.i("AppbrandViewWindowBase", StringBuilderCache.release(sb));
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel validate schema sign request, event: ");
        sb.append(it);
        BdpLogger.w("SignatureContextService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Exception e = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        BdpLogger.e("IndicatorsManager", "checkRuntimeException error", e);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = (JSONObject) it.data;
        if (jSONObject != null) {
            return (MicroAppCommentOverviewModel) GsonUtil.INSTANCE.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), MicroAppCommentOverviewModel.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (zBooleanValue) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(JsLoaderBase.LoadScriptErrorCode.OTHER.getCode()), "eval failed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        String message;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        T t2 = it.data;
        if (t2 == 0) {
            Throwable th = it.errInfo.tr;
            if (th == null || (message = th.getMessage()) == null) {
                message = it.errInfo.msg;
            }
            throw new Event(message);
        }
        Intrinsics.checkNotNull(t2);
        return Boolean.valueOf(((C485450Iu4) t2).LIZ.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("MiniAppPkgCleaner", "#deleteLowVerMiniApp (lockRun error)", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Throwable err = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(err, "err");
        ErrorCode.MAIN main = ErrorCode.MAIN.PARSE_APPCONFIG_ERROR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mini app config parse error:");
        sb.append(Log.getStackTraceString(err));
        throw new ErrorCodeEvent(main, StringBuilderCache.release(sb), null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Throwable err = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(err, "err");
        ErrorCode.MAIN main = ErrorCode.MAIN.PARSE_APPCONFIG_ERROR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mini app config parse error:");
        sb.append(Log.getStackTraceString(err));
        throw new ErrorCodeEvent(main, StringBuilderCache.release(sb), null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            BdpPool.executeQuickly(new ALambdaS842S0100000_11(miniAppMetaInfo, 95));
            return miniAppMetaInfo;
        }
        throw new ErrorCodeEvent(ErrorCode.META.SAVE_META_FAILED, "save app meta failed", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao pluginDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pluginDao, "pluginDao");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pluginDao.LIZLLL());
        sb.append("page-frame.js");
        String strRelease = StringBuilderCache.release(sb);
        return pluginDao.getPkgReaderAndCached().loadFileData(strRelease).map(new ALambdaS230S1100000_11(strRelease, pluginDao, 14));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        ArrayList arrayList = new ArrayList((Collection) multi.getP1());
        String str = (String) multi.getP2();
        if (str != null && str.length() > 0) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi3 it = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList((Collection) it.getP1());
        arrayList.addAll((Collection) it.getP2());
        arrayList.addAll((Collection) it.getP3());
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        List listPlus;
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        Object p2 = multi.getP2();
        if (p2 == null || (listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) multi.getP1(), p2)) == null) {
            return (List) multi.getP1();
        }
        return listPlus;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Exception e = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set pkg to v8 error:");
        sb.append(Log.getStackTraceString(e));
        BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ErrorCode.MAIN main = ErrorCode.MAIN.PARSE_APPCONFIG_ERROR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mini app config parse error:");
        sb.append(Log.getStackTraceString(it));
        throw new ErrorCodeEvent(main, StringBuilderCache.release(sb), null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        ArrayList arrayList = new ArrayList((Collection) multi.getP1());
        arrayList.add(multi.getP2());
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return C488380Iyn.LIZ((C488380Iyn) it.getP1(), null, null, (String) it.getP2(), null, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ApiResult result = (ApiResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.success) {
            return BaseOperateResult.Companion.createOK();
        }
        BaseOperateResult.Companion companion = BaseOperateResult.Companion;
        String str = result.message;
        Intrinsics.checkNotNullExpressionValue(str, "result.message");
        return companion.createInternalError(str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        HashMap map = new HashMap();
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, map, errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, new HashMap(), errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        HashMap map = new HashMap();
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        return new NetResult(null, map, errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        JsRuntime jsRuntime;
        Flow join = (Flow) obj;
        Pair loadResult = (Pair) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        C484140Irx c484140Irx = AbstractC484120Irv.Companion;
        c484140Irx.getClass();
        String str = AbstractC484120Irv.TAG;
        BdpLogger.i(str, "js env load completed");
        if (((Boolean) loadResult.getFirst()).booleanValue()) {
            Object second = loadResult.getSecond();
            if ((second instanceof TMGRuntime) && (jsRuntime = (JsRuntime) second) != null) {
                c484140Irx.getClass();
                BdpLogger.i(str, "js env setup for unity");
                BdpLogger.d("TMGRuntime", "setUpForUnity start...");
                return jsRuntime.exeInJsc("setupForUnity", new JsEngine.ScopeCallback() { // from class: X.0IbZ
                    @Override // com.he.jsbinding.JsEngine.ScopeCallback
                    public final void run(JsScopedContext jsScopedContext) {
                        JsEngine.setupForUnity();
                    }
                }, null, null);
            }
        }
        return Chain.Companion.create().map(get$arr$(122));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) it.getFirst();
        String str = (String) it.getSecond();
        String str2 = UnityWebGLResLoader.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPreloadUnityGame step3, download jscore, url-->");
        sb.append(it);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        String strNewJsCoreCachePath = UnityWebGLResComm.INSTANCE.newJsCoreCachePath();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("download_");
        sb2.append(System.nanoTime());
        return UnityWebGLResLoader.prepareResource(UnityWebGLResLoader.INSTANCE, list, C480980Imr.LIZIZ(strNewJsCoreCachePath, StringBuilderCache.release(sb2)), null).map(new ALambdaS142S1000000_11(str, 27));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws UnityWebGLErrorEvent {
        Flow join = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        String str = UnityWebGLResLoader.TAG;
        BdpLogger.i(str, "unzip package start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String upDownloadedFileWithLock = UnityWebGLResLoader.setUpDownloadedFileWithLock(UnityWebGLResLoader.INSTANCE, "jscore.zip", it, null, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unzip over :");
        sb.append(upDownloadedFileWithLock);
        sb.append(", ts: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(upDownloadedFileWithLock)) {
            return Chain.Companion.simple(it);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unzip package error: ");
        sb2.append(upDownloadedFileWithLock);
        BdpLogger.e(str, StringBuilderCache.release(sb2));
        Intrinsics.checkNotNull(upDownloadedFileWithLock);
        throw new UnityWebGLErrorEvent(upDownloadedFileWithLock, LaunchSchedulerListener.UCResult.WebGLPackageUnzipFailed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) it.getFirst();
        String str = (String) it.getSecond();
        String str2 = UnityWebGLResLoader.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPreloadUnityGame step3, download jscore, url-->");
        sb.append(it);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        String strNewJsCoreCachePath = UnityWebGLResComm.INSTANCE.newJsCoreCachePath();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("download_");
        sb2.append(System.nanoTime());
        return UnityWebGLResLoader.prepareResource(UnityWebGLResLoader.INSTANCE, list, C480980Imr.LIZIZ(strNewJsCoreCachePath, StringBuilderCache.release(sb2)), null).map(new ALambdaS142S1000000_11(str, 28));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.errInfo.errCode != DefLocalErrorCode.success.code) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestSubscribeFeedInfo failed, errCode=");
            sb.append(it.errInfo.errCode);
            sb.append(", errMsg=");
            sb.append(it.errInfo.msg);
            BdpLogger.i("SubscribeFeedCardService", StringBuilderCache.release(sb));
        }
        return (SubscribeFeedSettingInfoModel) it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.errInfo.errCode != DefLocalErrorCode.success.code) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post game live guide panel failed, code=");
            sb.append(it.errInfo.errCode);
            sb.append(", msg=");
            sb.append(it.errInfo.msg);
            BdpLogger.i("GameLiveServiceV2Impl", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        UserInfoModel.DataModel dataModel;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        UserInfoModel userInfoModel = (UserInfoModel) param.data;
        AccountService.ServerUserInfo serverUserInfo = null;
        if (userInfoModel != null && (dataModel = userInfoModel.data) != null) {
            JSONObject jSONObject = dataModel.userInfo._rawJson_;
            String str = dataModel.rawData;
            String str2 = dataModel.encryptedData;
            String str3 = dataModel.iv;
            String str4 = dataModel.signature;
            String str5 = dataModel.cloudId;
            if (str5 == null || !(!StringsKt__StringsKt.isBlank(str5))) {
                str5 = null;
            }
            serverUserInfo = new AccountService.ServerUserInfo(jSONObject, str, str2, str3, str4, str5, null, null, null);
        }
        return new NetResult(serverUserInfo, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.errInfo.errCode != DefLocalErrorCode.success.code && DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload use info fail, errMsg:");
            sb.append(it.errInfo.msg);
            sb.append(", errCode:");
            sb.append(it.errInfo.errCode);
            BdpLogger.d("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestGetPangleRitId got exception: ");
        sb.append(tr.getMessage());
        BdpLogger.e("PangleRitIdRequester", StringBuilderCache.release(sb));
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
        errorInfo.tr = tr;
        new NetResult(null, new HashMap(), errorInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        PluginFileDao pluginFileDao;
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        IndustrySdkDao industrySdkDaoLIZ = MiniAppIndustrySdkManager.LJII;
        if (industrySdkDaoLIZ == null) {
            Context application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(application, "application");
            industrySdkDaoLIZ = MiniAppIndustrySdkManager.LIZ(application, MiniAppIndustrySdkManager.LJII(application));
            if (industrySdkDaoLIZ != null && (pluginFileDao = (PluginFileDao) industrySdkDaoLIZ.LJIIIIZZ.getValue()) != null) {
                pluginFileDao.getPkgReaderAndCached();
            }
        }
        return industrySdkDaoLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (PkgFileData pkgFileData : (Iterable) multi.getP1()) {
            arrayList.add(pkgFileData);
            hashSet.add(pkgFileData.LIZIZ);
        }
        PkgFileData pkgFileData2 = (PkgFileData) multi.getP2();
        if (pkgFileData2 != null && (!hashSet.contains(pkgFileData2.LIZIZ))) {
            arrayList.add(pkgFileData2);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao pluginFd = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pluginFd, "pluginFd");
        PkgReader pkgReaderAndCached = pluginFd.getPkgReaderAndCached();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pluginFd.LIZLLL());
        sb.append("app-service.js");
        String strRelease = StringBuilderCache.release(sb);
        if (pkgReaderAndCached.LJII != null) {
            return Chain.Companion.simple(strRelease);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        if (Intrinsics.areEqual(pkgReaderAndCached.getSourceType(), PkgSourceType.Local.INSTANCE)) {
            chainCreate.postOnCPU();
        } else {
            chainCreate.postOnIO();
        }
        return chainCreate.map(new ALambdaS230S1100000_11(pkgReaderAndCached, strRelease, 22));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List readerList = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(readerList, "readerList");
        for (Object obj3 : readerList) {
            if (((PkgReader) obj3).LJIJ == null || (!Intrinsics.areEqual(r0.LIZJ, Boolean.FALSE))) {
                if (obj3 != null) {
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.runOnAsync();
                    return chainCreate.asList(new ALambdaS948S0100000_11(readerList, (List<? extends PkgReader>) 114)).eachJoin(get$arr$(48)).map((MiniAppPkgSourcesImpl$pageOpenDependAllPkgUsable$1$1$3) new Function2<Flow, List<? extends Exception>, Unit>() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$pageOpenDependAllPkgUsable$1$1$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Flow flow, List<? extends Exception> list) {
                            Flow map2 = flow;
                            List<? extends Exception> it = list;
                            Intrinsics.checkNotNullParameter(map2, "$this$map");
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Chain.Companion.simple(Unit.INSTANCE);
            }
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        PkgFileData pkgFileData = (PkgFileData) multi.getP1();
        List<PkgFileData> list = (List) multi.getP2();
        ArrayList arrayList = new ArrayList();
        arrayList.add(pkgFileData);
        HashSet hashSet = new HashSet();
        hashSet.add(pkgFileData.LIZIZ);
        for (PkgFileData pkgFileData2 : list) {
            if (!hashSet.contains(pkgFileData2.LIZIZ)) {
                arrayList.add(pkgFileData2);
                hashSet.add(pkgFileData2.LIZIZ);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        C484880It9 c484880It9;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C478430Iik c478430Iik = (C478430Iik) param.data;
        C0J6U c0j6u = null;
        if (c478430Iik != null && (c484880It9 = c478430Iik.LIZ) != null) {
            JSONObject jSONObject = c484880It9.LIZ.LIZ;
            String str = c484880It9.LIZIZ;
            String str2 = c484880It9.LIZLLL;
            String str3 = c484880It9.LJ;
            String str4 = c484880It9.LIZJ;
            String str5 = c484880It9.LJFF;
            if (str5 == null || !(!StringsKt__StringsKt.isBlank(str5))) {
                str5 = null;
            }
            c0j6u = new C0J6U(str, str2, str3, str4, str5, null, jSONObject, 192);
        }
        return new NetResult(c0j6u, param.errInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws NetworkError {
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        C478310IiY c478310IiY = (C478310IiY) netResult.data;
        if (c478310IiY != null) {
            C478280IiV c478280IiV = new C478280IiV();
            c478280IiV.LIZ.put("encryptedData", c478310IiY.LIZ.LIZIZ);
            c478280IiV.LIZ.put("iv", c478310IiY.LIZ.LIZJ);
            c478280IiV.LIZ.put("signature", c478310IiY.LIZ.LIZ);
            c478280IiV.LIZ.put("cloudId", c478310IiY.LIZ.LJ);
            String str = c478310IiY.LIZ.LIZLLL;
            if (str != null && str.length() != 0) {
                c478280IiV.LIZ.put("code", c478310IiY.LIZ.LIZLLL);
            }
            SandboxJsonObject sandboxJsonObject = c478280IiV.LIZ;
            Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "if (result != null) {\n  …lt.errInfo)\n            }");
            return sandboxJsonObject;
        }
        throw new NetworkError(netResult.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        C479320IkB it = (C479320IkB) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        C479440IkN c479440IkN = it.LIZ;
        C479470IkQ c479470IkQ = new C479470IkQ(c479440IkN.LIZ, c479440IkN.LIZIZ);
        C479440IkN c479440IkN2 = it.LIZ;
        c479470IkQ.LIZLLL = c479440IkN2.LIZLLL;
        c479470IkQ.LJ = c479440IkN2.LJ;
        c479470IkQ.LJFF = c479440IkN2.LJFF;
        c479470IkQ.LJI = c479440IkN2.LJI;
        c479470IkQ.LJII = c479440IkN2.LJII;
        c479470IkQ.LJIIIIZZ = c479440IkN2.LJIIIIZZ;
        c479470IkQ.LJIIIZ = c479440IkN2.LJIIIZ;
        c479470IkQ.LJIILIIL = c479440IkN2.LJIILIIL;
        c479470IkQ.LJIIJ = c479440IkN2.LJIIJ;
        c479470IkQ.LJIIJJI = c479440IkN2.LJIIJJI;
        c479470IkQ.LIZJ = c479440IkN2.LIZJ;
        c479470IkQ.LJIIL = c479440IkN2.LJIIL;
        return new C477890Ihs(c479470IkQ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection) multi.getP1());
        arrayList.addAll((Collection) multi.getP2());
        if (!arrayList.isEmpty()) {
            C473260IaP c473260IaP = new C473260IaP("mp_storage_status", null, null, null);
            c473260IaP.LIZ.kv("_param_for_special", "micro_game");
            c473260IaP.LIZ.kv("storage_status", GsonProtectorUtils.toJson(new Gson(), arrayList));
            c473260IaP.LIZ();
            SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(HostAppInfoUtil.getHostApplication().getApplicationContext(), "microgame_local_cache_report_record");
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            String str2 = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo("").secUID;
            int i = sharedPreferencesLIZIZ.getInt(str, 0);
            SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ.edit();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            editorEdit.putInt(StringBuilderCache.release(sb), i + 1).apply();
            BdpLogger.i("MicroGameCacheHelper", "finish report");
        } else {
            BdpLogger.i("MicroGameCacheHelper", "not report because has no microgame cache");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        long jLongValue;
        long jLongValue2;
        Flow combine = (Flow) obj;
        MultiResult.Multi3 multi = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        ArrayList arrayList = new ArrayList();
        for (String str : ((Map) multi.getP1()).keySet()) {
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("mp_id", str);
                jsonObject.addProperty("tech_type", (Number) 7);
                Long l = (Long) ((Map) multi.getP1()).get(str);
                long jLongValue3 = 0;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                jsonObject.addProperty("pkg_size", Long.valueOf(jLongValue));
                Long l2 = (Long) ((Map) multi.getP2()).get(str);
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                jsonObject.addProperty("user_file_size", Long.valueOf(jLongValue2));
                Long l3 = (Long) ((Map) multi.getP3()).get(str);
                if (l3 != null) {
                    jLongValue3 = l3.longValue();
                }
                jsonObject.addProperty("local_storage_size", Long.valueOf(jLongValue3));
                Result.m1866constructorimpl(Boolean.valueOf(arrayList.add(jsonObject)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.bas1.uti.ca.ScGameReportDataCreator$getReportModel$4", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportList-->");
        sb.append(arrayList);
        BdpLogger.d("ScGameReportDataCreator", StringBuilderCache.release(sb));
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) throws Event {
        String url;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i(UnityWebGLResLoader.TAG, "startPreloadUnityGame step1, load settings");
        StarkWebGLConfig starkWebGLConfig = (StarkWebGLConfig) JsonConverter.fromJson(String.valueOf(C472780IZd.LIZLLL("scwebgl_config_android")), StarkWebGLConfig.class);
        String md5 = null;
        if (starkWebGLConfig != null && starkWebGLConfig.getNewJsCore() != null) {
            StarkWebGLFileInfo newJsCore = starkWebGLConfig.getNewJsCore();
            if (newJsCore != null) {
                url = newJsCore.getUrl();
            } else {
                url = null;
            }
            if (!TextUtils.isEmpty(url)) {
                StarkWebGLFileInfo newJsCore2 = starkWebGLConfig.getNewJsCore();
                if (newJsCore2 != null) {
                    md5 = newJsCore2.getMd5();
                }
                if (!TextUtils.isEmpty(md5) && !TextUtils.isEmpty(starkWebGLConfig.getEntry())) {
                    StarkWebGLFileInfo newJsCore3 = starkWebGLConfig.getNewJsCore();
                    Intrinsics.checkNotNull(newJsCore3);
                    String url2 = newJsCore3.getUrl();
                    StarkWebGLFileInfo newJsCore4 = starkWebGLConfig.getNewJsCore();
                    Intrinsics.checkNotNull(newJsCore4);
                    String md52 = newJsCore4.getMd5();
                    String entry = starkWebGLConfig.getEntry();
                    Intrinsics.checkNotNull(entry);
                    return new Triple(url2, md52, entry);
                }
            }
        }
        throw new Event("get settings data error");
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Triple it = (Triple) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(UnityWebGLResLoader.TAG, "startPreloadUnityGame step2,local cache check");
        String str = (String) it.getFirst();
        String str2 = (String) it.getSecond();
        Object third = it.getThird();
        String strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null), str.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null).get(1);
        UnityWebGLResComm unityWebGLResComm = UnityWebGLResComm.INSTANCE;
        Map<String, String> downloadCacheInfo = unityWebGLResComm.readDownloadCacheInfo(unityWebGLResComm.newJsCoreCacheHashPath());
        ArrayList arrayList = new ArrayList();
        if (unityWebGLResComm.checkIfNeedDownload(downloadCacheInfo, "jscore.zip", str, str2, true)) {
            arrayList.add(new UnityWebGLResComm.DownloadFileTask(new StarkWebGLFileInfo(str, str2, "jscore.zip", 0, 0), UnityWebGLResComm.FileType.JSCore, null));
        }
        return TuplesKt.to(arrayList, third);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        String str;
        Flow combine = (Flow) obj;
        MultiResult.Multi2 zip = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(zip, "zip");
        UserInfoModel userInfoModel = (UserInfoModel) ((NetResult) zip.getP2()).data;
        if (userInfoModel == null) {
            return (NetResult) zip.getP2();
        }
        QueryHealthModel queryHealthModel = (QueryHealthModel) ((NetResult) zip.getP1()).data;
        if (queryHealthModel == null) {
            if (((NetResult) zip.getP1()).errInfo.isServerErrCode) {
                int i = ((NetResult) zip.getP1()).errInfo.errCode;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check user verified server code:");
                sb.append(((NetResult) zip.getP1()).errInfo.errCode);
                return new NetResult(null, ((NetResult) zip.getP1()).headers, new ErrorInfo(i, StringBuilderCache.release(sb)));
            }
            return new NetResult(null, ((NetResult) zip.getP1()).headers, new ErrorInfo(DefLocalErrorCode.netError.code, "check user verified failed"));
        }
        QueryHealthModel.DataModel dataModel = queryHealthModel.data;
        if (dataModel != null && dataModel.isVerified != null) {
            UserInfoModel.DataModel.C0107UserInfoModel c0107UserInfoModel = userInfoModel.data.userInfo;
            if (dataModel != null && Intrinsics.areEqual(dataModel.isVerified, Boolean.TRUE)) {
                str = "certified";
            } else {
                str = "uncertified";
            }
            c0107UserInfoModel.realNameAuthenticationStatus = str;
            return (NetResult) zip.getP2();
        }
        return new NetResult(null, ((NetResult) zip.getP1()).headers, new ErrorInfo(((NetResult) zip.getP1()).errInfo.errCode, "check user verified not exist data"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi4 multi = (MultiResult.Multi4) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        List<PkgFileData> list = (List) multi.getP1();
        List<PkgFileData> list2 = (List) multi.getP2();
        List<PkgFileData> list3 = (List) multi.getP3();
        List<PkgFileData> list4 = (List) multi.LJ;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (PkgFileData pkgFileData : list2) {
            if (!hashSet.contains(pkgFileData.LIZIZ)) {
                arrayList.add(pkgFileData);
                hashSet.add(pkgFileData.LIZIZ);
            }
        }
        for (PkgFileData pkgFileData2 : list3) {
            if (!hashSet.contains(pkgFileData2.LIZIZ)) {
                arrayList.add(pkgFileData2);
                hashSet.add(pkgFileData2.LIZIZ);
            }
        }
        for (PkgFileData pkgFileData3 : list4) {
            if (!hashSet.contains(pkgFileData3.LIZIZ)) {
                arrayList.add(pkgFileData3);
                hashSet.add(pkgFileData3.LIZIZ);
            }
        }
        for (PkgFileData pkgFileData4 : list) {
            if (!hashSet.contains(pkgFileData4.LIZIZ)) {
                arrayList.add(pkgFileData4);
                hashSet.add(pkgFileData4.LIZIZ);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS424S0000000_11 aFLambdaS424S0000000_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        for (Object obj3 : it) {
            if (obj3 != null) {
                return obj3;
            }
        }
        NormalGameRuntimeCache normalGameRuntimeCache = NormalGameRuntimeCache.LIZ;
        Object obj4 = map.get("_page_path_");
        Intrinsics.checkNotNull(obj4);
        String pagePath = (String) obj4;
        Object obj5 = map.get("_file_dao_");
        Intrinsics.checkNotNull(obj5);
        MiniAppFileDao fileDao = (MiniAppFileDao) obj5;
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        SchemaInfo schemaInfo = fileDao.schema;
        if (schemaInfo != null && InteractionSdkKt.openGameUseInteractionSdk(schemaInfo)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadAppJsc (return: isInteractionGame) pagePath=");
            sb.append(pagePath);
            BdpLogger.e("NormalGameRuntimeCache", StringBuilderCache.release(sb));
        } else if (fileDao.metaInfo.isScGame && ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).isNativeGame(fileDao.metaInfo)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadAppJsc (return: isScGame) pagePath=");
            sb2.append(pagePath);
            sb2.append(", mixType=");
            sb2.append(fileDao.metaInfo.mixType);
            BdpLogger.e("NormalGameRuntimeCache", StringBuilderCache.release(sb2));
        } else if (NormalGameRuntimeCache.LJ.get()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#preloadAppJsc (return: hasTakeRuntime) pagePath=");
            sb3.append(pagePath);
            BdpLogger.e("NormalGameRuntimeCache", StringBuilderCache.release(sb3));
        } else if (GameRuntimeCache.LIZ() <= 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("#preloadAppJsc (return: setting) disallowPreloadAppJsCount pagePath=");
            sb4.append(pagePath);
            BdpLogger.e("NormalGameRuntimeCache", StringBuilderCache.release(sb4));
        } else if (!NormalGameRuntimeCache.LJFF) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("#preloadAppJsc (return: not support predefine) appId=");
            sb5.append(fileDao.metaInfo.appId);
            BdpLogger.e("NormalGameRuntimeCache", StringBuilderCache.release(sb5));
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("mgl--- #preloadAppJsc (start) appId=");
            sb6.append(fileDao.metaInfo.appId);
            BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb6));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnIO();
            Chain map2 = chainCreate.map(new ALambdaS587S0200000_11(fileDao, (MiniAppFileDao) linkedHashMap, (LinkedHashMap<String, ArrayList<Pair<String, byte[]>>>) 175)).map(new ALambdaS587S0200000_11(fileDao, (MiniAppFileDao) linkedHashMap2, (LinkedHashMap<String, ArrayList<Pair<String, byte[]>>>) 176));
            Object obj6 = NormalGameRuntimeCache.LJII;
            map2.lock(obj6);
            Chain map3 = map2.map(new ALambdaS948S0100000_11(fileDao, 419)).nullJoin((NormalGameRuntimeCache$preloadAppJsc$4) new Function2<Flow, TMGRuntime, Chain<TMGRuntime>>() { // from class: com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache$preloadAppJsc$4
                /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ com.bytedance.bdp.appbase.chain.Chain<com.minigame.merge.miniapp.jsbridge.TMGRuntime> invoke(com.bytedance.bdp.appbase.chain.Flow r6, com.minigame.merge.miniapp.jsbridge.TMGRuntime r7) {
                    /*
                        r5 = this;
                        com.bytedance.bdp.appbase.chain.Flow r6 = (com.bytedance.bdp.appbase.chain.Flow) r6
                        com.minigame.merge.miniapp.jsbridge.TMGRuntime r7 = (com.minigame.merge.miniapp.jsbridge.TMGRuntime) r7
                        java.lang.String r0 = "$this$nullJoin"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        int r1 = com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZJ()
                        java.util.LinkedHashMap<java.lang.String, com.minigame.merge.miniapp.jsbridge.TMGRuntime> r4 = com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache.LJIIIIZZ
                        monitor-enter(r4)
                        int r0 = com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZ()     // Catch: java.lang.Throwable -> L62
                        r2 = 0
                        if (r1 < r0) goto L36
                        java.util.Set r0 = r4.entrySet()     // Catch: java.lang.Throwable -> L62
                        java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L62
                        boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L62
                        if (r0 == 0) goto L36
                        java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L62
                        java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L62
                        java.lang.Object r0 = r0.getKey()     // Catch: java.lang.Throwable -> L62
                        java.lang.Object r3 = r4.remove(r0)     // Catch: java.lang.Throwable -> L62
                        com.minigame.merge.miniapp.jsbridge.TMGRuntime r3 = (com.minigame.merge.miniapp.jsbridge.TMGRuntime) r3     // Catch: java.lang.Throwable -> L62
                        goto L37
                    L36:
                        r3 = r2
                    L37:
                        monitor-exit(r4)
                        if (r3 != 0) goto L4e
                        int r1 = com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZJ()
                        int r0 = com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZ()
                        if (r1 < r0) goto L48
                        r0 = 1
                        com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZLLL(r0)
                    L48:
                        com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache r0 = com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache.LIZ
                        com.minigame.merge.miniapp.jsbridge.TMGRuntime r3 = r0.LIZIZ(r2)
                    L4e:
                        java.lang.String r1 = "__tt_reset_define__"
                        X.0IWR r0 = new com.he.jsbinding.JsEngine.ScopeCallback() { // from class: X.0IWR
                            static {
                                /*
                                    X.0IWR r0 = new X.0IWR
                                    r0.<init>()
                                    
                                    // error: 0x0005: SPUT (r0 I:X.0IWR) X.0IWR.LIZ X.0IWR
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0IWR.<clinit>():void");
                            }

                            {
                                /*
                                    r0 = this;
                                    r0.<init>()
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0IWR.<init>():void");
                            }

                            @Override // com.he.jsbinding.JsEngine.ScopeCallback
                            public final void run(com.he.jsbinding.JsScopedContext r4) {
                                /*
                                    r3 = this;
                                    java.lang.String r0 = "if(typeof __tt_reset_define__ == 'function'){__tt_reset_define__();}"
                                    r1 = 0
                                    r4.eval(r0, r1)
                                    boolean r0 = r4.popBoolean()
                                    com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache.LJFF = r0
                                    java.lang.String r0 = "typeof __tt_define_file_data__ == 'function'"
                                    r4.eval(r0, r1)
                                    boolean r0 = r4.popBoolean()
                                    com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache.LJI = r0
                                    r0 = 1
                                    java.lang.Object[] r2 = new java.lang.Object[r0]
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "canSupportMixUnityPredefine = "
                                    r1.append(r0)
                                    boolean r0 = com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache.LJFF
                                    r1.append(r0)
                                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    r0 = 0
                                    r2[r0] = r1
                                    java.lang.String r0 = "NormalGameRuntimeCache"
                                    com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0IWR.run(com.he.jsbinding.JsScopedContext):void");
                            }
                        }
                        com.bytedance.bdp.appbase.chain.Chain r2 = r3.exeInJsc(r1, r0)
                        kotlin.jvm.internal.ALambdaS948S0100000_11 r1 = new kotlin.jvm.internal.ALambdaS948S0100000_11
                        r0 = 420(0x1a4, float:5.89E-43)
                        r1.<init>(r3, r0)
                        com.bytedance.bdp.appbase.chain.Chain r0 = r2.map(r1)
                        return r0
                    L62:
                        r0 = move-exception
                        monitor-exit(r4)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache$preloadAppJsc$4.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }).map(new ALambdaS948S0100000_11(fileDao, 421));
            map3.unlock(obj6);
            map3.join(new ALambdaS587S0200000_11(linkedHashMap, (LinkedHashMap<String, ArrayList<Pair<String, byte[]>>>) linkedHashMap2, (LinkedHashMap<String, ArrayList<Pair<String, byte[]>>>) 179)).certain(AFLambdaS473S0000000_11.get$arr$(14)).start();
        }
        return Unit.INSTANCE;
    }
}
