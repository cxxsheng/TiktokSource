package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class VSConfigDrawer {

    @SerializedName("drawer")
    public MatchDrawer drawer;

    @SerializedName("drawer_background")
    public IImageModel drawerBackground;

    @SerializedName("drawer_label")
    public IImageModel drawerLabel;
}
