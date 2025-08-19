package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.cb;
import com.xiaomi.push.ce;
import com.xiaomi.push.cf;
import com.xiaomi.push.dn;
import com.xiaomi.push.eh;
import com.xiaomi.push.en;
import com.xiaomi.push.eo;
import com.xiaomi.push.ez;
import com.xiaomi.push.fw;
import com.xiaomi.push.service.ax;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class ao extends ax.a implements cf.a {
    public long a;

    /* renamed from: a, reason: collision with other field name */
    public XMPushService f1043a;

    @Override // com.xiaomi.push.service.ax.a
    public void a(dn.a aVar) {
    }

    public ao(XMPushService xMPushService) {
        this.f1043a = xMPushService;
    }

    public static void a(XMPushService xMPushService) {
        ao aoVar = new ao(xMPushService);
        ax.a().a(aoVar);
        synchronized (cf.class) {
            cf.a(aoVar);
            cf.a(xMPushService, null, new a(), "0", "push", "2.2");
        }
    }

    public static class a implements cf.b {
        @Override // com.xiaomi.push.cf.b
        public String a(String str) throws IOException {
            int port;
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("sdkver", String.valueOf(48));
            builderBuildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Build.MODEL);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(Build.VERSION.INCREMENTAL);
            builderBuildUpon.appendQueryParameter("os", fw.a(StringBuilderCache.release(sb)));
            builderBuildUpon.appendQueryParameter("mi", String.valueOf(com.xiaomi.push.q.a()));
            String string = builderBuildUpon.toString();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetch bucket from : ");
            sb2.append(string);
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb2));
            URL url = new URL(string);
            if (url.getPort() == -1) {
                port = 80;
            } else {
                port = url.getPort();
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = com.xiaomi.push.at.a(com.xiaomi.push.q.m1712a(), url);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(url.getHost());
                sb3.append(Constants.COLON_SEPARATOR);
                sb3.append(port);
                eo.a(StringBuilderCache.release(sb3), (int) jCurrentTimeMillis2, null);
                return strA;
            } catch (IOException e) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(url.getHost());
                sb4.append(Constants.COLON_SEPARATOR);
                sb4.append(port);
                eo.a(StringBuilderCache.release(sb4), -1, e);
                throw e;
            }
        }
    }

    @Override // com.xiaomi.push.service.ax.a
    public void a(Cdo.b bVar) {
        cb cbVarB;
        if (bVar.m1372b() && bVar.m1371a() && System.currentTimeMillis() - this.a > 3600000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch bucket :");
            sb.append(bVar.m1371a());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            this.a = System.currentTimeMillis();
            cf cfVarA = cf.a();
            cfVarA.m1305a();
            cfVarA.m1308b();
            ez ezVarM1739a = this.f1043a.m1739a();
            if (ezVarM1739a != null && (cbVarB = cfVarA.b(ezVarM1739a.m1487a().c())) != null) {
                ArrayList<String> arrayListM1292a = cbVarB.m1292a();
                Iterator<String> it = arrayListM1292a.iterator();
                while (it.hasNext()) {
                    if (it.next().equals(ezVarM1739a.mo1488a())) {
                        return;
                    }
                }
                if (arrayListM1292a.isEmpty()) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.m1119a("bucket changed, force reconnect");
                this.f1043a.a(0, (Exception) null);
                this.f1043a.a(false);
            }
        }
    }

    public static class b extends cf {
        public b(Context context, ce ceVar, cf.b bVar, String str) {
            super(context, ceVar, bVar, str);
        }

        @Override // com.xiaomi.push.cf
        public String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
            try {
                if (en.m1456a().m1461a()) {
                    str2 = ax.m1784a();
                }
                return super.a(arrayList, str, str2, z);
            } catch (IOException e) {
                eo.a(0, eh.GSLB_ERR.a(), 1, null, com.xiaomi.push.at.b(cf.a) ? 1 : 0);
                throw e;
            }
        }
    }

    @Override // com.xiaomi.push.cf.a
    public cf a(Context context, ce ceVar, cf.b bVar, String str) {
        return new b(context, ceVar, bVar, str);
    }
}
