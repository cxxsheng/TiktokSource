package kotlin.jvm.internal;

import O.O;
import X.C1027220cjF;
import X.C1211020hVh;
import X.C1ECV;
import X.C1EFI;
import X.C1EJV;
import X.C1EQ9;
import X.C1ETU;
import X.C1EWG;
import X.C1EXZ;
import X.C1FEY;
import X.C1IUN;
import X.C2267011DhY;
import X.C2271141DoD;
import X.C2272511DqQ;
import X.C2273771DsS;
import X.C2273851Dsa;
import X.C2273861Dsb;
import X.C2279871E5m;
import X.C2281841EDb;
import X.C2284251EMi;
import X.C2284841EOp;
import X.C2287141EXl;
import X.C2289071Ec2;
import X.C2289601Ect;
import X.C2289681Ed1;
import X.C2297661Ept;
import X.C2297671Epu;
import X.C2299271EsU;
import X.C290550BKg;
import X.C470420IQb;
import X.C625102Pe;
import X.C738060SqX;
import X.C773160UEl;
import X.C779902uQ;
import X.C805840VcZ;
import X.C823240WBb;
import X.C959600ayB;
import X.InterfaceC1212040hXL;
import X.InterfaceC1372740liX;
import X.InterfaceC2274141Dt3;
import X.InterfaceC2290511EeM;
import X.InterfaceC498060JYj;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.view.Choreographer;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.data.cache.GXTemplateInfoSource;
import com.alibaba.gaiax.render.GXRenderImpl;
import com.alibaba.gaiax.template.GXStyleConvert;
import com.bytedance.als.exceptions.FindALSFrameworkException;
import com.bytedance.android.digitalman.api.IDigitalManBaseService;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.hybrid.xelement.ecomdraglist.ECLynxDragListView;
import com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldSlot;
import com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldView;
import com.bytedance.android.ec.hybrid.xelement.ecomgiftlist.ECLynxGiftListView;
import com.bytedance.android.ec.hybrid.xelement.ecomgiftvideo.ECLynxGiftVideoView;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ECAlphaGradientView;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ecgyroscopeimageview.ECGyroscopeImageViewForLynx;
import com.bytedance.android.ec.hybrid.xelement.ecomlive.ECLynxLiveView;
import com.bytedance.android.ec.hybrid.xelement.ecomtextarea.ECLynxTextArea;
import com.bytedance.android.ec.hybrid.xelement.ecomvideo.ECLynxVideoView;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.format.live.feedcard.FormatFeedRtcManager;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.formatimpl.typer.InnerTyperSetting;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.media.impl.MediaService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.navi.userinfo.flipper.core.TabAnimDelegate;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.tab.api.FeedTabApi;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabDataSource;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.summer.AcceleratedService;
import com.bytedance.android.livesdk.summer.SummerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostUI;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostALog;
import com.bytedance.imc.resource.impl.IMCResourceManager;
import com.bytedance.imc.resource.interceptor.AkInterceptor;
import com.bytedance.imc.resource.utils.IMCResourceService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.setting.NovelChannelTabConfig;
import com.bytedance.novel.open_novel_impl.setting.NovelChannelTabPreloadConfig;
import com.bytedance.novel.open_novel_impl.setting.NovelHomepageConfigSettings;
import com.bytedance.novel.open_novel_impl.setting.NovelXTabPreloadSetting;
import com.bytedance.novel.open_novel_impl.setting.NovelXTabVisibleConfig;
import com.bytedance.novel.open_novel_impl.setting.NovelXTabVisibleSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.common.ReuseDrawablePoolNew;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManager;
import com.larus.business.markdown.api.extplugin.image.IImagePlugin;
import com.larus.business.markdown.impl.common.PluginManager;
import com.lynx.service.devtool.LynxDevToolService;
import com.lynx.service.devtool.LynxInternalDevToolService;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.ab.FeedAdSlideExpOpt;
import com.ss.android.ugc.aweme.ab.SlideExpOpt;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.markdown.ECAIGuideMarkdown;
import com.ss.android.ugc.aweme.experiment.FastEventBusExperiment;
import com.ss.android.ugc.aweme.experiment.FeedCanScrollBlocklistSettings;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveNpeFix;
import com.ss.android.ugc.aweme.experiment.SettingLiveKitLeakOptControlExp;
import com.ss.android.ugc.aweme.experiment.UIRefreshMonitor;
import com.ss.android.ugc.aweme.feed.adapter.TDViewHelper;
import com.ss.android.ugc.aweme.feed.pin_tab.ab.PinTopTabSnackBarMainConfigExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.performance.QVsyncWorker;
import com.ss.android.ugc.aweme.lancet.pad.PadBoostConfig;
import com.ss.android.ugc.aweme.lancet.pad.PadBoostSetting;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.multiprocess.LiveDaemonServiceHelper;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.VivoAntiFraudDetectServiceImpl;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.VivoDeviceCreditServiceImpl;
import com.ss.android.ugc.aweme.qiaofu.IQiaofuService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.infini.core.window.FusionVideoCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.ImageCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.VideoCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.cover.util.KeyboardWatcher;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.AsyncSubject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* loaded from: classes46.dex */
public class AFLambdaS347S0000000_49 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(193);
    public final int $t;

    public static AFLambdaS347S0000000_49 get$arr$(int i) {
        AFLambdaS347S0000000_49 aFLambdaS347S0000000_49 = (AFLambdaS347S0000000_49) arr$.get(i);
        if (aFLambdaS347S0000000_49 != null) {
            return aFLambdaS347S0000000_49;
        }
        arr$.compareAndSet(i, null, new AFLambdaS347S0000000_49(i));
        return (AFLambdaS347S0000000_49) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return C1ETU.e;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Runnable() { // from class: X.1DhL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!LiveDaemonServiceHelper.LJIIIZ && LiveDaemonServiceHelper.LJII) {
                    LiveDaemonServiceHelper.LIZ().postDelayed((Runnable) LiveDaemonServiceHelper.LJ.getValue(), 60000L);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Runnable() { // from class: X.1DhU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i = LiveDaemonServiceHelper.LIZ;
                int i2 = LiveDaemonServiceHelper.LIZIZ;
                if (i2 > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(i2);
                    LiveDaemonServiceHelper.LIZIZ = 0;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return "getRenderNode,renderNode is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return "blurBitmap is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new LifecycleEventObserver() { // from class: com.bytedance.dux.toast.DuxToastV2$processLifecycleEventObserver$2$1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_STOP) {
                    try {
                        ToolsExtKt.runInUIThread(AFLambdaS345S0000000_47.get$arr$(37));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.du.toa.DuxToastV2$processLifecycleEventObserver$2$1", "osta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                        ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
                    }
                    DuxToastV2.LIZIZ = true;
                    return;
                }
                if (event == Lifecycle.Event.ON_START) {
                    DuxToastV2.LIZIZ = false;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return "NovelSDKContainerService";
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return "NovelSDKBulletFragment";
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return "NovelSDKBaseTab";
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return "NovelSDKXTab";
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return "resumed";
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS347S0000000_49(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new GXRegisterCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new GXTemplateEngine();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new LinearInterpolator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new LinearInterpolator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2279871E5m();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2279871E5m();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2279871E5m();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2279871E5m();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ServiceConnection() { // from class: X.1DhZ
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(componentName, iBinder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                int i = LiveDaemonServiceHelper.LIZ;
                ALogger.i("LiveDaemonServiceHelper", "onServiceDisconnected");
                LiveDaemonServiceHelper.LJIIIZ = false;
                if (LiveDaemonServiceHelper.LJII) {
                    LiveDaemonServiceHelper.LIZ().postDelayed((Runnable) LiveDaemonServiceHelper.LJ.getValue(), 60000L);
                }
            }

            public static void LIZ(ComponentName componentName, IBinder iBinder) {
                InterfaceC941110aUM c2267121Dhj;
                int i = LiveDaemonServiceHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onServiceConnected,name:");
                sb.append(componentName);
                ALogger.i("LiveDaemonServiceHelper", StringBuilderCache.release(sb));
                LiveDaemonServiceHelper.LJIIIZ = true;
                if (iBinder == null) {
                    c2267121Dhj = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.ugc.aweme.live.multiprocess.ILiveConnectBinder");
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC941110aUM)) {
                        c2267121Dhj = (InterfaceC941110aUM) iInterfaceQueryLocalInterface;
                    } else {
                        c2267121Dhj = new C2267121Dhj(iBinder);
                    }
                }
                LiveDaemonServiceHelper.LIZIZ = c2267121Dhj.LLFFF(LiveDaemonServiceHelper.LIZJ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("child process pid:");
                sb2.append(LiveDaemonServiceHelper.LIZIZ);
                ALogger.i("LiveDaemonServiceHelper", StringBuilderCache.release(sb2));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2289681Ed1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new VivoAntiFraudDetectServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new VivoDeviceCreditServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C290550BKg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C959600ayB(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ActivityCallbackRegisterLogicComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2273771DsS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new RecordLogicCallbackComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Object() { // from class: X.1EHf
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ActivityCallbackRegisterLogicComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new RecordLogicCallbackComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ActivityCallbackRegisterLogicComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new RecordLogicCallbackComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2289071Ec2(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new InterfaceC1372740liX() { // from class: X.1Dx0
            @Override // X.InterfaceC1372730liW
            public final void LJII(int i) {
                FusionVideoCoverEditWindowSizeStrategy fusionVideoCoverEditWindowSizeStrategy = FusionVideoCoverEditWindowSizeStrategy.LIZ;
                ((C738060SqX) FusionVideoCoverEditWindowSizeStrategy.LIZIZ.getValue()).LJFF(i);
            }

            @Override // X.InterfaceC1372730liW
            public final void onKeyboardShow(int i) {
                FusionVideoCoverEditWindowSizeStrategy fusionVideoCoverEditWindowSizeStrategy = FusionVideoCoverEditWindowSizeStrategy.LIZ;
                Lazy lazy = FusionVideoCoverEditWindowSizeStrategy.LIZIZ;
                if (((C738060SqX) lazy.getValue()).LIZLLL() <= 0) {
                    ((C738060SqX) lazy.getValue()).LJFF(i);
                }
            }

            @Override // X.InterfaceC1372740liX
            public final void LJIIJJI(int i) {
                FusionVideoCoverEditWindowSizeStrategy fusionVideoCoverEditWindowSizeStrategy = FusionVideoCoverEditWindowSizeStrategy.LIZ;
                Lazy lazy = FusionVideoCoverEditWindowSizeStrategy.LIZLLL;
                KeyboardWatcher keyboardWatcher = (KeyboardWatcher) lazy.getValue();
                int i2 = 0;
                if (keyboardWatcher != null && keyboardWatcher.LIZJ > 200) {
                    C738060SqX c738060SqX = (C738060SqX) FusionVideoCoverEditWindowSizeStrategy.LIZIZ.getValue();
                    KeyboardWatcher keyboardWatcher2 = (KeyboardWatcher) lazy.getValue();
                    if (keyboardWatcher2 != null) {
                        i2 = keyboardWatcher2.LIZJ;
                    }
                    c738060SqX.LJFF(i2);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return ActivityStack.getTopActivity();
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new InterfaceC1372740liX() { // from class: X.1Dx1
            @Override // X.InterfaceC1372730liW
            public final void LJII(int i) {
                ImageCoverEditWindowSizeStrategy imageCoverEditWindowSizeStrategy = ImageCoverEditWindowSizeStrategy.LIZ;
                ((C738060SqX) ImageCoverEditWindowSizeStrategy.LIZIZ.getValue()).LJFF(i);
            }

            @Override // X.InterfaceC1372730liW
            public final void onKeyboardShow(int i) {
                ImageCoverEditWindowSizeStrategy imageCoverEditWindowSizeStrategy = ImageCoverEditWindowSizeStrategy.LIZ;
                Lazy lazy = ImageCoverEditWindowSizeStrategy.LIZIZ;
                if (((C738060SqX) lazy.getValue()).LIZLLL() <= 0) {
                    ((C738060SqX) lazy.getValue()).LJFF(i);
                }
            }

            @Override // X.InterfaceC1372740liX
            public final void LJIIJJI(int i) {
                ImageCoverEditWindowSizeStrategy imageCoverEditWindowSizeStrategy = ImageCoverEditWindowSizeStrategy.LIZ;
                Lazy lazy = ImageCoverEditWindowSizeStrategy.LIZLLL;
                KeyboardWatcher keyboardWatcher = (KeyboardWatcher) lazy.getValue();
                int i2 = 0;
                if (keyboardWatcher != null && keyboardWatcher.LIZJ > 200) {
                    C738060SqX c738060SqX = (C738060SqX) ImageCoverEditWindowSizeStrategy.LIZIZ.getValue();
                    KeyboardWatcher keyboardWatcher2 = (KeyboardWatcher) lazy.getValue();
                    if (keyboardWatcher2 != null) {
                        i2 = keyboardWatcher2.LIZJ;
                    }
                    c738060SqX.LJFF(i2);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return ActivityStack.getTopActivity();
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new InterfaceC1372740liX() { // from class: X.1Dx2
            @Override // X.InterfaceC1372730liW
            public final void LJII(int i) {
                VideoCoverEditWindowSizeStrategy videoCoverEditWindowSizeStrategy = VideoCoverEditWindowSizeStrategy.LIZ;
                ((C738060SqX) VideoCoverEditWindowSizeStrategy.LIZIZ.getValue()).LJFF(i);
            }

            @Override // X.InterfaceC1372730liW
            public final void onKeyboardShow(int i) {
                VideoCoverEditWindowSizeStrategy videoCoverEditWindowSizeStrategy = VideoCoverEditWindowSizeStrategy.LIZ;
                Lazy lazy = VideoCoverEditWindowSizeStrategy.LIZIZ;
                if (((C738060SqX) lazy.getValue()).LIZLLL() <= 0) {
                    ((C738060SqX) lazy.getValue()).LJFF(i);
                }
            }

            @Override // X.InterfaceC1372740liX
            public final void LJIIJJI(int i) {
                VideoCoverEditWindowSizeStrategy videoCoverEditWindowSizeStrategy = VideoCoverEditWindowSizeStrategy.LIZ;
                Lazy lazy = VideoCoverEditWindowSizeStrategy.LIZLLL;
                KeyboardWatcher keyboardWatcher = (KeyboardWatcher) lazy.getValue();
                int i2 = 0;
                if (keyboardWatcher != null && keyboardWatcher.LIZJ > 200) {
                    C738060SqX c738060SqX = (C738060SqX) VideoCoverEditWindowSizeStrategy.LIZIZ.getValue();
                    KeyboardWatcher keyboardWatcher2 = (KeyboardWatcher) lazy.getValue();
                    if (keyboardWatcher2 != null) {
                        i2 = keyboardWatcher2.LIZJ;
                    }
                    c738060SqX.LJFF(i2);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2279871E5m();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return ActivityStack.getTopActivity();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new DefaultItemAnimator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new InterfaceC2290511EeM() { // from class: X.1Ec3
            public OrientationHelper LIZ;
            public OrientationHelper LIZIZ;
            public int LIZJ;
            public boolean LIZLLL;

            @Override // X.InterfaceC2290511EeM
            public final void setRecyclerView(RecyclerView recyclerView) {
            }

            @Override // X.InterfaceC2290511EeM
            public final void LIZJ(boolean z) {
                this.LIZLLL = z;
            }

            @Override // X.InterfaceC2290511EeM
            public final void setMargin(int i) {
                this.LIZJ = i;
            }

            @Override // X.InterfaceC2290511EeM
            public final View LIZ(RecyclerView.LayoutManager layoutManager) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                if (layoutManager.canScrollVertically()) {
                    if (this.LIZ == null) {
                        this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper = this.LIZ;
                    Intrinsics.checkNotNull(orientationHelper);
                    return LJ(layoutManager, orientationHelper);
                }
                if (layoutManager.canScrollHorizontally()) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = OrientationHelper.createHorizontalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper2 = this.LIZIZ;
                    Intrinsics.checkNotNull(orientationHelper2);
                    return LJ(layoutManager, orientationHelper2);
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static android.view.View LJ(androidx.recyclerview.widget.RecyclerView.LayoutManager r7, androidx.recyclerview.widget.OrientationHelper r8) {
                /*
                    java.lang.String r0 = "layoutManager"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "helper"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    int r6 = r7.getChildCount()
                    r5 = 0
                    if (r6 == 0) goto L24
                    boolean r0 = r7 instanceof androidx.recyclerview.widget.LinearLayoutManager
                    if (r0 == 0) goto L25
                    r0 = r7
                    androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
                    int r1 = r0.findLastCompletelyVisibleItemPosition()
                    int r0 = r0.getItemCount()
                    int r0 = r0 + (-1)
                    if (r1 != r0) goto L25
                L24:
                    return r5
                L25:
                    boolean r0 = r7.getClipToPadding()
                    r4 = 0
                    if (r0 == 0) goto L49
                    int r3 = r8.getStartAfterPadding()
                L30:
                    r2 = 2147483647(0x7fffffff, float:NaN)
                L33:
                    if (r4 >= r6) goto L24
                    android.view.View r1 = r7.getChildAt(r4)
                    int r0 = r8.getDecoratedStart(r1)
                    int r0 = r0 - r3
                    int r0 = java.lang.Math.abs(r0)
                    if (r0 >= r2) goto L46
                    r5 = r1
                    r2 = r0
                L46:
                    int r4 = r4 + 1
                    goto L33
                L49:
                    r3 = 0
                    goto L30
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2289081Ec3.LJ(androidx.recyclerview.widget.RecyclerView$LayoutManager, androidx.recyclerview.widget.OrientationHelper):android.view.View");
            }

            @Override // X.InterfaceC2290511EeM
            public final int[] LIZIZ(RecyclerView.LayoutManager layoutManager, View targetView) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                int[] iArr = new int[2];
                int i = 0;
                do {
                    iArr[i] = 0;
                    i++;
                } while (i < 2);
                if (layoutManager.canScrollHorizontally()) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = OrientationHelper.createHorizontalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper = this.LIZIZ;
                    Intrinsics.checkNotNull(orientationHelper);
                    iArr[0] = LIZLLL(layoutManager, targetView, orientationHelper);
                } else {
                    iArr[0] = 0;
                }
                if (layoutManager.canScrollVertically()) {
                    if (this.LIZ == null) {
                        this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper2 = this.LIZ;
                    Intrinsics.checkNotNull(orientationHelper2);
                    iArr[1] = LIZLLL(layoutManager, targetView, orientationHelper2);
                    return iArr;
                }
                iArr[1] = 0;
                return iArr;
            }

            public final int LIZLLL(RecyclerView.LayoutManager layoutManager, View view, OrientationHelper orientationHelper) {
                float decoratedStart;
                float fLIZ;
                int decoratedMeasurement;
                int measuredHeight;
                if (layoutManager.getClipToPadding()) {
                    decoratedStart = orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding();
                    fLIZ = C938603ev.LIZ(this.LIZJ);
                } else {
                    decoratedStart = orientationHelper.getDecoratedStart(view);
                    fLIZ = C938603ev.LIZ(this.LIZJ);
                }
                float f = decoratedStart - fLIZ;
                if (this.LIZLLL) {
                    if (orientationHelper.getLayoutManager().canScrollHorizontally()) {
                        measuredHeight = view.getMeasuredWidth();
                    } else {
                        measuredHeight = view.getMeasuredHeight();
                    }
                    decoratedMeasurement = orientationHelper.getDecoratedMeasurement(view) - measuredHeight;
                } else {
                    decoratedMeasurement = 0;
                }
                return ((int) f) + decoratedMeasurement;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new InterfaceC2290511EeM() { // from class: X.1Ec5
            public OrientationHelper LIZ;
            public OrientationHelper LIZIZ;
            public RecyclerView LIZJ;
            public int LIZLLL;

            @Override // X.InterfaceC2290511EeM
            public final void LIZJ(boolean z) {
            }

            @Override // X.InterfaceC2290511EeM
            public final void setMargin(int i) {
                this.LIZLLL = i;
            }

            @Override // X.InterfaceC2290511EeM
            public final void setRecyclerView(RecyclerView recyclerView) {
                this.LIZJ = recyclerView;
            }

            @Override // X.InterfaceC2290511EeM
            public final View LIZ(RecyclerView.LayoutManager layoutManager) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                if (layoutManager.canScrollVertically()) {
                    if (this.LIZ == null) {
                        this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper = this.LIZ;
                    Intrinsics.checkNotNull(orientationHelper);
                    return LJ(layoutManager, orientationHelper);
                }
                if (layoutManager.canScrollHorizontally()) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = OrientationHelper.createHorizontalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper2 = this.LIZIZ;
                    Intrinsics.checkNotNull(orientationHelper2);
                    return LJ(layoutManager, orientationHelper2);
                }
                return null;
            }

            public static View LJ(RecyclerView.LayoutManager layoutManager, OrientationHelper helper) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(helper, "helper");
                int childCount = layoutManager.getChildCount();
                View view = null;
                if (childCount != 0 && (!(layoutManager instanceof LinearLayoutManager) || ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() != 0)) {
                    int width = layoutManager.getWidth();
                    if (layoutManager.getClipToPadding()) {
                        width = layoutManager.getWidth() - helper.getEndAfterPadding();
                    }
                    int i = UserPublishActiveness.INVALID_VALUE;
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = layoutManager.getChildAt(i2);
                        int iAbs = Math.abs(helper.getDecoratedEnd(childAt) - width);
                        if (iAbs < i) {
                            view = childAt;
                            i = iAbs;
                        }
                    }
                }
                return view;
            }

            @Override // X.InterfaceC2290511EeM
            public final int[] LIZIZ(RecyclerView.LayoutManager layoutManager, View targetView) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                int[] iArr = new int[2];
                int i = 0;
                do {
                    iArr[i] = 0;
                    i++;
                } while (i < 2);
                if (layoutManager.canScrollHorizontally()) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = OrientationHelper.createHorizontalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper = this.LIZIZ;
                    Intrinsics.checkNotNull(orientationHelper);
                    iArr[0] = LIZLLL(layoutManager, targetView, orientationHelper);
                } else {
                    iArr[0] = 0;
                }
                if (layoutManager.canScrollVertically()) {
                    if (this.LIZ == null) {
                        this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper2 = this.LIZ;
                    Intrinsics.checkNotNull(orientationHelper2);
                    iArr[1] = LIZLLL(layoutManager, targetView, orientationHelper2);
                    return iArr;
                }
                iArr[1] = 0;
                return iArr;
            }

            public final int LIZLLL(RecyclerView.LayoutManager layoutManager, View view, OrientationHelper orientationHelper) {
                RecyclerView recyclerView;
                float decoratedEnd;
                float fLIZ;
                if (orientationHelper.getLayoutManager().canScrollVertically()) {
                    RecyclerView recyclerView2 = this.LIZJ;
                    if (recyclerView2 == null) {
                        return 0;
                    }
                    recyclerView2.getHeight();
                } else {
                    if (!orientationHelper.getLayoutManager().canScrollHorizontally() || (recyclerView = this.LIZJ) == null) {
                        return 0;
                    }
                    recyclerView.getWidth();
                }
                if (layoutManager.getClipToPadding()) {
                    decoratedEnd = orientationHelper.getDecoratedEnd(view) - orientationHelper.getEndAfterPadding();
                    fLIZ = C938603ev.LIZ(this.LIZLLL);
                } else {
                    decoratedEnd = orientationHelper.getDecoratedEnd(view) - orientationHelper.getEnd();
                    fLIZ = C938603ev.LIZ(this.LIZLLL);
                }
                return (int) (decoratedEnd + fLIZ);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new SearchStackLayoutManager.StackLayoutHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C470420IQb(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new GXRenderImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return FormatOuterService.LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new FormatFeedRtcManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return FormatOuterService.LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new GXTemplateInfoSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        throw new IllegalStateException("player cant init twice with data");
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        throw new IllegalArgumentException("no available content");
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new TabAnimDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new GXStyleConvert();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Object() { // from class: X.1E8C
            public static final /* synthetic */ int LIZ = 0;
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new MediaService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new SummerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new AcceleratedService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        throw new FindALSFrameworkException("You should invoke data{} before attach{}");
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new RenamedLruCache(1024);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ClassroomHostALog();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ClassroomHostUI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new Object() { // from class: X.1EJX
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        throw new FindALSFrameworkException("You should invoke data{} before attach{}");
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new ReuseDrawablePoolNew();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new LynxDevToolService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new LynxInternalDevToolService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new InterfaceC2274141Dt3() { // from class: X.1Dt2
            @Override // X.InterfaceC2274141Dt3
            public final void i(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new InterfaceC2274141Dt3() { // from class: X.1Dsv
            @Override // X.InterfaceC2274141Dt3
            public final void i(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ToolsLogUtil.i(C1898460zOT.LIZIZ, "single_creation msg");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2289601Ect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C823240WBb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C823240WBb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C1EFI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C823240WBb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new AsyncSubject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        C2271141DoD.LIZIZ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        Field fieldLIZ = C625102Pe.LIZ(View.class, "mAttachInfo");
        if (fieldLIZ == null) {
            boolean z = TDViewHelper.LIZ;
            TDViewHelper.LIZ = false;
        }
        return fieldLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Boolean.valueOf(C1027220cjF.LIZIZ().enableVideoScale());
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        return ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return (IDigitalManBaseService) ServiceManager.getService(IDigitalManBaseService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"scroll", "scrolltoactive", "scrolltobounce"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return (IDigitalManBaseService) ServiceManager.getService(IDigitalManBaseService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        if (iFormatOuterServiceLJIIIIZZ != null) {
            return iFormatOuterServiceLJIIIIZZ.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        if (iFormatOuterServiceLJIIIIZZ != null) {
            return iFormatOuterServiceLJIIIIZZ.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return (IDigitalManBaseService) ServiceManager.getService(IDigitalManBaseService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        if (iFormatOuterServiceLJIIIIZZ != null) {
            return iFormatOuterServiceLJIIIIZZ.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new SSettingKey<C1EWG>() { // from class: X.1EWH
            {
                new C1EWG();
                new C1EWG();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Object() { // from class: X.1E6v
        });
        arrayList.add(new Object() { // from class: X.1E6u
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Boolean.valueOf(EComABUtils.getEnterRoomMethodOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(new OkHttpClient.Builder());
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return ECAIGuideMarkdown.LIZ(new InterfaceC498060JYj() { // from class: X.0JYg
            @Override // X.InterfaceC498060JYj
            public final InterfaceC2297551Epi LIZ() {
                return null;
            }

            @Override // X.InterfaceC498060JYj
            public final TextView getTextView() {
                return null;
            }

            @Override // X.InterfaceC498060JYj
            public final InterfaceC498000JYd LIZIZ() {
                return new C497990JYc();
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Integer.valueOf(C2281841EDb.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        boolean z = true;
        if ((FastEventBusExperiment.LIZIZ() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        boolean z;
        if (FastEventBusExperiment.LIZIZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        Method methodLIZJ = C625102Pe.LIZJ(View.class, "dispatchDetachedFromWindow", new Class[0]);
        if (methodLIZJ == null) {
            boolean z = TDViewHelper.LIZ;
            TDViewHelper.LIZ = false;
        }
        return methodLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ABManager aBManager = ABManager.getInstance();
        C1EQ9 c1eq9 = PinTopTabSnackBarMainConfigExp.LIZ;
        C1EQ9 c1eq92 = (C1EQ9) aBManager.getValueSafely(true, "pin_top_tab_snack_bar_main_config", 31744, C1EQ9.class, c1eq9);
        if (c1eq92 == null) {
            C1EQ9 c1eq93 = PinTopTabSnackBarMainConfigExp.LIZ;
            return c1eq9;
        }
        return c1eq92;
    }

    public static final Object invoke$135(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        QVsyncWorker.LIZ.getClass();
        Field fieldLIZ = C625102Pe.LIZ(Choreographer.class, "FRAME_CALLBACK_TOKEN");
        if (fieldLIZ == null) {
            return null;
        }
        return fieldLIZ.get(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        boolean zBooleanValue;
        Boolean boolLJIILIIL;
        C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
        if (c2272511DqQLIZ != null && (boolLJIILIIL = c2272511DqQLIZ.LJIILIIL()) != null) {
            zBooleanValue = boolLJIILIIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        Boolean boolLJIILL;
        boolean zBooleanValue;
        C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
        if ((c2272511DqQLIZ != null && (boolLJIILL = c2272511DqQLIZ.LJIILL()) != null) || (boolLJIILL = SettingLiveKitLeakOptControlExp.LIZ.LJIILL()) != null) {
            zBooleanValue = boolLJIILL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        PadBoostConfig padBoostConfig = (PadBoostConfig) SettingsManager.getInstance().getValueSafely("pad_hardware_boost_factor", PadBoostConfig.class, PadBoostSetting.DEFAULT);
        if (padBoostConfig == null) {
            return PadBoostSetting.INSTANCE.getDEFAULT();
        }
        return padBoostConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_record", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        IQiaofuService iQiaofuService;
        if (IExternalService.Companion.getOrNull() == null || (iQiaofuService = (IQiaofuService) ServiceManagerExt.getOrNull(IQiaofuService.class)) == null) {
            return null;
        }
        return iQiaofuService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C1FEY.LJJIIJ, C1FEY.LJJIIJZLJL, C1FEY.LJJIIZ});
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        FusionVideoCoverEditWindowSizeStrategy fusionVideoCoverEditWindowSizeStrategy = FusionVideoCoverEditWindowSizeStrategy.LIZ;
        Activity activity = (Activity) FusionVideoCoverEditWindowSizeStrategy.LIZJ.getValue();
        if (activity != null) {
            return new KeyboardWatcher(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ImageCoverEditWindowSizeStrategy imageCoverEditWindowSizeStrategy = ImageCoverEditWindowSizeStrategy.LIZ;
        Activity activity = (Activity) ImageCoverEditWindowSizeStrategy.LIZJ.getValue();
        if (activity != null) {
            return new KeyboardWatcher(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        VideoCoverEditWindowSizeStrategy videoCoverEditWindowSizeStrategy = VideoCoverEditWindowSizeStrategy.LIZ;
        Activity activity = (Activity) VideoCoverEditWindowSizeStrategy.LIZJ.getValue();
        if (activity != null) {
            return new KeyboardWatcher(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C779902uQ c779902uQ = InnerTyperSetting.LIZ;
        C779902uQ c779902uQ2 = (C779902uQ) settingsManager.getValueSafely("format_stream_setting", C779902uQ.class, c779902uQ);
        if (c779902uQ2 == null) {
            C779902uQ c779902uQ3 = InnerTyperSetting.LIZ;
            return c779902uQ;
        }
        return c779902uQ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
        if (iRoomService != null) {
            return iRoomService.getLiveMultiTabHandler();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
        if (iRoomService != null) {
            return iRoomService.getLiveMultiTabHandler();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.larus.business.markdown.impl.common.utils.MarkdownEnsureManager").newInstance();
            if (objNewInstance instanceof IMarkdownEnsureManager) {
                return (IMarkdownEnsureManager) objNewInstance;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.larus.business.markdown.fresco.ImagePluginImpl").newInstance();
            if (objNewInstance instanceof IImagePlugin) {
                return (IImagePlugin) objNewInstance;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ABManager aBManager = ABManager.getInstance();
        C2287141EXl c2287141EXl = FeedAdSlideExpOpt.LIZ;
        C2287141EXl c2287141EXl2 = (C2287141EXl) aBManager.getValueSafely(true, "feed_ad_slide_experience_opt", 31744, C2287141EXl.class, c2287141EXl);
        if (c2287141EXl2 != null) {
            return c2287141EXl2;
        }
        return c2287141EXl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ABManager aBManager = ABManager.getInstance();
        C2287141EXl c2287141EXl = SlideExpOpt.LIZ;
        C2287141EXl c2287141EXl2 = (C2287141EXl) aBManager.getValueSafely(true, "slide_experience_opt", 31744, C2287141EXl.class, c2287141EXl);
        if (c2287141EXl2 != null) {
            return c2287141EXl2;
        }
        return c2287141EXl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        boolean z;
        if ((FastEventBusExperiment.LIZIZ() & 16) == 16) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        boolean z;
        if ((FastEventBusExperiment.LIZIZ() & 32) == 32) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        boolean z;
        if ((FastEventBusExperiment.LIZIZ() & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        boolean z;
        if ((FastEventBusExperiment.LIZIZ() & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return (String[]) SettingsManager.getInstance().getValueSafely("feed_can_scroll_blocklist", String[].class, FeedCanScrollBlocklistSettings.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ABManager aBManager = ABManager.getInstance();
        C2267011DhY c2267011DhY = LiveNpeFix.LIZ;
        C2267011DhY c2267011DhY2 = (C2267011DhY) aBManager.getValueSafely(true, "live_npe_fix_config", 31744, C2267011DhY.class, c2267011DhY);
        if (c2267011DhY2 == null) {
            C2267011DhY c2267011DhY3 = LiveNpeFix.LIZ;
            return c2267011DhY;
        }
        return c2267011DhY2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return (C2272511DqQ) ABManager.getInstance().getValueSafely(true, "setting_live_kit_leak_opt_config", 31744, C2272511DqQ.class, SettingLiveKitLeakOptControlExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ABManager aBManager = ABManager.getInstance();
        C2273851Dsa c2273851Dsa = UIRefreshMonitor.LIZ;
        C2273851Dsa c2273851Dsa2 = (C2273851Dsa) aBManager.getValueSafely(true, "ui_refresh_monitor", 31744, C2273851Dsa.class, c2273851Dsa);
        if (c2273851Dsa2 == null) {
            C2273851Dsa c2273851Dsa3 = UIRefreshMonitor.LIZ;
            return c2273851Dsa;
        }
        return c2273851Dsa2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2273861Dsb("invalidate", UIRefreshMonitor.LIZIZ().LJFF(), UIRefreshMonitor.LIZIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return new C2273861Dsb("request_layout", UIRefreshMonitor.LIZIZ().LJFF(), UIRefreshMonitor.LIZIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("DouyinNumberABC", new InterfaceC1212040hXL() { // from class: X.0gz9
            public final ConcurrentHashMap<String, C1190850gzA> LIZ = new ConcurrentHashMap<>();

            /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
            @Override // X.InterfaceC1212040hXL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.graphics.Typeface LIZ(int r7, android.content.Context r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    r3 = 401(0x191, float:5.62E-43)
                    r2 = 0
                    r0 = 1
                    if (r0 > r7) goto L39
                    if (r7 >= r3) goto L39
                    r0 = 1
                Le:
                    if (r0 != 0) goto L36
                    r1 = 501(0x1f5, float:7.02E-43)
                    if (r3 > r7) goto L34
                    if (r7 >= r1) goto L34
                    r0 = 1
                L17:
                    if (r0 == 0) goto L28
                    java.lang.String r5 = "fonts/douyin_number_abc_bold.otf"
                L1b:
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0gzA> r0 = r6.LIZ
                    java.lang.Object r0 = r0.get(r5)
                    X.0gzA r0 = (X.C1190850gzA) r0
                    if (r0 == 0) goto L3b
                    android.graphics.Typeface r2 = r0.LIZ
                    return r2
                L28:
                    if (r1 > r7) goto L2f
                    r0 = 1001(0x3e9, float:1.403E-42)
                    if (r7 >= r0) goto L2f
                    r2 = 1
                L2f:
                    if (r2 == 0) goto L36
                    java.lang.String r5 = "fonts/douyin_number_abc_extra_bold.otf"
                    goto L1b
                L34:
                    r0 = 0
                    goto L17
                L36:
                    java.lang.String r5 = "fonts/douyin_number_abc_medium.otf"
                    goto L1b
                L39:
                    r0 = 0
                    goto Le
                L3b:
                    android.content.res.AssetManager r0 = r8.getAssets()     // Catch: java.lang.Throwable -> L44
                    android.graphics.Typeface r2 = android.graphics.Typeface.createFromAsset(r0, r5)     // Catch: java.lang.Throwable -> L44
                    goto L51
                L44:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.sh.ut.fon.dyn39"
                    java.lang.String r2 = "gfonsy"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    r2 = 0
                L51:
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0gzA> r1 = r6.LIZ
                    X.0gzA r0 = new X.0gzA
                    r0.<init>(r2)
                    r1.put(r5, r0)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1190840gz9.LIZ(int, android.content.Context):android.graphics.Typeface");
            }
        });
        concurrentHashMap.put("DouyinSans", new InterfaceC1212040hXL() { // from class: X.1ETz
            @Override // X.InterfaceC1212040hXL
            public final Typeface LIZ(int i, Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return ECBaseHostService.INSTANCE.getIECHostUIService().getDuxFont(context, "DouyinSansBold.otf");
            }
        });
        concurrentHashMap.put("PingFang SC", new InterfaceC1212040hXL() { // from class: X.1ETy
            @Override // X.InterfaceC1212040hXL
            public final Typeface LIZ(int i, Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return ECBaseHostService.INSTANCE.getIECHostUIService().getDuxFont(context, "PingFang SC");
            }
        });
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        QVsyncWorker.LIZ.getClass();
        try {
            return C625102Pe.LIZJ(Choreographer.class, "postCallbackDelayedInternal", Integer.TYPE, Object.class, Object.class, Long.TYPE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kiw.pe.qvs", "gpomet", "java/lang/Throwable", ProfileManager.VERSION);
            QVsyncWorker.LIZJ = false;
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        QVsyncWorker.LIZ.getClass();
        try {
            return C625102Pe.LIZJ(Choreographer.class, "removeCallbacksInternal", Integer.TYPE, Object.class, Object.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kiw.pe.qvs", "gremmet", "java/lang/Throwable", ProfileManager.VERSION);
            QVsyncWorker.LIZJ = false;
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        C773160UEl c773160UEl = new C773160UEl(new C2284841EOp("drawer"), new C2284251EMi(), LiveFeedContext.appContext().getApplicationContext(), new C805840VcZ());
        Object service = LiveClient.get().getService(FeedTabApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return new NewTabRepository(c773160UEl, new NewTabDataSource((FeedTabApi) service, "drawer"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        C773160UEl c773160UEl = new C773160UEl(new C2284841EOp("inner"), new C2284251EMi(), LiveFeedContext.appContext().getApplicationContext(), new C805840VcZ());
        Object service = LiveClient.get().getService(FeedTabApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return new NewTabRepository(c773160UEl, new NewTabDataSource((FeedTabApi) service, "inner"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        String str;
        Application application = IMCResourceManager.LIZ;
        C1EJV c1ejv = IMCResourceManager.LIZIZ;
        if (c1ejv == null || (str = c1ejv.LJI) == null) {
            str = "https://imc-boe.bytedance.net";
        }
        return (IMCResourceService) RetrofitUtils.createSsRetrofit(str, CollectionsKt__CollectionsJVMKt.listOf(new AkInterceptor()), null, null).create(IMCResourceService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        String str;
        Application application = IMCResourceManager.LIZ;
        C1EJV c1ejv = IMCResourceManager.LIZIZ;
        if (c1ejv == null || (str = c1ejv.LJFF) == null) {
            str = "https://imc.ugsdk.cn";
        }
        return (IMCResourceService) RetrofitUtils.createSsRetrofit(str, CollectionsKt__CollectionsJVMKt.listOf(new AkInterceptor()), null, null).create(IMCResourceService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            NovelChannelTabConfig novelChannelTabConfig = NovelHomepageConfigSettings.LIZIZ;
            NovelChannelTabConfig novelChannelTabConfig2 = (NovelChannelTabConfig) settingsManager.getValueSafely("homepage_novel_channel_config_new", NovelChannelTabConfig.class, novelChannelTabConfig);
            if (novelChannelTabConfig2 == null) {
                NovelHomepageConfigSettings.LIZ.getClass();
                return novelChannelTabConfig;
            }
            return novelChannelTabConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.set.NovelHomepageConfigSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            NovelHomepageConfigSettings.LIZ.getClass();
            return NovelHomepageConfigSettings.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            NovelChannelTabPreloadConfig novelChannelTabPreloadConfig = NovelXTabPreloadSetting.LIZIZ;
            NovelChannelTabPreloadConfig novelChannelTabPreloadConfig2 = (NovelChannelTabPreloadConfig) settingsManager.getValueSafely("homepage_novel_channel_preload_config", NovelChannelTabPreloadConfig.class, novelChannelTabPreloadConfig);
            if (novelChannelTabPreloadConfig2 == null) {
                NovelXTabPreloadSetting.LIZ.getClass();
                return novelChannelTabPreloadConfig;
            }
            return novelChannelTabPreloadConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.set.NovelXTabPreloadSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            NovelXTabPreloadSetting.LIZ.getClass();
            return NovelXTabPreloadSetting.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            NovelXTabVisibleConfig novelXTabVisibleConfig = NovelXTabVisibleSetting.LIZIZ;
            NovelXTabVisibleConfig novelXTabVisibleConfig2 = (NovelXTabVisibleConfig) settingsManager.getValueSafely("homepage_novel_channel_visible_config", NovelXTabVisibleConfig.class, novelXTabVisibleConfig);
            if (novelXTabVisibleConfig2 == null) {
                NovelXTabVisibleSetting.LIZ.getClass();
                return novelXTabVisibleConfig;
            }
            return novelXTabVisibleConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.set.NovelXTabVisibleSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            NovelXTabVisibleSetting.LIZ.getClass();
            return NovelXTabVisibleSetting.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        if (PluginManager.LIZJ == null) {
            MarkdownService.Companion.getClass();
            Application application = MarkdownService.Companion.LIZJ;
            if (application == null) {
                return null;
            }
            PluginManager.LIZJ = new C2299271EsU(new C2297661Ept(application, new C2297671Epu(new C1211020hVh()), true));
        }
        return PluginManager.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        if (PluginManager.LIZ == null) {
            MarkdownService.Companion.getClass();
            Application application = MarkdownService.Companion.LIZJ;
            if (application == null) {
                return null;
            }
            PluginManager.LIZ = new C2299271EsU(new C2297661Ept(application, new C2297671Epu(new C1211020hVh()), false));
        }
        return PluginManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        return CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.1Eb4
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECLynxVideoView(context);
            }
        }, new Behavior() { // from class: X.0O5D
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECLynxLiveView(context);
            }
        }, new Behavior() { // from class: X.1CG9
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECLynxGiftListView(context);
            }
        }, new Behavior() { // from class: X.1Eb5
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECLynxGiftVideoView(context);
            }
        }, new Behavior() { // from class: X.1Eb6
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECLynxTextArea(context);
            }
        }, new Behavior() { // from class: X.0zGa
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECAlphaGradientView(context);
            }
        }, new Behavior() { // from class: X.1EVL
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECLynxDragListView(context);
            }
        }, new Behavior() { // from class: X.0wdE
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECGyroscopeImageViewForLynx(context);
            }
        }, new Behavior() { // from class: X.1Eb3
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new ECLynxFoldView(lynxContext);
            }
        }, new Behavior() { // from class: X.1EaZ
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new ECLynxFoldSlot(lynxContext);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS347S0000000_49 aFLambdaS347S0000000_49) {
        C1EXZ value = new SettingKey<C1EXZ>() { // from class: X.0Zt8
            {
                new C1EXZ();
            }
        }.getValue();
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enable", String.valueOf(value.LIZJ())), TuplesKt.to("down_distance", String.valueOf(value.LIZIZ())), TuplesKt.to("up_distance", String.valueOf(value.LJFF())), TuplesKt.to("fling_velocity", String.valueOf(value.LJ())), TuplesKt.to("fling_distance", String.valueOf(value.LIZLLL())), TuplesKt.to("click_factor", String.valueOf(value.LIZ())));
    }
}
