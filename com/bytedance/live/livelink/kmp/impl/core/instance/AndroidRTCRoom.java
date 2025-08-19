package com.bytedance.live.livelink.kmp.impl.core.instance;

import X.C0P20;
import X.C642390P1m;
import X.C642510P1y;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.audio.IRangeAudio;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import com.ss.bytertc.engine.data.ForwardStreamInfo;
import com.ss.bytertc.engine.data.RemoteVideoConfig;
import com.ss.bytertc.engine.data.SimulcastStreamType;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.handler.IRTSRoomEventHandler;
import com.ss.bytertc.engine.type.AudioSelectionPriority;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.SubtitleConfig;
import com.ss.bytertc.engine.video.IPanoramicVideo;
import java.util.List;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AndroidRTCRoom extends RTCRoomEx {
    public final RTCRoomEx LIZ;
    public final C642510P1y LIZIZ;

    @Override // com.ss.bytertc.engine.RTCRoom, com.ss.bytertc.engine.RTSRoom
    public final void destroy() {
        this.LIZ.destroy();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final IPanoramicVideo getPanoramicVideo() {
        return this.LIZ.getPanoramicVideo();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final IRangeAudio getRangeAudio() {
        return this.LIZ.getRangeAudio();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final ISpatialAudio getSpatialAudio() {
        return this.LIZ.getSpatialAudio();
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public final int leaveRoom() {
        return this.LIZ.leaveRoom();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int pauseAllSubscribedStreamAudio() {
        return this.LIZ.pauseAllSubscribedStreamAudio();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int pauseAllSubscribedStreamVideo() {
        return this.LIZ.pauseAllSubscribedStreamVideo();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int pauseForwardStreamToAllRooms() {
        return this.LIZ.pauseForwardStreamToAllRooms();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int resumeAllSubscribedStreamAudio() {
        return this.LIZ.resumeAllSubscribedStreamAudio();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int resumeAllSubscribedStreamVideo() {
        return this.LIZ.resumeAllSubscribedStreamVideo();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int resumeForwardStreamToAllRooms() {
        return this.LIZ.resumeForwardStreamToAllRooms();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int stopForwardStreamToRooms() {
        return this.LIZ.stopForwardStreamToRooms();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int stopSubtitle() {
        return this.LIZ.stopSubtitle();
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final String getRoomId() {
        String roomId = this.LIZ.getRoomId();
        Intrinsics.checkNotNullExpressionValue(roomId, "rtcRoom.roomId");
        return roomId;
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int enableSubscribeLocalStream(boolean z) {
        return this.LIZ.enableSubscribeLocalStream(z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int publishScreenAudio(boolean z) {
        return this.LIZ.publishScreenAudio(z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int publishScreenVideo(boolean z) {
        return this.LIZ.publishScreenVideo(z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int publishStreamAudio(boolean z) {
        return this.LIZ.publishStreamAudio(z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int publishStreamVideo(boolean z) {
        return this.LIZ.publishStreamVideo(z);
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public final long sendRoomMessage(String str) {
        return this.LIZ.sendRoomMessage(str);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int setMultiDeviceAVSync(String str) {
        return this.LIZ.setMultiDeviceAVSync(str);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int setRemoteRoomAudioPlaybackVolume(int i) {
        return this.LIZ.setRemoteRoomAudioPlaybackVolume(i);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int setRemoteRoomDefaultAudioPlaybackVolume(int i) {
        return this.LIZ.setRemoteRoomDefaultAudioPlaybackVolume(i);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int setUserVisibility(boolean z) {
        return this.LIZ.setUserVisibility(z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int subscribeAllStreamsAudio(boolean z) {
        return this.LIZ.subscribeAllStreamsAudio(z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int subscribeAllStreamsVideo(boolean z) {
        return this.LIZ.subscribeAllStreamsVideo(z);
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public final int updateToken(String str) {
        return this.LIZ.updateToken(str);
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public final long sendRoomBinaryMessage(byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return this.LIZ.sendRoomBinaryMessage(buffer);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int setAudioSelectionConfig(AudioSelectionPriority audioSelectionPriority) {
        Intrinsics.checkNotNullParameter(audioSelectionPriority, "audioSelectionPriority");
        return this.LIZ.setAudioSelectionConfig(audioSelectionPriority);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int setRTCRoomEventHandler(IRTCRoomEventHandler rtcRoomEventHandler) {
        Intrinsics.checkNotNullParameter(rtcRoomEventHandler, "rtcRoomEventHandler");
        this.LIZIZ.LJ = rtcRoomEventHandler;
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public final int setRTCRoomEventHandlerEx(IRTCRoomEventHandlerEx roomEventHandler) {
        Intrinsics.checkNotNullParameter(roomEventHandler, "roomEventHandler");
        this.LIZIZ.LJFF = roomEventHandler;
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public final int setRTSRoomEventHandler(IRTSRoomEventHandler rtcRoomEventHandler) {
        Intrinsics.checkNotNullParameter(rtcRoomEventHandler, "rtcRoomEventHandler");
        return this.LIZ.setRTSRoomEventHandler(rtcRoomEventHandler);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int startForwardStreamToRooms(List<ForwardStreamInfo> forwardStreamInfos) {
        Intrinsics.checkNotNullParameter(forwardStreamInfos, "forwardStreamInfos");
        return this.LIZ.startForwardStreamToRooms(forwardStreamInfos);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int startSubtitle(SubtitleConfig subtitleConfig) {
        Intrinsics.checkNotNullParameter(subtitleConfig, "subtitleConfig");
        return this.LIZ.startSubtitle(subtitleConfig);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int updateForwardStreamToRooms(List<ForwardStreamInfo> forwardStreamInfos) {
        Intrinsics.checkNotNullParameter(forwardStreamInfos, "forwardStreamInfos");
        return this.LIZ.updateForwardStreamToRooms(forwardStreamInfos);
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public final int joinRTSRoom(String str, UserInfo userInfo) {
        return this.LIZ.joinRTSRoom(str, userInfo);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final long setRoomExtraInfo(String str, String str2) {
        return this.LIZ.setRoomExtraInfo(str, str2);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int subscribeScreenAudio(String str, boolean z) {
        return this.LIZ.subscribeScreenAudio(str, z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int subscribeScreenVideo(String str, boolean z) {
        return this.LIZ.subscribeScreenVideo(str, z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int subscribeStreamAudio(String str, boolean z) {
        return this.LIZ.subscribeStreamAudio(str, z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int subscribeStreamVideo(String str, boolean z) {
        return this.LIZ.subscribeStreamVideo(str, z);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int setRemoteSimulcastStreamType(String str, SimulcastStreamType streamType) {
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        return this.LIZ.setRemoteSimulcastStreamType(str, streamType);
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public final int publishStream(StreamIndex streamIndex, MediaStreamType type) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.publishStream(streamIndex, type);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int startForwardStreamToRooms(List<ForwardStreamInfo> forwardStreamInfos, String str) {
        Intrinsics.checkNotNullParameter(forwardStreamInfos, "forwardStreamInfos");
        return this.LIZ.startForwardStreamToRooms(forwardStreamInfos, str);
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public final int unpublishStream(StreamIndex streamIndex, MediaStreamType type) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.unpublishStream(streamIndex, type);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int updateForwardStreamToRooms(List<ForwardStreamInfo> forwardStreamInfos, String str) {
        Intrinsics.checkNotNullParameter(forwardStreamInfos, "forwardStreamInfos");
        return this.LIZ.updateForwardStreamToRooms(forwardStreamInfos, str);
    }

    public AndroidRTCRoom(InterfaceC642470P1u service, C0P20 rtcRoom) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(rtcRoom, "rtcRoom");
        this.LIZ = ((C642390P1m) rtcRoom).LIZ;
        this.LIZIZ = new C642510P1y(service);
        InterfaceC642540P2b interfaceC642540P2bLJIILL = service.LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_ROOM_EVENT, null, new ALambdaS899S0100000_15(this, 758));
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL2 = service.LJIILL();
        if (interfaceC642540P2bLJIILL2 != null) {
            interfaceC642540P2bLJIILL2.LIZ(EventCategory.RTC_ROOM_EVENT_EX, null, new ALambdaS899S0100000_15(this, 759));
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final long sendControlBinaryMessage(String str, String str2, byte[] bArr) {
        return sendControlBinaryMessage(str, str2, bArr);
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public final long sendUserMessage(String str, String str2, MessageConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.sendUserMessage(str, str2, config);
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public final long sendUserBinaryMessage(String str, byte[] buffer, MessageConfig config) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.sendUserBinaryMessage(str, buffer, config);
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public final int setRemoteVideoConfig(String str, StreamIndex streamIndex, RemoteVideoConfig remoteVideoConfig) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(remoteVideoConfig, "remoteVideoConfig");
        return this.LIZ.setRemoteVideoConfig(str, streamIndex, remoteVideoConfig);
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public final int subscribeStream(String str, StreamIndex streamIndex, MediaStreamType type) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.subscribeStream(str, streamIndex, type);
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public final int unsubscribeStream(String str, StreamIndex streamIndex, MediaStreamType type) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.unsubscribeStream(str, streamIndex, type);
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public final int joinRoom(String str, UserInfo userInfo, boolean z, RTCRoomConfig roomConfig) {
        Intrinsics.checkNotNullParameter(roomConfig, "roomConfig");
        return this.LIZ.joinRoom(str, userInfo, z, roomConfig);
    }
}
