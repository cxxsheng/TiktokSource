package com.bytedance.android.shopping.store.repository.dto;

import X.C599660NXd;
import X.C599690NXg;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreV3FollowCommitDTO extends CommerceBaseResponse {

    @SerializedName("follow_success_msg")
    public final String followSuccessMsg;

    @SerializedName("display_module")
    public final C599660NXd hybridComponentDTO;

    @SerializedName("shop_follow_gift")
    public final C599690NXg shopFollowGiftDTO;

    public final StoreV3FollowCommitDTO copy(String str, C599690NXg c599690NXg, C599660NXd c599660NXd) {
        return new StoreV3FollowCommitDTO(str, c599690NXg, c599660NXd);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreV3FollowCommitDTO)) {
            return false;
        }
        StoreV3FollowCommitDTO storeV3FollowCommitDTO = (StoreV3FollowCommitDTO) obj;
        return Intrinsics.areEqual(this.followSuccessMsg, storeV3FollowCommitDTO.followSuccessMsg) && Intrinsics.areEqual(this.shopFollowGiftDTO, storeV3FollowCommitDTO.shopFollowGiftDTO) && Intrinsics.areEqual(this.hybridComponentDTO, storeV3FollowCommitDTO.hybridComponentDTO);
    }

    public int hashCode() {
        String str = this.followSuccessMsg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C599690NXg c599690NXg = this.shopFollowGiftDTO;
        int iHashCode2 = (iHashCode + (c599690NXg == null ? 0 : c599690NXg.hashCode())) * 31;
        C599660NXd c599660NXd = this.hybridComponentDTO;
        return iHashCode2 + (c599660NXd != null ? c599660NXd.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreV3FollowCommitDTO(followSuccessMsg=");
        sb.append(this.followSuccessMsg);
        sb.append(", shopFollowGiftDTO=");
        sb.append(this.shopFollowGiftDTO);
        sb.append(", hybridComponentDTO=");
        sb.append(this.hybridComponentDTO);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFollowSuccessMsg() {
        return this.followSuccessMsg;
    }

    public final C599660NXd getHybridComponentDTO() {
        return this.hybridComponentDTO;
    }

    public final C599690NXg getShopFollowGiftDTO() {
        return this.shopFollowGiftDTO;
    }

    public StoreV3FollowCommitDTO() {
        this(null, null, null);
    }

    public StoreV3FollowCommitDTO(String str, C599690NXg c599690NXg, C599660NXd c599660NXd) {
        this.followSuccessMsg = str;
        this.shopFollowGiftDTO = c599690NXg;
        this.hybridComponentDTO = c599660NXd;
    }
}
