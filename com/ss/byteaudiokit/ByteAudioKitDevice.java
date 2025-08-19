package com.ss.byteaudiokit;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.byteaudiokit.type.BAudioKitADMType;
import com.ss.byteaudiokit.type.BAudioKitAudioDiagnosisConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioDumpConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitAudioSceneType;
import com.ss.byteaudiokit.type.device.BAudioKitADMConfig;
import com.ss.byteaudiokit.type.device.BAudioKitADMInputReport;
import com.ss.byteaudiokit.type.device.BAudioKitADMOutputReport;
import com.ss.byteaudiokit.type.device.BAudioKitADMStats;
import com.ss.byteaudiokit.type.device.BAudioKitAGCMode;
import com.ss.byteaudiokit.type.device.BAudioKitAnsMode;
import com.ss.byteaudiokit.type.device.BAudioKitAudioBlueToothMode;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDevicePropertyKey;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceRenderType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceSourceType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioRouteType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioScenarioType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioScreenSourceType;
import com.ss.byteaudiokit.type.device.BAudioKitEarMonitorMode;

/* loaded from: classes49.dex */
public abstract class ByteAudioKitDevice {
    public abstract int adaptSoundCard(boolean z);

    public abstract int addAudioProcessor(IBAudioKitAudioDeviceProcessor iBAudioKitAudioDeviceProcessor);

    public abstract int addAudioSink(IBAudioKitAudioDeviceSink iBAudioKitAudioDeviceSink, boolean z);

    public abstract int addAudioSource(IBAudioKitAudioDeviceSource iBAudioKitAudioDeviceSource);

    public abstract int addOtherObserver(IBAudioKitADMObserver iBAudioKitADMObserver);

    public abstract int changeDeviceConfigAndApply(BAudioKitADMConfig bAudioKitADMConfig);

    public abstract int close();

    public abstract int closeAsync(long j);

    public abstract int enableAudioAEDReport(int i, float f);

    public abstract int enableAudioVADReport(int i, float f);

    public abstract int enableCaptureVolumeReport(int i);

    public abstract long getADM();

    public abstract BAudioKitADMInputReport getADMInputReport();

    public abstract BAudioKitADMOutputReport getADMOutputReport();

    public abstract BAudioKitADMStats getADMStats();

    public abstract BAudioKitAudioProperty getAudioProperty(BAudioKitAudioDevicePropertyKey bAudioKitAudioDevicePropertyKey);

    public abstract BAudioKitAudioRouteType getCurrentAudioRoute();

    public abstract int getDeviceLoopDelayMs();

    public abstract int getMute(BAudioKitAudioDeviceType bAudioKitAudioDeviceType);

    public abstract int open();

    public abstract int openAsync(long j);

    public abstract int pullExternalAudioFrame(BAudioKitAudioFrame bAudioKitAudioFrame);

    public abstract int pushExternalAudioFrame(BAudioKitAudioFrame bAudioKitAudioFrame);

    public abstract int pushScreenAudioFrame(BAudioKitAudioFrame bAudioKitAudioFrame);

    public abstract int removeAudioProcessor(IBAudioKitAudioDeviceProcessor iBAudioKitAudioDeviceProcessor);

    public abstract int removeAudioSink(IBAudioKitAudioDeviceSink iBAudioKitAudioDeviceSink);

    public abstract int removeAudioSource(IBAudioKitAudioDeviceSource iBAudioKitAudioDeviceSource);

    public abstract int removeOtherObserver(IBAudioKitADMObserver iBAudioKitADMObserver);

    public abstract int setAGCMode(BAudioKitAGCMode bAudioKitAGCMode);

    public abstract int setAnsMode(BAudioKitAnsMode bAudioKitAnsMode);

    public abstract int setAudioBlueToothMode(BAudioKitAudioBlueToothMode bAudioKitAudioBlueToothMode);

    public abstract int setAudioProperty(BAudioKitAudioDevicePropertyKey bAudioKitAudioDevicePropertyKey, BAudioKitAudioProperty bAudioKitAudioProperty);

    public abstract int setAudioRenderType(BAudioKitAudioDeviceRenderType bAudioKitAudioDeviceRenderType);

    public abstract int setAudioScenario(BAudioKitAudioSceneType bAudioKitAudioSceneType, BAudioKitAudioScenarioType bAudioKitAudioScenarioType, String str);

    public abstract int setAudioScenario(BAudioKitAudioScenarioType bAudioKitAudioScenarioType);

    public abstract int setAudioScreenVolume(int i);

    public abstract int setAudioSourceType(BAudioKitAudioDeviceSourceType bAudioKitAudioDeviceSourceType);

    public abstract int setCaptureVolume(int i);

    public abstract int setDefaultAudioRoute(BAudioKitAudioRouteType bAudioKitAudioRouteType);

    public abstract int setEarMonitorMode(BAudioKitEarMonitorMode bAudioKitEarMonitorMode);

    public abstract int setEarMonitorVolume(int i);

    public abstract int setPlaybackVolume(int i);

    public abstract int setRouteInCommunicationMode(BAudioKitAudioRouteType bAudioKitAudioRouteType);

    public abstract int setScreenAudioSourceType(BAudioKitAudioScreenSourceType bAudioKitAudioScreenSourceType);

    public abstract int setServerConfigure(String str);

    public abstract int startAudioDiagnosis(BAudioKitAudioDiagnosisConfig bAudioKitAudioDiagnosisConfig);

    public abstract int startAudioDump(BAudioKitAudioDumpConfig bAudioKitAudioDumpConfig, String str);

    public abstract int startCapture();

    public abstract int startFakeCapture();

    public abstract int startHWEchoTest(String str, Object obj);

    public abstract int startPlayback();

    public abstract int startScreenCapture();

    public abstract int stopAudioDiagnosis();

    public abstract int stopAudioDump();

    public abstract int stopCapture();

    public abstract int stopFakeCapture();

    public abstract int stopHWEchoTest();

    public abstract int stopPlayback();

    public abstract int stopScreenCapture();

    public static ByteAudioKitDevice CreateByteAudioKitDevice(BAudioKitADMType bAudioKitADMType, IBAudioKitADMObserver iBAudioKitADMObserver, BAudioKitADMConfig bAudioKitADMConfig) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("byteaudio");
            return new ByteAudioKitDeviceModule(bAudioKitADMType, iBAudioKitADMObserver, bAudioKitADMConfig);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.byteaudiokit.ByteAudioKitDevice", "CreateByteAudioKitDevice", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byteaudiokit.ByteAudioKitDevice", "CreateByteAudioKitDevice", "java/lang/NullPointerException", ProfileManager.VERSION);
            return null;
        } catch (SecurityException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.byteaudiokit.ByteAudioKitDevice", "CreateByteAudioKitDevice", "java/lang/SecurityException", ProfileManager.VERSION);
            return null;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.byteaudiokit.ByteAudioKitDevice", "CreateByteAudioKitDevice", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        } catch (UnsatisfiedLinkError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.byteaudiokit.ByteAudioKitDevice", "CreateByteAudioKitDevice", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return null;
        }
    }
}
