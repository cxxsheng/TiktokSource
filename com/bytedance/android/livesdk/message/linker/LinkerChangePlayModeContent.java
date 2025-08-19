package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkerChangePlayModeContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerChangePlayModeContent extends FlexModelBase<ILinkerChangePlayModeContent> implements ILinkerChangePlayModeContent {

    @SerializedName("change_play_mode_data")
    public ChangePlayModeData changePlayModeData;

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerChangePlayModeContent
    public IChangePlayModeData getChangePlayModeData() {
        return this.changePlayModeData;
    }

    public LinkerChangePlayModeContent() {
        super(ILinkerChangePlayModeContent.class);
    }
}
