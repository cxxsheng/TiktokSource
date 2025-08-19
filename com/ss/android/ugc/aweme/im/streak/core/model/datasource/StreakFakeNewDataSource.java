package com.ss.android.ugc.aweme.im.streak.core.model.datasource;

import X.C15N7;
import X.C15NB;
import X.C15NJ;
import X.C792960Uwt;
import X.InterfaceC20430614qD;
import X.InterfaceC20582815Zf;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.streak.core.model.chain.DataSourcePriority;
import com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeControl;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS134S1000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class StreakFakeNewDataSource implements C15N7 {
    public static final StreakFakeNewDataSource LIZ = new StreakFakeNewDataSource();
    public static final CopyOnWriteArrayList<InterfaceC20430614qD> LIZIZ = new CopyOnWriteArrayList<>();
    public static C15N7 LIZJ;

    @Override // X.C15N7
    public final int getPriority() {
        return DataSourcePriority.FAKE_DATA_SOURCE.getPriority();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.im.streak.core.model.datasource.StreakFakeNewDataSource$1] */
    static {
        if (((C792960Uwt) ConsecutiveChatFakeControl.LIZIZ.getValue()).LIZIZ()) {
            C15NJ c15nj = C15NJ.LIZIZ;
            ?? r1 = new InterfaceC20582815Zf() { // from class: com.ss.android.ugc.aweme.im.streak.core.model.datasource.StreakFakeNewDataSource.1
                @Override // X.InterfaceC20582815Zf
                public final void LIZ(String cid) {
                    Intrinsics.checkNotNullParameter(cid, "cid");
                    ThreadExtensionKt.LIZ(new ALambdaS134S1000000_41(cid, 1));
                }
            };
            c15nj.getClass();
            c15nj.LIZ.LIZLLL(r1);
        }
    }

    @Override // X.C15N7
    public final void LIZIZ(C15N7 c15n7) {
        LIZJ = c15n7;
    }

    public static C15NB LIZJ(C15NB c15nb) {
        if (c15nb != null) {
            return c15nb;
        }
        return new C15NB(null, 0, null, 0, 0, null, null, null, null, null, null, null, null, null, null, 262143);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0194 A[PHI: r5
      0x0194: PHI (r5v6 X.0vTV) = (r5v5 X.0vTV), (r5v12 X.0vTV) binds: [B:88:0x0191, B:67:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0198 A[PHI: r3 r5
      0x0198: PHI (r3v11 java.util.Map<java.lang.String, java.lang.String>) = (r3v10 java.util.Map<java.lang.String, java.lang.String>), (r3v15 java.util.Map<java.lang.String, java.lang.String>) binds: [B:91:0x0195, B:70:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r5v7 X.0vTV) = (r5v6 X.0vTV), (r5v11 X.0vTV) binds: [B:91:0x0195, B:70:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019c A[PHI: r2 r3 r5
      0x019c: PHI (r2v12 X.0CVJ) = (r2v11 X.0CVJ), (r2v14 X.0CVJ) binds: [B:94:0x0199, B:73:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x019c: PHI (r3v12 java.util.Map<java.lang.String, java.lang.String>) = (r3v11 java.util.Map<java.lang.String, java.lang.String>), (r3v14 java.util.Map<java.lang.String, java.lang.String>) binds: [B:94:0x0199, B:73:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x019c: PHI (r5v8 X.0vTV) = (r5v7 X.0vTV), (r5v10 X.0vTV) binds: [B:94:0x0199, B:73:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C15N7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.bytedance.im.core.model.Conversation r39, X.C15N6 r40, kotlin.coroutines.Continuation<? super X.C15N6> r41) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.core.model.datasource.StreakFakeNewDataSource.LIZ(com.bytedance.im.core.model.Conversation, X.15N6, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
