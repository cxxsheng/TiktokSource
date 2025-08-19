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
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryAsyncLoadCache$2", f = "LandscapeFeedCacheManager.kt", i = {0}, l = {181}, m = "invokeSuspend", n = {"$this$safeLaunch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager$tryAsyncLoadCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public LandscapeFeedCacheManager$tryAsyncLoadCache$2(Continuation<? super LandscapeFeedCacheManager$tryAsyncLoadCache$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LandscapeFeedCacheManager$tryAsyncLoadCache$2 landscapeFeedCacheManager$tryAsyncLoadCache$2 = new LandscapeFeedCacheManager$tryAsyncLoadCache$2(continuation);
        landscapeFeedCacheManager$tryAsyncLoadCache$2.L$0 = obj;
        return landscapeFeedCacheManager$tryAsyncLoadCache$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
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
            LandscapeFeedCacheManager.LIZ.getClass();
            System.currentTimeMillis();
            String[] stringArray = LandscapeFeedCache.LIZ.getStringArray("cache_keys", new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            List list = ArraysKt___ArraysKt.toList(stringArray);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            LandscapeFeedCacheManager$tryAsyncLoadCache$2$result$1 landscapeFeedCacheManager$tryAsyncLoadCache$2$result$1 = new LandscapeFeedCacheManager$tryAsyncLoadCache$2$result$1(list, null);
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, landscapeFeedCacheManager$tryAsyncLoadCache$2$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((List) obj).isEmpty()) {
            return Unit.INSTANCE;
        }
        CoroutineScopeKt.ensureActive(coroutineScope);
        Job job = LandscapeFeedCacheManager.LIZJ;
        if (job != null && job.isCompleted()) {
            CopyOnWriteArrayList<LandscapeFeedItem> copyOnWriteArrayList = LandscapeFeedCacheManager.LIZLLL;
            if (!copyOnWriteArrayList.isEmpty()) {
                LandscapeFeedCacheManager landscapeFeedCacheManager = LandscapeFeedCacheManager.LIZ;
                CopyOnWriteArrayList<C08D0> copyOnWriteArrayList2 = LandscapeFeedCacheManager.LJFF;
                landscapeFeedCacheManager.getClass();
                LandscapeFeedCacheManager.LIZ(copyOnWriteArrayList, copyOnWriteArrayList2);
                C2341908zm.LIZJ(new AbstractC2342008zn() { // from class: X.08zp
                    @Override // X.AbstractC2342008zn
                    public final String LIZ() {
                        return "after_safety_check";
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
