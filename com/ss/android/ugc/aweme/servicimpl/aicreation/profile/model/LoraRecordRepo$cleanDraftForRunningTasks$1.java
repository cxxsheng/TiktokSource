package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import X.C0GFI;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo$cleanDraftForRunningTasks$1", f = "LoraRecordRepo.kt", i = {0}, l = {324}, m = "invokeSuspend", n = {"runningTasks"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class LoraRecordRepo$cleanDraftForRunningTasks$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<AigcGenerationStruct> $list;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraRecordRepo$cleanDraftForRunningTasks$1(List<AigcGenerationStruct> list, Continuation<? super LoraRecordRepo$cleanDraftForRunningTasks$1> continuation) {
        super(2, continuation);
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraRecordRepo$cleanDraftForRunningTasks$1(this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Collection<AigcGenerationStruct> collection;
        int iAigcType;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Collection collection2 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                collection = collection2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<AigcGenerationStruct> list = this.$list;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                Integer taskStatusImpl = ((AigcGenerationStruct) obj2).getTaskStatusImpl();
                int value = AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue();
                if (taskStatusImpl != null && taskStatusImpl.intValue() == value) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                return Unit.INSTANCE;
            }
            C0GFI c0gfiLIZ = C2268221DjV.LIZ().LJJJI().LIZ();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strM807getTaskIdImpl = ((AigcGenerationStruct) it.next()).m807getTaskIdImpl();
                if (strM807getTaskIdImpl != null) {
                    arrayList2.add(strM807getTaskIdImpl);
                }
            }
            DraftDeleteFrom draftDeleteFrom = DraftDeleteFrom.LORA_HISTORY;
            this.L$0 = arrayList;
            this.label = 1;
            obj = c0gfiLIZ.LJFF(arrayList2, draftDeleteFrom);
            collection = arrayList;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list2 = (List) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AigcGenerationStruct aigcGenerationStruct : collection) {
            String strM807getTaskIdImpl2 = aigcGenerationStruct.m807getTaskIdImpl();
            if (strM807getTaskIdImpl2 != null) {
                String aiTypeImpl = aigcGenerationStruct.getAiTypeImpl();
                if (aiTypeImpl != null) {
                    iAigcType = EditReportModelKt.aigcType(aiTypeImpl);
                } else {
                    iAigcType = -1;
                }
                linkedHashMap.put(strM807getTaskIdImpl2, Boxing.boxInt(iAigcType));
            }
        }
        AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL = C2268221DjV.LIZ().LJJLIL();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Pair pair = TuplesKt.to(((AwemeDraft) it2.next()).LJJIII(), "");
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        aICreationQueueServiceImplLJJLIL.cancelRunningTasks(linkedHashMap, linkedHashMap2);
        return Unit.INSTANCE;
    }
}
