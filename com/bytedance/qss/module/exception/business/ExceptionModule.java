package com.bytedance.qss.module.exception.business;

import X.AbstractC2337061GTl;
import X.C1G2G;
import X.C1G2H;
import X.C2337081GTn;
import X.C2337121GTr;
import X.C2337161GTv;
import X.InterfaceC1236280iAR;
import X.InterfaceC2337071GTm;
import X.InterfaceC856650XcK;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.logger.LLog;
import com.bytedance.qss.module.exception.business.ExceptionTask;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ExceptionModule extends AbstractC2337061GTl implements InterfaceC1236280iAR {
    public static final C2337081GTn Companion = new Object() { // from class: X.1GTn
    };
    public boolean mIsInit;

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public InterfaceC856650XcK taskFactory() {
        return new InterfaceC856650XcK() { // from class: X.1GUP
            public final C827900WSz LIZ = new C827900WSz("EXCEPTION", 1);

            @Override // X.C0WT5
            public final C827900WSz getProperty() {
                return this.LIZ;
            }

            @Override // X.InterfaceC856650XcK
            public final InterfaceC856670XcM LJFF() {
                return new ExceptionTask(this.LIZ);
            }
        };
    }

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public void install(int i) {
        super.install(i);
        LLog.LIZ("ExceptionModule", "ExceptionModule install", new Object[0]);
        this.mIsInit = true;
    }

    @Override // X.InterfaceC1236280iAR
    public void reportInfo(String str, String str2, String str3, Throwable th, String str4) {
        if (this.mIsInit) {
            C2337161GTv c2337161GTv = AbstractC2337061GTl.Companion;
            int sampleRate = getSampleRate();
            c2337161GTv.getClass();
            if (C2337161GTv.LIZ(sampleRate)) {
                C1G2H commonInfo = getCommonInfo();
                C1G2G c1g2g = new C1G2G();
                c1g2g.LJII("qss_exception");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('-');
                sb.append(str2);
                sb.append('-');
                sb.append(str3);
                c1g2g.LJI(StringBuilderCache.release(sb));
                c1g2g.LIZLLL = str;
                c1g2g.LJ = str2;
                c1g2g.LJFF = str3;
                c1g2g.LJI = str4;
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                if (th != null) {
                    th.printStackTrace(printWriter);
                }
                String string = stringWriter.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "sw.toString()");
                c1g2g.LJFF(string);
                c1g2g.LJ(commonInfo);
                InterfaceC2337071GTm interfaceC2337071GTm = C2337121GTr.LIZ;
                if (interfaceC2337071GTm != null) {
                    interfaceC2337071GTm.LIZLLL(c1g2g);
                }
            }
        }
    }
}
