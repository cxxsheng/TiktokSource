package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager;

import X.C1791600wc7;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager.FeedTabGuideDataManager$verifyCustomComponent$1", f = "FeedTabGuideDataManager.kt", i = {}, l = {585, 590, 595}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FeedTabGuideDataManager$verifyCustomComponent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public final /* synthetic */ InterfaceC1790950wb4 $component;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FeedTabGuideDataManager$verifyCustomComponent$1(InterfaceC1790950wb4 interfaceC1790950wb4, Function1<? super Boolean, Unit> function1, Continuation<? super FeedTabGuideDataManager$verifyCustomComponent$1> continuation) {
        super(2, continuation);
        this.$component = interfaceC1790950wb4;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedTabGuideDataManager$verifyCustomComponent$1(this.$component, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1791600wc7 c1791600wc7LJI;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2 && i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            InterfaceC1790950wb4 interfaceC1790950wb4 = this.$component;
            if (interfaceC1790950wb4 != null) {
                Function1<Boolean, Unit> function1 = this.$callback;
                InterfaceC1791130wbM interfaceC1791130wbM = FeedTabGuideDataManager.LIZ;
                InterfaceC1791130wbM interfaceC1791130wbM2 = FeedTabGuideDataManager.LIZ;
                if (interfaceC1791130wbM2 != null && (c1791600wc7LJI = interfaceC1791130wbM2.LJI(interfaceC1790950wb4)) != null) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    FeedTabGuideDataManager$verifyCustomComponent$1$1$1$1 feedTabGuideDataManager$verifyCustomComponent$1$1$1$1 = new FeedTabGuideDataManager$verifyCustomComponent$1$1$1$1(c1791600wc7LJI, function1, null);
                    this.L$0 = function1;
                    this.label = 1;
                    if (BuildersKt.withContext(main, feedTabGuideDataManager$verifyCustomComponent$1$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                    FeedTabGuideDataManager$verifyCustomComponent$1$1$2$1 feedTabGuideDataManager$verifyCustomComponent$1$1$2$1 = new FeedTabGuideDataManager$verifyCustomComponent$1$1$2$1(function1, null);
                    this.L$0 = null;
                    this.label = 2;
                    if (BuildersKt.withContext(main2, feedTabGuideDataManager$verifyCustomComponent$1$1$2$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                Function1<Boolean, Unit> function12 = this.$callback;
                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                FeedTabGuideDataManager$verifyCustomComponent$1$2$1 feedTabGuideDataManager$verifyCustomComponent$1$2$1 = new FeedTabGuideDataManager$verifyCustomComponent$1$2$1(function12, null);
                this.L$0 = null;
                this.label = 3;
                if (BuildersKt.withContext(main3, feedTabGuideDataManager$verifyCustomComponent$1$2$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
