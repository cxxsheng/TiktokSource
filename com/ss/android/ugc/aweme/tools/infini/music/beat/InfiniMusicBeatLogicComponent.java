package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.AbstractC1881540yxB;
import X.C0CXA;
import X.C0R66;
import X.C0SH7;
import X.C0SM6;
import X.C0TSQ;
import X.C0UC9;
import X.C1881550yxC;
import X.C1881560yxD;
import X.C1881570yxE;
import X.C1881640yxL;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C723090SHw;
import X.C725690SRw;
import X.C768910TzC;
import X.InterfaceC1095020eUb;
import X.InterfaceC1881510yx8;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC722570SFw;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC769300Tzp;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.SlidesBeatInfo;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS1022S0100000_37;
import kotlin.jvm.internal.ALambdaS613S0200000_37;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class InfiniMusicBeatLogicComponent extends LogicComponent<C0SM6> implements C0SM6, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final ObjectContainer a;
    public final InfiniMusicBeatLogicComponent b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13422m;
    public final C680150QfK n;
    public final C680150QfK o;
    public InterfaceC1881510yx8 p;
    public final MutableLiveData<Integer> q;
    public final MutableLiveData<C768910TzC> r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y<Pair<Integer, Float>> f13423t;
    public final C694510R5y<Triple<List<Integer>, Integer, Integer>> u;
    public final C694510R5y<C0CXA> v;
    public final C694510R5y<InfiniWindowsPreviewApi.PackFrom> w;
    public boolean x;
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> y;
    public final String z;

    @Override // X.C0SM6
    public final MutableLiveData KD() {
        return this.s;
    }

    @Override // X.C0SM6
    public final C694510R5y au0() {
        return this.v;
    }

    @Override // X.C0SM6
    public final C694510R5y bf() {
        return this.f13423t;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.z;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0SM6
    public final MutableLiveData uA0() {
        return this.r;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        this.x = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        this.x = true;
    }

    @Override // X.C0SM6
    public final boolean Th() {
        InterfaceC1881510yx8 interfaceC1881510yx8 = this.p;
        if (interfaceC1881510yx8 != null) {
            return interfaceC1881510yx8.Th();
        }
        return false;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.o.getValue(this, A[13]);
    }

    @Override // X.C0SM6
    public final boolean isClickable() {
        InterfaceC1881510yx8 interfaceC1881510yx8 = this.p;
        if (interfaceC1881510yx8 != null) {
            return interfaceC1881510yx8.isClickable();
        }
        return false;
    }

    @Override // X.C0SM6
    public final int q6() {
        InterfaceC1881510yx8 interfaceC1881510yx8 = this.p;
        if (interfaceC1881510yx8 != null) {
            return interfaceC1881510yx8.q6();
        }
        return 0;
    }

    public final InterfaceC725620SRp t0() {
        return (InterfaceC725620SRp) this.j.getValue(this, A[7]);
    }

    public final InterfaceC756950Tfu u0() {
        return (InterfaceC756950Tfu) this.n.getValue(this, A[12]);
    }

    public final InfiniMusicPanelComponentApi x0() {
        return (InfiniMusicPanelComponentApi) this.f.getValue(this, A[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS921S0100000_37(this, 546));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1881510yx8 interfaceC1881510yx8 = this.p;
        if (interfaceC1881510yx8 != null) {
            InterfaceC1881510yx8 interfaceC1881510yx82 = null;
            interfaceC1881510yx8.LJIILIIL();
            InterfaceC1881510yx8 interfaceC1881510yx83 = this.p;
            if (interfaceC1881510yx83 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
            } else {
                interfaceC1881510yx82 = interfaceC1881510yx83;
            }
            interfaceC1881510yx82.destroy();
        }
    }

    @Override // X.C0SM6
    public final boolean Ti() {
        int iQ6 = q6();
        if (iQ6 == 1) {
            zg("music_panel", null);
            InfiniMusicBeatModel musicBeatModel = getCreationData().getEditorData().getAudioData().getMusicBeatModel();
            if (musicBeatModel != null) {
                musicBeatModel.setManualApplyBeats(true);
            }
            return true;
        }
        if (iQ6 == 3) {
            zg("music_panel", null);
            return false;
        }
        return false;
    }

    public final AbstractC1881540yxB z0() {
        if (!C0TSQ.LIZJ(getCreationData()) && u0().LIZJ()) {
            return C1881550yxC.LIZ;
        }
        if (u0().LIZLLL()) {
            return C1881570yxE.LIZ;
        }
        return C1881560yxD.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0SM6
    public final C725690SRw so() {
        int beatModeState;
        ArrayList<SlidesBeatInfo> slidesBeatInfoList;
        MutableLiveData mutableLiveDataBF0;
        AVMusic aVMusic;
        InfiniAudioModel audioData = u0().getData().getAudioData();
        C723090SHw c723090SHwLIZ = null;
        if (EnableEditKitAudio.LIZ()) {
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApiX0 = x0();
            if (infiniMusicPanelComponentApiX0 != null && (mutableLiveDataBF0 = infiniMusicPanelComponentApiX0.bF0()) != null && (aVMusic = (AVMusic) mutableLiveDataBF0.getValue()) != null) {
                c723090SHwLIZ = new C723090SHw(aVMusic, CollectionsKt__CollectionsKt.emptyList(), new InfiniMusicPlayInfo(0L, aVMusic.duration, false, false, 0));
            } else {
                C723090SHw musicInfo = audioData.getMusicInfo();
                if (musicInfo != null) {
                    c723090SHwLIZ = C723090SHw.LIZ(musicInfo);
                }
            }
        } else {
            C723090SHw musicInfo2 = audioData.getMusicInfo();
            if (musicInfo2 != null) {
                c723090SHwLIZ = C723090SHw.LIZ(musicInfo2);
            }
        }
        InfiniMusicBeatModel musicBeatModel = audioData.getMusicBeatModel();
        if (musicBeatModel != null) {
            beatModeState = musicBeatModel.getBeatModeState();
        } else {
            beatModeState = 0;
        }
        ArrayList arrayList = new ArrayList();
        InfiniMusicBeatModel musicBeatModel2 = audioData.getMusicBeatModel();
        if (musicBeatModel2 != null && (slidesBeatInfoList = musicBeatModel2.getSlidesBeatInfoList()) != null) {
            arrayList.addAll(slidesBeatInfoList);
        }
        return new C725690SRw(c723090SHwLIZ, beatModeState, arrayList);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "progressApi", "getProgressApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "musicPanelComponentApi", "getMusicPanelComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "genericTemplateApi", "getGenericTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/panel/GenericTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "entranceComponent", "getEntranceComponent()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/InfiniMusicEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "noteThumbnailApi", "getNoteThumbnailApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniNoteThumbnailApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniMusicBeatLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl14);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
    }

    @Override // X.C0SM6
    public final void sh(boolean z) {
        InterfaceC1881510yx8 interfaceC1881510yx8 = this.p;
        if (interfaceC1881510yx8 != null) {
            interfaceC1881510yx8.sh(z);
        }
    }

    @Override // X.C0SM6
    public final void Pm(int i) {
        InterfaceC1881510yx8 interfaceC1881510yx8 = this.p;
        if (interfaceC1881510yx8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
            interfaceC1881510yx8 = null;
        }
        interfaceC1881510yx8.LJIILJJIL(i);
    }

    @Override // X.C0SM6
    public final void og0(int i) {
        InterfaceC1881510yx8 interfaceC1881510yx8 = this.p;
        if (interfaceC1881510yx8 != null) {
            InterfaceC1881510yx8 interfaceC1881510yx82 = null;
            interfaceC1881510yx8.LJIIIZ(i);
            InterfaceC1881510yx8 interfaceC1881510yx83 = this.p;
            if (interfaceC1881510yx83 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
            } else {
                interfaceC1881510yx82 = interfaceC1881510yx83;
            }
            interfaceC1881510yx82.LJIILLIIL(i);
        }
    }

    @Override // X.C0SM6
    public final void dy0(C725690SRw snapshot) {
        String musicId;
        String musicId2;
        InterfaceC1881510yx8 interfaceC1881510yx8;
        AVMusic aVMusic;
        AVMusic aVMusic2;
        AVMusic aVMusic3;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        C723090SHw musicInfo = u0().getData().getAudioData().getMusicInfo();
        InfiniMusicPlayInfo infiniMusicPlayInfo = null;
        if (musicInfo != null && (aVMusic3 = musicInfo.LIZ) != null) {
            musicId = aVMusic3.getMusicId();
        } else {
            musicId = null;
        }
        C723090SHw c723090SHw = snapshot.LIZ;
        if (c723090SHw != null && (aVMusic2 = c723090SHw.LIZ) != null) {
            musicId2 = aVMusic2.getMusicId();
        } else {
            musicId2 = null;
        }
        if (!Intrinsics.areEqual(musicId, musicId2)) {
            Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> function3 = this.y;
            C723090SHw c723090SHw2 = snapshot.LIZ;
            if (c723090SHw2 != null) {
                aVMusic = c723090SHw2.LIZ;
                infiniMusicPlayInfo = c723090SHw2.LIZJ;
            } else {
                aVMusic = null;
            }
            function3.invoke(aVMusic, infiniMusicPlayInfo, Boolean.FALSE);
        }
        InfiniMusicBeatModel musicBeatModel = u0().getData().getAudioData().getMusicBeatModel();
        if ((musicBeatModel != null && musicBeatModel.getBeatModeState() == snapshot.LIZIZ) || (interfaceC1881510yx8 = this.p) == null) {
            return;
        }
        interfaceC1881510yx8.LIZJ(snapshot);
    }

    public InfiniMusicBeatLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0UC9.class);
        this.h = C680170QfM.LIZIZ(diContainer, UnifyEditorApi.class);
        this.i = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.k = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC722570SFw.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC769300Tzp.class);
        this.f13422m = C680170QfM.LIZ(diContainer, InfiniScenario.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f13423t = new C694510R5y<>();
        this.u = new C694510R5y<>();
        this.v = new C694510R5y<>();
        this.w = new C694510R5y<>();
        this.y = new ALambdaS1022S0100000_37(this, 4);
        this.z = "InfiniMusicBeatLogicComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0yxA] */
    public final InterfaceC1881510yx8 s0(AbstractC1881540yxB abstractC1881540yxB) {
        InterfaceC1881510yx8 infiniSingleMusicBeatStrategy;
        ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(this, 543);
        int beatModeState = 0;
        if (Intrinsics.areEqual(abstractC1881540yxB, C1881550yxC.LIZ)) {
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ObjectContainer objectContainer = this.a;
            Activity activityLJ2 = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ComponentActivity componentActivity = (ComponentActivity) activityLJ2;
            Intrinsics.checkNotNullParameter(componentActivity, "default");
            LifecycleOwner lifecycleOwnerLJ = C0R66.LJ(objectContainer, componentActivity, true);
            C680150QfK c680150QfK = this.c;
            KProperty<?>[] kPropertyArr = A;
            infiniSingleMusicBeatStrategy = new InfiniSingleMusicBeatStrategy((FragmentActivity) activityLJ, lifecycleOwnerLJ, (InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0]), u0().getData().getAudioData(), (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) u0().LJJIJLIJ()), aLambdaS921S0100000_37, this.y, getCreationData(), new ALambdaS921S0100000_37(this, 544), new ALambdaS868S0100000_37(this, 490), (InfiniScenario) this.f13422m.getValue(this, kPropertyArr[11]), new InfiniMusicBeatLogicComponent$buildMusicBeatStrategy$musicBeatStrategy$3(this), new ALambdaS868S0100000_37(this, 491), new ALambdaS849S0100000_18(this, 733));
        } else if (Intrinsics.areEqual(abstractC1881540yxB, C1881570yxE.LIZ)) {
            Activity activityLJ3 = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C680150QfK c680150QfK2 = this.c;
            KProperty<?>[] kPropertyArr2 = A;
            C1881640yxL c1881640yxL = c1881640yxL;
            C1881640yxL c1881640yxL2 = new C1881640yxL((FragmentActivity) activityLJ3, (InfiniWindowsPreviewApi) c680150QfK2.getValue(this, kPropertyArr2[0]), (C0SH7) this.i.getValue(this, kPropertyArr2[6]), new ALambdaS921S0100000_37(this, 545), (InfiniProgressBarApi) this.d.getValue(this, kPropertyArr2[1]), (InterfaceC769300Tzp) this.l.getValue(this, kPropertyArr2[10]), getCreationData(), this.u, this.q, this.w, (UnifyEditorApi) this.h.getValue(this, kPropertyArr2[5]), u0(), new ALambdaS868S0100000_37(this, 492), aLambdaS921S0100000_37, this.y);
            c1881640yxL.LJJI = new ALambdaS613S0200000_37(c1881640yxL, this, 9);
            infiniSingleMusicBeatStrategy = c1881640yxL;
        } else if (Intrinsics.areEqual(abstractC1881540yxB, C1881560yxD.LIZ)) {
            Activity activityLJ4 = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C680150QfK c680150QfK3 = this.c;
            KProperty<?>[] kPropertyArr3 = A;
            InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy = infiniPhotosMusicBeatStrategy;
            InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy2 = new InfiniPhotosMusicBeatStrategy((FragmentActivity) activityLJ4, (InfiniWindowsPreviewApi) c680150QfK3.getValue(this, kPropertyArr3[0]), (C0SH7) this.i.getValue(this, kPropertyArr3[6]), t0(), (InfiniProgressBarApi) this.d.getValue(this, kPropertyArr3[1]), (InterfaceC769300Tzp) this.l.getValue(this, kPropertyArr3[10]), getCreationData(), this.u, this.q, this.w, u0(), new ALambdaS868S0100000_37(this, 493), aLambdaS921S0100000_37, this.y, AFLambdaS395S0000000_37.get$arr$(128));
            infiniPhotosMusicBeatStrategy.LJJIFFI = new ALambdaS613S0200000_37(infiniPhotosMusicBeatStrategy, this, 8);
            infiniSingleMusicBeatStrategy = infiniPhotosMusicBeatStrategy;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        InfiniMusicBeatModel musicBeatModel = u0().getData().getAudioData().getMusicBeatModel();
        if (musicBeatModel != null) {
            beatModeState = musicBeatModel.getBeatModeState();
        } else if (infiniSingleMusicBeatStrategy.LJI()) {
            beatModeState = 2;
        }
        infiniSingleMusicBeatStrategy.LJIILLIIL(beatModeState);
        infiniSingleMusicBeatStrategy.LJIIJJI(new InterfaceC1095020eUb() { // from class: X.0yxA
            @Override // X.InterfaceC1095020eUb
            public final void LIZIZ() {
                this.LIZ.v.LJI(new C0CXA(null, null));
            }

            @Override // X.InterfaceC1095020eUb
            public final void LIZ(String str, List<Integer> beats) {
                Intrinsics.checkNotNullParameter(beats, "beats");
                this.LIZ.v.LJI(new C0CXA(str, beats));
            }
        });
        infiniSingleMusicBeatStrategy.LIZLLL(u0().getMusicInfo(), true);
        infiniSingleMusicBeatStrategy.LJIIIIZZ(new ALambdaS921S0100000_37(this, 541), new ALambdaS921S0100000_37(this, 542));
        if (!CreationReviewerExtKt.J0(getCreationData())) {
            infiniSingleMusicBeatStrategy.LIZ();
        }
        return infiniSingleMusicBeatStrategy;
    }

    @Override // X.C0SM6
    public final void zg(String from, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(from, "from");
        InterfaceC1881510yx8 interfaceC1881510yx8 = this.p;
        if (interfaceC1881510yx8 != null) {
            interfaceC1881510yx8.zg(from, function1);
        }
    }
}
