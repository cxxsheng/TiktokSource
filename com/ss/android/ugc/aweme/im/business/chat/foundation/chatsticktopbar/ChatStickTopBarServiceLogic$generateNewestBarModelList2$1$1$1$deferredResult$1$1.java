package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C373660Ee9;
import X.InterfaceC373650Ee8;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$deferredResult$1$1", f = "ChatStickTopBarServiceLogic.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$deferredResult$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C373660Ee9>>, Object> {
    public final /* synthetic */ int $barType;
    public final /* synthetic */ InterfaceC373650Ee8 $interceptor;
    public final /* synthetic */ Map<Integer, List<GeneralFloatingBarExtModel>> $tobeInterceptedBarExtDataMap;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$deferredResult$1$1(InterfaceC373650Ee8 interfaceC373650Ee8, Map<Integer, ? extends List<GeneralFloatingBarExtModel>> map, int i, Continuation<? super ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$deferredResult$1$1> continuation) {
        super(2, continuation);
        this.$interceptor = interfaceC373650Ee8;
        this.$tobeInterceptedBarExtDataMap = map;
        this.$barType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$deferredResult$1$1(this.$interceptor, this.$tobeInterceptedBarExtDataMap, this.$barType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C373660Ee9>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C373660Ee9>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C373660Ee9>> continuation) {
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
            InterfaceC373650Ee8 interfaceC373650Ee8 = this.$interceptor;
            List<GeneralFloatingBarExtModel> listEmptyList = this.$tobeInterceptedBarExtDataMap.get(Boxing.boxInt(this.$barType));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.label = 1;
            obj = interfaceC373650Ee8.LJIIL(listEmptyList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
