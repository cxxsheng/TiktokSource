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
public interface IBAudioKitADMObserver {
    void onAudioAEDStateUpdate(ByteAudioKitDevice byteAudioKitDevice, BAudioKitAudioAEDStateType bAudioKitAudioAEDStateType);

    void onAudioDiagnosisResult(BAudioKitAudioDiagnosisResult bAudioKitAudioDiagnosisResult);

    void onAudioVADStateUpdate(ByteAudioKitDevice byteAudioKitDevice, BAudioKitAudioVADStateType bAudioKitAudioVADStateType);

    void onDeviceStateChanged(ByteAudioKitDevice byteAudioKitDevice, BAudioKitAudioDeviceType bAudioKitAudioDeviceType, BAudioKitAudioDeviveState bAudioKitAudioDeviveState, String str, String str2);

    void onError(ByteAudioKitDevice byteAudioKitDevice, BAudioKitMsgErrorWhat bAudioKitMsgErrorWhat, int i, String str);

    void onEventInfo(ByteAudioKitDevice byteAudioKitDevice, BAudioKitEventInfo bAudioKitEventInfo);

    void onInfo(ByteAudioKitDevice byteAudioKitDevice, BAudioKitMsgInfoWhat bAudioKitMsgInfoWhat, int i, String str);

    void onReportCaptureVolume(BAudioKitAudioPropertiesInfo bAudioKitAudioPropertiesInfo);

    void onVolumeChanged(ByteAudioKitDevice byteAudioKitDevice, BAudioKitAudioDeviceType bAudioKitAudioDeviceType, int i, boolean z, boolean z2, String str);
}
