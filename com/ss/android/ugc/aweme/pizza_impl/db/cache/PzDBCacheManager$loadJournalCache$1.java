package com.ss.android.ugc.aweme.pizza_impl.db.cache;

import X.C1790560waR;
import androidx.sqlite.db.SimpleSQLiteQuery;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$loadJournalCache$1", f = "PzDBCacheManager.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PzDBCacheManager$loadJournalCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $from;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzDBCacheManager$loadJournalCache$1(String str, Continuation<? super PzDBCacheManager$loadJournalCache$1> continuation) {
        super(2, continuation);
        this.$from = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PzDBCacheManager$loadJournalCache$1 pzDBCacheManager$loadJournalCache$1 = new PzDBCacheManager$loadJournalCache$1(this.$from, continuation);
        pzDBCacheManager$loadJournalCache$1.L$0 = obj;
        return pzDBCacheManager$loadJournalCache$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                C1790560waR c1790560waR = C1790560waR.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load cache start from ");
                sb.append(this.$from);
                c1790560waR.LIZJ("JournalCache", StringBuilderCache.release(sb));
                AtomicReference<PzDBCacheManager.CacheData> atomicReference = PzDBCacheManager.LIZIZ;
                PzDBCacheManager.CacheData cacheData = PzDBCacheManager.CacheData.LIZJ;
                PzDBCacheManager.CacheData cacheData2 = PzDBCacheManager.CacheData.LIZLLL;
                while (true) {
                    if (!atomicReference.compareAndSet(cacheData, cacheData2)) {
                        if (atomicReference.get() != cacheData) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    C1790560waR.LIZ.LIZJ("JournalCache", "cache state initialize");
                }
                AtomicReference<PzDBCacheManager.CacheData> atomicReference2 = PzDBCacheManager.LIZIZ;
                PzDBCacheManager.CacheData cacheData3 = PzDBCacheManager.CacheData.LIZLLL;
                PzDBCacheManager.CacheData cacheData4 = PzDBCacheManager.CacheData.LJ;
                while (true) {
                    if (!atomicReference2.compareAndSet(cacheData3, cacheData4)) {
                        if (atomicReference2.get() != cacheData3) {
                            z2 = false;
                            break;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
                if (!z2) {
                    C1790560waR c1790560waR2 = C1790560waR.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load cache failed. state:");
                    PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
                    sb2.append(PzDBCacheManager.LIZ().LIZ);
                    sb2.append(" is not IDLE");
                    c1790560waR2.LJI("JournalCache", StringBuilderCache.release(sb2));
                    return Unit.INSTANCE;
                }
                C1790560waR c1790560waR3 = C1790560waR.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load cache loading. state:");
                PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
                sb3.append(PzDBCacheManager.LIZ().LIZ);
                c1790560waR3.LIZJ("JournalCache", StringBuilderCache.release(sb3));
                if (!PzDBCacheManager.LJ && PzDBCacheManager.LIZIZ()) {
                    c1790560waR3.LJI("JournalCache", "load cache failed. system in low memory");
                    PzDBCacheManager.LJI("load_cache", "checkSystemInLowMemory", false);
                    return Unit.INSTANCE;
                }
                PzJournalCacheDatabase pzJournalCacheDatabase = new PzJournalCacheDatabase(PzDatabase.LIZ.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LJFF().LJIILJJIL(new SimpleSQLiteQuery("SELECT * FROM pz_journals")));
                String str = this.$from;
                synchronized (obj2) {
                    for (Function1 function1 = (Function1) ((ConcurrentLinkedQueue) PzDBCacheManager.LIZLLL.getValue()).poll(); function1 != null; function1 = (Function1) ((ConcurrentLinkedQueue) PzDBCacheManager.LIZLLL.getValue()).poll()) {
                        function1.invoke(pzJournalCacheDatabase);
                        PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
                    }
                    PzDBCacheManager.LIZIZ.set(new PzDBCacheManager.CacheData(PzDBCacheManager.CacheData.State.IN_USE, pzJournalCacheDatabase));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("in_use because ");
                    sb4.append(str);
                    sb4.append('.');
                    PzDBCacheManager.LJIIIIZZ = StringBuilderCache.release(sb4);
                    C1790560waR c1790560waR4 = C1790560waR.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("load cache succeed. state:");
                    PzDBCacheManager pzDBCacheManager4 = PzDBCacheManager.LIZ;
                    sb5.append(PzDBCacheManager.LIZ().LIZ);
                    c1790560waR4.LIZJ("JournalCache", StringBuilderCache.release(sb5));
                }
                PzDBCacheManager.LJII();
                this.label = 1;
                if (PzDBCacheManager.LJ || (objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new PzDBCacheManager$registerComponentCallbacks$2(null), this)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objWithContext = Unit.INSTANCE;
                }
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.db.ca.PzDBCacheManager$loadJournalCache$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C1790560waR.LIZ.LIZIZ("JournalCache", "load cache failed.", e);
            PzDBCacheManager pzDBCacheManager5 = PzDBCacheManager.LIZ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("error:");
            sb6.append(e.getMessage());
            PzDBCacheManager.LJI("load_cache", StringBuilderCache.release(sb6), false);
        }
        return Unit.INSTANCE;
    }
}
