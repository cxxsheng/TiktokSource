package com.ss.android.ugc.aweme.utils.base;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface NormalRequestAction<T> {
    Unit Hr();

    Object Qr0(T t2, Continuation<? super Unit> continuation);

    Object pv(Object obj, Continuation<? super Unit> continuation);

    public static final class DefaultImpls {
        /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static <T> java.lang.Object LIZ(com.ss.android.ugc.aweme.utils.base.NormalRequestAction<T> r5, java.lang.Object r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.utils.base.NormalRequestAction$doNormalRequestAny$1
                if (r0 == 0) goto L2a
                r4 = r7
                com.ss.android.ugc.aweme.utils.base.NormalRequestAction$doNormalRequestAny$1 r4 = (com.ss.android.ugc.aweme.utils.base.NormalRequestAction$doNormalRequestAny$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L2a
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r3 = r4.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r0 = 1
                if (r1 == 0) goto L39
                if (r1 == r0) goto L4a
                r0 = 2
                if (r1 == r0) goto L30
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2a:
                com.ss.android.ugc.aweme.utils.base.NormalRequestAction$doNormalRequestAny$1 r4 = new com.ss.android.ugc.aweme.utils.base.NormalRequestAction$doNormalRequestAny$1
                r4.<init>(r7)
                goto L12
            L30:
                kotlin.ResultKt.throwOnFailure(r3)
                kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
                r0.<init>()
                throw r0
            L39:
                kotlin.ResultKt.throwOnFailure(r3)
                if (r6 != 0) goto L41
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L41:
                r4.label = r0
                java.lang.Object r0 = r5.Qr0(r6, r4)
                if (r0 != r2) goto L4d
                return r2
            L4a:
                kotlin.ResultKt.throwOnFailure(r3)
            L4d:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.base.NormalRequestAction.DefaultImpls.LIZ(com.ss.android.ugc.aweme.utils.base.NormalRequestAction, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
