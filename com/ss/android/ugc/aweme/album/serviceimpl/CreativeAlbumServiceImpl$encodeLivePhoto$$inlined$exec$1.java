package com.ss.android.ugc.aweme.album.serviceimpl;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$1", f = "CreativeAlbumServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $endTime$inlined;
    public final /* synthetic */ String $imagePath$inlined;
    public final /* synthetic */ String $outPath$inlined;
    public final /* synthetic */ String $realImage$inlined;
    public final /* synthetic */ int $result$inlined;
    public final /* synthetic */ long $startTime$inlined;
    public final /* synthetic */ String $videoPath$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$1(Continuation continuation, int i, String str, String str2, String str3, long j, long j2, String str4) {
        super(2, continuation);
        this.$result$inlined = i;
        this.$outPath$inlined = str;
        this.$realImage$inlined = str2;
        this.$imagePath$inlined = str3;
        this.$endTime$inlined = j;
        this.$startTime$inlined = j2;
        this.$videoPath$inlined = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$1(continuation, this.$result$inlined, this.$outPath$inlined, this.$realImage$inlined, this.$imagePath$inlined, this.$endTime$inlined, this.$startTime$inlined, this.$videoPath$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0081  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            if (r0 != 0) goto La8
            kotlin.ResultKt.throwOnFailure(r11)
            com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$encodeLivePhoto$1$1 r1 = new com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$encodeLivePhoto$1$1
            long r2 = r10.$endTime$inlined
            long r4 = r10.$startTime$inlined
            java.lang.String r6 = r10.$outPath$inlined
            java.lang.String r7 = r10.$imagePath$inlined
            java.lang.String r8 = r10.$videoPath$inlined
            int r9 = r10.$result$inlined
            r1.<init>()
            java.lang.String r0 = "tools_performance_encode_livephoto"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            int r0 = r10.$result$inlined
            r3 = 1
            if (r0 != 0) goto L8a
            java.lang.String r0 = r10.$outPath$inlined
            java.io.File r0 = X.C1898770zOy.LIZ(r0, r3)
            boolean r0 = r0.exists()
            r4 = 0
            if (r0 == 0) goto L41
            java.lang.String r0 = r10.$outPath$inlined
            java.io.File r0 = X.C1898770zOy.LIZ(r0, r3)
            long r1 = r0.length()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L81
        L41:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r10.$outPath$inlined
            r1.append(r0)
            com.vivo.external_livephoto.LivePhotoConstants$Suffix r2 = com.vivo.external_livephoto.LivePhotoConstants.Suffix.JPEG
            java.lang.String r0 = r2.value()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.io.File r0 = X.C1898770zOy.LIZ(r0, r3)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L8a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r10.$outPath$inlined
            r1.append(r0)
            java.lang.String r0 = r2.value()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.io.File r0 = X.C1898770zOy.LIZ(r0, r3)
            long r1 = r0.length()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 <= 0) goto L8a
        L81:
            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo.LJ()
            java.lang.String r0 = "has_aweme_live"
            r1.storeBoolean(r0, r3)
        L8a:
            java.lang.String r1 = r10.$realImage$inlined
            if (r1 == 0) goto La5
            java.lang.String r0 = r10.$imagePath$inlined
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto La5
            java.lang.String r0 = r10.$realImage$inlined
            java.io.File r1 = X.C1898770zOy.LIZ(r0, r3)
            boolean r0 = r1.exists()
            if (r0 == 0) goto La5
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1)
        La5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
