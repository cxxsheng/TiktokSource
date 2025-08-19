package kotlin.jvm.internal;

import O.O;
import X.AbstractC1443570nYm;
import X.AbstractC19599511fS;
import X.AbstractC19673211rL;
import X.AbstractC19782212Lh;
import X.AbstractC19860612gT;
import X.AnonymousClass1210;
import X.AnonymousClass1211;
import X.AnonymousClass1212;
import X.AnonymousClass1213;
import X.AnonymousClass1214;
import X.AnonymousClass1215;
import X.AnonymousClass1217;
import X.AnonymousClass1218;
import X.AnonymousClass1219;
import X.C0A9T;
import X.C0OY9;
import X.C0OYD;
import X.C0QPV;
import X.C11IS;
import X.C11S5;
import X.C121A;
import X.C121B;
import X.C121C;
import X.C121D;
import X.C121E;
import X.C121F;
import X.C121G;
import X.C121H;
import X.C121I;
import X.C121J;
import X.C121K;
import X.C121L;
import X.C121M;
import X.C121O;
import X.C121P;
import X.C121Q;
import X.C121S;
import X.C121T;
import X.C121U;
import X.C121V;
import X.C121W;
import X.C121X;
import X.C121Y;
import X.C121Z;
import X.C12F3;
import X.C12HE;
import X.C12OC;
import X.C12Q4;
import X.C12Q5;
import X.C12QL;
import X.C12QZ;
import X.C12R8;
import X.C12RH;
import X.C12RX;
import X.C12UY;
import X.C12X6;
import X.C1341480ku7;
import X.C1579790r6U;
import X.C1602880rhj;
import X.C1651190sxe;
import X.C19516311Ha;
import X.C19516611Hd;
import X.C19527511Li;
import X.C19545211Sd;
import X.C19552811Vb;
import X.C19607811gn;
import X.C19613911hm;
import X.C19615311i0;
import X.C19615411i1;
import X.C19618511iW;
import X.C19625611jf;
import X.C19631611kd;
import X.C19634311l4;
import X.C19634411l5;
import X.C19634611l7;
import X.C19647511nC;
import X.C19656411od;
import X.C19657411on;
import X.C19657511oo;
import X.C19674411rX;
import X.C19674511rY;
import X.C19713611xr;
import X.C197273120e;
import X.C197275120g;
import X.C197276120h;
import X.C197277120i;
import X.C197288120t;
import X.C197289120u;
import X.C197291120w;
import X.C197292120x;
import X.C197293120y;
import X.C197294120z;
import X.C197295121a;
import X.C197296121b;
import X.C197297121c;
import X.C197298121d;
import X.C197299121e;
import X.C197347123a;
import X.C197525129w;
import X.C197526129x;
import X.C19762912Dw;
import X.C19769512Gk;
import X.C19836212cX;
import X.C19873212iV;
import X.C19884812kN;
import X.C19886112ka;
import X.C1EWE;
import X.C2324781FsX;
import X.C2525909oM;
import X.C2530209p3;
import X.C438450H1c;
import X.C444930HQa;
import X.C826900WPd;
import X.C856290Xbk;
import X.C964300b5l;
import X.InterfaceC13430057h;
import X.InterfaceC19541111Qo;
import X.InterfaceC19618411iV;
import X.InterfaceC19675411rh;
import X.InterfaceC19675511ri;
import X.InterfaceC19768712Gc;
import X.InterfaceC19795812Qn;
import X.InterfaceC19796912Qy;
import X.InterfaceC19892912lg;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.base.network.annotation.PbRequest;
import com.bytedance.android.gamecp.base.network.exception.ApiServerException;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.business.GamePromoteManager;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager;
import com.bytedance.android.gamecp.business.floatwindow.installguide.InstallGuideFloatWindowManager;
import com.bytedance.android.gamecp.business.floatwindow.installguide.InstallGuideView;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.mapplay.MapPlayEntranceEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceEffect;
import com.bytedance.android.gamecp.business.instantplay.utils.GameInstantLynxPageHelper;
import com.bytedance.android.gamecp.business.props.info.GameCPBindRoleListResponse;
import com.bytedance.android.gamecp.common.network.api.exceptions.local.ApiLocalException;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarGameInfo;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility.AccessibilityUploadManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility.UploadApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BgBroadcastAccessibilityEvent;
import com.bytedance.bdp.commonbase.serv.network.http.Response;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.push.DuxPush;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_core.ReducerCombineContext;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXMgr;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.agilelogger.ALog;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.hamlet.impl.model.NotificationInfo;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.invite.model.InviteFriendResp;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.update.UpdateGrayApkPreDownloadHelper;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AFLambdaS397S0000000_39 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(247);
    public final int $t;

    public static AFLambdaS397S0000000_39 get$arr$(int i) {
        AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = (AFLambdaS397S0000000_39) arr$.get(i);
        if (aFLambdaS397S0000000_39 != null) {
            return aFLambdaS397S0000000_39;
        }
        arr$.compareAndSet(i, null, new AFLambdaS397S0000000_39(i));
        return (AFLambdaS397S0000000_39) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS397S0000000_39(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return String.valueOf((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InterfaceC19675511ri intent = (InterfaceC19675511ri) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        return intent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InterfaceC19675511ri intent = (InterfaceC19675511ri) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        return intent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Boolean.valueOf(obj instanceof PbRequest);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Function0) obj).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        DownloadProvider.r = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        DownloadProvider.r = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        DownloadProvider.r = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        DownloadProvider.r = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        boolean z = ((InterfaceC19675411rh) obj) instanceof AbstractC19673211rL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        boolean z = ((InterfaceC19675411rh) obj) instanceof AbstractC19673211rL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Function0) obj).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InstallGuideFloatWindowManager.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State it = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InterfaceC19675511ri it = (InterfaceC19675511ri) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State it = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GameCPLogger.LIZJ("MiniGame", "notify open mini game action success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GameCPLogger.LIZJ("MiniGame", "notify open mini game action fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GameCPLogger.LIZJ("MiniGame", "notify open mini gameplay action success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State it = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GameCPLogger.LIZJ("MiniGame", "notify open mini gameplay action fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ToastUtil.LIZ(R.string.__res_0x7f119877);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BgBroadcastAccessibilityEvent bgBroadcastAccessibilityEvent = (BgBroadcastAccessibilityEvent) obj;
        AccessibilityUploadManager accessibilityUploadManager = AccessibilityUploadManager.LIZ;
        Intrinsics.checkNotNull(bgBroadcastAccessibilityEvent);
        accessibilityUploadManager.onEvent(bgBroadcastAccessibilityEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C1651190sxe) C1579790r6U.LIZIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C197347123a.LIZLLL("LiveCloudGamePay", "BootConfig request succeed.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C197347123a.LIZJ("reportSubscription2Server success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C197347123a.LIZJ("reportSubscription2Server failure");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C1EWE.LIZLLL("DownloadProvider", "download flow fail ", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C1EWE.LIZLLL("DownloadProvider", "smartLimitRate err", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C1EWE.LIZLLL("LivePerformanceMonitor", "getBatteryInfoAtIntervals", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C1EWE.LIZLLL("LivePerformanceMonitor", "onEventRunSubThread", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AbstractC19860612gT it = (AbstractC19860612gT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJFF();
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InterfaceC19675511ri interfaceC19675511ri = (InterfaceC19675511ri) obj;
        if (interfaceC19675511ri instanceof C19674511rY) {
            return ((C19674511rY) interfaceC19675511ri).LIZ;
        }
        return interfaceC19675511ri;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InterfaceC19675511ri interfaceC19675511ri = (InterfaceC19675511ri) obj;
        if (interfaceC19675511ri instanceof C19674511rY) {
            return ((C19674511rY) interfaceC19675511ri).LIZ;
        }
        return interfaceC19675511ri;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C11IS whiteList = (C11IS) obj;
        Intrinsics.checkNotNullParameter(whiteList, "$this$whiteList");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C2324781FsX.LIZ("fetchCartNumFromNet", ((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LIZIZ(false);
        C12OC.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C12X6 it = (C12X6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        C444930HQa.LIZIZ("UnslidableTaskExecutor", "error in async io");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        C444930HQa.LIZIZ("UnslidableTaskExecutor", "error in async io delay");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            WorldTechMonitor.setPreload(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State it = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C856290Xbk it = (C856290Xbk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C856290Xbk it = (C856290Xbk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State it = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        DuxPush it = (DuxPush) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        DuxPush it = (DuxPush) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ();
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        DuxPush it = (DuxPush) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        EventBusWrapper.post(new C1341480ku7());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State it = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State it = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State it = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State it = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State it = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State it = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location it = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location it = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location it = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location it = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location it = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location it = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location it = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location it = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State it = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State it = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GameCPLogger.LIZ("UpdateDownloadStatus", "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State it = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        if (message != null) {
            GameCPLogger.LIZIZ("BetaApplyDownloadEffect", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        if (message != null) {
            GameCPLogger.LIZIZ("BetaApplySignUpEffect", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget GameDetailCommentWidget = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(GameDetailCommentWidget, "$this$GameDetailCommentWidget");
        return GameDetailCommentWidget.connectStore(C19625611jf.LIZ(), get$arr$(104), AFLambdaS453S0000000_39.get$arr$(48));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GameCPLogger.LIZIZ("NewBetaDownloadEffect", String.valueOf(((Throwable) obj).getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GameCPLogger.LIZIZ("NewBetaDownloadEffect", String.valueOf(((Throwable) obj).getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        if (message != null) {
            GameCPLogger.LIZIZ("NewBetaApplySignUpEffect", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        GameCPLogger.LIZIZ("NewBetaApplySignUpEffect", String.valueOf(((Throwable) obj).getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InterfaceC19675511ri intent = (InterfaceC19675511ri) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof C0QPV) {
            C0QPV c0qpv = (C0QPV) intent;
            if (c0qpv.LIZ) {
                return new C19647511nC();
            }
            return new C19618511iW(c0qpv.LIZIZ);
        }
        return intent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget GameDetailIntroItemWidget = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(GameDetailIntroItemWidget, "$this$GameDetailIntroItemWidget");
        return GameDetailIntroItemWidget.connectStore(new C19674411rX("game_intro_expand"), null, AFLambdaS453S0000000_39.get$arr$(19));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ColListWidget colListWidget;
        PureWidget createWidget = (PureWidget) obj;
        Intrinsics.checkNotNullParameter(createWidget, "$this$createWidget");
        if (ColListWidget.class.isInstance(createWidget) && (createWidget instanceof ColListWidget) && (colListWidget = (ColListWidget) createWidget) != null) {
            colListWidget.v = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(24));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget OrderGameDetailInfoItemWidgetV2 = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(OrderGameDetailInfoItemWidgetV2, "$this$OrderGameDetailInfoItemWidgetV2");
        return OrderGameDetailInfoItemWidgetV2.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(26));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget OrderGameDetailInfoItemWidget = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(OrderGameDetailInfoItemWidget, "$this$OrderGameDetailInfoItemWidget");
        return OrderGameDetailInfoItemWidget.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(27));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget OrderGameDetailInfoItemWidgetV3 = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(OrderGameDetailInfoItemWidgetV3, "$this$OrderGameDetailInfoItemWidgetV3");
        return OrderGameDetailInfoItemWidgetV3.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(28));
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InterfaceC19675511ri intent = (InterfaceC19675511ri) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof C0QPV) {
            if (((C0QPV) intent).LIZ) {
                return new C19647511nC();
            }
            return new C19618511iW(0);
        }
        return intent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(31));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(35));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ColListWidget colListWidget;
        PureWidget createWidget = (PureWidget) obj;
        Intrinsics.checkNotNullParameter(createWidget, "$this$createWidget");
        if (ColListWidget.class.isInstance(createWidget) && (createWidget instanceof ColListWidget) && (colListWidget = (ColListWidget) createWidget) != null) {
            colListWidget.v = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        boolean z;
        AbstractC19782212Lh it = (AbstractC19782212Lh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<C0A9T> list = ((GameCPBindRoleListResponse) it.LIZ).a;
        if (list != null) {
            z = !list.isEmpty();
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            ToastUtil.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        } else {
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119822), 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.12kb] */
    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        final File file = (File) obj;
        Intrinsics.checkNotNullParameter(file, "file");
        ?? r2 = new Observer() { // from class: X.12kb
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        };
        String str = C0OY9.LIZ;
        String strLIZ = C0OY9.LIZ(C0OYD.LJJIFFI);
        return C0OY9.LIZIZ(strLIZ, new C19886112ka(file, strLIZ, r2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C19884812kN it = (C19884812kN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.a, "room_unique_key"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        HashSet hashSet = (HashSet) obj;
        hashSet.add("app-beta.snssdk.com");
        hashSet.add("bytecdn.cn");
        hashSet.add("lf1-cdn-tos.bytescm.com");
        hashSet.add("userfeedback-boe.bytedance.net");
        hashSet.add("beta-test-boe.bytedance.net");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        if (((Throwable) obj) instanceof CancellationException) {
            C19527511Li.LIZ(AFLambdaS337S0000000_39.get$arr$(266));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        if (((Throwable) obj) instanceof CancellationException) {
            C19527511Li.LIZ(AFLambdaS337S0000000_39.get$arr$(270));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getSuccessful()) {
            C19836212cX.LIZJ("BDLynxReportModule", "errMsg:ok");
        } else {
            C19836212cX.LIZJ("BDLynxReportModule", "errMsg:fail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        if (AppMonitor.INSTANCE.isAppBackground()) {
            Lazy<InterfaceC19892912lg> lazy = SwitchNetTask.c;
            C19873212iV.LIZ().LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download resource failure： ");
        sb.append(it);
        C444930HQa.LIZIZ("UnslidableResManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        final C12RH it = (C12RH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HamletPool.LIZ(new Runnable() { // from class: X.12Qt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                it.LJ(C1263900isz.LIZ("main", null) / 1048576, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        boolean z;
        InviteFriendResp it = (InviteFriendResp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        LunaApkInfo lunaApkInfo = (LunaApkInfo) obj;
        if (lunaApkInfo != null && lunaApkInfo.a != null && lunaApkInfo.b != null) {
            LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
            if (!Intrinsics.areEqual(lunaApkInfo, LunaDownloadUtils.LJIIIZ)) {
                LunaDownloadUtils.LJIILLIIL();
                LunaDownloadUtils.LJIJ(lunaApkInfo);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCallingPush, resp=");
        sb.append((InviteFriendResp) obj);
        ALog.i("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C19516611Hd UnCollectSnackBar = (C19516611Hd) obj;
        Intrinsics.checkNotNullParameter(UnCollectSnackBar, "$this$UnCollectSnackBar");
        UnCollectSnackBar.LIZ = AFLambdaS354S0000000_2.get$arr$(176);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        C19516311Ha UnCollectSnackBar = (C19516311Ha) obj;
        Intrinsics.checkNotNullParameter(UnCollectSnackBar, "$this$UnCollectSnackBar");
        UnCollectSnackBar.LIZ = get$arr$(243);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C121Z.LIZ[location.ordinal()] == 1) {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C197295121a.LIZ[location.ordinal()] == 1) {
            return 13;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C197296121b.LIZ[location.ordinal()] == 1) {
            return Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C121O.LIZ[location.ordinal()] == 1) {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C197297121c.LIZ[location.ordinal()] == 1) {
            return 13;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C197298121d.LIZ[location.ordinal()] == 1) {
            return Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        float f;
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C197299121e.LIZ[location.ordinal()] == 1) {
            f = 0.5f;
        } else {
            f = 0.0f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentUpdate error ");
        sb.append((Throwable) obj);
        GameCPLogger.LIZJ("GamePromoteCommentViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentUpdate error ");
        sb.append((Throwable) obj);
        GameCPLogger.LIZJ("GamePromoteCommentViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            ToastUtil.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        } else {
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119822), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            ToastUtil.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        } else {
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119822), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String str;
        C11S5 c11s5 = (C11S5) obj;
        if (c11s5.LIZIZ) {
            TokenCert tokenCert = DownloadPauseManager.LIZ;
            DownloadPauseManager.LIZJ = System.currentTimeMillis();
            C19545211Sd c19545211Sd = c11s5.LIZ;
            if (c19545211Sd != null) {
                str = c19545211Sd.LJFF;
            } else {
                str = null;
            }
            DownloadPauseManager.LIZIZ = str;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget InteractionPlayEntranceLayerWidget = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(InteractionPlayEntranceLayerWidget, "$this$InteractionPlayEntranceLayerWidget");
        Context context = InteractionPlayEntranceLayerWidget.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return InteractionPlayEntranceLayerWidget.a1(new InteractionPlayEntranceEffect(context, InteractionPlayEntranceLayerWidget.obtainStore()), get$arr$(187));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget MapPlayEntranceLayerWidget = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(MapPlayEntranceLayerWidget, "$this$MapPlayEntranceLayerWidget");
        Context context = MapPlayEntranceLayerWidget.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return MapPlayEntranceLayerWidget.a1(new MapPlayEntranceEffect(context, MapPlayEntranceLayerWidget.obtainStore()), get$arr$(187));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget MiniGamePlayLaunchButtonWidget = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(MiniGamePlayLaunchButtonWidget, "$this$MiniGamePlayLaunchButtonWidget");
        Context context = MiniGamePlayLaunchButtonWidget.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return MiniGamePlayLaunchButtonWidget.a1(new C19631611kd(context, MiniGamePlayLaunchButtonWidget.obtainStore()), get$arr$(187));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = AnonymousClass1210.LIZ[state.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                i = R.drawable.__res_0x7f0858c8;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = R.drawable.__res_0x7f0858dc;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        RecyclerViewItemWidget TeamPlayEntranceLayerWidget = (RecyclerViewItemWidget) obj;
        Intrinsics.checkNotNullParameter(TeamPlayEntranceLayerWidget, "$this$TeamPlayEntranceLayerWidget");
        Context context = TeamPlayEntranceLayerWidget.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return TeamPlayEntranceLayerWidget.a1(new TeamPlayEntranceEffect(context, TeamPlayEntranceLayerWidget.obtainStore()), get$arr$(187));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = AnonymousClass1211.LIZ[state.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                i = R.color.__res_0x7f060c6f;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = R.color.__res_0x7f060d0c;
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) throws ApiLocalException {
        AbstractC19782212Lh abstractC19782212Lh = (AbstractC19782212Lh) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(((C2525909oM) abstractC19782212Lh.LIZ).a);
        GameCPLogger.LIZJ("queryOrderState", StringBuilderCache.release(sb));
        if (((C2525909oM) abstractC19782212Lh.LIZ).a != 2) {
            return Unit.INSTANCE;
        }
        throw new ApiLocalException(((C2525909oM) abstractC19782212Lh.LIZ).a, new RuntimeException("query pay status, current: paying"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        try {
            if (!GameCenterBase.LJIIIIZZ().LIZIZ && obj != null && (obj instanceof AdDownloadModel)) {
                ((AdDownloadModel) obj).setBizLineType(BizLineType.GAME);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.do.GameCenterDownloader$Companion$adDownloadRouteOutBizTypeCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Object objCreateFailure;
        try {
            objCreateFailure = HostProxy.getHostService().getHostRouteOutCertDataService().LJIIJ((String) obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.do.GameCenterDownloader$Companion$downloadRouteOutCertIdCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C197294120z.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF"));
            }
            throw new NoWhenBranchMatchedException();
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        boolean z;
        Header it = (Header) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getName(), "response-format") && Intrinsics.areEqual(it.getValue(), "protobuf")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C197292120x.LIZ[state.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                i = R.drawable.__res_0x7f0858bf;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = R.drawable.__res_0x7f0858c3;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C197293120y.LIZ[state.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                i = R.color.__res_0x7f060d0c;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = R.color.__res_0x7f060ce7;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Boolean boolValueOf;
        C197526129x it = (C197526129x) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C197525129w c197525129w = it.LIZ;
        Long lValueOf = null;
        if (c197525129w != null) {
            boolValueOf = Boolean.valueOf(c197525129w.LIZ);
        } else {
            boolValueOf = null;
        }
        C197525129w c197525129w2 = it.LIZ;
        if (c197525129w2 != null) {
            lValueOf = Long.valueOf(c197525129w2.LIZIZ);
        }
        if (boolValueOf != null && lValueOf != null) {
            C197525129w c197525129w3 = new C197525129w();
            c197525129w3.LIZ = boolValueOf.booleanValue();
            c197525129w3.LIZIZ = lValueOf.longValue();
            return c197525129w3;
        }
        throw new RuntimeException("data is invalid");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C197291120w.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
            }
            throw new NoWhenBranchMatchedException();
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$203(kotlin.jvm.internal.AFLambdaS397S0000000_39 r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.apibean.LunaDownloadInfoResponse r5 = (com.ss.android.ugc.aweme.apibean.LunaDownloadInfoResponse) r5
            com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils r0 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LIZ
            com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo r4 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJI()
            r3 = 1
            if (r4 == 0) goto L32
            com.ss.android.ugc.aweme.apibean.LunaComplianceInfo r0 = r5.LJJLIIIJLJLI()
            r2 = 0
            if (r0 == 0) goto L30
            java.lang.String r1 = r0.LJIILIIL()
        L16:
            com.ss.android.ugc.aweme.apibean.LunaComplianceInfo r0 = r4.a
            if (r0 == 0) goto L1e
            java.lang.String r2 = r0.LJIILIIL()
        L1e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJFF = r3
            r0 = 0
            com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LIZIZ(r0)
        L2a:
            X.C12OC.LJFF()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            r1 = r2
            goto L16
        L32:
            com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LIZIZ(r3)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS397S0000000_39.invoke$203(kotlin.jvm.internal.AFLambdaS397S0000000_39, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        final C12RH it = (C12RH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VBridgeCallback vBridgeCallback = new VBridgeCallback() { // from class: X.12QR
            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onFailed(int i, String str) {
            }

            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onTimeout() {
            }

            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onSuccess(JSONObject data) {
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObjectOptJSONObject = data.optJSONObject("fps");
                if (jSONObjectOptJSONObject != null) {
                    C12RH c12rh = it;
                    float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("max", 0.0d);
                    float fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("min", 0.0d);
                    float fOptDouble3 = (float) jSONObjectOptJSONObject.optDouble("avg", 0.0d);
                    float fOptDouble4 = (float) jSONObjectOptJSONObject.optDouble("cur", 0.0d);
                    if (!c12rh.LJFF) {
                        QmiHandler.removeCallbacksAndMessages2(c12rh.LJIIIIZZ, null);
                    } else {
                        c12rh.LJIIIIZZ.post(new C12RM(c12rh, fOptDouble4, fOptDouble, fOptDouble2, fOptDouble3));
                    }
                }
            }
        };
        VBridgeManager.call(VBridgeManager.TUNNEL_UNITY, "getUnityPerfData", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("__VB_PARAM_HF__", 1)), vBridgeCallback);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = AnonymousClass1213.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.drawable.__res_0x7f0858f8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.drawable.__res_0x7f0858f1;
            }
        } else {
            i = R.drawable.__res_0x7f0858d5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = AnonymousClass1214.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4 && i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.color.__res_0x7f060c73;
        } else {
            i = R.color.__res_0x7f060d1d;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = AnonymousClass1215.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.drawable.__res_0x7f0858f8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.drawable.__res_0x7f0858f2;
            }
        } else {
            i = R.drawable.__res_0x7f0858d6;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C121A.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.drawable.__res_0x7f0858f8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.drawable.__res_0x7f0858c8;
            }
        } else {
            i = R.drawable.__res_0x7f0858d6;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C121B.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.color.__res_0x7f060c73;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.color.__res_0x7f060c6f;
            }
        } else {
            i = R.color.__res_0x7f060d1d;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = AnonymousClass1219.LIZ[state.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i != 4) {
                return null;
            }
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF"));
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = AnonymousClass1217.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.drawable.__res_0x7f0858f8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.drawable.__res_0x7f0858bf;
            }
        } else {
            i = R.drawable.__res_0x7f0858d6;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = AnonymousClass1218.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.color.__res_0x7f060c73;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.color.__res_0x7f060d0c;
            }
        } else {
            i = R.color.__res_0x7f060d1d;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = AnonymousClass1212.LIZ[state.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i != 4) {
                return null;
            }
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (C121C.LIZ[state.ordinal()] == 1) {
            return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF")));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (C121D.LIZ[state.ordinal()] == 1) {
            return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF")));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (C121E.LIZ[state.ordinal()] == 1) {
            return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF")));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C121J.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.drawable.__res_0x7f0858f8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.drawable.__res_0x7f0858eb;
            }
        } else {
            i = R.drawable.__res_0x7f0858d5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C121K.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.color.__res_0x7f060c73;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.color.__res_0x7f060c6f;
            }
        } else {
            i = R.color.__res_0x7f060d1d;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C121L.LIZ[state.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return null;
        }
        return 13;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C121M.LIZ[state.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return null;
        }
        return Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C121F.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.drawable.__res_0x7f0858f8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.drawable.__res_0x7f0858ea;
            }
        } else {
            i = R.drawable.__res_0x7f0858d5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C121G.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    i = R.color.__res_0x7f060c73;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.color.__res_0x7f060d0c;
            }
        } else {
            i = R.color.__res_0x7f060d1d;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C121H.LIZ[state.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return null;
        }
        return 13;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseBtnConfig.State state = (AudienceReverseBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C121I.LIZ[state.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return null;
        }
        return Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C197288120t.LIZ[state.ordinal()];
        if (i != 1 && i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return Integer.valueOf(R.drawable.__res_0x7f0858c3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        int i2 = C121W.LIZ[location.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                i = R.drawable.__res_0x7f082175;
                if (i2 != 3 && i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.drawable.__res_0x7f082174;
            }
        } else {
            i = R.drawable.__res_0x7f0858d5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        int i = C121P.LIZ[location.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        return Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i2 = C197289120u.LIZ[state.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                i = R.color.__res_0x7f060cd2;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = R.color.__res_0x7f060ce7;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        int i2 = C121X.LIZ[location.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        i = R.drawable.__res_0x7f082175;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = R.drawable.__res_0x7f0858ef;
                }
            } else {
                i = R.drawable.__res_0x7f0858ee;
            }
        } else {
            i = R.drawable.__res_0x7f0858d5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int iLIZ;
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        int i = C121V.LIZ[location.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iLIZ = C197275120g.LIZ(R.color.__res_0x7f060c6f);
            }
        } else {
            iLIZ = -1;
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int i;
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        int i2 = C121Y.LIZ[location.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        i = R.drawable.__res_0x7f082175;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = R.drawable.__res_0x7f0858ed;
                }
            } else {
                i = R.drawable.__res_0x7f0858ec;
            }
        } else {
            i = R.drawable.__res_0x7f0858d5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int iLIZ;
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        int i = C121Q.LIZ[location.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iLIZ = C197275120g.LIZ(R.color.__res_0x7f060cd1);
            }
        } else {
            iLIZ = -1;
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C121S.LIZ[location.ordinal()] == 1) {
            return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF")));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C121T.LIZ[location.ordinal()] == 1) {
            return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF")));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReverseUnsupportBtnConfig.Location location = (AudienceReverseUnsupportBtnConfig.Location) obj;
        Intrinsics.checkNotNullParameter(location, "location");
        if (C121U.LIZ[location.ordinal()] == 1) {
            return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF")));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commitScore fail. error: ");
        sb.append(th);
        GameCPLogger.LIZJ("GamePromoteCommentViewModel", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(th);
        ToastUtil.LIZIZ(C19713611xr.LIZLLL(th), 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ReducerCombineContext reducerCombineContext = (ReducerCombineContext) obj;
        Intrinsics.checkNotNullParameter(reducerCombineContext, "<this>");
        reducerCombineContext.LIZ.put(Reflection.getOrCreateKotlinClass(C19634611l7.class), new ALambdaS452S0000000_39(0));
        reducerCombineContext.LIZ.put(Reflection.getOrCreateKotlinClass(C19634411l5.class), new ALambdaS452S0000000_39(1));
        reducerCombineContext.LIZ.put(Reflection.getOrCreateKotlinClass(C19634311l4.class), new ALambdaS452S0000000_39(2));
        return reducerCombineContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        BaseGameDetailWidget afterLoad = (BaseGameDetailWidget) obj;
        Intrinsics.checkNotNullParameter(afterLoad, "$this$afterLoad");
        afterLoad.bindState(new C19674411rX("nav_tab_info_list"), new C19657511oo(CollectionsKt__CollectionsKt.emptyList()));
        afterLoad.connectStore(C19625611jf.LIZ(), null, AFLambdaS453S0000000_39.get$arr$(23));
        ((InterfaceC19618411iV) afterLoad.useState(new C19674411rX("audience_game_detail_center_props_state"), new C19656411od(null)).getFirst()).LIZ(afterLoad, new ALambdaS923S0100000_39(afterLoad, (BaseGameDetailWidget<C19657411on>) BalanceExecutionNormalLow.ID));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String jSONString;
        List<C438450H1c> list = AccessibilityUploadManager.LIZIZ;
        if (!((ArrayList) list).isEmpty()) {
            UploadApi uploadApi = (UploadApi) LiveClient.get().getService(UploadApi.class);
            long j = AccessibilityUploadManager.LJFF;
            try {
                jSONString = JsonUtil.toJSONString(list);
                Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.acc9.acc17", "tutjstr", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("AccessibilityUpload", O.C("turn to json failed :  ", e.getMessage()));
                jSONString = "";
            }
            uploadApi.foreAppUpload(j, jSONString).subscribe(new AConsumerS126S0100000_39((Function1) get$arr$(154), 93), new AConsumerS126S0100000_39(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility.AccessibilityUploadManager$upload$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    ALogger.e("AccessibilityUpload", th.getStackTrace().toString());
                    return Unit.INSTANCE;
                }
            }, 93));
        }
        AccessibilityUploadManager accessibilityUploadManager = AccessibilityUploadManager.LIZ;
        ((ArrayList) AccessibilityUploadManager.LIZIZ).clear();
        AccessibilityUploadManager.LIZJ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) throws JSONException {
        C12HE appInfo;
        JSONObject jSONObject = (JSONObject) obj;
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null && (appInfo = interfaceC19768712GcLIZ.getAppInfo()) != null) {
            jSONObject.put("code", 1);
            jSONObject.put(Constants.APP_ID, appInfo.LIZJ());
            jSONObject.put("full_name", appInfo.LIZ());
            jSONObject.put("version_name", appInfo.LJ());
            jSONObject.put("version_code", appInfo.LIZLLL());
            jSONObject.put("cpu_abi", appInfo.LJI());
            jSONObject.put("outertest_sdk_version", "0.2.43-alpha.1.1-bugfix");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C197276120h.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF")));
            }
            throw new NoWhenBranchMatchedException();
        }
        return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFEEF1")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C197273120e.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF")));
            }
            throw new NoWhenBranchMatchedException();
        }
        return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        AudienceReserveSmallBtnConfig.State state = (AudienceReserveSmallBtnConfig.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C197277120i.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF")));
            }
            throw new NoWhenBranchMatchedException();
        }
        return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        WorldMetaData worldMetaData = (WorldMetaData) obj;
        if (worldMetaData == null) {
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZIZ("WorldTestActivity", "getWorldMeta failed");
        } else {
            String apkVersion = worldMetaData.getApkVersion();
            final String apkMd5 = worldMetaData.getApkMd5();
            String apkUrl = worldMetaData.getApkUrl();
            Lazy lazy2 = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadSCEngine, apkVersion:");
            sb.append(apkVersion);
            sb.append(", apkMd5:");
            sb.append(apkMd5);
            sb.append(", apkUrl:");
            sb.append(apkUrl);
            LogUtil.LIZ("SCEngineLoader", StringBuilderCache.release(sb));
            C12R8.LIZ.LJI();
            WorldTechMonitor.setPreload(true);
            final C12Q4 c12q4 = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            final Object[] objArr2 = 0 == true ? 1 : 0;
            C12QZ.LIZLLL(null, new C12Q4<C12Q5>() { // from class: com.ss.android.ugc.aweme.hamlet.impl.world.SCEngineLoader$preloadSCEngine$1
                @Override // X.C12Q4
                public final void LIZ(C12Q5 c12q5) {
                    Lazy lazy3 = LogUtil.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preloadSCEngine, prepareSCApk result:");
                    sb2.append(c12q5);
                    LogUtil.LIZ("SCEngineLoader", StringBuilderCache.release(sb2));
                    C12Q4<C12Q5> c12q42 = c12q4;
                    if (c12q42 != null) {
                        c12q42.LIZ(c12q5);
                    }
                    String str = c12q5.LIZ;
                    if (str != null) {
                        String str2 = apkMd5;
                        NotificationInfo notificationInfo = objArr;
                        final InterfaceC19795812Qn interfaceC19795812Qn = objArr2;
                        final AFLambdaS397S0000000_39 aFLambdaS397S0000000_392 = AFLambdaS397S0000000_39.get$arr$(217);
                        if (str.length() == 0) {
                            LogUtil.LIZIZ("SCEngineLoader", "preloadSCEnv, apkPath empty");
                            if (aFLambdaS397S0000000_392 != null) {
                                aFLambdaS397S0000000_392.invoke(Boolean.FALSE);
                                return;
                            }
                            return;
                        }
                        if (!new File(str).exists()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("preloadSCEnv, apkPath not exists:");
                            sb3.append(str);
                            LogUtil.LIZIZ("SCEngineLoader", StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("apkPath not exists:");
                            sb4.append(str);
                            WorldTechMonitor.monitorException("preloadSCEnv", StringBuilderCache.release(sb4));
                            if (aFLambdaS397S0000000_392 == null) {
                                return;
                            }
                            aFLambdaS397S0000000_392.invoke(Boolean.FALSE);
                            return;
                        }
                        SCXMgr sCXMgr = SCXMgr.LIZ;
                        ISCXGameProxy iSCXGameProxyLIZIZ = sCXMgr.LIZIZ("SC");
                        if (iSCXGameProxyLIZIZ != null && iSCXGameProxyLIZIZ.LIZ.compareTo(ISCXGameProxy.State.INITIALIZING) >= 0) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("preloadSCEnv abort, curState:");
                            sb5.append(iSCXGameProxyLIZIZ.LIZ);
                            sb5.append(' ');
                            LogUtil.LIZIZ("SCEngineLoader", StringBuilderCache.release(sb5));
                            if (aFLambdaS397S0000000_392 == null) {
                                return;
                            }
                            aFLambdaS397S0000000_392.invoke(Boolean.FALSE);
                            return;
                        }
                        sCXMgr.LIZ(null, C12QZ.LIZJ(str, str2, notificationInfo), new InterfaceC19796912Qy() { // from class: X.12Qb
                            @Override // X.InterfaceC19796912Qy
                            public final void LIZ(ISCXGameProxy gameEngineProxy) {
                                Intrinsics.checkNotNullParameter(gameEngineProxy, "gameEngineProxy");
                                Lazy lazy4 = LogUtil.LIZ;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("preloadSCEnv createEngine success -->");
                                sb6.append(gameEngineProxy);
                                LogUtil.LIZ("SCEngineLoader", StringBuilderCache.release(sb6));
                                Function1<Boolean, Unit> function1 = aFLambdaS397S0000000_392;
                                if (function1 != null) {
                                    function1.invoke(Boolean.TRUE);
                                }
                                final InterfaceC19795812Qn interfaceC19795812Qn2 = interfaceC19795812Qn;
                                gameEngineProxy.LIZJ = new InterfaceC19796712Qw() { // from class: X.12Qi
                                    @Override // X.InterfaceC19795812Qn
                                    public final void LIZIZ(SCXError error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        C19795612Ql.LIZ(error);
                                        InterfaceC19795812Qn interfaceC19795812Qn3 = interfaceC19795812Qn2;
                                        if (interfaceC19795812Qn3 != null) {
                                            interfaceC19795812Qn3.LIZIZ(error);
                                        }
                                    }

                                    @Override // X.InterfaceC19796712Qw, X.InterfaceC19795812Qn
                                    public void onEvent(C12QG event) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        C19795612Ql.onEvent(this, event);
                                        InterfaceC19795812Qn interfaceC19795812Qn3 = interfaceC19795812Qn2;
                                        if (interfaceC19795812Qn3 != null) {
                                            interfaceC19795812Qn3.onEvent(event);
                                        }
                                    }

                                    @Override // X.InterfaceC19795812Qn
                                    public final void LIZJ(ISCXGameProxy.State state) {
                                        Intrinsics.checkNotNullParameter(state, "state");
                                        C19795612Ql.LIZJ(state);
                                        int i = C19761412Dh.LIZ[state.ordinal()];
                                        if (i != 1) {
                                            if (i == 2 || i == 3 || i == 4) {
                                                WorldTechMonitor.setPreload(false);
                                            }
                                        } else {
                                            ISCXGameProxy iSCXGameProxyLIZIZ2 = SCXMgr.LIZ.LIZIZ("SC");
                                            if (iSCXGameProxyLIZIZ2 != null) {
                                                iSCXGameProxyLIZIZ2.LJIILL();
                                            }
                                        }
                                        InterfaceC19795812Qn interfaceC19795812Qn3 = interfaceC19795812Qn2;
                                        if (interfaceC19795812Qn3 != null) {
                                            interfaceC19795812Qn3.LIZJ(state);
                                        }
                                    }

                                    @Override // X.InterfaceC19795812Qn
                                    public final void LIZ(String status, SCXError sCXError, JSONObject jSONObject) {
                                        Intrinsics.checkNotNullParameter(status, "status");
                                        C19795612Ql.LIZIZ(status, jSONObject);
                                        InterfaceC19795812Qn interfaceC19795812Qn3 = interfaceC19795812Qn2;
                                        if (interfaceC19795812Qn3 != null) {
                                            interfaceC19795812Qn3.LIZ(status, sCXError, jSONObject);
                                        }
                                    }
                                };
                            }

                            @Override // X.InterfaceC19796912Qy
                            public final void LIZIZ(SCXError error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                String strLIZLLL = C19800512Si.LIZLLL(error);
                                Lazy lazy4 = LogUtil.LIZ;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("preloadSCApk createGameEngine failed, error:");
                                sb6.append(strLIZLLL);
                                LogUtil.LIZIZ("SCEngineLoader", StringBuilderCache.release(sb6));
                                Function1<Boolean, Unit> function1 = aFLambdaS397S0000000_392;
                                if (function1 != null) {
                                    function1.invoke(Boolean.FALSE);
                                }
                            }
                        });
                    }
                }
            }, apkVersion, apkMd5, apkUrl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        String strLIZIZ;
        C964300b5l c964300b5lLIZLLL;
        String strLIZ;
        if (((Boolean) obj).booleanValue()) {
            boolean z = UpdateGrayApkPreDownloadHelper.LIZ;
            UpdateManager.LIZ.getClass();
            int iLJII = UpdateManager.LJII();
            UpdateGrayApkPreDownloadHelper.LIZIZ = false;
            UpdateGrayApkPreDownloadHelper.LIZJ = iLJII;
            C964300b5l c964300b5lLIZLLL2 = UpdateManager.LIZLLL();
            if (c964300b5lLIZLLL2 != null && (strLIZIZ = c964300b5lLIZLLL2.LIZIZ()) != null && strLIZIZ.length() != 0 && (c964300b5lLIZLLL = UpdateManager.LIZLLL()) != null && (strLIZ = c964300b5lLIZLLL.LIZ()) != null && strLIZ.length() != 0) {
                UpdateLogKt.LIZLLL("tryPreDownloadGrayApk diffDownload");
                ((C12F3) UpdateGrayApkPreDownloadHelper.LJFF.getValue()).LIZ();
            } else {
                UpdateLogKt.LIZLLL("tryPreDownloadGrayApk fullDownload");
                ((C12F3) UpdateGrayApkPreDownloadHelper.LJFF.getValue()).LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.11Qo, X.11SW] */
    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Long hasGamePromote;
        String str;
        ToolbarGameInfo toolbarGameInfo;
        Lambda lambda = GamePromoteManager.LIZ;
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null && (hasGamePromote = roomLIZJ.getHasGamePromote()) != null && hasGamePromote.longValue() == 1) {
            ?? r1 = new InterfaceC19541111Qo<String>() { // from class: X.11SW
                @Override // X.InterfaceC19541111Qo
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void onResult(final String str2) {
                    if (!TextUtils.isEmpty(str2)) {
                        C19540711Qk.LIZ.LJ(HostProxy.getHostService().getHostContext().getAppContext(), "download_finished", new C11N9() { // from class: X.11SV
                            @Override // X.C11N9
                            public final void LIZ(JSONObject jSONObject) {
                            }

                            @Override // X.C11N9
                            public final void LIZIZ(List<C19545211Sd> downloadList) {
                                Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                                for (C19545211Sd c19545211Sd : downloadList) {
                                    if (Intrinsics.areEqual(str2, c19545211Sd.LJIIJ) && !C19545111Sc.LIZIZ(c19545211Sd.LJJLIIIJJIZ)) {
                                        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                                        if (interfaceC19606011gV != null) {
                                            String str3 = str2;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            interfaceC19606011gV.showInstallIntroCard("", str3, false);
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        });
                    }
                }
            };
            if (C19607811gn.LIZ.getValue().LJIIJJI()) {
                List<ToolbarGameInfo> gameInfoList = roomLIZJ.getGameInfoList();
                if (gameInfoList != null && (toolbarGameInfo = gameInfoList.get(0)) != null) {
                    str = toolbarGameInfo.gameId;
                } else {
                    str = null;
                }
                r1.onResult(str);
            } else {
                GamePromoteManager.LIZLLL(r1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        int iIntValue;
        boolean zBooleanValue;
        int iIntValue2;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        AbstractC19782212Lh abstractC19782212Lh = (AbstractC19782212Lh) obj;
        IHostLiveService liveService = HostProxy.getHostService().getLiveService();
        Integer num = ((C2530209p3) abstractC19782212Lh.LIZ).a;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Boolean bool = ((C2530209p3) abstractC19782212Lh.LIZ).c;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Integer num2 = ((C2530209p3) abstractC19782212Lh.LIZ).b;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Boolean bool2 = ((C2530209p3) abstractC19782212Lh.LIZ).d;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        Boolean bool3 = ((C2530209p3) abstractC19782212Lh.LIZ).e;
        if (bool3 != null) {
            zBooleanValue3 = bool3.booleanValue();
        } else {
            zBooleanValue3 = false;
        }
        liveService.updateAnchorFloatBallDownloadData(iIntValue, zBooleanValue, iIntValue2, zBooleanValue2, zBooleanValue3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        Object obj2;
        String str;
        Object obj3;
        Map<String, Object> map;
        Map<String, Object> map2;
        GamecpSubscriberJsEvent gamecpSubscriberJsEvent = (GamecpSubscriberJsEvent) obj;
        Object obj4 = null;
        if (gamecpSubscriberJsEvent != null && (map2 = gamecpSubscriberJsEvent.LIZIZ) != null) {
            obj2 = map2.get("page");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        if (gamecpSubscriberJsEvent != null && (map = gamecpSubscriberJsEvent.LIZIZ) != null) {
            obj3 = map.get("open");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof Boolean) {
            obj4 = obj3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到事件: page=");
        sb.append(str);
        sb.append(", open=");
        sb.append(obj4);
        GameCPLogger.LIZ("InstantLynxPage", StringBuilderCache.release(sb));
        Lazy lazy = GameInstantLynxPageHelper.LIZ;
        if (str != null) {
            if (Intrinsics.areEqual(obj4, Boolean.TRUE)) {
                Integer num = (Integer) GameInstantLynxPageHelper.LIZ().get(str);
                if (num != null) {
                    GameInstantLynxPageHelper.LIZ().put(str, Integer.valueOf(num.intValue() + 1));
                } else {
                    GameInstantLynxPageHelper.LIZ().put(str, 1);
                }
            } else {
                Integer num2 = (Integer) GameInstantLynxPageHelper.LIZ().get(str);
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    if (iIntValue > 1) {
                        GameInstantLynxPageHelper.LIZ().put(str, Integer.valueOf(iIntValue - 1));
                    } else {
                        GameInstantLynxPageHelper.LIZ().remove(str);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        ISCXGameProxy.State state;
        boolean z;
        WorldActivity worldActivity;
        Boolean bool = (Boolean) obj;
        ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            state = iSCXGameProxyLIZIZ.LIZ;
        } else {
            state = null;
        }
        if (state != ISCXGameProxy.State.INITIALIZED && state != ISCXGameProxy.State.PRELOADED && state != ISCXGameProxy.State.PLAYING && state != ISCXGameProxy.State.PAUSED) {
            z = false;
        } else {
            z = true;
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppEnterBackgroundOb, isInBackground:");
        sb.append(bool);
        sb.append(", engineProxy:");
        sb.append(iSCXGameProxyLIZIZ);
        sb.append(", readyToPlay:");
        sb.append(z);
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(bool);
        WorldActivityManager.LJIIIZ = bool.booleanValue();
        C12QL.LIZ("appBackgroundChange", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isBackground", Boolean.valueOf(bool.booleanValue()))), null);
        if (bool.booleanValue()) {
            WorldActivityManager.LJIIJ = z;
            if (C19762912Dw.LIZLLL()) {
                C19762912Dw.LJIIIIZZ(true, null);
                LogUtil.LIZ("WorldActivity", "stopRecording in background.");
            }
            WorldActivityManager.LJIIIZ();
            WorldActivity worldActivity2 = WorldActivityManager.LJIIJJI;
            if (worldActivity2 != null) {
                worldActivity2.Y3();
            }
            LogUtil.LIZ("MessageManger", "stopMessage");
            C1602880rhj c1602880rhj = C12RX.LIZ;
            if (c1602880rhj != null) {
                c1602880rhj.stopMessage(false);
            }
        } else {
            LogUtil.LIZ("WorldActivity", "App back foreground, engine resume");
            if (iSCXGameProxyLIZIZ != null) {
                iSCXGameProxyLIZIZ.LJIJ();
            }
            if (WorldActivityManager.LJFF && (worldActivity = WorldActivityManager.LJIIJJI) != null && worldActivity.i == null) {
                worldActivity.i = DuxToastV2.LJ(DuxToastV2.INSTANCE, worldActivity, null, true, true, null, 50);
            }
            if (WorldActivityManager.LJIIJ && !z) {
                LogUtil.LJI("WorldActivity", "detected engine might be released when in background, restart game");
                WorldTechMonitor.monitorException("EngineReleasedWhenInBackground", "detected engine might be released when in background, restart game");
                WorldActivityManager.LJI(null, null, null, null, null);
            }
            C12R8.LJIILIIL();
            C12RX.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("downloadList");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("appad");
                DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
                C19545211Sd c19545211SdLJIIIZ = DownloadInfoFactory.LJIIIZ(jSONObjectOptJSONObject2);
                if (c19545211SdLJIIIZ != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("status");
                    if (strOptString != null) {
                        switch (strOptString.hashCode()) {
                            case -859291063:
                                if (strOptString.equals("download_finished")) {
                                    c19545211SdLJIIIZ.LJJZZIII = 3;
                                    break;
                                }
                                break;
                            case 15960733:
                                if (strOptString.equals("download_active")) {
                                    c19545211SdLJIIIZ.LJJZZIII = 1;
                                    break;
                                }
                                break;
                            case 29046650:
                                if (strOptString.equals("installed")) {
                                    c19545211SdLJIIIZ.LJJZZIII = 6;
                                    break;
                                }
                                break;
                            case 156934100:
                                if (strOptString.equals("download_failed")) {
                                    c19545211SdLJIIIZ.LJJZZIII = 5;
                                    break;
                                }
                                break;
                            case 443589829:
                                if (strOptString.equals("download_paused")) {
                                    c19545211SdLJIIIZ.LJJZZIII = 2;
                                    break;
                                }
                                break;
                        }
                    }
                    arrayList.add(c19545211SdLJIIIZ);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.11gR] */
    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, Object obj) {
        InstallGuideFloatWindowManager.LIZ.getClass();
        AbstractC19599511fS abstractC19599511fSLIZ = C19615311i0.LIZ();
        if (abstractC19599511fSLIZ != null) {
            abstractC19599511fSLIZ.LIZ();
        }
        InstallGuideView installGuideView = new InstallGuideView(InstallGuideFloatWindowManager.LIZIZ(), new InterfaceC13430057h() { // from class: X.11gR
            @Override // X.InterfaceC13430057h
            public final void onClose() {
                AbstractC19599511fS abstractC19599511fSLIZ2 = C19615311i0.LIZ();
                if (abstractC19599511fSLIZ2 != null) {
                    abstractC19599511fSLIZ2.LIZ();
                }
            }
        });
        int iLIZIZ = C826900WPd.LIZIZ(245.0f);
        int iLIZIZ2 = C826900WPd.LIZIZ(261.0f);
        C19615411i1 c19615411i1 = new C19615411i1(C826900WPd.LIZLLL());
        c19615411i1.LIZIZ = installGuideView;
        c19615411i1.LIZJ = iLIZIZ;
        c19615411i1.LIZLLL = iLIZIZ2;
        c19615411i1.LJ = C826900WPd.LJIIIIZZ() - iLIZIZ;
        c19615411i1.LJFF = (C826900WPd.LJII() / 2) - (iLIZIZ2 / 2);
        c19615411i1.LJIIJJI = "install_guide";
        c19615411i1.LJI = 3;
        c19615411i1.LJII = 0;
        c19615411i1.LJIIIIZZ = 0;
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        c19615411i1.LJIIIZ = 300L;
        c19615411i1.LJIIJ = accelerateDecelerateInterpolator;
        c19615411i1.LJIIL = true;
        c19615411i1.LJIILIIL = true;
        HashMap map = (HashMap) C19615311i0.LIZ;
        if (!map.containsKey(c19615411i1.LJIIJJI) && c19615411i1.LIZIZ != null) {
            map.put(c19615411i1.LJIIJJI, new C12UY(c19615411i1));
        }
        AbstractC19599511fS abstractC19599511fSLIZ2 = C19615311i0.LIZ();
        if (abstractC19599511fSLIZ2 != null) {
            abstractC19599511fSLIZ2.LIZJ();
        }
        InstallGuideFloatWindowManager.LIZIZ = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GamePromoteTrack.LIZIZ(linkedHashMap);
        C19552811Vb.LJI("livesdk_mini_game_window_show", new String[]{"Room", "PageSourceLog"}, linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$95(kotlin.jvm.internal.AFLambdaS397S0000000_39 r12, java.lang.Object r13) {
        /*
            X.11S5 r13 = (X.C11S5) r13
            boolean r0 = r13.LIZIZ
            if (r0 == 0) goto Lc8
            kotlin.Lazy r0 = com.bytedance.android.gamecp.business.micro.MicroGameManager.LIZ
            X.11Sd r6 = r13.LIZ
            java.lang.String r1 = "MicroGameManager"
            java.lang.String r0 = "showToast"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r1, r0)
            r5 = 0
            r4 = 1
            if (r6 == 0) goto L5c
            java.lang.String r0 = r6.LJJJZ
            boolean r0 = com.bytedance.android.gamecp.business.micro.MicroGameManager.LJFF(r6, r0)
            java.lang.String r3 = "micro_game_show_toast_key"
            if (r0 == 0) goto L5c
            int r0 = r6.LJJZZIII
            if (r0 != 0) goto L5c
            java.lang.String r2 = r6.LJIIJ
            if (r2 == 0) goto L3f
            com.bytedance.keva.Keva r1 = com.bytedance.android.gamecp.business.micro.MicroGameManager.LIZ()
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.getBoolean(r0, r5)
            if (r0 != 0) goto L5c
        L3f:
            r0 = 2131834272(0x7f1135a0, float:1.930165E38)
            com.bytedance.android.gamecp.common.utils.ToastUtil.LIZ(r0)
            java.lang.String r2 = r6.LJIIJ
            com.bytedance.keva.Keva r1 = com.bytedance.android.gamecp.business.micro.MicroGameManager.LIZ()
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.storeBoolean(r0, r4)
        L5c:
            X.11Sd r6 = r13.LIZ
            if (r6 == 0) goto Lc8
            int r1 = r6.LJJZZIII
            if (r1 == 0) goto L67
            r0 = 7
            if (r1 != r0) goto Lc8
        L67:
            com.bytedance.android.gamecp.business.floatwindow.installguide.InstallGuideFloatWindowManager r0 = com.bytedance.android.gamecp.business.floatwindow.installguide.InstallGuideFloatWindowManager.LIZ
            r0.getClass()
            X.11Tl r5 = X.C11U6.LIZIZ()
            kotlin.Lazy r0 = com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient.LIZ
            java.lang.Class<com.bytedance.android.gamecp.business.api.GamePromoteApi> r0 = com.bytedance.android.gamecp.business.api.GamePromoteApi.class
            java.lang.Object r7 = com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient.LIZ(r0)
            com.bytedance.android.gamecp.business.api.GamePromoteApi r7 = (com.bytedance.android.gamecp.business.api.GamePromoteApi) r7
            java.lang.String r8 = r5.LIZ()
            boolean r0 = r5.LIZLLL()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r5.LIZJ()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            java.lang.String r11 = r6.LJIIJ
            java.lang.String r12 = r6.LJJJJJ
            double r0 = r6.LJJLIIIJ
            long r2 = (long) r0
            java.lang.Long r13 = java.lang.Long.valueOf(r2)
            io.reactivex.Observable r1 = r7.getFloatWindowInstallGuideInfo(r8, r9, r10, r11, r12, r13)
            Y.AConsumerS191S0000000_39 r0 = X.C19613911hm.LIZ
            X.0sS1 r0 = new X.0sS1
            r0.<init>()
            io.reactivex.Observable r4 = r1.compose(r0)
            kotlin.jvm.internal.ALambdaS512S0200000_39 r1 = new kotlin.jvm.internal.ALambdaS512S0200000_39
            r0 = 16
            r1.<init>(r5, r6, r0)
            Y.AConsumerS126S0100000_39 r3 = new Y.AConsumerS126S0100000_39
            r0 = 25
            r3.<init>(r1, r0)
            r0 = 15
            kotlin.jvm.internal.AFLambdaS395S0000000_37 r2 = kotlin.jvm.internal.AFLambdaS395S0000000_37.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS395S0000000_37 r2 = (kotlin.jvm.internal.AFLambdaS395S0000000_37) r2
            Y.AConsumerS126S0100000_39 r1 = new Y.AConsumerS126S0100000_39
            r0 = 25
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
        Lc8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS397S0000000_39.invoke$95(kotlin.jvm.internal.AFLambdaS397S0000000_39, java.lang.Object):java.lang.Object");
    }
}
