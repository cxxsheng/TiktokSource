package com.ss.android.ugc.aweme.bizlogic.imcontact.logic;

import X.C377770Ekm;
import X.C378190ElS;
import X.C378290Elc;
import X.C378300Eld;
import X.C378460Elt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.logic.ContactFollowChangeHandler$reloadFollowRelationAndNotify$1", f = "ContactFollowChangeHandler.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactFollowChangeHandler$reloadFollowRelationAndNotify$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<List<C378460Elt>, Unit> $onChange;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactFollowChangeHandler$reloadFollowRelationAndNotify$1(Function1<? super List<C378460Elt>, Unit> function1, Continuation<? super ContactFollowChangeHandler$reloadFollowRelationAndNotify$1> continuation) {
        super(2, continuation);
        this.$onChange = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactFollowChangeHandler$reloadFollowRelationAndNotify$1(this.$onChange, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        ArrayList arrayList;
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
            this.label = 1;
            if (DelayKt.delay(8000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object obj2 = null;
        Object objLIZ = C378190ElS.LIZ(new C377770Ekm(new C378300Eld("follow_status", 0), null), "observeForFullSync");
        if (Result.m1872isFailureimpl(objLIZ)) {
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZ);
            if (thM1869exceptionOrNullimpl == null) {
                thM1869exceptionOrNullimpl = new RuntimeException("error");
            }
            Object objCreateFailure = ResultKt.createFailure(thM1869exceptionOrNullimpl);
            Result.m1866constructorimpl(objCreateFailure);
            arrayList = objCreateFailure;
        } else {
            Object objLIZIZ = C378190ElS.LIZIZ(new C377770Ekm(new C378290Elc("follower_status", 1), null), "observeForFullSync");
            if (Result.m1872isFailureimpl(objLIZIZ)) {
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objLIZIZ);
                if (thM1869exceptionOrNullimpl2 == null) {
                    thM1869exceptionOrNullimpl2 = new RuntimeException("error");
                }
                Object objCreateFailure2 = ResultKt.createFailure(thM1869exceptionOrNullimpl2);
                Result.m1866constructorimpl(objCreateFailure2);
                arrayList = objCreateFailure2;
            } else {
                if (Result.m1872isFailureimpl(objLIZ)) {
                    objLIZ = null;
                }
                Map mapEmptyMap = (Map) objLIZ;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                if (!Result.m1872isFailureimpl(objLIZIZ)) {
                    obj2 = objLIZIZ;
                }
                Map mapEmptyMap2 = (Map) obj2;
                if (mapEmptyMap2 == null) {
                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapEmptyMap.entrySet()) {
                    String str = (String) entry.getKey();
                    int iIntValue2 = ((Number) entry.getValue()).intValue();
                    Integer num = (Integer) mapEmptyMap2.get(entry.getKey());
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    linkedHashMap.put(entry.getKey(), new C378460Elt(str, iIntValue2, iIntValue));
                }
                for (Map.Entry entry2 : mapEmptyMap2.entrySet()) {
                    if (!linkedHashMap.containsKey(entry2.getKey())) {
                        linkedHashMap.put(entry2.getKey(), new C378460Elt((String) entry2.getKey(), 0, ((Number) entry2.getValue()).intValue()));
                    }
                }
                ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add(((Map.Entry) it.next()).getValue());
                }
                Result.m1866constructorimpl(arrayList2);
                arrayList = arrayList2;
            }
        }
        Function1<List<C378460Elt>, Unit> function1 = this.$onChange;
        if (Result.m1873isSuccessimpl(arrayList)) {
            function1.invoke(arrayList);
        }
        return Unit.INSTANCE;
    }
}
