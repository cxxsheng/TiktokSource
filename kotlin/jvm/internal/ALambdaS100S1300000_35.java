package kotlin.jvm.internal;

import X.C1793800wff;
import X.C1793810wfg;
import X.InterfaceC1762590vrK;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.util.Log;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiEffectController;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import com.ss.android.vesdk.lens.VETaintSceneDetectParams;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.video.utils.VideoLogger;
import com.tt.miniapp.webbridge.ComponentIDCreator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes30.dex */
public class ALambdaS100S1300000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    public static void android_hardware_camera2_CameraManager_fork_by_transmit_openCamera$0(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        if (stateCallback != null) {
            CallbackContextCarrier.captureAndSet(stateCallback);
        }
        com_bytedance_bpea_entry_api_camera_Camera2Entry$Companion$openCamera$1_1949913149_android_hardware_camera2_CameraManager_openCamera$1(cameraManager, str, stateCallback, handler);
    }

    public static void com_bytedance_bpea_entry_api_camera_Camera2Entry$Companion$openCamera$1_1949913149_android_hardware_camera2_CameraManager_openCamera$1(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        if (HeliosOptimize.shouldSkip(100206, cameraManager)) {
            cameraManager.openCamera(str, stateCallback, handler);
            return;
        }
        Object[] objArr = {str, stateCallback, handler};
        if (HeliosOptimize.shouldSkip(100206, cameraManager, objArr)) {
            cameraManager.openCamera(str, stateCallback, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(1949913149);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            cameraManager.openCamera(str, stateCallback, handler);
            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, null, extraInfo, true);
        }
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS100S1300000_35 aLambdaS100S1300000_35) throws CameraAccessException {
        android_hardware_camera2_CameraManager_fork_by_transmit_openCamera$0((CameraManager) aLambdaS100S1300000_35.l3, aLambdaS100S1300000_35.s0, (CameraDevice.StateCallback) aLambdaS100S1300000_35.l1, (Handler) aLambdaS100S1300000_35.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS100S1300000_35 aLambdaS100S1300000_35) {
        VEBaseRecorderLensParams vEBaseRecorderLensParams = (VEBaseRecorderLensParams) aLambdaS100S1300000_35.l1;
        ((VETaintSceneDetectParams) vEBaseRecorderLensParams).modelPath = aLambdaS100S1300000_35.s0;
        ((BizApiEffectController) aLambdaS100S1300000_35.l3).LJJLJ(vEBaseRecorderLensParams.algorithmFlag);
        int iAddAlgorithm = ((InterfaceC1762590vrK) aLambdaS100S1300000_35.l2).addAlgorithm((VEBaseRecorderLensParams) aLambdaS100S1300000_35.l1);
        BizApiEffectController bizApiEffectController = (BizApiEffectController) aLambdaS100S1300000_35.l3;
        VEBaseRecorderLensParams vEBaseRecorderLensParams2 = (VEBaseRecorderLensParams) aLambdaS100S1300000_35.l1;
        bizApiEffectController.LJIIL.put(Integer.valueOf(vEBaseRecorderLensParams2.algorithmFlag), Integer.valueOf(iAddAlgorithm));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS100S1300000_35 aLambdaS100S1300000_35) throws JSONException {
        ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponentV1;
        InsertVideoPlayerApiHandler.Companion companion = InsertVideoPlayerApiHandler.Companion;
        ConcurrentHashMap<Integer, String> firstVideoIdMap = companion.getFirstVideoIdMap();
        Integer numValueOf = Integer.valueOf(((C1793810wfg) aLambdaS100S1300000_35.l2).LIZ.webViewId);
        String str = companion.getFirstVideoIdMap().get(Integer.valueOf(((C1793810wfg) aLambdaS100S1300000_35.l2).LIZ.webViewId));
        if (str == null) {
            str = ((C1793810wfg) aLambdaS100S1300000_35.l2).LIZ.videoId;
        }
        Intrinsics.checkNotNullExpressionValue(str, "firstVideoIdMap[paramPar…aramParser.params.videoId");
        firstVideoIdMap.put(numValueOf, str);
        TTVideoPrerender tTVideoPrerender = TTVideoPrerender.INSTANCE;
        BdpAppContext context = ((InsertVideoPlayerApiHandler) aLambdaS100S1300000_35.l3).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Pair<Boolean, String> pairIsPreRendered = tTVideoPrerender.isPreRendered(context, ((ApiInvokeInfo) aLambdaS100S1300000_35.l1).getJsonParams().toJson());
        String str2 = "";
        if (pairIsPreRendered.getFirst().booleanValue()) {
            try {
                ((NativeComponentService) ((InsertVideoPlayerApiHandler) aLambdaS100S1300000_35.l3).getContext().getService(NativeComponentService.class)).updateComponentV1(pairIsPreRendered.getSecond(), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS100S1300000_35.l1).getJsonParams().toJson()));
                ((InsertVideoPlayerApiHandler) aLambdaS100S1300000_35.l3).callbackOk();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.InsertVideoPlayerApiHandler$handleApi$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update prerender component error: ");
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                VideoLogger.logOrThrow("InsertVideoPlayerApiHandler", StringBuilderCache.release(sb));
                InsertVideoPlayerApiHandler insertVideoPlayerApiHandler = (InsertVideoPlayerApiHandler) aLambdaS100S1300000_35.l3;
                String message2 = e.getMessage();
                if (message2 != null) {
                    str2 = message2;
                }
                insertVideoPlayerApiHandler.callbackUnknownError(str2);
            }
        } else {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("videoId: ");
                sb2.append(aLambdaS100S1300000_35.s0);
                sb2.append(", start create component");
                VideoLogger.i("InsertVideoPlayerApiHandler", StringBuilderCache.release(sb2));
                NativeComponentService nativeComponentService = (NativeComponentService) ((InsertVideoPlayerApiHandler) aLambdaS100S1300000_35.l3).getContext().getService(NativeComponentService.class);
                NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.VIDEO;
                nativeComponentService.setComponentExperiment(nativeComponent, ((ApiInvokeInfo) aLambdaS100S1300000_35.l1).getJsonParams().toJson());
                String videoPlayerId = ((C1793810wfg) aLambdaS100S1300000_35.l2).LIZ.videoId;
                if (!nativeComponentService.isComponentExperiment(nativeComponent)) {
                    extendDataFetchResultCreateComponentV1 = nativeComponentService.createComponent(((C1793810wfg) aLambdaS100S1300000_35.l2).LIZ.webViewId, UGCMonitor.TYPE_VIDEO, ComponentIDCreator.create(), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS100S1300000_35.l1).getJsonParams().toJson()), null);
                    BaseAppComponent data = extendDataFetchResultCreateComponentV1.getData();
                    if (data != null) {
                        if (videoPlayerId != null && videoPlayerId.length() != 0) {
                            Intrinsics.checkNotNullExpressionValue(videoPlayerId, "videoPlayerId");
                            nativeComponentService.addEmbedIdToViewIdMap(videoPlayerId, data.getComponentId());
                        } else {
                            nativeComponentService.addEmbedIdToViewIdMap(String.valueOf(data.getComponentId()), data.getComponentId());
                        }
                    }
                } else {
                    Intrinsics.checkNotNullExpressionValue(videoPlayerId, "videoPlayerId");
                    extendDataFetchResultCreateComponentV1 = nativeComponentService.createComponentV1(videoPlayerId, ((C1793810wfg) aLambdaS100S1300000_35.l2).LIZ.webViewId, nativeComponent, ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS100S1300000_35.l1).getJsonParams().toJson()));
                }
                BaseAppComponent data2 = extendDataFetchResultCreateComponentV1.getData();
                if (extendDataFetchResultCreateComponentV1.isSuccess() && data2 != null) {
                    InsertVideoPlayerApiHandler insertVideoPlayerApiHandler2 = (InsertVideoPlayerApiHandler) aLambdaS100S1300000_35.l3;
                    C1793800wff c1793800wff = new C1793800wff();
                    c1793800wff.LIZ.put("videoId", String.valueOf(data2.getComponentId()));
                    insertVideoPlayerApiHandler2.callbackOk(c1793800wff.LIZ);
                } else {
                    InsertVideoPlayerApiHandler insertVideoPlayerApiHandler3 = (InsertVideoPlayerApiHandler) aLambdaS100S1300000_35.l3;
                    String errMsg = extendDataFetchResultCreateComponentV1.getErrMsg();
                    if (errMsg != null) {
                        str2 = errMsg;
                    }
                    insertVideoPlayerApiHandler3.callbackInternalError(str2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.vi.InsertVideoPlayerApiHandler$handleApi$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("InsertVideoPlayerApiHandler");
                sb3.append(Log.getStackTraceString(e2));
                DebugUtil.logOrThrow("InsertVideoPlayerApiHandler", StringBuilderCache.release(sb3));
                InsertVideoPlayerApiHandler insertVideoPlayerApiHandler4 = (InsertVideoPlayerApiHandler) aLambdaS100S1300000_35.l3;
                String stackTraceString = Log.getStackTraceString(e2);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(e)");
                insertVideoPlayerApiHandler4.callbackUnknownError(stackTraceString);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S1300000_35(C1793810wfg c1793810wfg, InsertVideoPlayerApiHandler insertVideoPlayerApiHandler, ApiInvokeInfo apiInvokeInfo, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1793810wfg;
        this.l3 = insertVideoPlayerApiHandler;
        this.l1 = apiInvokeInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S1300000_35(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler, int i) {
        super(0);
        this.$t = i;
        this.l3 = cameraManager;
        this.s0 = str;
        this.l1 = stateCallback;
        this.l2 = handler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S1300000_35(VEBaseRecorderLensParams vEBaseRecorderLensParams, String str, BizApiEffectController bizApiEffectController, InterfaceC1762590vrK interfaceC1762590vrK, int i) {
        super(0);
        this.$t = i;
        this.l1 = vEBaseRecorderLensParams;
        this.s0 = str;
        this.l3 = bizApiEffectController;
        this.l2 = interfaceC1762590vrK;
    }
}
