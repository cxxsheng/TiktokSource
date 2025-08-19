package com.xiaomi.push.service;

import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.gd;
import com.xiaomi.push.ge;
import com.xiaomi.push.gi;
import com.xiaomi.push.gr;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import com.xiaomi.push.ho;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class o implements gd {
    public final XMPushService a;

    public o(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        if ("com.xiaomi.xmsf".equals(str)) {
            return "1000271";
        }
        return KevaSpAopHook.getSharedPreferences(this.a, "pref_registered_pkg_names", 0).getString(str, null);
    }

    @Override // com.xiaomi.push.gd
    public void a(final List<gi> list, final String str, final String str2) {
        this.a.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.o.1
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "Send tiny data.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() throws NumberFormatException {
                String strA = o.this.a(str);
                ArrayList<hd> arrayListA = az.a(list, str, strA, 32768);
                if (arrayListA != null) {
                    Iterator<hd> it = arrayListA.iterator();
                    while (it.hasNext()) {
                        hd next = it.next();
                        next.a("uploadWay", "longXMPushService");
                        ha haVarA = w.a(str, strA, next, ge.Notification);
                        if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str, str2)) {
                            if (haVarA.m1604a() == null) {
                                gr grVar = new gr();
                                grVar.a(GeckoXAdapter.INVALID_BUCKET_ID);
                                haVarA.a(grVar);
                            }
                            haVarA.m1604a().b("ext_traffic_source_pkg", str2);
                        }
                        o.this.a.a(str, ho.a(haVarA), true);
                    }
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
            }
        });
    }
}
