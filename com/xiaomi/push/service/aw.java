package com.xiaomi.push.service;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.eq;
import com.xiaomi.push.fh;
import com.xiaomi.push.service.XMPushService;

/* loaded from: classes3.dex */
public class aw extends XMPushService.j {
    public CallbackRunnable _d_p;
    public eq a;

    /* renamed from: a, reason: collision with other field name */
    public XMPushService f1050a;

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo1453a() {
        try {
            eq eqVar = this.a;
            if (eqVar != null) {
                if (e.a(eqVar)) {
                    this.a.c(System.currentTimeMillis() - this.a.m1463a());
                }
                this.f1050a.a(this.a);
            }
        } catch (fh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f1050a.a(10, e);
        }
    }

    public aw(XMPushService xMPushService, eq eqVar) {
        super(4);
        this.f1050a = xMPushService;
        this.a = eqVar;
    }
}
