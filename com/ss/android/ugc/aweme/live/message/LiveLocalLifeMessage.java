package com.ss.android.ugc.aweme.live.message;

import X.AbstractC2572609vt;
import X.C2341861Gez;
import X.InterfaceC1460250nzg;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonProvider;

@ProtoMessage("webcast.im.DataLifeLiveMessage")
/* loaded from: classes48.dex */
public class LiveLocalLifeMessage extends AbstractC2572609vt implements InterfaceC1460250nzg {

    @SerializedName("body")
    public String body;
    public C2341861Gez messageBody;

    @SerializedName("type")
    public int type;
    public String uniqueKey;

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getIntType() {
        return 3001;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_LIVE_LIFE;
    }

    @Override // X.InterfaceC1460250nzg
    public int getUpdateType() {
        C2341861Gez messageBody = getMessageBody();
        if (messageBody != null) {
            return messageBody.LJFF();
        }
        return -1;
    }

    public boolean isRefreshSingleCard() {
        C2341861Gez messageBody = getMessageBody();
        if (messageBody != null) {
            return messageBody.LJ();
        }
        return false;
    }

    public C2341861Gez getMessageBody() {
        if (this.messageBody == null) {
            try {
                this.messageBody = (C2341861Gez) GsonProvider.CC.get().getGson().fromJson(this.body, C2341861Gez.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mes.liv716", "gmebo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.messageBody;
    }
}
