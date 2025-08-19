package com.ss.android.ugc.aweme.comment.util;

import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class VideoReplyHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(220));
    public static final Map<String, PublishMobParam> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r4) {
        /*
            r3 = 1
            r2 = 0
            if (r4 == 0) goto L35
            boolean r0 = X.C1052020dNF.LJIILJJIL(r4)
            if (r0 != 0) goto Lb
            return r2
        Lb:
            T r1 = r4.LIZJ
            boolean r0 = r1 instanceof X.C1052040dNH
            if (r0 == 0) goto L24
            X.0dNH r1 = (X.C1052040dNH) r1
            if (r1 == 0) goto L33
            boolean r0 = r1.LIZLLL
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L1b:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L35
            return r2
        L24:
            boolean r0 = r1 instanceof X.C1052030dNG
            if (r0 == 0) goto L33
            X.0dNG r1 = (X.C1052030dNG) r1
            if (r1 == 0) goto L33
            boolean r0 = r1.LJFF
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            goto L1b
        L33:
            r1 = 0
            goto L1b
        L35:
            boolean r0 = X.C1047100dFJ.LJII(r4)
            if (r0 == 0) goto L3c
            return r2
        L3c:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentVideoReplyExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4b
            return r2
        L4b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.util.VideoReplyHelper.LIZ(com.ss.android.ugc.aweme.comment.root.CommentRoot):boolean");
    }
}
