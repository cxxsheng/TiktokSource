package com.ss.android.ugc.aweme.bizlogic.imcontact.logic;

import X.C378150ElO;
import X.C378170ElQ;
import X.C378460Elt;
import com.ss.android.ugc.aweme.bizlogic.imcontact.logic.ContactFollowChangeHandler;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.logic.ContactFollowChangeHandler$observeFollowStatusChange$1", f = "ContactFollowChangeHandler.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactFollowChangeHandler$observeFollowStatusChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<List<C378460Elt>, Unit> $onChange;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactFollowChangeHandler$observeFollowStatusChange$1(Function1<? super List<C378460Elt>, Unit> function1, Continuation<? super ContactFollowChangeHandler$observeFollowStatusChange$1> continuation) {
        super(2, continuation);
        this.$onChange = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactFollowChangeHandler$observeFollowStatusChange$1(this.$onChange, continuation);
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
            Flow flowLIZJ = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LIZJ(new C378150ElO());
            final Function1<List<C378460Elt>, Unit> function1 = this.$onChange;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Elq
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int iIntValue;
                    C378450Els c378450Els = (C378450Els) obj2;
                    if (c378450Els.LIZIZ != LocalizeDataNetScene.FullSync) {
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c378450Els.LJ);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator<T> it = c378450Els.LJ.iterator();
                        while (it.hasNext()) {
                            linkedHashMap.put(it.next(), 0);
                        }
                        for (LocalizeFollowEntity localizeFollowEntity : c378450Els.LIZLLL) {
                            String str = "";
                            if (localizeFollowEntity.getFollowStatus() != 2 && localizeFollowEntity.getFollowStatus() != 1) {
                                String uid = localizeFollowEntity.getUid();
                                if (uid == null) {
                                    uid = "";
                                }
                                mutableList.add(uid);
                            }
                            String uid2 = localizeFollowEntity.getUid();
                            if (uid2 != null) {
                                str = uid2;
                            }
                            linkedHashMap.put(str, Integer.valueOf(localizeFollowEntity.getFollowStatus()));
                        }
                        Object objLIZIZ = C378190ElS.LIZIZ(new C376310EiQ(mutableList), "queryByFollowChange");
                        if (Result.m1872isFailureimpl(objLIZIZ)) {
                            objLIZIZ = null;
                        }
                        Map mapEmptyMap = (Map) objLIZIZ;
                        if (mapEmptyMap == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        ArrayList arrayList = new ArrayList(linkedHashMap.size());
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Integer num = (Integer) mapEmptyMap.get(entry.getKey());
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            arrayList.add(new Triple(key, value, Integer.valueOf(iIntValue)));
                        }
                        ContactFollowChangeHandler.LIZJ(arrayList);
                    } else {
                        ContactFollowChangeHandler.LIZLLL(function1);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLIZJ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
