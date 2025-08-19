package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@ProtoMessage("webcast.data.AnchorTabLabel")
/* loaded from: classes51.dex */
public class AnchorTabLabel {
    public static int IMAGE_AND_TEXT_STYLE = 3;
    public static int IMAGE_STYLE = 1;
    public static int TEXT_STYLE = 2;

    @SerializedName("accessible_content")
    public String accessibleContent;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @IgnoreProtoFieldCheck
    @SerializedName("dsl_label")
    public LiveDSLModel dslLabel;

    @IgnoreProtoFieldCheck
    @SerializedName("icon")
    public ImageModel icon;

    @IgnoreProtoFieldCheck
    @SerializedName("key")
    public String key;

    @SerializedName("label")
    public ImageModel label;

    @IgnoreProtoFieldCheck
    @SerializedName("style")
    public int style;

    @SerializedName("track_params")
    public Map<String, String> trackParams;

    @IgnoreProtoFieldCheck
    @SerializedName("type")
    public int type;
}
