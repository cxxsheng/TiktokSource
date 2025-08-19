package kotlin.jvm.internal;

import X.C038Z;
import X.C0MRZ;
import X.C0W70;
import X.C0WEZ;
import X.C0X8F;
import X.C0XAQ;
import X.C0XC1;
import X.C1021260cZd;
import X.C10TZ;
import X.C13LV;
import X.C13LX;
import X.C1484260ocP;
import X.C1660600tCp;
import X.C1676310tcA;
import X.C1739920vGl;
import X.C19460310y6;
import X.C194944118p;
import X.C1BQX;
import X.C1BTG;
import X.C20187213s3;
import X.C21223317um;
import X.C2251331CxM;
import X.C832860Wf3;
import X.C833570WgC;
import X.C842260WuD;
import X.C842360WuN;
import X.C843850Wwm;
import X.C843890Wwq;
import X.C844080Wx9;
import X.C844120WxD;
import X.C848730XBc;
import X.C851290XKy;
import X.C853210XSi;
import X.C855930XbA;
import X.C856190Xba;
import X.C856330Xbo;
import X.InterfaceC1367580laD;
import X.InterfaceC1909320zfz;
import Y.AConsumerS107S0100000_20;
import Y.AFunctionS453S0100000_20;
import android.app.Application;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.edit.upload.CommentImgUploadCenter;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.api_control.pipeline.ApiControlCallbackSystem;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister;
import com.bytedance.common.ultra.danmaku.features.IDanmakuUserInteract;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.DuxTitleBar;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.helios.api.consumer.BPEAInfo;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.ies.ugc.aweme.classroom.api.HistoryRequestParams;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditPageState;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.VideoTipsState;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.douyin.config.UITrackerConfig;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.permission.location.wifi.DefaultWifiInfo;
import com.bytedance.timon.permission.location.wifi.WifiInfoCompat;
import com.bytedance.timon.permission.location.wifi.WifiInfoLessSCompat;
import com.bytedance.timon.permission_keeper.timon_system.PermissionVerifySystem;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon.scenecontext.SceneContextServiceImpl;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TimonIgnoreToken;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.report.TMDataCollector;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.danmaku.DanGlobalInit;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuConfigResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuExtraStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSBlockingWordsModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSCloseAllVideoDanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSCloseDanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSDanmakuListModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSDanmakuManagementModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSFontSizeModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSShowLineCountModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSSmartModeSwitchModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSSpeedModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSTransparencyModule;
import com.ss.android.ugc.aweme.feed.danmaku.utils.BlockingWordTipsHelper;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2;
import com.ss.android.ugc.aweme.following.group.QueryFollowingGroupListResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageTabMobHelper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyContentViewConfig;
import com.ss.android.ugc.aweme.viewopt.SystemFlagMerger;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.StackPrinter;
import com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class AFLambdaS378S0000000_20 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(203);
    public final int $t;

    public static AFLambdaS378S0000000_20 get$arr$(int i) {
        AFLambdaS378S0000000_20 aFLambdaS378S0000000_20 = (AFLambdaS378S0000000_20) arr$.get(i);
        if (aFLambdaS378S0000000_20 != null) {
            return aFLambdaS378S0000000_20;
        }
        arr$.compareAndSet(i, null, new AFLambdaS378S0000000_20(i));
        return (AFLambdaS378S0000000_20) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS378S0000000_20(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return String.valueOf(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return ((TimonSystem) obj).name();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        CrashlyticsWrapper.log("DanmakuListDelegatePanel", "不喜欢出现异常");
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        CrashlyticsWrapper.log("DanmakuListDelegatePanel", "删除出现异常");
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSCloseAllVideoDanmakuModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map params = (Map) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new DQSCloseDanmakuModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSTransparencyModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSFontSizeModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSSpeedModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSShowLineCountModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSBlockingWordsModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSDanmakuListModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSDanmakuManagementModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DQSSmartModeSwitchModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        IDanmakuFilterRegister filterRegister = (IDanmakuFilterRegister) obj;
        Intrinsics.checkNotNullParameter(filterRegister, "filterRegister");
        filterRegister.unRegister(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        IDanmakuFilterRegister filterRegister = (IDanmakuFilterRegister) obj;
        Intrinsics.checkNotNullParameter(filterRegister, "filterRegister");
        filterRegister.unRegister(32);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        IDanmakuUserInteract it = (IDanmakuUserInteract) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.forceRender();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        IDanmakuUserInteract it = (IDanmakuUserInteract) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.forceRender();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Intrinsics.checkNotNullParameter((C0XC1) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Intrinsics.checkNotNullParameter((C848730XBc) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText("加入");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C851290XKy build = (C851290XKy) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        TextView textView = (TextView) obj;
        if (textView != null) {
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        final View outsideView = (View) obj;
        Intrinsics.checkNotNullParameter(outsideView, "outsideView");
        return new InterfaceC1367580laD() { // from class: X.0WdZ
            @Override // X.InterfaceC1367580laD
            public final void LIZ(View.OnClickListener observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(outsideView, observer);
            }

            @Override // X.InterfaceC1367580laD
            public final void setVisibility(boolean z) {
                int i;
                View view = outsideView;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ALogger.e("announcement", String.valueOf((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e("searchKeyWord  error ", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e("searchKeyWord  error ", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Map<Integer, String> map = C19460310y6.LIZ;
        C19460310y6.LJJI("valid_stay");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e("searchKeyWord  error ", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ALogger.e("announcement", String.valueOf((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ALogger.d("announcement", "AddError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String canonicalName = ((Fragment) obj).getClass().getCanonicalName();
        if (canonicalName == null) {
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return canonicalName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HashMap map = (HashMap) obj;
        if (map != null) {
            map.clear();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C1BQX.LIZIZ.LIZIZ("RecentlyAppsComponent", "onViewCreated error", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        TextView textView = (TextView) obj;
        if (textView != null) {
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getContent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getContent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ALogger.d("announcement", "DeleteError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getContent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getContent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getContent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getContent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getContent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PoiAnchorContentStruct it = (PoiAnchorContentStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getContent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C1021260cZd c1021260cZd = (C1021260cZd) obj;
        Intrinsics.checkNotNullParameter(c1021260cZd, "<this>");
        c1021260cZd.LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Intrinsics.checkNotNullParameter((C1021260cZd) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ALog.e("CommentThemeSyncConfig", "setSyncBgToCommentTypeAndRequest: ", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AppBarLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Intrinsics.checkNotNullParameter((QGroupPresenter2) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HistoryRequestParams reportHistoryRequestParams = (HistoryRequestParams) obj;
        Intrinsics.checkNotNullParameter(reportHistoryRequestParams, "reportHistoryRequestParams");
        reportHistoryRequestParams.sendToRemote();
        C843890Wwq.LIZ(reportHistoryRequestParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C844120WxD.LJIIZILJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C844120WxD.LJIIZILJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C844120WxD.LJIIZILJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C844120WxD.LJIIZILJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C844120WxD.LJIIZILJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C844120WxD.LJIIZILJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C842360WuN setState = (C842360WuN) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C842360WuN.LIZ(setState, false, false, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C842360WuN setState = (C842360WuN) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C842360WuN.LIZ(setState, true, false, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C842360WuN setState = (C842360WuN) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C842360WuN.LIZ(setState, false, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        VideoTipsState setState = (VideoTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C1484260ocP.LIZJ(CommentImgUploadCenter.LJFF, (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C844080Wx9.LIZJ("FramePreviewPresenter", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Intrinsics.checkNotNullParameter((QGroupPresenter2) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String canonicalName = ((Fragment) obj).getClass().getCanonicalName();
        if (canonicalName == null) {
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return canonicalName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PermissionVerifySystem.Companion.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ((Boolean) obj).booleanValue();
        C832860Wf3.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        DanGlobalInit.LIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Intrinsics.checkNotNullParameter((EventMapBuilder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Intrinsics.checkNotNullParameter((EventMapBuilder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        CrashlyticsWrapper.log("DanmakuListDelegatePanel", "点赞出现异常");
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("it:");
        sb.append((Throwable) obj);
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayerRankStatus status: 2, error: ");
        sb.append((Throwable) obj);
        GameCPLogger.LIZIZ("PlayerRankSettingDialog", StringBuilderCache.release(sb));
        ToastUtil.LIZ(R.string.__res_0x7f1198a2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        DanmakuStruct it = (DanmakuStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setDanmakuTypeBits(0L);
        it.setShowDigg(false);
        DanmakuExtraStruct extra = it.getExtra();
        if (extra != null) {
            extra.setLogo(null);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ((Boolean) obj).booleanValue();
        C0X8F.LIZ.getClass();
        C0X8F.LIZIZ.storeBoolean("need_danmaku_tip", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        if (message != null) {
            GameCPLogger.LIZIZ("PropUtils", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        IDanmakuItem it = (IDanmakuItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getLocator().beginTime());
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PopupToast customToastShow = (PopupToast) obj;
        Intrinsics.checkNotNullParameter(customToastShow, "$this$customToastShow");
        customToastShow.setShowOffset(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return customToastShow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Paint applyNormalTextPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(applyNormalTextPaint, "$this$applyNormalTextPaint");
        applyNormalTextPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Paint applySelectedTextPaint = (Paint) obj;
        Intrinsics.checkNotNullParameter(applySelectedTextPaint, "$this$applySelectedTextPaint");
        applySelectedTextPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        if (message != null) {
            GameCPLogger.LIZIZ("GameStrategyVideoViewHolder", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PopupToast customToastShow = (PopupToast) obj;
        Intrinsics.checkNotNullParameter(customToastShow, "$this$customToastShow");
        customToastShow.setShowOffset(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return customToastShow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        CrashlyticsWrapper.log(6, "PadPIPComponent", String.valueOf(((Throwable) obj).getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        PopupToast customToastShow = (PopupToast) obj;
        Intrinsics.checkNotNullParameter(customToastShow, "$this$customToastShow");
        customToastShow.setShowOffset(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return customToastShow;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
            FeedSmartVolumeManagerV2.LJIIZILJ = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new QueryFollowingGroupListResponse(-1, "", new ArrayList(), new ArrayList(), 0, 0L, 0L, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String sourceName = (String) obj;
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        if (Intrinsics.areEqual(sourceName, "群红包开启特效")) {
            C0MRZ.LIZJ("BaseSpringOpenPanel", "群红包开启特效 download already");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C855930XbA it = (C855930XbA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        it.LJIIL = "4";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        if (((Boolean) obj).booleanValue() && !DialogMonitorDataManager.LJ().isEmpty()) {
            DialogMonitorDataManager.LIZ(get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C855930XbA it = (C855930XbA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        it.LJIIL = "6";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C855930XbA it = (C855930XbA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        it.LJIIL = "4";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        if (((Boolean) obj).booleanValue() && !DialogMonitorDataManager.LJ().isEmpty()) {
            DialogMonitorDataManager.LIZ(get$arr$(150));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C855930XbA it = (C855930XbA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        it.LJIIL = "6";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        DialogMonitorOccasionManager dialogMonitorOccasionManager = DialogMonitorOccasionManager.LIZ;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        dialogMonitorOccasionManager.getClass();
        if (zBooleanValue) {
            DialogMonitorOccasionManager.LJI = true;
            DialogMonitorOccasionManager.LJII = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HomepageTabMobHelper.LIZ = "";
        C1BTG c1btg = C1BTG.LIZIZ;
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1btg.getClass();
            PLog.LJFF("HomepageTabMobHelper", "app quit");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b96);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C856190Xba setState = (C856190Xba) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C856190Xba(new C853210XSi(false, -1, ""));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C856190Xba setState = (C856190Xba) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C856190Xba(new C853210XSi(false, -1, ""));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f084d9d);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync feedGame event error: ");
        sb.append(((Throwable) obj).getMessage());
        C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadFeedGameScreenshot event error: ");
        sb.append(((Throwable) obj).getMessage());
        C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(it);
        if (awemeRawAdLIZIZ != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
            return creativeIdStr;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        TopClipboardPermissionDialog.l.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchKeyWord  error ");
        sb.append((Throwable) obj);
        C2251331CxM.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable th = (Throwable) obj;
        C1BQX.LIZIZ.LIZIZ("HomeSideBarFragV2", "loadView error", th);
        Ensure.ensureNotReachHereWithLogType("HomeSideBar", th, "HomeSideBarFragV2_LoadViewError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable th = (Throwable) obj;
        C1BQX.LIZIZ.LIZIZ("HomeSideBarLogicManager", "loadView error", th);
        Ensure.ensureNotReachHereWithLogType("HomeSideBar", th, "HomeSideBarLogicManager_LoadViewError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("it:");
        sb.append((Throwable) obj);
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        BeautyContentViewConfig it = (BeautyContentViewConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AFLambdaS481S0000000_20 aFLambdaS481S0000000_20 = AFLambdaS481S0000000_20.get$arr$(11);
        it.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS481S0000000_20, "<set-?>");
        it.LIZIZ = aFLambdaS481S0000000_20;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable cause;
        String message;
        Throwable th = (Throwable) obj;
        if ((th instanceof UndeliverableException) && (cause = th.getCause()) != null && (message = cause.getMessage()) != null) {
            message.equals("error for retry");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Intent startActivity = (Intent) obj;
        Intrinsics.checkNotNullParameter(startActivity, "$this$startActivity");
        startActivity.addFlags(268435456);
        startActivity.putExtra("jump_tag", "jump_tag_goto_Host");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C842260WuD setState = (C842260WuD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C842260WuD(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C842260WuD setState = (C842260WuD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C842260WuD(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C842360WuN setState = (C842360WuN) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C842360WuN.LIZ(setState, false, !setState.LIZJ, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ClassroomPageState setState = (ClassroomPageState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.course, setState.allLessons, setState.currentCategory, setState.categories, setState.currentLesson, setState.currentAnchorInfo, setState.orientationType, setState.isTrialMode, setState.epStudentUidStr, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C843850Wwm.LIZIZ("classroom_page_monitor", new JSONObject(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C844080Wx9.LIZIZ("LessonListPresenter", ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C844080Wx9.LIZ("LessonListPresenter", ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        NoteEditPageState setState = (NoteEditPageState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.videoTimestamp, setState.inputText, setState.isPublic, true, setState.showingDialog, setState.isKeyBoardOpen);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C1660600tCp configRectProgressBar = (C1660600tCp) obj;
        Intrinsics.checkNotNullParameter(configRectProgressBar, "$this$configRectProgressBar");
        configRectProgressBar.LIZ = TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String name = ((File) obj).getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
        return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(name, "local_", false, 2, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String name = ((File) obj).getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
        return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(name, "local_", false, 2, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        TimonPipeline.addSystem$default((TimonPipeline) obj, new TimonSystem() { // from class: X.0Wfb
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "StartSystemAlbumSystem";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                return false;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                Intent intentLIZ;
                C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C833190Wfa.class);
                C0ITF c0itf = null;
                if (!(c0itfLIZIZ instanceof C833190Wfa)) {
                    c0itfLIZIZ = null;
                }
                C833190Wfa c833190Wfa = (C833190Wfa) c0itfLIZIZ;
                if (c833190Wfa != null) {
                    C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1246130iQK.class);
                    if (!(c0itfLIZIZ2 instanceof C1246130iQK)) {
                        c0itfLIZIZ2 = null;
                    }
                    C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZIZ2;
                    if (c1246130iQK != null && ((c1246130iQK.LIZ() == 4000001 || c1246130iQK.LIZ() == 4000002) && (intentLIZ = C457510Hq6.LIZ(c833190Wfa.a, c833190Wfa.c)) != null)) {
                        if ((Intrinsics.areEqual(intentLIZ.getAction(), "android.intent.action.PICK") && Intrinsics.areEqual(String.valueOf(intentLIZ.getData()), MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString())) || Intrinsics.areEqual(intentLIZ.getAction(), "android.intent.action.GET_CONTENT")) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            linkedHashSet.add(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("extra_parameter_target", "media_store_album")));
                            C0ITF c0itfLIZIZ3 = timonEntity.LIZIZ(PrivacyEvent.class);
                            if (!(c0itfLIZIZ3 instanceof PrivacyEvent)) {
                                c0itfLIZIZ3 = null;
                            }
                            PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZIZ3;
                            if (privacyEvent != null) {
                                privacyEvent.LJJIIJZLJL(linkedHashSet);
                            }
                            C0ITF c0itfLIZIZ4 = timonEntity.LIZIZ(PrivacyEvent.class);
                            if (c0itfLIZIZ4 instanceof PrivacyEvent) {
                                c0itf = c0itfLIZIZ4;
                            }
                            PrivacyEvent privacyEvent2 = (PrivacyEvent) c0itf;
                            if (privacyEvent2 != null) {
                                privacyEvent2.LJJIIZI(new Throwable());
                            }
                        }
                        return false;
                    }
                }
                return true;
            }
        }, "MakePrivacyEvent", true, (Function0) null, 8, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        if (message != null) {
            GameCPLogger.LIZIZ("NewBetaDownloadCommonEffect", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        TimonPipeline.addSystem$default((TimonPipeline) obj, new TimonSystem() { // from class: X.0Xd7
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "WifiManagerSystem";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                return true;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                Application application;
                Object systemService;
                C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                if (c0itfLIZLLL != null) {
                    if (((C1246130iQK) c0itfLIZLLL).LIZ() != 102301) {
                        return true;
                    }
                    if (Intrinsics.areEqual(TimonIgnoreToken.INSTANCE.get(String.valueOf(102301)), "TimonIgnoreApiCall")) {
                        return false;
                    }
                    try {
                        application = TMEnv.LJ;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.tim.per.loc2.sys3.WifiManagerSystem", "isConnectedToWifi", "java/lang/Throwable", ProfileManager.VERSION);
                        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
                        String message = th.getMessage();
                        if (message == null) {
                            message = "not found activeNetwork";
                        }
                        tMDataCollector.reportException("AbstractMethodError", th, message, MapsKt__MapsKt.emptyMap(), false);
                    }
                    if (application != null && (systemService = application.getSystemService("connectivity")) != null) {
                        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager));
                        if (networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasTransport(1)) {
                            if (Build.VERSION.SDK_INT >= 31) {
                                timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(new WifiInfoCompat(), true, true));
                                return false;
                            }
                            timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(new WifiInfoLessSCompat(), true, true));
                            return false;
                        }
                        timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(new DefaultWifiInfo(), true, true));
                        return false;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
            }
        }, "MakePrivacyEvent", false, (Function0) null, 12, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C833570WgC.LIZIZ = SystemClock.elapsedRealtime();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        CrashlyticsWrapper.log(C194944118p.class.getSimpleName(), ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markOrderLogisticsRead, error: ");
        sb.append((Throwable) obj);
        eCALogService.logERROR("OrderSideBarRepository", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrderLogisticsMessage, error: ");
        sb.append((Throwable) obj);
        eCALogService.logERROR("OrderSideBarEntranceViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrderLogisticsMessage error: ");
        sb.append((Throwable) obj);
        eCALogService.logERROR("OrderSideBarCellViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) obj);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) obj);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                String aid = aweme.getAid();
                if (aid != null) {
                    return aid;
                }
            } else {
                return creativeIdStr;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) obj);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            aid = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            if (aweme != null) {
                aid = aweme.getAid();
            }
            return "";
        }
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            aid = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            if (aweme != null) {
                aid = aweme.getAid();
            }
            return "";
        }
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        GameCPLogger.LIZIZ("DetailLynxLoadEvent", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        if (((Boolean) obj).booleanValue() && C20187213s3.LJIILIIL == 1) {
            OfflineReportEvent.LJJLIIIJILLIZJL = 3;
            OfflineReportEvent.LJIILLIIL();
            C20187213s3.LJIILIIL = 0;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login fail -> ");
        sb.append(throwable.getMessage());
        GameCPLogger.LIZIZ("TeamPlayEntranceEffect", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        ((Boolean) obj).booleanValue();
        BlockingWordTipsHelper.LIZ().storeInt("show_count", BlockingWordTipsHelper.LIZ().getInt("show_count", 0) + 1);
        BlockingWordTipsHelper.LIZ().storeLong("last_show_time", System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        IDanmakuItem it = (IDanmakuItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        sb.append(((C0XAQ) it).LIZ());
        sb.append('\"');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() != ((Number) it.getSecond()).intValue()) {
            return Boolean.TRUE;
        }
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        FeedSmartVolumeManagerV2.LJJI = -1;
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        BasePandaFragment basePandaFragment;
        C10TZ c10tz;
        PandaNickNameMy pandaNickNameMy;
        Fragment realFragment = (Fragment) obj;
        Intrinsics.checkNotNullParameter(realFragment, "realFragment");
        if ((realFragment instanceof MyPandaFragment) && (basePandaFragment = (BasePandaFragment) realFragment) != null && (c10tz = basePandaFragment.f) != null && (pandaNickNameMy = (PandaNickNameMy) c10tz.LIZLLL(PandaNickNameMy.class)) != null) {
            ImageView imageView = pandaNickNameMy.r;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View view = pandaNickNameMy.s;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String strJoinToString$default;
        StackTraceElement[] stackTrace;
        Throwable th = (Throwable) obj;
        if (th == null || (stackTrace = th.getStackTrace()) == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) == null) {
            strJoinToString$default = "";
        }
        C21223317um.LIZ("login log", strJoinToString$default);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C0WEZ baseConfig = (C0WEZ) obj;
        Intrinsics.checkNotNullParameter(baseConfig, "$this$baseConfig");
        baseConfig.LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        baseConfig.LIZIZ = R.color.__res_0x7f060359;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String strJoinToString$default;
        StackTraceElement[] stackTrace;
        Throwable th = (Throwable) obj;
        if (th == null || (stackTrace = th.getStackTrace()) == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) == null) {
            strJoinToString$default = "";
        }
        C21223317um.LIZ("login log", strJoinToString$default);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        int i;
        Iterator<Map.Entry<String, C0W70>> it = SystemFlagMerger.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            C0W70 value = it.next().getValue();
            Function1<? super Integer, Unit> function1 = value.LJ;
            if (function1 != null && (i = value.LIZJ) != value.LIZIZ) {
                function1.invoke(Integer.valueOf(i));
            }
        }
        SystemFlagMerger.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String strJoinToString$default;
        StackTraceElement[] stackTrace;
        Throwable th = (Throwable) obj;
        if (th == null || (stackTrace = th.getStackTrace()) == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) == null) {
            strJoinToString$default = "";
        }
        C21223317um.LIZ("login log", strJoinToString$default);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        TimonPipeline timonPipeline = (TimonPipeline) obj;
        TimonPipeline.addSystem$default(timonPipeline, new TimonSystem() { // from class: X.0Wgh
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "TokenHolderSystem";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                C1237550iCU c1237550iCULIZ;
                CertContext certContext;
                String strCertToken;
                Map<String, Object> mapEmptyMap;
                C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                if (c0itfLIZLLL != null) {
                    PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                    if (privacyEvent.LIZIZ() == null && (c1237550iCULIZ = C1237540iCT.LIZ(Integer.valueOf(privacyEvent.LJI()))) != null && (certContext = c1237550iCULIZ.LIZIZ) != null) {
                        Cert cert = certContext.getCert();
                        if (cert != null) {
                            strCertToken = cert.certToken();
                        } else {
                            strCertToken = null;
                        }
                        String entryToken = certContext.getEntryToken();
                        Cert cert2 = certContext.getCert();
                        if (cert2 == null || (mapEmptyMap = cert2.customInfo()) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        privacyEvent.LJJ(new BPEAInfo(strCertToken, entryToken, mapEmptyMap));
                        return true;
                    }
                    return true;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                CertContext certContext;
                String strCertToken;
                Map<String, Object> mapEmptyMap;
                C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                if (c0itfLIZLLL != null) {
                    PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                    C1237550iCU c1237550iCULIZ = C1237540iCT.LIZ(Integer.valueOf(privacyEvent.LJI()));
                    if (c1237550iCULIZ != null && (certContext = c1237550iCULIZ.LIZIZ) != null) {
                        Cert cert = certContext.getCert();
                        if (cert != null) {
                            strCertToken = cert.certToken();
                        } else {
                            strCertToken = null;
                        }
                        String entryToken = certContext.getEntryToken();
                        Cert cert2 = certContext.getCert();
                        if (cert2 == null || (mapEmptyMap = cert2.customInfo()) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        privacyEvent.LJJ(new BPEAInfo(strCertToken, entryToken, mapEmptyMap));
                        return true;
                    }
                    return true;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
            }
        }, "SamplerSystem", true, (Function0) null, 8, (Object) null);
        TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new ApiControlCallbackSystem(), "SamplerSystem", false, (Function0) null, 12, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPromoteGameId error: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        GameCPLogger.LIZIZ("GamePromoteManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#20000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        TimonPipeline timonPipeline = (TimonPipeline) obj;
        TimonPipeline.addSystem$default(timonPipeline, new TimonSystem() { // from class: X.0iUY
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "UIActionSystem";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                Object farthest = TransmitDataHolder.getFarthest("transmit_ui_action");
                List<UIActionData> list = null;
                if (!(farthest instanceof UIActionData)) {
                    farthest = null;
                }
                UIActionData uIActionData = (UIActionData) farthest;
                if (uIActionData == null) {
                    uIActionData = null;
                }
                List<UIActionData> list2 = C1248760iUZ.LIZ;
                if (UITrackerConfig.LJIIIZ) {
                    list = C1248760iUZ.LIZ;
                }
                C1244920iON c1244920iON = new C1244920iON(list, uIActionData);
                timonEntity.getClass();
                timonEntity.LIZ(C1244920iON.class, c1244920iON);
                return true;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                Object nearby = TransmitDataHolder.getNearby("transmit_ui_action");
                List<UIActionData> list = null;
                if (!(nearby instanceof UIActionData)) {
                    nearby = null;
                }
                UIActionData uIActionData = (UIActionData) nearby;
                if (uIActionData == null) {
                    uIActionData = null;
                }
                List<UIActionData> list2 = C1248760iUZ.LIZ;
                if (UITrackerConfig.LJIIIZ) {
                    list = C1248760iUZ.LIZ;
                }
                C1244920iON c1244920iON = new C1244920iON(list, uIActionData);
                timonEntity.getClass();
                timonEntity.LIZ(C1244920iON.class, c1244920iON);
                return true;
            }
        }, (String) null, true, (Function0) null, 10, (Object) null);
        TimonPipeline.addSystem$default(timonPipeline, new TimonSystem() { // from class: X.0iOj
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "AsyncStackSystem";
            }

            public static String LIZ(TimonEntity timonEntity) {
                C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                if (c0itfLIZLLL != null) {
                    PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                    HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
                    AbstractC1246530iQy abstractC1246530iQyLIZ = C1246540iQz.LIZ(privacyEvent.LJI());
                    ApiConfig apiConfig = abstractC1246530iQyLIZ.LIZLLL(privacyEvent.LJI());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(abstractC1246530iQyLIZ.getClass().getCanonicalName());
                    sb.append('.');
                    sb.append(privacyEvent.LJIIIIZZ());
                    sb.append('(');
                    Intrinsics.checkExpressionValueIsNotNull(apiConfig, "apiConfig");
                    sb.append(apiConfig.LIZLLL);
                    sb.append(".kt:0)");
                    return StackPrinter.getFullStack(StringBuilderCache.release(sb));
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                boolean z;
                long jElapsedRealtime;
                JSBInfoData jSBInfo = UITrackerServiceImpl.LIZ().getJSBInfo();
                boolean z2 = ConfigCenter.enable;
                String strLJFF = SceneContextServiceImpl.LJI().LJFF();
                if (z2 && ConfigCenter.enableStack) {
                    z = true;
                } else {
                    z = false;
                }
                timonEntity.LIZ(C1244890iOK.class, new C1244890iOK(LIZ(timonEntity), jSBInfo, z2, z, strLJFF, TransmitDataHolder.getMsgObjCount()));
                if (C0IV5.c) {
                    if (C0IV5.b) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - C0IV5.a;
                    } else {
                        jElapsedRealtime = 0;
                    }
                    timonEntity.LIZ(C1244940iOP.class, new C1244940iOP(jElapsedRealtime, C0IV5.b));
                }
                return true;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                boolean z;
                long jElapsedRealtime;
                JSBInfoData jSBInfo = UITrackerServiceImpl.LIZ().getJSBInfo();
                String strLJFF = SceneContextServiceImpl.LJI().LJFF();
                boolean z2 = ConfigCenter.enable;
                if (z2 && ConfigCenter.enableStack) {
                    z = true;
                } else {
                    z = false;
                }
                timonEntity.LIZ(C1244890iOK.class, new C1244890iOK(LIZ(timonEntity), jSBInfo, z2, z, strLJFF, TransmitDataHolder.getMsgObjCount()));
                if (C0IV5.c) {
                    if (C0IV5.b) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - C0IV5.a;
                    } else {
                        jElapsedRealtime = 0;
                    }
                    timonEntity.LIZ(C1244940iOP.class, new C1244940iOP(jElapsedRealtime, C0IV5.b));
                }
                return true;
            }
        }, "TraceAssignerSystem", false, (Function0) null, 12, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login fail -> ");
        sb.append(throwable.getMessage());
        GameCPLogger.LIZIZ("InteractionPlayEntranceEffect", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login fail -> ");
        sb.append(throwable.getMessage());
        GameCPLogger.LIZIZ("MapPlayEntranceEffect", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        String str = (String) obj;
        if (!Intrinsics.areEqual(str, C1739920vGl.LIZ().LIZ.getString("key_clone_x_emoji_tab_icon_uri", "")) && str != null) {
            C1739920vGl.LIZ().LIZ.edit().putString("key_clone_x_emoji_tab_icon_uri", str).apply();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        C13LV c13lv;
        DanmakuConfigResp danmakuConfigResp = (DanmakuConfigResp) obj;
        Lazy lazy = DanmakuConfigSaveUtil.LIZ;
        boolean z = false;
        if (C13LX.LIZ().booleanValue() && (c13lv = (C13LV) DegradeManager.LIZLLL().LIZIZ.get(6)) != null && c13lv.h != null && c13lv.k.longValue() > 0) {
            z = true;
        }
        danmakuConfigResp.setInPowerMode(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            for (Map.Entry entry : PizzaPopViewDataManager.LIZJ().entrySet()) {
                Lazy lazy = PizzaPopViewDataManager.LIZ;
                Pair pairLIZIZ = PizzaPopViewDataManager.LIZIZ((PizzaPopViewComponentData) entry.getValue());
                if (!((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
                    C856330Xbo c856330Xbo = C856330Xbo.LIZ;
                    Object taskId = entry.getKey();
                    long jLongValue = ((Number) pairLIZIZ.getSecond()).longValue();
                    PizzaPopViewComponentData componentData = (PizzaPopViewComponentData) entry.getValue();
                    c856330Xbo.getClass();
                    Intrinsics.checkNotNullParameter(taskId, "taskId");
                    Intrinsics.checkNotNullParameter(componentData, "componentData");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    componentData.LIZ(linkedHashMap);
                    linkedHashMap.put("id", taskId);
                    linkedHashMap.put("last_show_time", String.valueOf(jLongValue));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_kill_app", linkedHashMap, "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "mobPopViewKill", "(Ljava/lang/String;JLcom/ss/android/ugc/aweme/homepage/dialog/manager/PizzaPopViewComponentData;)V", "0");
                }
            }
            PizzaPopViewDataManager.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zBooleanValue = it.booleanValue();
        final int i = C038Z.LIZ().getInt("sync_bg_to_comment", -1);
        Observable observableJust = Observable.just(Integer.valueOf(zBooleanValue ? 1 : 0));
        final int i2 = zBooleanValue ? 1 : 0;
        final Function1<Integer, Boolean> function1 = new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.setting.theme.CommentThemeSyncConfig$setSyncBgToCommentTypeAndRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                boolean z;
                Integer it2 = num;
                Intrinsics.checkNotNullParameter(it2, "it");
                if (i != i2) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Observable observableSubscribeOn = observableJust.filter(new Predicate(function1) { // from class: X.0X7o
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj2) {
                return ((Boolean) this.a.invoke(obj2)).booleanValue();
            }
        }).map(new AFunctionS453S0100000_20(new ALambdaS24S0001000_9(zBooleanValue ? 1 : 0, 6), 1)).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS107S0100000_20((Function1) new ALambdaS35S0001000_20(zBooleanValue ? 1 : 0, 5), 52)).map(new AFunctionS453S0100000_20(AFLambdaS362S0000000_9.get$arr$(331), 1)).doOnError(new AConsumerS107S0100000_20((Function1) get$arr$(188), 52)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        DuxTextTitleBar duxTextTitleBar;
        DuxTitleBar initHeader = (DuxTitleBar) obj;
        Intrinsics.checkNotNullParameter(initHeader, "$this$initHeader");
        if ((initHeader instanceof DuxTextTitleBar) && (duxTextTitleBar = (DuxTextTitleBar) initHeader) != null) {
            TextView startText = duxTextTitleBar.getStartText();
            if (startText != null) {
                ViewGroup.LayoutParams layoutParams = startText.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(startText, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            TextView endText = duxTextTitleBar.getEndText();
            if (endText != null) {
                ViewGroup.LayoutParams layoutParams2 = endText.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(endText, layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            ImageView backBtn = duxTextTitleBar.getBackBtn();
            if (backBtn != null) {
                ViewGroup.LayoutParams layoutParams3 = backBtn.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = layoutParams3.width;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(backBtn, layoutParams3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            ImageView backBtn2 = duxTextTitleBar.getBackBtn();
            if (backBtn2 != null) {
                float f = 10;
                backBtn2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            TextView titleView = duxTextTitleBar.getTitleView();
            if (titleView != null) {
                float f2 = 10;
                titleView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS378S0000000_20 aFLambdaS378S0000000_20, Object obj) {
        DuxNormalTitleBar duxNormalTitleBar;
        DuxTitleBar initHeader = (DuxTitleBar) obj;
        Intrinsics.checkNotNullParameter(initHeader, "$this$initHeader");
        if ((initHeader instanceof DuxNormalTitleBar) && (duxNormalTitleBar = (DuxNormalTitleBar) initHeader) != null) {
            TextView startText = duxNormalTitleBar.getStartText();
            if (startText != null) {
                ViewGroup.LayoutParams layoutParams = startText.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(startText, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            ImageView startBtn = duxNormalTitleBar.getStartBtn();
            if (startBtn != null) {
                ViewGroup.LayoutParams layoutParams2 = startBtn.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = layoutParams2.width;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(startBtn, layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            ImageView startBtn2 = duxNormalTitleBar.getStartBtn();
            if (startBtn2 != null) {
                float f = 10;
                startBtn2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            TextView titleView = duxNormalTitleBar.getTitleView();
            if (titleView != null) {
                float f2 = 10;
                titleView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ImageView endBtn = duxNormalTitleBar.getEndBtn();
            if (endBtn != null) {
                ViewGroup.LayoutParams layoutParams3 = endBtn.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = layoutParams3.width;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(endBtn, layoutParams3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            ImageView endBtn2 = duxNormalTitleBar.getEndBtn();
            if (endBtn2 != null) {
                float f3 = 10;
                endBtn2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        return Unit.INSTANCE;
    }
}
