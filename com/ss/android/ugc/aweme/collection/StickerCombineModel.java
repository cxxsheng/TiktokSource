package com.ss.android.ugc.aweme.collection;

import X.C1341780kub;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;

/* loaded from: classes.dex */
public final class StickerCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public C1341780kub stickerList;

    public final C1341780kub getStickerList() {
        return this.stickerList;
    }

    public final void setStickerList(C1341780kub c1341780kub) {
        this.stickerList = c1341780kub;
    }

    public StickerCombineModel(C1341780kub c1341780kub) {
        this.stickerList = c1341780kub;
    }
}
