package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PlaylistPicURLStruct implements Serializable {

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    public final PlaylistPicURLStruct copy(List<String> list, String str) {
        return new PlaylistPicURLStruct(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaylistPicURLStruct)) {
            return false;
        }
        PlaylistPicURLStruct playlistPicURLStruct = (PlaylistPicURLStruct) obj;
        return Intrinsics.areEqual(this.urlList, playlistPicURLStruct.urlList) && Intrinsics.areEqual(this.uri, playlistPicURLStruct.uri);
    }

    public int hashCode() {
        List<String> list = this.urlList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.uri;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaylistPicURLStruct(urlList=");
        sb.append(this.urlList);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public PlaylistPicURLStruct() {
        this(CollectionsKt__CollectionsKt.arrayListOf(""), null);
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public PlaylistPicURLStruct(List<String> list, String str) {
        this.urlList = list;
        this.uri = str;
    }
}
