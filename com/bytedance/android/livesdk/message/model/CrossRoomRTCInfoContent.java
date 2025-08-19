package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CrossRoomRTCInfoContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class CrossRoomRTCInfoContent extends FlexModelBase<ICrossRoomRTCInfoContent> implements ICrossRoomRTCInfoContent {

    @SerializedName("multi_channel_info")
    public MultiChannelInfo multiChannelInfo;

    @SerializedName("other_multi_channel_info")
    public MultiChannelInfo otherMultiChannelInfo;

    public CrossRoomRTCInfoContent() {
        super(ICrossRoomRTCInfoContent.class);
    }
}
