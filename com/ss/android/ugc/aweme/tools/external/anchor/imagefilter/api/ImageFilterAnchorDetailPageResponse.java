package com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterAnchorDetailPageModel;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class ImageFilterAnchorDetailPageResponse extends BaseResponse implements Serializable {

    @SerializedName("filter")
    public ImageFilterAnchorDetailPageModel filterInfo;

    public final ImageFilterAnchorDetailPageModel getFilterInfo() {
        return this.filterInfo;
    }

    public final void setFilterInfo(ImageFilterAnchorDetailPageModel imageFilterAnchorDetailPageModel) {
        this.filterInfo = imageFilterAnchorDetailPageModel;
    }
}
