package com.ss.android.ugc.aweme.closefriends.moment.interceptor;

import X.C1280360jJX;
import X.C1402430mUQ;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment.interceptor.MomentMemoryInterceptor$generateMemory$1$1$1", f = "MomentMemoryInterceptor.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MomentMemoryInterceptor$generateMemory$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $clickFrom;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $memoryShootWay;
    public final /* synthetic */ List<C1402430mUQ> $momentList;
    public final /* synthetic */ MomentMemoryManager $momentMemoryManager;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MomentMemoryInterceptor$generateMemory$1$1$1(MomentMemoryManager momentMemoryManager, Context context, List<? extends C1402430mUQ> list, Ref.ObjectRef<String> objectRef, String str, Continuation<? super MomentMemoryInterceptor$generateMemory$1$1$1> continuation) {
        super(2, continuation);
        this.$momentMemoryManager = momentMemoryManager;
        this.$context = context;
        this.$momentList = list;
        this.$clickFrom = objectRef;
        this.$memoryShootWay = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentMemoryInterceptor$generateMemory$1$1$1(this.$momentMemoryManager, this.$context, this.$momentList, this.$clickFrom, this.$memoryShootWay, continuation);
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
            MomentMemoryManager momentMemoryManager = this.$momentMemoryManager;
            Activity activityLIZIZ = C1280360jJX.LIZIZ(this.$context);
            List<C1402430mUQ> list = this.$momentList;
            String str = this.$clickFrom.element;
            String str2 = this.$memoryShootWay;
            this.label = 1;
            if (momentMemoryManager.LJ(activityLIZIZ, list, str, str2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
