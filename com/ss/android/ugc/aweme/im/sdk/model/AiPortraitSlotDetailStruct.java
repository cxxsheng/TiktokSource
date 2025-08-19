package com.ss.android.ugc.aweme.im.sdk.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AiPortraitSlotDetailStruct implements Serializable {

    @SerializedName("model_id")
    public final String modelId;

    @SerializedName("role_type")
    public final Integer roleType;

    @SerializedName("user_id")
    public final String userId;

    public final AiPortraitSlotDetailStruct copy(String str, Integer num, String str2) {
        return new AiPortraitSlotDetailStruct(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiPortraitSlotDetailStruct)) {
            return false;
        }
        AiPortraitSlotDetailStruct aiPortraitSlotDetailStruct = (AiPortraitSlotDetailStruct) obj;
        return Intrinsics.areEqual(this.userId, aiPortraitSlotDetailStruct.userId) && Intrinsics.areEqual(this.roleType, aiPortraitSlotDetailStruct.roleType) && Intrinsics.areEqual(this.modelId, aiPortraitSlotDetailStruct.modelId);
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.roleType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.modelId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiPortraitSlotDetailStruct(userId=");
        sb.append(this.userId);
        sb.append(", roleType=");
        sb.append(this.roleType);
        sb.append(", modelId=");
        sb.append(this.modelId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final Integer getRoleType() {
        return this.roleType;
    }

    public final String getUserId() {
        return this.userId;
    }

    public AiPortraitSlotDetailStruct() {
        this("", 0, null);
    }

    public AiPortraitSlotDetailStruct(String str, Integer num, String str2) {
        this.userId = str;
        this.roleType = num;
        this.modelId = str2;
    }
}
