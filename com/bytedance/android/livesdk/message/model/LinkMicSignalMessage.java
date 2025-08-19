package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C0CIQ;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.LinkMicSignalingMethod")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicSignalMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILinkMicSignalMessageBridge>, ILinkMicSignalMessageBridge {
    public final transient FlexModelDelegate<ILinkMicSignalMessageBridge> delegate = new FlexModelDelegate<>(ILinkMicSignalMessageBridge.class, this);
    public C0CIQ mLinkMicSignal;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String mSignal;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicSignalMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge
    public String getSignal() {
        return this.mSignal;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicSignalMessageBridge
    public C0CIQ getLinkMicSignalFlex() {
        return getLinkMicSignal();
    }

    public LinkMicSignalMessage() {
        this.type = MessageType.LINK_MIC_SIGNAL;
    }

    public C0CIQ getLinkMicSignal() {
        C0CIQ c0ciq = this.mLinkMicSignal;
        if (c0ciq != null) {
            return c0ciq;
        }
        try {
            C0CIQ c0ciq2 = (C0CIQ) GsonHelper.get().fromJson(this.mSignal.replaceAll("\\\\", ""), C0CIQ.class);
            this.mLinkMicSignal = c0ciq2;
            return c0ciq2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mes.mo.lin46", "glinmic1sig1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public void setSignal(String str) {
        this.mSignal = str;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicSignalMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicSignalMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
