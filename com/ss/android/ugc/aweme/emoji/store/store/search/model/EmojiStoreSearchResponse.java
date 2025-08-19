package com.ss.android.ugc.aweme.emoji.store.store.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class EmojiStoreSearchResponse implements Serializable {

    @SerializedName("resource_search_resp")
    public ResourceSearchResponse resourceSearchRsp;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("sticker_search_resp")
    public StickerSearchResponse stickerSearchRsp;

    public final ResourceSearchResponse getResourceSearchRsp() {
        return this.resourceSearchRsp;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final StickerSearchResponse getStickerSearchRsp() {
        return this.stickerSearchRsp;
    }

    public final void setResourceSearchRsp(ResourceSearchResponse resourceSearchResponse) {
        this.resourceSearchRsp = resourceSearchResponse;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setStickerSearchRsp(StickerSearchResponse stickerSearchResponse) {
        this.stickerSearchRsp = stickerSearchResponse;
    }
}
