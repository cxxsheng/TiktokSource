package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import X.C01HY;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes.dex */
public final class GroupSettingsWordsResponse extends BaseResponse {

    @SerializedName("words")
    public C01HY a;

    @SerializedName("admin_num")
    public Integer b;

    @SerializedName("can_show_at_profile")
    public Integer c;

    public final Integer LJJLIIIJLJLI() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupSettingsWordsResponse(words=");
        sb.append(this.a);
        sb.append(", adminCount=");
        sb.append(this.b);
        sb.append(", showInfoProfile=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
