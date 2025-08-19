package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.sharecomment;

import X.C572080MPb;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes6.dex */
public final class HotspotCommentResponseWrapper extends BaseResponse {

    @SerializedName("hotspot_comment_resp")
    public final C572080MPb a;

    public final C572080MPb LJJLIIIJLJLI() {
        return this.a;
    }

    public HotspotCommentResponseWrapper() {
        this(null);
    }

    public HotspotCommentResponseWrapper(C572080MPb c572080MPb) {
        this.a = c572080MPb;
    }
}
