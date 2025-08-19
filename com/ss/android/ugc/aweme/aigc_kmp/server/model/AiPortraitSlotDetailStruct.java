package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiPortraitSlotDetailStruct implements Serializable {

    @SerializedName("avg_age")
    public final int avgAge;

    @SerializedName("gender")
    public final String gender;

    @SerializedName("model_cover")
    public final UrlModel modelCover;

    @SerializedName("model_id")
    public final String modelId;

    @SerializedName("model_status")
    public final int modelStatus;

    @SerializedName("role_type")
    public final int roleType;

    @SerializedName("slot_index")
    public final int slotIndex;

    @SerializedName("user_id")
    public final long userId;

    public final AiPortraitSlotDetailStruct copy(int i, long j, int i2, String str, UrlModel urlModel, int i3, String str2, int i4) {
        return new AiPortraitSlotDetailStruct(i, j, i2, str, urlModel, i3, str2, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiPortraitSlotDetailStruct)) {
            return false;
        }
        AiPortraitSlotDetailStruct aiPortraitSlotDetailStruct = (AiPortraitSlotDetailStruct) obj;
        return this.slotIndex == aiPortraitSlotDetailStruct.slotIndex && this.userId == aiPortraitSlotDetailStruct.userId && this.roleType == aiPortraitSlotDetailStruct.roleType && Intrinsics.areEqual(this.modelId, aiPortraitSlotDetailStruct.modelId) && Intrinsics.areEqual(this.modelCover, aiPortraitSlotDetailStruct.modelCover) && this.avgAge == aiPortraitSlotDetailStruct.avgAge && Intrinsics.areEqual(this.gender, aiPortraitSlotDetailStruct.gender) && this.modelStatus == aiPortraitSlotDetailStruct.modelStatus;
    }

    public final String getExtra() {
        return null;
    }

    public int hashCode() {
        int i = this.slotIndex * 31;
        long j = this.userId;
        int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.roleType) * 31;
        String str = this.modelId;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.modelCover;
        int iHashCode2 = (((iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.avgAge) * 31;
        String str2 = this.gender;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.modelStatus;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiPortraitSlotDetailStruct(slotIndex=");
        sb.append(this.slotIndex);
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(", roleType=");
        sb.append(this.roleType);
        sb.append(", modelId=");
        sb.append(this.modelId);
        sb.append(", modelCover=");
        sb.append(this.modelCover);
        sb.append(", avgAge=");
        sb.append(this.avgAge);
        sb.append(", gender=");
        sb.append(this.gender);
        sb.append(", modelStatus=");
        sb.append(this.modelStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAvgAgeImpl() {
        return this.avgAge;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getGenderImpl() {
        return this.gender;
    }

    public final UrlModel getModelCover() {
        return this.modelCover;
    }

    public final UrlModel getModelCoverImpl() {
        return this.modelCover;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getModelIdImpl() {
        return this.modelId;
    }

    public final int getModelStatusImpl() {
        return this.modelStatus;
    }

    public final int getRoleTypeImpl() {
        return this.roleType;
    }

    public final int getSlotIndexImpl() {
        return this.slotIndex;
    }

    public final long getUserIdImpl() {
        return this.userId;
    }

    public final Integer getAvgAge() {
        return Integer.valueOf(this.avgAge);
    }

    public final Integer getModelStatus() {
        return Integer.valueOf(this.modelStatus);
    }

    public final Integer getRoleType() {
        return Integer.valueOf(this.roleType);
    }

    public final Integer getSlotIndex() {
        return Integer.valueOf(this.slotIndex);
    }

    public final Long getUserId() {
        return Long.valueOf(this.userId);
    }

    public AiPortraitSlotDetailStruct(int i, long j, int i2, String str, UrlModel urlModel, int i3, String str2, int i4) {
        this.slotIndex = i;
        this.userId = j;
        this.roleType = i2;
        this.modelId = str;
        this.modelCover = urlModel;
        this.avgAge = i3;
        this.gender = str2;
        this.modelStatus = i4;
    }
}
