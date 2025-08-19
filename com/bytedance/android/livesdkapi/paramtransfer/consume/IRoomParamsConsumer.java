package com.bytedance.android.livesdkapi.paramtransfer.consume;

import android.os.Bundle;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdkapi.paramtransfer.model.RoomBundleParams;
import java.util.Map;

/* loaded from: classes52.dex */
public interface IRoomParamsConsumer {
    void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage roomParamsConsumeStage, Bundle bundle, Map<String, String> map);

    String getBundleKey();

    String getClickParam(RoomBundleParams roomBundleParams);

    String getCommonParam(RoomBundleParams roomBundleParams);

    String getFirstShowParam(RoomBundleParams roomBundleParams);
}
