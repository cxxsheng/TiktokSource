package com.ss.android.ugc.aweme.commercialize.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchAdImgPreloadConfig implements Serializable {

    @SerializedName("search_ad_img_preload_enable")
    public boolean searchAdImgPreloadEnable;

    @SerializedName("search_ad_img_preload_photo_count")
    public int searchAdImgPreloadPhotoCount;

    public final boolean getSearchAdImgPreloadEnable() {
        return this.searchAdImgPreloadEnable;
    }

    public final int getSearchAdImgPreloadPhotoCount() {
        return this.searchAdImgPreloadPhotoCount;
    }

    public final void setSearchAdImgPreloadEnable(boolean z) {
        this.searchAdImgPreloadEnable = z;
    }

    public final void setSearchAdImgPreloadPhotoCount(int i) {
        this.searchAdImgPreloadPhotoCount = i;
    }
}
