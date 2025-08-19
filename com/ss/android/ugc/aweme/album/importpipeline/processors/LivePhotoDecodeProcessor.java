package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import X.C1880290yvA;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public final class LivePhotoDecodeProcessor extends SyncProcessor<C1879630yu6> {
    public final String LJ;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.LivePhotoDecodeProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    public final Unit LJ(C1880290yvA c1880290yvA) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePhotoDecodeProcessor(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.LivePhotoDecodeProcessorScene.getScene();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Triple LJII(X.C1880220yv3 r9, X.C1879630yu6 r10) {
        /*
            java.lang.System.currentTimeMillis()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0Gi3 r1 = r0.LJLL()
            r5 = r9
            java.lang.String r0 = r5.LIZ
            r1.LJ(r0)
            java.lang.String r3 = r5.LIZ
            r6 = r10
            X.0yu5 r0 = r6.LJI()
            X.0Ted r0 = r0.LIZIZ
            java.lang.String r2 = r0.LJIILLIIL
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r4 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.INFINI_PREVIEW
            java.lang.String r1 = r4.getNameSpace()
            java.lang.String r0 = "live.jpg"
            java.lang.String r8 = X.C1893310zGA.LIZIZ(r3, r2, r1, r0)
            java.lang.String r3 = r5.LIZ
            X.0yu5 r0 = r6.LJI()
            X.0Ted r0 = r0.LIZIZ
            java.lang.String r2 = r0.LJIILLIIL
            java.lang.String r1 = r4.getNameSpace()
            java.lang.String r0 = "live.mp4"
            java.lang.String r9 = X.C1893310zGA.LIZIZ(r3, r2, r1, r0)
            X.0yu5 r0 = r6.LJI()
            X.0Rbo r0 = r0.LJII
            r7 = 0
            if (r0 == 0) goto L5f
            long r0 = r0.LIZJ
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L4b:
            boolean r0 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZJ(r8)
            if (r0 == 0) goto L61
            boolean r0 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZJ(r9)
            if (r0 == 0) goto L61
            if (r1 == 0) goto L61
            kotlin.Triple r0 = new kotlin.Triple
            r0.<init>(r8, r9, r1)
            return r0
        L5f:
            r1 = r7
            goto L4b
        L61:
            X.0JX0 r3 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZ()
            if (r3 == 0) goto La4
            X.0Ted r1 = r6.LIZIZ
            boolean r0 = r1.LJIJ
            r2 = 0
            if (r0 == 0) goto Lda
            X.0yu5 r0 = r6.LJI()
            java.lang.String r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r7 = r3.decodeLivePhoto(r0, r9, r8, r2)
        L7b:
            if (r7 != 0) goto La4
        L7d:
            X.0Ted r0 = r6.LIZIZ
            boolean r0 = r0.LJIJI
            if (r0 != 0) goto La4
            X.0yu5 r0 = r6.LJI()
            java.lang.String r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r3.isMotionPhoto(r0)
            if (r0 == 0) goto L97
            X.0Ted r1 = r6.LIZIZ
            r0 = 1
            r1.LJIJI = r0
        L97:
            X.0yu5 r0 = r6.LJI()
            java.lang.String r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r7 = r3.decodeMotionPhoto(r0, r9, r8, r2)
        La4:
            kotlin.jvm.internal.ALambdaS27S2300000_37 r4 = new kotlin.jvm.internal.ALambdaS27S2300000_37
            r10 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            X.C754690TcG.LIZIZ(r4)
            kotlin.Triple r2 = new kotlin.Triple
            if (r7 == 0) goto Ld7
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = r7.getImageModel()
            if (r0 == 0) goto Lbe
            java.lang.String r0 = r0.getFileLocalUriPath()
            if (r0 == 0) goto Lbe
            r8 = r0
        Lbe:
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = r7.getVideoModel()
            if (r0 == 0) goto Lcb
            java.lang.String r0 = r0.getFileLocalUriPath()
            if (r0 == 0) goto Lcb
            r9 = r0
        Lcb:
            long r0 = r7.getCoverPresentTimestampUS()
        Lcf:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.<init>(r8, r9, r0)
            return r2
        Ld7:
            r0 = 0
            goto Lcf
        Lda:
            boolean r0 = r1.LJIJI
            if (r0 == 0) goto L7d
            X.0yu5 r0 = r6.LJI()
            java.lang.String r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r7 = r3.decodeMotionPhoto(r0, r9, r8, r2)
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor.LJII(X.0yv3, X.0yu6):kotlin.Triple");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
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
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$1
            r6 = r11
            if (r0 == 0) goto L5e
            r4 = r3
            com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$1 r4 = (com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5e
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 != r2) goto L64
            java.lang.Object r8 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            return r8
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r8 != 0) goto L2f
            return r8
        L2f:
            X.0Ted r1 = r8.LIZIZ
            boolean r0 = r1.LJIJ
            r9 = r13
            if (r0 != 0) goto L44
            boolean r0 = r1.LJIJI
            if (r0 != 0) goto L44
            X.0yvG r1 = r9.LJFF
            if (r1 == 0) goto L43
            java.lang.String r0 = r6.LJ
            r1.LIZIZ(r9, r0)
        L43:
            return r8
        L44:
            java.util.concurrent.Executor r0 = com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LIZJ()
            kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.ExecutorsKt.from(r0)
            com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$2 r5 = new com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$2
            r10 = 0
            r7 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4.L$0 = r8
            r4.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)
            if (r0 != r3) goto L28
            return r3
        L5e:
            com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$1 r4 = new com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$1
            r4.<init>(r6, r3)
            goto L16
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor.LIZLLL(X.0yvA, X.0yv3, X.0yu6, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
