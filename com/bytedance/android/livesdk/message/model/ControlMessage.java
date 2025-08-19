package com.bytedance.android.livesdk.message.model;

import X.C1559105wo;
import X.C1621630sBy;
import X.C2498109js;
import X.InterfaceC21248217yn;
import android.content.res.Resources;
import com.bytedance.android.live.base.model.message.IControlMessage;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.ControlMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ControlMessage extends BaseStreamLiveMessage implements FlexModel.Delegated<IControlMessageBridge>, IPublicScreenMessage, IControlMessage, IControlMessageBridge {

    @SerializedName("action")
    public long action;
    public final transient FlexModelDelegate<IControlMessageBridge> delegate = new FlexModelDelegate<>(IControlMessageBridge.class, this);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extraInfo;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("tips")
    public String tips;

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return null;
    }

    @ProtoMessage("webcast.im.ControlMessage.Extra")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Extra extends FlexModelBase<IControlMessageBridge.IExtra> implements IControlMessageBridge.IExtra {

        @SerializedName("ban_info_url")
        public String banInfoUrl;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public Text illegalText;

        @SerializedName("reason_no")
        public long reasonNo;

        @SerializedName("source")
        public String source;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public Text title;

        @SerializedName("violation_reason")
        public Text violationReason;

        @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge.IExtra
        public String getBanInfoUrl() {
            return this.banInfoUrl;
        }

        @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge.IExtra
        public Text getIllegalText() {
            return this.illegalText;
        }

        @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge.IExtra
        public long getReasonNo() {
            return this.reasonNo;
        }

        @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge.IExtra
        public String getSource() {
            return this.source;
        }

        @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge.IExtra
        public Text getTitle() {
            return this.title;
        }

        @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge.IExtra
        public Text getViolationReason() {
            return this.violationReason;
        }

        public Extra() {
            super(IControlMessageBridge.IExtra.class);
        }

        public void setBanInfoUrl(String str) {
            this.banInfoUrl = str;
        }

        public void setIllegalText(Text text) {
            this.illegalText = text;
        }

        public void setReasonNo(long j) {
            this.reasonNo = j;
        }

        public void setTitle(Text text) {
            this.title = text;
        }

        public void setViolationReason(Text text) {
            this.violationReason = text;
        }
    }

    @Override // com.bytedance.android.live.base.model.message.IControlMessage, com.bytedance.android.live.base.model.message.IControlMessageBridge
    public long getAction() {
        return this.action;
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public IStreamMessage.DelayMode getDelayMode() {
        return IStreamMessage.DelayMode.NOW;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IControlMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IControlMessage, com.bytedance.android.live.base.model.message.IControlMessageBridge
    public Extra getExtraInfo() {
        return this.extraInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge
    public PublicAreaCommon getPublicAreaCommon() {
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge
    public String getTips() {
        return this.tips;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    public ControlMessage() {
        this.type = MessageType.CONTROL;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if ((getBaseMessage() == null || !getBaseMessage().supportDisplayText()) && getActionString(false).isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public boolean isStreamMessage() {
        if (C1559105wo.LIZ.getValue().booleanValue()) {
            long j = this.action;
            if (j == 1 || j == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IControlMessageBridge
    public void setAction(long j) {
        this.action = j;
    }

    public void setExtraInfo(Extra extra) {
        this.extraInfo = extra;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IControlMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IControlMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.live.base.model.message.IControlMessage
    public String getActionString(boolean z) {
        Resources resources = C1621630sBy.LJI().getResources();
        long j = this.action;
        if (j == 1) {
            return resources.getString(R.string.__res_0x7f11a348);
        }
        if (j == 2) {
            if (C2498109js.LIZ().LJFF) {
                return resources.getString(R.string.__res_0x7f11a460);
            }
            if (z) {
                return resources.getString(R.string.__res_0x7f11a461);
            }
            return resources.getString(R.string.__res_0x7f11a460);
        }
        return "";
    }
}
