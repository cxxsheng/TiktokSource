package com.ss.android.ugc.aweme.visionsearch.model.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class Data implements Serializable {

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("message")
    public String message;

    @SerializedName("offset")
    public Integer offset;

    @SerializedName("prompts")
    public String prompts;

    @SerializedName("room_items")
    public List<Room> searchData;

    public final Data copy(Integer num, Boolean bool, List<Room> list, String message, String prompts) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        return new Data(num, bool, list, message, prompts);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return Intrinsics.areEqual(this.offset, data.offset) && Intrinsics.areEqual(this.hasMore, data.hasMore) && Intrinsics.areEqual(this.searchData, data.searchData) && Intrinsics.areEqual(this.message, data.message) && Intrinsics.areEqual(this.prompts, data.prompts);
    }

    public int hashCode() {
        Integer num = this.offset;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.hasMore;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Room> list = this.searchData;
        return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.message.hashCode()) * 31) + this.prompts.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(offset=");
        sb.append(this.offset);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", searchData=");
        sb.append(this.searchData);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", prompts=");
        sb.append(this.prompts);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final String getPrompts() {
        return this.prompts;
    }

    public final List<Room> getSearchData() {
        return this.searchData;
    }

    public Data() {
        this(null, null, null, "", "");
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setOffset(Integer num) {
        this.offset = num;
    }

    public final void setSearchData(List<Room> list) {
        this.searchData = list;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setPrompts(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prompts = str;
    }

    public Data(Integer num, Boolean bool, List<Room> list, String message, String prompts) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        this.offset = num;
        this.hasMore = bool;
        this.searchData = list;
        this.message = message;
        this.prompts = prompts;
    }
}
