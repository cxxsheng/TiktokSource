package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MaterialGetPreciseUserInfoRequest implements Serializable {

    @SerializedName("user_type")
    public final int UserType;

    @SerializedName(Constants.APP_ID)
    public final Integer appId;

    @SerializedName("index")
    public final int index;

    @SerializedName("user_id")
    public final long userId;

    public final MaterialGetPreciseUserInfoRequest copy(int i, int i2, long j, Integer num) {
        return new MaterialGetPreciseUserInfoRequest(i, i2, j, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialGetPreciseUserInfoRequest)) {
            return false;
        }
        MaterialGetPreciseUserInfoRequest materialGetPreciseUserInfoRequest = (MaterialGetPreciseUserInfoRequest) obj;
        return this.UserType == materialGetPreciseUserInfoRequest.UserType && this.index == materialGetPreciseUserInfoRequest.index && this.userId == materialGetPreciseUserInfoRequest.userId && Intrinsics.areEqual(this.appId, materialGetPreciseUserInfoRequest.appId);
    }

    public int hashCode() {
        int i = ((this.UserType * 31) + this.index) * 31;
        long j = this.userId;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.appId;
        return i2 + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialGetPreciseUserInfoRequest(UserType=");
        sb.append(this.UserType);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAppId() {
        return this.appId;
    }

    public final int getIndex() {
        return this.index;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final int getUserType() {
        return this.UserType;
    }

    public MaterialGetPreciseUserInfoRequest() {
        this(4, 0, -1L, null);
    }

    public MaterialGetPreciseUserInfoRequest(int i, int i2, long j, Integer num) {
        this.UserType = i;
        this.index = i2;
        this.userId = j;
        this.appId = num;
    }
}
