package com.bytedance.android.xr.xrsdk_api.business;

import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;

/* loaded from: classes31.dex */
public interface IXrFeedShareAbility {
    void changeFloatWindowControlStatus(Boolean bool);

    void checkOutputDevice();

    void checkSpeakerMode();

    void floatWindowPlayStatusChange();

    void fsFloatWindowCheckAndShowIMPage();

    void fsFloatWindowClose();

    void fsFloatWindowInviteMember();

    void fsFloatWindowMuteAudio();

    void fsFloatWindowRecoverFullScreen();

    long getAudioLongAddress();

    IXrRTCMsgAbility getMessageAbility();

    IXrtcHostFeedShareComponent.XrVoiceTraitListener getVoiceTrait();

    boolean isFloatWindowCleanScreenStatus();

    void onMediaTypeChanged();

    void pauseIncomingRinging();

    void resumeIncomingRinging();

    void setBackgroundMusicVolume(float f);

    void setRemoteAudioPlaybackVolume(int i);

    void switchScene(XrSceneEnum xrSceneEnum, XrSceneEnum xrSceneEnum2);

    void tryEndCalling(String str, boolean z);

    void trySwitchCamera();
}
