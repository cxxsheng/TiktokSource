package com.bytedance.android.shopping.store.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreV3DeleteCommitDTO extends CommerceBaseResponse {

    @SerializedName("follow_button_display")
    public final String followButtonDisplay;

    @SerializedName("follow_config")
    public final StoreFollowGiftConfig followGiftConfig;

    @SerializedName("follow_icon_type")
    public final Integer followIconType;

    public final StoreV3DeleteCommitDTO copy(String str, Integer num, StoreFollowGiftConfig storeFollowGiftConfig) {
        return new StoreV3DeleteCommitDTO(str, num, storeFollowGiftConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreV3DeleteCommitDTO)) {
            return false;
        }
        StoreV3DeleteCommitDTO storeV3DeleteCommitDTO = (StoreV3DeleteCommitDTO) obj;
        return Intrinsics.areEqual(this.followButtonDisplay, storeV3DeleteCommitDTO.followButtonDisplay) && Intrinsics.areEqual(this.followIconType, storeV3DeleteCommitDTO.followIconType) && Intrinsics.areEqual(this.followGiftConfig, storeV3DeleteCommitDTO.followGiftConfig);
    }

    public int hashCode() {
        String str = this.followButtonDisplay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.followIconType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        StoreFollowGiftConfig storeFollowGiftConfig = this.followGiftConfig;
        return iHashCode2 + (storeFollowGiftConfig != null ? storeFollowGiftConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreV3DeleteCommitDTO(followButtonDisplay=");
        sb.append(this.followButtonDisplay);
        sb.append(", followIconType=");
        sb.append(this.followIconType);
        sb.append(", followGiftConfig=");
        sb.append(this.followGiftConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFollowButtonDisplay() {
        return this.followButtonDisplay;
    }

    public final StoreFollowGiftConfig getFollowGiftConfig() {
        return this.followGiftConfig;
    }

    public final Integer getFollowIconType() {
        return this.followIconType;
    }

    public StoreV3DeleteCommitDTO() {
        this(null, null, null);
    }

    public StoreV3DeleteCommitDTO(String str, Integer num, StoreFollowGiftConfig storeFollowGiftConfig) {
        this.followButtonDisplay = str;
        this.followIconType = num;
        this.followGiftConfig = storeFollowGiftConfig;
    }
}
