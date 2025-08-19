package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.AbstractC2274651Dts;
import X.C0G48;
import X.C0GDR;
import X.C0GQU;
import X.C0GR1;
import X.C0GR9;
import X.C0GV2;
import X.C0GV4;
import X.C0GV6;
import X.C0GV8;
import X.C0GV9;
import X.C0GVC;
import X.C0GVN;
import X.C421110GWk;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.AICreationPreloadSwitch;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelComponent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationMobHelper;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS11S0401000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AICreationCreatePanelComponent extends UIStateComponent<C0GVC, C0GV9, C0GV2> implements C0GVC, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final Lazy e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C0GV4> f12227m;
    public final MutableLiveData<List<C421110GWk>> n;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GV9> getDefaultStates() {
        return new ALambdaS840S0100000_9(this, 93);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GV2> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 97);
    }

    public final C0GV8 u0() {
        return (C0GV8) this.i.getValue(this, o[4]);
    }

    public final C0GDR x0() {
        return (C0GDR) this.f.getValue(this, o[1]);
    }

    public final C0GQU z0() {
        return (C0GQU) this.g.getValue(this, o[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(this.b, (Scene) this.e.getValue(), "AICreationCreatePanel");
        s0();
    }

    public final void s0() {
        EffectPlatform effectPlatform;
        setState(AFLambdaS362S0000000_9.get$arr$(214));
        EffectManager effectManager = x0().getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            effectPlatform.LIZIZ("huafeng", "template", 1, null, new IEffectPlatformBaseListener<Boolean>() { // from class: X.0GV1
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(Boolean bool) {
                    EffectPlatform effectPlatform2;
                    if (bool.booleanValue()) {
                        this.LIZ.t0();
                        return;
                    }
                    final AICreationCreatePanelComponent aICreationCreatePanelComponent = this.LIZ;
                    aICreationCreatePanelComponent.getClass();
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    EffectManager effectManager2 = aICreationCreatePanelComponent.x0().getEffectManager();
                    if (effectManager2 == null || (effectPlatform2 = effectManager2.getEffectPlatform()) == null) {
                        return;
                    }
                    effectPlatform2.LJFF("huafeng", "template", 0, 0, 0, "0", new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.0GV0
                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(CategoryPageModel categoryPageModel) {
                            String version;
                            CategoryPageModel response = categoryPageModel;
                            Intrinsics.checkNotNullParameter(response, "response");
                            aICreationCreatePanelComponent.setState(new ALambdaS893S0100000_9(response, 311));
                            List<Effect> category_effects = null;
                            AICreationMobHelper.LIZIZ(true, System.currentTimeMillis() - jCurrentTimeMillis, true, null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[wanglinpei][fetchFromCache] onSuccess: ");
                            CategoryEffectModel category_effects2 = response.getCategory_effects();
                            if (category_effects2 != null) {
                                category_effects = category_effects2.getCategory_effects();
                            }
                            sb.append(category_effects);
                            StringBuilderCache.release(sb);
                            aICreationCreatePanelComponent.getClass();
                            AICreationCreatePanelComponent.A0(response);
                            AICreationCreatePanelComponent aICreationCreatePanelComponent2 = aICreationCreatePanelComponent;
                            CategoryEffectModel category_effects3 = response.getCategory_effects();
                            if (category_effects3 == null || (version = category_effects3.getVersion()) == null) {
                                version = "";
                            }
                            aICreationCreatePanelComponent2.l = version;
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            aICreationCreatePanelComponent.t0();
                        }
                    });
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(Boolean bool, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    this.LIZ.t0();
                }
            });
        }
    }

    public final void t0() {
        EffectPlatform effectPlatform;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EffectManager effectManager = x0().getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            effectPlatform.LJ("huafeng", "template", 0, 0, 0, this.l, null, new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.0GUz
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    String version;
                    CategoryPageModel response = categoryPageModel;
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.LIZ.setState(new ALambdaS893S0100000_9(response, 312));
                    List<Effect> category_effects = null;
                    AICreationMobHelper.LIZIZ(true, System.currentTimeMillis() - jCurrentTimeMillis, false, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[wanglinpei][fetch] onSuccess: ");
                    CategoryEffectModel category_effects2 = response.getCategory_effects();
                    if (category_effects2 != null) {
                        category_effects = category_effects2.getCategory_effects();
                    }
                    sb.append(category_effects);
                    StringBuilderCache.release(sb);
                    this.LIZ.getClass();
                    AICreationCreatePanelComponent.A0(response);
                    AICreationCreatePanelComponent aICreationCreatePanelComponent = this.LIZ;
                    CategoryEffectModel category_effects3 = response.getCategory_effects();
                    if (category_effects3 == null || (version = category_effects3.getVersion()) == null) {
                        version = "";
                    }
                    aICreationCreatePanelComponent.l = version;
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    this.LIZ.setState(AFLambdaS362S0000000_9.get$arr$(215));
                    AICreationMobHelper.LIZIZ(false, System.currentTimeMillis() - jCurrentTimeMillis, false, Integer.valueOf(exception.LIZ));
                }
            });
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationCreatePanelComponent.class, "lifecycleOwner", "getLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AICreationCreatePanelComponent.class, "effectPlatform", "getEffectPlatform()Lcom/ss/android/ugc/tools/effectplatform/api/IEffectPlatformPrimitive;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AICreationCreatePanelComponent.class, "mob", "getMob()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationCreateMob;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AICreationCreatePanelComponent.class, "panelConfig", "getPanelConfig()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationPanelConfig;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AICreationCreatePanelComponent.class, "businessRouteParams", "getBusinessRouteParams()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationBusinessRouteParams;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AICreationCreatePanelComponent.class, "addKeywordsPanelApi", "getAddKeywordsPanelApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationAddKeywordsPanelApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AICreationCreatePanelComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl7);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static void A0(CategoryPageModel categoryPageModel) {
        ?? list;
        List<Effect> category_effects;
        CategoryEffectModel category_effects2 = categoryPageModel.getCategory_effects();
        if (category_effects2 != null && (category_effects = category_effects2.getCategory_effects()) != null) {
            list = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(category_effects, 10));
            Iterator it = category_effects.iterator();
            while (it.hasNext()) {
                list.add(new Effect((Effect) it.next()));
            }
        } else {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(list, "list");
        C0G48.LIZIZ = list;
        if (!AICreationPreloadSwitch.LIZ()) {
            return;
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS840S0100000_9(categoryPageModel, 94));
    }

    @Override // X.C0GVC
    public final void Ro0(List<C421110GWk> list, List<C421110GWk> list2) {
        if (Intrinsics.areEqual(list, list2)) {
            return;
        }
        B0(list, list2);
    }

    public AICreationCreatePanelComponent(ObjectContainer diContainer, C0GVN parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.wvs;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, LifecycleOwner.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 96));
        this.f = C680170QfM.LIZ(diContainer, C0GDR.class);
        this.g = C680170QfM.LIZ(diContainer, C0GQU.class);
        this.h = C680170QfM.LIZ(diContainer, C0GR1.class);
        this.i = C680170QfM.LIZ(diContainer, C0GV8.class);
        this.j = C680170QfM.LIZ(diContainer, C0GV6.class);
        this.k = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.l = "";
        this.f12227m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
    }

    public final void B0(List<C421110GWk> list, List<C421110GWk> list2) {
        List<C421110GWk> listEmptyList;
        List<C421110GWk> listEmptyList2;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) getState().LJII);
        if (list != null) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableList.removeAll(listEmptyList);
        if (list2 != null) {
            listEmptyList2 = list2;
        } else {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableList.addAll(listEmptyList2);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C421110GWk) it.next()).LIZIZ);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        Keva keva = C0GR9.LIZ;
        if (keva != null) {
            keva.storeStringArray("custom_keywords", strArr);
        }
        setState(new ALambdaS11S0401000_9(mutableList, (List<C421110GWk>) Random.Default.nextInt(), (int) list, list2, (List<C421110GWk>) this, (AICreationCreatePanelComponent) 0));
    }
}
