package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2;

import X.AbstractC2274651Dts;
import X.C014W;
import X.C0CZA;
import X.C0S4R;
import X.C0SG4;
import X.C0SLT;
import X.C0SM3;
import X.C0SM4;
import X.C0SM6;
import X.C0SP2;
import X.C0SP7;
import X.C0SP8;
import X.C0SP9;
import X.C0SPD;
import X.C0SPE;
import X.C0SPH;
import X.C0SRC;
import X.C0XD9;
import X.C1323804zx;
import X.C1882890yzM;
import X.C1882900yzN;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2402011Ito;
import X.C3058010j;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C711530Roq;
import X.C718060RzN;
import X.C719590S4k;
import X.C721230SAs;
import X.C721520SBv;
import X.C723210SIi;
import X.C724450SNc;
import X.C724940SOz;
import X.C726150STq;
import X.C727340SYf;
import X.C754690TcG;
import X.C756970Tfw;
import X.C800350VLa;
import X.InterfaceC1882870yzK;
import X.InterfaceC730710Seg;
import X.InterfaceC738050SqW;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import Y.ACListenerS40S0100000_2;
import Y.AFunctionS450S0100000_17;
import Y.AObjectS287S0100000_17;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.performance.PreloadSceneConfigId;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.performance.ICrashReportService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bean.ShowEditorFrom;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS130S0110000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAdvanceEditorComponentV2 extends UIGroupLogicComponent<C0SPH> implements InterfaceC1882870yzK, C0SPH {
    public static final /* synthetic */ KProperty<Object>[] S;
    public C0SPE A;
    public ADVEditorStickerApi B;
    public C0SPD C;
    public C0SP2 D;
    public ADVEditorLegacyLogicComponent E;
    public final C692300Qyv<Boolean> F;
    public final C692300Qyv<ShowEditorFrom> G;
    public final String H;
    public InfiniWindowsPreviewApi.LoopMode I;

    /* renamed from: J, reason: collision with root package name */
    public AbstractC2274651Dts f13133J;
    public ADVEditorNavigationBarAPI K;
    public final List<C0SP9> L;
    public final Lazy M;
    public final C692300Qyv<Boolean> N;

    /* renamed from: O, reason: collision with root package name */
    public C0CZA f13134O;
    public final C724940SOz P;
    public boolean Q;
    public final C727340SYf R;
    public final AbstractC2274651Dts j;
    public final int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13135m;
    public final Lazy n;
    public final Lazy o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13136t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final C680160QfL w;
    public final C680160QfL x;
    public final C680160QfL y;
    public final C680160QfL z;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.k;
    }

    @Override // X.C0SPH
    public final C692300Qyv LJJLIIIJLJLI() {
        return this.G;
    }

    @Override // X.C0SPH
    public final C724940SOz Qe0() {
        return this.P;
    }

    @Override // X.C0SPH
    public final C692300Qyv Y6() {
        return this.F;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.H;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0SPH
    public final void f0() {
        C0SPE c0spe = this.A;
        if (c0spe != null) {
            c0spe.f0();
        }
    }

    @Override // X.C0SPH
    public final void pause() {
        C0SPD c0spd = this.C;
        if (c0spd != null) {
            c0spd.pause();
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int B0() {
        if (C3058010j.LIZ()) {
            return 0;
        }
        return R.anim.__res_0x7f010125;
    }

    public final NLEEditorContext E0() {
        ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent = this.E;
        if (aDVEditorLegacyLogicComponent == null) {
            return null;
        }
        return aDVEditorLegacyLogicComponent.f40();
    }

    @Override // X.C0SPH
    public final C692300Qyv EC0() {
        return (C692300Qyv) this.l.getValue();
    }

    public final InfiniWindowsPreviewApi F0() {
        return (InfiniWindowsPreviewApi) this.s.getValue(this, S[3]);
    }

    public final InfiniMusicPanelComponentApi I0() {
        return (InfiniMusicPanelComponentApi) this.u.getValue(this, S[5]);
    }

    @Override // X.C0SPH
    public final void Ji() {
        ADVEditorStickerApi aDVEditorStickerApi = this.B;
        if (aDVEditorStickerApi != null) {
            aDVEditorStickerApi.wp(false);
        }
    }

    public final C0SP7 N0() {
        return (C0SP7) this.y.getValue(this, S[9]);
    }

    public final List<C0SP8> O0() {
        return (List) this.f13135m.getValue();
    }

    @Override // X.C0SPH
    public final int P80() {
        return ((Number) this.n.getValue()).intValue();
    }

    @Override // X.C0SPH
    public final int dc() {
        return ((Number) this.o.getValue()).intValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.p.getValue(this, S[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0SPH
    public final BaseSticker F9() {
        MutableLiveData mutableLiveDataPU0;
        ADVEditorStickerApi aDVEditorStickerApi = this.B;
        if (aDVEditorStickerApi != null && (mutableLiveDataPU0 = aDVEditorStickerApi.pU0()) != null) {
            return (BaseSticker) mutableLiveDataPU0.getValue();
        }
        return null;
    }

    @Override // X.C0SPH
    public final void Rc0() {
        ((C692300Qyv) this.l.getValue()).LJFF(getCreationData().getAdvanceEditorModel());
    }

    @Override // X.C0SPH
    public final void Rn() {
        C0SPE c0spe = this.A;
        if (c0spe != null) {
            c0spe.K3(new C724450SNc(F0().fc1(), false, false), false, false);
        }
    }

    @Override // X.C0SPH
    public final boolean lm0() {
        Lazy lazy = FixAdvSupportStateChanged.LIZ;
        if (((Boolean) FixAdvSupportStateChanged.LIZ.getValue()).booleanValue()) {
            return this.Q;
        }
        return CreationReviewerExtKt.s(getCreationData());
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        P0();
        C1882900yzN.LIZIZ(ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE);
    }

    @Override // X.C0SPH
    public final void rT() {
        AbstractC2274651Dts abstractC2274651Dts = this.f13133J;
        if (abstractC2274651Dts == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childComponentsContainer");
            abstractC2274651Dts = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC2274651Dts.getView(), R.id.gpx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // X.C0SPH
    public final void sb1() {
        AbstractC2274651Dts abstractC2274651Dts = this.f13133J;
        if (abstractC2274651Dts == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childComponentsContainer");
            abstractC2274651Dts = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC2274651Dts.getView(), R.id.gpx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    @Override // X.C0SPH
    public final int Oe() throws Resources.NotFoundException {
        float dimension;
        try {
            dimension = C2274291DtI.LJ(this).getResources().getDimension(R.dimen.__res_0x7f0700e8);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.inf148", "gpre4botminmar2", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            dimension = 0.42f;
        }
        return (int) (this.j.getView().getMeasuredHeight() * dimension);
    }

    public final void P0() {
        String contentType;
        String shootWay;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene = ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
        EditReportModel editReportModel = getCreationData().getEditReportModel();
        String contentSource = null;
        if (editReportModel != null) {
            contentType = editReportModel.getContentType();
        } else {
            contentType = null;
        }
        EditReportModel editReportModel2 = getCreationData().getEditReportModel();
        if (editReportModel2 != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        EditReportModel editReportModel3 = getCreationData().getEditReportModel();
        if (editReportModel3 != null) {
            contentSource = editReportModel3.getContentSource();
        }
        C1882890yzM.LIZ(new C756970Tfw(aLSComponentFirstFrameMonitor$MonitorScene, contentType, shootWay, contentSource, -1L));
    }

    public final void U0() {
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        if (!C723210SIi.LIZ().LIZJ) {
            C726150STq.LIZ((Context) this.r.getValue(this, S[2]));
        }
        if (this.j.findViewById(R.id.eyu) != null) {
            WeakReference weakReference = new WeakReference(this);
            C0SRC c0src = new C0SRC(PreloadSceneConfigId.ADV_TRACK_CONTAINER, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d1ed5)), AFLambdaS315S0000000_17.get$arr$(210), new ALambdaS848S0100000_17(weakReference, (WeakReference<InfiniAdvanceEditorComponentV2>) 377));
            C0SP7 c0sp7N0 = N0();
            if (c0sp7N0 != null) {
                c0sp7N0.gX0(c0src);
            }
            C0SRC c0src2 = new C0SRC(PreloadSceneConfigId.ADV_CONSOLE_AREA, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d0f5c)), AFLambdaS315S0000000_17.get$arr$(209), new ALambdaS848S0100000_17(weakReference, (WeakReference<InfiniAdvanceEditorComponentV2>) 376));
            C0SP7 c0sp7N02 = N0();
            if (c0sp7N02 != null) {
                c0sp7N02.gX0(c0src2);
            }
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        whenReady(this, InterfaceC730710Seg.class, new ALambdaS901S0100000_17(this, 280));
        F0().Yh().observe(this, new C1323804zx(new ALambdaS901S0100000_17(this, 281)));
        F0().Vs0().observe(this, new AObjectS287S0100000_17(this, 58));
        getCreationData().getAdvanceEditorModel().isAdvancedEditCheckPointDraft();
        C680160QfL c680160QfL = this.x;
        KProperty<?>[] kPropertyArr = S;
        UndoRedoApi undoRedoApi = (UndoRedoApi) c680160QfL.getValue(this, kPropertyArr[8]);
        if (undoRedoApi != null) {
            undoRedoApi.pT(new C0SM4(this));
        }
        UndoRedoApi undoRedoApi2 = (UndoRedoApi) this.x.getValue(this, kPropertyArr[8]);
        if (undoRedoApi2 != null) {
            undoRedoApi2.Rn0(new C0SM3(this));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "fragmentActivity", "getFragmentActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "musicBeatApi", "getMusicBeatApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "undoRedoApi", "getUndoRedoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "preloadSceneApi", "getPreloadSceneApi()Lcom/ss/android/ugc/aweme/performance/CreationScenePreloadAPI;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniAdvanceEditorComponentV2.class, "businessRootApi", "getBusinessRootApi()Lcom/ss/android/ugc/aweme/services/component/InfiniBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        S = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    public final void T0() {
        if (!C3058010j.LIZ()) {
            F0().mj(C2402011Ito.LIZIZ);
        }
        F0().r5().getEditor().LJIJJ.invoke().LJ().LJJJJ(true);
        this.I = F0().Mc0(InfiniWindowsPreviewApi.LoopMode.LOOP_NONE_AND_PLAY_ONCE, "InfiniAdvanceEditorComponentV2");
        C692300Qyv<Boolean> c692300Qyv = this.F;
        Boolean bool = Boolean.TRUE;
        c692300Qyv.LJFF(bool);
        if (lm0()) {
            if (!C719590S4k.LIZ() && (!StickerHelpBoxBtnOpt.LIZ() || C0S4R.LIZ())) {
                F0().Q10().observe(this, this.R);
            }
            whenReady(this, EditStickerAdaptApi.class, new ALambdaS901S0100000_17(this, 278));
            getCreationData().getAdvanceEditorModel().setCheckPointIsFromAdvancedEdit(bool);
            InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.v.getValue(this, S[6]);
            if (infiniSaveDraftApi != null) {
                infiniSaveDraftApi.ML0("SHOW_EDITOR", null, null, this.P.LIZLLL);
            }
            C0SP2 c0sp2 = this.D;
            if (c0sp2 != null) {
                c0sp2.Fv();
            }
        }
        C754690TcG.LIZIZ(new ALambdaS848S0100000_17(this, 375));
    }

    public final void D0() {
        AVMusic music;
        F0().r5().getEditor().LJIIJJI().LJJJJJL(AudioParams.Type.EDITOR_MUSIC, false);
        MusicParams music2 = F0().r5().getEditor().LJIIJJI().getMusic();
        if (music2 != null) {
            music2.LJIILLIIL = 0;
            F0().r5().getEditor().LJIIJJI().LJLJL(music2, false);
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = F0().r5();
        if (!EnableEditKitAudio.LIZ()) {
            NLEModel nLEModelLJIIIZ = interfaceC741680SwNR5.getEditor().LIZ.LJIIIZ();
            Intrinsics.checkNotNull(nLEModelLJIIIZ);
            List<NLETrack> listLJFF = C721520SBv.LJFF(nLEModelLJIIIZ);
            if (listLJFF != null && !listLJFF.isEmpty() && ((InterfaceC756950Tfu) this.q.getValue(this, S[1])).LJJIJLIJ().size() == 1) {
                if (!(listLJFF instanceof Collection) || !listLJFF.isEmpty()) {
                    Iterator<T> it = listLJFF.iterator();
                    while (it.hasNext()) {
                        if (C721520SBv.LJIILIIL((NLETrack) it.next())) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                            Iterator<T> it2 = listLJFF.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(Integer.valueOf(((NLETimeSpaceNode) it2.next()).LIZJ()));
                            }
                            Iterator it3 = arrayList.iterator();
                            if (it3.hasNext()) {
                                int iIntValue = ((Number) it3.next()).intValue();
                                while (it3.hasNext()) {
                                    int iIntValue2 = ((Number) it3.next()).intValue();
                                    if (iIntValue < iIntValue2) {
                                        iIntValue = iIntValue2;
                                    }
                                }
                                Iterator<NLETrack> it4 = listLJFF.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    NLETrack next = it4.next();
                                    if (next.LIZJ() == iIntValue) {
                                        ArrayList<NLETrackSlot> arrayListLJJLIIJ = next.LJJLIIJ();
                                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                                        NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.lastOrNull((List) arrayListLJJLIIJ);
                                        if (nLETrackSlot != null) {
                                            String strLJI = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL()).getResource().LJI();
                                            Intrinsics.checkNotNull(strLJI);
                                            if (strLJI.length() == 0 && ((music = getCreationData().getEditorData().getAudioData().getMusic()) == null || (strLJI = music.musicName) == null)) {
                                                strLJI = "无";
                                            }
                                            getCreationData().getAdvanceEditorModel().setShowAudioEditTip(true);
                                            getCreationData().getAdvanceEditorModel().setAudioEditTipTitle(strLJI);
                                        }
                                    }
                                }
                            } else {
                                throw new NoSuchElementException();
                            }
                        }
                    }
                }
                getCreationData().getAdvanceEditorModel().setShowAudioEditTip(false);
                Rc0();
            } else {
                getCreationData().getAdvanceEditorModel().setShowAudioEditTip(false);
            }
            Rc0();
        }
        AdvancedEditMobHelperKt.LJJJLZIJ("click_banner_dustbin", "clip_edit_music");
    }

    @Override // X.C0SPH
    public final void Hc(String str) {
        C0SPE c0spe;
        if (str != null && (c0spe = this.A) != null) {
            c0spe.EG0(str, TrackStyle.CLIP);
        }
    }

    @Override // X.C0SPH
    public final void Sc(InterfaceC738050SqW sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C0SP2 c0sp2 = this.D;
        if (c0sp2 != null) {
            c0sp2.removeSticker();
        }
    }

    @Override // X.C0SPH
    public final void TW0(C0SP9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.L).remove(listener);
    }

    @Override // X.C0SPH
    public final void XN0(C0SP8 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        O0().add(handler);
    }

    @Override // X.C0SPH
    public final void aY(C0SP8 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        O0().remove(handler);
    }

    @Override // X.C0SPH
    public final void h2(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        ADVEditorStickerApi aDVEditorStickerApi = this.B;
        if (aDVEditorStickerApi != null) {
            aDVEditorStickerApi.h2(sticker);
        }
    }

    @Override // X.C0SPH
    public final void o30(C0SP9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.L).add(listener);
    }

    @Override // X.C0SPH
    public final void x90(InfiniAdvanceEditorData bizModel) {
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        Iterator<C0SP9> it = this.L.iterator();
        while (it.hasNext()) {
            it.next().LIZ(bizModel);
        }
    }

    @Override // X.C0SPH
    public final void hB0(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        AdvanceEditorModel advanceEditorModel = getCreationData().getAdvanceEditorModel();
        Intrinsics.checkNotNull(nLEModelLJIIIZ);
        advanceEditorModel.setMusicList(C721230SAs.LIZIZ(nLEModelLJIIIZ));
        nd0(pack);
        Rc0();
    }

    @Override // X.C0SPH
    public final void lq0(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (i >= 0) {
            AbstractC2274651Dts abstractC2274651Dts = this.f13133J;
            AbstractC2274651Dts abstractC2274651Dts2 = null;
            if (abstractC2274651Dts == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childComponentsContainer");
                abstractC2274651Dts = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC2274651Dts.getView(), R.id.gpu);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = i;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
            AbstractC2274651Dts abstractC2274651Dts3 = this.f13133J;
            if (abstractC2274651Dts3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childComponentsContainer");
            } else {
                abstractC2274651Dts2 = abstractC2274651Dts3;
            }
            abstractC2274651Dts2.getView().requestLayout();
        }
    }

    @Override // X.C0SPH
    public final void VT(boolean z) {
        if (getCreationData().getAdvanceEditorModel().isAdvancedEditDraft()) {
            AdvancedEditMobHelperKt.LJJJJL(C2268221DjV.LIZ().LJJIIJ().LJJJI(null, getCreationData()), MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "click_banner_dustbin"), TuplesKt.to("enter_from", "video_edit_page")));
            if (!z) {
                D0();
                return;
            }
            C800350VLa c800350VLa = new C800350VLa(C2274291DtI.LJ(this));
            c800350VLa.LIZJ = c800350VLa.LIZ.getString(R.string.__res_0x7f11035a);
            c800350VLa.LIZIZ(R.string.__res_0x7f110355, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C2274291DtI.LJ(this), R.color.__res_0x7f0601e7)), null, new ACListenerS40S0100000_2(this, 4228));
            c800350VLa.LJ(R.string.__res_0x7f1120b4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DmtBottomDialog(c800350VLa));
        }
    }

    @Override // X.C0SPH
    public final void lo(boolean z) {
        if (!this.F.getValue().booleanValue()) {
            return;
        }
        AbstractC2274651Dts abstractC2274651Dts = this.f13133J;
        AbstractC2274651Dts abstractC2274651Dts2 = null;
        if (abstractC2274651Dts == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childComponentsContainer");
            abstractC2274651Dts = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC2274651Dts.getView(), R.id.gpt);
        if (z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
        AbstractC2274651Dts abstractC2274651Dts3 = this.f13133J;
        if (abstractC2274651Dts3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childComponentsContainer");
            abstractC2274651Dts3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC2274651Dts3.getView(), R.id.gpx);
        if (z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
        }
        AbstractC2274651Dts abstractC2274651Dts4 = this.f13133J;
        if (abstractC2274651Dts4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childComponentsContainer");
            abstractC2274651Dts4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC2274651Dts4.getView(), R.id.gp__res_0x7f0a2f8b);
        if (z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
        }
        AbstractC2274651Dts abstractC2274651Dts5 = this.f13133J;
        if (abstractC2274651Dts5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childComponentsContainer");
        } else {
            abstractC2274651Dts2 = abstractC2274651Dts5;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC2274651Dts2.getView(), R.id.gpv);
        if (z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        C0SPE c0spe;
        ADVEditorStickerApi aDVEditorStickerApi;
        C0SPD c0spd;
        C0SP2 c0sp2;
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        this.f13133J = childComponentsContainer;
        if (lm0()) {
            ((CommonGestureLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childComponentsContainer.getView(), R.id.gp3)).setScene(GestureScene.ADV);
        }
        this.N.LJFF(Boolean.FALSE);
        AttachOption attachOption = AttachOption.LAZY;
        UIGroupLogicComponent.x0(this, new ALambdaS901S0100000_17(this, 277));
        UIGroupLogicComponent.t0(this, new ALambdaS240S0300000_17(this, attachOption, childComponentsContainer, 47));
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
        ADVEditorNavigationBarAPI aDVEditorNavigationBarAPI = null;
        if (objectContainerLJIIIIZZ != null) {
            c0spe = (C0SPE) objectContainerLJIIIIZZ.LJII(null, C0SPE.class);
        } else {
            c0spe = null;
        }
        this.A = c0spe;
        ObjectContainer objectContainerLJIIIIZZ2 = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
        if (objectContainerLJIIIIZZ2 != null) {
            aDVEditorStickerApi = (ADVEditorStickerApi) objectContainerLJIIIIZZ2.LJII(null, ADVEditorStickerApi.class);
        } else {
            aDVEditorStickerApi = null;
        }
        this.B = aDVEditorStickerApi;
        ObjectContainer objectContainerLJIIIIZZ3 = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
        if (objectContainerLJIIIIZZ3 != null) {
            c0spd = (C0SPD) objectContainerLJIIIIZZ3.LJII(null, C0SPD.class);
        } else {
            c0spd = null;
        }
        this.C = c0spd;
        ObjectContainer objectContainerLJIIIIZZ4 = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
        if (objectContainerLJIIIIZZ4 != null) {
            c0sp2 = (C0SP2) objectContainerLJIIIIZZ4.LJII(null, C0SP2.class);
        } else {
            c0sp2 = null;
        }
        this.D = c0sp2;
        ObjectContainer objectContainerLJIIIIZZ5 = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
        if (objectContainerLJIIIIZZ5 != null) {
            aDVEditorNavigationBarAPI = (ADVEditorNavigationBarAPI) objectContainerLJIIIIZZ5.LJII(null, ADVEditorNavigationBarAPI.class);
        }
        this.K = aDVEditorNavigationBarAPI;
    }

    public final void Q0(final boolean z) {
        C0XD9.e = null;
        F0().r5().getEditor().LJIJJ.invoke().LJ().LJJJJ(false);
        C0XD9.e = (ViewModelStoreOwner) this.b.LJII(null, ViewModelStoreOwner.class);
        InfiniWindowsPreviewApi infiniWindowsPreviewApiF0 = F0();
        InfiniWindowsPreviewApi.LoopMode loopModeYT = this.I;
        if (loopModeYT == null) {
            loopModeYT = F0().YT();
        }
        infiniWindowsPreviewApiF0.Mc0(loopModeYT, "InfiniAdvanceEditorComponentV2");
        this.I = null;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jFc1 = F0().fc1();
        if (!CreationReviewerExtKt.j(getCreationData()) && !C3058010j.LIZ()) {
            F0().tt0(jFc1, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        }
        F0().rW(C2402011Ito.LIZIZ);
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime() + 200;
        final long j = jElapsedRealtime2 - jElapsedRealtime;
        CreativeMonitorExperiment.LJII("adv_editor_close_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.InfiniAdvanceEditorComponentV2$mobCloseEditor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("is_cancel", z ? 1 : 0);
                creativeMobEvent.appendParam("ts_start", jElapsedRealtime);
                creativeMobEvent.appendParam("ts_end", jElapsedRealtime2);
                creativeMobEvent.appendParam(this.P.LIZLLL);
                return Unit.INSTANCE;
            }
        });
        C724940SOz c724940SOz = this.P;
        c724940SOz.getClass();
        c724940SOz.LIZ = ShowEditorFrom.UNKNOWN;
        c724940SOz.LIZJ = new C0SLT();
        c724940SOz.LIZLLL = MapsKt__MapsKt.emptyMap();
        if (lm0()) {
            if (!StickerHelpBoxBtnOpt.LIZ() || C0S4R.LIZ()) {
                F0().Q10().LIZ(this.R);
                BaseSticker.I = TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                BaseSticker.f14093J = TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
            whenReady(this, InterfaceC730710Seg.class, AFLambdaS373S0000000_17.get$arr$(106));
            AdvanceEditorModel advanceEditorModel = getCreationData().getAdvanceEditorModel();
            Boolean bool = Boolean.FALSE;
            advanceEditorModel.setCheckPointIsFromAdvancedEdit(bool);
            getCreationData().getAdvanceEditorModel().setAdvancedEditCheckPointDraft(bool);
            C0SP2 c0sp2 = this.D;
            if (c0sp2 != null) {
                c0sp2.PQ0();
            }
            InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.v.getValue(this, S[6]);
            if (infiniSaveDraftApi != null) {
                infiniSaveDraftApi.ML0("HIDE_EDITOR", null, null, this.P.LIZLLL);
            }
        }
        this.f13134O.getClass();
        this.f13134O = new C0CZA(null);
        if (C014W.LIZ()) {
            U0();
        }
        P0();
        C1882900yzN.LIZIZ(ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE);
        C754690TcG.LIZIZ(new ALambdaS130S0110000_17(z, this, 6));
        ((ICrashReportService) this.M.getValue()).setCustomTag("advance_editor", "0");
    }

    @Override // X.C0SPH
    public final void YS0(boolean z) {
        ADVEditorLegacyApi.QuitFrom quitFrom;
        C718060RzN tag = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAdvanceEditorComponentV2 hideEditor called, isCancel = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Boolean value = this.F.getValue();
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        InfiniBusinessRootApi infiniBusinessRootApi = (InfiniBusinessRootApi) this.z.getValue(this, S[10]);
        if (infiniBusinessRootApi != null) {
            infiniBusinessRootApi.enableSaveInstanceState(true);
        }
        ADVEditorStickerApi aDVEditorStickerApi = this.B;
        int i2 = 0;
        if (aDVEditorStickerApi != null) {
            aDVEditorStickerApi.wp(false);
        }
        if (C3058010j.LIZ()) {
            if (this.g != null) {
                this.a.hide(z0());
            }
            this.F.LJFF(bool);
            ALambdaS130S0110000_17 aLambdaS130S0110000_17 = new ALambdaS130S0110000_17(this, z, 5);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = O0().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                linkedHashMap.put(Integer.valueOf(i3), behaviorSubjectCreate);
                i3 = i4;
            }
            if (linkedHashMap.isEmpty()) {
                aLambdaS130S0110000_17.invoke();
            } else {
                Observable.combineLatest(linkedHashMap.values(), new AFunctionS450S0100000_17(new ALambdaS885S0100000_1(aLambdaS130S0110000_17, (Function0<Unit>) 282), 3)).subscribeOn(AndroidSchedulers.mainThread()).subscribe();
                for (Object obj : O0()) {
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Object obj2 = linkedHashMap.get(Integer.valueOf(i2));
                    Intrinsics.checkNotNull(obj2);
                    ((C0SP8) obj).O((BehaviorSubject) obj2);
                    i2 = i5;
                }
            }
        } else {
            ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent = this.E;
            if (aDVEditorLegacyLogicComponent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legacyApi");
                aDVEditorLegacyLogicComponent = null;
            }
            if (z) {
                quitFrom = ADVEditorLegacyApi.QuitFrom.CANCEL;
            } else {
                quitFrom = ADVEditorLegacyApi.QuitFrom.SAVE;
            }
            aDVEditorLegacyLogicComponent.dF0(quitFrom);
            this.F.LJFF(bool);
            clear();
            Q0(z);
        }
        this.N.LJ(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0SPH
    public final void XB0(ShowEditorFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.Q = CreationReviewerExtKt.s(getCreationData());
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1882900yzN.LIZ(ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE);
        InfiniBusinessRootApi infiniBusinessRootApi = (InfiniBusinessRootApi) this.z.getValue(this, S[10]);
        int i2 = 0;
        if (infiniBusinessRootApi != null) {
            infiniBusinessRootApi.enableSaveInstanceState(false);
        }
        ((ICrashReportService) this.M.getValue()).setCustomTag("advance_editor", ProfileManager.VERSION);
        if (Intrinsics.areEqual(this.F.getValue(), Boolean.TRUE)) {
            return;
        }
        Pair pair = (Pair) F0().Fs0().LIZLLL();
        if (pair != null && ((Number) pair.getFirst()).intValue() == 1) {
            return;
        }
        this.G.LJFF(from);
        C724940SOz c724940SOz = this.P;
        CreationData creationData = getCreationData();
        c724940SOz.getClass();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        c724940SOz.LIZ = from;
        c724940SOz.LIZIZ++;
        c724940SOz.LIZJ = new C0SLT();
        HashMap map = new HashMap();
        map.put("show_editor_from", c724940SOz.LIZ.name());
        map.put("show_editor_count", String.valueOf(c724940SOz.LIZIZ));
        map.put("is_new_adv_editor", ProfileManager.VERSION);
        map.put("content_type", CreationReviewerExtKt.LJJIL(creationData));
        map.put("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        map.put("creation_id", creationId);
        String shootWay = creationData.getEditReportModel().getShootWay();
        Integer numValueOf = null;
        if (shootWay == null) {
            shootWay = null;
        }
        map.put("shoot_way", shootWay);
        map.put("is_draft", String.valueOf(ObjectExtKt.toInt(creationData.fromDraft())));
        Boolean checkPointIsFromAdvancedEdit = creationData.getAdvanceEditorModel().getCheckPointIsFromAdvancedEdit();
        if (checkPointIsFromAdvancedEdit != null) {
            numValueOf = Integer.valueOf(ObjectExtKt.toInt(checkPointIsFromAdvancedEdit.booleanValue()));
        }
        map.put("is_checkpoint", String.valueOf(numValueOf));
        map.put("is_retake", String.valueOf(ObjectExtKt.toInt(CreationReviewerExtKt.LLZ(creationData))));
        C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
        map.put("pic_cnt", String.valueOf(mediaCount.LIZIZ));
        map.put("video_cnt", String.valueOf(mediaCount.LIZ));
        c724940SOz.LIZLLL = map;
        c724940SOz.LIZJ.LIZ = Long.valueOf(SystemClock.elapsedRealtime());
        F0().isPlaying();
        show();
        if (lm0() && C719590S4k.LIZ() && (!StickerHelpBoxBtnOpt.LIZ() || C0S4R.LIZ())) {
            F0().Q10().observe(this, this.R);
        }
        if (C3058010j.LIZ()) {
            ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 378);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = O0().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                linkedHashMap.put(Integer.valueOf(i3), behaviorSubjectCreate);
                i3 = i4;
            }
            if (linkedHashMap.isEmpty()) {
                aLambdaS848S0100000_17.invoke();
                return;
            }
            Observable.combineLatest(linkedHashMap.values(), new AFunctionS450S0100000_17(new ALambdaS885S0100000_1(aLambdaS848S0100000_17, (Function0<Unit>) 283), 3)).subscribeOn(AndroidSchedulers.mainThread()).subscribe();
            for (Object obj : O0()) {
                int i5 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Object obj2 = linkedHashMap.get(Integer.valueOf(i2));
                Intrinsics.checkNotNull(obj2);
                ((C0SP8) obj).LLJZIJLIL((BehaviorSubject) obj2);
                i2 = i5;
            }
            return;
        }
        T0();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ce  */
    @Override // X.C0SPH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void nd0(X.InterfaceC741680SwN r12) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.InfiniAdvanceEditorComponentV2.nd0(X.0SwN):void");
    }

    @Override // X.C0SPH
    public final void Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        ADVEditorNavigationBarAPI aDVEditorNavigationBarAPI = this.K;
        if (aDVEditorNavigationBarAPI != null) {
            aDVEditorNavigationBarAPI.Gd(from, false);
        }
    }

    @Override // X.C0SPH
    public final View AP(PreloadSceneConfigId id, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        C0SP7 c0sp7N0 = N0();
        if (c0sp7N0 != null) {
            return c0sp7N0.hA(id, i);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAdvanceEditorComponentV2(ObjectContainer diContainer, AbstractC2274651Dts parentGroupScene) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = parentGroupScene;
        this.k = R.layout.__res_0x7f0d1eda;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 374));
        this.f13135m = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(211));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(763));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 688));
        this.p = C680170QfM.LIZ(this.b, CreationData.class);
        this.q = C680170QfM.LIZ(this.b, InterfaceC756950Tfu.class);
        this.r = C680170QfM.LIZ(this.b, FragmentActivity.class);
        this.s = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.f13136t = C680170QfM.LIZIZ(this.b, C0SM6.class);
        this.u = C680170QfM.LIZIZ(this.b, InfiniMusicPanelComponentApi.class);
        this.v = C680170QfM.LIZIZ(this.b, InfiniSaveDraftApi.class);
        this.w = C680170QfM.LIZIZ(this.b, C0SG4.class);
        this.x = C680170QfM.LIZIZ(this.b, UndoRedoApi.class);
        this.y = C680170QfM.LIZIZ(this.b, C0SP7.class);
        this.z = C680170QfM.LIZIZ(this.b, InfiniBusinessRootApi.class);
        Boolean bool = Boolean.FALSE;
        this.F = new C692300Qyv<>(bool);
        this.G = new C692300Qyv<>(ShowEditorFrom.UNKNOWN);
        this.H = "InfiniAdvanceEditorComponentV2";
        this.L = new ArrayList();
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(208));
        this.N = new C692300Qyv<>(bool);
        this.f13134O = new C0CZA(null);
        this.P = new C724940SOz();
        this.Q = CreationReviewerExtKt.s(getCreationData());
        this.R = C727340SYf.a;
    }
}
