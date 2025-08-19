package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import X.C0KO3;
import X.C527780Kg9;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$notifyGroupPFPInfoChange$2", f = "GroupPFPHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$notifyGroupPFPInfoChange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C527780Kg9 $groupPFPMsgInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$notifyGroupPFPInfoChange$2(C527780Kg9 c527780Kg9, Continuation<? super GroupPFPHelper$notifyGroupPFPInfoChange$2> continuation) {
        super(2, continuation);
        this.$groupPFPMsgInfo = c527780Kg9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupPFPHelper$notifyGroupPFPInfoChange$2(this.$groupPFPMsgInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ConcurrentHashSet<C0KO3> concurrentHashSet = GroupPFPHelper.e;
            C527780Kg9 c527780Kg9 = this.$groupPFPMsgInfo;
            Iterator<C0KO3> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                it.next().LIZ(c527780Kg9.LIZ());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
