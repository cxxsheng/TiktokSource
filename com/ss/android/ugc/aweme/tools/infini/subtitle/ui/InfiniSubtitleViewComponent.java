package com.ss.android.ugc.aweme.tools.infini.subtitle.ui;

import X.AbstractC2274651Dts;
import X.C0S3D;
import X.C0S3Q;
import X.C0SG0;
import X.C0U8H;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C425660Gfp;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C705340Rer;
import X.C706770RhA;
import X.C717730Ryq;
import X.C719170S2u;
import X.C719250S3c;
import X.C719490S4a;
import X.C719530S4e;
import X.C733020SiP;
import X.C733030SiQ;
import X.C767190TwQ;
import X.InterfaceC1882870yzK;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC719580S4j;
import X.InterfaceC719600S4l;
import X.InterfaceC726790SWc;
import X.InterfaceC733950Sju;
import X.InterfaceC738570SrM;
import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitleData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.subtitle.SubtitleGestureInterceptor;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS130S0110000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniSubtitleViewComponent extends UIStateComponent<InterfaceC719580S4j, C719250S3c, C719170S2u> implements InterfaceC719580S4j, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] I;
    public final Function0<C719170S2u> A;
    public final Lazy B;
    public final C0S3Q C;
    public final Lazy D;
    public C2312821FYf E;
    public final Lazy F;
    public boolean G;
    public final String H;
    public final int a;
    public final AbstractC2274651Dts b;
    public final ObjectContainer c;
    public final MutableLiveData<Boolean> d;
    public final C694510R5y<Unit> e;
    public final String f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C733020SiP l;

    /* renamed from: m, reason: collision with root package name */
    public final C733030SiQ f13500m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680160QfL r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13501t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Function0<C719250S3c> z;

    @Override // X.InterfaceC719580S4j
    public final void Vb() {
    }

    @Override // X.InterfaceC719580S4j
    public final C705340Rer<Unit> L1() {
        return this.e;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C719250S3c> getDefaultStates() {
        return this.z;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.H;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C719170S2u> getSceneActions() {
        return this.A;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // X.InterfaceC719580S4j
    public final LiveData<Boolean> y0() {
        return this.d;
    }

    @Override // X.InterfaceC719580S4j
    public final C692300Qyv Og() {
        return new C692300Qyv(Boolean.FALSE);
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.g.getValue(this, I[0]);
    }

    public final EditStickerAdaptApi Bg1() {
        return (EditStickerAdaptApi) this.s.getValue(this, I[13]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.i.getValue(this, I[2]);
    }

    public final InfiniSubtitleDataComponent s0() {
        return (InfiniSubtitleDataComponent) this.p.getValue(this, I[9]);
    }

    public final InfiniSubtitleWorkerComponent t0() {
        return (InfiniSubtitleWorkerComponent) this.n.getValue(this, I[7]);
    }

    public final C719490S4a u0() {
        return (C719490S4a) this.x.getValue();
    }

    public final InfiniSubtitleScene x0() {
        return (InfiniSubtitleScene) this.y.getValue();
    }

    public final C719530S4e z0() {
        return (C719530S4e) this.f13501t.getValue(this, I[14]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "infiniSubtitlesStickerComponent", "getInfiniSubtitlesStickerComponent()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitlesStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "infiniSubtitleMusicChangeChecker", "getInfiniSubtitleMusicChangeChecker()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/utils/InfiniSubtitleMusicChangeChecker;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "infiniSubtitleWorkerApi", "getInfiniSubtitleWorkerApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/InfiniSubtitleWorkerComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "infiniSubtitleDataApi", "getInfiniSubtitleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/InfiniSubtitleDataComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "infiniMusicPanelComponentApi", "getInfiniMusicPanelComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "infiniSubtitlesStickerApi", "getInfiniSubtitlesStickerApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitlesStickerApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniSubtitleViewComponent.class, "subtitleEditor", "getSubtitleEditor()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/SubtitleEditor;", 0);
        Reflection.property1(propertyReference1Impl15);
        I = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
    }

    public final void D0(String str) {
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.r.getValue(this, I[11]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.SUBTITLE, str, new ALambdaS848S0100000_17(this, 756), null, C425660Gfp.LIZ(getCreationData()));
        }
    }

    public final void B0(boolean z) {
        InterfaceC726790SWc interfaceC726790SWc;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        C680150QfK c680150QfK = this.o;
        KProperty<?>[] kPropertyArr = I;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[8])).zo0().LIZJ((InterfaceC429660GmH) this.B.getValue());
        if (this.G) {
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) this.l.getValue(this, kPropertyArr[5]);
            if (editSlideSlipBottomStickerApi != null) {
                editSlideSlipBottomStickerApi.LLJJ(true);
            }
            C0U8H c0u8h = (C0U8H) this.f13500m.getValue(this, kPropertyArr[6]);
            if (c0u8h != null) {
                c0u8h.LLJJ(true);
            }
        }
        EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
        if (editStickerAdaptApiBg1 != null && (liveDataCe = editStickerAdaptApiBg1.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJJIII(true);
        }
        C2312821FYf c2312821FYf = this.E;
        if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.D.getValue()) != null) {
            interfaceC726790SWc.LIZ(c2312821FYf);
        }
        if (this.b.isAdded(x0())) {
            this.b.hide(x0());
        }
        x0().LLLLLIL(new ALambdaS130S0110000_17(this, z, 8), false);
        A0().rL(null, new C767190TwQ(true, 0.0f, 0.0f, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136), true, null);
        ((InfiniGesturesApi) this.k.getValue(this, kPropertyArr[4])).Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        D0("hide_subtitle");
    }

    @Override // X.InterfaceC719580S4j
    public final void LJJLIIIIJ(boolean z) throws Resources.NotFoundException {
        boolean zS8;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC726790SWc interfaceC726790SWc;
        InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponentT0 = t0();
        C0S3Q callback = this.C;
        infiniSubtitleWorkerComponentT0.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        infiniSubtitleWorkerComponentT0.l = callback;
        C680150QfK c680150QfK = this.o;
        KProperty<?>[] kPropertyArr = I;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[8])).zo0().LIZIZ((InterfaceC429660GmH) this.B.getValue());
        C0U8H c0u8h = (C0U8H) this.f13500m.getValue(this, kPropertyArr[6]);
        if (c0u8h != null) {
            zS8 = c0u8h.s8();
        } else {
            zS8 = true;
        }
        this.G = zS8;
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) this.l.getValue(this, kPropertyArr[5]);
        if (editSlideSlipBottomStickerApi != null) {
            editSlideSlipBottomStickerApi.LLJJ(false);
        }
        C0U8H c0u8h2 = (C0U8H) this.f13500m.getValue(this, kPropertyArr[6]);
        if (c0u8h2 != null) {
            c0u8h2.LLJJ(false);
        }
        EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
        if (editStickerAdaptApiBg1 != null && (liveDataCe = editStickerAdaptApiBg1.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJJIII(false);
            if (this.E == null) {
                EditStickerAdaptApi editStickerAdaptApiBg12 = Bg1();
                Intrinsics.checkNotNull(editStickerAdaptApiBg12);
                Function0<InterfaceC733950Sju> value2 = editStickerAdaptApiBg12.ce().getValue();
                Intrinsics.checkNotNull(value2);
                this.E = new C2312821FYf(700, new SubtitleGestureInterceptor(value2, (((C706770RhA.LIZJ(C2274291DtI.LJ(this)) - ((int) UIUtils.dip2Px(C2274291DtI.LJ(this), 56))) - ((int) UIUtils.dip2Px(C2274291DtI.LJ(this), 308))) - C706770RhA.LJIILIIL(C2274291DtI.LJ(this))) - C706770RhA.LJFF(C2274291DtI.LJ(this)), (C0S3D) this.F.getValue()));
            }
            C2312821FYf c2312821FYf = this.E;
            if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.D.getValue()) != null) {
                interfaceC726790SWc.LJ(c2312821FYf);
            }
        }
        PackEditorRuntime packEditorRuntimeLIZ = C717730Ryq.LIZ(A0(), A0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ != null) {
            PackEditor.LIZ(packEditorRuntimeLIZ);
        }
        ((InfiniSubtitlesStickerComponent) this.h.getValue(this, kPropertyArr[1])).F0();
        PackEditorRuntime packEditorRuntimeLIZ2 = C717730Ryq.LIZ(A0(), A0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ2 != null) {
            packEditorRuntimeLIZ2.LIZIZ();
        }
        if (!this.b.isAdded(x0())) {
            this.b.add(this.a, x0(), this.f);
        } else if (!this.b.isShowing(x0())) {
            this.b.show(x0());
        }
        A0().rL(null, new C767190TwQ(false, (int) UIUtils.dip2Px(C2274291DtI.LJ(this), 56), (int) UIUtils.dip2Px(C2274291DtI.LJ(this), 308), 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136), true, null);
        ((InfiniGesturesApi) this.k.getValue(this, kPropertyArr[4])).Kv(InfiniGesturesApi.GesturesMode.STICKER_ONLY);
        s0().z0();
        x0().LLLLLIL(null, true);
        getState().LIZIZ = z;
        D0("show_subtitle");
    }

    @Override // X.InterfaceC719580S4j
    public final void KG(String subPanel, String str) {
        Intrinsics.checkNotNullParameter(subPanel, "subPanel");
    }

    /* JADX WARN: Type inference failed for: r0v54, types: [X.0S3Q] */
    public InfiniSubtitleViewComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = R.id.zgg;
        this.b = parentScene;
        this.c = diContainer;
        this.d = new MutableLiveData<>(Boolean.FALSE);
        this.e = new C694510R5y<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStateComponent#");
        sb.append(InfiniSubtitleViewComponent.class.getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.f = StringBuilderCache.release(sb);
        this.g = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniSubtitlesStickerComponent.class);
        this.i = C680170QfM.LIZ(diContainer, CreationData.class);
        this.j = C680170QfM.LIZ(diContainer, C0SG0.class);
        this.k = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.l = new C733020SiP(diContainer);
        this.f13500m = new C733030SiQ(diContainer);
        this.n = C680170QfM.LIZ(diContainer, InfiniSubtitleWorkerComponent.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.p = C680170QfM.LIZ(diContainer, InfiniSubtitleDataComponent.class);
        this.q = C680170QfM.LIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.r = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC719600S4l.class);
        this.s = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f13501t = C680170QfM.LIZ(diContainer, C719530S4e.class);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 776));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 775));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 774));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 755));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 757));
        this.z = AFLambdaS315S0000000_17.get$arr$(325);
        this.A = new ALambdaS848S0100000_17(this, 773);
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 754));
        this.C = new InterfaceC738570SrM() { // from class: X.0S3Q
            @Override // X.InterfaceC738570SrM
            public final void LIZIZ() {
                InfiniSubtitleScene infiniSubtitleSceneX0 = this.LIZ.x0();
                infiniSubtitleSceneX0.getClass();
                C620802Nn.LIZ(new ALambdaS848S0100000_17(infiniSubtitleSceneX0, 747));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJ() {
                InfiniSubtitleScene infiniSubtitleSceneX0 = this.LIZ.x0();
                infiniSubtitleSceneX0.getClass();
                C620802Nn.LIZ(new ALambdaS848S0100000_17(infiniSubtitleSceneX0, 751));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJI() {
                this.LIZ.x0().getUiActions().LJJ.invoke();
            }

            @Override // X.InterfaceC738570SrM
            public final void LJII(String str) {
                InfiniSubtitleData infiniSubtitleData = this.LIZ.s0().i;
                if (infiniSubtitleData != null) {
                    infiniSubtitleData.setTranslationLanguage(str);
                }
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZLLL(Function1<? super Boolean, Unit> function1) {
                InfiniSubtitleScene infiniSubtitleSceneX0 = this.LIZ.x0();
                infiniSubtitleSceneX0.getClass();
                C620802Nn.LIZ(new ALambdaS542S0200000_17(infiniSubtitleSceneX0, (InfiniSubtitleScene) function1, (Function1<? super Boolean, Unit>) 82));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJFF(boolean z) {
                InfiniSubtitleData infiniSubtitleData = this.LIZ.s0().i;
                if (infiniSubtitleData != null) {
                    infiniSubtitleData.setEnableMandarinTranslation(Boolean.valueOf(z));
                }
                this.LIZ.x0().LLJJJIL(z);
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZ(boolean z) {
                InfiniSubtitleScene infiniSubtitleSceneX0 = this.LIZ.x0();
                infiniSubtitleSceneX0.getClass();
                if (!z) {
                    C620802Nn.LIZ(new ALambdaS848S0100000_17(infiniSubtitleSceneX0, 746));
                    return;
                }
                SubtitleExtentionsKt.LIZ = "";
                infiniSubtitleSceneX0.pause();
                infiniSubtitleSceneX0.C.clear();
                C716340Rwb.LIZ.clear();
                C716340Rwb.LIZIZ.clear();
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZJ(List<UtteranceWithWords> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                InfiniSubtitleDataComponent infiniSubtitleDataComponentS0 = this.LIZ.s0();
                infiniSubtitleDataComponentS0.getClass();
                infiniSubtitleDataComponentS0.k = list;
                InfiniSubtitleScene infiniSubtitleSceneX0 = this.LIZ.x0();
                infiniSubtitleSceneX0.getClass();
                if (!list.isEmpty()) {
                    HandlerC285110Azi handlerC285110Azi = infiniSubtitleSceneX0.w;
                    if (handlerC285110Azi == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                        handlerC285110Azi = null;
                    }
                    QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
                    infiniSubtitleSceneX0.LLJJIJIL(list);
                }
            }

            @Override // X.InterfaceC738570SrM
            public final void LJIIIIZZ(List<UtteranceWithWords> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                InfiniSubtitleDataComponent infiniSubtitleDataComponentS0 = this.LIZ.s0();
                infiniSubtitleDataComponentS0.getClass();
                infiniSubtitleDataComponentS0.l = list;
                InfiniSubtitleScene infiniSubtitleSceneX0 = this.LIZ.x0();
                infiniSubtitleSceneX0.getClass();
                if (!list.isEmpty()) {
                    HandlerC285110Azi handlerC285110Azi = infiniSubtitleSceneX0.w;
                    if (handlerC285110Azi == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                        handlerC285110Azi = null;
                    }
                    QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
                    infiniSubtitleSceneX0.LLJJIJIL(list);
                }
            }
        };
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 753));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 752));
        this.G = true;
        String simpleName = InfiniSubtitleViewComponent.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.H = simpleName;
    }
}
