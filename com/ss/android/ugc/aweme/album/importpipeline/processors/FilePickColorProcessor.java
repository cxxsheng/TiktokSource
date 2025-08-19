package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import X.C1880290yvA;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public final class FilePickColorProcessor extends SyncProcessor<C1879630yu6> {
    public final String LJ;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.FilePickColorProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    public final Unit LJ(C1880290yvA c1880290yvA) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilePickColorProcessor(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.FilePickColorProcessorScene.getScene();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C1880290yvA r12, X.C1880220yv3 r13, X.C1879630yu6 r14, X.InterfaceC376400EiZ<X.C1879630yu6> r15, kotlin.coroutines.Continuation<? super X.C1879630yu6> r16) {
        /*
            r11 = this;
            r3 = r16
            r8 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor$doSyncAfter$1
            r6 = r11
            if (r0 == 0) goto L50
            r4 = r3
            com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor$doSyncAfter$1 r4 = (com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor$doSyncAfter$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L50
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L56
            java.lang.Object r8 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            return r8
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            if (r8 != 0) goto L2f
            return r8
        L2f:
            boolean r0 = com.ss.android.ugc.aweme.property.PinchCanvasSwitch.LIZ()
            r9 = r13
            if (r0 == 0) goto L5e
            java.util.concurrent.Executor r0 = com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LIZJ()
            kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.ExecutorsKt.from(r0)
            com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor$doSyncAfter$2 r5 = new com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor$doSyncAfter$2
            r10 = 0
            r7 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4.L$0 = r8
            r4.label = r1
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)
            if (r0 != r2) goto L28
            return r2
        L50:
            com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor$doSyncAfter$1 r4 = new com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor$doSyncAfter$1
            r4.<init>(r6, r3)
            goto L16
        L56:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L5e:
            X.0yvG r1 = r9.LJFF
            if (r1 == 0) goto L67
            java.lang.String r0 = r6.LJ
            r1.LIZIZ(r9, r0)
        L67:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor.LIZLLL(X.0yvA, X.0yv3, X.0yu6, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
