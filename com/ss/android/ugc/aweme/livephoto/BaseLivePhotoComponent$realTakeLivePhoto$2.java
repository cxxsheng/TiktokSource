package com.ss.android.ugc.aweme.livephoto;

import X.InterfaceC691210QxA;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$realTakeLivePhoto$2", f = "BaseLivePhotoComponent.kt", i = {}, l = {403, 409}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class BaseLivePhotoComponent$realTakeLivePhoto$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ BaseLivePhotoComponent<InterfaceC691210QxA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLivePhotoComponent$realTakeLivePhoto$2(BaseLivePhotoComponent<InterfaceC691210QxA> baseLivePhotoComponent, Continuation<? super BaseLivePhotoComponent$realTakeLivePhoto$2> continuation) {
        super(2, continuation);
        this.this$0 = baseLivePhotoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseLivePhotoComponent$realTakeLivePhoto$2 baseLivePhotoComponent$realTakeLivePhoto$2 = new BaseLivePhotoComponent$realTakeLivePhoto$2(this.this$0, continuation);
        baseLivePhotoComponent$realTakeLivePhoto$2.L$0 = obj;
        return baseLivePhotoComponent$realTakeLivePhoto$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$realTakeLivePhoto$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
