package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes51.dex */
public class ActivityRoomSkinInfo {

    @SerializedName("horizontal_screen")
    public Map<Integer, IImageModel> horizontalImages;

    @SerializedName("vertical_screen")
    public Map<Integer, IImageModel> verticalImages;
}
