package com.bytedance.avframework.live;

/* loaded from: classes.dex */
public enum VeLivePusherDef$VeLiveAudioCaptureType {
    VeLiveAudioCaptureNone,
    VeLiveAudioCaptureMicrophone,
    VeLiveAudioCaptureVoiceCommunication,
    VeLiveAudioCaptureVoiceRecognition,
    VeLiveAudioCaptureExternal,
    VeLiveAudioCaptureMuteFrame;

    public boolean isMicrophoneCapture() {
        if (this != VeLiveAudioCaptureMicrophone && this != VeLiveAudioCaptureVoiceCommunication && this != VeLiveAudioCaptureVoiceRecognition) {
            return false;
        }
        return true;
    }
}
