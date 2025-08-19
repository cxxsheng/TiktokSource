package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioAEDStateType;
import com.ss.byteaudiokit.type.BAudioKitAudioDiagnosisResult;
import com.ss.byteaudiokit.type.BAudioKitAudioPropertiesInfo;
import com.ss.byteaudiokit.type.BAudioKitAudioVADStateType;
import com.ss.byteaudiokit.type.BAudioKitEventInfo;
import com.ss.byteaudiokit.type.BAudioKitMsgErrorWhat;
import com.ss.byteaudiokit.type.BAudioKitMsgInfoWhat;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviveState;

/* loaded from: classes49.dex */
public class BAudioKitADMObserver {
    public IBAudioKitADMObserver mAudiokitObserver;
    public ByteAudioKitDevice mAudiokitadm;

    public void onAudioDiagnosisResult(BAudioKitAudioDiagnosisResult bAudioKitAudioDiagnosisResult) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onAudioDiagnosisResult(bAudioKitAudioDiagnosisResult);
        }
    }

    public void onReportCaptureVolume(BAudioKitAudioPropertiesInfo bAudioKitAudioPropertiesInfo) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onReportCaptureVolume(bAudioKitAudioPropertiesInfo);
        }
    }

    public void onAudioAEDStateUpdate(BAudioKitAudioAEDStateType bAudioKitAudioAEDStateType) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onAudioAEDStateUpdate(this.mAudiokitadm, bAudioKitAudioAEDStateType);
        }
    }

    public void onAudioVADStateUpdate(BAudioKitAudioVADStateType bAudioKitAudioVADStateType) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onAudioVADStateUpdate(this.mAudiokitadm, bAudioKitAudioVADStateType);
        }
    }

    public void onEventInfo(BAudioKitEventInfo bAudioKitEventInfo) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onEventInfo(this.mAudiokitadm, bAudioKitEventInfo);
        }
    }

    public void setBAudioKitADMObserver(IBAudioKitADMObserver iBAudioKitADMObserver, ByteAudioKitDevice byteAudioKitDevice) {
        this.mAudiokitObserver = iBAudioKitADMObserver;
        this.mAudiokitadm = byteAudioKitDevice;
    }

    public void onError(BAudioKitMsgErrorWhat bAudioKitMsgErrorWhat, int i, String str) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onError(this.mAudiokitadm, bAudioKitMsgErrorWhat, i, str);
        }
    }

    public void onInfo(BAudioKitMsgInfoWhat bAudioKitMsgInfoWhat, int i, String str) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onInfo(this.mAudiokitadm, bAudioKitMsgInfoWhat, i, str);
        }
    }

    public void onDeviceStateChanged(BAudioKitAudioDeviceType bAudioKitAudioDeviceType, BAudioKitAudioDeviveState bAudioKitAudioDeviveState, String str, String str2) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onDeviceStateChanged(this.mAudiokitadm, bAudioKitAudioDeviceType, bAudioKitAudioDeviveState, str, str2);
        }
    }

    public void onVolumeChanged(BAudioKitAudioDeviceType bAudioKitAudioDeviceType, int i, boolean z, boolean z2, String str) {
        IBAudioKitADMObserver iBAudioKitADMObserver = this.mAudiokitObserver;
        if (iBAudioKitADMObserver != null) {
            iBAudioKitADMObserver.onVolumeChanged(this.mAudiokitadm, bAudioKitAudioDeviceType, i, z, z2, str);
        }
    }
}
