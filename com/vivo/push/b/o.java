package com.vivo.push.b;

import android.text.TextUtils;
import com.vivo.push.model.UnvarnishedMessage;

/* loaded from: classes43.dex */
public final class o extends v {
    public UnvarnishedMessage a;

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final String toString() {
        return "OnMessageCommand";
    }

    public final UnvarnishedMessage e() {
        return this.a;
    }

    public o() {
        super(3);
    }

    public final String d() {
        UnvarnishedMessage unvarnishedMessage = this.a;
        if (unvarnishedMessage == null) {
            return null;
        }
        return unvarnishedMessage.unpackToJson();
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("msg_v1", this.a.unpackToJson());
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        String strA = dVar.a("msg_v1");
        if (!TextUtils.isEmpty(strA)) {
            UnvarnishedMessage unvarnishedMessage = new UnvarnishedMessage(strA);
            this.a = unvarnishedMessage;
            unvarnishedMessage.setMsgId(g());
            this.a.setTransmissionMessageEventType(dVar.b("transmission_message_event_type", 0));
        }
    }
}
