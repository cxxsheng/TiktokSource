package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.data.ChangePlayModeData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ChangePlayModeData extends FlexModelBase<IChangePlayModeData> implements IChangePlayModeData {

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUiInfo;

    @SerializedName("linker_content_map")
    public Map<Long, IRoomLinkerContentBridge> linkerContentMap;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("linked_users")
    public List<AnchorLinkUser> mLinkedUsers;

    @SerializedName("multi_live_core_info")
    public MultiLiveCoreInfo multiLiveCoreInfo;

    @SerializedName("multi_rtc_info")
    public MultiRtcInfo multiRtcInfo;

    @SerializedName("play_modes")
    public List<Integer> playModes;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public ClientUIInfo getClientUIInfo() {
        return this.clientUiInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public List<IAnchorLinkUserBridge> getLinkedUsers() {
        return this.mLinkedUsers;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return this.linkerContentMap;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    public List<IAnchorLinkUserBridge> getMLinkedUsers() {
        return this.mLinkedUsers;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public IMultiLiveCoreInfoBridge getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public List<Integer> getPlayModes() {
        return this.playModes;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IChangePlayModeData
    public long getVersion() {
        return this.version;
    }

    public ChangePlayModeData() {
        super(IChangePlayModeData.class);
    }
}
