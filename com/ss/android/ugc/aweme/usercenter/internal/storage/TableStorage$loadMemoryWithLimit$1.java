package com.ss.android.ugc.aweme.usercenter.internal.storage;

import X.AbstractC380560EpH;
import X.InterfaceC379220En7;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorage$loadMemoryWithLimit$1", f = "TableStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TableStorage$loadMemoryWithLimit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TableStorage<InterfaceC379220En7, AbstractC380560EpH> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TableStorage$loadMemoryWithLimit$1(TableStorage<InterfaceC379220En7, AbstractC380560EpH> tableStorage, Continuation<? super TableStorage$loadMemoryWithLimit$1> continuation) {
        super(2, continuation);
        this.this$0 = tableStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableStorage$loadMemoryWithLimit$1(this.this$0, continuation);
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.this$0.LIZIZ);
            sb.append(", loadMemoryWithLimit when read");
            UserCenterUtils.LJFF(StringBuilderCache.release(sb));
            TableStorage<InterfaceC379220En7, AbstractC380560EpH> tableStorage = this.this$0;
            tableStorage.getClass();
            tableStorage.LJIILJJIL("read_limit");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
