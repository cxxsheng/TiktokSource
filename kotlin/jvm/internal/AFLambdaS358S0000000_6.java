package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.C0BXW;
import X.C0C07;
import X.C0C3E;
import X.C0C58;
import X.C0C7H;
import X.C0C8B;
import X.C0CB7;
import X.C0CF8;
import X.C0CF9;
import X.C0CHQ;
import X.C0CJ0;
import X.C0CLG;
import X.C1181120gjT;
import X.C12M5;
import X.C1360670lP4;
import X.C1428350nAE;
import X.C1484260ocP;
import X.C1485580oeX;
import X.C1579790r6U;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C16JU;
import X.C18485075s;
import X.C1EWD;
import X.C21198317qk;
import X.C2359291HGy;
import X.C2585009xt;
import X.C268930AZc;
import X.C274780Aj3;
import X.C282060Aun;
import X.C288390BBy;
import X.C288400BBz;
import X.C289910BHu;
import X.C292570BSa;
import X.C293730BWm;
import X.C294900BaP;
import X.C295190Bas;
import X.C295200Bat;
import X.C303170Bnk;
import X.C307790BvC;
import X.C307980BvV;
import X.C308370Bw8;
import X.C308500BwL;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C311230C1u;
import X.C311320C2d;
import X.C312210C5o;
import X.C312460C6n;
import X.C779860Ubl;
import X.C817760Vvn;
import X.C936910aNa;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1444510naI;
import X.InterfaceC1445020nb7;
import X.InterfaceC292650BSi;
import X.InterfaceC699930RQu;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkMicJsBridgeHelper;
import com.bytedance.android.live.liveinteract.plantform.utils.PublicStreamPlayState;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper$getWrdsObservableForJoinChannel$1;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper$getWrdsObservableForUpdatePosition$1;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.impl.interceptor.DSLimitInterceptor;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager;
import com.bytedance.android.livesdk.chatroom.model.ButtonInfo;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue;
import com.bytedance.android.livesdk.chatroom.model.MicDressButton;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.chatroom.utils.LivePreLoadMoreStrategy;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.utils.CommentControlSwitchHelper;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.microom.MicRoomAudienceTimeControlWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.RoomDrawUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.verify.TicketSubmitApi;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeUserStatistics;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.collect.component.DitoLabel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.social.relation.HorizontalGestureFixRecyclerView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class AFLambdaS358S0000000_6 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(302);
    public final int $t;

    public static AFLambdaS358S0000000_6 get$arr$(int i) {
        AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = (AFLambdaS358S0000000_6) arr$.get(i);
        if (aFLambdaS358S0000000_6 != null) {
            return aFLambdaS358S0000000_6;
        }
        arr$.compareAndSet(i, null, new AFLambdaS358S0000000_6(i));
        return (AFLambdaS358S0000000_6) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS358S0000000_6(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Boolean.valueOf(obj instanceof C0BXW);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        LinkSecurityManager.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ((Runnable) obj).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Boolean.valueOf(obj instanceof C293730BWm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Boolean.valueOf(obj instanceof C293730BWm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C0CJ0 it = (C0CJ0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C0CJ0 it = (C0CJ0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof RecyclerView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJ(it, LinkWRDSHelper.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String strLIZIZ;
        Throwable th = (Throwable) obj;
        if (th != null) {
            strLIZIZ = C1428350nAE.LIZIZ(th);
        } else {
            strLIZIZ = null;
        }
        ToastUtil.centerToast(strLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e("GuestLinkWidget", "observeChannelInfoUpdate", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e("BaseGuestLinkMainPageDialog", "renderChannelInfo", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e("RtcManager", "invoke client invalidateSei error!!");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJ(it, LinkWRDSHelper.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJ(it, LinkWRDSHelper.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C312460C6n.LIZ("sendSelfSignal failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C312460C6n.LIZ("sendSelfSignal failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C312460C6n.LIZ("sendSelfSignal failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.w(ChatMatchViewModel.x, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isNormalUser());
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isNormalUser());
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setEnableInvite(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C268930AZc.LIZJ("PreviewAnchorShelfContextService", "request pre/app/start success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ToastUtil.centerToast(R.string.__res_0x7f11b35d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Intrinsics.checkNotNullParameter((C282060Aun) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LiveInnerIndependentManager.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Integer num = (Integer) obj;
        int i = LivePreLoadMoreStrategy.LIZ;
        Intrinsics.checkNotNull(num);
        LivePreLoadMoreStrategy.LIZJ = num.intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof RecyclerView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        InterfaceC1444510naI it = (InterfaceC1444510naI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.GP(LiveMode.MEDIA);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Boolean.valueOf(!Lists.isEmpty((List) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e("PSOperatePanel", "get user mark status error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e("KtvRoomContainerBaseWidget", String.valueOf((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return C295200Bat.LIZJ((int) ((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJ(it, LinkWRDSHelper.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJ(it, LinkWRDSHelper.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e(MicRoomAudienceTimeControlWidget.f, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e(MicRoomAudienceTimeControlWidget.f, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e(MicRoomAudienceTimeControlWidget.f, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e(MicRoomAudienceTimeControlWidget.f, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e(MicRoomAudienceTimeControlWidget.f, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e(MicRoomAudienceTimeControlWidget.f, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof RecyclerView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        DitoLabel it = (DitoLabel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String simpleName = ((Activity) obj).getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        HashSet hashSet = (HashSet) obj;
        if (hashSet != null) {
            hashSet.clear();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C16JU it = (C16JU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e("XPlayPerfPanelView", ((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new HorizontalGestureFixRecyclerView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.optString("search_id", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.optString("search_result_id", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ViewPager);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ToastUtil.centerToast(R.string.__res_0x7f11a2bd);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        return Boolean.valueOf(view instanceof RecyclerView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e("KtvDigitAvatar", "getAvatarAuditResult失败", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof RecyclerView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LinkWRDSHelper.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        InteractiveSongContext.x.getClass();
        InteractiveSongContext.z.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ViewPager);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isNormalUser());
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isNormalUser());
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setEnableInvite(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        return Boolean.valueOf(view instanceof RecyclerView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isNormalUser());
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isNormalUser());
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig.Friend it = (IMiddlewareHostSocial.InviteFriendsConfig.Friend) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.e("RtcManager", "invoke client invalidateSei error!!");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C0CJ0 it = (C0CJ0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C0CJ0 it = (C0CJ0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ToastUtil.centerToast(R.string.__res_0x7f11b13d);
        C0CF9.LIZ((Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        JSONArray jSONArray = (JSONArray) obj;
        Intrinsics.checkNotNull(jSONArray);
        LinkMicJsBridgeHelper.LIZIZ(jSONArray);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        ALogger.e("[PaidQueue]", String.valueOf(Unit.INSTANCE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPunchInfo failed ");
        sb.append(((Throwable) obj).getMessage());
        C312460C6n.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query_user failed ");
        sb.append((Throwable) obj);
        ALogger.e("interact_emoji", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("GuestLinkApiManager", "guestLinkSendSignal failed", th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Single singleCreate = Single.create(new LinkWRDSHelper$getWrdsObservableForJoinChannel$1(it, LinkWRDSHelper.LIZIZ()));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Single singleCreate = Single.create(new LinkWRDSHelper$getWrdsObservableForJoinChannel$1(it, LinkWRDSHelper.LIZIZ()));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query_user failed ");
        sb.append((Throwable) obj);
        C1484260ocP.LIZIZ("interact_emoji", StringBuilderCache.release(sb), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        Intrinsics.checkNotNullExpressionValue(c0c58LJIIL, "inst(...)");
        HashMap map = new HashMap();
        C0CB7.LIZ(map);
        C0CF8.LJIJJ("rtc_stop_time_out", map, c0c58LJIIL, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.w("PkAudiencePreApplyViewModel", "", (Throwable) obj);
        C0C7H.LJIIJ().LJIILL(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1579790r6U.LIZIZ(it) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1579790r6U.LIZIZ(it) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1579790r6U.LIZIZ(it) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1579790r6U.LIZIZ(it) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Collection collection = response.LIZIZ;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate error, error msg: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("P0LoadObserveWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C282060Aun eventReport = (C282060Aun) obj;
        Intrinsics.checkNotNullParameter(eventReport, "$this$eventReport");
        eventReport.getClass();
        eventReport.LIZ.put("page", "more");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C282060Aun eventReport = (C282060Aun) obj;
        Intrinsics.checkNotNullParameter(eventReport, "$this$eventReport");
        eventReport.getClass();
        eventReport.LIZ.put("page", "more");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C282060Aun eventReport = (C282060Aun) obj;
        Intrinsics.checkNotNullParameter(eventReport, "$this$eventReport");
        eventReport.getClass();
        eventReport.LIZ.put("page", "long_press");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C282060Aun eventReport = (C282060Aun) obj;
        Intrinsics.checkNotNullParameter(eventReport, "$this$eventReport");
        eventReport.getClass();
        eventReport.LIZ.put("page", "long_press");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Collection collection = response.LIZIZ;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1485580oeX res = (C1485580oeX) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        boolean z = true;
        if (res.LIZ != IBaseUser.Status.Logout && !res.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1485580oeX res = (C1485580oeX) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        boolean z = true;
        if (res.LIZ != IBaseUser.Status.Logout && !res.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1485580oeX res = (C1485580oeX) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        boolean z = true;
        if (res.LIZ != IBaseUser.Status.Logout && !res.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Collection collection = response.LIZIZ;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C1485580oeX res = (C1485580oeX) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        boolean z = true;
        if (res.LIZ != IBaseUser.Status.Logout && !res.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exec error: ");
        sb.append((Throwable) obj);
        ALogger.e("AAM.Source.TC21GeckoClientImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            C21198317qk.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            C21198317qk.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            C21198317qk.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_ALREADY_SHOW_IMAGE_RECOGNITION_GUIDE;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C307790BvC it = (C307790BvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ = R.drawable.__res_0x7f0863ac;
        it.LIZIZ = UtilityKotlinExtentionsKt.LJIIJ(20);
        it.LIZJ = -2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        String modeStr = (String) obj;
        Intrinsics.checkNotNullParameter(modeStr, "modeStr");
        if (!Intrinsics.areEqual(modeStr, LiveAudienceAvatarConfig.DEFAULT)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RxBus.LIZJ().LIZ(new C312210C5o(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String modeStr = (String) obj;
        Intrinsics.checkNotNullParameter(modeStr, "modeStr");
        return Boolean.valueOf(!Intrinsics.areEqual(modeStr, LiveAudienceAvatarConfig.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("waitingUserMergeDataListObservable, size: ");
        sb.append(((C0CHQ) obj).LIZ);
        ALogger.i("RealTimeChorusMainViewWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Collection collection = response.LIZIZ;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Collection collection = response.LIZIZ;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Collection collection = response.LIZIZ;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Collection collection = response.LIZIZ;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Collection collection = response.LIZIZ;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String fileLocalUriPath = it.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        return fileLocalUriPath;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String fileLocalUriPath = it.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        return fileLocalUriPath;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String fileLocalUriPath = it.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        return fileLocalUriPath;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed!");
        sb.append(((Throwable) obj).getMessage());
        C1EWD.LIZJ(4, "LiveAvatarPreviewManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish fail exception ");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.i("NotesDataCenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fake publish exception ");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.i("NotesDataCenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actual publish exception ");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.i("NotesDataCenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uc sync exception ");
        sb.append(((Throwable) obj).getStackTrace());
        ALog.i("NotesDataCenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObjectOptJSONObject = it.optJSONObject("server_side_info");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.put("time", System.currentTimeMillis());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Object key = entry.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
        return (CharSequence) key;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String simpleName = it.getKey().getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTypeface(textView.getTypeface(), 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        Integer scrollState = (Integer) obj;
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        if (scrollState.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(14.0f);
        textView.setMaxLines(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live window check lottery err: ");
        sb.append((Throwable) obj);
        BdpLogger.e("BdpCustomMiniAppServiceImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Room room;
        String idStr;
        FeedItem feedItem = (FeedItem) obj;
        if (feedItem != null && (room = feedItem.getRoom()) != null && (idStr = room.getIdStr()) != null) {
            return idStr;
        }
        return "NULL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String idStr;
        FeedItem it = (FeedItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Room room = it.getRoom();
        if (room != null && (idStr = room.getIdStr()) != null) {
            return idStr;
        }
        return "NULL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("entrance_type", "photo_useful_guide_camera");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("entrance_type", "photo_useful_guide_camera");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(StickPointMobEventHelper.LIZ().builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = StickPointMobEventHelper.LIZ();
        eventMapBuilderLIZ.appendParam("to_status", "on");
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f0832d4);
        LayoutParamExtensionsKt.LIZLLL(imageView, -2);
        LayoutParamExtensionsKt.setLayoutWidth(imageView, -2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof JSONArray) && !(it instanceof String)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sticker Request Recommend error:");
        sb.append(((Throwable) obj).getMessage());
        interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object type) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof JSONArray) && !(type instanceof String)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        kotlin.Pair it = (kotlin.Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object second = it.getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type T of com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter.observeAbility");
        return (InterfaceC1445020nb7) second;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.eh("right_away");
        }
        C295190Bas.LJIIIZ("livesdk_guest_connection_open_click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C294900BaP config = (C294900BaP) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.eR0(config);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        ALogger.e("[PaidQueue]", String.valueOf(Unit.INSTANCE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadSettingPanelContainerCard fail=");
        sb.append(((Throwable) obj).getMessage());
        ALogger.w("MultiLinkSettingPanelReuseManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        ALogger.w("VideoRoomGuestPreApplyViewModel", (Throwable) obj);
        C0C7H.LJIIJ().LJIILL(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Single singleCreate = Single.create(new LinkWRDSHelper$getWrdsObservableForUpdatePosition$1(it, LinkWRDSHelper.LIZIZ()));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Single singleCreate = Single.create(new LinkWRDSHelper$getWrdsObservableForUpdatePosition$1(it, LinkWRDSHelper.LIZIZ()));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Single singleCreate = Single.create(new LinkWRDSHelper$getWrdsObservableForJoinChannel$1(it, LinkWRDSHelper.LIZIZ()));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Single singleCreate = Single.create(new LinkWRDSHelper$getWrdsObservableForJoinChannel$1(it, LinkWRDSHelper.LIZIZ()));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0CB7.LJJLI(throwable, linkedHashMap);
        C0CB7.LJLJJL("notify_join_rtc_failed", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        if (((PublicStreamPlayState) obj).usingMcu()) {
            C307980BvV c307980BvV = C311230C1u.LIZ;
            if (c307980BvV != null) {
                c307980BvV.LJZ(Boolean.TRUE, "is_public_stream_pulling");
            }
        } else {
            C307980BvV c307980BvV2 = C311230C1u.LIZ;
            if (c307980BvV2 != null) {
                c307980BvV2.LJZ(Boolean.FALSE, "is_public_stream_pulling");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        PublicStreamPlayState it = (PublicStreamPlayState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == PublicStreamPlayState.Playing) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) throws NumberFormatException {
        int iIntValue;
        Integer num;
        String str;
        Map<String, Object> map = ((C18485075s) obj).LIZIZ;
        Object obj2 = null;
        if (map != null) {
            obj2 = map.get("duration");
        }
        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
            iIntValue = Integer.parseInt(str);
        } else if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        PluginProperty<Integer> pluginProperty = C0C07.LLILII;
        Integer numValueOf = Integer.valueOf(iIntValue);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        JSONObject jsonObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (!TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_Android") && !TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_IOS") && !TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_Windows")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        if (new SSettingKey<Boolean>() { // from class: X.0C6M
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue() && !bool.booleanValue()) {
            InteractiveSongContext.x.getClass();
            InteractiveSongContext.z.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Episode episode;
        EpisodeUserStatistics episodeUserStatistics;
        C288400BBz it = (C288400BBz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<T> list = it.LIZIZ;
        if (list != 0 && (episode = (Episode) list.get(0)) != null && (episodeUserStatistics = episode.userStatistics) != null) {
            return Long.valueOf(episodeUserStatistics.watchDuration);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        PluginProperty<Long> pluginProperty = CommentControlSwitchHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchCommentControlMessage error ");
        sb.append(e.getMessage());
        ALogger.w("CommentControlSwitchHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        JSONObject jsonObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (!TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_Android") && !TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_IOS") && !TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_Windows")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$274(kotlin.jvm.internal.AFLambdaS358S0000000_6 r5, java.lang.Object r6) {
        /*
            android.app.Activity r6 = (android.app.Activity) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class r0 = r6.getClass()
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r5 = "getSimpleName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "LivePlayActivity"
            r4 = 0
            r3 = 2
            r2 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r3, r2)
            if (r0 != 0) goto L32
            java.lang.Class r0 = r6.getClass()
            java.lang.String r1 = r0.getSimpleName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "LivePlayActivityV2"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r3, r2)
            if (r0 == 0) goto L33
        L32:
            r4 = 1
        L33:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS358S0000000_6.invoke$274(kotlin.jvm.internal.AFLambdaS358S0000000_6, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$275(kotlin.jvm.internal.AFLambdaS358S0000000_6 r5, java.lang.Object r6) {
        /*
            android.app.Activity r6 = (android.app.Activity) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class r0 = r6.getClass()
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r5 = "getSimpleName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "LivePlayActivity"
            r4 = 0
            r3 = 2
            r2 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r3, r2)
            if (r0 != 0) goto L32
            java.lang.Class r0 = r6.getClass()
            java.lang.String r1 = r0.getSimpleName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "LivePlayActivityV2"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r3, r2)
            if (r0 == 0) goto L33
        L32:
            r4 = 1
        L33:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS358S0000000_6.invoke$275(kotlin.jvm.internal.AFLambdaS358S0000000_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C817760Vvn.LJFF(R.string.network_unavailable));
        EnsureManager.ensureNotReachHere(throwable);
        String message = throwable.getMessage();
        if (message == null) {
            message = throwable.toString();
        }
        C1181120gjT.LIZJ("search_gold", message, throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(it.getContext(), "//privacy/setting");
        smartRouteBuildRoute.withParam("highlight_id", "not_friend_see_some_story");
        smartRouteBuildRoute.withParam("enter_from", "privacy_setting");
        smartRouteBuildRoute.withParam("previous_page", "story_tab");
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        JSONObject jsonObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (!TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_Android") && !TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_IOS") && !TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_Windows")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        JSONObject jsonObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (!TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_Android") && !TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_IOS") && !TextUtils.equals(jsonObject.optString("source"), "TTLiveSDK_Windows")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String str = (String) obj;
        boolean z = false;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Set<String> set = AIGCUgcFusionToolsDataComponent.B;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it.next(), false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init skyChangeBehaviorSubject error ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C779860Ubl.LIZJ("TopRightEntranceServiceImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyOnlineListChangeToJsb, stackTrace: ");
        Intrinsics.checkNotNull(th);
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) throws JSONException {
        long jLongValue;
        String str;
        C308370Bw8 c308370Bw8 = (C308370Bw8) obj;
        String str2 = c308370Bw8.LIZ;
        try {
            JSONObject jSONObject = c308370Bw8.LIZIZ;
            if (jSONObject != null && Intrinsics.areEqual("livesdk_audience_playmode_room_watch", str2)) {
                Object obj2 = jSONObject.get("start_time");
                Long lValueOf = null;
                if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                    lValueOf = Long.valueOf(Long.parseLong(str));
                }
                if (lValueOf == null) {
                    jLongValue = 0;
                } else {
                    jLongValue = lValueOf.longValue();
                }
                C308500BwL.LIZIZ = jLongValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.fig.dy.DynamicTeamFightWidget$registLogEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("DynamicTeamFightWidget", "regiestDynamicDataChange, Exception: " + e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        Object obj2;
        IIndependentTaskManager independentTaskManager;
        Boolean bool = (Boolean) obj;
        LiveInnerIndependentManager liveInnerIndependentManager = LiveInnerIndependentManager.LIZ;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (independentTaskManager = iHostBusiness.getIndependentTaskManager()) != null) {
            independentTaskManager.setLocalSwitchStatus(zBooleanValue);
        }
        boolean zBooleanValue2 = bool.booleanValue();
        ToastUtil.centerToast(R.string.__res_0x7f119a74);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        String str = "close";
        if (zBooleanValue2) {
            obj2 = "close";
        } else {
            obj2 = "open";
        }
        map.put("before", obj2);
        if (zBooleanValue2) {
            str = "open";
        }
        map.put("after", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_session_set_switch", map, C274780Aj3.class, Room.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        boolean z;
        C288390BBy it = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedItem feedItem = new FeedItem();
        feedItem.type = 10000001;
        Collection data = it.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = data.iterator();
        while (true) {
            z = false;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((FeedItem) next).scheduledLive != null) {
                arrayList.add(next);
            }
        }
        feedItem.liveHistoryItems = arrayList;
        R r = it.LIZJ;
        if (r != 0) {
            z = r.hasMore;
        }
        feedItem.hasMoreHistoryItems = z;
        if (arrayList.isEmpty()) {
            feedItem.historyStatus = FeedItem.HistoryStatus.EMPTY;
        }
        return feedItem;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value;
        C18485075s c18485075s = (C18485075s) obj;
        if (c18485075s != null && Intrinsics.areEqual(c18485075s.LIZ, "ecom.fansclub.update.config") && c18485075s.LIZIZ != null) {
            try {
                C2585009xt c2585009xt = (C2585009xt) GsonHelper.get().fromJson(GsonHelper.get().toJson(c18485075s.LIZIZ), C2585009xt.class);
                if (c2585009xt != null) {
                    PreviewWidgetContext.H.getClass();
                    PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
                    if (previewWidgetContextLIZ != null && (interfaceC1162704ZyKl1 = previewWidgetContextLIZ.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null) {
                        value.C1 = c2585009xt;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.PreviewToolbarMainAreaWidget$registerJsEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String str;
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList(response.LIZIZ);
        RoomDrawUtils.LIZLLL(arrayList);
        if (!Lists.isEmpty(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                RoomDrawUtils.LIZJ((FeedItem) it.next());
            }
        }
        if (response.LIZ != 0) {
            RequestError requestError = response.LIZLLL;
            if (requestError != null) {
                str = requestError.prompts;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                final String str2 = response.LIZLLL.prompts;
                GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0Apd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToastUtil.centerToast(str2);
                    }
                });
            }
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String str;
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList(response.LIZIZ);
        RoomDrawUtils.LIZLLL(arrayList);
        if (!Lists.isEmpty(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                RoomDrawUtils.LIZJ((FeedItem) it.next());
            }
        }
        if (response.LIZ != 0) {
            RequestError requestError = response.LIZLLL;
            if (requestError != null) {
                str = requestError.prompts;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                final String str2 = response.LIZLLL.prompts;
                GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0Ape
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToastUtil.centerToast(str2);
                    }
                });
            }
        }
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String str;
        List<String> urls;
        IBaseUser it = (IBaseUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        IImageModel avatarThumb = it.getAvatarThumb();
        if (avatarThumb != null && (urls = avatarThumb.getUrls()) != null && !(!urls.isEmpty())) {
            str = "";
        } else {
            IImageModel avatarThumb2 = it.getAvatarThumb();
            Intrinsics.checkNotNull(avatarThumb2);
            str = avatarThumb2.getUrls().get(0);
        }
        String nickName = it.getNickName();
        Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
        rxBusLIZJ.LIZ(new C1360670lP4(true, str, nickName, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value;
        C18485075s c18485075s = (C18485075s) obj;
        if (c18485075s != null && Intrinsics.areEqual(c18485075s.LIZ, "ecom.fansclub.update.config") && c18485075s.LIZIZ != null) {
            try {
                C2585009xt c2585009xt = (C2585009xt) GsonHelper.get().fromJson(GsonHelper.get().toJson(c18485075s.LIZIZ), C2585009xt.class);
                if (c2585009xt != null) {
                    PreviewWidgetContext.H.getClass();
                    PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
                    if (previewWidgetContextLIZ != null && (interfaceC1162704ZyKl1 = previewWidgetContextLIZ.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null) {
                        value.C1 = c2585009xt;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewToolAreaWidget$registerJsEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        List<ILinkmicAudienceSetting> settings;
        String extra;
        int i;
        List<ButtonInfo> arrayList;
        ILinkmicAudienceSettingResponse iLinkmicAudienceSettingResponse = (ILinkmicAudienceSettingResponse) ((C12M5) obj).LIZJ;
        if (iLinkmicAudienceSettingResponse != null && (settings = iLinkmicAudienceSettingResponse.getSettings()) != null) {
            for (ILinkmicAudienceSetting iLinkmicAudienceSetting : settings) {
                Integer key = iLinkmicAudienceSetting.getKey();
                int value = ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_MIC_DRESS_BUTTON.getValue();
                if (key != null && key.intValue() == value) {
                    Gson gson = GsonHelper.get();
                    ILinkmicAudienceSettingValue value2 = iLinkmicAudienceSetting.getValue();
                    if (value2 != null) {
                        extra = value2.getExtra();
                    } else {
                        extra = null;
                    }
                    MicDressButton micDressButton = (MicDressButton) GsonProtectorUtils.fromJson(gson, extra, MicDressButton.class);
                    PluginProperty<Integer> pluginProperty = C0C07.LLFZ;
                    if (micDressButton == null || (i = micDressButton.getSwitch()) == null) {
                        i = 0;
                    }
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, i);
                    PluginProperty<List<ButtonInfo>> pluginProperty2 = C0C07.LLIFFJFJJ;
                    if (micDressButton == null || (arrayList = micDressButton.getButtonInfo()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, arrayList);
                    if (pluginProperty2.LIZ() != null && pluginProperty2.LIZ().isEmpty()) {
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, 0);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        List<ILinkmicAudienceSetting> settings;
        String extra;
        Object next;
        int i;
        List<ButtonInfo> arrayList;
        ILinkmicAudienceSettingResponse iLinkmicAudienceSettingResponse = (ILinkmicAudienceSettingResponse) ((C12M5) obj).LIZJ;
        if (iLinkmicAudienceSettingResponse != null && (settings = iLinkmicAudienceSettingResponse.getSettings()) != null) {
            Iterator<T> it = settings.iterator();
            while (true) {
                extra = null;
                if (it.hasNext()) {
                    next = it.next();
                    Integer key = ((ILinkmicAudienceSetting) next).getKey();
                    int value = ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_MIC_DRESS_BUTTON.getValue();
                    if (key != null && key.intValue() == value) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkmicAudienceSetting iLinkmicAudienceSetting = (ILinkmicAudienceSetting) next;
            if (iLinkmicAudienceSetting != null) {
                Gson gson = GsonHelper.get();
                ILinkmicAudienceSettingValue value2 = iLinkmicAudienceSetting.getValue();
                if (value2 != null) {
                    extra = value2.getExtra();
                }
                MicDressButton micDressButton = (MicDressButton) GsonProtectorUtils.fromJson(gson, extra, MicDressButton.class);
                PluginProperty<Integer> pluginProperty = C0C07.LLFZ;
                if (micDressButton == null || (i = micDressButton.getSwitch()) == null) {
                    i = 0;
                }
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, i);
                PluginProperty<List<ButtonInfo>> pluginProperty2 = C0C07.LLIFFJFJJ;
                if (micDressButton == null || (arrayList = micDressButton.getButtonInfo()) == null) {
                    arrayList = new ArrayList<>();
                }
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, arrayList);
                if (pluginProperty2.LIZ() != null && pluginProperty2.LIZ().isEmpty()) {
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$107(kotlin.jvm.internal.AFLambdaS358S0000000_6 r6, java.lang.Object r7) {
        /*
            X.12M5 r7 = (X.C12M5) r7
            DATA r0 = r7.LIZJ
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse) r0
            java.util.List r6 = r0.getSettings()
            if (r6 == 0) goto Lab
            int r5 = r6.size()
            r7 = 0
            r4 = 0
        L12:
            if (r4 >= r5) goto Lab
            java.lang.Object r0 = r6.get(r4)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            java.lang.Integer r0 = r0.getKey()
            if (r0 == 0) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            java.lang.Integer r2 = r0.getKey()
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting$LinkmicAudienceSettingKey r0 = com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_MIC_DRESS_BUTTON
            int r1 = r0.getValue()
            if (r2 == 0) goto La7
            int r0 = r2.intValue()
            if (r0 != r1) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue r0 = r0.getValue()
            if (r0 == 0) goto La7
            com.google.gson.Gson r2 = com.bytedance.android.live.GsonHelper.get()
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getExtra()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.model.MicDressButton> r0 = com.bytedance.android.livesdk.chatroom.model.MicDressButton.class
            java.lang.Object r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r1, r0)
            com.bytedance.android.livesdk.chatroom.model.MicDressButton r3 = (com.bytedance.android.livesdk.chatroom.model.MicDressButton) r3
            if (r3 == 0) goto La7
            java.util.List r2 = r3.getButtonInfo()
            if (r2 == 0) goto L9b
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L95
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = X.C0C07.LLFZ
            java.lang.Integer r0 = r3.getSwitch()
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.util.List<com.bytedance.android.livesdk.chatroom.model.ButtonInfo>> r0 = X.C0C07.LLIFFJFJJ
            r0.getClass()
            X.C289910BHu.LJ(r0, r2)
        L95:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto La7
        L9b:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = X.C0C07.LLFZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
        La7:
            int r4 = r4 + 1
            goto L12
        Lab:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS358S0000000_6.invoke$107(kotlin.jvm.internal.AFLambdaS358S0000000_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        List<ILinkmicAudienceSetting> settings;
        int iOrdinal;
        Integer linkmicAudienceSettingValue;
        int iOrdinal2;
        boolean z;
        Integer linkmicAudienceSettingValue2;
        ILinkmicAudienceSettingResponse iLinkmicAudienceSettingResponse = (ILinkmicAudienceSettingResponse) ((C12M5) obj).LIZJ;
        if (iLinkmicAudienceSettingResponse != null && (settings = iLinkmicAudienceSettingResponse.getSettings()) != null) {
            for (ILinkmicAudienceSetting iLinkmicAudienceSetting : settings) {
                Integer key = iLinkmicAudienceSetting.getKey();
                int iOrdinal3 = ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_FASTMATCH_SHAKE.ordinal();
                boolean z2 = true;
                if (key != null && key.intValue() == iOrdinal3) {
                    PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.ENABLE_SHAKE_FAST_MATCH;
                    ILinkmicAudienceSettingValue value = iLinkmicAudienceSetting.getValue();
                    if (value != null && (linkmicAudienceSettingValue2 = value.getLinkmicAudienceSettingValue()) != null) {
                        iOrdinal2 = linkmicAudienceSettingValue2.intValue();
                    } else {
                        iOrdinal2 = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal();
                    }
                    if (iOrdinal2 == ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, boolValueOf);
                }
                Integer key2 = iLinkmicAudienceSetting.getKey();
                int iOrdinal4 = ILinkmicAudienceSetting.LinkmicAudienceSettingKey.LIVE_ROOM_FORBIDDEN_SHAKE.ordinal();
                if (key2 != null && key2.intValue() == iOrdinal4) {
                    PluginProperty<Boolean> pluginProperty2 = LiveInfraPluginProperties.LIVE_ROOM_FORBID_FAST_MATCH;
                    ILinkmicAudienceSettingValue value2 = iLinkmicAudienceSetting.getValue();
                    if (value2 != null && (linkmicAudienceSettingValue = value2.getLinkmicAudienceSettingValue()) != null) {
                        iOrdinal = linkmicAudienceSettingValue.intValue();
                    } else {
                        iOrdinal = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal();
                    }
                    if (iOrdinal != ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal()) {
                        z2 = false;
                    }
                    Boolean boolValueOf2 = Boolean.valueOf(z2);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, boolValueOf2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$173(kotlin.jvm.internal.AFLambdaS358S0000000_6 r6, java.lang.Object r7) {
        /*
            X.12M5 r7 = (X.C12M5) r7
            DATA r0 = r7.LIZJ
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse) r0
            java.util.List r6 = r0.getSettings()
            if (r6 == 0) goto Lab
            int r5 = r6.size()
            r7 = 0
            r4 = 0
        L12:
            if (r4 >= r5) goto Lab
            java.lang.Object r0 = r6.get(r4)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            java.lang.Integer r0 = r0.getKey()
            if (r0 == 0) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            java.lang.Integer r2 = r0.getKey()
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting$LinkmicAudienceSettingKey r0 = com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_MIC_DRESS_BUTTON
            int r1 = r0.getValue()
            if (r2 == 0) goto La7
            int r0 = r2.intValue()
            if (r0 != r1) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue r0 = r0.getValue()
            if (r0 == 0) goto La7
            com.google.gson.Gson r2 = com.bytedance.android.live.GsonHelper.get()
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getExtra()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.model.MicDressButton> r0 = com.bytedance.android.livesdk.chatroom.model.MicDressButton.class
            java.lang.Object r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r1, r0)
            com.bytedance.android.livesdk.chatroom.model.MicDressButton r3 = (com.bytedance.android.livesdk.chatroom.model.MicDressButton) r3
            if (r3 == 0) goto La7
            java.util.List r2 = r3.getButtonInfo()
            if (r2 == 0) goto L9b
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L95
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = X.C0C07.LLFZ
            java.lang.Integer r0 = r3.getSwitch()
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.util.List<com.bytedance.android.livesdk.chatroom.model.ButtonInfo>> r0 = X.C0C07.LLIFFJFJJ
            r0.getClass()
            X.C289910BHu.LJ(r0, r2)
        L95:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto La7
        L9b:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = X.C0C07.LLFZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
        La7:
            int r4 = r4 + 1
            goto L12
        Lab:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS358S0000000_6.invoke$173(kotlin.jvm.internal.AFLambdaS358S0000000_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        String str = (String) obj;
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b1ea));
        HashMap map = new HashMap();
        map.put("ticket", String.valueOf(str));
        map.put("type", "sms");
        C936910aNa.LJII("ttlive_service_ds_limit", 0, map);
        DSLimitInterceptor dSLimitInterceptor = DSLimitInterceptor.LIZ;
        if (str == null) {
            str = "";
        }
        Observable<C941030aUE<Object>> observableSubmitTicket = ((TicketSubmitApi) LiveClient.get().getService(TicketSubmitApi.class)).submitTicket(1L, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableSubmitTicket.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) get$arr$(174), 289), new AConsumerS94S0100000_6((Function1) get$arr$(175), 289));
        C2359291HGy.LIZLLL().sendLog("livesdk_sms_verification_popup_result", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verification_result", "succeed")), C274780Aj3.class, Room.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$238(kotlin.jvm.internal.AFLambdaS358S0000000_6 r6, java.lang.Object r7) {
        /*
            X.12M5 r7 = (X.C12M5) r7
            DATA r0 = r7.LIZJ
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse) r0
            java.util.List r6 = r0.getSettings()
            if (r6 == 0) goto Lab
            int r5 = r6.size()
            r7 = 0
            r4 = 0
        L12:
            if (r4 >= r5) goto Lab
            java.lang.Object r0 = r6.get(r4)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            java.lang.Integer r0 = r0.getKey()
            if (r0 == 0) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            java.lang.Integer r2 = r0.getKey()
            com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting$LinkmicAudienceSettingKey r0 = com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_MIC_DRESS_BUTTON
            int r1 = r0.getValue()
            if (r2 == 0) goto La7
            int r0 = r2.intValue()
            if (r0 != r1) goto La7
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue r0 = r0.getValue()
            if (r0 == 0) goto La7
            com.google.gson.Gson r2 = com.bytedance.android.live.GsonHelper.get()
            java.lang.Object r0 = r6.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting) r0
            com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getExtra()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.model.MicDressButton> r0 = com.bytedance.android.livesdk.chatroom.model.MicDressButton.class
            java.lang.Object r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r1, r0)
            com.bytedance.android.livesdk.chatroom.model.MicDressButton r3 = (com.bytedance.android.livesdk.chatroom.model.MicDressButton) r3
            if (r3 == 0) goto La7
            java.util.List r2 = r3.getButtonInfo()
            if (r2 == 0) goto L9b
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L95
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = X.C0C07.LLFZ
            java.lang.Integer r0 = r3.getSwitch()
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.util.List<com.bytedance.android.livesdk.chatroom.model.ButtonInfo>> r0 = X.C0C07.LLIFFJFJJ
            r0.getClass()
            X.C289910BHu.LJ(r0, r2)
        L95:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto La7
        L9b:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = X.C0C07.LLFZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
        La7:
            int r4 = r4 + 1
            goto L12
        Lab:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS358S0000000_6.invoke$238(kotlin.jvm.internal.AFLambdaS358S0000000_6, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[Catch: Exception -> 0x007f, TryCatch #0 {Exception -> 0x007f, blocks: (B:4:0x0006, B:14:0x0045, B:16:0x004b, B:9:0x0012, B:11:0x0018, B:13:0x0020, B:17:0x0077, B:18:0x007e), top: B:24:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$260(kotlin.jvm.internal.AFLambdaS358S0000000_6 r6, java.lang.Object r7) {
        /*
            android.view.View r7 = (android.view.View) r7
            java.lang.String r6 = ""
            if (r7 == 0) goto L83
            android.view.ViewParent r0 = r7.getParent()     // Catch: java.lang.Exception -> L7f
            r5 = -1
            java.lang.String r3 = ";;"
            if (r0 == 0) goto L10
            goto L12
        L10:
            r4 = r6
            goto L45
        L12:
            android.view.ViewParent r4 = r7.getParent()     // Catch: java.lang.Exception -> L7f
            if (r4 == 0) goto L77
            android.view.View r4 = (android.view.View) r4     // Catch: java.lang.Exception -> L7f
            int r0 = r4.getId()     // Catch: java.lang.Exception -> L7f
            if (r0 == r5) goto L10
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L7f
            java.lang.Class r0 = r4.getClass()     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Exception -> L7f
            r2.append(r0)     // Catch: java.lang.Exception -> L7f
            r2.append(r3)     // Catch: java.lang.Exception -> L7f
            android.content.res.Resources r1 = r4.getResources()     // Catch: java.lang.Exception -> L7f
            int r0 = r4.getId()     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = r1.getResourceEntryName(r0)     // Catch: java.lang.Exception -> L7f
            r2.append(r0)     // Catch: java.lang.Exception -> L7f
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> L7f
        L45:
            int r0 = r7.getId()     // Catch: java.lang.Exception -> L7f
            if (r0 == r5) goto L7f
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L7f
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Exception -> L7f
            r2.append(r0)     // Catch: java.lang.Exception -> L7f
            r2.append(r3)     // Catch: java.lang.Exception -> L7f
            android.content.res.Resources r1 = r7.getResources()     // Catch: java.lang.Exception -> L7f
            int r0 = r7.getId()     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = r1.getResourceEntryName(r0)     // Catch: java.lang.Exception -> L7f
            r2.append(r0)     // Catch: java.lang.Exception -> L7f
            r2.append(r3)     // Catch: java.lang.Exception -> L7f
            r2.append(r4)     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> L7f
            goto L80
        L77:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            r1.<init>(r0)     // Catch: java.lang.Exception -> L7f
            throw r1     // Catch: java.lang.Exception -> L7f
        L7f:
            r0 = r6
        L80:
            if (r0 == 0) goto L83
            return r0
        L83:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS358S0000000_6.invoke$260(kotlin.jvm.internal.AFLambdaS358S0000000_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        VideoShowMode videoShowModeEl1;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection onlineUserList;
        Object next;
        String idString;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        Boolean boolValueOf = null;
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            Iterator it = onlineUserList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
            if (iLinkPlayerInfoBridge != null) {
                boolValueOf = Boolean.valueOf(iLinkPlayerInfoBridge.isBackground());
            }
        }
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && c311320C2dLIZ.dl1() && !Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
            if (c311320C2dLIZ2 != null) {
                c311320C2dLIZ2.ml1(false);
            }
            C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
            if (c311320C2dLIZ3 != null) {
                C311320C2d c311320C2dLIZ4 = C310650Bzo.LIZ();
                if (c311320C2dLIZ4 == null || (videoShowModeEl1 = c311320C2dLIZ4.el1()) == null) {
                    videoShowModeEl1 = VideoShowMode.AUDIO;
                }
                c311320C2dLIZ3.ll1(videoShowModeEl1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        List<ILinkmicAudienceSetting> settings;
        String extra;
        int i;
        List<ButtonInfo> arrayList;
        ILinkmicAudienceSettingResponse iLinkmicAudienceSettingResponse = (ILinkmicAudienceSettingResponse) ((C12M5) obj).LIZJ;
        if (iLinkmicAudienceSettingResponse != null && (settings = iLinkmicAudienceSettingResponse.getSettings()) != null) {
            for (ILinkmicAudienceSetting iLinkmicAudienceSetting : settings) {
                Integer key = iLinkmicAudienceSetting.getKey();
                int value = ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_MIC_DRESS_BUTTON.getValue();
                if (key != null && key.intValue() == value) {
                    Gson gson = GsonHelper.get();
                    ILinkmicAudienceSettingValue value2 = iLinkmicAudienceSetting.getValue();
                    if (value2 != null) {
                        extra = value2.getExtra();
                    } else {
                        extra = null;
                    }
                    MicDressButton micDressButton = (MicDressButton) GsonProtectorUtils.fromJson(gson, extra, MicDressButton.class);
                    PluginProperty<Integer> pluginProperty = C0C07.LLFZ;
                    if (micDressButton == null || (i = micDressButton.getSwitch()) == null) {
                        i = 0;
                    }
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, i);
                    PluginProperty<List<ButtonInfo>> pluginProperty2 = C0C07.LLIFFJFJJ;
                    if (micDressButton == null || (arrayList = micDressButton.getButtonInfo()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, arrayList);
                    if (pluginProperty2.LIZ() != null && pluginProperty2.LIZ().isEmpty()) {
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, 0);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        List<ILinkmicAudienceSetting> settings;
        String extra;
        Object next;
        int i;
        List<ButtonInfo> arrayList;
        ILinkmicAudienceSettingResponse iLinkmicAudienceSettingResponse = (ILinkmicAudienceSettingResponse) ((C12M5) obj).LIZJ;
        if (iLinkmicAudienceSettingResponse != null && (settings = iLinkmicAudienceSettingResponse.getSettings()) != null) {
            Iterator<T> it = settings.iterator();
            while (true) {
                extra = null;
                if (it.hasNext()) {
                    next = it.next();
                    Integer key = ((ILinkmicAudienceSetting) next).getKey();
                    int value = ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_MIC_DRESS_BUTTON.getValue();
                    if (key != null && key.intValue() == value) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkmicAudienceSetting iLinkmicAudienceSetting = (ILinkmicAudienceSetting) next;
            if (iLinkmicAudienceSetting != null) {
                Gson gson = GsonHelper.get();
                ILinkmicAudienceSettingValue value2 = iLinkmicAudienceSetting.getValue();
                if (value2 != null) {
                    extra = value2.getExtra();
                }
                MicDressButton micDressButton = (MicDressButton) GsonProtectorUtils.fromJson(gson, extra, MicDressButton.class);
                PluginProperty<Integer> pluginProperty = C0C07.LLFZ;
                if (micDressButton == null || (i = micDressButton.getSwitch()) == null) {
                    i = 0;
                }
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, i);
                PluginProperty<List<ButtonInfo>> pluginProperty2 = C0C07.LLIFFJFJJ;
                if (micDressButton == null || (arrayList = micDressButton.getButtonInfo()) == null) {
                    arrayList = new ArrayList<>();
                }
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, arrayList);
                if (pluginProperty2.LIZ() != null && pluginProperty2.LIZ().isEmpty()) {
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS358S0000000_6 aFLambdaS358S0000000_6, Object obj) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        InteractLinkFullLinkMonitor.LinkSource linkSource;
        long j6;
        long j7;
        long j8;
        long j9;
        InteractLinkFullLinkMonitor.LinkSource linkSource2;
        long j10;
        long j11;
        long j12;
        long j13;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current LinkSource ");
        sb.append(LinkMonitor.LJIIIZ);
        LinkMonitor.LIZ("PipeLineM", "recordLinkDuration", StringBuilderCache.release(sb), null, null, false, 120);
        int i = C0CLG.LIZ[LinkMonitor.LJIIIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[duration] first_frame ");
                sb2.append(LinkMonitor.LJI - LinkMonitor.LIZ);
                sb2.append(" link ");
                sb2.append(LinkMonitor.LJ - LinkMonitor.LIZ);
                sb2.append(" replyApi ");
                sb2.append(LinkMonitor.LJIIJ);
                sb2.append(" rtc ");
                sb2.append(LinkMonitor.LJFF - LinkMonitor.LIZLLL);
                sb2.append(" linkOptInfo ");
                sb2.append(LinkMonitor.LJIIIIZZ);
                LinkMonitor.LIZ("PipeLineM", "replyLinkDuration", StringBuilderCache.release(sb2), null, null, true, 56);
                InteractLinkFullLinkMonitor.LinkSource linkSource3 = InteractLinkFullLinkMonitor.LinkSource.REPLY;
                InteractLinkFullLinkMonitor.LJJIIJ(linkSource3, LinkMonitor.LJIIIIZZ, LinkMonitor.LJ - LinkMonitor.LIZ, false);
                if (LinkMonitor.LJI - LinkMonitor.LIZ > 0) {
                    InteractLinkFullLinkMonitor.LJJIIJ(linkSource3, LinkMonitor.LJIIIIZZ, RangesKt___RangesKt.coerceAtLeast(LinkMonitor.LJI - LinkMonitor.LIZ, LinkMonitor.LJ - LinkMonitor.LIZ), true);
                }
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[duration] first_frame ");
            if (LinkMonitor.LJII) {
                j = LinkMonitor.LJI;
                j2 = LinkMonitor.LIZIZ;
            } else {
                j = LinkMonitor.LJI;
                j2 = LinkMonitor.LIZJ;
            }
            sb3.append(j - j2);
            sb3.append(" link ");
            if (LinkMonitor.LJII) {
                j3 = LinkMonitor.LJ;
                j4 = LinkMonitor.LIZIZ;
            } else {
                j3 = LinkMonitor.LJ;
                j4 = LinkMonitor.LIZJ;
            }
            sb3.append(j3 - j4);
            sb3.append(" isAutoJoin ");
            sb3.append(LinkMonitor.LJII);
            sb3.append(" autoApplyToPermit ");
            if (LinkMonitor.LJII) {
                j5 = LinkMonitor.LIZJ - LinkMonitor.LIZIZ;
            } else {
                j5 = 0;
            }
            sb3.append(j5);
            sb3.append(" applyApi ");
            sb3.append(LinkMonitor.LJIIJJI);
            sb3.append(" joinChannel ");
            sb3.append(LinkMonitor.LJIIL);
            sb3.append(" rtc ");
            sb3.append(LinkMonitor.LJFF - LinkMonitor.LIZLLL);
            sb3.append(" linkOptInfo ");
            sb3.append(LinkMonitor.LJIIIIZZ);
            LinkMonitor.LIZ("PipeLineM", "applyLinkDuration", StringBuilderCache.release(sb3), null, null, true, 56);
            if (LinkMonitor.LJII) {
                linkSource = InteractLinkFullLinkMonitor.LinkSource.APPLY_AUTO;
            } else {
                linkSource = InteractLinkFullLinkMonitor.LinkSource.APPLY;
            }
            String str = LinkMonitor.LJIIIIZZ;
            if (LinkMonitor.LJII) {
                j6 = LinkMonitor.LJ;
                j7 = LinkMonitor.LIZIZ;
            } else {
                j6 = LinkMonitor.LJ;
                j7 = LinkMonitor.LIZJ;
            }
            InteractLinkFullLinkMonitor.LJJIIJ(linkSource, str, j6 - j7, false);
            if (LinkMonitor.LJII) {
                j8 = LinkMonitor.LJI;
                j9 = LinkMonitor.LIZIZ;
            } else {
                j8 = LinkMonitor.LJI;
                j9 = LinkMonitor.LIZJ;
            }
            if (j8 - j9 > 0) {
                if (LinkMonitor.LJII) {
                    linkSource2 = InteractLinkFullLinkMonitor.LinkSource.APPLY_AUTO;
                } else {
                    linkSource2 = InteractLinkFullLinkMonitor.LinkSource.APPLY;
                }
                String str2 = LinkMonitor.LJIIIIZZ;
                if (LinkMonitor.LJII) {
                    j10 = LinkMonitor.LJI;
                    j11 = LinkMonitor.LIZIZ;
                } else {
                    j10 = LinkMonitor.LJI;
                    j11 = LinkMonitor.LIZJ;
                }
                long j14 = j10 - j11;
                if (LinkMonitor.LJII) {
                    j12 = LinkMonitor.LJ;
                    j13 = LinkMonitor.LIZIZ;
                } else {
                    j12 = LinkMonitor.LJ;
                    j13 = LinkMonitor.LIZJ;
                }
                InteractLinkFullLinkMonitor.LJJIIJ(linkSource2, str2, RangesKt___RangesKt.coerceAtLeast(j14, j12 - j13), true);
            }
        }
        LinkMonitor.LIZIZ();
        return Unit.INSTANCE;
    }
}
