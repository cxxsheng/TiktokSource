package com.ss.android.ugc.aweme.album.serviceimpl;

import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.security.SecureRandom;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0010200_16;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$isLivePhoto$$inlined$exec$1", f = "CreativeAlbumServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CreativeAlbumServiceImpl$isLivePhoto$$inlined$exec$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $endTime$inlined;
    public final /* synthetic */ boolean $result$inlined;
    public final /* synthetic */ long $startTime$inlined;
    public int label;
    public final /* synthetic */ CreativeAlbumServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeAlbumServiceImpl$isLivePhoto$$inlined$exec$1(Continuation continuation, CreativeAlbumServiceImpl creativeAlbumServiceImpl, boolean z, long j, long j2) {
        super(2, continuation);
        this.this$0 = creativeAlbumServiceImpl;
        this.$result$inlined = z;
        this.$endTime$inlined = j;
        this.$startTime$inlined = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeAlbumServiceImpl$isLivePhoto$$inlined$exec$1(continuation, this.this$0, this.$result$inlined, this.$endTime$inlined, this.$startTime$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getClass();
            if (new SecureRandom().nextDouble() < 0.20000000298023224d) {
                CreativeMonitorExperiment.LJII("tools_performance_recognize_livephoto", new ALambdaS0S0010200_16(this.$endTime$inlined, this.$startTime$inlined, this.$result$inlined, 0));
            }
            if (this.$result$inlined) {
                AlbumLivePhotoRepo.LJ().storeBoolean("has_system_live", true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
