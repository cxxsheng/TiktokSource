package com.ss.android.ugc.aweme.notmaintenance.diamond;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondCellIconStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes17.dex */
public class NearbyDiamondCell {

    @SerializedName("background")
    public String background;

    @SerializedName("background_img")
    public List<NearbyDiamondCellIconStruct> backgroundImg;

    @SerializedName("desc")
    public String desc;

    @SerializedName("event_name")
    public String eventName;

    @SerializedName("icons")
    public List<NearbyDiamondCellIconStruct> icons;

    @SerializedName("id")
    public int id;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;
}
