package com.bytedance.ieslivestreamsdk.legacy;

import android.media.AudioManager;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioDeviceModuleStats;
import com.ss.avframework.engine.AudioProcessor;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.utils.TEBundle;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AudioDeviceModuleImpl extends AudioDeviceModule {
    public final LiveCore liveCore;
    public final boolean useLiveCore;

    private final AudioDeviceModule getAdm() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getADM();
        }
        return null;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void EnableServerCfg() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.EnableServerCfg called");
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.EnableServerCfg();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule addRef() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.addRef called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return null;
        }
        return adm.addRef();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void clearLogState() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.clearLogState called");
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.clearLogState();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule.AudioRenderSink createRenderSink() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.createRenderSink called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return null;
        }
        return adm.createRenderSink();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule.AudioRenderSink createRenderSinkV2() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.createRenderSinkV2 called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return null;
        }
        return adm.createRenderSinkV2();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void decRef() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.decRef called");
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.decRef();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int getAdmType() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getAdmType called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1;
        }
        return adm.getAdmType();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModuleStats getAudioDeviceModuleStats() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getAudioDeviceModuleStats called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return null;
        }
        return adm.getAudioDeviceModuleStats();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getCaptureDelayMs() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getCaptureDelayMs called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1L;
        }
        return adm.getCaptureDelayMs();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getCaptureTimeDiff() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getCaptureTimeDiff called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1L;
        }
        return adm.getCaptureTimeDiff();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public String getDiagnosisFinalResult() {
        AudioDeviceModule adm;
        String diagnosisFinalResult;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getDiagnosisFinalResult called");
        if (!this.useLiveCore || (adm = getAdm()) == null || (diagnosisFinalResult = adm.getDiagnosisFinalResult()) == null) {
            return "";
        }
        return diagnosisFinalResult;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public String getDiagnosisResult() {
        AudioDeviceModule adm;
        String diagnosisResult;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getDiagnosisResult called");
        if (!this.useLiveCore || (adm = getAdm()) == null || (diagnosisResult = adm.getDiagnosisResult()) == null) {
            return "";
        }
        return diagnosisResult;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getLatestAudioPts() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getLatestAudioPts called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1L;
        }
        return adm.getLatestAudioPts();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public float getMicVolume() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getMicVolume called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return 0.0f;
        }
        return adm.getMicVolume();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public float getMicVolumedB() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getMicVolumedB called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return 0.0f;
        }
        return adm.getMicVolumedB();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getNowTimeDiff() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getNowTimeDiff called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1L;
        }
        return adm.getNowTimeDiff();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getPlayerDelayMs() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getPlayerDelayMs called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1L;
        }
        return adm.getPlayerDelayMs();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioMixer getRenderMixer() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getRenderMixer called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return null;
        }
        return adm.getRenderMixer();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int getResetPtsIndex() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getResetPtsIndex called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1;
        }
        return adm.getResetPtsIndex();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isAudioSinkStartOpt() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isAudioSinkStartOpt called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isAudioSinkStartOpt();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isBluetoothConnected() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isBluetoothConnected called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isBluetoothConnected();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isDisableLocalAudioStream() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isDisableLocalAudioStream called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isDisableLocalAudioStream();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEchoMode() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEchoMode called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isEchoMode();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEnableBuiltInAEC() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEnableBuiltInAEC called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isEnableBuiltInAEC();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEnableBuiltInAGC() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEnableBuiltInAGC called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isEnableBuiltInAGC();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEnableBuiltInNS() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEnableBuiltInNS called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isEnableBuiltInNS();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEnableExternalSoundCard() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEnableExternalSoundCard called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isEnableExternalSoundCard();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isExternalRecording() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isExternalRecording called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isExternalRecording();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isHeadSet() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isHeadSet called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isHeadSet();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isMicOccupiedSilenced() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isMicOccupiedSilenced called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isMicOccupiedSilenced();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isMute() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isMute called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isMute();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isPlayer() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isPlayer called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isPlayer();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isRecording() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isRecording called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isRecording();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isSeperateRecordingCallback() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isSeperateRecordingCallback called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isSeperateRecordingCallback();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isVoIPMode() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isVoIPMode called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return false;
        }
        return adm.isVoIPMode();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void pause() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.pause called");
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.pause();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule, com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.release called");
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.release();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void resume() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.resume called");
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.resume();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setupHeadsetListener() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.setupHeadsetListener called");
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setupHeadsetListener();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int startPlayer() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.startPlayer called");
        if (this.useLiveCore) {
            AudioDeviceModule adm = getAdm();
            if (adm != null) {
                return adm.startPlayer();
            }
            return 0;
        }
        return -1;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int startRecording() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.startRecording called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1;
        }
        return adm.startRecording();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int stopPlayer() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.stopPlayer called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1;
        }
        return adm.stopPlayer();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int stopRecording() {
        AudioDeviceModule adm;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.stopRecording called");
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return -1;
        }
        return adm.stopRecording();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public TEBundle getParameter() {
        TEBundle parameter;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getParameter called");
        if (this.useLiveCore) {
            AudioDeviceModule adm = getAdm();
            if (adm != null && (parameter = adm.getParameter()) != null) {
                return parameter;
            }
            return new TEBundle();
        }
        return new TEBundle();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public JSONObject getReportJsonStats() {
        JSONObject reportJsonStats;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getReportJsonStats called");
        if (this.useLiveCore) {
            AudioDeviceModule adm = getAdm();
            if (adm != null && (reportJsonStats = adm.getReportJsonStats()) != null) {
                return reportJsonStats;
            }
            return new JSONObject();
        }
        return new JSONObject();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void disableLocalAudioStream(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.disableLocalAudioStream called with disable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.disableLocalAudioStream(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableADMStatsReport(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableADMStatsReport called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableADMStatsReport(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAecAutoSwitch(boolean z) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAecAutoSwitch called with enableAecAutoSwitch = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAecAutoSwitch(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAecOnHeadSetMode(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAecOnHeadSetMode called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAecOnHeadSetMode(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioPushStream(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioPushStream called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAudioPushStream(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioSinkStartOpt(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioSinkStartOpt called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAudioSinkStartOpt(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAuxReport(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAuxReport called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAuxReport(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableBuiltInAEC(boolean z) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableBuiltInAEC called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableBuiltInAEC(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableBuiltInAGC(boolean z) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableBuiltInAGC called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableBuiltInAGC(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableBuiltInNS(boolean z) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableBuiltInNS called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableBuiltInNS(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableCalculateAudioLoudness(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableCalculateAudioLoudness called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableCalculateAudioLoudness(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableEarMonitorRoute(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableEarMonitorRoute called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableEarMonitorRoute(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableEchoMode(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableEchoMode called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableEchoMode(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableExternalSoundCard(boolean z) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableExternalSoundCard called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableExternalSoundCard(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableHardwareEchoMode(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableHardwareEchoMode called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableHardwareEchoMode(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableLocalRecord(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableLocalRecord called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableLocalRecord(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableNew3ARmsStatistics(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableNew3ARmsStatistics called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableNew3ARmsStatistics(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableOuterAudioFarend(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableOuterAudioFarend called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableOuterAudioFarend(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableRemoteAudio(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableRemoteAudio called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableRemoteAudio(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableSoftwareEchoMode(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableSoftwareEchoMode called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableSoftwareEchoMode(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public double getOption(int i) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.getOption called with key = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return 0.0d;
        }
        return adm.getOption(i);
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void onInteractEvent(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.onInteractEvent called with start = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.onInteractEvent(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioCaptureObserver(AudioCapturer.AudioCaptureObserver audioCaptureObserver) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioCaptureObserver called with captureObserver = ");
        sb.append(audioCaptureObserver);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setAudioCaptureObserver(audioCaptureObserver);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioInformationObserver(AudioDeviceModule.AudioInfoObserver audioInfoObserver) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioInformationObserver called with audioInfoObserver = ");
        sb.append(audioInfoObserver);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setAudioInformationObserver(audioInfoObserver);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioProcessor called with processor = ");
        sb.append(audioProcessor);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setAudioProcessor(audioProcessor);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioQuantizeGapPeriod(long j) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioQuantizeGapPeriod called with ms = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setAudioQuantizeGapPeriod(j);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioScenario(int i) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioScenario called with scenario = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setAudioScenario(i);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setDiagnosisModelPath(String str) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setDiagnosisModelPath called with modelPath = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setDiagnosisModelPath(str);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setHardwareEarMonitorVolume(float f) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setHardwareEarMonitorVolume called with volume = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setHardwareEarMonitorVolume(f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setInputStreamRuntimeParams(JSONObject jSONObject) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setInputStreamRuntimeParams called with parameters = ");
        sb.append(jSONObject);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setInputStreamRuntimeParams(jSONObject);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setMicMute(boolean z) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setMicMute called with mute = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setMicMute(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setMicVolume(float f) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setMicVolume called with mVoice = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setMicVolume(f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setParameter(TEBundle tEBundle) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setParameter called with param = ");
        sb.append(tEBundle);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setParameter(tEBundle);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setRecordingCallack(AudioSink audioSink) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setRecordingCallack called with sink = ");
        sb.append(audioSink);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setRecordingCallack(audioSink);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setServerMixStopBaestream(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setServerMixStopBaestream called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setServerMixStopBaestream(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setSoftwareEarMonitorVolume(float f) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setSoftwareEarMonitorVolume called with volume = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setSoftwareEarMonitorVolume(f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setTimeSyncMode(int i) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setTimeSyncMode called with mode = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setTimeSyncMode(i);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setTuningName(String str) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setTuningName called with name = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setTuningName(str);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void switchToVoIP(boolean z) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.switchToVoIP called with voip = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.switchToVoIP(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.unRegisterAudioRecordingCallback called with cb = ");
        sb.append(audioRecordingCallback);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.unRegisterAudioRecordingCallback(audioRecordingCallback);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule.AudioRenderSink createRenderSink(int i) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.createRenderSink called with sinkType = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return null;
        }
        return adm.createRenderSink(i);
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void registerAudioRecordingCallback(AudioDeviceModule.AudioFocusChangedCallBack audioFocusChangedCallBack) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.registerAudioRecordingCallback called with cb = ");
        sb.append(audioFocusChangedCallBack);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.registerAudioRecordingCallback(audioFocusChangedCallBack);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setExternalRecording(boolean z) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setExternalRecording called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setExternalRecording(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void unRegisterAudioRecordingCallback(AudioDeviceModule.AudioFocusChangedCallBack audioFocusChangedCallBack) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.unRegisterAudioRecordingCallback called with cb = ");
        sb.append(audioFocusChangedCallBack);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.unRegisterAudioRecordingCallback(audioFocusChangedCallBack);
        }
    }

    public AudioDeviceModuleImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule.AudioRenderSink createRenderSink(int i, int i2) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.createRenderSink called with sampleHz = ");
        sb.append(i);
        sb.append(", channels = ");
        sb.append(i2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (adm = getAdm()) == null) {
            return null;
        }
        return adm.createRenderSink(i, i2);
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioAEDReport(int i, float f) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioAEDReport called with interval = ");
        sb.append(i);
        sb.append(", percentage = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAudioAEDReport(i, f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioDeviceInputMonitor(boolean z, int i) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioDeviceInputMonitor called with enable = ");
        sb.append(z);
        sb.append(", time_durantion_in_ms = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAudioDeviceInputMonitor(z, i);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioVADReport(int i, float f) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioVADReport called with interval = ");
        sb.append(i);
        sb.append(", percentage = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAudioVADReport(i, f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void registerAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback, Handler handler) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.registerAudioRecordingCallback called with cb = ");
        sb.append(audioRecordingCallback);
        sb.append(", handler = ");
        sb.append(handler);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.registerAudioRecordingCallback(audioRecordingCallback, handler);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setExternalRecording(boolean z, AudioCapturer audioCapturer) throws JSONException {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setExternalRecording called with enable = ");
        sb.append(z);
        sb.append(", extCapture = ");
        sb.append(audioCapturer);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setExternalRecording(z, audioCapturer);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setTuningType(int i, String str) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setTuningType called with type = ");
        sb.append(i);
        sb.append(", params = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.setTuningType(i, str);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void addAudioSink(int i, AudioSink audioSink) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.addAudioSink called with audioSinkType = ");
        sb.append(i);
        sb.append(", audioSink = ");
        sb.append(audioSink);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.addAudioSink(i, audioSink);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void removeAudioSink(int i, AudioSink audioSink) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.removeAudioSink called with audioSinkType = ");
        sb.append(i);
        sb.append(", audioSink = ");
        sb.append(audioSink);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.removeAudioSink(i, audioSink);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void addAudioSink(int i, AudioSink audioSink, int i2, int i3) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.addAudioSink called with audioSinkType = ");
        sb.append(i);
        sb.append(", audioSink = ");
        sb.append(audioSink);
        sb.append(", sampleRate = ");
        sb.append(i2);
        sb.append(", channels = ");
        sb.append(i3);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.addAudioSink(i, audioSink, i2, i3);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioRhythmReport(boolean z, boolean z2, int i, String str) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioRhythmReport called with enable = ");
        sb.append(z);
        sb.append(", isSync = ");
        sb.append(z2);
        sb.append(", rhythmType = ");
        sb.append(i);
        sb.append(", modlePath = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.enableAudioRhythmReport(z, z2, i, str);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void removeAudioSink(int i, AudioSink audioSink, int i2, int i3) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.removeAudioSink called with audioSinkType = ");
        sb.append(i);
        sb.append(", audioSink = ");
        sb.append(audioSink);
        sb.append(", sampleRate = ");
        sb.append(i2);
        sb.append(", channels = ");
        sb.append(i3);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.removeAudioSink(i, audioSink, i2, i3);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void pushOuterAudioFarend(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        AudioDeviceModule adm;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.pushOuterAudioFarend called with buffer = ");
        sb.append(byteBuffer);
        sb.append(", samples_per_channel = ");
        sb.append(i);
        sb.append(", sample_rate = ");
        sb.append(i2);
        sb.append(", channel = ");
        sb.append(i3);
        sb.append(", timestamp = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (adm = getAdm()) != null) {
            adm.pushOuterAudioFarend(byteBuffer, i, i2, i3, j);
        }
    }
}
