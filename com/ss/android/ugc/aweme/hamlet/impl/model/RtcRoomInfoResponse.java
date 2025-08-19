package com.ss.android.ugc.aweme.hamlet.impl.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.hamlet.impl.net.HamletBaseResponse;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes35.dex */
public class RtcRoomInfoResponse extends HamletBaseResponse {

    @SerializedName(Constants.APP_ID)
    public final String rtcAppId;

    @SerializedName("rtc_room_id")
    public final String rtcRoomId;

    @SerializedName("rtc_token")
    public final String rtcToken;

    public final String getRtcAppId() {
        return this.rtcAppId;
    }

    public final String getRtcRoomId() {
        return this.rtcRoomId;
    }

    public final String getRtcToken() {
        return this.rtcToken;
    }
}
