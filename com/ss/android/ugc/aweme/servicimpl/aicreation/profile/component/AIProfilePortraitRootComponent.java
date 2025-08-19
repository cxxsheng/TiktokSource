package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C0GH0;
import X.C0GHO;
import X.C0GJP;
import X.C0GOK;
import X.C0GR4;
import X.C0GX3;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416940GGj;
import X.C416950GGk;
import X.C417040GGt;
import X.C417310GHu;
import X.C417550GIs;
import X.C417570GIu;
import X.C419060GOn;
import X.C419070GOo;
import X.C419130GOu;
import X.C419150GOw;
import X.C419160GOx;
import X.C419180GOz;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC419050GOm;
import X.InterfaceC419090GOq;
import X.InterfaceC419100GOr;
import X.InterfaceC419110GOs;
import X.InterfaceC680210QfQ;
import Y.AComparatorS63S0000000_9;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionUnreadRecordListQueryDowngrade;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryInfo;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.AIProfilePortraitCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.recorder.ab.ToolsAILoraHistoryRecordListQueryDowngradeExp;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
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
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent extends LogicComponent<InterfaceC419100GOr> implements InterfaceC419100GOr, InterfaceC680210QfQ, C0GR4 {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ObjectContainer a;
    public final AIProfilePortraitRootComponent b;
    public final MutableLiveData<Pair<FetchTaskStatus, List<InterfaceC419050GOm>>> c;
    public final MutableLiveData d;
    public final MutableLiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> e;
    public final MutableLiveData f;
    public final MutableLiveData<AiPortraitModelListResponse> g;
    public final MutableLiveData h;
    public final MutableLiveData<C419180GOz> i;
    public final MutableLiveData j;
    public final MutableLiveData<List<String>> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f12256m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final LifecycleCoroutineScope r;
    public final AtomicReference<Pair<Integer, Boolean>> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12257t;
    public Job u;
    public final Lazy v;

    @Override // X.InterfaceC419100GOr
    public final MutableLiveData NQ0() {
        return this.f;
    }

    @Override // X.InterfaceC419100GOr
    public final MutableLiveData T3() {
        return this.h;
    }

    @Override // X.InterfaceC419100GOr
    public final MutableLiveData Wq() {
        return this.d;
    }

    @Override // X.InterfaceC419100GOr
    public final MutableLiveData a6() {
        return this.l;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC419100GOr
    public final MutableLiveData getRecordList() {
        return this.j;
    }

    @Override // X.InterfaceC419100GOr
    public final void JQ0() {
        Job job;
        if (AigcUgcFusionMainConfig.LIZ() && (job = this.u) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C0GX3 c0gx3;
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if ((componentCallbacks2LJ instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2LJ) != null) {
            c0gx3.X(this);
        }
    }

    @Override // X.InterfaceC419100GOr
    /* renamed from: a6 */
    public final void mo12a6() {
        if (!AigcUgcFusionMainConfig.LIZ()) {
            return;
        }
        Job job = this.u;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        long jLongValue = ((Number) AigcUgcFusionUnreadRecordListQueryDowngrade.LIZ.getValue()).longValue();
        this.u = BuildersKt__Builders_commonKt.launch$default(this.r, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIProfilePortraitRootComponent$getUnreadRecordList$1(C2268221DjV.LIZ().LJIIIZ(), this, jLongValue, null), 2, null);
    }

    public final void s0() {
        List listListOf;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        String modeIdImpl;
        AiPortraitModelListResponse value = this.g.getValue();
        if (value == null || (aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(value)) == null || (modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl()) == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(modeIdImpl)) == null) {
            String strLIZIZ = C0GJP.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ);
        }
        BuildersKt__Builders_commonKt.launch$default(this.r, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIProfilePortraitRootComponent$fetchLoraWallData$1(this, listListOf, null), 2, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIProfilePortraitRootComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIProfilePortraitRootComponent.class, "aiProfilePortraitConfig", "getAiProfilePortraitConfig()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/model/AIProfilePortraitConfig;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIProfilePortraitRootComponent.class, "aiProfilePortraitHomepageUIApi", "getAiProfilePortraitHomepageUIApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/component/AIProfilePortraitHomepageUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIProfilePortraitRootComponent.class, "aiProfilePortraitArchivesUIApi", "getAiProfilePortraitArchivesUIApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/component/AIProfilePortraitArchivesUIApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIProfilePortraitRootComponent.class, "aiProfilePortraitMob", "getAiProfilePortraitMob()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/model/AIProfilePortraitMob;", 0);
        Reflection.property1(propertyReference1Impl5);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Pair<FetchTaskStatus, List<InterfaceC419050GOm>> pair;
        String modeIdImpl;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        String modeIdImpl2;
        Integer numValueOf;
        C0GX3 c0gx3;
        super.onCreate();
        EventBus.getDefault().register(this);
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if ((componentCallbacks2LJ instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2LJ) != null) {
            c0gx3.LLIIZ(this);
        }
        C680150QfK c680150QfK = this.n;
        KProperty<?>[] kPropertyArr = w;
        AiPortraitModelListResponse aiPortraitModelListResponse = ((C419150GOw) c680150QfK.getValue(this, kPropertyArr[1])).LIZJ;
        if (aiPortraitModelListResponse != null) {
            this.g.setValue(aiPortraitModelListResponse);
            AiPortraitModelStruct aiPortraitModelStructLIZIZ2 = C0GHO.LIZIZ(aiPortraitModelListResponse);
            Keva keva = C0GJP.LIZ;
            if (aiPortraitModelStructLIZIZ2 != null) {
                modeIdImpl2 = aiPortraitModelStructLIZIZ2.getModeIdImpl();
            } else {
                modeIdImpl2 = null;
            }
            C0GJP.LJI(modeIdImpl2);
            MutableLiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> mutableLiveData = this.e;
            if (aiPortraitModelStructLIZIZ2 != null) {
                numValueOf = Integer.valueOf(aiPortraitModelStructLIZIZ2.getTaskStatusImpl());
            } else {
                numValueOf = null;
            }
            mutableLiveData.setValue(TuplesKt.to(C417550GIs.LIZ(numValueOf), new AiProfileModelResponse(0, null, aiPortraitModelStructLIZIZ2, -1)));
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.r, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIProfilePortraitRootComponent$initMultiPortraitModelList$2$1(this, null), 2, null);
        }
        int i = C419130GOu.LIZ[((C419150GOw) this.n.getValue(this, kPropertyArr[1])).LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                InterfaceC419090GOq interfaceC419090GOq = (InterfaceC419090GOq) this.p.getValue(this, kPropertyArr[3]);
                if (interfaceC419090GOq != null) {
                    interfaceC419090GOq.LJJLIIIIJ(true);
                }
                if (((C419160GOx) this.q.getValue(this, kPropertyArr[4])).LIZLLL.equals("inspiration_ai_record_list_banner")) {
                    JA(false, true);
                    return;
                } else {
                    JA(false, false);
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC419110GOs interfaceC419110GOs = (InterfaceC419110GOs) this.o.getValue(this, kPropertyArr[2]);
        if (interfaceC419110GOs != null) {
            interfaceC419110GOs.LJJLIIIIJ(true);
        }
        MutableLiveData<Pair<FetchTaskStatus, List<InterfaceC419050GOm>>> mutableLiveData2 = this.c;
        List listLIZJ = AIProfilePortraitCache.LIZJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            AigcGenerationStruct aigcGenerationStruct = (AigcGenerationStruct) obj;
            Integer taskStatusImpl = aigcGenerationStruct.getTaskStatusImpl();
            int value = AiGenerationTaskStatusEnum.AiGenerationTaskStatusFinished.getValue();
            if (taskStatusImpl != null && taskStatusImpl.intValue() == value) {
                String modelIdImpl = aigcGenerationStruct.getModelIdImpl();
                AiPortraitModelListResponse aiPortraitModelListResponse2 = (AiPortraitModelListResponse) this.h.getValue();
                if (aiPortraitModelListResponse2 != null && (aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse2)) != null) {
                    modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl();
                } else {
                    modeIdImpl = null;
                }
                if (Intrinsics.areEqual(modelIdImpl, modeIdImpl)) {
                    arrayList.add(obj);
                }
            }
        }
        List listLIZ = C417310GHu.LIZ("lora_wall", arrayList);
        List listSubList = listLIZ.subList(0, RangesKt___RangesKt.coerceAtMost(listLIZ.size(), 3));
        if (listSubList.isEmpty()) {
            FetchTaskStatus fetchTaskStatus = FetchTaskStatus.SUCCESS;
            List list = (List) AIProfilePortraitCache.LIZJ.getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C419070GOo((MaterialDetail) it.next()));
            }
            pair = TuplesKt.to(fetchTaskStatus, arrayList2);
        } else {
            FetchTaskStatus fetchTaskStatus2 = FetchTaskStatus.SUCCESS;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
            Iterator it2 = listSubList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new C419060GOn((AigcGenerationStruct) it2.next()));
            }
            pair = TuplesKt.to(fetchTaskStatus2, arrayList3);
        }
        mutableLiveData2.setValue(pair);
        s0();
        JA(false, false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C417040GGt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JA(true, false);
    }

    @Override // X.InterfaceC419100GOr
    public final Deferred<Boolean> YB0(List<AigcGenerationStruct> deletedList) {
        Intrinsics.checkNotNullParameter(deletedList, "deletedList");
        return BuildersKt__Builders_commonKt.async$default(this.r, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIProfilePortraitRootComponent$deleteLoraRecordList$1(this, deletedList, null), 2, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(this.r, Dispatchers.getMain(), null, new AnonymousClass1(event, this, null), 2, null);
    }

    public static final String u0(AigcGenerationStruct aigcGenerationStruct) {
        C416940GGj c416940GGjLIZIZ;
        String regenerateLastTaskId = aigcGenerationStruct.getRegenerateLastTaskId();
        if (regenerateLastTaskId == null) {
            C0GH0 c0gh0LIZIZ = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().getRetryController().LIZIZ();
            AigcRetryInfo retryDetailImpl = aigcGenerationStruct.getRetryDetailImpl();
            if (retryDetailImpl != null) {
                c416940GGjLIZIZ = C416950GGk.LIZIZ(retryDetailImpl);
            } else {
                c416940GGjLIZIZ = null;
            }
            return c0gh0LIZIZ.LIZJ(c416940GGjLIZIZ, null).LJIIIZ;
        }
        return regenerateLastTaskId;
    }

    public final void z0(List<AigcGenerationStruct> list) {
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        if (list.isEmpty() || (orNull = IExternalService.Companion.getOrNull()) == null || (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.r, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIProfilePortraitRootComponent$preloadLoraWallData$1(list, iAICreationQueueServiceAiCreationQueueService, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$onEvent$1", f = "AIProfilePortraitRootComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$onEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GOK $event;
        public int label;
        public final /* synthetic */ AIProfilePortraitRootComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0GOK c0gok, AIProfilePortraitRootComponent aIProfilePortraitRootComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = c0gok;
            this.this$0 = aIProfilePortraitRootComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$event, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AiPortraitModelStruct aiPortraitModelStructLIZIZ;
            AiPortraitModelStruct aiPortraitModelStructLIZIZ2;
            AiPortraitModelStruct aiPortraitModelStructLIZIZ3;
            Integer numBoxInt;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0GOK c0gok = this.$event;
                if (c0gok instanceof C417570GIu) {
                    AiPortraitModelListResponse aiPortraitModelListResponse = ((C417570GIu) c0gok).LIZIZ;
                    AiPortraitModelListResponse value = this.this$0.g.getValue();
                    if (value != null) {
                        aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(value);
                    } else {
                        aiPortraitModelStructLIZIZ = null;
                    }
                    if (aiPortraitModelListResponse != null) {
                        aiPortraitModelStructLIZIZ2 = C0GHO.LIZIZ(aiPortraitModelListResponse);
                    } else {
                        aiPortraitModelStructLIZIZ2 = null;
                    }
                    boolean z = !Intrinsics.areEqual(aiPortraitModelStructLIZIZ, aiPortraitModelStructLIZIZ2);
                    this.this$0.g.setValue(aiPortraitModelListResponse);
                    if (aiPortraitModelListResponse != null) {
                        aiPortraitModelStructLIZIZ3 = C0GHO.LIZIZ(aiPortraitModelListResponse);
                    } else {
                        aiPortraitModelStructLIZIZ3 = null;
                    }
                    MutableLiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> mutableLiveData = this.this$0.e;
                    if (aiPortraitModelStructLIZIZ3 != null) {
                        numBoxInt = Boxing.boxInt(aiPortraitModelStructLIZIZ3.getTaskStatusImpl());
                    } else {
                        numBoxInt = null;
                    }
                    mutableLiveData.setValue(TuplesKt.to(C417550GIs.LIZ(numBoxInt), new AiProfileModelResponse(0, null, aiPortraitModelStructLIZIZ3, -1)));
                    if (aiPortraitModelStructLIZIZ3 != null && aiPortraitModelStructLIZIZ3.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitRunning.getValue()) {
                        AIProfilePortraitRootComponent aIProfilePortraitRootComponent = this.this$0;
                        aIProfilePortraitRootComponent.getClass();
                        long jLongValue = ((Number) ToolsAILoraHistoryRecordListQueryDowngradeExp.LIZ.getValue()).longValue();
                        if (jLongValue != 0) {
                            BuildersKt__Builders_commonKt.launch$default(aIProfilePortraitRootComponent.r, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIProfilePortraitRootComponent$startPollingGetLoraPortrait$1(jLongValue, aIProfilePortraitRootComponent, null), 2, null);
                        }
                    }
                    if (((C417570GIu) this.$event).LIZLLL || z) {
                        this.this$0.s0();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public AIProfilePortraitRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        MutableLiveData<Pair<FetchTaskStatus, List<InterfaceC419050GOm>>> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
        MutableLiveData<AiPortraitModelListResponse> mutableLiveData3 = new MutableLiveData<>();
        this.g = mutableLiveData3;
        this.h = mutableLiveData3;
        MutableLiveData<C419180GOz> mutableLiveData4 = new MutableLiveData<>(new C419180GOz(FetchTaskStatus.CACHE, CollectionsKt___CollectionsKt.toMutableList((Collection) AIProfilePortraitCache.LIZIZ()), null, null));
        this.i = mutableLiveData4;
        this.j = mutableLiveData4;
        MutableLiveData<List<String>> mutableLiveData5 = new MutableLiveData<>();
        this.k = mutableLiveData5;
        this.l = mutableLiveData5;
        this.f12256m = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.n = C680170QfM.LIZ(diContainer, C419150GOw.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC419110GOs.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC419090GOq.class);
        this.q = C680170QfM.LIZ(diContainer, C419160GOx.class);
        this.r = LifecycleKt.getCoroutineScope(getLifecycle());
        this.s = new AtomicReference<>(TuplesKt.to(0, Boolean.TRUE));
        this.f12257t = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(494));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(495));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0(List<AigcGenerationStruct> list) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Pair pair = (Pair) this.d.getValue();
        if (pair == null) {
            pair = TuplesKt.to(FetchTaskStatus.SUCCESS, CollectionsKt__CollectionsKt.emptyList());
        }
        Object first = pair.getFirst();
        List listA0 = A0((List) pair.getSecond(), list, new ALambdaS946S0100000_9(booleanRef, 33));
        if (booleanRef.element && listA0.isEmpty()) {
            s0();
        } else if (booleanRef.element) {
            this.c.postValue(TuplesKt.to(first, listA0));
        }
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        C419180GOz c419180GOz = (C419180GOz) this.j.getValue();
        Long lValueOf = null;
        if (c419180GOz == null) {
            c419180GOz = new C419180GOz(FetchTaskStatus.SUCCESS, CollectionsKt__CollectionsKt.emptyList(), null, null);
        }
        FetchTaskStatus fetchTaskStatusLJ = c419180GOz.LJ();
        List<AigcGenerationStruct> listLJI = c419180GOz.LJI();
        Long lLJFF = c419180GOz.LJFF();
        Long lLJII = c419180GOz.LJII();
        List listA02 = A0(listLJI, list, new ALambdaS946S0100000_9(booleanRef2, 34));
        if (booleanRef2.element) {
            if (lLJII != null) {
                lValueOf = Long.valueOf(lLJII.longValue() - (listLJI.size() - listA02.size()));
            }
            this.i.postValue(new C419180GOz(fetchTaskStatusLJ, listA02, lLJFF, lValueOf));
        }
        List listA03 = A0(AIProfilePortraitCache.LIZIZ(), list, AFLambdaS422S0000000_9.get$arr$(48));
        AIProfilePortraitCache.LIZIZ().clear();
        AIProfilePortraitCache.LIZIZ().addAll(listA03);
        List listA04 = A0(AIProfilePortraitCache.LIZJ(), list, AFLambdaS422S0000000_9.get$arr$(49));
        AIProfilePortraitCache.LIZJ().clear();
        AIProfilePortraitCache.LIZJ().addAll(listA04);
    }

    public static List t0(List list) {
        long jLongValue;
        long jLongValue2;
        AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
        if (!AILivePhotoEditToolbarExperiment.LIZIZ()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (StringExtKt.isNotNullOrEmpty(u0(((C419060GOn) obj).LIZ))) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String strU0 = u0(((C419060GOn) next).LIZ);
            Object arrayList2 = linkedHashMap.get(strU0);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(strU0, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            if (it3.hasNext()) {
                Object next2 = it3.next();
                if (it3.hasNext()) {
                    Long createTimeImpl = ((C419060GOn) next2).LIZ.getCreateTimeImpl();
                    if (createTimeImpl != null) {
                        jLongValue = createTimeImpl.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    do {
                        Object next3 = it3.next();
                        Long createTimeImpl2 = ((C419060GOn) next3).LIZ.getCreateTimeImpl();
                        if (createTimeImpl2 != null) {
                            jLongValue2 = createTimeImpl2.longValue();
                        } else {
                            jLongValue2 = -1;
                        }
                        if (jLongValue < jLongValue2) {
                            next2 = next3;
                            jLongValue = jLongValue2;
                        }
                    } while (it3.hasNext());
                }
                if (next2 != null) {
                    arrayList3.add(next2);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            String strU02 = u0(((C419060GOn) obj2).LIZ);
            if (strU02 == null || strU02.length() == 0) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            Object next4 = it4.next();
            C419060GOn c419060GOn = (C419060GOn) next4;
            if (!arrayList3.isEmpty()) {
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    if (Intrinsics.areEqual(u0(((C419060GOn) it5.next()).LIZ), c419060GOn.LIZ.m807getTaskIdImpl())) {
                        break;
                    }
                }
            }
            arrayList5.add(next4);
        }
        return CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList5), new AComparatorS63S0000000_9(7));
    }

    @Override // X.InterfaceC419100GOr
    public final void JA(boolean z, boolean z2) {
        BuildersKt__Builders_commonKt.launch$default(this.r, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIProfilePortraitRootComponent$loadLoraRecordList$1(z, this, z2, null), 2, null);
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        List<AigcGenerationStruct> list;
        if (i == 10001 && i2 == -1) {
            Serializable serializableExtra = null;
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra("extra_delete_record_list");
            }
            if ((serializableExtra instanceof List) && (list = (List) serializableExtra) != null) {
                x0(list);
                return true;
            }
            return true;
        }
        return false;
    }

    public static List A0(List list, List list2, Function2 function2) {
        if (list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            for (Object obj2 : list) {
                if (((Boolean) function2.invoke(obj, obj2)).booleanValue()) {
                    arrayList.add(obj2);
                }
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.removeAll(arrayList);
        return mutableList;
    }
}
