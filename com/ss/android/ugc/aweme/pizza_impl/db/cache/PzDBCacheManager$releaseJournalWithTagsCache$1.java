package com.ss.android.ugc.aweme.pizza_impl.db.cache;

import X.C1790270wZy;
import X.C1790560waR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$releaseJournalWithTagsCache$1", f = "PzDBCacheManager.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PzDBCacheManager$releaseJournalWithTagsCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $canReLoad;
    public final /* synthetic */ String $desc;
    public final /* synthetic */ String $from;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzDBCacheManager$releaseJournalWithTagsCache$1(String str, String str2, boolean z, Continuation<? super PzDBCacheManager$releaseJournalWithTagsCache$1> continuation) {
        super(2, continuation);
        this.$from = str;
        this.$desc = str2;
        this.$canReLoad = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzDBCacheManager$releaseJournalWithTagsCache$1(this.$from, this.$desc, this.$canReLoad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object objWithContext;
        PzDBCacheManager.CacheData cacheData;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C1790560waR c1790560waR = C1790560waR.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release cache start from ");
                sb.append(this.$from);
                sb.append(". ");
                String str = this.$desc;
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                c1790560waR.LIZJ("JournalCache", StringBuilderCache.release(sb));
                AtomicReference<PzDBCacheManager.CacheData> atomicReference = PzDBCacheManager.LIZIZ;
                synchronized (atomicReference) {
                    PzDBCacheManager.CacheData cacheData2 = atomicReference.get();
                    switch (C1790270wZy.LIZ[cacheData2.LIZ.ordinal()]) {
                        case 1:
                        case 4:
                        case 5:
                        case 6:
                            z = false;
                            break;
                        case 2:
                        case 3:
                            z = true;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    if (!z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("release cache failed. state:");
                        sb2.append(cacheData2.LIZ);
                        sb2.append(" can not release");
                        c1790560waR.LJI("JournalCache", StringBuilderCache.release(sb2));
                        return Unit.INSTANCE;
                    }
                    atomicReference.set(PzDBCacheManager.CacheData.LJFF);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("release cache releasing. state:");
                    PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
                    sb3.append(PzDBCacheManager.LIZ().LIZ);
                    c1790560waR.LIZJ("JournalCache", StringBuilderCache.release(sb3));
                    this.label = 1;
                    if (PzDBCacheManager.LJ || (objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new PzDBCacheManager$unregisterComponentCallbacks$2(null), this)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objWithContext = Unit.INSTANCE;
                    }
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
            if (PzDBCacheManager.LJI > 0) {
                TransmitHandler transmitHandler = PzDBCacheManager.LJIIJ;
                if (transmitHandler != null) {
                    QmiHandler.removeCallbacks2(transmitHandler, (Runnable) PzDBCacheManager.LJIIJJI.getValue());
                }
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = PzDBCacheManager.LJIIIZ;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quit();
                }
                PzDBCacheManager.LJIIIZ = null;
                PzDBCacheManager.LJIIJ = null;
            }
            if (!this.$canReLoad && !PzDBCacheManager.LJFF) {
                cacheData = PzDBCacheManager.CacheData.LJI;
            } else {
                cacheData = PzDBCacheManager.CacheData.LIZLLL;
            }
            PzDBCacheManager.LIZIZ.set(cacheData);
            StringBuilder sb4 = StringBuilderCache.get();
            String strName = cacheData.LIZ.name();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strName.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb4.append(lowerCase);
            sb4.append(" because ");
            sb4.append(this.$from);
            sb4.append(". ");
            String str2 = this.$desc;
            if (str2 == null) {
                str2 = "";
            }
            sb4.append(str2);
            PzDBCacheManager.LJIIIIZZ = StringBuilderCache.release(sb4);
            C1790560waR c1790560waR2 = C1790560waR.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("release cache succeed. state:");
            sb5.append(PzDBCacheManager.LIZ().LIZ);
            c1790560waR2.LIZJ("JournalCache", StringBuilderCache.release(sb5));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.db.ca.PzDBCacheManager$releaseJournalWithTagsCache$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            PzDBCacheManager.LIZIZ.set(PzDBCacheManager.CacheData.LJI);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("destroyed because release failed. error:");
            sb6.append(e.getMessage());
            PzDBCacheManager.LJIIIIZZ = StringBuilderCache.release(sb6);
            C1790560waR c1790560waR3 = C1790560waR.LIZ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("release cache failed. state:");
            PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
            sb7.append(PzDBCacheManager.LIZ().LIZ);
            sb7.append(". error:");
            sb7.append(e.getMessage());
            c1790560waR3.LIZ("JournalCache", StringBuilderCache.release(sb7));
        }
        return Unit.INSTANCE;
    }
}
