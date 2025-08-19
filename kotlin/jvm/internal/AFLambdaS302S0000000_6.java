package kotlin.jvm.internal;

import O.O;
import X.AbstractC280210Aro;
import X.C04O4;
import X.C0B0L;
import X.C0B9P;
import X.C0BQ5;
import X.C0BQL;
import X.C0BQM;
import X.C0BST;
import X.C0BTK;
import X.C0C7H;
import X.C0C7S;
import X.C0CCM;
import X.C0CDM;
import X.C0CKO;
import X.C0CKT;
import X.C0CL9;
import X.C0CLQ;
import X.C0PAU;
import X.C0PQI;
import X.C0PZH;
import X.C0Q6W;
import X.C1079600e5j;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C17GE;
import X.C183P;
import X.C18567078w;
import X.C1887107Ko;
import X.C271530Ado;
import X.C274640Aip;
import X.C274760Aj1;
import X.C274970AjM;
import X.C274980AjN;
import X.C275170Ajg;
import X.C275310Aju;
import X.C275980Akz;
import X.C276580Alx;
import X.C276900AmT;
import X.C277790Anu;
import X.C279310AqM;
import X.C279360AqR;
import X.C279370AqS;
import X.C279520Aqh;
import X.C280040ArX;
import X.C280160Arj;
import X.C280230Arq;
import X.C280950At0;
import X.C282260Av7;
import X.C283770AxY;
import X.C284340AyT;
import X.C284350AyU;
import X.C288050BAq;
import X.C289860BHp;
import X.C290150BIs;
import X.C292000BPv;
import X.C294540BZp;
import X.C294730Ba8;
import X.C294740Ba9;
import X.C299410Bhg;
import X.C299900BiT;
import X.C299930BiW;
import X.C301440Bkx;
import X.C302980BnR;
import X.C303200Bnn;
import X.C305570Brc;
import X.C307960BvT;
import X.C308920Bx1;
import X.C308930Bx2;
import X.C308960Bx5;
import X.C310440BzT;
import X.C311320C2d;
import X.C311350C2g;
import X.C311530C2y;
import X.C311540C2z;
import X.C312850C8a;
import X.C313870CBy;
import X.C316020CKf;
import X.C316270CLe;
import X.C442650HHg;
import X.C650550PWw;
import X.C668970Q5s;
import X.C787200Unb;
import X.C849740XEz;
import X.InterfaceC279100Aq1;
import X.InterfaceC280400As7;
import X.InterfaceC282200Av1;
import X.InterfaceC282230Av4;
import X.InterfaceC285250Azw;
import X.InterfaceC285470B0s;
import X.InterfaceC309000Bx9;
import X.InterfaceC314030CCo;
import X.InterfaceC789310Ur0;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcastgame.qrcode.QRCodeServiceImpl;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.commonui.LivePadAdaptMultiWin;
import com.bytedance.android.live.core.feature.DynamicDataRespItem;
import com.bytedance.android.live.core.feature.RoomFeatureUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.log.ALoggerConfigHelper;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.ILiveEffectContextService;
import com.bytedance.android.live.effect.api.IMiddlewareEffectService;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractAdminContext;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractAnchorContext;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractGuestContext;
import com.bytedance.android.live.liveinteract.linkpanel.vm.AdminInviteAndApplyViewModel;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.videotalk.ui.theme.VideoLiveThemeReporter;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatAnchorDataContext;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatGlobalDataContext;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatGuestDataContext;
import com.bytedance.android.live.livelink.guestlink.api.GuestLinkApiManager;
import com.bytedance.android.live.livelink.guestlink.msg.GuestLinkMsgManager;
import com.bytedance.android.live.livelink.guestlink.timer.GuestLinkCountDownManager;
import com.bytedance.android.live.livelink.multilink.msg.LinkMsgManager;
import com.bytedance.android.live.livepkaudience.PkAudienceLinkServiceImp;
import com.bytedance.android.live.livepkaudience.context.LinkPkInteractAdminContext;
import com.bytedance.android.live.livepkaudience.context.LinkPkInteractAnchorContext;
import com.bytedance.android.live.livepkaudience.context.LinkPkInteractGuestContext;
import com.bytedance.android.live.multilink.impl.InteractService;
import com.bytedance.android.live.network.impl.utils.PATH;
import com.bytedance.android.live.network.impl.utils.Scene;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.search.impl.search.LiveSearchService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService;
import com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate;
import com.bytedance.android.livehostapi.business.multitask.LiveIndependentConfig;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livelite.settings.LiveLiteSettings;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.ability.LiveLoggerScheduleAtomicAbility;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.AudienceSDKServiceImpl;
import com.bytedance.android.livesdk.chatroom.log.LiveFragmentTracer;
import com.bytedance.android.livesdk.chatroom.log.LiveFragmentTracer$pickLogFunction$2;
import com.bytedance.android.livesdk.chatroom.log.LiveFragmentTracer$pickLogFunction$3;
import com.bytedance.android.livesdk.chatroom.log.LiveFragmentTracer$pickLogFunction$4;
import com.bytedance.android.livesdk.chatroom.log.LiveFragmentTracer$pickLogFunction$5;
import com.bytedance.android.livesdk.chatroom.log.LiveFragmentTracer$pickLogFunction$6;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager;
import com.bytedance.android.livesdk.config.KtvMidiCalFactorConfig;
import com.bytedance.android.livesdk.config.KtvSingHotConfig;
import com.bytedance.android.livesdk.config.KtvSingRankConfig;
import com.bytedance.android.livesdk.config.LIVE_GAME_ENTER_ROOM_OPTIMIZE;
import com.bytedance.android.livesdk.config.LIVE_GAME_ENTER_ROOM_OPTIMIZE_V2;
import com.bytedance.android.livesdk.config.LIVE_UPDATE_SINGER_ON_SONGE_CHANGE;
import com.bytedance.android.livesdk.config.LiveKtvConfig;
import com.bytedance.android.livesdk.config.LiveKtvLyricsSetting;
import com.bytedance.android.livesdk.config.LiveKtvRTChorusBusinessConfig;
import com.bytedance.android.livesdk.config.LiveKtvRTChorusVolumeConfig;
import com.bytedance.android.livesdk.config.LiveKtvRealtimeChorusDynamicSettingConfig;
import com.bytedance.android.livesdk.config.RTChorusNetCellularConfig;
import com.bytedance.android.livesdk.config.RTChorusNetDetectConfig;
import com.bytedance.android.livesdk.config.RTChorusPublishDictConfig;
import com.bytedance.android.livesdk.config.RealTimeChorusDownloadOptConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.VIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG;
import com.bytedance.android.livesdk.config.interact.BarrageGameCleanScreenConfig;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvAnchorDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvGuestDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvRoomGlobalDataContext;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusGlobalDataContext;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorDataContext;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.guest.RealTimeChorusGuestDataContext;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.monitor.AppBackgroundMonitor;
import com.bytedance.android.livesdk.performance.aapleasure.AtomicAbilityLabel;
import com.bytedance.android.livesdk.radio.AudioLiveThemeReporter;
import com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideStrategy;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomExtra;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig;
import com.bytedance.android.livesdkapi.model.PlayerPrePrepareConfig;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creationkit.domainservice.utils.AppEventUtils;
import com.bytedance.creationkit.jni.INPMonitor;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.experiment.FpsMonitorExtraSampleHitExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FeedReduceRenderNodeExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedReduceRenderNodeLayoutTypeConfig;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarYConstrainExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDrawChildForceFrameLayoutOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDrawChildOpt;
import com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractUseSelfBehavior;
import com.ss.android.ugc.aweme.search.view.LongClickLinearLayout;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.vcd.IVcdApi;
import com.ss.android.ugc.vcd.Vcd;
import com.ss.android.ugc.vcd.VcdApiImpl;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.view.webcore.CodeCacheManager;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class AFLambdaS302S0000000_6 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(370);
    public final int $t;

    public static AFLambdaS302S0000000_6 get$arr$(int i) {
        AFLambdaS302S0000000_6 aFLambdaS302S0000000_6 = (AFLambdaS302S0000000_6) arr$.get(i);
        if (aFLambdaS302S0000000_6 != null) {
            return aFLambdaS302S0000000_6;
        }
        arr$.compareAndSet(i, null, new AFLambdaS302S0000000_6(i));
        return (AFLambdaS302S0000000_6) arr$.get(i);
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
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Ari
            public static boolean b = true;

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    boolean z = ALoggerConfigHelper.LIZ;
                    ALoggerConfigHelper.LIZ = true;
                } else if (b) {
                    boolean z2 = ALoggerConfigHelper.LIZ;
                    ALoggerConfigHelper.LIZ = false;
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                String str;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Object obj = property.get("support_auto_recover");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        b = Intrinsics.areEqual(str, ProfileManager.VERSION);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.co.log.LiveALoggerScheduleAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("LiveALoggerScheduleAtomicAbility", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Arg
            public static boolean b = true;

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    int i2 = C1155604Xf.LIZ;
                    return true;
                }
                if (!b) {
                    return true;
                }
                int i3 = C1155604Xf.LIZ;
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                String str;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Object obj = property.get("support_auto_recover");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        b = Intrinsics.areEqual(str, ProfileManager.VERSION);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.beh.LiveUserBehaviorScheduleAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("LiveUserBehaviorScheduleAtomicAbility", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Arh
            public static boolean b = true;

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    boolean z = C918080ZtD.LIZ;
                    C918080ZtD.LIZ = true;
                } else if (b) {
                    boolean z2 = C918080ZtD.LIZ;
                    C918080ZtD.LIZ = false;
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                String str;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Object obj = property.get("support_auto_recover");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        b = Intrinsics.areEqual(str, ProfileManager.VERSION);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.con1.abi.LiveMoveSamplingScheduleAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("LiveMoveSamplingScheduleAtomicAbility", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Auu
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286670B5i.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286670B5i.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286670B5i.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286670B5i.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkRadioBasePerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-RadioBase", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Auy
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286730B5o.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286730B5o.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286730B5o.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286730B5o.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkVideoLinkEnablePerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-VideoLinkEnable", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Aux
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286710B5m.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286710B5m.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286710B5m.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286710B5m.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkToolbarPerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-Toolbar", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Auv
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286690B5k.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286690B5k.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286690B5k.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286690B5k.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkShakeMatchPerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-ShakeMatch", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Auq
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286680B5j.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286680B5j.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286680B5j.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286680B5j.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Object obj;
                Map map;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map2 = b;
                    ((LinkedHashMap) map2).clear();
                    map2.putAll(property);
                    Object obj2 = property.get(MiPushMessage.KEY_EXTRA);
                    objCreateFailure = null;
                    if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                        obj = map.get("duration");
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof Integer) && ((Integer) obj) != null) {
                        BehaviorSubject<C286750B5q> behaviorSubject = C286680B5j.LIZ;
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkSeiConsumePerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-SeiConsume", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Auz
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    boolean z = C286620B5d.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286620B5d.LIZ = false;
                    C286620B5d.LIZIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                boolean z2 = C286620B5d.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286620B5d.LIZ = true;
                C286620B5d.LIZIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkDynamicBgPerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-DynamicBg", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Av0
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286720B5n.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286720B5n.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286720B5n.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286720B5n.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkVideoEffectPerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-VideoEffect", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Aup
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLevelChange ");
                sb.append(i);
                ALogger.i("MultiLinkAtomicAbility-Base", StringBuilderCache.release(sb));
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286630B5e.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286630B5e.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286630B5e.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286630B5e.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                ALogger.i("MultiLinkAtomicAbility-Base", "onPropertyChange " + property);
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkBasePerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-Base", "setProperty error " + thM1869exceptionOrNullimpl.getMessage());
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Aur
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286640B5f.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286640B5f.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286640B5f.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286640B5f.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkExtremePerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-Extreme", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Auw
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286700B5l.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286700B5l.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286700B5l.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286700B5l.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkTeamBattleBasePerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-TeamBattle", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Aus
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286650B5g.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286650B5g.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286650B5g.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286650B5g.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkKtvBasePerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-KtvBase", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Aut
            public static final Map<String, Object> b = new LinkedHashMap();

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                if (i < 0) {
                    BehaviorSubject<C286750B5q> behaviorSubject = C286660B5h.LIZ;
                    Map<String, Object> propertyMap = b;
                    Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
                    C286660B5h.LIZ.onNext(new C286750B5q(false, propertyMap));
                    return true;
                }
                BehaviorSubject<C286750B5q> behaviorSubject2 = C286660B5h.LIZ;
                Map<String, Object> propertyMap2 = b;
                Intrinsics.checkNotNullParameter(propertyMap2, "propertyMap");
                C286660B5h.LIZ.onNext(new C286750B5q(true, propertyMap2));
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(property, "property");
                try {
                    Map<String, Object> map = b;
                    ((LinkedHashMap) map).clear();
                    map.putAll(property);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.pe.MultiLinkKtvPreviewSongPerfAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("MultiLinkAtomicAbility-KtvPreviewSong", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C280160Arj.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C282260Av7.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InputFilter() { // from class: X.0BC6
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                Intrinsics.checkNotNull(spanned);
                if (StringsKt__StringsKt.isBlank(spanned)) {
                    Intrinsics.checkNotNull(charSequence);
                    if (StringsKt__StringsKt.isBlank(charSequence)) {
                        return "";
                    }
                    return null;
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InputFilter() { // from class: X.0BC7
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                Intrinsics.checkNotNull(spanned);
                if (StringsKt__StringsKt.isBlank(spanned)) {
                    Intrinsics.checkNotNull(charSequence);
                    if (StringsKt__StringsKt.isBlank(charSequence)) {
                        return "";
                    }
                    return null;
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InputFilter() { // from class: X.0BC8
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                Intrinsics.checkNotNull(spanned);
                if (StringsKt__StringsKt.isBlank(spanned)) {
                    Intrinsics.checkNotNull(charSequence);
                    if (StringsKt__StringsKt.isBlank(charSequence)) {
                        return "";
                    }
                    return null;
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InputFilter() { // from class: X.0BBq
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                CharSequence charSequenceTrim;
                if (charSequence != null && (charSequenceTrim = StringsKt__StringsKt.trim(charSequence)) != null && !StringsKt__StringsKt.isBlank(charSequenceTrim) && !charSequenceTrim.toString().contentEquals("\n")) {
                    return null;
                }
                return "";
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS302S0000000_6(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C668970Q5s.LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        int i = C308960Bx5.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        int i = C308960Bx5.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InteractAnchorContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C294740Ba9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InteractGuestContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InteractAdminContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C0C7S.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C849740XEz();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new JsonObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new AdminInviteAndApplyViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new AdminInviteAndApplyViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C294740Ba9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new VideoLiveThemeReporter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0PZH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new GuestLinkApiManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new GuestLinkCountDownManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new GuestLinkMsgManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C299900BiT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C299410Bhg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C316020CKf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new LinkMsgManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C299930BiW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C316270CLe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0CLQ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0CL9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C849740XEz();
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new LinkPkInteractAnchorContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C294730Ba8();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new LinkPkInteractGuestContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new LinkPkInteractAdminContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new AdminInviteAndApplyViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0CKO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new VoiceChatAnchorDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new VoiceChatGlobalDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new AdminInviteAndApplyViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C294740Ba9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new VoiceChatGuestDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new VoiceChatGlobalDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0CKO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new HashSet(10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new Stack();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C310440BzT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        AnchorMainPostOptUtils.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C271530Ado.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new LiveRoomCacheManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new LinearSnapHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new AdminInviteAndApplyViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C294740Ba9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0CKO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new KtvAnchorDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new KtvRoomGlobalDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0CKO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new KtvGuestDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new KtvRoomGlobalDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new AdminInviteAndApplyViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0CKO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new RealTimeChorusAnchorDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new RealTimeChorusGlobalDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0CKO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new RealTimeChorusGuestDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new RealTimeChorusGlobalDataContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new LiveSlideUpTipsGuideStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C279370AqS(BaseFeedMonitor.Scene.SERVICE_SCENE_INNER_DRAW);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new RecyclerView.ItemDecoration() { // from class: X.0BNx
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildViewHolder(view) instanceof C0OGH) {
                    outRect.bottom = UtilityKotlinExtentionsKt.LIZJ(4);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new RecyclerView.ItemDecoration() { // from class: X.0BNy
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildViewHolder(view) instanceof C0OIF) {
                    outRect.bottom = UtilityKotlinExtentionsKt.LIZJ(8);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new QRCodeServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InteractService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new AudienceSDKServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new LiveSearchService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new PkAudienceLinkServiceImp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C18567078w() { // from class: X.0BhG
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) throws JSONException {
                IAppBehaviorLogManager appBehaviorLogManager;
                Class<?> cls;
                String str;
                if (z2) {
                    return;
                }
                boolean z3 = AppBackgroundMonitor.LIZ;
                List<Class> allLiveActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllLiveActivity();
                if (allLiveActivity != null && !allLiveActivity.isEmpty()) {
                    Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
                    Iterator<T> it = allLiveActivity.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (topActivity != null) {
                            cls = topActivity.getClass();
                        } else {
                            cls = null;
                        }
                        if (Intrinsics.areEqual(cls, next)) {
                            boolean z4 = AppBackgroundMonitor.LIZ;
                            HashMap map = new HashMap();
                            String str2 = "back";
                            if (!z) {
                                str = "back";
                            } else {
                                str = "out";
                            }
                            map.put("turing_type", str);
                            map.put("turing_status", "live_room");
                            C2359291HGy.LIZLLL().sendLog("livesdk_turing_verify_background", map, Room.class, C274780Aj3.class);
                            JSONObject jSONObject = new JSONObject();
                            if (!z) {
                                str2 = "front";
                            }
                            jSONObject.put("status", str2);
                            C299160BhH.LIZ("background_switch", jSONObject);
                        }
                    }
                }
                IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService != null && (appBehaviorLogManager = iRoomModuleService.getAppBehaviorLogManager()) != null) {
                    appBehaviorLogManager.onAppBackground(z);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC282230Av4() { // from class: X.0Av6
            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                Lazy lazy = LiveLoggerScheduleAtomicAbility.LIZ;
                if (i < 0) {
                    LiveLoggerScheduleAtomicAbility.LIZIZ = true;
                    return true;
                }
                LiveLoggerScheduleAtomicAbility.LIZIZ = false;
                return true;
            }

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                String str;
                Intrinsics.checkNotNullParameter(property, "property");
                Lazy lazy = LiveLoggerScheduleAtomicAbility.LIZ;
                try {
                    Lazy lazy2 = LiveLoggerScheduleAtomicAbility.LIZ;
                    ((HashSet) lazy2.getValue()).clear();
                    Object obj = ((ConcurrentHashMap) property).get("live_forbidden_events");
                    Boolean boolValueOf = null;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    if ((obj instanceof String) && (str = (String) obj) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                        HashSet hashSet = (HashSet) lazy2.getValue();
                        HashSet hashSet2 = new HashSet(10);
                        hashSet2.addAll(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                        boolValueOf = Boolean.valueOf(hashSet.addAll(hashSet2));
                    }
                    Result.m1866constructorimpl(boolValueOf);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.abi.LiveLoggerScheduleAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new AudioLiveThemeReporter(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new INPMonitor() { // from class: X.0Atm
            @Override // com.bytedance.creationkit.jni.INPMonitor
            public void onEvent(String str, int i, String str2, long j, HashMap<String, String> map) {
                super.onEvent(str, i, str2, j, map);
                if (str != null && str.length() != 0) {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("error_msg", String.valueOf(str2)), TuplesKt.to("duration", String.valueOf(j)));
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            mapMutableMapOf.put(entry.getKey(), entry.getValue());
                        }
                    }
                    AppEventUtils.LIZ(str, mapMutableMapOf);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Keva.getRepo("familiar_close_friends_guide_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C1079600e5j();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return EmojiColumnsHelper.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC285470B0s() { // from class: X.0B0w
            @Override // X.InterfaceC285470B0s
            public final boolean LIZ(ViewGroup container, View child, long j) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(child, "child");
                return !C290140BIr.LIZ(child);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC285470B0s() { // from class: X.0BIu
            @Override // X.InterfaceC285470B0s
            public final boolean LIZ(ViewGroup container, View child, long j) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(child, "child");
                if ((child.getWidth() != 0 && child.getHeight() != 0) || child.getAnimation() != null) {
                    return false;
                }
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0B0L();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new InterfaceC285250Azw<C311540C2z, C311530C2y>() { // from class: X.0C2x
            /* JADX WARN: Type inference failed for: r0v2, types: [X.0C2y] */
            @Override // X.InterfaceC285250Azw
            public final C311530C2y LIZ(final View pageView, InterfaceC285270Azy interfaceC285270Azy) {
                final C311540C2z imageInfo = (C311540C2z) interfaceC285270Azy;
                Intrinsics.checkNotNullParameter(pageView, "pageView");
                Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                return new C0C30(pageView, imageInfo) { // from class: X.0C2y
                    {
                        Intrinsics.checkNotNullParameter(pageView, "pageView");
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pageView, R.id.kqp);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(imageInfo.LIZ));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.LJIILLIIL = 0;
                        lightenImageRequestBuilderLoad.display();
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C292000BPv();
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("subtitle_keva", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("recommend_hashtag", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("recommend_hashtag", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C283770AxY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C288050BAq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Keva.getRepo("gold_like_send_dialog");
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Vcd.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Vcd.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C294540BZp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "live_game_showTips_has_show_sp", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return LIVE_UPDATE_SINGER_ON_SONGE_CHANGE.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQI
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "live_game_showTips_pay_sp", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQJ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (String) C668970Q5s.LJJJLZIJ.getValue(null, C668970Q5s.LIZ[54]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SettingKey<Boolean>() { // from class: X.0Axt
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "live_game_showTips_start_sp", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (C294740Ba9) C183P.LJFF("GuestApplyViewModel");
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(C0Q6W.LJJLI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("AdminInviteAndApplyViewModel");
        if (c1627510sLSLJFF instanceof AdminInviteAndApplyViewModel) {
            return (AdminInviteAndApplyViewModel) c1627510sLSLJFF;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("AdminInviteAndApplyViewModel");
        if (c1627510sLSLJFF instanceof AdminInviteAndApplyViewModel) {
            return (AdminInviteAndApplyViewModel) c1627510sLSLJFF;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C275310Aju.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C0CDM.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJIIJ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ALogger.i("GuestLinkWidget", "onCheckSuccess");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ALogger.i("GuestLinkWidget", "onCheckFailed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return LiveInfraSettingKeys.LIVE_ROOM_MEMORY_OPT_V2.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C0BTK(VIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG.INSTANCE.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (BarrageGameCleanScreenConfig) C0Q6W.LLJJ.getValue(null, C0Q6W.LIZ[136]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ToastUtil.centerToast(R.string.__res_0x7f11af2f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C0BQ5.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C0C7H.LJIIJ().LJIILL(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (C294730Ba8) C183P.LJFF("PkGuestApplyViewModel");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (String) C668970Q5s.LJJJZ.getValue(null, C668970Q5s.LIZ[55]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C0BQ5.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DSLimitInterceptor$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C289860BHp("audience_vr_degrade_toast_last_timestamp", 0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C289860BHp("audience_vr_degrade_toast_total_num", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C289860BHp("audience_vr_effect_pk_toast_last_timestamp", 0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "key_live_search_sp", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<C290150BIs>() { // from class: X.0BIt
            {
                new C290150BIs();
                new C290150BIs();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C280950At0.LIZ().applicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        InterfaceC280400As7 aLog = C280950At0.LIZ().getALog();
        if (aLog == null) {
            return new InterfaceC280400As7() { // from class: X.0BdQ
                @Override // X.InterfaceC280400As7
                public final void w(String str) {
                    ALog.w("EnableHandleSeiFrequencyControl", str);
                }

                @Override // X.InterfaceC280400As7
                public final void d(String str, String str2) {
                    ALog.d(str, str2);
                }

                @Override // X.InterfaceC280400As7
                public final void e(String str, String str2) {
                    ALog.e(str, str2);
                }

                @Override // X.InterfaceC280400As7
                public final void i(String str, String str2) {
                    ALog.i(str, str2);
                }

                @Override // X.InterfaceC280400As7
                public final void e(String str, Throwable th) {
                    ALog.e(str, th);
                }

                @Override // X.InterfaceC280400As7
                public final void e(String str, String str2, Throwable th) {
                    ALog.e(str, str2, th);
                }
            };
        }
        return aLog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        InterfaceC279100Aq1.LIZ.getClass();
        return C280040ArX.LJI.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (PlayerPrePrepareConfig) LivePlayer.playerService().getConfig(PlayerPrePrepareConfig.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<LiveIndependentConfig>() { // from class: X.0AxG
            {
                new LiveIndependentConfig();
                new LiveIndependentConfig();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C04O4.LIZLLL("onStop", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService != null) {
            iLiveCellularService.enterLiveDraw();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService != null) {
            iLiveCellularService.exitLiveDraw();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQ6
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return BusinessDegradeStrategy.Companion.getDegradeStrategy("emoji_animation");
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return BusinessDegradeStrategy.Companion.getDegradeStrategy("emoji_sound");
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("GuestApplyViewModel");
        if (c1627510sLSLJFF instanceof C294740Ba9) {
            return (C294740Ba9) c1627510sLSLJFF;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (LiveKtvRTChorusVolumeConfig) C668970Q5s.LJJJLL.getValue(null, C668970Q5s.LIZ[53]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<C0PAU>() { // from class: X.0BQ3
            {
                new C0PAU();
                new C0PAU();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C274980AjN.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C279520Aqh.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return LiveInfraSettingKeys.LIVE_ROOM_MEMORY_OPT_V2.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0Aqd
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C279520Aqh.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C279310AqM(Scene.SCENE_INNER_DRAW, PATH.WEBCAST_FEED_PATH);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQ7
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        IService service = ServiceManager.getService(ILiveBrightnessService.class);
        if (service instanceof InterfaceC282200Av1) {
            return (InterfaceC282200Av1) service;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C276580Alx(AtomicAbilityLabel.live_resource_preview_behavior.getLabel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C276580Alx(AtomicAbilityLabel.live_resource_preview_guide_anim.getLabel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C276580Alx(AtomicAbilityLabel.live_resource_preview_extend_area_anim.getLabel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C276580Alx(AtomicAbilityLabel.live_resource_preview_bottom_extend_anim.getLabel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new C276580Alx(AtomicAbilityLabel.live_resource_preview_hot_comment_anim.getLabel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return LiveInfraSettingKeys.LIVE_WIDGET_FRAMEWORK_OPT.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Map<String, ? extends C274640Aip>>() { // from class: X.0AjP
            {
                new TypeToken<Map<String, ? extends C274640Aip>>() { // from class: X.0AjQ
                }.getType();
                new LinkedHashMap();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return LIVE_GAME_ENTER_ROOM_OPTIMIZE_V2.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return LIVE_GAME_ENTER_ROOM_OPTIMIZE.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<C279360AqR>() { // from class: X.0Aqc
            {
                new C279360AqR();
                new C279360AqR();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(LivePadAdaptMultiWin.shouldAdapt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (KtvSingHotConfig) C668970Q5s.LLLI.getValue(null, C668970Q5s.LIZ[163]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Integer.valueOf(UIUtils.getScreenWidth(ECAppInfoService.INSTANCE.getApplicationContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?:[\\uD83C\\uDF00-\\uD83D\\uDDFF]|[\\uD83E\\uDD00-\\uD83E\\uDDFF]|[\\uD83D\\uDE00-\\uD83D\\uDE4F]|[\\uD83D\\uDE80-\\uD83D\\uDEFF]|[\\u2600-\\u26FF]\\uFE0F?|[\\u2700-\\u27BF]\\uFE0F?|\\u24C2\\uFE0F?|[\\uD83C\\uDDE6-\\uD83C\\uDDFF]{1,2}|[\\uD83C\\uDD70\\uD83C\\uDD71\\uD83C\\uDD7E\\uD83C\\uDD7F\\uD83C\\uDD8E\\uD83C\\uDD91-\\uD83C\\uDD9A]\\uFE0F?|[\\u0023\\u002A\\u0030-\\u0039]\\uFE0F?\\u20E3|[\\u2194-\\u2199\\u21A9-\\u21AA]\\uFE0F?|[\\u2B05-\\u2B07\\u2B1B\\u2B1C\\u2B50\\u2B55]\\uFE0F?|[\\u2934\\u2935]\\uFE0F?|[\\u3030\\u303D]\\uFE0F?|[\\u3297\\u3299]\\uFE0F?|[\\uD83C\\uDE01\\uD83C\\uDE02\\uD83C\\uDE1A\\uD83C\\uDE2F\\uD83C\\uDE32-\\uD83C\\uDE3A\\uD83C\\uDE50\\uD83C\\uDE51]\\uFE0F?|[\\u203C\\u2049]\\uFE0F?|[\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB-\\u25FE]\\uFE0F?|[\\u00A9\\u00AE]\\uFE0F?|[\\u2122\\u2139]\\uFE0F?|\\uD83C\\uDC04\\uFE0F?|\\uD83C\\uDCCF\\uFE0F?|[\\u231A\\u231B\\u2328\\u23CF\\u23E9-\\u23F3\\u23F8-\\u23FA]\\uFE0F?)", 66);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (KtvSingRankConfig) C668970Q5s.LLIL.getValue(null, C668970Q5s.LIZ[119]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQ8
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Float.valueOf(UIUtils.dip2Px(UGFileUtilsKt.getContext(), 128.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HamletPool$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQ9
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        LiveInnerMultiTabConfig.LJIIIIZZ.getClass();
        return Boolean.valueOf(LiveInnerMultiTabConfig.Companion.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQA
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Long.valueOf(ViewConfiguration.getLongPressTimeout());
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (LiveKtvConfig) C668970Q5s.LLJJL.getValue(null, C668970Q5s.LIZ[148]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQB
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQC
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (LiveKtvLyricsSetting) C668970Q5s.LJZL.getValue(null, C668970Q5s.LIZ[97]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Long.valueOf(C668970Q5s.LJIJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (KtvMidiCalFactorConfig) C668970Q5s.LLLLII.getValue(null, C668970Q5s.LIZ[179]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Integer.valueOf(C668970Q5s.LJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(C668970Q5s.LJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQD
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (C0BQM) C668970Q5s.LJJLIIIJLJLI.getValue(null, C668970Q5s.LIZ[64]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C303200Bnn.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return C312850C8a.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<C0BQL>() { // from class: X.0BQK
            {
                new C0BQL();
                new C0BQL();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (LiveKtvRTChorusBusinessConfig) C668970Q5s.LJJJJ.getValue(null, C668970Q5s.LIZ[42]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<RTChorusNetCellularConfig>() { // from class: X.0BQ4
            {
                new RTChorusNetCellularConfig();
                new RTChorusNetCellularConfig();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (RTChorusNetDetectConfig) C668970Q5s.LJJJJIZL.getValue(null, C668970Q5s.LIZ[44]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Float.valueOf(C668970Q5s.LJJIII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        PreviewDataContext.c.getClass();
        return (C0B9P) C302980BnR.LIZ(C0B9P.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Long.valueOf(C668970Q5s.LJJIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (String) C668970Q5s.LLILLL.getValue(null, C668970Q5s.LIZ[125]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Integer.valueOf(C668970Q5s.LJJIJIIJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<String>() { // from class: X.0BmZ
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQE
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (RTChorusPublishDictConfig) C668970Q5s.LJJLI.getValue(null, C668970Q5s.LIZ[57]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (RealTimeChorusDownloadOptConfig) C668970Q5s.LJJLIIIJLLLLLLLZ.getValue(null, C668970Q5s.LIZ[65]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "anchor_tasks");
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return (C0PQI) C668970Q5s.Q.getValue(null, C668970Q5s.LIZ[275]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQF
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return new SSettingKey<Boolean>() { // from class: X.0BQG
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Integer.valueOf(((LiveKtvRealtimeChorusDynamicSettingConfig) KtvSettingHelper.LJLLI.getValue()).getLyricSeekThresholdMs());
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.f1993X.getValue(null, C668970Q5s.LIZ[282])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.J0.getValue(null, C668970Q5s.LIZ[320])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.f1994Y.getValue(null, C668970Q5s.LIZ[283])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.Z.getValue(null, C668970Q5s.LIZ[284])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.a0.getValue(null, C668970Q5s.LIZ[285])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.f1.getValue(null, C668970Q5s.LIZ[342])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLLLJIL.getValue(null, C668970Q5s.LIZ[191])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLLLIL.getValue(null, C668970Q5s.LIZ[189])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLLLLL.getValue(null, C668970Q5s.LIZ[196])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLLLLJ.getValue(null, C668970Q5s.LIZ[195])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean z = C0BST.LIZ;
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(LinkmicApplyFloatWindowManager.y);
        return new LinkmicApplyFloatWindowManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean z = C0BST.LIZ;
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(LinkmicOnlineFloatWindowManager.f5862X);
        return new LinkmicOnlineFloatWindowManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            return iKtvService.createSpeechRecognizer();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(C312850C8a.LIZ.getValue().getEnableSwitchStreamOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "select_mode_panel_close_event");
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJFF.getValue(null, C668970Q5s.LIZ[4])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ILiveEffectContextService iLiveEffectContextServiceEffectContext;
        String strLIZ;
        IMiddlewareEffectService iMiddlewareEffectService = (IMiddlewareEffectService) ServiceManager.getService(IMiddlewareEffectService.class);
        if (iMiddlewareEffectService != null && (iLiveEffectContextServiceEffectContext = iMiddlewareEffectService.effectContext(LiveEffectContextFactoryType.DEFAULT)) != null && (strLIZ = iLiveEffectContextServiceEffectContext.LIZ()) != null) {
            return strLIZ;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJIIIZ.getValue(null, C668970Q5s.LIZ[8])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        if (C280950At0.LIZ().appId() == 247160) {
            return new AbstractC280210Aro() { // from class: X.0Arm
                @Override // X.AbstractC280210Aro
                public final void LIZ(long j) {
                }

                @Override // X.AbstractC280210Aro
                public final void LIZJ(int i, long j) {
                }

                @Override // X.AbstractC280210Aro
                public final void LJFF(Bundle args, Room room, Pair enterParam) {
                    Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(args, "args");
                }

                @Override // X.AbstractC280210Aro
                public final void LJI(Bundle args, Room room, Pair enterParam) {
                    Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(args, "args");
                }

                @Override // X.AbstractC280210Aro
                public final void LJ(Bundle args, Room room, Pair enterParam) {
                    Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(args, "args");
                    AbstractC280210Aro.LIZIZ("tobsdk_livesdk_simple_live_play", LJIIIIZZ(args, room, enterParam));
                }

                @Override // X.AbstractC280210Aro
                public final void LJII(Bundle args, Room room, Pair enterParam) {
                    Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(args, "args");
                    AbstractC280210Aro.LIZIZ("tobsdk_livesdk_simple_rec_live_play", LJIIIIZZ(args, room, enterParam));
                }

                public final Map LJIIIIZZ(Bundle bundle, Room room, Pair pair) {
                    Long lValueOf;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("enter_from_merge", C280000ArT.LIZ(pair));
                    linkedHashMap.put("enter_method", C280000ArT.LIZIZ(pair));
                    linkedHashMap.put("action_type", bundle.getString("action_type"));
                    linkedHashMap.put("anchor_id", room.getOwnerUserIdString());
                    linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
                    linkedHashMap.put("is_basic_live", 1);
                    long j = room.appId;
                    if (j != 0) {
                        linkedHashMap.put("anchor_aid", String.valueOf(j));
                    }
                    RoomExtra roomExtra = room.extra;
                    if (roomExtra != null && (lValueOf = Long.valueOf(roomExtra.getXiguaUid())) != null) {
                        linkedHashMap.put("xg_uid", lValueOf.toString());
                    }
                    linkedHashMap.put("log_pb", room.getLog_pb());
                    linkedHashMap.put("request_id", room.getRequestId());
                    return linkedHashMap;
                }

                @Override // X.AbstractC280210Aro
                public final void LIZLLL(Pair<String, String> enterParam, Room room, Bundle args, long j) {
                    Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(args, "args");
                    Map mapLJIIIIZZ = LJIIIIZZ(args, room, enterParam);
                    mapLJIIIIZZ.put("duration", Long.valueOf(j));
                    AbstractC280210Aro.LIZIZ("tobsdk_livesdk_simple_live_duration", mapLJIIIIZZ);
                }
            };
        }
        return new AbstractC280210Aro() { // from class: X.0Arn
            @Override // X.AbstractC280210Aro
            public final void LIZ(long j) {
                AbstractC280210Aro.LIZIZ("tobsdk_livesdk_livelite_enter", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", Long.valueOf(j))));
            }

            @Override // X.AbstractC280210Aro
            public final void LIZJ(int i, long j) {
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", Long.valueOf(j)));
                mapMutableMapOf.put(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i));
                AbstractC280210Aro.LIZIZ("tobsdk_livesdk_livelite_exit", mapMutableMapOf);
            }

            @Override // X.AbstractC280210Aro
            public final void LJFF(Bundle args, Room room, Pair enterParam) {
                Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(args, "args");
                AbstractC280210Aro.LIZIZ("tobsdk_livesdk_live_show", LJIIIIZZ(args, room, enterParam));
            }

            @Override // X.AbstractC280210Aro
            public final void LJI(Bundle args, Room room, Pair enterParam) {
                Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(args, "args");
                AbstractC280210Aro.LIZIZ("tobsdk_livesdk_watch_onemin", LJIIIIZZ(args, room, enterParam));
            }

            @Override // X.AbstractC280210Aro
            public final void LJ(Bundle args, Room room, Pair enterParam) {
                Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(args, "args");
                if (LivePluginInstallOpt.LIZ()) {
                    AbstractC280210Aro.LIZIZ("livesdk_simple_live_play", LJIIIIZZ(args, room, enterParam));
                } else {
                    AbstractC280210Aro.LIZIZ("tobsdk_livesdk_live_play", LJIIIIZZ(args, room, enterParam));
                }
            }

            @Override // X.AbstractC280210Aro
            public final void LJII(Bundle args, Room room, Pair enterParam) {
                Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(args, "args");
                if (LivePluginInstallOpt.LIZ()) {
                    AbstractC280210Aro.LIZIZ("livesdk_rec_simple_live_play", LJIIIIZZ(args, room, enterParam));
                } else {
                    AbstractC280210Aro.LIZIZ("tobsdk_livesdk_rec_live_play", LJIIIIZZ(args, room, enterParam));
                }
            }

            public final Map LJIIIIZZ(Bundle bundle, Room room, Pair pair) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from_merge", C280000ArT.LIZ(pair));
                linkedHashMap.put("enter_method", C280000ArT.LIZIZ(pair));
                linkedHashMap.put("action_type", bundle.getString("action_type"));
                linkedHashMap.put("anchor_id", room.getOwnerUserIdString());
                linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
                linkedHashMap.put("is_basic_live", 1);
                long j = room.appId;
                if (j != 0) {
                    linkedHashMap.put("anchor_aid", String.valueOf(j));
                }
                RoomExtra roomExtra = room.extra;
                if (roomExtra != null) {
                    long xiguaUid = roomExtra.getXiguaUid();
                    if (xiguaUid != 0) {
                        linkedHashMap.put("xg_uid", String.valueOf(xiguaUid));
                    }
                }
                linkedHashMap.put("log_pb", room.getLog_pb());
                linkedHashMap.put("request_id", room.getRequestId());
                return linkedHashMap;
            }

            @Override // X.AbstractC280210Aro
            public final void LIZLLL(Pair<String, String> enterParam, Room room, Bundle args, long j) {
                Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(args, "args");
                Map mapLJIIIIZZ = LJIIIIZZ(args, room, enterParam);
                mapLJIIIIZZ.put("duration", Long.valueOf(j));
                if (LivePluginInstallOpt.LIZ()) {
                    AbstractC280210Aro.LIZIZ("livesdk_simple_live_duration", mapLJIIIIZZ);
                } else {
                    AbstractC280210Aro.LIZIZ("tobsdk_livesdk_live_duration", mapLJIIIIZZ);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        Lazy lazy = LiveLiteSettings.LIZ;
        return KevaSpAopHook.getSharedPreferences((Context) LiveLiteSettings.LIZ.getValue(), "ttlive_open_sdk_shared_pref_cache", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        Object value = LiveLiteSettings.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return new JSONObject(((SharedPreferences) value).getString("key_ttlive_open_sdk_setting", "{}"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJIIJ.getValue(null, C668970Q5s.LIZ[9])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        List<String> listLIZ = C276900AmT.LIZ.getValue().LIZ();
        if (listLIZ == null) {
            return CollectionsKt__CollectionsKt.arrayListOf("jump_source_room_back", "jump_source_mic_room", "jump_source_follow_recommend_button");
        }
        return listLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        List<String> listLIZIZ = C276900AmT.LIZ.getValue().LIZIZ();
        if (listLIZIZ == null) {
            return CollectionsKt__CollectionsKt.arrayListOf("jump_source_all");
        }
        return listLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        List<String> listLIZJ = C276900AmT.LIZ.getValue().LIZJ();
        if (listLIZJ == null) {
            return new ArrayList();
        }
        return listLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJIIIIZZ.getValue(null, C668970Q5s.LIZ[7])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        IDSLManagerService iDSLManagerService;
        if (C787200Unb.LIZ() && (iDSLManagerService = (IDSLManagerService) ServiceManager.getService(IDSLManagerService.class)) != null) {
            iDSLManagerService.onClear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        LiveTracingMonitor.LIZ();
        ((ArrayList) C274760Aj1.LIZIZ).clear();
        ((ArrayList) C274760Aj1.LIZJ).clear();
        C274760Aj1.LIZ = 0L;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        Boolean bool = C275170Ajg.LIZ;
        C277790Anu.LIZIZ().LIZIZ = null;
        C277790Anu.LIZIZ().LIZJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ILiveReRankService reRankWebcastService;
        IWebcastReRankDelegate delegate;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (reRankWebcastService = iHostBusiness.getReRankWebcastService()) != null && (delegate = reRankWebcastService.getDelegate()) != null) {
            delegate.onPause();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LIZLLL.getValue(null, C668970Q5s.LIZ[2])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ILiveReRankService reRankWebcastService;
        IWebcastReRankDelegate delegate;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (reRankWebcastService = iHostBusiness.getReRankWebcastService()) != null && (delegate = reRankWebcastService.getDelegate()) != null) {
            delegate.onResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean zLIZ;
        C274970AjM value = C274980AjN.LIZ.getValue();
        if (value != null) {
            zLIZ = value.LIZ();
        } else {
            zLIZ = false;
        }
        return Boolean.valueOf(zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C650550PWw c650550PWw;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C650550PWw.class);
        if (!(c1627510sLSLJFF instanceof C650550PWw) || (c650550PWw = (C650550PWw) c1627510sLSLJFF) == null) {
            return null;
        }
        return c650550PWw.c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Integer.valueOf(((LiveKtvRealtimeChorusDynamicSettingConfig) KtvSettingHelper.LJLLI.getValue()).getDynamicCallDurationMax());
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C0CCM c0ccmCameraManager;
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null && (c0ccmCameraManager = interfaceC314030CCoLIZ.cameraManager()) != null) {
            c0ccmCameraManager.LJIIJJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C311320C2d c311320C2d = new C311320C2d();
        c311320C2d.hl1().setValue(KtvSingMode.AUDIO);
        boolean z = C311350C2g.LIZ;
        C311350C2g.LIZJ = c311320C2d;
        return c311320C2d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLILZJ.getValue(null, C668970Q5s.LIZ[172])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLJ.getValue(null, C668970Q5s.LIZ[175])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        C17GE multiAnchorServiceExternal;
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (multiAnchorServiceExternal = iLinkServiceExternal.getMultiAnchorServiceExternal()) != null) {
            multiAnchorServiceExternal.LJIIIIZZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJJJZI.getValue(null, C668970Q5s.LIZ[51])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ly.AbsLynxAdButtonViewComponent$mLynxViewClass$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.SearchAdLynxView$mLynxViewClass$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ABManager aBManager = ABManager.getInstance();
        C280230Arq c280230Arq = FpsMonitorExtraSampleHitExperiment.LIZ;
        C280230Arq c280230Arq2 = (C280230Arq) aBManager.getValueSafely(true, "fps_monitor_extra_sample", 31744, C280230Arq.class, c280230Arq);
        if (c280230Arq2 == null) {
            C280230Arq c280230Arq3 = FpsMonitorExtraSampleHitExperiment.LIZ;
            return c280230Arq;
        }
        return c280230Arq2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        Lazy lazy = FeedReduceRenderNodeExp.LIZ;
        boolean z = false;
        if (repo.getInt("key_feed_reduce_render_node", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        Lazy lazy = FeedReduceRenderNodeLayoutTypeConfig.LIZ;
        boolean z = false;
        if (repo.getInt("ke_feed_reduce_render_node_layout_type_config", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean z = true;
        if (((C284350AyU) SeekBarYConstrainExp.LIZIZ.getValue()).LIZIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ABManager aBManager = ABManager.getInstance();
        C284350AyU c284350AyU = SeekBarYConstrainExp.LIZ;
        C284350AyU c284350AyU2 = (C284350AyU) aBManager.getValueSafely(true, "seek_bar_y_trigger_constrain", 31744, C284350AyU.class, c284350AyU);
        if (c284350AyU2 == null) {
            C284350AyU c284350AyU3 = SeekBarYConstrainExp.LIZ;
            return c284350AyU;
        }
        return c284350AyU2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        String stringValue = ABManager.getInstance().getStringValue(true, "mall_gul_enter_from_merge", 31744, "");
        if (stringValue == null) {
            return "";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        if (((C275980Akz) RoomFeatureUtils.LIZ.getValue()).LIZJ() == 1) {
            return new InterfaceC789310Ur0() { // from class: X.0Ui7
                @Override // X.InterfaceC789310Ur0
                public final void LIZ(String anchorId, DynamicDataRespItem item) throws JSONException {
                    Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                    Intrinsics.checkNotNullParameter(item, "item");
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("room_id", String.valueOf(item.getRoomId()));
                        jSONObject.put("anchor_id", anchorId);
                        Map<String, Object> tone = item.getTone();
                        if (tone != null) {
                            for (Map.Entry<String, Object> entry : tone.entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                        }
                        Map<String, Object> cae = item.getCae();
                        if (cae != null) {
                            for (Map.Entry<String, Object> entry2 : cae.entrySet()) {
                                jSONObject.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        C18B6.LIZ.onAppLogEvent("live_preview_user_tone_report", jSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.LivePartialComponentV2$RoomFeatureInsertPitaya", "onRoomFeature", "java/lang/Exception", ProfileManager.VERSION);
                        C1EWD.LIZ("LivePartialComponentV2", e);
                    }
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean zAreEqual;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            zAreEqual = Intrinsics.areEqual(liveService.getLiveSettingValue("live_game_enter_room_optimize", Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        return Boolean.valueOf(zAreEqual);
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_draw_child_force_framelayout_opt", 31744, 0);
        Lazy lazy = SearchDrawChildForceFrameLayoutOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_draw_child_opt", 31744, 0);
        Lazy lazy = SearchDrawChildOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_abstract_use_self_behavior", 31744, 1);
        Lazy lazy = SearchAbstractUseSelfBehavior.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Long.valueOf(LongClickLinearLayout.h.getValue().longValue() * 1000000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_page_surface_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLILLIZIL.getValue(null, C668970Q5s.LIZ[123])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVcdApi.class, false);
        if (serviceFromMap != null) {
            return (IVcdApi) serviceFromMap;
        }
        return VcdApiImpl.LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        String items = CodeCacheManager.mCodeCacheConfig.optString("wv_timeline_items", "top_level_timing,create_webview_timing,ttwebview_info");
        Intrinsics.checkNotNullExpressionValue(items, "items");
        return StringsKt__StringsKt.split$default((CharSequence) items, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLILLJJLI.getValue(null, C668970Q5s.LIZ[124])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLILL.getValue(null, C668970Q5s.LIZ[122])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.Q0.getValue(null, C668970Q5s.LIZ[327])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLLIIL.getValue(null, C668970Q5s.LIZ[181])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJ.getValue(null, C668970Q5s.LIZ[3])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJLIIJ.getValue(null, C668970Q5s.LIZ[66])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJZ.getValue(null, C668970Q5s.LIZ[71])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJLL.getValue(null, C668970Q5s.LIZ[70])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.R0.getValue(null, C668970Q5s.LIZ[328])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJLJLI.getValue(null, C668970Q5s.LIZ[69])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLLLL.getValue(null, C668970Q5s.LIZ[193])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.M0.getValue(null, C668970Q5s.LIZ[323])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJLJ.getValue(null, C668970Q5s.LIZ[68])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLFZ.getValue(null, C668970Q5s.LIZ[162])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJII.getValue(null, C668970Q5s.LIZ[6])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJJJI.getValue(null, C668970Q5s.LIZ[43])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.P0.getValue(null, C668970Q5s.LIZ[326])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLILII.getValue(null, C668970Q5s.LIZ[120])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLILIL.getValue(null, C668970Q5s.LIZ[121])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.S0.getValue(null, C668970Q5s.LIZ[329])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJL.getValue(null, C668970Q5s.LIZ[74])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLLIILLL.getValue(null, C668970Q5s.LIZ[183])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJLIL.getValue(null, C668970Q5s.LIZ[78])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LLLLIILL.getValue(null, C668970Q5s.LIZ[182])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.V.getValue(null, C668970Q5s.LIZ[280])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.L0.getValue(null, C668970Q5s.LIZ[322])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJLIIIJJI.getValue(null, C668970Q5s.LIZ[61])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.I0.getValue(null, C668970Q5s.LIZ[319])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJJJJ.getValue(null, C668970Q5s.LIZ[45])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJJJJL.getValue(null, C668970Q5s.LIZ[46])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJIIJZLJL.getValue(null, C668970Q5s.LIZ[28])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.O0.getValue(null, C668970Q5s.LIZ[325])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.LJJLIL.getValue(null, C668970Q5s.LIZ[67])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.O1.getValue(null, C668970Q5s.LIZ[377])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.K0.getValue(null, C668970Q5s.LIZ[321])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.N0.getValue(null, C668970Q5s.LIZ[324])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        return Boolean.valueOf(((Boolean) C668970Q5s.e1.getValue(null, C668970Q5s.LIZ[341])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        StringBuilder sb = StringBuilderCache.get();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        String strSubstring = string.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        boolean z;
        if (((Boolean) C668970Q5s.LLJJJJJIL.getValue(null, C668970Q5s.LIZ[146])).booleanValue() && C668970Q5s.LJJJJZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            for (Map.Entry<String, Class<? extends Object>> entry : C305570Brc.LIZIZ.entrySet()) {
                String key = entry.getKey();
                Object objNewInstance = entry.getValue().newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.ies.web.jsbridge2.BaseStatelessMethod<*, *>");
                concurrentHashMap.put(key, (BaseStatelessMethod) objNewInstance);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.xb.mix1.StateMethodFinder$highStatelessJSBInstances$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return concurrentHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$278(kotlin.jvm.internal.AFLambdaS302S0000000_6 r9) {
        /*
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r5 = com.bytedance.android.live.commonui.LivePluginProperties.LJFF
            java.lang.Object r9 = r5.LIZ()
            java.lang.Long r9 = (java.lang.Long) r9
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = "getContext(...)"
            if (r9 == 0) goto L3b
            long r3 = r9.longValue()
            r1 = -1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L3b
            android.content.Context r0 = X.C1621630sBy.LJI()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LJ(r0)
            if (r0 != 0) goto L3b
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            X.C289910BHu.LJ(r5, r0)
        L2e:
            r0 = 2131863923(0x7f11a973, float:1.936179E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            com.bytedance.android.livesdk.padutils.PadOrientationHelperKt.centerToast(r0)
        L38:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            long r0 = r9.longValue()
            long r3 = r7 - r0
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L38
            android.content.Context r0 = X.C1621630sBy.LJI()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LJ(r0)
            if (r0 != 0) goto L38
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            X.C289910BHu.LJ(r5, r0)
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS302S0000000_6.invoke$278(kotlin.jvm.internal.AFLambdaS302S0000000_6):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        List<C284340AyT> listLIZJ = ((C284350AyU) SeekBarYConstrainExp.LIZIZ.getValue()).LIZJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
        for (C284340AyT c284340AyT : listLIZJ) {
            arrayList.add(TuplesKt.to(c284340AyT.LIZ(), Integer.valueOf(c284340AyT.LIZIZ())));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        return MapsKt__MapsKt.mapOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) throws JSONException {
        IGuestBattleInfo iGuestBattleInfoK90;
        LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
        InterfaceC309000Bx9 interfaceC309000Bx9GuestBattleContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).guestBattleContext();
        if (interfaceC309000Bx9GuestBattleContext != null) {
            iGuestBattleInfoK90 = interfaceC309000Bx9GuestBattleContext.k90();
        } else {
            iGuestBattleInfoK90 = null;
        }
        C308920Bx1 c308920Bx1 = C308930Bx2.LIZLLL;
        if (C308930Bx2.LIZLLL()) {
            C308930Bx2.LIZIZ = false;
            JSONObject jSONObject = new JSONObject();
            C308930Bx2.LIZJ(iGuestBattleInfoK90, jSONObject);
            c308920Bx1.getClass();
            jSONObject.put("start_game_api_request", c308920Bx1.LIZIZ);
            jSONObject.put("start_game_api_success", c308920Bx1.LIZJ);
            jSONObject.put("received_start_game_msg", c308920Bx1.LIZLLL);
            jSONObject.put("start_game_state_machine_transition", c308920Bx1.LJ);
            jSONObject.put("received_switch_scene_msg", c308920Bx1.LJFF);
            jSONObject.put("start_switch_scene", c308920Bx1.LJI);
            jSONObject.put("switch_scene_success", c308920Bx1.LJII);
            jSONObject.put("ui_render_start", c308920Bx1.LJIIIIZZ);
            jSONObject.put("ui_render_end", c308920Bx1.LJIIIZ);
            C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.GuestBattleLoadDuration, jSONObject, C308930Bx2.LIZ, 0, null, false, null, 120);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startGuestBattleLoadDuration, loadDurationMonitorData: ");
            sb.append(c308920Bx1);
            ALogger.d("GuestBattleFullLinkMonitor", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        Lazy lazy = LiveFragmentTracer.LIZ;
        String value = new SSettingKey<String>() { // from class: X.0AwY
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = value.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        int iHashCode = upperCase.hashCode();
        if (iHashCode != 68) {
            if (iHashCode != 69) {
                if (iHashCode != 73) {
                    if (iHashCode != 78) {
                        if (iHashCode == 87 && upperCase.equals("W")) {
                            return new LiveFragmentTracer$pickLogFunction$4(liveTraceLoggerInst);
                        }
                    } else if (upperCase.equals("N")) {
                        return AFLambdaS419S0000000_6.get$arr$(3);
                    }
                } else if (upperCase.equals("I")) {
                    return new LiveFragmentTracer$pickLogFunction$3(liveTraceLoggerInst);
                }
            } else if (upperCase.equals("E")) {
                return new LiveFragmentTracer$pickLogFunction$5(liveTraceLoggerInst);
            }
        } else if (upperCase.equals("D")) {
            return new LiveFragmentTracer$pickLogFunction$2(liveTraceLoggerInst);
        }
        return new LiveFragmentTracer$pickLogFunction$6(liveTraceLoggerInst);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS302S0000000_6 aFLambdaS302S0000000_6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C301440Bkx(3840, 2160, 60, 24000, 18000, ReportExperiment.REPORT_RANDOM_MAX, 2.0f));
        arrayList.add(new C301440Bkx(3840, 2160, 30, 16000, 12000, 3000, 2.0f));
        arrayList.add(new C301440Bkx(2560, 1440, 60, 16000, 12000, 3000, 2.0f));
        arrayList.add(new C301440Bkx(2560, 1440, 30, 12000, 8000, 2400, 2.0f));
        arrayList.add(new C301440Bkx(1920, 1080, 60, 12000, 8000, 2400, 2.0f));
        arrayList.add(new C301440Bkx(1920, 1080, 30, 8000, 6000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 2.0f));
        arrayList.add(new C301440Bkx(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W, 60, 8000, 6000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 2.0f));
        arrayList.add(new C301440Bkx(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W, 30, 6000, ReportExperiment.REPORT_RANDOM_MAX, 1600, 2.0f));
        arrayList.add(new C301440Bkx(1200, 688, 60, 7000, 5000, 1600, 2.0f));
        arrayList.add(new C301440Bkx(1200, 688, 30, 5000, 3000, 1200, 2.0f));
        arrayList.add(new C301440Bkx(960, 540, 60, 5000, 3000, 1600, 2.0f));
        arrayList.add(new C301440Bkx(960, 540, 30, 3300, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 800, 2.0f));
        return arrayList;
    }
}
