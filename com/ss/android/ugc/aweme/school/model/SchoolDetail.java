package com.ss.android.ugc.aweme.school.model;

import X.C1016000cR9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.school.report.annotation.RequestType;
import java.util.List;

@RequestType(ProfileManager.VERSION)
/* loaded from: classes17.dex */
public final class SchoolDetail extends BaseResponse {

    @SerializedName("school")
    public C1016000cR9 a;

    @SerializedName("activity_card_list")
    public List<Object> b;

    public final C1016000cR9 LJJLIIIJLJLI() {
        return this.a;
    }
}
