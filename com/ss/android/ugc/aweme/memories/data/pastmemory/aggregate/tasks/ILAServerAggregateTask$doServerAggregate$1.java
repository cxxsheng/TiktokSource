package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks;

import X.C535420KsT;
import Y.AObjectS303S0100000_12;
import Y.AObjectS464S0200000_37;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.PastMemoryDelegate;
import com.bytedance.ilasdk.jni.PastMemoryQueryDelegate;
import com.bytedance.ilasdk.jni.PastMemoryResultVector;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.ScanScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.album.repo.compat.DefaultDateTimeFilter;
import com.ss.android.ugc.aweme.album.utils.MediaItemUtilsKt;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$serverAggregate$2;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$serverAggregate$3;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$serverAggregate$mediaRepositoryFactory$1$3;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doServerAggregate$1", f = "ILAServerAggregateTask.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAServerAggregateTask$doServerAggregate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public int label;
    public final /* synthetic */ C535420KsT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAServerAggregateTask$doServerAggregate$1(C535420KsT c535420KsT, LifecycleOwner lifecycleOwner, Ref.ObjectRef<Job> objectRef, Continuation<? super ILAServerAggregateTask$doServerAggregate$1> continuation) {
        super(2, continuation);
        this.this$0 = c535420KsT;
        this.$lifecycleOwner = lifecycleOwner;
        this.$job = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAServerAggregateTask$doServerAggregate$1(this.this$0, this.$lifecycleOwner, this.$job, continuation);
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
            final C535420KsT c535420KsT = this.this$0;
            final LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            final Ref.ObjectRef<Job> objectRef = this.$job;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0ybT
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v12, types: [X.0ybC] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) throws Throwable {
                    C535420KsT c535420KsT2 = c535420KsT;
                    LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                    c535420KsT2.getClass();
                    C567880M8x c567880M8x = new C567880M8x(lifecycleOwner2);
                    c567880M8x.LJFF = new InterfaceC567600M7v<InterfaceC568000M9j>(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC567600M7v[]{new InterfaceC567600M7v<InterfaceC568000M9j>(PastMemoryThemeVideoConfig.LIZ().LJIJ(), PastMemoryThemeVideoConfig.LIZ().LJIIZILJ()) { // from class: X.0M9n
                        public final long LIZIZ;
                        public final long LIZJ;

                        @Override // X.InterfaceC567600M7v
                        public final boolean LIZ(InterfaceC568000M9j interfaceC568000M9j) {
                            InterfaceC568000M9j data = interfaceC568000M9j;
                            Intrinsics.checkNotNullParameter(data, "data");
                            if (data.getType() == MediaType.VIDEO) {
                                if (data.getDuration() < this.LIZIZ || data.getDuration() > this.LIZJ) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }

                        {
                            this.LIZIZ = j;
                            this.LIZJ = j;
                        }
                    }, C567470M7i.LIZIZ, DefaultDateTimeFilter.LIZJ.getValue()})) { // from class: X.0M7u
                        public final List<InterfaceC567600M7v<InterfaceC568000M9j>> LIZIZ;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            Intrinsics.checkNotNullParameter(realFilters, "realFilters");
                            this.LIZIZ = realFilters;
                        }

                        @Override // X.InterfaceC567600M7v
                        public final boolean LIZ(InterfaceC568000M9j data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            Iterator<T> it = this.LIZIZ.iterator();
                            while (it.hasNext()) {
                                InterfaceC567600M7v interfaceC567600M7v = (InterfaceC567600M7v) it.next();
                                boolean zLIZ = interfaceC567600M7v.LIZ(data);
                                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("should filter:");
                                sb.append(zLIZ);
                                sb.append(" cursorFilter:");
                                sb.append(interfaceC567600M7v.getClass().getCanonicalName());
                                C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
                                if (zLIZ) {
                                    return true;
                                }
                            }
                            return false;
                        }
                    };
                    List<? extends C0GRD> sourceTypesInFolder = CollectionsKt__CollectionsKt.listOf((Object[]) new BuiltInMaterialType[]{BuiltInMaterialType.IMAGE, BuiltInMaterialType.VIDEO});
                    Intrinsics.checkNotNullParameter(sourceTypesInFolder, "sourceTypesInFolder");
                    c567880M8x.LJIIJJI = sourceTypesInFolder;
                    c567880M8x.LJI = AFLambdaS310S0000000_13.get$arr$(358);
                    AFLambdaS353S0000000_1 maxCursorSizeProvider = AFLambdaS353S0000000_1.get$arr$(335);
                    Intrinsics.checkNotNullParameter(maxCursorSizeProvider, "maxCursorSizeProvider");
                    c567880M8x.LIZJ = maxCursorSizeProvider;
                    ILAServerAggregateTask$serverAggregate$mediaRepositoryFactory$1$3 cursorParserGetDateBlock = (ILAServerAggregateTask$serverAggregate$mediaRepositoryFactory$1$3) new Function2<Long, Long, Long>() { // from class: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$serverAggregate$mediaRepositoryFactory$1$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Long invoke(Long l, Long l2) {
                            return Long.valueOf(Math.min(l.longValue(), l2.longValue()));
                        }
                    };
                    Intrinsics.checkNotNullParameter(cursorParserGetDateBlock, "cursorParserGetDateBlock");
                    c567880M8x.LJ = cursorParserGetDateBlock;
                    C567890M8y c567890M8yLIZ = c567880M8x.LIZ();
                    BuiltInMaterialType sourceType = BuiltInMaterialType.ALL;
                    Intrinsics.checkNotNullParameter(sourceType, "sourceType");
                    InterfaceC567640M7z<InterfaceC568000M9j> interfaceC567640M7zLIZJ = c567890M8yLIZ.LIZ.LIZJ(sourceType);
                    ArrayList arrayList = new ArrayList();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i2 = 50;
                    while (interfaceC567640M7zLIZJ.hasNext()) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        int size = arrayList.size();
                        List<InterfaceC568000M9j> listBlockingGet = interfaceC567640M7zLIZJ.next(i2).blockingGet();
                        Intrinsics.checkNotNullExpressionValue(listBlockingGet, "blockingGet(...)");
                        for (InterfaceC568000M9j interfaceC568000M9j : listBlockingGet) {
                            Intrinsics.checkNotNull(interfaceC568000M9j, "null cannot be cast to non-null type com.bytedance.creativex.mediaimport.repository.api.IMediaItem");
                            arrayList.add(MediaItemUtilsKt.LIZLLL((IMediaItem) interfaceC568000M9j));
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("query media store increase size:");
                        sb.append(arrayList.size() - size);
                        sb.append(" cost:");
                        sb.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
                        C1387700m6f.LJII("ILAServerAggregateTask", StringBuilderCache.release(sb));
                        i2 *= 2;
                    }
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("query media store cost:");
                    sb2.append(jCurrentTimeMillis4 - jCurrentTimeMillis);
                    sb2.append(", size:");
                    sb2.append(arrayList.size());
                    C1387700m6f.LJII("ILAServerAggregateTask", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("key_upload_asset_v2");
                    sb3.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
                    Set<String> stringSet = C535270KsE.LIZIZ.getStringSet(StringBuilderCache.release(sb3), new LinkedHashSet());
                    Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
                    Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(stringSet);
                    final AObjectS303S0100000_12 aObjectS303S0100000_12 = new AObjectS303S0100000_12(mutableSet, 11);
                    AObjectS464S0200000_37 aObjectS464S0200000_37 = new AObjectS464S0200000_37(c535420KsT2, mutableSet, 1);
                    int iLJIILL = PastMemoryThemeVideoConfig.LIZ().LJIILL();
                    C1776050wD2.LIZ.getClass();
                    AssetVector assets = ILASDKExt.LIZIZ(arrayList, null);
                    C1867690yaq c1867690yaq = new C1867690yaq(ScanScene.ScanScenePastMemory);
                    C676560QYx c676560QYx = new C676560QYx();
                    Intrinsics.checkNotNullParameter(assets, "assets");
                    ?? r1 = new PastMemoryQueryDelegate() { // from class: X.0ybC
                        @Override // com.bytedance.ilasdk.jni.PastMemoryQueryDelegate
                        public final boolean QueryUpload(String str) {
                            Function1<String, Boolean> function1 = aObjectS303S0100000_12;
                            Intrinsics.checkNotNull(str);
                            return function1.invoke(str).booleanValue();
                        }
                    };
                    PastMemoryDelegate pastMemoryDelegate = new PastMemoryDelegate(iLJIILL, r1, c676560QYx, aObjectS464S0200000_37) { // from class: X.0ybB
                        public final /* synthetic */ C1867910ybC LIZ;
                        public final /* synthetic */ AbstractC1867680yap LIZIZ;
                        public final /* synthetic */ Function2<Integer, PastMemoryResultVector, Unit> LIZJ;

                        @Override // com.bytedance.ilasdk.jni.PastMemoryDelegate
                        public final void MemoryFinish(int i3, PastMemoryResultVector pastMemoryResultVector) {
                            this.LIZJ.invoke(Integer.valueOf(i3), pastMemoryResultVector);
                            C1867780yaz c1867780yaz = C1867780yaz.LIZ;
                            Object[] objArr = {this.LIZ, this.LIZIZ, this};
                            c1867780yaz.getClass();
                            C1867780yaz.LIZIZ(objArr);
                        }

                        {
                            this.LIZ = r1;
                            this.LIZIZ = c676560QYx;
                            this.LIZJ = aObjectS464S0200000_37;
                        }

                        @Override // com.bytedance.ilasdk.jni.PastMemoryDelegate
                        public final void MemoryProcess(int i3, int i4, int i5, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
                            this.LIZIZ.LIZ(i3, i4, i5, asset, scanResult, z, z2);
                        }
                    };
                    C1867780yaz.LIZ.getClass();
                    C1867780yaz.LIZ(r1, c676560QYx, pastMemoryDelegate);
                    Scan scan = ILASDKImpl.LJIIIIZZ;
                    if (scan != null) {
                        String strPastMemoryRecognize = scan.PastMemoryRecognize(assets, c1867690yaq, pastMemoryDelegate);
                        Intrinsics.checkNotNullExpressionValue(strPastMemoryRecognize, "checkNotNull(scan).PastM…scanTaskParams, delegate)");
                        C1388370m7k c1388370m7k = new C1388370m7k(true);
                        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycleOwner2.getLifecycle()), Dispatchers.getMain(), null, new ILAServerAggregateTask$serverAggregate$2(c1388370m7k, strPastMemoryRecognize, null), 2, null);
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = (T) BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILAServerAggregateTask$serverAggregate$3(strPastMemoryRecognize, objectRef2, c1388370m7k, null), 2, null);
                        Job job = objectRef.element;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        return Unit.INSTANCE;
                    }
                    "Required value was null.".toString();
                    throw new IllegalStateException("Required value was null.");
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
