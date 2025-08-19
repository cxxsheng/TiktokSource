package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C373660Ee9;
import com.ss.android.ugc.aweme.im.service.model.BarDataExtModel;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1", f = "ChatStickTopBarServiceLogic.kt", i = {0}, l = {275}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<GeneralFloatingBarExtModel> $availableExtDataList;
    public final /* synthetic */ List<C373660Ee9> $availableInterceptorList;
    public final /* synthetic */ Map<String, List<BarDataExtModel>> $availableUserBarData;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChatStickTopBarServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1(List<GeneralFloatingBarExtModel> list, Map<String, ? extends List<BarDataExtModel>> map, ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, List<C373660Ee9> list2, Continuation<? super ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1> continuation) {
        super(2, continuation);
        this.$availableExtDataList = list;
        this.$availableUserBarData = map;
        this.this$0 = chatStickTopBarServiceLogic;
        this.$availableInterceptorList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1 chatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1 = new ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1(this.$availableExtDataList, this.$availableUserBarData, this.this$0, this.$availableInterceptorList, continuation);
        chatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1.L$0 = obj;
        return chatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Object obj3 = this.L$0;
                ResultKt.throwOnFailure(objAwaitAll);
                obj2 = obj3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<GeneralFloatingBarExtModel> list = this.$availableExtDataList;
            Map<String, List<BarDataExtModel>> map = this.$availableUserBarData;
            ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = this.this$0;
            List<C373660Ee9> list2 = this.$availableInterceptorList;
            ArrayList arrayList = new ArrayList();
            for (GeneralFloatingBarExtModel generalFloatingBarExtModel : list) {
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1$availableBarModelList$1$1(chatStickTopBarServiceLogic, generalFloatingBarExtModel.LJIIL(map.get(generalFloatingBarExtModel.LIZIZ())), list2, null), 3, null);
                if (deferredAsync$default != null) {
                    arrayList.add(deferredAsync$default);
                }
            }
            this.L$0 = coroutineScope;
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            obj2 = coroutineScope;
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        NoticeSessionUtilsKt.runOnMain(obj2, new ALambdaS533S0200000_8(this.this$0, (ChatStickTopBarServiceLogic) objAwaitAll, (List<GeneralFloatingBar>) 32));
        return Unit.INSTANCE;
    }
}
