package com.ss.android.ugc.aweme.im.streak.fake.ext;

import X.C15NO;
import X.C15ZZ;
import X.C1737530vCu;
import X.C1749990vX0;
import X.C20582415Zb;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes38.dex */
public final class FakeExtKt {
    public static final String LIZLLL(long j) {
        TimeZone timeZone = TimeZone.getTimeZone("Asia/Shanghai");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        String str = simpleDateFormat.format(new Date(j * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static C20582415Zb LIZJ(List list) {
        boolean z;
        Object next;
        long jLIZJ = C1737530vCu.LIZJ();
        if (list == null) {
            return C15ZZ.LIZ;
        }
        Iterator it = list.iterator();
        while (true) {
            z = true;
            if (it.hasNext()) {
                next = it.next();
                C15NO c15no = (C15NO) next;
                if (C1749990vX0.LIZJ(c15no.LJII()) <= jLIZJ && jLIZJ <= C1749990vX0.LIZJ(c15no.LIZIZ())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C15NO c15no2 = (C15NO) next;
        if (c15no2 == null) {
            return C15ZZ.LIZ;
        }
        if (list.indexOf(c15no2) != 0) {
            z = false;
        }
        return LJFF(c15no2, z);
    }

    public static final Object LIZIZ(String str, Continuation<? super Conversation> continuation) {
        Object objLIZIZ = null;
        if (str != null) {
            if (str.length() > 0 && Intrinsics.areEqual(str, (Object) null)) {
                return null;
            }
            objLIZIZ = ConversationUtilKt.LIZIZ(str, continuation);
            if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZIZ;
            }
        }
        return objLIZIZ;
    }

    public static final <T> void LJ(CancellableContinuation<? super T> cancellableContinuation, T t2) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        if (cancellableContinuation.isActive()) {
            Result.m1866constructorimpl(t2);
            cancellableContinuation.resumeWith(t2);
        }
    }

    public static final C20582415Zb LJFF(C15NO c15no, boolean z) {
        Intrinsics.checkNotNullParameter(c15no, "<this>");
        int iLJIIIIZZ = c15no.LJIIIIZZ();
        int iLJFF = c15no.LJFF();
        String strLIZJ = c15no.LIZJ();
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLJIIIZ = c15no.LJIIIZ();
        if (strLJIIIZ != null) {
            str = strLJIIIZ;
        }
        return new C20582415Zb(iLJIIIIZZ, strLIZJ, iLJFF, c15no.LJ(), z, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt$fakeLogI$1
            if (r0 == 0) goto La5
            r6 = r9
            com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt$fakeLogI$1 r6 = (com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt$fakeLogI$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La5
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r0 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r4 = 0
            r7 = 2
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 == r3) goto L66
            if (r1 != r7) goto Lac
            java.lang.Object r3 = r6.L$1
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = (com.ss.android.ugc.aweme.im.service.utils.IMModuleTag) r2
            kotlin.ResultKt.throwOnFailure(r0)
        L2e:
            java.lang.String r0 = (java.lang.String) r0
            r1 = 24
            X.C1749990vX0.LIZ(r2, r3, r0, r4, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CONSECUTIVE_CHAT
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r0 = "Streak_Fake("
            r1.append(r0)
            r6.L$0 = r8
            r6.L$1 = r2
            r6.L$2 = r1
            r6.label = r3
            kotlinx.coroutines.CoroutineScope r0 = X.C395560FWd.LIZ
            kotlin.coroutines.CoroutineContext r3 = r6.getContext()
            X.15Za r0 = X.C15ZY.c
            kotlin.coroutines.CoroutineContext$Element r0 = r3.get(r0)
            X.15ZY r0 = (X.C15ZY) r0
            if (r0 == 0) goto L64
            java.lang.String r0 = r0.b
        L61:
            if (r0 != r5) goto L75
            return r5
        L64:
            r0 = r4
            goto L61
        L66:
            java.lang.Object r1 = r6.L$2
            java.lang.StringBuilder r1 = (java.lang.StringBuilder) r1
            java.lang.Object r2 = r6.L$1
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = (com.ss.android.ugc.aweme.im.service.utils.IMModuleTag) r2
            java.lang.Object r8 = r6.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r0)
        L75:
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = ") "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r3 = r1.toString()
            r6.L$0 = r2
            r6.L$1 = r3
            r6.L$2 = r4
            r6.label = r7
            kotlinx.coroutines.CoroutineScope r0 = X.C395560FWd.LIZ
            kotlin.coroutines.CoroutineContext r1 = r6.getContext()
            X.15Za r0 = X.C15ZY.c
            kotlin.coroutines.CoroutineContext$Element r0 = r1.get(r0)
            X.15ZY r0 = (X.C15ZY) r0
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.a
        La0:
            if (r0 != r5) goto L2e
            return r5
        La3:
            r0 = r4
            goto La0
        La5:
            com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt$fakeLogI$1 r6 = new com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt$fakeLogI$1
            r6.<init>(r9)
            goto L12
        Lac:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
