package com.ss.android.ugc.aweme.commerce.sdk.verify.dto;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class UserProfileDTO implements Serializable {

    @SerializedName("realname_verify_status")
    public final int verifyStatus;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.verifyStatus)};
    }

    public final UserProfileDTO copy(int i) {
        return new UserProfileDTO(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserProfileDTO) {
            return CheckNpe.checkEqual(((UserProfileDTO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UserProfileDTO:%s", LIZ());
    }

    public final int getVerifyStatus() {
        return this.verifyStatus;
    }

    public UserProfileDTO(int i) {
        this.verifyStatus = i;
    }
}
