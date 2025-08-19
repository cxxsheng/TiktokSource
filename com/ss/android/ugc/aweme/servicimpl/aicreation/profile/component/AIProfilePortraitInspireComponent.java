package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C0GWO;
import X.C1343360kx9;
import X.C2268221DjV;
import X.C418540GMn;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1343590kxW;
import X.InterfaceC383470Ety;
import X.InterfaceC419100GOr;
import X.InterfaceC420390GTq;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitInspireComponent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes2.dex */
public final class AIProfilePortraitInspireComponent extends LogicComponent<InterfaceC420390GTq> implements InterfaceC420390GTq, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final AIProfilePortraitInspireComponent e;
    public final ConcurrentHashMap<String, Effect> f;
    public final ConcurrentHashMap<String, CKGenericTemplateModel> g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.InterfaceC420390GTq
    public final boolean DY0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void LLJJIJI(String str, String type, String id, ICategory iCategory, String str2, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // X.InterfaceC420390GTq
    public final void MQ0() {
    }

    @Override // X.InterfaceC420390GTq
    public final String X61() {
        return "";
    }

    @Override // X.InterfaceC420390GTq
    public final void Zv0(FetchPortraitScene scene, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void backToInspire() {
    }

    @Override // X.InterfaceC420390GTq
    public final void hX0() {
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void preloadTemplateStruct(List<String> templateIds, boolean z) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
    }

    @Override // X.InterfaceC420390GTq
    public final void v60() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC420390GTq
    public final List<InspireCategory> F20() {
        return new ArrayList();
    }

    @Override // X.InterfaceC420390GTq
    public final C0GWO Ea0() {
        return (C0GWO) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final AiPortraitModelListResponse LLJJIJIIJIL() {
        return gO0().getValue();
    }

    @Override // X.InterfaceC420390GTq
    public final InspireRVFetcher lB() {
        return (InspireRVFetcher) this.h.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C2268221DjV.LIZ().LJJJJLI().updateInspireLogic(this);
    }

    @Override // X.InterfaceC420390GTq
    public final LiveData<AiPortraitModelListResponse> gO0() {
        return ((InterfaceC419100GOr) this.d.getValue(this, j[2])).T3();
    }

    @Override // X.InterfaceC420390GTq
    public final String getCreationId() {
        String str = ((ShortVideoContext) this.c.getValue(this, j[1])).F;
        Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
        return str;
    }

    @Override // X.InterfaceC420390GTq
    public final LiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> i50() {
        return ((InterfaceC419100GOr) this.d.getValue(this, j[2])).NQ0();
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final AiProfileModelResponse p0() {
        Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> value = i50().getValue();
        if (value != null) {
            return value.getSecond();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIProfilePortraitInspireComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIProfilePortraitInspireComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIProfilePortraitInspireComponent.class, "aiProfilePortraitRootApi", "getAiProfilePortraitRootApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/component/AIProfilePortraitRootApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C2268221DjV.LIZ().LJJJJLI().updateInspireLogic(null);
        C2268221DjV.LIZ().LJJJJLI().clearCoverCache();
        this.f.clear();
        this.g.clear();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().clearListener();
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final Effect findEffectById(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return this.f.get(effectId);
    }

    public AIProfilePortraitInspireComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, Activity.class);
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC419100GOr.class);
        this.e = this;
        this.f = new ConcurrentHashMap<>();
        this.g = new ConcurrentHashMap<>();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 165));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(493));
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void LJJLIIIJILLIZJL(Effect effectStruct, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectStruct, "effectStruct");
        this.f.put(effectId, effectStruct);
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final Object findTemplateById(String templateId, boolean z) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return this.g.get(templateId);
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final void LJJIIZ(final Function1 onSuccess, String effectId, final Function0 onError) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().fetchAndDownloadEffects(CollectionsKt__CollectionsJVMKt.listOf(effectId), false, new IFetchEffectListListener() { // from class: X.0GW7
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                onError.invoke();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    Effect effect = list2.get(0);
                    AIProfilePortraitInspireComponent aIProfilePortraitInspireComponent = this;
                    Function1<Effect, Unit> function1 = onSuccess;
                    Effect effect2 = effect;
                    aIProfilePortraitInspireComponent.f.put(effect2.getEffectId(), effect2);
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
            if (this.f.get(obj) == null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().fetchAndDownloadEffects(arrayList, false, new IFetchEffectListListener() { // from class: X.0GW8
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                onFail.invoke();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                if (list2 != null) {
                    AIProfilePortraitInspireComponent aIProfilePortraitInspireComponent = this;
                    for (Effect effect : list2) {
                        aIProfilePortraitInspireComponent.f.put(effect.getEffectId(), effect);
                    }
                    onSuccess.invoke();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.inspire.InspireLogicApi
    public final boolean LLZZJLIL(String str, ICategory iCategory, Effect effect, String str2, String str3, String str4) {
        boolean z;
        if (str == null) {
            return false;
        }
        Context context = (Context) this.b.getValue(this, j[0]);
        if (effect != null && (C418540GMn.LJJIJLIJ(effect) || C418540GMn.LJJJIL(effect))) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ToolsDetailServiceImpl.LJJIJIIJI().LJIILJJIL(context, "prop_page")) {
            C1343360kx9 c1343360kx9LJIILL = ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILL(context, "lora_ai_main_page", null);
            c1343360kx9LJIILL.LJJJJLL = z;
            c1343360kx9LJIILL.LJIILIIL = "prop_auto";
            c1343360kx9LJIILL.LJJJ = "lora_ai_main_page";
            c1343360kx9LJIILL.LJIILJJIL = "lora_ai_main_page";
            c1343360kx9LJIILL.LJIJI = new InterfaceC1343590kxW() { // from class: X.0GWC
                @Override // X.InterfaceC1343590kxW
                public final void LIZ(Effect effect2, String str5) {
                }
            };
            c1343360kx9LJIILL.LJJIIJZLJL(CollectionsKt__CollectionsKt.arrayListOf(str));
        }
        return true;
    }
}
