package com.ss.android.ugc.aweme.memories.data.pastmemory;

import X.AbstractC1387470m6I;
import X.C1387630m6Y;
import X.C1387640m6Z;
import X.C676990QaE;
import X.InterfaceC1387650m6a;
import android.content.Context;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RangeDataOfferManager extends AbstractC1387470m6I {
    public final Context LIZIZ;
    public final C676990QaE LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final Map<MemoryType, C1387640m6Z> LJFF;

    @Override // X.AbstractC1387470m6I
    public final boolean LIZIZ() {
        Map<MemoryType, C1387640m6Z> offerDataManager = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(offerDataManager, "offerDataManager");
        for (Map.Entry<MemoryType, C1387640m6Z> entry : offerDataManager.entrySet()) {
            if (entry.getValue().LIZIZ && entry.getValue().LIZ.hasMore()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC1387470m6I
    public final void LJFF() {
        super.LJFF();
        Map<MemoryType, C1387640m6Z> offerDataManager = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(offerDataManager, "offerDataManager");
        Iterator<Map.Entry<MemoryType, C1387640m6Z>> it = offerDataManager.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ.destroy();
        }
    }

    @Override // X.AbstractC1387470m6I
    public final boolean LIZJ(MemoryType memoryType) {
        Intrinsics.checkNotNullParameter(memoryType, "memoryType");
        C1387640m6Z c1387640m6Z = this.LJFF.get(memoryType);
        if (c1387640m6Z != null) {
            return c1387640m6Z.LIZIZ;
        }
        return false;
    }

    @Override // X.AbstractC1387470m6I
    public final void LJ(List<? extends MemoryType> memoryTypes) {
        Intrinsics.checkNotNullParameter(memoryTypes, "memoryTypes");
        Map<MemoryType, C1387640m6Z> offerDataManager = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(offerDataManager, "offerDataManager");
        for (Map.Entry<MemoryType, C1387640m6Z> entry : offerDataManager.entrySet()) {
            if (memoryTypes.contains(entry.getKey())) {
                entry.getValue().LIZ.destroy();
                entry.getValue().LIZIZ = false;
            }
        }
    }

    @Override // X.AbstractC1387470m6I
    public final Long LJI(MemoryType memoryType) {
        Intrinsics.checkNotNullParameter(memoryType, "memoryType");
        C1387640m6Z c1387640m6Z = this.LJFF.get(memoryType);
        if (c1387640m6Z != null && c1387640m6Z.LIZIZ) {
            return c1387640m6Z.LIZ.LIZIZ();
        }
        return 0L;
    }

    @Override // X.AbstractC1387470m6I
    public final void LIZ(List<? extends MemoryType> memoryTypes) {
        InterfaceC1387650m6a localMemoryOffer;
        Intrinsics.checkNotNullParameter(memoryTypes, "memoryTypes");
        for (MemoryType memoryType : memoryTypes) {
            C1387640m6Z c1387640m6Z = this.LJFF.get(memoryType);
            if (c1387640m6Z == null) {
                Intrinsics.checkNotNullParameter(memoryType, "memoryType");
                int i = C1387630m6Y.LIZ[memoryType.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        localMemoryOffer = new AwemeMemoryOffer(this.LIZJ.LJIIL, this.LIZLLL);
                    }
                } else {
                    localMemoryOffer = new LocalMemoryOffer(this.LIZIZ, this.LIZJ);
                }
                Map<MemoryType, C1387640m6Z> offerDataManager = this.LJFF;
                Intrinsics.checkNotNullExpressionValue(offerDataManager, "offerDataManager");
                offerDataManager.put(memoryType, new C1387640m6Z(localMemoryOffer));
            } else {
                c1387640m6Z.LIZIZ = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0182 -> B:12:0x0049). Please report as a decompilation issue!!! */
    @Override // X.AbstractC1387470m6I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r19, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, ? extends java.util.List<? extends com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory>>> r20) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.RangeDataOfferManager.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public RangeDataOfferManager(Context context, C676990QaE aggregationInfo, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
        this.LIZIZ = context;
        this.LIZJ = aggregationInfo;
        this.LIZLLL = i;
        this.LJ = true;
        this.LJFF = Collections.synchronizedMap(new LinkedHashMap());
        LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new MemoryType[]{MemoryType.AWEME, MemoryType.LOCAL}));
    }
}
