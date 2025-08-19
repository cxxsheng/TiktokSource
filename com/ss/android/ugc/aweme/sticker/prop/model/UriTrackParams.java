package com.ss.android.ugc.aweme.sticker.prop.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class UriTrackParams implements Serializable {

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("prop_id")
    public final String propId;

    @SerializedName("search_id")
    public final String searchId;

    @SerializedName("search_keyword")
    public final String searchKeyword;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getPropId() {
        return this.propId;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }
}
