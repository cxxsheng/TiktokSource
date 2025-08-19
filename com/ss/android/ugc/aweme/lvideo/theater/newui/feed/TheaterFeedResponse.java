package com.ss.android.ugc.aweme.lvideo.theater.newui.feed;

import X.InterfaceC409980Fvd;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TheaterFeedResponse implements InterfaceC409980Fvd {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("aweme_list")
    public List<Aweme> list;

    @SerializedName("offset")
    public int offset;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra = "";

    @SerializedName("request_params")
    public String requestParams = "";

    @Override // X.InterfaceC409980Fvd
    public String getExtra() {
        return this.extra;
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

    public String getRequestParams() {
        return this.requestParams;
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

    public void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public void setRequestParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestParams = str;
    }
}
