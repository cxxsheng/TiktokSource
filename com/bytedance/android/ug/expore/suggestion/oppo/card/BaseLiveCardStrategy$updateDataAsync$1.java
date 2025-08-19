package com.bytedance.android.ug.expore.suggestion.oppo.card;

import X.C463430Hze;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.service.model.ServiceCard;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.bytedance.android.ug.expore.suggestion.oppo.card.BaseLiveCardStrategy$updateDataAsync$1", f = "BaseLiveCardStrategy.kt", i = {0, 1, 1}, l = {453, 186}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "startTime"}, s = {"L$0", "L$0", "J$0"})
/* loaded from: classes3.dex */
public final class BaseLiveCardStrategy$updateDataAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ServiceCard $card;
    public final /* synthetic */ C463430Hze $liveData;
    public final /* synthetic */ String $updateMode;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ BaseLiveCardStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLiveCardStrategy$updateDataAsync$1(BaseLiveCardStrategy baseLiveCardStrategy, ServiceCard serviceCard, C463430Hze c463430Hze, String str, Continuation<? super BaseLiveCardStrategy$updateDataAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = baseLiveCardStrategy;
        this.$card = serviceCard;
        this.$liveData = c463430Hze;
        this.$updateMode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseLiveCardStrategy$updateDataAsync$1(this.this$0, this.$card, this.$liveData, this.$updateMode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        ServiceCard serviceCard;
        C463430Hze c463430Hze;
        String str;
        BaseLiveCardStrategy baseLiveCardStrategy;
        long jCurrentTimeMillis;
        BaseLiveCardStrategy baseLiveCardStrategy2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        jCurrentTimeMillis = this.J$0;
                        serviceCard = (ServiceCard) this.L$2;
                        ?? r6 = (BaseCardStrategy) this.L$1;
                        mutex = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            baseLiveCardStrategy2 = r6;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("dispatch cost time: ");
                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            sb.append("ms");
                            baseLiveCardStrategy2.LIZIZ(serviceCard, StringBuilderCache.release(sb));
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            mutex.unlock(null);
                            throw th;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$4;
                c463430Hze = (C463430Hze) this.L$3;
                serviceCard = (ServiceCard) this.L$2;
                BaseLiveCardStrategy baseLiveCardStrategy3 = (BaseLiveCardStrategy) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                baseLiveCardStrategy = baseLiveCardStrategy3;
            } else {
                ResultKt.throwOnFailure(obj);
                BaseLiveCardStrategy baseLiveCardStrategy4 = this.this$0;
                mutex = baseLiveCardStrategy4.LIZJ;
                serviceCard = this.$card;
                c463430Hze = this.$liveData;
                str = this.$updateMode;
                this.L$0 = mutex;
                this.L$1 = baseLiveCardStrategy4;
                this.L$2 = serviceCard;
                this.L$3 = c463430Hze;
                this.L$4 = str;
                this.label = 1;
                baseLiveCardStrategy = baseLiveCardStrategy4;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            this.L$0 = mutex;
            this.L$1 = baseLiveCardStrategy;
            this.L$2 = serviceCard;
            this.L$3 = null;
            this.L$4 = null;
            this.J$0 = jCurrentTimeMillis;
            this.label = 2;
            Object objLJIIJJI = baseLiveCardStrategy.LJIIJJI(serviceCard, c463430Hze, str, this);
            baseLiveCardStrategy2 = baseLiveCardStrategy;
            if (objLJIIJJI == coroutine_suspended) {
                return coroutine_suspended;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dispatch cost time: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb2.append("ms");
            baseLiveCardStrategy2.LIZIZ(serviceCard, StringBuilderCache.release(sb2));
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            mutex.unlock(null);
            throw th;
        }
    }
}
