package com.xiaomi.push;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.ez;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* loaded from: classes3.dex */
public class ey implements fi {
    public static boolean a;

    /* renamed from: a, reason: collision with other field name */
    public ez f521a;

    /* renamed from: a, reason: collision with other field name */
    public SimpleDateFormat f524a = new SimpleDateFormat("hh:mm:ss aaa");

    /* renamed from: a, reason: collision with other field name */
    public a f520a = null;
    public a b = null;

    /* renamed from: a, reason: collision with other field name */
    public fc f522a = null;

    /* renamed from: a, reason: collision with other field name */
    public final String f523a = "[Slim] ";

    private void a() {
        this.f520a = new a(true);
        this.b = new a(false);
        ez ezVar = this.f521a;
        a aVar = this.f520a;
        ezVar.a(aVar, aVar);
        ez ezVar2 = this.f521a;
        a aVar2 = this.b;
        ezVar2.b(aVar2, aVar2);
        this.f522a = new fc() { // from class: com.xiaomi.push.ey.1
            @Override // com.xiaomi.push.fc
            public void b(ez ezVar3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Slim] ");
                sb.append(ey.this.f524a.format(new Date()));
                sb.append(" Connection reconnected (");
                sb.append(ey.this.f521a.hashCode());
                sb.append(")");
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            }

            @Override // com.xiaomi.push.fc
            public void a(ez ezVar3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Slim] ");
                sb.append(ey.this.f524a.format(new Date()));
                sb.append(" Connection started (");
                sb.append(ey.this.f521a.hashCode());
                sb.append(")");
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            }

            @Override // com.xiaomi.push.fc
            public void a(ez ezVar3, Exception exc) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Slim] ");
                sb.append(ey.this.f524a.format(new Date()));
                sb.append(" Reconnection failed due to an exception (");
                sb.append(ey.this.f521a.hashCode());
                sb.append(")");
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
            }

            @Override // com.xiaomi.push.fc
            public void a(ez ezVar3, int i, Exception exc) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Slim] ");
                sb.append(ey.this.f524a.format(new Date()));
                sb.append(" Connection closed (");
                sb.append(ey.this.f521a.hashCode());
                sb.append(")");
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            }
        };
    }

    public ey(ez ezVar) {
        this.f521a = ezVar;
        a();
    }

    public class a implements fe, fj {

        /* renamed from: a, reason: collision with other field name */
        public String f525a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f526a;

        @Override // com.xiaomi.push.fj
        /* renamed from: a */
        public boolean mo1314a(fn fnVar) {
            return true;
        }

        @Override // com.xiaomi.push.fe
        public void a(fn fnVar) {
            if (ey.a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Slim] ");
                sb.append(ey.this.f524a.format(new Date()));
                sb.append(this.f525a);
                sb.append(" PKT ");
                sb.append(fnVar.mo1505a());
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Slim] ");
            sb2.append(ey.this.f524a.format(new Date()));
            sb2.append(this.f525a);
            sb2.append(" PKT [");
            sb2.append(fnVar.k());
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(fnVar.j());
            sb2.append("]");
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb2));
        }

        @Override // com.xiaomi.push.fe
        public void a(eq eqVar) throws NumberFormatException {
            eq eqVar2;
            if (ey.a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Slim] ");
                sb.append(ey.this.f524a.format(new Date()));
                sb.append(this.f525a);
                sb.append(eqVar.toString());
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Slim] ");
                sb2.append(ey.this.f524a.format(new Date()));
                sb2.append(this.f525a);
                sb2.append(" Blob [");
                sb2.append(eqVar.m1464a());
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(eqVar.a());
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(com.xiaomi.push.service.aj.a(eqVar.e()));
                sb2.append("]");
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb2));
            }
            if (eqVar.a() == 99999) {
                String strM1464a = eqVar.m1464a();
                if (!this.f526a) {
                    if ("BIND".equals(strM1464a)) {
                        com.xiaomi.channel.commonutils.logger.b.m1119a("build binded result for loopback.");
                        Cdo.d dVar = new Cdo.d();
                        dVar.a(true);
                        dVar.c("login success.");
                        dVar.b("success");
                        dVar.a("success");
                        eqVar2 = new eq();
                        eqVar2.a(dVar.m1448a(), (String) null);
                        eqVar2.a((short) 2);
                        eqVar2.a(99999);
                        eqVar2.a("BIND", (String) null);
                        eqVar2.a(eqVar.e());
                        eqVar2.b((String) null);
                        eqVar2.c(eqVar.g());
                    } else if (!"UBND".equals(strM1464a) && "SECMSG".equals(strM1464a)) {
                        eqVar2 = new eq();
                        eqVar2.a(99999);
                        eqVar2.a("SECMSG", (String) null);
                        eqVar2.c(eqVar.g());
                        eqVar2.a(eqVar.e());
                        eqVar2.a(eqVar.m1466a());
                        eqVar2.b(eqVar.f());
                        eqVar2.a(eqVar.m1469a(com.xiaomi.push.service.am.a().a(String.valueOf(99999), eqVar.g()).h), (String) null);
                    } else {
                        return;
                    }
                    for (Map.Entry<fe, ez.a> entry : ey.this.f521a.m1489a().entrySet()) {
                        if (ey.this.f520a != entry.getKey()) {
                            entry.getValue().a(eqVar2);
                        }
                    }
                }
            }
        }

        public a(boolean z) {
            String str;
            this.f526a = z;
            if (z) {
                str = " RCV ";
            } else {
                str = " Sent ";
            }
            this.f525a = str;
        }
    }
}
