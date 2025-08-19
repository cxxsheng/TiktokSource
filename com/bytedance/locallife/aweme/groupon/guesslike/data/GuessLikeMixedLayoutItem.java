package com.bytedance.locallife.aweme.groupon.guesslike.data;

import X.C835590WjS;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.NearbyVideoAttribute;

/* loaded from: classes14.dex */
public final class GuessLikeMixedLayoutItem {

    @SerializedName("img_info")
    public C835590WjS imgInfo;

    @SerializedName("left_margin")
    public int leftMargin;

    @SerializedName("text_info")
    public NearbyVideoAttribute.GrouponTextStruct textInfo;

    @SerializedName("type")
    public int type = 1;

    public final C835590WjS getImgInfo() {
        return this.imgInfo;
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    public final NearbyVideoAttribute.GrouponTextStruct getTextInfo() {
        return this.textInfo;
    }

    public final int getType() {
        return this.type;
    }

    public final void setImgInfo(C835590WjS c835590WjS) {
        this.imgInfo = c835590WjS;
    }

    public final void setLeftMargin(int i) {
        this.leftMargin = i;
    }

    public final void setTextInfo(NearbyVideoAttribute.GrouponTextStruct grouponTextStruct) {
        this.textInfo = grouponTextStruct;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
