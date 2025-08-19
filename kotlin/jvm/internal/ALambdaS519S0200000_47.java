package kotlin.jvm.internal;

import X.C07HN;
import X.C1217340hft;
import X.C1561060qcH;
import X.C1C23;
import X.C1C5V;
import X.C1C99;
import X.C1CCF;
import X.C2217561Bjz;
import X.C2217871BkU;
import X.C2218071Bko;
import X.C2218291BlA;
import X.C2218641Blj;
import X.C2221451BqG;
import X.C2221481BqJ;
import X.C2222011BrA;
import X.C2223141Bsz;
import X.C2228101C2j;
import X.C2228111C2k;
import X.C2469609fH;
import X.C2516309mo;
import X.C2517009mv;
import X.C342801Ep;
import X.C963770b4u;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayFilterResponse;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PushPcOpenLiveMessageResponse;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.RelatedPcDevicesData;
import com.bytedance.android.livesdk.castscreen.pc.vm.PcPlayViewModel;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcTrace;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.anniex.component.map.BdpLynxMap;
import com.bytedance.bdp.app.miniapp.anniex.component.rtc.BdpLynxRtcRoom;
import com.bytedance.bdp.app.miniapp.anniex.control.BdpAnnieArgusControlUtil;
import com.bytedance.bdp.app.miniapp.anniex.lynxmodule.BdpApiLynxModule;
import com.bytedance.bdp.app.miniapp.reader.Reader;
import com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebNativeComponentPluginManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.cpapi.impl.handler.media.video.CanIUseVideoFormatApiHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.gkfs.GeckoFileSystem;
import com.bytedance.gkfs.GkFSExecutor;
import com.bytedance.gkfs.UtilsKt;
import com.bytedance.gkfs.io.GkFSError;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnDownloadTaskStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnPreloadVideoTaskChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnUploadTaskStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateDownloadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateUploadTaskApiHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.transcode.GeckoFetcher;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebTranscodingOptimizeEnableAB;
import com.ss.android.ugc.aweme.search.dynamic.tools.checker.DynamicCardSnapshot;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.awemeuser.AwemeUserCardController;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapp.component.awemeuser.AwemeUserModel;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.reader.model.RenderConfig;
import com.tt.miniapp.video.precreate.TTVideoPreCreateSurface;
import com.tt.miniapp.video.sr.VideoSrHandler;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS519S0200000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(C2228101C2j c2228101C2j, CanIUseVideoFormatApiHandler canIUseVideoFormatApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2228101C2j;
        this.l1 = canIUseVideoFormatApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(PlayType playType, PlayFilterResponse playFilterResponse, int i) {
        super(1);
        this.$t = i;
        this.l1 = playType;
        this.l0 = playFilterResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(PlayType playType, PushPcOpenLiveMessageResponse pushPcOpenLiveMessageResponse, int i) {
        super(1);
        this.$t = i;
        this.l1 = playType;
        this.l0 = pushPcOpenLiveMessageResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(PlayType playType, RelatedPcDevicesData relatedPcDevicesData, int i) {
        super(1);
        this.$t = i;
        this.l1 = playType;
        this.l0 = relatedPcDevicesData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(PlayType playType, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.l1 = playType;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(PcPlayViewModel pcPlayViewModel, PlayType playType, int i) {
        super(1);
        this.$t = i;
        this.l1 = pcPlayViewModel;
        this.l0 = playType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(BdpTTWebNativeComponentPluginManager bdpTTWebNativeComponentPluginManager, C1CCF c1ccf, int i) {
        super(1);
        this.$t = i;
        this.l1 = bdpTTWebNativeComponentPluginManager;
        this.l0 = c1ccf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(ApiInvokeInfo apiInvokeInfo, CreateDownloadTaskApiHandler createDownloadTaskApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createDownloadTaskApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(ApiInvokeInfo apiInvokeInfo, CreateUploadTaskApiHandler createUploadTaskApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createUploadTaskApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler createUploadTaskApiHandler, ApiInvokeInfo apiInvokeInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = createUploadTaskApiHandler;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(CreateUploadTaskApiHandler createUploadTaskApiHandler, ApiInvokeInfo apiInvokeInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = createUploadTaskApiHandler;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, SynthesisTranscodeViewModel synthesisTranscodeViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchSynthesisBulletActivity;
        this.l0 = synthesisTranscodeViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(SearchNovelHelper searchNovelHelper, C963770b4u c963770b4u, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchNovelHelper;
        this.l0 = c963770b4u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(SynthesisTranscodeViewModel synthesisTranscodeViewModel, WebView webView, int i) {
        super(1);
        this.$t = i;
        this.l1 = synthesisTranscodeViewModel;
        this.l0 = webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(DynamicCardSnapshot dynamicCardSnapshot, DynamicCardSnapshot.Companion.STATE state, int i) {
        super(1);
        this.$t = i;
        this.l1 = dynamicCardSnapshot;
        this.l0 = state;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(DiskManagerActivity diskManagerActivity, HandlerThread handlerThread, int i) {
        super(1);
        this.$t = i;
        this.l1 = diskManagerActivity;
        this.l0 = handlerThread;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS519S0200000_47(AwemeUserCardController awemeUserCardController, AwemeUserCardController awemeUserCardController2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = awemeUserCardController;
        this.l0 = awemeUserCardController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(VideoSrHandler videoSrHandler, VideoModelWrap videoModelWrap, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoSrHandler;
        this.l0 = videoModelWrap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(List list, List list2, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
        this.l1 = list2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ButtonStyleController buttonStyleController = (ButtonStyleController) ((StyleController) aLambdaS519S0200000_47.l0);
        DuxAlertDialogBuilder duxAlertDialogBuilder = (DuxAlertDialogBuilder) aLambdaS519S0200000_47.l1;
        buttonStyleController.LIZIZ(it, duxAlertDialogBuilder.LJJI, duxAlertDialogBuilder.LJJIFFI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ButtonStyleController buttonStyleController = (ButtonStyleController) ((StyleController) aLambdaS519S0200000_47.l0);
        DuxAlertDialogBuilder duxAlertDialogBuilder = (DuxAlertDialogBuilder) aLambdaS519S0200000_47.l1;
        buttonStyleController.setNegativeButton(it, duxAlertDialogBuilder.LJIJJLI, duxAlertDialogBuilder.LJIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ButtonStyleController buttonStyleController = (ButtonStyleController) ((StyleController) aLambdaS519S0200000_47.l0);
        DuxAlertDialogBuilder duxAlertDialogBuilder = (DuxAlertDialogBuilder) aLambdaS519S0200000_47.l1;
        buttonStyleController.LIZ(it, duxAlertDialogBuilder.LJJIII, duxAlertDialogBuilder.LJJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        ((VideoSrHandler) aLambdaS519S0200000_47.l1).reportSrResult((VideoModelWrap) aLambdaS519S0200000_47.l0, false, ((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DuxAlertDialog) aLambdaS519S0200000_47.l0).setMessage(it, false);
        if (((DuxAlertDialogBuilder) aLambdaS519S0200000_47.l1).LJJIJIL) {
            ((DuxAlertDialog) aLambdaS519S0200000_47.l0).allowMoreThanTwoLinesMessage();
        }
        ((DuxAlertDialog) aLambdaS519S0200000_47.l0).setMessageMaxLine(((DuxAlertDialogBuilder) aLambdaS519S0200000_47.l1).LJJIJL, TextUtils.TruncateAt.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        LivePadPcTrace.AlogParamsBuilder alog = (LivePadPcTrace.AlogParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(alog, "$this$alog");
        alog.LIZLLL("PcPlayViewModel");
        alog.LIZLLL(((PlayType) aLambdaS519S0200000_47.l1).name());
        Throwable tr = (Throwable) aLambdaS519S0200000_47.l0;
        Intrinsics.checkNotNull(tr);
        Intrinsics.checkNotNullParameter(tr, "tr");
        alog.LIZ = tr;
        alog.LIZIZ("获取设备设备列表失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        Boolean bool = (Boolean) obj;
        String strLIZIZ = FunctoolsKt.LIZIZ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loading view: visible: ");
        sb.append(bool);
        ALog.d(strLIZIZ, StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            ((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).showLoadingView();
        } else {
            ((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).hideLoadingView();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        Boolean bool = (Boolean) obj;
        String strLIZIZ = FunctoolsKt.LIZIZ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sccHitLiveData: hit: ");
        sb.append(bool);
        ALog.d(strLIZIZ, StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            ((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).l5();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        String str = (String) obj;
        if (DynamicTool.LIZIZ()) {
            DynamicCardSnapshot dynamicCardSnapshot = (DynamicCardSnapshot) aLambdaS519S0200000_47.l1;
            StringBuilder sb = StringBuilderCache.get();
            if (str == null) {
                str = "state error!";
            }
            sb.append(str);
            sb.append(", targetState=");
            sb.append((DynamicCardSnapshot.Companion.STATE) aLambdaS519S0200000_47.l0);
            dynamicCardSnapshot.LJIIJ(StringBuilderCache.release(sb));
            dynamicCardSnapshot.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        List formatArray = (List) obj;
        Intrinsics.checkNotNullParameter(formatArray, "formatArray");
        boolean zContains = formatArray.contains(((C2228101C2j) aLambdaS519S0200000_47.l0).LIZIZ);
        CanIUseVideoFormatApiHandler canIUseVideoFormatApiHandler = (CanIUseVideoFormatApiHandler) aLambdaS519S0200000_47.l1;
        C2228111C2k c2228111C2k = new C2228111C2k();
        c2228111C2k.LIZ.put("result", Boolean.valueOf(zContains));
        canIUseVideoFormatApiHandler.callbackOk(c2228111C2k.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        boolean zAreEqual;
        Map<Long, Boolean> map;
        LivePadPcTrace.AlogParamsBuilder alog = (LivePadPcTrace.AlogParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(alog, "$this$alog");
        alog.LIZLLL(((PlayType) aLambdaS519S0200000_47.l1).name());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("检测能否投屏，result: ");
        C2469609fH c2469609fH = ((PlayFilterResponse) aLambdaS519S0200000_47.l0).a;
        if (c2469609fH != null && (map = c2469609fH.a) != null) {
            zAreEqual = Intrinsics.areEqual(map.get(Long.valueOf(((PlayType) aLambdaS519S0200000_47.l1).getValue())), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        sb.append(zAreEqual);
        alog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        Long l;
        Boolean bool;
        Object second;
        C2516309mo c2516309mo;
        LivePadPcTrace.AlogParamsBuilder alog = (LivePadPcTrace.AlogParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(alog, "$this$alog");
        alog.LIZLLL("PcPlayViewModel");
        alog.LIZLLL(((PlayType) aLambdaS519S0200000_47.l1).name());
        alog.LIZIZ("设备列表");
        Pair[] pairArr = new Pair[3];
        RelatedPcDevicesData.Data data = ((RelatedPcDevicesData) aLambdaS519S0200000_47.l0).b;
        List<C2517009mv> list = null;
        if (data != null) {
            l = data.b;
        } else {
            l = null;
        }
        int i = 0;
        pairArr[0] = TuplesKt.to("isOnlyOnPushed", l);
        RelatedPcDevicesData.Data data2 = ((RelatedPcDevicesData) aLambdaS519S0200000_47.l0).b;
        if (data2 != null && (c2516309mo = data2.c) != null) {
            bool = c2516309mo.b;
        } else {
            bool = null;
        }
        pairArr[1] = TuplesKt.to("pushResult", bool);
        RelatedPcDevicesData.Data data3 = ((RelatedPcDevicesData) aLambdaS519S0200000_47.l0).b;
        if (data3 != null) {
            list = data3.d;
        }
        pairArr[2] = TuplesKt.to("deviceList", LivePadPcTrace.LIZIZ(list));
        do {
            Pair pair = pairArr[i];
            if (pair != null && (second = pair.getSecond()) != null) {
                alog.LIZ(second, (String) pair.getFirst());
            }
            i++;
        } while (i < 3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        CpUploadService.UploadState it = (CpUploadService.UploadState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
        String apiOnUploadTaskStateChange = ((com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnUploadTaskStateChange();
        C1C5V c1c5v = new C1C5V();
        c1c5v.LIZ.put("uploadTaskId", Integer.valueOf(it.getTaskId()));
        c1c5v.LIZ.put("state", "progressUpdate");
        c1c5v.LIZ.put("progress", Integer.valueOf(it.getProgress()));
        c1c5v.LIZ.put("totalBytesSent", Long.valueOf(it.getTotalBytesSent()));
        c1c5v.LIZ.put("totalBytesExpectedToSend", Long.valueOf(it.getTotalBytesExpectedToSend()));
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnUploadTaskStateChange, new BdpCpApiInvokeParam(c1c5v.LIZ)).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((CreatePreloadVideoTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
        OnPreloadVideoTaskChangeApiInvokeParamBuilder onPreloadVideoTaskChangeApiInvokeParamBuilderCreate = OnPreloadVideoTaskChangeApiInvokeParamBuilder.create();
        onPreloadVideoTaskChangeApiInvokeParamBuilderCreate.preloadId(Integer.valueOf(iIntValue));
        onPreloadVideoTaskChangeApiInvokeParamBuilderCreate.state("success");
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onPreloadVideoTaskChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().preloadId(it).state(\"success\").build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onPreloadVideoTaskChange", bdpCpApiInvokeParamBuild).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        CpDownloadService.DownloadState it = (CpDownloadService.DownloadState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((CreateDownloadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
        String apiOnDownloadTaskStateChange = ((CreateDownloadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnDownloadTaskStateChange();
        OnDownloadTaskStateChangeApiInvokeParamBuilder onDownloadTaskStateChangeApiInvokeParamBuilderCreate = OnDownloadTaskStateChangeApiInvokeParamBuilder.create();
        onDownloadTaskStateChangeApiInvokeParamBuilderCreate.state("progressUpdate");
        onDownloadTaskStateChangeApiInvokeParamBuilderCreate.downloadTaskId(Integer.valueOf(it.getTaskId()));
        onDownloadTaskStateChangeApiInvokeParamBuilderCreate.progress(Integer.valueOf((int) it.getProgress()));
        onDownloadTaskStateChangeApiInvokeParamBuilderCreate.totalBytesWritten(Long.valueOf(it.getTotalBytesWritten()));
        onDownloadTaskStateChangeApiInvokeParamBuilderCreate.totalBytesExpectedToWrite(Long.valueOf(it.getTotalBytesExpectedToWrite()));
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onDownloadTaskStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnDownloadTaskStateChange, bdpCpApiInvokeParamBuild).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        CpUploadService.UploadState it = (CpUploadService.UploadState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
        String apiOnUploadTaskStateChange = ((CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnUploadTaskStateChange();
        OnUploadTaskStateChangeApiInvokeParamBuilder onUploadTaskStateChangeApiInvokeParamBuilderCreate = OnUploadTaskStateChangeApiInvokeParamBuilder.create();
        onUploadTaskStateChangeApiInvokeParamBuilderCreate.uploadTaskId(Integer.valueOf(it.getTaskId()));
        onUploadTaskStateChangeApiInvokeParamBuilderCreate.state("progressUpdate");
        onUploadTaskStateChangeApiInvokeParamBuilderCreate.progress(Integer.valueOf(it.getProgress()));
        onUploadTaskStateChangeApiInvokeParamBuilderCreate.totalBytesSent(Long.valueOf(it.getTotalBytesSent()));
        onUploadTaskStateChangeApiInvokeParamBuilderCreate.totalBytesExpectedToSend(Long.valueOf(it.getTotalBytesExpectedToSend()));
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onUploadTaskStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnUploadTaskStateChange, bdpCpApiInvokeParamBuild).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        C2217561Bjz novelJS = (C2217561Bjz) obj;
        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
        String json = GsonProtectorUtils.toJson(((SearchNovelHelper) aLambdaS519S0200000_47.l1).LJIL, (C963770b4u) aLambdaS519S0200000_47.l0);
        WebView webView = novelJS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.renderMoreChapter(");
        sb.append(json);
        sb.append(')');
        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
        Lazy lazy = TranscodeLog.LIZ;
        if (TranscodeLog.LIZ()) {
            WebView webView2 = novelJS.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("console.log('renderMoreChapter:');console.log(");
            sb2.append(json);
            sb2.append(')');
            C2218071Bko.LIZ(webView2, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        AwemeUserInfoModel it = (AwemeUserInfoModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFollowState hasFollowed = ");
        sb.append(it.getHasFollowed());
        BdpLogger.i("AwemeUserCardController", StringBuilderCache.release(sb));
        ((AwemeUserCardController) aLambdaS519S0200000_47.l1).followState = it.getHasFollowed();
        ((Function1) aLambdaS519S0200000_47.l0).invoke(Boolean.valueOf(it.getHasFollowed()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        boolean zAreEqual;
        C2516309mo c2516309mo;
        LivePadPcTrace.AlogParamsBuilder alog = (LivePadPcTrace.AlogParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(alog, "$this$alog");
        alog.LIZLLL("PcPlayViewModel");
        alog.LIZLLL(((PlayType) aLambdaS519S0200000_47.l1).name());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("push打开直播，结果：");
        PushPcOpenLiveMessageResponse.Data data = ((PushPcOpenLiveMessageResponse) aLambdaS519S0200000_47.l0).b;
        if (data != null && (c2516309mo = data.a) != null) {
            zAreEqual = Intrinsics.areEqual(c2516309mo.b, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        sb.append(zAreEqual);
        alog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update user: ");
        sb.append(zBooleanValue);
        BdpLogger.i("AwemeUserCardView", StringBuilderCache.release(sb));
        AwemeUserModel awemeUserModel = (AwemeUserModel) aLambdaS519S0200000_47.l0;
        if (awemeUserModel.hasFixed) {
            ((AwemeUserCardView) aLambdaS519S0200000_47.l1).setFixed(awemeUserModel.fixed);
        }
        AwemeUserModel awemeUserModel2 = (AwemeUserModel) aLambdaS519S0200000_47.l0;
        if (awemeUserModel2.hasFixedPosition) {
            ((AwemeUserCardView) aLambdaS519S0200000_47.l1).setFixed(awemeUserModel2.fixedPosition);
        }
        BdpPool.runOnMain(new ALambdaS572S0200000_47((AwemeUserCardView) aLambdaS519S0200000_47.l1, (AwemeUserModel) aLambdaS519S0200000_47.l0, 40));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        C2516309mo c2516309mo;
        C2516309mo c2516309mo2;
        PushPcOpenLiveMessageResponse pushPcOpenLiveMessageResponse = (PushPcOpenLiveMessageResponse) obj;
        PushPcOpenLiveMessageResponse.Data data = pushPcOpenLiveMessageResponse.b;
        String str = null;
        if (data != null && (c2516309mo2 = data.a) != null) {
            str = c2516309mo2.c;
        }
        if (str != null && str.length() > 0) {
            ToastUtil.centerToast(str);
        }
        PushPcOpenLiveMessageResponse.Data data2 = pushPcOpenLiveMessageResponse.b;
        if (data2 != null && (c2516309mo = data2.a) != null && Intrinsics.areEqual(c2516309mo.b, Boolean.TRUE)) {
            ((PcPlayViewModel) aLambdaS519S0200000_47.l1).dl1(new C07HN(true, str));
            ((PcPlayViewModel) aLambdaS519S0200000_47.l1).bl1().LIZ(Unit.INSTANCE);
        } else {
            ((PcPlayViewModel) aLambdaS519S0200000_47.l1).dl1(new C07HN(false, str));
            ((PcPlayViewModel) aLambdaS519S0200000_47.l1).p.LIZJ(new C2517009mv());
        }
        LivePadPcTrace.LIZ(new ALambdaS519S0200000_47((PlayType) aLambdaS519S0200000_47.l0, pushPcOpenLiveMessageResponse, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        LynxViewBuilder $receiver = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
        BdpAppContext appContext = ((AnnieContainerContextService) aLambdaS519S0200000_47.l0).getAppContext();
        String str = ((AnnieContainerContextService.BdpAnnieXLynxModelBuilder) aLambdaS519S0200000_47.l1).LIZLLL;
        if (str == null) {
            str = "";
        }
        $receiver.registerModule("BdpApiLynxModule", BdpApiLynxModule.class, new C1C23(appContext, str));
        List<Behavior> behaviors = LynxEnv.inst().getBehaviors();
        Intrinsics.checkNotNullExpressionValue(behaviors, "inst().behaviors");
        final BdpAppContext appContext2 = ((AnnieContainerContextService) aLambdaS519S0200000_47.l0).getAppContext();
        final AnnieContainerContextService annieContainerContextService = (AnnieContainerContextService) aLambdaS519S0200000_47.l0;
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends C1C99>) behaviors, new C1C99(appContext2) { // from class: X.1C9A
            @Override // X.C1C99
            public final LynxUI<?> LIZ(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new BdpLynxMap(context, annieContainerContextService.getAppContext());
            }
        });
        final BdpAppContext appContext3 = ((AnnieContainerContextService) aLambdaS519S0200000_47.l0).getAppContext();
        final AnnieContainerContextService annieContainerContextService2 = (AnnieContainerContextService) aLambdaS519S0200000_47.l0;
        List listPlus2 = CollectionsKt___CollectionsKt.plus((Collection<? extends C1C99>) listPlus, new C1C99(appContext3) { // from class: X.1C9C
            @Override // X.C1C99
            public final LynxUI<?> LIZ(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new BdpLynxRtcRoom(context, annieContainerContextService2.getAppContext());
            }
        });
        Lazy lazy = BdpAnnieArgusControlUtil.LIZ;
        $receiver.setCustomBehaviorRegistry(new BehaviorRegistry((List<Behavior>) BdpAnnieArgusControlUtil.LIZ(((AnnieContainerContextService) aLambdaS519S0200000_47.l0).getAppContext().getAppInfo().getAppId(), listPlus2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        String errMsg;
        JSONObject json;
        CpDownloadService.DownloadResult it = (CpDownloadService.DownloadResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime = ((CreateDownloadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
            String apiOnDownloadTaskStateChange = ((CreateDownloadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnDownloadTaskStateChange();
            OnDownloadTaskStateChangeApiInvokeParamBuilder onDownloadTaskStateChangeApiInvokeParamBuilderCreate = OnDownloadTaskStateChangeApiInvokeParamBuilder.create();
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate.downloadTaskId(Integer.valueOf(it.getTaskId()));
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate.state("success");
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate.statusCode(it.getStatusCode());
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate.filePath(it.getFilePath());
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate.tempFilePath(it.getTempFilePath());
            RequestHeaders header = it.getHeader();
            if (header != null) {
                json = header.toJson();
            } else {
                json = null;
            }
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate.header(json);
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate.profile(it.getProfile());
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate.networkInfo(it.getNetworkInfo());
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onDownloadTaskStateChangeApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().apply {\n       …it.networkInfo) }.build()");
            apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnDownloadTaskStateChange, bdpCpApiInvokeParamBuild).build());
        } else {
            if (it.getThrowable() != null) {
                errMsg = AbsApiHandler.Companion.nativeExceptionExtraInfo(it.getThrowable());
            } else {
                errMsg = it.getErrMsg();
            }
            IApiRuntimeBase apiRuntime2 = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime2 = ((CreateDownloadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
            String apiOnDownloadTaskStateChange2 = ((CreateDownloadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnDownloadTaskStateChange();
            OnDownloadTaskStateChangeApiInvokeParamBuilder onDownloadTaskStateChangeApiInvokeParamBuilderCreate2 = OnDownloadTaskStateChangeApiInvokeParamBuilder.create();
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.downloadTaskId(Integer.valueOf(it.getTaskId()));
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.state("fail");
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.statusCode(it.getStatusCode());
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.errMsg(errMsg);
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.errNo(it.getErrNo());
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.errorCode(it.getErrCode());
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.errorType(it.getErrType());
            onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.networkInfo(it.getNetworkInfo());
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild2 = onDownloadTaskStateChangeApiInvokeParamBuilderCreate2.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild2, "create().apply {\n       …it.networkInfo) }.build()");
            apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, apiOnDownloadTaskStateChange2, bdpCpApiInvokeParamBuild2).build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        String errMsg;
        CpUploadService.UploadResult it = (CpUploadService.UploadResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(((CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).TAG, "uploadResult", it);
        if (it.isSuccess()) {
            IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime = ((CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
            String apiOnUploadTaskStateChange = ((CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnUploadTaskStateChange();
            OnUploadTaskStateChangeApiInvokeParamBuilder onUploadTaskStateChangeApiInvokeParamBuilderCreate = OnUploadTaskStateChangeApiInvokeParamBuilder.create();
            onUploadTaskStateChangeApiInvokeParamBuilderCreate.uploadTaskId(Integer.valueOf(it.getTaskId()));
            onUploadTaskStateChangeApiInvokeParamBuilderCreate.state("success");
            onUploadTaskStateChangeApiInvokeParamBuilderCreate.statusCode(it.getStatusCode());
            onUploadTaskStateChangeApiInvokeParamBuilderCreate.data(it.getBody());
            onUploadTaskStateChangeApiInvokeParamBuilderCreate.profile(it.getProfile());
            onUploadTaskStateChangeApiInvokeParamBuilderCreate.networkInfo(it.getNetworkInfo());
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onUploadTaskStateChangeApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().apply {\n       …(it.networkInfo)}.build()");
            apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnUploadTaskStateChange, bdpCpApiInvokeParamBuild).build());
        } else {
            if (it.getThrowable() != null) {
                errMsg = AbsApiHandler.Companion.nativeExceptionExtraInfo(it.getThrowable());
            } else {
                errMsg = it.getErrMsg();
            }
            IApiRuntimeBase apiRuntime2 = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime2 = ((CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
            String apiOnUploadTaskStateChange2 = ((CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnUploadTaskStateChange();
            OnUploadTaskStateChangeApiInvokeParamBuilder onUploadTaskStateChangeApiInvokeParamBuilderCreate2 = OnUploadTaskStateChangeApiInvokeParamBuilder.create();
            onUploadTaskStateChangeApiInvokeParamBuilderCreate2.uploadTaskId(Integer.valueOf(it.getTaskId()));
            onUploadTaskStateChangeApiInvokeParamBuilderCreate2.state("fail");
            onUploadTaskStateChangeApiInvokeParamBuilderCreate2.statusCode(it.getStatusCode());
            onUploadTaskStateChangeApiInvokeParamBuilderCreate2.errMsg(errMsg);
            onUploadTaskStateChangeApiInvokeParamBuilderCreate2.errNo(it.getErrNo());
            onUploadTaskStateChangeApiInvokeParamBuilderCreate2.errorCode(it.getErrCode());
            onUploadTaskStateChangeApiInvokeParamBuilderCreate2.errorType(it.getErrType());
            onUploadTaskStateChangeApiInvokeParamBuilderCreate2.networkInfo(it.getNetworkInfo());
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild2 = onUploadTaskStateChangeApiInvokeParamBuilderCreate2.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild2, "create().apply {\n       …(it.networkInfo)}.build()");
            apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, apiOnUploadTaskStateChange2, bdpCpApiInvokeParamBuild2).build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        String strOptString;
        Boolean bool = (Boolean) obj;
        if (SearchWebTranscodingOptimizeEnableAB.LIZ() && !((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).d.LJIILL && bool.booleanValue()) {
            ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l0).bl1();
            ((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).d.LJIL = false;
            ALog.d("search_bullet", "SearchSynthesisBulletActivity.initOuterContainer: 318  tempTranscodeOff = true");
            ((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).d.LJIIL = true;
            C2218641Blj.LJIILLIIL(3208, "加载超时");
            final String strLIZLLL = ((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).d.LIZLLL();
            final String str = "";
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            JSONObject jSONObject = ((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).d.LJIIIZ;
            if (jSONObject != null && (strOptString = jSONObject.optString("search_id")) != null) {
                str = strOptString;
            }
            Task.call(new Callable() { // from class: X.0H5F
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("url", strLIZLLL);
                        jSONObject2.put("search_id", str);
                        jSONObject2.put("os", "android");
                        jSONObject2.put("app_name", AppContextManager.INSTANCE.getAppName());
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("transcoding_time_out", jSONObject2, "com.ss.android.ugc.aweme.bullet.transcode.TranscodeMobHelper", "com.ss.android.ugc.aweme.bullet.transcode.TranscodeMobHelper$mobTranscodingTimeout$1", "call", "()V", "0");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeMobHelper$mobTranscodingTimeout$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return Unit.INSTANCE;
                }
            }, ThreadPoolHelper.getBackgroundExecutor());
            String str2 = ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l0).i;
            if (str2 != null) {
                ((SearchSynthesisBulletActivity) aLambdaS519S0200000_47.l1).e.getClass();
                C2218291BlA.LJIJJ(0, 2, str2, "原网页加载超时，转码失败");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        String strLIZ;
        String str;
        Response transcodeResp = (Response) obj;
        Intrinsics.checkNotNullParameter(transcodeResp, "transcodeResp");
        InputStream inputStreamProvideInputStream = transcodeResp.provideInputStream();
        if (inputStreamProvideInputStream != null) {
            strLIZ = C1217340hft.LIZ(inputStreamProvideInputStream);
        } else {
            strLIZ = null;
        }
        String str2 = ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).i;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        boolean zIsSucceed = transcodeResp.isSucceed();
        String str4 = ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).j;
        if (str4 != null) {
            str3 = str4;
        }
        C2217871BkU.LIZ("common", str2, str3, zIsSucceed);
        if (transcodeResp.isSucceed() && inputStreamProvideInputStream != null && strLIZ != null && !((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).el1()) {
            ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).Yk1();
            WebView webView = (WebView) aLambdaS519S0200000_47.l0;
            if (webView != null) {
                webView.evaluateJavascript(strLIZ, null);
            }
            if (!SearchWebTranscodingOptimizeEnableAB.LIZ()) {
                ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).g.postValue(Boolean.TRUE);
            }
        } else {
            if (!SearchWebTranscodingOptimizeEnableAB.LIZ()) {
                ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).g.postValue(Boolean.FALSE);
                ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).bl1();
            }
            if (!transcodeResp.isSucceed() && (str = ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).i) != null) {
                C2218291BlA.LIZ.getClass();
                C2218291BlA.LJIJJ(0, 6, str, "转码脚本下载失败，转码失败");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        String str;
        Response novelResp = (Response) obj;
        Intrinsics.checkNotNullParameter(novelResp, "novelResp");
        String str2 = ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).i;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        boolean zIsSucceed = novelResp.isSucceed();
        String str4 = ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).j;
        if (str4 != null) {
            str3 = str4;
        }
        C2217871BkU.LIZ("novel", str2, str3, zIsSucceed);
        InputStream inputStreamProvideInputStream = novelResp.provideInputStream();
        if (novelResp.isSucceed() && inputStreamProvideInputStream != null && !((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).el1()) {
            String strLIZ = C1217340hft.LIZ(inputStreamProvideInputStream);
            if (strLIZ != null) {
                String str5 = ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).i;
                if (str5 != null) {
                    C2218291BlA.LIZ.getClass();
                    C2218291BlA.LJJ(0, str5, "fe_script_transcode", true);
                }
                WebView webView = (WebView) aLambdaS519S0200000_47.l0;
                if (webView != null) {
                    webView.evaluateJavascript(strLIZ, null);
                }
                SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1;
                String strLIZIZ = GeckoFetcher.Normal.LIZIZ();
                RequestParams requestParams = new RequestParams(null, 1, null);
                requestParams.setChannel("search_web_optimization_common");
                requestParams.setBundle("common_script/dist/index.js");
                synthesisTranscodeViewModel.Zk1(strLIZIZ, requestParams, new ALambdaS519S0200000_47((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1, (WebView) aLambdaS519S0200000_47.l0, 25));
            }
        } else {
            ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).bl1();
            if (!novelResp.isSucceed() && (str = ((SynthesisTranscodeViewModel) aLambdaS519S0200000_47.l1).i) != null) {
                C2218291BlA.LIZ.getClass();
                C2218291BlA.LJIJJ(0, 6, str, "转码脚本下载失败，转码失败");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        if (!C342801Ep.LIZ) {
            C2222011BrA.LIZ.getClass();
            C2222011BrA.LJFF = 0.0d;
            DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS519S0200000_47.l1;
            IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
            diskManagerActivity.X3("all");
            ((HandlerThread) aLambdaS519S0200000_47.l0).quit();
            ((DiskManagerActivity) aLambdaS519S0200000_47.l1).o4().setText("0KB");
            DiskManagerActivity diskManagerActivity2 = (DiskManagerActivity) aLambdaS519S0200000_47.l1;
            diskManagerActivity2.a4((DuxButton) diskManagerActivity2.p.getValue(), false);
        } else if (((DiskManagerActivity) aLambdaS519S0200000_47.l1).y1) {
            DiskManagerActivity diskManagerActivity3 = (DiskManagerActivity) aLambdaS519S0200000_47.l1;
            IStorageManagerService iStorageManagerService2 = DiskManagerActivity.v2;
            diskManagerActivity3.X3("all");
            ((HandlerThread) aLambdaS519S0200000_47.l0).quit();
            ((DiskManagerActivity) aLambdaS519S0200000_47.l1).X4(C2222011BrA.LIZ);
            ((DiskManagerActivity) aLambdaS519S0200000_47.l1).b1 = false;
        } else {
            C2222011BrA.LIZ.getClass();
            C2222011BrA.LJFF = 0.0d;
            DiskManagerActivity diskManagerActivity4 = (DiskManagerActivity) aLambdaS519S0200000_47.l1;
            IStorageManagerService iStorageManagerService3 = DiskManagerActivity.v2;
            diskManagerActivity4.X3("all");
            ((HandlerThread) aLambdaS519S0200000_47.l0).quit();
            ((DiskManagerActivity) aLambdaS519S0200000_47.l1).o4().setText("0KB");
            DiskManagerActivity diskManagerActivity5 = (DiskManagerActivity) aLambdaS519S0200000_47.l1;
            diskManagerActivity5.a4((DuxButton) diskManagerActivity5.p.getValue(), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        Integer num = (Integer) obj;
        ((BdpTTWebNativeComponentPluginManager) aLambdaS519S0200000_47.l1).LJIIIZ("onPluginDestroy");
        String str = ((BdpTTWebNativeComponentPluginManager) aLambdaS519S0200000_47.l1).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Lifecycle] destroy plugin：");
        sb.append(((C1CCF) aLambdaS519S0200000_47.l0).LIZIZ);
        sb.append(", type: ");
        sb.append(((C1CCF) aLambdaS519S0200000_47.l0).LIZLLL);
        sb.append(", requestId: ");
        sb.append(num);
        sb.append(", isPreCreate: ");
        sb.append(((C1CCF) aLambdaS519S0200000_47.l0).LJ);
        sb.append(", isDomUsed: ");
        sb.append(((C1CCF) aLambdaS519S0200000_47.l0).LJI);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (num != null) {
            BdpTTWebNativeComponentPluginManager bdpTTWebNativeComponentPluginManager = (BdpTTWebNativeComponentPluginManager) aLambdaS519S0200000_47.l1;
            num.intValue();
            bdpTTWebNativeComponentPluginManager.LJIILLIIL(num.intValue());
        }
        ((BdpTTWebNativeComponentPluginManager) aLambdaS519S0200000_47.l1).LIZIZ.remove(((C1CCF) aLambdaS519S0200000_47.l0).LIZIZ);
        if (TTVideoPreCreateSurface.INSTANCE.isEnableOptPreCreatePluginDestroy()) {
            ((BdpTTWebNativeComponentPluginManager) aLambdaS519S0200000_47.l1).LJI.remove(((C1CCF) aLambdaS519S0200000_47.l0).LIZJ);
            ((BdpTTWebNativeComponentPluginManager) aLambdaS519S0200000_47.l1).LJII.remove(((C1CCF) aLambdaS519S0200000_47.l0).LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        final C2221481BqJ c2221481BqJLIZ;
        String strRelease;
        File file = (File) obj;
        String parent = file.getParent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getName());
        sb.append(".gkfsf");
        File file2 = new File(parent, StringBuilderCache.release(sb));
        boolean z = true;
        try {
            C1561060qcH c1561060qcH = GeckoFileSystem.LJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start to transfer from ");
            sb2.append(file);
            GeckoLogger.LIZIZ("gkfs-debug-tag", c1561060qcH.LIZJ(c1561060qcH.LIZ.incrementAndGet(), "GeckoFileSystem", StringBuilderCache.release(sb2)));
            UtilsKt.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('.');
            sb3.append(FilesKt__UtilsKt.getExtension(file));
            strRelease = StringBuilderCache.release(sb3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.GeckoFileSystem$store$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1561060qcH c1561060qcH2 = GeckoFileSystem.LJ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("error occur in transfer ");
            sb4.append(file);
            sb4.append(": ");
            sb4.append(th.getMessage());
            C1561060qcH.LIZIZ(c1561060qcH2, "GeckoFileSystem", StringBuilderCache.release(sb4), th, true, 4);
            c2221481BqJLIZ = C2221451BqG.LIZ(file, file2, th, GkFSError.STORE_GENERIC_ERROR);
        }
        if (!ArraysKt___ArraysKt.contains(GeckoFileSystem.LIZ, strRelease)) {
            if ((!((List) aLambdaS519S0200000_47.l0).isEmpty()) && !((List) aLambdaS519S0200000_47.l0).contains(strRelease)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append(" not in allowExt list!");
                throw new IllegalStateException(StringBuilderCache.release(sb5));
            }
            if (file.exists()) {
                c2221481BqJLIZ = GeckoFileSystem.LJ(file, file2);
                ((List) aLambdaS519S0200000_47.l1).add(c2221481BqJLIZ);
                if (!c2221481BqJLIZ.LIZJ.LIZ.LIZ || !c2221481BqJLIZ.LIZLLL.LIZJ.LIZ) {
                    z = false;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                C1561060qcH c1561060qcH3 = GeckoFileSystem.LJ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("finish transferring ");
                sb6.append(c2221481BqJLIZ.LIZIZ.getAbsolutePath());
                sb6.append(", result=");
                sb6.append(z);
                C1561060qcH.LIZ(c1561060qcH3, "GeckoFileSystem", StringBuilderCache.release(sb6), 0, true, 4);
                GkFSExecutor.LIZ(new Runnable() { // from class: X.1BqT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2221351Bq6.LIZIZ(c2221481BqJLIZ);
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IOException("origin file not exists");
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(strRelease);
        sb7.append(" in exclude list!");
        throw new IllegalStateException(StringBuilderCache.release(sb7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        String errMsg;
        CpUploadService.UploadResult it = (CpUploadService.UploadResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(((com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).LIZIZ, "uploadResult", it);
        if (it.isSuccess()) {
            IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime = ((com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
            String apiOnUploadTaskStateChange = ((com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnUploadTaskStateChange();
            C1C5V c1c5v = new C1C5V();
            c1c5v.LIZ.put("uploadTaskId", Integer.valueOf(it.getTaskId()));
            c1c5v.LIZ.put("state", "success");
            c1c5v.LIZ.put("statusCode", it.getStatusCode());
            c1c5v.LIZ.put("data", it.getBody());
            c1c5v.LIZ.put("profile", it.getProfile());
            c1c5v.LIZ.put("networkInfo", it.getNetworkInfo());
            apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnUploadTaskStateChange, new BdpCpApiInvokeParam(c1c5v.LIZ)).build());
        } else {
            if (it.getThrowable() != null) {
                errMsg = AbsApiHandler.Companion.nativeExceptionExtraInfo(it.getThrowable());
            } else {
                errMsg = it.getErrMsg();
            }
            IApiRuntimeBase apiRuntime2 = ((ApiInvokeInfo) aLambdaS519S0200000_47.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime2 = ((com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getCurrentApiRuntime();
            String apiOnUploadTaskStateChange2 = ((com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler) aLambdaS519S0200000_47.l1).getApiOnUploadTaskStateChange();
            C1C5V c1c5v2 = new C1C5V();
            c1c5v2.LIZ.put("uploadTaskId", Integer.valueOf(it.getTaskId()));
            c1c5v2.LIZ.put("state", "fail");
            c1c5v2.LIZ.put("statusCode", it.getStatusCode());
            c1c5v2.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
            c1c5v2.LIZ.put("errNo", it.getErrNo());
            c1c5v2.LIZ.put("errorCode", it.getErrCode());
            c1c5v2.LIZ.put("errorType", it.getErrType());
            c1c5v2.LIZ.put("networkInfo", it.getNetworkInfo());
            apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, apiOnUploadTaskStateChange2, new BdpCpApiInvokeParam(c1c5v2.LIZ)).build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS519S0200000_47 aLambdaS519S0200000_47, Object obj) {
        Float fValueOf;
        Float fValueOf2;
        Integer numValueOf;
        Float fValueOf3;
        Float fValueOf4;
        Float fValueOf5;
        Float fValueOf6;
        Float fValueOf7;
        Float fValueOf8;
        Float fValueOf9;
        Integer numValueOf2;
        Float fValueOf10;
        Float fValueOf11;
        Float fValueOf12;
        Float fValueOf13;
        float fFloatValue;
        float fFloatValue2;
        int iIntValue;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        float fFloatValue8;
        float fFloatValue9;
        float fFloatValue10;
        int iIntValue2;
        float fFloatValue11;
        float fFloatValue12;
        float fFloatValue13;
        float fFloatValue14;
        C2223141Bsz c2223141Bsz = (C2223141Bsz) obj;
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getFontSize()).intValue() >= 0) {
            fValueOf = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r1.intValue()));
        } else {
            fValueOf = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getLineSpace()).intValue() >= 0) {
            fValueOf2 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r1.intValue()));
        } else {
            fValueOf2 = null;
        }
        String fontColor = ((RenderConfig) aLambdaS519S0200000_47.l0).getFontColor();
        if ((!StringsKt__StringsKt.isBlank(fontColor)) && fontColor != null) {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor));
        } else {
            numValueOf = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getTitleFontSize()).intValue() >= 0) {
            fValueOf3 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r1.intValue()));
        } else {
            fValueOf3 = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getParagraphSpace()).intValue() >= 0) {
            fValueOf4 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r1.intValue()));
        } else {
            fValueOf4 = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getTitleLineSpace()).intValue() >= 0) {
            fValueOf5 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r1.intValue()));
        } else {
            fValueOf5 = null;
        }
        String contentErrorIcon = ((RenderConfig) aLambdaS519S0200000_47.l0).getContentErrorIcon();
        if (!(!StringsKt__StringsKt.isBlank(contentErrorIcon))) {
            contentErrorIcon = null;
        }
        String contentErrorTitle = ((RenderConfig) aLambdaS519S0200000_47.l0).getContentErrorTitle();
        if (!(!StringsKt__StringsKt.isBlank(contentErrorTitle))) {
            contentErrorTitle = null;
        }
        String contentErrorDesc = ((RenderConfig) aLambdaS519S0200000_47.l0).getContentErrorDesc();
        if (!(!StringsKt__StringsKt.isBlank(contentErrorDesc))) {
            contentErrorDesc = null;
        }
        String contentErrorBtnText = ((RenderConfig) aLambdaS519S0200000_47.l0).getContentErrorBtnText();
        if (!(!StringsKt__StringsKt.isBlank(contentErrorBtnText))) {
            contentErrorBtnText = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getUnlockMaskHeight()).intValue() > 0) {
            fValueOf6 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r5.intValue()));
        } else {
            fValueOf6 = null;
        }
        String unlockMaskText = ((RenderConfig) aLambdaS519S0200000_47.l0).getUnlockMaskText();
        if (!(!StringsKt__StringsKt.isBlank(unlockMaskText))) {
            unlockMaskText = null;
        }
        String unlockMaskIcon = ((RenderConfig) aLambdaS519S0200000_47.l0).getUnlockMaskIcon();
        if (!(!StringsKt__StringsKt.isBlank(unlockMaskIcon))) {
            unlockMaskIcon = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getUnlockMaskTextBottomOffset()).intValue() >= 0) {
            fValueOf7 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r6.intValue()));
        } else {
            fValueOf7 = null;
        }
        String freeWordsUnlockMaskBlurImage = ((RenderConfig) aLambdaS519S0200000_47.l0).getFreeWordsUnlockMaskBlurImage();
        if (!(!StringsKt__StringsKt.isBlank(freeWordsUnlockMaskBlurImage))) {
            freeWordsUnlockMaskBlurImage = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getFreeWordsUnlockMaskHorizontalMinHeight()).intValue() > 0) {
            fValueOf8 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r6.intValue()));
        } else {
            fValueOf8 = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getFreeWordsUnlockMaskVerticalMinHeight()).intValue() > 0) {
            fValueOf9 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r6.intValue()));
        } else {
            fValueOf9 = null;
        }
        String freeWordsUnlockMaskText = ((RenderConfig) aLambdaS519S0200000_47.l0).getFreeWordsUnlockMaskText();
        if (!(!StringsKt__StringsKt.isBlank(freeWordsUnlockMaskText))) {
            freeWordsUnlockMaskText = null;
        }
        String freeWordsUnlockMaskIcon = ((RenderConfig) aLambdaS519S0200000_47.l0).getFreeWordsUnlockMaskIcon();
        if (!(!StringsKt__StringsKt.isBlank(freeWordsUnlockMaskIcon))) {
            freeWordsUnlockMaskIcon = null;
        }
        String backgroundColor = ((RenderConfig) aLambdaS519S0200000_47.l0).getBackgroundColor();
        if ((!StringsKt__StringsKt.isBlank(backgroundColor)) && backgroundColor != null) {
            numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor));
        } else {
            numValueOf2 = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getPaddingTop()).intValue() >= 0) {
            fValueOf10 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r11.intValue()));
        } else {
            fValueOf10 = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getPaddingRight()).intValue() >= 0) {
            fValueOf11 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r11.intValue()));
        } else {
            fValueOf11 = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getPaddingBottom()).intValue() >= 0) {
            fValueOf12 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r11.intValue()));
        } else {
            fValueOf12 = null;
        }
        if (Integer.valueOf(((RenderConfig) aLambdaS519S0200000_47.l0).getPaddingLeft()).intValue() >= 0) {
            fValueOf13 = Float.valueOf(UIUtils.dip2Px(((Reader) aLambdaS519S0200000_47.l1).getContext(), r11.intValue()));
        } else {
            fValueOf13 = null;
        }
        boolean nativeBackBtn = ((RenderConfig) aLambdaS519S0200000_47.l0).getNativeBackBtn();
        if (c2223141Bsz != null) {
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = c2223141Bsz.LIZLLL;
            }
            if (fValueOf2 != null) {
                fFloatValue2 = fValueOf2.floatValue();
            } else {
                fFloatValue2 = c2223141Bsz.LJ;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = c2223141Bsz.LJFF;
            }
            if (fValueOf3 != null) {
                fFloatValue3 = fValueOf3.floatValue();
            } else {
                fFloatValue3 = c2223141Bsz.LJI;
            }
            if (fValueOf4 != null) {
                fFloatValue4 = fValueOf4.floatValue();
            } else {
                fFloatValue4 = c2223141Bsz.LJII;
            }
            if (fValueOf5 != null) {
                fFloatValue5 = fValueOf5.floatValue();
            } else {
                fFloatValue5 = c2223141Bsz.LJIIIIZZ;
            }
            if (fValueOf3 != null) {
                fFloatValue6 = fValueOf3.floatValue();
            } else {
                fFloatValue6 = c2223141Bsz.LJI;
            }
            float f = fFloatValue6 * 2;
            if (contentErrorIcon == null) {
                contentErrorIcon = c2223141Bsz.LJIILLIIL;
            }
            if (contentErrorTitle == null) {
                contentErrorTitle = c2223141Bsz.LJIIZILJ;
            }
            if (contentErrorDesc == null) {
                contentErrorDesc = c2223141Bsz.LJIJ;
            }
            if (contentErrorBtnText == null) {
                contentErrorBtnText = c2223141Bsz.LJIJI;
            }
            if (fValueOf6 != null) {
                fFloatValue7 = fValueOf6.floatValue();
            } else {
                fFloatValue7 = c2223141Bsz.LJIJJ;
            }
            if (unlockMaskText == null) {
                unlockMaskText = c2223141Bsz.LJIJJLI;
            }
            if (unlockMaskIcon == null) {
                unlockMaskIcon = c2223141Bsz.LJIL;
            }
            if (fValueOf7 != null) {
                fFloatValue8 = fValueOf7.floatValue();
            } else {
                fFloatValue8 = c2223141Bsz.LJJ;
            }
            if (freeWordsUnlockMaskBlurImage == null) {
                freeWordsUnlockMaskBlurImage = c2223141Bsz.LJJI;
            }
            if (fValueOf8 != null) {
                fFloatValue9 = fValueOf8.floatValue();
            } else {
                fFloatValue9 = c2223141Bsz.LJJIFFI;
            }
            if (fValueOf9 != null) {
                fFloatValue10 = fValueOf9.floatValue();
            } else {
                fFloatValue10 = c2223141Bsz.LJJII;
            }
            if (freeWordsUnlockMaskText == null) {
                freeWordsUnlockMaskText = c2223141Bsz.LJJIII;
            }
            if (freeWordsUnlockMaskIcon == null) {
                freeWordsUnlockMaskIcon = c2223141Bsz.LJJIIJ;
            }
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            } else {
                iIntValue2 = c2223141Bsz.LJIIIZ;
            }
            if (fValueOf10 != null) {
                fFloatValue11 = fValueOf10.floatValue();
            } else {
                fFloatValue11 = c2223141Bsz.LJIIJ;
            }
            if (fValueOf11 != null) {
                fFloatValue12 = fValueOf11.floatValue();
            } else {
                fFloatValue12 = c2223141Bsz.LJIIJJI;
            }
            if (fValueOf12 != null) {
                fFloatValue13 = fValueOf12.floatValue();
            } else {
                fFloatValue13 = c2223141Bsz.LJIIL;
            }
            if (fValueOf13 != null) {
                fFloatValue14 = fValueOf13.floatValue();
            } else {
                fFloatValue14 = c2223141Bsz.LJIILIIL;
            }
            NativeComponentService.RenderType renderType = ((Reader) aLambdaS519S0200000_47.l1).getRenderType();
            if (renderType == null) {
                renderType = c2223141Bsz.LJJIJIL;
            }
            return C2223141Bsz.LIZ(c2223141Bsz, 0.0f, 0.0f, fFloatValue, fFloatValue2, iIntValue, fFloatValue3, fFloatValue4, fFloatValue5, iIntValue2, fFloatValue11, fFloatValue12, fFloatValue13, fFloatValue14, ((RenderConfig) aLambdaS519S0200000_47.l0).getRaw(), contentErrorIcon, contentErrorTitle, contentErrorDesc, contentErrorBtnText, fFloatValue7, unlockMaskText, unlockMaskIcon, fFloatValue8, freeWordsUnlockMaskBlurImage, fFloatValue9, fFloatValue10, freeWordsUnlockMaskText, freeWordsUnlockMaskIcon, f, renderType, nativeBackBtn, -536838137, 37);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(RenderConfig renderConfig, Reader reader, int i) {
        super(1);
        this.$t = i;
        this.l0 = renderConfig;
        this.l1 = reader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(DuxAlertDialog duxAlertDialog, DuxAlertDialogBuilder duxAlertDialogBuilder, int i) {
        super(1);
        this.$t = i;
        this.l0 = duxAlertDialog;
        this.l1 = duxAlertDialogBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(AwemeUserModel awemeUserModel, AwemeUserCardView awemeUserCardView, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeUserModel;
        this.l1 = awemeUserCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(ApiInvokeInfo apiInvokeInfo, CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createPreloadVideoTaskApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(AnnieContainerContextService annieContainerContextService, AnnieContainerContextService.BdpAnnieXLynxModelBuilder bdpAnnieXLynxModelBuilder, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieContainerContextService;
        this.l1 = bdpAnnieXLynxModelBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(SynthesisTranscodeViewModel synthesisTranscodeViewModel, SearchSynthesisBulletActivity searchSynthesisBulletActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = synthesisTranscodeViewModel;
        this.l1 = searchSynthesisBulletActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(ApiInvokeInfo apiInvokeInfo, com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler createUploadTaskApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createUploadTaskApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS519S0200000_47(StyleController styleController, DuxAlertDialogBuilder duxAlertDialogBuilder, int i) {
        super(1);
        this.$t = i;
        this.l0 = styleController;
        this.l1 = duxAlertDialogBuilder;
    }
}
