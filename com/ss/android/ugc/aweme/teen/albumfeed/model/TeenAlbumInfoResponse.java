package com.ss.android.ugc.aweme.teen.albumfeed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenAlbumInfoResponse extends BaseResponse {

    @SerializedName("album_list")
    public final List<TeenAlbumInfo> albumInfoList;

    public final TeenAlbumInfoResponse copy(List<TeenAlbumInfo> list) {
        return new TeenAlbumInfoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TeenAlbumInfoResponse) && Intrinsics.areEqual(this.albumInfoList, ((TeenAlbumInfoResponse) obj).albumInfoList);
    }

    public int hashCode() {
        List<TeenAlbumInfo> list = this.albumInfoList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenAlbumInfoResponse(albumInfoList=");
        sb.append(this.albumInfoList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TeenAlbumInfo> getAlbumInfoList() {
        return this.albumInfoList;
    }

    public TeenAlbumInfoResponse() {
        this(null);
    }

    public TeenAlbumInfoResponse(List<TeenAlbumInfo> list) {
        this.albumInfoList = list;
    }
}
