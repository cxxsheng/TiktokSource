package com.ss.android.ugc.aweme.pad_impl.channel.common.data.response;

import X.C19244910Aq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ChannelPageResponse extends BaseResponse {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("offset")
    public final int offset;

    @SerializedName("page_key")
    public final String pageKey;

    @SerializedName("request_type")
    public final int requestType;

    @SerializedName("section_list")
    public ArrayList<C19244910Aq> sectionList;

    public final ChannelPageResponse copy(String str, int i, ArrayList<C19244910Aq> arrayList, int i2, boolean z) {
        return new ChannelPageResponse(str, i, arrayList, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelPageResponse)) {
            return false;
        }
        ChannelPageResponse channelPageResponse = (ChannelPageResponse) obj;
        return Intrinsics.areEqual(this.pageKey, channelPageResponse.pageKey) && this.requestType == channelPageResponse.requestType && Intrinsics.areEqual(this.sectionList, channelPageResponse.sectionList) && this.offset == channelPageResponse.offset && this.hasMore == channelPageResponse.hasMore;
    }

    public int hashCode() {
        String str = this.pageKey;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.requestType) * 31;
        ArrayList<C19244910Aq> arrayList = this.sectionList;
        return ((((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31) + this.offset) * 31) + (this.hasMore ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelPageResponse(pageKey=");
        sb.append(this.pageKey);
        sb.append(", requestType=");
        sb.append(this.requestType);
        sb.append(", sectionList=");
        sb.append(this.sectionList);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final String getPageKey() {
        return this.pageKey;
    }

    public final int getRequestType() {
        return this.requestType;
    }

    public final ArrayList<C19244910Aq> getSectionList() {
        return this.sectionList;
    }

    public ChannelPageResponse() {
        this(null, 0, null, 0, false);
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setSectionList(ArrayList<C19244910Aq> arrayList) {
        this.sectionList = arrayList;
    }

    public ChannelPageResponse(String str, int i, ArrayList<C19244910Aq> arrayList, int i2, boolean z) {
        this.pageKey = str;
        this.requestType = i;
        this.sectionList = arrayList;
        this.offset = i2;
        this.hasMore = z;
    }
}
