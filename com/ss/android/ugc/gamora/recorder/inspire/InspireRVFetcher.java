package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0MDL;
import X.C0TRM;
import X.C424380Gdl;
import X.InterfaceC420390GTq;
import X.InterfaceC424300Gdd;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspirePreloadDetailMaterial;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialSource;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireVimoTemplateUsePreset;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.IRVFetcher;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.android.HandlerDispatcher;

/* loaded from: classes2.dex */
public final class InspireRVFetcher implements IRVFetcher<InspireCategory, InspirePanel> {
    public final InterfaceC420390GTq LIZ;
    public final InterfaceC424300Gdd LIZIZ;
    public final AtomicReference<Pair<Boolean, Long>> LIZJ;
    public final ConcurrentHashMap<Integer, Pair<Boolean, Integer>> LIZLLL;
    public final ConcurrentHashMap<Integer, List<MaterialDetail>> LJ;
    public final AtomicReference<Pair<String, String>> LJFF;
    public final AtomicReference<Integer> LJI;
    public final Lazy LJII;
    public CoroutineScope LJIIIIZZ;

    public final CoroutineScope LIZIZ() {
        CoroutineScope coroutineScope = this.LJIIIIZZ;
        if (coroutineScope == null) {
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
            this.LJIIIIZZ = CoroutineScope;
            return CoroutineScope;
        }
        return coroutineScope;
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    public final void preloadFirst(ICategory iCategory) {
        InspireCategory category = (InspireCategory) iCategory;
        Intrinsics.checkNotNullParameter(category, "category");
        BuildersKt__Builders_commonKt.launch$default(LIZIZ(), null, null, new C2434131(category, this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final boolean hasMore(InspireCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ != null && category.getId() == c424380GdlLIZ.LIZJ()) {
            Pair<Boolean, Long> pair = this.LIZJ.get();
            if (pair == null) {
                return true;
            }
            return pair.getFirst().booleanValue();
        }
        Pair<Boolean, Integer> pair2 = this.LIZLLL.get(Integer.valueOf(category.getId()));
        if (pair2 == null || pair2.getFirst().booleanValue()) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$preloadFirst$1", f = "InspireRVFetcher.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL, 61}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$preloadFirst$1, reason: invalid class name and case insensitive filesystem */
    public final class C2434131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InspireCategory $category;
        public int label;
        public final /* synthetic */ InspireRVFetcher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2434131(InspireCategory inspireCategory, InspireRVFetcher inspireRVFetcher, Continuation<? super C2434131> continuation) {
            super(2, continuation);
            this.$category = inspireCategory;
            this.this$0 = inspireRVFetcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2434131(this.$category, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InspireListResponse inspireListResponse;
            Object objLJFF = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objLJFF);
                        inspireListResponse = (InspireListResponse) objLJFF;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(objLJFF);
                    inspireListResponse = (InspireListResponse) objLJFF;
                }
            } else {
                ResultKt.throwOnFailure(objLJFF);
                C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
                if (c424380GdlLIZ != null && this.$category.getId() == c424380GdlLIZ.LIZJ()) {
                    InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
                    InspireCategory inspireCategory = this.$category;
                    String creationId = this.this$0.LIZ.getCreationId();
                    this.label = 1;
                    objLJFF = companion.LJ(inspireCategory, creationId, 0L, true, this);
                    if (objLJFF == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inspireListResponse = (InspireListResponse) objLJFF;
                } else {
                    InspireRequestApi.Companion companion2 = InspireRequestApi.LIZ;
                    String strX61 = this.this$0.LIZ.X61();
                    InspireCategory inspireCategory2 = this.$category;
                    String creationId2 = this.this$0.LIZ.getCreationId();
                    this.label = 2;
                    objLJFF = companion2.LJFF(strX61, inspireCategory2, creationId2, 0, true, null, this);
                    if (objLJFF == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inspireListResponse = (InspireListResponse) objLJFF;
                }
            }
            if (inspireListResponse != null && inspireListResponse.getStatusCode() == 0) {
                C424380Gdl c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ();
                if (c424380GdlLIZ2 != null && this.$category.getId() == c424380GdlLIZ2.LIZJ()) {
                    this.this$0.LIZJ.set(TuplesKt.to(Boxing.boxBoolean(inspireListResponse.getHasMore()), Boxing.boxLong(inspireListResponse.getLongCursor())));
                } else {
                    this.this$0.LIZLLL.put(Boxing.boxInt(this.$category.getId()), TuplesKt.to(Boxing.boxBoolean(inspireListResponse.getHasMore()), Boxing.boxInt(inspireListResponse.getCursor())));
                }
                List<MaterialDetail> material = inspireListResponse.getMaterial();
                if (material != null) {
                    InspireRVFetcher inspireRVFetcher = this.this$0;
                    inspireRVFetcher.LJ.put(Boxing.boxInt(this.$category.getId()), material);
                    inspireRVFetcher.LJI(material);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public static Pair LIZJ(InspireListResponse inspireListResponse) {
        boolean z;
        ?? EmptyList;
        ?? EmptyList2;
        boolean hasMore = false;
        if (inspireListResponse.getMaterial() != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        List listPlus = null;
        if (inspireListResponse.getSearchList() == null && inspireListResponse.getMaterial() == null) {
            return new Pair(null, Boolean.valueOf(inspireListResponse.getHasMore()));
        }
        List<MaterialDetail> searchList = inspireListResponse.getSearchList();
        if (searchList != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(searchList, 10));
            for (MaterialDetail materialDetail : searchList) {
                materialDetail.setSource(InspirationMaterialSource.SEARCH.getType());
                EmptyList.add(materialDetail);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<MaterialDetail> material = inspireListResponse.getMaterial();
        if (material != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(material, 10));
            for (MaterialDetail materialDetail2 : material) {
                materialDetail2.setSource(InspirationMaterialSource.RECOMMEND.getType());
                EmptyList2.add(materialDetail2);
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean zLJIJI = C0TRM.LJIJI();
        if (zLJIJI) {
            listPlus = CollectionsKt___CollectionsKt.plus((Collection) EmptyList, (Iterable) EmptyList2);
        } else if (!zLJIJI) {
            if (!EmptyList.isEmpty()) {
                listPlus = EmptyList;
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (C0TRM.LJIJI()) {
            hasMore = inspireListResponse.getHasMore();
        } else if (inspireListResponse.getHasMore() && !z) {
            hasMore = true;
        }
        return new Pair(listPlus, Boolean.valueOf(hasMore));
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadMore$1", f = "InspireRVFetcher.kt", i = {7}, l = {165, 168, 174, 192, 194, 198, CameraPositionSearchWaitTime.DEFAULT, 208, 212, 214}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
    /* renamed from: com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IFetcherCallback<InspirePanel> $callback;
        public final /* synthetic */ InspireCategory $category;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ InspireRVFetcher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(InspireCategory inspireCategory, InspireRVFetcher inspireRVFetcher, IFetcherCallback<? super InspirePanel> iFetcherCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$category = inspireCategory;
            this.this$0 = inspireRVFetcher;
            this.$callback = iFetcherCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$category, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadMore$1$1", f = "InspireRVFetcher.kt", i = {1}, l = {175, 182, 186, 188}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
        /* renamed from: com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadMore$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ IFetcherCallback<InspirePanel> $callback;
            public final /* synthetic */ InspireCategory $category;
            public Object L$0;
            public Object L$1;
            public int label;
            public final /* synthetic */ InspireRVFetcher this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C03981(InspireRVFetcher inspireRVFetcher, InspireCategory inspireCategory, IFetcherCallback<? super InspirePanel> iFetcherCallback, Continuation<? super C03981> continuation) {
                super(2, continuation);
                this.this$0 = inspireRVFetcher;
                this.$category = inspireCategory;
                this.$callback = iFetcherCallback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03981(this.this$0, this.$category, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String first;
                String second;
                int iIntValue;
                Continuation continuation;
                Integer numBoxInt;
                String statusMsg;
                Object first2;
                Object searchId;
                List<MaterialDetail> list;
                InspireRVFetcher inspireRVFetcher;
                Object objLJIIIIZZ = obj;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int size = 0;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3 && i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(objLJIIIIZZ);
                            return Unit.INSTANCE;
                        }
                        list = (List) this.L$1;
                        inspireRVFetcher = (InspireRVFetcher) this.L$0;
                        ResultKt.throwOnFailure(objLJIIIIZZ);
                        inspireRVFetcher.LJI(list);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(objLJIIIIZZ);
                    continuation = null;
                } else {
                    ResultKt.throwOnFailure(objLJIIIIZZ);
                    InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
                    Pair<String, String> pair = this.this$0.LJFF.get();
                    if (pair != null) {
                        first = pair.getFirst();
                    } else {
                        first = null;
                    }
                    Pair<String, String> pair2 = this.this$0.LJFF.get();
                    if (pair2 != null) {
                        second = pair2.getSecond();
                    } else {
                        second = null;
                    }
                    Integer num = this.this$0.LJI.get();
                    String strX61 = this.this$0.LIZ.X61();
                    InspireCategory inspireCategory = this.$category;
                    String creationId = this.this$0.LIZ.getCreationId();
                    Pair<Boolean, Integer> pair3 = this.this$0.LIZLLL.get(Boxing.boxInt(this.$category.getId()));
                    if (pair3 != null) {
                        iIntValue = pair3.getSecond().intValue();
                    } else {
                        iIntValue = 0;
                    }
                    this.label = 1;
                    continuation = null;
                    objLJIIIIZZ = companion.LJIIIIZZ(first, second, num, strX61, inspireCategory, creationId, iIntValue, null, this);
                    if (objLJIIIIZZ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                InspireListResponse inspireListResponse = (InspireListResponse) objLJIIIIZZ;
                if (inspireListResponse != null && inspireListResponse.getStatusCode() == 0) {
                    this.this$0.getClass();
                    Pair pairLIZJ = InspireRVFetcher.LIZJ(inspireListResponse);
                    this.this$0.LIZLLL.put(Boxing.boxInt(this.$category.getId()), TuplesKt.to(pairLIZJ.getSecond(), Boxing.boxInt(inspireListResponse.getCursor())));
                    AtomicReference<Pair<String, String>> atomicReference = this.this$0.LJFF;
                    Pair<String, String> pair4 = atomicReference.get();
                    if (pair4 != null) {
                        first2 = pair4.getFirst();
                    } else {
                        first2 = continuation;
                    }
                    List<MaterialDetail> material = inspireListResponse.getMaterial();
                    if (material != null && !material.isEmpty()) {
                        searchId = continuation;
                    } else {
                        searchId = inspireListResponse.getSearchId();
                    }
                    atomicReference.set(new Pair<>(first2, searchId));
                    AtomicReference<Integer> atomicReference2 = this.this$0.LJI;
                    int iIntValue2 = atomicReference2.get().intValue();
                    List<MaterialDetail> material2 = inspireListResponse.getMaterial();
                    if (material2 != null) {
                        size = material2.size();
                    }
                    atomicReference2.set(Boxing.boxInt(iIntValue2 + size));
                    list = (List) pairLIZJ.getFirst();
                    if (list != null) {
                        inspireRVFetcher = this.this$0;
                        IFetcherCallback<InspirePanel> iFetcherCallback = this.$callback;
                        HandlerDispatcher handlerDispatcher = C0MDL.LIZ;
                        InspireRVFetcher$loadMore$1$1$1$1 inspireRVFetcher$loadMore$1$1$1$1 = new InspireRVFetcher$loadMore$1$1$1$1(iFetcherCallback, list, pairLIZJ, continuation);
                        this.L$0 = inspireRVFetcher;
                        this.L$1 = list;
                        this.label = 2;
                        if (BuildersKt.withContext(handlerDispatcher, inspireRVFetcher$loadMore$1$1$1$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        inspireRVFetcher.LJI(list);
                    } else {
                        IFetcherCallback<InspirePanel> iFetcherCallback2 = this.$callback;
                        Integer numBoxInt2 = Boxing.boxInt(-2);
                        this.L$0 = continuation;
                        this.L$1 = continuation;
                        this.label = 3;
                        if (AnonymousClass1.invokeSuspend$handleFailure(iFetcherCallback2, numBoxInt2, "material null", this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    IFetcherCallback<InspirePanel> iFetcherCallback3 = this.$callback;
                    if (inspireListResponse != null) {
                        numBoxInt = Boxing.boxInt(inspireListResponse.getStatusCode());
                        statusMsg = inspireListResponse.getStatusMsg();
                    } else {
                        numBoxInt = continuation;
                        statusMsg = continuation;
                    }
                    this.label = 4;
                    if (AnonymousClass1.invokeSuspend$handleFailure(iFetcherCallback3, numBoxInt, statusMsg, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x0232  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x01b2  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x01bb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 662
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public static final Object invokeSuspend$handleFailure(IFetcherCallback<? super InspirePanel> iFetcherCallback, Integer num, String str, Continuation<? super Unit> continuation) {
            Object objWithContext = BuildersKt.withContext(C0MDL.LIZ, new InspireRVFetcher$loadMore$1$handleFailure$2(iFetcherCallback, num, str, null), continuation);
            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objWithContext;
            }
            return Unit.INSTANCE;
        }
    }

    public final void LJI(List<MaterialDetail> list) {
        String str;
        Long lValueOf;
        Long lValueOf2;
        TemplateResponseItem template;
        Long lValueOf3;
        if (!((Boolean) RecordInspirePreloadDetailMaterial.LIZ.getValue()).booleanValue() || list.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        for (MaterialDetail materialDetail : list) {
            int type = materialDetail.getType();
            if (type != InspirationMaterialType.Effect.getType() && type != InspirationMaterialType.AigcEffect.getType()) {
                if (type == InspirationMaterialType.ImageTemplate.getType()) {
                    TemplateResponseItem template2 = materialDetail.getTemplate();
                    if (template2 != null && (lValueOf = Long.valueOf(template2.getId())) != null && 0 != lValueOf.longValue()) {
                        linkedHashSet3.add(lValueOf.toString());
                    }
                } else if (type == InspirationMaterialType.VideoTemplatePixel.getType()) {
                    TemplateResponseItem template3 = materialDetail.getTemplate();
                    if (template3 != null && (lValueOf2 = Long.valueOf(template3.getId())) != null && 0 != lValueOf2.longValue()) {
                        linkedHashSet2.add(lValueOf2.toString());
                    }
                } else if (type == InspirationMaterialType.VideoTemplateVimo.getType() || type == InspirationMaterialType.VideoTemplateXingTu.getType() || type == InspirationMaterialType.UlikeVimoTemplate.getType()) {
                    if (RecordInspireVimoTemplateUsePreset.INSTANCE.isEnable() && (template = materialDetail.getTemplate()) != null && (lValueOf3 = Long.valueOf(template.getId())) != null && 0 != lValueOf3.longValue()) {
                        linkedHashSet2.add(lValueOf3.toString());
                    }
                }
            } else {
                NewFaceStickerBean effect = materialDetail.getEffect();
                if (effect != null && (str = effect.id) != null && !StringsKt__StringsKt.isBlank(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            this.LIZ.LLIIIJ(CollectionsKt___CollectionsKt.toList(linkedHashSet), AFLambdaS305S0000000_9.get$arr$(300), AFLambdaS305S0000000_9.get$arr$(301));
        }
        if (!linkedHashSet2.isEmpty()) {
            this.LIZ.preloadTemplateStruct(CollectionsKt___CollectionsKt.toList(linkedHashSet2), false);
        }
        if (!linkedHashSet3.isEmpty()) {
            this.LIZ.preloadTemplateStruct(CollectionsKt___CollectionsKt.toList(linkedHashSet3), true);
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final void loadMore(InspireCategory category, IFetcherCallback<? super InspirePanel> callback) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(LIZIZ(), null, null, new AnonymousClass1(category, this, callback, null), 3, null);
    }

    public InspireRVFetcher(InterfaceC420390GTq inspireLogicApi, InterfaceC424300Gdd interfaceC424300Gdd) {
        Intrinsics.checkNotNullParameter(inspireLogicApi, "inspireLogicApi");
        this.LIZ = inspireLogicApi;
        this.LIZIZ = interfaceC424300Gdd;
        this.LIZJ = new AtomicReference<>();
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new AtomicReference<>();
        this.LJI = new AtomicReference<>(0);
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(407));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.inspire.model.InspireCategory r12, com.ss.android.ugc.aweme.rv.IFetcherCallback<? super com.ss.android.ugc.aweme.inspire.model.InspirePanel> r13, boolean r14, java.lang.String r15, java.lang.String r16) {
        /*
            r11 = this;
            java.lang.String r0 = "category"
            r5 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "callback"
            r9 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r6 = r11
            if (r14 != 0) goto L76
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.List<com.ss.android.ugc.aweme.inspire.model.MaterialDetail>> r1 = r6.LJ
            int r0 = r5.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r1.get(r0)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L76
            boolean r0 = r4.isEmpty()
            r3 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L76
            X.0Gdl r0 = com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings.LIZ()
            if (r0 == 0) goto L5b
            int r1 = r5.getId()
            int r0 = r0.LIZJ()
            if (r1 != r0) goto L5b
            java.util.concurrent.atomic.AtomicReference<kotlin.Pair<java.lang.Boolean, java.lang.Long>> r0 = r6.LIZJ
            java.lang.Object r0 = r0.get()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L74
            java.lang.Object r0 = r0.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L4a:
            if (r0 == 0) goto L74
            boolean r2 = r0.booleanValue()
        L50:
            com.ss.android.ugc.aweme.rv.LoadType r1 = com.ss.android.ugc.aweme.rv.LoadType.FIRST
            com.ss.android.ugc.aweme.inspire.model.InspirePanel r0 = new com.ss.android.ugc.aweme.inspire.model.InspirePanel
            r0.<init>(r4, r2, r3)
            r9.onFetchSuccess(r1, r0)
            return
        L5b:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, kotlin.Pair<java.lang.Boolean, java.lang.Integer>> r1 = r6.LIZLLL
            int r0 = r5.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.get(r0)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L74
            java.lang.Object r0 = r0.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L4a
        L74:
            r2 = 1
            goto L50
        L76:
            kotlinx.coroutines.CoroutineScope r1 = r6.LIZIZ()
            r10 = 0
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadFirst$2 r4 = new com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadFirst$2
            r7 = r15
            r8 = r16
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r5 = 3
            r2 = r10
            r3 = r10
            r4 = r4
            r6 = r10
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher.LIZ(com.ss.android.ugc.aweme.inspire.model.InspireCategory, com.ss.android.ugc.aweme.rv.IFetcherCallback, boolean, java.lang.String, java.lang.String):void");
    }
}
