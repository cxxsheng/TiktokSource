package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg;

import X.C373660Ee9;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic$featureInterceptor$2$1$1$responseList$1$1", f = "NewTopMsgServiceLogic.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewTopMsgServiceLogic$featureInterceptor$2$1$1$responseList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C373660Ee9>, Object> {
    public final /* synthetic */ List<Message> $canShowMsgList;
    public final /* synthetic */ GeneralFloatingBarExtModel $extModel;
    public final /* synthetic */ Set<Long> $set;
    public int I$0;
    public Object L$0;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ NewTopMsgServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTopMsgServiceLogic$featureInterceptor$2$1$1$responseList$1$1(GeneralFloatingBarExtModel generalFloatingBarExtModel, Set<Long> set, NewTopMsgServiceLogic newTopMsgServiceLogic, List<Message> list, Continuation<? super NewTopMsgServiceLogic$featureInterceptor$2$1$1$responseList$1$1> continuation) {
        super(2, continuation);
        this.$extModel = generalFloatingBarExtModel;
        this.$set = set;
        this.this$0 = newTopMsgServiceLogic;
        this.$canShowMsgList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewTopMsgServiceLogic$featureInterceptor$2$1$1$responseList$1$1(this.$extModel, this.$set, this.this$0, this.$canShowMsgList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C373660Ee9> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iLIZJ;
        String strLIZIZ;
        Long longOrNull;
        boolean zContains;
        String str;
        String str2;
        Object objLJIILLIIL = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                zContains = this.Z$0;
                iLIZJ = this.I$0;
                strLIZIZ = (String) this.L$0;
                ResultKt.throwOnFailure(objLJIILLIIL);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLJIILLIIL);
            iLIZJ = this.$extModel.LIZJ();
            strLIZIZ = this.$extModel.LIZIZ();
            Set<Long> set = this.$set;
            Map<String, String> mapLIZLLL = this.$extModel.LIZLLL();
            Object obj2 = null;
            if (mapLIZLLL != null && (str2 = mapLIZLLL.get("msg_id")) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
            } else {
                longOrNull = null;
            }
            zContains = CollectionsKt___CollectionsKt.contains(set, longOrNull);
            NewTopMsgServiceLogic newTopMsgServiceLogic = this.this$0;
            List<Message> list = this.$canShowMsgList;
            GeneralFloatingBarExtModel generalFloatingBarExtModel = this.$extModel;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Message message = (Message) next;
                Map<String, String> mapLIZLLL2 = generalFloatingBarExtModel.LIZLLL();
                if (mapLIZLLL2 != null && (str = mapLIZLLL2.get("msg_id")) != null) {
                    long msgId = message.getMsgId();
                    Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                    if (longOrNull2 != null && msgId == longOrNull2.longValue()) {
                        obj2 = next;
                        break;
                    }
                }
            }
            this.L$0 = strLIZIZ;
            this.I$0 = iLIZJ;
            this.Z$0 = zContains;
            this.label = 1;
            objLJIILLIIL = newTopMsgServiceLogic.LJIILLIIL((Message) obj2, this);
            if (objLJIILLIIL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return new C373660Ee9((CharSequence) objLJIILLIIL, strLIZIZ, iLIZJ, zContains);
    }
}
