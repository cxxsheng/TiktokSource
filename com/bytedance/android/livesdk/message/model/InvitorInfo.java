package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkMicMethod.InvitorInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class InvitorInfo extends FlexModelBase<IInvitorInfo> implements IInvitorInfo {

    @SerializedName("invitor_avatar")
    public ImageModel invitorAvatar;

    @SerializedName("invitor_nick_name")
    public String invitorNickName;

    @Override // com.bytedance.android.livesdk.message.model.IInvitorInfo
    public IImageModel getInvitorAvatar() {
        return this.invitorAvatar;
    }

    @Override // com.bytedance.android.livesdk.message.model.IInvitorInfo
    public String getInvitorNickName() {
        return this.invitorNickName;
    }

    public InvitorInfo() {
        super(IInvitorInfo.class);
    }
}
