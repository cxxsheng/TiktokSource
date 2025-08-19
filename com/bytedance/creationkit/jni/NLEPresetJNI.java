package com.bytedance.creationkit.jni;

import X.C0SRH;
import X.C1766490vxc;
import X.C1876120yoR;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import com.bytedance.ies.nle.editor_jni.NLESize;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.tecommonenvinitializer.MultiMediaEnv;
import com.ss.android.tecommonenvinitializer.MultiMediaEnvContext;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class NLEPresetJNI {
    public static final native String AIGC_FACE_DETECT_FAILED_get();

    public static final native String AIGC_FACE_DETECT_SUCCESS_get();

    public static final native String EXTRA_KEY_PRESET_SLOT_ORIGIN_SCALE_get();

    public static final native ArrayList EffectTaskUtils_convertToURSByDependencyStr(String str);

    public static final native void INPDynamicTemplateDelegate_cancel(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2);

    public static final native void INPDynamicTemplateDelegate_cancelSwigExplicitINPDynamicTemplateDelegate(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2);

    public static final native void INPDynamicTemplateDelegate_change_ownership(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, long j, boolean z);

    public static final native void INPDynamicTemplateDelegate_director_connect(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, long j, boolean z, boolean z2);

    public static final native void INPDynamicTemplateDelegate_error(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j2, NPError nPError);

    public static final native void INPDynamicTemplateDelegate_errorSwigExplicitINPDynamicTemplateDelegate(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j2, NPError nPError);

    public static final native void INPDynamicTemplateDelegate_finish(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j2, NPError nPError);

    public static final native void INPDynamicTemplateDelegate_finishSwigExplicitINPDynamicTemplateDelegate(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j2, NPError nPError);

    public static final native void INPDynamicTemplateDelegate_requestMusicBeatsInfo(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j2, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback);

    public static final native void INPDynamicTemplateDelegate_requestMusicBeatsInfoSwigExplicitINPDynamicTemplateDelegate(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j2, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback);

    public static final native void INPDynamicTemplateDelegate_requestTransitionInfo(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j2, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback);

    public static final native void INPDynamicTemplateDelegate_requestTransitionInfoSwigExplicitINPDynamicTemplateDelegate(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j2, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback);

    public static final native void INPDynamicTemplateDelegate_start(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2);

    public static final native void INPDynamicTemplateDelegate_startSwigExplicitINPDynamicTemplateDelegate(long j, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2);

    public static final native void INPDynamicTemplateResultCallback_onFailure(long j, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback, String str, String str2, long j2, NPError nPError);

    public static final native void INPDynamicTemplateResultCallback_onProgress(long j, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback, String str, String str2, float f);

    public static final native void INPDynamicTemplateResultCallback_onSuccess(long j, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback, String str, String str2, long j2, NPDynamicResult nPDynamicResult);

    public static final native void INPEffectCamZipProgressCallback_change_ownership(INPEffectCamZipProgressCallback iNPEffectCamZipProgressCallback, long j, boolean z);

    public static final native void INPEffectCamZipProgressCallback_director_connect(INPEffectCamZipProgressCallback iNPEffectCamZipProgressCallback, long j, boolean z, boolean z2);

    public static final native void INPEffectCamZipProgressCallback_onProgress(long j, INPEffectCamZipProgressCallback iNPEffectCamZipProgressCallback, float f);

    public static final native void INPMonitor_change_ownership(INPMonitor iNPMonitor, long j, boolean z);

    public static final native void INPMonitor_director_connect(INPMonitor iNPMonitor, long j, boolean z, boolean z2);

    public static final native void INPMonitor_onEventSwigExplicitINPMonitor__SWIG_0(long j, INPMonitor iNPMonitor, String str, int i, String str2, long j2, HashMap map);

    public static final native void INPMonitor_onEventSwigExplicitINPMonitor__SWIG_1(long j, INPMonitor iNPMonitor, String str, int i, String str2, long j2);

    public static final native void INPMonitor_onEvent__SWIG_0(long j, INPMonitor iNPMonitor, String str, int i, String str2, long j2, HashMap map);

    public static final native void INPMonitor_onEvent__SWIG_1(long j, INPMonitor iNPMonitor, String str, int i, String str2, long j2);

    public static final native void INPPreprocessAIGCCallback_change_ownership(INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, long j, boolean z);

    public static final native void INPPreprocessAIGCCallback_director_connect(INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, long j, boolean z, boolean z2);

    public static final native void INPPreprocessAIGCCallback_onFailure(long j, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, long j2, NPError nPError);

    public static final native void INPPreprocessAIGCCallback_onFailureSwigExplicitINPPreprocessAIGCCallback(long j, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, long j2, NPError nPError);

    public static final native void INPPreprocessAIGCCallback_onProgress(long j, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, float f);

    public static final native void INPPreprocessAIGCCallback_onProgressSwigExplicitINPPreprocessAIGCCallback(long j, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, float f);

    public static final native void INPPreprocessAIGCCallback_onSuccess(long j, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, ArrayList arrayList);

    public static final native void INPPreprocessAIGCCallback_onSuccessSwigExplicitINPPreprocessAIGCCallback(long j, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, ArrayList arrayList);

    public static final native void INPPreprocessAIGCDelegate_cancel(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j2, NPAIGCRequestInfo nPAIGCRequestInfo);

    public static final native void INPPreprocessAIGCDelegate_cancelSwigExplicitINPPreprocessAIGCDelegate(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j2, NPAIGCRequestInfo nPAIGCRequestInfo);

    public static final native void INPPreprocessAIGCDelegate_change_ownership(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j, boolean z);

    public static final native boolean INPPreprocessAIGCDelegate_checkContentWithAlg(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, String str2);

    public static final native boolean INPPreprocessAIGCDelegate_checkContentWithAlgSwigExplicitINPPreprocessAIGCDelegate(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, String str2);

    public static final native void INPPreprocessAIGCDelegate_director_connect(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j, boolean z, boolean z2);

    public static final native void INPPreprocessAIGCDelegate_error(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, long j2, NPError nPError);

    public static final native void INPPreprocessAIGCDelegate_errorSwigExplicitINPPreprocessAIGCDelegate(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, long j2, NPError nPError);

    public static final native void INPPreprocessAIGCDelegate_finish(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j2, NPAIGCRequestInfo nPAIGCRequestInfo, long j3, NPError nPError);

    public static final native void INPPreprocessAIGCDelegate_finishSwigExplicitINPPreprocessAIGCDelegate(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j2, NPAIGCRequestInfo nPAIGCRequestInfo, long j3, NPError nPError);

    public static final native void INPPreprocessAIGCDelegate_materialAddedAigcResouceSuccess(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, String str2, boolean z, long j2, NPAIGCResource nPAIGCResource);

    public static final native void INPPreprocessAIGCDelegate_materialAddedAigcResouceSuccessSwigExplicitINPPreprocessAIGCDelegate(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, String str2, boolean z, long j2, NPAIGCResource nPAIGCResource);

    public static final native void INPPreprocessAIGCDelegate_preparedAIGCTaskIDList(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, ArrayList arrayList);

    public static final native void INPPreprocessAIGCDelegate_preparedAIGCTaskIDListSwigExplicitINPPreprocessAIGCDelegate(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, ArrayList arrayList);

    public static final native void INPPreprocessAIGCDelegate_requesetAIGCResults(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j2, NPAIGCRequestInfo nPAIGCRequestInfo, ArrayList arrayList, long j3, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback);

    public static final native void INPPreprocessAIGCDelegate_requesetAIGCResultsSwigExplicitINPPreprocessAIGCDelegate(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j2, NPAIGCRequestInfo nPAIGCRequestInfo, ArrayList arrayList, long j3, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback);

    public static final native void INPPreprocessAIGCDelegate_start(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j2, NPAIGCRequestInfo nPAIGCRequestInfo);

    public static final native void INPPreprocessAIGCDelegate_startSwigExplicitINPPreprocessAIGCDelegate(long j, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j2, NPAIGCRequestInfo nPAIGCRequestInfo);

    public static final native void INPPreprocessCustomInfoCallback_change_ownership(INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, long j, boolean z);

    public static final native void INPPreprocessCustomInfoCallback_director_connect(INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, long j, boolean z, boolean z2);

    public static final native void INPPreprocessCustomInfoCallback_onFailure(long j, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, long j2, NPError nPError);

    public static final native void INPPreprocessCustomInfoCallback_onFailureSwigExplicitINPPreprocessCustomInfoCallback(long j, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, long j2, NPError nPError);

    public static final native void INPPreprocessCustomInfoCallback_onProgress(long j, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, float f);

    public static final native void INPPreprocessCustomInfoCallback_onProgressSwigExplicitINPPreprocessCustomInfoCallback(long j, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, float f);

    public static final native void INPPreprocessCustomInfoCallback_onSuccess(long j, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, ArrayList arrayList);

    public static final native void INPPreprocessCustomInfoCallback_onSuccessSwigExplicitINPPreprocessCustomInfoCallback(long j, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, ArrayList arrayList);

    public static final native void INPPreprocessCustomInfoDelegate_cancel(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo);

    public static final native void INPPreprocessCustomInfoDelegate_cancelSwigExplicitINPPreprocessCustomInfoDelegate(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo);

    public static final native void INPPreprocessCustomInfoDelegate_change_ownership(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j, boolean z);

    public static final native void INPPreprocessCustomInfoDelegate_director_connect(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j, boolean z, boolean z2);

    public static final native void INPPreprocessCustomInfoDelegate_error(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo, long j3, NPError nPError);

    public static final native void INPPreprocessCustomInfoDelegate_errorSwigExplicitINPPreprocessCustomInfoDelegate(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo, long j3, NPError nPError);

    public static final native void INPPreprocessCustomInfoDelegate_finish(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo, long j3, NPError nPError);

    public static final native void INPPreprocessCustomInfoDelegate_finishSwigExplicitINPPreprocessCustomInfoDelegate(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo, long j3, NPError nPError);

    public static final native void INPPreprocessCustomInfoDelegate_requestCustomInfoResults(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo, ArrayList arrayList, long j3, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback);

    public static final native void INPPreprocessCustomInfoDelegate_requestCustomInfoResultsSwigExplicitINPPreprocessCustomInfoDelegate(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo, ArrayList arrayList, long j3, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback);

    public static final native void INPPreprocessCustomInfoDelegate_start(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo);

    public static final native void INPPreprocessCustomInfoDelegate_startSwigExplicitINPPreprocessCustomInfoDelegate(long j, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j2, NPCustomRequestInfo nPCustomRequestInfo);

    public static final native void INPPreprocessTTSCallback_change_ownership(INPPreprocessTTSCallback iNPPreprocessTTSCallback, long j, boolean z);

    public static final native void INPPreprocessTTSCallback_director_connect(INPPreprocessTTSCallback iNPPreprocessTTSCallback, long j, boolean z, boolean z2);

    public static final native void INPPreprocessTTSCallback_onFailure(long j, INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, long j2, NPError nPError);

    public static final native void INPPreprocessTTSCallback_onFailureSwigExplicitINPPreprocessTTSCallback(long j, INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, long j2, NPError nPError);

    public static final native void INPPreprocessTTSCallback_onProgress(long j, INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, float f);

    public static final native void INPPreprocessTTSCallback_onProgressSwigExplicitINPPreprocessTTSCallback(long j, INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, float f);

    public static final native void INPPreprocessTTSCallback_onSuccess(long j, INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, ArrayList arrayList);

    public static final native void INPPreprocessTTSCallback_onSuccessSwigExplicitINPPreprocessTTSCallback(long j, INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, ArrayList arrayList);

    public static final native void INPPreprocessTTSDelegate_cancel(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j2, NPTTSRequestInfo nPTTSRequestInfo);

    public static final native void INPPreprocessTTSDelegate_cancelSwigExplicitINPPreprocessTTSDelegate(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j2, NPTTSRequestInfo nPTTSRequestInfo);

    public static final native void INPPreprocessTTSDelegate_change_ownership(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j, boolean z);

    public static final native void INPPreprocessTTSDelegate_director_connect(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j, boolean z, boolean z2);

    public static final native void INPPreprocessTTSDelegate_error(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, String str, long j2, NPError nPError);

    public static final native void INPPreprocessTTSDelegate_errorSwigExplicitINPPreprocessTTSDelegate(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, String str, long j2, NPError nPError);

    public static final native void INPPreprocessTTSDelegate_finish(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j2, NPTTSRequestInfo nPTTSRequestInfo, long j3, NPError nPError);

    public static final native void INPPreprocessTTSDelegate_finishSwigExplicitINPPreprocessTTSDelegate(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j2, NPTTSRequestInfo nPTTSRequestInfo, long j3, NPError nPError);

    public static final native void INPPreprocessTTSDelegate_requestTTSResults(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j2, NPTTSRequestInfo nPTTSRequestInfo, ArrayList arrayList, long j3, INPPreprocessTTSCallback iNPPreprocessTTSCallback);

    public static final native void INPPreprocessTTSDelegate_requestTTSResultsSwigExplicitINPPreprocessTTSDelegate(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j2, NPTTSRequestInfo nPTTSRequestInfo, ArrayList arrayList, long j3, INPPreprocessTTSCallback iNPPreprocessTTSCallback);

    public static final native void INPPreprocessTTSDelegate_start(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j2, NPTTSRequestInfo nPTTSRequestInfo);

    public static final native void INPPreprocessTTSDelegate_startSwigExplicitINPPreprocessTTSDelegate(long j, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j2, NPTTSRequestInfo nPTTSRequestInfo);

    public static final native void INPQingyanZipCallback_change_ownership(INPQingyanZipCallback iNPQingyanZipCallback, long j, boolean z);

    public static final native void INPQingyanZipCallback_director_connect(INPQingyanZipCallback iNPQingyanZipCallback, long j, boolean z, boolean z2);

    public static final native void INPQingyanZipCallback_onFinish(long j, INPQingyanZipCallback iNPQingyanZipCallback, String str, String str2);

    public static final native void INPQingyanZipCallback_onProgress(long j, INPQingyanZipCallback iNPQingyanZipCallback, float f);

    public static final native int LIVEPHOTO_VIDEO_DURATION_get();

    public static final native long LoggerListener_SWIGSmartPtrUpcast(long j);

    public static final native void LoggerListener_change_ownership(LoggerListener loggerListener, long j, boolean z);

    public static final native void LoggerListener_director_connect(LoggerListener loggerListener, long j, boolean z, boolean z2);

    public static final native void LoggerListener_onLog(long j, LoggerListener loggerListener, int i, String str);

    public static final native long NPAIGCParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPAIGCParams_getCacheDir(long j, NPAIGCParams nPAIGCParams);

    public static final native String NPAIGCParams_getTempCacheDir(long j, NPAIGCParams nPAIGCParams);

    public static final native void NPAIGCParams_setCacheDir(long j, NPAIGCParams nPAIGCParams, String str);

    public static final native long NPAIGCRequestInfo_SWIGSmartPtrUpcast(long j);

    public static final native int NPAIGCRequestInfo_getGroupSize(long j, NPAIGCRequestInfo nPAIGCRequestInfo);

    public static final native int NPAIGCRequestInfo_getPreAIType(long j, NPAIGCRequestInfo nPAIGCRequestInfo);

    public static final native void NPAIGCRequestInfo_setGroupSize(long j, NPAIGCRequestInfo nPAIGCRequestInfo, int i);

    public static final native void NPAIGCRequestInfo_setPreAIType(long j, NPAIGCRequestInfo nPAIGCRequestInfo, int i);

    public static final native int NPAIGCResource_aiType_get(long j, NPAIGCResource nPAIGCResource);

    public static final native void NPAIGCResource_aiType_set(long j, NPAIGCResource nPAIGCResource, int i);

    public static final native long NPAIGCResource_aigcResource_get(long j, NPAIGCResource nPAIGCResource);

    public static final native void NPAIGCResource_aigcResource_set(long j, NPAIGCResource nPAIGCResource, long j2, NLEPreprocessResource nLEPreprocessResource);

    public static final native void NPAIGCSlotInfo_addMaterial(long j, NPAIGCSlotInfo nPAIGCSlotInfo, long j2, NPMaterial nPMaterial);

    public static final native int NPAIGCSlotInfo_getAIType(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getAbsolutePreAIGCPath(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native boolean NPAIGCSlotInfo_getAsyncRequest(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getDetectID(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native int NPAIGCSlotInfo_getDetectType(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getKeyID(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native ArrayList NPAIGCSlotInfo_getMaterials(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native boolean NPAIGCSlotInfo_getNeedAIAvatar(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getOriginFilePath(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getPreAIGCID(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getPreAIGCParPath(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getPreAIGCParams(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getPreAIGCPath(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getPreAIGCWorkflow(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native String NPAIGCSlotInfo_getSlotID(long j, NPAIGCSlotInfo nPAIGCSlotInfo);

    public static final native void NPAIGCSlotInfo_setAIType(long j, NPAIGCSlotInfo nPAIGCSlotInfo, int i);

    public static final native void NPAIGCSlotInfo_setAsyncRequest(long j, NPAIGCSlotInfo nPAIGCSlotInfo, boolean z);

    public static final native void NPAIGCSlotInfo_setNeedAIAvatar(long j, NPAIGCSlotInfo nPAIGCSlotInfo, boolean z);

    public static final native void NPAIOutpaintingImpl_preprocessPreset(long j, NPAIOutpaintingImpl nPAIOutpaintingImpl, long j2, NPTransformInfo nPTransformInfo, ArrayList arrayList, String str, long j3, NPGamePlayCallback nPGamePlayCallback, HashMap map);

    public static final native long NPAlgorithmParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPAlgorithmParams_getCacheDir(long j, NPAlgorithmParams nPAlgorithmParams);

    public static final native String NPAlgorithmParams_getEffectSdkVersion(long j, NPAlgorithmParams nPAlgorithmParams);

    public static final native void NPAndroidExecutor_cancelById(long j, NPAndroidExecutor nPAndroidExecutor, long j2);

    public static final native void NPAndroidExecutor_change_ownership(NPAndroidExecutor nPAndroidExecutor, long j, boolean z);

    public static final native long NPAndroidExecutor_commit(long j, NPAndroidExecutor nPAndroidExecutor, String str, long j2, NPRunnable nPRunnable);

    public static final native void NPAndroidExecutor_director_connect(NPAndroidExecutor nPAndroidExecutor, long j, boolean z, boolean z2);

    public static final native long NPAndroidExecutor_postDelayed(long j, NPAndroidExecutor nPAndroidExecutor, long j2, NPRunnable nPRunnable, long j3);

    public static final native String NPApplyTarget_align_mode_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_align_mode_set(long j, NPApplyTarget nPApplyTarget, String str);

    public static final native long NPApplyTarget_draft_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_draft_set(long j, NPApplyTarget nPApplyTarget, long j2, NLEModel nLEModel);

    public static final native boolean NPApplyTarget_enableAIGCTask_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_enableAIGCTask_set(long j, NPApplyTarget nPApplyTarget, boolean z);

    public static final native boolean NPApplyTarget_enableCloneSlots_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_enableCloneSlots_set(long j, NPApplyTarget nPApplyTarget, boolean z);

    public static final native boolean NPApplyTarget_enableLayoutMode(long j, NPApplyTarget nPApplyTarget);

    public static final native boolean NPApplyTarget_enableMattingSlotAdapt_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_enableMattingSlotAdapt_set(long j, NPApplyTarget nPApplyTarget, boolean z);

    public static final native boolean NPApplyTarget_enablePreMVPForAllImageTemplate_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_enablePreMVPForAllImageTemplate_set(long j, NPApplyTarget nPApplyTarget, boolean z);

    public static final native boolean NPApplyTarget_enablePreMVPForVideoTemplate_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_enablePreMVPForVideoTemplate_set(long j, NPApplyTarget nPApplyTarget, boolean z);

    public static final native int NPApplyTarget_getNPFillMode(long j, NPApplyTarget nPApplyTarget);

    public static final native ArrayList NPApplyTarget_getNpMaterials(long j, NPApplyTarget nPApplyTarget);

    public static final native ArrayList NPApplyTarget_getTrackChangeInfos(long j, NPApplyTarget nPApplyTarget);

    public static final native float NPApplyTarget_layoutPosX_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_layoutPosX_set(long j, NPApplyTarget nPApplyTarget, float f);

    public static final native float NPApplyTarget_layoutPosY_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_layoutPosY_set(long j, NPApplyTarget nPApplyTarget, float f);

    public static final native float NPApplyTarget_layoutScale_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_layoutScale_set(long j, NPApplyTarget nPApplyTarget, float f);

    public static final native boolean NPApplyTarget_loopDecode_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_loopDecode_set(long j, NPApplyTarget nPApplyTarget, boolean z);

    public static final native void NPApplyTarget_resetNPFillMode(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_setNPFillMode(long j, NPApplyTarget nPApplyTarget, int i);

    public static final native void NPApplyTarget_setNpMaterials(long j, NPApplyTarget nPApplyTarget, ArrayList arrayList);

    public static final native void NPApplyTarget_setTrackChangeInfos(long j, NPApplyTarget nPApplyTarget, ArrayList arrayList);

    public static final native boolean NPApplyTarget_useTemplateCanvasRatio_get(long j, NPApplyTarget nPApplyTarget);

    public static final native void NPApplyTarget_useTemplateCanvasRatio_set(long j, NPApplyTarget nPApplyTarget, boolean z);

    public static final native long NPArtistParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPArtistParams_getCacheDir(long j, NPArtistParams nPArtistParams);

    public static final native String NPArtistParams_getEffectSdkVersion(long j, NPArtistParams nPArtistParams);

    public static final native String NPArtistParams_getHost(long j, NPArtistParams nPArtistParams);

    public static final native String NPArtistParams_getResolution(long j, NPArtistParams nPArtistParams);

    public static final native long NPAudioSlotInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NPAudioSlotInfo_createAudioSlotInfo(long j, NLETrackSlot nLETrackSlot);

    public static final native String NPAudioSlotInfo_path_get(long j, NPAudioSlotInfo nPAudioSlotInfo);

    public static final native void NPAudioSlotInfo_path_set(long j, NPAudioSlotInfo nPAudioSlotInfo, String str);

    public static final native String NPBaseParams_getAppID(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getAppLanguage(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getAppVersion(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getCacheDir(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getChannel(long j, NPBaseParams nPBaseParams);

    public static final native int NPBaseParams_getConfigType(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getDeviceId(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getDevicePlatform(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getDeviceType(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getHost(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseParams_getRegion(long j, NPBaseParams nPBaseParams);

    public static final native String NPBaseSlotInfo_appendProperty(String str, String str2, String str3);

    public static final native String NPBaseSlotInfo_slotID_get(long j, NPBaseSlotInfo nPBaseSlotInfo);

    public static final native void NPBaseSlotInfo_slotID_set(long j, NPBaseSlotInfo nPBaseSlotInfo, String str);

    public static final native long NPBeautyVimoParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPBeautyVimoParams_getCacheDir(long j, NPBeautyVimoParams nPBeautyVimoParams);

    public static final native String NPBeautyVimoParams_getHost(long j, NPBeautyVimoParams nPBeautyVimoParams);

    public static final native HashMap NPBeautyVimoParams_getRequestHeaderFields(long j, NPBeautyVimoParams nPBeautyVimoParams);

    public static final native float NPCalUtil_calAreaRatio(int i, int i2, int i3, int i4, long j, NPTransformInfo nPTransformInfo);

    public static final native long NPConfigFetcher_fetchConfig(long j, NPConfigFetcher nPConfigFetcher, int i);

    public static final native long NPConfigFetcher_obtain();

    public static final native void NPConfigFetcher_setupConfigFetcher(long j, NPInjectParams nPInjectParams);

    public static final native long NPConfig_getAIGCParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getAiAutoFillFrameParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getAlgoParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getArtistParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getBeautyVimoParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getGameplayParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getLokiParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getMaterialParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getMattingParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getMediaParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getMediaReverseParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getMusicParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getTemplateParams(long j, NPConfig nPConfig);

    public static final native long NPConfig_getbaseParams(long j, NPConfig nPConfig);

    public static final native boolean NPCustomInfoResource_getEditable(long j, NPCustomInfoResource nPCustomInfoResource);

    public static final native String NPCustomInfoResource_getKeyID(long j, NPCustomInfoResource nPCustomInfoResource);

    public static final native String NPCustomInfoResource_getStringValue(long j, NPCustomInfoResource nPCustomInfoResource);

    public static final native boolean NPCustomInfoResource_getVisible(long j, NPCustomInfoResource nPCustomInfoResource);

    public static final native void NPCustomInfoResource_setEditable(long j, NPCustomInfoResource nPCustomInfoResource, boolean z);

    public static final native void NPCustomInfoResource_setKeyID(long j, NPCustomInfoResource nPCustomInfoResource, String str);

    public static final native void NPCustomInfoResource_setStringValue(long j, NPCustomInfoResource nPCustomInfoResource, String str);

    public static final native void NPCustomInfoResource_setVisible(long j, NPCustomInfoResource nPCustomInfoResource, boolean z);

    public static final native String NPCustomRequestInfo_getRequestID(long j, NPCustomRequestInfo nPCustomRequestInfo);

    public static final native String NPCustomRequestInfo_getTemplateID(long j, NPCustomRequestInfo nPCustomRequestInfo);

    public static final native String NPCustomRequestInfo_getWorkspace(long j, NPCustomRequestInfo nPCustomRequestInfo);

    public static final native void NPCustomRequestInfo_setRequestID(long j, NPCustomRequestInfo nPCustomRequestInfo, String str);

    public static final native void NPCustomRequestInfo_setTemplateID(long j, NPCustomRequestInfo nPCustomRequestInfo, String str);

    public static final native void NPCustomRequestInfo_setWorkspace(long j, NPCustomRequestInfo nPCustomRequestInfo, String str);

    public static final native String NPCustomSlotInfo_getCacheKey(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getEffectPath(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getExtraInfo(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native int NPCustomSlotInfo_getInfoIndex(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getInfoTag(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getMaterialID(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getMaterialPath(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getSlotID(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getSlotType(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getUrs(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native String NPCustomSlotInfo_getWidgetName(long j, NPCustomSlotInfo nPCustomSlotInfo);

    public static final native boolean NPCustomSlotInfo_hasExtraInfo(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native void NPCustomSlotInfo_setEffectPath(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native void NPCustomSlotInfo_setExtraInfo(long j, NPCustomSlotInfo nPCustomSlotInfo, String str, String str2);

    public static final native void NPCustomSlotInfo_setInfoIndex(long j, NPCustomSlotInfo nPCustomSlotInfo, int i);

    public static final native void NPCustomSlotInfo_setInfoTag(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native void NPCustomSlotInfo_setMaterialID(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native void NPCustomSlotInfo_setMaterialPath(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native void NPCustomSlotInfo_setSlotID(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native void NPCustomSlotInfo_setSlotType(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native void NPCustomSlotInfo_setUrs(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native void NPCustomSlotInfo_setWidgetName(long j, NPCustomSlotInfo nPCustomSlotInfo, String str);

    public static final native long NPDynamicResult_getBeatsPath(long j, NPDynamicResult nPDynamicResult);

    public static final native String NPDynamicResult_getEffectURS(long j, NPDynamicResult nPDynamicResult);

    public static final native long NPDynamicResult_getMusicClipEndTime(long j, NPDynamicResult nPDynamicResult);

    public static final native long NPDynamicResult_getMusicClipStartTime(long j, NPDynamicResult nPDynamicResult);

    public static final native String NPDynamicResult_getMusicPath(long j, NPDynamicResult nPDynamicResult);

    public static final native String NPDynamicResult_getRequestID(long j, NPDynamicResult nPDynamicResult);

    public static final native String NPDynamicResult_getTemplateID(long j, NPDynamicResult nPDynamicResult);

    public static final native void NPDynamicResult_setBeatsPath(long j, NPDynamicResult nPDynamicResult, long j2, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NPDynamicResult_setEffectURS(long j, NPDynamicResult nPDynamicResult, String str);

    public static final native void NPDynamicResult_setMusicClipEndTime(long j, NPDynamicResult nPDynamicResult, long j2);

    public static final native void NPDynamicResult_setMusicClipStartTime(long j, NPDynamicResult nPDynamicResult, long j2);

    public static final native void NPDynamicResult_setMusicPath(long j, NPDynamicResult nPDynamicResult, String str);

    public static final native void NPDynamicResult_setRequestID(long j, NPDynamicResult nPDynamicResult, String str);

    public static final native void NPDynamicResult_setTemplateID(long j, NPDynamicResult nPDynamicResult, String str);

    public static final native int NPDynamicResult_type_get(long j, NPDynamicResult nPDynamicResult);

    public static final native void NPDynamicResult_type_set(long j, NPDynamicResult nPDynamicResult, int i);

    public static final native String NPDynamicSlotInfo_UUID_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_UUID_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native String NPDynamicSlotInfo_alignMode_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_alignMode_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native long NPDynamicSlotInfo_clip_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_clip_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, long j2, NLEStyClip nLEStyClip);

    public static final native long NPDynamicSlotInfo_deepClone(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native String NPDynamicSlotInfo_detectId_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_detectId_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native int NPDynamicSlotInfo_detectType_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_detectType_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native float NPDynamicSlotInfo_duration_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_duration_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, float f);

    public static final native int NPDynamicSlotInfo_fillHeight_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_fillHeight_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native int NPDynamicSlotInfo_fillWidth_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_fillWidth_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native ArrayList NPDynamicSlotInfo_getPreAIGCAsyncRequests(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native ArrayList NPDynamicSlotInfo_getPreAIGCIds(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native ArrayList NPDynamicSlotInfo_getPreAIGCPaths(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native HashSet NPDynamicSlotInfo_getPreprocessTypeList(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native boolean NPDynamicSlotInfo_isLivePhoto_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_isLivePhoto_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, boolean z);

    public static final native String NPDynamicSlotInfo_livePhotoID_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_livePhotoID_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native int NPDynamicSlotInfo_livePhotoType_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_livePhotoType_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native boolean NPDynamicSlotInfo_loopDecode_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_loopDecode_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, boolean z);

    public static final native String NPDynamicSlotInfo_mutableSlotId_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_mutableSlotId_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native boolean NPDynamicSlotInfo_needPreprocess_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_needPreprocess_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, boolean z);

    public static final native int NPDynamicSlotInfo_preprocessType_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_preprocessType_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native String NPDynamicSlotInfo_recommendMaterialID_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_recommendMaterialID_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native String NPDynamicSlotInfo_reproductionId_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_reproductionId_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native long NPDynamicSlotInfo_resourceClipEnd_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_resourceClipEnd_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, long j2);

    public static final native long NPDynamicSlotInfo_resourceClipStart_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_resourceClipStart_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, long j2);

    public static final native long NPDynamicSlotInfo_resourceDuration_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_resourceDuration_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, long j2);

    public static final native int NPDynamicSlotInfo_resourceHeight_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_resourceHeight_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native String NPDynamicSlotInfo_resourcePath_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_resourcePath_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native int NPDynamicSlotInfo_resourceType_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_resourceType_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native int NPDynamicSlotInfo_resourceWidth_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_resourceWidth_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native void NPDynamicSlotInfo_setPreAIGCAsyncRequests(long j, NPDynamicSlotInfo nPDynamicSlotInfo, ArrayList arrayList);

    public static final native void NPDynamicSlotInfo_setPreAIGCIds(long j, NPDynamicSlotInfo nPDynamicSlotInfo, ArrayList arrayList);

    public static final native void NPDynamicSlotInfo_setPreAIGCPaths(long j, NPDynamicSlotInfo nPDynamicSlotInfo, ArrayList arrayList);

    public static final native void NPDynamicSlotInfo_setPreprocessTypeList(long j, NPDynamicSlotInfo nPDynamicSlotInfo, HashSet hashSet);

    public static final native long NPDynamicSlotInfo_slotEndTime_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotEndTime_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, long j2);

    public static final native int NPDynamicSlotInfo_slotExtraType_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotExtraType_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native int NPDynamicSlotInfo_slotHeight_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotHeight_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native String NPDynamicSlotInfo_slotLivePhotoID_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotLivePhotoID_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native long NPDynamicSlotInfo_slotStartTime_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotStartTime_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, long j2);

    public static final native int NPDynamicSlotInfo_slotTypeHint_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotTypeHint_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native int NPDynamicSlotInfo_slotType_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotType_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native String NPDynamicSlotInfo_slotUUID_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotUUID_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, String str);

    public static final native int NPDynamicSlotInfo_slotWidth_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_slotWidth_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, int i);

    public static final native boolean NPDynamicSlotInfo_swapMaterials_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_swapMaterials_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, boolean z);

    public static final native boolean NPDynamicSlotInfo_updateResource_get(long j, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native void NPDynamicSlotInfo_updateResource_set(long j, NPDynamicSlotInfo nPDynamicSlotInfo, boolean z);

    public static final native ArrayList NPDynamicSlotUtil_getDynamicSlotInfosFromLVExtra(String str);

    public static final native ArrayList NPDynamicSlotUtil_getDynamicSlotInfosFromSummary__SWIG_0(String str, String str2, long j, NPApplyTarget nPApplyTarget);

    public static final native ArrayList NPDynamicSlotUtil_getDynamicSlotInfosFromSummary__SWIG_1(String str);

    public static final native ArrayList NPDynamicSlotUtil_getDynamicSlotInfosFromSummary__SWIG_2(String str, int i, boolean z);

    public static final native ArrayList NPDynamicSlotUtil_getNPDynamicSlotInfoWithLiveInfo(long j, NPApplyTarget nPApplyTarget, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, String str);

    public static final native ArrayList NPDynamicSlotUtil_getNonRecommendDynamicSlotInfosFromSummary(String str, long j, NPTemplateInfoContext nPTemplateInfoContext, int i);

    public static final native boolean NPDynamicSlotUtil_isContainedDynamicElement(String str);

    public static final native void NPDynamicSlotUtil_updateDynamicSlotFollowShootParams(ArrayList arrayList, ArrayList arrayList2);

    public static final native String NPDynamicTemplate_Domain();

    public static final native ArrayList NPEffectCamTemplateService_addEffectSegment(long j, NPEffectCamTemplateService nPEffectCamTemplateService, long j2, NLETemplateModel nLETemplateModel, String str);

    public static final native String NPEffectCamTemplateService_makeTemplateZipPackage(long j, NPEffectCamTemplateService nPEffectCamTemplateService, long j2, TemplatePackInfo templatePackInfo, long j3, INPEffectCamZipProgressCallback iNPEffectCamZipProgressCallback);

    public static final native ArrayList NPEffectCamTemplateService_parseEffectJsons(String str);

    public static final native long NPEffectSlotInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NPEffectSlotInfo_createEffectSlotInfo(long j, NLETrackSlot nLETrackSlot);

    public static final native int NPEffectSlotInfo_type_get(long j, NPEffectSlotInfo nPEffectSlotInfo);

    public static final native void NPEffectSlotInfo_type_set(long j, NPEffectSlotInfo nPEffectSlotInfo, int i);

    public static final native int NPError_code_get(long j, NPError nPError);

    public static final native void NPError_code_set(long j, NPError nPError, int i);

    public static final native String NPError_domain_get(long j, NPError nPError);

    public static final native void NPError_domain_set(long j, NPError nPError, String str);

    public static final native HashMap NPError_getExtraMap(long j, NPError nPError);

    public static final native String NPError_msg_get(long j, NPError nPError);

    public static final native void NPError_msg_set(long j, NPError nPError, String str);

    public static final native void NPError_setExtraMap(long j, NPError nPError, HashMap map);

    public static final native float NPFaceFeatureInfo_bottom_get(long j, NPFaceFeatureInfo nPFaceFeatureInfo);

    public static final native void NPFaceFeatureInfo_bottom_set(long j, NPFaceFeatureInfo nPFaceFeatureInfo, float f);

    public static final native float NPFaceFeatureInfo_left_get(long j, NPFaceFeatureInfo nPFaceFeatureInfo);

    public static final native void NPFaceFeatureInfo_left_set(long j, NPFaceFeatureInfo nPFaceFeatureInfo, float f);

    public static final native float NPFaceFeatureInfo_right_get(long j, NPFaceFeatureInfo nPFaceFeatureInfo);

    public static final native void NPFaceFeatureInfo_right_set(long j, NPFaceFeatureInfo nPFaceFeatureInfo, float f);

    public static final native float NPFaceFeatureInfo_top_get(long j, NPFaceFeatureInfo nPFaceFeatureInfo);

    public static final native void NPFaceFeatureInfo_top_set(long j, NPFaceFeatureInfo nPFaceFeatureInfo, float f);

    public static final native boolean NPFeatureInfoUtil_updateFollowShootParamWithFeatureInfo(long j, NPFollowShootParam nPFollowShootParam, long j2, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native ArrayList NPFeatureInfo_getM_faceFeatureInfos(long j, NPFeatureInfo nPFeatureInfo);

    public static final native ArrayList NPFeatureInfo_getM_scoreFeatureInfos(long j, NPFeatureInfo nPFeatureInfo);

    public static final native void NPFeatureInfo_setM_faceFeatureInfos(long j, NPFeatureInfo nPFeatureInfo, ArrayList arrayList);

    public static final native void NPFeatureInfo_setM_scoreFeatureInfos(long j, NPFeatureInfo nPFeatureInfo, ArrayList arrayList);

    public static final native void NPFollowShootParam_clearTimeAndClipInfo(long j, NPFollowShootParam nPFollowShootParam);

    public static final native long NPFollowShootParam_getClip(long j, NPFollowShootParam nPFollowShootParam);

    public static final native long NPFollowShootParam_getFeatureInfo(long j, NPFollowShootParam nPFollowShootParam);

    public static final native String NPFollowShootParam_getMutableSlotID(long j, NPFollowShootParam nPFollowShootParam);

    public static final native long NPFollowShootParam_getResourceDuration(long j, NPFollowShootParam nPFollowShootParam);

    public static final native long NPFollowShootParam_getResourceHeight(long j, NPFollowShootParam nPFollowShootParam);

    public static final native long NPFollowShootParam_getResourceWidth(long j, NPFollowShootParam nPFollowShootParam);

    public static final native long NPFollowShootParam_getTimeClipEnd(long j, NPFollowShootParam nPFollowShootParam);

    public static final native long NPFollowShootParam_getTimeClipStart(long j, NPFollowShootParam nPFollowShootParam);

    public static final native void NPFollowShootParam_setClip(long j, NPFollowShootParam nPFollowShootParam, long j2, NLEStyClip nLEStyClip);

    public static final native void NPFollowShootParam_setFeatureInfo(long j, NPFollowShootParam nPFollowShootParam, long j2, NPFeatureInfo nPFeatureInfo);

    public static final native void NPFollowShootParam_setMutableSlotID(long j, NPFollowShootParam nPFollowShootParam, String str);

    public static final native void NPFollowShootParam_setResourceDuration(long j, NPFollowShootParam nPFollowShootParam, long j2);

    public static final native void NPFollowShootParam_setResourceHeight(long j, NPFollowShootParam nPFollowShootParam, long j2);

    public static final native void NPFollowShootParam_setResourceWidth(long j, NPFollowShootParam nPFollowShootParam, long j2);

    public static final native void NPFollowShootParam_setTimeClipEnd(long j, NPFollowShootParam nPFollowShootParam, long j2);

    public static final native void NPFollowShootParam_setTimeClipStart(long j, NPFollowShootParam nPFollowShootParam, long j2);

    public static final native void NPGamePlayCallback_change_ownership(NPGamePlayCallback nPGamePlayCallback, long j, boolean z);

    public static final native void NPGamePlayCallback_director_connect(NPGamePlayCallback nPGamePlayCallback, long j, boolean z, boolean z2);

    public static final native void NPGamePlayCallback_onError(long j, NPGamePlayCallback nPGamePlayCallback, int i, String str);

    public static final native void NPGamePlayCallback_onProgress(long j, NPGamePlayCallback nPGamePlayCallback, float f);

    public static final native void NPGamePlayCallback_onSuccess(long j, NPGamePlayCallback nPGamePlayCallback, String str, int i);

    public static final native long NPGameplayParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPGameplayParams_getAppKey(long j, NPGameplayParams nPGameplayParams);

    public static final native String NPGameplayParams_getAppSecret(long j, NPGameplayParams nPGameplayParams);

    public static final native String NPGameplayParams_getCacheDir(long j, NPGameplayParams nPGameplayParams);

    public static final native String NPGameplayParams_getDeviceScore(long j, NPGameplayParams nPGameplayParams);

    public static final native String NPGameplayParams_getGameplayDomain(long j, NPGameplayParams nPGameplayParams);

    public static final native String NPGameplayParams_getGameplaySettings(long j, NPGameplayParams nPGameplayParams);

    public static final native void NPGameplayParams_setCacheDir(long j, NPGameplayParams nPGameplayParams, String str);

    public static final native void NPGenericTemplateApplyCallback_change_ownership(NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, long j, boolean z);

    public static final native void NPGenericTemplateApplyCallback_director_connect(NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, long j, boolean z, boolean z2);

    public static final native void NPGenericTemplateApplyCallback_onDiffCompletion(long j, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, ArrayList arrayList);

    public static final native void NPGenericTemplateApplyCallback_onDiffCompletionSwigExplicitNPGenericTemplateApplyCallback(long j, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, ArrayList arrayList);

    public static final native void NPGenericTemplateApplyCallback_onFailure(long j, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, long j2, NPError nPError);

    public static final native void NPGenericTemplateApplyCallback_onFailureSwigExplicitNPGenericTemplateApplyCallback(long j, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, long j2, NPError nPError);

    public static final native void NPGenericTemplateApplyCallback_onProgress(long j, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, float f);

    public static final native void NPGenericTemplateApplyCallback_onProgressSwigExplicitNPGenericTemplateApplyCallback(long j, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, float f);

    public static final native void NPGenericTemplateApplyCallback_onSuccess(long j, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, long j2, NPApplyTarget nPApplyTarget, ArrayList arrayList);

    public static final native void NPGenericTemplateApplyCallback_onSuccessSwigExplicitNPGenericTemplateApplyCallback(long j, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, long j2, NPApplyTarget nPApplyTarget, ArrayList arrayList);

    public static final native boolean NPGenericTemplateInfo_containPreprocessInfo(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getAIRecommendInfo(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getAlignMode(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native HashMap NPGenericTemplateInfo_getExtraMap(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getLVExtra(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getMD5(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getNLETemplateJson(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getSource(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getSummary(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getTemplateID(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native int NPGenericTemplateInfo_getTemplateSubType(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native int NPGenericTemplateInfo_getTemplateType(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native String NPGenericTemplateInfo_getURL(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native ArrayList NPGenericTemplateInfo_getUrsList(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native boolean NPGenericTemplateInfo_isDynamicTemplate(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native boolean NPGenericTemplateInfo_isMusicBeatsTemplate(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native boolean NPGenericTemplateInfo_isVideoTemplate(long j, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native void NPGenericTemplateInfo_setAIRecommendInfo(long j, NPGenericTemplateInfo nPGenericTemplateInfo, String str);

    public static final native void NPGenericTemplateInfo_setExtraMap(long j, NPGenericTemplateInfo nPGenericTemplateInfo, HashMap map);

    public static final native void NPGenericTemplateInfo_setLVExtra(long j, NPGenericTemplateInfo nPGenericTemplateInfo, String str);

    public static final native void NPGenericTemplateInfo_setNLETemplateJson(long j, NPGenericTemplateInfo nPGenericTemplateInfo, String str);

    public static final native void NPGenericTemplateInfo_setSummary(long j, NPGenericTemplateInfo nPGenericTemplateInfo, String str);

    public static final native void NPGenericTemplateInfo_setTemplateSubType(long j, NPGenericTemplateInfo nPGenericTemplateInfo, int i);

    public static final native void NPGenericTemplateInfo_setUrsList(long j, NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList arrayList);

    public static final native void NPGenericTemplatePreProcessCallback_change_ownership(NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, long j, boolean z);

    public static final native void NPGenericTemplatePreProcessCallback_director_connect(NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, long j, boolean z, boolean z2);

    public static final native void NPGenericTemplatePreProcessCallback_onFailure(long j, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, long j2, NPError nPError);

    public static final native void NPGenericTemplatePreProcessCallback_onFailureSwigExplicitNPGenericTemplatePreProcessCallback(long j, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, long j2, NPError nPError);

    public static final native void NPGenericTemplatePreProcessCallback_onProgress(long j, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, float f);

    public static final native void NPGenericTemplatePreProcessCallback_onProgressSwigExplicitNPGenericTemplatePreProcessCallback(long j, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, float f);

    public static final native void NPGenericTemplatePreProcessCallback_onSuccess(long j, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback);

    public static final native void NPGenericTemplatePreProcessCallback_onSuccessSwigExplicitNPGenericTemplatePreProcessCallback(long j, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback);

    public static final native void NPGenericTemplatePreprocessMaterialCallback_change_ownership(NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, long j, boolean z);

    public static final native void NPGenericTemplatePreprocessMaterialCallback_director_connect(NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, long j, boolean z, boolean z2);

    public static final native void NPGenericTemplatePreprocessMaterialCallback_onFailure(long j, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, ArrayList arrayList, long j2, NPError nPError);

    public static final native void NPGenericTemplatePreprocessMaterialCallback_onFailureSwigExplicitNPGenericTemplatePreprocessMaterialCallback(long j, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, ArrayList arrayList, long j2, NPError nPError);

    public static final native void NPGenericTemplatePreprocessMaterialCallback_onProgress(long j, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, float f);

    public static final native void NPGenericTemplatePreprocessMaterialCallback_onProgressSwigExplicitNPGenericTemplatePreprocessMaterialCallback(long j, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, float f);

    public static final native void NPGenericTemplatePreprocessMaterialCallback_onSuccess(long j, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, boolean z, ArrayList arrayList);

    public static final native void NPGenericTemplatePreprocessMaterialCallback_onSuccessSwigExplicitNPGenericTemplatePreprocessMaterialCallback(long j, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, boolean z, ArrayList arrayList);

    public static final native void NPGenericTemplatePresetProcessCallback_change_ownership(NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j, boolean z);

    public static final native void NPGenericTemplatePresetProcessCallback_director_connect(NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j, boolean z, boolean z2);

    public static final native void NPGenericTemplatePresetProcessCallback_onFailure(long j, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j2, NPError nPError);

    public static final native void NPGenericTemplatePresetProcessCallback_onFailureSwigExplicitNPGenericTemplatePresetProcessCallback(long j, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j2, NPError nPError);

    public static final native void NPGenericTemplatePresetProcessCallback_onProgress(long j, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, float f);

    public static final native void NPGenericTemplatePresetProcessCallback_onProgressSwigExplicitNPGenericTemplatePresetProcessCallback(long j, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, float f);

    public static final native void NPGenericTemplatePresetProcessCallback_onSuccess(long j, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j2, NPPreset nPPreset);

    public static final native void NPGenericTemplatePresetProcessCallback_onSuccessSwigExplicitNPGenericTemplatePresetProcessCallback(long j, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j2, NPPreset nPPreset);

    public static final native int NPGenericTemplateServiceConfig_downloadConcurrent_get(long j, NPGenericTemplateServiceConfig nPGenericTemplateServiceConfig);

    public static final native void NPGenericTemplateServiceConfig_downloadConcurrent_set(long j, NPGenericTemplateServiceConfig nPGenericTemplateServiceConfig, int i);

    public static final native int NPGenericTemplateServiceConfig_recommendScene_get(long j, NPGenericTemplateServiceConfig nPGenericTemplateServiceConfig);

    public static final native void NPGenericTemplateServiceConfig_recommendScene_set(long j, NPGenericTemplateServiceConfig nPGenericTemplateServiceConfig, int i);

    public static final native long NPGenericTemplateService_applyGenericTemplate(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPPreset nPPreset, long j3, NPApplyTarget nPApplyTarget, ArrayList arrayList, long j4, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback);

    public static final native long NPGenericTemplateService_applyGenericTemplateWithPreprocess(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, long j3, NPApplyTarget nPApplyTarget, long j4, NPPreprocessParams nPPreprocessParams, ArrayList arrayList, long j5, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback);

    public static final native void NPGenericTemplateService_cancelTaskByTemplateModel(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native void NPGenericTemplateService_cancelTask__SWIG_0(long j, NPGenericTemplateService nPGenericTemplateService, long j2, boolean z);

    public static final native void NPGenericTemplateService_cancelTask__SWIG_1(long j, NPGenericTemplateService nPGenericTemplateService, long j2);

    public static final native void NPGenericTemplateService_clearCache(int i);

    public static final native long NPGenericTemplateService_fetchGenericTemplate__SWIG_0(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, int i, long j3, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j4, NPApplyTarget nPApplyTarget, long j5, NPPreprocessParams nPPreprocessParams);

    public static final native long NPGenericTemplateService_fetchGenericTemplate__SWIG_1(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, int i, long j3, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j4, NPApplyTarget nPApplyTarget);

    public static final native long NPGenericTemplateService_fetchGenericTemplate__SWIG_2(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, int i, long j3, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback);

    public static final native long NPGenericTemplateService_fetchPresetByTemplateInfo__SWIG_0(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, long j3, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j4, NPApplyTarget nPApplyTarget, long j5, NPPreprocessParams nPPreprocessParams);

    public static final native long NPGenericTemplateService_fetchPresetByTemplateInfo__SWIG_1(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, long j3, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j4, NPApplyTarget nPApplyTarget);

    public static final native long NPGenericTemplateService_fetchPresetByTemplateInfo__SWIG_2(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, long j3, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback);

    public static final native void NPGenericTemplateService_fetchRecommendAlgorithm(ArrayList arrayList, long j, NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback);

    public static final native ArrayList NPGenericTemplateService_getMutableSlotInfos__SWIG_0(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo, boolean z);

    public static final native ArrayList NPGenericTemplateService_getMutableSlotInfos__SWIG_1(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native long NPGenericTemplateService_getNPDynamicSlotInfo(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo, String str);

    public static final native ArrayList NPGenericTemplateService_getNPDynamicSlotInfoWithLiveInfo(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo, String str);

    public static final native long NPGenericTemplateService_getSummaryFromTemplateInfo(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native float NPGenericTemplateService_getTemplateCanvasRatio(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native boolean NPGenericTemplateService_isRecommendAlgorithmReady(ArrayList arrayList);

    public static final native boolean NPGenericTemplateService_isTemplateNeedPreprocess(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, long j3, NPApplyTarget nPApplyTarget, ArrayList arrayList, String str);

    public static final native boolean NPGenericTemplateService_isTemplateReady(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native boolean NPGenericTemplateService_isTemplateUseFaceBeauty(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native void NPGenericTemplateService_pauseTaskByTemplateModel(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native long NPGenericTemplateService_preprocessGenericTemplate(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList arrayList, ArrayList arrayList2, long j3, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, String str, boolean z);

    public static final native void NPGenericTemplateService_release(long j, NPGenericTemplateService nPGenericTemplateService);

    public static final native ArrayList NPGenericTemplateService_removeGenericTemplate(long j, NPGenericTemplateService nPGenericTemplateService, String str, long j2, NPApplyTarget nPApplyTarget);

    public static final native ArrayList NPGenericTemplateService_removeGenericTemplateWithPreprocess(long j, NPGenericTemplateService nPGenericTemplateService, String str, long j2, NPApplyTarget nPApplyTarget);

    public static final native String NPGenericTemplateService_resourceDraftFolderForTemplate(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native long NPGenericTemplateService_templateResourceSize(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo);

    public static final native long NPGenericTemplateService_updateMusicBeats(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPGenericTemplateInfo nPGenericTemplateInfo, long j3, NPApplyTarget nPApplyTarget, long j4, NPPreprocessParams nPPreprocessParams);

    public static final native long NPGenericTemplateService_updateMutableSlotInfoWithPreProcess__SWIG_0(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList arrayList, long j4, NPPreprocessParams nPPreprocessParams, boolean z, boolean z2);

    public static final native long NPGenericTemplateService_updateMutableSlotInfoWithPreProcess__SWIG_1(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList arrayList, long j4, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, long j5, NPPreprocessParams nPPreprocessParams, boolean z);

    public static final native long NPGenericTemplateService_updateMutableSlotInfoWithPreProcess__SWIG_2(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList arrayList, long j4, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, long j5, NPPreprocessParams nPPreprocessParams);

    public static final native void NPGenericTemplateService_updateMutableSlotInfo__SWIG_0(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo, long j4, NPDynamicSlotInfo nPDynamicSlotInfo, boolean z);

    public static final native void NPGenericTemplateService_updateMutableSlotInfo__SWIG_1(long j, NPGenericTemplateService nPGenericTemplateService, long j2, NPApplyTarget nPApplyTarget, long j3, NPGenericTemplateInfo nPGenericTemplateInfo, long j4, NPDynamicSlotInfo nPDynamicSlotInfo);

    public static final native long NPImageMaterial_SWIGSmartPtrUpcast(long j);

    public static final native String NPInjectParams_getAppID(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getAppLanguage(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getAppVersion(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getCacheDir(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getChannel(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getDeviceId(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getDevicePlatform(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getDeviceScore(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getDeviceType(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getEffectDomain(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getEffectSdkVersion(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getGameplaySettings(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getHost(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getNetworkState(long j, NPInjectParams nPInjectParams);

    public static final native String NPInjectParams_getRegion(long j, NPInjectParams nPInjectParams);

    public static final native HashMap NPInjectParams_getRequestHeaderFields(long j, NPInjectParams nPInjectParams);

    public static final native void NPInjectParams_setCacheDir(long j, NPInjectParams nPInjectParams, String str);

    public static final native void NPInjectParams_setRequestHeaderFields(long j, NPInjectParams nPInjectParams, HashMap map);

    public static final native void NPLogger_d(long j, NPLogger nPLogger, String str);

    public static final native void NPLogger_e(long j, NPLogger nPLogger, String str);

    public static final native void NPLogger_fatal(long j, NPLogger nPLogger, String str);

    public static final native void NPLogger_i(long j, NPLogger nPLogger, String str);

    public static final native long NPLogger_obtain();

    public static final native void NPLogger_setDelegate(long j, NPLogger nPLogger, long j2, LoggerDelegate loggerDelegate);

    public static final native void NPLogger_w(long j, NPLogger nPLogger, String str);

    public static final native long NPLokiParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPLokiParams_getAccessKey__SWIG_0(int i);

    public static final native String NPLokiParams_getAccessKey__SWIG_1(long j, NPLokiParams nPLokiParams);

    public static final native String NPLokiParams_getAppID(long j, NPLokiParams nPLokiParams);

    public static final native String NPLokiParams_getCacheDir(long j, NPLokiParams nPLokiParams);

    public static final native String NPLokiParams_getEffectSdkVersion(long j, NPLokiParams nPLokiParams);

    public static final native String NPLokiParams_getPlatformSdkVersion(long j, NPLokiParams nPLokiParams);

    public static final native float NPMaterialFace_getBottom(long j, NPMaterialFace nPMaterialFace);

    public static final native float NPMaterialFace_getLeft(long j, NPMaterialFace nPMaterialFace);

    public static final native float NPMaterialFace_getRight(long j, NPMaterialFace nPMaterialFace);

    public static final native float NPMaterialFace_getTop(long j, NPMaterialFace nPMaterialFace);

    public static final native long NPMaterialParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPMaterialParams_getCacheDir(long j, NPMaterialParams nPMaterialParams);

    public static final native boolean NPMaterialParams_getIsOnline(long j, NPMaterialParams nPMaterialParams);

    public static final native String NPMaterialParams_getNetworkState(long j, NPMaterialParams nPMaterialParams);

    public static final native String NPMaterialParams_getTag(long j, NPMaterialParams nPMaterialParams);

    public static final native long NPMaterial_deepClone(long j, NPMaterial nPMaterial);

    public static final native long NPMaterial_getClip(long j, NPMaterial nPMaterial);

    public static final native boolean NPMaterial_getEnable(long j, NPMaterial nPMaterial);

    public static final native String NPMaterial_getExtraInfo(long j, NPMaterial nPMaterial, String str);

    public static final native ArrayList NPMaterial_getExtraKeys(long j, NPMaterial nPMaterial);

    public static final native String NPMaterial_getFilePath(long j, NPMaterial nPMaterial);

    public static final native long NPMaterial_getFollowShootStart(long j, NPMaterial nPMaterial);

    public static final native String NPMaterial_getLivePhotoID(long j, NPMaterial nPMaterial);

    public static final native int NPMaterial_getLivePhotoType(long j, NPMaterial nPMaterial);

    public static final native long NPMaterial_getLivePhotoVideo(long j, NPMaterial nPMaterial);

    public static final native String NPMaterial_getMaterialID(long j, NPMaterial nPMaterial);

    public static final native String NPMaterial_getMaterialInfo(long j, NPMaterial nPMaterial);

    public static final native ArrayList NPMaterial_getNPMaterialFaces(long j, NPMaterial nPMaterial);

    public static final native String NPMaterial_getOriginFilePath(long j, NPMaterial nPMaterial);

    public static final native long NPMaterial_getPreprocessInfo(long j, NPMaterial nPMaterial);

    public static final native long NPMaterial_getSize(long j, NPMaterial nPMaterial);

    public static final native String NPMaterial_getSlotID(long j, NPMaterial nPMaterial);

    public static final native void NPMaterial_setClip(long j, NPMaterial nPMaterial, long j2, NLEStyClip nLEStyClip);

    public static final native void NPMaterial_setEnable(long j, NPMaterial nPMaterial, boolean z);

    public static final native void NPMaterial_setExtraInfo__SWIG_0(long j, NPMaterial nPMaterial, String str, String str2);

    public static final native void NPMaterial_setExtraInfo__SWIG_1(long j, NPMaterial nPMaterial, HashMap map);

    public static final native void NPMaterial_setFilePath(long j, NPMaterial nPMaterial, String str);

    public static final native void NPMaterial_setFollowShootStart(long j, NPMaterial nPMaterial, long j2);

    public static final native void NPMaterial_setLivePhotoID(long j, NPMaterial nPMaterial, String str);

    public static final native void NPMaterial_setLivePhotoType(long j, NPMaterial nPMaterial, int i);

    public static final native void NPMaterial_setLivePhotoVideo(long j, NPMaterial nPMaterial, long j2, NPMaterial nPMaterial2);

    public static final native void NPMaterial_setMaterialID(long j, NPMaterial nPMaterial, String str);

    public static final native void NPMaterial_setMaterialInfo(long j, NPMaterial nPMaterial, String str);

    public static final native void NPMaterial_setNPMaterialFaces(long j, NPMaterial nPMaterial, ArrayList arrayList);

    public static final native void NPMaterial_setOriginFilePath(long j, NPMaterial nPMaterial, String str);

    public static final native void NPMaterial_setPreprocessInfo(long j, NPMaterial nPMaterial, long j2, NPPreprocessInfo nPPreprocessInfo);

    public static final native void NPMaterial_setSize(long j, NPMaterial nPMaterial, double d, double d2);

    public static final native void NPMaterial_setSlotID(long j, NPMaterial nPMaterial, String str);

    public static final native long NPMattingParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPMattingParams_getCacheDir(long j, NPMattingParams nPMattingParams);

    public static final native void NPMattingParams_setCacheDir(long j, NPMattingParams nPMattingParams, String str);

    public static final native long NPMediaAIAutoFillFrameParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPMediaAIAutoFillFrameParams_getCacheDir(long j, NPMediaAIAutoFillFrameParams nPMediaAIAutoFillFrameParams);

    public static final native String NPMediaAIAutoFillFrameParams_getTempCacheDir(long j, NPMediaAIAutoFillFrameParams nPMediaAIAutoFillFrameParams);

    public static final native void NPMediaAIAutoFillFrameParams_setCacheDir(long j, NPMediaAIAutoFillFrameParams nPMediaAIAutoFillFrameParams, String str);

    public static final native long NPMediaParams_SWIGSmartPtrUpcast(long j);

    public static final native boolean NPMediaParams_getAutoUnZip(long j, NPMediaParams nPMediaParams);

    public static final native String NPMediaParams_getCacheDir(long j, NPMediaParams nPMediaParams);

    public static final native String NPMediaParams_getHost(long j, NPMediaParams nPMediaParams);

    public static final native long NPMediaReverseParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPMediaReverseParams_getCacheDir(long j, NPMediaReverseParams nPMediaReverseParams);

    public static final native String NPMediaReverseParams_getTempCacheDir(long j, NPMediaReverseParams nPMediaReverseParams);

    public static final native void NPMediaReverseParams_setCacheDir(long j, NPMediaReverseParams nPMediaReverseParams, String str);

    public static final native void NPMonitor_addListener(long j, NPMonitor nPMonitor, long j2, INPMonitor iNPMonitor);

    public static final native long NPMonitor_obtain();

    public static final native void NPMonitor_onEvent__SWIG_0(long j, NPMonitor nPMonitor, String str, long j2, int i, String str2, HashMap map);

    public static final native void NPMonitor_onEvent__SWIG_1(long j, NPMonitor nPMonitor, String str, long j2, int i, String str2);

    public static final native void NPMonitor_onEvent__SWIG_2(long j, NPMonitor nPMonitor, String str, long j2, int i);

    public static final native void NPMonitor_onEvent__SWIG_3(long j, NPMonitor nPMonitor, String str, long j2);

    public static final native long NPMusicParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPNLEExtraKeyDefinition_CUSTOM_INFO_NOT_EDITABLE();

    public static final native String NPNLEExtraKeyDefinition_DYNAMIC_SUMMARY_INFO();

    public static final native String NPNLEExtraKeyDefinition_DYNAMIC_TRANSITION();

    public static final native String NPNLEExtraKeyDefinition_ORIGINAL_PRESET_SLOT_ID();

    public static final native String NPNLEExtraKeyDefinition_PRESET_BIND_KEY();

    public static final native String NPNLEExtraKeyDefinition_PRESET_VIDEO_TEMPLATE();

    public static final native String NPNLEExtraKeyDefinition_PRE_MVP_WITH_MATTING_ADAPTER();

    public static final native String NPNLEExtraKeyDefinition_SCALE_RATIO_FOR_ADAPT_MATTING();

    public static final native String NPNLEExtraKeyDefinition_SLOT_USE_AIGC();

    public static final native String NPNLEExtraKeyDefinition_SPEECH_SPEED();

    public static final native String NPNLEExtraKeyDefinition_TEMPLATE_RELATIVE_HEIGHT();

    public static final native String NPNLEExtraKeyDefinition_TEMPLATE_RELATIVE_WIDTH();

    public static final native String NPNLEExtraKeyDefinition_TEMPLATE_VIDEO_DURATION();

    public static final native String NPNLEExtraKeyDefinition_TIME_CLIP_START_BEFORE_FILL_FRAME();

    public static final native String NPNLEExtraKeyDefinition_TRANSFORM_X_FOR_ADAPT_MATTING();

    public static final native String NPNLEExtraKeyDefinition_TRANSFORM_Y_FOR_ADAPT_MATTING();

    public static final native String NPNLEExtraKeyDefinition_TTS_BIND_ID();

    public static final native String NPNLEExtraKeyDefinition_TTS_TIMBRE_ID();

    public static final native String NPNLEExtraKeyDefinition_UPDATE_CROP_WITH_AIGC_AND_SLOT_CROP();

    public static final native String NPNLEExtraKeyDefinition_VC_ORIGIN_AUDIO_PATH();

    public static final native String NPNLEExtraKeyDefinition_VC_TIMBRE_ID();

    public static final native String NPPreprocessInfo_getFrozenPath(long j, NPPreprocessInfo nPPreprocessInfo);

    public static final native String NPPreprocessInfo_getMattingWorkSpace(long j, NPPreprocessInfo nPPreprocessInfo);

    public static final native String NPPreprocessInfo_getPreprocessFailMsg(long j, NPPreprocessInfo nPPreprocessInfo);

    public static final native String NPPreprocessInfo_getPreprocessMaterialPath(long j, NPPreprocessInfo nPPreprocessInfo);

    public static final native int NPPreprocessInfo_getPreprocessType(long j, NPPreprocessInfo nPPreprocessInfo);

    public static final native String NPPreprocessInfo_getRewindPath(long j, NPPreprocessInfo nPPreprocessInfo);

    public static final native String NPPreprocessInfo_getSourceMaterialPath(long j, NPPreprocessInfo nPPreprocessInfo);

    public static final native void NPPreprocessInfo_setFrozenPath(long j, NPPreprocessInfo nPPreprocessInfo, String str);

    public static final native void NPPreprocessInfo_setMattingWorkSpace(long j, NPPreprocessInfo nPPreprocessInfo, String str);

    public static final native void NPPreprocessInfo_setPreprocessFailMsg(long j, NPPreprocessInfo nPPreprocessInfo, String str);

    public static final native void NPPreprocessInfo_setPreprocessMaterialPath(long j, NPPreprocessInfo nPPreprocessInfo, String str);

    public static final native void NPPreprocessInfo_setPreprocessType(long j, NPPreprocessInfo nPPreprocessInfo, int i);

    public static final native void NPPreprocessInfo_setRewindPath(long j, NPPreprocessInfo nPPreprocessInfo, String str);

    public static final native void NPPreprocessInfo_setSourceMaterialPath(long j, NPPreprocessInfo nPPreprocessInfo, String str);

    public static final native boolean NPPreprocessParams_getApplyFromAIGCAsyncRecovery(long j, NPPreprocessParams nPPreprocessParams);

    public static final native long NPPreprocessParams_getCallback(long j, NPPreprocessParams nPPreprocessParams);

    public static final native boolean NPPreprocessParams_getContinueApplyWithPreprocessFail(long j, NPPreprocessParams nPPreprocessParams);

    public static final native long NPPreprocessParams_getDynamicTemplateDelegate(long j, NPPreprocessParams nPPreprocessParams);

    public static final native boolean NPPreprocessParams_getNeedPreprocess(long j, NPPreprocessParams nPPreprocessParams);

    public static final native String NPPreprocessParams_getPreprocessPath(long j, NPPreprocessParams nPPreprocessParams);

    public static final native String NPPreprocessParams_getTargetModelUuid(long j, NPPreprocessParams nPPreprocessParams);

    public static final native String NPPreprocessParams_getTemplateWorkspace(long j, NPPreprocessParams nPPreprocessParams);

    public static final native boolean NPPreprocessParams_mEnableAIGCTask_get(long j, NPPreprocessParams nPPreprocessParams);

    public static final native void NPPreprocessParams_mEnableAIGCTask_set(long j, NPPreprocessParams nPPreprocessParams, boolean z);

    public static final native boolean NPPreprocessParams_mEnableMattingSlotAdapt_get(long j, NPPreprocessParams nPPreprocessParams);

    public static final native void NPPreprocessParams_mEnableMattingSlotAdapt_set(long j, NPPreprocessParams nPPreprocessParams, boolean z);

    public static final native boolean NPPreprocessParams_mUpdateMusicBeats_get(long j, NPPreprocessParams nPPreprocessParams);

    public static final native void NPPreprocessParams_mUpdateMusicBeats_set(long j, NPPreprocessParams nPPreprocessParams, boolean z);

    public static final native void NPPreprocessParams_setAIGCPreprocessDelegate(long j, NPPreprocessParams nPPreprocessParams, long j2, INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate);

    public static final native void NPPreprocessParams_setApplyFromAIGCAsyncRecovery(long j, NPPreprocessParams nPPreprocessParams, boolean z);

    public static final native void NPPreprocessParams_setCallback(long j, NPPreprocessParams nPPreprocessParams, long j2, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback);

    public static final native void NPPreprocessParams_setContinueApplyWithPreprocessFail(long j, NPPreprocessParams nPPreprocessParams, boolean z);

    public static final native void NPPreprocessParams_setCustomInfoPreprocessDelegate(long j, NPPreprocessParams nPPreprocessParams, long j2, INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate);

    public static final native void NPPreprocessParams_setDynamicTemplateDelegate(long j, NPPreprocessParams nPPreprocessParams, long j2, INPDynamicTemplateDelegate iNPDynamicTemplateDelegate);

    public static final native void NPPreprocessParams_setNeedPreprocess(long j, NPPreprocessParams nPPreprocessParams, boolean z);

    public static final native void NPPreprocessParams_setPreprocessPath(long j, NPPreprocessParams nPPreprocessParams, String str);

    public static final native void NPPreprocessParams_setTTSDelegate(long j, NPPreprocessParams nPPreprocessParams, long j2, INPPreprocessTTSDelegate iNPPreprocessTTSDelegate);

    public static final native void NPPreprocessParams_setTargetModelUuid(long j, NPPreprocessParams nPPreprocessParams, String str);

    public static final native void NPPreprocessParams_setTemplateWorkspace(long j, NPPreprocessParams nPPreprocessParams, String str);

    public static final native String NPPresetBindingUtil_PRESET_BIND_KEY_NEW_TRACK_get();

    public static final native void NPPresetBindingUtil_bindPreset(long j, NPPreset nPPreset, long j2, NLENode nLENode);

    public static final native String NPPresetBindingUtil_getPresetBindingKey();

    public static final native String NPPresetBindingUtil_getPresetID(long j, NLENode nLENode);

    public static final native HashSet NPPresetBindingUtil_getPresetIDs(long j, NLENode nLENode);

    public static final native boolean NPPresetBindingUtil_isRelated(String str, long j, NLENode nLENode);

    public static final native void NPPresetBindingUtil_removeAllPresetID(long j, NLENode nLENode);

    public static final native void NPPresetBindingUtil_unbindPreset(String str, long j, NLENode nLENode);

    public static final native String NPPreset_align_mode_get(long j, NPPreset nPPreset);

    public static final native void NPPreset_align_mode_set(long j, NPPreset nPPreset, String str);

    public static final native boolean NPPreset_containCornerBorderFilter(long j, NPPreset nPPreset);

    public static final native boolean NPPreset_containKeyFrameSlot(long j, NPPreset nPPreset);

    public static final native boolean NPPreset_containMultiEffectFilter(long j, NPPreset nPPreset);

    public static final native String NPPreset_getAllExtra(long j, NPPreset nPPreset);

    public static final native long NPPreset_getContentModel(long j, NPPreset nPPreset);

    public static final native String NPPreset_getExtra(long j, NPPreset nPPreset, String str);

    public static final native ArrayList NPPreset_getExtraKeys(long j, NPPreset nPPreset);

    public static final native String NPPreset_getPresetID(long j, NPPreset nPPreset);

    public static final native boolean NPPreset_isDynamicTemplate(long j, NPPreset nPPreset);

    public static final native boolean NPPreset_isImageTemplate_get(long j, NPPreset nPPreset);

    public static final native void NPPreset_isImageTemplate_set(long j, NPPreset nPPreset, boolean z);

    public static final native boolean NPPreset_isLivephotoTemplate_get(long j, NPPreset nPPreset);

    public static final native void NPPreset_isLivephotoTemplate_set(long j, NPPreset nPPreset, boolean z);

    public static final native boolean NPPreset_isMusicBeatsTemplate(long j, NPPreset nPPreset);

    public static final native boolean NPPreset_isVideoTemplate(long j, NPPreset nPPreset);

    public static final native boolean NPPreset_isVideoTemplateAlignCanvas(long j, NPPreset nPPreset);

    public static final native boolean NPPreset_isWithRecommendInfo_get(long j, NPPreset nPPreset);

    public static final native void NPPreset_isWithRecommendInfo_set(long j, NPPreset nPPreset, boolean z);

    public static final native void NPPreset_removeExtraWithKey(long j, NPPreset nPPreset, String str);

    public static final native void NPPreset_setAllExtra(long j, NPPreset nPPreset, String str);

    public static final native void NPPreset_setContentModel(long j, NPPreset nPPreset, long j2, NLEModel nLEModel);

    public static final native void NPPreset_setExtra(long j, NPPreset nPPreset, String str, String str2);

    public static final native String NPPreset_templateID_get(long j, NPPreset nPPreset);

    public static final native void NPPreset_templateID_set(long j, NPPreset nPPreset, String str);

    public static final native int NPPreset_templateSubType_get(long j, NPPreset nPPreset);

    public static final native void NPPreset_templateSubType_set(long j, NPPreset nPPreset, int i);

    public static final native int NPPreset_templateType_get(long j, NPPreset nPPreset);

    public static final native void NPPreset_templateType_set(long j, NPPreset nPPreset, int i);

    public static final native void NPQingyanTemplateService_makeTemplateZipPackage(long j, NLETemplateModel nLETemplateModel, String str, String str2, long j2, INPQingyanZipCallback iNPQingyanZipCallback);

    public static final native ArrayList NPRecommendAlgorithmConfig_defaultModelNamesForScene(int i);

    public static final native void NPRecommendAlgorithmFetchCallback_change_ownership(NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback, long j, boolean z);

    public static final native void NPRecommendAlgorithmFetchCallback_director_connect(NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback, long j, boolean z, boolean z2);

    public static final native void NPRecommendAlgorithmFetchCallback_onFailure(long j, NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback, long j2, ResourceError resourceError);

    public static final native void NPRecommendAlgorithmFetchCallback_onFailureSwigExplicitNPRecommendAlgorithmFetchCallback(long j, NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback, long j2, ResourceError resourceError);

    public static final native void NPRecommendAlgorithmFetchCallback_onSuccess(long j, NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback, long j2, DAVResource dAVResource);

    public static final native void NPRecommendAlgorithmFetchCallback_onSuccessSwigExplicitNPRecommendAlgorithmFetchCallback(long j, NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback, long j2, DAVResource dAVResource);

    public static final native void NPRecommendAlgorithmPrefetchTask_cancel(long j, NPRecommendAlgorithmPrefetchTask nPRecommendAlgorithmPrefetchTask);

    public static final native String NPRecommendAlgorithmPrefetchTask_getName(long j, NPRecommendAlgorithmPrefetchTask nPRecommendAlgorithmPrefetchTask);

    public static final native void NPRecommendAlgorithmPrefetchTask_run(long j, NPRecommendAlgorithmPrefetchTask nPRecommendAlgorithmPrefetchTask);

    public static final native long NPRequestInfo_getError(long j, NPRequestInfo nPRequestInfo);

    public static final native String NPRequestInfo_getRequestID(long j, NPRequestInfo nPRequestInfo);

    public static final native String NPRequestInfo_getTemplateID(long j, NPRequestInfo nPRequestInfo);

    public static final native void NPRequestInfo_setError(long j, NPRequestInfo nPRequestInfo, long j2, NPError nPError);

    public static final native void NPRequestInfo_setRequestID(long j, NPRequestInfo nPRequestInfo, String str);

    public static final native void NPRequestInfo_setTemplateID(long j, NPRequestInfo nPRequestInfo, String str);

    public static final native void NPRunnable_change_ownership(NPRunnable nPRunnable, long j, boolean z);

    public static final native void NPRunnable_director_connect(NPRunnable nPRunnable, long j, boolean z, boolean z2);

    public static final native void NPRunnable_run(long j, NPRunnable nPRunnable);

    public static final native void NPRunnable_runSwigExplicitNPRunnable(long j, NPRunnable nPRunnable);

    public static final native void NPRuntimeConfig_enableVEFeatureDatabase(long j, NPRuntimeConfig nPRuntimeConfig, boolean z);

    public static final native boolean NPRuntimeConfig_getAllResourceNeedDownload(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native boolean NPRuntimeConfig_getCenterPortraitOfMattingSaliency(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native long NPRuntimeConfig_getInstance();

    public static final native boolean NPRuntimeConfig_getVEFeatureDatabaseEnabled(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native boolean NPRuntimeConfig_get_veabtest_editor_effect_to_segment(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native long NPRuntimeConfig_get_veabtest_hot_function_opt(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native boolean NPRuntimeConfig_get_veabtest_native_opt_for_saliency_matting(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native boolean NPRuntimeConfig_get_veabtest_preset_preprocess_flow_opt(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native boolean NPRuntimeConfig_get_veabtest_preset_preprocess_flow_opt2(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native long NPRuntimeConfig_get_veabtest_template_cache_expireSeconds(long j, NPRuntimeConfig nPRuntimeConfig);

    public static final native void NPRuntimeConfig_setAllResourceNeedDownload(long j, NPRuntimeConfig nPRuntimeConfig, boolean z);

    public static final native void NPRuntimeConfig_updateCenterPortraitOfMattingSaliency(long j, NPRuntimeConfig nPRuntimeConfig, boolean z);

    public static final native float NPScoreFeatureInfo_score_get(long j, NPScoreFeatureInfo nPScoreFeatureInfo);

    public static final native void NPScoreFeatureInfo_score_set(long j, NPScoreFeatureInfo nPScoreFeatureInfo, float f);

    public static final native double NPScoreFeatureInfo_timestamp_get(long j, NPScoreFeatureInfo nPScoreFeatureInfo);

    public static final native void NPScoreFeatureInfo_timestamp_set(long j, NPScoreFeatureInfo nPScoreFeatureInfo, double d);

    public static final native boolean NPSlotMappingInfo_adaptRecommendForFollowShoot(long j, NPPreset nPPreset, long j2, NPApplyTarget nPApplyTarget, ArrayList arrayList);

    public static final native boolean NPSlotMappingInfo_containsRecommendInfo(long j, NPPreset nPPreset);

    public static final native ArrayList NPSlotMappingInfo_getSlotsByMaterialID__SWIG_0(long j, NLEModel nLEModel, String str);

    public static final native ArrayList NPSlotMappingInfo_getSlotsByMaterialID__SWIG_1(ArrayList arrayList, String str, boolean z);

    public static final native ArrayList NPSlotMappingInfo_getSlotsByMaterialID__SWIG_2(ArrayList arrayList, String str);

    public static final native ArrayList NPSlotMappingInfo_getSlotsBySegmentUUID__SWIG_0(ArrayList arrayList, String str, boolean z);

    public static final native ArrayList NPSlotMappingInfo_getSlotsBySegmentUUID__SWIG_1(ArrayList arrayList, String str);

    public static final native boolean NPSlotMappingInfo_isRepoductionSlot(long j, NLEModel nLEModel, long j2, NLETrackSlot nLETrackSlot);

    public static final native String NPSummaryEncoder_encodeFromPreset(long j, NPSummaryEncoder nPSummaryEncoder, long j2, NPPreset nPPreset);

    public static final native String NPSummaryEncoder_encodeFromTemplateModel(long j, NPSummaryEncoder nPSummaryEncoder, long j2, NLETemplateModel nLETemplateModel);

    public static final native long NPTTSRequestInfo_SWIGSmartPtrUpcast(long j);

    public static final native String NPTTSSlotInfo_getKeyUUID(long j, NPTTSSlotInfo nPTTSSlotInfo);

    public static final native String NPTTSSlotInfo_getSpeakerID(long j, NPTTSSlotInfo nPTTSSlotInfo);

    public static final native float NPTTSSlotInfo_getSpeed(long j, NPTTSSlotInfo nPTTSSlotInfo);

    public static final native String NPTTSSlotInfo_getText(long j, NPTTSSlotInfo nPTTSSlotInfo);

    public static final native String NPTemplateErrorDefines_SERVER_ERROR_TOAST_KEY();

    public static final native String NPTemplateErrorDefines_TEMPLATE_ERROR_DOMAIN();

    public static final native boolean NPTemplateInfoContext_enableCloneSlots_get(long j, NPTemplateInfoContext nPTemplateInfoContext);

    public static final native void NPTemplateInfoContext_enableCloneSlots_set(long j, NPTemplateInfoContext nPTemplateInfoContext, boolean z);

    public static final native int NPTemplateInfoContext_expectSlotCount_get(long j, NPTemplateInfoContext nPTemplateInfoContext);

    public static final native void NPTemplateInfoContext_expectSlotCount_set(long j, NPTemplateInfoContext nPTemplateInfoContext, int i);

    public static final native long NPTemplateParams_SWIGSmartPtrUpcast(long j);

    public static final native String NPTemplateParams_getCacheDir(long j, NPTemplateParams nPTemplateParams);

    public static final native void NPThreadPoolExecutor_setAndroidExecutor(long j, NPAndroidExecutor nPAndroidExecutor);

    public static final native double NPTransformInfo_bottom_left_x_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_bottom_left_x_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_bottom_left_y_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_bottom_left_y_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_bottom_right_x_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_bottom_right_x_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_bottom_right_y_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_bottom_right_y_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_position_x_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_position_x_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_position_y_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_position_y_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_rotation_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_rotation_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_scale_x_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_scale_x_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_scale_y_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_scale_y_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_top_left_x_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_top_left_x_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_top_left_y_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_top_left_y_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_top_right_x_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_top_right_x_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native double NPTransformInfo_top_right_y_get(long j, NPTransformInfo nPTransformInfo);

    public static final native void NPTransformInfo_top_right_y_set(long j, NPTransformInfo nPTransformInfo, double d);

    public static final native long NPVideoMaterial_SWIGSmartPtrUpcast(long j);

    public static final native long NPVideoMaterial_getDuration(long j, NPVideoMaterial nPVideoMaterial);

    public static final native long NPVideoMaterial_getEndTime(long j, NPVideoMaterial nPVideoMaterial);

    public static final native long NPVideoMaterial_getStartTime(long j, NPVideoMaterial nPVideoMaterial);

    public static final native void NPVideoMaterial_setTimeRange(long j, NPVideoMaterial nPVideoMaterial, long j2, long j3);

    public static final native long NPVideoSlotInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NPVideoSlotInfo_clip_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_clip_set(long j, NPVideoSlotInfo nPVideoSlotInfo, long j2, NLEStyClip nLEStyClip);

    public static final native long NPVideoSlotInfo_createVideoSlotInfo(long j, NLETrackSlot nLETrackSlot);

    public static final native long NPVideoSlotInfo_dynamicCast(long j, NPBaseSlotInfo nPBaseSlotInfo);

    public static final native long NPVideoSlotInfo_fromString(String str);

    public static final native long NPVideoSlotInfo_getVideoTrackSlotFromVideoSlotInfo(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native boolean NPVideoSlotInfo_isUserMaterial_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_isUserMaterial_set(long j, NPVideoSlotInfo nPVideoSlotInfo, boolean z);

    public static final native float NPVideoSlotInfo_mirrorX_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_mirrorX_set(long j, NPVideoSlotInfo nPVideoSlotInfo, float f);

    public static final native float NPVideoSlotInfo_mirrorY_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_mirrorY_set(long j, NPVideoSlotInfo nPVideoSlotInfo, float f);

    public static final native String NPVideoSlotInfo_path_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_path_set(long j, NPVideoSlotInfo nPVideoSlotInfo, String str);

    public static final native long NPVideoSlotInfo_resEndTime_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_resEndTime_set(long j, NPVideoSlotInfo nPVideoSlotInfo, long j2);

    public static final native long NPVideoSlotInfo_resStartTime_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_resStartTime_set(long j, NPVideoSlotInfo nPVideoSlotInfo, long j2);

    public static final native float NPVideoSlotInfo_rotation_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_rotation_set(long j, NPVideoSlotInfo nPVideoSlotInfo, float f);

    public static final native float NPVideoSlotInfo_scale_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_scale_set(long j, NPVideoSlotInfo nPVideoSlotInfo, float f);

    public static final native float NPVideoSlotInfo_speed_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_speed_set(long j, NPVideoSlotInfo nPVideoSlotInfo, float f);

    public static final native String NPVideoSlotInfo_toString(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native float NPVideoSlotInfo_transformX_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_transformX_set(long j, NPVideoSlotInfo nPVideoSlotInfo, float f);

    public static final native float NPVideoSlotInfo_transformY_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_transformY_set(long j, NPVideoSlotInfo nPVideoSlotInfo, float f);

    public static final native float NPVideoSlotInfo_volume_get(long j, NPVideoSlotInfo nPVideoSlotInfo);

    public static final native void NPVideoSlotInfo_volume_set(long j, NPVideoSlotInfo nPVideoSlotInfo, float f);

    public static final native String PRE_AIGC_FACE_DETECT_MARK_get();

    public static final native long ResourceError_davResource_get(long j, ResourceError resourceError);

    public static final native void ResourceError_davResource_set(long j, ResourceError resourceError, long j2, DAVResource dAVResource);

    public static final native int ResourceError_errCode_get(long j, ResourceError resourceError);

    public static final native void ResourceError_errCode_set(long j, ResourceError resourceError, int i);

    public static final native String ResourceError_errMsg_get(long j, ResourceError resourceError);

    public static final native void ResourceError_errMsg_set(long j, ResourceError resourceError, String str);

    public static final native long SlotChangeInfo_audiotSlotInfo_get(long j, SlotChangeInfo slotChangeInfo);

    public static final native void SlotChangeInfo_audiotSlotInfo_set(long j, SlotChangeInfo slotChangeInfo, long j2, NPAudioSlotInfo nPAudioSlotInfo);

    public static final native int SlotChangeInfo_changeType_get(long j, SlotChangeInfo slotChangeInfo);

    public static final native void SlotChangeInfo_changeType_set(long j, SlotChangeInfo slotChangeInfo, int i);

    public static final native long SlotChangeInfo_createAudioSlotChangeInfo(long j, NLETrackSlot nLETrackSlot, long j2, NLETrackSlot nLETrackSlot2);

    public static final native long SlotChangeInfo_createEffectSlotChangeInfo(long j, NLETrackSlot nLETrackSlot, long j2, NLETrackSlot nLETrackSlot2);

    public static final native long SlotChangeInfo_createVideoSlotChangeInfo(long j, NLETrackSlot nLETrackSlot, long j2, NLETrackSlot nLETrackSlot2);

    public static final native long SlotChangeInfo_effectSlotInfo_get(long j, SlotChangeInfo slotChangeInfo);

    public static final native void SlotChangeInfo_effectSlotInfo_set(long j, SlotChangeInfo slotChangeInfo, long j2, NPEffectSlotInfo nPEffectSlotInfo);

    public static final native long SlotChangeInfo_newSlotInfo_get(long j, SlotChangeInfo slotChangeInfo);

    public static final native void SlotChangeInfo_newSlotInfo_set(long j, SlotChangeInfo slotChangeInfo, long j2, NPBaseSlotInfo nPBaseSlotInfo);

    public static final native long SlotChangeInfo_oriSlotInfo_get(long j, SlotChangeInfo slotChangeInfo);

    public static final native void SlotChangeInfo_oriSlotInfo_set(long j, SlotChangeInfo slotChangeInfo, long j2, NPBaseSlotInfo nPBaseSlotInfo);

    public static final native float TEMPLATE_GENERAL_RATIO_get();

    public static final native String TemplatePackInfo_capabilitiesJson_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_capabilitiesJson_set(long j, TemplatePackInfo templatePackInfo, String str);

    public static final native long TemplatePackInfo_createTemplatePackInfo();

    public static final native String TemplatePackInfo_extraResourcePath_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_extraResourcePath_set(long j, TemplatePackInfo templatePackInfo, String str);

    public static final native long TemplatePackInfo_limitMaxSize_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_limitMaxSize_set(long j, TemplatePackInfo templatePackInfo, long j2, NLESize nLESize);

    public static final native boolean TemplatePackInfo_referenceOriginBitRate_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_referenceOriginBitRate_set(long j, TemplatePackInfo templatePackInfo, boolean z);

    public static final native String TemplatePackInfo_resourceWorkspace_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_resourceWorkspace_set(long j, TemplatePackInfo templatePackInfo, String str);

    public static final native long TemplatePackInfo_templateModel_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_templateModel_set(long j, TemplatePackInfo templatePackInfo, long j2, NLETemplateModel nLETemplateModel);

    public static final native int TemplatePackInfo_videoBitRate_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_videoBitRate_set(long j, TemplatePackInfo templatePackInfo, int i);

    public static final native boolean TemplatePackInfo_videoOnlyIfNeed_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_videoOnlyIfNeed_set(long j, TemplatePackInfo templatePackInfo, boolean z);

    public static final native String TemplatePackInfo_zipFolder_get(long j, TemplatePackInfo templatePackInfo);

    public static final native void TemplatePackInfo_zipFolder_set(long j, TemplatePackInfo templatePackInfo, String str);

    public static final native int TrackChangeInfo_changeType_get(long j, TrackChangeInfo trackChangeInfo);

    public static final native void TrackChangeInfo_changeType_set(long j, TrackChangeInfo trackChangeInfo, int i);

    public static final native long TrackChangeInfo_createAudioTrackChangeInfo(long j, NLETrack nLETrack, long j2, NLETrack nLETrack2);

    public static final native long TrackChangeInfo_createEffectTrackChangeInfo(long j, NLETrack nLETrack, long j2, NLETrack nLETrack2);

    public static final native long TrackChangeInfo_createTrackChangeInfoBetweenSameUUIDTracks(long j, NLETrack nLETrack, long j2, NLETrack nLETrack2);

    public static final native ArrayList TrackChangeInfo_createTrackChangeInfos();

    public static final native ArrayList TrackChangeInfo_getSlotChangeInfos(long j, TrackChangeInfo trackChangeInfo);

    public static final native long TrackChangeInfo_newTrack_get(long j, TrackChangeInfo trackChangeInfo);

    public static final native void TrackChangeInfo_newTrack_set(long j, TrackChangeInfo trackChangeInfo, long j2, NLETrack nLETrack);

    public static final native long TrackChangeInfo_oriTrack_get(long j, TrackChangeInfo trackChangeInfo);

    public static final native void TrackChangeInfo_oriTrack_set(long j, TrackChangeInfo trackChangeInfo, long j2, NLETrack nLETrack);

    public static final native void TrackChangeInfo_setSlotChangeInfos(long j, TrackChangeInfo trackChangeInfo, ArrayList arrayList);

    public static final native String TrackChangeInfo_trackID_get(long j, TrackChangeInfo trackChangeInfo);

    public static final native void TrackChangeInfo_trackID_set(long j, TrackChangeInfo trackChangeInfo, String str);

    public static final native int TrackChangeInfo_trackType_get(long j, TrackChangeInfo trackChangeInfo);

    public static final native void TrackChangeInfo_trackType_set(long j, TrackChangeInfo trackChangeInfo, int i);

    public static final native String USE_ORIGIN_CLIPSTARTTIME_get();

    public static final native void delete_EffectTaskUtils(long j);

    public static final native void delete_INPDynamicTemplateDelegate(long j);

    public static final native void delete_INPDynamicTemplateResultCallback(long j);

    public static final native void delete_INPEffectCamZipProgressCallback(long j);

    public static final native void delete_INPMonitor(long j);

    public static final native void delete_INPPreprocessAIGCCallback(long j);

    public static final native void delete_INPPreprocessAIGCDelegate(long j);

    public static final native void delete_INPPreprocessCustomInfoCallback(long j);

    public static final native void delete_INPPreprocessCustomInfoDelegate(long j);

    public static final native void delete_INPPreprocessTTSCallback(long j);

    public static final native void delete_INPPreprocessTTSDelegate(long j);

    public static final native void delete_INPQingyanZipCallback(long j);

    public static final native void delete_LoggerDelegate(long j);

    public static final native void delete_LoggerListener(long j);

    public static final native void delete_NPAIGCParams(long j);

    public static final native void delete_NPAIGCRequestInfo(long j);

    public static final native void delete_NPAIGCResource(long j);

    public static final native void delete_NPAIGCSlotInfo(long j);

    public static final native void delete_NPAIOutpaintingImpl(long j);

    public static final native void delete_NPAlgorithmParams(long j);

    public static final native void delete_NPAndroidExecutor(long j);

    public static final native void delete_NPApplyTarget(long j);

    public static final native void delete_NPArtistParams(long j);

    public static final native void delete_NPAudioSlotInfo(long j);

    public static final native void delete_NPBaseParams(long j);

    public static final native void delete_NPBaseSlotInfo(long j);

    public static final native void delete_NPBeautyVimoParams(long j);

    public static final native void delete_NPCalUtil(long j);

    public static final native void delete_NPConfig(long j);

    public static final native void delete_NPConfigFetcher(long j);

    public static final native void delete_NPCustomInfoResource(long j);

    public static final native void delete_NPCustomRequestInfo(long j);

    public static final native void delete_NPCustomSlotInfo(long j);

    public static final native void delete_NPDynamicResult(long j);

    public static final native void delete_NPDynamicSlotInfo(long j);

    public static final native void delete_NPDynamicSlotUtil(long j);

    public static final native void delete_NPDynamicTemplate(long j);

    public static final native void delete_NPEffectCamTemplateService(long j);

    public static final native void delete_NPEffectSlotInfo(long j);

    public static final native void delete_NPError(long j);

    public static final native void delete_NPFaceFeatureInfo(long j);

    public static final native void delete_NPFeatureInfo(long j);

    public static final native void delete_NPFeatureInfoUtil(long j);

    public static final native void delete_NPFollowShootParam(long j);

    public static final native void delete_NPGamePlayCallback(long j);

    public static final native void delete_NPGameplayParams(long j);

    public static final native void delete_NPGenericTemplateApplyCallback(long j);

    public static final native void delete_NPGenericTemplateInfo(long j);

    public static final native void delete_NPGenericTemplatePreProcessCallback(long j);

    public static final native void delete_NPGenericTemplatePreprocessMaterialCallback(long j);

    public static final native void delete_NPGenericTemplatePresetProcessCallback(long j);

    public static final native void delete_NPGenericTemplateService(long j);

    public static final native void delete_NPGenericTemplateServiceConfig(long j);

    public static final native void delete_NPImageMaterial(long j);

    public static final native void delete_NPInjectParams(long j);

    public static final native void delete_NPLogger(long j);

    public static final native void delete_NPLokiParams(long j);

    public static final native void delete_NPMaterial(long j);

    public static final native void delete_NPMaterialFace(long j);

    public static final native void delete_NPMaterialParams(long j);

    public static final native void delete_NPMattingParams(long j);

    public static final native void delete_NPMediaAIAutoFillFrameParams(long j);

    public static final native void delete_NPMediaParams(long j);

    public static final native void delete_NPMediaReverseParams(long j);

    public static final native void delete_NPMonitor(long j);

    public static final native void delete_NPMusicParams(long j);

    public static final native void delete_NPNLEExtraKeyDefinition(long j);

    public static final native void delete_NPPreprocessInfo(long j);

    public static final native void delete_NPPreprocessParams(long j);

    public static final native void delete_NPPreset(long j);

    public static final native void delete_NPPresetBindingUtil(long j);

    public static final native void delete_NPQingyanTemplateService(long j);

    public static final native void delete_NPRecommendAlgorithmConfig(long j);

    public static final native void delete_NPRecommendAlgorithmFetchCallback(long j);

    public static final native void delete_NPRecommendAlgorithmPrefetchTask(long j);

    public static final native void delete_NPRequestInfo(long j);

    public static final native void delete_NPRunnable(long j);

    public static final native void delete_NPRuntimeConfig(long j);

    public static final native void delete_NPScoreFeatureInfo(long j);

    public static final native void delete_NPSlotMappingInfo(long j);

    public static final native void delete_NPSummaryEncoder(long j);

    public static final native void delete_NPTTSRequestInfo(long j);

    public static final native void delete_NPTTSSlotInfo(long j);

    public static final native void delete_NPTemplateErrorDefines(long j);

    public static final native void delete_NPTemplateInfoContext(long j);

    public static final native void delete_NPTemplateParams(long j);

    public static final native void delete_NPThreadPoolExecutor(long j);

    public static final native void delete_NPTransformInfo(long j);

    public static final native void delete_NPVideoMaterial(long j);

    public static final native void delete_NPVideoSlotInfo(long j);

    public static final native void delete_ResourceError(long j);

    public static final native void delete_SlotChangeInfo(long j);

    public static final native void delete_TemplatePackInfo(long j);

    public static final native void delete_TrackChangeInfo(long j);

    public static final native long new_EffectTaskUtils();

    public static final native long new_INPDynamicTemplateDelegate();

    public static final native long new_INPDynamicTemplateResultCallback(long j, long j2, long j3);

    public static final native long new_INPEffectCamZipProgressCallback();

    public static final native long new_INPMonitor();

    public static final native long new_INPPreprocessAIGCCallback();

    public static final native long new_INPPreprocessAIGCDelegate();

    public static final native long new_INPPreprocessCustomInfoCallback();

    public static final native long new_INPPreprocessCustomInfoDelegate();

    public static final native long new_INPPreprocessTTSCallback();

    public static final native long new_INPPreprocessTTSDelegate();

    public static final native long new_INPQingyanZipCallback();

    public static final native long new_LoggerListener();

    public static final native long new_NPAIGCParams(long j, NPBaseParams nPBaseParams);

    public static final native long new_NPAIGCRequestInfo__SWIG_0(String str, String str2, int i, long j, NPError nPError, int i2);

    public static final native long new_NPAIGCRequestInfo__SWIG_1(String str, String str2, int i, long j, NPError nPError);

    public static final native long new_NPAIGCRequestInfo__SWIG_2(String str, String str2, int i);

    public static final native long new_NPAIGCResource();

    public static final native long new_NPAIGCSlotInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i);

    public static final native long new_NPAIOutpaintingImpl();

    public static final native long new_NPAlgorithmParams(long j, NPBaseParams nPBaseParams, String str);

    public static final native long new_NPAndroidExecutor();

    public static final native long new_NPApplyTarget(long j, NLEModel nLEModel);

    public static final native long new_NPArtistParams(long j, NPBaseParams nPBaseParams, String str);

    public static final native long new_NPAudioSlotInfo();

    public static final native long new_NPBaseParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i);

    public static final native long new_NPBaseSlotInfo();

    public static final native long new_NPBeautyVimoParams(long j, NPBaseParams nPBaseParams, HashMap map);

    public static final native long new_NPCalUtil();

    public static final native long new_NPConfig(long j, NPInjectParams nPInjectParams, int i);

    public static final native long new_NPCustomInfoResource();

    public static final native long new_NPCustomRequestInfo(String str, String str2, String str3);

    public static final native long new_NPCustomSlotInfo(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7);

    public static final native long new_NPDynamicResult(int i);

    public static final native long new_NPDynamicSlotInfo();

    public static final native long new_NPDynamicSlotUtil();

    public static final native long new_NPDynamicTemplate();

    public static final native long new_NPEffectCamTemplateService();

    public static final native long new_NPEffectSlotInfo();

    public static final native long new_NPError__SWIG_0();

    public static final native long new_NPError__SWIG_1(String str, int i, String str2);

    public static final native long new_NPFaceFeatureInfo();

    public static final native long new_NPFeatureInfoUtil();

    public static final native long new_NPFeatureInfo__SWIG_0();

    public static final native long new_NPFeatureInfo__SWIG_1(ArrayList arrayList, ArrayList arrayList2);

    public static final native long new_NPFollowShootParam__SWIG_0();

    public static final native long new_NPFollowShootParam__SWIG_1(String str);

    public static final native long new_NPGamePlayCallback();

    public static final native long new_NPGameplayParams(long j, NPBaseParams nPBaseParams, String str, String str2, String str3);

    public static final native long new_NPGenericTemplateApplyCallback();

    public static final native long new_NPGenericTemplateInfo__SWIG_0(int i, String str, String str2, String str3, HashMap map);

    public static final native long new_NPGenericTemplateInfo__SWIG_1(int i, String str, String str2, String str3);

    public static final native long new_NPGenericTemplateInfo__SWIG_2();

    public static final native long new_NPGenericTemplatePreProcessCallback();

    public static final native long new_NPGenericTemplatePreprocessMaterialCallback();

    public static final native long new_NPGenericTemplatePresetProcessCallback();

    public static final native long new_NPGenericTemplateService(long j, NPGenericTemplateServiceConfig nPGenericTemplateServiceConfig);

    public static final native long new_NPGenericTemplateServiceConfig();

    public static final native long new_NPImageMaterial(String str, String str2, double d, double d2);

    public static final native long new_NPInjectParams__SWIG_0();

    public static final native long new_NPInjectParams__SWIG_1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15);

    public static final native long new_NPLogger();

    public static final native long new_NPLokiParams(long j, NPBaseParams nPBaseParams, String str);

    public static final native long new_NPMaterialFace(float f, float f2, float f3, float f4);

    public static final native long new_NPMaterialParams(long j, NPBaseParams nPBaseParams, String str);

    public static final native long new_NPMaterial__SWIG_0(String str, String str2);

    public static final native long new_NPMaterial__SWIG_1(String str, String str2, double d, double d2);

    public static final native long new_NPMattingParams(long j, NPBaseParams nPBaseParams);

    public static final native long new_NPMediaAIAutoFillFrameParams(long j, NPBaseParams nPBaseParams);

    public static final native long new_NPMediaParams(long j, NPBaseParams nPBaseParams);

    public static final native long new_NPMediaReverseParams(long j, NPBaseParams nPBaseParams);

    public static final native long new_NPMonitor();

    public static final native long new_NPMusicParams(long j, NPBaseParams nPBaseParams);

    public static final native long new_NPNLEExtraKeyDefinition();

    public static final native long new_NPPreprocessInfo__SWIG_0();

    public static final native long new_NPPreprocessInfo__SWIG_1(String str, int i, String str2);

    public static final native long new_NPPreprocessInfo__SWIG_2(String str, int i);

    public static final native long new_NPPreprocessParams__SWIG_0();

    public static final native long new_NPPreprocessParams__SWIG_1(boolean z, boolean z2, String str, long j, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback);

    public static final native long new_NPPresetBindingUtil();

    public static final native long new_NPPreset__SWIG_0(String str);

    public static final native long new_NPPreset__SWIG_1(String str, long j, NLEModel nLEModel);

    public static final native long new_NPQingyanTemplateService();

    public static final native long new_NPRecommendAlgorithmConfig();

    public static final native long new_NPRecommendAlgorithmFetchCallback();

    public static final native long new_NPRecommendAlgorithmPrefetchTask__SWIG_0(long j, NPConfig nPConfig, ArrayList arrayList, long j2, NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback);

    public static final native long new_NPRecommendAlgorithmPrefetchTask__SWIG_1(long j, NPConfig nPConfig, ArrayList arrayList);

    public static final native long new_NPRequestInfo__SWIG_0(String str, String str2, long j, NPError nPError);

    public static final native long new_NPRequestInfo__SWIG_1(String str, String str2);

    public static final native long new_NPRunnable();

    public static final native long new_NPScoreFeatureInfo();

    public static final native long new_NPSlotMappingInfo();

    public static final native long new_NPSummaryEncoder();

    public static final native long new_NPTTSRequestInfo__SWIG_0(String str, String str2, long j, NPError nPError);

    public static final native long new_NPTTSRequestInfo__SWIG_1(String str, String str2);

    public static final native long new_NPTTSSlotInfo(String str, String str2, String str3, float f);

    public static final native long new_NPTemplateErrorDefines();

    public static final native long new_NPTemplateInfoContext();

    public static final native long new_NPTemplateParams(long j, NPBaseParams nPBaseParams);

    public static final native long new_NPThreadPoolExecutor();

    public static final native long new_NPTransformInfo();

    public static final native long new_NPVideoMaterial(String str, String str2, double d, double d2, long j);

    public static final native long new_NPVideoSlotInfo();

    public static final native long new_ResourceError__SWIG_0(int i, String str, long j, DAVResource dAVResource);

    public static final native long new_ResourceError__SWIG_1(int i, String str);

    public static final native long new_SlotChangeInfo(String str);

    public static final native long new_TemplatePackInfo();

    public static final native long new_TrackChangeInfo();

    public static final native void swig_module_init();

    static {
        C1876120yoR c1876120yoR = C1876120yoR.LIZ;
        if (!C1876120yoR.LIZIZ) {
            synchronized (c1876120yoR) {
                if (!C1876120yoR.LIZIZ) {
                    C0SRH c0srh = C1876120yoR.LIZJ;
                    NLE nle = NLE.LIZ;
                    if (!Intrinsics.areEqual(c0srh, NLE.LIZLLL)) {
                        C0SRH c0srh2 = NLE.LIZLLL;
                        Intrinsics.checkNotNullParameter(c0srh2, "<set-?>");
                        C1876120yoR.LIZJ = c0srh2;
                    }
                    try {
                        C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
                        if (MultiMediaEnv.LJFF == MultiMediaEnvContext.HostBuildType.INTERNAL && C1766490vxc.LIZIZ().LIZ) {
                            NLE.LIZ(C1876120yoR.LIZJ, CollectionsKt__CollectionsJVMKt.listOf("NLEPresetJni"));
                        } else {
                            C1876120yoR.LIZJ.LIZ(CollectionsKt__CollectionsJVMKt.listOf("NLEPresetJni"));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cre8.NLEPreset", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("NLEPresetJni");
                    }
                    C1876120yoR.LIZIZ = true;
                    NLE nle2 = NLE.LIZ;
                    NLE.LIZJ(CollectionsKt__CollectionsJVMKt.listOf("NLEPresetJni"));
                }
            }
        }
        swig_module_init();
    }

    public static void SwigDirector_NPGenericTemplatePreProcessCallback_onSuccess(NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback) {
        nPGenericTemplatePreProcessCallback.onSuccess();
    }

    public static void SwigDirector_NPRunnable_run(NPRunnable nPRunnable) {
        nPRunnable.run();
    }

    public static void SwigDirector_INPEffectCamZipProgressCallback_onProgress(INPEffectCamZipProgressCallback iNPEffectCamZipProgressCallback, float f) {
        iNPEffectCamZipProgressCallback.onProgress(f);
    }

    public static void SwigDirector_INPPreprocessAIGCDelegate_preparedAIGCTaskIDList(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, ArrayList arrayList) {
        iNPPreprocessAIGCDelegate.preparedAIGCTaskIDList(arrayList);
    }

    public static void SwigDirector_INPQingyanZipCallback_onProgress(INPQingyanZipCallback iNPQingyanZipCallback, float f) {
        iNPQingyanZipCallback.onProgress(f);
    }

    public static void SwigDirector_NPAndroidExecutor_cancelById(NPAndroidExecutor nPAndroidExecutor, long j) {
        nPAndroidExecutor.cancelById(j);
    }

    public static void SwigDirector_NPGamePlayCallback_onProgress(NPGamePlayCallback nPGamePlayCallback, float f) {
        nPGamePlayCallback.onProgress(f);
    }

    public static void SwigDirector_NPGenericTemplateApplyCallback_onDiffCompletion(NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, ArrayList arrayList) {
        nPGenericTemplateApplyCallback.onDiffCompletion(arrayList);
    }

    public static void SwigDirector_NPGenericTemplateApplyCallback_onProgress(NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, float f) {
        nPGenericTemplateApplyCallback.onProgress(f);
    }

    public static void SwigDirector_NPGenericTemplatePreProcessCallback_onProgress(NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, float f) {
        nPGenericTemplatePreProcessCallback.onProgress(f);
    }

    public static void SwigDirector_NPGenericTemplatePreprocessMaterialCallback_onProgress(NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, float f) {
        nPGenericTemplatePreprocessMaterialCallback.onProgress(f);
    }

    public static void SwigDirector_NPGenericTemplatePresetProcessCallback_onProgress(NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, float f) {
        nPGenericTemplatePresetProcessCallback.onProgress(f);
    }

    public static void SwigDirector_INPPreprocessAIGCDelegate_cancel(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j) {
        NPAIGCRequestInfo nPAIGCRequestInfo;
        if (j == 0) {
            nPAIGCRequestInfo = null;
        } else {
            nPAIGCRequestInfo = new NPAIGCRequestInfo(j, true);
        }
        iNPPreprocessAIGCDelegate.cancel(nPAIGCRequestInfo);
    }

    public static void SwigDirector_INPPreprocessAIGCDelegate_start(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j) {
        NPAIGCRequestInfo nPAIGCRequestInfo;
        if (j == 0) {
            nPAIGCRequestInfo = null;
        } else {
            nPAIGCRequestInfo = new NPAIGCRequestInfo(j, true);
        }
        iNPPreprocessAIGCDelegate.start(nPAIGCRequestInfo);
    }

    public static void SwigDirector_INPPreprocessCustomInfoDelegate_cancel(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j) {
        NPCustomRequestInfo nPCustomRequestInfo;
        if (j == 0) {
            nPCustomRequestInfo = null;
        } else {
            nPCustomRequestInfo = new NPCustomRequestInfo(j, true);
        }
        iNPPreprocessCustomInfoDelegate.cancel(nPCustomRequestInfo);
    }

    public static void SwigDirector_INPPreprocessCustomInfoDelegate_start(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j) {
        NPCustomRequestInfo nPCustomRequestInfo;
        if (j == 0) {
            nPCustomRequestInfo = null;
        } else {
            nPCustomRequestInfo = new NPCustomRequestInfo(j, true);
        }
        iNPPreprocessCustomInfoDelegate.start(nPCustomRequestInfo);
    }

    public static void SwigDirector_INPPreprocessTTSDelegate_cancel(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j) {
        NPTTSRequestInfo nPTTSRequestInfo;
        if (j == 0) {
            nPTTSRequestInfo = null;
        } else {
            nPTTSRequestInfo = new NPTTSRequestInfo(j, true);
        }
        iNPPreprocessTTSDelegate.cancel(nPTTSRequestInfo);
    }

    public static void SwigDirector_INPPreprocessTTSDelegate_start(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j) {
        NPTTSRequestInfo nPTTSRequestInfo;
        if (j == 0) {
            nPTTSRequestInfo = null;
        } else {
            nPTTSRequestInfo = new NPTTSRequestInfo(j, true);
        }
        iNPPreprocessTTSDelegate.start(nPTTSRequestInfo);
    }

    public static void SwigDirector_NPGenericTemplateApplyCallback_onFailure(NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        nPGenericTemplateApplyCallback.onFailure(nPError);
    }

    public static void SwigDirector_NPGenericTemplatePreProcessCallback_onFailure(NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        nPGenericTemplatePreProcessCallback.onFailure(nPError);
    }

    public static void SwigDirector_NPGenericTemplatePresetProcessCallback_onFailure(NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        nPGenericTemplatePresetProcessCallback.onFailure(nPError);
    }

    public static void SwigDirector_NPGenericTemplatePresetProcessCallback_onSuccess(NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, long j) {
        NPPreset nPPreset;
        if (j == 0) {
            nPPreset = null;
        } else {
            nPPreset = new NPPreset(j, true);
        }
        nPGenericTemplatePresetProcessCallback.onSuccess(nPPreset);
    }

    public static void SwigDirector_NPRecommendAlgorithmFetchCallback_onFailure(NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback, long j) {
        ResourceError resourceError;
        if (j == 0) {
            resourceError = null;
        } else {
            resourceError = new ResourceError(j, true);
        }
        nPRecommendAlgorithmFetchCallback.onFailure(resourceError);
    }

    public static void SwigDirector_NPRecommendAlgorithmFetchCallback_onSuccess(NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback, long j) {
        DAVResource dAVResource;
        if (j == 0) {
            dAVResource = null;
        } else {
            dAVResource = new DAVResource(j, true);
        }
        nPRecommendAlgorithmFetchCallback.onSuccess(dAVResource);
    }

    public static void SwigDirector_INPDynamicTemplateDelegate_cancel(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2) {
        iNPDynamicTemplateDelegate.cancel(str, str2);
    }

    public static void SwigDirector_INPDynamicTemplateDelegate_start(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2) {
        iNPDynamicTemplateDelegate.start(str, str2);
    }

    public static void SwigDirector_INPPreprocessCustomInfoCallback_onProgress(INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, float f) {
        iNPPreprocessCustomInfoCallback.onProgress(str, f);
    }

    public static void SwigDirector_INPPreprocessCustomInfoCallback_onSuccess(INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, ArrayList arrayList) {
        iNPPreprocessCustomInfoCallback.onSuccess(str, arrayList);
    }

    public static void SwigDirector_INPQingyanZipCallback_onFinish(INPQingyanZipCallback iNPQingyanZipCallback, String str, String str2) {
        iNPQingyanZipCallback.onFinish(str, str2);
    }

    public static void SwigDirector_NPGamePlayCallback_onError(NPGamePlayCallback nPGamePlayCallback, int i, String str) {
        nPGamePlayCallback.onError(i, str);
    }

    public static void SwigDirector_NPGenericTemplatePreprocessMaterialCallback_onSuccess(NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, boolean z, ArrayList arrayList) {
        nPGenericTemplatePreprocessMaterialCallback.onSuccess(z, arrayList);
    }

    public static boolean SwigDirector_INPPreprocessAIGCDelegate_checkContentWithAlg(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, String str2) {
        return iNPPreprocessAIGCDelegate.checkContentWithAlg(str, str2);
    }

    public static void SwigDirector_LoggerListener_onLog(LoggerListener loggerListener, int i, String str) {
        loggerListener.onLog(LogLevel.swigToEnum(i), str);
    }

    public static void SwigDirector_NPGamePlayCallback_onSuccess(NPGamePlayCallback nPGamePlayCallback, String str, int i) {
        nPGamePlayCallback.onSuccess(str, NPGamePlayResourceType.swigToEnum(i));
    }

    public static void SwigDirector_INPPreprocessAIGCDelegate_error(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        iNPPreprocessAIGCDelegate.error(str, nPError);
    }

    public static void SwigDirector_INPPreprocessAIGCDelegate_finish(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j, long j2) {
        NPAIGCRequestInfo nPAIGCRequestInfo;
        NPError nPError = null;
        if (j == 0) {
            nPAIGCRequestInfo = null;
        } else {
            nPAIGCRequestInfo = new NPAIGCRequestInfo(j, true);
        }
        if (j2 != 0) {
            nPError = new NPError(j2, true);
        }
        iNPPreprocessAIGCDelegate.finish(nPAIGCRequestInfo, nPError);
    }

    public static void SwigDirector_INPPreprocessCustomInfoCallback_onFailure(INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, String str, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        iNPPreprocessCustomInfoCallback.onFailure(str, nPError);
    }

    public static void SwigDirector_INPPreprocessCustomInfoDelegate_error(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j, long j2) {
        NPCustomRequestInfo nPCustomRequestInfo;
        NPError nPError = null;
        if (j == 0) {
            nPCustomRequestInfo = null;
        } else {
            nPCustomRequestInfo = new NPCustomRequestInfo(j, true);
        }
        if (j2 != 0) {
            nPError = new NPError(j2, true);
        }
        iNPPreprocessCustomInfoDelegate.error(nPCustomRequestInfo, nPError);
    }

    public static void SwigDirector_INPPreprocessCustomInfoDelegate_finish(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j, long j2) {
        NPCustomRequestInfo nPCustomRequestInfo;
        NPError nPError = null;
        if (j == 0) {
            nPCustomRequestInfo = null;
        } else {
            nPCustomRequestInfo = new NPCustomRequestInfo(j, true);
        }
        if (j2 != 0) {
            nPError = new NPError(j2, true);
        }
        iNPPreprocessCustomInfoDelegate.finish(nPCustomRequestInfo, nPError);
    }

    public static void SwigDirector_INPPreprocessTTSDelegate_error(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, String str, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        iNPPreprocessTTSDelegate.error(str, nPError);
    }

    public static void SwigDirector_INPPreprocessTTSDelegate_finish(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j, long j2) {
        NPTTSRequestInfo nPTTSRequestInfo;
        NPError nPError = null;
        if (j == 0) {
            nPTTSRequestInfo = null;
        } else {
            nPTTSRequestInfo = new NPTTSRequestInfo(j, true);
        }
        if (j2 != 0) {
            nPError = new NPError(j2, true);
        }
        iNPPreprocessTTSDelegate.finish(nPTTSRequestInfo, nPError);
    }

    public static long SwigDirector_NPAndroidExecutor_commit(NPAndroidExecutor nPAndroidExecutor, String str, long j) {
        NPRunnable nPRunnable;
        if (j == 0) {
            nPRunnable = null;
        } else {
            nPRunnable = new NPRunnable(j, true);
        }
        return nPAndroidExecutor.commit(str, nPRunnable);
    }

    public static long SwigDirector_NPAndroidExecutor_postDelayed(NPAndroidExecutor nPAndroidExecutor, long j, long j2) {
        NPRunnable nPRunnable;
        if (j == 0) {
            nPRunnable = null;
        } else {
            nPRunnable = new NPRunnable(j, true);
        }
        return nPAndroidExecutor.postDelayed(nPRunnable, j2);
    }

    public static void SwigDirector_NPGenericTemplateApplyCallback_onSuccess(NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, long j, ArrayList arrayList) {
        NPApplyTarget nPApplyTarget;
        if (j == 0) {
            nPApplyTarget = null;
        } else {
            nPApplyTarget = new NPApplyTarget(j, true);
        }
        nPGenericTemplateApplyCallback.onSuccess(nPApplyTarget, arrayList);
    }

    public static void SwigDirector_NPGenericTemplatePreprocessMaterialCallback_onFailure(NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, ArrayList arrayList, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        nPGenericTemplatePreprocessMaterialCallback.onFailure(arrayList, nPError);
    }

    public static void SwigDirector_INPPreprocessAIGCCallback_onProgress(INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, float f) {
        iNPPreprocessAIGCCallback.onProgress(str, str2, f);
    }

    public static void SwigDirector_INPPreprocessAIGCCallback_onSuccess(INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, ArrayList arrayList) {
        iNPPreprocessAIGCCallback.onSuccess(str, str2, arrayList);
    }

    public static void SwigDirector_INPPreprocessTTSCallback_onProgress(INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, float f) {
        iNPPreprocessTTSCallback.onProgress(str, str2, f);
    }

    public static void SwigDirector_INPPreprocessTTSCallback_onSuccess(INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, ArrayList arrayList) {
        iNPPreprocessTTSCallback.onSuccess(str, str2, arrayList);
    }

    public static void SwigDirector_INPDynamicTemplateDelegate_error(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        iNPDynamicTemplateDelegate.error(str, str2, nPError);
    }

    public static void SwigDirector_INPDynamicTemplateDelegate_finish(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        iNPDynamicTemplateDelegate.finish(str, str2, nPError);
    }

    public static void SwigDirector_INPDynamicTemplateDelegate_requestMusicBeatsInfo(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j) {
        INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback;
        if (j == 0) {
            iNPDynamicTemplateResultCallback = null;
        } else {
            iNPDynamicTemplateResultCallback = new INPDynamicTemplateResultCallback(j, true);
        }
        iNPDynamicTemplateDelegate.requestMusicBeatsInfo(str, str2, iNPDynamicTemplateResultCallback);
    }

    public static void SwigDirector_INPDynamicTemplateDelegate_requestTransitionInfo(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate, String str, String str2, long j) {
        INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback;
        if (j == 0) {
            iNPDynamicTemplateResultCallback = null;
        } else {
            iNPDynamicTemplateResultCallback = new INPDynamicTemplateResultCallback(j, true);
        }
        iNPDynamicTemplateDelegate.requestTransitionInfo(str, str2, iNPDynamicTemplateResultCallback);
    }

    public static void SwigDirector_INPPreprocessAIGCCallback_onFailure(INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, String str, String str2, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        iNPPreprocessAIGCCallback.onFailure(str, str2, nPError);
    }

    public static void SwigDirector_INPPreprocessAIGCDelegate_requesetAIGCResults(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, long j, ArrayList arrayList, long j2) {
        NPAIGCRequestInfo nPAIGCRequestInfo;
        INPPreprocessAIGCCallback iNPPreprocessAIGCCallback = null;
        if (j == 0) {
            nPAIGCRequestInfo = null;
        } else {
            nPAIGCRequestInfo = new NPAIGCRequestInfo(j, true);
        }
        if (j2 != 0) {
            iNPPreprocessAIGCCallback = new INPPreprocessAIGCCallback(j2, true);
        }
        iNPPreprocessAIGCDelegate.requesetAIGCResults(nPAIGCRequestInfo, arrayList, iNPPreprocessAIGCCallback);
    }

    public static void SwigDirector_INPPreprocessCustomInfoDelegate_requestCustomInfoResults(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate, long j, ArrayList arrayList, long j2) {
        NPCustomRequestInfo nPCustomRequestInfo;
        INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback = null;
        if (j == 0) {
            nPCustomRequestInfo = null;
        } else {
            nPCustomRequestInfo = new NPCustomRequestInfo(j, true);
        }
        if (j2 != 0) {
            iNPPreprocessCustomInfoCallback = new INPPreprocessCustomInfoCallback(j2, true);
        }
        iNPPreprocessCustomInfoDelegate.requestCustomInfoResults(nPCustomRequestInfo, arrayList, iNPPreprocessCustomInfoCallback);
    }

    public static void SwigDirector_INPPreprocessTTSCallback_onFailure(INPPreprocessTTSCallback iNPPreprocessTTSCallback, String str, String str2, long j) {
        NPError nPError;
        if (j == 0) {
            nPError = null;
        } else {
            nPError = new NPError(j, true);
        }
        iNPPreprocessTTSCallback.onFailure(str, str2, nPError);
    }

    public static void SwigDirector_INPPreprocessTTSDelegate_requestTTSResults(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate, long j, ArrayList arrayList, long j2) {
        NPTTSRequestInfo nPTTSRequestInfo;
        INPPreprocessTTSCallback iNPPreprocessTTSCallback = null;
        if (j == 0) {
            nPTTSRequestInfo = null;
        } else {
            nPTTSRequestInfo = new NPTTSRequestInfo(j, true);
        }
        if (j2 != 0) {
            iNPPreprocessTTSCallback = new INPPreprocessTTSCallback(j2, true);
        }
        iNPPreprocessTTSDelegate.requestTTSResults(nPTTSRequestInfo, arrayList, iNPPreprocessTTSCallback);
    }

    public static void SwigDirector_INPMonitor_onEvent__SWIG_1(INPMonitor iNPMonitor, String str, int i, String str2, long j) {
        iNPMonitor.onEvent(str, i, str2, j);
    }

    public static void SwigDirector_INPPreprocessAIGCDelegate_materialAddedAigcResouceSuccess(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate, String str, String str2, boolean z, long j) {
        iNPPreprocessAIGCDelegate.materialAddedAigcResouceSuccess(str, str2, z, new NPAIGCResource(j, true));
    }

    public static void SwigDirector_INPMonitor_onEvent__SWIG_0(INPMonitor iNPMonitor, String str, int i, String str2, long j, HashMap map) {
        iNPMonitor.onEvent(str, i, str2, j, map);
    }
}
