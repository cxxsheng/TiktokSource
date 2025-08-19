package com.ss.android.ugc.aweme.social.infini;

import com.ss.ugc.aweme.EditorInstance;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$downloadResourcesIfNeed$2", f = "InfiniEditComposerSourceParser.kt", i = {}, l = {659}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfiniEditComposerSourceParser$downloadResourcesIfNeed$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
    public final /* synthetic */ List<EditorInstance> $editorInstances;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniEditComposerSourceParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditComposerSourceParser$downloadResourcesIfNeed$2(List<? extends EditorInstance> list, InfiniEditComposerSourceParser infiniEditComposerSourceParser, Continuation<? super InfiniEditComposerSourceParser$downloadResourcesIfNeed$2> continuation) {
        super(2, continuation);
        this.$editorInstances = list;
        this.this$0 = infiniEditComposerSourceParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniEditComposerSourceParser$downloadResourcesIfNeed$2 infiniEditComposerSourceParser$downloadResourcesIfNeed$2 = new InfiniEditComposerSourceParser$downloadResourcesIfNeed$2(this.$editorInstances, this.this$0, continuation);
        infiniEditComposerSourceParser$downloadResourcesIfNeed$2.L$0 = obj;
        return infiniEditComposerSourceParser$downloadResourcesIfNeed$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList();
            List<EditorInstance> list = this.$editorInstances;
            InfiniEditComposerSourceParser infiniEditComposerSourceParser = this.this$0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniEditComposerSourceParser$downloadResourcesIfNeed$2$1$1(infiniEditComposerSourceParser, (EditorInstance) it.next(), null), 3, null));
            }
            this.label = 1;
            obj = AwaitKt.awaitAll(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
