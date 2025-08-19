package com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes13.dex */
public final class SearchHotSpotDiscussCommentCheckModel extends BaseResponse implements Serializable {

    @SerializedName("is_pass")
    public Boolean isPass = Boolean.FALSE;

    public final Boolean isPass() {
        return this.isPass;
    }

    public final void setPass(Boolean bool) {
        this.isPass = bool;
    }
}
