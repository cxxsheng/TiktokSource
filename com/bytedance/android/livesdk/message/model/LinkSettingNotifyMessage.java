package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@ProtoMessage("webcast.im.LinkSettingNotifyMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkSettingNotifyMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkSettingNotifyMessage>, ILinkSettingNotifyMessage {

    @SerializedName("paied_or_time_limit_change_content")
    public PaidOrTimeLimitChangeContent paidOrTimeLimitChangeContent;
    public transient FlexModelDelegate<ILinkSettingNotifyMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkSettingNotifyMessage.class, this);

    @SerializedName("settings")
    public List<ILinkmicSetting> settings = new ArrayList();

    @ProtoMessage("webcast.im.PaiedOrTimeLimitChangeContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class PaidOrTimeLimitChangeContent extends FlexModelBase<IPaidOrTimeLimitChangeContent> implements IPaidOrTimeLimitChangeContent {

        @SerializedName("need_leave")
        public boolean needLeave;

        @SerializedName("toast")
        public String toast;

        @Override // com.bytedance.android.livesdk.message.model.IPaidOrTimeLimitChangeContent
        public String getToast() {
            return this.toast;
        }

        @Override // com.bytedance.android.livesdk.message.model.IPaidOrTimeLimitChangeContent
        public boolean isNeedLeave() {
            return this.needLeave;
        }

        public PaidOrTimeLimitChangeContent() {
            super(IPaidOrTimeLimitChangeContent.class);
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkSettingNotifyMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage
    public IPaidOrTimeLimitChangeContent getPaidOrTimeLimitChangeContent() {
        return this.paidOrTimeLimitChangeContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage
    public List<ILinkmicSetting> getSettings() {
        return this.settings;
    }

    public LinkSettingNotifyMessage() {
        this.type = MessageType.LINK_SETTING_NOTIFY_MESSAGE;
    }

    public String toString() {
        List<ILinkmicSetting> list = this.settings;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder("LinkSettingNotifyMessage{ msg_id=");
            sb.append(getMessageId());
            sb.append(" ");
            if (this.paidOrTimeLimitChangeContent != null) {
                sb.append("paidOrTimeLimitChangeContent:need_leave=");
                sb.append(this.paidOrTimeLimitChangeContent.needLeave);
                sb.append(";");
            }
            Iterator<ILinkmicSetting> it = this.settings.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
                sb.append(";");
            }
            sb.append("}");
            return sb.toString();
        }
        return "LinkSettingNotifyMessage{}";
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkSettingNotifyMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkSettingNotifyMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
