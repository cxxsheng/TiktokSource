package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C1388360m7j;
import X.C1776240wDL;
import X.C23659098s;
import X.C676990QaE;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.Moment;
import com.bytedance.ilasdk.jni.MomentConfigVector;
import com.bytedance.ilasdk.jni.MomentVector;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$startAggregate$2$1$1;
import com.ss.android.ugc.aweme.memories.settings.MemoryAggregateSpiteRangeSize;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$startAggregate$2", f = "ILAAlbumAggregateRepo.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAAlbumAggregateRepo$startAggregate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C676990QaE $aggregationInfo;
    public final /* synthetic */ AssetVector $assets;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAAlbumAggregateRepo$startAggregate$2(C676990QaE c676990QaE, AssetVector assetVector, long j, Continuation<? super ILAAlbumAggregateRepo$startAggregate$2> continuation) {
        super(2, continuation);
        this.$aggregationInfo = c676990QaE;
        this.$assets = assetVector;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateRepo$startAggregate$2(this.$aggregationInfo, this.$assets, this.$startTime, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            ILASDKInitializer.LIZ.getClass();
            SharedFlow sharedFlowLIZ = ILASDKInitializer.LIZ();
            final C676990QaE c676990QaE = this.$aggregationInfo;
            final AssetVector assetVector = this.$assets;
            final long j = this.$startTime;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0QZg
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                    iLASDKImpl.getClass();
                    MomentConfigVector momentConfigVectorLIZ = C677000QaF.LIZ(c676990QaE);
                    int iIntValue = ((Number) MemoryAggregateSpiteRangeSize.LIZ.getValue()).intValue();
                    ILAAlbumAggregateRepo$startAggregate$2$1$1 iLAAlbumAggregateRepo$startAggregate$2$1$1 = new ILAAlbumAggregateRepo$startAggregate$2$1$1(c676990QaE);
                    final long j2 = j;
                    final C676990QaE c676990QaE2 = c676990QaE;
                    iLASDKImpl.LJ(assetVector, momentConfigVectorLIZ, iLAAlbumAggregateRepo$startAggregate$2$1$1, new AbstractC1867850yb6(j2, c676990QaE2) { // from class: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$startAggregate$2$1$2
                        public volatile long LIZ;
                        public volatile int LIZIZ;
                        public volatile int LIZJ;
                        public volatile boolean LIZLLL;
                        public final ConcurrentHashMap<String, Boolean> LJ = new ConcurrentHashMap<>();
                        public final /* synthetic */ long LJFF;
                        public final /* synthetic */ C676990QaE LJI;

                        {
                            this.LJFF = j2;
                            this.LJI = c676990QaE2;
                            this.LIZ = j2;
                        }

                        @Override // X.AbstractC1867850yb6
                        public final void LIZ(int i2, boolean z, MomentVector momentVector) {
                            boolean z2;
                            int size = 0;
                            if (i2 == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (momentVector != null) {
                                Iterator<Moment> it = momentVector.iterator();
                                while (it.hasNext()) {
                                    size += it.next().getAsset_ids_().size();
                                }
                            }
                            int i3 = size - this.LIZIZ;
                            long j3 = jCurrentTimeMillis - this.LIZ;
                            int i4 = this.LIZJ;
                            C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[ILAAlbumAggregateRepo:AggregateFinish] mob split count:");
                            sb.append(i3);
                            sb.append(" split time:");
                            sb.append(j3);
                            sb.append(" split index:");
                            sb.append(this.LIZJ);
                            sb.append(" key:");
                            sb.append(this.LJI.LJI);
                            c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
                            MemoriesPlayerMob.LJ(i4, this.LJI.LJI, j3, Integer.valueOf(i3));
                            if (!this.LIZLLL && i3 > 0) {
                                this.LIZLLL = true;
                                MemoriesPlayerMob.LJFF(i3, i4, j3, this.LJI.LJI);
                            }
                            MemoriesPlayerMob.LJIIZILJ(this.LJI, System.currentTimeMillis() - this.LJFF, z2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[ILAAlbumAggregateRepo:AggregateFinish] code:");
                            sb2.append(i2);
                            sb2.append(" moments size:");
                            sb2.append(size);
                            sb2.append(" isComplete:");
                            sb2.append(z);
                            sb2.append(" key:");
                            sb2.append(this.LJI.LJI);
                            c1776240wDL.LJIIJ(StringBuilderCache.release(sb2));
                            ILAAlbumAggregateRepo iLAAlbumAggregateRepo = ILAAlbumAggregateRepo.LIZ;
                            Collection collectionEmptyList = momentVector;
                            if (momentVector == null) {
                                collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            ArrayList arrayList = new ArrayList();
                            for (Moment moment : collectionEmptyList) {
                                StringVector asset_ids_ = moment.getAsset_ids_();
                                Intrinsics.checkNotNullExpressionValue(asset_ids_, "getAsset_ids_(...)");
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<String> it2 = asset_ids_.iterator();
                                while (it2.hasNext()) {
                                    String next = it2.next();
                                    Asset asset = (Asset) moment.getAsset_map_().get((Object) next);
                                    if (asset != null) {
                                        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.LJ;
                                        Boolean boolPutIfAbsent = concurrentHashMap.get(next);
                                        if (boolPutIfAbsent == null) {
                                            ILAAlbumAggregateRepo.LIZ.getClass();
                                            Boolean boolValueOf = Boolean.valueOf(ILAAlbumAggregateRepo.LIZ(asset));
                                            boolPutIfAbsent = concurrentHashMap.putIfAbsent(next, boolValueOf);
                                            if (boolPutIfAbsent == null) {
                                                boolPutIfAbsent = boolValueOf;
                                            }
                                        }
                                        Object objLIZ = C23659098s.LIZ(boolPutIfAbsent, new C1388360m7j(asset, (ScanResult) moment.getScan_map_().get((Object) next)));
                                        if (objLIZ != null) {
                                            arrayList2.add(objLIZ);
                                        }
                                    }
                                }
                                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
                            }
                            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(arrayList);
                            if (z) {
                                MemoriesPlayerMob.LIZLLL(this.LJI, jCurrentTimeMillis - this.LJFF, z2 ? size : -1L);
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$1(this.LJI, copyOnWriteArrayList, z2, i2, null), 2, null);
                                return;
                            }
                            if (!copyOnWriteArrayList.isEmpty()) {
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$2(this.LJI, copyOnWriteArrayList, null), 2, null);
                            }
                            this.LIZJ++;
                            this.LIZ = jCurrentTimeMillis;
                            this.LIZIZ = size;
                        }
                    }, iIntValue);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (sharedFlowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
