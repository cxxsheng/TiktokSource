package kotlin.jvm.internal;

import O.O;
import X.AbstractC1443570nYm;
import X.AbstractC19783912Ly;
import X.AbstractC638890Ouy;
import X.AbstractC653280Pd5;
import X.AbstractC656170Phk;
import X.AnonymousClass0680;
import X.C04DF;
import X.C0C5M;
import X.C0P2L;
import X.C0P9S;
import X.C0PDH;
import X.C0PN5;
import X.C0PSZ;
import X.C0PV9;
import X.C0PVI;
import X.C0PVJ;
import X.C0PVK;
import X.C0PVL;
import X.C0PWP;
import X.C0PX9;
import X.C0PYA;
import X.C0PYK;
import X.C0PYL;
import X.C0PZL;
import X.C0Q6W;
import X.C10795043y;
import X.C12M5;
import X.C1428350nAE;
import X.C1566205xx;
import X.C1579790r6U;
import X.C1621630sBy;
import X.C1EWE;
import X.C21223317um;
import X.C2359291HGy;
import X.C269880Ab9;
import X.C271010Acy;
import X.C307960BvT;
import X.C312290C5w;
import X.C636800Orb;
import X.C638810Ouq;
import X.C638820Our;
import X.C638830Ous;
import X.C638840Out;
import X.C638850Ouu;
import X.C638860Ouv;
import X.C638900Ouz;
import X.C639000Ov9;
import X.C642310P1e;
import X.C645250PCm;
import X.C645310PCs;
import X.C647790PMg;
import X.C647880PMp;
import X.C648110PNm;
import X.C648850PQi;
import X.C650170PVk;
import X.C650180PVl;
import X.C650190PVm;
import X.C651240PZn;
import X.C652210PbM;
import X.C652510Pbq;
import X.C652780PcH;
import X.C653190Pcw;
import X.C653220Pcz;
import X.C653240Pd1;
import X.C653430PdK;
import X.C653580PdZ;
import X.C655520Pgh;
import X.C655670Pgw;
import X.C656150Phi;
import X.C659610PnI;
import X.C659950Pnq;
import X.C660030Pny;
import X.C660160PoB;
import X.C661500PqL;
import X.C670990QDm;
import X.C671380QEz;
import X.C849740XEz;
import X.C936910aNa;
import X.C937400aON;
import X.C941030aUE;
import X.C944660aa5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1445140nbJ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC637770OtA;
import X.InterfaceC639050OvE;
import X.InterfaceC649350PSg;
import X.InterfaceC655010Pfs;
import X.InterfaceC668390Q3m;
import X.InterfaceC936960aNf;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkHybridCardReuseManager;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkRenderWidgetReuseManager;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.dress.config.IPropConfig;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.model.WiredHeadsetConnectState;
import com.bytedance.android.livesdk.chatroom.model.WirelessHeadsetState;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvComponentTopBarControlContainer;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.live.datacontext.ConstantMemberConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.bytertc.engine.data.ForwardStreamEventInfo;
import com.ss.bytertc.engine.data.ForwardStreamStateInfo;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AFLambdaS369S0000000_15 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(273);
    public final int $t;

    public static AFLambdaS369S0000000_15 get$arr$(int i) {
        AFLambdaS369S0000000_15 aFLambdaS369S0000000_15 = (AFLambdaS369S0000000_15) arr$.get(i);
        if (aFLambdaS369S0000000_15 != null) {
            return aFLambdaS369S0000000_15;
        }
        arr$.compareAndSet(i, null, new AFLambdaS369S0000000_15(i));
        return (AFLambdaS369S0000000_15) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS369S0000000_15(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message != null) {
            ALogger.e("AudioPlayBackManager", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("SoloKtvPreviewFragment", "update background error : gen cover bitmap error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("SoloKtvTimelineManager", "EXPORT gen cover error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("SoloKtvTimelineManager", "updateBackground gen bitmap error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("FpsDegradeHelper", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("FpsDegradeHelper", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("GuideHelper", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C636800Orb it = (C636800Orb) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("gameConfigFetch", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message != null) {
            ALogger.e("AudioPlayBackManager", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("bindTicketError", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("LiveRoomFeedbackConditionObserver getLiveRoomFeedbackCard failed", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("FeedbackWithMessageService getLiveRoomFeedbackCard failed", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("onMultiLinkAudiencePreInitRtc", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("BroadcastVideoFloatWindowWidget", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("fetch History Mention Chat Res Error", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("fetch Interaction Res Error", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("MentionSectionController", " query user failed.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("SecretChatListProvider", "get history chat list error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1579790r6U.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return BitmapTranslateUtils.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1579790r6U.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("BroadcastVideoFloatWindowWidget", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        InterfaceC1702506eq it = (InterfaceC1702506eq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C849740XEz it = (C849740XEz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        return KtvLoggerHelper.LJJLIIJ(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("LiveBroadcastFunctionBridge", "liveStreamController recycleBroadCastActivityError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToastUtil.centerToast(R.string.__res_0x7f119dbd);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C645250PCm.LIZJ("play");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C645250PCm.LIZJ("stop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C645250PCm.LIZJ("pause");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C645250PCm.LIZJ("start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C661500PqL.LIZIZ("KtvComponentMidiViewModel", "fetchMidiConfig fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        InterfaceC637770OtA it = (InterfaceC637770OtA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C639000Ov9(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C648850PQi.LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("NewStartLiveFragmentTag", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        InterfaceC639050OvE it = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.resume("live_resume_in_preview");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C645250PCm.LIZJ("stop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        InterfaceC639050OvE it = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.stop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.i("ReusableLynxRankEntrance", "AnniX load success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("SkinPreloader", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("CaptureAudioUploadController", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Runnable it = (Runnable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("CaptureVideoUploadController", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("DigitAvatarPreView", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        RoomDataSync it = (RoomDataSync) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("GyroscopeHelper", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        List firstLevelTabFragmentList = (List) obj;
        Intrinsics.checkNotNullParameter(firstLevelTabFragmentList, "firstLevelTabFragmentList");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C04DF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C655670Pgw it = (C655670Pgw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToastUtil.centerToast(R.string.__res_0x7f119dbd);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C671380QEz.LIZLLL((Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("LinkMicGameWidget", "received MultiLinkGameStartEvent", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message != null) {
            ALogger.e("AudioPlayBackManager", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        InterfaceC1702506eq it = (InterfaceC1702506eq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) throws JSONException {
        C936910aNa.LJIIJ("ttlive_so_md5", 0, 0L, (JSONObject) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("LiveStream", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1579790r6U.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1579790r6U.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1579790r6U.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ALogger.e("SoloKtvTemplateActivity", "update background error : gen cover bitmap error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error = ");
        sb.append(((Throwable) obj).getMessage());
        C1EWE.LIZIZ(6, "TeamPlayEntranceEffect", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openTimeSchedule error , request anchor_get error: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("openTimeSchedule", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C653240Pd1 setState = (C653240Pd1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C653220Pcz c653220Pcz = new C653220Pcz();
        setState.getClass();
        return C653240Pd1.LIZ(c653220Pcz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C653240Pd1 setState = (C653240Pd1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C653220Pcz c653220Pcz = new C653220Pcz();
        setState.getClass();
        return C653240Pd1.LIZ(c653220Pcz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C659950Pnq.e.getClass();
        C659950Pnq c659950PnqLIZ = C660030Pny.LIZ();
        if (c659950PnqLIZ != null) {
            c659950PnqLIZ.d = bitmap;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C660160PoB setState = (C660160PoB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C660160PoB.LIZ(setState, 0, 0, 0, 0.0f, 0L, null, null, null, 447);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C660160PoB setState = (C660160PoB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C660160PoB.LIZ(setState, 0, 0, 0, 0.0f, 0L, null, null, null, 447);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        boolean z;
        XplayBasicState it = (XplayBasicState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == XplayBasicState.Loaded) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToastUtil.centerToast(C1428350nAE.LIZIZ(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request success: ");
        sb.append(((ExtraResponse) obj).LIZJ);
        C21223317um.LIZ("GroupComponentView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        C21223317um.LIZJ(4, "GiftReceiverRepoService", message, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ConstantMemberConfig constant = (ConstantMemberConfig) obj;
        Intrinsics.checkNotNullParameter(constant, "$this$constant");
        constant.LIZ(get$arr$(142));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, null, false, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, null, false, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, null, true, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, null, true, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0PSd] */
    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            ?? r2 = new InterfaceC649350PSg() { // from class: X.0PSd
                @Override // X.InterfaceC649350PSg
                public final void LIZ() {
                }
            };
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            frameLayout.addView(new KtvComponentTopBarControlContainer(r2, context));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.TRUE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, null, Boolean.FALSE, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint paint = (Paint) obj;
        Intrinsics.checkNotNullParameter(paint, "<this>");
        paint.setShadowLayer(2.0f, 3.0f, 5.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4f000000"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint p = (Paint) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        p.setShadowLayer(2.0f, 0.0f, 1.0f, C1621630sBy.LJ(R.color.__res_0x7f062034));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C645250PCm.LIZLLL("realtime_chorus", new JsonObject(), "onMusicPlayFail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C652780PcH config = (C652780PcH) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.LIZ = 20.0f;
        config.LIZIZ = 14.0f;
        config.LJIILJJIL = 4;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C650180PVl.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 41));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PX9 updateStage = (C0PX9) obj;
        Intrinsics.checkNotNullParameter(updateStage, "$this$updateStage");
        return C0PX9.LIZ(updateStage, null, null, null, false, Boolean.FALSE, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PX9 updateStage = (C0PX9) obj;
        Intrinsics.checkNotNullParameter(updateStage, "$this$updateStage");
        return C0PX9.LIZ(updateStage, null, null, null, true, null, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PX9 updateStage = (C0PX9) obj;
        Intrinsics.checkNotNullParameter(updateStage, "$this$updateStage");
        return C0PX9.LIZ(updateStage, null, null, null, true, null, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        boolean z;
        C941030aUE response = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.data != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        boolean z = false;
        if (iInteractService != null && iInteractService.enableCaptureAudioOnBackground(false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C312290C5w it = (C312290C5w) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C670990QDm(new C0C5M(it.LIZ, it.LIZJ, it.LIZIZ, (ClientUIInfo) null, 24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint paint = (Paint) obj;
        Intrinsics.checkNotNullParameter(paint, "paint");
        paint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(18.0f));
        paint.setFakeBoldText(true);
        paint.setLetterSpacing(0.05f);
        paint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init ");
        sb.append((Throwable) obj);
        ALogger.e("StarGraphViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        AnchorVideoResolutionManager.LIZ.getClass();
        return AnchorVideoResolutionManager.LJIILIIL(key);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("StarGraphViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        AnchorVideoResolutionManager.LIZ.getClass();
        return AnchorVideoResolutionManager.LJIILIIL(key);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addUgcBgTheme.failed:");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onXplayVideoFrame Error, ");
        sb.append(Log.getStackTraceString((Throwable) obj));
        ALogger.e("HamletAvatar", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        String stackTraceString = Log.getStackTraceString((Throwable) obj);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        C647790PMg.LIZ.LIZ("extra_lip_sync_config_result", 1, -1, stackTraceString, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        if (AudioPlayBackCaptureManager.LIZJ.get() == 0) {
            AudioPlayBackCaptureManager.LJI(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ConstantMemberConfig constant = (ConstantMemberConfig) obj;
        Intrinsics.checkNotNullParameter(constant, "$this$constant");
        constant.LIZ(get$arr$(81));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(44.0f);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, iLJIIIZ, bitmap.getWidth(), bitmap.getHeight() - iLJIIIZ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1579790r6U.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile((String) C1579790r6U.LIZIZ(it)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync asset list: error=");
        sb.append((Throwable) obj);
        ALogger.e("EnterEffectProfilePreview", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((IHostPlugin) ServiceManager.LJIIJ(IHostPlugin.class)).getNativeLibraryDir(NewPluginType.LiveResource.getPackageName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        if (AudioPlayBackCaptureManager.LIZJ.get() == 0) {
            AudioPlayBackCaptureManager.LJI(3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        WiredHeadsetConnectState wiredHeadsetConnectState = (WiredHeadsetConnectState) obj;
        C653580PdZ.G.getClass();
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1 = C652510Pbq.LIZ().cl1();
        if (interfaceC1162204ZtCl1 != null) {
            interfaceC1162204ZtCl1.setValue(Boolean.valueOf(wiredHeadsetConnectState.getWiredHeadsetConnectState()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C653240Pd1 setState = (C653240Pd1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C653190Pcw c653190Pcw = new C653190Pcw(true);
        setState.getClass();
        return C653240Pd1.LIZ(c653190Pcw);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C04DF c04df = new C04DF(it);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04df, new ConstraintLayout.LayoutParams(-2, -2));
        int i = AnonymousClass0680.LIZIZ;
        int i2 = AnonymousClass0680.LIZ;
        c04df.setPadding(i, i2, i, i2);
        C10795043y c10795043y = c04df.b;
        c10795043y.setTextSize(2, 13.0f);
        c04df.D1(C655520Pgh.LIZ(it, c10795043y), "YellowDotView");
        return c04df;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        boolean zOe;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epOc;
        int iIntValue = ((Number) obj).intValue();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        InterfaceC1618680s7D value = null;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1702406epOc = roomDataContext.oc()) != null) {
            value = interfaceC1702406epOc.getValue();
        }
        if ((value instanceof InterfaceC1618680s7D) && value != null) {
            zOe = value.oe(iIntValue);
        } else {
            zOe = false;
        }
        return Boolean.valueOf(zOe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initShowPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initShowPaint, "$this$initShowPaint");
        initShowPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(23));
        initShowPaint.setStrokeWidth(5.0f);
        initShowPaint.setAntiAlias(true);
        initShowPaint.setFakeBoldText(true);
        initShowPaint.setLetterSpacing(0.05f);
        initShowPaint.setTextAlign(Paint.Align.CENTER);
        initShowPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initDynamicPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initDynamicPaint, "$this$initDynamicPaint");
        initDynamicPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(23));
        initDynamicPaint.setStrokeWidth(8.0f);
        initDynamicPaint.setLetterSpacing(0.05f);
        initDynamicPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE4479"));
        initDynamicPaint.setFakeBoldText(true);
        initDynamicPaint.setAntiAlias(true);
        initDynamicPaint.setTextAlign(Paint.Align.CENTER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C638820Our.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 1));
        state.LIZIZ(C659610PnI.LIZ(C638850Ouu.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C638830Ous.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 11));
        state.LIZIZ(C659610PnI.LIZ(C638810Ouq.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 12));
        state.LIZIZ(C659610PnI.LIZ(C638850Ouu.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C04DF c04df = new C04DF(it);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04df, new ConstraintLayout.LayoutParams(-2, C652210PbM.LIZ(32.0f)));
        KtvOrderSongThemeManager.LIZJ(6, c04df);
        int i = KSongOrderSongUtilKt.LIZ;
        c04df.setPadding(i, 0, i, 0);
        C10795043y c10795043y = c04df.b;
        c10795043y.setTextSize(1, 14.0f);
        c04df.D1(C655520Pgh.LIZ(it, c10795043y), "YellowDotView");
        return c04df;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0PSe] */
    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            C0PV9.LIZ.getClass();
            if (!C0PV9.LIZ()) {
                ?? r2 = new InterfaceC649350PSg() { // from class: X.0PSe
                    @Override // X.InterfaceC649350PSg
                    public final void LIZ() {
                    }
                };
                Context context = frameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                frameLayout.addView(new C0PSZ(r2, context));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initShowPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initShowPaint, "$this$initShowPaint");
        initShowPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
        initShowPaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f062035));
        initShowPaint.setFakeBoldText(true);
        initShowPaint.setLetterSpacing(0.05f);
        initShowPaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initDynamicPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initDynamicPaint, "$this$initDynamicPaint");
        initDynamicPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
        initDynamicPaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f061d90));
        initDynamicPaint.setFakeBoldText(true);
        initDynamicPaint.setLetterSpacing(0.05f);
        initDynamicPaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initOtherLinePaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initOtherLinePaint, "$this$initOtherLinePaint");
        initOtherLinePaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
        initOtherLinePaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f062040));
        initOtherLinePaint.setFakeBoldText(true);
        initOtherLinePaint.setLetterSpacing(0.05f);
        initOtherLinePaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initLoadingTipPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initLoadingTipPaint, "$this$initLoadingTipPaint");
        initLoadingTipPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
        initLoadingTipPaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f062035));
        initLoadingTipPaint.setFakeBoldText(true);
        initLoadingTipPaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initDynamicPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initDynamicPaint, "$this$initDynamicPaint");
        initDynamicPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(19.3f));
        initDynamicPaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f061d90));
        initDynamicPaint.setFakeBoldText(true);
        initDynamicPaint.setLetterSpacing(0.05f);
        initDynamicPaint.setAntiAlias(true);
        initDynamicPaint.setDither(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initOtherLinePaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initOtherLinePaint, "$this$initOtherLinePaint");
        initOtherLinePaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(19.3f));
        initOtherLinePaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f062035));
        initOtherLinePaint.setFakeBoldText(true);
        initOtherLinePaint.setLetterSpacing(0.05f);
        initOtherLinePaint.setAntiAlias(true);
        initOtherLinePaint.setStyle(Paint.Style.FILL_AND_STROKE);
        initOtherLinePaint.setDither(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initDynamicPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initDynamicPaint, "$this$initDynamicPaint");
        initDynamicPaint.setTextSize(KtvUtilsKt.LIZLLL(20.0f));
        initDynamicPaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f061d90));
        initDynamicPaint.setFakeBoldText(true);
        initDynamicPaint.setLetterSpacing(0.05f);
        initDynamicPaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initShowPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initShowPaint, "$this$initShowPaint");
        initShowPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
        initShowPaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f062035));
        initShowPaint.setFakeBoldText(true);
        initShowPaint.setLetterSpacing(0.05f);
        initShowPaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initDynamicPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initDynamicPaint, "$this$initDynamicPaint");
        initDynamicPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
        initDynamicPaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f061d90));
        initDynamicPaint.setFakeBoldText(true);
        initDynamicPaint.setLetterSpacing(0.05f);
        initDynamicPaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initOtherLinePaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initOtherLinePaint, "$this$initOtherLinePaint");
        initOtherLinePaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
        initOtherLinePaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f062040));
        initOtherLinePaint.setFakeBoldText(true);
        initOtherLinePaint.setLetterSpacing(0.05f);
        initOtherLinePaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Paint initLoadingTipPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(initLoadingTipPaint, "$this$initLoadingTipPaint");
        initLoadingTipPaint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
        initLoadingTipPaint.setColor(KtvUtilsKt.LJFF(R.color.__res_0x7f062035));
        initLoadingTipPaint.setFakeBoldText(true);
        initLoadingTipPaint.setAntiAlias(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        if (!Intrinsics.areEqual(C1579790r6U.LIZIZ(abstractC1443570nYm), Boolean.TRUE)) {
            KtvComponentOrderSongDataContext.f.getClass();
            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ != null) {
                interfaceC655010PfsLIZ.if0(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C0PVK.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 62));
        state.LIZIZ(C659610PnI.LIZ(C650170PVk.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 63));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        JsonObject it = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String asString = it.get("message_method").getAsString();
        if (asString == null) {
            asString = "";
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("data_v2", GsonProtectorUtils.toJsonTree(GsonHelper.get(), it));
        jsonObject.addProperty(MiPushMessage.KEY_MESSAGE_TYPE, asString);
        return jsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C647790PMg.LIZ.LIZ("deleteAllExtraCamera successed", 2, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("log_id", String.valueOf(c12m5.logId)), TuplesKt.to("camera_id", String.valueOf(c12m5))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable th = (Throwable) obj;
        C647790PMg.LIZ.LIZ("deleteAllExtraCamera failed", 2, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("log_id", String.valueOf(C648110PNm.LIZ(th))), TuplesKt.to("camera_id", String.valueOf(th))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C647790PMg.LIZ.LIZ("genOrderSingStreamInfo fail", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("logId", String.valueOf(C648110PNm.LIZ((Throwable) obj)))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C647790PMg.LIZ.LIZ("notifyAvatarChange", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "failed"), TuplesKt.to("logId", String.valueOf(C648110PNm.LIZ((Throwable) obj)))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Intrinsics.checkNotNull((List) obj);
        if (!r5.isEmpty()) {
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
            }
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
                IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ2, "data_center_receive_guest_list", 0L, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ToastUtil.showDebugToast("清除主容器缓存！");
        MultiLinkHybridCardReuseManager multiLinkHybridCardReuseManager = MultiLinkHybridCardReuseManager.LIZ;
        for (InterfaceC668390Q3m interfaceC668390Q3mAcquire = MultiLinkHybridCardReuseManager.LIZLLL.acquire(); interfaceC668390Q3mAcquire != null; interfaceC668390Q3mAcquire = MultiLinkHybridCardReuseManager.LIZLLL.acquire()) {
            interfaceC668390Q3mAcquire.FN();
            interfaceC668390Q3mAcquire.release();
        }
        ALogger.i("MultiLinkHybridCardReuseManager", "清除主容器缓存");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[preEnterRoom] error: url=get_play_mode_info, errorCode=");
        Intrinsics.checkNotNull(th);
        sb.append(C1428350nAE.LIZ(th));
        ALogger.e("LinkMicGameWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLiveStream: e: ");
        sb.append(th.getMessage());
        ALogger.e("AudioSamiDiagnosisImpl", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AudioSamiDiagnosisImpl ");
        sb2.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb2);
        InterfaceC936960aNf interfaceC936960aNf = (InterfaceC936960aNf) C937400aON.LIZ(InterfaceC936960aNf.class);
        if (interfaceC936960aNf != null) {
            interfaceC936960aNf.ensureNotReachHere(th, strRelease);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        WirelessHeadsetState wirelessHeadsetState = (WirelessHeadsetState) obj;
        C653580PdZ.G.getClass();
        C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c653580PdZLIZ.w.LIZ(c653580PdZLIZ, C653580PdZ.H[4]);
        if (interfaceC1162304Zu != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(wirelessHeadsetState.getWirelessHeadsetState()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Function0<Unit> function0;
        String str;
        String str2;
        AtomicInteger atomicInteger = AudioPlayBackCaptureManager.LIZJ;
        int i = atomicInteger.get();
        if (i != 1) {
            if (i == 2 || i == 3) {
                HashMap map = new HashMap();
                if (AudioPlayBackCaptureManager.LIZLLL.get() >= 6) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_silence", str);
                if (atomicInteger.get() == 3) {
                    str2 = "30";
                } else {
                    str2 = "10";
                }
                map.put("check_duration", str2);
                AudioPlayBackCaptureManager.LJFF("livesdk_bg_broadcast_screen_audio_capture_silence_check", map);
            }
        } else if (AudioPlayBackCaptureManager.LIZLLL.get() >= 6 && (function0 = AudioPlayBackCaptureManager.LJII) != null) {
            function0.invoke();
        }
        AudioPlayBackCaptureManager.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C653430PdK c653430PdK;
        C653240Pd1 setState = (C653240Pd1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        AbstractC653280Pd5 abstractC653280Pd5 = setState.LIZ;
        MusicPanel musicPanel = null;
        if ((abstractC653280Pd5 instanceof C653430PdK) && (c653430PdK = (C653430PdK) abstractC653280Pd5) != null) {
            musicPanel = c653430PdK.LIZ;
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PracticeSongViewModel");
        sb.append(" :");
        sb.append("完成mv下载");
        sb.append(", invoke class :");
        sb.append(C653240Pd1.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        return C653240Pd1.LIZ(new C653430PdK(musicPanel, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status", "fail");
        Map<String, String> restartContinueLogExtra = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getRestartContinueLogExtra();
        Intrinsics.checkNotNullExpressionValue(restartContinueLogExtra, "getRestartContinueLogExtra(...)");
        linkedHashMap.putAll(restartContinueLogExtra);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_activity_rebuild_result", linkedHashMap, new Object[0]);
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_REBUILD_RESULT, null, null, null);
        c944660aa5LIZJ.LJIILL((Throwable) obj);
        c944660aa5LIZJ.LIZ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C638900Ouz.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 3));
        state.LIZIZ(C659610PnI.LIZ(C638830Ous.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 4));
        state.LIZIZ(C659610PnI.LIZ(C638810Ouq.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 5));
        state.LIZIZ(C659610PnI.LIZ(C638850Ouu.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C638860Ouv.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 7));
        state.LIZIZ(C659610PnI.LIZ(C638840Out.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 8));
        state.LIZIZ(C659610PnI.LIZ(C638810Ouq.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 9));
        state.LIZIZ(C659610PnI.LIZ(C638850Ouu.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        LyricsDisplayConfig lyricsDisplayConfig = (LyricsDisplayConfig) obj;
        Intrinsics.checkNotNullParameter(lyricsDisplayConfig, "<this>");
        lyricsDisplayConfig.LIZLLL(get$arr$(184));
        lyricsDisplayConfig.LIZIZ(get$arr$(185));
        lyricsDisplayConfig.LIZJ(get$arr$(186));
        AFLambdaS369S0000000_15 func = get$arr$(187);
        Intrinsics.checkNotNullParameter(func, "func");
        func.invoke(lyricsDisplayConfig.LJIIL);
        lyricsDisplayConfig.LJI = 2;
        lyricsDisplayConfig.LJ(Paint.Align.CENTER, 2);
        lyricsDisplayConfig.LIZIZ = 8.0f;
        lyricsDisplayConfig.LIZJ = 1.286f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C638840Out.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 14));
        state.LIZIZ(C659610PnI.LIZ(C638860Ouv.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 15));
        state.LIZIZ(C659610PnI.LIZ(C638810Ouq.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 16));
        state.LIZIZ(C659610PnI.LIZ(C638850Ouu.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 17));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        LyricsDisplayConfig lyricsDisplayConfig = (LyricsDisplayConfig) obj;
        Intrinsics.checkNotNullParameter(lyricsDisplayConfig, "<this>");
        AFLambdaS369S0000000_15 aFLambdaS369S0000000_152 = get$arr$(193);
        lyricsDisplayConfig.LIZLLL(new ALambdaS899S0100000_15(aFLambdaS369S0000000_152, (Function1<? super InterfaceC1445140nbJ, Unit>) 474));
        lyricsDisplayConfig.LIZIZ(get$arr$(192));
        lyricsDisplayConfig.LIZJ(new ALambdaS899S0100000_15(aFLambdaS369S0000000_152, (Function1<? super InterfaceC1445140nbJ, Unit>) 475));
        new ALambdaS899S0100000_15(aFLambdaS369S0000000_152, (Function1<? super InterfaceC1445140nbJ, Unit>) 476).invoke(lyricsDisplayConfig.LJIIL);
        lyricsDisplayConfig.LJI = 2;
        lyricsDisplayConfig.LJIIIZ = Float.valueOf(UtilityKotlinExtentionsKt.LJIIIZ(2.0f));
        lyricsDisplayConfig.LJ(Paint.Align.RIGHT, lyricsDisplayConfig.LJI);
        lyricsDisplayConfig.LJFF(C1621630sBy.LJJIJ(C1621630sBy.LJJI() - ((int) UtilityKotlinExtentionsKt.LJIIIZ(100.0f))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        LyricsDisplayConfig lyricsDisplayConfig = (LyricsDisplayConfig) obj;
        Intrinsics.checkNotNullParameter(lyricsDisplayConfig, "<this>");
        lyricsDisplayConfig.LIZLLL(get$arr$(195));
        lyricsDisplayConfig.LIZIZ(get$arr$(196));
        lyricsDisplayConfig.LIZJ(get$arr$(197));
        AFLambdaS369S0000000_15 func = get$arr$(198);
        Intrinsics.checkNotNullParameter(func, "func");
        func.invoke(lyricsDisplayConfig.LJIIL);
        lyricsDisplayConfig.LJI = 2;
        lyricsDisplayConfig.LJ(Paint.Align.CENTER, 2);
        lyricsDisplayConfig.LIZIZ = 8.0f;
        lyricsDisplayConfig.LIZJ = 1.286f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C652780PcH config = (C652780PcH) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.LIZ = 20.0f;
        config.LIZIZ = 14.0f;
        config.LJ = 240.0f;
        Paint.Align align = Paint.Align.RIGHT;
        Intrinsics.checkNotNullParameter(align, "<set-?>");
        config.LJFF = align;
        config.LJI = 2;
        config.LJII = true;
        config.LJIIIIZZ = true;
        config.LJIIIZ = true;
        config.LJIIJ = Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f062035));
        config.LJIIJJI = Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f061d90));
        config.LJIIL = Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f06202f));
        config.LJIILIIL = false;
        config.LJIILJJIL = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C0PYA it = (C0PYA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        KtvContext.L1.getClass();
        C0PYK value = C0PWP.LJI().R.getValue();
        if ((value == null || value.LIZ != it.LIZ) && (!it.LIZJ.isEmpty())) {
            C0PWP.LJI().R.setValue(new C0PYL(it.LIZJ, it.LIZIZ, it.LIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C650190PVm.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 42));
        state.LIZIZ(C659610PnI.LIZ(C650170PVk.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 43));
        state.LIZIZ(C659610PnI.LIZ(C651240PZn.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 44));
        state.LIZIZ(C659610PnI.LIZ(C0PVI.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 45));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C0PVJ.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 57));
        state.LIZIZ(C659610PnI.LIZ(C650170PVk.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 58));
        state.LIZIZ(C659610PnI.LIZ(C0PVK.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 59));
        state.LIZIZ(C659610PnI.LIZ(C0PVL.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 60));
        state.LIZIZ(C659610PnI.LIZ(C651240PZn.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 61));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C0PVJ.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 76));
        state.LIZIZ(C659610PnI.LIZ(C650170PVk.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 77));
        state.LIZIZ(C659610PnI.LIZ(C0PVK.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 78));
        state.LIZIZ(C659610PnI.LIZ(C0PVL.class), new ALambdaS952S0100000_15(state, (StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi>) 79));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) throws JSONException {
        int errorCode;
        Throwable th = (Throwable) obj;
        String strLIZ = C648110PNm.LIZ(th);
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            apiServerException.getMessage();
            errorCode = apiServerException.getErrorCode();
        } else {
            errorCode = 0;
        }
        C647880PMp.LIZ.getClass();
        try {
            LinkMonitorData linkMonitorData = LinkMonitorData.HamletAvatarCameraCreateFail;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", errorCode);
            C647880PMp.LJIIZILJ(linkMonitorData, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorCameraCreateFailure", "java/lang/Exception", ProfileManager.VERSION);
        }
        C647790PMg.LIZ.LIZ("createNewCamera fail", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("logId", String.valueOf(strLIZ))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        try {
            C647790PMg.LIZ.LIZ("genOrderSingStreamInfo success", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("logId", String.valueOf(c12m5.logId)), TuplesKt.to("res", String.valueOf(GsonHelper.get().toJson(c12m5.LIZJ)))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.HamletAvatarWidget$genOrderSingStreamInfo$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        ToastUtil.showDebugToast("清除渲染容器缓存！");
        MultiLinkRenderWidgetReuseManager multiLinkRenderWidgetReuseManager = MultiLinkRenderWidgetReuseManager.LIZ;
        if (MultiLinkRenderWidgetReuseManager.LIZLLL()) {
            InterfaceC668390Q3m interfaceC668390Q3m = MultiLinkRenderWidgetReuseManager.LIZLLL;
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.FN();
            }
            InterfaceC668390Q3m interfaceC668390Q3m2 = MultiLinkRenderWidgetReuseManager.LIZLLL;
            if (interfaceC668390Q3m2 != null) {
                interfaceC668390Q3m2.release();
            }
            MultiLinkRenderWidgetReuseManager.LIZLLL = null;
        } else {
            for (InterfaceC668390Q3m interfaceC668390Q3mAcquire = MultiLinkRenderWidgetReuseManager.LJ.acquire(); interfaceC668390Q3mAcquire != null; interfaceC668390Q3mAcquire = MultiLinkRenderWidgetReuseManager.LJ.acquire()) {
                interfaceC668390Q3mAcquire.FN();
                interfaceC668390Q3mAcquire.release();
            }
        }
        ALogger.d("livesdk_audience_loading_statistics", "清除渲染容器缓存");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        IPropConfig it = (IPropConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PropConfig(playValueIcon=");
        sb.append(it.getPlayValueIcon());
        sb.append(", linkmicEffect=");
        sb.append(it.getLinkmicEffect());
        sb.append(", beautyEffectId=");
        sb.append(it.getBeautyEffectId());
        sb.append(", staticLinkmicImg=");
        sb.append(it.getStaticLinkmicImg());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        Object[] objArr;
        ForwardStreamStateInfo[] forwardStreamStateInfoArr;
        C0P2L event = (C0P2L) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ.LIZ;
        Object obj2 = null;
        if (Intrinsics.areEqual(str, "onForwardStreamStateChanged")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ON_FORWARD_STREAM_STATE_CHANGED ");
            sb.append(event.LIZJ);
            C0P9S.LIZ("ForwardStreamManager", StringBuilderCache.release(sb));
            HashMap<String, Object> map = event.LIZJ;
            if (map != null) {
                obj2 = map.get("stateInfos");
            }
            if ((obj2 instanceof ForwardStreamStateInfo[]) && (forwardStreamStateInfoArr = (ForwardStreamStateInfo[]) obj2) != null) {
                for (ForwardStreamStateInfo forwardStreamStateInfo : forwardStreamStateInfoArr) {
                    ForwardStreamStateInfo.ForwardStreamState forwardStreamState = forwardStreamStateInfo.state;
                    if (forwardStreamState != null) {
                        int i = C642310P1e.LIZ[forwardStreamState.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("FORWARD_STREAM_STATE_FAILURE room ");
                                    sb2.append(forwardStreamStateInfo.roomId);
                                    sb2.append(" error ");
                                    sb2.append(forwardStreamStateInfo.error);
                                    sb2.append(' ');
                                    C0P9S.LIZ("ForwardStreamManager", StringBuilderCache.release(sb2));
                                }
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("FORWARD_STREAM_STATE_SUCCESS room ");
                                sb3.append(forwardStreamStateInfo.roomId);
                                C0P9S.LIZ("ForwardStreamManager", StringBuilderCache.release(sb3));
                            }
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("FORWARD_STREAM_STATE_IDLE room ");
                            sb4.append(forwardStreamStateInfo.roomId);
                            C0P9S.LIZ("ForwardStreamManager", StringBuilderCache.release(sb4));
                        }
                    }
                }
            }
        } else if (Intrinsics.areEqual(str, "onForwardStreamEvent")) {
            HashMap<String, Object> map2 = event.LIZJ;
            if (map2 != null) {
                obj2 = map2.get("eventInfos");
            }
            if ((obj2 instanceof ForwardStreamEventInfo[]) && (objArr = (Object[]) obj2) != null) {
                Iterator it = ArrayIteratorKt.iterator(objArr);
                while (it.hasNext()) {
                    ForwardStreamEventInfo forwardStreamEventInfo = (ForwardStreamEventInfo) it.next();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ON_FORWARD_STREAM_EVENT room ");
                    sb5.append(forwardStreamEventInfo.roomId);
                    sb5.append(" event ");
                    sb5.append(forwardStreamEventInfo.event);
                    C0P9S.LIZ("ForwardStreamManager", StringBuilderCache.release(sb5));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d7 -> B:32:0x004b). Please report as a decompilation issue!!! */
    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS369S0000000_15 aFLambdaS369S0000000_15, Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        if (((Boolean) obj).booleanValue()) {
            ReadOnlyProperty readOnlyProperty = C0Q6W.L2;
            KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
            if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[425])).booleanValue()) {
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf("lip_sync");
                Map<String, List<String>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lip_sync", CollectionsKt__CollectionsJVMKt.listOf("lip_sync")));
                ALogger.i("HamletAvatar", "start epDownloadModel");
                DownloadableModelSupport.getInstance().fetchResourcesByRequirementsAndModelNames((String[]) listListOf.toArray(new String[0]), mapMapOf, new IFetchResourceListener() { // from class: X.0PN3
                    @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                    public final void onFailure(Exception exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        String stackTraceString = Log.getStackTraceString(exception);
                        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                        C647790PMg.LIZ.LIZ("down_load_lip_sync_model_result", 1, -1, stackTraceString, null);
                    }

                    @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                    public final void onSuccess(long j) {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl12;
                        try {
                            C0PN5.G.getClass();
                            C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                            if (c0pn5LIZ != null && (interfaceC1162204ZtHl12 = c0pn5LIZ.hl1()) != null) {
                                interfaceC1162204ZtHl12.setValue(Boolean.TRUE);
                            }
                            C647790PMg.LIZ.LIZ("down_load_lip_sync_model_result", 1, 0, "", null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.uti.LipSyncResourceUtil$epDownloadModel$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                            String stackTraceString = Log.getStackTraceString(e);
                            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                            C647790PMg.LIZ.LIZ("down_load_lip_sync_model_result", 1, -1, stackTraceString, null);
                        }
                    }
                });
            } else {
                Context contextLJI = C1621630sBy.LJI();
                if (contextLJI != null) {
                    boolean z = C648110PNm.LIZ;
                    String str = (String) C0Q6W.D2.getValue(null, kPropertyArr[417]);
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(contextLJI, null);
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
                    }
                    File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "hamlet_avatar");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    try {
                        String strLIZIZ = C648110PNm.LIZIZ();
                        if (strLIZIZ == null) {
                            ALogger.i("HamletAvatar", "hamlet lipsync model url parase file part error, please check url!!!");
                        } else if (new File(file, strLIZIZ).exists()) {
                            C645310PCs c645310PCs = C0PN5.G;
                            C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                            if (c0pn5LIZ != null && (interfaceC1162204ZtHl1 = c0pn5LIZ.hl1()) != null) {
                                interfaceC1162204ZtHl1.setValue(Boolean.TRUE);
                            }
                        } else {
                            DownloadTask downloadTaskWith = BaseDownloader.with(contextLJI);
                            downloadTaskWith.url(str);
                            downloadTaskWith.name(strLIZIZ);
                            downloadTaskWith.monitorScene("HAMLET_AVATAR_LIPSYNC_MODEL_FILE_NAME");
                            downloadTaskWith.savePath(file.getAbsolutePath());
                            downloadTaskWith.onlyWifi(false);
                            downloadTaskWith.retryCount(2);
                            downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0PNw
                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) {
                                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl12;
                                    super.onSuccessed(downloadInfo);
                                    C0PN5.G.getClass();
                                    C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
                                    if (c0pn5LIZ2 != null && (interfaceC1162204ZtHl12 = c0pn5LIZ2.hl1()) != null) {
                                        interfaceC1162204ZtHl12.setValue(Boolean.TRUE);
                                    }
                                }
                            });
                            downloadTaskWith.download();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.uti.lip", "cusdowmod", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.i("HamletAvatar", O.C("hamlet lipsync model download exception ", Log.getStackTraceString(e), "!!!"));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
