package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.AbstractC729990SdW;
import X.C0GKG;
import X.C0GNE;
import X.C0SH7;
import X.C0U93;
import X.C1029060cmD;
import X.C1373260ljN;
import X.C1373400ljb;
import X.C1G59;
import X.C23659098s;
import X.C2402061Itt;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C761940Tnx;
import X.C768780Tyz;
import X.InterfaceC1374430llG;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC730000SdX;
import X.InterfaceC731390Sfm;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC761450TnA;
import X.InterfaceC761990To2;
import X.InterfaceC764920Tsl;
import X.InterfaceC767530Twy;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniLivePhotoComponentV2 extends LogicComponent<InterfaceC764920Tsl> implements InterfaceC764920Tsl, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final Lazy i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13411m;
    public final ConcurrentHashMap<String, AbstractC729990SdW> n;
    public final MutableLiveData<C693630R2o<InterfaceC741680SwN>> o;
    public final MutableLiveData<C693630R2o<InterfaceC741680SwN>> p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniLivePhotoComponentV2";
    }

    @Override // X.InterfaceC764920Tsl
    public final MutableLiveData dj() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC764920Tsl
    public final MutableLiveData og() {
        return this.p;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, q[0]);
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, q[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C1G59.LJIILIIL(C761940Tnx.LIZIZ, "InfiniLivePhotoComponentV2 onCreate");
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS901S0100000_17(this, 480));
        }
        this.o.observe(this, new C1029060cmD(new ALambdaS901S0100000_17(this, 482)));
        if (this.a.LIZLLL(C0SH7.class)) {
            whenReadyOrThrowInternal(this.a, C0SH7.class, new ALambdaS902S0100000_18(this, 705));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        Unit unit;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        super.onDestroy();
        for (Map.Entry<String, AbstractC729990SdW> entry : this.n.entrySet()) {
            try {
                PackEditorRuntime editor = entry.getValue().a.getEditor();
                if (editor != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
                    iNLEMainTrackEditorRuntimeLJIIJ.LLI(entry.getValue());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.liv219.inf87", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "aiImageApi", "getAiImageApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/AIImageExpandApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "aiEnhanceApplyApi", "getAiEnhanceApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/AiEnhanceApplyApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "imageExpandApi", "getImageExpandApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/AIImageExpandApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "eraserApi", "getEraserApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniLivePhotoComponentV2.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void x0(InterfaceC741680SwN interfaceC741680SwN) {
        C0GKG c0gkg;
        InfiniPackLivePhotoData livePhotoData = interfaceC741680SwN.getData().getLivePhotoData();
        if (livePhotoData != null && (c0gkg = (C0GKG) findReadyComponent(this, C0GKG.class)) != null) {
            c0gkg.Bz0(livePhotoData.getMode());
        }
    }

    public InfiniLivePhotoComponentV2(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        LivePhotoEditExperiments.getValue();
        AVExternalServiceImpl.LIZ().abTestService().getLivePhotoImageShowDuration();
        this.e = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC761450TnA.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 723));
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC1374430llG.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC761450TnA.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC761990To2.class);
        this.f13411m = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.n = new ConcurrentHashMap<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01bd  */
    @Override // X.InterfaceC764920Tsl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M5(X.InterfaceC741680SwN r80) {
        /*
            Method dump skipped, instructions count: 1017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV2.M5(X.0SwN):void");
    }

    public final void u0(long j, InterfaceC741680SwN interfaceC741680SwN) {
        boolean z;
        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto setResourcePlayTime duration:");
        sb.append(j);
        ToolsLogUtil.i(c761940Tnx, StringBuilderCache.release(sb));
        InfiniPackLivePhotoData livePhotoData = interfaceC741680SwN.getData().getLivePhotoData();
        if (livePhotoData != null) {
            int mode = livePhotoData.getMode();
            InterfaceC730000SdX interfaceC730000SdX = (InterfaceC730000SdX) this.i.getValue();
            long infoStickerDuration = 0;
            if (j > 0) {
                z = true;
            } else {
                z = false;
            }
            Long l = (Long) C23659098s.LIZ(Boolean.valueOf(z), Long.valueOf(j));
            InfiniPackLivePhotoData livePhotoData2 = interfaceC741680SwN.getData().getLivePhotoData();
            if (livePhotoData2 != null) {
                infoStickerDuration = livePhotoData2.getInfoStickerDuration();
            }
            Pair<List<CanvasClip>, List<String>> pairLIZ = ((InterfaceC730000SdX) this.i.getValue()).LIZ(interfaceC741680SwN, mode, interfaceC730000SdX.LIZJ(infoStickerDuration, l));
            if (pairLIZ == null) {
                return;
            }
            t0(interfaceC741680SwN, pairLIZ.getFirst(), pairLIZ.getSecond(), true);
        }
    }

    public final void t0(InterfaceC741680SwN interfaceC741680SwN, List<? extends CanvasClip> list, List<String> list2, boolean z) {
        Integer numValueOf;
        C0U93 c0u93LIZIZ;
        C0U93 c0u93LIZIZ2;
        interfaceC741680SwN.getEditor().LJIIJ().LJLILLLLZI(list, list2, RenderBuz.LIVE_PHOTO);
        if (z) {
            if (EditorAnrCrashFixSwitch.LIZ().getLivePhotoSeekTimeOpt()) {
                s0().Sg(new ALambdaS849S0100000_18(this, 724));
            } else {
                s0().s7();
                s0().rW(C2402061Itt.LIZIZ);
            }
        }
        InfiniPackLivePhotoData livePhotoData = interfaceC741680SwN.getData().getLivePhotoData();
        if (livePhotoData != null) {
            numValueOf = Integer.valueOf(livePhotoData.getMode());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2)) {
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, q[2]);
            if (interfaceC767530Twy != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530Twy)) != null) {
                c0u93LIZIZ2.LJFF(new C1373400ljb(InterfaceC731390Sfm.class, null), UIAreaManagerReason.InfiniLivePhotoComponent);
                return;
            }
            return;
        }
        InterfaceC767530Twy interfaceC767530Twy2 = (InterfaceC767530Twy) this.d.getValue(this, q[2]);
        if (interfaceC767530Twy2 == null || (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530Twy2)) == null) {
            return;
        }
        c0u93LIZIZ.LJFF(new C1373260ljN(InterfaceC731390Sfm.class), UIAreaManagerReason.InfiniLivePhotoComponent);
    }
}
