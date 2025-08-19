package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ILinkMicTeamFightScoreMessage;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.LinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkmicTeamfightScoreMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicTeamFightScoreMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicTeamFightScoreMessage>, ILinkMicTeamFightScoreMessage {
    public transient FlexModelDelegate<ILinkMicTeamFightScoreMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicTeamFightScoreMessage.class, this);

    @SerializedName("quick_interact")
    public LinkMicQuickInteract quickInteract;

    @SerializedName("teamfight_info")
    public LinkMicTeamFightInfo teamFightInfo;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicTeamFightScoreMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightScoreMessage
    public ILinkMicQuickInteract getQuickInteract() {
        return this.quickInteract;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightScoreMessage
    public ILinkMicTeamFightInfo getTeamFightInfo() {
        return this.teamFightInfo;
    }

    public LinkMicTeamFightScoreMessage() {
        this.type = MessageType.LINK_TEAM_FIGHT_SCORE_MESSAGE;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamFightScoreMessage{msgId=");
        sb.append(getMessageId());
        sb.append(" info=");
        sb.append(this.teamFightInfo);
        sb.append(" ");
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicTeamFightScoreMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicTeamFightScoreMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
