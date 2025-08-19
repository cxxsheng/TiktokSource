package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC2274651Dts;
import X.C0K3K;
import X.C0SNM;
import X.C0SP2;
import X.C0SPE;
import X.C0SPH;
import X.C0SQV;
import X.C0SQX;
import X.C1373830lkI;
import X.C1G59;
import X.C680150QfK;
import X.C680170QfM;
import X.C692300Qyv;
import X.C718060RzN;
import X.C719500S4b;
import X.C724590SNq;
import X.C767190TwQ;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import Y.AObjectS287S0100000_17;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorFullScreenComponent extends UISlotComponent<C0SNM, C1373830lkI, C0SQX, C0SQV> implements InterfaceC1882870yzK, C0SNM, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C692300Qyv<Boolean> g;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorFullScreenComponent";
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f010124;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // X.C0SNM
    public final C692300Qyv isShow() {
        return this.g;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SQV> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 424);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SQX> getDefaultStates() {
        return AFLambdaS315S0000000_17.get$arr$(261);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroy();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onPause();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStart();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStop();
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, h[1]);
    }

    public final ADVEditorLegacyApi t0() {
        return (ADVEditorLegacyApi) this.b.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorFullScreenComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorFullScreenComponent.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorFullScreenComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorFullScreenComponent.class, "advancePreviewApi", "getAdvancePreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorPreviewAPI;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorFullScreenComponent.class, "trackPanelAPI", "getTrackPanelAPI()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorFullScreenComponent.class, "undoRedoApi", "getUndoRedoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.C0SNM
    public final void DO() {
        Pair<Integer, Integer> pairSX = ((C0SP2) this.e.getValue(this, h[3])).SX(null, null, null);
        this.g.LJFF(Boolean.FALSE);
        s0().xd("advance_full_screen", t0().f40().getPlayer().isPlaying(), false);
        s0().rL(null, new C767190TwQ(false, pairSX.getFirst().intValue(), pairSX.getSecond().intValue(), 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, true, false, null, 245752), true, null);
        hide();
        ThreadExtensionKt.postOnUIThread(200L, new ALambdaS848S0100000_17(this, 423));
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onCreate();
        s0().L40().observe(this, new AObjectS287S0100000_17(this, 73));
        s0().R9().observe(this, new AObjectS287S0100000_17(this, 74));
        C724590SNq.LIZIZ.LIZ("key_mainViewModel").observe(this, new C0K3K(new ALambdaS901S0100000_17(this, 363)));
    }

    @Override // X.C0SNM
    public final void kd1() {
        final boolean zIsPlaying = t0().f40().getPlayer().isPlaying();
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = h;
        ((C0SPE) c680150QfK.getValue(this, kPropertyArr[4])).f0();
        this.g.LJFF(Boolean.TRUE);
        show();
        ((C0SPH) this.d.getValue(this, kPropertyArr[2])).lo(false);
        s0().xd("advance_full_screen", zIsPlaying, false);
        final long jOp0 = s0().Op0() / 1000;
        setState(new Function1<C0SQX, C0SQX>() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorFullScreenComponent$showFullScreen$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C0SQX invoke(C0SQX c0sqx) {
                C0SQX setState = c0sqx;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return C0SQX.LIZ(setState, zIsPlaying, (int) jOp0, 0, null, 12);
            }
        });
        setState(new ALambdaS901S0100000_17(this, 364));
        s0().rL(null, new C767190TwQ(false, 0.0f, ((C0SP2) this.e.getValue(this, kPropertyArr[3])).SX(null, Integer.valueOf(C719500S4b.LIZ(82)), null).getSecond().intValue(), 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, true, false, null, 245752), true, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorFullScreenComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.e = C680170QfM.LIZ(diContainer, C0SP2.class);
        this.f = C680170QfM.LIZ(diContainer, C0SPE.class);
        C680170QfM.LIZ(diContainer, UndoRedoApi.class);
        this.g = new C692300Qyv<>(Boolean.FALSE);
    }
}
