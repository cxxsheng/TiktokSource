package com.bytedance.ies.logic.model.api.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ProfileNaviUserConfigUpdaterResponse extends BaseResponse {

    @SerializedName("avatar_id")
    public final String a;

    @SerializedName("version")
    public final int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviUserConfigUpdaterResponse)) {
            return false;
        }
        ProfileNaviUserConfigUpdaterResponse profileNaviUserConfigUpdaterResponse = (ProfileNaviUserConfigUpdaterResponse) obj;
        return Intrinsics.areEqual(this.a, profileNaviUserConfigUpdaterResponse.a) && this.b == profileNaviUserConfigUpdaterResponse.b;
    }

    public final int hashCode() {
        String str = this.a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.b;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviUserConfigUpdaterResponse(avatarId=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.a;
    }

    public final int getVersion() {
        return this.b;
    }

    public ProfileNaviUserConfigUpdaterResponse() {
        this("", 0);
    }

    public ProfileNaviUserConfigUpdaterResponse(String str, int i) {
        this.a = str;
        this.b = i;
    }
}
