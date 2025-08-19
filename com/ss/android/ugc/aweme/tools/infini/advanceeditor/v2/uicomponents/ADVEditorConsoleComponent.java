package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC2274651Dts;
import X.C014V;
import X.C0SN0;
import X.C0SN2;
import X.C0SNM;
import X.C0SOA;
import X.C0SOB;
import X.C0SPD;
import X.C0SPH;
import X.C0SRO;
import X.C1028990cm6;
import X.C1G59;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C705340Rer;
import X.C718060RzN;
import X.C722920SHf;
import X.C733000SiN;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import Y.AObjectS287S0100000_17;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorConsoleComponent extends UISlotComponent<C0SPD, C0SN2, C0SOA, C0SN0> implements InterfaceC1882870yzK, C0SPD, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C733000SiN f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorCounselComponent";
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
        return R.anim.__res_0x7f010440;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f01043f;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SN0> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 422);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SOA> getDefaultStates() {
        return AFLambdaS315S0000000_17.get$arr$(260);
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

    public final ADVEditorLegacyApi t0() {
        return (ADVEditorLegacyApi) this.d.getValue(this, k[2]);
    }

    @Override // X.C0SPD
    public final boolean isPlaying() {
        return t0().f40().getPlayer().isPlaying();
    }

    @Override // X.C0SPD
    public final void pause() {
        NLEEditorContext nLEEditorContextF40 = t0().f40();
        if (nLEEditorContextF40 != null) {
            nLEEditorContextF40.getEnvVariables().LIZIZ(Boolean.FALSE, "is_playing_in_full_screen", false);
            nLEEditorContextF40.getPlayer().pause();
            nLEEditorContextF40.getPlayer().LJIIZILJ(null);
        }
    }

    public final boolean s0() {
        InfiniFilterApi infiniFilterApi;
        PanelStatus value;
        LiveData<PanelStatus> showStatus;
        LiveData<Boolean> liveDataLIZLLL;
        T value2 = C722920SHf.LIZIZ(t0().f40(), "is_bottom_panel_showing").getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value2, bool)) {
            C733000SiN c733000SiN = this.f;
            KProperty<?>[] kPropertyArr = k;
            InfiniSubtitleApi infiniSubtitleApi = (InfiniSubtitleApi) c733000SiN.getValue(this, kPropertyArr[4]);
            if ((infiniSubtitleApi == null || !infiniSubtitleApi.LJIIIIZZ()) && ((infiniFilterApi = (InfiniFilterApi) this.h.getValue(this, kPropertyArr[6])) == null || (liveDataLIZLLL = infiniFilterApi.LIZLLL()) == null || !Intrinsics.areEqual(liveDataLIZLLL.getValue(), bool))) {
                C0SRO c0sro = (C0SRO) findReadyComponent(this, C0SRO.class);
                if (c0sro != null && (showStatus = c0sro.getShowStatus()) != null) {
                    value = showStatus.getValue();
                } else {
                    value = null;
                }
                if (value != PanelStatus.SHOW) {
                    return true;
                }
            }
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "fragmentActivity", "getFragmentActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "infiniPerfComponentApi", "getInfiniPerfComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/perf/InfiniPerfComponentApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "infiniSubtitleApi", "getInfiniSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "infiniFilterApi", "getInfiniFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "fullScreenApi", "getFullScreenApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorFullScreenAPI;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorConsoleComponent.class, "undoRedoApi", "getUndoRedoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C705340Rer<Integer> c705340RerDg0;
        LiveData<Boolean> liveDataLIZLLL;
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onCreate();
        C722920SHf.LIZIZ(t0().f40(), "is_playing_in_full_screen").observe(this, new C1028990cm6(new ALambdaS901S0100000_17(this, 357)));
        if (C014V.LIZ()) {
            t0().NY0().observe(this, new AObjectS287S0100000_17(this, 71));
        } else if (this.a.LIZLLL(InfiniSubtitleApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniSubtitleApi.class, new ALambdaS901S0100000_17(this, 355));
        }
        C722920SHf.LIZIZ(t0().f40(), "is_bottom_panel_showing").observe(this, new C1028990cm6(new ALambdaS901S0100000_17(this, 358)));
        if (this.a.LIZLLL(C0SRO.class)) {
            whenReadyOrThrowInternal(this.a, C0SRO.class, new ALambdaS901S0100000_17(this, 356));
        }
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = k;
        if (CreationReviewerExtKt.p((CreationData) c680150QfK.getValue(this, kPropertyArr[1]))) {
            InfiniFilterApi infiniFilterApi = (InfiniFilterApi) this.h.getValue(this, kPropertyArr[6]);
            if (infiniFilterApi != null && (liveDataLIZLLL = infiniFilterApi.LIZLLL()) != null) {
                liveDataLIZLLL.observe(this, new C1028990cm6(new ALambdaS901S0100000_17(this, 360)));
            }
            InfiniFilterApi infiniFilterApi2 = (InfiniFilterApi) this.h.getValue(this, kPropertyArr[6]);
            if (infiniFilterApi2 != null && (c705340RerDg0 = infiniFilterApi2.Dg0()) != null) {
                c705340RerDg0.observe(this, new AObjectS287S0100000_17(this, 72));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorConsoleComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.e = C680170QfM.LIZ(diContainer, C0SOB.class);
        this.f = new C733000SiN(diContainer);
        this.g = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.h = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.i = C680170QfM.LIZ(diContainer, C0SNM.class);
        this.j = C680170QfM.LIZ(diContainer, UndoRedoApi.class);
    }
}
