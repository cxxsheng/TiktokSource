package com.ss.android.ugc.aweme.im.picker.params.provided.render;

import X.C0MQM;
import X.C0MQN;
import X.C0MQP;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.SectionHeaderChangeType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender$onSelectAll$1", f = "DefaultHeadRender.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DefaultHeadRender$onSelectAll$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0MQN $headInfo;
    public int label;
    public final /* synthetic */ DefaultHeadRender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHeadRender$onSelectAll$1(DefaultHeadRender defaultHeadRender, C0MQN c0mqn, Continuation<? super DefaultHeadRender$onSelectAll$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultHeadRender;
        this.$headInfo = c0mqn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultHeadRender$onSelectAll$1(this.this$0, this.$headInfo, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<C0MQM> mutableSharedFlow = this.this$0.LIZJ;
            C0MQN c0mqn = this.$headInfo;
            boolean z = !c0mqn.LIZJ;
            String headId = c0mqn.LIZ;
            String str = c0mqn.LIZIZ;
            C0MQP config = c0mqn.LIZLLL;
            Intrinsics.checkNotNullParameter(headId, "headId");
            Intrinsics.checkNotNullParameter(config, "config");
            C0MQM c0mqm = new C0MQM(new C0MQN(headId, str, z, config), SectionHeaderChangeType.CHANGE_SELECT_ALL);
            this.label = 1;
            if (mutableSharedFlow.emit(c0mqm, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
