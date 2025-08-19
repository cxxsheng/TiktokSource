package com.ss.android.ugc.aweme.tools.infini.progressbar;

import X.AbstractC1373300ljR;
import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.AbstractC2401761ItP;
import X.C0GLT;
import X.C0SM6;
import X.C0SPH;
import X.C0TWZ;
import X.C0U8H;
import X.C0U93;
import X.C0UCH;
import X.C1373100lj7;
import X.C1373110lj8;
import X.C1373270ljO;
import X.C1373280ljP;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1373490ljk;
import X.C1374920lm3;
import X.C1395270mIs;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C693630R2o;
import X.C719500S4b;
import X.C760580Tll;
import X.C768780Tyz;
import X.C769280Tzn;
import X.InterfaceC1882870yzK;
import X.InterfaceC418070GKs;
import X.InterfaceC680210QfQ;
import X.InterfaceC731390Sfm;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC761450TnA;
import X.InterfaceC762870TpS;
import X.InterfaceC764920Tsl;
import X.InterfaceC767530Twy;
import Y.AObjectS289S0100000_29;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIRememberPlayStatus;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS28S0000100_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InfiniPlayControlComponentV3 extends UISlotComponent<InterfaceC731390Sfm, InfiniPlayControlSceneV3, C1373270ljO, C1373110lj8> implements InterfaceC680210QfQ, InterfaceC731390Sfm, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final C1373280ljP u;
    public static final /* synthetic */ KProperty<Object>[] v;
    public static final ArrayList<String> w;
    public static final ArrayList<String> x;
    public static final ArrayList<String> y;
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
    public final InterfaceC756950Tfu l;

    /* renamed from: m, reason: collision with root package name */
    public final InfiniProjectData f13447m;
    public boolean n;
    public boolean o;
    public final int p;
    public boolean q;
    public final String r;
    public final C679470QeE s;

    /* renamed from: t, reason: collision with root package name */
    public final C692300Qyv<Boolean> f13448t;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.s;
    }

    @Override // X.InterfaceC731390Sfm
    public final C692300Qyv a01() {
        return this.f13448t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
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
    public final Function0<C1373110lj8> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 1016);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373270ljO> getDefaultStates() {
        return AFLambdaS327S0000000_29.get$arr$(702);
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, v[0]);
    }

    public final InterfaceC767530Twy u0() {
        return (InterfaceC767530Twy) this.g.getValue(this, v[4]);
    }

    public final boolean s0() {
        boolean zX0 = x0();
        if (this.n && this.f13447m.isSingleVideo()) {
            zX0 = true;
        }
        boolean zZ0 = z0();
        if (zX0 && zZ0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        Pair<AbstractC2401761ItP, Boolean> value;
        super.onResume();
        if (getState().LIZ && (value = t0().R9().getValue()) != null) {
            setState(new ALambdaS913S0100000_29(value, (Pair<Integer, String>) 955));
        }
    }

    public final void A0() {
        final boolean z;
        boolean zAreEqual;
        C692300Qyv c692300QyvY6;
        final boolean z2 = true;
        if (s0() && this.n) {
            z = true;
        } else {
            z = false;
        }
        this.q = z;
        if (this.n) {
            setState(new ALambdaS28S0000100_29(t0().Op0() / 1000, 7));
        }
        C0SPH c0sph = (C0SPH) this.i.getValue(this, v[6]);
        if (c0sph != null && (c692300QyvY6 = c0sph.Y6()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        boolean z3 = !zAreEqual;
        if (!this.o || !z3) {
            z2 = false;
        }
        setState(new Function1<C1373270ljO, C1373270ljO>() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV3$resumeAll$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1373270ljO invoke(C1373270ljO c1373270ljO) {
                C1373270ljO setState = c1373270ljO;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return C1373270ljO.LIZ(setState, z, z2, this.o, false, 0, 0, null, false, 0, 2033);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC731390Sfm
    public final boolean Ex0() {
        InterfaceC764920Tsl interfaceC764920Tsl;
        MutableLiveData mutableLiveDataDj;
        C693630R2o c693630R2o;
        InterfaceC741680SwN interfaceC741680SwN;
        if (!this.o || ((interfaceC764920Tsl = (InterfaceC764920Tsl) this.f.getValue(this, v[3])) != null && (mutableLiveDataDj = interfaceC764920Tsl.dj()) != null && (c693630R2o = (C693630R2o) mutableLiveDataDj.getValue()) != null && (interfaceC741680SwN = (InterfaceC741680SwN) c693630R2o.peekContent()) != null && C760580Tll.LJIIIIZZ(interfaceC741680SwN))) {
            return false;
        }
        LivePhotoDraftModel livePhotoModel = this.l.getCreationData().getLivePhotoModel();
        if (livePhotoModel != null && livePhotoModel.getMode() == 3) {
            return false;
        }
        LivePhotoDraftModel livePhotoModel2 = this.l.getCreationData().getLivePhotoModel();
        if (livePhotoModel2 != null && livePhotoModel2.getMode() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC731390Sfm
    public final void resume() {
        boolean z;
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = v;
        C0SM6 c0sm6 = (C0SM6) c680160QfL.getValue(this, kPropertyArr[5]);
        if (c0sm6 != null && c0sm6.q6() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.f13447m.isMultiImage()) {
            if (getState().LJIIIZ) {
                t0().Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "music_beats_click");
                InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) this.d.getValue(this, kPropertyArr[1]);
                if (infiniProgressBarApi != null) {
                    infiniProgressBarApi.SI(C769280Tzn.LIZ);
                }
            }
        } else {
            t0().Mc0(t0().YT(), "music_beats_click");
            InfiniProgressBarApi infiniProgressBarApi2 = (InfiniProgressBarApi) this.d.getValue(this, kPropertyArr[1]);
            if (infiniProgressBarApi2 != null) {
                infiniProgressBarApi2.SI(C769280Tzn.LIZ);
            }
        }
        t0().rW(C1373100lj7.LIZIZ);
        setState(AFLambdaS387S0000000_29.get$arr$(337));
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0ljP] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "aiImageExpandApi", "getAiImageExpandApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/AIImageExpandApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "infiniLivePhotoApi", "getInfiniLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniLivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "beatLogicApi", "getBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "advApi", "getAdvApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "filterApi", "getFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniPlayControlComponentV3.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        u = new Object() { // from class: X.0ljP
        };
        w = CollectionsKt__CollectionsKt.arrayListOf("GenericEffectPanel", "Brush");
        x = CollectionsKt__CollectionsKt.arrayListOf("GenericTemplate", "PreviewScale", "StickerPreviewDelegate", "ADVANCE_EDITOR", "CROP", "UnifyAIGCLoadingPermanent");
        y = CollectionsKt__CollectionsKt.arrayListOf("EditVolume", "FilterPanel");
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean z;
        boolean z2;
        C0U93 c0u93LIZIZ;
        C1374920lm3 c1374920lm3LIZJ;
        InterfaceC767530Twy interfaceC767530TwyU0;
        super.onCreate();
        InterfaceC767530Twy interfaceC767530TwyU02 = u0();
        if (interfaceC767530TwyU02 != null) {
            interfaceC767530TwyU02.SE0(new C1373490ljk(this, this, true));
        }
        if (x0() && z0()) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        if (!z && !this.f13447m.isMultiImage() && !this.f13447m.isSlides()) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.o = z2;
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS913S0100000_29(this, 949));
        }
        if (this.b && (interfaceC767530TwyU0 = u0()) != null) {
            interfaceC767530TwyU0.SE0(new C1373490ljk(this, this, false));
        }
        InterfaceC767530Twy interfaceC767530TwyU03 = u0();
        if (interfaceC767530TwyU03 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyU03)) != null && (c1374920lm3LIZJ = c0u93LIZIZ.LIZJ()) != null) {
            c1374920lm3LIZJ.observe(this, new AObjectS289S0100000_29(this, 74));
        }
    }

    public final boolean x0() {
        SlideGenericTemplateModel slideGenericTemplateModel;
        LivePhotoDraftModel livePhotoModel;
        LivePhotoDraftModel livePhotoModel2;
        InfiniPackLivePhotoData livePhotoData;
        int iOp0 = (int) (t0().Op0() / 1000);
        if (!this.f13447m.isSingleVideo()) {
            InfiniPackLivePhotoData livePhotoData2 = t0().r5().getData().getLivePhotoData();
            Integer numValueOf = null;
            if (livePhotoData2 != null) {
                numValueOf = Integer.valueOf(livePhotoData2.getMode());
            }
            if ((numValueOf == null || ((numValueOf.intValue() != 2 && numValueOf.intValue() != 1) || (livePhotoData = t0().r5().getData().getLivePhotoData()) == null || !livePhotoData.checkValid() || !CreationReviewerExtKt.LLZZLLIL(this.l.getCreationData()))) && (!C0TWZ.LIZJ(this.l.getCreationData().getLivePhotoModel()) || (((livePhotoModel = this.l.getCreationData().getLivePhotoModel()) == null || livePhotoModel.getMode() != 2) && ((livePhotoModel2 = this.l.getCreationData().getLivePhotoModel()) == null || livePhotoModel2.getMode() != 1)))) {
                List<InfiniPackData> packData = this.l.getCreationData().getEditorData().getPackData();
                if ((packData instanceof Collection) && packData.isEmpty()) {
                    return false;
                }
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                    if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate()) {
                        Long type = slideGenericTemplateModel.getType();
                        long index = GenericTemplateType.Vimo.getIndex();
                        if (type == null || type.longValue() != index) {
                            Long type2 = slideGenericTemplateModel.getType();
                            long index2 = GenericTemplateType.PixelPlastic.getIndex();
                            if (type2 == null || type2.longValue() != index2) {
                            }
                        }
                        if (!this.f13447m.isSingleImage()) {
                            return false;
                        }
                    }
                }
                return false;
            }
        }
        if (iOp0 >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z0() {
        Object first;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        C692300Qyv c692300QyvY6;
        C0U93 c0u93LIZIZ;
        List<C1373490ljk> listLIZIZ;
        boolean z;
        C0U93 c0u93LIZIZ2;
        List<C1373490ljk> listLIZIZ2;
        boolean z2;
        C0U93 c0u93LIZIZ3;
        List<C1373490ljk> listLIZIZ3;
        boolean z3;
        C0U93 c0u93LIZIZ4;
        List<C1373490ljk> listLIZIZ4;
        boolean z4;
        C0U93 c0u93LIZIZ5;
        List<C1373490ljk> listLIZIZ5;
        boolean z5;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LIZLLL;
        Pair pair;
        InterfaceC767530Twy interfaceC767530TwyU0 = u0();
        Boolean boolValueOf5 = null;
        if (interfaceC767530TwyU0 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyU0)) != null && (c1374920lm3LIZLLL = c0u93LIZLLL.LIZLLL()) != null && (pair = (Pair) c1374920lm3LIZLLL.getValue()) != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        boolean z6 = !(first instanceof AbstractC1373300ljR);
        InterfaceC767530Twy interfaceC767530TwyU02 = u0();
        if (interfaceC767530TwyU02 != null && (c0u93LIZIZ5 = C768780Tyz.LIZIZ(interfaceC767530TwyU02)) != null && (listLIZIZ5 = c0u93LIZIZ5.LIZIZ()) != null) {
            if ((listLIZIZ5 instanceof Collection) && listLIZIZ5.isEmpty()) {
                z5 = false;
                boolValueOf = Boolean.valueOf(z5);
            } else {
                for (C1373490ljk c1373490ljk : listLIZIZ5) {
                    if (c1373490ljk.LIZJ && (c1373490ljk.LIZ instanceof C0UCH)) {
                        z5 = true;
                        break;
                    }
                }
                z5 = false;
                boolValueOf = Boolean.valueOf(z5);
            }
        } else {
            boolValueOf = null;
        }
        InterfaceC767530Twy interfaceC767530TwyU03 = u0();
        if (interfaceC767530TwyU03 != null && (c0u93LIZIZ4 = C768780Tyz.LIZIZ(interfaceC767530TwyU03)) != null && (listLIZIZ4 = c0u93LIZIZ4.LIZIZ()) != null) {
            if ((listLIZIZ4 instanceof Collection) && listLIZIZ4.isEmpty()) {
                z4 = false;
                boolValueOf2 = Boolean.valueOf(z4);
            } else {
                for (C1373490ljk c1373490ljk2 : listLIZIZ4) {
                    if (c1373490ljk2.LIZJ && (c1373490ljk2.LIZ instanceof EditSlideSlipBottomStickerApi)) {
                        z4 = true;
                        break;
                    }
                }
                z4 = false;
                boolValueOf2 = Boolean.valueOf(z4);
            }
        } else {
            boolValueOf2 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyU04 = u0();
        if (interfaceC767530TwyU04 != null && (c0u93LIZIZ3 = C768780Tyz.LIZIZ(interfaceC767530TwyU04)) != null && (listLIZIZ3 = c0u93LIZIZ3.LIZIZ()) != null) {
            if ((listLIZIZ3 instanceof Collection) && listLIZIZ3.isEmpty()) {
                z3 = false;
                boolValueOf3 = Boolean.valueOf(z3);
            } else {
                for (C1373490ljk c1373490ljk3 : listLIZIZ3) {
                    if (c1373490ljk3.LIZJ && (c1373490ljk3.LIZ instanceof C0U8H)) {
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
                boolValueOf3 = Boolean.valueOf(z3);
            }
        } else {
            boolValueOf3 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyU05 = u0();
        if (interfaceC767530TwyU05 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyU05)) != null && (listLIZIZ2 = c0u93LIZIZ2.LIZIZ()) != null) {
            if ((listLIZIZ2 instanceof Collection) && listLIZIZ2.isEmpty()) {
                z2 = false;
                boolValueOf4 = Boolean.valueOf(z2);
            } else {
                for (C1373490ljk c1373490ljk4 : listLIZIZ2) {
                    if (c1373490ljk4.LIZJ && (c1373490ljk4.LIZ instanceof C0GLT)) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                boolValueOf4 = Boolean.valueOf(z2);
            }
        } else {
            boolValueOf4 = null;
        }
        InterfaceC767530Twy interfaceC767530TwyU06 = u0();
        if (interfaceC767530TwyU06 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyU06)) != null && (listLIZIZ = c0u93LIZIZ.LIZIZ()) != null) {
            if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
                z = false;
                boolValueOf5 = Boolean.valueOf(z);
            } else {
                for (C1373490ljk c1373490ljk5 : listLIZIZ) {
                    if (c1373490ljk5.LIZJ && (c1373490ljk5.LIZ instanceof InterfaceC418070GKs)) {
                        z = true;
                        break;
                    }
                }
                z = false;
                boolValueOf5 = Boolean.valueOf(z);
            }
        }
        if (z6) {
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolValueOf, bool) && !Intrinsics.areEqual(boolValueOf2, bool) && !Intrinsics.areEqual(boolValueOf3, bool) && !Intrinsics.areEqual(boolValueOf4, bool) && !Intrinsics.areEqual(boolValueOf5, bool)) {
                C0SPH c0sph = (C0SPH) this.i.getValue(this, v[6]);
                if (c0sph == null || (c692300QyvY6 = c0sph.Y6()) == null || !Intrinsics.areEqual(c692300QyvY6.getValue(), bool)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive && this.o) {
            CreativeMonitorExperiment.LJII("play_control_icon_show", new ALambdaS893S0100000_9(this, 983));
            if (this.n) {
                CreativeMonitorExperiment.LJII("play_bar_show", new ALambdaS893S0100000_9(this, 984));
            }
        }
        if (Intrinsics.areEqual(action, C1373420ljd.LIZ)) {
            if (w.contains(reason.name()) || x.contains(reason.name())) {
                if (Intrinsics.areEqual(reason.name(), "StickerPreviewDelegate")) {
                    C1395270mIs.LIZJ(800L, new ALambdaS860S0100000_29(this, 1014));
                    return true;
                }
                if (Intrinsics.areEqual(reason.name(), "Brush") && CreationReviewerExtKt.j(this.l.getCreationData()) && ((C760580Tll.LJIIJJI(t0().r5()) || C760580Tll.LJI(t0().r5())) && !QuickSwitchEditMultiMaterialOptiUIRememberPlayStatus.LIZ())) {
                    t0().tt0(0L, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                    resume();
                }
                A0();
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1373290ljQ c1373290ljQ = C1373290ljQ.LIZ;
        if (Intrinsics.areEqual(action, c1373290ljQ) && y.contains(reason.name())) {
            this.q = false;
            setState(AFLambdaS387S0000000_29.get$arr$(335));
            return true;
        }
        if (Intrinsics.areEqual(action, c1373290ljQ) && w.contains(reason.name())) {
            if (getState().LIZJ) {
                setState(AFLambdaS387S0000000_29.get$arr$(334));
            }
            this.q = false;
            setState(AFLambdaS387S0000000_29.get$arr$(335));
            resume();
            return true;
        }
        if (!Intrinsics.areEqual(action, c1373290ljQ) || !x.contains(reason.name())) {
            return false;
        }
        if (getState().LIZJ) {
            setState(AFLambdaS387S0000000_29.get$arr$(334));
        }
        this.q = false;
        setState(AFLambdaS387S0000000_29.get$arr$(335));
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPlayControlComponentV3(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = z;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC761450TnA.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC764920Tsl.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.j = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.k = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.l = interfaceC756950Tfu;
        this.f13447m = interfaceC756950Tfu.getData();
        this.p = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null) - C719500S4b.LIZ(2);
        this.r = "InfiniPlayControlComponentV2";
        this.s = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.DEFAULT);
        this.f13448t = new C692300Qyv<>(Boolean.FALSE);
    }
}
