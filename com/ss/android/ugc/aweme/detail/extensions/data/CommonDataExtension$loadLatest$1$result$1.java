package com.ss.android.ugc.aweme.detail.extensions.data;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension$loadLatest$1$result$1", f = "CommonDataExtension.kt", i = {}, l = {75, 75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CommonDataExtension$loadLatest$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Aweme>>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ CommonDataExtension<PARAM, T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonDataExtension$loadLatest$1$result$1(CommonDataExtension<PARAM, T> commonDataExtension, Continuation<? super CommonDataExtension$loadLatest$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = commonDataExtension;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonDataExtension$loadLatest$1$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Aweme>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommonDataExtension commonDataExtension;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            commonDataExtension = (CommonDataExtension) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            commonDataExtension = this.this$0;
            this.L$0 = commonDataExtension;
            this.label = 1;
            obj = commonDataExtension.doLoadLatest(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.L$0 = null;
        this.label = 2;
        obj = commonDataExtension.buildFullLoadLatestData((List) obj, this);
        if (obj != coroutine_suspended) {
            return obj;
        }
        return coroutine_suspended;
    }
}
