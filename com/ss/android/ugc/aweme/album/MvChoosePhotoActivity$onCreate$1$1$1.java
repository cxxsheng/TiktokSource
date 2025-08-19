package com.ss.android.ugc.aweme.album;

import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoActivity$onCreate$1$1$1", f = "MvChoosePhotoActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MvChoosePhotoActivity$onCreate$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public MvChoosePhotoActivity$onCreate$1$1$1(Continuation<? super MvChoosePhotoActivity$onCreate$1$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MvChoosePhotoActivity$onCreate$1$1$1(continuation);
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2268221DjV.LIZ().LJJJJLL().initVESDK();
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initVESDK cose :");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1G59.LJIILJJIL(c418110GKw, "MvChoosePhotoActivity", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
