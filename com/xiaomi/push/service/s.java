package com.xiaomi.push.service;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.fh;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.XMPushService.b;
import com.xiaomi.push.service.am;
import java.util.Collection;

/* loaded from: classes3.dex */
public class s extends XMPushService.j {
    public CallbackRunnable _d_p;
    public XMPushService a;

    /* renamed from: a, reason: collision with other field name */
    public String f1108a;

    /* renamed from: a, reason: collision with other field name */
    public byte[] f1109a;
    public String b;
    public String c;

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo1453a() {
        am.b next;
        p pVarM1820a = q.m1820a((Context) this.a);
        if (pVarM1820a == null) {
            try {
                pVarM1820a = q.a(this.a, this.f1108a, this.b, this.c);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to register push account. " + e);
            }
            if (pVarM1820a == null) {
                com.xiaomi.channel.commonutils.logger.b.d("no account for registration.");
                t.a(this.a, ErrorCode.ERROR_AUTHERICATION_ERROR, "no account.");
                return;
            }
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("do registration now.");
        Collection<am.b> collectionM1772a = am.a().m1772a("5");
        if (collectionM1772a.isEmpty()) {
            next = pVarM1820a.a(this.a);
            w.a(this.a, next);
            am.a().a(next);
        } else {
            next = collectionM1772a.iterator().next();
        }
        if (this.a.m1747c()) {
            try {
                am.c cVar = next.f1032a;
                if (cVar == am.c.binded) {
                    w.a(this.a, this.f1108a, this.f1109a);
                    return;
                } else {
                    if (cVar == am.c.unbind) {
                        t.a(this.f1108a, this.f1109a);
                        XMPushService xMPushService = this.a;
                        xMPushService.getClass();
                        xMPushService.a(xMPushService.new b(next));
                        return;
                    }
                    return;
                }
            } catch (fh e2) {
                com.xiaomi.channel.commonutils.logger.b.d("meet error, disconnect connection. " + e2);
                this.a.a(10, e2);
                return;
            }
        }
        t.a(this.f1108a, this.f1109a);
        this.a.a(true);
    }

    public s(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.a = xMPushService;
        this.f1108a = str;
        this.f1109a = bArr;
        this.b = str2;
        this.c = str3;
    }
}
