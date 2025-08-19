package com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UserRedDotResponse extends BaseResponse {

    @SerializedName("guardian")
    public final Boolean guardian;

    @SerializedName("guardian_text")
    public final String guardian_text;

    public final UserRedDotResponse copy(Boolean bool, String str) {
        return new UserRedDotResponse(bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserRedDotResponse)) {
            return false;
        }
        UserRedDotResponse userRedDotResponse = (UserRedDotResponse) obj;
        return Intrinsics.areEqual(this.guardian, userRedDotResponse.guardian) && Intrinsics.areEqual(this.guardian_text, userRedDotResponse.guardian_text);
    }

    public int hashCode() {
        Boolean bool = this.guardian;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.guardian_text;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserRedDotResponse(guardian=");
        sb.append(this.guardian);
        sb.append(", guardian_text=");
        sb.append(this.guardian_text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getGuardian() {
        return this.guardian;
    }

    public final String getGuardian_text() {
        return this.guardian_text;
    }

    public UserRedDotResponse() {
        this(Boolean.FALSE, null);
    }

    public UserRedDotResponse(Boolean bool, String str) {
        this.guardian = bool;
        this.guardian_text = str;
    }
}
