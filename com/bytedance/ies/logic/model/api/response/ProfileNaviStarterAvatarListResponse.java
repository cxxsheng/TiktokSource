package com.bytedance.ies.logic.model.api.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ProfileNaviStarterAvatarListResponse extends BaseResponse {

    @SerializedName("initial_navis")
    public final List<Object> a;

    @SerializedName("can_auto_create")
    public final Boolean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviStarterAvatarListResponse)) {
            return false;
        }
        ProfileNaviStarterAvatarListResponse profileNaviStarterAvatarListResponse = (ProfileNaviStarterAvatarListResponse) obj;
        return Intrinsics.areEqual(this.a, profileNaviStarterAvatarListResponse.a) && Intrinsics.areEqual(this.b, profileNaviStarterAvatarListResponse.b);
    }

    public final int hashCode() {
        List<Object> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviStarterAvatarListResponse(starterAvatarList=");
        sb.append(this.a);
        sb.append(", canAutoCreate=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ProfileNaviStarterAvatarListResponse() {
        this(null, Boolean.FALSE);
    }

    public ProfileNaviStarterAvatarListResponse(List<Object> list, Boolean bool) {
        this.a = list;
        this.b = bool;
    }
}
