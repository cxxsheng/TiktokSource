package com.ss.android.ugc.aweme.pizza_impl.keva;

import X.AbstractC1790550waQ;
import X.C1787700wVp;
import X.C1790060wZd;
import X.C1790570waS;
import X.C403001aj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaConfigMigrateToKevaAB;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.keva.PzComponentKevaHelper$migrateComponentInfoToKeva$1", f = "PzComponentKevaHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PzComponentKevaHelper$migrateComponentInfoToKeva$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public PzComponentKevaHelper$migrateComponentInfoToKeva$1(Continuation<? super PzComponentKevaHelper$migrateComponentInfoToKeva$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PzComponentKevaHelper$migrateComponentInfoToKeva$1 pzComponentKevaHelper$migrateComponentInfoToKeva$1 = new PzComponentKevaHelper$migrateComponentInfoToKeva$1(continuation);
        pzComponentKevaHelper$migrateComponentInfoToKeva$1.L$0 = obj;
        return pzComponentKevaHelper$migrateComponentInfoToKeva$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        ArrayList arrayList;
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            AtomicInteger atomicInteger = PzComponentKevaHelper.LIZIZ;
            atomicInteger.set(0);
            if (PizzaConfigMigrateToKevaAB.LIZ()) {
                PzComponentKevaHelper pzComponentKevaHelper = PzComponentKevaHelper.LIZ;
                if (!PzComponentKevaHelper.LIZIZ()) {
                    atomicInteger.set(1);
                    try {
                        List<C1787700wVp> all = PzDatabase.LIZ.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZJ().getAll();
                        Integer numBoxInt2 = null;
                        if (all != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(all, 10));
                            for (C1787700wVp c1787700wVp : all) {
                                arrayList.add(new C1790060wZd(c1787700wVp.LIZ, c1787700wVp.LIZIZ, c1787700wVp.LJ, c1787700wVp.LJI));
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                C1790060wZd c1790060wZd = (C1790060wZd) it.next();
                                C403001aj.LIZJ(c1790060wZd.LIZ(), c1790060wZd.LIZIZ(), c1790060wZd.LJ(), GsonUtil.getGson().toJson(c1790060wZd));
                            }
                        } else {
                            arrayList = null;
                        }
                        synchronized (obj2) {
                            PzComponentKevaHelper pzComponentKevaHelper2 = PzComponentKevaHelper.LIZ;
                            for (C1790060wZd c1790060wZd2 = (C1790060wZd) ((ConcurrentLinkedQueue) PzComponentKevaHelper.LIZJ.getValue()).poll(); c1790060wZd2 != null; c1790060wZd2 = (C1790060wZd) ((ConcurrentLinkedQueue) PzComponentKevaHelper.LIZJ.getValue()).poll()) {
                                PzComponentKevaHelper pzComponentKevaHelper3 = PzComponentKevaHelper.LIZ;
                                PzComponentKevaHelper.LIZLLL(c1790060wZd2);
                            }
                            PzComponentKevaHelper.LIZIZ.set(2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("migrateComponentInfoToKeva finish, database components count: ");
                        if (all == null) {
                            numBoxInt = null;
                        } else {
                            numBoxInt = Boxing.boxInt(all.size());
                        }
                        sb.append(numBoxInt);
                        sb.append(",keva components count: ");
                        if (arrayList != null) {
                            numBoxInt2 = Boxing.boxInt(arrayList.size());
                        }
                        sb.append(numBoxInt2);
                        sb.append("\ndatabase components: ");
                        sb.append(all);
                        sb.append("\nkeva components: ");
                        sb.append(arrayList);
                        AbstractC1790550waQ.LIZLLL("Local", StringBuilderCache.release(sb));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.kev.PzComponentKevaHelper$migrateComponentInfoToKeva$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        PzComponentKevaHelper.LIZIZ.set(3);
                        ConcurrentHashMap<String, Integer> concurrentHashMap = PzConfigKevaHelper.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("组件表迁移到 Keva 失败：");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        PzConfigKevaHelper.LIZIZ(StringBuilderCache.release(sb2));
                        C1790570waS c1790570waS = C1790570waS.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("migrateComponentInfoToKeva failed, ");
                        sb3.append(thM1869exceptionOrNullimpl.getMessage());
                        c1790570waS.LIZIZ("Local", StringBuilderCache.release(sb3), thM1869exceptionOrNullimpl);
                    }
                    if (PzComponentKevaHelper.LIZIZ.get() == 2) {
                        PzKevaManager.LIZ().storeBoolean("has_component_table_migrated_to_keva_new", true);
                        PzConfigKevaHelper.LIZIZ("组件表迁移到 Keva 成功");
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
