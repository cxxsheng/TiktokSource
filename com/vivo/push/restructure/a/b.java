package com.vivo.push.restructure.a;

import O.O;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UnvarnishedMessage;
import com.vivo.push.util.t;
import com.vivo.push.util.u;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class b implements a {
    public Intent a;
    public com.vivo.push.restructure.request.a.a c;
    public InsideNotificationItem e;
    public UnvarnishedMessage f;
    public String b = "";
    public String d = "";

    @Override // com.vivo.push.restructure.a.a
    public final Intent b() {
        return this.a;
    }

    private boolean n() {
        if (j() == 4) {
            return true;
        }
        return false;
    }

    private boolean o() {
        if (j() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.vivo.push.restructure.a.a
    public final long d() {
        Intent intent = this.a;
        if (intent == null) {
            return 0L;
        }
        return intent.getLongExtra("ipc_start_time", 0L);
    }

    @Override // com.vivo.push.restructure.a.a
    public final boolean e() {
        Intent intent = this.a;
        if (intent == null) {
            return false;
        }
        return intent.getBooleanExtra("core_support_monitor", false);
    }

    @Override // com.vivo.push.restructure.a.a
    public final boolean k() {
        if (j() == 5) {
            return true;
        }
        return false;
    }

    @Override // com.vivo.push.restructure.a.a
    public final String a() {
        Bundle extras;
        Intent intent = this.a;
        if (intent != null && (extras = intent.getExtras()) != null) {
            long j = extras.getLong("notify_id", 0L);
            if (j != 0) {
                return String.valueOf(j);
            }
            return "";
        }
        return "";
    }

    @Override // com.vivo.push.restructure.a.a
    public final String c() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = this.a.getStringExtra("req_id");
        }
        return this.b;
    }

    @Override // com.vivo.push.restructure.a.a
    public final boolean f() {
        Bundle extras;
        Intent intent = this.a;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.getBoolean("client_collect_node", false);
    }

    @Override // com.vivo.push.restructure.a.a
    public final boolean g() {
        com.vivo.push.restructure.request.a.a aVarH = h();
        if (aVarH != null && aVarH.a() == 2018) {
            return true;
        }
        return false;
    }

    @Override // com.vivo.push.restructure.a.a
    public final com.vivo.push.restructure.request.a.a h() {
        String stringExtra;
        if (this.c == null && (stringExtra = this.a.getStringExtra("cf_content")) != null) {
            try {
                this.c = com.vivo.push.restructure.request.a.a.a.a(new com.vivo.push.restructure.request.a.a.a(stringExtra));
            } catch (JSONException unused) {
            }
        }
        return this.c;
    }

    @Override // com.vivo.push.restructure.a.a
    public final String i() {
        if (TextUtils.isEmpty(this.d)) {
            this.d = this.a.getStringExtra(MiPushMessage.KEY_CONTENT);
        }
        return this.d;
    }

    @Override // com.vivo.push.restructure.a.a
    public final int j() {
        Intent intent = this.a;
        if (intent == null) {
            return -1;
        }
        int intExtra = intent.getIntExtra(MiPushCommandMessage.KEY_COMMAND, -1);
        if (intExtra < 0) {
            return this.a.getIntExtra("method", -1);
        }
        return intExtra;
    }

    private InsideNotificationItem p() {
        InsideNotificationItem insideNotificationItem = this.e;
        if (insideNotificationItem != null) {
            return insideNotificationItem;
        }
        Intent intent = this.a;
        InsideNotificationItem insideNotificationItemA = null;
        if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra("notification_v1");
                if (stringExtra != null) {
                    insideNotificationItemA = u.a(stringExtra);
                    if (insideNotificationItemA != null) {
                        try {
                            insideNotificationItemA.setMsgId(Long.parseLong(a()));
                        } catch (Exception e) {
                            e = e;
                            t.a("ReceivedMessageImpl", O.C("getNotificationMessage ", e.getMessage()));
                            this.e = insideNotificationItemA;
                            return insideNotificationItemA;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        this.e = insideNotificationItemA;
        return insideNotificationItemA;
    }

    private UnvarnishedMessage q() {
        UnvarnishedMessage unvarnishedMessage = this.f;
        if (unvarnishedMessage != null) {
            return unvarnishedMessage;
        }
        Intent intent = this.a;
        UnvarnishedMessage unvarnishedMessage2 = null;
        if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra("msg_v1");
                if (!TextUtils.isEmpty(stringExtra)) {
                    UnvarnishedMessage unvarnishedMessage3 = new UnvarnishedMessage(stringExtra);
                    try {
                        unvarnishedMessage3.setMsgId(Long.parseLong(a()));
                        unvarnishedMessage2 = unvarnishedMessage3;
                    } catch (Exception e) {
                        e = e;
                        unvarnishedMessage2 = unvarnishedMessage3;
                        t.a("ReceivedMessageImpl", O.C("getTransmissionMessage ", e.getMessage()));
                        this.f = unvarnishedMessage2;
                        return unvarnishedMessage2;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        this.f = unvarnishedMessage2;
        return unvarnishedMessage2;
    }

    @Override // com.vivo.push.restructure.a.a
    public final int l() {
        if (this.a == null) {
            return 0;
        }
        if (n() && p() != null) {
            return p().getTargetType();
        }
        if (!o() || q() == null) {
            return 0;
        }
        return q().getTargetType();
    }

    @Override // com.vivo.push.restructure.a.a
    public final String m() {
        if (this.a == null) {
            return "";
        }
        if (n() && p() != null) {
            return p().getTargetContent();
        }
        if (!o() || q() == null) {
            return "";
        }
        return q().getTragetContent();
    }

    public b(Intent intent) {
        this.a = intent;
    }
}
