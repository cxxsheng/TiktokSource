package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class XiguaAwemeResponse extends CreateBaseAwemeResponse implements Serializable {

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("msg")
    public String msg;

    @SerializedName("post_result")
    public PostResult postResult;

    @SerializedName("title_reason")
    public TitleReason titleReason;

    @SerializedName("xigua_item_id")
    public String xiguaItemId;

    public final XiguaAwemeResponse copy(Aweme aweme, String msg, String xiguaItemId, TitleReason titleReason, PostResult postResult) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(xiguaItemId, "xiguaItemId");
        return new XiguaAwemeResponse(aweme, msg, xiguaItemId, titleReason, postResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiguaAwemeResponse)) {
            return false;
        }
        XiguaAwemeResponse xiguaAwemeResponse = (XiguaAwemeResponse) obj;
        return Intrinsics.areEqual(this.aweme, xiguaAwemeResponse.aweme) && Intrinsics.areEqual(this.msg, xiguaAwemeResponse.msg) && Intrinsics.areEqual(this.xiguaItemId, xiguaAwemeResponse.xiguaItemId) && Intrinsics.areEqual(this.titleReason, xiguaAwemeResponse.titleReason) && Intrinsics.areEqual(this.postResult, xiguaAwemeResponse.postResult);
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.msg.hashCode()) * 31) + this.xiguaItemId.hashCode()) * 31;
        TitleReason titleReason = this.titleReason;
        int iHashCode2 = (iHashCode + (titleReason == null ? 0 : titleReason.hashCode())) * 31;
        PostResult postResult = this.postResult;
        return iHashCode2 + (postResult != null ? postResult.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XiguaAwemeResponse(aweme=");
        sb.append(this.aweme);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", xiguaItemId=");
        sb.append(this.xiguaItemId);
        sb.append(", titleReason=");
        sb.append(this.titleReason);
        sb.append(", postResult=");
        sb.append(this.postResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final PostResult getPostResult() {
        return this.postResult;
    }

    public final TitleReason getTitleReason() {
        return this.titleReason;
    }

    public final String getXiguaItemId() {
        return this.xiguaItemId;
    }

    public XiguaAwemeResponse() {
        this(null, "", "", null, null);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setPostResult(PostResult postResult) {
        this.postResult = postResult;
    }

    public final void setTitleReason(TitleReason titleReason) {
        this.titleReason = titleReason;
    }

    public final void setMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.msg = str;
    }

    public final void setXiguaItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.xiguaItemId = str;
    }

    public XiguaAwemeResponse(Aweme aweme, String msg, String xiguaItemId, TitleReason titleReason, PostResult postResult) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(xiguaItemId, "xiguaItemId");
        this.aweme = aweme;
        this.msg = msg;
        this.xiguaItemId = xiguaItemId;
        this.titleReason = titleReason;
        this.postResult = postResult;
    }
}
