package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ad;
import com.xiaomi.push.ge;
import com.xiaomi.push.gk;
import com.xiaomi.push.go;
import com.xiaomi.push.gr;
import com.xiaomi.push.gw;
import com.xiaomi.push.hd;
import com.xiaomi.push.ho;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.ai;

/* loaded from: classes3.dex */
public class o extends ad.a {
    public CallbackRunnable _d_p;
    public Context a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f162a;

    @Override // com.xiaomi.push.ad.a
    /* renamed from: a */
    public String mo1257a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        ah ahVarA = ah.a(this.a);
        gw gwVar = new gw();
        if (this.f162a) {
            gwVar.a(0);
            gwVar.b(0);
        } else {
            gwVar.a(ai.a(ahVarA, gk.MISC_CONFIG));
            gwVar.b(ai.a(ahVarA, gk.PLUGIN_CONFIG));
        }
        hd hdVar = new hd(GeckoXAdapter.INVALID_BUCKET_ID, false);
        hdVar.c(go.DailyCheckClientConfig.f630a);
        hdVar.a(ho.a(gwVar));
        com.xiaomi.channel.commonutils.logger.b.b("OcVersionCheckJob", "-->check version: checkMessage=", gwVar);
        u.a(this.a).a((u) hdVar, ge.Notification, (gr) null);
    }

    public o(Context context) {
        this.a = context;
    }
}
