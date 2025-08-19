package com.bytedance.bdp.serviceapi.hostimpl.rtc;

/* loaded from: classes30.dex */
public interface IBdpRtcRoom {
    void addRtcRoomEventHandler(IBdpRtcRoomEventHandler iBdpRtcRoomEventHandler);

    void clearRtcRoomEventHandler();

    void destroy();

    int joinRoom(String str, String str2, boolean z, boolean z2, int i);

    int leaveRoom();

    void publishScreen(int i);

    int publishStream(int i);

    void removeRtcRoomEventHandler(IBdpRtcRoomEventHandler iBdpRtcRoomEventHandler);

    int setUserVisibility(boolean z);

    void subscribeScreen(String str, int i);

    int subscribeStream(String str, int i);

    void unPublishScreen(int i);

    int unPublishStream(int i);

    void unSubscribeScreen(String str, int i);

    int unSubscribeStream(String str, int i);

    int updateToken(String str);
}
