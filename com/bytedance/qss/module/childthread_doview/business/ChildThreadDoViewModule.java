package com.bytedance.qss.module.childthread_doview.business;

import X.AbstractC2337061GTl;
import X.C1G2G;
import X.C1G2H;
import X.C2337051GTk;
import X.C2337121GTr;
import X.C2337161GTv;
import X.InterfaceC1236270iAQ;
import X.InterfaceC2337071GTm;
import X.InterfaceC856650XcK;
import com.bytedance.qss.logger.LLog;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes48.dex */
public final class ChildThreadDoViewModule extends AbstractC2337061GTl implements InterfaceC1236270iAQ {
    public static final C2337051GTk Companion = new Object() { // from class: X.1GTk
    };
    public static List<String> momentList = CollectionsKt__CollectionsKt.mutableListOf("SafeView", "SafeRequestLayoutFrameLayout");
    public boolean mIsInit;

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public InterfaceC856650XcK taskFactory() {
        return new InterfaceC856650XcK() { // from class: X.1GUN
            public final C827900WSz LIZ = new C827900WSz("ChildThreadDoView", 1);

            @Override // X.C0WT5
            public final C827900WSz getProperty() {
                return this.LIZ;
            }

            @Override // X.InterfaceC856650XcK
            public final InterfaceC856670XcM LJFF() {
                final C827900WSz c827900WSz = this.LIZ;
                return new AbstractC2337221GUb(c827900WSz) { // from class: X.1GUV
                    @Override // X.InterfaceC856680XcN
                    public final Unit run() {
                        LLog.LIZ("ChildThreadDoView", "ChildThreadDoViewTask load success", new Object[0]);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public void install(int i) {
        super.install(i);
        LLog.LIZ("ChildThreadDoViewModule", "ChildThreadDoViewModule install", new Object[0]);
        this.mIsInit = true;
    }

    @Override // X.InterfaceC1236270iAQ
    public void reportInfo(String str, String str2) {
        if (this.mIsInit && momentList.contains(str)) {
            C2337161GTv c2337161GTv = AbstractC2337061GTl.Companion;
            int sampleRate = getSampleRate();
            c2337161GTv.getClass();
            if (C2337161GTv.LIZ(sampleRate)) {
                C1G2H commonInfo = getCommonInfo();
                C1G2G c1g2g = new C1G2G();
                c1g2g.LJII("qss_child_thread_do_view");
                c1g2g.LJ(commonInfo);
                c1g2g.LIZLLL = str2;
                c1g2g.LJ = str;
                InterfaceC2337071GTm interfaceC2337071GTm = C2337121GTr.LIZ;
                if (interfaceC2337071GTm != null) {
                    interfaceC2337071GTm.LIZLLL(c1g2g);
                }
            }
        }
    }
}
