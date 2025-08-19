package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class BasicInfo implements Serializable {

    @SerializedName("ecom_search_all_pass_through")
    public String ecomSearchAllPassThrough;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("format")
    public String format;

    @SerializedName("has_sidebar")
    public boolean hasSidebar;

    @SerializedName("image_query_uri")
    public String imageQueryUri;

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("query_correct_type")
    public int queryCorrectType = 1;

    @SerializedName("result_from")
    public int resultFrom;

    public final String getEcomSearchAllPassThrough() {
        return this.ecomSearchAllPassThrough;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getFormat() {
        return this.format;
    }

    public final boolean getHasSidebar() {
        return this.hasSidebar;
    }

    public final String getImageQueryUri() {
        return this.imageQueryUri;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final int getQueryCorrectType() {
        return this.queryCorrectType;
    }

    public final int getResultFrom() {
        return this.resultFrom;
    }

    public final void setEcomSearchAllPassThrough(String str) {
        this.ecomSearchAllPassThrough = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setFormat(String str) {
        this.format = str;
    }

    public final void setHasSidebar(boolean z) {
        this.hasSidebar = z;
    }

    public final void setImageQueryUri(String str) {
        this.imageQueryUri = str;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setQueryCorrectType(int i) {
        this.queryCorrectType = i;
    }

    public final void setResultFrom(int i) {
        this.resultFrom = i;
    }
}
