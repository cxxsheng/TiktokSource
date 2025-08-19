package com.ss.android.ugc.aweme.teen.discovery.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* loaded from: classes22.dex */
public final class AlbumProfileResponse {

    @SerializedName("albums")
    public final ArrayList<TeenAlbumInfo> albums = new ArrayList<>();

    @SerializedName("brief")
    public final String brief;

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("next_page_token")
    public final String nextPageToken;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final ArrayList<TeenAlbumInfo> getAlbums() {
        return this.albums;
    }

    public final String getBrief() {
        return this.brief;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getTitle() {
        return this.title;
    }
}
