package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance;

import X.AbstractC2274651Dts;
import X.C0SI3;
import X.C0TSE;
import X.C0U93;
import X.C0UA6;
import X.C0UAC;
import X.C0UCM;
import X.C1098190eZi;
import X.C1246804nX;
import X.C1374920lm3;
import X.C1G59;
import X.C418540GMn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C741260Svh;
import X.C767150TwM;
import X.C768780Tyz;
import X.C772170UAq;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC717540RyX;
import X.InterfaceC730710Seg;
import X.InterfaceC731710SgI;
import X.InterfaceC767530Twy;
import X.InterfaceC771620U8n;
import Y.AObjectS288S0100000_18;
import Y.AObjectS352S0200000_18;
import Y.AObserverS248S0100000_18;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideUIComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.EditorFeature;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS8S0220000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniSlideEntranceComponent extends UIStateComponent<C0UA6, C772170UAq, C1246804nX> implements C0UA6, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13323m;
    public final C680150QfK n;
    public boolean o;
    public boolean p;
    public final HashSet<EditSlideSlipBottomStickerApi.HidePointEntranceReason> q;
    public final String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13324t;
    public final Function0<C772170UAq> u;
    public final Function0<C1246804nX> v;
    public final Lazy w;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C772170UAq> getDefaultStates() {
        return this.u;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.r;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1246804nX> getSceneActions() {
        return this.v;
    }

    public final InterfaceC767530Twy A0() {
        return (InterfaceC767530Twy) this.f13323m.getValue(this, x[11]);
    }

    @Override // X.C0UA6
    public final void W() {
        t0().LLJJJ(s0());
    }

    public final CreationData getCreationData() {
        return (CreationData) this.n.getValue(this, x[12]);
    }

    @Override // X.C0UA6
    public final boolean s8() {
        return ((InfiniGeneralGesture) this.w.getValue()).LJ;
    }

    public final InfiniSlideEntranceScene t0() {
        return (InfiniSlideEntranceScene) this.f13324t.getValue();
    }

    public final InterfaceC771620U8n u0() {
        return (InterfaceC771620U8n) this.h.getValue(this, x[5]);
    }

    public final C0UAC x0() {
        return (C0UAC) this.k.getValue(this, x[9]);
    }

    public final InfiniSlideUIComponent z0() {
        return (InfiniSlideUIComponent) this.j.getValue(this, x[8]);
    }

    @Override // X.C0UA6
    public final boolean Nd() {
        View view;
        if (!this.a.isShowing(t0()) || (view = t0().g) == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InfiniGesturesApi) this.e.getValue(this, x[1])).wd1((C741260Svh) this.w.getValue());
    }

    public final void hide() {
        if (this.a.isAdded(t0())) {
            setState(AFLambdaS375S0000000_18.get$arr$(223));
            this.a.hide(t0());
        }
    }

    public final SlideEntranceViewType s0() {
        Creation creation;
        ComposerFeature composerFeature;
        EditorFeature editorFeature;
        if (C0SI3.LIZIZ(getCreationData()) && ((CreationReviewerExtKt.LLZZLLIL(getCreationData()) || (!CreationReviewerExtKt.LLZZLLIL(getCreationData()) && (CreateEnableImageDynamic.LIZ() || C767150TwM.LIZLLL(getCreationData())))) && !CreationReviewerExtKt.j0(getCreationData()) && ((creation = getCreationData().getCreation()) == null || (composerFeature = creation.getComposerFeature()) == null || (editorFeature = composerFeature.getEditorFeature()) == null || !Intrinsics.areEqual(editorFeature.getAutoDisplayEditorPreview(), Boolean.TRUE)))) {
            if (!CreationReviewerExtKt.H(getCreationData()) && !CreationReviewerExtKt.A(getCreationData())) {
                return SlideEntranceViewType.POINT_VIEW;
            }
            return SlideEntranceViewType.IMAGE_TEMPLATE_ENTRANCE;
        }
        return SlideEntranceViewType.NONE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "infiniFilterApi", "getInfiniFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "slideEffectGuideApi", "getSlideEffectGuideApi()Lcom/ss/android/ugc/aweme/tools/infini/guide/InfiniUserGuideApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "infiniBottomBarApi", "getInfiniBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "infiniImageTemplateApi", "getInfiniImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "slideUIComponent", "getSlideUIComponent()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/business/InfiniSlideUIComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "slideLogicApi", "getSlideLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/BaseSlideLogicApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "brushApi", "getBrushApi()Lcom/ss/android/ugc/aweme/brush/BrushApiComponent;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniSlideEntranceComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl13);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
    }

    @Override // X.C0UA6
    public final void R2() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        if (!this.q.isEmpty()) {
            C1098190eZi tag = C1098190eZi.LIZIZ;
            HashSet<EditSlideSlipBottomStickerApi.HidePointEntranceReason> hashSet = this.q;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            Iterator<EditSlideSlipBottomStickerApi.HidePointEntranceReason> it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().name());
            }
            arrayList.toString();
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            return;
        }
        if (CreationReviewerExtKt.LLLLLJLJLL(getCreationData()) || CreationReviewerExtKt.LLLZ(getCreationData()) || !this.p || !CreationReviewerExtKt.LLZZLLIL(getCreationData())) {
            return;
        }
        if (!this.a.isAdded(t0())) {
            this.a.add(this.c, t0(), "InfiniSlideEntranceScene");
        } else {
            this.a.show(t0());
        }
        if (t0().g == null) {
            t0().LLJJJ(s0());
        }
        Effect effectIi0 = x0().Ii0();
        if (effectIi0 == null) {
            InfiniEditEffectData editPageEffectData = ((InfiniWindowsPreviewApi) this.d.getValue(this, x[0])).r5().getData().getEditPageEffectData();
            if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                effectIi0 = editPageSlideEffectMobModel.getEffect();
            } else {
                effectIi0 = null;
            }
        }
        B0(effectIi0, true, false);
        setState(AFLambdaS375S0000000_18.get$arr$(225));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean zBooleanValue;
        Object value;
        MutableLiveData mutableLiveDataRR0;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LJ;
        MutableLiveData mutableLiveDataRR02;
        MutableLiveData mutableLiveDataRR03;
        Boolean bool;
        super.onCreate();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InterfaceC771620U8n interfaceC771620U8nU0 = u0();
        if (interfaceC771620U8nU0 != null && (mutableLiveDataRR03 = interfaceC771620U8nU0.rR0()) != null && (bool = (Boolean) mutableLiveDataRR03.getValue()) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        booleanRef.element = zBooleanValue;
        InterfaceC771620U8n interfaceC771620U8nU02 = u0();
        if (interfaceC771620U8nU02 != null && (mutableLiveDataRR02 = interfaceC771620U8nU02.rR0()) != null) {
            mutableLiveDataRR02.observe(this, new AObjectS352S0200000_18(booleanRef, this, 4));
        }
        InterfaceC767530Twy interfaceC767530TwyA0 = A0();
        if (interfaceC767530TwyA0 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyA0)) != null && (c1374920lm3LJ = c0u93LIZLLL.LJ()) != null) {
            C768780Tyz.LIZ(c1374920lm3LJ, this, new AObserverS248S0100000_18(this, 6));
        }
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = x;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).Ph().observe(this, new AObjectS288S0100000_18(this, 82));
        z0().r.observe(this, new AObjectS288S0100000_18(this, 83));
        x0().jw().observe(this, new AObjectS288S0100000_18(this, 84));
        x0().BQ().observe(this, new AObjectS288S0100000_18(this, 85));
        ((InfiniGesturesApi) this.e.getValue(this, kPropertyArr[1])).NG((C741260Svh) this.w.getValue());
        InterfaceC771620U8n interfaceC771620U8nU03 = u0();
        if (interfaceC771620U8nU03 != null && (mutableLiveDataRR0 = interfaceC771620U8nU03.rR0()) != null) {
            value = mutableLiveDataRR0.getValue();
        } else {
            value = null;
        }
        if ((Intrinsics.areEqual(value, Boolean.FALSE) || value == null) && !CreationReviewerExtKt.z(getCreationData())) {
            R2();
        }
    }

    @Override // X.C0UA6
    public final void LLJJ(boolean z) {
        ((InfiniGeneralGesture) this.w.getValue()).LJ = z;
    }

    @Override // X.C0UA6
    public final void v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.q.remove(reason);
    }

    @Override // X.C0UA6
    public final void J2(boolean z) {
        float f;
        View view = t0().g;
        if (view != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view.setAlpha(f);
            this.s = z;
        }
    }

    @Override // X.C0UA6
    public final void LLLLII(EditSlideSlipBottomStickerApi.HidePointEntranceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.q.add(reason);
        setState(AFLambdaS375S0000000_18.get$arr$(224));
    }

    @Override // X.C0UA6
    public final boolean Lh(Effect effect) {
        String id;
        View view;
        if (!CreationReviewerExtKt.H(getCreationData()) && !CreationReviewerExtKt.A(getCreationData()) && t0().g != null) {
            if (Intrinsics.areEqual(t0().g, this.a.findViewById(R.id.lmv)) && (view = t0().g) != null && view.getVisibility() == 0) {
                return true;
            }
            if (effect != null) {
                id = GenericEffectPanelModelKt.getId(effect);
            } else {
                id = null;
            }
            if (StringExtKt.isNotNullOrEmpty(id)) {
                return true;
            }
        }
        return false;
    }

    public InfiniSlideEntranceComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.lr4;
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC771620U8n.class);
        C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.j = C680170QfM.LIZ(diContainer, InfiniSlideUIComponent.class);
        this.k = C680170QfM.LIZ(diContainer, C0UAC.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC717540RyX.class);
        this.f13323m = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.n = C680170QfM.LIZ(diContainer, CreationData.class);
        this.p = true;
        this.q = new HashSet<>();
        this.r = "InfiniSlideEntranceComponent";
        this.s = true;
        this.f13324t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 626));
        this.u = AFLambdaS316S0000000_18.get$arr$(606);
        this.v = new ALambdaS849S0100000_18(this, 628);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 348));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(Effect effect, boolean z, boolean z2) {
        T name;
        T tFirstOrNull;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateCover cKGenericTemplateCover;
        CKGenericTemplateCover cKGenericTemplateCover2;
        String url;
        UrlModel iconUrl;
        List<String> urlList;
        if (!CreationReviewerExtKt.H(getCreationData()) && !CreationReviewerExtKt.A(getCreationData()) && t0().g != null) {
            if ((effect != null && C418540GMn.LIZJ(effect)) || Intrinsics.areEqual(z0().q.getValue(), Boolean.TRUE)) {
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            T url2 = 0;
            url2 = 0;
            if (effect != null) {
                name = effect.getName();
            } else {
                name = 0;
            }
            objectRef.element = name;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (effect != null && (iconUrl = effect.getIconUrl()) != null && (urlList = iconUrl.getUrlList()) != null) {
                tFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                tFirstOrNull = 0;
            }
            objectRef2.element = tFirstOrNull;
            if (GenericTemplateExtKt.isGenericTemplate(effect) && effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                String title = genericTemplateModel.getTitle();
                T desc = title;
                if (title == null) {
                    desc = genericTemplateModel.getDesc();
                }
                objectRef.element = desc;
                HashMap<String, CKGenericTemplateCover> cover_map = genericTemplateModel.getCover_map();
                if (cover_map != null && (cKGenericTemplateCover2 = cover_map.get("icon")) != null && (url = cKGenericTemplateCover2.getUrl()) != null && url.length() != 0 && EditGenericEffectPanelEnable.LIZ()) {
                    url2 = url;
                } else {
                    HashMap<String, CKGenericTemplateCover> cover_map2 = genericTemplateModel.getCover_map();
                    if (cover_map2 != null && (cKGenericTemplateCover = cover_map2.get("cover")) != null) {
                        url2 = cKGenericTemplateCover.getUrl();
                    }
                }
                objectRef2.element = url2;
            }
            setState(new ALambdaS8S0220000_18(z, (boolean) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<String>) z2, true));
        }
    }
}
