package com.ss.android.vesdk;

import O.O;
import X.C1761660vpp;
import X.C1763920vtT;
import X.C1763960vtX;
import X.C1763970vtY;
import X.C1765120vvP;
import X.C1765520vw3;
import X.C1765550vw6;
import X.C1765560vw7;
import X.C1765570vw8;
import X.C1765600vwB;
import X.C1765650vwG;
import X.C1768290w0W;
import X.InterfaceC1756790vhy;
import X.InterfaceC1757400vix;
import X.InterfaceC1765640vwF;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bef.effectsdk.FileResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.common.TESpdLogManager;
import com.ss.android.ttve.log.TELog2ClientInvoker;
import com.ss.android.ttve.monitor.TEMonitorInvoker;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ttve.nativePort.TELogcat;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.runtime.VERuntime;
import com.ss.android.vesdk.runtime.persistence.VESP;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VESDK {
    public static int MONITOR_ACTION_CANCEL;

    public static String getCurrentLoadModule() {
        return "recedit";
    }

    public static String getSDKRegion() {
        return "global";
    }

    public static void setCloudConfigEnable(boolean z) {
    }

    public static void setCloudConfigServer(int i) {
    }

    public static void setMonitorServer(int i) {
    }

    public static Map<String, Object> buildEditorInfoJson() {
        return C1763920vtT.LIZJ();
    }

    public static void clearAllFreeMemoryCache() {
        VERuntime.clearAllFreeMemoryCache(-1);
    }

    public static String getEffectSDKVer() {
        return TEEffectUtils.getEffectVersion();
    }

    public static int getVeLoadLib() {
        return TENativeLibsLoader.getLibraryLoadedVersion();
    }

    public static void monitorClear() {
        if (!C1763970vtY.LIZJ) {
            TEMonitorInvoker.nativeReset();
        }
    }

    public static void deInit() {
        C1765570vw8 c1765570vw8LIZIZ = C1765570vw8.LIZIZ();
        if (c1765570vw8LIZIZ.LIZ) {
            TESpdLogManager.LIZ().LIZ.close();
            c1765570vw8LIZIZ.LIZ = false;
        }
    }

    public static boolean needUpdateEffectModelFiles() {
        int iNeedUpdateEffectModelFiles = VERuntime.getInstance().needUpdateEffectModelFiles();
        if (iNeedUpdateEffectModelFiles != -108) {
            if (iNeedUpdateEffectModelFiles == 0) {
                return true;
            }
            return false;
        }
        throw new VEException(iNeedUpdateEffectModelFiles, "please set setWorkspace in VESDK init");
    }

    public static void initFromConfigCenter() {
        if (Integer.valueOf(VEConfigCenter.getInstance().getValue("use_open_gl_three", 1)).intValue() == 1) {
            enableGLES3(true);
        } else {
            C1765120vvP.LJI("VESDK", "No gles config");
        }
        VERuntime.enableAudioSDKApiV2(VEConfigCenter.getInstance().getValue("aeabtest_v2api", false).booleanValue());
    }

    public static void updateEffectModelFiles() {
        if (needUpdateEffectModelFiles()) {
            int iUpdateEffectModelFiles = VERuntime.getInstance().updateEffectModelFiles();
            if (iUpdateEffectModelFiles != -108) {
                if (iUpdateEffectModelFiles == -1) {
                    throw new VEException(iUpdateEffectModelFiles, "fail when updating model files");
                }
                return;
            }
            throw new VEException(iUpdateEffectModelFiles, "please set VEEnv or VEEnv#init");
        }
    }

    public static void enableAsyncInitMonitor(boolean z) {
        C1763960vtX.LJ = z;
    }

    public static void enableAudioSDKApiV2(boolean z) {
        VERuntime.enableAudioSDKApiV2(z);
    }

    public static void enableNativeLibSegmentalLoading(boolean z) {
        TENativeLibsLoader.enableSegmentalLoading(z);
    }

    public static void setSDKMonitorEnable(boolean z) {
        C1763960vtX.LIZ = z;
    }

    public static void applogRegister(VEListener.VEApplogListener vEApplogListener) {
        VERuntime.getInstance().registerApplog(vEApplogListener);
    }

    public static void enableAudioCapture(boolean z) {
        VERuntime.getInstance().enableAudioCapture(z);
    }

    public static void enableEffectAudioManagerCallback(boolean z) {
        VERuntime.getInstance();
        VERuntime.enableEffectAudioManagerCallback(z);
    }

    public static void enableEffectRT(boolean z) {
        VERuntime.getInstance().enableEffectRT(z);
    }

    public static void enableGLES3(boolean z) {
        VERuntime.getInstance().enableGLES3(z);
    }

    public static void enableMakeupSegmentation(boolean z) {
        VERuntime.getInstance();
        VERuntime.enableMakeupSegmentation(z);
    }

    public static void enableNewRecorder(boolean z) {
        VERuntime.getInstance().enableNewRecorder(z);
    }

    public static void enableRefactorRecorder(boolean z) {
        VERuntime.getInstance().enableRefactorRecorder(z);
    }

    public static void exceptionMonitorRegister(InterfaceC1757400vix interfaceC1757400vix) {
        VERuntime.getInstance().registerExceptionMonitor(interfaceC1757400vix);
    }

    public static void monitorRegister(InterfaceC1756790vhy interfaceC1756790vhy) {
        VERuntime.getInstance().registerMonitor(interfaceC1756790vhy);
    }

    public static void monitorReport(int i) {
        if (!C1763970vtY.LIZJ) {
            TEMonitorInvoker.nativeMonitorPerf(i);
        }
    }

    public static void registerLogger(VELogProtocol vELogProtocol) {
        C1765550vw6.LIZ = vELogProtocol;
        TELog2ClientInvoker.nativeInit();
    }

    public static void setAB(C1765600vwB c1765600vwB) {
        VERuntime.getInstance().setAB(c1765600vwB);
    }

    public static void setABbUseBuildinAmazing(boolean z) {
        VERuntime.getInstance().setABbUseBuildinAmazing(z);
    }

    public static void setCommonResourceFinder(InterfaceC1765640vwF interfaceC1765640vwF) {
        VERuntime.getInstance().setCommonResourceFinder(interfaceC1765640vwF);
    }

    public static void setEffectAmazingShareDir(String str) {
        VERuntime.getInstance().setEffectAmazingShareDir(str);
    }

    public static void setEffectJsonConfig(String str) {
        VERuntime.getInstance().setEffectJsonConfig(str);
    }

    public static void setEffectLogLevel(int i) {
        VERuntime.getInstance().setEffectLogLevel(i);
    }

    public static void setEffectMaxMemoryCache(int i) {
        VERuntime.getInstance().setEffectMaxMemoryCache(i);
    }

    public static void setEffectResourceFinder(ResourceFinder resourceFinder) {
        VERuntime.getInstance().setEffectResourceFinder(resourceFinder);
    }

    public static void setVeLoadLib(int i) {
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        TENativeLibsLoader.enableLoadOptLibrary(z);
    }

    public static void setABSetType(C1765560vw7 c1765560vw7) {
        VEConfigCenter.getInstance().setABSetType(c1765560vw7.LIZLLL);
    }

    public static boolean setAssetManagerEnable(boolean z) {
        return VERuntime.getInstance().setAssetManagerEnable(z);
    }

    public static void setEffectModelsPath(String str) {
        setEffectResourceFinder(new FileResourceFinder(str));
    }

    public static void setUseNewEffectAlgorithmApi(boolean z) {
        VERuntime.getInstance().setUseNewEffectAlgorithmApi(true);
    }

    public static void enableEditorHdr2Sdr(boolean z) {
        int iEnableEditorHdr2Sdr = VERuntime.getInstance().enableEditorHdr2Sdr(z);
        if (iEnableEditorHdr2Sdr != -108) {
        } else {
            throw new VEException(iEnableEditorHdr2Sdr, "please set VEEnv or VEEnv#init");
        }
    }

    public static void enableHDMpeg24VP89HWDecoder(boolean z) {
        int iEnableHDMpeg24VP89HWDecoder = VERuntime.getInstance().enableHDMpeg24VP89HWDecoder(z);
        if (iEnableHDMpeg24VP89HWDecoder != -108) {
        } else {
            throw new VEException(iEnableHDMpeg24VP89HWDecoder, "please set VEEnv or VEEnv#init");
        }
    }

    public static void enableImport10BitByteVC1Video(boolean z) {
        int iEnableImport10BitByteVC1Video = VERuntime.getInstance().enableImport10BitByteVC1Video(z);
        if (iEnableImport10BitByteVC1Video != -108) {
        } else {
            throw new VEException(iEnableImport10BitByteVC1Video, "please set VEEnv or VEEnv#init");
        }
    }

    public static void enableTTByteVC1Decoder(boolean z) {
        int iEnableByteVC1Decoder = VERuntime.getInstance().enableByteVC1Decoder(z);
        if (iEnableByteVC1Decoder != -108) {
        } else {
            throw new VEException(iEnableByteVC1Decoder, "please set VEEnv or VEEnv#init");
        }
    }

    public static void setApplogReportToBusiness(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setReportToBusiness ");
        sb.append(z);
        C1765120vvP.LJI("ApplogUtils", StringBuilderCache.release(sb));
        C1765520vw3.LIZ = z;
    }

    public static void setEffectAsynAPI(boolean z) {
        int effectAsynAPI = VERuntime.getInstance().setEffectAsynAPI(z);
        if (effectAsynAPI != -108) {
        } else {
            throw new VEException(effectAsynAPI, "please set VEEnv or VEEnv#init");
        }
    }

    public static void setEffectForceDetectFace(boolean z) {
        int effectForceDetectFace = VERuntime.getInstance().setEffectForceDetectFace(z);
        if (effectForceDetectFace != -108) {
        } else {
            throw new VEException(effectForceDetectFace, "please set VEEnv or VEEnv#init");
        }
    }

    public static void setEffectSyncTimeDomain(boolean z) {
        int effectSyncTimeDomain = VERuntime.getInstance().setEffectSyncTimeDomain(z);
        if (effectSyncTimeDomain != -108) {
        } else {
            throw new VEException(effectSyncTimeDomain, "please set VEEnv or VEEnv#init");
        }
    }

    public static void setEnableStickerAmazing(boolean z) {
        int enableStickerAmazing = VERuntime.getInstance().setEnableStickerAmazing(z);
        if (enableStickerAmazing != -108) {
        } else {
            throw new VEException(enableStickerAmazing, "please set VEEnv or VEEnv#init");
        }
    }

    public static void setEnableStickerReleaseTexture(boolean z) {
        int enableStickerReleaseTexture = VERuntime.getInstance().setEnableStickerReleaseTexture(z);
        if (enableStickerReleaseTexture != -108) {
        } else {
            throw new VEException(enableStickerReleaseTexture, "please set VEEnv or VEEnv#init");
        }
    }

    public static void setAppFiled(C1765560vw7 c1765560vw7) throws JSONException {
        String str = c1765560vw7.LIZIZ;
        if (C1763960vtX.LIZ) {
            C1763960vtX.LJFF("user_id", str);
        }
        String str2 = c1765560vw7.LIZJ;
        if (C1763960vtX.LIZ) {
            C1763960vtX.LJFF("device_id", str2);
        }
        VESP.LIZIZ().LIZLLL(c1765560vw7.LIZJ, "KEY_DEVICEID", true);
        String str3 = c1765560vw7.LIZ;
        if (C1763960vtX.LIZ) {
            C1763960vtX.LJFF(Constants.EXTRA_KEY_APP_VERSION, str3);
        }
    }

    public static int setRuntimeConfig(String str) {
        boolean z = VERuntimeConfig.LIZ;
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    ((HashMap) VERuntimeConfig.LJFF).put(next, Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, next)));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VERuntimeConfig", "setRuntimeConfig", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return 0;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.VERuntimeConfig", "setRuntimeConfig", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return 0;
        }
    }

    public static void setLogLevel(byte b) {
        byte b2 = 0;
        if (VEConfigCenter.getInstance().getValue("ve_editor_debug_log", false).booleanValue()) {
            b = 15;
        }
        if (!TextUtils.isEmpty(null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1765120vvP.LIZ);
            sb.append((String) null);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            C1765120vvP.LIZ = StringBuilderCache.release(sb);
        }
        C1765120vvP.LIZIZ = b;
        if (b != 1) {
            if (b != 3) {
                if (b != 7) {
                    if (b != 15) {
                        if (b == 31) {
                            b2 = 16;
                        }
                    } else {
                        b2 = 8;
                    }
                } else {
                    b2 = 4;
                }
            } else {
                b2 = 2;
            }
        } else {
            b2 = 1;
        }
        TELogcat.setLogLevel(b2);
    }

    public static void enableAlgoParamIsForce(boolean z, boolean z2) {
        VERuntime.getInstance().enableAlgoParamIsForce(z, z2);
    }

    public static void setMaxRenderSize(int i, int i2) {
        VERuntime.getInstance().setMaxRenderSize(i, i2);
    }

    public static void registerLogger(VELogProtocol vELogProtocol, boolean z) {
        C1765550vw6.LIZ = vELogProtocol;
        TELog2ClientInvoker.nativeInit();
        TELog2ClientInvoker.nativeSetIsToLogcat(z);
    }

    public static void enableHDByteVC1HWDecoder(boolean z, int i) {
        int iEnableHDByteVC1HWDecoder = VERuntime.getInstance().enableHDByteVC1HWDecoder(z, i);
        if (iEnableHDByteVC1HWDecoder != -108) {
        } else {
            throw new VEException(iEnableHDByteVC1HWDecoder, "please set VEEnv or VEEnv#init");
        }
    }

    public static void enableHDH264HWDecoder(boolean z, int i) {
        int iEnableHDH264HWDecoder = VERuntime.getInstance().enableHDH264HWDecoder(z, i);
        if (iEnableHDH264HWDecoder != -108) {
        } else {
            throw new VEException(iEnableHDH264HWDecoder, "please set VEEnv or VEEnv#init");
        }
    }

    public static void setPageModeCodecConfig(C1765650vwG c1765650vwG, C1765650vwG c1765650vwG2) {
        int pageModeCodecConfig = VERuntime.getInstance().setPageModeCodecConfig(c1765650vwG, c1765650vwG2);
        if (pageModeCodecConfig != -108) {
        } else {
            throw new VEException(pageModeCodecConfig, "please set VEEnv or VEEnv#init");
        }
    }

    public static void init(Context context, String str) throws NoSuchMethodException, SecurityException {
        synchronized (C1768290w0W.class) {
            C1768290w0W.LIZ = false;
        }
        VEConfigCenter.getInstance().initByteBench();
        VERuntime.getInstance().init(context, str);
        C1765570vw8.LIZIZ().LIZ(str);
        VEConfigCenter.getInstance().syncConfigToNative();
        initFromConfigCenter();
    }

    public static void init(Context context, C1761660vpp c1761660vpp) throws NoSuchMethodException, SecurityException {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getAbsolutePath();
        absolutePath.toString();
        VEConfigCenter.getInstance().initByteBench();
        VERuntime.getInstance().init(context, c1761660vpp);
        C1765570vw8.LIZIZ().LIZ(absolutePath);
        VEConfigCenter.getInstance().syncConfigToNative();
        initFromConfigCenter();
    }

    public static void transfCloudControlCommand(Context context, String str) {
        C1765570vw8.LIZIZ();
        C1765120vvP.LIZ("VECloudCtrlManager", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JSONObjectProtectorUtils.getString(jSONObject, MiPushCommandMessage.KEY_COMMAND);
            VESP.LIZIZ().LIZJ(context);
            VESP.LIZIZ().LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), string, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.ru.VECloudCtrlManager", "storeCloudControlCommand", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ("VECloudCtrlManager", O.C(" json parse failed ", e.toString()));
        }
    }

    public static void enableHighFpsByteVC1HWDecoder(boolean z, int i, int i2) {
        int iEnableHighFpsByteVC1HWDecoder = VERuntime.getInstance().enableHighFpsByteVC1HWDecoder(z, i, i2);
        if (iEnableHighFpsByteVC1HWDecoder != -108) {
        } else {
            throw new VEException(iEnableHighFpsByteVC1HWDecoder, "please set VEEnv or VEEnv#init");
        }
    }

    public static void enableHighFpsH264HWDecoder(boolean z, int i, int i2) {
        int iEnableHighFpsH264HWDecoder = VERuntime.getInstance().enableHighFpsH264HWDecoder(z, i, i2);
        if (iEnableHighFpsH264HWDecoder != -108) {
        } else {
            throw new VEException(iEnableHighFpsH264HWDecoder, "please set VEEnv or VEEnv#init");
        }
    }
}
