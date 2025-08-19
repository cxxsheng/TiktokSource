package com.ss.android.ugc.aweme.tools.infini.music;

import X.C0SH7;
import X.C1G59;
import X.C2402071Itu;
import X.C432510Gqs;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C723090SHw;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.player.ProjectMusicStrategy;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPublishAudioPlayComponent extends LogicComponent<C0SH7> implements C0SH7, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13420m;
    public final ObjectContainer a;
    public final InfiniPublishAudioPlayComponent b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public ProjectMusicStrategy f;
    public final MutableLiveData<C723090SHw> g;
    public final MutableLiveData<InfiniMusicPlayInfo> h;
    public final MutableLiveData<Float> i;
    public final MutableLiveData<Float> j;
    public final MutableLiveData<Pair<Float, Integer>> k;
    public final String l;

    @Override // X.C0SH7
    public final void X3() {
    }

    @Override // X.C0SH7
    public final boolean b00() {
        return false;
    }

    @Override // X.C0SH7
    public final MutableLiveData LLIILZL() {
        return this.k;
    }

    @Override // X.C0SH7
    public final MutableLiveData Xg() {
        return this.h;
    }

    @Override // X.C0SH7
    public final MutableLiveData Zu0() {
        return this.j;
    }

    @Override // X.C0SH7
    public final MutableLiveData dg0() {
        return this.g;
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
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.C0SH7
    public final MutableLiveData nZ0() {
        return this.i;
    }

    @Override // X.C0SH7
    public final long LLJILLL() {
        ProjectMusicStrategy projectMusicStrategy = this.f;
        if (projectMusicStrategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            projectMusicStrategy = null;
        }
        return projectMusicStrategy.LLJILLL();
    }

    @Override // X.C0SH7
    public final long getPlayDuration() {
        ProjectMusicStrategy projectMusicStrategy = this.f;
        if (projectMusicStrategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            projectMusicStrategy = null;
        }
        return projectMusicStrategy.getPlayDuration();
    }

    @Override // X.C0SH7
    public final boolean isPlaying() {
        ProjectMusicStrategy projectMusicStrategy = this.f;
        if (projectMusicStrategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            projectMusicStrategy = null;
        }
        return projectMusicStrategy.isPlaying();
    }

    @Override // X.C0SH7
    public final void pauseMusic() {
        ProjectMusicStrategy projectMusicStrategy = this.f;
        if (projectMusicStrategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            projectMusicStrategy = null;
        }
        projectMusicStrategy.pause();
    }

    @Override // X.C0SH7
    public final void resumeMusic() {
        ProjectMusicStrategy projectMusicStrategy = this.f;
        if (projectMusicStrategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            projectMusicStrategy = null;
        }
        projectMusicStrategy.resume();
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, f13420m[0]);
    }

    public final InfiniAudioModel s0() {
        return ((CreationData) this.d.getValue(this, f13420m[1])).getEditorData().getAudioData();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPublishAudioPlayComponent.class, "infiniDealerApi", "getInfiniDealerApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPublishAudioPlayComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPublishAudioPlayComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        f13420m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ProjectMusicStrategy projectMusicStrategy = new ProjectMusicStrategy((FragmentActivity) this.e.getValue(this, f13420m[2]), this.a, t0(), false);
        this.f = projectMusicStrategy;
        projectMusicStrategy.LJFF = new Function2<Float, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishAudioPlayComponent.onCreate.1
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0017 A[PHI: r1
              0x0017: PHI (r1v1 float) = (r1v0 float), (r1v3 float) binds: [B:3:0x000f, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Float r6, java.lang.Integer r7) {
                /*
                    r5 = this;
                    java.lang.Number r6 = (java.lang.Number) r6
                    float r4 = r6.floatValue()
                    java.lang.Number r7 = (java.lang.Number) r7
                    int r3 = r7.intValue()
                    r1 = 0
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L17
                    r1 = 1065353216(0x3f800000, float:1.0)
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L18
                L17:
                    r4 = r1
                L18:
                    com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishAudioPlayComponent r0 = com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishAudioPlayComponent.this
                    androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Integer>> r2 = r0.k
                    java.lang.Float r1 = java.lang.Float.valueOf(r4)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    r2.setValue(r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishAudioPlayComponent.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
    }

    @Override // X.C0SH7
    public final void seek(long j) {
        ProjectMusicStrategy projectMusicStrategy = this.f;
        if (projectMusicStrategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            projectMusicStrategy = null;
        }
        projectMusicStrategy.seek(j);
    }

    public InfiniPublishAudioPlayComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = "InfiniPublishAudioPlayComponent";
    }

    @Override // X.C0SH7
    public final void LJJLIIIJJI(InfiniMusicPlayInfo musicPlayInfo) {
        Intrinsics.checkNotNullParameter(musicPlayInfo, "musicPlayInfo");
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMusicPlayInfo: ");
        sb.append(musicPlayInfo);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        InfiniAudioModel infiniAudioModelS0 = s0();
        if (infiniAudioModelS0 != null) {
            infiniAudioModelS0.updateMusicPlayInfo(musicPlayInfo);
        }
        ProjectMusicStrategy projectMusicStrategy = this.f;
        if (projectMusicStrategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            projectMusicStrategy = null;
        }
        projectMusicStrategy.LJJLIIIJJI(musicPlayInfo);
        this.h.setValue(musicPlayInfo);
        if (EditorAnrCrashFixSwitch.LIZ().getMusicSeekTimeOpt()) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiT0 = t0();
            if (infiniWindowsPreviewApiT0 != null) {
                infiniWindowsPreviewApiT0.Sg(new ALambdaS848S0100000_17(this, 623));
                return;
            }
            return;
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiT02 = t0();
        if (infiniWindowsPreviewApiT02 != null) {
            infiniWindowsPreviewApiT02.s7();
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiT03 = t0();
        if (infiniWindowsPreviewApiT03 == null) {
            return;
        }
        infiniWindowsPreviewApiT03.rW(C2402071Itu.LIZIZ);
    }

    @Override // X.C0SH7
    public final void eV0(VEVolumeChangeOp volumeChangeOp) {
        EditMusicModel musicModel;
        EditMusicModel musicModel2;
        Intrinsics.checkNotNullParameter(volumeChangeOp, "volumeChangeOp");
        ProjectMusicStrategy projectMusicStrategy = null;
        if (volumeChangeOp.mType == 1) {
            ProjectMusicStrategy projectMusicStrategy2 = this.f;
            if (projectMusicStrategy2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            } else {
                projectMusicStrategy = projectMusicStrategy2;
            }
            projectMusicStrategy.LIZJ(volumeChangeOp.mVolume);
            InfiniAudioModel infiniAudioModelS0 = s0();
            if (infiniAudioModelS0 != null && (musicModel2 = infiniAudioModelS0.getMusicModel()) != null) {
                musicModel2.setMusicVolume(volumeChangeOp.mVolume);
            }
            this.i.setValue(Float.valueOf(volumeChangeOp.mVolume));
            return;
        }
        ProjectMusicStrategy projectMusicStrategy3 = this.f;
        if (projectMusicStrategy3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
        } else {
            projectMusicStrategy = projectMusicStrategy3;
        }
        projectMusicStrategy.LJ(volumeChangeOp.mVolume);
        InfiniAudioModel infiniAudioModelS02 = s0();
        if (infiniAudioModelS02 != null && (musicModel = infiniAudioModelS02.getMusicModel()) != null) {
            musicModel.setVoiceVolume(volumeChangeOp.mVolume);
        }
        this.j.setValue(Float.valueOf(volumeChangeOp.mVolume));
    }

    @Override // X.C0SH7
    public final boolean Rq0(C723090SHw c723090SHw, boolean z) {
        String name;
        Integer numValueOf;
        String str;
        String str2;
        AVMusic aVMusic;
        AVMusic aVMusic2;
        AVMusic aVMusic3;
        AVMusic aVMusic4;
        ProjectMusicStrategy projectMusicStrategy = null;
        name = null;
        String name2 = null;
        ProjectMusicStrategy projectMusicStrategy2 = null;
        if (Intrinsics.areEqual(this.g.getValue(), c723090SHw)) {
            ProjectMusicStrategy projectMusicStrategy3 = this.f;
            if (projectMusicStrategy3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
                projectMusicStrategy3 = null;
            }
            if (projectMusicStrategy3.isPlaying()) {
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playMusic same : [name]:");
                if (c723090SHw != null && (aVMusic4 = c723090SHw.LIZ) != null) {
                    name2 = aVMusic4.getName();
                }
                sb.append(name2);
                C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
                return false;
            }
        }
        C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("playMusic: [name]:");
        if (c723090SHw != null && (aVMusic3 = c723090SHw.LIZ) != null) {
            name = aVMusic3.getName();
        } else {
            name = null;
        }
        sb2.append(name);
        sb2.append(" , [duration]:");
        if (c723090SHw != null && (aVMusic2 = c723090SHw.LIZ) != null) {
            numValueOf = Integer.valueOf(aVMusic2.duration);
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(" , [path]:");
        if (c723090SHw != null && (aVMusic = c723090SHw.LIZ) != null) {
            str = aVMusic.path;
        } else {
            str = null;
        }
        sb2.append(str);
        C1G59.LIZJ(c432510Gqs2, StringBuilderCache.release(sb2));
        this.g.setValue(c723090SHw);
        if (c723090SHw != null && (str2 = c723090SHw.LIZ.path) != null && str2.length() != 0) {
            ProjectMusicStrategy projectMusicStrategy4 = this.f;
            if (projectMusicStrategy4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            } else {
                projectMusicStrategy2 = projectMusicStrategy4;
            }
            projectMusicStrategy2.LIZLLL(c723090SHw);
        } else {
            ProjectMusicStrategy projectMusicStrategy5 = this.f;
            if (projectMusicStrategy5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            } else {
                projectMusicStrategy = projectMusicStrategy5;
            }
            projectMusicStrategy.LIZ();
        }
        if (EditorAnrCrashFixSwitch.LIZ().getMusicSeekTimeOpt()) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiT0 = t0();
            if (infiniWindowsPreviewApiT0 != null) {
                infiniWindowsPreviewApiT0.Sg(new ALambdaS848S0100000_17(this, 622));
            }
        } else {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiT02 = t0();
            if (infiniWindowsPreviewApiT02 != null) {
                infiniWindowsPreviewApiT02.s7();
            }
            InfiniWindowsPreviewApi infiniWindowsPreviewApiT03 = t0();
            if (infiniWindowsPreviewApiT03 != null) {
                infiniWindowsPreviewApiT03.rW(C2402071Itu.LIZIZ);
                return true;
            }
        }
        return true;
    }
}
