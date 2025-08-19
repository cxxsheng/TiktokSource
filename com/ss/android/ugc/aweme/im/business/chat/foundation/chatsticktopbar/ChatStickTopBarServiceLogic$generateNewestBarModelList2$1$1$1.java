package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C373660Ee9;
import X.InterfaceC373650Ee8;
import com.ss.android.ugc.aweme.im.service.model.BarDataExtModel;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1", f = "ChatStickTopBarServiceLogic.kt", i = {0}, l = {260}, m = "invokeSuspend", n = {"interceptorResponseListAll"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, List<BarDataExtModel>> $availableUserBarData;
    public final /* synthetic */ List<GeneralFloatingBarExtModel> $barExtDataList;
    public final /* synthetic */ Map<Integer, List<GeneralFloatingBarExtModel>> $tobeInterceptedBarExtDataMap;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChatStickTopBarServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, List<GeneralFloatingBarExtModel> list, Map<Integer, ? extends List<GeneralFloatingBarExtModel>> map, Map<String, ? extends List<BarDataExtModel>> map2, Continuation<? super ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = chatStickTopBarServiceLogic;
        this.$barExtDataList = list;
        this.$tobeInterceptedBarExtDataMap = map;
        this.$availableUserBarData = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1 chatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1 = new ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1(this.this$0, this.$barExtDataList, this.$tobeInterceptedBarExtDataMap, this.$availableUserBarData, continuation);
        chatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1.L$0 = obj;
        return chatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List arrayList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                arrayList = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ConcurrentHashMap<Integer, InterfaceC373650Ee8> concurrentHashMap = this.this$0.f10477m;
            Map<Integer, List<GeneralFloatingBarExtModel>> map = this.$tobeInterceptedBarExtDataMap;
            ArrayList arrayList2 = new ArrayList(concurrentHashMap.size());
            for (Map.Entry<Integer, InterfaceC373650Ee8> entry : concurrentHashMap.entrySet()) {
                arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$deferredResult$1$1(entry.getValue(), map, entry.getKey().intValue(), null), 3, null));
            }
            arrayList = new ArrayList();
            this.L$0 = arrayList;
            this.label = 1;
            obj = AwaitKt.awaitAll(arrayList2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList3.add(Boxing.boxBoolean(arrayList.addAll((List) it.next())));
        }
        ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = this.this$0;
        List<GeneralFloatingBarExtModel> list = this.$barExtDataList;
        ALambdaS584S0200000_8 aLambdaS584S0200000_8 = new ALambdaS584S0200000_8(chatStickTopBarServiceLogic, (ChatStickTopBarServiceLogic) this.$availableUserBarData, (Map<String, ? extends List<BarDataExtModel>>) 19);
        chatStickTopBarServiceLogic.getClass();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!((C373660Ee9) obj2).LIZJ) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            C373660Ee9 c373660Ee9 = (C373660Ee9) it2.next();
            arrayList5.add(TuplesKt.to(Integer.valueOf(c373660Ee9.LIZ), c373660Ee9.LIZIZ));
        }
        final Set set = CollectionsKt___CollectionsKt.toSet(arrayList5);
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new Function1<GeneralFloatingBarExtModel, Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$ensureAvailableExtDataAfterInterceptor$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(GeneralFloatingBarExtModel generalFloatingBarExtModel) {
                GeneralFloatingBarExtModel it3 = generalFloatingBarExtModel;
                Intrinsics.checkNotNullParameter(it3, "it");
                return Boolean.valueOf(set.contains(TuplesKt.to(Integer.valueOf(it3.LIZJ()), it3.LIZIZ())));
            }
        });
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList) {
            C373660Ee9 c373660Ee92 = (C373660Ee9) obj3;
            if (c373660Ee92.LIZJ && c373660Ee92.LIZLLL != null) {
                arrayList6.add(obj3);
            }
        }
        aLambdaS584S0200000_8.invoke(mutableList, arrayList6);
        return Unit.INSTANCE;
    }
}
