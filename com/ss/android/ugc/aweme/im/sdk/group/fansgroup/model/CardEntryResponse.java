package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes29.dex */
public final class CardEntryResponse extends BaseResponse {

    @SerializedName("type")
    public int a;

    @SerializedName("card_id")
    public String b;

    @SerializedName("goto_url")
    public String c;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String d;

    @SerializedName("sub_title")
    public String e;

    @SerializedName("icon_dark")
    public UrlModel f;

    @SerializedName("icon_light")
    public UrlModel g;

    @SerializedName("group_count")
    public Integer h = 0;

    public final Integer LJJLIIIJLJLI() {
        return this.h;
    }

    public final UrlModel LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final UrlModel LJJLIIJ() {
        return this.g;
    }

    public final String getSubtitle() {
        return this.e;
    }

    public final String getTitle() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(" the groupCount ");
        sb.append(this.h);
        return StringBuilderCache.release(sb);
    }
}
