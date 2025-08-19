package com.ss.android.ugc.aweme.memories.component.playcontrol.ui;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0U93;
import X.C1373200ljH;
import X.C1373210ljI;
import X.C1373260ljN;
import X.C1373400ljb;
import X.C1373490ljk;
import X.C429210GlY;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C768780Tyz;
import X.InterfaceC1374890lm0;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC740310SuA;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import Y.AObjectS289S0100000_29;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class MemoriesProcessUIComponent extends UISlotComponent<InterfaceC740310SuA, MemoriesProcessScene, C1373200ljH, C1373210ljI> implements InterfaceC680210QfQ, InterfaceC740310SuA, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final InterfaceC756950Tfu e;
    public final int f;
    public final String g;
    public final C679470QeE h;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373210ljI> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 528);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373200ljH> getDefaultStates() {
        return AFLambdaS327S0000000_29.get$arr$(388);
    }

    @Override // X.InterfaceC740310SuA
    public final void qD0() {
        setState(AFLambdaS387S0000000_29.get$arr$(BuildConfig.VERSION_CODE));
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, i[1]);
    }

    public final InterfaceC767530Twy t0() {
        return (InterfaceC767530Twy) this.b.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesProcessUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesProcessUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesProcessUIComponent.class, "memoriesTarotFlowLogicApi", "getMemoriesTarotFlowLogicApi()Lcom/ss/android/ugc/aweme/memories/component/tarotflow/MemoriesTarotFlowLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MemoriesProcessUIComponent.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InterfaceC767530Twy interfaceC767530TwyT0 = t0();
        if (interfaceC767530TwyT0 != null) {
            interfaceC767530TwyT0.SE0(new C1373490ljk(this, this, false));
        }
        s0().Ec().observe(this, new AObjectS289S0100000_29(this, 16));
        s0().L40().observe(this, new AObjectS289S0100000_29(this, 17));
        s0().f9().observe(this, new AObjectS289S0100000_29(this, 18));
        final NLEEditor nLEEditor = s0().r5().getEditor().LIZ;
        nLEEditor.addConsumer(new NLEEditorListener() { // from class: com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessUIComponent$onCreate$4$1
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS554S0200000_29(nLEEditor, this, 41));
            }
        });
        setState(new ALambdaS913S0100000_29(this, 424));
        u0();
    }

    public final void u0() {
        InfiniPackMode mode;
        C0U93 c0u93LIZIZ;
        C0U93 c0u93LIZIZ2;
        InterfaceC741680SwN interfaceC741680SwN;
        C429210GlY value = s0().Ec().getValue();
        if (value != null && (interfaceC741680SwN = value.LIZ) != null) {
            mode = interfaceC741680SwN.getMode();
        } else {
            mode = null;
        }
        if (mode == InfiniPackMode.SINGLE_IMAGE) {
            InterfaceC767530Twy interfaceC767530TwyT0 = t0();
            if (interfaceC767530TwyT0 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyT0)) != null) {
                c0u93LIZIZ2.LJFF(new C1373260ljN(InterfaceC740310SuA.class), UIAreaManagerReason.Empty);
                return;
            }
            return;
        }
        setState(new ALambdaS43S0001000_29(s0().r5().getEditor().LJIIJ().getDuration(), 11));
        InterfaceC767530Twy interfaceC767530TwyT02 = t0();
        if (interfaceC767530TwyT02 == null || (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyT02)) == null) {
            return;
        }
        c0u93LIZIZ.LJFF(new C1373400ljb(InterfaceC740310SuA.class, null), UIAreaManagerReason.Empty);
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        setState(AFLambdaS387S0000000_29.get$arr$(118));
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        setState(AFLambdaS387S0000000_29.get$arr$(117));
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesProcessUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC1374890lm0.class);
        C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.e = interfaceC756950Tfu;
        interfaceC756950Tfu.getData();
        this.f = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.g = "MemoriesProcessComponentV2";
        this.h = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
