package kotlin.jvm.internal;

import X.C07HE;
import X.C07HG;
import X.C07HM;
import X.C07HN;
import X.C1181120gjT;
import X.C1230220i0f;
import X.C1231720i35;
import X.C1231730i36;
import X.C1289480jYF;
import X.C1482405kR;
import X.C19843612dj;
import X.C1AAD;
import X.C1C23;
import X.C1C5U;
import X.C1C99;
import X.C1CCF;
import X.C1CCL;
import X.C1F2C;
import X.C1G3Y;
import X.C20150013m3;
import X.C20166313og;
import X.C20187213s3;
import X.C2213691Bdk;
import X.C2213701Bdl;
import X.C2213711Bdm;
import X.C2217181BjN;
import X.C2217191BjO;
import X.C2217291BjY;
import X.C2217381Bjh;
import X.C2217391Bji;
import X.C2217421Bjl;
import X.C2217561Bjz;
import X.C2218071Bko;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.C2218301BlB;
import X.C2218321BlD;
import X.C2218331BlE;
import X.C2218351BlG;
import X.C2221031Bpa;
import X.C2221321Bq3;
import X.C2222001Br9;
import X.C2222011BrA;
import X.C2223141Bsz;
import X.C2227331Bzk;
import X.C2228541C4b;
import X.C2228551C4c;
import X.C2517009mv;
import X.C342801Ep;
import X.C468560IIx;
import X.InterfaceC1616790s4A;
import X.InterfaceC2213351BdC;
import X.InterfaceC2213791Bdu;
import X.InterfaceC2221041Bpb;
import X.InterfaceC549430LZy;
import X.RunnableC2221891Bqy;
import X.RunnableC2221901Bqz;
import X.RunnableC2221911Br0;
import android.app.Activity;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.SystemClock;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.ec.hybrid.xelement.ecomgiftlist.ECLynxGiftListView;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.livesdk.castscreen.pad.controller.LivePadPlayController;
import com.bytedance.android.livesdk.castscreen.pad.vm.PadPlayViewModel;
import com.bytedance.android.livesdk.castscreen.padandpc.vm.PadAndPcPlayViewModel;
import com.bytedance.android.livesdk.castscreen.pc.vm.CommonPlayViewModel;
import com.bytedance.android.livesdk.castscreen.pc.vm.PcPlayViewModel;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcLogger;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcTrace;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.PadAndPcPlayLoader;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.anniex.component.map.BdpLynxMap;
import com.bytedance.bdp.app.miniapp.anniex.component.rtc.BdpLynxRtcRoom;
import com.bytedance.bdp.app.miniapp.anniex.control.BdpAnnieArgusControlUtil;
import com.bytedance.bdp.app.miniapp.anniex.lynxmodule.BdpApiLynxModule;
import com.bytedance.bdp.app.miniapp.reader.Reader;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.CheckFollowAwemeStateApiHandler;
import com.bytedance.bdp.app.miniapp.ttwebview.TTWebPluginHolderMap;
import com.bytedance.bdp.app.minigame.lynx.handler.ResultType;
import com.bytedance.bdp.app.minigame.lynx.handler.UpdateGameContainerFrameApiHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.ugc.aweme.photos.widget.indicator.dotline.DotLineIndicatorViewImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.dispatcher.config.IConfigChangedObservable;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeDialogAtFirst;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeTypeSignalSupport;
import com.ss.android.ugc.aweme.bullet.views.BulletLoadView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ListEventManager;
import com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.pangolin.service.PangolinAdSdkServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity$mobClickModuleSize$1;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity$mobStorageSpacePageShow$1;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobCalculateElapsedTimeMetric$1;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobClickModuleSize$1;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.cast.plugin.dy.source.ISourceController;
import com.ss.cast.source.api.ByteCastSource;
import com.ss.ttvideoengine.Resolution;
import com.tt.miniapp.component.awemeuser.AwemeUserCardController;
import com.tt.miniapp.component.awemeuser.AwemeUserCardEvents;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.guide.RevisitGuideHandlerV2;
import com.tt.miniapp.guide.RevisitGuideUtilV2;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateStat;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.ResolutionPanel;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS931S0100000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C2213691Bdk c2213691Bdk, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2213691Bdk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C2213701Bdl c2213701Bdl, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2213701Bdl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C2217181BjN c2217181BjN, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2217181BjN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C2217191BjO c2217191BjO, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2217191BjO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C2218351BlG c2218351BlG, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2218351BlG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C2221321Bq3 c2221321Bq3, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2221321Bq3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C1CCF c1ccf, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1ccf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C1G3Y c1g3y, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1g3y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(ECLynxGiftListView eCLynxGiftListView, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCLynxGiftListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(PadAndPcPlayViewModel padAndPcPlayViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = padAndPcPlayViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(PcPlayViewModel pcPlayViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = pcPlayViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(AnnieContainerContextService annieContainerContextService, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieContainerContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(Reader reader, int i) {
        super(1);
        this.$t = i;
        this.l0 = reader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = checkFollowAwemeStateApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(TTWebPluginHolderMap.PluginHolder pluginHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = pluginHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(UpdateGameContainerFrameApiHandler updateGameContainerFrameApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = updateGameContainerFrameApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(DuxPicker duxPicker, int i) {
        super(1);
        this.$t = i;
        this.l0 = duxPicker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(AbsTemplateProvider.Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchSynthesisBulletActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(NovelMenuLayout novelMenuLayout, int i) {
        super(1);
        this.$t = i;
        this.l0 = novelMenuLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(NovelTranscodeResult novelTranscodeResult, int i) {
        super(1);
        this.$t = i;
        this.l0 = novelTranscodeResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(ListEventManager listEventManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = listEventManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(PangolinAdSdkServiceImpl pangolinAdSdkServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = pangolinAdSdkServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(DiskDeepCleanActivity diskDeepCleanActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = diskDeepCleanActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(DiskManagerActivity diskManagerActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = diskManagerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(VoiceInputDialog voiceInputDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = voiceInputDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(AwemeUserCardController awemeUserCardController, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeUserCardController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(AwemeUserCardView awemeUserCardView, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeUserCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(RevisitGuideHandlerV2 revisitGuideHandlerV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = revisitGuideHandlerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(IBulletLifecycleListener iBulletLifecycleListener, int i) {
        super(1);
        this.$t = i;
        this.l0 = iBulletLifecycleListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(1);
        this.$t = i;
        this.l0 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(ResolutionPanel resolutionPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = resolutionPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(VideoSpeedControlPanel videoSpeedControlPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoSpeedControlPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS931S0100000_47(List list, List<C2228541C4b> list2) {
        super(1);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS931S0100000_47(Function2 function2, Function2<? super Response, ? super String, Unit> function22) {
        super(1);
        this.$t = function22;
        this.l0 = function2;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C2213711Bdm c2213711Bdm, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2213711Bdm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        byte[] bArr = (byte[]) obj;
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aLambdaS931S0100000_47.l0;
        if (callback != null) {
            callback.onSuccess(bArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aLambdaS931S0100000_47.l0;
        if (callback != null) {
            callback.onFailed("loadTemplate failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C07HN c07hn = (C07HN) obj;
        PadAndPcPlayViewModel padAndPcPlayViewModel = (PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c07hn);
        padAndPcPlayViewModel.dl1(c07hn);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C07HN c07hn = (C07HN) obj;
        PadAndPcPlayViewModel padAndPcPlayViewModel = (PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c07hn);
        padAndPcPlayViewModel.dl1(c07hn);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ReadableArray it = (ReadableArray) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((ECLynxGiftListView) aLambdaS931S0100000_47.l0).transformReadableMap(it);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(PadPlayViewModel padPlayViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = padPlayViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Activity activity = (Activity) obj;
        HashMap<Activity, Set<C1F2C>> map = ((BSTNodeCreatorManager) aLambdaS931S0100000_47.l0).LIZ;
        if (map.get(activity) == null) {
            map.put(activity, new LinkedHashSet());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2222011BrA c2222011BrA = (C2222011BrA) obj;
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).F4();
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c2222011BrA);
        diskManagerActivity.W4(c2222011BrA);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2222011BrA c2222011BrA = (C2222011BrA) obj;
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).F4();
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c2222011BrA);
        diskManagerActivity.W4(c2222011BrA);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2222011BrA c2222011BrA = (C2222011BrA) obj;
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).F4();
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c2222011BrA);
        diskManagerActivity.W4(c2222011BrA);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((VoiceInputDialog) aLambdaS931S0100000_47.l0).retryInErrorState();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((VoiceInputDialog) aLambdaS931S0100000_47.l0).retryInErrorState();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        BdpPool.runOnMain(new ALambdaS157S0110000_47(((Boolean) obj).booleanValue(), (AwemeUserCardView) aLambdaS931S0100000_47.l0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        JSONObject failItem = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(failItem, "failItem");
        ((CTCollectorDelegateStat) aLambdaS931S0100000_47.l0).getFailList().put(failItem);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        JSONObject failItem = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(failItem, "failItem");
        ((CTCollectorDelegateStat) aLambdaS931S0100000_47.l0).getFailList().put(failItem);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        JSONObject failItem = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(failItem, "failItem");
        ((CTCollectorDelegateStat) aLambdaS931S0100000_47.l0).getFailList().put(failItem);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C07HM eventReportNoPrefix = (C07HM) obj;
        Intrinsics.checkNotNullParameter(eventReportNoPrefix, "$this$eventReportNoPrefix");
        ((PadPlayViewModel) aLambdaS931S0100000_47.l0).getClass();
        PadPlayViewModel.el1(eventReportNoPrefix);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C07HM eventReportNoPrefix = (C07HM) obj;
        Intrinsics.checkNotNullParameter(eventReportNoPrefix, "$this$eventReportNoPrefix");
        ((PadPlayViewModel) aLambdaS931S0100000_47.l0).getClass();
        PadPlayViewModel.el1(eventReportNoPrefix);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Boolean bool = (Boolean) obj;
        PropertyOwner<Boolean> propertyOwner = ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).s;
        Intrinsics.checkNotNull(bool);
        propertyOwner.LIZJ(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((Pipeline) obj).LJJI, (Activity) aLambdaS931S0100000_47.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).q.LIZJ(new C07HE(null, (C2517009mv) obj, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).bl1().LIZ(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Optional optional = (Optional) obj;
        Intrinsics.checkNotNull(optional);
        C07HG c07hg = (C07HG) KotlinUtilsKt.LIZJ(optional);
        if (c07hg != null) {
            ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).q.LIZJ(new C07HE(c07hg, null, 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).bl1().LIZ(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ((PcPlayViewModel) aLambdaS931S0100000_47.l0).p.LIZJ(new C2517009mv());
        ToastUtil.centerToast("网络出错");
        SafetyGuard.ensureNotReachHere((Throwable) obj, "PcPlayViewModel pushPcPlay error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String containerId = (String) obj;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        IBulletLifecycleListener iBulletLifecycleListener = (IBulletLifecycleListener) aLambdaS931S0100000_47.l0;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onLoadSuccess(containerId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IBulletLifecycleListener iBulletLifecycleListener = (IBulletLifecycleListener) aLambdaS931S0100000_47.l0;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onLoadFailed(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String str = (String) obj;
        IBulletLifecycleListener iBulletLifecycleListener = (IBulletLifecycleListener) aLambdaS931S0100000_47.l0;
        if (iBulletLifecycleListener != null) {
            if (str == null) {
                str = "";
            }
            iBulletLifecycleListener.onLoadFailed(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        BaseOperateResult operateResult = (BaseOperateResult) obj;
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        ((CheckFollowAwemeStateApiHandler) aLambdaS931S0100000_47.l0).callbackFailure(operateResult.getErrMsg());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ApiCallbackData callback = (ApiCallbackData) obj;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CheckFollowAwemeStateApiHandler) aLambdaS931S0100000_47.l0).callbackData(callback);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String componentName = (String) obj;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        ((TTWebPluginHolderMap.PluginHolder) aLambdaS931S0100000_47.l0).LIZIZ.onError(componentName, -1, "binding time out");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DuxAlertDialog) aLambdaS931S0100000_47.l0).setTitleText(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!((C2213701Bdl) aLambdaS931S0100000_47.l0).LJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        return Byte.valueOf(((C2221321Bq3) aLambdaS931S0100000_47.l0).LJI(((Number) obj).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DotLineIndicatorViewImpl.SizeType realIndexToAttr = (DotLineIndicatorViewImpl.SizeType) obj;
        Intrinsics.checkNotNullParameter(realIndexToAttr, "$this$realIndexToAttr");
        return Integer.valueOf(((DotLineIndicatorViewImpl) aLambdaS931S0100000_47.l0).LJIILLIIL(realIndexToAttr));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DotLineIndicatorViewImpl.SizeType realIndexToAttr = (DotLineIndicatorViewImpl.SizeType) obj;
        Intrinsics.checkNotNullParameter(realIndexToAttr, "$this$realIndexToAttr");
        return Integer.valueOf(((DotLineIndicatorViewImpl) aLambdaS931S0100000_47.l0).LJIIZILJ(realIndexToAttr));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DotLineIndicatorViewImpl.SizeType realIndexToAttr = (DotLineIndicatorViewImpl.SizeType) obj;
        Intrinsics.checkNotNullParameter(realIndexToAttr, "$this$realIndexToAttr");
        return Integer.valueOf(((DotLineIndicatorViewImpl) aLambdaS931S0100000_47.l0).LJIJ(realIndexToAttr));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DotLineIndicatorViewImpl.SizeType realIndexToAttr = (DotLineIndicatorViewImpl.SizeType) obj;
        Intrinsics.checkNotNullParameter(realIndexToAttr, "$this$realIndexToAttr");
        return Integer.valueOf(((DotLineIndicatorViewImpl) aLambdaS931S0100000_47.l0).LJIJI(realIndexToAttr));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        CpUploadService.UploadResult it = (CpUploadService.UploadResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1C5U) aLambdaS931S0100000_47.l0).LIZIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        CpUploadService.UploadState it = (CpUploadService.UploadState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1C5U) aLambdaS931S0100000_47.l0).LIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!((C2213711Bdm) aLambdaS931S0100000_47.l0).LJII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2217561Bjz novelJS = (C2217561Bjz) obj;
        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
        novelJS.LIZIZ(((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).c.LIZ.isNovel());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((Function2) aLambdaS931S0100000_47.l0).invoke(response, C2218071Bko.LJFF(response));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((Function2) aLambdaS931S0100000_47.l0).invoke(response, C2218071Bko.LJFF(response));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((Function2) aLambdaS931S0100000_47.l0).invoke(response, C2218071Bko.LJFF(response));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2217561Bjz novelJS = (C2217561Bjz) obj;
        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
        novelJS.LIZIZ(((C2218351BlG) aLambdaS931S0100000_47.l0).LIZ.isNovel());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ((PangolinAdSdkServiceImpl) aLambdaS931S0100000_47.l0).getClass();
        TTAdSdk.updateAdConfig(PangolinAdSdkServiceImpl.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!((C2213691Bdk) aLambdaS931S0100000_47.l0).LJIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ((PangolinAdSdkServiceImpl) aLambdaS931S0100000_47.l0).getClass();
        TTAdSdk.updateAdConfig(PangolinAdSdkServiceImpl.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!((C2213691Bdk) aLambdaS931S0100000_47.l0).LJIIJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2222001Br9 c2222001Br9 = (C2222001Br9) obj;
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).hideLoading();
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c2222001Br9);
        diskDeepCleanActivity.L4(c2222001Br9);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2222001Br9 c2222001Br9 = (C2222001Br9) obj;
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).hideLoading();
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c2222001Br9);
        diskDeepCleanActivity.L4(c2222001Br9);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2222001Br9 c2222001Br9 = (C2222001Br9) obj;
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).hideLoading();
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c2222001Br9);
        diskDeepCleanActivity.L4(c2222001Br9);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(PadAndPcPlayLoader padAndPcPlayLoader, int i) {
        super(1);
        this.$t = i;
        this.l0 = padAndPcPlayLoader;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Activity activity = (Activity) obj;
        BSTNodeCreatorManager bSTNodeCreatorManager = (BSTNodeCreatorManager) aLambdaS931S0100000_47.l0;
        Set<C1F2C> set = bSTNodeCreatorManager.LIZ.get(activity);
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                ((C1F2C) it.next()).LIZ = false;
            }
        }
        bSTNodeCreatorManager.LIZ.remove(activity);
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        LiveEvent liveEvent = (LiveEvent) obj;
        if (liveEvent == null) {
            ALogger.i("LiveProGameByteSinkManager", "receive LiveEvent event is null");
        } else {
            if (liveEvent.getAction() == 30 || liveEvent.getAction() == 75) {
                ALogger.i("LiveProGameByteSinkManager", "receive LiveEvent event is pause");
                ((ByteCastSinkWrapper) aLambdaS931S0100000_47.l0).LJIIZILJ = true;
            }
            if (liveEvent.getAction() == 31) {
                ALogger.i("LiveProGameByteSinkManager", "receive LiveEvent event is resume");
                ((ByteCastSinkWrapper) aLambdaS931S0100000_47.l0).LJIIZILJ = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
        diskManagerActivity.X3(BuiltinFetcher.BUILTIN_DIR);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).t4().setText("0KB");
        DiskManagerActivity diskManagerActivity2 = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        diskManagerActivity2.a4(diskManagerActivity2.r4(), false);
        DiskManagerActivity diskManagerActivity3 = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        diskManagerActivity3.a4(diskManagerActivity3.v4(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DiskManagerActivity.x2.registerStorage();
        if (C20150013m3.LIZ.compareAndSet(false, true)) {
            C1289480jYF.LJ(new C20150013m3());
        }
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        diskManagerActivity.u2 = 40;
        return diskManagerActivity.L4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2222011BrA c2222011BrA = (C2222011BrA) obj;
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).F4();
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c2222011BrA);
        diskManagerActivity.W4(c2222011BrA);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).N4(c2222011BrA);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ALog.e("disk-manager", th.getMessage(), th);
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        DuxToast.showText(diskManagerActivity, diskManagerActivity.getString(R.string.__res_0x7f11540b));
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).F4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).getClass();
        DiskManagerActivity.P4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).W4(C2222011BrA.LIZ);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ALog.e("disk-manager", th.getMessage(), th);
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        DuxToast.showText(diskManagerActivity, diskManagerActivity.getString(R.string.__res_0x7f11540b));
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).F4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).getClass();
        DiskManagerActivity.P4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).W4(C2222011BrA.LIZ);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ALog.e("disk-manager", th.getMessage(), th);
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        DuxToast.showText(diskManagerActivity, diskManagerActivity.getString(R.string.__res_0x7f11540b));
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).F4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).getClass();
        DiskManagerActivity.P4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).W4(C2222011BrA.LIZ);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ALog.e("disk-manager", th.getMessage(), th);
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        DuxToast.showText(diskManagerActivity, diskManagerActivity.getString(R.string.__res_0x7f11540b));
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).F4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).getClass();
        DiskManagerActivity.P4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).W4(C2222011BrA.LIZ);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        AwemeUserInfoModel it = (AwemeUserInfoModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFollowState hasFollowed = ");
        sb.append(it.getHasFollowed());
        BdpLogger.i("AwemeUserCardController", StringBuilderCache.release(sb));
        ((AwemeUserCardController) aLambdaS931S0100000_47.l0).followState = it.getHasFollowed();
        ((AwemeUserCardController) aLambdaS931S0100000_47.l0).awemeUserCardView.setUpUserData(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAwemeSideMenuCaption:result=");
        sb.append(zBooleanValue);
        BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            RevisitGuideUtilV2.INSTANCE.saveShowSideBarCaptionLastTime(((RevisitGuideHandlerV2) aLambdaS931S0100000_47.l0).getSpV2());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof Resolution) {
            ResolutionPanel.OnResolutionSelectListener onResolutionSelectListener = ((ResolutionPanel) aLambdaS931S0100000_47.l0).getOnResolutionSelectListener();
            if (onResolutionSelectListener != null) {
                onResolutionSelectListener.onResolutionSelect((Resolution) it);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show, invalid value: ");
            sb.append(it);
            BdpLogger.e("ResolutionPanel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Resolution resolution = (Resolution) obj;
        if (resolution != null) {
            ResolutionPanel.OnResolutionSelectListener onResolutionSelectListener = ((ResolutionPanel) aLambdaS931S0100000_47.l0).getOnResolutionSelectListener();
            if (onResolutionSelectListener != null) {
                onResolutionSelectListener.onResolutionSelect(resolution);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDialog, invalid value: ");
            sb.append(resolution);
            BdpLogger.e("ResolutionPanel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Object second;
        LivePadPcTrace.AlogParamsBuilder alog = (LivePadPcTrace.AlogParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(alog, "$this$alog");
        alog.LIZLLL("PadAndPcPlayLoader");
        alog.LIZIZ("pad/pc合并入口展示失败，roomAuth未开启");
        Pair pair = TuplesKt.to("roomId", Long.valueOf(DataCenterExtensionsKt.room(((PadAndPcPlayLoader) aLambdaS931S0100000_47.l0).a.LIZ).getId()));
        if (pair != null && (second = pair.getSecond()) != null) {
            alog.LIZ(second, (String) pair.getFirst());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Object second;
        LivePadPcTrace.AlogParamsBuilder alog = (LivePadPcTrace.AlogParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(alog, "$this$alog");
        alog.LIZLLL("PadAndPcPlayLoader");
        alog.LIZIZ("pad/pc合并入口展示失败，roomAuth未开启");
        Pair pair = TuplesKt.to("roomId", Long.valueOf(DataCenterExtensionsKt.room(((PadAndPcPlayLoader) aLambdaS931S0100000_47.l0).a.LIZ).getId()));
        if (pair != null && (second = pair.getSecond()) != null) {
            alog.LIZ(second, (String) pair.getFirst());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Object second;
        LivePadPcTrace.AlogParamsBuilder alog = (LivePadPcTrace.AlogParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(alog, "$this$alog");
        alog.LIZLLL("PadAndPcPlayLoader");
        alog.LIZIZ("pad/pc合并入口展示失败，roomAuth未开启");
        Pair pair = TuplesKt.to("roomId", Long.valueOf(DataCenterExtensionsKt.room(((PadAndPcPlayLoader) aLambdaS931S0100000_47.l0).a.LIZ).getId()));
        if (pair != null && (second = pair.getSecond()) != null) {
            alog.LIZ(second, (String) pair.getFirst());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Object second;
        LivePadPcTrace.AlogParamsBuilder alog = (LivePadPcTrace.AlogParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(alog, "$this$alog");
        alog.LIZLLL("PadAndPcPlayLoader");
        alog.LIZIZ("pad/pc合并入口展示失败，roomAuth未开启");
        Pair pair = TuplesKt.to("roomId", Long.valueOf(DataCenterExtensionsKt.room(((PadAndPcPlayLoader) aLambdaS931S0100000_47.l0).a.LIZ).getId()));
        if (pair != null && (second = pair.getSecond()) != null) {
            alog.LIZ(second, (String) pair.getFirst());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            ECLogService.INSTANCE.tag(((C1G3Y) aLambdaS931S0100000_47.l0).LIZ).i(C1G3Y.LIZJ((C1G3Y) aLambdaS931S0100000_47.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) throws SQLException {
        SQLiteDatabase db = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(db, "db");
        SQLiteStatement sQLiteStatementCompileStatement = db.compileStatement("delete from cookies where domain=? and name=? and path=?");
        for (C2228541C4b c2228541C4b : (List) aLambdaS931S0100000_47.l0) {
            sQLiteStatementCompileStatement.bindString(1, c2228541C4b.LIZJ);
            sQLiteStatementCompileStatement.bindString(2, c2228541C4b.LIZ);
            sQLiteStatementCompileStatement.bindString(3, c2228541C4b.LJFF);
            sQLiteStatementCompileStatement.executeUpdateDelete();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) throws SQLException {
        SQLiteDatabase db = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(db, "db");
        SQLiteStatement sQLiteStatementCompileStatement = db.compileStatement("update cookies set last_access_utc=? where domain=? and name=? and path=?");
        for (C2228541C4b c2228541C4b : (List) aLambdaS931S0100000_47.l0) {
            sQLiteStatementCompileStatement.bindLong(1, c2228541C4b.LJIIJJI);
            sQLiteStatementCompileStatement.bindString(2, c2228541C4b.LIZJ);
            sQLiteStatementCompileStatement.bindString(3, c2228541C4b.LIZ);
            sQLiteStatementCompileStatement.bindString(4, c2228541C4b.LJFF);
            sQLiteStatementCompileStatement.executeInsert();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        AwemeUserInfoModel it = (AwemeUserInfoModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler = (CheckFollowAwemeStateApiHandler) aLambdaS931S0100000_47.l0;
        C2227331Bzk c2227331Bzk = new C2227331Bzk();
        c2227331Bzk.LIZ.put("hasFollowed", Boolean.valueOf(it.getHasFollowed()));
        checkFollowAwemeStateApiHandler.callbackOk(c2227331Bzk.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String errMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (Intrinsics.areEqual(errMsg, "Network is out of reach")) {
            CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler = (CheckFollowAwemeStateApiHandler) aLambdaS931S0100000_47.l0;
            checkFollowAwemeStateApiHandler.callbackData(ApiCallbackData.Builder.createFail(checkFollowAwemeStateApiHandler.getApiName(), "Network is out of reach", 21103, 3, "U").build());
        } else {
            ((CheckFollowAwemeStateApiHandler) aLambdaS931S0100000_47.l0).callbackFailure(errMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        JSONObject errorInfo = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        C1CCL c1ccl = ((C1CCF) aLambdaS931S0100000_47.l0).LJIIIIZZ;
        if (c1ccl != null) {
            c1ccl.onError(errorInfo.optInt("code"), errorInfo.optString("info"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) throws SQLException {
        SQLiteDatabase db = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(db, "db");
        SQLiteStatement sQLiteStatementCompileStatement = db.compileStatement("delete from cookies where domain=? and name=? and path=?");
        for (C2228551C4c c2228551C4c : (List) aLambdaS931S0100000_47.l0) {
            sQLiteStatementCompileStatement.bindString(1, c2228551C4c.LIZJ);
            sQLiteStatementCompileStatement.bindString(2, c2228551C4c.LIZ);
            sQLiteStatementCompileStatement.bindString(3, c2228551C4c.LJFF);
            sQLiteStatementCompileStatement.executeUpdateDelete();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) throws SQLException {
        SQLiteDatabase db = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(db, "db");
        SQLiteStatement sQLiteStatementCompileStatement = db.compileStatement("update cookies set last_access_utc=? where domain=? and name=? and path=?");
        for (C2228551C4c c2228551C4c : (List) aLambdaS931S0100000_47.l0) {
            sQLiteStatementCompileStatement.bindLong(1, c2228551C4c.LJIIJJI);
            sQLiteStatementCompileStatement.bindString(2, c2228551C4c.LIZJ);
            sQLiteStatementCompileStatement.bindString(3, c2228551C4c.LIZ);
            sQLiteStatementCompileStatement.bindString(4, c2228551C4c.LJFF);
            sQLiteStatementCompileStatement.executeInsert();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        IReaderConfig readerConfig;
        Integer num = (Integer) obj;
        SearchNovelHelper searchNovelHelperO4 = ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).o4();
        if (searchNovelHelperO4 != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (searchNovelHelperO4.LJIJJ) {
                C2217291BjY.LIZJ().storeInt("page_turn_mode", iIntValue);
                ReaderClient readerClient = searchNovelHelperO4.LIZ;
                if (readerClient != null && (readerConfig = readerClient.getReaderConfig()) != null) {
                    readerConfig.setPageTurnMode(iIntValue);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2217561Bjz novelJS = (C2217561Bjz) obj;
        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
        C2217191BjO c2217191BjO = (C2217191BjO) aLambdaS931S0100000_47.l0;
        WebView webView = novelJS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.douyinNovelPrevContent=");
        sb.append(c2217191BjO);
        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
        Lazy lazy = TranscodeLog.LIZ;
        if (TranscodeLog.LIZ()) {
            C2218071Bko.LIZ(novelJS.LIZ, "console.log('previousContent:');console.log(window.douyinNovelPrevContent)");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2217561Bjz novelJS = (C2217561Bjz) obj;
        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
        C2217191BjO c2217191BjO = (C2217191BjO) aLambdaS931S0100000_47.l0;
        WebView webView = novelJS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.douyinNovelNextContent=");
        sb.append(c2217191BjO);
        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
        Lazy lazy = TranscodeLog.LIZ;
        if (TranscodeLog.LIZ()) {
            C2218071Bko.LIZ(novelJS.LIZ, "console.log('nextContent:');console.log(window.douyinNovelNextContent)");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        boolean z;
        C2217181BjN it = (C2217181BjN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL && (!Intrinsics.areEqual(it.LIZ(), ((C2217181BjN) aLambdaS931S0100000_47.l0).LIZ()) || !Intrinsics.areEqual(it.LIZIZ(), ((C2217181BjN) aLambdaS931S0100000_47.l0).LIZIZ()))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2217561Bjz novelJS = (C2217561Bjz) obj;
        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
        WebView webView = novelJS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.webviewType=");
        sb.append(ProfileManager.VERSION);
        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
        C2218071Bko.LIZ(novelJS.LIZ, "window.__aweme_novel_send_enable__=1");
        if (TranscodeTypeSignalSupport.LIZ()) {
            novelJS.LIZIZ(((C2218351BlG) aLambdaS931S0100000_47.l0).LIZ.isNovel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C1230220i0f it = (C1230220i0f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ListEventManager listEventManager = (ListEventManager) aLambdaS931S0100000_47.l0;
        listEventManager.c.sendCustomEvent(listEventManager.LLJJIJIL("itemclick", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "card"), TuplesKt.to("index", Integer.valueOf(it.LIZ)))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C1231730i36 it = (C1231730i36) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ListEventManager listEventManager = (ListEventManager) aLambdaS931S0100000_47.l0;
        listEventManager.c.sendCustomEvent(listEventManager.LLJJIJIL("onrenderend", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_id", String.valueOf(it.LIZ)))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity.X3(diskDeepCleanActivity.e);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).l4().setText("0KB");
        DiskDeepCleanActivity diskDeepCleanActivity2 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity2.a4((DuxButton) diskDeepCleanActivity2.u.getValue(), false);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).F4();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity.X3(diskDeepCleanActivity.f);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).q4().setText("0KB");
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        C20166313og.LIZIZ(false);
        DiskDeepCleanActivity diskDeepCleanActivity2 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity2.a4(diskDeepCleanActivity2.o4(), false);
        DiskDeepCleanActivity diskDeepCleanActivity3 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity3.a4(diskDeepCleanActivity3.r4(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity.X3(diskDeepCleanActivity.f);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).q4().setText("0KB");
        DiskDeepCleanActivity diskDeepCleanActivity2 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity2.a4(diskDeepCleanActivity2.o4(), false);
        DiskDeepCleanActivity diskDeepCleanActivity3 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity3.a4(diskDeepCleanActivity3.r4(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2222001Br9 c2222001Br9 = (C2222001Br9) obj;
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).hideLoading();
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        Intrinsics.checkNotNull(c2222001Br9);
        diskDeepCleanActivity.L4(c2222001Br9);
        DiskDeepCleanActivity diskDeepCleanActivity2 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity2.getClass();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DiskDeepCleanActivity$mobStorageSpacePageShow$1(diskDeepCleanActivity2, c2222001Br9, null), 2, null);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
        diskManagerActivity.X3(BuiltinFetcher.BUILTIN_DIR);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).t4().setText("0KB");
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        C20166313og.LIZIZ(false);
        DiskManagerActivity diskManagerActivity2 = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        diskManagerActivity2.a4(diskManagerActivity2.r4(), false);
        DiskManagerActivity diskManagerActivity3 = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        diskManagerActivity3.a4(diskManagerActivity3.v4(), false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(DotLineIndicatorViewImpl dotLineIndicatorViewImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = dotLineIndicatorViewImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        double dB4;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        diskManagerActivity.P0 = true;
        if (diskManagerActivity.V0) {
            dB4 = 0.0d;
        } else {
            dB4 = diskManagerActivity.B4("OFFLINE");
        }
        C2222011BrA c2222011BrA = C2222011BrA.LIZ;
        c2222011BrA.getClass();
        double d = C2222011BrA.LJI - dB4;
        if (d >= 0.0d && C2222011BrA.LIZJ >= d) {
            C2222011BrA.LJI = dB4;
            long j = 1024;
            C2221031Bpa.LIZIZ().storeLong("scan_offline_size", ((long) C2222011BrA.LJI) * j * j);
            return c2222011BrA;
        }
        return ((DiskManagerActivity) aLambdaS931S0100000_47.l0).L4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        BaseOperateResult it = (BaseOperateResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFollowState failed, ");
        sb.append(it.getErrMsg());
        BdpLogger.e("AwemeUserCardController", StringBuilderCache.release(sb));
        AwemeUserCardView.CardEventSubscriber eventSubscriber = ((AwemeUserCardController) aLambdaS931S0100000_47.l0).awemeUserCardView.getEventSubscriber();
        String str = String.format("cannot get aweme account data，%s", Arrays.copyOf(new Object[]{it.getErrMsg()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        eventSubscriber.onEvent(new AwemeUserCardEvents.OnErrorEvent(15, str, "F"));
        ((AwemeUserCardController) aLambdaS931S0100000_47.l0).awemeUserCardView.onFetchDataFailed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof Float) {
            ((VideoSpeedControlPanel) aLambdaS931S0100000_47.l0).setSpeed(((Number) it).floatValue());
            VideoSpeedControlPanel.OnSpeedSelectListener onSpeedSelectListener = ((VideoSpeedControlPanel) aLambdaS931S0100000_47.l0).getOnSpeedSelectListener();
            if (onSpeedSelectListener != null) {
                onSpeedSelectListener.onSpeedSelect(((VideoSpeedControlPanel) aLambdaS931S0100000_47.l0).getSpeed());
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show, invalid value: ");
            sb.append(it);
            BdpLogger.e("VideoSpeedControlPanel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof Float) {
            ((VideoSpeedControlPanel) aLambdaS931S0100000_47.l0).setSpeed(((Number) it).floatValue());
            VideoSpeedControlPanel.OnSpeedSelectListener onSpeedSelectListener = ((VideoSpeedControlPanel) aLambdaS931S0100000_47.l0).getOnSpeedSelectListener();
            if (onSpeedSelectListener != null) {
                onSpeedSelectListener.onSpeedSelect(((VideoSpeedControlPanel) aLambdaS931S0100000_47.l0).getSpeed());
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDialog, invalid value: ");
            sb.append(it);
            BdpLogger.e("VideoSpeedControlPanel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        LivePadPcTrace.AlogParamsBuilder alogParamsBuilder = new LivePadPcTrace.AlogParamsBuilder();
        alogParamsBuilder.LIZLLL("PadPlayViewModel");
        alogParamsBuilder.LIZIZ("pad设备扫描超时");
        alogParamsBuilder.LIZJ();
        PadPlayViewModel padPlayViewModel = (PadPlayViewModel) aLambdaS931S0100000_47.l0;
        padPlayViewModel.getClass();
        InterfaceC2213351BdC.LIZ.getClass();
        LivePadPlayController livePadPlayController = LivePadPlayController.LIZIZ;
        padPlayViewModel.Zk1(false);
        padPlayViewModel.fl1();
        ByteCastSource byteCastSource = (ByteCastSource) LivePadPlayController.LIZJ.getValue();
        if (byteCastSource != null) {
            byteCastSource.stopBrowse();
        }
        PadPlayViewModel padPlayViewModel2 = (PadPlayViewModel) aLambdaS931S0100000_47.l0;
        ((InterfaceC1616790s4A) padPlayViewModel2.i.LIZ(padPlayViewModel2, CommonPlayViewModel.l[2])).LIZ(Unit.INSTANCE);
        ((PadPlayViewModel) aLambdaS931S0100000_47.l0).f6237m.LIZJ(CollectionsKt__CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C07HM eventReport = (C07HM) obj;
        Intrinsics.checkNotNullParameter(eventReport, "$this$eventReport");
        eventReport.LIZJ();
        eventReport.LIZ(Integer.valueOf(((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).o.c.size()), "device_num");
        eventReport.LIZ(Integer.valueOf(((List) ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).f6239m.o.c).size()), "device_num_pc");
        eventReport.LIZ(Integer.valueOf(((List) ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).n.n.c).size()), "device_num_pad");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        LynxViewBuilder $receiver = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
        $receiver.registerModule("BdpApiLynxModule", BdpApiLynxModule.class, new C1C23(((AnnieContainerContextService) aLambdaS931S0100000_47.l0).getAppContext(), "annie"));
        List<Behavior> behaviors = LynxEnv.inst().getBehaviors();
        Intrinsics.checkNotNullExpressionValue(behaviors, "inst().behaviors");
        final BdpAppContext appContext = ((AnnieContainerContextService) aLambdaS931S0100000_47.l0).getAppContext();
        final AnnieContainerContextService annieContainerContextService = (AnnieContainerContextService) aLambdaS931S0100000_47.l0;
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends C1C99>) behaviors, new C1C99(appContext) { // from class: X.1C9B
            @Override // X.C1C99
            public final LynxUI<?> LIZ(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new BdpLynxMap(context, annieContainerContextService.getAppContext());
            }
        });
        final BdpAppContext appContext2 = ((AnnieContainerContextService) aLambdaS931S0100000_47.l0).getAppContext();
        final AnnieContainerContextService annieContainerContextService2 = (AnnieContainerContextService) aLambdaS931S0100000_47.l0;
        List listPlus2 = CollectionsKt___CollectionsKt.plus((Collection<? extends C1C99>) listPlus, new C1C99(appContext2) { // from class: X.1C9D
            @Override // X.C1C99
            public final LynxUI<?> LIZ(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new BdpLynxRtcRoom(context, annieContainerContextService2.getAppContext());
            }
        });
        Lazy lazy = BdpAnnieArgusControlUtil.LIZ;
        $receiver.setCustomBehaviorRegistry(new BehaviorRegistry((List<Behavior>) BdpAnnieArgusControlUtil.LIZ(((AnnieContainerContextService) aLambdaS931S0100000_47.l0).getAppContext().getAppInfo().getAppId(), listPlus2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2213701Bdl c2213701Bdl = (C2213701Bdl) aLambdaS931S0100000_47.l0;
        c2213701Bdl.LJIIJ++;
        if (!c2213701Bdl.LJIJ) {
            InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = c2213701Bdl.LIZIZ();
            if (interfaceC2213791BduLIZIZ != null) {
                interfaceC2213791BduLIZIZ.LJ("error_different_network_browse");
            }
            if (((C2213701Bdl) aLambdaS931S0100000_47.l0).LJIIJ == 1) {
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - ((C2213701Bdl) aLambdaS931S0100000_47.l0).LJIIIZ);
                ((C2213701Bdl) aLambdaS931S0100000_47.l0).getClass();
                C2213701Bdl.LIZLLL("browse", "browse_ondisconnect", "passive_disconnect_different_wifi_optimize", strValueOf);
            }
            ISourceController iSourceController = ((C2213701Bdl) aLambdaS931S0100000_47.l0).LIZIZ;
            if (iSourceController != null) {
                iSourceController.startBrowse();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2223141Bsz c2223141Bsz = (C2223141Bsz) obj;
        if (c2223141Bsz != null) {
            float width = ((Reader) aLambdaS931S0100000_47.l0).getWidth();
            float height = ((Reader) aLambdaS931S0100000_47.l0).getHeight();
            NativeComponentService.RenderType renderType = ((Reader) aLambdaS931S0100000_47.l0).getRenderType();
            if (renderType == null) {
                renderType = c2223141Bsz.LJJIJIL;
            }
            return C2223141Bsz.LIZ(c2223141Bsz, width, height, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, 0.0f, null, null, 0.0f, null, 0.0f, 0.0f, null, null, 0.0f, renderType, false, -4, 55);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        ResultType result = (ResultType) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        int i = C1AAD.LIZ[result.ordinal()];
        if (i != 1) {
            if (i == 2) {
                UpdateGameContainerFrameApiHandler updateGameContainerFrameApiHandler = (UpdateGameContainerFrameApiHandler) aLambdaS931S0100000_47.l0;
                updateGameContainerFrameApiHandler.callbackData(ApiCallbackData.Builder.createFail(updateGameContainerFrameApiHandler.getApiName(), "bullet view is not showing", 21102, 3, "D").build());
            }
        } else {
            UpdateGameContainerFrameApiHandler updateGameContainerFrameApiHandler2 = (UpdateGameContainerFrameApiHandler) aLambdaS931S0100000_47.l0;
            updateGameContainerFrameApiHandler2.callbackData(ApiCallbackData.Builder.createFail(updateGameContainerFrameApiHandler2.getApiName(), "cannot find containerId", 21101, 2, "D").build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        PageType type = (PageType) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZLLL = ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).d.LIZLLL();
        if (type.getNotUnknown() && strLIZLLL != null) {
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            String pageType = type.getStr();
            c2218291BlA.getClass();
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            String strLJFF = C2218291BlA.LJFF(strLIZLLL);
            C2218331BlE c2218331BlE = (C2218331BlE) C2218291BlA.LJ(0).get(strLJFF);
            if (c2218331BlE != null) {
                c2218331BlE.LIZ = pageType;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setPageType: url ");
                sb.append(strLJFF);
                sb.append(" not found! Stacktrace: ");
                sb.append(Log.getStackTraceString(new Throwable()));
                C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C2218281Bl9 c2218281Bl9 = ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).d;
            if (c2218281Bl9.LJIJJ) {
                c2218281Bl9.LJIJJ = false;
                if (!NovelTranscodeDialogAtFirst.LIZ()) {
                    TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
                    SearchSynthesisBulletActivity context = (SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0;
                    transcodeDialog.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    DuxToast.showText(context, "已开启阅读模式");
                }
            }
        } else {
            TranscodeDialog transcodeDialog2 = TranscodeDialog.LIZ;
            SearchSynthesisBulletActivity context2 = (SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0;
            transcodeDialog2.getClass();
            Intrinsics.checkNotNullParameter(context2, "context");
            DuxToast.showText(context2, "当前页面不支持阅读模式");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2217561Bjz novelJS = (C2217561Bjz) obj;
        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
        String strLIZJ = ((NovelTranscodeResult) aLambdaS931S0100000_47.l0).LIZJ();
        novelJS.getClass();
        C2218321BlD.LIZ("TranscodeJS.kt NovelJS updateData: real updateData", null);
        WebView webView = novelJS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestAnimationFrame(function() {window.__sj_receive_update_data(");
        sb.append(strLIZJ);
        sb.append(")})");
        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
        Lazy lazy = TranscodeLog.LIZ;
        if (TranscodeLog.LIZ()) {
            WebView webView2 = novelJS.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestAnimationFrame(function() {console.log('updateData:');console.log(");
            sb2.append(strLIZJ);
            sb2.append(")})");
            C2218071Bko.LIZ(webView2, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String strLIZJ;
        String strLIZ;
        C2217391Bji c2217391Bji;
        int iIntValue;
        C2217181BjN c2217181BjN = (C2217181BjN) obj;
        if (c2217181BjN != null && (strLIZ = c2217181BjN.LIZ()) != null && (c2217391Bji = ((NovelMenuLayout) aLambdaS931S0100000_47.l0).B) != null) {
            Integer numLIZIZ = c2217181BjN.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = -1;
            }
            c2217391Bji.LLLLIL(iIntValue, strLIZ);
        }
        DrawerLayout drawerLayout = ((NovelMenuLayout) aLambdaS931S0100000_47.l0).f8782m;
        if (drawerLayout != null) {
            drawerLayout.closeDrawer(8388611);
        }
        InterfaceC549430LZy interfaceC549430LZy = ((NovelMenuLayout) aLambdaS931S0100000_47.l0).F;
        if (interfaceC549430LZy != null) {
            if (c2217181BjN != null) {
                strLIZJ = c2217181BjN.LIZJ();
            } else {
                strLIZJ = null;
            }
            interfaceC549430LZy.LIZIZ(strLIZJ);
        }
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = ((NovelMenuLayout) aLambdaS931S0100000_47.l0).I;
        c2218291BlA.getClass();
        C2218291BlA.LJIJJLI(iSchemaData, "novel_catalog", "chapter");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        C2213691Bdk c2213691Bdk = (C2213691Bdk) aLambdaS931S0100000_47.l0;
        if (!c2213691Bdk.LJJIIJ) {
            InterfaceC2213791Bdu interfaceC2213791BduLIZJ = c2213691Bdk.LIZJ();
            if (interfaceC2213791BduLIZJ != null) {
                interfaceC2213791BduLIZJ.LJ("error_different_network_browse");
            }
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - ((C2213691Bdk) aLambdaS931S0100000_47.l0).LJIJ);
            ((C2213691Bdk) aLambdaS931S0100000_47.l0).getClass();
            C2213691Bdk.LJII("browse", "browse_ondisconnect", "passive_disconnect_different_wifi_optimize", strValueOf);
            ISourceController iSourceController = ((C2213691Bdk) aLambdaS931S0100000_47.l0).LIZIZ;
            if (iSourceController != null) {
                iSourceController.startBrowse();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity.X3(diskDeepCleanActivity.e);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).l4().setText("0KB");
        DiskDeepCleanActivity diskDeepCleanActivity2 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity2.a4((DuxButton) diskDeepCleanActivity2.u.getValue(), false);
        IFileCacheManagerService iFileCacheManagerService = ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).L1;
        if (iFileCacheManagerService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileService");
            iFileCacheManagerService = null;
        }
        iFileCacheManagerService.LJFF(System.currentTimeMillis());
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).F4();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IFileCacheManagerService iFileCacheManagerService = ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).L1;
        IFileCacheManagerService iFileCacheManagerService2 = null;
        if (iFileCacheManagerService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileService");
            iFileCacheManagerService = null;
        }
        iFileCacheManagerService.registerStorage();
        IFileCacheManagerService iFileCacheManagerService3 = ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).L1;
        if (iFileCacheManagerService3 != null) {
            iFileCacheManagerService2 = iFileCacheManagerService3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("fileService");
        }
        iFileCacheManagerService2.LIZIZ();
        if (C20150013m3.LIZ.compareAndSet(false, true)) {
            C1289480jYF.LJ(new C20150013m3());
        }
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity.V1 = 40;
        return diskDeepCleanActivity.E4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ALog.e(((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).b, th.getMessage(), th);
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        DuxToast.showText(diskDeepCleanActivity, diskDeepCleanActivity.getString(R.string.__res_0x7f11540b));
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).hideLoading();
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).getClass();
        DiskDeepCleanActivity.H4();
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).L4(C2222001Br9.LIZ);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ALog.e(((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).b, th.getMessage(), th);
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        DuxToast.showText(diskDeepCleanActivity, diskDeepCleanActivity.getString(R.string.__res_0x7f11540b));
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).hideLoading();
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).getClass();
        DiskDeepCleanActivity.H4();
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).L4(C2222001Br9.LIZ);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ALog.e(((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).b, th.getMessage(), th);
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        DuxToast.showText(diskDeepCleanActivity, diskDeepCleanActivity.getString(R.string.__res_0x7f11540b));
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).hideLoading();
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).getClass();
        DiskDeepCleanActivity.H4();
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).L4(C2222001Br9.LIZ);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        double dV4;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        diskDeepCleanActivity.V0 = true;
        if (diskDeepCleanActivity.g1) {
            dV4 = 0.0d;
        } else {
            dV4 = diskDeepCleanActivity.v4(diskDeepCleanActivity.j);
        }
        C2222001Br9 c2222001Br9 = C2222001Br9.LIZ;
        c2222001Br9.getClass();
        c2222001Br9.getClass();
        double d = C2222001Br9.LJII - dV4;
        if (d >= 0.0d) {
            c2222001Br9.getClass();
            if (C2222001Br9.LIZJ >= d) {
                c2222001Br9.getClass();
                C2222001Br9.LJII = dV4;
                return c2222001Br9;
            }
        }
        return ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).E4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ALog.e(((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).b, th.getMessage(), th);
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        DuxToast.showText(diskDeepCleanActivity, diskDeepCleanActivity.getString(R.string.__res_0x7f11540b));
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).hideLoading();
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).getClass();
        DiskDeepCleanActivity.H4();
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).L4(C2222001Br9.LIZ);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(C1C5U c1c5u, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1c5u;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = true;
        Pair<Integer, Long> draftCountAndStorageSize = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().getDraftCountAndStorageSize();
        C2222011BrA c2222011BrA = C2222011BrA.LIZ;
        c2222011BrA.getClass();
        draftCountAndStorageSize.getFirst().intValue();
        c2222011BrA.getClass();
        double dDoubleValue = C2222011BrA.LJII - (draftCountAndStorageSize.getSecond().doubleValue() / 1048576.0d);
        if (dDoubleValue >= 0.0d) {
            c2222011BrA.getClass();
            if (C2222011BrA.LIZJ >= dDoubleValue) {
                DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
                int iIntValue = draftCountAndStorageSize.getFirst().intValue();
                diskManagerActivity.getClass();
                c2222011BrA.getClass();
                C2222011BrA.LJIIIIZZ = iIntValue;
                C2222011BrA.LJII -= dDoubleValue;
                C2222011BrA.LIZJ -= dDoubleValue;
                C2222011BrA.LIZIZ.getClass();
                double d = dDoubleValue * 1024;
                double d2 = C468560IIx.LIZJ - d;
                C2222011BrA.LIZIZ.getClass();
                C2222011BrA.LJIIJ = d2 / C468560IIx.LIZLLL;
                C2222011BrA.LIZIZ.getClass();
                double d3 = C468560IIx.LIZIZ + d;
                C2222011BrA.LIZIZ.getClass();
                C2222011BrA.LJIIJJI = d3 / C468560IIx.LIZLLL;
                if (C2222011BrA.LJIIJ < 0.01d) {
                    C2222011BrA.LJIIJ = 0.01d;
                }
                if (C2222011BrA.LJIIJJI < 0.01d) {
                    C2222011BrA.LJIIJJI = 0.01d;
                }
                diskManagerActivity.u2 = 100;
                return c2222011BrA;
            }
        }
        return ((DiskManagerActivity) aLambdaS931S0100000_47.l0).L4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).P0 = true;
        IChatStorageService.LIZ.getClass();
        double dLIZ = C1482405kR.LIZ().LIZ();
        C2222011BrA c2222011BrA = C2222011BrA.LIZ;
        c2222011BrA.getClass();
        double d = C2222011BrA.LJIIL;
        double d2 = dLIZ / 1048576.0d;
        if (d != d2) {
            double d3 = d - d2;
            if (d3 >= 0.0d && C2222011BrA.LIZJ >= d3) {
                DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
                diskManagerActivity.getClass();
                C2222011BrA.LJIIL -= d3;
                C2222011BrA.LIZJ -= d3;
                C2222011BrA.LIZIZ.getClass();
                double d4 = d3 * 1024;
                double d5 = C468560IIx.LIZJ - d4;
                C2222011BrA.LIZIZ.getClass();
                C2222011BrA.LJIIJ = d5 / C468560IIx.LIZLLL;
                C2222011BrA.LIZIZ.getClass();
                double d6 = C468560IIx.LIZIZ + d4;
                C2222011BrA.LIZIZ.getClass();
                C2222011BrA.LJIIJJI = d6 / C468560IIx.LIZLLL;
                if (C2222011BrA.LJIIJ < 0.01d) {
                    C2222011BrA.LJIIJ = 0.01d;
                }
                if (C2222011BrA.LJIIJJI < 0.01d) {
                    C2222011BrA.LJIIJJI = 0.01d;
                }
                diskManagerActivity.u2 = 100;
            } else {
                return ((DiskManagerActivity) aLambdaS931S0100000_47.l0).L4();
            }
        }
        return c2222011BrA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Object second;
        Object second2;
        if (((Boolean) obj).booleanValue()) {
            ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).w.LIZJ("正在寻找设备...");
        } else {
            LivePadPcTrace.AlogParamsBuilder alogParamsBuilder = new LivePadPcTrace.AlogParamsBuilder();
            alogParamsBuilder.LIZLLL("PadAndPcPlayViewModel");
            Pair pair = TuplesKt.to("pc scanning", Boolean.valueOf(((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).f6239m.cl1()));
            if (pair != null && (second2 = pair.getSecond()) != null) {
                alogParamsBuilder.LIZ(second2, (String) pair.getFirst());
            }
            Pair pair2 = TuplesKt.to("pad scanning", Boolean.valueOf(((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).n.cl1()));
            if (pair2 != null && (second = pair2.getSecond()) != null) {
                alogParamsBuilder.LIZ(second, (String) pair2.getFirst());
            }
            alogParamsBuilder.LIZJ();
            if (!((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).f6239m.cl1() && !((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).n.cl1()) {
                if (((List) ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).p.c).isEmpty()) {
                    ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).w.LIZJ("未找到设备");
                } else {
                    ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).w.LIZJ("请选择设备");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Object second;
        List list = (List) obj;
        PadAndPcPlayViewModel padAndPcPlayViewModel = (PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0;
        PropertyOwner<List<C07HE>> propertyOwner = padAndPcPlayViewModel.o;
        Iterable iterable = (Iterable) padAndPcPlayViewModel.n.n.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new C07HE((C07HG) it.next(), null, 2));
        }
        Intrinsics.checkNotNull(list);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C07HE(null, (C2517009mv) it2.next(), 1));
        }
        propertyOwner.LIZJ(CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2));
        if (!((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).o.c.isEmpty() || !((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).n.cl1()) {
            LivePadPcTrace.AlogParamsBuilder alogParamsBuilder = new LivePadPcTrace.AlogParamsBuilder();
            alogParamsBuilder.LIZLLL("PadAndPcPlayViewModel");
            alogParamsBuilder.LIZIZ("停止扫描pad、pc设备， from pc scan");
            Pair pair = TuplesKt.to("pad scanning", Boolean.valueOf(((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).n.cl1()));
            if (pair != null && (second = pair.getSecond()) != null) {
                alogParamsBuilder.LIZ(second, (String) pair.getFirst());
            }
            alogParamsBuilder.LIZJ();
            ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).Zk1(false);
        }
        if (!((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).n.cl1() && !((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).cl1()) {
            PadAndPcPlayViewModel padAndPcPlayViewModel2 = (PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0;
            LivePadPcLogger.LIZ("livesdk_screen_share_search_result", padAndPcPlayViewModel2.b, new ALambdaS931S0100000_47(padAndPcPlayViewModel2, 16));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        Object second;
        List list = (List) obj;
        PropertyOwner<List<C07HE>> propertyOwner = ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).o;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C07HE((C07HG) it.next(), null, 2));
        }
        Iterable iterable = (Iterable) ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).f6239m.o.c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C07HE(null, (C2517009mv) it2.next(), 1));
        }
        propertyOwner.LIZJ(CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2));
        if (!((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).o.c.isEmpty() || !((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).f6239m.cl1()) {
            LivePadPcTrace.AlogParamsBuilder alogParamsBuilder = new LivePadPcTrace.AlogParamsBuilder();
            alogParamsBuilder.LIZLLL("PadAndPcPlayViewModel");
            alogParamsBuilder.LIZIZ("停止扫描pad、pc设备， from pad scan");
            Pair pair = TuplesKt.to("pc scanning", Boolean.valueOf(((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).f6239m.cl1()));
            if (pair != null && (second = pair.getSecond()) != null) {
                alogParamsBuilder.LIZ(second, (String) pair.getFirst());
            }
            alogParamsBuilder.LIZJ();
            ((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).Zk1(false);
        }
        if (!((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).f6239m.cl1() && !((PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0).cl1()) {
            PadAndPcPlayViewModel padAndPcPlayViewModel = (PadAndPcPlayViewModel) aLambdaS931S0100000_47.l0;
            LivePadPcLogger.LIZ("livesdk_screen_share_search_result", padAndPcPlayViewModel.b, new ALambdaS931S0100000_47(padAndPcPlayViewModel, 16));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) throws SQLException {
        long j;
        long j2;
        long j3;
        SQLiteDatabase db = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(db, "db");
        SQLiteStatement sQLiteStatementCompileStatement = db.compileStatement("replace into cookies (name,value,domain,version,expires_utc,path,is_secure,is_httponly,is_persistent,host_only,creation_utc,last_access_utc) values (?,?,?,?,?,?,?,?,?,?,?,?)");
        for (C2228541C4b c2228541C4b : (List) aLambdaS931S0100000_47.l0) {
            sQLiteStatementCompileStatement.bindString(1, c2228541C4b.LIZ);
            sQLiteStatementCompileStatement.bindString(2, c2228541C4b.LIZIZ);
            sQLiteStatementCompileStatement.bindString(3, c2228541C4b.LIZJ);
            sQLiteStatementCompileStatement.bindLong(4, c2228541C4b.LIZLLL);
            sQLiteStatementCompileStatement.bindLong(5, c2228541C4b.LJ);
            sQLiteStatementCompileStatement.bindString(6, c2228541C4b.LJFF);
            long j4 = 1;
            if (c2228541C4b.LJI) {
                j = 1;
            } else {
                j = 0;
            }
            sQLiteStatementCompileStatement.bindLong(7, j);
            if (c2228541C4b.LJII) {
                j2 = 1;
            } else {
                j2 = 0;
            }
            sQLiteStatementCompileStatement.bindLong(8, j2);
            if (c2228541C4b.LJIIIIZZ) {
                j3 = 1;
            } else {
                j3 = 0;
            }
            sQLiteStatementCompileStatement.bindLong(9, j3);
            if (!c2228541C4b.LJIIIZ) {
                j4 = 0;
            }
            sQLiteStatementCompileStatement.bindLong(10, j4);
            sQLiteStatementCompileStatement.bindLong(11, c2228541C4b.LJIIJ);
            sQLiteStatementCompileStatement.bindLong(12, c2228541C4b.LJIIJJI);
            sQLiteStatementCompileStatement.executeInsert();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        int iRoundToInt;
        int iRoundToInt2;
        int iRoundToInt3;
        WheelView wheelView = (WheelView) obj;
        Intrinsics.checkNotNullParameter(wheelView, "<this>");
        if (((DuxPicker) aLambdaS931S0100000_47.l0).a) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        wheelView.setItemHeightPx(iRoundToInt + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2));
        if (((DuxPicker) aLambdaS931S0100000_47.l0).a) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        wheelView.setTextSizePx(iRoundToInt2);
        if (((DuxPicker) aLambdaS931S0100000_47.l0).a) {
            iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        wheelView.setSelectedTextSizePx(iRoundToInt3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) throws SQLException {
        long j;
        long j2;
        long j3;
        SQLiteDatabase db = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(db, "db");
        SQLiteStatement sQLiteStatementCompileStatement = db.compileStatement("replace into cookies (name,value,domain,version,expires_utc,path,is_secure,is_httponly,is_persistent,host_only,creation_utc,last_access_utc) values (?,?,?,?,?,?,?,?,?,?,?,?)");
        for (C2228551C4c c2228551C4c : (List) aLambdaS931S0100000_47.l0) {
            sQLiteStatementCompileStatement.bindString(1, c2228551C4c.LIZ);
            sQLiteStatementCompileStatement.bindString(2, c2228551C4c.LIZIZ);
            sQLiteStatementCompileStatement.bindString(3, c2228551C4c.LIZJ);
            sQLiteStatementCompileStatement.bindLong(4, c2228551C4c.LIZLLL);
            sQLiteStatementCompileStatement.bindLong(5, c2228551C4c.LJ);
            sQLiteStatementCompileStatement.bindString(6, c2228551C4c.LJFF);
            long j4 = 1;
            if (c2228551C4c.LJI) {
                j = 1;
            } else {
                j = 0;
            }
            sQLiteStatementCompileStatement.bindLong(7, j);
            if (c2228551C4c.LJII) {
                j2 = 1;
            } else {
                j2 = 0;
            }
            sQLiteStatementCompileStatement.bindLong(8, j2);
            if (c2228551C4c.LJIIIIZZ) {
                j3 = 1;
            } else {
                j3 = 0;
            }
            sQLiteStatementCompileStatement.bindLong(9, j3);
            if (!c2228551C4c.LJIIIZ) {
                j4 = 0;
            }
            sQLiteStatementCompileStatement.bindLong(10, j4);
            sQLiteStatementCompileStatement.bindLong(11, c2228551C4c.LJIIJ);
            sQLiteStatementCompileStatement.bindLong(12, c2228551C4c.LJIIJJI);
            sQLiteStatementCompileStatement.executeInsert();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        View viewRealView;
        IKitViewService kitView;
        IReaderConfig readerConfig;
        IConfigChangedObservable configObservable;
        IReaderConfig readerConfig2;
        Integer num = (Integer) obj;
        SearchNovelHelper searchNovelHelperO4 = ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).o4();
        if (searchNovelHelperO4 != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            C2217291BjY.LIZJ().storeInt("font_size", iIntValue);
            if (searchNovelHelperO4.LJIJJ) {
                ReaderClient readerClient = searchNovelHelperO4.LIZ;
                if (readerClient != null && (readerConfig2 = readerClient.getReaderConfig()) != null) {
                    readerConfig2.setParaTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                ReaderClient readerClient2 = searchNovelHelperO4.LIZ;
                if (readerClient2 != null && (readerConfig = readerClient2.getReaderConfig()) != null) {
                    int titleTextSize = readerConfig.getTitleTextSize();
                    ReaderClient readerClient3 = searchNovelHelperO4.LIZ;
                    if (readerClient3 != null && (configObservable = readerClient3.getConfigObservable()) != null) {
                        configObservable.onTextSizeChanged(titleTextSize, iIntValue);
                    }
                }
            }
        }
        BulletCardView bulletCardView = (BulletCardView) ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).findViewById(R.id.bq__res_0x7f0a0f99);
        if (((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).o4() != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue2 = num.intValue();
            WebView webView = null;
            if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null) {
                viewRealView = kitView.realView();
            } else {
                viewRealView = null;
            }
            if (viewRealView instanceof WebView) {
                webView = (WebView) viewRealView;
            }
            SearchNovelHelper.LIZIZ(webView, iIntValue2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        int iIntValue;
        C1231720i35 it = (C1231720i35) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ListEventManager listEventManager = (ListEventManager) aLambdaS931S0100000_47.l0;
        EventEmitter eventEmitter = listEventManager.c;
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("getGuessListEndTime", Long.valueOf(it.LIZ.LIZ));
        int iIntValue2 = 1;
        pairArr[1] = TuplesKt.to("guessListFirstImageLoadTime", Long.valueOf(it.LIZ.LIZIZ));
        pairArr[2] = TuplesKt.to("guessListRenderEndTime", Long.valueOf(it.LIZ.LIZJ));
        pairArr[3] = TuplesKt.to("guessListRenderStartTime", Long.valueOf(it.LIZ.LIZLLL));
        pairArr[4] = TuplesKt.to("requestGuessListTime", Long.valueOf(it.LIZ.LJ));
        pairArr[5] = TuplesKt.to("responseGuessListTime", Long.valueOf(it.LIZ.LJFF));
        pairArr[6] = TuplesKt.to("guessListFirstImageLoadDuration", Long.valueOf(it.LIZ.LJI));
        pairArr[7] = TuplesKt.to("guessListFirstImageFetchDuration", Long.valueOf(it.LIZ.LJII));
        Integer num = it.LIZ.LJIIIIZZ;
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        pairArr[8] = TuplesKt.to("guessListFirstImageResourceFrom", Integer.valueOf(iIntValue2));
        pairArr[9] = TuplesKt.to("guessListFrameworkInitTime", Long.valueOf(it.LIZ.LJIIIZ));
        Integer num2 = it.LIZ.LJIIJ;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        pairArr[10] = TuplesKt.to("guessListDataFromSource", Integer.valueOf(iIntValue));
        eventEmitter.sendCustomEvent(listEventManager.LLJJIJIL("onload", MapsKt__MapsKt.mapOf(pairArr)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String module;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
        if (storageList != null) {
            DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : storageList) {
                InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj2;
                String str = diskDeepCleanActivity.j;
                if (interfaceC2221041Bpb != null) {
                    module = interfaceC2221041Bpb.getModule();
                } else {
                    module = null;
                }
                if (Intrinsics.areEqual(str, module)) {
                    arrayList.add(obj2);
                }
            }
            DiskDeepCleanActivity diskDeepCleanActivity2 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) it2.next();
                if (diskDeepCleanActivity2.C1 == null) {
                    diskDeepCleanActivity2.C1 = new RunnableC2221891Bqy(diskDeepCleanActivity2);
                }
                RunnableC2221891Bqy runnableC2221891Bqy = diskDeepCleanActivity2.C1;
                if (runnableC2221891Bqy != null) {
                    QmiHandler.removeCallbacks2(diskDeepCleanActivity2.P1, runnableC2221891Bqy);
                    diskDeepCleanActivity2.P1.postDelayed(runnableC2221891Bqy, 100L);
                }
                if (interfaceC2221041Bpb2 instanceof IStorageManagerService.StorageClearScene) {
                    ((IStorageManagerService.StorageClearScene) interfaceC2221041Bpb2).markerClearScene("DiskDeepCleanActivity.cleanOffline");
                }
                if (C342801Ep.LIZ) {
                    diskDeepCleanActivity2.P1.post(new RunnableC2221901Bqz(diskDeepCleanActivity2, 100, 100));
                }
                if (interfaceC2221041Bpb2 != null) {
                    interfaceC2221041Bpb2.LIZJ();
                }
            }
        }
        DiskDeepCleanActivity diskDeepCleanActivity3 = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
        String str2 = diskDeepCleanActivity3.f;
        C2222001Br9.LIZ.getClass();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DiskDeepCleanActivity$mobClickModuleSize$1(diskDeepCleanActivity3, str2, (long) C2222001Br9.LJII, null), 2, null);
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).E4();
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = true;
        Pair<Integer, Long> draftCountAndStorageSize = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().getDraftCountAndStorageSize();
        C2222001Br9 c2222001Br9 = C2222001Br9.LIZ;
        c2222001Br9.getClass();
        draftCountAndStorageSize.getFirst().intValue();
        c2222001Br9.getClass();
        double dDoubleValue = C2222001Br9.LJIIIIZZ - (draftCountAndStorageSize.getSecond().doubleValue() / ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).f12289m);
        if (dDoubleValue >= 0.0d) {
            c2222001Br9.getClass();
            if (C2222001Br9.LIZJ >= dDoubleValue) {
                DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
                int iIntValue = draftCountAndStorageSize.getFirst().intValue();
                diskDeepCleanActivity.getClass();
                c2222001Br9.getClass();
                C2222001Br9.LJIIIZ = iIntValue;
                C2222001Br9.LJIIIIZZ -= dDoubleValue;
                C2222001Br9.LIZJ -= dDoubleValue;
                C2222001Br9.LIZIZ.getClass();
                double d = dDoubleValue * 1024;
                double d2 = C468560IIx.LIZJ - d;
                C2222001Br9.LIZIZ.getClass();
                C2222001Br9.LJIIL = d2 / C468560IIx.LIZLLL;
                C2222001Br9.LIZIZ.getClass();
                double d3 = C468560IIx.LIZIZ + d;
                C2222001Br9.LIZIZ.getClass();
                C2222001Br9.LJIILIIL = d3 / C468560IIx.LIZLLL;
                double d4 = C2222001Br9.LJIIL;
                double d5 = diskDeepCleanActivity.n;
                if (d4 < d5) {
                    C2222001Br9.LJIIL = d5;
                }
                if (C2222001Br9.LJIILIIL < d5) {
                    C2222001Br9.LJIILIIL = d5;
                }
                diskDeepCleanActivity.V1 = 100;
                return c2222001Br9;
            }
        }
        return ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).E4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DiskDeepCleanActivity) aLambdaS931S0100000_47.l0).V0 = true;
        IChatStorageService.LIZ.getClass();
        double dLIZ = C1482405kR.LIZ().LIZ();
        C2222001Br9 c2222001Br9 = C2222001Br9.LIZ;
        c2222001Br9.getClass();
        double d = C2222001Br9.LJIIJ;
        if (d != dLIZ / 1048576.0d) {
            DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS931S0100000_47.l0;
            double d2 = d - (dLIZ / diskDeepCleanActivity.f12289m);
            if (d2 >= 0.0d && C2222001Br9.LIZJ >= d2) {
                diskDeepCleanActivity.getClass();
                C2222001Br9.LJIIJ -= d2;
                C2222001Br9.LIZJ -= d2;
                C2222001Br9.LIZIZ.getClass();
                double d3 = d2 * 1024;
                double d4 = C468560IIx.LIZJ - d3;
                C2222001Br9.LIZIZ.getClass();
                C2222001Br9.LJIIL = d4 / C468560IIx.LIZLLL;
                C2222001Br9.LIZIZ.getClass();
                double d5 = C468560IIx.LIZIZ + d3;
                C2222001Br9.LIZIZ.getClass();
                C2222001Br9.LJIILIIL = d5 / C468560IIx.LIZLLL;
                double d6 = C2222001Br9.LJIIL;
                double d7 = diskDeepCleanActivity.n;
                if (d6 < d7) {
                    C2222001Br9.LJIIL = d7;
                }
                if (C2222001Br9.LJIILIIL < d7) {
                    C2222001Br9.LJIILIIL = d7;
                }
                diskDeepCleanActivity.V1 = 100;
            } else {
                return diskDeepCleanActivity.E4();
            }
        }
        return c2222001Br9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(ByteCastSinkWrapper byteCastSinkWrapper, int i) {
        super(1);
        this.$t = i;
        this.l0 = byteCastSinkWrapper;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        KeyEvent.Callback callbackRealView;
        IKitViewService kitView;
        NovelMenuLayout novelMenuLayout;
        BulletLoadView bulletLoadView;
        AbsFrameController frameController;
        IReaderConfig readerConfig;
        Integer num = (Integer) obj;
        SearchNovelHelper searchNovelHelperO4 = ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).o4();
        WebView webView = null;
        if (searchNovelHelperO4 != null) {
            C2218301BlB c2218301BlB = ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).k;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            C2217291BjY.LIZJ().storeInt("theme", iIntValue);
            if (iIntValue == 5) {
                if (c2218301BlB != null) {
                    c2218301BlB.setTitleBarMode(true);
                }
                NovelMenuLayout novelMenuLayout2 = searchNovelHelperO4.LIZLLL;
                if (novelMenuLayout2 != null) {
                    novelMenuLayout2.LJIJJLI(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
                }
                TextView textView = searchNovelHelperO4.LJFF;
                if (textView != null) {
                    textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
            } else {
                if (c2218301BlB != null) {
                    c2218301BlB.setTitleBarMode(false);
                    c2218301BlB.setSearchBarBackgroundColor(C2217381Bjh.LIZ(iIntValue));
                }
                TextView textView2 = searchNovelHelperO4.LJFF;
                if (textView2 != null) {
                    textView2.setBackgroundColor(C2217381Bjh.LIZ(iIntValue));
                }
                NovelMenuLayout novelMenuLayout3 = searchNovelHelperO4.LIZLLL;
                if (novelMenuLayout3 != null) {
                    novelMenuLayout3.LJIJJLI(null);
                }
            }
            TextView textView3 = searchNovelHelperO4.LJFF;
            if (textView3 != null) {
                textView3.setTextColor(C2217421Bjl.LIZJ(iIntValue, 4));
            }
            NovelMenuLayout novelMenuLayout4 = searchNovelHelperO4.LIZLLL;
            NovelMenuLayout novelMenuLayout5 = searchNovelHelperO4.LIZLLL;
            if (novelMenuLayout5 != null) {
                novelMenuLayout5.LJIILLIIL();
            }
            NovelMenuLayout novelMenuLayout6 = searchNovelHelperO4.LIZLLL;
            if (novelMenuLayout6 != null) {
                novelMenuLayout6.LJIILJJIL();
            }
            if (searchNovelHelperO4.LJIJJ) {
                ReaderClient readerClient = searchNovelHelperO4.LIZ;
                if (readerClient != null && (readerConfig = readerClient.getReaderConfig()) != null) {
                    readerConfig.setTheme(iIntValue);
                }
                ReaderClient readerClient2 = searchNovelHelperO4.LIZ;
                if (readerClient2 != null && (frameController = readerClient2.getFrameController()) != null) {
                    frameController.notifyThemeChanged();
                }
                if (searchNovelHelperO4.LJIJJ && (novelMenuLayout = searchNovelHelperO4.LIZLLL) != null && (bulletLoadView = (BulletLoadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(novelMenuLayout, R.id.uje)) != null) {
                    bulletLoadView.getView();
                    bulletLoadView.setBackgroundColor(C2217381Bjh.LIZ(iIntValue));
                }
            }
        }
        BulletCardView bulletCardView = (BulletCardView) ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).findViewById(R.id.bq__res_0x7f0a0f99);
        if (((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0).o4() != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue2 = num.intValue();
            if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null) {
                callbackRealView = kitView.realView();
            } else {
                callbackRealView = null;
            }
            if (callbackRealView instanceof WebView) {
                webView = (WebView) callbackRealView;
            }
            SearchNovelHelper.LIZLLL(webView, iIntValue2);
        }
        Intrinsics.checkNotNull(num);
        bulletCardView.setBackgroundColor(C2217381Bjh.LIZ(num.intValue()));
        if (C19843612dj.LIZIZ((SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0)) {
            SearchSynthesisBulletActivity activity = (SearchSynthesisBulletActivity) aLambdaS931S0100000_47.l0;
            int iLIZ = C2217381Bjh.LIZ(num.intValue());
            Intrinsics.checkNotNullParameter(activity, "activity");
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS931S0100000_47 aLambdaS931S0100000_47, Object obj) {
        String module;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<InterfaceC2221041Bpb> storageList = DiskManagerActivity.v2.getStorageList();
        File fileLIZIZ = null;
        if (storageList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : storageList) {
                InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj2;
                if (interfaceC2221041Bpb != null) {
                    module = interfaceC2221041Bpb.getModule();
                } else {
                    module = null;
                }
                if (Intrinsics.areEqual("OFFLINE", module)) {
                    arrayList.add(obj2);
                }
            }
            DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) it2.next();
                if (diskManagerActivity.y1 && C342801Ep.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clean cache interrupt name by dialog:");
                    if (interfaceC2221041Bpb2 != null) {
                        fileLIZIZ = interfaceC2221041Bpb2.LIZIZ();
                    }
                    sb.append(fileLIZIZ);
                    StringBuilderCache.release(sb);
                    return "";
                }
                boolean z = C342801Ep.LIZ;
                if (z) {
                    if (diskManagerActivity.C1 == null) {
                        diskManagerActivity.C1 = new RunnableC2221911Br0(diskManagerActivity);
                    }
                    RunnableC2221911Br0 runnableC2221911Br0 = diskManagerActivity.C1;
                    if (runnableC2221911Br0 != null) {
                        QmiHandler.removeCallbacks2(diskManagerActivity.g2, runnableC2221911Br0);
                        diskManagerActivity.g2.postDelayed(runnableC2221911Br0, 100L);
                    }
                }
                if (interfaceC2221041Bpb2 instanceof IStorageManagerService.StorageClearScene) {
                    ((IStorageManagerService.StorageClearScene) interfaceC2221041Bpb2).markerClearScene("DiskManagerActivity.cleanOffline");
                }
                if (interfaceC2221041Bpb2 != null) {
                    interfaceC2221041Bpb2.LIZJ();
                }
                if (z) {
                    diskManagerActivity.Y4(100.0d, 100.0d);
                }
            }
        }
        DiskManagerActivity diskManagerActivity2 = (DiskManagerActivity) aLambdaS931S0100000_47.l0;
        IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
        C2222011BrA.LIZ.getClass();
        long j = (long) C2222011BrA.LJI;
        diskManagerActivity2.getClass();
        GlobalScope globalScope = GlobalScope.INSTANCE;
        BuildersKt__Builders_commonKt.launch$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DiskManagerActivity$mobClickModuleSize$1(BuiltinFetcher.BUILTIN_DIR, diskManagerActivity2, j, null), 2, null);
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).L4();
        ((DiskManagerActivity) aLambdaS931S0100000_47.l0).getClass();
        BuildersKt__Builders_commonKt.launch$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DiskManagerActivity$mobCalculateElapsedTimeMetric$1("cleanOffline", (System.currentTimeMillis() - jCurrentTimeMillis) / 1000, null), 2, null);
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(BSTNodeCreatorManager bSTNodeCreatorManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = bSTNodeCreatorManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS931S0100000_47(DuxAlertDialog duxAlertDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = duxAlertDialog;
    }
}
