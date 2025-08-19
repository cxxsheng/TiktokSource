package com.ss.android.ugc.aweme.hamlet.api;

import X.C12UB;
import X.C12UP;

/* loaded from: classes35.dex */
public interface IHamletRtcWrapper {
    void addEngineEventCallback(C12UB c12ub);

    void addRtcRoomEventCallback(C12UP c12up);

    boolean adjustPlaybackSignalVolume(int i);

    boolean adjustRecordingSignalVolume(int i);

    boolean createEngine(String str);

    String curAppId();

    String curChannelId();

    String curToken();

    String curUserId();

    boolean destroyEngine();

    boolean disableLocalAudio();

    boolean enableAudioVolumeIndication(int i);

    boolean enableLocalAudio();

    boolean hasJoinedRoom();

    boolean isEnableLocalAudio();

    boolean isMuteAllRemoteAudio();

    boolean isMuteLocalAudio();

    boolean joinChannel(String str, String str2, String str3);

    boolean leaveChannel();

    boolean muteAllRemoteAudioStream();

    boolean muteLocalAudioStream();

    boolean muteRemoteAudioStream(String str);

    void removeEngineEventCallback(C12UB c12ub);

    void removeRtcRoomEventCallback(C12UP c12up);

    boolean unmuteAllRemoteAudioStream();

    boolean unmuteLocalAudioStream();

    boolean unmuteRemoteAudioStream(String str);
}
