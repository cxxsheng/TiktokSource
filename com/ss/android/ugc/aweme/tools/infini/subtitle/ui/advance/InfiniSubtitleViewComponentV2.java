package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import X.AbstractC2274651Dts;
import X.C0S3G;
import X.C0S3P;
import X.C0SG0;
import X.C0SG4;
import X.C0SPH;
import X.C2274291DtI;
import X.C2312821FYf;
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
import X.C725280SQh;
import X.C733010SiO;
import X.C767190TwQ;
import X.InterfaceC1882870yzK;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC719570S4i;
import X.InterfaceC726790SWc;
import X.InterfaceC733950Sju;
import X.InterfaceC738570SrM;
import Y.AObjectS287S0100000_17;
import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitleData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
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
public final class InfiniSubtitleViewComponentV2 extends UIStateComponent<InterfaceC719570S4i, C719250S3c, C719170S2u> implements InterfaceC719570S4i, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] L;
    public final Lazy A;
    public final String B;
    public EnterType C;
    public String D;
    public final Function0<C719250S3c> E;
    public final Function0<C719170S2u> F;
    public final Lazy G;
    public final C0S3P H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public C2312821FYf f13508J;
    public final Lazy K;
    public final int a;
    public final AbstractC2274651Dts b;
    public final ObjectContainer c;
    public final String d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C733010SiO j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13509m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f13510t;
    public final C692300Qyv<Boolean> u;
    public final C694510R5y<Unit> v;
    public final C694510R5y<Unit> w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC719570S4i
    public final C705340Rer<Unit> L1() {
        return this.v;
    }

    @Override // X.InterfaceC719570S4i
    public final C692300Qyv Og() {
        return this.u;
    }

    @Override // X.InterfaceC719570S4i
    public final C705340Rer<Unit> V6() {
        return this.w;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C719250S3c> getDefaultStates() {
        return this.E;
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
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C719170S2u> getSceneActions() {
        return this.F;
    }

    @Override // X.InterfaceC719570S4i
    public final LiveData<Boolean> y0() {
        return this.f13510t;
    }

    public final InfiniSubtitleSceneV2 A0() {
        return (InfiniSubtitleSceneV2) this.A.getValue();
    }

    public final C719530S4e B0() {
        return (C719530S4e) this.r.getValue(this, L[13]);
    }

    public final EditStickerAdaptApi Bg1() {
        return (EditStickerAdaptApi) this.q.getValue(this, L[12]);
    }

    @Override // X.InterfaceC719570S4i
    public final void Cc0() throws Resources.NotFoundException {
        this.C = EnterType.ALL;
        LJJLIIIIJ(false);
    }

    public final InfiniWindowsPreviewApi D0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, L[0]);
    }

    @Override // X.InterfaceC719570S4i
    public final boolean F7() {
        if (this.C == EnterType.EDIT) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC719570S4i
    public final void bd() throws Resources.NotFoundException {
        this.C = EnterType.STYLE;
        LJJLIIIIJ(false);
        A0().LLLLLL();
    }

    @Override // X.InterfaceC719570S4i
    public final void dh() throws Resources.NotFoundException {
        this.C = EnterType.EDIT;
        LJJLIIIIJ(false);
        A0().LLLILZ();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, L[1]);
    }

    public final C0SPH s0() {
        return (C0SPH) this.o.getValue(this, L[10]);
    }

    public final C0SG4 t0() {
        return (C0SG4) this.s.getValue(this, L[14]);
    }

    public final InfiniSubtitleDataComponent u0() {
        return (InfiniSubtitleDataComponent) this.f13509m.getValue(this, L[8]);
    }

    public final InfiniSubtitleWorkerComponent x0() {
        return (InfiniSubtitleWorkerComponent) this.k.getValue(this, L[6]);
    }

    public final C719490S4a z0() {
        return (C719490S4a) this.z.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        D0().Q10().observe(this, new AObjectS287S0100000_17(this, 137));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "infiniSubtitlesStickerComponent", "getInfiniSubtitlesStickerComponent()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitlesStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "infiniSubtitleMusicChangeChecker", "getInfiniSubtitleMusicChangeChecker()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/utils/InfiniSubtitleMusicChangeChecker;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "infiniSubtitleWorkerApi", "getInfiniSubtitleWorkerApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/InfiniSubtitleWorkerComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "infiniSubtitleDataApi", "getInfiniSubtitleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/InfiniSubtitleDataComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "infiniMusicPanelComponentApi", "getInfiniMusicPanelComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "advanceApi", "getAdvanceApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "undoApi", "getUndoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "subtitleEditor", "getSubtitleEditor()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/SubtitleEditor;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniSubtitleViewComponentV2.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl15);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
    }

    public final void E0(boolean z) {
        C692300Qyv c692300QyvY6;
        InterfaceC726790SWc interfaceC726790SWc;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        C680150QfK c680150QfK = this.l;
        KProperty<?>[] kPropertyArr = L;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[7])).zo0().LIZJ((InterfaceC429660GmH) this.G.getValue());
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) this.j.getValue(this, kPropertyArr[5]);
        if (editSlideSlipBottomStickerApi != null) {
            editSlideSlipBottomStickerApi.LLJJ(true);
        }
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe = Bg1().ce();
        if (liveDataCe != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJJIII(true);
        }
        C2312821FYf c2312821FYf = this.f13508J;
        if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.I.getValue()) != null) {
            interfaceC726790SWc.LIZ(c2312821FYf);
        }
        if (this.b.isAdded(A0())) {
            this.b.hide(A0());
        }
        C692300Qyv<Boolean> c692300Qyv = this.u;
        Boolean bool = Boolean.FALSE;
        c692300Qyv.LJFF(bool);
        A0().LLLLLJLJLL(new ALambdaS130S0110000_17(this, z, 9), false);
        C0SPH c0sphS0 = s0();
        if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), bool)) {
            D0().rL(null, new C767190TwQ(true, 0.0f, 0.0f, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136), true, null);
            ((InfiniGesturesApi) this.i.getValue(this, kPropertyArr[4])).Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        }
        u0().x0().getEditor().LJIIZILJ().endTransaction();
        D0().Mc0(InfiniWindowsPreviewApi.LoopMode.LOOP_NONE_AND_PLAY_ONCE, "subtitlePanel");
    }

    public final void LJJLIIIIJ(boolean z) throws Resources.NotFoundException {
        C692300Qyv c692300QyvY6;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC726790SWc interfaceC726790SWc;
        InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponentX0 = x0();
        C0S3P callback = this.H;
        infiniSubtitleWorkerComponentX0.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        infiniSubtitleWorkerComponentX0.l = callback;
        C680150QfK c680150QfK = this.l;
        KProperty<?>[] kPropertyArr = L;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[7])).zo0().LIZIZ((InterfaceC429660GmH) this.G.getValue());
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) this.j.getValue(this, kPropertyArr[5]);
        if (editSlideSlipBottomStickerApi != null) {
            editSlideSlipBottomStickerApi.LLJJ(false);
        }
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe = Bg1().ce();
        if (liveDataCe != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJJIII(false);
            if (this.f13508J == null) {
                Function0<InterfaceC733950Sju> value2 = Bg1().ce().getValue();
                Intrinsics.checkNotNull(value2);
                this.f13508J = new C2312821FYf(700, new SubtitleGestureInterceptor(value2, (((C706770RhA.LIZJ(C2274291DtI.LJ(this)) - ((int) UIUtils.dip2Px(C2274291DtI.LJ(this), 56))) - ((int) UIUtils.dip2Px(C2274291DtI.LJ(this), 308))) - C706770RhA.LJIILIIL(C2274291DtI.LJ(this))) - C706770RhA.LJFF(C2274291DtI.LJ(this)), (C0S3G) this.K.getValue()));
            }
            C2312821FYf c2312821FYf = this.f13508J;
            if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.I.getValue()) != null) {
                interfaceC726790SWc.LJ(c2312821FYf);
            }
        }
        PackEditorRuntime packEditorRuntimeLIZ = C717730Ryq.LIZ(D0(), D0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ != null) {
            PackEditor.LIZ(packEditorRuntimeLIZ);
        }
        ((InfiniSubtitlesStickerComponent) this.g.getValue(this, kPropertyArr[2])).F0();
        PackEditorRuntime packEditorRuntimeLIZ2 = C717730Ryq.LIZ(D0(), D0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ2 != null) {
            packEditorRuntimeLIZ2.LIZIZ();
        }
        if (!this.b.isAdded(A0())) {
            this.b.add(this.a, A0(), this.d);
        } else if (!this.b.isShowing(A0())) {
            this.b.show(A0());
        }
        this.u.LJFF(Boolean.TRUE);
        C0SPH c0sphS0 = s0();
        if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.FALSE)) {
            D0().rL(null, new C767190TwQ(false, (int) UIUtils.dip2Px(C2274291DtI.LJ(this), 56), (int) UIUtils.dip2Px(C2274291DtI.LJ(this), 308), 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136), true, null);
            ((InfiniGesturesApi) this.i.getValue(this, kPropertyArr[4])).Kv(InfiniGesturesApi.GesturesMode.STICKER_ONLY);
        }
        u0().z0();
        A0().LLLLLJLJLL(null, true);
        getState().LIZIZ = z;
        C0SG4 c0sg4T0 = t0();
        if (c0sg4T0 != null) {
            c0sg4T0.LIZJ(u0().x0().getData(), DataDiff$Stage.ADVANCE_AUTO_SUBTITLE, C725280SQh.LIZIZ);
        }
        this.D = D0().r5().getEditor().LIZ.LJII().LIZLLL().getUUID();
        u0().x0().getEditor().LJIIZILJ().beginTransaction();
    }

    /* JADX WARN: Type inference failed for: r0v58, types: [X.0S3P] */
    public InfiniSubtitleViewComponentV2(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = R.id.zgh;
        this.b = parentScene;
        this.c = diContainer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStateComponent#");
        sb.append(InfiniSubtitleViewComponentV2.class.getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.d = StringBuilderCache.release(sb);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, InfiniSubtitlesStickerComponent.class);
        this.h = C680170QfM.LIZ(diContainer, C0SG0.class);
        this.i = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.j = new C733010SiO(diContainer);
        this.k = C680170QfM.LIZ(diContainer, InfiniSubtitleWorkerComponent.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.f13509m = C680170QfM.LIZ(diContainer, InfiniSubtitleDataComponent.class);
        this.n = C680170QfM.LIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.p = C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
        this.q = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.r = C680170QfM.LIZ(diContainer, C719530S4e.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0SG4.class);
        Boolean bool = Boolean.FALSE;
        this.f13510t = new MutableLiveData<>(bool);
        this.u = new C692300Qyv<>(bool);
        this.v = new C694510R5y<>();
        this.w = new C694510R5y<>();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 810));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 809));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 793));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 794));
        this.B = "InfiniSubtitleViewComponentV2";
        this.C = EnterType.ALL;
        this.E = AFLambdaS315S0000000_17.get$arr$(333);
        this.F = new ALambdaS848S0100000_17(this, 808);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 792));
        this.H = new InterfaceC738570SrM() { // from class: X.0S3P
            @Override // X.InterfaceC738570SrM
            public final void LJI() {
                this.LIZ.A0().getClass();
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZIZ() {
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2A0 = this.LIZ.A0();
                infiniSubtitleSceneV2A0.getClass();
                C620802Nn.LIZ(new ALambdaS848S0100000_17(infiniSubtitleSceneV2A0, 785));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJ() {
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2A0 = this.LIZ.A0();
                infiniSubtitleSceneV2A0.getClass();
                C620802Nn.LIZ(new ALambdaS848S0100000_17(infiniSubtitleSceneV2A0, 789));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJII(String str) {
                InfiniSubtitleData infiniSubtitleData = this.LIZ.u0().i;
                if (infiniSubtitleData != null) {
                    infiniSubtitleData.setTranslationLanguage(str);
                }
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZLLL(Function1<? super Boolean, Unit> function1) {
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2A0 = this.LIZ.A0();
                infiniSubtitleSceneV2A0.getClass();
                C620802Nn.LIZ(new ALambdaS542S0200000_17(infiniSubtitleSceneV2A0, (InfiniSubtitleSceneV2) function1, (Function1<? super Boolean, Unit>) 85));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJFF(boolean z) {
                InfiniSubtitleData infiniSubtitleData = this.LIZ.u0().i;
                if (infiniSubtitleData != null) {
                    infiniSubtitleData.setEnableMandarinTranslation(Boolean.valueOf(z));
                }
                this.LIZ.A0().LLJJJIL(z);
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZ(boolean z) {
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2A0 = this.LIZ.A0();
                infiniSubtitleSceneV2A0.getClass();
                if (!z) {
                    C620802Nn.LIZ(new ALambdaS848S0100000_17(infiniSubtitleSceneV2A0, 784));
                    return;
                }
                SubtitleExtentionsKt.LIZ = "";
                infiniSubtitleSceneV2A0.pause();
                infiniSubtitleSceneV2A0.D.clear();
                C716340Rwb.LIZ.clear();
                C716340Rwb.LIZIZ.clear();
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZJ(List<UtteranceWithWords> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                InfiniSubtitleDataComponent infiniSubtitleDataComponentU0 = this.LIZ.u0();
                infiniSubtitleDataComponentU0.getClass();
                infiniSubtitleDataComponentU0.k = list;
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2A0 = this.LIZ.A0();
                infiniSubtitleSceneV2A0.getClass();
                if (!list.isEmpty()) {
                    HandlerC285110Azi handlerC285110Azi = infiniSubtitleSceneV2A0.x;
                    if (handlerC285110Azi == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                        handlerC285110Azi = null;
                    }
                    QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
                    infiniSubtitleSceneV2A0.LLJJIJIL(list);
                    infiniSubtitleSceneV2A0.f13507t = false;
                }
            }

            @Override // X.InterfaceC738570SrM
            public final void LJIIIIZZ(List<UtteranceWithWords> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                InfiniSubtitleDataComponent infiniSubtitleDataComponentU0 = this.LIZ.u0();
                infiniSubtitleDataComponentU0.getClass();
                infiniSubtitleDataComponentU0.l = list;
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2A0 = this.LIZ.A0();
                infiniSubtitleSceneV2A0.getClass();
                if (!list.isEmpty()) {
                    HandlerC285110Azi handlerC285110Azi = infiniSubtitleSceneV2A0.x;
                    if (handlerC285110Azi == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                        handlerC285110Azi = null;
                    }
                    QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
                    infiniSubtitleSceneV2A0.LLJJJ(list);
                }
            }
        };
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 791));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 790));
    }
}
