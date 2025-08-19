package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IMiddlewareRoomFilter<T> extends ILiveLogFilter<T> {
    void LIZ();

    void LIZIZ(Map<String, String> map);

    void addRoomLogPbMap(String str, String str2, String str3);

    String getCurrentUserIdStr();

    IRoom getRoomById(long j);

    String getRoomLogPb(String str);

    String getRoomRequestId(String str);

    boolean isPrivacy();

    void setCurrentCameraInfo(CameraInfo cameraInfo);

    void setCurrentVrType(String str);

    void setRoomId(String str);
}
