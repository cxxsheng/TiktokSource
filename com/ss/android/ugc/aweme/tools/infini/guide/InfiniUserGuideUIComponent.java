package com.ss.android.ugc.aweme.tools.infini.guide;

import X.AbstractC2274651Dts;
import X.C0TSE;
import X.C0TSQ;
import X.C678840QdD;
import X.C679530QeK;
import X.C679540QeL;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC691070Qww;
import X.InterfaceC771620U8n;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSlideSlipEffectShootWayBlockList;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InfiniUserGuideUIComponent extends UISlotComponent<InterfaceC771620U8n, InfiniUserGuideScene, C679540QeL, C678840QdD> implements InterfaceC771620U8n, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final String b;
    public final Function0<C679540QeL> c;
    public final Function0<C678840QdD> d;
    public final String e;
    public final String f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final Lazy j;
    public Keva k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13384m;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C679540QeL> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C678840QdD> getSceneActions() {
        return this.d;
    }

    @Override // X.InterfaceC771620U8n
    public final void AN0() {
        setState(AFLambdaS371S0000000_16.get$arr$(456));
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, n[2]);
    }

    @Override // X.InterfaceC771620U8n
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public final MutableLiveData<Boolean> rR0() {
        return (MutableLiveData) this.f13384m.getValue();
    }

    @Override // X.InterfaceC771620U8n
    public final boolean Uh() {
        if ((u0() || t0()) && !CreationReviewerExtKt.j0(getCreationData())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InfiniWindowsPreviewApi) this.g.getValue(this, n[1])).Yh().observe(this, new AObjectS286S0100000_16(this, 564));
    }

    public final boolean u0() {
        if (((Keva) this.j.getValue()).getInt("slide_show_tips_show_count", 0) != 0 || ((InfiniWindowsPreviewApi) this.g.getValue(this, n[1])).Ae().LJJIJLIJ().size() <= 1) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniUserGuideUIComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniUserGuideUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniUserGuideUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniUserGuideUIComponent.class, "beautyApi", "getBeautyApi()Lcom/ss/android/ugc/aweme/tools/infini/beauty/InfiniBeautyPanelApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final boolean t0() {
        CreationData creationData;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        LiveData<Boolean> liveDataLIZLLL;
        if (!C679530QeK.LIZ() || EditPageSlideSlipEffectShootWayBlockList.LIZ(getCreationData().getEditReportModel().getShootWay()) || C0TSQ.LIZJ(getCreationData()) || CreationReviewerExtKt.j0(getCreationData()) || (creationData = getCreationData()) == null || (editorData = creationData.getEditorData()) == null || (packData = editorData.getPackData()) == null || 1 != packData.size() || CreationReviewerExtKt.LLD(getCreationData()) || CreationReviewerExtKt.k(getCreationData()) || CreationReviewerExtKt.LIZIZ(getCreationData()) || CreationReviewerExtKt.LLLILZJ(getCreationData()) || CreationReviewerExtKt.LLLLLJLJLL(getCreationData()) || MixMaterialEditOneClickFilm.LIZ(getCreationData())) {
            return false;
        }
        InterfaceC691070Qww interfaceC691070Qww = (InterfaceC691070Qww) this.i.getValue(this, n[3]);
        if (interfaceC691070Qww != null && (liveDataLIZLLL = interfaceC691070Qww.LIZLLL()) != null && Intrinsics.areEqual(liveDataLIZLLL.getValue(), Boolean.TRUE)) {
            return false;
        }
        if (this.k == null) {
            this.k = Keva.getRepo(this.e);
        }
        Keva keva = this.k;
        if (keva == null || keva.getBoolean(this.f, false) || !CreationReviewerExtKt.LLZZLLIL(getCreationData())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniUserGuideUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "InfiniUserGuideUIComponent";
        this.c = AFLambdaS314S0000000_16.get$arr$(781);
        this.d = new ALambdaS847S0100000_16(this, 1038);
        this.e = "INFINI_EDIT_SLIDE_EFFECT_KEVA";
        this.f = "SHOW_STATUS";
        C680170QfM.LIZ(diContainer, C0TSE.class);
        this.g = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC691070Qww.class);
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(782));
        this.k = Keva.getRepo("INFINI_EDIT_SLIDE_EFFECT_KEVA");
        this.l = new MutableLiveData<>(Boolean.FALSE);
        this.f13384m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1039));
    }
}
