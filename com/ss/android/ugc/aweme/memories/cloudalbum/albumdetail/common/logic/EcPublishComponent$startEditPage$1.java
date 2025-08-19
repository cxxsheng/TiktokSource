package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C501180JeL;
import X.C528780Khl;
import X.C528800Khn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent$startEditPage$1", f = "EcPublishComponent.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcPublishComponent$startEditPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C528800Khn> $cloudAssets;
    public final /* synthetic */ Function1<Boolean, Unit> $onDone;
    public final /* synthetic */ List<C528800Khn> $originAssets;
    public final /* synthetic */ List<C528800Khn> $validList;
    public int label;
    public final /* synthetic */ EcPublishComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcPublishComponent$startEditPage$1(List<C528800Khn> list, EcPublishComponent ecPublishComponent, List<C528800Khn> list2, List<C528800Khn> list3, Function1<? super Boolean, Unit> function1, Continuation<? super EcPublishComponent$startEditPage$1> continuation) {
        super(2, continuation);
        this.$cloudAssets = list;
        this.this$0 = ecPublishComponent;
        this.$validList = list2;
        this.$originAssets = list3;
        this.$onDone = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcPublishComponent$startEditPage$1(this.$cloudAssets, this.this$0, this.$validList, this.$originAssets, this.$onDone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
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
            List<C528800Khn> list = this.$cloudAssets;
            if (list != null && !list.isEmpty()) {
                EcPublishComponent ecPublishComponent = this.this$0;
                List<C528800Khn> list2 = this.$validList;
                List<C528800Khn> list3 = this.$cloudAssets;
                ecPublishComponent.getClass();
                for (C528800Khn c528800Khn : list2) {
                    Iterator<T> it = list3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C528780Khl c528780Khl = c528800Khn.LIZ;
                            Intrinsics.checkNotNull(c528780Khl);
                            String str = c528780Khl.LIZIZ;
                            C528780Khl c528780Khl2 = ((C528800Khn) next).LIZ;
                            Intrinsics.checkNotNull(c528780Khl2);
                            if (Intrinsics.areEqual(str, c528780Khl2.LIZIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C528800Khn c528800Khn2 = (C528800Khn) next;
                    if (c528800Khn2 != null) {
                        c528800Khn.LJFF = c528800Khn2.LJFF;
                    }
                    String strLIZLLL = EcFileUtils.LIZLLL(c528800Khn.LJFF);
                    if (strLIZLLL != null) {
                        c528800Khn.LJFF = strLIZLLL;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EcPublishComponent preProcessFile success, model.downloadPath: ");
                    sb.append(c528800Khn.LJFF);
                    C501180JeL.LIZ(StringBuilderCache.release(sb));
                }
            }
            EcPublishComponent ecPublishComponent2 = this.this$0;
            int size = this.$originAssets.size();
            List<C528800Khn> list4 = this.$validList;
            Function1<Boolean, Unit> function1 = this.$onDone;
            this.label = 1;
            if (ecPublishComponent2.z0(size, list4, function1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
