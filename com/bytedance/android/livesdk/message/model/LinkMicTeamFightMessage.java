package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ILinkMicTeamFightCreateContent;
import com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent;
import com.bytedance.android.live.base.model.message.ILinkMicTeamFightMessage;
import com.bytedance.android.live.liveinteract.multiscene.LinkMicTeamFightInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

@ProtoMessage("webcast.im.LinkmicTeamfightMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicTeamFightMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicTeamFightMessage>, ILinkMicTeamFightMessage {

    @SerializedName("create_content")
    public LinkMicTeamFightCreateContent createContent;

    @SerializedName("finish_content")
    public LinkMicTeamFightFinishContent finishContent;
    public transient FlexModelDelegate<ILinkMicTeamFightMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicTeamFightMessage.class, this);

    @SerializedName("msg_type")
    public int msgType;

    @SerializedName("teamfight_info")
    public LinkMicTeamFightInfo teamFightInfo;

    @ProtoMessage("webcast.im.LinkmicTeamfightCreateContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicTeamFightCreateContent extends FlexModelBase<ILinkMicTeamFightCreateContent> implements ILinkMicTeamFightCreateContent {

        @SerializedName(MiPushCommandMessage.KEY_REASON)
        public int reason;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightCreateContent
        public int getReason() {
            return this.reason;
        }

        public LinkMicTeamFightCreateContent() {
            super(ILinkMicTeamFightCreateContent.class);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CreateContent{reason=");
            sb.append(this.reason);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightMessage
    public ILinkMicTeamFightCreateContent getCreateContent() {
        return this.createContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicTeamFightMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightMessage
    public ILinkMicTeamFightFinishContent getFinishContent() {
        return this.finishContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightMessage
    public int getMsgType() {
        return this.msgType;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightMessage
    public LinkMicTeamFightInfo getTeamFightInfo() {
        return this.teamFightInfo;
    }

    public LinkMicTeamFightMessage() {
        this.type = MessageType.LINK_TEAM_FIGHT_MESSAGE;
    }

    public String toString() {
        String str;
        int i = this.msgType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            str = "";
                        } else {
                            str = "Finish";
                        }
                    } else {
                        str = "Punish";
                    }
                } else {
                    str = "Update";
                }
            } else {
                str = "Start";
            }
        } else {
            str = "Create";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamFight");
        sb.append(str);
        sb.append("Message{msgId=");
        sb.append(getMessageId());
        sb.append(" info=");
        sb.append(this.teamFightInfo);
        sb.append(", ");
        sb.append(this.finishContent);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicTeamFightMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicTeamFightMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
