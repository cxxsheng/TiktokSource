package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.AbstractC1387470m6I;
import X.C01YC;
import X.C1101130eeS;
import X.C1387520m6N;
import X.C1387700m6f;
import X.C2317371Fga;
import X.C677010QaG;
import X.C677030QaI;
import X.C761090Tma;
import X.C765500Tth;
import Y.AFunctionS458S0100000_25;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.data.pastmemory.MemoryOfferManagerDecorator;
import com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoriesRequest;
import com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager;
import com.ss.android.ugc.aweme.memories.data.pastmemory.RangeDataOfferManager;
import com.ss.android.ugc.aweme.memories.publish.SourcePreLoader;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.AggregateStrategy;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class MemoriesDataServiceImpl implements IMemoriesDataService {
    public C1101130eeS LIZIZ;
    public SourcePreLoader LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(313));
    public final ConcurrentHashMap<String, Unit> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, CKGenericTemplateModel> LJ = new ConcurrentHashMap<>();

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final boolean hasMore() {
        AbstractC1387470m6I abstractC1387470m6I;
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS != null && (abstractC1387470m6I = c1101130eeS.LIZIZ) != null) {
            return abstractC1387470m6I.LIZIZ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void preloadGenericTemplate() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2432361(null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$preloadGenericTemplate$1", f = "MemoriesDataServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$preloadGenericTemplate$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2432361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2432361(Continuation<? super C2432361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoriesDataServiceImpl.this.new C2432361(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$preloadGenericTemplate$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03081 implements IEffectPlatformBaseListener<Object> {
            public final /* synthetic */ MemoriesDataServiceImpl LIZ;

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(Object obj, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            public C03081(MemoriesDataServiceImpl memoriesDataServiceImpl) {
                this.LIZ = memoriesDataServiceImpl;
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(Object response) {
                Intrinsics.checkNotNullParameter(response, "response");
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesDataServiceImpl$preloadGenericTemplate$1$1$onSuccess$1(this, response, null), 2, null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                if (r0 != 0) goto Lb0
                kotlin.ResultKt.throwOnFailure(r8)
                kotlin.Lazy r1 = com.ss.android.ugc.aweme.property.AnnualActivityTemplateConfig.LIZJ
                java.lang.Object r0 = r1.getValue()
                X.0FvG r0 = (X.C409750FvG) r0
                java.util.Map r0 = r0.LIZ()
                r5 = 0
                r6 = 1
                if (r0 == 0) goto L55
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L55
                r0 = 0
            L21:
                r4 = 0
                if (r0 != 0) goto L57
                java.lang.Object r0 = r1.getValue()
                X.0FvG r0 = (X.C409750FvG) r0
                java.util.Map r1 = r0.LIZ()
                if (r1 == 0) goto L87
                java.util.ArrayList r3 = new java.util.ArrayList
                int r0 = r1.size()
                r3.<init>(r0)
                java.util.Set r0 = r1.entrySet()
                java.util.Iterator r1 = r0.iterator()
            L41:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L7e
                java.lang.Object r0 = r1.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r0 = r0.getValue()
                r3.add(r0)
                goto L41
            L55:
                r0 = 1
                goto L21
            L57:
                java.util.Map<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.property.AnnualActivityTemplateConfig.LIZIZ
                java.util.ArrayList r3 = new java.util.ArrayList
                int r0 = r1.size()
                r3.<init>(r0)
                java.util.Set r0 = r1.entrySet()
                java.util.Iterator r1 = r0.iterator()
            L6a:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L7e
                java.lang.Object r0 = r1.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r0 = r0.getValue()
                r3.add(r0)
                goto L6a
            L7e:
                boolean r0 = r3.isEmpty()
                if (r0 != r6) goto L88
            L84:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L87:
                r3 = r4
            L88:
                com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
                r1 = 31744(0x7c00, float:4.4483E-41)
                java.lang.String r0 = "annual_enable_template_preload"
                boolean r0 = r2.getBooleanValue(r6, r0, r1, r5)
                if (r0 == 0) goto L84
                com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r4, r6, r4)
                com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService r2 = r0.pixelPlasticService()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$preloadGenericTemplate$1$1 r1 = new com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$preloadGenericTemplate$1$1
                com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl r0 = com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl.this
                r1.<init>(r0)
                r2.fetchPixelPlasticModel(r3, r5, r4, r1)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Lb0:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl.C2432361.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final Object getCacheTemplateStruct(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.LJ.get(str);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final MemoriesSource getPublishSource(boolean z) {
        MemoriesSource memoriesSource;
        SourcePreLoader sourcePreLoader = this.LIZJ;
        if (sourcePreLoader != null) {
            memoriesSource = sourcePreLoader.LIZJ;
        } else {
            memoriesSource = null;
        }
        if (z && sourcePreLoader != null) {
            sourcePreLoader.LIZ();
        }
        return memoriesSource;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void addMemoryTypes(List<? extends MemoryType> memoryTypes) {
        AbstractC1387470m6I abstractC1387470m6I;
        Intrinsics.checkNotNullParameter(memoryTypes, "memoryTypes");
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS != null && (abstractC1387470m6I = c1101130eeS.LIZIZ) != null) {
            abstractC1387470m6I.LIZ(memoryTypes);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final boolean isMemoryTypeAdded(MemoryType memoryType) {
        AbstractC1387470m6I abstractC1387470m6I;
        Intrinsics.checkNotNullParameter(memoryType, "memoryType");
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS != null && (abstractC1387470m6I = c1101130eeS.LIZIZ) != null) {
            return abstractC1387470m6I.LIZJ(memoryType);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void preloadRemoteVideo(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2432371(schema, this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void removeMemoryTypes(List<? extends MemoryType> memoryTypes) {
        AbstractC1387470m6I abstractC1387470m6I;
        Intrinsics.checkNotNullParameter(memoryTypes, "memoryTypes");
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS != null && (abstractC1387470m6I = c1101130eeS.LIZIZ) != null) {
            abstractC1387470m6I.LJ(memoryTypes);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final Long totalCountOf(MemoryType memoryType) {
        AbstractC1387470m6I abstractC1387470m6I;
        Intrinsics.checkNotNullParameter(memoryType, "memoryType");
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS != null && (abstractC1387470m6I = c1101130eeS.LIZIZ) != null) {
            return abstractC1387470m6I.LJI(memoryType);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final Observable<String> getAnnualActivitySchema(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Observable map = ((PastMemoriesRequest) this.LIZ.getValue()).getAnnualActivitySchema(scene).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).map(new AFunctionS458S0100000_25((AnonymousClass1) new Function1<C01YC, String>() { // from class: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl.getAnnualActivitySchema.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(C01YC c01yc) {
                C01YC it = c01yc;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.LIZ();
            }
        }, 9));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void clearScene(String scene) {
        CoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoriesDataService: clear scene: ");
        sb.append(scene);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS != null && (coroutineScope = c1101130eeS.LIZLLL) != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        SourcePreLoader sourcePreLoader = this.LIZJ;
        if (sourcePreLoader != null) {
            Job job = sourcePreLoader.LIZLLL;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            sourcePreLoader.LJ.clear();
            sourcePreLoader.LJFF.clear();
        }
        this.LIZJ = null;
        ((ArrayList) MemoriesDataCenter.LIZ).clear();
        ((ArrayList) MemoriesDataCenter.LIZIZ).clear();
        ((ArrayList) MemoriesDataCenter.LIZJ).clear();
        MemoriesDataCenter.LJI.clear();
        MemoriesDataCenter.LJII = new LaunchConfig();
        MemoriesDataCenter.LJFF = null;
        MemoriesDataCenter.LIZLLL = 5;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final Integer getAnnualMemoryType(String str) {
        boolean z;
        String queryParameter;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Integer memoryType;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            queryParameter = Uri.parse(str).getQueryParameter("config");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ser3.mem34", "gann9mem2ty", "java/lang/Throwable", ProfileManager.VERSION);
            C761090Tma.LIZJ.LJII(th);
        }
        if (queryParameter == null) {
            return null;
        }
        if (TextUtils.isEmpty(queryParameter)) {
            C761090Tma.LIZJ.LJ("[MemoriesDataService] parse schema uri=null");
            return null;
        }
        String strDecode = Uri.decode(queryParameter);
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        JSONObject jSONObjectOptJSONObject = new JSONObject(strDecode).optJSONObject("biz_data");
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        YuandanBizData yuanDanConfig = ((BizDataSchemaCompat) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, BizDataSchemaCompat.class)).getYuanDanConfig();
        if (yuanDanConfig != null && (memoryType = yuanDanConfig.getMemoryType()) != null) {
            return Integer.valueOf(memoryType.intValue() - 1);
        }
        return null;
    }

    public static AbstractC1387470m6I LIZJ(LaunchConfig launchConfig) {
        boolean z;
        AbstractC1387470m6I rangeDataOfferManager;
        String dateRanges;
        if (!PastMemoryThemeVideo.LIZ() && !launchConfig.isFromAnchor()) {
            z = false;
        } else {
            z = true;
        }
        if (!C1387520m6N.LJFF(launchConfig) && !C1387520m6N.LJ(launchConfig)) {
            if (!C1387520m6N.LIZIZ(launchConfig) && !C1387520m6N.LIZJ(launchConfig)) {
                AggregateStrategy aggregateStrategy = launchConfig.getAggregateStrategy();
                if (aggregateStrategy != null && (dateRanges = aggregateStrategy.getDateRanges()) != null && !StringsKt__StringsKt.isBlank(dateRanges)) {
                    rangeDataOfferManager = new RangeDataOfferManager(C765500Tth.LIZIZ(), C677010QaG.LIZ(launchConfig), launchConfig.isFromAnchor() ? 1 : 0);
                    if (z) {
                        return new MemoryOfferManagerDecorator(rangeDataOfferManager, launchConfig);
                    }
                } else {
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LaunchConfig scene=");
                    sb.append(launchConfig.getScene());
                    sb.append(" is Illegal");
                    String strRelease = StringBuilderCache.release(sb);
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(illegalArgumentException, strRelease);
                    launchConfig.setScene("flashback");
                    return LIZJ(launchConfig);
                }
            } else {
                rangeDataOfferManager = new PastMemoryDataOfferManager(C765500Tth.LIZIZ(), C677010QaG.LIZIZ(0, C677030QaI.LIZJ()), launchConfig.isFromAnchor() ? 1 : 0);
                if (z) {
                    return new MemoryOfferManagerDecorator(rangeDataOfferManager, launchConfig);
                }
            }
        } else {
            rangeDataOfferManager = new RangeDataOfferManager(C765500Tth.LIZIZ(), C677010QaG.LIZ(launchConfig), launchConfig.isFromAnchor() ? 1 : 0);
            if (z) {
                return new MemoryOfferManagerDecorator(rangeDataOfferManager, launchConfig);
            }
        }
        return rangeDataOfferManager;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$preloadRemoteVideo$1", f = "MemoriesDataServiceImpl.kt", i = {0}, l = {342}, m = "invokeSuspend", n = {"uniqueKey"}, s = {"L$1"})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$preloadRemoteVideo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2432371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $schema;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ MemoriesDataServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432371(String str, MemoriesDataServiceImpl memoriesDataServiceImpl, Continuation<? super C2432371> continuation) {
            super(2, continuation);
            this.$schema = str;
            this.this$0 = memoriesDataServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2432371(this.$schema, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x012d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 309
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl.C2432371.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void fetchMemories(int i, IMemoryLoadCallback iMemoryLoadCallback) {
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS == null) {
            C1387700m6f.LIZ("MemoriesDataService: currentStatus is null, has not been initialized by launchconfig");
            if (iMemoryLoadCallback != null) {
                iMemoryLoadCallback.onError(new Throwable("dataservice status is null"));
                return;
            }
            return;
        }
        LIZ(c1101130eeS, i, true, iMemoryLoadCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void loadMoreMemories(int i, IMemoryLoadCallback iMemoryLoadCallback) {
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS == null) {
            C1387700m6f.LIZ("MemoriesDataService: currentStatus is null, has not been initialized by launchconfig");
            if (iMemoryLoadCallback != null) {
                iMemoryLoadCallback.onError(new Throwable("dataservice status is null"));
                return;
            }
            return;
        }
        LIZ(c1101130eeS, i, false, iMemoryLoadCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void fetchMemories(int i, WeakReference<IMemoryLoadCallback> weakReference) {
        IMemoryLoadCallback iMemoryLoadCallback;
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS == null) {
            C1387700m6f.LIZ("MemoriesDataService: currentStatus is null, has not been initialized by launchconfig");
            if (weakReference != null && (iMemoryLoadCallback = weakReference.get()) != null) {
                iMemoryLoadCallback.onError(new Throwable("dataservice status is null"));
                return;
            }
            return;
        }
        LIZIZ(c1101130eeS, i, true, weakReference);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void loadMoreMemories(int i, WeakReference<IMemoryLoadCallback> weakReference) {
        IMemoryLoadCallback iMemoryLoadCallback;
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS == null) {
            C1387700m6f.LIZ("MemoriesDataService: currentStatus is null, has not been initialized by launchconfig");
            if (weakReference != null && (iMemoryLoadCallback = weakReference.get()) != null) {
                iMemoryLoadCallback.onError(new Throwable("dataservice status is null"));
                return;
            }
            return;
        }
        LIZIZ(c1101130eeS, i, false, weakReference);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService
    public final void prepareScene(Activity activity, LaunchConfig config) {
        CoroutineScope coroutineScope;
        AbstractC1387470m6I abstractC1387470m6I;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoriesDataService: prepareScene config.scene =  ");
        sb.append(config.getScene());
        sb.append(' ');
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        String scene = config.getScene();
        if (scene != null) {
            scene.length();
        }
        if (this.LIZIZ != null) {
            this.LIZIZ = null;
        }
        AbstractC1387470m6I abstractC1387470m6ILIZJ = LIZJ(config);
        String scene2 = config.getScene();
        if (scene2 == null) {
            scene2 = "flashback";
        }
        this.LIZIZ = new C1101130eeS(scene2, abstractC1387470m6ILIZJ);
        C1101130eeS c1101130eeS = this.LIZIZ;
        if (c1101130eeS != null) {
            coroutineScope = c1101130eeS.LIZLLL;
        } else {
            coroutineScope = null;
        }
        SourcePreLoader sourcePreLoader = new SourcePreLoader(coroutineScope, config);
        this.LIZJ = sourcePreLoader;
        sourcePreLoader.LIZ();
        if (!config.getHasAweme()) {
            C1101130eeS c1101130eeS2 = this.LIZIZ;
            Intrinsics.checkNotNull(c1101130eeS2);
            c1101130eeS2.LIZIZ.LJ(CollectionsKt__CollectionsJVMKt.listOf(MemoryType.AWEME));
        }
        IMemoriesService iMemoriesServiceMemoriesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService();
        if (!iMemoriesServiceMemoriesService.localMemoryHelper().checkLocalMemoryPermission(activity)) {
            C1101130eeS c1101130eeS3 = this.LIZIZ;
            Intrinsics.checkNotNull(c1101130eeS3);
            c1101130eeS3.LIZIZ.LJ(CollectionsKt__CollectionsJVMKt.listOf(MemoryType.LOCAL));
        }
        C1101130eeS c1101130eeS4 = this.LIZIZ;
        if (c1101130eeS4 != null && (abstractC1387470m6I = c1101130eeS4.LIZIZ) != null && abstractC1387470m6I.LIZJ(MemoryType.LOCAL)) {
            iMemoriesServiceMemoriesService.themeVideoService().prepare(config);
        }
    }

    public static void LIZ(C1101130eeS c1101130eeS, int i, boolean z, IMemoryLoadCallback iMemoryLoadCallback) {
        if (c1101130eeS.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MemoriesDataService: scene ");
            sb.append(c1101130eeS.LIZ);
            sb.append(" is fetching memories, ignore redundant fetch");
            C1387700m6f.LIZ(StringBuilderCache.release(sb));
            return;
        }
        c1101130eeS.LIZJ = true;
        if (z) {
            c1101130eeS.LIZIZ.LJFF();
        }
        BuildersKt__Builders_commonKt.launch$default(c1101130eeS.LIZLLL, null, null, new MemoriesDataServiceImpl$fetchMemory$2(c1101130eeS, i, iMemoryLoadCallback, z, null), 3, null);
    }

    public static void LIZIZ(C1101130eeS c1101130eeS, int i, boolean z, WeakReference weakReference) {
        if (c1101130eeS.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MemoriesDataService: scene ");
            sb.append(c1101130eeS.LIZ);
            sb.append(" is fetching memories, ignore redundant fetch");
            C1387700m6f.LIZ(StringBuilderCache.release(sb));
            return;
        }
        c1101130eeS.LIZJ = true;
        if (z) {
            c1101130eeS.LIZIZ.LJFF();
        }
        BuildersKt__Builders_commonKt.launch$default(c1101130eeS.LIZLLL, null, null, new MemoriesDataServiceImpl$fetchMemory$1(c1101130eeS, i, weakReference, z, null), 3, null);
    }
}
