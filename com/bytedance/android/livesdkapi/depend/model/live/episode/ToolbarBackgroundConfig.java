package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public class ToolbarBackgroundConfig {

    @SerializedName("image")
    public IImageModel background;

    @SerializedName("color")
    public String color;

    @SerializedName("switch")
    public long needSwitch;
}
