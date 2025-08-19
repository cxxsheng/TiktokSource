package com.vivo.push.b;

import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;

/* loaded from: classes43.dex */
public final class q extends v {
    public InsideNotificationItem a;
    public String b;

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final String toString() {
        return "OnNotifyArrivedCommand";
    }

    public final InsideNotificationItem d() {
        return this.a;
    }

    public q() {
        super(4);
    }

    public final boolean f() {
        InsideNotificationItem insideNotificationItem = this.a;
        if (insideNotificationItem != null && insideNotificationItem.isNoShowOnForeground()) {
            return true;
        }
        return false;
    }

    public final String e() {
        if (TextUtils.isEmpty(this.b)) {
            InsideNotificationItem insideNotificationItem = this.a;
            if (insideNotificationItem == null) {
                return null;
            }
            return com.vivo.push.util.u.b(insideNotificationItem);
        }
        return this.b;
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        String strB = com.vivo.push.util.u.b(this.a);
        this.b = strB;
        dVar.a("notification_v1", strB);
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        String strA = dVar.a("notification_v1");
        this.b = strA;
        if (!TextUtils.isEmpty(strA)) {
            InsideNotificationItem insideNotificationItemA = com.vivo.push.util.u.a(this.b);
            this.a = insideNotificationItemA;
            if (insideNotificationItemA != null) {
                insideNotificationItemA.setMsgId(g());
            }
        }
    }
}
