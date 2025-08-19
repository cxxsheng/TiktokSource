package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import X.C1880290yvA;
import X.C1880570yvc;
import X.C2317371Fga;
import X.InterfaceC1760420vnp;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor;
import com.ss.android.vesdk.VEUtils;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* loaded from: classes32.dex */
public final class ImagePreDecodeFirstMediaProcessor extends SyncProcessor<C1879630yu6> {
    public static volatile String LJFF;
    public final String LJ;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.ImagePreDecodeFirstMediaProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    public final Unit LJ(C1880290yvA c1880290yvA) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreDecodeFirstMediaProcessor(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.ImagePreDecodeFirstMediaProcessorScene.getScene();
    }

    public static Object LJIIIZ(C1880570yvc c1880570yvc, Continuation continuation) throws JSONException {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C2317371Fga.LJ();
        VEUtils.getVideoFrames(c1880570yvc.toString(), new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gkv
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                if (cancellableContinuationImpl.isActive()) {
                    CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    cancellableContinuation.resumeWith(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    return false;
                }
                return false;
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(X.C1880220yv3 r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$1
            r9 = r13
            if (r0 == 0) goto Lba
            r3 = r15
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$1 r3 = (com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lba
            int r2 = r2 - r1
            r3.label = r2
        L13:
            java.lang.Object r1 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 1
            if (r0 == 0) goto L2c
            if (r0 != r4) goto Lc1
            java.lang.Object r8 = r3.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor.LJFF = r8
        L29:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2c:
            kotlin.ResultKt.throwOnFailure(r1)
            r6 = r14
            java.lang.Integer r0 = r6.LIZJ
            if (r0 == 0) goto L3f
            int r1 = r0.intValue()
            r0 = 63
            if (r1 != r0) goto L3f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            long r10 = java.lang.System.currentTimeMillis()
            boolean r0 = com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2.LIZ()
            r1 = 0
            if (r0 == 0) goto La1
            java.lang.String r0 = r6.LIZ
            com.ss.android.ugc.aweme.album.importpipeline.TarotV2 r0 = X.C0QZ8.LIZLLL(r0)
            if (r0 == 0) goto Lc9
            X.0yvg r0 = r0.LIZLLL()
            if (r0 == 0) goto Lc9
            java.util.ArrayList<X.0yvc> r0 = r0.LIZ
            if (r0 == 0) goto Lc9
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0yvc r7 = (X.C1880570yvc) r7
        L62:
            if (r7 == 0) goto Lc9
            java.lang.String r8 = r7.toString()
            java.lang.String r0 = com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer$Companion r0 = com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer.Companion
            com.ss.android.ugc.aweme.services.composer.editor.FirstFrameUltraBmpData r0 = r0.getFirstFrameUltraBmpData()
            android.graphics.Bitmap r0 = r0.getBitmap()
            if (r0 != 0) goto L29
        L7c:
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer$Companion r1 = com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer.Companion
            java.lang.String r0 = "image_pre_decode_2"
            r1.clearFirstFrameUltraBitmap(r0)
            java.util.concurrent.ExecutorService r1 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            java.lang.String r0 = "getIOExecutor(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            kotlinx.coroutines.ExecutorCoroutineDispatcher r0 = kotlinx.coroutines.ExecutorsKt.from(r1)
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$2 r5 = new com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$2
            r12 = 0
            r5.<init>(r6, r7, r8, r9, r10, r12)
            r3.L$0 = r8
            r3.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r3)
            if (r0 != r2) goto L27
            return r2
        La1:
            java.lang.String r0 = r6.LIZ
            com.ss.android.ugc.aweme.album.importpipeline.Tarot r0 = X.C676230QXq.LIZLLL(r0)
            if (r0 == 0) goto Lc9
            X.0yvg r0 = r0.LIZLLL()
            if (r0 == 0) goto Lc9
            java.util.ArrayList<X.0yvc> r0 = r0.LIZ
            if (r0 == 0) goto Lc9
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0yvc r7 = (X.C1880570yvc) r7
            goto L62
        Lba:
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$1 r3 = new com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$fetchFirstFrameUltraBitmap$1
            r3.<init>(r9, r15)
            goto L13
        Lc1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc9:
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor.LJFF = r1
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer$Companion r1 = com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer.Companion
            java.lang.String r0 = "image_pre_decode_1"
            r1.clearFirstFrameUltraBitmap(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor.LJIIIIZZ(X.0yv3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(X.C1880220yv3 r7, X.C1880290yvA r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$decodeImage$1
            if (r0 == 0) goto L28
            r4 = r9
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$decodeImage$1 r4 = (com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$decodeImage$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3c
            if (r1 != r0) goto L34
            java.lang.Object r8 = r4.L$1
            X.0yvA r8 = (X.C1880290yvA) r8
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor r5 = (com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor) r5
            goto L2e
        L28:
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$decodeImage$1 r4 = new com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$decodeImage$1
            r4.<init>(r6, r9)
            goto L12
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L32
            goto L60
        L32:
            r4 = move-exception
            goto L4e
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3c:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r6     // Catch: java.lang.Exception -> L4c
            r4.L$1 = r8     // Catch: java.lang.Exception -> L4c
            r4.label = r0     // Catch: java.lang.Exception -> L4c
            java.lang.Object r0 = r6.LJIIIIZZ(r7, r4)     // Catch: java.lang.Exception -> L4c
            if (r0 != r2) goto L60
            return r2
        L4c:
            r4 = move-exception
            r5 = r6
        L4e:
            java.lang.String r3 = "c.s.a.u.aw.al.imp2.processors.ImagePreDecodeFirstMediaProcessor"
            java.lang.String r2 = "decim"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.album.importpipeline.core.TaskInstrumentation r0 = r5.LIZIZ()
            r0.LIZIZ(r8, r4)
        L60:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor.LJI(X.0yv3, X.0yvA, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(final X.C1880290yvA r6, final X.C1880220yv3 r7, X.C1879630yu6 r8, X.InterfaceC376400EiZ<X.C1879630yu6> r9, kotlin.coroutines.Continuation<? super X.C1879630yu6> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$1
            if (r0 == 0) goto L66
            r3 = r10
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$1 r3 = (com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L66
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 1
            if (r0 == 0) goto L25
            if (r0 != r4) goto L6c
            java.lang.Object r8 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            return r8
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2.LIZ()
            if (r0 == 0) goto L4f
            java.lang.String r0 = r7.LIZ
            com.ss.android.ugc.aweme.album.importpipeline.TarotV2 r0 = X.C0QZ8.LIZLLL(r0)
            if (r0 == 0) goto L44
            X.0yvg r1 = r0.LIZLLL()
            if (r1 == 0) goto L44
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$2 r0 = new com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$2
            r0.<init>()
            r1.LIZJ(r0)
        L44:
            r3.L$0 = r8
            r3.label = r4
            java.lang.Object r0 = r5.LJI(r7, r6, r3)
            if (r0 != r2) goto L24
            return r2
        L4f:
            java.lang.String r0 = r7.LIZ
            com.ss.android.ugc.aweme.album.importpipeline.Tarot r0 = X.C676230QXq.LIZLLL(r0)
            if (r0 == 0) goto L44
            X.0yvg r1 = r0.LIZLLL()
            if (r1 == 0) goto L44
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$3 r0 = new com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$3
            r0.<init>()
            r1.LIZJ(r0)
            goto L44
        L66:
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$1 r3 = new com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor$doSyncAfter$1
            r3.<init>(r5, r10)
            goto L12
        L6c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreDecodeFirstMediaProcessor.LIZLLL(X.0yvA, X.0yv3, X.0yu6, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
