package com.ss.android.ugc.aweme.memories.data.pastmemory;

import X.C0LCR;
import X.C1387660m6b;
import X.C1387670m6c;
import X.C676990QaE;
import X.InterfaceC1387650m6a;
import android.content.Context;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import java.util.HashMap;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LocalMemoryOffer implements InterfaceC1387650m6a<Memory.LocalMemory> {
    public final Context LIZ;
    public C676990QaE LIZIZ;
    public String LIZJ;
    public final HashMap<String, C1387670m6c> LIZLLL;

    @Override // X.InterfaceC1387650m6a
    public final void destroy() {
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC1387650m6a
    public final Long LIZIZ() {
        C0LCR.LIZ.getClass();
        return C1387660m6b.LIZ().LJ(this.LIZJ);
    }

    @Override // X.InterfaceC1387650m6a
    public final boolean hasMore() {
        C1387670m6c c1387670m6c = this.LIZLLL.get(this.LIZJ);
        if (c1387670m6c != null) {
            return c1387670m6c.LIZ;
        }
        return true;
    }

    @Override // X.InterfaceC1387650m6a
    public final Object LIZ(int i, ContinuationImpl continuationImpl) {
        return LIZJ(i, continuationImpl);
    }

    public LocalMemoryOffer(Context context, C676990QaE aggregationInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
        this.LIZ = context;
        this.LIZIZ = aggregationInfo;
        this.LIZJ = aggregationInfo.LJI;
        this.LIZLLL = new HashMap<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(int r19, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, ? extends java.util.List<com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory.LocalMemory>>> r20) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryOffer.LIZJ(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
