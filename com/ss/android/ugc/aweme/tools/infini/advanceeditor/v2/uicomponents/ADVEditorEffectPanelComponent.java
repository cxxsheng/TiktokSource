package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC2274651Dts;
import X.C0RVP;
import X.C0SP2;
import X.C0SPD;
import X.C0SPE;
import X.C0SPH;
import X.C0SRO;
import X.C0SRW;
import X.C1825520xUp;
import X.C1826050xVg;
import X.C1826210xVw;
import X.C1827300xXh;
import X.C1G59;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C700680RTr;
import X.C718060RzN;
import X.InterfaceC1826070xVi;
import X.InterfaceC1882870yzK;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC724950SPa;
import X.InterfaceC725170SPw;
import X.InterfaceC725530SRg;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.ADVEditorEffectPanelScene;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.EffectPanelMode;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class ADVEditorEffectPanelComponent extends UISlotComponent<C0SRO, ADVEditorEffectPanelScene, C1826210xVw, GenericEffectPanelActions> implements C0SRO, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] F;
    public final Function0<GenericEffectPanelActions> A;
    public final String B;
    public final Function0<ADVEditorEffectPanelScene> C;
    public final MutableLiveData<PanelStatus> D;
    public C700680RTr E;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13155m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final Lazy q;
    public final Set<Effect> r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13156t;
    public final Lazy u;
    public final C1826050xVg v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Function0<C1826210xVw> z;

    @Override // X.C0SRO
    public final C700680RTr LLJZ() {
        return this.E;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1826210xVw> getDefaultStates() {
        return this.z;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.B;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<GenericEffectPanelActions> getSceneActions() {
        return this.A;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ADVEditorEffectPanelScene> getSceneInstance() {
        return this.C;
    }

    @Override // X.C0SRO
    public final LiveData getShowStatus() {
        return this.D;
    }

    public final InterfaceC725530SRg A0() {
        return (InterfaceC725530SRg) this.l.getValue(this, F[8]);
    }

    public final AppCompatActivity getActivity() {
        return (AppCompatActivity) this.d.getValue(this, F[0]);
    }

    public final C0SPE t0() {
        return (C0SPE) this.j.getValue(this, F[6]);
    }

    public final InterfaceC724950SPa u0() {
        return (InterfaceC724950SPa) this.k.getValue(this, F[7]);
    }

    public final InterfaceC1826070xVi x0() {
        return (InterfaceC1826070xVi) this.h.getValue(this, F[4]);
    }

    public final InterfaceC725170SPw z0() {
        return (InterfaceC725170SPw) this.i.getValue(this, F[5]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        Scene sceneFindSceneByTag = this.a.findSceneByTag("ADVEditorEffectPanelComponent");
        if (sceneFindSceneByTag != null) {
            this.a.remove(sceneFindSceneByTag);
        }
        if (this.c.LIZLLL(InterfaceC1826070xVi.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC1826070xVi.class, new ALambdaS920S0100000_36(this, 525));
        }
    }

    @Override // X.C0SRO
    public final void t50() throws Resources.NotFoundException {
        if (!this.a.isAdded((Scene) this.s.getValue())) {
            this.a.add(this.b, (Scene) this.s.getValue(), "ADVEditorEffectPanelComponent");
        }
    }

    public final int s0() throws Resources.NotFoundException {
        int iDip2Px;
        C680150QfK c680150QfK = this.f13155m;
        KProperty<?>[] kPropertyArr = F;
        int iOe = ((C0SPH) c680150QfK.getValue(this, kPropertyArr[9])).Oe() + ((C0SPH) this.f13155m.getValue(this, kPropertyArr[9])).dc();
        try {
            iDip2Px = getActivity().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700ea);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorEffectPanelComponent", "calculateBottomPanelHeight", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px = (int) UIUtils.dip2Px(48.0f);
        }
        return iOe - iDip2Px;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        Object objCreateFailure;
        super.onDestroy();
        C1G59.LJIILJJIL(C718060RzN.LIZIZ, "effect", "[ADVEditorEffectPanelComponent] onDestroy");
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        try {
            List<Fragment> fragments = supportFragmentManager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : fragments) {
                if (obj instanceof C1825520xUp) {
                    arrayList.add(obj);
                }
            }
            C1G59.LJIILJJIL(C718060RzN.LIZIZ, "effect", "[ADVEditorEffectPanelComponent] onDestroy effect fragment counts:" + arrayList.size());
            if (!arrayList.isEmpty()) {
                ADVEditorSupportEffect.LIZ.getClass();
                if (ADVEditorSupportEffect.LIZ().LJ()) {
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        fragmentTransactionBeginTransaction.remove((C1825520xUp) it.next());
                    }
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorEffectPanelComponent", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1G59.LJIIIIZZ(C718060RzN.LIZIZ, "effect", thM1869exceptionOrNullimpl);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "activity", "getActivity()Landroidx/appcompat/app/AppCompatActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "effectDataApi", "getEffectDataApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectDataApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "effectLogicApi", "getEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "advanceTrackApi", "getAdvanceTrackApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorBottomBarAPIV2;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "effectMonitorApi", "getEffectMonitorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectMonitorApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "consoleAPI", "getConsoleAPI()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorConsoleAPI;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "advNavigationBar", "getAdvNavigationBar()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorNavigationBarAPI;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "advPreviewApi", "getAdvPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorPreviewAPI;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(ADVEditorEffectPanelComponent.class, "compatEffectLogicApi", "getCompatEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/CompatADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        F = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
    }

    public final void B0(EffectPanelMode effectPanelMode) {
        setState(new ALambdaS920S0100000_36(effectPanelMode, 528));
        x0().fp0().setEffectIconClickTime(System.currentTimeMillis());
        show();
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = F;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[3])).zo0().LIZIZ((InterfaceC429660GmH) this.w.getValue());
        ((ADVEditorNavigationBarAPI) this.n.getValue(this, kPropertyArr[11])).Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom.EFFECT_PANEL, false);
        this.D.setValue(PanelStatus.SHOW);
        C0SPE c0speT0 = t0();
        if (c0speT0 != null) {
            c0speT0.OO0(false, C1827300xXh.LIZ);
        }
        ((C0SP2) this.o.getValue(this, kPropertyArr[13])).Cm(false);
    }

    public final void we(boolean z) {
        PanelStatus panelStatus;
        setState(AFLambdaS394S0000000_36.get$arr$(157));
        hide();
        C680150QfK c680150QfK = this.n;
        KProperty<?>[] kPropertyArr = F;
        ((ADVEditorNavigationBarAPI) c680150QfK.getValue(this, kPropertyArr[11])).Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom.EFFECT_PANEL, true);
        ((InterfaceC429780GmT) this.g.getValue(this, kPropertyArr[3])).zo0().LIZJ((InterfaceC429660GmH) this.w.getValue());
        this.E = null;
        MutableLiveData<PanelStatus> mutableLiveData = this.D;
        if (z) {
            panelStatus = PanelStatus.SAVE;
        } else {
            panelStatus = PanelStatus.CANCEL;
        }
        mutableLiveData.setValue(panelStatus);
        C0SPE c0speT0 = t0();
        if (c0speT0 != null) {
            c0speT0.OO0(true, C1827300xXh.LIZ);
        }
        ((C0SP2) this.o.getValue(this, kPropertyArr[13])).Cm(true);
        x0().fp0().stickerChanges().useStickerInternal(null);
        x0().fp0().getNeedUpdatePanelList().clear();
        A0().M31().resetData();
    }

    @Override // X.C0SRO
    public final void oY0(int i, String category) {
        Object next;
        Intrinsics.checkNotNullParameter(category, "category");
        B0(EffectPanelMode.ADD_EFFECT);
        ThreadExtensionKt.LIZIZ(new ALambdaS867S0100000_36(this, 896));
        List<GenericEffectCategoryModel> categoryList = x0().fp0().getCategoryList();
        if (categoryList != null) {
            Iterator<T> it = categoryList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((GenericEffectCategoryModel) next).getKey(), category)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            GenericEffectCategoryModel genericEffectCategoryModel = (GenericEffectCategoryModel) next;
            if (genericEffectCategoryModel != null) {
                setState(new ALambdaS135S0101000_36(genericEffectCategoryModel, i, 9));
            }
        }
    }

    @Override // X.C0SRO
    public final void aA(String categoryName, String effectId) {
        GenericEffectPanelModel genericEffectPanelModel;
        Object next;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        B0(EffectPanelMode.REPLACE_EFFECT);
        A0().Qf1().mobPropPanelShow("main_panel", "click_entrance", Boolean.TRUE);
        List<GenericEffectCategoryModel> categoryList = x0().fp0().getCategoryList();
        if (categoryList != null) {
            Iterator<T> it = categoryList.iterator();
            while (true) {
                genericEffectPanelModel = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((GenericEffectCategoryModel) next).getName(), categoryName)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            GenericEffectCategoryModel genericEffectCategoryModel = (GenericEffectCategoryModel) next;
            if (genericEffectCategoryModel != null) {
                IGenericEffectDataManager iGenericEffectDataManagerFp0 = x0().fp0();
                String key = genericEffectCategoryModel.getKey();
                String str = "";
                if (key == null) {
                    key = "";
                }
                List<GenericEffectPanelModel> panelListInfo = iGenericEffectDataManagerFp0.getPanelListInfo(key);
                int iIntValue = -1;
                if (panelListInfo != null) {
                    Iterator<GenericEffectPanelModel> it2 = panelListInfo.iterator();
                    int i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            if (Intrinsics.areEqual(effectId, it2.next().getEffectId())) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = null;
                }
                IGenericEffectState iGenericEffectStateStickerChanges = x0().fp0().stickerChanges();
                IGenericEffectDataManager iGenericEffectDataManagerFp02 = x0().fp0();
                String key2 = genericEffectCategoryModel.getKey();
                if (key2 != null) {
                    str = key2;
                }
                List<GenericEffectPanelModel> panelListInfo2 = iGenericEffectDataManagerFp02.getPanelListInfo(str);
                if (panelListInfo2 != null) {
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    }
                    genericEffectPanelModel = (GenericEffectPanelModel) CollectionsKt___CollectionsKt.getOrNull(panelListInfo2, iIntValue);
                }
                iGenericEffectStateStickerChanges.useStickerInternal(genericEffectPanelModel);
                setState(new ALambdaS509S0200000_36(genericEffectCategoryModel, numValueOf, 95));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.0xVg] */
    public ADVEditorEffectPanelComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.gp4;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, AppCompatActivity.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC1826070xVi.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC725170SPw.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0SPE.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC724950SPa.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC725530SRg.class);
        this.f13155m = C680170QfM.LIZ(diContainer, C0SPH.class);
        C680170QfM.LIZ(diContainer, C0SPD.class);
        this.n = C680170QfM.LIZ(diContainer, ADVEditorNavigationBarAPI.class);
        C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.o = C680170QfM.LIZ(diContainer, C0SP2.class);
        this.p = C680170QfM.LIZ(diContainer, C0SRW.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 890));
        this.r = new LinkedHashSet();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 893));
        this.f13156t = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 891));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(803));
        this.v = new C0RVP() { // from class: X.0xVg
            @Override // X.C0RVP
            public final void onDownloading(Effect effect, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.x0().wd0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOADING, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.r.remove(effect);
                this.a.x0().wd0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOAD_SUCCESS, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.r.remove(effect);
                this.a.x0().wd0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOAD_FAILED, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect, int i, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.r.add(effect);
                this.a.x0().wd0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOADING, Integer.valueOf(i), bundle), true);
            }
        };
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 892));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(805));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 897));
        this.z = AFLambdaS334S0000000_36.get$arr$(804);
        this.A = new ALambdaS867S0100000_36(this, 894);
        this.B = "ADVEditorEffectPanelComponent";
        this.C = new ALambdaS867S0100000_36(this, 895);
        this.D = new MutableLiveData<>(PanelStatus.CANCEL);
    }
}
