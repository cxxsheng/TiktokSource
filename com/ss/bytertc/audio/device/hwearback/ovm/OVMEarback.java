package com.ss.bytertc.audio.device.hwearback.ovm;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.ss.bytertc.audio.device.base.ManufacturerChecker;
import com.ss.bytertc.audio.device.hwearback.BaseEarback;
import com.ss.bytertc.audio.device.hwearback.SlientPlayer;
import com.ss.bytertc.audio.device.hwearback.ovm.HardwareEarbackParams;
import com.ss.bytertc.audio.device.hwearback.ovm.OVMAuthManager;
import com.ss.bytertc.audio.device.webrtc.WebRtcAudioEarBack;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class OVMEarback extends BaseEarback {
    public final OVMClient client;
    public boolean isAudioParamsSupported;
    public boolean isRecordingStarted;
    public final SlientPlayer slientPlayer;

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int getLatency() {
        return -1;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.BaseEarback
    public boolean onClose() {
        this.client.setPlayFeedbackParam(0);
        return true;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.BaseEarback
    public boolean onOpen() {
        this.client.setPlayFeedbackParam(1);
        return true;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.BaseEarback
    public void onInit() {
        this.client.setAuthCallback(new OVMAuthManager.AuthCallback() { // from class: X.1A3m
            @Override // com.ss.bytertc.audio.device.hwearback.ovm.OVMAuthManager.AuthCallback
            public final void onResult(int i) {
                this.LIZ.lambda$onInit$0(i);
            }
        });
    }

    @Override // com.ss.bytertc.audio.device.hwearback.BaseEarback
    public boolean onIsSupportCall() {
        if (this.client.isSupportedAndAuth() && this.isAudioParamsSupported) {
            return true;
        }
        return false;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.BaseEarback
    public void onRelease() {
        this.client.setPlayFeedbackParam(0);
        this.client.setMixerSoundType(0);
        this.client.setEqualizerType(0);
        this.client.closeKTVDevice();
        this.client.release();
    }

    private String getReportParameters() {
        String karaokeSupportParameters = this.client.getKaraokeSupportParameters();
        try {
            JSONObject jSONObject = new JSONObject(karaokeSupportParameters);
            jSONObject.put("version", this.client.getVersion());
            karaokeSupportParameters = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            return karaokeSupportParameters;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.ovm2", "grpar2", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMEarback", "parse report params error, not json format");
            return karaokeSupportParameters;
        }
    }

    private synchronized void updatePlayerState() {
        SlientPlayer slientPlayer = this.slientPlayer;
        if (slientPlayer == null) {
            return;
        }
        if ((!slientPlayer.isPlaying() || !this.isRecordingStarted) && getState() != BaseEarback.EarbackState.RUNNING) {
            this.slientPlayer.stop();
        } else {
            this.slientPlayer.play();
        }
    }

    private boolean checkAudioParams() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        boolean z5;
        boolean z6;
        boolean z7;
        int i2;
        StringBuffer stringBuffer = new StringBuffer("parse params: ");
        String karaokeSupportParameters = this.client.getKaraokeSupportParameters();
        stringBuffer.append(this.client.getKaraokeSupportParameters());
        HardwareEarbackParams hardwareEarbackParams = new DefaultHardwareParamsParser().parse(karaokeSupportParameters);
        if (hardwareEarbackParams != null) {
            List<HardwareEarbackParams.Play> list = hardwareEarbackParams.playParamsList;
            if (list != null && list.size() > 0) {
                stringBuffer.append(", playout params size: ");
                stringBuffer.append(hardwareEarbackParams.playParamsList.size());
                Iterator<HardwareEarbackParams.Play> it = hardwareEarbackParams.playParamsList.iterator();
                boolean z8 = false;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    HardwareEarbackParams.Play next = it.next();
                    stringBuffer.append("{streamType: ");
                    stringBuffer.append(next.streamType);
                    stringBuffer.append(", sampleRate: ");
                    stringBuffer.append(next.sampleRate);
                    stringBuffer.append(", format: ");
                    stringBuffer.append(next.format);
                    stringBuffer.append(", flags: ");
                    stringBuffer.append(next.flags);
                    stringBuffer.append("}");
                    if (next.streamType == 3 && next.format == 2 && ((i2 = next.sampleRate) == 44100 || i2 == 48000)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (ManufacturerChecker.getManufacturerType() == ManufacturerChecker.Type.XM || ManufacturerChecker.getManufacturerType() == ManufacturerChecker.Type.RM) {
                        if (next.version > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z5 &= z6;
                    }
                    z8 |= z5;
                    if (z8) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updating slientPlayer params: ");
                        sb.append(next.sampleRate);
                        sb.append(", ");
                        sb.append(next.flags);
                        RXLogging.i("OVMEarback", StringBuilderCache.release(sb));
                        this.slientPlayer.setSampleRate(next.sampleRate);
                        SlientPlayer slientPlayer = this.slientPlayer;
                        if ((next.flags & 8) == 8) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        slientPlayer.setRequireDeepBuffer(z7);
                    }
                }
                z2 = z8 & true;
            } else {
                stringBuffer.append(", playout params parsed null.");
                z2 = false;
            }
            List<HardwareEarbackParams.Record> list2 = hardwareEarbackParams.recordParamsList;
            if (list2 != null && list2.size() > 0) {
                stringBuffer.append(", record params size: ");
                stringBuffer.append(hardwareEarbackParams.recordParamsList.size());
                boolean z9 = false;
                for (HardwareEarbackParams.Record record : hardwareEarbackParams.recordParamsList) {
                    stringBuffer.append("{sampleRate: ");
                    stringBuffer.append(record.sampleRate);
                    stringBuffer.append(", format: ");
                    stringBuffer.append(record.format);
                    stringBuffer.append(", audioSource: ");
                    stringBuffer.append(record.source);
                    stringBuffer.append(", flags: ");
                    stringBuffer.append(record.flags);
                    stringBuffer.append("}");
                    if (record.format == 2 && record.sampleRate == 48000 && (((i = record.source) == 1 || i == 0) && (record.flags & 1) == 1)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ManufacturerChecker.getManufacturerType() == ManufacturerChecker.Type.XM || ManufacturerChecker.getManufacturerType() == ManufacturerChecker.Type.RM) {
                        if (record.version > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z3 &= z4;
                    }
                    z9 |= z3;
                }
                z = z2 & z9;
            } else {
                stringBuffer.append(", record params parsed null.");
                z = false;
            }
        } else {
            z = false;
        }
        stringBuffer.append(", canOpenEarback: ");
        stringBuffer.append(z);
        RXLogging.i("OVMEarback", stringBuffer.toString());
        return z;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setEffect(int i) {
        this.client.setMixerSoundType(i);
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setEqualizer(int i) {
        this.client.setEqualizerType(i);
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public void notifyEarbackRecordStateChanged(boolean z) {
        if (z) {
            this.isRecordingStarted = true;
            updatePlayerState();
        } else {
            this.isRecordingStarted = false;
            updatePlayerState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$0(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connection result: ");
        sb.append(i);
        RXLogging.i("OVMEarback", StringBuilderCache.release(sb));
        if (i == 1001) {
            this.client.openKTVDevice();
            this.client.resetKTVParamsAndUpdate();
            this.webRtcAudioEarBack.onHardwareEarbackSupportParamsGet(getReportParameters());
            this.isAudioParamsSupported = checkAudioParams();
            onInitResult(true);
            return;
        }
        onInitResult(false);
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setVolume(int i) {
        int i2;
        if (ManufacturerChecker.getManufacturerType() == ManufacturerChecker.Type.OP) {
            i2 = 12;
        } else {
            i2 = 15;
        }
        this.client.setMicVolParam(Math.max(Math.min((int) ((i / 100.0f) * i2), i2), 0));
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.BaseEarback
    public synchronized void onStateChanged(BaseEarback.EarbackState earbackState, BaseEarback.EarbackState earbackState2) {
        super.onStateChanged(earbackState, earbackState2);
        updatePlayerState();
    }

    public OVMEarback(Context context, WebRtcAudioEarBack webRtcAudioEarBack) {
        super(context, webRtcAudioEarBack);
        this.isRecordingStarted = true;
        this.client = OVMClient.initialize(context);
        this.slientPlayer = new SlientPlayer();
    }
}
