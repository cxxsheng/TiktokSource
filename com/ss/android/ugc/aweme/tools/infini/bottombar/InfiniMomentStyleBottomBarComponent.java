package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0GOD;
import X.C0TD2;
import X.C0TQY;
import X.C0TSE;
import X.C0U8H;
import X.C1270204rJ;
import X.C1396460mKn;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C761660TnV;
import X.C761670TnW;
import X.C763830Tr0;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC740260Su5;
import X.InterfaceC756950Tfu;
import X.InterfaceC761570TnM;
import X.InterfaceC762870TpS;
import X.InterfaceC762920TpX;
import Y.AObjectS288S0100000_18;
import android.view.View;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg;
import com.ss.android.ugc.aweme.property.SimplePublisherBottomRightBtn;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishNew;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationStoryPublishExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.settings.InfiniEditSettingsPanel;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniMomentStyleBottomBarComponent extends UISlotComponent<C0TSE, C1396460mKn, C763830Tr0, C1270204rJ> implements InterfaceC680210QfQ, C0TSE, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final String c;
    public final Function0<C763830Tr0> d;
    public final Function0<C1270204rJ> e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public InfiniEditSettingsPanel i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C761660TnV l;

    /* renamed from: m, reason: collision with root package name */
    public final C761670TnW f13197m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public View r;
    public final C694510R5y<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final C679470QeE f13198t;

    @Override // X.C0TSE
    public final void G0() {
    }

    @Override // X.C0TSE
    public final void Xz0() {
    }

    @Override // X.C0TSE
    public final boolean c3() {
        return true;
    }

    @Override // X.C0TSE
    public final void rg() {
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.f13198t;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C763830Tr0> getDefaultStates() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1270204rJ> getSceneActions() {
        return this.e;
    }

    @Override // X.C0TSE
    public final C694510R5y vn0() {
        return this.s;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        gG();
    }

    @Override // X.C0TSE
    public final void gG() {
        setState(AFLambdaS375S0000000_18.get$arr$(192));
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "infiniProjectData", "getInfiniProjectData()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "advancePanelApi", "getAdvancePanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advancepanel/AdvancePanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "slideSlipBottomStickerApi", "getSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "quickSaveApi", "getQuickSaveApi()Lcom/ss/android/ugc/aweme/tools/infini/quicksave/InfiniQuickSaveApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniMomentStyleBottomBarComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean zLJIIIIZZ;
        super.onCreate();
        if ((SimplePublisherBottomRightBtn.LIZ() || EditToolbarSupportShareMsg.LIZ()) && this.b.LIZLLL(InterfaceC762920TpX.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC762920TpX.class, new ALambdaS902S0100000_18(this, 457));
        }
        if (CreationReviewerExtKt.j0(getCreationData())) {
            if (this.b.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
                whenReadyOrThrowInternal(this.b, EditSlideSlipBottomStickerApi.class, new ALambdaS902S0100000_18(this, 458));
            }
            if (this.b.LIZLLL(C0U8H.class)) {
                whenReadyOrThrowInternal(this.b, C0U8H.class, new ALambdaS902S0100000_18(this, 459));
            }
        }
        if (CreationEditQuickPublishNew.LIZ()) {
            zLJIIIIZZ = CreationStoryPublishExtKt.LIZ(getCreationData(), true);
        } else {
            zLJIIIIZZ = C0TQY.LJIIIIZZ(getCreationData(), AFLambdaS316S0000000_18.get$arr$(534));
        }
        setState(new ALambdaS88S0110000_18(this, zLJIIIIZZ, 14));
        C0GOD c0god = (C0GOD) this.o.getValue(this, u[8]);
        if (c0god != null) {
            c0god.J30(new ALambdaS913S0100000_29(this, 671));
        }
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            show();
            ((InfiniWindowsPreviewApi) this.k.getValue(this, u[4])).f9().observe(this, new AObjectS288S0100000_18(this, 35));
            return true;
        }
        show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMomentStyleBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = "InfiniMomentStyleBottomBarComponent";
        this.d = AFLambdaS316S0000000_18.get$arr$(535);
        this.e = new ALambdaS849S0100000_18(this, 428);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC761570TnM.class);
        this.j = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.k = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.l = new C761660TnV(diContainer);
        this.f13197m = new C761670TnW(diContainer);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC762920TpX.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.s = new C694510R5y<>();
        this.f13198t = new C679470QeE(AreaType.EDITOR_PUBLISH, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
