package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public class VSPremiereToast {

    @SerializedName("icon")
    public IImageModel icon;

    @SerializedName("left_top_toast")
    public String leftTopText;

    @SerializedName("player_toast")
    public String playerToastText;

    @SerializedName("player_top_toast")
    public String playerTopText;
}
