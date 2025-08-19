package com.bytedance.ies.ezdatanode.node.group;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1$onStateChange$2", f = "BaseDataNodeGroup.kt", i = {}, l = {198, CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1$onStateChange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $tag;
    public int label;
    public final /* synthetic */ BaseDataNodeGroup<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1$onStateChange$2(BaseDataNodeGroup<Object> baseDataNodeGroup, String str, Continuation<? super BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1$onStateChange$2> continuation) {
        super(2, continuation);
        this.this$0 = baseDataNodeGroup;
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1$onStateChange$2(this.this$0, this.$tag, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataNode[");
        sb.append(this.this$0.LJJIIJZLJL());
        sb.append("] retry fetch data due to DataNode[");
        sb.append(this.$tag);
        sb.append("] finish");
        CrashlyticsWrapper.log(4, "EzDataNode", StringBuilderCache.release(sb));
        BaseDataNodeGroup<Object> baseDataNodeGroup = this.this$0;
        this.label = 2;
        if (baseDataNodeGroup.LJIILL(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
