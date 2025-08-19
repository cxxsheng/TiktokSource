package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.BorderInfo")
/* loaded from: classes51.dex */
public class RoomBorderInfo {

    @SerializedName("border_type")
    public long borderType;

    @SerializedName("duration")
    public long duration;

    @SerializedName("static_border")
    public StaticBorderInfo staticBorderInfo = new StaticBorderInfo();

    @SerializedName("dynamic_border")
    public DynamicBorderInfo dynamicBorderInfo = new DynamicBorderInfo();

    @ProtoMessage("webcast.data.DynamicBorderInfo")
    public static class DynamicBorderInfo {

        @SerializedName("id")
        public long assetId;
    }

    @ProtoMessage("webcast.data.StaticBorderInfo")
    public static class StaticBorderInfo {

        @SerializedName("bottom")
        public ImageModel bottom;

        @SerializedName("left")
        public ImageModel left;

        @SerializedName("right")
        public ImageModel right;

        @SerializedName("top")
        public ImageModel top;
    }
}
