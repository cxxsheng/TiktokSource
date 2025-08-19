package com.bytedance.android.livesdk.paramtransfer;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* loaded from: classes23.dex */
public interface IRoomParamsConsumeManager {
    void addExtraConsumeObservers(Object obj);

    void addRoomParamsConsumer(Object obj);

    void clearExtraConsumeObservers();

    List<Object> getRoomParamsConsumers();

    void notifyConsumeParams(Bundle bundle, RoomParamsConsumeStage roomParamsConsumeStage, Map<String, String> map);

    void removeExtraConsumeObservers(Object obj);
}
