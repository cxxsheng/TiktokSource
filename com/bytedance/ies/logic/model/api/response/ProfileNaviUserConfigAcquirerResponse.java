package com.bytedance.ies.logic.model.api.response;

import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviUserConfigAcquirerResponse extends BaseResponse {

    @SerializedName("self_data")
    public final ProfileNaviUserConfigureModel a;

    @SerializedName("other_data_list")
    public final List<ProfileNaviUserConfigureModel> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviUserConfigAcquirerResponse)) {
            return false;
        }
        ProfileNaviUserConfigAcquirerResponse profileNaviUserConfigAcquirerResponse = (ProfileNaviUserConfigAcquirerResponse) obj;
        return Intrinsics.areEqual(this.a, profileNaviUserConfigAcquirerResponse.a) && Intrinsics.areEqual(this.b, profileNaviUserConfigAcquirerResponse.b);
    }

    public final int hashCode() {
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = this.a;
        int iHashCode = (profileNaviUserConfigureModel == null ? 0 : profileNaviUserConfigureModel.hashCode()) * 31;
        List<ProfileNaviUserConfigureModel> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviUserConfigAcquirerResponse(selfData=");
        sb.append(this.a);
        sb.append(", otherDataList=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ProfileNaviUserConfigureModel> LJJLIIIJLJLI() {
        return this.b;
    }

    public final ProfileNaviUserConfigureModel LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public ProfileNaviUserConfigAcquirerResponse() {
        this(null, null);
    }

    public ProfileNaviUserConfigAcquirerResponse(ProfileNaviUserConfigureModel profileNaviUserConfigureModel, List<ProfileNaviUserConfigureModel> list) {
        this.a = profileNaviUserConfigureModel;
        this.b = list;
    }
}
