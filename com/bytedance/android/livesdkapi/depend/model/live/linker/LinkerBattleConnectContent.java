package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.LinkerBattleConnectContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerBattleConnectContent extends FlexModelBase<ILinkerBattleConnectContent> implements ILinkerBattleConnectContent {

    @SerializedName("anchor_user_list")
    public List<AnchorLinkUser> anchorUserList;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> linkerContentMap;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("multi_channel_info")
    public MultiChannelInfo multiChannelInfo;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent
    public List<IAnchorLinkUserBridge> getAnchorUserList() {
        return this.anchorUserList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return this.linkerContentMap;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent
    public IMultiChannelInfoBridge getMultiChannelInfo() {
        return this.multiChannelInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent
    public long getVersion() {
        return this.version;
    }

    public LinkerBattleConnectContent() {
        super(ILinkerBattleConnectContent.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkerBattleConnectContent{liveCoreExtInfo='");
        sb.append(this.liveCoreExtInfo);
        sb.append('\'');
        sb.append(", rtcExtInfo='");
        sb.append(this.rtcExtInfo);
        sb.append('\'');
        sb.append(", linkerContentMap=");
        sb.append(this.linkerContentMap);
        sb.append(", multiChannelInfo=");
        sb.append(this.multiChannelInfo);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", anchorUserList=");
        sb.append(this.anchorUserList);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
