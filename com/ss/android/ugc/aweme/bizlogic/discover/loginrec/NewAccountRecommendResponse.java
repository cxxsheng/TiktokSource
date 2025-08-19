package com.ss.android.ugc.aweme.bizlogic.discover.loginrec;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class NewAccountRecommendResponse extends BaseResponse {

    @SerializedName("user_list")
    public List<User> a = new ArrayList();

    public final List<User> getUserList() {
        return this.a;
    }
}
