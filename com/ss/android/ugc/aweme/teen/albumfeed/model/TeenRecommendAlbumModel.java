package com.ss.android.ugc.aweme.teen.albumfeed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenRecommendAlbumModel extends BaseResponse {

    @SerializedName("albums")
    public final List<TeenAlbumInfo> albums;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TeenRecommendAlbumModel copy(String str, List<TeenAlbumInfo> albums) {
        Intrinsics.checkNotNullParameter(albums, "albums");
        return new TeenRecommendAlbumModel(str, albums);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenRecommendAlbumModel)) {
            return false;
        }
        TeenRecommendAlbumModel teenRecommendAlbumModel = (TeenRecommendAlbumModel) obj;
        return Intrinsics.areEqual(this.title, teenRecommendAlbumModel.title) && Intrinsics.areEqual(this.albums, teenRecommendAlbumModel.albums);
    }

    public int hashCode() {
        String str = this.title;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.albums.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenRecommendAlbumModel(title=");
        sb.append(this.title);
        sb.append(", albums=");
        sb.append(this.albums);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TeenAlbumInfo> getAlbums() {
        return this.albums;
    }

    public final String getTitle() {
        return this.title;
    }

    public TeenRecommendAlbumModel() {
        this("", new ArrayList());
    }

    public TeenRecommendAlbumModel(String str, List<TeenAlbumInfo> albums) {
        Intrinsics.checkNotNullParameter(albums, "albums");
        this.title = str;
        this.albums = albums;
    }
}
