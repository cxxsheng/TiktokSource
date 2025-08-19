package com.xiaomi.push.service;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.eq;
import com.xiaomi.push.fh;
import com.xiaomi.push.service.XMPushService;

/* loaded from: classes3.dex */
public class c extends XMPushService.j {
    public CallbackRunnable _d_p;
    public XMPushService a;

    /* renamed from: a, reason: collision with other field name */
    public eq[] f1074a;

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo1453a() {
        try {
            eq[] eqVarArr = this.f1074a;
            if (eqVarArr != null) {
                this.a.a(eqVarArr);
            }
        } catch (fh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.a.a(10, e);
        }
    }

    public c(XMPushService xMPushService, eq[] eqVarArr) {
        super(4);
        this.a = xMPushService;
        this.f1074a = eqVarArr;
    }
}
