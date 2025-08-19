package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.LinkerInviteContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerInviteContent extends FlexModelBase<ILinkerInviteContentBridge> implements ILinkerInviteContentBridge {

    @SerializedName("from_room_id")
    public long fromRoomId;

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("from_open_id")
    public String fromUserOpenId;

    @SerializedName("invite_source")
    public int mInviteSource;

    @SerializedName("invitee_followed_users")
    public List<AnchorLinkUser> mInviteeFollowUsers;

    @SerializedName("inviter_users")
    public List<AnchorLinkUser> mInviterUsers;

    @SerializedName("inviter_with_audience")
    public boolean mInviterWithAudience;

    @SerializedName("rtc_join_channel")
    public boolean rtcJoinChannel;

    @SerializedName("rtc_push_stream")
    public boolean rtcPushStream;

    @SerializedName("sec_from_user_id")
    public String secFromUserId;

    @SerializedName("support_multi_pk_team_mode")
    public boolean supportMultiPkTeamMode;

    @SerializedName("to_linkmic_id_str")
    public String toLinkmicIdStr;

    @SerializedName("to_open_id")
    public String toOpenId;

    @SerializedName("to_rtc_ext_info")
    public String toRtcExtInfo;

    @SerializedName("to_user_id")
    public long toUserId;

    @SerializedName("vendor")
    public int vendor;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public int getInviteSource() {
        return this.mInviteSource;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public boolean getInviterWithAudience() {
        return this.mInviterWithAudience;
    }

    public LinkerInviteContent() {
        super(ILinkerInviteContentBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public List<IAnchorLinkUserBridge> getInviteeFollowUsers() {
        return KotlinTypeUtilsKt.LIZ(this.mInviteeFollowUsers);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public List<IAnchorLinkUserBridge> getInviterUsers() {
        return KotlinTypeUtilsKt.LIZ(this.mInviterUsers);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public String get_fromUid() {
        return UserIdCompat.CC.userId(Long.valueOf(this.fromUserId), this.fromUserOpenId);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public String get_secFromUid() {
        return UserIdCompat.CC.userId(this.secFromUserId, this.fromUserOpenId);
    }
}
