package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter$onMetaInfoReady$2", f = "BaseEzListPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseEzListPresenter$onMetaInfoReady$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ BaseEzListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEzListPresenter$onMetaInfoReady$2(BaseEzListPresenter baseEzListPresenter, Continuation<? super BaseEzListPresenter$onMetaInfoReady$2> continuation) {
        super(2, continuation);
        this.this$0 = baseEzListPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseEzListPresenter$onMetaInfoReady$2 baseEzListPresenter$onMetaInfoReady$2 = new BaseEzListPresenter$onMetaInfoReady$2(this.this$0, continuation);
        baseEzListPresenter$onMetaInfoReady$2.Z$0 = ((Boolean) obj).booleanValue();
        return baseEzListPresenter$onMetaInfoReady$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeRefreshing: ");
            sb.append(z);
            StringBuilderCache.release(sb);
            if (z) {
                this.this$0.LLJL().c.postValue(Boxing.boxInt(100));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
