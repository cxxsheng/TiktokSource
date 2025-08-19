package com.ss.android.ugc.aweme.im.business.group.fansgroup.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes.dex */
public final class FansGroupUrgeListResponse extends BaseResponse {

    @SerializedName("index")
    public final int a;

    @SerializedName("next_cursor")
    public final long c;

    @SerializedName("total")
    public final int d;

    @SerializedName("urge_list")
    public List<Object> i;

    @SerializedName("has_more")
    public final boolean b = true;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String e = "";

    @SerializedName("sub_title")
    public final String f = "";

    @SerializedName("template_text")
    public final String g = "";

    @SerializedName("index_text")
    public final String h = "";

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(" title is ");
        sb.append(this.e);
        sb.append(" subTitle is ");
        sb.append(this.f);
        return StringBuilderCache.release(sb);
    }
}
