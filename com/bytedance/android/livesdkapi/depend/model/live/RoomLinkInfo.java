package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkMic")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class RoomLinkInfo extends FlexModelBase<IRoomLinkInfoBase> implements IRoomLinkInfoBase {

    @SerializedName("battle_settings")
    public LinkMicBattleSetting battleSetting;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("rival_anchor_id")
    public long guestId;

    @SerializedName("linkmic_anchor_count")
    public long linkmicAnchorCount;

    @SerializedName("rival_anchor_open_id")
    public String rivalAnchorOpenId;

    public RoomLinkInfo() {
        super(IRoomLinkInfoBase.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomLinkInfo{channelId=");
        sb.append(this.channelId);
        sb.append(", battleSetting=");
        sb.append(this.battleSetting);
        sb.append(", guestId=");
        sb.append(UserIdCompat.CC.userId(Long.valueOf(this.guestId), this.rivalAnchorOpenId));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
