package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0GFA;
import X.C0GHO;
import X.C0GOK;
import X.C0GWF;
import X.C0GWO;
import X.C0RHL;
import X.C2268221DjV;
import X.C417570GIu;
import X.C424380Gdl;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C700060RRh;
import X.C701330RWe;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC420390GTq;
import X.InterfaceC680210QfQ;
import X.InterfaceC685800QoR;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC697230RGk;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMultiPortraitListQueryDowngrade;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.property.AiLoraUgcBannerEnableMsgStrategy;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.IPanel;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.setting.InspirationTabSupportSearch;
import com.ss.android.ugc.aweme.setting.InspireTabItemUIOptimize;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import com.ss.android.ugc.gamora.recorder.exit.RecordExitComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class InspireLogicComponent extends LogicComponent<InterfaceC420390GTq> implements InterfaceC420390GTq, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final InspireLogicComponent b;
    public final C680150QfK c;
    public final C680160QfL d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;
    public Effect j;
    public final CopyOnWriteArrayList<InspireCategory> k;
    public final ConcurrentHashMap<String, Effect> l;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap<String, CKGenericTemplateModel> f13999m;
    public final MutableLiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> n;
    public final MutableLiveData<AiPortraitModelListResponse> o;
    public final Lazy p;
    public final Lazy q;
    public final List<CameraShootMode> r;

    @Override // X.InterfaceC420390GTq
    public final void v60() {
        this.h = true;
    }

    @Override // X.InterfaceC420390GTq
    public final List<InspireCategory> F20() {
        return this.k;
    }

    @Override // X.InterfaceC420390GTq
    public final LiveData gO0() {
        return this.o;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC420390GTq
    public final void hX0() {
        u0();
    }

    @Override // X.InterfaceC420390GTq
    public final LiveData i50() {
        return this.n;
    }

    @Override // X.InterfaceC420390GTq
    public final C0GWO Ea0() {
        return (C0GWO) this.q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final AiPortraitModelListResponse LLJJIJIIJIL() {
        return this.o.getValue();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.c.getValue(this, s[0]);
    }

    @Override // X.InterfaceC420390GTq
    public final InspireRVFetcher lB() {
        return (InspireRVFetcher) this.p.getValue();
    }

    public final C0GWF t0() {
        return (C0GWF) this.d.getValue(this, s[1]);
    }

    @Override // X.InterfaceC420390GTq
    public final boolean DY0() {
        if (this.e && !getShortVideoContext().b.k) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC420390GTq
    public final String getCreationId() {
        String str = getShortVideoContext().F;
        if (str == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final AiProfileModelResponse p0() {
        Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> value = this.n.getValue();
        if (value != null) {
            return value.getSecond();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InspireLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InspireLogicComponent.class, "effectInterceptExitApi", "getEffectInterceptExitApi()Lcom/ss/android/ugc/gamora/recorder/inspire/EffectInterceptExitApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC420390GTq
    public final String X61() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = getShortVideoContext().F;
        String str2 = "default_null";
        if (str == null) {
            str = "default_null";
        }
        jSONObject.put("creation_id", str);
        String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
        if (shootWay != null) {
            str2 = shootWay;
        }
        jSONObject.put("shoot_way", str2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void u0() {
        InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) findReadyComponent(this, C0RHL.class);
        if (interfaceC697230RGk != null) {
            this.j = C700060RRh.LIZLLL(interfaceC697230RGk);
            C700060RRh.LIZ(interfaceC697230RGk);
        }
        this.e = false;
        C0GWF c0gwfT0 = t0();
        if (c0gwfT0 != null) {
            InterceptEnterFrom interceptEnterFrom = InterceptEnterFrom.NONE;
            c0gwfT0.ro0();
        }
    }

    @Override // X.InterfaceC420390GTq
    public final void MQ0() {
        InspireCategory next;
        Iterator<InspireCategory> it = this.k.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InspireCategory inspireCategory = next;
                C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
                if (c424380GdlLIZ != null && inspireCategory.getId() == c424380GdlLIZ.LIZJ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final InspireCategory inspireCategory2 = next;
        if (inspireCategory2 != null) {
            C2268221DjV.LIZ().LJJJJLI().setCollectionChanged(false);
            ((InspireRVFetcher) this.p.getValue()).LIZ(inspireCategory2, new IFetcherCallback<InspirePanel>() { // from class: X.0GWN
                @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
                public final void onFetchSuccess(LoadType type, IPanel iPanel) {
                    InspirePanel data = (InspirePanel) iPanel;
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(data, "data");
                    ((C0GWO) this.a.q.getValue()).LIZIZ(inspireCategory2, type, data);
                }

                @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
                public final void onFetchFailed(LoadType type, int i, String str) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    ((C0GWO) this.a.q.getValue()).LIZ(inspireCategory2, type, i, str);
                }
            }, true, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void backToInspire() {
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) ((InterfaceC419010GOi) objLJII).B41(InterfaceC687510QrC.class);
        if (interfaceC687510QrC == null) {
            return;
        }
        interfaceC687510QrC.pG(0, CameraShootMode.SHOOT_MODE_INSPIRE, true);
        Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null) {
            interfaceC688630Qt0.LLLLLLL("inspire");
        }
        Object objLJII3 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC685800QoR.class);
        if (interfaceC685800QoR != null) {
            interfaceC685800QoR.LJJJLIIL(true);
        }
        this.e = false;
        C0GWF c0gwfT0 = t0();
        if (c0gwfT0 != null) {
            InterceptEnterFrom interceptEnterFrom = InterceptEnterFrom.NONE;
            c0gwfT0.ro0();
        }
        s0(true);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        C2268221DjV.LIZ().LJJJJLI().updateInspireLogic(this);
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(RecordExitComponent.class, new ALambdaS893S0100000_9(this, 1122));
        Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC687550QrG.class, new ALambdaS893S0100000_9(this, 1123));
        Object objLJII3 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII3).IE0(InterfaceC687510QrC.class, new ALambdaS893S0100000_9(this, 1124));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C2268221DjV.LIZ().LJJJJLI().updateInspireLogic(null);
        C2268221DjV.LIZ().LJJJJLI().clearCoverCache();
        InspireRVFetcher inspireRVFetcher = (InspireRVFetcher) this.p.getValue();
        CoroutineScope coroutineScope = inspireRVFetcher.LJIIIIZZ;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        inspireRVFetcher.LJIIIIZZ = null;
        inspireRVFetcher.LIZJ.set(null);
        inspireRVFetcher.LIZLLL.clear();
        inspireRVFetcher.LJ.clear();
        this.k.clear();
        this.l.clear();
        this.f13999m.clear();
        this.f = false;
        this.g = false;
        this.h = false;
        this.e = false;
        C0GWF c0gwfT0 = t0();
        if (c0gwfT0 != null) {
            InterceptEnterFrom interceptEnterFrom = InterceptEnterFrom.NONE;
            c0gwfT0.ro0();
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().clearListener();
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent$preloadTemplateStruct$1, reason: invalid class name */
    public static final class AnonymousClass1 implements IEffectPlatformBaseListener<Object> {
        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public final void onFail(Object obj, ExceptionResult exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
        }

        public AnonymousClass1() {
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public final void onSuccess(Object response) {
            Intrinsics.checkNotNullParameter(response, "response");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InspireLogicComponent$preloadTemplateStruct$1$onSuccess$1(this, response, null), 2, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final Effect findEffectById(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return this.l.get(effectId);
    }

    public final void s0(boolean z) {
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        RecordExitComponent recordExitComponent = (RecordExitComponent) ((InterfaceC419010GOi) objLJII).B41(RecordExitComponent.class);
        if (recordExitComponent != null) {
            recordExitComponent.u0(z);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C417570GIu) {
            AiPortraitModelListResponse aiPortraitModelListResponse = ((C417570GIu) event).LIZIZ;
            this.o.setValue(aiPortraitModelListResponse);
            if (aiPortraitModelListResponse != null && (aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse)) != null && aiPortraitModelStructLIZIZ.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitRunning.getValue() && AigcUgcFusionMainConfig.LIZ()) {
                long jLongValue = ((Number) AigcUgcFusionMultiPortraitListQueryDowngrade.LIZ.getValue()).longValue();
                if (jLongValue == 0) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InspireLogicComponent$startPollingGetLoraPortrait$1(jLongValue, this, null), 2, null);
            }
        }
    }

    public InspireLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0GWF.class);
        this.k = new CopyOnWriteArrayList<>();
        this.l = new ConcurrentHashMap<>();
        this.f13999m = new ConcurrentHashMap<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 548));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(845));
        this.r = CollectionsKt__CollectionsKt.listOf((Object[]) new CameraShootMode[]{CameraShootMode.SHOOT_MODE_PHOTO, CameraShootMode.SHOOT_MODE_QUICK, CameraShootMode.SHOOT_MODE_SNAP, CameraShootMode.SHOOT_MODE_STORY, CameraShootMode.SHOOT_MODE_COMBINE, CameraShootMode.SHOOT_MODE_SPLIT, CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND, CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND, CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND, CameraShootMode.SHOOT_MODE_LIVE_PHOTO});
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void LJJLIIIJILLIZJL(Effect effectStruct, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectStruct, "effectStruct");
        this.l.put(effectId, effectStruct);
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final Object findTemplateById(String templateId, boolean z) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return this.f13999m.get(templateId);
    }

    @Override // X.InterfaceC420390GTq
    public final void Zv0(FetchPortraitScene scene, final CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LoraPortraitFetcherKt.LIZIZ(scene, new C0GFA() { // from class: X.0GIt
            public final /* synthetic */ C0GFA LIZ = null;

            @Override // X.C0GFA
            public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
            }

            @Override // X.C0GFA
            public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                this.LIZIZ.o.setValue(aiPortraitModelListResponse);
            }

            @Override // X.C0GFA
            public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                C0GFA c0gfa = this.LIZ;
                if (c0gfa != null) {
                    c0gfa.onGetLoraMultiPortraitListSuccess(data);
                }
                this.LIZIZ.o.setValue(data);
            }

            @Override // X.C0GFA
            public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                AiPortraitTaskStatusEnum aiPortraitTaskStatusEnumLIZ;
                Integer numValueOf;
                if (aiProfileModelResponse != null) {
                    MutableLiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> mutableLiveData = this.LIZIZ.n;
                    AiPortraitModelStruct model = aiProfileModelResponse.getModel();
                    if (model == null || (aiPortraitTaskStatusEnumLIZ = C417550GIs.LIZ(Integer.valueOf(model.getTaskStatusImpl()))) == null) {
                        aiPortraitTaskStatusEnumLIZ = AiPortraitTaskStatusEnum.AiPortraitFailed;
                    }
                    mutableLiveData.setValue(new Pair<>(aiPortraitTaskStatusEnumLIZ, aiProfileModelResponse));
                    AiPortraitModelStruct model2 = aiProfileModelResponse.getModel();
                    if (model2 != null) {
                        numValueOf = Integer.valueOf(model2.getTaskStatusImpl());
                    } else {
                        numValueOf = null;
                    }
                    int value = AiPortraitTaskStatusEnum.AiPortraitFinished.getValue();
                    if (numValueOf == null || numValueOf.intValue() != value) {
                        int value2 = AiPortraitTaskStatusEnum.AiPortraitFailed.getValue();
                        if (numValueOf == null || numValueOf.intValue() != value2) {
                            return;
                        }
                    }
                    CoroutineScope coroutineScope2 = coroutineScope;
                    if (coroutineScope2 != null) {
                        CoroutineScopeKt.cancel$default(coroutineScope2, null, 1, null);
                        return;
                    }
                    return;
                }
                this.LIZIZ.n.setValue(new Pair<>(AiPortraitTaskStatusEnum.AiPortraitFailed, null));
            }
        });
        if (AiLoraUgcBannerEnableMsgStrategy.LIZ()) {
            ThreadExtensionKt.LIZIZ(AFLambdaS305S0000000_9.get$arr$(846));
        }
        if (AigcUgcFusionMainConfig.LIZ()) {
            ThreadExtensionKt.LIZIZ(AFLambdaS305S0000000_9.get$arr$(847));
        }
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void preloadTemplateStruct(List<String> templateIds, boolean z) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        ArrayList arrayList = new ArrayList();
        for (Object obj : templateIds) {
            if (this.f13999m.get(obj) == null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).pixelPlasticService().fetchPixelPlasticModel(arrayList, z, null, new AnonymousClass1());
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void LJJIIZ(final Function1 onSuccess, String effectId, final Function0 onError) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().fetchAndDownloadEffects(CollectionsKt__CollectionsJVMKt.listOf(effectId), false, new IFetchEffectListListener() { // from class: X.0G9p
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                onError.invoke();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    Effect effect = list2.get(0);
                    InspireLogicComponent inspireLogicComponent = this;
                    Function1<Effect, Unit> function1 = onSuccess;
                    Effect effect2 = effect;
                    inspireLogicComponent.l.put(effect2.getEffectId(), effect2);
                    function1.invoke(effect2);
                    return;
                }
                onError.invoke();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void LLIIIJ(List<String> effectIds, final Function0<Unit> onSuccess, final Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ArrayList arrayList = new ArrayList();
        for (Object obj : effectIds) {
            if (this.l.get(obj) == null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().fetchAndDownloadEffects(arrayList, false, new IFetchEffectListListener() { // from class: X.0G9q
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                onFail.invoke();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                if (list2 != null) {
                    InspireLogicComponent inspireLogicComponent = this;
                    for (Effect effect : list2) {
                        inspireLogicComponent.l.put(effect.getEffectId(), effect);
                    }
                    onSuccess.invoke();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void LLJJIJI(String str, String type, String id, ICategory iCategory, String str2, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        if (InspirationTabAllMaterialsSupportCollection.getEnable() || InspireTabItemUIOptimize.INSTANCE.enableOptimize() || InspirationTabSupportSearch.enable()) {
            C701330RWe.LJJLIIIJ(getShortVideoContext(), str, type, id, iCategory, str2, str3);
        }
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final boolean LLZZJLIL(String str, ICategory iCategory, Effect effect, String str2, String str3, String str4) {
        boolean z;
        if (str == null) {
            return false;
        }
        this.e = true;
        C0GWF c0gwfT0 = t0();
        if (c0gwfT0 != null) {
            InterceptEnterFrom interceptEnterFrom = InterceptEnterFrom.NONE;
            c0gwfT0.ro0();
        }
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) ((InterfaceC419010GOi) objLJII).B41(InterfaceC687510QrC.class);
        if (interfaceC687510QrC == null) {
            return false;
        }
        interfaceC687510QrC.pG(0, CameraShootMode.SHOOT_MODE_QUICK, true);
        C701330RWe.LJJLIIIJ(getShortVideoContext(), str2, String.valueOf(InspirationMaterialType.Effect.getType()), str, iCategory, str3, str4);
        Effect effect2 = effect;
        getShortVideoContext().L1 = new RecordPresetResource(str, effect2, null, null, null, null, null, null, null, null, null, null);
        C0RHL c0rhl = (C0RHL) findReadyComponent(this, C0RHL.class);
        if (c0rhl != null) {
            if (effect2 == null) {
                effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                effect2.setEffect_id(str);
                effect2.setEffectId(str);
            }
            c0rhl.J90(effect2);
            if (c0rhl.a51() == null) {
                c0rhl.b7(false);
                z = true;
            } else {
                RecordPresetResourceLoader recordPresetResourceLoaderA51 = c0rhl.a51();
                z = true;
                if (recordPresetResourceLoaderA51 != null) {
                    recordPresetResourceLoaderA51.LJJIII(true);
                }
                RecordPresetResourceLoader recordPresetResourceLoaderA512 = c0rhl.a51();
                if (recordPresetResourceLoaderA512 != null) {
                    RecordPresetResource recordPresetResource = getShortVideoContext().L1;
                    Intrinsics.checkNotNullExpressionValue(recordPresetResource, "recordPresetResource");
                    recordPresetResourceLoaderA512.LJJIIJZLJL(recordPresetResource);
                }
            }
        } else {
            z = true;
        }
        s0(false);
        return z;
    }
}
