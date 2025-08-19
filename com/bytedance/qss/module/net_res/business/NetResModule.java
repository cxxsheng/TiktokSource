package com.bytedance.qss.module.net_res.business;

import X.AbstractC2337061GTl;
import X.C1G2G;
import X.C1G2H;
import X.C2337101GTp;
import X.C2337121GTr;
import X.C2337161GTv;
import X.InterfaceC1291880jc7;
import X.InterfaceC2337071GTm;
import X.InterfaceC856650XcK;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.logger.LLog;
import kotlin.Unit;

/* loaded from: classes48.dex */
public final class NetResModule extends AbstractC2337061GTl implements InterfaceC1291880jc7 {
    public static final C2337101GTp Companion = new Object() { // from class: X.1GTp
    };
    public boolean mIsInit;

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public InterfaceC856650XcK taskFactory() {
        return new InterfaceC856650XcK() { // from class: X.1GUR
            public final C827900WSz LIZ = new C827900WSz("NETRES", 1);

            @Override // X.C0WT5
            public final C827900WSz getProperty() {
                return this.LIZ;
            }

            @Override // X.InterfaceC856650XcK
            public final InterfaceC856670XcM LJFF() {
                final C827900WSz c827900WSz = this.LIZ;
                return new AbstractC2337221GUb(c827900WSz) { // from class: X.1GUZ
                    @Override // X.InterfaceC856680XcN
                    public final Unit run() {
                        LLog.LIZ("NetResTask", "NetResTask load success", new Object[0]);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public void install(int i) {
        super.install(i);
        LLog.LIZ("NetResModule", "NetResModule install", new Object[0]);
        this.mIsInit = true;
    }

    @Override // X.InterfaceC1291880jc7
    public void reportInfo(String str, String str2, String str3, long j, int i, String str4, String str5, String str6, String str7) {
        if (this.mIsInit) {
            C2337161GTv c2337161GTv = AbstractC2337061GTl.Companion;
            int sampleRate = getSampleRate();
            c2337161GTv.getClass();
            if (C2337161GTv.LIZ(sampleRate)) {
                C1G2H commonInfo = getCommonInfo();
                C1G2G c1g2g = new C1G2G();
                c1g2g.LJII("qss_network_res_monitor");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('-');
                sb.append(str2);
                c1g2g.LJI(StringBuilderCache.release(sb));
                c1g2g.LIZLLL = str;
                c1g2g.LJ = str2;
                c1g2g.LJFF = str3;
                c1g2g.LJIIJJI = Long.valueOf(i);
                c1g2g.LJIIL = Long.valueOf(j);
                c1g2g.LJI = str4;
                c1g2g.LJII = str5;
                c1g2g.LJIIIIZZ = str6;
                c1g2g.LJIIIZ = str7;
                c1g2g.LJ(commonInfo);
                InterfaceC2337071GTm interfaceC2337071GTm = C2337121GTr.LIZ;
                if (interfaceC2337071GTm != null) {
                    interfaceC2337071GTm.LIZLLL(c1g2g);
                }
            }
        }
    }
}
