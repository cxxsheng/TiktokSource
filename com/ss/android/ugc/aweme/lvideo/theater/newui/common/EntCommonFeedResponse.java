package com.ss.android.ugc.aweme.lvideo.theater.newui.common;

import X.InterfaceC409980Fvd;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EntCommonFeedResponse implements InterfaceC409980Fvd {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("aweme_list")
    public List<Aweme> list;

    @SerializedName("next_offset")
    public int offset;

    @Override // X.InterfaceC409980Fvd
    public String getExtra() {
        return "";
    }

    public String getRequestParams() {
        return "";
    }

    public void setExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    public void setRequestParams(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // X.InterfaceC409980Fvd
    public boolean getHasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC409980Fvd
    public List<Aweme> getList() {
        return this.list;
    }

    @Override // X.InterfaceC409980Fvd
    public int getOffset() {
        return this.offset;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setList(List<Aweme> list) {
        this.list = list;
    }

    public void setOffset(int i) {
        this.offset = i;
    }
}
