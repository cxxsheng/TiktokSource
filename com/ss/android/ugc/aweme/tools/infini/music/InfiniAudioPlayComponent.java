package com.ss.android.ugc.aweme.tools.infini.music;

import X.AbstractC2401761ItP;
import X.C0S08;
import X.C0SH7;
import X.C1029090cmG;
import X.C1G59;
import X.C2402071Itu;
import X.C432510Gqs;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C723090SHw;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417940GKf;
import X.InterfaceC418200GLf;
import X.InterfaceC680210QfQ;
import X.InterfaceC729480Sch;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.player.PackMusicStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.player.ProjectMusicStrategy;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAudioPlayComponent extends LogicComponent<C0SH7> implements C0SH7, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final InfiniAudioPlayComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public InterfaceC729480Sch h;
    public boolean i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final MutableLiveData<C723090SHw> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<InfiniMusicPlayInfo> f13417m;
    public final MutableLiveData<Float> n;
    public final MutableLiveData<Float> o;
    public final MutableLiveData<Pair<Float, Integer>> p;
    public final String q;
    public final Lazy r;

    @Override // X.C0SH7
    public final MutableLiveData LLIILZL() {
        return this.p;
    }

    @Override // X.C0SH7
    public final MutableLiveData Xg() {
        return this.f13417m;
    }

    @Override // X.C0SH7
    public final MutableLiveData Zu0() {
        return this.o;
    }

    @Override // X.C0SH7
    public final boolean b00() {
        return this.i;
    }

    @Override // X.C0SH7
    public final MutableLiveData dg0() {
        return this.l;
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
        return this.q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0SH7
    public final MutableLiveData nZ0() {
        return this.n;
    }

    @Override // X.C0SH7
    public final long LLJILLL() {
        InterfaceC729480Sch interfaceC729480Sch = this.h;
        if (interfaceC729480Sch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            interfaceC729480Sch = null;
        }
        return interfaceC729480Sch.LLJILLL();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, s[1]);
    }

    @Override // X.C0SH7
    public final long getPlayDuration() {
        InterfaceC729480Sch interfaceC729480Sch = this.h;
        if (interfaceC729480Sch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            interfaceC729480Sch = null;
        }
        return interfaceC729480Sch.getPlayDuration();
    }

    @Override // X.C0SH7
    public final boolean isPlaying() {
        InterfaceC729480Sch interfaceC729480Sch = this.h;
        if (interfaceC729480Sch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            interfaceC729480Sch = null;
        }
        return interfaceC729480Sch.isPlaying();
    }

    @Override // X.C0SH7
    public final void pauseMusic() {
        InterfaceC729480Sch interfaceC729480Sch = this.h;
        if (interfaceC729480Sch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            interfaceC729480Sch = null;
        }
        interfaceC729480Sch.pause();
    }

    @Override // X.C0SH7
    public final void resumeMusic() {
        InterfaceC729480Sch interfaceC729480Sch = this.h;
        if (interfaceC729480Sch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            interfaceC729480Sch = null;
        }
        interfaceC729480Sch.resume();
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, s[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.h = s0();
        t0().Yh().observe(this, new C1029090cmG(new ALambdaS901S0100000_17(this, 516)));
        t0().R9().observe(this, new C1029090cmG(new ALambdaS893S0100000_9(this, 969)));
    }

    public final boolean u0() {
        if (!CreationReviewerExtKt.LLZZZZ(getCreationData()) && t0().Ae().LIZJ() && CreationReviewerExtKt.b(getCreationData())) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAudioPlayComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAudioPlayComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAudioPlayComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAudioPlayComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAudioPlayComponent.class, "params", "getParams()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPreviewPageParams;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAudioPlayComponent.class, "aiCreationQueueApi", "getAiCreationQueueApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/AICreationQueueApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAudioPlayComponent.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.C0SH7
    public final void X3() {
        if (this.i != u0()) {
            InterfaceC729480Sch interfaceC729480Sch = this.h;
            InterfaceC729480Sch interfaceC729480Sch2 = null;
            if (interfaceC729480Sch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
                interfaceC729480Sch = null;
            }
            interfaceC729480Sch.pause();
            InterfaceC729480Sch interfaceC729480Sch3 = this.h;
            if (interfaceC729480Sch3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
                interfaceC729480Sch3 = null;
            }
            interfaceC729480Sch3.LIZ();
            InterfaceC729480Sch interfaceC729480SchS0 = s0();
            this.h = interfaceC729480SchS0;
            interfaceC729480SchS0.LIZIZ((Function2) this.r.getValue());
            C723090SHw musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo();
            if (musicInfo != null) {
                InterfaceC729480Sch interfaceC729480Sch4 = this.h;
                if (interfaceC729480Sch4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
                } else {
                    interfaceC729480Sch2 = interfaceC729480Sch4;
                }
                interfaceC729480Sch2.LIZLLL(musicInfo);
            }
        }
    }

    public final InterfaceC729480Sch s0() {
        InterfaceC729480Sch projectMusicStrategy;
        if (u0()) {
            this.i = true;
            projectMusicStrategy = new PackMusicStrategy(this, new PropertyReference0Impl(this) { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent$getMusicStrategy$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InfiniAudioPlayComponent) this.receiver).t0();
                }
            }, new InfiniAudioPlayComponent$getMusicStrategy$2(t0()), new ALambdaS848S0100000_17(this, 606), new ALambdaS1004S0100000_17(this, 1));
        } else {
            this.i = false;
            projectMusicStrategy = new ProjectMusicStrategy((FragmentActivity) this.f.getValue(this, s[3]), this.a, t0(), false);
        }
        this.h = projectMusicStrategy;
        return projectMusicStrategy;
    }

    @Override // X.C0SH7
    public final void seek(long j) {
        InterfaceC729480Sch interfaceC729480Sch = this.h;
        if (interfaceC729480Sch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            interfaceC729480Sch = null;
        }
        interfaceC729480Sch.seek(j);
    }

    public InfiniAudioPlayComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0S08.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC418200GLf.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.l = new MutableLiveData<>();
        this.f13417m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = "InfiniAudioPlayComponent";
        this.r = LazyKt__LazyJVMKt.lazy(new Function0<Function2<? super Float, ? super Integer, ? extends Unit>>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent$musicProgressListener$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Function2<? super Float, ? super Integer, ? extends Unit> invoke() {
                final InfiniAudioPlayComponent infiniAudioPlayComponent = this.this$0;
                return new Function2<Float, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent$musicProgressListener$2.1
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
                            com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent r0 = r2
                            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Integer>> r2 = r0.p
                            java.lang.Float r1 = java.lang.Float.valueOf(r4)
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                            r2.setValue(r0)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent$musicProgressListener$2.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                };
            }
        });
    }

    @Override // X.C0SH7
    public final void eV0(VEVolumeChangeOp volumeChangeOp) {
        Intrinsics.checkNotNullParameter(volumeChangeOp, "volumeChangeOp");
        InterfaceC729480Sch interfaceC729480Sch = null;
        if (volumeChangeOp.mType == 1) {
            InterfaceC729480Sch interfaceC729480Sch2 = this.h;
            if (interfaceC729480Sch2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            } else {
                interfaceC729480Sch = interfaceC729480Sch2;
            }
            interfaceC729480Sch.LIZJ(volumeChangeOp.mVolume);
            ((InterfaceC756950Tfu) this.e.getValue(this, s[2])).getData().getAudioData().getMusicModel().setMusicVolume(volumeChangeOp.mVolume);
            this.n.setValue(Float.valueOf(volumeChangeOp.mVolume));
            return;
        }
        InterfaceC729480Sch interfaceC729480Sch3 = this.h;
        if (interfaceC729480Sch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
        } else {
            interfaceC729480Sch = interfaceC729480Sch3;
        }
        interfaceC729480Sch.LJ(volumeChangeOp.mVolume);
        ((InterfaceC756950Tfu) this.e.getValue(this, s[2])).getData().getAudioData().getMusicModel().setVoiceVolume(volumeChangeOp.mVolume);
        this.o.setValue(Float.valueOf(volumeChangeOp.mVolume));
    }

    @Override // X.C0SH7
    public final void LJJLIIIJJI(InfiniMusicPlayInfo musicPlayInfo) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(musicPlayInfo, "musicPlayInfo");
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMusicPlayInfo: ");
        sb.append(musicPlayInfo);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        ((InterfaceC756950Tfu) this.e.getValue(this, s[2])).getData().getAudioData().updateMusicPlayInfo(musicPlayInfo);
        InterfaceC729480Sch interfaceC729480Sch = this.h;
        if (interfaceC729480Sch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicStrategy");
            interfaceC729480Sch = null;
        }
        interfaceC729480Sch.LJJLIIIJJI(musicPlayInfo);
        this.f13417m.setValue(musicPlayInfo);
        if (!CreationReviewerExtKt.LLZZLLIL(getCreationData())) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiT0 = t0();
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) t0().Ae().LJJIJLIJ());
            InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.UPDATE_MUSIC;
            Pair<AbstractC2401761ItP, Boolean> value = infiniWindowsPreviewApiT0.R9().getValue();
            if (value != null) {
                zBooleanValue = value.getSecond().booleanValue();
            } else {
                zBooleanValue = true;
            }
            infiniWindowsPreviewApiT0.j70(interfaceC741680SwN, true, true, zBooleanValue, false, false, null, packFrom);
        }
        if (EditorAnrCrashFixSwitch.LIZ().getMusicSeekTimeOpt()) {
            t0().Sg(new ALambdaS848S0100000_17(this, 608));
        } else {
            t0().s7();
            t0().rW(C2402071Itu.LIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0129  */
    @Override // X.C0SH7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Rq0(X.C723090SHw r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent.Rq0(X.0SHw, boolean):boolean");
    }
}
