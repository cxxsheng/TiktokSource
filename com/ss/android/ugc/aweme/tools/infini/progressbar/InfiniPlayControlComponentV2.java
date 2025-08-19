package com.ss.android.ugc.aweme.tools.infini.progressbar;

import X.AbstractC1373300ljR;
import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.AbstractC2401761ItP;
import X.C0GLT;
import X.C0SM6;
import X.C0SPH;
import X.C0TWZ;
import X.C0TXP;
import X.C0U8H;
import X.C0U93;
import X.C0UCH;
import X.C0UD0;
import X.C1373100lj7;
import X.C1373110lj8;
import X.C1373270ljO;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1373490ljk;
import X.C1374920lm3;
import X.C1395270mIs;
import X.C425690Gfs;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C719500S4b;
import X.C760580Tll;
import X.C768780Tyz;
import X.C769280Tzn;
import X.InterfaceC1882870yzK;
import X.InterfaceC417940GKf;
import X.InterfaceC418070GKs;
import X.InterfaceC680210QfQ;
import X.InterfaceC731390Sfm;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import X.InterfaceC764920Tsl;
import X.InterfaceC767530Twy;
import Y.AObjectS284S0100000_13;
import Y.AObjectS288S0100000_18;
import Y.AObjectS289S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIRememberPlayStatus;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InfiniPlayControlComponentV2 extends UISlotComponent<InterfaceC731390Sfm, InfiniPlayControlScene, C1373270ljO, C1373110lj8> implements InterfaceC680210QfQ, InterfaceC731390Sfm, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final ArrayList<String> A;
    public static final /* synthetic */ KProperty<Object>[] x;
    public static final ArrayList<String> y;
    public static final ArrayList<String> z;
    public final ObjectContainer a;
    public final boolean b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC756950Tfu f13445m;
    public final C680150QfK n;
    public final InfiniProjectData o;
    public boolean p;
    public boolean q;
    public final int r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final C679470QeE f13446t;
    public boolean u;
    public boolean v;
    public final C692300Qyv<Boolean> w;

    @Override // X.InterfaceC731390Sfm
    public final boolean Ex0() {
        return this.q;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.f13446t;
    }

    @Override // X.InterfaceC731390Sfm
    public final C692300Qyv a01() {
        return this.w;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.s;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373110lj8> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 1012);
    }

    public final void B0() {
        setState(AFLambdaS387S0000000_29.get$arr$(328));
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373270ljO> getDefaultStates() {
        return AFLambdaS327S0000000_29.get$arr$(701);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, x[0]);
    }

    public final InterfaceC767530Twy x0() {
        return (InterfaceC767530Twy) this.e.getValue(this, x[2]);
    }

    public final InterfaceC417940GKf z0() {
        return (InterfaceC417940GKf) this.j.getValue(this, x[7]);
    }

    public final void A0() {
        if (getState().LIZJ) {
            this.w.LJFF(Boolean.FALSE);
            setState(AFLambdaS387S0000000_29.get$arr$(327));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        Pair<AbstractC2401761ItP, Boolean> value;
        super.onResume();
        if (getState().LIZ && (value = u0().R9().getValue()) != null) {
            setState(new ALambdaS913S0100000_29(value, (Pair<Integer, String>) 947));
        }
    }

    public final boolean s0() {
        boolean z2;
        if (!t0() && !this.o.isMultiImage() && !this.o.isSlides()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.q && u0().Ae().LJJIJLIJ().size() > 1) {
            z2 = true;
        }
        boolean zD0 = D0();
        if (!z2 || !zD0) {
            return false;
        }
        return true;
    }

    public final boolean t0() {
        boolean zE0 = E0();
        if (this.p && CreationReviewerExtKt.g(this.f13445m.getCreationData()) && !CreationReviewerExtKt.c(this.f13445m.getCreationData())) {
            zE0 = true;
        }
        boolean zF0 = F0();
        if (!zE0 || !zF0) {
            return false;
        }
        return true;
    }

    public final void I0() {
        Object objValueOf;
        final boolean zT0 = t0();
        final boolean zS0 = s0();
        if (zT0) {
            this.p = true;
        }
        if (zS0) {
            this.q = true;
            this.w.LJFF(Boolean.TRUE);
        }
        if (zT0) {
            if (((Boolean) TryFixGetDurationNPE.LIZ.getValue()).booleanValue()) {
                objValueOf = Integer.valueOf(u0().r5().getEditor().LJIIJ().getDuration());
            } else {
                objValueOf = Long.valueOf(u0().Op0() / 1000);
            }
            setState(new ALambdaS913S0100000_29(objValueOf, 948));
        }
        setState(new Function1<C1373270ljO, C1373270ljO>() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV2$resumeAll$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1373270ljO invoke(C1373270ljO c1373270ljO) {
                C1373270ljO setState = c1373270ljO;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                boolean z2 = zT0;
                boolean z3 = zS0;
                return C1373270ljO.LIZ(setState, z2, z3, z3, false, 0, 0, null, false, 0, 2033);
            }
        });
    }

    @Override // X.InterfaceC731390Sfm
    public final void resume() {
        boolean z2;
        C680160QfL c680160QfL = this.f;
        KProperty<?>[] kPropertyArr = x;
        C0SM6 c0sm6 = (C0SM6) c680160QfL.getValue(this, kPropertyArr[3]);
        if (c0sm6 != null && c0sm6.q6() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && this.o.isMultiImage()) {
            if (getState().LJIIIZ) {
                u0().Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "music_beats_click");
                InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) this.d.getValue(this, kPropertyArr[1]);
                if (infiniProgressBarApi != null) {
                    infiniProgressBarApi.SI(C769280Tzn.LIZ);
                }
            }
        } else {
            u0().Mc0(u0().YT(), "music_beats_click");
            InfiniProgressBarApi infiniProgressBarApi2 = (InfiniProgressBarApi) this.d.getValue(this, kPropertyArr[1]);
            if (infiniProgressBarApi2 != null) {
                infiniProgressBarApi2.SI(C769280Tzn.LIZ);
            }
        }
        u0().rW(C1373100lj7.LIZIZ);
        setState(AFLambdaS387S0000000_29.get$arr$(332));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "beatLogicApi", "getBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "infiniLivePhotoApi", "getInfiniLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniLivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "advApi", "getAdvApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "filterApi", "getFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "payloadApi", "getPayloadApi()Lcom/ss/android/ugc/aweme/payload/PayloadApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniPlayControlComponentV2.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl11);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
        y = CollectionsKt__CollectionsKt.arrayListOf("GenericEffectPanel", "Brush", "CROP", "ADVANCE_EDITOR");
        z = CollectionsKt__CollectionsKt.arrayListOf("GenericTemplate", "PreviewScale", "StickerPreviewDelegate");
        A = CollectionsKt__CollectionsKt.arrayListOf("EditVolume", "FilterPanel");
    }

    public final boolean E0() {
        Number numberValueOf;
        Integer numValueOf;
        LivePhotoDraftModel livePhotoModel;
        if (((Boolean) TryFixGetDurationNPE.LIZ.getValue()).booleanValue()) {
            numberValueOf = Integer.valueOf(u0().r5().getEditor().LJIIJ().getDuration());
        } else {
            numberValueOf = Long.valueOf(u0().Op0() / 1000);
        }
        if (!CreationReviewerExtKt.g(this.f13445m.getCreationData()) || CreationReviewerExtKt.c(this.f13445m.getCreationData())) {
            InterfaceC741680SwN interfaceC741680SwNR5 = u0().r5();
            if (!InfiniPackDataReviewerExtKt.LJJIJ(interfaceC741680SwNR5.getData())) {
                if (!InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwNR5.getData())) {
                    InfiniPackLivePhotoData livePhotoData = interfaceC741680SwNR5.getData().getLivePhotoData();
                    if (livePhotoData != null) {
                        numValueOf = Integer.valueOf(livePhotoData.getMode());
                    } else {
                        numValueOf = null;
                    }
                    if (!CreationReviewerExtKt.LLZZLLIL(this.f13445m.getCreationData()) || numValueOf == null || ((numValueOf.intValue() != 2 && numValueOf.intValue() != 1) || !InfiniPackDataReviewerExtKt.LJJJJLL(interfaceC741680SwNR5.getData()))) {
                        if (C0TWZ.LIZJ(this.f13445m.getCreationData().getLivePhotoModel())) {
                            LivePhotoDraftModel livePhotoModel2 = this.f13445m.getCreationData().getLivePhotoModel();
                            if ((livePhotoModel2 == null || livePhotoModel2.getMode() != 2) && ((livePhotoModel = this.f13445m.getCreationData().getLivePhotoModel()) == null || livePhotoModel.getMode() != 1)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
        }
        if (numberValueOf.intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean z2;
        boolean z3;
        C692300Qyv c692300QyvY6;
        C0U93 c0u93LIZIZ;
        C1374920lm3 c1374920lm3LIZJ;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LJ;
        LiveData<Boolean> liveDataLIZLLL;
        InterfaceC767530Twy interfaceC767530TwyX0;
        super.onCreate();
        ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 941);
        LiveState<V> liveState = getSceneStatesContainer().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV2$observeVisibility$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373270ljO) obj).LIZJ);
            }
        });
        Lifecycle.State state = Lifecycle.State.STARTED;
        liveState.observe(this, state, aLambdaS913S0100000_29);
        getSceneStatesContainer().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV2$observeVisibility$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373270ljO) obj).LIZIZ);
            }
        }).observe(this, state, aLambdaS913S0100000_29);
        if (E0() && F0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p = z2;
        if ((z2 || this.o.isMultiImage() || this.o.isSlides()) && D0()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.q = z3;
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS913S0100000_29(this, 942));
        }
        if (this.b && (interfaceC767530TwyX0 = x0()) != null) {
            interfaceC767530TwyX0.SE0(new C1373490ljk(this, this, false));
        }
        C680160QfL c680160QfL = this.i;
        KProperty<?>[] kPropertyArr = x;
        InfiniFilterApi infiniFilterApi = (InfiniFilterApi) c680160QfL.getValue(this, kPropertyArr[6]);
        if (infiniFilterApi != null && (liveDataLIZLLL = infiniFilterApi.LIZLLL()) != null) {
            liveDataLIZLLL.observe(this, new C425690Gfs(new ALambdaS913S0100000_29(this, 946)));
        }
        if (CreationReviewerExtKt.LLJILLL(this.f13445m.getCreationData()) && this.a.LIZLLL(InfiniMusicPanelComponentApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPanelComponentApi.class, new ALambdaS913S0100000_29(this, 943));
        }
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 1013);
        InterfaceC767530Twy interfaceC767530TwyX02 = x0();
        if (interfaceC767530TwyX02 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyX02)) != null && (c1374920lm3LJ = c0u93LIZLLL.LJ()) != null) {
            c1374920lm3LJ.observe(this, new AObjectS288S0100000_18(aLambdaS860S0100000_29, 139));
        }
        InterfaceC767530Twy interfaceC767530TwyX03 = x0();
        if (interfaceC767530TwyX03 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyX03)) != null && (c1374920lm3LIZJ = c0u93LIZIZ.LIZJ()) != null) {
            c1374920lm3LIZJ.observe(this, new AObjectS284S0100000_13(aLambdaS860S0100000_29, 3));
        }
        C0SPH c0sph = (C0SPH) this.h.getValue(this, kPropertyArr[5]);
        if (c0sph != null && (c692300QyvY6 = c0sph.Y6()) != null) {
            c692300QyvY6.observe(this, new AObjectS289S0100000_29(this, 67));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean D0() {
        Object first;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        boolean zAreEqual;
        boolean zAreEqual2;
        Boolean boolValueOf5;
        C0U93 c0u93LIZIZ;
        List<C1373490ljk> listLIZIZ;
        boolean z2;
        C0U93 c0u93LIZIZ2;
        List<C1373490ljk> listLIZIZ2;
        boolean z3;
        LiveData<Boolean> liveDataLIZLLL;
        C692300Qyv c692300QyvY6;
        C0U93 c0u93LIZIZ3;
        List<C1373490ljk> listLIZIZ3;
        boolean z4;
        C0U93 c0u93LIZIZ4;
        List<C1373490ljk> listLIZIZ4;
        boolean z5;
        C0U93 c0u93LIZIZ5;
        List<C1373490ljk> listLIZIZ5;
        boolean z6;
        C0U93 c0u93LIZIZ6;
        List<C1373490ljk> listLIZIZ6;
        boolean z7;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LIZLLL;
        Pair pair;
        InterfaceC767530Twy interfaceC767530TwyX0 = x0();
        Boolean boolValueOf6 = null;
        if (interfaceC767530TwyX0 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyX0)) != null && (c1374920lm3LIZLLL = c0u93LIZLLL.LIZLLL()) != null && (pair = (Pair) c1374920lm3LIZLLL.getValue()) != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        boolean z8 = !(first instanceof AbstractC1373300ljR);
        InterfaceC767530Twy interfaceC767530TwyX02 = x0();
        if (interfaceC767530TwyX02 != null && (c0u93LIZIZ6 = C768780Tyz.LIZIZ(interfaceC767530TwyX02)) != null && (listLIZIZ6 = c0u93LIZIZ6.LIZIZ()) != null) {
            if ((listLIZIZ6 instanceof Collection) && listLIZIZ6.isEmpty()) {
                z7 = false;
                boolValueOf = Boolean.valueOf(z7);
            } else {
                for (C1373490ljk c1373490ljk : listLIZIZ6) {
                    if (c1373490ljk.LIZJ && (c1373490ljk.LIZ instanceof C0UCH)) {
                        z7 = true;
                        break;
                    }
                }
                z7 = false;
                boolValueOf = Boolean.valueOf(z7);
            }
        } else {
            boolValueOf = null;
        }
        InterfaceC767530Twy interfaceC767530TwyX03 = x0();
        if (interfaceC767530TwyX03 != null && (c0u93LIZIZ5 = C768780Tyz.LIZIZ(interfaceC767530TwyX03)) != null && (listLIZIZ5 = c0u93LIZIZ5.LIZIZ()) != null) {
            if ((listLIZIZ5 instanceof Collection) && listLIZIZ5.isEmpty()) {
                z6 = false;
                boolValueOf2 = Boolean.valueOf(z6);
            } else {
                for (C1373490ljk c1373490ljk2 : listLIZIZ5) {
                    if (c1373490ljk2.LIZJ && (c1373490ljk2.LIZ instanceof EditSlideSlipBottomStickerApi)) {
                        z6 = true;
                        break;
                    }
                }
                z6 = false;
                boolValueOf2 = Boolean.valueOf(z6);
            }
        } else {
            boolValueOf2 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyX04 = x0();
        if (interfaceC767530TwyX04 != null && (c0u93LIZIZ4 = C768780Tyz.LIZIZ(interfaceC767530TwyX04)) != null && (listLIZIZ4 = c0u93LIZIZ4.LIZIZ()) != null) {
            if ((listLIZIZ4 instanceof Collection) && listLIZIZ4.isEmpty()) {
                z5 = false;
                boolValueOf3 = Boolean.valueOf(z5);
            } else {
                for (C1373490ljk c1373490ljk3 : listLIZIZ4) {
                    if (c1373490ljk3.LIZJ && (c1373490ljk3.LIZ instanceof C0U8H)) {
                        z5 = true;
                        break;
                    }
                }
                z5 = false;
                boolValueOf3 = Boolean.valueOf(z5);
            }
        } else {
            boolValueOf3 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyX05 = x0();
        if (interfaceC767530TwyX05 != null && (c0u93LIZIZ3 = C768780Tyz.LIZIZ(interfaceC767530TwyX05)) != null && (listLIZIZ3 = c0u93LIZIZ3.LIZIZ()) != null) {
            if ((listLIZIZ3 instanceof Collection) && listLIZIZ3.isEmpty()) {
                z4 = false;
                boolValueOf4 = Boolean.valueOf(z4);
            } else {
                for (C1373490ljk c1373490ljk4 : listLIZIZ3) {
                    if (c1373490ljk4.LIZJ && (c1373490ljk4.LIZ instanceof C0GLT)) {
                        z4 = true;
                        break;
                    }
                }
                z4 = false;
                boolValueOf4 = Boolean.valueOf(z4);
            }
        } else {
            boolValueOf4 = null;
        }
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = x;
        C0SPH c0sph = (C0SPH) c680160QfL.getValue(this, kPropertyArr[5]);
        if (c0sph != null && (c692300QyvY6 = c0sph.Y6()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        boolean z9 = !zAreEqual;
        InfiniFilterApi infiniFilterApi = (InfiniFilterApi) this.i.getValue(this, kPropertyArr[6]);
        if (infiniFilterApi != null && (liveDataLIZLLL = infiniFilterApi.LIZLLL()) != null) {
            zAreEqual2 = Intrinsics.areEqual(liveDataLIZLLL.getValue(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        boolean z10 = !zAreEqual2;
        InterfaceC767530Twy interfaceC767530TwyX06 = x0();
        if (interfaceC767530TwyX06 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyX06)) != null && (listLIZIZ2 = c0u93LIZIZ2.LIZIZ()) != null) {
            if ((listLIZIZ2 instanceof Collection) && listLIZIZ2.isEmpty()) {
                z3 = false;
                boolValueOf5 = Boolean.valueOf(z3);
            } else {
                for (C1373490ljk c1373490ljk5 : listLIZIZ2) {
                    if (c1373490ljk5.LIZJ && (c1373490ljk5.LIZ instanceof InterfaceC418070GKs)) {
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
                boolValueOf5 = Boolean.valueOf(z3);
            }
        } else {
            boolValueOf5 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyX07 = x0();
        if (interfaceC767530TwyX07 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyX07)) != null && (listLIZIZ = c0u93LIZIZ.LIZIZ()) != null) {
            if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
                z2 = false;
                boolValueOf6 = Boolean.valueOf(z2);
            } else {
                for (C1373490ljk c1373490ljk6 : listLIZIZ) {
                    if (c1373490ljk6.LIZJ && (c1373490ljk6.LIZ instanceof C0UD0)) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                boolValueOf6 = Boolean.valueOf(z2);
            }
        }
        boolean zLJIIIIZZ = CreationReviewerExtKt.LJIIIIZZ((CreationData) this.n.getValue(this, x[10]));
        if (z8) {
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolValueOf, bool) && !Intrinsics.areEqual(boolValueOf2, bool) && !Intrinsics.areEqual(boolValueOf3, bool) && !Intrinsics.areEqual(boolValueOf4, bool) && !Intrinsics.areEqual(boolValueOf5, bool) && z9 && z10 && !Intrinsics.areEqual(boolValueOf6, bool)) {
                LivePhotoDraftModel livePhotoModel = this.f13445m.getCreationData().getLivePhotoModel();
                if ((livePhotoModel == null || livePhotoModel.getMode() != 3) && !zLJIIIIZZ) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean F0() {
        Object first;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        boolean zAreEqual;
        boolean zAreEqual2;
        Boolean boolValueOf5;
        C0U93 c0u93LIZIZ;
        List<C1373490ljk> listLIZIZ;
        boolean z2;
        C0U93 c0u93LIZIZ2;
        List<C1373490ljk> listLIZIZ2;
        boolean z3;
        LiveData<Boolean> liveDataLIZLLL;
        C692300Qyv c692300QyvY6;
        C0U93 c0u93LIZIZ3;
        List<C1373490ljk> listLIZIZ3;
        boolean z4;
        C0U93 c0u93LIZIZ4;
        List<C1373490ljk> listLIZIZ4;
        boolean z5;
        C0U93 c0u93LIZIZ5;
        List<C1373490ljk> listLIZIZ5;
        boolean z6;
        C0U93 c0u93LIZIZ6;
        List<C1373490ljk> listLIZIZ6;
        boolean z7;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LIZLLL;
        Pair pair;
        InterfaceC767530Twy interfaceC767530TwyX0 = x0();
        Boolean boolValueOf6 = null;
        if (interfaceC767530TwyX0 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyX0)) != null && (c1374920lm3LIZLLL = c0u93LIZLLL.LIZLLL()) != null && (pair = (Pair) c1374920lm3LIZLLL.getValue()) != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        boolean z8 = !(first instanceof AbstractC1373300ljR);
        InterfaceC767530Twy interfaceC767530TwyX02 = x0();
        if (interfaceC767530TwyX02 != null && (c0u93LIZIZ6 = C768780Tyz.LIZIZ(interfaceC767530TwyX02)) != null && (listLIZIZ6 = c0u93LIZIZ6.LIZIZ()) != null) {
            if ((listLIZIZ6 instanceof Collection) && listLIZIZ6.isEmpty()) {
                z7 = false;
                boolValueOf = Boolean.valueOf(z7);
            } else {
                for (C1373490ljk c1373490ljk : listLIZIZ6) {
                    if (c1373490ljk.LIZJ && (c1373490ljk.LIZ instanceof C0UCH)) {
                        z7 = true;
                        break;
                    }
                }
                z7 = false;
                boolValueOf = Boolean.valueOf(z7);
            }
        } else {
            boolValueOf = null;
        }
        InterfaceC767530Twy interfaceC767530TwyX03 = x0();
        if (interfaceC767530TwyX03 != null && (c0u93LIZIZ5 = C768780Tyz.LIZIZ(interfaceC767530TwyX03)) != null && (listLIZIZ5 = c0u93LIZIZ5.LIZIZ()) != null) {
            if ((listLIZIZ5 instanceof Collection) && listLIZIZ5.isEmpty()) {
                z6 = false;
                boolValueOf2 = Boolean.valueOf(z6);
            } else {
                for (C1373490ljk c1373490ljk2 : listLIZIZ5) {
                    if (c1373490ljk2.LIZJ && (c1373490ljk2.LIZ instanceof EditSlideSlipBottomStickerApi)) {
                        z6 = true;
                        break;
                    }
                }
                z6 = false;
                boolValueOf2 = Boolean.valueOf(z6);
            }
        } else {
            boolValueOf2 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyX04 = x0();
        if (interfaceC767530TwyX04 != null && (c0u93LIZIZ4 = C768780Tyz.LIZIZ(interfaceC767530TwyX04)) != null && (listLIZIZ4 = c0u93LIZIZ4.LIZIZ()) != null) {
            if ((listLIZIZ4 instanceof Collection) && listLIZIZ4.isEmpty()) {
                z5 = false;
                boolValueOf3 = Boolean.valueOf(z5);
            } else {
                for (C1373490ljk c1373490ljk3 : listLIZIZ4) {
                    if (c1373490ljk3.LIZJ && (c1373490ljk3.LIZ instanceof C0U8H)) {
                        z5 = true;
                        break;
                    }
                }
                z5 = false;
                boolValueOf3 = Boolean.valueOf(z5);
            }
        } else {
            boolValueOf3 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyX05 = x0();
        if (interfaceC767530TwyX05 != null && (c0u93LIZIZ3 = C768780Tyz.LIZIZ(interfaceC767530TwyX05)) != null && (listLIZIZ3 = c0u93LIZIZ3.LIZIZ()) != null) {
            if ((listLIZIZ3 instanceof Collection) && listLIZIZ3.isEmpty()) {
                z4 = false;
                boolValueOf4 = Boolean.valueOf(z4);
            } else {
                for (C1373490ljk c1373490ljk4 : listLIZIZ3) {
                    if (c1373490ljk4.LIZJ && (c1373490ljk4.LIZ instanceof C0GLT)) {
                        z4 = true;
                        break;
                    }
                }
                z4 = false;
                boolValueOf4 = Boolean.valueOf(z4);
            }
        } else {
            boolValueOf4 = null;
        }
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = x;
        C0SPH c0sph = (C0SPH) c680160QfL.getValue(this, kPropertyArr[5]);
        if (c0sph != null && (c692300QyvY6 = c0sph.Y6()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        boolean z9 = !zAreEqual;
        InfiniFilterApi infiniFilterApi = (InfiniFilterApi) this.i.getValue(this, kPropertyArr[6]);
        if (infiniFilterApi != null && (liveDataLIZLLL = infiniFilterApi.LIZLLL()) != null) {
            zAreEqual2 = Intrinsics.areEqual(liveDataLIZLLL.getValue(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        boolean z10 = !zAreEqual2;
        InterfaceC767530Twy interfaceC767530TwyX06 = x0();
        if (interfaceC767530TwyX06 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyX06)) != null && (listLIZIZ2 = c0u93LIZIZ2.LIZIZ()) != null) {
            if ((listLIZIZ2 instanceof Collection) && listLIZIZ2.isEmpty()) {
                z3 = false;
                boolValueOf5 = Boolean.valueOf(z3);
            } else {
                for (C1373490ljk c1373490ljk5 : listLIZIZ2) {
                    if (c1373490ljk5.LIZJ && (c1373490ljk5.LIZ instanceof InterfaceC418070GKs)) {
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
                boolValueOf5 = Boolean.valueOf(z3);
            }
        } else {
            boolValueOf5 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyX07 = x0();
        if (interfaceC767530TwyX07 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyX07)) != null && (listLIZIZ = c0u93LIZIZ.LIZIZ()) != null) {
            if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
                z2 = false;
                boolValueOf6 = Boolean.valueOf(z2);
            } else {
                for (C1373490ljk c1373490ljk6 : listLIZIZ) {
                    if (c1373490ljk6.LIZJ && (c1373490ljk6.LIZ instanceof C0UD0)) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                boolValueOf6 = Boolean.valueOf(z2);
            }
        }
        boolean zLJIIIIZZ = CreationReviewerExtKt.LJIIIIZZ((CreationData) this.n.getValue(this, x[10]));
        if (z8) {
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolValueOf, bool) && !Intrinsics.areEqual(boolValueOf2, bool) && !Intrinsics.areEqual(boolValueOf3, bool) && !Intrinsics.areEqual(boolValueOf4, bool) && z9 && z10 && !Intrinsics.areEqual(boolValueOf5, bool) && !Intrinsics.areEqual(boolValueOf6, bool) && !zLJIIIIZZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1373290ljQ c1373290ljQ = C1373290ljQ.LIZ;
        if (Intrinsics.areEqual(action, c1373290ljQ) && A.contains(reason.name())) {
            B0();
            return true;
        }
        if (Intrinsics.areEqual(action, c1373290ljQ)) {
            InfiniPlayControlComponentV3.u.getClass();
            if (InfiniPlayControlComponentV3.w.contains(reason.name())) {
                A0();
                B0();
                resume();
                return true;
            }
        }
        if (Intrinsics.areEqual(action, c1373290ljQ)) {
            InfiniPlayControlComponentV3.u.getClass();
            if (InfiniPlayControlComponentV3.x.contains(reason.name())) {
                A0();
                B0();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive && this.q) {
            CreativeMonitorExperiment.LJII("play_control_icon_show", new ALambdaS893S0100000_9(this, 980));
            if (this.p) {
                CreativeMonitorExperiment.LJII("play_bar_show", new ALambdaS893S0100000_9(this, 981));
            }
        }
        if (Intrinsics.areEqual(action, C1373420ljd.LIZ)) {
            InfiniPlayControlComponentV3.u.getClass();
            if (InfiniPlayControlComponentV3.w.contains(reason.name()) || InfiniPlayControlComponentV3.x.contains(reason.name())) {
                if (Intrinsics.areEqual(reason.name(), "StickerPreviewDelegate")) {
                    C1395270mIs.LIZJ(800L, new ALambdaS860S0100000_29(this, 1010));
                    return false;
                }
                if (Intrinsics.areEqual(reason.name(), "Brush") && CreationReviewerExtKt.j(this.f13445m.getCreationData()) && ((C760580Tll.LJIIJJI(u0().r5()) || C760580Tll.LJI(u0().r5())) && !QuickSwitchEditMultiMaterialOptiUIRememberPlayStatus.LIZ())) {
                    u0().tt0(0L, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                    resume();
                }
                I0();
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPlayControlComponentV2(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z2) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = z2;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC764920Tsl.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0TXP.class);
        this.l = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.f13445m = interfaceC756950Tfu;
        this.n = C680170QfM.LIZ(diContainer, CreationData.class);
        this.o = interfaceC756950Tfu.getData();
        this.r = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null) - C719500S4b.LIZ(2);
        this.s = "InfiniPlayControlComponentV2";
        this.f13446t = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.LOW);
        this.w = new C692300Qyv<>(Boolean.FALSE);
    }
}
