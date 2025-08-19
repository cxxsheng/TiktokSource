package com.ss.android.ugc.aweme.memories.data.pastmemory;

import X.AbstractC1387470m6I;
import X.C1387620m6X;
import X.C676990QaE;
import X.InterfaceC1387650m6a;
import android.content.Context;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PastMemoryDataOfferManager extends AbstractC1387470m6I {
    public final Context LIZIZ;
    public final C676990QaE LIZJ;
    public final int LIZLLL;
    public final ConcurrentHashMap<InterfaceC1387650m6a<? extends Memory>, Boolean> LJ;
    public final ConcurrentHashMap<MemoryType, InterfaceC1387650m6a<? extends Memory>> LJFF;
    public volatile boolean LJI;
    public final boolean LJII;

    @Override // X.AbstractC1387470m6I
    public final void LJFF() {
        super.LJFF();
        this.LJI = false;
    }

    @Override // X.AbstractC1387470m6I
    public final boolean LIZIZ() {
        Iterator<InterfaceC1387650m6a<? extends Memory>> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1387650m6a<? extends Memory> next = it.next();
            if (Intrinsics.areEqual(this.LJ.get(next), Boolean.TRUE) && next.hasMore()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC1387470m6I
    public final boolean LIZJ(MemoryType memoryType) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(memoryType, "memoryType");
        InterfaceC1387650m6a<? extends Memory> interfaceC1387650m6a = this.LJFF.get(memoryType);
        if (interfaceC1387650m6a == null || (bool = this.LJ.get(interfaceC1387650m6a)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // X.AbstractC1387470m6I
    public final void LJ(List<? extends MemoryType> memoryTypes) {
        Intrinsics.checkNotNullParameter(memoryTypes, "memoryTypes");
        for (MemoryType memoryType : memoryTypes) {
            InterfaceC1387650m6a<? extends Memory> interfaceC1387650m6a = this.LJFF.get(memoryType);
            if (interfaceC1387650m6a != null) {
                this.LJ.put(interfaceC1387650m6a, Boolean.FALSE);
            }
            if (memoryType == MemoryType.LOCAL) {
                this.LJI = false;
            }
        }
    }

    @Override // X.AbstractC1387470m6I
    public final Long LJI(MemoryType memoryType) {
        Intrinsics.checkNotNullParameter(memoryType, "memoryType");
        InterfaceC1387650m6a<? extends Memory> interfaceC1387650m6a = this.LJFF.get(memoryType);
        if (interfaceC1387650m6a != null && Intrinsics.areEqual(this.LJ.get(interfaceC1387650m6a), Boolean.TRUE)) {
            return interfaceC1387650m6a.LIZIZ();
        }
        return 0L;
    }

    @Override // X.AbstractC1387470m6I
    public final void LIZ(List<? extends MemoryType> memoryTypes) {
        InterfaceC1387650m6a<? extends Memory> localMemoryOffer;
        Intrinsics.checkNotNullParameter(memoryTypes, "memoryTypes");
        for (MemoryType memoryType : memoryTypes) {
            InterfaceC1387650m6a<? extends Memory> interfaceC1387650m6a = this.LJFF.get(memoryType);
            if (interfaceC1387650m6a == null) {
                Intrinsics.checkNotNullParameter(memoryType, "memoryType");
                int i = C1387620m6X.LIZ[memoryType.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        localMemoryOffer = new AwemeMemoryOffer(this.LIZJ.LJIIL, this.LIZLLL);
                    }
                } else {
                    localMemoryOffer = new LocalMemoryOffer(this.LIZIZ, this.LIZJ);
                }
                this.LJ.put(localMemoryOffer, Boolean.TRUE);
                this.LJFF.put(memoryType, localMemoryOffer);
                this.LIZ.add(localMemoryOffer);
            } else {
                Boolean boolPut = this.LJ.put(interfaceC1387650m6a, Boolean.TRUE);
                if (boolPut == null || !boolPut.booleanValue()) {
                    interfaceC1387650m6a.destroy();
                    this.LIZ.remove(interfaceC1387650m6a);
                    this.LIZ.add(interfaceC1387650m6a);
                }
            }
        }
    }

    /* JADX WARN: Path cross not found for [B:44:0x0113, B:48:0x0131], limit reached: 77 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0183  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0179 -> B:12:0x0041). Please report as a decompilation issue!!! */
    @Override // X.AbstractC1387470m6I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r18, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, ? extends java.util.List<? extends com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory>>> r19) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public PastMemoryDataOfferManager(Context context, C676990QaE aggregationInfo, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
        this.LIZIZ = context;
        this.LIZJ = aggregationInfo;
        this.LIZLLL = i;
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentHashMap<>();
        this.LJII = true;
        LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new MemoryType[]{MemoryType.AWEME, MemoryType.LOCAL}));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryOffer r8, int r9, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, ? extends java.util.List<? extends com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory>>> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager$offerLocalMemory$1
            if (r0 == 0) goto L70
            r6 = r10
            com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager$offerLocalMemory$1 r6 = (com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager$offerLocalMemory$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L70
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 3
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L38
            if (r0 == r1) goto L7e
            if (r0 == r2) goto L82
            if (r0 != r3) goto L76
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager r2 = (com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager) r2
            kotlin.ResultKt.throwOnFailure(r5)
        L2c:
            kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl.LIZLLL
            com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl r1 = X.C1387290m60.LIZ()
            android.content.Context r0 = r2.LIZIZ
            r1.LJFF(r0)
        L37:
            return r5
        L38:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = r7.LJI
            if (r0 == 0) goto L48
            r6.label = r1
            java.lang.Object r5 = r8.LIZJ(r9, r6)
            if (r5 != r4) goto L37
            return r4
        L48:
            kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl.LIZLLL
            com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl r0 = X.C1387290m60.LIZ()
            r0.getClass()
            r0 = 0
            boolean r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl.LIZIZ(r0)
            if (r0 == 0) goto L61
            r6.label = r2
            java.lang.Object r5 = r7.LJII(r8, r9, r6)
            if (r5 != r4) goto L85
            return r4
        L61:
            r7.LJI = r1
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r5 = r8.LIZJ(r9, r6)
            if (r5 != r4) goto L6e
            return r4
        L6e:
            r2 = r7
            goto L2c
        L70:
            com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager$offerLocalMemory$1 r6 = new com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager$offerLocalMemory$1
            r6.<init>(r7, r10)
            goto L12
        L76:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L7e:
            kotlin.ResultKt.throwOnFailure(r5)
            return r5
        L82:
            kotlin.ResultKt.throwOnFailure(r5)
        L85:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager.LJIIIIZZ(com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryOffer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:15:0x004b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0128  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0098 -> B:13:0x003f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryOffer r14, int r15, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, ? extends java.util.List<? extends com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory>>> r16) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager.LJII(com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryOffer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
