package com.ss.android.ugc.aweme.bizlogic.imcontact.logic;

import X.C378150ElO;
import X.C378170ElQ;
import X.C378460Elt;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl;
import com.ss.android.ugc.aweme.bizlogic.imcontact.logic.ContactFollowChangeHandler;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.logic.ContactFollowChangeHandler$observeFollowerStatusChange$1", f = "ContactFollowChangeHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactFollowChangeHandler$observeFollowerStatusChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<List<C378460Elt>, Unit> $onChange;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactFollowChangeHandler$observeFollowerStatusChange$1(Function1<? super List<C378460Elt>, Unit> function1, Continuation<? super ContactFollowChangeHandler$observeFollowerStatusChange$1> continuation) {
        super(2, continuation);
        this.$onChange = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactFollowChangeHandler$observeFollowerStatusChange$1(this.$onChange, continuation);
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
            Flow flowLIZJ = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeUserEntity.class)).LIZJ(new C378150ElO());
            final Function1<List<C378460Elt>, Unit> function1 = this.$onChange;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Elr
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int iIntValue;
                    C378450Els c378450Els = (C378450Els) obj2;
                    if (c378450Els.LIZIZ != LocalizeDataNetScene.FullSync) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        ArrayList arrayList = new ArrayList();
                        for (T t2 : c378450Els.LJ) {
                            arrayList.add(t2);
                            linkedHashMap.put(t2, 0);
                        }
                        for (LocalizeUserEntity localizeUserEntity : c378450Els.LIZLLL) {
                            String uidValue = localizeUserEntity.getUidValue();
                            String str = "";
                            if (uidValue == null) {
                                uidValue = "";
                            }
                            arrayList.add(uidValue);
                            String uidValue2 = localizeUserEntity.getUidValue();
                            if (uidValue2 != null) {
                                str = uidValue2;
                            }
                            linkedHashMap.put(str, Integer.valueOf(localizeUserEntity.getFollowStatusValue()));
                        }
                        Object objLIZ = C378190ElS.LIZ(new C376310EiQ(arrayList), "queryByFollowerChange");
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (Result.m1872isFailureimpl(objLIZ)) {
                            objLIZ = null;
                        }
                        Map map = (Map) objLIZ;
                        if (map != null) {
                            for (Map.Entry entry : map.entrySet()) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            Object key = entry2.getKey();
                            Integer num = (Integer) linkedHashMap2.get(entry2.getKey());
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            arrayList2.add(new Triple(key, Integer.valueOf(iIntValue), entry2.getValue()));
                        }
                        ContactFollowChangeHandler.LIZJ(arrayList2);
                    } else {
                        SocialContactDataServiceImpl.LIZ.getClass();
                        C378330Elg.LIZ("notifyFtsChange");
                        Function0<Unit> function0 = SocialContactDataServiceImpl.LIZIZ;
                        if (function0 != null) {
                            function0.invoke();
                        }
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
