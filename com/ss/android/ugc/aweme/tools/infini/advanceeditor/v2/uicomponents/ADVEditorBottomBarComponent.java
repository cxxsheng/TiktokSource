package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC2274651Dts;
import X.C1G59;
import X.C680150QfK;
import X.C680170QfM;
import X.C718060RzN;
import X.C722910SHe;
import X.C722920SHf;
import X.C723160SId;
import X.C723170SIe;
import X.C723200SIh;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC723190SIg;
import Y.AObjectS210S0300000_17;
import Y.AObjectS351S0200000_17;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarScene;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorBottomBarComponent extends UISlotComponent<InterfaceC723190SIg, BottomBarScene, C723200SIh, C723160SId> implements InterfaceC1882870yzK, InterfaceC723190SIg, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C723170SIe e;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorBottomBarComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getHideAnimationRes() {
        return R.anim.__res_0x7f01043e;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f01043d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C723200SIh> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 413);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C723160SId> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 414);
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

    public final FragmentActivity s0() {
        return (FragmentActivity) this.c.getValue(this, f[1]);
    }

    public final ADVEditorLegacyApi t0() {
        return (ADVEditorLegacyApi) this.b.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorBottomBarComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorBottomBarComponent.class, "fragmentActivity", "getFragmentActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorBottomBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroy();
        if (t0().kk0()) {
            C722920SHf.LJIILLIIL(t0().f40(), this.e);
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onCreate();
        NLEEditorContext nLEEditorContextF40 = t0().f40();
        String[] strArr = {"audio_volume", "audio_desalination", "audio_spilt", "audio_speed", "audio_delete"};
        C722920SHf.LIZIZ(nLEEditorContextF40, "selected_track_slot_event").observe(this, new AObjectS351S0200000_17(this, strArr, 5));
        C722920SHf.LIZIZ(nLEEditorContextF40, "delete_slot_event").observe(this, new AObjectS210S0300000_17(nLEEditorContextF40, this, strArr, 0));
        C722920SHf.LIZ(nLEEditorContextF40, this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0SIe] */
    public ADVEditorBottomBarComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = new C722910SHe() { // from class: X.0SIe
            @Override // X.C0SM5
            public final void LIZIZ(Operation op, boolean z) {
                Intrinsics.checkNotNullParameter(op, "op");
                boolean z2 = Boolean.parseBoolean(C722920SHf.LJIIJ(this.LIZ.t0().f40()).getExtra("stick_point_on_off_key"));
                ADVEditorBottomBarComponent aDVEditorBottomBarComponent = this.LIZ;
                aDVEditorBottomBarComponent.getClass();
                if (z2) {
                    aDVEditorBottomBarComponent.setState(new ALambdaS901S0100000_17(aDVEditorBottomBarComponent, 345));
                } else {
                    aDVEditorBottomBarComponent.setState(new ALambdaS901S0100000_17(aDVEditorBottomBarComponent, 346));
                }
                if (op == Operation.UNDO) {
                    ADVEditorBottomBarComponent aDVEditorBottomBarComponent2 = this.LIZ;
                    NLETrackSlot selectedTrackSlot = aDVEditorBottomBarComponent2.t0().f40().getSelectedTrackSlot();
                    if (selectedTrackSlot != null && selectedTrackSlot.getRewind()) {
                        aDVEditorBottomBarComponent2.setState(AFLambdaS373S0000000_17.get$arr$(113));
                    }
                }
            }
        };
    }
}
