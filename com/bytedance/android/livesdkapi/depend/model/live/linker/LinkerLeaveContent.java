package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.LinkerLeaveContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerLeaveContent extends FlexModelBase<ILinkerLeaveContentBridge> implements ILinkerLeaveContentBridge {

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("leave_source")
    public long leaveSource;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> linkerContentMap;

    @SerializedName("linked_users")
    public List<AnchorLinkUser> mLinkUsers;

    @SerializedName("user_id")
    public long mUserId;

    @SerializedName("open_id")
    public String openUserId;

    @IgnoreProtoFieldCheck
    @SerializedName("pre_link_users")
    public List<AnchorLinkUser> preOnlineUsers;

    @SerializedName("version")
    public long version;

    public enum LeaveSource {
        AnchorLeaveSourceUnknown,
        AnchorLeaveSourceOrganizerKickOut
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public int getLeaveSource() {
        return (int) this.leaveSource;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public List<IAnchorLinkUserBridge> getLinkUsers() {
        return this.mLinkUsers;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return this.linkerContentMap;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public List<IAnchorLinkUserBridge> getPreOnlineUsers() {
        return this.preOnlineUsers;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public long getVersion() {
        return this.version;
    }

    public LinkerLeaveContent() {
        super(ILinkerLeaveContentBridge.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public String getUserId() {
        return getUserIdStr();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public String getUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.mUserId), this.openUserId);
    }

    public String toString() {
        int size;
        if (this.mLinkUsers == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LeaveContent{mUserId=");
            sb.append(getUserIdStr());
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = new StringBuilder("LeaveContent{ mUserId=");
        sb2.append(getUserIdStr());
        sb2.append(",size=");
        sb2.append(this.mLinkUsers.size());
        sb2.append(",version=");
        sb2.append(this.version);
        sb2.append(" ");
        for (AnchorLinkUser anchorLinkUser : this.mLinkUsers) {
            sb2.append("[");
            if (anchorLinkUser.mUser != null) {
                sb2.append("uid=");
                sb2.append(anchorLinkUser.mUser.getIdString());
                sb2.append(",name=");
                sb2.append(anchorLinkUser.mUser.getRealNickName());
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb2.append("pos=");
            sb2.append(anchorLinkUser.mUserPosition);
            sb2.append(",role=");
            sb2.append(anchorLinkUser.mRoleType);
            sb2.append(",silence=");
            sb2.append(anchorLinkUser.mSilenceStatus);
            sb2.append(",linkId=");
            sb2.append(anchorLinkUser.mLinkmicIdStr);
            sb2.append(",linkType=");
            sb2.append(anchorLinkUser.mLinkType);
            sb2.append(",isBg=");
            sb2.append(anchorLinkUser.isBackground);
            sb2.append(",isCPos=");
            sb2.append(CPositionModeUtil.isCPositionUser(anchorLinkUser));
            sb2.append(",mc=");
            sb2.append(anchorLinkUser.mcStatus);
            sb2.append(",extra=");
            sb2.append(anchorLinkUser.extra);
            sb2.append("] ");
        }
        sb2.append("preOnlineList.size=");
        List<AnchorLinkUser> list = this.preOnlineUsers;
        int size2 = 0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        sb2.append(size);
        sb2.append(" linkerContentMap.size= ");
        Map<Long, RoomLinkerContent> map = this.linkerContentMap;
        if (map != null) {
            size2 = map.size();
        }
        sb2.append(size2);
        sb2.append(" ");
        Map<Long, RoomLinkerContent> map2 = this.linkerContentMap;
        if (map2 != null && map2.size() > 0) {
            sb2.append("linkerContentMap=");
            sb2.append(this.linkerContentMap.toString());
            sb2.append(" ");
        }
        sb2.append("}");
        return sb2.toString();
    }
}
