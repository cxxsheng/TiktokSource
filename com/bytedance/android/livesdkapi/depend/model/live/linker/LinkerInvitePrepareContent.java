package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkPrepareApplyContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerInvitePrepareContent extends FlexModelBase<ILinkerInvitePrepareContent> implements ILinkerInvitePrepareContent {

    @SerializedName("count")
    public long count;

    @SerializedName("from_open_id")
    public String fromOpenId;

    @SerializedName("from_room_id")
    public long fromRoomId;

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("sec_from_user_id")
    public String secFromUserId;

    @SerializedName("vendor")
    public long vendor;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent
    public long getCount() {
        return this.count;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent
    public String getFromOpenId() {
        return this.fromOpenId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent
    public long getFromRoomId() {
        return this.fromRoomId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent
    public long getFromUserId() {
        return this.fromUserId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent
    public String getSecFromUserId() {
        return this.secFromUserId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent
    public long getVendor() {
        return this.vendor;
    }

    public LinkerInvitePrepareContent() {
        super(ILinkerInvitePrepareContent.class);
    }
}
