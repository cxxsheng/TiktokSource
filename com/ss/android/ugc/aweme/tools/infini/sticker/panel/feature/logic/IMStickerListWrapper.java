package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.IMStickerList;
import java.util.List;

/* loaded from: classes13.dex */
public final class IMStickerListWrapper {
    public String panelId;

    @SerializedName("im_sticker_list")
    public List<IMStickerList> stickerList;

    public final String getPanelId() {
        return this.panelId;
    }

    public final List<IMStickerList> getStickerList() {
        return this.stickerList;
    }

    public final void setPanelId(String str) {
        this.panelId = str;
    }

    public final void setStickerList(List<IMStickerList> list) {
        this.stickerList = list;
    }
}
