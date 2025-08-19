package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MediaPageStruct {

    @SerializedName("cursor")
    public Integer cursor;

    @SerializedName("has_more")
    public Integer hasMore;

    @SerializedName("media_list")
    public List<FoldMediaStruct> mediaList;

    public final MediaPageStruct copy(List<FoldMediaStruct> list, Integer num, Integer num2) {
        return new MediaPageStruct(list, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPageStruct)) {
            return false;
        }
        MediaPageStruct mediaPageStruct = (MediaPageStruct) obj;
        return Intrinsics.areEqual(this.mediaList, mediaPageStruct.mediaList) && Intrinsics.areEqual(this.cursor, mediaPageStruct.cursor) && Intrinsics.areEqual(this.hasMore, mediaPageStruct.hasMore);
    }

    public int hashCode() {
        List<FoldMediaStruct> list = this.mediaList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.cursor;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.hasMore;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaPageStruct(mediaList=");
        sb.append(this.mediaList);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final List<FoldMediaStruct> getMediaList() {
        return this.mediaList;
    }

    public MediaPageStruct() {
        this(null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean hasMore() {
        /*
            r3 = this;
            java.lang.Integer r2 = r3.hasMore
            if (r2 == 0) goto Lc
            int r0 = r2.intValue()
            r1 = 1
            if (r0 != r1) goto Lc
        Lb:
            return r1
        Lc:
            r1 = 0
            if (r2 == 0) goto Lb
            r2.intValue()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.model.MediaPageStruct.hasMore():boolean");
    }

    public final void setCursor(Integer num) {
        this.cursor = num;
    }

    public final void setHasMore(Integer num) {
        this.hasMore = num;
    }

    public final void setMediaList(List<FoldMediaStruct> list) {
        this.mediaList = list;
    }

    public MediaPageStruct(List<FoldMediaStruct> list, Integer num, Integer num2) {
        this.mediaList = list;
        this.cursor = num;
        this.hasMore = num2;
    }
}
