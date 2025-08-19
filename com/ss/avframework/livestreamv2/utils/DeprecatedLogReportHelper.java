package com.ss.avframework.livestreamv2.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class DeprecatedLogReportHelper {
    public static boolean mDisableAudioLog;
    public static boolean mDisableLog;

    public static boolean disableAudioLog() {
        return mDisableAudioLog;
    }

    public static boolean disableLog() {
        return mDisableAudioLog;
    }

    public static void onUnregisterScreenAudioPlayBack() {
        if (mDisableLog) {
            return;
        }
        AVLog.logKibana(4, "LiveCoreImpl", "unregisterScreenAudioPlayBack", null);
        AVLog.onLiveCoreAPI("unregisterScreenAudioPlayBack", "");
    }

    public static void setDisableAudioLog(boolean z) {
        mDisableAudioLog = z;
    }

    public static void setDisableLog(boolean z) {
        mDisableLog = z;
    }

    public static void onSetBGMPlayerVolume(float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("volume", f);
            AVLog.onLiveCoreAPI("setBGMPlayerVolume", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetBGMPlayerVolume", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetBGMProgressListener(Object obj) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (obj == null) {
                obj = "";
            }
            jSONObject.put("callback", obj);
            AVLog.onLiveCoreAPI("setBGMProgressListener", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetBGMProgressListener", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetBGMPushVolume(float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("volume", f);
            AVLog.onLiveCoreAPI("setBGMPushVolume", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetBGMPushVolume", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetBGMVolume(float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("volume", f);
            AVLog.onLiveCoreAPI("setBGMVolume", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetBGMVolume", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetEnable(boolean z) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setEnable", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetEnable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetHardwareEarMonitorVolume(float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("volume", f);
            AVLog.onLiveCoreAPI("setHardwareEarMonitorVolume", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetHardwareEarMonitorVolume", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetMicVolume(float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mVoice", f);
            AVLog.onLiveCoreAPI("setMicVolume", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetMicVolume", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetOriginEnable(boolean z) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setOriginEnable", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetOriginEnable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetVoiceVolume(float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("volume", f);
            AVLog.onLiveCoreAPI("setVoiceVolume", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetVoiceVolume", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSoftwareEarMonitorVolume(float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("volume", f);
            AVLog.onLiveCoreAPI("setSoftwareEarMonitorVolume", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSoftwareEarMonitorVolume", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onEnableMixer(boolean z, boolean z2) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("audio", z);
            jSONObject.put("enable", z2);
            AVLog.onLiveCoreAPI("enableMixer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onEnableMixer", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetAudioMute(boolean z, String str) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mute", z);
            jSONObject.put("eventFrom", str);
            AVLog.onLiveCoreAPI("setAudioMute", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetAudioMute", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetEnableAudioFading(String str, boolean z) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setEnableAudioFading", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetEnableAudioFading", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.ioi(str, "AudioFading enable:" + z);
    }

    public static void onSetVoiceAccompanySourceLufs(String str, float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lufs", f);
            AVLog.onLiveCoreAPI("setVoiceAccompanySourceLufs", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetVoiceAccompanySourceLufs", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.ioi(str, "setVoiceAccompanySourceLufs:" + f);
    }

    public static void onSetVoiceAccompanySourcePeak(String str, float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("peak", f);
            AVLog.onLiveCoreAPI("setVoiceAccompanySourcePeak", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetVoiceAccompanySourcePeak", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.ioi(str, "setVoiceAccompanySourcePeak:" + f);
    }

    public static void onSetVoiceAccompanyTargetLufs(String str, float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lufs", f);
            AVLog.onLiveCoreAPI("setVoiceAccompanyTargetLufs", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetVoiceAccompanyTargetLufs", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.ioi(str, "setVoiceAccompanyTargetLufs:" + f);
    }

    public static void onSetVoiceTargetLufs(String str, float f) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lufs", f);
            AVLog.onLiveCoreAPI("setVoiceTargetLufs", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetVoiceTargetLufs", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.ioi(str, "setVoiceTargetLufs:" + f);
    }

    public static void onKaraokeSetScoringSources(String str, String str2, double d) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("midiFile", str);
            jSONObject.put("lyricFiles", str2);
            jSONObject.put("offsetInSecond", d);
            AVLog.onLiveCoreAPI("setScoringSources", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onKaraokeSetScoringSources", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetBGMMusic(String str, String str2, long j) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bgm", str);
            jSONObject.put("origin", str2);
            jSONObject.put("startms", j);
            AVLog.onLiveCoreAPI("setBGMMusic", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetBGMMusic", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onSetMixerEnable(String str, boolean z, boolean z2) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z2);
            AVLog.onLiveCoreAPI("setMixerEnable", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetMixerEnable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.iod(str, " setMixerEnable: " + z + " -> " + z2);
    }

    public static void onSetAudioFadingParams(String str, int i, int i2, int i3, int i4) {
        if (mDisableLog) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("in_curve", i);
            jSONObject.put("out_curve", i2);
            jSONObject.put("in_duration", i3);
            jSONObject.put("out_duration", i4);
            AVLog.onLiveCoreAPI("setAudioFadingParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.DeprecatedLogReportHelper", "onSetAudioFadingParams", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.ioi(str, "AudioFading in_curve:" + i + " out_curve:" + i2 + " in_duration:" + i3 + " out_duration:" + i4);
    }
}
