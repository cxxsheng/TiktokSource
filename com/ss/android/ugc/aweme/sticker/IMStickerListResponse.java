package com.ss.android.ugc.aweme.sticker;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import java.util.List;

/* loaded from: classes24.dex */
public final class IMStickerListResponse extends BaseNetResponse {

    @SerializedName("im_sticker_list")
    public List<IMStickerList> data;

    public final List<IMStickerList> getData() {
        return this.data;
    }

    public final void setData(List<IMStickerList> list) {
        this.data = list;
    }
}
