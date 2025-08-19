package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.bd.im.model.group.tag.TagItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes22.dex */
public final class GroupTagSettingGetResponse extends BaseResponse {

    @SerializedName("items")
    public List<TagItem> a;

    @SerializedName("support_customized_item")
    public final Boolean b = Boolean.FALSE;

    public final Boolean LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<TagItem> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status_code:");
        sb.append(this.status_code);
        sb.append(", status_msg:");
        sb.append(this.status_msg);
        sb.append(", tagItems:");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }
}
