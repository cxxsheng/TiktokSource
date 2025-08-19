package kotlin.jvm.internal;

import X.C04YG;
import X.C0BZ7;
import X.C0CIC;
import X.C0PNI;
import X.C0PON;
import X.C0PPM;
import X.C0PSE;
import X.C0PWP;
import X.C0PXT;
import X.C0PXU;
import X.C0PZH;
import X.C0Q6W;
import X.C0ZL5;
import X.C1435400nLb;
import X.C1621630sBy;
import X.C1646440spz;
import X.C1791230wbW;
import X.C1822560xQ3;
import X.C183P;
import X.C1887107Ko;
import X.C268680AYd;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C269780Aaz;
import X.C269880Ab9;
import X.C289910BHu;
import X.C302980BnR;
import X.C307620Buv;
import X.C307960BvT;
import X.C307980BvV;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C311230C1u;
import X.C313830CBu;
import X.C635270Op8;
import X.C637820OtF;
import X.C638690Oue;
import X.C638760Oul;
import X.C638980Ov7;
import X.C639440Ovr;
import X.C648120PNn;
import X.C648350POk;
import X.C650040PUx;
import X.C650330PWa;
import X.C651400Pa3;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653580PdZ;
import X.C654390Pes;
import X.C654870Pfe;
import X.C655670Pgw;
import X.C655690Pgy;
import X.C655860PhF;
import X.C659660PnN;
import X.C668970Q5s;
import X.C669040Q5z;
import X.C669280Q6x;
import X.C671610QFw;
import X.C849740XEz;
import X.C918510Ztu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1433370nIK;
import X.InterfaceC1702406ep;
import X.InterfaceC1871350ygk;
import X.InterfaceC20298514Nw;
import X.InterfaceC269540Aab;
import X.InterfaceC309820ByT;
import X.InterfaceC637760Ot9;
import X.InterfaceC638660Oub;
import X.InterfaceC639450Ovs;
import X.InterfaceC912680ZkV;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.live.ai.impl.services.scheduling.AnchorAiService;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.broadcast.link.effect.DigitAvatarEffectHelper;
import com.bytedance.android.live.broadcast.link.effect.DigitAvatarEffectHostLiveService;
import com.bytedance.android.live.broadcast.link.effect.LinkComposerHandler;
import com.bytedance.android.live.broadcast.link.effect.LinkEffectHostLiveService;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.stream.capture.effect.StickerEffectHandler;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.broadcastgame.api.xplay.basic.IMiddlewareXplayBasicGlobalService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.live.ktv.common.model.bean.SwitchStatus;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.speech.LyricsRecognizer;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.pushstream.PushStreamService;
import com.bytedance.android.live.soloktv.SoloKtvService;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.tuningpanel.manager.SoloKtvTuningDataContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import com.bytedance.android.livesdk.config.LIVE_EFFECT_NEW_ENGINE_CONFIG;
import com.bytedance.android.livesdk.config.LiveLinkMicUpdateLiveCoreParamsConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvService;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.live.livelink.kmp.impl.base.thread.TaskExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ecom.pigeon.base.core.ReadTimeService4BcConvImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget$mSmoothBackDataContextPre$2$1;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public class AFLambdaS312S0000000_15 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(234);
    public final int $t;

    public static AFLambdaS312S0000000_15 get$arr$(int i) {
        AFLambdaS312S0000000_15 aFLambdaS312S0000000_15 = (AFLambdaS312S0000000_15) arr$.get(i);
        if (aFLambdaS312S0000000_15 != null) {
            return aFLambdaS312S0000000_15;
        }
        arr$.compareAndSet(i, null, new AFLambdaS312S0000000_15(i));
        return (AFLambdaS312S0000000_15) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new IVideoEffectProcessor.ExpressionDetectListener() { // from class: X.0OuI
            @Override // com.ss.avframework.effect.IVideoEffectProcessor.ExpressionDetectListener
            public final void onExpressionDetectResultCallback(IVideoEffectProcessor.ExpressionBundle[] expressionBundleArr) {
                MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0OuK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return "{\"Common\":{\"sessionID\":\"037-20250221111804BCE29FDC9BC2A7462030\",\"enableProtocolDegrade\":true},\"PushStall\":{\"video_threshold\":200,\"audio_threshold\":200},\"node_opt\":{\"preparedIp\":true,\"strategyNodeOpt\":true},\"psnr_statistics\":{\"psnr_period_seconds\":0,\"psnr_use_bytevc0\":true,\"psnr_use_bytevc1\":true,\"report_list\":true,\"enable\":true,\"psnr_calc_frames\":2,\"psnr_period_gops\":2},\"rtmp_cache_cfg\":{\"video_send_stall_threshold\":200,\"enable_report_stall_log\":0,\"max_interleave_delta\":1000000,\"enable_refactor_report_net_info\":1,\"enable_report_bw_time\":1,\"android_net_info_opt\":1,\"audio_send_stall_threshold\":200},\"adm_enable_ns\":0,\"CaptureBase\":{\"videoCapture\":{\"videoCaptureMinFps\":7,\"useCamera2API\":true,\"camera_retry_start_preview_cnt\":10,\"using_self_define_timestamp\":true,\"camera_open_retry_cnt\":30,\"try_delive_frame_with_time\":true,\"videoCaptureFps\":18,\"enableCameraStabilization\":false,\"enableFallback\":true,\"resetFpsRange\":true,\"is_camera_open_close_sync\":true},\"audioCapture\":{\"audioCaptureSampleOnVoIP\":44100,\"audioCaptureDevice\":5,\"audioCaptureSample\":44100}},\"Interact\":{\"interactUsingRtcClientMix\":true,\"interactServerMixUsingBFrame\":0},\"PushBase\":{\"rtsConfig\":\"{\\\"rtm_rc\\\":true,\\\"enable_rtp_dts_extension\\\": false,\\\"avts_check_enable\\\":false,\\\"dynamic_min_bwe\\\":true,\\\"enable_br_smooth\\\":true,\\\"enable_max_br_inc\\\":false,\\\"ptsdts_check\\\":true,\\\"sig_query\\\":\\\"tcc=true&fir=0&ntp_enable=false\\\",\\\"sig_timeout_ms\\\":10000,\\\"realx_cfg\\\":{\\\"client_network\\\":{\\\"bandwidth_estimation\\\":{\\\"public_params\\\":{\\\"policy\\\":\\\"activeprober\\\"},\\\"rtm\\\":{\\\"enable_rtm_push_cc_opt\\\":true,\\\"enable_dec_smoothing\\\":true}},\\\"network_statistics \\\":{\\\"overuse_thresh_time_ms\\\":100},\\\"pacer\\\":{\\\"public_params\\\":{\\\"oversend_factor\\\":2.5}},\\\"bwa\\\":{\\\"video\\\":{\\\"enable_rtx_limit\\\":true}}}}}\",\"siti_config\":{\"using_gpu\":true,\"extract_duration\":6,\"frames_counts_calc_siti\":12,\"period_ms\":10000,\"drop_encode_fps\":true,\"thread_count\":1},\"fps\":18,\"defaultBitrate\":1200000,\"markLayerBFrame\":true,\"getLiveStreamInfoSyncGetMicDB\":false,\"audioBitrate\":128000,\"roi\":{\"roi_stretch\":true,\"bytevc1\":{\"roi_qp\":6,\"roi_bitrate_ratio\":0.9,\"roi_on\":1}},\"needVideoSinkRenderable\":false,\"enableBFrame\":false,\"maxBitrate\":1805000,\"adm_sub_type\":1,\"enable_siti\":true,\"bFrameBitrateRatio\":1,\"vCodec\":\"bytevc1\",\"enableMaxTimePeriodGopSec\":3.5,\"video_adapter_enable_smooth\":true,\"videoEncoderStrategy\":{\"bytevc1\":{\"bFrameBitrateRatio\":0.82}},\"width\":720,\"interact_fallback_fps\":true,\"fallback_fps_map\":{\"360P\":15,\"540P\":15,\"720P\":15,\"1080P\":20},\"pauseFps\":5,\"videoDenoise\":{\"maxWidth\":1088,\"inplaceProcess2D\":false,\"maxHeight\":1920,\"bitrateRatios\":{\"ge1080p\":0.85,\"lt1080p\":0.89},\"strongISO\":1500,\"algorithmType\":5,\"useFps16\":true,\"poolSize\":3,\"programCache\":\"bmf_denoise\",\"windowType\":1,\"backend\":3,\"reservedParam\":1,\"weakISO\":75,\"abStrategyV2\":2,\"mediumISO\":800,\"useFp16\":true},\"networkDetect\":{\"detect_interval\":3000,\"enable_ping_target\":true,\"qIdV2\":{\"android_network_detect\":true},\"max_detect_interval\":10000,\"probe_timeout_ms\":500,\"probes_per_hop\":10,\"min_detect_interval\":5000,\"ping_probe_count\":20,\"max_ttl\":20,\"enable_network_detect\":true,\"first_ttl\":1},\"audioVariableBitrateMode\":2,\"qIdV2\":{\"androidMiddleFpsV2\":true,\"useMediaCodecVCPlugin\":true,\"android_rtm_cc_3260_v1\":true,\"AECOpt\":true,\"android_cae_increase_bitrate_v1\":true,\"psnrBasedRcPowerOptRadicalGroup\":true,\"denoise_v4dot1\":true,\"jniOpt\":true,\"android_rtm_rc\":true,\"android_trace_route\":true,\"useByteVC1Plugin\":true,\"denoiseV2_highDenoise_1_0703\":true,\"ByteAudioPlugin\":true,\"ExternalEffect\":true},\"rate_control_config\":{\"rc_version\":1,\"rc_bitrate_enable_psnr\":1,\"rc_bitrate_adjust_frequency\":-1,\"rc_bitrate_entrance\":1,\"rc_bitrate_strategy_version\":1},\"adm_enable_aux_stream_report\":false,\"interactRenderSinkSkipJni\":true,\"live_gl_version\":3,\"forceUseRealGlVersion\":true,\"audioRenderSinkStartOpt\":true,\"siti_strategy_ver\":3,\"useHardware\":true,\"delayEnableAec\":true,\"enableGlFenceAfterEffect\":true,\"isEnableLocalTransfer\":true,\"TPThreadAliveTimeMs\":60000,\"enableCalculateAudioLoudness\":true,\"rtcRoi\":true,\"gopSec\":2,\"timestampSynMode\":1,\"enable_push_stall_statistics\":true,\"adm_server_cfg\":{\"engine_BAC\":{\"aec\":{\"hw\":true,\"aec_headsetusb_channel_mode\":4,\"aec_headset_channel_mode\":2,\"type\":2,\"headsetusb_level\":0,\"aec_channel_mode\":5,\"sw\":true,\"delay_mode\":1,\"level\":2,\"headset_level\":1},\"ear_monitor\":{\"low_latency_policy\":1},\"sl_preset\":true,\"agc\":{\"digital_gain\":12,\"headsetusb_level\":0,\"headsetusb_digital_gain\":12,\"dagc_target\":-17,\"headset_target_dbov\":18,\"sw\":true,\"mode\":3,\"headset_digital_gain\":12,\"target_dbov\":18,\"use_vad\":true,\"headset_level\":4,\"headsetusb_target_dbov\":18,\"level\":4},\"ans\":{\"sw\":true,\"type\":2,\"headsetusb_level\":0,\"headset_level\":0,\"hw\":true,\"level\":1},\"adm\":{\"play\":{\"chn\":2,\"sr\":48000},\"record\":{\"sr\":48000,\"chn\":2}},\"version\":\"live_android_audio_powersaving_421\",\"loudnorm\":{\"enable\":true,\"vocal_noise_level\":-35,\"vocal_max_gain\":30,\"aux_max_gain\":20,\"aux_min_gain\":-10,\"vocal_gain_increase\":4,\"vocal_target_loudness\":-14,\"aux_target_loudness\":-18,\"enable_vocal_loudnorm\":false,\"vocal_window_duration\":15,\"enable_aux_loudnorm\":true},\"oner_enable_bac\":true,\"headset_hq\":true,\"config_level\":1,\"vad\":{\"level\":1,\"enable\":true}},\"engine_ADM_ability_config\":{\"low_latency\":{\"headset\":{\"audio_layer\":6,\"perf_mode_record\":1},\"defaults\":{\"audio_layer\":6}},\"stable\":{\"perf_mode_record\":2,\"audio_layer\":6}}},\"video_adapter_disable_drop_frame\":true,\"height\":1280,\"addCropSeiInfo\":false,\"useByteVC0\":true,\"adm_support_hardware_ear_monitor\":1,\"enable_video_adaptor\":0,\"videoProfile\":\"high\",\"TPUsingNativeThread\":false,\"bitrateRatio\":0,\"byteVC1MosaicIssueOptimizeLevel\":5,\"YuvConverterUseBufferCnt\":5,\"enc_strategy_config\":{\"strategy_adjust_mode\":1,\"bitrate_ratios\":\"0.65|0.75|1.08|1.29|0.646|0.742|1.03|1.24|0.64|0.72|1.03|1.22|0.62|0.715|1.03|1.29\",\"category_params\":\"0.06|0.12|0.16|0.06|0.12|0.16|0.06|0.12|0.16|0.06|0.12|0.16\",\"fps_ratios\":\"0.75|0.8|0.9|1|0.9|0.9|1|1|0.9|1|1|1|1|1|1|1,15\",\"qulity_mode\":1},\"audioVariableBitrateSwitch\":true,\"mixOnClient\":{\"agora\":{\"pk\":100,\"fm\":100,\"normal\":100,\"video_talk\":100,\"share_video\":100},\"byte\":{\"video_talk\":100,\"share_video_pri\":100,\"multi_anchor\":100,\"video_talk_camera\":100,\"normal\":100,\"share_video\":100,\"fm\":100,\"pk\":100,\"equal_talk_room\":100,\"ktv\":100},\"enable\":true},\"adm_hardware_audio_effect_table\":{\"KTV\":{\"eq\":2,\"effect\":3},\"POP\":{\"effect\":3,\"eq\":3},\"录音棚\":{\"effect\":2,\"eq\":2},\"老唱片\":{\"eq\":3,\"effect\":1},\"摇滚\":{\"effect\":1,\"eq\":2},\"蹦迪\":{\"eq\":3,\"effect\":2},\"原声\":{\"effect\":1,\"eq\":1},\"大自然\":{\"eq\":3,\"effect\":2},\"演唱会\":{\"eq\":2,\"effect\":4},\"默认\":{\"effect\":1,\"eq\":1},\"和声\":{\"effect\":2,\"eq\":3},\"爵士\":{\"effect\":1,\"eq\":2},\"蓝调\":{\"eq\":2,\"effect\":1},\"电子\":{\"effect\":1,\"eq\":2},\"黑胶\":{\"eq\":3,\"effect\":2}},\"aCodec\":\"fdk-aac-plugin\",\"SamiDiagnosisInVpaas\":{\"SamiDiagnosisModelPath\":\"/sdcard/audio_metrics_v1.3.model\",\"SamiDiagnosisParameters\":{\"duration\":10,\"clipping\":true,\"sample_rate\":44100,\"rms_stats\":true,\"online\":true,\"loudness\":true,\"num_channel\":2,\"cutoff_freq\":true,\"phase_check\":true},\"SamiDiagnosisSwitch\":{\"enable_loudness_report\":true,\"enable_score_report\":true,\"enable_rms_stats_report\":true,\"diagnosis_process_duration\":10,\"diagnosis_process_start_time\":5,\"enable_cutoff_frequency_report\":true,\"diagnosis_process_interval\":120,\"diagnosis_process_max_count\":-1,\"enable_force_mono_process\":true},\"SamiDiagnosisSwitchSampleFreq\":10,\"SamiDiagnosisThresholds\":{\"rms_normed_std_left\":-19.5,\"enable_silence\":true,\"cutoff_frequency_left_conf\":0.6,\"enable_clipping\":true,\"enable_fake_stereo\":false,\"band_std_left\":5,\"enable_out_src_metrics\":true,\"dc_offset_right\":0.03,\"bg_noise_lte_snr\":10,\"peak_rate_left\":0.05,\"pure_silence_lt_integrated_loudness\":-200,\"enable_calc_badrate\":true,\"enable_noise\":true,\"enable_too_loud\":true,\"cutoff_frequency_left\":7000,\"silence_rms_stats_lt_peak\":-50,\"rms_peak\":3,\"cutoff_frequency_right_conf\":0.6,\"enable_peak_gt3\":true,\"rms_left_upper\":-5,\"enable_dynamic_range\":true,\"enable_dc_offset\":true,\"rms_downmix_diff_high\":3,\"bg_noise_gt_noise\":-45,\"scope_re_statistic_cnt\":10,\"rms_diff\":0,\"cutoff_frequency_right\":7000,\"clipping_rate\":0.00005,\"rms_right_lower\":-50,\"rms_left_lower\":-50,\"enable_pure_silence\":true,\"rms_normed_std_right\":-19.5,\"peak_rate_right\":0.05,\"enable_phase\":true,\"enable_cutoff_frequency\":true,\"integrated_loudness\":-5,\"rms_downmix_diff_low\":0.001,\"enable_calc_score\":true,\"band_std_right\":5,\"rms_right_upper\":-5,\"enable_snr_lte0\":true,\"score_thresh\":{\"fake_stereo\":{\"smaller_is_better\":false,\"max\":0.001,\"min\":1E-8},\"total_rms\":{\"smaller_is_better\":true,\"max\":-3,\"min\":-5},\"silence\":{\"min\":-60,\"smaller_is_better\":false,\"max\":-50},\"cutoff_frequency\":{\"min\":10000,\"smaller_is_better\":false,\"max\":15000},\"snr\":{\"smaller_is_better\":false,\"max\":0.1,\"min\":0},\"dc_offset\":{\"smaller_is_better\":true,\"max\":0.1,\"min\":0.03},\"clipping_peak\":{\"smaller_is_better\":true,\"max\":0.1,\"min\":0.05},\"phase\":{\"smaller_is_better\":true,\"max\":5,\"min\":2},\"peak\":{\"max\":9,\"min\":3,\"smaller_is_better\":true},\"clipping\":{\"smaller_is_better\":true,\"max\":0.001,\"min\":0.00001},\"loudness\":{\"max\":-3,\"min\":-6,\"smaller_is_better\":true},\"dynamic_range\":{\"max\":-19.5,\"min\":-20,\"smaller_is_better\":false}},\"dc_offset_left\":0.03,\"snr_lte_0\":0},\"SamiEnableDiagnosis\":true},\"minBitrate\":800000,\"useByteVC1Plugin\":true,\"YuvConverterUseBufferPool\":true,\"seiNeedSource\":false,\"rtmpLockOpt\":true,\"qId\":\"live_core_android_audio_loudness\",\"EnableDropFrameWhenNoBuffer\":true,\"video_frame_elpse\":true,\"audioProfile\":\"AAC-LC\",\"enableCoreByteAudio\":true,\"frameRateMode\":1,\"enableOptimizeAudioInputStream\":true,\"yuvConverterCpuPerfOpt\":true,\"liveioSettings\":{\"rc_bwe_thresh_count\":1,\"smooth_window_size\":5,\"tls\":{\"new_sock\":true,\"disable_dns_parse_with_ip\":true},\"enable_bwe_smooth\":false,\"psnr_based_rc_params\":{\"frequency_gop\":5,\"pooling_method\":1,\"fast_recovery_threshold_dB\":5,\"peak_period_start\":1200,\"version\":0,\"peak_period_end\":1439,\"adjust_interval_ms\":500,\"step_kbps\":100,\"adjust_lower_bound_ratios\":\"0.6,0.6,0.6,0.6,0.6\",\"target_dBs\":\"40,34,40,34,40\",\"steady_time_window_ms\":10000,\"recovery_step\":1,\"abs_error_psnr_dB\":\"2,2,2,2,2\",\"steady_threshold_factor\":0.9,\"first_order_alpha\":0.8},\"net_log_interval\":1000,\"max_buffer_based_ratio\":1,\"exit_enc_bitrate_ratio\":1.2,\"enable_audio_br_alloc\":true,\"exit_real_bitrate_ratio\":0.8,\"buffer_time_lower_thresh\":1000,\"enable_tcp_rc_smooth\":true,\"enable_hybrid_rate_control\":true,\"tcp\":{\"disable_dns_parse_with_ip\":true,\"new_sock\":true},\"buffer_based_rc_frequency_ms\":2000,\"tcp_rc_opt\":true,\"byte_rtmp\":true,\"buffer_based_hold_thresh_ms\":100,\"psnr_based_rc_params_valley\":{\"pooling_method\":1,\"peak_period_end\":1439,\"recovery_step\":1,\"version\":0,\"abs_error_psnr_dB\":\"2,2,2,2,2\",\"step_kbps\":100,\"frequency_gop\":5,\"steady_threshold_factor\":0.9,\"first_order_alpha\":0.8,\"target_dBs\":\"36,36,36,36,36\",\"adjust_interval_ms\":500,\"steady_time_window_ms\":10000,\"adjust_lower_bound_ratios\":\"0.6,0.6,0.6,0.6,0.6\",\"fast_recovery_threshold_dB\":5,\"peak_period_start\":1200},\"liveio_rc\":true,\"should_drop_frame_thresh_count\":5,\"single_thread_rtmp\":true,\"enable_psnr_based_rc_valley\":false,\"buffer_time_upper_thresh\":3000,\"enable_psnr_based_rc\":true,\"min_buffer_based_ratio\":0.5},\"redundantCallbackOpt\":true,\"previewRenderSinkSkipJni\":true,\"TPEnableThreadPoolMode\":true,\"adm_type\":1,\"useMediaCodecVCPlugin\":true,\"TPCheckLeakWhenRef0\":true},\"RtcBase\":{\"ByteRtcExtInfo\":{\"defaultSignalingServerFirst\":1},\"RtcMixBase\":{\"bitrate\":1200000},\"RtcBase\":{\"width\":360,\"height\":640,\"fps\":15,\"bitrate\":800000}},\"Switch\":{\"rtmNetBadInterval\":0,\"PKChangeResolution\":true,\"enableNewLiveCore\":true,\"rtmNetReport\":true,\"rtmNetPoorInterval\":0,\"use_internal_app_log\":true,\"syncBooleanOptimize\":true,\"fixPsnrSizeMismatchCrash\":true,\"rtmSendPacketProtect\":1}}";
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new IVideoEffectProcessor.ExpressionDetectListener() { // from class: X.0OuJ
            @Override // com.ss.avframework.effect.IVideoEffectProcessor.ExpressionDetectListener
            public final void onExpressionDetectResultCallback(IVideoEffectProcessor.ExpressionBundle[] expressionBundleArr) {
                MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0OuL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS312S0000000_15(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C0PON();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new LinkEffectHostLiveService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655690Pgy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655690Pgy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new LinkComposerHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return C668970Q5s.LJJJZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new HostAppMonitorService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C0PZH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C0PPM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new KtvContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ViewModelStore();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655690Pgy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655690Pgy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655690Pgy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655690Pgy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return C309490Bxw.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655690Pgy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return KSongTuningPanelHelperKt.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new InterfaceC637760Ot9() { // from class: X.0Ou4
            public C0QCN LIZ;

            @Override // X.InterfaceC637760Ot9
            public final void LLIILII() {
                C0QCN c0qcn = this.LIZ;
                if (c0qcn != null) {
                    c0qcn.LLIILII();
                }
            }

            {
                BroadcastService.Companion.getClass();
                this.LIZ = ((C1454900nr3) BroadcastService.diComponent).LJIIJ.get();
            }

            @Override // X.InterfaceC637760Ot9
            public final void LIZ(C637880OtL effectCapture) {
                Intrinsics.checkNotNullParameter(effectCapture, "effectCapture");
                C0QCN c0qcn = this.LIZ;
                if (c0qcn != null) {
                    c0qcn.LLILII(effectCapture);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return KSongTuningPanelHelperKt.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C654390Pes();
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655860PhF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("LIVE_BROADCAST_SDK_PARAMS_BY_UID", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C0PXT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return KSongTuningPanelHelperKt.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C0PXU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C0PZH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C0PZH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C648350POk();
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C648350POk();
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ViewModelStore();
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new LyricsRecognizer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new InterfaceC20298514Nw() { // from class: X.14QQ
            @Override // X.InterfaceC20298514Nw
            public final void LIZIZ(ECLivePerformanceMonitor eCLivePerformanceMonitor) {
                if (eCLivePerformanceMonitor != null) {
                    eCLivePerformanceMonitor.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", "request_end");
                }
            }

            @Override // X.InterfaceC20298514Nw
            public final void LJ(ECLivePerformanceMonitor eCLivePerformanceMonitor) {
                if (eCLivePerformanceMonitor != null) {
                    eCLivePerformanceMonitor.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", "request_start");
                }
            }

            @Override // X.InterfaceC20298514Nw
            public final void LIZJ(ECLivePerformanceMonitor eCLivePerformanceMonitor, boolean z) {
                String str;
                if (eCLivePerformanceMonitor != null) {
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eCLivePerformanceMonitor.LIZ("ec_perf_duration_shopping_related_card", "is_preload_same_activity", str);
                }
            }

            @Override // X.InterfaceC20298514Nw
            public final void LIZLLL(ECLivePerformanceMonitor eCLivePerformanceMonitor, boolean z) {
                String str;
                if (eCLivePerformanceMonitor != null) {
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eCLivePerformanceMonitor.LIZ("ec_perf_duration_shopping_related_card", "is_preload_ready", str);
                }
            }

            @Override // X.InterfaceC20298514Nw
            public final void LIZ(ECLivePerformanceMonitor eCLivePerformanceMonitor, Long l, Long l2) {
                if (eCLivePerformanceMonitor != null && l != null) {
                    l.longValue();
                    if (l2 != null) {
                        l2.longValue();
                        eCLivePerformanceMonitor.LJIJ(l, "ec_perf_duration_shopping_related_card", "request_start");
                        eCLivePerformanceMonitor.LJIJ(l2, "ec_perf_duration_shopping_related_card", "request_end");
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new PushStreamService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new KtvService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SoloKtvService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new InterfaceC1871350ygk() { // from class: X.0OvK
            public final Map<String, List<InterfaceC639120OvL>> LIZ = new ConcurrentHashMap();
            public final Map<String, List<C639130OvM>> LIZIZ = new ConcurrentHashMap();

            @Override // X.InterfaceC1871350ygk
            public final void LIZLLL() {
                Iterator it = ((ConcurrentHashMap) this.LIZ).entrySet().iterator();
                while (it.hasNext()) {
                    ((List) ((Map.Entry) it.next()).getValue()).clear();
                }
                ((ConcurrentHashMap) this.LIZ).clear();
                Iterator it2 = ((ConcurrentHashMap) this.LIZIZ).entrySet().iterator();
                while (it2.hasNext()) {
                    ((List) ((Map.Entry) it2.next()).getValue()).clear();
                }
                ((ConcurrentHashMap) this.LIZIZ).clear();
            }

            @Override // X.InterfaceC1871350ygk
            public final void LIZJ(C639130OvM event) {
                Intrinsics.checkNotNullParameter(event, "event");
                List list = (List) ((ConcurrentHashMap) this.LIZ).get(event.LIZ);
                boolean z = false;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC639120OvL) it.next()).onEvent(event);
                        z = true;
                    }
                }
                if (event.LIZJ) {
                    if (event.LIZLLL && z) {
                        return;
                    }
                    List copyOnWriteArrayList = (List) ((ConcurrentHashMap) this.LIZIZ).get(event.LIZ);
                    if (copyOnWriteArrayList == null) {
                        copyOnWriteArrayList = new CopyOnWriteArrayList();
                        ((ConcurrentHashMap) this.LIZIZ).put(event.LIZ, copyOnWriteArrayList);
                    }
                    copyOnWriteArrayList.add(event);
                }
            }

            @Override // X.InterfaceC1871350ygk
            public final void LIZIZ(String eventName, InterfaceC639120OvL eventReceiver) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventReceiver, "eventReceiver");
                List list = (List) ((ConcurrentHashMap) this.LIZ).get(eventName);
                if (list != null) {
                    list.remove(eventReceiver);
                }
            }

            @Override // X.InterfaceC1871350ygk
            public final void LIZ(String eventName, InterfaceC639120OvL eventReceiver) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventReceiver, "eventReceiver");
                List list = (List) ((ConcurrentHashMap) this.LIZ).get(eventName);
                if (list != null && (!list.isEmpty())) {
                    if (!list.contains(eventReceiver)) {
                        list.add(eventReceiver);
                    }
                } else {
                    Map<String, List<InterfaceC639120OvL>> map = this.LIZ;
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(eventReceiver);
                    ((ConcurrentHashMap) map).put(eventName, copyOnWriteArrayList);
                }
                List<C639130OvM> list2 = (List) ((ConcurrentHashMap) this.LIZIZ).get(eventName);
                if (list2 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (C639130OvM c639130OvM : list2) {
                    eventReceiver.onEvent(c639130OvM);
                    if (c639130OvM.LIZLLL) {
                        arrayList.add(c639130OvM);
                    }
                }
                list2.removeAll(arrayList);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ThreadLocal();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ReadTimeService4BcConvImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return SecApiImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new StickerEffectHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new VideoPlayDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C637820OtF() { // from class: X.0OuF
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C654870Pfe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C655670Pgw(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new C849740XEz();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new DigitAvatarEffectHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new KtvMusicControlManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new DigitAvatarEffectHostLiveService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new LinkComposerHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086552);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086558);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return (String) C668970Q5s.LJJJI.getValue(null, C668970Q5s.LIZ[40]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        SoloKtvOrderSongDataContext.e.getClass();
        return SoloKtvOrderSongDataContext.Companion.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        SoloKtvOrderSongDataContext.e.getClass();
        return SoloKtvOrderSongDataContext.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        SoloKtvOrderSongDataContext.e.getClass();
        return SoloKtvOrderSongDataContext.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        SoloKtvOrderSongDataContext.e.getClass();
        return SoloKtvOrderSongDataContext.Companion.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        SoloKtvOrderSongDataContext.e.getClass();
        return SoloKtvOrderSongDataContext.Companion.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        SoloKtvOrderSongDataContext.e.getClass();
        return SoloKtvOrderSongDataContext.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        SoloKtvTuningDataContext soloKtvTuningDataContextLIZ = SoloKtvTuningDataContext.Companion.LIZ();
        if (soloKtvTuningDataContextLIZ != null) {
            return soloKtvTuningDataContextLIZ.b;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return (String) C668970Q5s.LJJJIL.getValue(null, C668970Q5s.LIZ[41]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(48));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Onx
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(C0ZL5.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Onh
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Opf
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Onn
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Oqa
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return C638980Ov7.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OnV
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OrS
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OqE
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OqU
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        KtvContext.L1.getClass();
        return C0PWP.LJI().d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        KtvContext.L1.getClass();
        return C0PWP.LJI().d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        KtvContext.L1.getClass();
        return C0PWP.LJI().d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        KtvContext.L1.getClass();
        return C0PWP.LJI().d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OqR
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Ola
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OmQ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OlD
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Oox
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Olh
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return (LiveLinkMicUpdateLiveCoreParamsConfig) C668970Q5s.LJIJ.getValue(null, C668970Q5s.LIZ[17]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return (C0BZ7) C668970Q5s.LJIIZILJ.getValue(null, C668970Q5s.LIZ[16]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OpV
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "onAppBackground, showFeedShareFloatWindow, animate finish", null, null, 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "onAppForeground, hide FeedShareFloatWindow, animate finish", null, null, 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        Scheduler schedulerSingle = Schedulers.single();
        Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
        return new TaskExecutor(schedulerSingle);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf(C671610QFw.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Opp
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OoU
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).sendGameCastStatusSEI(false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IBroadcastService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IBroadcastService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0Opj
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return C0CIC.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(KtvSettingHelper.LJIL().LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(KtvSettingHelper.LJIL().LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(KtvSettingHelper.LJIL().LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(C0Q6W.LJLJJI().LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(C668970Q5s.LJIJ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(175));
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(112));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.LINK).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(211));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(118));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return LIVE_EFFECT_NEW_ENGINE_CONFIG.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return new SSettingKey<Boolean>() { // from class: X.0OkX
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        String serverDeviceId = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId();
        serverDeviceId.toString();
        return serverDeviceId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C652710PcA.LJJJJJ("upload", null, 5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        Map<String, Function0<InterfaceC912680ZkV>> map = AnchorAiService.ServiceFactory.LIZ;
        C918510Ztu c918510Ztu = new C918510Ztu();
        new SSettingKey<C638760Oul>() { // from class: X.0Oum
            {
                new C638760Oul();
                new C638760Oul();
            }
        }.getValue().LIZ();
        return c918510Ztu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            return interfaceC1162704ZyAl1.getValue();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(SaveProgressFloatWindowManager.LJIIJ);
        return new SaveProgressFloatWindowManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            return interfaceC1162704ZyAl1.getValue();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            return interfaceC1162704ZyAl1.getValue();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            return interfaceC1162704ZyAl1.getValue();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            return interfaceC1162704ZyAl1.getValue();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            return interfaceC1162704ZyAl1.getValue();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJJJLI.getValue(null, C668970Q5s.LIZ[48])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return String.valueOf(C669280Q6x.LIZ.getValue().floatValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(((Boolean) C1646440spz.LJLIIL.getValue(null, C1646440spz.LIZ[77])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(((Boolean) C1646440spz.LJJLL.getValue(null, C1646440spz.LIZ[70])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJLLL.getValue(null, C668970Q5s.LIZ[91])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        PreviewDataContext.c.getClass();
        C639440Ovr c639440Ovr = (C639440Ovr) C302980BnR.LIZ(C639440Ovr.class);
        if (c639440Ovr == null) {
            return new C639440Ovr();
        }
        return c639440Ovr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC638660Oub.class);
        if (objLJFF != null) {
            return (InterfaceC638660Oub) objLJFF;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJIJJ.getValue(null, C668970Q5s.LIZ[19])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJIJI.getValue(null, C668970Q5s.LIZ[18])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        Object objLJFF = C183P.LJFF("data_user_close_live");
        if (!(objLJFF instanceof C659660PnN)) {
            objLJFF = null;
        }
        Object first = (C659660PnN) objLJFF;
        if (first == null) {
            first = C183P.LIZ(LivePlayerWidget$mSmoothBackDataContextPre$2$1.INSTANCE).getFirst();
        }
        return (C659660PnN) first;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        boolean zBooleanValue;
        Boolean bool;
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_real_time_chorus_enter_room_opt", Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        ALogger.d("CaptureAudioUploadController", "origin file update success");
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_STREAM_AUDIO_CAPTURE_LAST_TIME;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        ALogger.d("CaptureVideoUploadController", "effect file update success");
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_STREAM_VIDEO_CAPTURE_LAST_TIME;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        String value = new SSettingKey<String>() { // from class: X.0PiX
        }.getValue();
        if (value == null) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f119065);
        }
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C635270Op8 c635270Op8 = new SSettingKey<String>() { // from class: X.0Op8
        };
        if (!Intrinsics.areEqual(c635270Op8.getValue(), "")) {
            return c635270Op8.getValue();
        }
        return "sslocal://webcast_webview?type=fullscreen&status_bar_color=black&hide_nav_bar=1&hide_status_bar=1&status_bar_bg_color=%2300000000&web_bg_color=%23FFFFFFFF&height_percent=100&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Fh5%2Fdouyin_h5_vs%2Fppe_desire%2Ftemplate%2Fpages%2Fvs_desire_list_manage%2Findex.html";
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C0PNI xplayGlobalService;
        IMiddlewareXplayBasicGlobalService iMiddlewareXplayBasicGlobalService = (IMiddlewareXplayBasicGlobalService) ServiceManager.getService(IMiddlewareXplayBasicGlobalService.class);
        if (iMiddlewareXplayBasicGlobalService == null || (xplayGlobalService = iMiddlewareXplayBasicGlobalService.getXplayGlobalService()) == null) {
            C648120PNn c648120PNn = new C0PNI() { // from class: X.0PNn
                @Override // X.C0PNI
                public final void LIZ(boolean z) {
                }

                @Override // X.C0PNI
                public final void LIZIZ() {
                }

                @Override // X.C0PNI
                public final void LIZJ(C0PN6 extension) {
                    Intrinsics.checkNotNullParameter(extension, "extension");
                }

                @Override // X.C0PNI
                public final void LIZLLL(C1477710oRq newEnv, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(newEnv, "newEnv");
                }

                @Override // X.C0PNI
                public final void LJ(String stopReason) {
                    Intrinsics.checkNotNullParameter(stopReason, "stopReason");
                }

                @Override // X.C0PNI
                public final void LJFF(C0PN6 extension) {
                    Intrinsics.checkNotNullParameter(extension, "extension");
                }
            };
            ALogger.w("Xplay", "Xplay global service is not present; using dummy");
            return c648120PNn;
        }
        return xplayGlobalService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(((IMiddlewareInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).isPlayingGame());
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        InterfaceC1433370nIK interfaceC1433370nIKCreateStickerStatusReportUtil;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService == null || (interfaceC1433370nIKCreateStickerStatusReportUtil = iBroadcastService.createStickerStatusReportUtil()) == null) {
            return new C638690Oue();
        }
        return interfaceC1433370nIKCreateStickerStatusReportUtil;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf((KtvSettingHelper.LJIL().LJ() * 102400) / 5000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf((KtvSettingHelper.LJIL().LIZLLL() * 102400) / 5000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Integer.valueOf((KtvSettingHelper.LJIL().LIZLLL() * 102400) / 5000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        boolean zBooleanValue;
        Boolean bool;
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_real_time_chorus_enter_room_opt", Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        return Boolean.valueOf(((Boolean) C669040Q5z.LIZJ.getValue(null, C669040Q5z.LIZ[1])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ != null) {
            interfaceC309820ByTLIZ.y4(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            return iKtvService.ktvCurrentSingerOrderInfo();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ, "guest_seat_load", 0L, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        C307980BvV c307980BvV = C311230C1u.LIZ;
        boolean z = false;
        if (c307980BvV != null && c307980BvV.LIZJ()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$128(kotlin.jvm.internal.AFLambdaS312S0000000_15 r1) {
        /*
            X.0Oo9 r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Boolean>() { // from class: X.0Oo9
                static {
                    /*
                        X.0Oo9 r0 = new X.0Oo9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Oo9) X.0Oo9.LIZ X.0Oo9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C634660Oo9.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "schema进房请求流数据_v2"
                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                        java.lang.String r0 = "live_enable_schema_pre_reqeust_v2"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C634660Oo9.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L27
            com.bytedance.android.live.base.abtest.ClientABTestKey<java.lang.Boolean> r1 = com.bytedance.android.live.base.abtest.LiveClientABKeys.LIZIZ
            java.lang.String r0 = "LIVE_SCHEMA_ENTER_LIVE_OPT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = X.C0QEX.LIZ(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L27
            r0 = 0
        L22:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L27:
            r0 = 1
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS312S0000000_15.invoke$128(kotlin.jvm.internal.AFLambdaS312S0000000_15):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        C650040PUx c650040PUxLIZ;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl12;
        KtvPreviewSongsViewModel value2;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
        if (c650040PUxLIZ2 != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ2.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.dl1() && (c650040PUxLIZ = C269190Aa2.LIZ()) != null && (interfaceC1162704ZyDl12 = c650040PUxLIZ.dl1()) != null && (value2 = interfaceC1162704ZyDl12.getValue()) != null) {
            value2.fl1("onSinging", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (interfaceC1162204ZtAl1 = value.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (interfaceC1162204ZtAl1 = value.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        String path;
        Context contextLJI = C1621630sBy.LJI();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(contextLJI);
        if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath()) == null) && (path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(contextLJI).getPath()) == null) {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        return path;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        ArrayList arrayList = new ArrayList();
        String strLIZLLL = C1791230wbW.LIZLLL(Sp.LIZIZ(), "key_show_pause_tips_games");
        if (!TextUtils.isEmpty(strLIZLLL)) {
            arrayList.addAll(StringsKt__StringsKt.split$default((CharSequence) strLIZLLL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        String path;
        Context contextLJI = C1621630sBy.LJI();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(contextLJI);
        if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath()) == null) && (path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(contextLJI).getPath()) == null) {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        return path;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1621630sBy.LJI().getDir("live_capture_video", 0).getAbsolutePath());
        sb.append(File.separator);
        sb.append("effect_video.h264");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1621630sBy.LJI().getDir("live_capture_video", 0).getAbsolutePath());
        sb.append(File.separator);
        sb.append("origin_video.h264");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        String path;
        Context contextLJI = C1621630sBy.LJI();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(contextLJI);
        if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath()) == null) && (path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(contextLJI).getPath()) == null) {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        return path;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ = C309360Bxj.LJFF().LJIIJ();
        Object value = null;
        if (interfaceC1162704ZyLJIIJ != null) {
            value = interfaceC1162704ZyLJIIJ.getValue();
        }
        if ((value instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils = (MultiSceneEnterRoomStatisticsUtils) value) != null) {
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtils, "empty_seat_load", 0L, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$95(kotlin.jvm.internal.AFLambdaS312S0000000_15 r1) {
        /*
            X.0Ol9 r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Boolean>() { // from class: X.0Ol9
                static {
                    /*
                        X.0Ol9 r0 = new X.0Ol9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Ol9) X.0Ol9.LIZ X.0Ol9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C632800Ol9.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "播放器首帧SEI精准开关"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "player_first_sei_fix_accurate_close"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C632800Ol9.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L27
            com.bytedance.android.live.base.abtest.ClientABTestKey<java.lang.Boolean> r1 = com.bytedance.android.live.base.abtest.LiveClientABKeys.LIVE_REV_LINK_ENTER_OPT
            java.lang.String r0 = "LIVE_REV_LINK_ENTER_OPT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = X.C0QEX.LIZ(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L27
            r0 = 0
        L22:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L27:
            r0 = 1
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS312S0000000_15.invoke$95(kotlin.jvm.internal.AFLambdaS312S0000000_15):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        AudioDeviceModule adm;
        NextLiveData nextLiveData = new NextLiveData();
        Boolean boolValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
            boolValueOf = Boolean.valueOf(adm.isEnableExternalSoundCard());
        }
        nextLiveData.setValue(boolValueOf);
        return nextLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        InterfaceC269540Aab interfaceC269540AabLIZJ;
        InterfaceC1162704Zy<C269780Aaz> interfaceC1162704ZyCl1;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyCl1 = c650330PWaLIZ.cl1()) != null) {
            interfaceC1162704ZyCl1.setValue(new C269780Aaz(0, null, "click", null, null, null, null, null, 250));
        }
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL() && (interfaceC269540AabLIZJ = C269530Aaa.LIZJ()) != null) {
            interfaceC269540AabLIZJ.m5(1, ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId());
        }
        if (C0PSE.LIZ()) {
            KtvContext.L1.getClass();
            long j = 0;
            C0PWP.LJI().Bl1().LIZ(new C651400Pa3(j, j, ChallengeChangeType.SWITCH_TURN_OFF, SwitchStatus.CLOSE.getValue(), "ktv_component", null, 0, 480));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        Paint paint = new Paint(1);
        if (C269880Ab9.LIZ() == KtvMode.SOLO_KTV) {
            paint.setColor(C1621630sBy.LJ(R.color.__res_0x7f062296));
            paint.setStrokeWidth(C1621630sBy.LIZJ(4.0f));
        } else {
            paint.setColor(C1621630sBy.LJ(R.color.__res_0x7f06204a));
            paint.setStrokeWidth(C1621630sBy.LIZJ(3.0f));
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        Paint paint = new Paint(1);
        if (C269880Ab9.LIZ() == KtvMode.SOLO_KTV) {
            paint.setColor(C1621630sBy.LJ(R.color.__res_0x7f062296));
            paint.setStrokeWidth(C1621630sBy.LIZJ(4.0f));
        } else {
            paint.setColor(C1621630sBy.LJ(R.color.__res_0x7f06204a));
            paint.setStrokeWidth(C1621630sBy.LIZJ(3.0f));
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS312S0000000_15 aFLambdaS312S0000000_15) {
        int i = KtvOrderSongThemeManager.LIZ;
        Integer numValueOf = Integer.valueOf(KtvOrderSongThemeManager.LJIILJJIL);
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f086e29);
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(1, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"))), TuplesKt.to(7, Integer.valueOf(R.drawable.__res_0x7f0858fd)), TuplesKt.to(10, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1D1E28"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LIZ), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#898A8F"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LIZIZ), Integer.valueOf(R.drawable.__res_0x7f086290)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LIZLLL), Integer.valueOf(R.drawable.__res_0x7f0862a8)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LIZJ), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7C7D83"))), TuplesKt.to(2, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"))), TuplesKt.to(3, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#96989C"))), TuplesKt.to(4, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"))), TuplesKt.to(5, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#96989C"))), TuplesKt.to(6, Integer.valueOf(R.drawable.__res_0x7f084177)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJ), Integer.valueOf(R.drawable.__res_0x7f084176)), TuplesKt.to(8, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A5A5A5"))), TuplesKt.to(101, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#AEAEAE"))), TuplesKt.to(102, Integer.valueOf(R.drawable.__res_0x7f0862a0)), TuplesKt.to(103, Integer.valueOf(R.drawable.__res_0x7f086e2b)), TuplesKt.to(104, Integer.valueOf(R.drawable.__res_0x7f086dfd)), TuplesKt.to(105, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00B6F2"))), TuplesKt.to(106, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E2128"))), TuplesKt.to(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJFF), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#83848A"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJI), Integer.valueOf(R.drawable.__res_0x7f0862b7)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJII), Integer.valueOf(R.drawable.__res_0x7f086dc8)), TuplesKt.to(300, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIILLIIL), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1D1E28"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIILIIL), Integer.valueOf(R.drawable.__res_0x7f086df3)), TuplesKt.to(numValueOf, numValueOf2), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIILL), Integer.valueOf(R.drawable.__res_0x7f086dfc)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIFFI), Integer.valueOf(R.drawable.__res_0x7f086dfb)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIIIIZZ), Integer.valueOf(R.drawable.__res_0x7f086e25)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIIIZ), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#898A8F"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIIJ), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#898A8F"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIIJJI), numValueOf2), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIIL), Integer.valueOf(R.drawable.__res_0x7f086e23)), TuplesKt.to(250, Integer.valueOf(R.drawable.__res_0x7f086dd4)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIIZILJ), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#898A8F"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIJ), Integer.valueOf(R.drawable.__res_0x7f086e2f)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIJJLI), Integer.valueOf(R.drawable.__res_0x7f087161)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIL), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FC2C55"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJI), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#666666"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJ), Integer.valueOf(R.drawable.__res_0x7f0862bf)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIJI), Integer.valueOf(R.layout.__res_0x7f0d39eb)), TuplesKt.to(400, Integer.valueOf(R.layout.__res_0x7f0d39e9)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJII), Integer.valueOf(R.drawable.__res_0x7f08655f)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIII), Integer.valueOf(R.drawable.__res_0x7f086560)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIIJ), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DB3055"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIIJZLJL), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#67696F"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJIJJ), Integer.valueOf(R.drawable.__res_0x7f0869fa)), TuplesKt.to(106, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CE000000"))), TuplesKt.to(107, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7f000000"))), TuplesKt.to(108, Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f06226e))), TuplesKt.to(Integer.valueOf(LivePhotoEditExperiments.DEFAULT), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7f000000"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIIZI), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33161823"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIJ), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIJIIJI), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7f000000"))), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIJIIJIL), Integer.valueOf(R.drawable.__res_0x7f086db3)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIJIL), Integer.valueOf(R.drawable.__res_0x7f086db6)), TuplesKt.to(Integer.valueOf(KtvOrderSongThemeManager.LJJIIZ), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"))));
    }
}
