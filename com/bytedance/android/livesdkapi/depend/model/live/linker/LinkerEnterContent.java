package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C918490Zts;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.LinkerEnterContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerEnterContent extends FlexModelBase<ILinkerEnterContentBridge> implements ILinkerEnterContentBridge {

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("apply_type")
    public int mApplyType;

    @SerializedName("city_effect")
    public CityEffect mCityEffect;

    @SerializedName("linked_users")
    public List<AnchorLinkUser> mLinkUsers;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> mLinkerContentMap;

    @SerializedName("match_effect")
    public MatchEffect mMatchEffect;

    @SerializedName("user_id")
    public long mUserId;

    @SerializedName("user_open_id")
    public String mUserOpenId;

    @SerializedName("version")
    public long mVersion;

    @SerializedName("msg_board_item")
    public IMessageBoardInfo messageBoardInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("pre_link_users")
    public List<AnchorLinkUser> preOnlineUsers;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public int getApplyType() {
        return this.mApplyType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public ICityEffect getCityEffect() {
        return this.mCityEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public ClientUIInfo getClientUiInfo() {
        return this.clientUIInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public IMatchEffect getMatchEffect() {
        return this.mMatchEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public IMessageBoardInfo getMessageBoardInfo() {
        return this.messageBoardInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public List<IAnchorLinkUserBridge> getPreOnlineUsers() {
        return this.preOnlineUsers;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public long getVersion() {
        return this.mVersion;
    }

    public LinkerEnterContent() {
        super(ILinkerEnterContentBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public List<IAnchorLinkUserBridge> getLinkUsers() {
        return KotlinTypeUtilsKt.LIZ(this.mLinkUsers);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return KotlinTypeUtilsKt.LIZIZ(this.mLinkerContentMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public String getUserIdString() {
        return UserIdCompat.CC.userId(Long.valueOf(this.mUserId), this.mUserOpenId);
    }

    public String toString() {
        int size;
        if (this.mLinkUsers == null) {
            return "LinkerEnterContent{ mLinkUsers=null }";
        }
        StringBuilder sb = new StringBuilder("LinkerEnterContent{ size=");
        sb.append(this.mLinkUsers.size());
        sb.append(" version=");
        sb.append(this.mVersion);
        sb.append(" applyType=");
        sb.append(this.mApplyType);
        sb.append(" ");
        for (AnchorLinkUser anchorLinkUser : this.mLinkUsers) {
            sb.append("[");
            if (anchorLinkUser.getUser() != null) {
                sb.append("uid=");
                sb.append(anchorLinkUser.getUser().getIdString());
                sb.append(",name=");
                sb.append(anchorLinkUser.getUser().getRealNickName());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("pos=");
            sb.append(anchorLinkUser.getUserPosition());
            sb.append(",role=");
            sb.append(anchorLinkUser.getRoleType());
            sb.append(",silence=");
            sb.append(anchorLinkUser.getSilenceStatus());
            sb.append(",linkId=");
            sb.append(anchorLinkUser.getLinkMicIdStr());
            sb.append(",linkType=");
            sb.append(anchorLinkUser.getLinkType());
            sb.append(",isBg=");
            sb.append(anchorLinkUser.isBackground());
            sb.append(",isCPos=");
            sb.append(CPositionModeUtil.isCPositionUser(anchorLinkUser));
            sb.append(",mc=");
            sb.append(anchorLinkUser.getStatus());
            sb.append(",extra=");
            sb.append(anchorLinkUser.getExtra());
            sb.append("] ");
        }
        sb.append("preOnlineList.size=");
        List<AnchorLinkUser> list = this.preOnlineUsers;
        int size2 = 0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        sb.append(size);
        sb.append(" linkerContentMap.size= ");
        Map<Long, RoomLinkerContent> map = this.mLinkerContentMap;
        if (map != null) {
            size2 = map.size();
        }
        sb.append(size2);
        sb.append(" ");
        Map<Long, RoomLinkerContent> map2 = this.mLinkerContentMap;
        if (map2 != null && map2.size() > 0) {
            sb.append("linkerContentMap=");
            sb.append(this.mLinkerContentMap.toString());
            sb.append(" ");
        }
        if (this.messageBoardInfo != null) {
            sb.append("[messageBoardId=");
            sb.append(this.messageBoardInfo.getId());
            sb.append(",content=");
            sb.append(this.messageBoardInfo.getMsgBoardContent());
            sb.append(",senderId=");
            sb.append(this.messageBoardInfo.getSenderId());
            sb.append(",processStatus=");
            sb.append(this.messageBoardInfo.getProcessStatus());
            sb.append(",giftId=");
            sb.append(this.messageBoardInfo.getGiftId());
            sb.append(",msgDisappearTime=");
            sb.append(this.messageBoardInfo.getMsgDisappearTime());
            sb.append("] ");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setApplyType(int i) {
        this.mApplyType = i;
    }

    public void setClientUIInfo(ClientUIInfo clientUIInfo) {
        this.clientUIInfo = clientUIInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setLinkUsers(List<? extends IAnchorLinkUserBridge> list) {
        this.mLinkUsers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setLinkerContentMap(Map<Long, ? extends IRoomLinkerContentBridge> map) {
        this.mLinkerContentMap = map;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setMessageBoardInfo(IMessageBoardInfo iMessageBoardInfo) {
        this.messageBoardInfo = iMessageBoardInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setPreOnlineUsers(List<? extends IAnchorLinkUserBridge> list) {
        this.preOnlineUsers = list;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setVersion(long j) {
        this.mVersion = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setCityEffect(ICityEffect iCityEffect) {
        this.mCityEffect = (CityEffect) iCityEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setMatchEffect(IMatchEffect iMatchEffect) {
        this.mMatchEffect = (MatchEffect) iMatchEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    public void setUserIdString(String str) {
        this.mUserId = C918490Zts.LJFF(str);
    }
}
