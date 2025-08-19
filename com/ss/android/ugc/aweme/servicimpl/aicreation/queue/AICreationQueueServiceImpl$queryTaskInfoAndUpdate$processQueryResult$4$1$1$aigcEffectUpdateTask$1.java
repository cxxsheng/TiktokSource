package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import X.C416700GFl;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$aigcEffectUpdateTask$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {612}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$aigcEffectUpdateTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<List<Throwable>> $error;
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ String $querySource;
    public final /* synthetic */ int $scene;
    public final /* synthetic */ Ref.IntRef $successSize;
    public final /* synthetic */ Set<String> $taskIdList;
    public final /* synthetic */ Map<String, AICreationTaskInfo> $taskInfoMap;
    public final /* synthetic */ AICreationQueueTaskResponse $this_apply;
    public final /* synthetic */ boolean $useNew;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$aigcEffectUpdateTask$1(boolean z, AICreationQueueTaskResponse aICreationQueueTaskResponse, String str, Map<String, AICreationTaskInfo> map, int i, Set<String> set, C0GNG c0gng, Ref.IntRef intRef, Ref.ObjectRef<List<Throwable>> objectRef, Continuation<? super AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$aigcEffectUpdateTask$1> continuation) {
        super(2, continuation);
        this.$useNew = z;
        this.$this_apply = aICreationQueueTaskResponse;
        this.$querySource = str;
        this.$taskInfoMap = map;
        this.$scene = i;
        this.$taskIdList = set;
        this.$procedure = c0gng;
        this.$successSize = intRef;
        this.$error = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$aigcEffectUpdateTask$1(this.$useNew, this.$this_apply, this.$querySource, this.$taskInfoMap, this.$scene, this.$taskIdList, this.$procedure, this.$successSize, this.$error, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Object] */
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
            if (this.$useNew) {
                List<AigcProcessTaskInfoResponse> listLJJLIIJ = this.$this_apply.LJJLIIJ();
                if (listLJJLIIJ == null) {
                    listLJJLIIJ = CollectionsKt__CollectionsKt.emptyList();
                }
                listLJJLIIJ.size();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIJ, 10));
                Iterator<T> it = listLJJLIIJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AigcProcessTaskInfoResponse) it.next()).getTaskIdImpl());
                }
                String str = this.$querySource;
                int i2 = this.$scene;
                Set<String> set = this.$taskIdList;
                Map<String, AICreationTaskInfo> map = this.$taskInfoMap;
                C0GNG c0gng = this.$procedure;
                this.label = 1;
                obj = C416700GFl.LIZ(listLJJLIIJ, map, str, i2, set, c0gng, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        Triple triple = (Triple) obj;
        this.$successSize.element += ((List) triple.getFirst()).size();
        this.$error.element = triple.getSecond();
        return Unit.INSTANCE;
    }
}
