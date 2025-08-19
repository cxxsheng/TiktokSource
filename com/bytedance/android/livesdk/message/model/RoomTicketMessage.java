package com.bytedance.android.livesdk.message.model;

import X.C2496609jd;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IRoomTicketMessage;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomTicketMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomTicketMessage extends BaseLiveMessage implements IRoomTicketMessage, FlexModel.Delegated<IRoomTicketMessage> {

    @SerializedName("owner_id")
    public long _ownerId;

    @SerializedName("owner_open_id")
    public String _ownerOpenId;

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("bring_product_switch_status")
    public int bringProductStatus;

    @SerializedName("last_duration")
    public int cardDuration;

    @SerializedName("ticket_explanation_card_jump_url")
    public String cardUrl;
    public final transient FlexModelDelegate<IRoomTicketMessage> delegate = new FlexModelDelegate<>(IRoomTicketMessage.class, this);

    @SerializedName("product_list_tool_bar")
    public C2496609jd productList;

    @SerializedName("ticket_id")
    public long ticketId;

    @SerializedName("ticket_panel_jump_url")
    public String ticketPanelJumpUrl;

    @IgnoreProtoFieldCheck
    @SerializedName("ticket_panel_6_jump_url")
    public String ticketPanelJumpUrlV2;

    @IgnoreProtoFieldCheck
    @SerializedName("ticket_panel_9_jump_url")
    public String ticketPanelJumpUrlV3;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IRoomTicketMessage> getDelegate() {
        return this.delegate;
    }

    public String getOwnerIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this._ownerId), this._ownerOpenId);
    }

    public RoomTicketMessage() {
        this.type = MessageType.ROOM_TICKET_MESSAGE;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomTicketMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IRoomTicketMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomTicketMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IRoomTicketMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    public void setOwnerIdStr(String str) {
        this._ownerId = UserIdCompat.CC.toAwemeUserId(str);
        this._ownerOpenId = str;
    }
}
