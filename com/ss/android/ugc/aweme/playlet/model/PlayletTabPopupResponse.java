package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class PlayletTabPopupResponse extends BaseResponse implements Serializable {

    @SerializedName("popup_info")
    public SeriesPopupStruct popupInfo;

    public final SeriesPopupStruct getPopupInfo() {
        return this.popupInfo;
    }

    public final void setPopupInfo(SeriesPopupStruct seriesPopupStruct) {
        this.popupInfo = seriesPopupStruct;
    }
}
