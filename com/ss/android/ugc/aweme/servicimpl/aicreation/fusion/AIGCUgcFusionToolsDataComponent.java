package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0GFA;
import X.C0GOK;
import X.C0GQV;
import X.C0HQ8;
import X.C284680Az1;
import X.C417570GIu;
import X.C419680GQx;
import X.C567880M8x;
import X.C567890M8y;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC419640GQt;
import X.InterfaceC419650GQu;
import X.InterfaceC568000M9j;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCommonEffectId;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.album.repo.MediaRepoManager;
import com.ss.android.ugc.aweme.album.repo.QueryMediaTypes;
import com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageSnapshot;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.InspirationRecommendRequest;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsDataComponent extends LogicComponent<C0GQV> implements C0GQV, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] A;
    public static final Set<String> B;
    public final ObjectContainer a;
    public final AIGCUgcFusionToolsPagePresetData b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final AIGCUgcFusionToolsDataComponent f;
    public final AtomicBoolean g;
    public final ConcurrentHashMap<String, Effect> h;
    public final CompositeDisposable i;
    public final MutableLiveData<AIGCUgcFusionToolsPagePresetData> j;
    public final MutableLiveData k;
    public final MutableLiveData<AIGCUgcFusionToolsPageSnapshot> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData f12234m;
    public final MutableLiveData<AiPortraitModelListResponse> n;
    public final MutableLiveData o;
    public final MutableLiveData<Pair<FetchTaskStatus, List<InterfaceC568000M9j>>> p;
    public final MutableLiveData q;
    public final MutableLiveData<Pair<FetchTaskStatus, List<AigcInspirationStruct>>> r;
    public final MutableLiveData s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<List<C419680GQx>> f12235t;
    public final MutableLiveData u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.C0GQV
    public final void dA(InspirationRecommendRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.C0GQV
    public final MutableLiveData MD0() {
        return this.f12234m;
    }

    @Override // X.C0GQV
    public final MutableLiveData T3() {
        return this.o;
    }

    @Override // X.C0GQV
    public final MutableLiveData cA() {
        return this.u;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0GQV
    public final MutableLiveData rA0() {
        return this.k;
    }

    @Override // X.C0GQV
    public final MutableLiveData vf1() {
        return this.s;
    }

    @Override // X.C0GQV
    public final MutableLiveData zN() {
        return this.q;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        this.i.dispose();
    }

    @Override // X.C0GQV
    public final void Lz() {
        if (!this.g.get() && D0()) {
            this.g.set(true);
            N0();
        }
    }

    public final void N0() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsDataComponent$loadAlbumMaterialListAsync$1(this, null), 2, null);
    }

    @Override // X.C0GQV
    public final void Ok0() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsDataComponent$loadInspirationRecommendData$1(this, null), 2, null);
    }

    public final boolean D0() {
        boolean zIsEmpty = true;
        if (this.g.get()) {
            return true;
        }
        List<String> listLJIJJLI = CreativePermissionManager.LJIJJLI((Context) this.c.getValue(this, A[0]), 47, true, false);
        if (Build.VERSION.SDK_INT >= 34) {
            if (listLJIJJLI.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && listLJIJJLI.contains("android.permission.READ_MEDIA_IMAGES")) {
                zIsEmpty = false;
            }
        } else {
            zIsEmpty = listLJIJJLI.isEmpty();
        }
        this.g.set(zIsEmpty);
        return zIsEmpty;
    }

    public final boolean U0() {
        AigcRefImageResource aigcRefImageResource;
        List<AigcRefImageResource> refImageResources;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.b.LJIIIIZZ;
        AigcRefImageResource.Type type = null;
        if (aIGCUgcFusionToolsData != null && (refImageResources = aIGCUgcFusionToolsData.getRefImageResources()) != null) {
            aigcRefImageResource = (AigcRefImageResource) CollectionsKt___CollectionsKt.firstOrNull((List) refImageResources);
        } else {
            aigcRefImageResource = null;
        }
        if (this.b.LIZ == AIGCUgcFusionToolsPagePresetData.DataType.EMPTY) {
            if (aigcRefImageResource != null) {
                type = aigcRefImageResource.getType();
            }
            if (type == AigcRefImageResource.Type.Local && aigcRefImageResource.getLocalResource() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCUgcFusionToolsDataComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCUgcFusionToolsDataComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCUgcFusionToolsDataComponent.class, "aIGCUgcFusionToolsUIApi", "getAIGCUgcFusionToolsUIApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/fusion/IAIGCUgcFusionToolsUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        B = SetsKt__SetsKt.setOf((Object[]) new String[]{"screenshot", "截图", "屏幕截图"});
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        D0();
        this.k.observe(this, new C284680Az1(new ALambdaS893S0100000_9(this, 332)));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new AIGCUgcFusionToolsDataComponent$loadCreateObjectAndQuickSelectorData$1(this, null), 2, null);
        String[] strArr = new String[2];
        strArr[0] = AigcUgcFusionCommonEffectId.LIZ();
        String str = this.b.LJ;
        if (str == null) {
            str = "";
        }
        strArr[1] = str;
        P0(CollectionsKt__CollectionsKt.listOf((Object[]) strArr));
        AICreationLoraPreDownloader.LIZ.getClass();
        String str2 = AICreationLoraPreDownloader.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "<get-AI_CHECK_EFFECT_ID>(...)");
        AICreationLoraPreDownloader.LJIIL(str2);
    }

    @Override // X.C0GQV
    public final void Ik0(AIGCUgcFusionToolsPageSnapshot data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.l.setValue(data);
    }

    @Override // X.C0GQV
    public final Effect findEffectById(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return this.h.get(effectId);
    }

    public static boolean F0(String str) {
        if (str == null || str.length() == 0 || !C0HQ8.LJIILL(str)) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        AiPortraitModelListResponse aiPortraitModelListResponse;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C417570GIu) && (aiPortraitModelListResponse = ((C417570GIu) event).LIZIZ) != null) {
            this.n.setValue(aiPortraitModelListResponse);
        }
    }

    public final Object O0(Continuation<? super AiPortraitModelListResponse> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        AiPortraitModelListResponse aiPortraitModelListResponse = this.b.LIZIZ;
        if (aiPortraitModelListResponse != null) {
            Result.m1866constructorimpl(aiPortraitModelListResponse);
            cancellableContinuationImpl.resumeWith(aiPortraitModelListResponse);
        } else {
            LoraPortraitFetcherKt.LIZIZ(FetchPortraitScene.AiLoraCustomPanel, new C0GFA() { // from class: X.091T
                @Override // X.C0GFA
                public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                }

                @Override // X.C0GFA
                public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse2) {
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse2) {
                    CancellableContinuation<AiPortraitModelListResponse> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(null);
                    cancellableContinuation.resumeWith(null);
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    CancellableContinuation<AiPortraitModelListResponse> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(data);
                    cancellableContinuation.resumeWith(data);
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static AIGCUgcFusionToolsPagePresetData X0(AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData) {
        AIGCUgcFusionToolsData aIGCUgcFusionToolsDataCopy;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = aIGCUgcFusionToolsPagePresetData.LJIIIIZZ;
        if (aIGCUgcFusionToolsData != null) {
            aIGCUgcFusionToolsDataCopy = aIGCUgcFusionToolsData.copy(aIGCUgcFusionToolsData.fromFusionToolsPage, aIGCUgcFusionToolsData.fusionFlow, aIGCUgcFusionToolsData.needGenerateSticker, aIGCUgcFusionToolsData.createObjectType, aIGCUgcFusionToolsData.aigcUgcPrompts, null, aIGCUgcFusionToolsData.referenceEffectId, aIGCUgcFusionToolsData.needIntentDetect, aIGCUgcFusionToolsData.isHelperWrite, aIGCUgcFusionToolsData.intentWorkFlow, aIGCUgcFusionToolsData.postProcessResources, aIGCUgcFusionToolsData.aiAutoExtraInfo, aIGCUgcFusionToolsData.preloadPostFirstProcessEffect, aIGCUgcFusionToolsData.aigcUgcFusionPreloadPostFirstProcessEffect, aIGCUgcFusionToolsData.resultAlgorithmLabel, aIGCUgcFusionToolsData.isAiProcessUgcFusion, aIGCUgcFusionToolsData.highlightUgcPrompts, aIGCUgcFusionToolsData.saveLocalMedias, aIGCUgcFusionToolsData.needRequestMultiSlotTemplate);
        } else {
            aIGCUgcFusionToolsDataCopy = null;
        }
        return AIGCUgcFusionToolsPagePresetData.LIZ(aIGCUgcFusionToolsPagePresetData, null, aIGCUgcFusionToolsDataCopy, 255);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A0(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSameAlbum$1
            if (r0 == 0) goto L4f
            r5 = r7
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSameAlbum$1 r5 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSameAlbum$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L2e
            if (r0 != r3) goto L55
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r0 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus, java.util.List<X.0M9j>>> r0 = r0.p
            r0.setValue(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData> r1 = r6.j
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r0 = r6.b
            r1.setValue(r0)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSameAlbum$albumResult$1 r1 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSameAlbum$albumResult$1
            r0 = 0
            r1.<init>(r6, r0)
            r5.L$0 = r6
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L4d
            return r4
        L4d:
            r0 = r6
            goto L26
        L4f:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSameAlbum$1 r5 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSameAlbum$1
            r5.<init>(r6, r7)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.A0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSamePortrait$1
            if (r0 == 0) goto L69
            r4 = r8
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSamePortrait$1 r4 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSamePortrait$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L69
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L50
            if (r0 != r2) goto L6f
            java.lang.Object r4 = r4.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r4 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent) r4
            kotlin.ResultKt.throwOnFailure(r6)
        L27:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r6 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse) r6
            if (r6 == 0) goto L4e
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = X.C0GHO.LJ(r6)
        L2f:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData> r3 = r4.j
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r2 = r4.b
            X.0GQd r1 = new X.0GQd
            r1.<init>(r0)
            r0 = 447(0x1bf, float:6.26E-43)
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r0 = com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData.LIZ(r2, r1, r5, r0)
        L40:
            r3.setValue(r0)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse> r0 = r4.n
            r0.setValue(r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4b:
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r0 = r4.b
            goto L40
        L4e:
            r0 = r5
            goto L2f
        L50:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSamePortrait$modelResponse$1 r0 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSamePortrait$modelResponse$1
            r0.<init>(r7, r5)
            r4.L$0 = r7
            r4.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r6 != r3) goto L67
            return r3
        L67:
            r4 = r7
            goto L27
        L69:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSamePortrait$1 r4 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleShootSamePortrait$1
            r4.<init>(r7, r8)
            goto L12
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.B0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean E0(Long l) throws Throwable {
        if (l == null || l.longValue() < 0 || !D0()) {
            return false;
        }
        QueryMediaTypes queryMediaTypes = MediaRepoManager.e;
        C567880M8x c567880M8xLIZJ = MediaRepoManager.Companion.LIZJ(this, QueryMediaTypes.All, false);
        AFLambdaS353S0000000_1 maxCursorSizeProvider = AFLambdaS353S0000000_1.get$arr$(394);
        Intrinsics.checkNotNullParameter(maxCursorSizeProvider, "maxCursorSizeProvider");
        c567880M8xLIZJ.LIZJ = maxCursorSizeProvider;
        c567880M8xLIZJ.LJI = new ALambdaS844S0100000_13(l, 688);
        C567890M8y c567890M8yLIZ = c567880M8xLIZJ.LIZ();
        BuiltInMaterialType sourceType = BuiltInMaterialType.IMAGE;
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullExpressionValue(c567890M8yLIZ.LIZ.LIZJ(sourceType).next(-1).blockingGet(), "blockingGet(...)");
        return !r1.isEmpty();
    }

    public final void P0(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            if ((!StringsKt__StringsKt.isBlank(str)) && this.h.get(str) == null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().fetchAndDownloadEffects(arrayList, false, new IFetchEffectListListener() { // from class: X.0GRB
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list2) {
                List<Effect> list3 = list2;
                if (list3 != null) {
                    AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent = this.LIZ;
                    for (Effect effect : list3) {
                        aIGCUgcFusionToolsDataComponent.h.put(effect.getEffectId(), effect);
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t0(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$1
            if (r0 == 0) goto L6d
            r4 = r12
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$1 r4 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L41
            if (r0 != r2) goto L73
            java.lang.Object r3 = r4.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r3 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.getFirst()
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData r2 = (com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData) r2
            java.lang.Object r1 = r1.getSecond()
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r1 = (com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData) r1
            if (r2 != 0) goto L39
            r3.N0()
        L39:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$ContentType r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.ContentType.Medias
            r3.V0(r2, r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.lifecycle.LifecycleCoroutineScope r5 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r11)
            kotlinx.coroutines.CoroutineDispatcher r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            r7 = 0
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1 r8 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1
            r8.<init>(r11, r7)
            r9 = 2
            r10 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$2 r0 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$2
            r0.<init>(r11, r7)
            r4.L$0 = r11
            r4.label = r2
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r1 != r3) goto L6b
            return r3
        L6b:
            r3 = r11
            goto L26
        L6d:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$1 r4 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$1
            r4.<init>(r11, r12)
            goto L12
        L73:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.t0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x0(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleDefaultCase$1
            if (r0 == 0) goto L5e
            r5 = r7
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleDefaultCase$1 r5 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleDefaultCase$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L3d
            if (r0 != r3) goto L64
            java.lang.Object r3 = r5.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r3 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.getFirst()
            java.lang.Object r1 = r1.getSecond()
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse> r0 = r3.n
            r0.setValue(r2)
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus, java.util.List<X.0M9j>>> r0 = r3.p
            r0.setValue(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3d:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData> r1 = r6.j
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r0 = r6.b
            r1.setValue(r0)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleDefaultCase$2 r1 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleDefaultCase$2
            r0 = 0
            r1.<init>(r6, r0)
            r5.L$0 = r6
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L5c
            return r4
        L5c:
            r3 = r6
            goto L26
        L5e:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleDefaultCase$1 r5 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleDefaultCase$1
            r5.<init>(r6, r7)
            goto L12
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.x0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u0(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedPortraitAndRefImage$1
            if (r0 == 0) goto L97
            r4 = r9
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedPortraitAndRefImage$1 r4 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedPortraitAndRefImage$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L97
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            r5 = 0
            if (r0 == 0) goto L7e
            if (r0 != r2) goto L9e
            java.lang.Object r7 = r4.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r7 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent) r7
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r6 = r1.getFirst()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r6 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse) r6
            java.lang.Object r4 = r1.getSecond()
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r4 = (com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData) r4
            if (r6 == 0) goto L7a
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r6.getModelInfoImpl()
            if (r0 == 0) goto L7a
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto L7a
            java.util.Iterator r3 = r0.iterator()
        L47:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            java.lang.String r1 = r0.getModeIdImpl()
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r0 = r7.b
            java.lang.String r0 = r0.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L47
        L62:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r2 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r2
            if (r2 == 0) goto L7a
            X.0GQd r5 = new X.0GQd
            r5.<init>(r2)
        L6b:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$ContentType r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.ContentType.Portrait
            r7.V0(r5, r4, r0)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse> r0 = r7.n
            r0.setValue(r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L78:
            r2 = r5
            goto L62
        L7a:
            r7.N0()
            goto L6b
        L7e:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedPortraitAndRefImage$2 r0 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedPortraitAndRefImage$2
            r0.<init>(r8, r5)
            r4.L$0 = r8
            r4.label = r2
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r1 != r3) goto L95
            return r3
        L95:
            r7 = r8
            goto L27
        L97:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedPortraitAndRefImage$1 r4 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedPortraitAndRefImage$1
            r4.<init>(r8, r9)
            goto L12
        L9e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.u0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I0(kotlin.coroutines.Continuation<? super kotlin.Pair<? extends com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus, ? extends java.util.List<? extends X.InterfaceC568000M9j>>> r20) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.I0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0GQV
    public final void js(InterfaceC419650GQu interfaceC419650GQu, List<AigcPromptStruct> list) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1(list, this, interfaceC419650GQu, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // X.C0GQV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object YY0(com.bytedance.creativex.mediaimport.repository.api.IMediaItem r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$processMediaItemByTarot$1
            if (r0 == 0) goto L24
            r5 = r8
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$processMediaItemByTarot$1 r5 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$processMediaItemByTarot$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r0 = 1
            if (r1 == 0) goto L32
            if (r1 != r0) goto L2a
            java.lang.Object r7 = r5.L$0
            com.bytedance.creativex.mediaimport.repository.api.IMediaItem r7 = (com.bytedance.creativex.mediaimport.repository.api.IMediaItem) r7
            goto L4e
        L24:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$processMediaItemByTarot$1 r5 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$processMediaItemByTarot$1
            r5.<init>(r6, r8)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.String r3 = r7.getPath()     // Catch: java.lang.Throwable -> L5d
            r5.L$0 = r7     // Catch: java.lang.Throwable -> L5d
            r5.label = r0     // Catch: java.lang.Throwable -> L5d
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L5d
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$processAlbumImagePathByTarot$2 r1 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$processAlbumImagePathByTarot$2     // Catch: java.lang.Throwable -> L5d
            r0 = 0
            r1.<init>(r6, r3, r0)     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)     // Catch: java.lang.Throwable -> L5d
            if (r2 != r4) goto L51
            return r4
        L4e:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Throwable -> L5d
        L51:
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L5d
            if (r2 != 0) goto L59
            java.lang.String r2 = X.C568020M9l.LIZ(r7)     // Catch: java.lang.Throwable -> L5d
        L59:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L5d
            goto L70
        L5d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsDataComponent"
            java.lang.String r2 = "processMediaItemByTarot"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L70:
            java.lang.String r1 = X.C568020M9l.LIZ(r7)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L7b
            return r1
        L7b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.YY0(com.bytedance.creativex.mediaimport.repository.api.IMediaItem, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public AIGCUgcFusionToolsDataComponent(ObjectContainer diContainer, AIGCUgcFusionToolsPagePresetData presetFusionToolsPageData) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(presetFusionToolsPageData, "presetFusionToolsPageData");
        this.a = diContainer;
        this.b = presetFusionToolsPageData;
        this.c = C680170QfM.LIZ(diContainer, Activity.class);
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC419640GQt.class);
        this.f = this;
        this.g = new AtomicBoolean(false);
        this.h = new ConcurrentHashMap<>();
        this.i = new CompositeDisposable();
        MutableLiveData<AIGCUgcFusionToolsPagePresetData> mutableLiveData = new MutableLiveData<>();
        this.j = mutableLiveData;
        this.k = mutableLiveData;
        MutableLiveData<AIGCUgcFusionToolsPageSnapshot> mutableLiveData2 = new MutableLiveData<>();
        this.l = mutableLiveData2;
        this.f12234m = mutableLiveData2;
        MutableLiveData<AiPortraitModelListResponse> mutableLiveData3 = new MutableLiveData<>();
        this.n = mutableLiveData3;
        this.o = mutableLiveData3;
        MutableLiveData<Pair<FetchTaskStatus, List<InterfaceC568000M9j>>> mutableLiveData4 = new MutableLiveData<>();
        this.p = mutableLiveData4;
        this.q = mutableLiveData4;
        MutableLiveData<Pair<FetchTaskStatus, List<AigcInspirationStruct>>> mutableLiveData5 = new MutableLiveData<>();
        this.r = mutableLiveData5;
        this.s = mutableLiveData5;
        MutableLiveData<List<C419680GQx>> mutableLiveData6 = new MutableLiveData<>();
        this.f12235t = mutableLiveData6;
        this.u = mutableLiveData6;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 107));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 108));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(471));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 106));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(444));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData r8, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleAlbumImageCache$1
            if (r0 == 0) goto L85
            r6 = r9
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleAlbumImageCache$1 r6 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleAlbumImageCache$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L85
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L49
            if (r0 != r3) goto L8b
            java.lang.Object r8 = r6.L$1
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData r8 = (com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData) r8
            java.lang.Object r1 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L29:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = r8.getPath()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L48
            r1.getClass()
            boolean r0 = F0(r5)
            if (r0 == 0) goto L93
            if (r5 != 0) goto L42
            java.lang.String r5 = ""
        L42:
            r0 = 4094(0xffe, float:5.737E-42)
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData r8 = com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData.LIZ(r8, r5, r2, r2, r0)
        L48:
            return r8
        L49:
            kotlin.ResultKt.throwOnFailure(r5)
            if (r8 != 0) goto L4f
            return r2
        L4f:
            java.lang.String r0 = r8.LIZJ()
            int r0 = r0.length()
            if (r0 != 0) goto L64
            java.lang.String r0 = r8.getPath()
            boolean r0 = F0(r0)
            if (r0 == 0) goto L93
            return r8
        L64:
            java.lang.Long r0 = r8.LIZIZ()
            boolean r0 = r7.E0(r0)
            if (r0 == 0) goto L93
            java.lang.String r1 = r8.getPath()
            java.lang.String r0 = r8.LIZJ()
            r6.L$0 = r7
            r6.L$1 = r8
            r6.label = r3
            java.lang.Object r5 = r7.W0(r1, r0, r6)
            if (r5 != r4) goto L83
            return r4
        L83:
            r1 = r7
            goto L29
        L85:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleAlbumImageCache$1 r6 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleAlbumImageCache$1
            r6.<init>(r7, r9)
            goto L12
        L8b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.s0(com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z0(com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r36, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData> r37) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.z0(com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List Q0(int i, List list, Set set) {
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(list), AFLambdaS362S0000000_9.get$arr$(217));
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filterNot(SequencesKt___SequencesKt.filterNot(sequenceFilter, new ALambdaS890S0100000_6(set, (Set<String>) 705)), new ALambdaS890S0100000_6(this, 706)), i));
    }

    public final Object W0(String str, String str2, ContinuationImpl continuationImpl) {
        boolean z = true;
        if (str.length() <= 0 || !C0HQ8.LJIILL(str)) {
            if (str2.length() != 0) {
                z = false;
            }
            str = null;
            if (!z) {
                return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AIGCUgcFusionToolsDataComponent$processAlbumImagePathByTarot$2(this, str2, null), continuationImpl);
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object T0(kotlin.jvm.functions.Function2<? super com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$1
            if (r0 == 0) goto L46
            r5 = r9
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$1 r5 = (com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L46
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L27
            if (r0 != r3) goto L4c
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r0 = r6.b
            X.0GQu r2 = r0.LJI
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData$DataType r1 = r0.LIZ
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData$DataType r0 = com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData.DataType.EMPTY
            if (r1 != r0) goto L41
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData
            if (r0 == 0) goto L41
            r5.label = r3
            java.lang.Object r0 = r7.invoke(r2, r5)
            if (r0 != r4) goto L22
            return r4
        L41:
            r8.invoke()
            r3 = 0
            goto L22
        L46:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$1 r5 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$1
            r5.<init>(r6, r9)
            goto L12
        L4c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent.T0(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void V0(InterfaceC419650GQu interfaceC419650GQu, AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData, AIGCUgcFusionToolsData.ContentType contentType) {
        AIGCUgcFusionToolsData.ContentType contentType2 = contentType;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = aIGCUgcFusionToolsPagePresetData.LJIIIIZZ;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsDataCopy = null;
        if (aIGCUgcFusionToolsData != null) {
            if (interfaceC419650GQu == null) {
                contentType2 = null;
            }
            aIGCUgcFusionToolsDataCopy = aIGCUgcFusionToolsData.copy(aIGCUgcFusionToolsData.fromFusionToolsPage, aIGCUgcFusionToolsData.fusionFlow, aIGCUgcFusionToolsData.needGenerateSticker, contentType2, aIGCUgcFusionToolsData.aigcUgcPrompts, aIGCUgcFusionToolsData.refImageResources, aIGCUgcFusionToolsData.referenceEffectId, aIGCUgcFusionToolsData.needIntentDetect, aIGCUgcFusionToolsData.isHelperWrite, aIGCUgcFusionToolsData.intentWorkFlow, aIGCUgcFusionToolsData.postProcessResources, aIGCUgcFusionToolsData.aiAutoExtraInfo, aIGCUgcFusionToolsData.preloadPostFirstProcessEffect, aIGCUgcFusionToolsData.aigcUgcFusionPreloadPostFirstProcessEffect, aIGCUgcFusionToolsData.resultAlgorithmLabel, aIGCUgcFusionToolsData.isAiProcessUgcFusion, aIGCUgcFusionToolsData.highlightUgcPrompts, aIGCUgcFusionToolsData.saveLocalMedias, aIGCUgcFusionToolsData.needRequestMultiSlotTemplate);
        }
        this.j.setValue(AIGCUgcFusionToolsPagePresetData.LIZ(aIGCUgcFusionToolsPagePresetData, interfaceC419650GQu, aIGCUgcFusionToolsDataCopy, 191));
    }
}
