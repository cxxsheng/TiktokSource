package com.bytedance.kmp.live.ug.livetab.skylight.operation.data;

import X.AbstractC385410Ex6;
import X.AbstractC385490ExE;
import X.C385420Ex7;
import X.C385430Ex8;
import X.C385450ExA;
import X.C385480ExD;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public final class OperationFlexDataUseCase extends AbstractC385410Ex6<C385420Ex7, FeedItem> {
    @Override // X.AbstractC385410Ex6
    public final Object LIZ(C385430Ex8<C385420Ex7> c385430Ex8, Continuation<? super AbstractC385490ExE<? extends C385420Ex7, ? extends FeedItem>> continuation) {
        int i = C385450ExA.LIZ[c385430Ex8.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                return new C385480ExD(c385430Ex8.LIZIZ, CollectionsKt__CollectionsKt.emptyList(), false);
            }
            return LIZIZ(c385430Ex8, continuation);
        }
        return LIZIZ(c385430Ex8, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C385430Ex8<X.C385420Ex7> r13, kotlin.coroutines.Continuation<? super X.AbstractC385490ExE<X.C385420Ex7, com.bytedance.kmp.live.bean.feed.FeedItem>> r14) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.operation.data.OperationFlexDataUseCase.LIZIZ(X.0Ex8, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
