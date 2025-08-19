package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1749990vX0;
import X.C1855070yGU;
import X.C1855810yHg;
import X.C1855880yHn;
import X.C522410KUa;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveShareTaskServiceImpl$shareFeedSuccess$1", f = "IMIncentiveShareTaskServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class IMIncentiveShareTaskServiceImpl$shareFeedSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMContact> $contacts;
    public final /* synthetic */ IncentiveFeedShareTask $task;
    public int label;
    public final /* synthetic */ IMIncentiveShareTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMIncentiveShareTaskServiceImpl$shareFeedSuccess$1(List<? extends IMContact> list, IncentiveFeedShareTask incentiveFeedShareTask, IMIncentiveShareTaskServiceImpl iMIncentiveShareTaskServiceImpl, Continuation<? super IMIncentiveShareTaskServiceImpl$shareFeedSuccess$1> continuation) {
        super(2, continuation);
        this.$contacts = list;
        this.$task = incentiveFeedShareTask;
        this.this$0 = iMIncentiveShareTaskServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMIncentiveShareTaskServiceImpl$shareFeedSuccess$1(this.$contacts, this.$task, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_SHARE_TASK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shareFeedSuccess, contacts: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.$contacts, null, null, null, 0, null, new ALambdaS920S0100000_36(this.this$0, 207), 31, null));
            sb.append(", task: ");
            sb.append(this.$task.getTaskId());
            C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb), null, null, 12);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<IMContact> list = this.$contacts;
            IncentiveFeedShareTask incentiveFeedShareTask = this.$task;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), incentiveFeedShareTask);
            }
            if (linkedHashMap.isEmpty()) {
                return Unit.INSTANCE;
            }
            IMIncentiveShareTaskServiceImpl iMIncentiveShareTaskServiceImpl = this.this$0;
            C1855880yHn c1855880yHnLJFF = iMIncentiveShareTaskServiceImpl.LJFF();
            ArrayList arrayList = new ArrayList();
            List<C1855810yHg> listLIZJ = c1855880yHnLJFF.LIZJ();
            if (listLIZJ != null) {
                for (C1855810yHg c1855810yHg : listLIZJ) {
                    ArrayList arrayList2 = new ArrayList();
                    List<Long> listLIZLLL = c1855810yHg.LIZLLL();
                    if (listLIZLLL == null) {
                        listLIZLLL = new ArrayList<>();
                    }
                    arrayList2.addAll(listLIZLLL);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        i = 0;
                        if (!it2.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it2.next();
                        Long taskId = ((IncentiveFeedShareTask) entry.getValue()).getTaskId();
                        long jLJI = c1855810yHg.LJI();
                        if (taskId != null && taskId.longValue() == jLJI) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!linkedHashMap2.isEmpty()) {
                        Iterator it3 = linkedHashMap2.entrySet().iterator();
                        while (it3.hasNext()) {
                            arrayList2.remove(Long.valueOf(C522410KUa.LJ(IMIncentiveShareTaskServiceImpl.LJ((IMContact) ((Map.Entry) it3.next()).getKey()))));
                            i++;
                        }
                    }
                    arrayList.add(C1855810yHg.LIZ(c1855810yHg, c1855810yHg.LJIIIZ() + i, arrayList2));
                }
            }
            C1855880yHn c1855880yHnLIZ = C1855880yHn.LIZ(c1855880yHnLJFF, arrayList);
            if (c1855880yHnLIZ.LIZIZ() >= iMIncentiveShareTaskServiceImpl.LJFF().LIZIZ()) {
                if (iMIncentiveShareTaskServiceImpl.LIZ != null) {
                    iMIncentiveShareTaskServiceImpl.LIZ = c1855880yHnLIZ;
                } else {
                    iMIncentiveShareTaskServiceImpl.LIZIZ = c1855880yHnLIZ;
                }
                C1855070yGU.LIZIZ.storage().LJI(c1855880yHnLIZ);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
