package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.AbstractC2342008zn;
import X.C08D0;
import X.C2341908zm;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryAsyncLoadCache$1", f = "LandscapeFeedCacheManager.kt", i = {0}, l = {164}, m = "invokeSuspend", n = {"$this$safeLaunch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager$tryAsyncLoadCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $startLoadTime;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedCacheManager$tryAsyncLoadCache$1(long j, Continuation<? super LandscapeFeedCacheManager$tryAsyncLoadCache$1> continuation) {
        super(2, continuation);
        this.$startLoadTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LandscapeFeedCacheManager$tryAsyncLoadCache$1 landscapeFeedCacheManager$tryAsyncLoadCache$1 = new LandscapeFeedCacheManager$tryAsyncLoadCache$1(this.$startLoadTime, continuation);
        landscapeFeedCacheManager$tryAsyncLoadCache$1.L$0 = obj;
        return landscapeFeedCacheManager$tryAsyncLoadCache$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Job job;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            LandscapeFeedCacheManager$tryAsyncLoadCache$1$list$1 landscapeFeedCacheManager$tryAsyncLoadCache$1$list$1 = new LandscapeFeedCacheManager$tryAsyncLoadCache$1$list$1(null);
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, landscapeFeedCacheManager$tryAsyncLoadCache$1$list$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CoroutineScopeKt.ensureActive(coroutineScope);
        CopyOnWriteArrayList<LandscapeFeedItem> copyOnWriteArrayList = LandscapeFeedCacheManager.LIZLLL;
        copyOnWriteArrayList.addAll((List) obj);
        if ((!copyOnWriteArrayList.isEmpty()) && (job = LandscapeFeedCacheManager.LJ) != null && job.isCompleted()) {
            CopyOnWriteArrayList<C08D0> copyOnWriteArrayList2 = LandscapeFeedCacheManager.LJFF;
            if (!copyOnWriteArrayList2.isEmpty()) {
                LandscapeFeedCacheManager.LIZ.getClass();
                LandscapeFeedCacheManager.LIZ(copyOnWriteArrayList, copyOnWriteArrayList2);
                C2341908zm.LIZJ(new AbstractC2342008zn() { // from class: X.08zo
                    @Override // X.AbstractC2342008zn
                    public final String LIZ() {
                        return "after_cache_load";
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
