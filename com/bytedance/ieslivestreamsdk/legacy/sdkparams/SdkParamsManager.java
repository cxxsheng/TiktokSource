package com.bytedance.ieslivestreamsdk.legacy.sdkparams;

import X.C627050Obs;
import X.C627060Obt;
import X.C627110Oby;
import X.InterfaceC627350OcM;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.legacy.AudioDeviceModuleImpl2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class SdkParamsManager {
    public final C627060Obt listenerManager;
    public final LiveStreamBuilder liveSteamBuilder;
    public final C627110Oby pipelineManager;

    public final C627060Obt getListenerManager() {
        return this.listenerManager;
    }

    public final C627110Oby getPipelineManager() {
        return this.pipelineManager;
    }

    public final void updateSdkParams(String str) {
        updateSdkParams(str, null);
    }

    public final void updateSdkParams(TEBundle tEBundle) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("optBundle", tEBundle);
            AVLog.onLiveCoreAPI("updateSdkParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.leg.sdkparams.SdkParamsManager", "usdp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        updateStreamSdkParams(tEBundle);
    }

    public final void updateStreamSdkParams(TEBundle tEBundle) {
        InterfaceC627350OcM interfaceC627350OcM;
        AudioDeviceModuleImpl2 audioDeviceModuleImpl2;
        C627060Obt c627060Obt;
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener;
        if (tEBundle == null) {
            AVLog.ioe("LiveStream", "updateSdkParams with a null TEBundle");
            return;
        }
        if (!tEBundle.contains("from")) {
            tEBundle.setString("from", "user");
        }
        int videoFps = this.liveSteamBuilder.getVideoFps();
        this.liveSteamBuilder.checkParamsForUpdate(tEBundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSdkParams-Bundle");
        sb.append(tEBundle);
        InterfaceC627350OcM interfaceC627350OcM2 = null;
        AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb), null);
        int videoFps2 = this.liveSteamBuilder.getVideoFps();
        if (videoFps != videoFps2 && (c627060Obt = this.listenerManager) != null && c627060Obt.LJ != null && c627060Obt != null && (iLiveStreamInfoListener = c627060Obt.LJ) != null) {
            iLiveStreamInfoListener.onInfo(34, videoFps2, 0);
        }
        if (tEBundle.contains("adm_ns_type")) {
            C627110Oby c627110Oby = this.pipelineManager;
            if (c627110Oby != null) {
                interfaceC627350OcM = (InterfaceC627350OcM) c627110Oby.LIZIZ(InterfaceC627350OcM.class);
            } else {
                interfaceC627350OcM = null;
            }
            if (interfaceC627350OcM instanceof C627050Obs) {
                interfaceC627350OcM2 = interfaceC627350OcM;
            }
            C627050Obs c627050Obs = (C627050Obs) interfaceC627350OcM2;
            if (c627050Obs != null && (audioDeviceModuleImpl2 = c627050Obs.c) != null) {
                audioDeviceModuleImpl2.setParameter(tEBundle);
            }
        }
        if (!tEBundle.contains("audioBitrate")) {
            return;
        }
        int i = tEBundle.getInt("audioBitrate");
        tEBundle.setInt("rtmp_init_audio_bitrate", i);
        tEBundle.setInt("audio_bit_rate", i);
        tEBundle.remove("audioBitrate");
        if (!this.liveSteamBuilder.getSdkSetting().switchParams.LJI()) {
            return;
        }
        new TEBundle(tEBundle);
    }

    private final void updateByteAudioConfig(AudioDeviceModule audioDeviceModule, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (this.liveSteamBuilder.getPushBase().needUpdateByteAudioConfig) {
            TEBundle parameter = audioDeviceModule.getParameter();
            if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            parameter.setString("adm_server_cfg", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            audioDeviceModule.setParameter(parameter);
            parameter.release();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateByteAudioConfig:");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            AVLog.logKibana(4, "LiveCoreImpl", StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateByteAudioConfig:");
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            AVLog.w("LiveCoreImpl", StringBuilderCache.release(sb2));
        }
    }

    public final void updateSdkParams(String str, ILiveStream.ISdkParamsUpdateCallback iSdkParamsUpdateCallback) {
        InterfaceC627350OcM interfaceC627350OcM;
        AudioDeviceModuleImpl2 audioDeviceModuleImpl2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkParamsNew", str);
            jSONObject.put("callback", iSdkParamsUpdateCallback);
            AVLog.onLiveCoreAPI("updateSdkParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.leg.sdkparams.SdkParamsManager", "usdp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (str != null) {
            updateStreamSdkParams(str, iSdkParamsUpdateCallback);
            AVLog.ioi("LiveCoreImpl", "Calling updateSdkParams:".concat(str));
            C627110Oby c627110Oby = this.pipelineManager;
            if (c627110Oby != null) {
                interfaceC627350OcM = (InterfaceC627350OcM) c627110Oby.LIZIZ(InterfaceC627350OcM.class);
            } else {
                interfaceC627350OcM = null;
            }
            if (!(interfaceC627350OcM instanceof C627050Obs)) {
                interfaceC627350OcM = null;
            }
            C627050Obs c627050Obs = (C627050Obs) interfaceC627350OcM;
            if (c627050Obs != null && (audioDeviceModuleImpl2 = c627050Obs.c) != null && audioDeviceModuleImpl2.getAdmType() == 1) {
                try {
                    updateByteAudioConfig(audioDeviceModuleImpl2, JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "PushBase"), "adm_server_cfg"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.leg.sdkparams.SdkParamsManager", "usdp", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:15|(1:19)|21|(1:23)|24|(1:26)|27|(1:33)|34|(1:36)|37|(1:39)|40|(1:42)|43|(1:49)|50|(3:93|52|(1:56))|59|(1:63)|64|(1:68)|69|70|(1:74)|75|(1:77)(4:(0)|80|85|(2:87|88)(1:95))|91|79|80|85|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01e5, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01e6, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ieslivestreamsdk.leg.sdkparams.SdkParamsManager", "updateStreamSdkParams", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1 A[Catch: JSONException -> 0x01e3, TryCatch #0 {JSONException -> 0x01e3, blocks: (B:3:0x0024, B:6:0x0040, B:8:0x0046, B:10:0x0065, B:12:0x006b, B:14:0x0071, B:21:0x009b, B:23:0x00a1, B:24:0x00a9, B:26:0x00af, B:27:0x00b9, B:29:0x00bf, B:31:0x00c5, B:33:0x00cb, B:34:0x00e1, B:36:0x00e7, B:37:0x00ef, B:39:0x00f5, B:40:0x00fd, B:42:0x0105, B:43:0x0111, B:45:0x0119, B:47:0x0121, B:49:0x0127, B:50:0x0131, B:59:0x0165, B:61:0x016d, B:63:0x0175, B:64:0x0181, B:66:0x0189, B:68:0x0191, B:69:0x01a1, B:72:0x01ab, B:75:0x01c4, B:77:0x01cc, B:74:0x01b1, B:58:0x0153, B:15:0x0080, B:17:0x0086, B:19:0x008c, B:52:0x0139, B:54:0x0141, B:56:0x0147), top: B:89:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00af A[Catch: JSONException -> 0x01e3, TryCatch #0 {JSONException -> 0x01e3, blocks: (B:3:0x0024, B:6:0x0040, B:8:0x0046, B:10:0x0065, B:12:0x006b, B:14:0x0071, B:21:0x009b, B:23:0x00a1, B:24:0x00a9, B:26:0x00af, B:27:0x00b9, B:29:0x00bf, B:31:0x00c5, B:33:0x00cb, B:34:0x00e1, B:36:0x00e7, B:37:0x00ef, B:39:0x00f5, B:40:0x00fd, B:42:0x0105, B:43:0x0111, B:45:0x0119, B:47:0x0121, B:49:0x0127, B:50:0x0131, B:59:0x0165, B:61:0x016d, B:63:0x0175, B:64:0x0181, B:66:0x0189, B:68:0x0191, B:69:0x01a1, B:72:0x01ab, B:75:0x01c4, B:77:0x01cc, B:74:0x01b1, B:58:0x0153, B:15:0x0080, B:17:0x0086, B:19:0x008c, B:52:0x0139, B:54:0x0141, B:56:0x0147), top: B:89:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7 A[Catch: JSONException -> 0x01e3, TryCatch #0 {JSONException -> 0x01e3, blocks: (B:3:0x0024, B:6:0x0040, B:8:0x0046, B:10:0x0065, B:12:0x006b, B:14:0x0071, B:21:0x009b, B:23:0x00a1, B:24:0x00a9, B:26:0x00af, B:27:0x00b9, B:29:0x00bf, B:31:0x00c5, B:33:0x00cb, B:34:0x00e1, B:36:0x00e7, B:37:0x00ef, B:39:0x00f5, B:40:0x00fd, B:42:0x0105, B:43:0x0111, B:45:0x0119, B:47:0x0121, B:49:0x0127, B:50:0x0131, B:59:0x0165, B:61:0x016d, B:63:0x0175, B:64:0x0181, B:66:0x0189, B:68:0x0191, B:69:0x01a1, B:72:0x01ab, B:75:0x01c4, B:77:0x01cc, B:74:0x01b1, B:58:0x0153, B:15:0x0080, B:17:0x0086, B:19:0x008c, B:52:0x0139, B:54:0x0141, B:56:0x0147), top: B:89:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f5 A[Catch: JSONException -> 0x01e3, TryCatch #0 {JSONException -> 0x01e3, blocks: (B:3:0x0024, B:6:0x0040, B:8:0x0046, B:10:0x0065, B:12:0x006b, B:14:0x0071, B:21:0x009b, B:23:0x00a1, B:24:0x00a9, B:26:0x00af, B:27:0x00b9, B:29:0x00bf, B:31:0x00c5, B:33:0x00cb, B:34:0x00e1, B:36:0x00e7, B:37:0x00ef, B:39:0x00f5, B:40:0x00fd, B:42:0x0105, B:43:0x0111, B:45:0x0119, B:47:0x0121, B:49:0x0127, B:50:0x0131, B:59:0x0165, B:61:0x016d, B:63:0x0175, B:64:0x0181, B:66:0x0189, B:68:0x0191, B:69:0x01a1, B:72:0x01ab, B:75:0x01c4, B:77:0x01cc, B:74:0x01b1, B:58:0x0153, B:15:0x0080, B:17:0x0086, B:19:0x008c, B:52:0x0139, B:54:0x0141, B:56:0x0147), top: B:89:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0105 A[Catch: JSONException -> 0x01e3, TryCatch #0 {JSONException -> 0x01e3, blocks: (B:3:0x0024, B:6:0x0040, B:8:0x0046, B:10:0x0065, B:12:0x006b, B:14:0x0071, B:21:0x009b, B:23:0x00a1, B:24:0x00a9, B:26:0x00af, B:27:0x00b9, B:29:0x00bf, B:31:0x00c5, B:33:0x00cb, B:34:0x00e1, B:36:0x00e7, B:37:0x00ef, B:39:0x00f5, B:40:0x00fd, B:42:0x0105, B:43:0x0111, B:45:0x0119, B:47:0x0121, B:49:0x0127, B:50:0x0131, B:59:0x0165, B:61:0x016d, B:63:0x0175, B:64:0x0181, B:66:0x0189, B:68:0x0191, B:69:0x01a1, B:72:0x01ab, B:75:0x01c4, B:77:0x01cc, B:74:0x01b1, B:58:0x0153, B:15:0x0080, B:17:0x0086, B:19:0x008c, B:52:0x0139, B:54:0x0141, B:56:0x0147), top: B:89:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b1 A[Catch: JSONException -> 0x01e3, TryCatch #0 {JSONException -> 0x01e3, blocks: (B:3:0x0024, B:6:0x0040, B:8:0x0046, B:10:0x0065, B:12:0x006b, B:14:0x0071, B:21:0x009b, B:23:0x00a1, B:24:0x00a9, B:26:0x00af, B:27:0x00b9, B:29:0x00bf, B:31:0x00c5, B:33:0x00cb, B:34:0x00e1, B:36:0x00e7, B:37:0x00ef, B:39:0x00f5, B:40:0x00fd, B:42:0x0105, B:43:0x0111, B:45:0x0119, B:47:0x0121, B:49:0x0127, B:50:0x0131, B:59:0x0165, B:61:0x016d, B:63:0x0175, B:64:0x0181, B:66:0x0189, B:68:0x0191, B:69:0x01a1, B:72:0x01ab, B:75:0x01c4, B:77:0x01cc, B:74:0x01b1, B:58:0x0153, B:15:0x0080, B:17:0x0086, B:19:0x008c, B:52:0x0139, B:54:0x0141, B:56:0x0147), top: B:89:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc A[Catch: JSONException -> 0x01e3, TryCatch #0 {JSONException -> 0x01e3, blocks: (B:3:0x0024, B:6:0x0040, B:8:0x0046, B:10:0x0065, B:12:0x006b, B:14:0x0071, B:21:0x009b, B:23:0x00a1, B:24:0x00a9, B:26:0x00af, B:27:0x00b9, B:29:0x00bf, B:31:0x00c5, B:33:0x00cb, B:34:0x00e1, B:36:0x00e7, B:37:0x00ef, B:39:0x00f5, B:40:0x00fd, B:42:0x0105, B:43:0x0111, B:45:0x0119, B:47:0x0121, B:49:0x0127, B:50:0x0131, B:59:0x0165, B:61:0x016d, B:63:0x0175, B:64:0x0181, B:66:0x0189, B:68:0x0191, B:69:0x01a1, B:72:0x01ab, B:75:0x01c4, B:77:0x01cc, B:74:0x01b1, B:58:0x0153, B:15:0x0080, B:17:0x0086, B:19:0x008c, B:52:0x0139, B:54:0x0141, B:56:0x0147), top: B:89:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStreamSdkParams(java.lang.String r24, com.ss.avframework.livestreamv2.ILiveStream.ISdkParamsUpdateCallback r25) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ieslivestreamsdk.legacy.sdkparams.SdkParamsManager.updateStreamSdkParams(java.lang.String, com.ss.avframework.livestreamv2.ILiveStream$ISdkParamsUpdateCallback):void");
    }

    public SdkParamsManager(C627110Oby c627110Oby, LiveStreamBuilder liveSteamBuilder, C627060Obt listenerManager) {
        Intrinsics.checkNotNullParameter(liveSteamBuilder, "liveSteamBuilder");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        this.pipelineManager = c627110Oby;
        this.liveSteamBuilder = liveSteamBuilder;
        this.listenerManager = listenerManager;
    }
}
