package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AddMediaListResponse extends BaseResponse implements Serializable {

    @SerializedName("media_list")
    public final List<MediaInfo> mediaList;

    public final AddMediaListResponse copy(List<MediaInfo> list) {
        return new AddMediaListResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AddMediaListResponse) && Intrinsics.areEqual(this.mediaList, ((AddMediaListResponse) obj).mediaList);
    }

    public int hashCode() {
        List<MediaInfo> list = this.mediaList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddMediaListResponse(mediaList=");
        sb.append(this.mediaList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MediaInfo> getMediaList() {
        return this.mediaList;
    }

    public AddMediaListResponse() {
        this(null);
    }

    public AddMediaListResponse(List<MediaInfo> list) {
        this.mediaList = list;
    }
}
