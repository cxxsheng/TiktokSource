package com.xiaomi.push.service;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.AuthorBox;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.cb;
import com.xiaomi.push.cf;
import com.xiaomi.push.da;
import com.xiaomi.push.eh;
import com.xiaomi.push.eo;
import com.xiaomi.push.eq;
import com.xiaomi.push.fa;
import com.xiaomi.push.fk;
import com.xiaomi.push.fl;
import com.xiaomi.push.fm;
import com.xiaomi.push.fn;
import com.xiaomi.push.fy;
import com.xiaomi.push.service.am;
import java.util.Date;

/* loaded from: classes3.dex */
public class ak {
    public XMPushService a;

    public ak(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    private void a(fk fkVar) {
        String strC = fkVar.c();
        if (!TextUtils.isEmpty(strC)) {
            String[] strArrSplit = strC.split(";");
            cb cbVarA = cf.a().a(fa.a(), false);
            if (cbVarA != null && strArrSplit.length > 0) {
                cbVarA.a(strArrSplit);
                this.a.a(20, (Exception) null);
                this.a.a(true);
            }
        }
    }

    private void b(fn fnVar) {
        am.b bVarA;
        String strL = fnVar.l();
        String strK = fnVar.k();
        if (!TextUtils.isEmpty(strL) && !TextUtils.isEmpty(strK) && (bVarA = am.a().a(strK, strL)) != null) {
            fy.a(this.a, bVarA.f1034a, fy.a(fnVar.mo1505a()), true, true, System.currentTimeMillis());
        }
    }

    private void c(eq eqVar) {
        am.b bVarA;
        String strG = eqVar.g();
        String string = Integer.toString(eqVar.a());
        if (!TextUtils.isEmpty(strG) && !TextUtils.isEmpty(string) && (bVarA = am.a().a(string, strG)) != null) {
            fy.a(this.a, bVarA.f1034a, eqVar.c(), true, true, System.currentTimeMillis());
        }
    }

    public void a(eq eqVar) {
        if (5 != eqVar.a()) {
            c(eqVar);
        }
        try {
            b(eqVar);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle Blob chid = ");
            sb.append(eqVar.a());
            sb.append(" cmd = ");
            sb.append(eqVar.m1464a());
            sb.append(" packetid = ");
            sb.append(eqVar.e());
            sb.append(" failure ");
            com.xiaomi.channel.commonutils.logger.b.a(StringBuilderCache.release(sb), e);
        }
    }

    public void a(fn fnVar) {
        if (!"5".equals(fnVar.k())) {
            b(fnVar);
        }
        String strK = fnVar.k();
        if (TextUtils.isEmpty(strK)) {
            strK = ProfileManager.VERSION;
            fnVar.l(ProfileManager.VERSION);
        }
        if (strK.equals("0")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Received wrong packet with chid = 0 : ");
            sb.append(fnVar.mo1505a());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
        if (fnVar instanceof fl) {
            fk fkVarA = fnVar.a("kick");
            if (fkVarA != null) {
                String strL = fnVar.l();
                String strA = fkVarA.a("type");
                String strA2 = fkVarA.a(MiPushCommandMessage.KEY_REASON);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("kicked by server, chid=");
                sb2.append(strK);
                sb2.append(" res=");
                sb2.append(am.b.a(strL));
                sb2.append(" type=");
                sb2.append(strA);
                sb2.append(" reason=");
                sb2.append(strA2);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                if ("wait".equals(strA)) {
                    am.b bVarA = am.a().a(strK, strL);
                    if (bVarA != null) {
                        this.a.a(bVarA);
                        bVarA.a(am.c.unbind, 3, 0, strA2, strA);
                        return;
                    }
                    return;
                }
                this.a.a(strK, strL, 3, strA2, strA);
                am.a().m1776a(strK, strL);
                return;
            }
        } else if (fnVar instanceof fm) {
            fm fmVar = (fm) fnVar;
            if ("redir".equals(fmVar.b())) {
                fk fkVarA2 = fmVar.a("hosts");
                if (fkVarA2 != null) {
                    a(fkVarA2);
                    return;
                }
                return;
            }
        }
        this.a.m1744b().a(this.a, strK, fnVar);
    }

    public void b(eq eqVar) throws com.xiaomi.push.d {
        String strM1464a = eqVar.m1464a();
        if (eqVar.a() != 0) {
            String string = Integer.toString(eqVar.a());
            if ("SECMSG".equals(eqVar.m1464a())) {
                if (!eqVar.m1467a()) {
                    this.a.m1744b().a(this.a, string, eqVar);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Recv SECMSG errCode = ");
                sb.append(eqVar.b());
                sb.append(" errStr = ");
                sb.append(eqVar.m1474c());
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                return;
            }
            if ("BIND".equals(strM1464a)) {
                Cdo.d dVarA = Cdo.d.a(eqVar.m1468a());
                String strG = eqVar.g();
                am.b bVarA = am.a().a(string, strG);
                if (bVarA == null) {
                    return;
                }
                if (dVarA.m1385a()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SMACK: channel bind succeeded, chid=");
                    sb2.append(eqVar.a());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                    bVarA.a(am.c.binded, 1, 0, (String) null, (String) null);
                    return;
                }
                String strM1384a = dVarA.m1384a();
                if (AuthorBox.TYPE.equals(strM1384a)) {
                    if ("invalid-sig".equals(dVarA.m1386b())) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("SMACK: bind error invalid-sig token = ");
                        sb3.append(bVarA.c);
                        sb3.append(" sec = ");
                        sb3.append(bVarA.h);
                        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb3));
                        eo.a(0, eh.BIND_INVALID_SIG.a(), 1, null, 0);
                    }
                    bVarA.a(am.c.unbind, 1, 5, dVarA.m1386b(), strM1384a);
                    am.a().m1776a(string, strG);
                } else if ("cancel".equals(strM1384a)) {
                    bVarA.a(am.c.unbind, 1, 7, dVarA.m1386b(), strM1384a);
                    am.a().m1776a(string, strG);
                } else if ("wait".equals(strM1384a)) {
                    this.a.a(bVarA);
                    bVarA.a(am.c.unbind, 1, 7, dVarA.m1386b(), strM1384a);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SMACK: channel bind failed, chid=");
                sb4.append(string);
                sb4.append(" reason=");
                sb4.append(dVarA.m1386b());
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb4));
                return;
            }
            if (!"KICK".equals(strM1464a)) {
                return;
            }
            Cdo.g gVarA = Cdo.g.a(eqVar.m1468a());
            String strG2 = eqVar.g();
            String strM1409a = gVarA.m1409a();
            String strM1411b = gVarA.m1411b();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("kicked by server, chid=");
            sb5.append(string);
            sb5.append(" res= ");
            sb5.append(am.b.a(strG2));
            sb5.append(" type=");
            sb5.append(strM1409a);
            sb5.append(" reason=");
            sb5.append(strM1411b);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb5));
            if ("wait".equals(strM1409a)) {
                am.b bVarA2 = am.a().a(string, strG2);
                if (bVarA2 == null) {
                    return;
                }
                this.a.a(bVarA2);
                bVarA2.a(am.c.unbind, 3, 0, strM1411b, strM1409a);
                return;
            }
            this.a.a(string, strG2, 3, strM1411b, strM1409a);
            am.a().m1776a(string, strG2);
            return;
        }
        if ("PING".equals(strM1464a)) {
            byte[] bArrM1468a = eqVar.m1468a();
            if (bArrM1468a != null && bArrM1468a.length > 0) {
                Cdo.j jVarA = Cdo.j.a(bArrM1468a);
                if (jVarA.m1422b()) {
                    ax.a().a(jVarA.m1420a());
                }
            }
            if (!"com.xiaomi.xmsf".equals(this.a.getPackageName())) {
                this.a.m1741a();
            }
            if (ProfileManager.VERSION.equals(eqVar.e())) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("received a server ping");
            } else {
                eo.b();
            }
            this.a.m1745b();
            return;
        }
        if ("SYNC".equals(strM1464a)) {
            if ("CONF".equals(eqVar.m1471b())) {
                ax.a().a(Cdo.b.a(eqVar.m1468a()));
                return;
            }
            if (TextUtils.equals("U", eqVar.m1471b())) {
                Cdo.k kVarA = Cdo.k.a(eqVar.m1468a());
                da.a(this.a).a(kVarA.m1424a(), kVarA.m1427b(), new Date(kVarA.m1423a()), new Date(kVarA.m1426b()), kVarA.c() * 1024, kVarA.e());
                eq eqVar2 = new eq();
                eqVar2.a(0);
                eqVar2.a(eqVar.m1464a(), "UCA");
                eqVar2.a(eqVar.e());
                XMPushService xMPushService = this.a;
                xMPushService.a(new aw(xMPushService, eqVar2));
                return;
            }
            if (!TextUtils.equals("P", eqVar.m1471b())) {
                return;
            }
            Cdo.i iVarA = Cdo.i.a(eqVar.m1468a());
            eq eqVar3 = new eq();
            eqVar3.a(0);
            eqVar3.a(eqVar.m1464a(), "PCA");
            eqVar3.a(eqVar.e());
            Cdo.i iVar = new Cdo.i();
            if (iVarA.m1418a()) {
                iVar.a(iVarA.m1417a());
            }
            eqVar3.a(iVar.m1448a(), (String) null);
            XMPushService xMPushService2 = this.a;
            xMPushService2.a(new aw(xMPushService2, eqVar3));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("ACK msgP: id = ");
            sb6.append(eqVar.e());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb6));
            return;
        }
        if (!"NOTIFY".equals(eqVar.m1464a())) {
            return;
        }
        Cdo.h hVarA = Cdo.h.a(eqVar.m1468a());
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("notify by server err = ");
        sb7.append(hVarA.c());
        sb7.append(" desc = ");
        sb7.append(hVarA.m1414a());
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb7));
    }
}
