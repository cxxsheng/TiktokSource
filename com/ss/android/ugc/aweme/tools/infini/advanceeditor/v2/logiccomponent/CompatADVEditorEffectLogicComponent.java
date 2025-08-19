package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C0GU1;
import X.C0SRW;
import X.C0SRX;
import X.C0U8H;
import X.C0UD2;
import X.C189300hM;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1826070xVi;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725530SRg;
import Y.AObjectS287S0100000_17;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.editor.AdvancedEditorComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes10.dex */
public final class CompatADVEditorEffectLogicComponent extends LogicComponent<C0SRW> implements C0SRW, InterfaceC680210QfQ, InterfaceC1882870yzK, C0UD2 {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final CompositeDisposable f;
    public boolean g;
    public boolean h;
    public final C694510R5y<Pair<Effect, Integer>> i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "CompatADVEditorEffectLogicComponent";
    }

    @Override // X.C0UD2
    public final void j0() {
    }

    @Override // X.C0SRW
    public final C694510R5y cK0() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, j[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f.dispose();
    }

    public final InterfaceC1826070xVi s0() {
        return (InterfaceC1826070xVi) this.c.getValue(this, j[1]);
    }

    @Override // X.C0SRW
    public final void Bi0() {
        if (this.g) {
            return;
        }
        this.g = true;
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CompatADVEditorEffectLogicComponent$preloadADVEffectData$1(this, null), 2, null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ik().PP0().observe(this, new AObjectS287S0100000_17(this, 62));
    }

    @Override // X.C0SRW
    public final void Gk() {
        C0SRW.I1.getClass();
        Effect effect = C0SRX.LIZIZ;
        if (effect != null && s0().vQ0().LIZ(effect)) {
            return;
        }
        C0GU1 effectPlatform = s0().getEffectPlatform();
        Intrinsics.areEqual(C189300hM.LIZ(), "");
        effectPlatform.LIZJ(CollectionsKt__CollectionsJVMKt.listOf("102373295"), true, null, new IFetchEffectListListener() { // from class: X.0SRa
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                C1G59.LJII(C718060RzN.LIZIZ, "effect", "[fetchAPJSDraft] fail msg:");
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                Effect effect2;
                List<Effect> list2 = list;
                if (list2 != null && (effect2 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    C0SRW.I1.getClass();
                    C0SRX.LIZIZ = effect2;
                }
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CompatADVEditorEffectLogicComponent.class, "effectMonitorApi", "getEffectMonitorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectMonitorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CompatADVEditorEffectLogicComponent.class, "effectDataApi", "getEffectDataApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectDataApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CompatADVEditorEffectLogicComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CompatADVEditorEffectLogicComponent.class, "slideSlipBottomStickerComponent", "getSlideSlipBottomStickerComponent()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/InfiniSlideSlipBottomStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CompatADVEditorEffectLogicComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CompatADVEditorEffectLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public CompatADVEditorEffectLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC725530SRg.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1826070xVi.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZIZ(diContainer, InfiniSlideSlipBottomStickerComponent.class);
        C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = new CompositeDisposable();
        this.i = new C694510R5y<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // X.C0UD2
    public final void LLLIZZ(InfiniComposer composer) {
        AdvancedEditorComposer advancedEditComposer;
        String advEffectIdStr;
        ?? ListOf;
        Intrinsics.checkNotNullParameter(composer, "composer");
        PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) composer.getPacks());
        if (packComposer != null && (advancedEditComposer = packComposer.getAdvancedEditComposer()) != null && (advEffectIdStr = advancedEditComposer.getAdvEffectIdStr()) != null && advEffectIdStr.length() != 0) {
            if (StringsKt__StringsKt.contains$default((CharSequence) advEffectIdStr, ',', false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) advEffectIdStr).toString(), new char[]{','}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                }
                ListOf = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        ListOf.add(next);
                    }
                }
            } else {
                ListOf = CollectionsKt__CollectionsJVMKt.listOf(advEffectIdStr);
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getMain().getImmediate(), null, new CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1(ListOf, this, null), 2, null);
        }
    }
}
