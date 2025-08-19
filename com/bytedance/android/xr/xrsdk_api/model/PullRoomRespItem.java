package com.bytedance.android.xr.xrsdk_api.model;

import X.C1825100xU9;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class PullRoomRespItem {
    public static final C1825100xU9 Companion = new Object() { // from class: X.0xU9
    };
    public static final Lazy<Gson> GSON$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(CameraPositionSearchWaitTime.DEFAULT));

    @SerializedName("biz_info")
    public final BizInfo bizInfo;

    @SerializedName("ext")
    public final Map<String, String> ext;

    @SerializedName("room")
    public final ServerRoom room;

    @SerializedName("rtc_info")
    public final Map<String, String> rtcInfos;

    public final BizInfo getBizInfo() {
        return this.bizInfo;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final ServerRoom getRoom() {
        return this.room;
    }

    public final Map<String, String> getRtcInfos() {
        return this.rtcInfos;
    }
}
