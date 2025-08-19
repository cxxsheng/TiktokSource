package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes15.dex */
public final class KYAladdinSearchInfo {

    @SerializedName("aweme_struct")
    public Aweme awemeStruct;

    @SerializedName("ky_aladdin_album_info")
    public final KYAladdinAlbumInfo kyAladdinAlbumInfo;

    @SerializedName("source_type")
    public String sourceType = "";

    @SerializedName("tip")
    public String tip = "";

    @SerializedName("ky_item_id")
    public String kyItemID = "";

    public final Aweme LIZ() {
        return this.awemeStruct;
    }

    public final KYAladdinAlbumInfo LIZIZ() {
        return this.kyAladdinAlbumInfo;
    }

    public final String LIZJ() {
        return this.kyItemID;
    }

    public final String LIZLLL() {
        return this.sourceType;
    }

    public final String LJ() {
        return this.tip;
    }
}
