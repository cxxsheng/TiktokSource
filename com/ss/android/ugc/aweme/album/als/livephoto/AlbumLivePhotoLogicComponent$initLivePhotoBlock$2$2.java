package com.ss.android.ugc.aweme.album.als.livephoto;

import X.C429440Glv;
import X.C691240QxD;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$2", f = "AlbumLivePhotoApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.IntRef $result;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$2(Ref.IntRef intRef, Continuation<? super AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$2> continuation) {
        super(2, continuation);
        this.$result = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$2(this.$result, continuation);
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
            Lazy lazy = AlbumLivePhotoRepo.LIZ;
            LivePhotoModel livePhotoModel = new LivePhotoModel(false, AlbumLivePhotoRepo.LIZJ, "", 0, 0, "", 0, 0, false, 0);
            C691240QxD.LIZ();
            C429440Glv.LIZ(livePhotoModel, AFLambdaS362S0000000_9.get$arr$(59), AFLambdaS305S0000000_9.get$arr$(NitaOptAB.OPEN_ALL));
            this.$result.element++;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
