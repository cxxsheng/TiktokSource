package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021500ca1;
import X.C1021790caU;
import X.C1022180cb7;
import X.C1D5G;
import X.C959260axd;
import X.C964830b6c;
import X.C972810bJU;
import X.InterfaceC972890bJc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeLinkVerifyOfLoginAB;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.ALambdaS11S2300000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes17.dex */
public final class MsgReachVerifier {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJFF(java.lang.String r10, X.C1013470cN4 r11) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier.LJFF(java.lang.String, X.0cN4):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C972810bJU LJ(int r2, X.InterfaceC1790950wb4 r3, java.lang.String r4) {
        /*
            r0 = 2
            if (r2 == r0) goto L12
            r0 = 3
            if (r2 != r0) goto L19
            if (r3 == 0) goto L19
            java.lang.String r1 = r3.LJ()
        Lc:
            X.0bJU r0 = new X.0bJU
            r0.<init>(r4, r2, r1)
            return r0
        L12:
            if (r3 == 0) goto L19
            java.lang.String r1 = r3.LIZLLL()
            goto Lc
        L19:
            r1 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier.LJ(int, X.0wb4, java.lang.String):X.0bJU");
    }

    public static String LIZ(AbstractC1021500ca1 abstractC1021500ca1, String str, C964830b6c c964830b6c) {
        Sequence sequenceAsSequence;
        Sequence map;
        IMsgReachClientFactory.LIZ.getClass();
        List list = (List) IMsgReachClientFactory.Companion.LIZIZ().get(str);
        Object obj = null;
        if (list == null || (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list)) == null || (map = SequencesKt___SequencesKt.map(sequenceAsSequence, new ALambdaS496S0200000_23(abstractC1021500ca1, c964830b6c, 52))) == null) {
            return null;
        }
        Iterator it = map.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }

    public static int LIZLLL(AbstractC1021500ca1 abstractC1021500ca1, int i, String style) {
        boolean zLIZIZ;
        C959260axd c959260axd = MsgReachOptimizeLinkVerifyOfLoginAB.LIZ;
        Intrinsics.checkNotNullParameter(style, "style");
        if (Intrinsics.areEqual(style, "badge")) {
            C959260axd c959260axd2 = (C959260axd) MsgReachOptimizeLinkVerifyOfLoginAB.LIZIZ.getValue();
            if (c959260axd2 == null) {
                c959260axd2 = MsgReachOptimizeLinkVerifyOfLoginAB.LIZ;
            }
            zLIZIZ = c959260axd2.LIZ();
        } else {
            if (!Intrinsics.areEqual(style, "bubble")) {
                return i;
            }
            C959260axd c959260axd3 = (C959260axd) MsgReachOptimizeLinkVerifyOfLoginAB.LIZIZ.getValue();
            if (c959260axd3 == null) {
                c959260axd3 = MsgReachOptimizeLinkVerifyOfLoginAB.LIZ;
            }
            zLIZIZ = c959260axd3.LIZIZ();
        }
        if (zLIZIZ && (abstractC1021500ca1 instanceof C1021790caU) && i == 7) {
            return 0;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.AbstractC1021500ca1 r17, java.lang.String r18, X.C1013470cN4 r19, kotlin.coroutines.Continuation<? super java.util.List<X.C972810bJU>> r20) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier.LIZIZ(X.0ca1, java.lang.String, X.0cN4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.AbstractC1021500ca1 r24, java.lang.String r25, X.C1013470cN4 r26, kotlin.coroutines.Continuation<? super java.util.List<X.C972810bJU>> r27) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier.LIZJ(X.0ca1, java.lang.String, X.0cN4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJII(AbstractC1021500ca1 abstractC1021500ca1, String str, String str2, C964830b6c c964830b6c, SuspendLambda suspendLambda) {
        InterfaceC972890bJc interfaceC972890bJc;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(suspendLambda));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyBubble ");
        sb.append(abstractC1021500ca1);
        sb.append(" in ");
        sb.append(str);
        sb.append(" of ");
        sb.append(str2);
        sb.append(" >>>");
        ALog.d("MsgReachVerifier", StringBuilderCache.release(sb));
        String strLIZ = LIZ(abstractC1021500ca1, str, c964830b6c);
        if (strLIZ != null) {
            C972810bJU c972810bJU = new C972810bJU(str2, 10, strLIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("verifyBubble ");
            sb2.append(abstractC1021500ca1);
            sb2.append(" in ");
            sb2.append(str);
            sb2.append(" of ");
            sb2.append(str2);
            sb2.append(" <<< result = ");
            sb2.append(c972810bJU);
            sb2.append(", detail:[clientResult = ");
            sb2.append(strLIZ);
            sb2.append(']');
            ALog.d("MsgReachVerifier", StringBuilderCache.release(sb2));
            Result.m1866constructorimpl(c972810bJU);
            safeContinuation.resumeWith(c972810bJU);
        } else {
            C1022180cb7 c1022180cb7 = new C1022180cb7(str, "气泡", 5);
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c1022180cb7.LIZIZ = str2;
            c1022180cb7.LIZLLL = false;
            try {
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility instanceof InterfaceC972890bJc) {
                    interfaceC972890bJc = (InterfaceC972890bJc) mPFHomeTabBubbleAbility;
                } else {
                    interfaceC972890bJc = null;
                }
                if (interfaceC972890bJc == null) {
                    C972810bJU c972810bJULJ = LJ(0, null, str2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("verifyBubble ");
                    sb3.append(abstractC1021500ca1);
                    sb3.append(" in ");
                    sb3.append(str);
                    sb3.append(" of ");
                    sb3.append(str2);
                    sb3.append(" <<< result = ");
                    sb3.append(c972810bJULJ);
                    sb3.append(", detail:[ability is null]");
                    ALog.d("MsgReachVerifier", StringBuilderCache.release(sb3));
                    Result.m1866constructorimpl(c972810bJULJ);
                    safeContinuation.resumeWith(c972810bJULJ);
                } else {
                    interfaceC972890bJc.Kn0(c1022180cb7, new ALambdaS11S2300000_23(this, (MsgReachVerifier) abstractC1021500ca1, (AbstractC1021500ca1) str2, str, (String) safeContinuation, (Continuation<? super C972810bJU>) 0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.MsgReachVerifier", "verifyBubble", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("MsgReachVerifier", "verifyBubble error: " + e.getMessage());
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(suspendLambda);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(final X.AbstractC1021500ca1 r23, final java.lang.String r24, final java.lang.String r25, final java.lang.Integer r26, X.C964830b6c r27, kotlin.coroutines.jvm.internal.SuspendLambda r28) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier.LJI(X.0ca1, java.lang.String, java.lang.String, java.lang.Integer, X.0b6c, kotlin.coroutines.jvm.internal.SuspendLambda):java.lang.Object");
    }
}
