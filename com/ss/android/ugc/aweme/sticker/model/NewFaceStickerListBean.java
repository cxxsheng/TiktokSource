package com.ss.android.ugc.aweme.sticker.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public class NewFaceStickerListBean implements Serializable {

    @SerializedName("shoot_type")
    public int mStickerShootType;

    @SerializedName("sticker_infos")
    public List<NewFaceStickerBean> mStickers;
}
