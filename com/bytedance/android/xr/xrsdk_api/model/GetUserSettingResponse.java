package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class GetUserSettingResponse {

    @SerializedName("audio_invisible")
    public final int audioInvisible;

    @SerializedName("video_invisible")
    public final int videoInvisible;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.videoInvisible), Integer.valueOf(this.audioInvisible)};
    }

    public final GetUserSettingResponse copy(int i, int i2) {
        return new GetUserSettingResponse(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetUserSettingResponse) {
            return CheckNpe.checkEqual(((GetUserSettingResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GetUserSettingResponse:%s,%s", getObjects());
    }

    public final int getAudioInvisible() {
        return this.audioInvisible;
    }

    public final int getVideoInvisible() {
        return this.videoInvisible;
    }

    public GetUserSettingResponse() {
        this(0, 0);
    }

    public GetUserSettingResponse(int i, int i2) {
        this.videoInvisible = i;
        this.audioInvisible = i2;
    }
}
