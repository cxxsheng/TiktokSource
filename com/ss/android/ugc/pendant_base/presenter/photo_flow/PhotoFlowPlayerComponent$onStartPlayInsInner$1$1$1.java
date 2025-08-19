package com.ss.android.ugc.pendant_base.presenter.photo_flow;

import X.InterfaceC971940bI5;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent$onStartPlayInsInner$1$1$1", f = "PhotoFlowPlayerComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class PhotoFlowPlayerComponent$onStartPlayInsInner$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $awemeId;
    public final /* synthetic */ String $tag;
    public int label;
    public final /* synthetic */ PhotoFlowPlayerComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoFlowPlayerComponent$onStartPlayInsInner$1$1$1(PhotoFlowPlayerComponent photoFlowPlayerComponent, String str, String str2, Continuation<? super PhotoFlowPlayerComponent$onStartPlayInsInner$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = photoFlowPlayerComponent;
        this.$tag = str;
        this.$awemeId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoFlowPlayerComponent$onStartPlayInsInner$1$1$1(this.this$0, this.$tag, this.$awemeId, continuation);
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
            this.this$0.LJJIJ(this.$tag, false);
            this.this$0.g.add(this.$awemeId);
            InterfaceC971940bI5 interfaceC971940bI5 = (InterfaceC971940bI5) GoldPendantService.INSTANCE.query(InterfaceC971940bI5.class);
            if (interfaceC971940bI5 != null) {
                interfaceC971940bI5.LLILZ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
