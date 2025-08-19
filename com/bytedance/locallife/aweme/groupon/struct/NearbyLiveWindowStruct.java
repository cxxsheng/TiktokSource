package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyLiveWindowStruct {

    @SerializedName("schema")
    public final String jumpUrl;

    @SerializedName("stay_when_half_close")
    public final int playWhenHalfDialogClose;

    @SerializedName("room_id")
    public final long roomId;

    @SerializedName("show_scene")
    public final int showScene;

    @SerializedName("window_top_percent")
    public final Float windowTopPercent;

    public final NearbyLiveWindowStruct copy(long j, String str, int i, int i2, Float f) {
        return new NearbyLiveWindowStruct(j, str, i, i2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyLiveWindowStruct)) {
            return false;
        }
        NearbyLiveWindowStruct nearbyLiveWindowStruct = (NearbyLiveWindowStruct) obj;
        return this.roomId == nearbyLiveWindowStruct.roomId && Intrinsics.areEqual(this.jumpUrl, nearbyLiveWindowStruct.jumpUrl) && this.playWhenHalfDialogClose == nearbyLiveWindowStruct.playWhenHalfDialogClose && this.showScene == nearbyLiveWindowStruct.showScene && Intrinsics.areEqual((Object) this.windowTopPercent, (Object) nearbyLiveWindowStruct.windowTopPercent);
    }

    public int hashCode() {
        long j = this.roomId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.jumpUrl;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.playWhenHalfDialogClose) * 31) + this.showScene) * 31;
        Float f = this.windowTopPercent;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLiveWindowStruct(roomId=");
        sb.append(this.roomId);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", playWhenHalfDialogClose=");
        sb.append(this.playWhenHalfDialogClose);
        sb.append(", showScene=");
        sb.append(this.showScene);
        sb.append(", windowTopPercent=");
        sb.append(this.windowTopPercent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final int getPlayWhenHalfDialogClose() {
        return this.playWhenHalfDialogClose;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final int getShowScene() {
        return this.showScene;
    }

    public final Float getWindowTopPercent() {
        return this.windowTopPercent;
    }

    public NearbyLiveWindowStruct() {
        this(0L, null, 0, 0, null);
    }

    public NearbyLiveWindowStruct(long j, String str, int i, int i2, Float f) {
        this.roomId = j;
        this.jumpUrl = str;
        this.playWhenHalfDialogClose = i;
        this.showScene = i2;
        this.windowTopPercent = f;
    }
}
