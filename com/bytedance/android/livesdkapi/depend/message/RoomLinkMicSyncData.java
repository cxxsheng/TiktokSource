package com.bytedance.android.livesdkapi.depend.message;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomLinkMicSyncData extends FlexModelBase<IRoomLinkMicSyncData> implements IRoomLinkMicSyncData {

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("linker_base_info")
    public LinkerBaseInfo linkerBaseInfo;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> linkerContentMap;

    @SerializedName("locked_positions")
    public List<LinkmicPositionItem> lockedPositions;

    @SerializedName("linked_users")
    public List<IAnchorLinkUserBridge> mLinkUsers;

    @SerializedName("positions")
    public List<LinkmicPositionItem> positions;

    @Override // com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData
    public ClientUIInfo getClientUIInfo() {
        return this.clientUIInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData
    public LinkerBaseInfo getLinkerBaseInfo() {
        return this.linkerBaseInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return this.linkerContentMap;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData
    public List<LinkmicPositionItem> getLockedPositions() {
        return this.lockedPositions;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData
    public List<IAnchorLinkUserBridge> getMLinkUsers() {
        return this.mLinkUsers;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData
    public List<LinkmicPositionItem> getPositions() {
        return this.positions;
    }

    public RoomLinkMicSyncData() {
        super(IRoomLinkMicSyncData.class);
    }

    public void setClientUIInfo(ClientUIInfo clientUIInfo) {
        this.clientUIInfo = clientUIInfo;
    }
}
