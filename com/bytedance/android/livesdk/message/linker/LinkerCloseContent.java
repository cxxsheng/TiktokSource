package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkerCloseContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkerCloseContent extends FlexModelBase<ILinkerCloseContent> implements ILinkerCloseContent {

    @SerializedName("source")
    public int source;

    public LinkerCloseContent() {
        super(ILinkerCloseContent.class);
    }
}
