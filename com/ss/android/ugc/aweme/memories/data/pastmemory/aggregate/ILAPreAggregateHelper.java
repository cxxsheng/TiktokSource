package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.AbstractC1867850yb6;
import X.C09H1;
import X.C0LCR;
import X.C1387660m6b;
import X.C1387700m6f;
import X.C1776050wD2;
import X.C2268221DjV;
import X.C676560QYx;
import X.C676990QaE;
import X.C677000QaF;
import X.C677010QaG;
import X.C677030QaI;
import android.content.Context;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.MomentConfig;
import com.bytedance.ilasdk.jni.MomentConfigVector;
import com.bytedance.ilasdk.jni.MomentVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class ILAPreAggregateHelper {
    public static final ILAPreAggregateHelper LIZ = new ILAPreAggregateHelper();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(245));

    static {
        new C09H1(CoroutineExceptionHandler.Key);
    }

    public static void LIZIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context applicationContext = ctx.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = C2268221DjV.LIZIZ();
        }
        AtomicBoolean atomicBoolean = LIZIZ;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MemoUtils.LIZ(), null, new ILAPreAggregateHelper$runExtraTaskIfNeed$1(applicationContext, null), 2, null);
    }

    public static void LIZ(CancellableContinuation cancellableContinuation, Unit unit) {
        if (cancellableContinuation.isActive() && !cancellableContinuation.isCompleted() && !cancellableContinuation.isCancelled()) {
            Result.m1866constructorimpl(unit);
            cancellableContinuation.resumeWith(unit);
        }
    }

    public static Object LIZJ(Context context, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Triple<Integer, Integer, Integer> tripleLIZJ = C677030QaI.LIZJ();
        int iIntValue = tripleLIZJ.getFirst().intValue();
        int iIntValue2 = tripleLIZJ.getSecond().intValue();
        int iIntValue3 = tripleLIZJ.getThird().intValue();
        Calendar calendar = Calendar.getInstance();
        calendar.set(iIntValue, iIntValue2 - 1, iIntValue3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < 7; i++) {
            calendar.add(5, 1);
            Intrinsics.checkNotNull(calendar);
            linkedHashSet.add(C677010QaG.LIZIZ(0, new Triple(Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)))));
        }
        List<C676990QaE> list = CollectionsKt___CollectionsKt.toList(linkedHashSet);
        boolean zIsEmpty = list.isEmpty();
        ILAPreAggregateHelper iLAPreAggregateHelper = LIZ;
        if (zIsEmpty) {
            LIZ(cancellableContinuationImpl, Unit.INSTANCE);
        } else {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            for (C676990QaE c676990QaE : list) {
                C0LCR.LIZ.getClass();
                if (!C1387660m6b.LIZ().LIZJ(c676990QaE.LJI)) {
                    arrayList.add(c676990QaE);
                }
            }
            if (arrayList.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iLAPreAggregateHelper);
                sb.append(" needAggregate album is empty, success callback");
                C1387700m6f.LJII("ILAPreAggregateHelper", StringBuilderCache.release(sb));
                LIZ(cancellableContinuationImpl, Unit.INSTANCE);
            } else {
                C1387700m6f.LJII("ILAPreAggregateHelper", "start pre aggregate");
                AssetVector assetVectorLIZLLL = C677000QaF.LIZLLL(context, arrayList);
                ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                iLASDKImpl.getClass();
                MomentConfigVector momentConfigVector = new MomentConfigVector();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Iterator<MomentConfig> it2 = C677000QaF.LIZ((C676990QaE) it.next()).iterator();
                    while (it2.hasNext()) {
                        MomentConfig next = it2.next();
                        next.setMerge_aggregate_(false);
                        momentConfigVector.add(next);
                    }
                }
                iLASDKImpl.LJ(assetVectorLIZLLL, momentConfigVector, new C676560QYx(), new AbstractC1867850yb6() { // from class: X.0QZB
                    @Override // X.AbstractC1867850yb6
                    public final void LIZ(int i2, boolean z, MomentVector momentVector) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this);
                        sb2.append(" preAggregate finish cost:");
                        sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                        C1387700m6f.LJII("ILAPreAggregateHelper", StringBuilderCache.release(sb2));
                        ILAPreAggregateHelper iLAPreAggregateHelper2 = ILAPreAggregateHelper.LIZ;
                        ILAPreAggregateHelper.LIZ(cancellableContinuationImpl, Unit.INSTANCE);
                    }
                }, 20);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZLLL(android.content.Context r16, kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper.LIZLLL(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
