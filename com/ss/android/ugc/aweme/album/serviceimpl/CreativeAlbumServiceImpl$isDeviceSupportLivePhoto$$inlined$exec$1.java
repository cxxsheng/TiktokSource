package com.ss.android.ugc.aweme.album.serviceimpl;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS13S1110000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$isDeviceSupportLivePhoto$$inlined$exec$1", f = "CreativeAlbumServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CreativeAlbumServiceImpl$isDeviceSupportLivePhoto$$inlined$exec$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Boolean $cache$inlined;
    public final /* synthetic */ String $manufacturer$inlined;
    public final /* synthetic */ Ref.BooleanRef $result$inlined;
    public final /* synthetic */ boolean $support$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeAlbumServiceImpl$isDeviceSupportLivePhoto$$inlined$exec$1(Continuation continuation, Boolean bool, Ref.BooleanRef booleanRef, boolean z, String str) {
        super(2, continuation);
        this.$cache$inlined = bool;
        this.$result$inlined = booleanRef;
        this.$support$inlined = z;
        this.$manufacturer$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeAlbumServiceImpl$isDeviceSupportLivePhoto$$inlined$exec$1(continuation, this.$cache$inlined, this.$result$inlined, this.$support$inlined, this.$manufacturer$inlined);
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
            if (!Intrinsics.areEqual(this.$cache$inlined, Boxing.boxBoolean(this.$result$inlined.element))) {
                CreativeMonitorExperiment.LJII("tools_performance_is_device_support_livephoto", new ALambdaS13S1110000_12(this.$support$inlined, this.$result$inlined, this.$manufacturer$inlined, 0));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
