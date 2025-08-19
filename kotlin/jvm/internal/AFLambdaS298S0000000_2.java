package kotlin.jvm.internal;

import X.AnonymousClass0507;
import X.C04L3;
import X.C04LW;
import X.C04QB;
import X.C04YG;
import X.C05H6;
import X.C05RU;
import X.C05VZ;
import X.C0M8B;
import X.C1039903vG;
import X.C1135404Pl;
import X.C1141604Rv;
import X.C1150804Vj;
import X.C1283704tU;
import X.C1293204v1;
import X.C1298004vn;
import X.C1299804w5;
import X.C1436105cy;
import X.C1447505eo;
import X.C1451805fV;
import X.C1452105fY;
import X.C1482705kU;
import X.C1486070ofK;
import X.C1497305mq;
import X.C1506605oL;
import X.C160T;
import X.C160U;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1666506Xs;
import X.C1756906nc;
import X.C183P;
import X.C1900440zRf;
import X.C1FNT;
import X.C21248617yr;
import X.C309360Bxj;
import X.C826900WPd;
import X.HandlerC1438505dM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1591810rPs;
import X.InterfaceC1608306Bi;
import X.InterfaceC2278981E2b;
import X.ViewOnClickListenerC1230104kq;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryEditFragment;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySearchFragment;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySelectFragment;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.enterroom.UpdateLastEnterRoomTimeTask;
import com.bytedance.android.livesdk.config.FIX_DUMPLICATION_ROOM_STOP_OPT;
import com.bytedance.android.livesdk.config.LIVE_PANEL_COVER_OPT_TYPE;
import com.bytedance.android.livesdk.config.LIVE_ROOM_END_VIP_COUNT_DOWN_SECONDS;
import com.bytedance.android.livesdk.config.LiveSettingConstants;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntrySettingDetailSwitchExp;
import com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordGuideConfig;
import com.ss.android.ugc.aweme.closefriends.dialog.CloseFriendsExplanationConfig;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorLoading;
import com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyApi;
import com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneApi;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailRVAdapter;
import com.ss.android.ugc.aweme.friends.experiment.CloseFriendsGuideSettings;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldDialogConfig;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanSetting;
import com.ss.android.ugc.aweme.im.abtest.ImCleanStorageTimeoutSetting;
import com.ss.android.ugc.aweme.im.abtest.SmartAssistantExplanationSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingSetting;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import com.ss.android.ugc.aweme.im.test.test_constants.RelationSelectScene;
import com.ss.android.ugc.aweme.im.test.test_pressure.view.fragment.RelationSelectFragment;
import com.ss.android.ugc.aweme.jingxuan.ReeditVideoDownLoadScene;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.localize.debug.history.LocalizeLogDatabaseInfoWindowKt;
import com.ss.android.ugc.aweme.localize.debug.history.LocalizeLogWindowEnable;
import com.ss.android.ugc.aweme.localize.debug.history.State;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletCenterFeedColumnExp;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.BusinessAccountProtocolSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.ChapterKnowledgeConfigSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene$horizontalDividerDecoration$2$1$1;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragment;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.feedback.PlayerFeedbackDialogFragment;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public class AFLambdaS298S0000000_2 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(195);
    public final int $t;

    public static AFLambdaS298S0000000_2 get$arr$(int i) {
        AFLambdaS298S0000000_2 aFLambdaS298S0000000_2 = (AFLambdaS298S0000000_2) arr$.get(i);
        if (aFLambdaS298S0000000_2 != null) {
            return aFLambdaS298S0000000_2;
        }
        arr$.compareAndSet(i, null, new AFLambdaS298S0000000_2(i));
        return (AFLambdaS298S0000000_2) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return "longer_video/guide/chapter_create_guide.webp";
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return "longer_video/guide/chapter_points_create_guide.webp";
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return "onClick";
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return "onLongClick  true";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS298S0000000_2(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_clipboard_sp", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("new_moment_browse_record_guide_dialog_keva_name", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new ECTransferInterceptorLoading();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new RecyclerView.ItemDecoration() { // from class: X.05Ux
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.bottom = DuxUnitExtensionKt.dp2px(9);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Keva.getRepo("screenshot_panel");
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new QuestionAnswerDetailRVAdapter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new IMLog2Delegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new RelationSelectFragment(RelationSelectScene.CREATE_GROUP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new C0M8B();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new RelationSelectFragment(RelationSelectScene.SEND_MSG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new Bundle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new ReeditVideoDownLoadScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Keva.getRepo("payment_pay_success_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Keva.getRepo("recall_personal_recommend");
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new C05H6();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new PlayerFeedbackDialogFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new C1299804w5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new C05VZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Keva.getRepo("profile_collect_folder_manage_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new WatchLaterListFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("watch_later_diversion_keva", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Keva.getRepo("watch_later_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new C1506605oL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new RecyclerView.ItemDecoration() { // from class: X.05UP
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition != 1) {
                    if (childAdapterPosition != 2) {
                        if (childAdapterPosition != 5) {
                            if (childAdapterPosition != 6) {
                                return;
                            }
                        }
                    }
                    outRect.left = C1621630sBy.LIZJ(6.0f);
                    return;
                }
                outRect.right = C1621630sBy.LIZJ(6.0f);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Lazy lazy = PublicScreenABHelper.LIZ;
        return C1150804Vj.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new ViewOnClickListenerC1230104kq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new PreviewCategoryEditFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new RoomContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new UpdateLastEnterRoomTimeTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new PreviewCategorySearchFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new C1FNT(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new C1666506Xs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new RecyclerView.ItemDecoration() { // from class: X.05Tu
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildLayoutPosition(view) > 0) {
                    outRect.left = C1621630sBy.LIZJ(8.0f);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new PreviewCategorySelectFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return (EnterpriseRequestPhoneApi) C1039903vG.LIZ(EnterpriseRequestPhoneApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return (EnterpriseRequestPhoneApi) C1039903vG.LIZ(EnterpriseRequestPhoneApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Long.valueOf(DeviceInfo.getAvailableInternalStorageSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Task.call(new Callable() { // from class: X.05oF
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Context topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    topActivity = C1740710vI2.LIZJ();
                }
                DuxToast.showText(topActivity, R.string.__res_0x7f113c0f);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Task.call(new Callable() { // from class: X.05oG
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Context topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    topActivity = C1740710vI2.LIZJ();
                }
                DuxToast.showText(topActivity, R.string.__res_0x7f113c0f);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f115283);
        if (strLJJIII == null) {
            return "";
        }
        return strLJJIII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11527d);
        if (strLJJIII == null) {
            return "";
        }
        return strLJJIII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#20161823"));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        C160T c160t = C160U.LIZ;
        if (c160t != null) {
            c160t.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new C1283704tU("default", null, true, true, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(AVScreenAdaptPresenter.LIZ.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(91.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(112.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(25.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(86.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(98.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(16.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(14.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(6.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f1198f2), 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<String[]>() { // from class: X.04WT
            {
                String[] strArr = new String[0];
                String[] strArr2 = new String[0];
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SSettingKey<Long>() { // from class: X.04V7
            {
                Long.valueOf(PageSessionHandleDelay.DEFAULT);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SSettingKey<Long>() { // from class: X.04VD
            {
                Long.valueOf(PageSessionHandleDelay.DEFAULT);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return C04LW.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SSettingKey<Long>() { // from class: X.04Ug
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(16.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(375.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return C1135404Pl.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return C1135404Pl.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SSettingKey<Long>() { // from class: X.04SG
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return LIVE_PANEL_COVER_OPT_TYPE.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04Tg
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04Th
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Long>() { // from class: X.04TM
            {
                Long.valueOf(PageSessionHandleDelay.DEFAULT);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return LIVE_ROOM_END_VIP_COUNT_DOWN_SECONDS.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        ((LinkedHashMap) C1141604Rv.LIZ).clear();
        C1141604Rv.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
        if (iPushStreamService != null) {
            iPushStreamService.releaseRecordLiveStream();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        com.bytedance.android.live.core.utils.ToastUtil.centerToast(R.string.__res_0x7f11a443);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        com.bytedance.android.live.core.utils.ToastUtil.centerToast(R.string.__res_0x7f11a443);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Boolean>() { // from class: X.04TK
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SSettingKey<List<? extends String>>() { // from class: X.04QL
            {
                List<String> list = LiveSettingConstants.LIVE_START_FLOAT_WINDOW_ACCESS_DEFAULT_LIST;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04Vn
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04Vh
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04Vl
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04W1
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04Vs
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04Vp
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SettingKey<Integer>() { // from class: X.04Vr
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SSettingKey<Boolean>() { // from class: X.04TH
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return FIX_DUMPLICATION_ROOM_STOP_OPT.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SSettingKey<Boolean>() { // from class: X.04TI
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(C1621630sBy.LIZJ(120.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new SSettingKey<Integer>() { // from class: X.04TG
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Boolean.valueOf(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin());
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, currentActivity, "当前通话存在风险，未成年用户无法接听", null, null, 0, false, null, false, 252, null);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        ABManager aBManager = ABManager.getInstance();
        C1436105cy c1436105cy = C2RecommendEntrySettingDetailSwitchExp.LIZ;
        C1436105cy c1436105cy2 = (C1436105cy) aBManager.getValueSafely(true, "c2_recommend_entry_setting_switch_detail", 31744, C1436105cy.class, c1436105cy);
        if (c1436105cy2 != null) {
            return c1436105cy2;
        }
        return c1436105cy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1451805fV c1451805fV = NewMomentBrowseRecordGuideConfig.LIZIZ;
        C1451805fV c1451805fV2 = (C1451805fV) settingsManager.getValueSafely("new_moment_browse_record_guide_alert_config", C1451805fV.class, c1451805fV);
        if (c1451805fV2 != null) {
            return c1451805fV2;
        }
        return c1451805fV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1452105fY c1452105fY = CloseFriendsExplanationConfig.LIZIZ;
        C1452105fY c1452105fY2 = (C1452105fY) settingsManager.getValueSafely("close_friends_explanation_alert_config", C1452105fY.class, c1452105fY);
        if (c1452105fY2 != null) {
            return c1452105fY2;
        }
        return c1452105fY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return (UGLinkProxyApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(UGLinkProxyApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), C1900440zRf.LJFF(R.string.__res_0x7f115c08), null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(DimensUtilKt.getDp(8));
        return builderNewBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null) {
            return null;
        }
        return room.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return (CloseFriendsGuideSettings.CloseFriendsGuideContent) SettingsManager.getInstance().getValueSafely("closefriends_guide_settings_explain_text", CloseFriendsGuideSettings.CloseFriendsGuideContent.class, CloseFriendsGuideSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1482705kU c1482705kU = IMMsgPunishFoldDialogConfig.LIZ;
        C1482705kU c1482705kU2 = (C1482705kU) settingsManager.getValueSafely("im_msg_punish_fold_dialog_config", C1482705kU.class, c1482705kU);
        if (c1482705kU2 != null) {
            return c1482705kU2;
        }
        return c1482705kU;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        C1447505eo c1447505eo = (C1447505eo) SettingsManager.getInstance().getValueSafely("im_chat_disk_manage_config", C1447505eo.class, ImChatStorageCleanSetting.LIZ);
        if (c1447505eo == null) {
            return new C1447505eo();
        }
        return c1447505eo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        boolean z;
        if (((Number) ImCleanStorageTimeoutSetting.LIZIZ.getValue()).longValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("im_clean_storage_timeout_setting", 30000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1293204v1 c1293204v1 = SmartAssistantExplanationSettings.LIZ;
        C1293204v1 c1293204v12 = (C1293204v1) settingsManager.getValueSafely("im_smart_assistant_explanation", C1293204v1.class, c1293204v1);
        if (c1293204v12 != null) {
            return c1293204v12;
        }
        return c1293204v1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        return String.valueOf(currentUserIdStr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        boolean zBooleanValue;
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_resources_use_livesdk", Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "localize_log_window_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("fix_notice_settings_recycling", 0) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        return String.valueOf(currentUserIdStr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        boolean z;
        if (!((Boolean) PlayletCenterFeedColumnExp.LIZIZ.getValue()).booleanValue() && !PlayletCenterFeedColumnExp.LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_center_feed_column", 31744, 0) != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_center_feed_column", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Integer.valueOf((int) ApplicationUtil.INSTANCE.getApplication().getResources().getDimension(R.dimen.__res_0x7f070960));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Float.valueOf(ApplicationUtil.INSTANCE.getApplication().getResources().getDimension(R.dimen.uikit_default_title_bar_height));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        ABManager aBManager = ABManager.getInstance();
        C1298004vn c1298004vn = RecallPersonalRecommendExperiment.LIZ;
        C1298004vn c1298004vn2 = (C1298004vn) aBManager.getValueSafely(true, "recall_personal_recommend", 31744, C1298004vn.class, c1298004vn);
        if (c1298004vn2 == null) {
            C1298004vn c1298004vn3 = RecallPersonalRecommendExperiment.LIZ;
            return c1298004vn;
        }
        return c1298004vn2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        return String.valueOf(currentUserIdStr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return (BusinessAccountProtocolSettings.Config[]) SettingsManager.getInstance().getValueSafely("setting_business_account_protocol_config", BusinessAccountProtocolSettings.Config[].class, BusinessAccountProtocolSettings.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ChapterKnowledgeConfigSettings.LIZ;
        AnonymousClass0507 anonymousClass0507 = (AnonymousClass0507) settingsManager.getValueSafely("chapter_knowledge_config", AnonymousClass0507.class, null);
        if (anonymousClass0507 == null) {
            return new AnonymousClass0507();
        }
        return anonymousClass0507;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_publish_video_chapter_guide", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        return String.valueOf(currentUserIdStr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(UnitUtils.dp2px(8));
        return builderNewBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(UnitUtils.dp2px(8));
        return builderNewBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1162204Zt<Room> room;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) c1627510sLSLJFF;
        if (commonRoomContext == null || (room = commonRoomContext.getRoom()) == null) {
            return null;
        }
        return room.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Boolean.valueOf(C04L3.LIZ.getValue().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        boolean zLJIIIIZZ;
        InterfaceC2278981E2b liveMultiTabHandler;
        IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
        if (iRoomService != null && (liveMultiTabHandler = iRoomService.getLiveMultiTabHandler()) != null) {
            zLJIIIIZZ = liveMultiTabHandler.LJIIIIZZ();
        } else {
            zLJIIIIZZ = false;
        }
        return Boolean.valueOf(zLJIIIIZZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        boolean zLJIIIIZZ;
        InterfaceC2278981E2b liveMultiTabHandler;
        IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
        if (iRoomService != null && (liveMultiTabHandler = iRoomService.getLiveMultiTabHandler()) != null) {
            zLJIIIIZZ = liveMultiTabHandler.LJIIIIZZ();
        } else {
            zLJIIIIZZ = false;
        }
        return Boolean.valueOf(zLJIIIIZZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.05dM
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0126  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LJI(android.os.Message r10) {
                /*
                    Method dump skipped, instructions count: 355
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC1438505dM.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "PlatformPlayerInnerDrawOptimizer$handler$2_invoke");
        return (HandlerC1438505dM) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            return Boolean.valueOf(currentClient.isVideoHorizontal());
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Pair<Integer, Integer> videoSize;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null || (videoSize = currentClient.getVideoSize()) == null) {
            return new Pair(0, 0);
        }
        return videoSize;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            return "";
        }
        return currentUserIdStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null) {
            return null;
        }
        return room.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        int i;
        if (FoldScreenUtils.LJFF() && FoldScreenUtils.LJ()) {
            i = 16;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        return Long.valueOf(new SSettingKey<Integer>() { // from class: X.04UB
            {
                Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
            }
        }.getValue().intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) throws Resources.NotFoundException {
        int iLJJII;
        if (PadConfigUtils.LIZ()) {
            iLJJII = 0;
        } else {
            iLJJII = C1621630sBy.LJJII();
        }
        return Integer.valueOf(iLJJII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ == null || (room = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value = room.getValue()) == null) {
            return (IRoom) C21248617yr.LIZLLL(IRoom.class);
        }
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C04QB hostService = TTLiveSDKContext.getHostService();
        boolean z = false;
        if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && interfaceC1485280oe3LJIIIIZZ.isLogin()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C04QB hostService = TTLiveSDKContext.getHostService();
        boolean z = false;
        if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && interfaceC1485280oe3LJIIIIZZ.isLogin()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C04QB hostService = TTLiveSDKContext.getHostService();
        boolean z = false;
        if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && interfaceC1485280oe3LJIIIIZZ.isLogin()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        float f = 18;
        gradientDrawable.setSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        gradientDrawable.setShape(1);
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1497305mq c1497305mq = ImMessageTabShowLoadingSetting.LIZ;
            C1497305mq c1497305mq2 = (C1497305mq) settingsManager.getValueSafely("im_show_status_in_message_tab_setting", C1497305mq.class, c1497305mq);
            if (c1497305mq2 != null) {
                return c1497305mq2;
            }
            return c1497305mq;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.ImMessageTabShowLoadingSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return ImMessageTabShowLoadingSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Activity topActivity;
        if (LocalizeLogDatabaseInfoWindowKt.LIZLLL() != State.CLOSE && !LocalizeLogDatabaseInfoWindowKt.LIZIZ && ((Boolean) LocalizeLogWindowEnable.LIZ.getValue()).booleanValue() && (topActivity = ActivityStack.getTopActivity()) != null) {
            LocalizeLogDatabaseInfoWindowKt.LIZIZ = true;
            LocalizeLogDatabaseInfoWindowKt.LIZ(topActivity);
            topActivity.getApplication().registerActivityLifecycleCallbacks(LocalizeLogDatabaseInfoWindowKt.LJFF);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        C05RU c05ru = new C05RU(UIUtils.dip2Px(0.5f), UIUtils.dip2Px(9.0f), UIUtils.dip2Px(9.0f), UIUtils.dip2Px(10.0f));
        BaseSlideScene$horizontalDividerDecoration$2$1$1 baseSlideScene$horizontalDividerDecoration$2$1$1 = (BaseSlideScene$horizontalDividerDecoration$2$1$1) new Function2<View, Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene$horizontalDividerDecoration$2$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(View view, Integer num) {
                boolean z;
                View v = view;
                int iIntValue = num.intValue();
                Intrinsics.checkNotNullParameter(v, "v");
                if (iIntValue == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Intrinsics.checkNotNullParameter(baseSlideScene$horizontalDividerDecoration$2$1$1, "<set-?>");
        c05ru.f = baseSlideScene$horizontalDividerDecoration$2$1$1;
        return c05ru;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Room value;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) c1627510sLSLJFF;
        if (commonRoomContext == null) {
            ALogger.e("PrompterDataContext", "data context is null, ops");
        } else {
            InterfaceC1162204Zt<Room> room = commonRoomContext.getRoom();
            if (room != null && (value = room.getValue()) != null) {
                return value;
            }
        }
        return new Room();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        IRoom value = null;
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        }
        if (!(value instanceof IRoom) || value == null) {
            return (IRoom) C21248617yr.LIZLLL(IRoom.class);
        }
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        int i = 0;
        do {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null && !StringsKt__StringsKt.isBlank(currentUserIdStr)) {
                Intrinsics.checkNotNull(currentUserIdStr);
                return currentUserIdStr;
            }
            i++;
        } while (i < 5);
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Room currentRoom;
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService == null || (currentRoom = iLiveRoomService.getCurrentRoom()) == null) {
            return null;
        }
        C04YG c04yg = RoomContext.R9;
        long roomId = currentRoom.getRoomId();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(roomId, null);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.Y7.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[278]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
        float f = 16;
        gradientDrawable.setSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
        return gradientDrawable;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        float f = 16;
        gradientDrawable.setSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS298S0000000_2 aFLambdaS298S0000000_2) {
        Map<Integer, Class<? extends View>> preTetrisLayout;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d4198), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d3ed9), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d3ea0), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d3ea1), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d3ed8), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d3e23), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d3edc), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d3e41), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d4196), null));
        mapMutableMapOf.putAll(((INavigationService) ServiceManager.LJIIJ(INavigationService.class)).getPreTetrisLayout());
        InterfaceC1608306Bi interfaceC1608306BiLJIILL = C1756906nc.LJIILL();
        if (interfaceC1608306BiLJIILL != null && (preTetrisLayout = interfaceC1608306BiLJIILL.getPreTetrisLayout()) != null) {
            mapMutableMapOf.putAll(preTetrisLayout);
        }
        return mapMutableMapOf;
    }
}
