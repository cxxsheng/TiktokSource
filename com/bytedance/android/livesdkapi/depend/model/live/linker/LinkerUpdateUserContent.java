package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C2578009wl;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerUpdateUserContent extends FlexModelBase<ILinkerUpdateUserContent> implements ILinkerUpdateUserContent {
    public static String KEY_IS_BACKGROUND = "IsBackground";
    public static String KEY_MC_STATUS_CHANGED = "McStatus";
    public static String KEY_SILENCE_STATUS = "SilenceStatus";
    public static String KEY_SONG_LIST_CHANGED = "SongListChanged";

    @SerializedName("ack_message")
    public String ackMessage;

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @IgnoreProtoFieldCheck
    @SerializedName("from_open_id")
    public String fromOpenId;

    @IgnoreProtoFieldCheck
    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> linkerContentMap;

    @SerializedName("linked_users")
    public List<IAnchorLinkUserBridge> mLinkUsers;

    @IgnoreProtoFieldCheck
    @SerializedName("to_open_id")
    public String toOpenId;

    @IgnoreProtoFieldCheck
    @SerializedName("to_user_id")
    public long toUserId;

    @SerializedName("update_info")
    public Map<String, String> updateInfo;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public String getAckMessage() {
        return this.ackMessage;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public ClientUIInfo getClientUiInfo() {
        return this.clientUIInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public String getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return this.linkerContentMap;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public List<IAnchorLinkUserBridge> getMLinkUsers() {
        return this.mLinkUsers;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public Map<String, String> getUpdateInfo() {
        return this.updateInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public long getVersion() {
        return this.version;
    }

    public LinkerUpdateUserContent() {
        super(ILinkerUpdateUserContent.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public String getFromUserIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(this.fromUserId), this.fromOpenId);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public String getToUserIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(this.toUserId), this.toOpenId);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public boolean isBackgroundStatusUpdate() {
        Map<String, String> map = this.updateInfo;
        if (map != null && map.containsKey(KEY_IS_BACKGROUND)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public boolean isMcStatusUpdate() {
        Map<String, String> map = this.updateInfo;
        if (map != null && map.containsKey(KEY_MC_STATUS_CHANGED)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public boolean isSilenceStatusUpdate() {
        Map<String, String> map = this.updateInfo;
        if (map != null && map.containsKey(KEY_SILENCE_STATUS)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public boolean isSongListChanged() {
        Map<String, String> map = this.updateInfo;
        if (map != null && map.containsKey(KEY_SONG_LIST_CHANGED)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public int getMcStatus() {
        if (this.updateInfo.containsKey(KEY_MC_STATUS_CHANGED)) {
            String str = this.updateInfo.get(KEY_MC_STATUS_CHANGED);
            Objects.requireNonNull(str);
            return Integer.parseInt(str);
        }
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public boolean isBackground() {
        Map<String, String> map = this.updateInfo;
        if (map != null && ProfileManager.VERSION.equals(map.get(KEY_IS_BACKGROUND))) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public String getUpdateInfoString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateContent{version:");
        sb.append(this.version);
        sb.append(",fromUid:");
        sb.append(getFromUserIdString());
        sb.append(",toUid:");
        sb.append(getToUserIdString());
        sb.append(",updateInfo:");
        sb.append(this.updateInfo);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent
    public int getSilenceStatus() {
        String str;
        Map<String, String> map = this.updateInfo;
        if (map != null && (str = map.get(KEY_SILENCE_STATUS)) != null && str.length() != 0) {
            if (str.equals(String.valueOf(0))) {
                return 0;
            }
            if (str.equals(String.valueOf(1))) {
                return 1;
            }
            if (str.equals(String.valueOf(2))) {
                return 2;
            }
            if (str.equals(String.valueOf(3))) {
                return 3;
            }
            if (str.equals(String.valueOf(4))) {
                return 4;
            }
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UpdateContent{ version=");
        sb.append(this.version);
        sb.append(",fromUserId=");
        sb.append(getFromUserIdString());
        sb.append(",toUserId=");
        sb.append(getToUserIdString());
        sb.append(",updateInfo=");
        sb.append(this.updateInfo);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (this.mLinkUsers == null) {
            sb.append('}');
            return sb.toString();
        }
        sb.append("size=");
        sb.append(this.mLinkUsers.size());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        for (IAnchorLinkUserBridge iAnchorLinkUserBridge : this.mLinkUsers) {
            sb.append("[");
            if (iAnchorLinkUserBridge.getUser() != null) {
                sb.append("uid=");
                sb.append(iAnchorLinkUserBridge.getUser().getIdString());
                sb.append(",name=");
                sb.append(iAnchorLinkUserBridge.getUser().getRealNickName());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("pos=");
            sb.append(iAnchorLinkUserBridge.getUserPosition());
            sb.append(",role=");
            sb.append(iAnchorLinkUserBridge.getRoleType());
            sb.append(",silence=");
            sb.append(iAnchorLinkUserBridge.getSilenceStatus());
            sb.append(",linkId=");
            sb.append(iAnchorLinkUserBridge.getLinkMicIdStr());
            sb.append(",linkType=");
            sb.append(iAnchorLinkUserBridge.getLinkType());
            sb.append(",isBg=");
            sb.append(iAnchorLinkUserBridge.isBackground());
            sb.append(",isCPos=");
            sb.append(CPositionModeUtil.isCPositionUser(iAnchorLinkUserBridge));
            sb.append(",mc=");
            sb.append(iAnchorLinkUserBridge.getMcStatus());
            sb.append(",extra=");
            sb.append(iAnchorLinkUserBridge.getExtra());
            sb.append("] ");
        }
        sb.append("}");
        return sb.toString();
    }
}
