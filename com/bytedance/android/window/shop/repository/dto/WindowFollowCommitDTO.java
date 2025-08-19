package com.bytedance.android.window.shop.repository.dto;

import X.C0NY6;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowFollowCommitDTO extends CommerceBaseResponse {

    @SerializedName("follow_success_msg")
    public final String followSuccessMsg;

    @SerializedName("display_module")
    public final C0NY6 hybridComponentDTO;

    public final WindowFollowCommitDTO copy(String str, C0NY6 c0ny6) {
        return new WindowFollowCommitDTO(str, c0ny6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowFollowCommitDTO)) {
            return false;
        }
        WindowFollowCommitDTO windowFollowCommitDTO = (WindowFollowCommitDTO) obj;
        return Intrinsics.areEqual(this.followSuccessMsg, windowFollowCommitDTO.followSuccessMsg) && Intrinsics.areEqual(this.hybridComponentDTO, windowFollowCommitDTO.hybridComponentDTO);
    }

    public int hashCode() {
        String str = this.followSuccessMsg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0NY6 c0ny6 = this.hybridComponentDTO;
        return iHashCode + (c0ny6 != null ? c0ny6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowFollowCommitDTO(followSuccessMsg=");
        sb.append(this.followSuccessMsg);
        sb.append(", hybridComponentDTO=");
        sb.append(this.hybridComponentDTO);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFollowSuccessMsg() {
        return this.followSuccessMsg;
    }

    public final C0NY6 getHybridComponentDTO() {
        return this.hybridComponentDTO;
    }

    public WindowFollowCommitDTO() {
        this(null, null);
    }

    public WindowFollowCommitDTO(String str, C0NY6 c0ny6) {
        this.followSuccessMsg = str;
        this.hybridComponentDTO = c0ny6;
    }
}
