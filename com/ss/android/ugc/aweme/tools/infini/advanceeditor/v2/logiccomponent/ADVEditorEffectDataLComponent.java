package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C0GU1;
import X.C0GZV;
import X.C0RSF;
import X.C0RWK;
import X.C1357810lKS;
import X.C431750Gpe;
import X.C680150QfK;
import X.C680170QfM;
import X.C709000Rkl;
import X.InterfaceC1826070xVi;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC691960QyN;
import X.InterfaceC708950Rkg;
import X.InterfaceC725530SRg;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.generic.extension.GenericEffectDataManagerExtKt;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class ADVEditorEffectDataLComponent extends LogicComponent<InterfaceC1826070xVi> implements InterfaceC1826070xVi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy<C0GU1> d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13141m;
    public final Lazy n;
    public final Lazy o;
    public final CompositeDisposable p;
    public final Lazy q;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorEffectDataLComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC1826070xVi
    public final IGenericEffectRepository Il0() {
        return (IGenericEffectRepository) this.e.getValue();
    }

    @Override // X.InterfaceC1826070xVi
    public final BaseStickerModule RM() {
        return (BaseStickerModule) this.n.getValue();
    }

    @Override // X.InterfaceC1826070xVi
    public final IGenericEffectDataManager fp0() {
        return (IGenericEffectDataManager) this.h.getValue();
    }

    @Override // X.InterfaceC1826070xVi
    public final C0GU1 getEffectPlatform() {
        return this.d.getValue();
    }

    @Override // X.InterfaceC1826070xVi
    public final IGenericEffectSource getEffectSource() {
        return (IGenericEffectSource) this.k.getValue();
    }

    @Override // X.InterfaceC1826070xVi
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public final C431750Gpe Vk() {
        return (C431750Gpe) this.f13141m.getValue();
    }

    @Override // X.InterfaceC1826070xVi
    public final C0RWK vQ0() {
        return (C0RWK) this.f.getValue();
    }

    @Override // X.InterfaceC1826070xVi
    public final InterfaceC708950Rkg wd0() {
        return (InterfaceC708950Rkg) this.g.getValue();
    }

    @Override // X.InterfaceC1826070xVi
    public final InterfaceC691960QyN z() {
        return (InterfaceC691960QyN) this.i.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (this.d.isInitialized()) {
            this.d.getValue().destroy();
        }
        this.p.dispose();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorEffectDataLComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorEffectDataLComponent.class, "effectMonitorApi", "getEffectMonitorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectMonitorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorEffectDataLComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        wd0().LIZIZ().observe(this, new C0GZV(new ALambdaS920S0100000_36(this, 515)));
        getEffectSource().LJ(true, false).observe(this, new C0GZV(new ALambdaS920S0100000_36(this, 516)));
    }

    @Override // X.InterfaceC1826070xVi
    public final void Df0(Function5<? super Long, ? super Long, ? super String, ? super Effect, ? super Boolean, Integer> setSticker) {
        Intrinsics.checkNotNullParameter(setSticker, "setSticker");
        C0RSF c0rsf = (C0RSF) this.o.getValue();
        c0rsf.getClass();
        c0rsf.LIZ = setSticker;
    }

    @Override // X.InterfaceC1826070xVi
    public final boolean nC0(GenericEffectPanelModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Effect effect = GenericEffectPanelModelKt.getEffect(model);
        if (effect == null) {
            return true;
        }
        return ((EffectFilterRegistry) this.q.getValue()).LIZ(effect);
    }

    @Override // X.InterfaceC1826070xVi
    public final boolean x4(Effect effect) {
        if (effect == null || (effect instanceof GenericTemplate)) {
            return false;
        }
        return IStickerDownloader.DefaultImpls.checkEffectDownloaded$default((C1357810lKS) this.l.getValue(), effect, false, false, 6, null);
    }

    public ADVEditorEffectDataLComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC725530SRg.class);
        C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(705));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 806));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 308));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 981));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 306));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 982));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(613));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 309));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 305));
        this.f13141m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 307));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 885));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 980));
        this.p = new CompositeDisposable();
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 397));
    }

    @Override // X.InterfaceC1826070xVi
    public final List<Effect> WQ(C709000Rkl<GenericEffectPanelModel> request) {
        Effect effect;
        Intrinsics.checkNotNullParameter(request, "request");
        int i = request.LIZIZ;
        int i2 = request.LIZJ;
        int i3 = fp0().getConfigure().LJ;
        List<GenericEffectCategoryModel> categoryList = fp0().getCategoryList();
        if (categoryList == null) {
            categoryList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (i2 > 0 && categoryList.size() > i2) {
            Long id = categoryList.get(i2).getId();
            if (id != null) {
                List<GenericEffectPanelModel> panelListInfo = fp0().getPanelListInfo(String.valueOf(id.longValue()));
                if (panelListInfo != null && !panelListInfo.isEmpty()) {
                    ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
                    Effect effect2 = null;
                    if (i3 == 1) {
                        GenericEffectPanelModel genericEffectPanelModelFindFirstNotDownload = GenericEffectDataManagerExtKt.findFirstNotDownload(fp0(), panelListInfo, i, aLambdaS920S0100000_36);
                        if (genericEffectPanelModelFindFirstNotDownload != null) {
                            effect2 = GenericEffectPanelModelKt.getEffect(genericEffectPanelModelFindFirstNotDownload);
                        }
                        return CollectionsKt__CollectionsJVMKt.listOf(effect2);
                    }
                    List<GenericEffectPanelModel> listFindNextNCountNotDownload = GenericEffectDataManagerExtKt.findNextNCountNotDownload(fp0(), panelListInfo, i, i3, aLambdaS920S0100000_36);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFindNextNCountNotDownload, 10));
                    for (GenericEffectPanelModel genericEffectPanelModel : listFindNextNCountNotDownload) {
                        if (genericEffectPanelModel != null) {
                            effect = GenericEffectPanelModelKt.getEffect(genericEffectPanelModel);
                        } else {
                            effect = null;
                        }
                        arrayList.add(effect);
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
