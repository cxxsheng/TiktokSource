package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C0LCR;
import X.C0LLO;
import X.C1388360m7j;
import X.C1776240wDL;
import X.C23659098s;
import X.C2387109Gw;
import X.C676990QaE;
import X.C677000QaF;
import android.content.Context;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes24.dex */
public final class ILAAlbumAggregateApiImpl implements C0LCR {
    public static final ILAAlbumAggregateApiImpl LIZIZ = new ILAAlbumAggregateApiImpl();
    public static volatile boolean LIZJ;
    public static final Lazy LIZLLL;

    static {
        if (!LIZJ) {
            LIZJ = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MemoUtils.LIZ(), null, new ILAAlbumAggregateApiImpl$initObserver$1(null), 2, null);
        }
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(746));
    }

    @Override // X.C0LCR
    public final boolean LIZJ(String albumKey) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        return ILAAlbumAggregateKeva.LIZJ(albumKey);
    }

    @Override // X.C0LCR
    public final boolean LJII(String albumKey) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        return ILAAlbumAggregateKeva.LIZLLL(albumKey);
    }

    public static LocalData LJIILJJIL(C1388360m7j c1388360m7j) {
        double vida_score_;
        Asset asset = c1388360m7j.LIZ;
        ScanResult scanResult = c1388360m7j.LIZIZ;
        if (scanResult != null) {
            vida_score_ = scanResult.getVida_score_();
        } else {
            vida_score_ = 0.0d;
        }
        return C677000QaF.LJ(asset, vida_score_);
    }

    @Override // X.C0LCR
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ILAAlbumAggregateApiImpl$initWithContext$1(null), 2, null);
    }

    public static C1388360m7j LJIIJ(C2387109Gw c2387109Gw) {
        Object next;
        Iterator<T> it = c2387109Gw.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1388360m7j c1388360m7j = (C1388360m7j) next;
                c1388360m7j.getClass();
                ILAAlbumAggregateRepo iLAAlbumAggregateRepo = ILAAlbumAggregateRepo.LIZ;
                Asset asset = c1388360m7j.LIZ;
                iLAAlbumAggregateRepo.getClass();
                if (ILAAlbumAggregateRepo.LIZ(asset)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1388360m7j) next;
    }

    @Override // X.C0LCR
    public final long LJIIIZ(String albumKey) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        Lazy lazy = ILAAlbumAggregateKeva.LIZ;
        Keva kevaLIZ = ILAAlbumAggregateKeva.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cnt_");
        sb.append(albumKey);
        if (!kevaLIZ.contains(StringBuilderCache.release(sb))) {
            return -1L;
        }
        Keva kevaLIZ2 = ILAAlbumAggregateKeva.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cnt_");
        sb2.append(albumKey);
        return kevaLIZ2.getLong(StringBuilderCache.release(sb2), -1L);
    }

    @Override // X.C0LCR
    public final Long LJ(String albumKey) {
        C2387109Gw c2387109Gw;
        List<C1388360m7j> list;
        List<C1388360m7j> list2;
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        ILAAlbumAggregateRepo.LIZ.getClass();
        Map<String, C2387109Gw> albumCache = ILAAlbumAggregateRepo.LJII;
        Intrinsics.checkNotNullExpressionValue(albumCache, "albumCache");
        if (albumCache.containsKey(albumKey)) {
            C2387109Gw c2387109Gw2 = albumCache.get(albumKey);
            if (c2387109Gw2 == null || (list2 = c2387109Gw2.LIZIZ) == null) {
                return null;
            }
            return Long.valueOf(list2.size());
        }
        Map<String, C2387109Gw> preparingAlbum = ILAAlbumAggregateRepo.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(preparingAlbum, "preparingAlbum");
        if (!preparingAlbum.containsKey(albumKey) || (c2387109Gw = preparingAlbum.get(albumKey)) == null || (list = c2387109Gw.LIZIZ) == null) {
            return null;
        }
        return Long.valueOf(list.size());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // X.C0LCR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(X.C676990QaE r5) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl.LJIIIIZZ(X.0QaE):void");
    }

    @Override // X.C0LCR
    public final void LIZ(Context context, C676990QaE aggregationInfo) {
        IMemoriesService iMemoriesServiceMemoriesService;
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
        String str = aggregationInfo.LJI;
        if (ILAAlbumAggregateKeva.LIZJ(str)) {
            C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ILAAlbumAggregateApi:prepareAlbum] AlbumInfo ");
            sb.append(str);
            sb.append(" is existed, no need to prepare");
            c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
            return;
        }
        ILAAlbumAggregateRepo.LIZ.getClass();
        String str2 = aggregationInfo.LJI;
        C1776240wDL c1776240wDL2 = C1776240wDL.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[ILAAlbumAggregateRepo:prepareAlbum] key:");
        sb2.append(str2);
        c1776240wDL2.LJIIJ(StringBuilderCache.release(sb2));
        if (ILAAlbumAggregateRepo.LJII.containsKey(str2)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[ILAAlbumAggregateRepo:prepareAlbum] AlbumInfo ");
            sb3.append(str2);
            sb3.append(" is available, no need to prepare");
            c1776240wDL2.LJIIJ(StringBuilderCache.release(sb3));
            return;
        }
        Map<String, C2387109Gw> map = ILAAlbumAggregateRepo.LJIIIIZZ;
        if (map.containsKey(str2)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[ILAAlbumAggregateRepo:prepareAlbum] AlbumInfo ");
            sb4.append(str2);
            sb4.append(" is preparing, no need to prepare");
            c1776240wDL2.LJIIJ(StringBuilderCache.release(sb4));
            return;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iLocalMemoryHelperLocalMemoryHelper = iMemoriesServiceMemoriesService.localMemoryHelper()) != null && !iLocalMemoryHelperLocalMemoryHelper.isMemoriesEntranceOpen() && aggregationInfo.LJFF != AlbumType.AnnualMemories) {
            return;
        }
        map.put(str2, new C2387109Gw(aggregationInfo, new ArrayList()));
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(ILAAlbumAggregateRepo.LIZJ()), (CoroutineContext) ILAAlbumAggregateRepo.LJIIJ.getValue(), null, new ILAAlbumAggregateRepo$prepareAlbum$1(context, aggregationInfo, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    @Override // X.C0LCR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(final X.C676990QaE r6, final kotlin.jvm.functions.Function2<? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$observeAggregatingProgress$1
            if (r0 == 0) goto L27
            r4 = r8
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$observeAggregatingProgress$1 r4 = (com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$observeAggregatingProgress$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L27
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2d
            if (r0 == r2) goto L4b
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L27:
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$observeAggregatingProgress$1 r4 = new com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$observeAggregatingProgress$1
            r4.<init>(r5, r8)
            goto L12
        L2d:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo.LIZLLL
            java.lang.Object r1 = r0.getValue()
            kotlinx.coroutines.flow.SharedFlow r1 = (kotlinx.coroutines.flow.SharedFlow) r1
            X.098t r0 = new X.098t
            r0.<init>()
            r4.label = r2
            java.lang.Object r0 = r1.collect(r0, r4)
            if (r0 != r3) goto L4e
            return r3
        L4b:
            kotlin.ResultKt.throwOnFailure(r1)
        L4e:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl.LIZLLL(X.0QaE, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static C0LLO LJIIL(long j, long j2, List list) {
        boolean z;
        boolean z2;
        Object orNull;
        ArrayList arrayList = new ArrayList();
        long j3 = j + j2;
        for (long j4 = j; j4 < j3 && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, (int) j4)) != null; j4++) {
            arrayList.add(orNull);
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(arrayList.isEmpty()), Long.valueOf(j));
        Long lValueOf = Long.valueOf(j + arrayList.size());
        if (objLIZ == null) {
            objLIZ = lValueOf;
        }
        long jLongValue = ((Number) objLIZ).longValue();
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ILAAlbumAggregateApi:splitAlbumAssets] query size:");
        sb.append(arrayList.size());
        sb.append(" offset:");
        sb.append(jLongValue);
        sb.append(" hasMore:");
        if (jLongValue < list.size()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" allSize:");
        sb.append(list.size());
        StringBuilderCache.release(sb);
        c1776240wDL.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[ILAAlbumAggregateApi:splitAlbumAssets] query result: ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(131), 31, null));
        StringBuilderCache.release(sb2);
        c1776240wDL.LIZJ();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1388360m7j c1388360m7j = (C1388360m7j) it.next();
            c1388360m7j.getClass();
            ILAAlbumAggregateRepo iLAAlbumAggregateRepo = ILAAlbumAggregateRepo.LIZ;
            Asset asset = c1388360m7j.LIZ;
            iLAAlbumAggregateRepo.getClass();
            Boolean boolValueOf = Boolean.valueOf(ILAAlbumAggregateRepo.LIZ(asset));
            LIZIZ.getClass();
            Object objLIZ2 = C23659098s.LIZ(boolValueOf, LJIILJJIL(c1388360m7j));
            if (objLIZ2 != null) {
                arrayList2.add(objLIZ2);
            }
        }
        if (jLongValue < list.size()) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new C0LLO(arrayList2, jLongValue, list.size(), z2);
    }

    @Override // X.C0LCR
    public final Pair<Boolean, LocalData> LJI(Context context, C676990QaE aggregationInfo, Function1<? super LocalData, Unit> onKnown) {
        Integer numValueOf;
        C1388360m7j c1388360m7jLJIIJ;
        List<C1388360m7j> list;
        Integer numValueOf2;
        C1388360m7j c1388360m7jLJIIJ2;
        List<C1388360m7j> list2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
        Intrinsics.checkNotNullParameter(onKnown, "onKnown");
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ILAAlbumAggregateApi:queryAlbumCover] album key:");
        sb.append(aggregationInfo.LJI);
        c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
        ILAAlbumAggregateRepo.LIZ.getClass();
        Map<String, C2387109Gw> albumCache = ILAAlbumAggregateRepo.LJII;
        Intrinsics.checkNotNullExpressionValue(albumCache, "albumCache");
        LocalData localDataLJIILJJIL = null;
        if (albumCache.containsKey(aggregationInfo.LJI)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ILAAlbumAggregateApi:queryAlbumCover] from cache size:");
            C2387109Gw c2387109Gw = albumCache.get(aggregationInfo.LJI);
            if (c2387109Gw != null && (list2 = c2387109Gw.LIZIZ) != null) {
                numValueOf2 = Integer.valueOf(list2.size());
            } else {
                numValueOf2 = null;
            }
            sb2.append(numValueOf2);
            sb2.append(" album key:");
            sb2.append(aggregationInfo.LJI);
            c1776240wDL.LJIIJ(StringBuilderCache.release(sb2));
            Boolean bool = Boolean.TRUE;
            C2387109Gw c2387109Gw2 = albumCache.get(aggregationInfo.LJI);
            if (c2387109Gw2 != null && (c1388360m7jLJIIJ2 = LJIIJ(c2387109Gw2)) != null) {
                localDataLJIILJJIL = LJIILJJIL(c1388360m7jLJIIJ2);
            }
            return TuplesKt.to(bool, localDataLJIILJJIL);
        }
        Map<String, C2387109Gw> preparingAlbum = ILAAlbumAggregateRepo.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(preparingAlbum, "preparingAlbum");
        if (preparingAlbum.containsKey(aggregationInfo.LJI)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[ILAAlbumAggregateApi:queryAlbumCover] aggregating size:");
            C2387109Gw c2387109Gw3 = preparingAlbum.get(aggregationInfo.LJI);
            if (c2387109Gw3 != null && (list = c2387109Gw3.LIZIZ) != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb3.append(numValueOf);
            sb3.append(" album key:");
            sb3.append(aggregationInfo.LJI);
            c1776240wDL.LJIIJ(StringBuilderCache.release(sb3));
            C2387109Gw c2387109Gw4 = preparingAlbum.get(aggregationInfo.LJI);
            if (c2387109Gw4 != null && (c1388360m7jLJIIJ = LJIIJ(c2387109Gw4)) != null) {
                return TuplesKt.to(Boolean.TRUE, LJIILJJIL(c1388360m7jLJIIJ));
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILAAlbumAggregateApiImpl$queryAlbumCover$1(context, aggregationInfo, onKnown, null), 2, null);
            return TuplesKt.to(Boolean.FALSE, null);
        }
        Lazy lazy = ILAAlbumAggregateKeva.LIZ;
        if (ILAAlbumAggregateKeva.LIZJ(aggregationInfo.LJI)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[ILAAlbumAggregateApi:queryAlbumCover] query from db album key:");
            sb4.append(aggregationInfo.LJI);
            c1776240wDL.LJIIJ(StringBuilderCache.release(sb4));
            if (!ILAAlbumAggregateKeva.LIZLLL(aggregationInfo.LJI)) {
                return TuplesKt.to(Boolean.TRUE, null);
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILAAlbumAggregateApiImpl$queryAlbumCover$2(aggregationInfo, onKnown, null), 2, null);
            return TuplesKt.to(Boolean.FALSE, null);
        }
        LIZ(context, aggregationInfo);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILAAlbumAggregateApiImpl$queryAlbumCover$3(context, aggregationInfo, onKnown, null), 2, null);
        return TuplesKt.to(Boolean.FALSE, null);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlinx.coroutines.Job] */
    public static Object LJIIJJI(C676990QaE c676990QaE, SharedFlow sharedFlow, long j, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LIZIZ.getClass();
        GlobalScope globalScope = GlobalScope.INSTANCE;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(globalScope, (CoroutineContext) LIZLLL.getValue(), null, new ILAAlbumAggregateApiImpl$queryAlbumAssets$8$1(sharedFlow, c676990QaE, cancellableContinuationImpl, objectRef, j, null), 2, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0283  */
    @Override // X.C0LCR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(android.content.Context r19, X.C676990QaE r20, long r21, long r23, kotlin.coroutines.Continuation<? super X.C0LLO> r25) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl.LJFF(android.content.Context, X.0QaE, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
