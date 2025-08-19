package com.bytedance.qss.module.toast.business;

import X.AbstractC2337061GTl;
import X.C1G2G;
import X.C1G2H;
import X.C1GU0;
import X.C2337111GTq;
import X.C2337121GTr;
import X.C2337161GTv;
import X.InterfaceC2337071GTm;
import X.InterfaceC856650XcK;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.logger.LLog;
import kotlin.Unit;

/* loaded from: classes48.dex */
public final class ToastModule extends AbstractC2337061GTl implements C1GU0 {
    public static final C2337111GTq Companion = new Object() { // from class: X.1GTq
    };
    public boolean mIsInit;

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public InterfaceC856650XcK taskFactory() {
        return new InterfaceC856650XcK() { // from class: X.1GUS
            public final C827900WSz LIZ = new C827900WSz("TOAST", 1);

            @Override // X.C0WT5
            public final C827900WSz getProperty() {
                return this.LIZ;
            }

            @Override // X.InterfaceC856650XcK
            public final InterfaceC856670XcM LJFF() {
                final C827900WSz c827900WSz = this.LIZ;
                return new AbstractC2337221GUb(c827900WSz) { // from class: X.1GUa
                    @Override // X.InterfaceC856680XcN
                    public final Unit run() {
                        LLog.LIZ("ToastTask", "ToastTask load success", new Object[0]);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public void install(int i) {
        super.install(i);
        LLog.LIZ("ToastModule", "ToastModule install", new Object[0]);
        this.mIsInit = true;
    }

    @Override // X.C1GU0
    public void reportInfo(String str, int i, String str2) {
        if (this.mIsInit) {
            C2337161GTv c2337161GTv = AbstractC2337061GTl.Companion;
            int sampleRate = getSampleRate();
            c2337161GTv.getClass();
            if (C2337161GTv.LIZ(sampleRate)) {
                C1G2H commonInfo = getCommonInfo();
                C1G2G c1g2g = new C1G2G();
                c1g2g.LJII("qss_toast");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(commonInfo.LIZ());
                sb.append('-');
                sb.append(str2);
                c1g2g.LJI(StringBuilderCache.release(sb));
                c1g2g.LIZLLL = str;
                c1g2g.LJ = str2;
                c1g2g.LJIIJJI = Long.valueOf(i);
                c1g2g.LJ(commonInfo);
                InterfaceC2337071GTm interfaceC2337071GTm = C2337121GTr.LIZ;
                if (interfaceC2337071GTm != null) {
                    interfaceC2337071GTm.LIZLLL(c1g2g);
                }
            }
        }
    }
}
