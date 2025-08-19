package com.ss.android.ugc.aweme.tools.infini.recommend;

import X.C1875430ynK;
import X.C1876340yon;
import X.C1879630yu6;
import X.C21074087h;
import X.C500380Jd3;
import X.C530420KkP;
import X.C676230QXq;
import X.C765500Tth;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.EnableClip12830Feature;
import com.ss.android.ugc.aweme.property.ExtractCloseFeatureOptV2InEditPageMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$job$1", f = "InfiniRecommendFrameComponent.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniRecommendFrameComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$job$1(InfiniRecommendFrameComponent infiniRecommendFrameComponent, Continuation<? super InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$job$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniRecommendFrameComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$job$1(this.this$0, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$job$1$1", f = "InfiniRecommendFrameComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.recommend.InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$job$1$1, reason: invalid class name */
    /* loaded from: classes32.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ InfiniRecommendFrameComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InfiniRecommendFrameComponent infiniRecommendFrameComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = infiniRecommendFrameComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.Object, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TarotV2 tarotV2;
            List<C1879630yu6> listEmptyList;
            Object objCreateFailure;
            List<ILAScanResult> listFilterNotNull;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                final InfiniRecommendFrameComponent infiniRecommendFrameComponent = this.this$0;
                infiniRecommendFrameComponent.getClass();
                ToolsLogUtil.i(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "buildStringFromMaterialFeatureBeanList doFeatureAnalysis");
                Tarot tarot = null;
                if (!EnableTarotV2.LIZ()) {
                    C676230QXq c676230QXq = Tarot.LJIIIIZZ;
                    String creationId = infiniRecommendFrameComponent.getCreationData().getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    Tarot tarotLIZ = c676230QXq.LIZ(C765500Tth.LIZIZ(), creationId);
                    tarotV2 = null;
                    tarot = tarotLIZ;
                } else {
                    String creationId2 = infiniRecommendFrameComponent.getCreationData().getEditContextModel().getCreationId();
                    if (creationId2 == null) {
                        creationId2 = C500380Jd3.LIZ();
                    }
                    Intrinsics.checkNotNullParameter(creationId2, "creationId");
                    HashMap<String, TarotV2> map = TarotV2.LJIIJ;
                    if (map.containsKey(creationId2) && map.get(creationId2) != null) {
                        tarotV2 = map.get(creationId2);
                    } else {
                        tarotV2 = null;
                    }
                }
                final boolean z = false;
                if (tarot != null) {
                    listEmptyList = Tarot.LJIIJ(tarot, 32);
                } else if (tarotV2 != null) {
                    listEmptyList = tarotV2.LJIIIIZZ(TarotProcessorScene.VideoExtractFeatureProcessorScene, TarotProcessorScene.ImageExtractFeatureProcessorScene);
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                final ArrayList arrayList = new ArrayList();
                Iterator<C1879630yu6> it = listEmptyList.iterator();
                while (it.hasNext()) {
                    MaterialFeatureBean materialFeatureBeanLIZIZ = it.next().LIZIZ();
                    if (materialFeatureBeanLIZIZ != null) {
                        arrayList.add(materialFeatureBeanLIZIZ);
                    }
                }
                if (listEmptyList.size() == arrayList.size()) {
                    z = true;
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                if (arrayList.isEmpty()) {
                    objectRef.element = "";
                } else {
                    try {
                        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            MaterialFeatureBean materialFeatureBean = (MaterialFeatureBean) it2.next();
                            C1876340yon c1876340yon = new C1876340yon(materialFeatureBean.getAsset());
                            FeatureInfo featureInfo = materialFeatureBean.getVeFeatureInfoWrapper().getFeatureInfo();
                            if (featureInfo != null) {
                                if (materialFeatureBean.getVeFeatureInfoWrapper().getNeedExtract()) {
                                    c1876340yon.LIZ(featureInfo);
                                }
                                if (materialFeatureBean.getVeFeatureInfoWrapper().getNeedC3Extract()) {
                                    c1876340yon.LIZJ(featureInfo);
                                }
                            }
                            List<ILAScanResult> scanResultList = materialFeatureBean.getIlaFeatureInfoWrapper().getScanResultList();
                            if (scanResultList != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(scanResultList)) != null) {
                                if (materialFeatureBean.getIlaFeatureInfoWrapper().getNeedILAClip128()) {
                                    c1876340yon.LIZLLL(listFilterNotNull);
                                }
                                if (materialFeatureBean.getIlaFeatureInfoWrapper().getNeedILAC3300()) {
                                    c1876340yon.LIZIZ(listFilterNotNull);
                                }
                                if (EnableClip12830Feature.LIZ()) {
                                    c1876340yon.LJ(listFilterNotNull);
                                }
                            }
                            c1876340yon.LJFF();
                            arrayList2.add(c1876340yon.LIZIZ);
                        }
                        ?? json = instance.toJson(arrayList2);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        objectRef.element = json;
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.rec2.inf113", "dofeaana", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    final Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("buildStringFromMaterialFeatureBeanList failed. ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ToolsLogUtil.e(featureAnalysis, StringBuilderCache.release(sb));
                        objectRef.element = "";
                        CreativeMonitorExperiment.LJII("local_feature_ila_result_null", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.recommend.InfiniRecommendFrameComponent$doFeatureAnalysis$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                String message;
                                EventMapBuilder creativeMobEvent = eventMapBuilder;
                                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                creativeMobEvent.appendParam("thread", ThreadMethodProxy.currentThread().getName());
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                                sb2.append(", ");
                                Throwable cause = thM1869exceptionOrNullimpl.getCause();
                                if (cause != null) {
                                    message = cause.getMessage();
                                } else {
                                    message = null;
                                }
                                sb2.append(message);
                                creativeMobEvent.appendParam("err_msg", StringBuilderCache.release(sb2));
                                creativeMobEvent.appendParam("stack", thM1869exceptionOrNullimpl.getStackTrace().toString());
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                C21074087h c21074087h = C21074087h.LIZ;
                String str = (String) objectRef.element;
                c21074087h.getClass();
                C1875430ynK c1875430ynK = new C1875430ynK(z, arrayList, C21074087h.LIZLLL(str, z));
                ToolsLogUtil.i(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "buildStringFromMaterialFeatureBeanList done");
                C530420KkP.LIZIZ(new Runnable() { // from class: X.0SfW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        infiniRecommendFrameComponent.l.setValue(new C1875430ynK(z, arrayList, objectRef.element));
                    }
                });
                Lazy lazy = ExtractCloseFeatureOptV2InEditPageMusic.LIZ;
                if (!ABManager.getInstance().getBooleanValue(true, "extract_close_frame_and_feature_opt_v2_use_in_edit_music", 31744, true)) {
                    infiniRecommendFrameComponent.j.postValue(c1875430ynK.LIZJ);
                    infiniRecommendFrameComponent.s0().getData().addOrReplaceLocalFeature(c1875430ynK.LIZJ);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
