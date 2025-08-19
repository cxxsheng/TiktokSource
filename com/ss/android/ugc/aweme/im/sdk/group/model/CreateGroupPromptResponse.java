package com.ss.android.ugc.aweme.im.sdk.group.model;

import X.C1833130xh6;
import X.C2562809uJ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes54.dex */
public final class CreateGroupPromptResponse extends BaseResponse {

    @SerializedName("has_create_new_group")
    public final Boolean a;

    @SerializedName("total_count")
    public final Long b;

    @SerializedName("user_info_list")
    public final List<Object> c;

    @SerializedName("group_create_info")
    public C1833130xh6 d;

    @SerializedName("last_prompt_info")
    public final C2562809uJ e;

    @SerializedName("next_cursor")
    public final Long f;

    @SerializedName("has_more")
    public final Boolean g;

    @SerializedName("scene_type")
    public final Integer h;
}
