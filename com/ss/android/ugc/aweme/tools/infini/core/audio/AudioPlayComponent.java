package com.ss.android.ugc.aweme.tools.infini.core.audio;

import X.AbstractC2401751ItO;
import X.C0SGY;
import X.C0SIA;
import X.C0SIB;
import X.C0SIQ;
import X.C0SJQ;
import X.C1029010cm8;
import X.C1DWL;
import X.C1G59;
import X.C2248641Ct1;
import X.C2259771DQe;
import X.C541960L7f;
import X.C648760PPz;
import X.C680150QfK;
import X.C680170QfM;
import X.C723090SHw;
import X.C725640SRr;
import X.C725650SRs;
import X.C762070ToA;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC725630SRq;
import X.InterfaceC725670SRu;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import Y.AObjectS287S0100000_17;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class AudioPlayComponent extends LogicComponent<InterfaceC725620SRp> implements InterfaceC725620SRp, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public C725640SRr b;
    public final C680150QfK c;
    public InterfaceC725630SRq d;
    public final C680150QfK e;
    public final AudioPlayComponent f;
    public final C762070ToA<Boolean> g;
    public final MutableLiveData<C723090SHw> h;
    public final MutableLiveData<InfiniMusicPlayInfo> i;
    public final MutableLiveData<C0SIB> j;
    public final MutableLiveData<C0SIB> k;
    public final MutableLiveData<Pair<Float, Integer>> l;

    /* renamed from: m, reason: collision with root package name */
    public final String f13214m;
    public final Lazy n;
    public final Map<String, Integer> o;

    @Override // X.InterfaceC725620SRp
    public final MutableLiveData LLIILZL() {
        return this.l;
    }

    @Override // X.InterfaceC725620SRp
    public final C762070ToA XB() {
        return this.g;
    }

    @Override // X.InterfaceC725620SRp
    public final MutableLiveData Xg() {
        return this.i;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f13214m;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC725620SRp
    public final MutableLiveData getMusicInfo() {
        return this.h;
    }

    @Override // X.InterfaceC725620SRp
    public final MutableLiveData getMusicVolume() {
        return this.j;
    }

    @Override // X.InterfaceC725620SRp
    public final MutableLiveData vG() {
        return this.k;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, p[0]);
    }

    public final LegacyWindowPreviewApi s0() {
        return (LegacyWindowPreviewApi) this.e.getValue(this, p[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AudioPlayComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AudioPlayComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/legacy/LegacyWindowPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC725620SRp
    public final long LLJILLL() {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPlayPosition | musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        InterfaceC725630SRq interfaceC725630SRq = this.d;
        if (interfaceC725630SRq != null) {
            return interfaceC725630SRq.LLJILLL();
        }
        return 0L;
    }

    @Override // X.InterfaceC725620SRp
    public final long getPlayDuration() {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPlayDuration | musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        InterfaceC725630SRq interfaceC725630SRq = this.d;
        if (interfaceC725630SRq != null) {
            return interfaceC725630SRq.getPlayDuration();
        }
        return 0L;
    }

    @Override // X.InterfaceC725620SRp
    public final C0SIQ getStrategyType() {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStrategyType | musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        InterfaceC725630SRq interfaceC725630SRq = this.d;
        if (interfaceC725630SRq != null) {
            return interfaceC725630SRq.getType();
        }
        return null;
    }

    @Override // X.InterfaceC725620SRp
    public final boolean isPlaying() {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPlaying | musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        InterfaceC725630SRq interfaceC725630SRq = this.d;
        if (interfaceC725630SRq != null) {
            return interfaceC725630SRq.isPlaying();
        }
        return false;
    }

    @Override // X.InterfaceC725620SRp
    public final void pauseMusic() {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseMusic | musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        InterfaceC725630SRq interfaceC725630SRq = this.d;
        if (interfaceC725630SRq != null) {
            interfaceC725630SRq.pause();
        }
    }

    @Override // X.InterfaceC725620SRp
    public final void resumeMusic() {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeMusic | musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        InterfaceC725630SRq interfaceC725630SRq = this.d;
        if (interfaceC725630SRq != null) {
            interfaceC725630SRq.resume();
        }
    }

    @Override // X.InterfaceC725620SRp
    public final void LN() {
        List<C0SJQ> list;
        boolean z;
        Integer numG51;
        C725640SRr c725640SRr = this.b;
        if (c725640SRr != null) {
            list = c725640SRr.LJ;
        } else {
            list = null;
        }
        if (list != null) {
            for (C0SJQ c0sjq : list) {
                if (c0sjq.LIZ().LIZ) {
                    this.g.setValue(Boolean.valueOf(c0sjq.LIZ().LIZIZ));
                    C541960L7f c541960L7f = C541960L7f.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateOriginVoiceStatus | updateOriginVoiceStatus intercepted(");
                    c0sjq.name();
                    sb.append("InfiniAudioConfigLogicComponent");
                    sb.append("), musicStrategy(");
                    sb.append(this.d);
                    sb.append(')');
                    C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        C541960L7f c541960L7f2 = C541960L7f.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateOriginVoiceStatus | real updateOriginVoiceStatus, musicStrategy(");
        sb2.append(this.d);
        sb2.append(')');
        C1G59.LJIILIIL(c541960L7f2, StringBuilderCache.release(sb2));
        if (s0().r5().getEditor().LIZ.LJIIIZ().LJJJJI("AudioTrackType", "ORIGIN") != null) {
            z = true;
        } else {
            z = false;
            for (InterfaceC732090Sgu interfaceC732090Sgu : s0().r5().getEditor().LJIIJ().LLJ()) {
                if (interfaceC732090Sgu.getResourceInfo().getSecond().intValue() == 3 && (numG51 = G51(interfaceC732090Sgu.getResourceInfo().getFirst())) != null && numG51.intValue() == 0) {
                    z = true;
                }
            }
        }
        this.g.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC725620SRp
    public final void X3() {
        C0SIQ type;
        C0SIQ c0siqInvoke;
        InterfaceC725630SRq interfaceC725630SRq;
        Function1<C0SIQ, InterfaceC725630SRq> function1;
        Function0<C0SIQ> function0;
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchAudioPlayer | musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        InterfaceC725630SRq interfaceC725630SRq2 = this.d;
        InterfaceC725630SRq interfaceC725630SRqInvoke = null;
        if (interfaceC725630SRq2 != null) {
            type = interfaceC725630SRq2.getType();
        } else {
            type = null;
        }
        C725640SRr c725640SRr = this.b;
        if (c725640SRr != null && (function0 = c725640SRr.LIZ) != null) {
            c0siqInvoke = function0.invoke();
        } else {
            c0siqInvoke = null;
        }
        if (Intrinsics.areEqual(type, c0siqInvoke)) {
            return;
        }
        InterfaceC725630SRq interfaceC725630SRq3 = this.d;
        if (interfaceC725630SRq3 != null) {
            interfaceC725630SRq3.pause();
        }
        InterfaceC725630SRq interfaceC725630SRq4 = this.d;
        if (interfaceC725630SRq4 != null) {
            interfaceC725630SRq4.LIZ();
        }
        C725640SRr c725640SRr2 = this.b;
        if (c725640SRr2 != null && (function1 = c725640SRr2.LIZIZ) != null) {
            Intrinsics.checkNotNull(c725640SRr2);
            interfaceC725630SRqInvoke = function1.invoke(c725640SRr2.LIZ.invoke());
        }
        this.d = interfaceC725630SRqInvoke;
        if (interfaceC725630SRqInvoke != null) {
            interfaceC725630SRqInvoke.LIZIZ((Function2) this.n.getValue());
        }
        C723090SHw musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo();
        if (musicInfo != null && (interfaceC725630SRq = this.d) != null) {
            interfaceC725630SRq.LIZLLL(musicInfo);
        }
    }

    @Override // X.InterfaceC725620SRp
    public final void jF0() {
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI;
        String str;
        String mid;
        MusicParams music;
        MusicParams music2;
        PackEditorRuntime editor;
        InterfaceC741680SwN interfaceC741680SwNR5 = s0().r5();
        String str2 = null;
        if (interfaceC741680SwNR5 != null && (editor = interfaceC741680SwNR5.getEditor()) != null) {
            iNLEMusicEditorRuntimeLJIIJJI = editor.LJIIJJI();
        } else {
            iNLEMusicEditorRuntimeLJIIJJI = null;
        }
        if (getCreationData().getAdvanceEditorModel().getAdvanceBgm() != null && iNLEMusicEditorRuntimeLJIIJJI != null && iNLEMusicEditorRuntimeLJIIJJI.getMusic() != null) {
            if (iNLEMusicEditorRuntimeLJIIJJI != null && (music2 = iNLEMusicEditorRuntimeLJIIJJI.getMusic()) != null) {
                str = music2.LJIJJLI;
            } else {
                str = null;
            }
            Music advanceBgm = getCreationData().getAdvanceEditorModel().getAdvanceBgm();
            if (advanceBgm != null) {
                mid = advanceBgm.getMid();
            } else {
                mid = null;
            }
            if (Intrinsics.areEqual(str, mid)) {
                InfiniMusicPlayInfo infiniMusicPlayInfo = new InfiniMusicPlayInfo(0L, -1L, false, false, 0);
                Music advanceBgm2 = getCreationData().getAdvanceEditorModel().getAdvanceBgm();
                if (advanceBgm2 != null) {
                    if (iNLEMusicEditorRuntimeLJIIJJI != null && (music = iNLEMusicEditorRuntimeLJIIJJI.getMusic()) != null) {
                        str2 = music.LIZJ;
                    }
                    advanceBgm2.setPath(str2);
                }
                MutableLiveData<C723090SHw> mutableLiveData = this.h;
                C2259771DQe c2259771DQe = MusicBuzModel.Companion;
                Music advanceBgm3 = getCreationData().getAdvanceEditorModel().getAdvanceBgm();
                Intrinsics.checkNotNull(advanceBgm3);
                c2259771DQe.getClass();
                mutableLiveData.setValue(new C723090SHw(C1DWL.LIZ(C2259771DQe.LIZ(advanceBgm3)), new ArrayList(), infiniMusicPlayInfo));
                this.i.setValue(infiniMusicPlayInfo);
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC725630SRq interfaceC725630SRqInvoke;
        Function1<C0SIQ, InterfaceC725630SRq> function1;
        super.onCreate();
        C725640SRr c725640SRr = this.b;
        if (c725640SRr != null && (function1 = c725640SRr.LIZIZ) != null) {
            Intrinsics.checkNotNull(c725640SRr);
            interfaceC725630SRqInvoke = function1.invoke(c725640SRr.LIZ.invoke());
        } else {
            interfaceC725630SRqInvoke = null;
        }
        this.d = interfaceC725630SRqInvoke;
        s0().Yh().observe(this, new C1029010cm8(new ALambdaS901S0100000_17(this, 429)));
        s0().R9().observe(this, new C1029010cm8(new ALambdaS901S0100000_17(this, 430)));
        s0().Ph().observe(this, new AObjectS287S0100000_17(this, 86));
        s0().Ec().observe(this, new C1029010cm8(new ALambdaS901S0100000_17(this, 431)));
        double musicVolume = getCreationData().getEditorData().getAudioData().getMusicModel().getMusicVolume();
        double voiceVolume = getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume();
        dr(new C0SIA(MusicVolumeChangeNoOpType.LIZ, (float) musicVolume));
        dr(new C0SIA(VoiceVolumeChangeNoOpType.LIZ, (float) voiceVolume));
    }

    @Override // X.InterfaceC725620SRp
    public final void zx(C725640SRr audioPlayConfig) {
        Intrinsics.checkNotNullParameter(audioPlayConfig, "audioPlayConfig");
        this.b = audioPlayConfig;
    }

    @Override // X.InterfaceC725620SRp
    public final void seek(long j) {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek | time(");
        sb.append(j);
        sb.append("), musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        InterfaceC725630SRq interfaceC725630SRq = this.d;
        if (interfaceC725630SRq != null) {
            interfaceC725630SRq.seek(j);
        }
    }

    public AudioPlayComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, LegacyWindowPreviewApi.class);
        this.f = this;
        this.g = new C762070ToA<>(Boolean.FALSE);
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f13214m = "AudioPlayComponent";
        C2248641Ct1.LIZIZ(new ALambdaS848S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.n = LazyKt__LazyJVMKt.lazy(new Function0<Function2<? super Float, ? super Integer, ? extends Unit>>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent$musicProgressListener$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Function2<? super Float, ? super Integer, ? extends Unit> invoke() {
                final AudioPlayComponent audioPlayComponent = this.this$0;
                return new Function2<Float, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent$musicProgressListener$2.1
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
                            com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent r0 = r2
                            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Float, java.lang.Integer>> r2 = r0.l
                            java.lang.Float r1 = java.lang.Float.valueOf(r4)
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                            r2.setValue(r0)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent$musicProgressListener$2.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                };
            }
        });
        this.o = new LinkedHashMap();
    }

    @Override // X.InterfaceC725620SRp
    public final Integer G51(String resourcePath) {
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Lazy lazy = MsuicSlardarCrashFixAudioANR.LIZ;
        if (((Boolean) MsuicSlardarCrashFixAudioANR.LIZ.getValue()).booleanValue()) {
            if (this.o.containsKey(resourcePath)) {
                return (Integer) ((LinkedHashMap) this.o).get(resourcePath);
            }
            int iCheckAudioFile = VEUtils.checkAudioFile(resourcePath);
            this.o.put(resourcePath, Integer.valueOf(iCheckAudioFile));
            return Integer.valueOf(iCheckAudioFile);
        }
        return Integer.valueOf(VEUtils.checkAudioFile(resourcePath));
    }

    @Override // X.InterfaceC725620SRp
    public final void LJJLIIIJJI(InfiniMusicPlayInfo musicPlayInfo) {
        Function0<Boolean> function0;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(musicPlayInfo, "musicPlayInfo");
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMusicPlayInfo | musicPlayInfo(");
        sb.append(musicPlayInfo);
        sb.append("), musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        getCreationData().getEditorData().getAudioData().updateMusicPlayInfo(musicPlayInfo);
        InterfaceC725630SRq interfaceC725630SRq = this.d;
        if (interfaceC725630SRq != null) {
            interfaceC725630SRq.LJJLIIIJJI(musicPlayInfo);
        }
        this.i.setValue(musicPlayInfo);
        C725640SRr c725640SRr = this.b;
        if (c725640SRr != null && (function0 = c725640SRr.LIZJ) != null && function0.invoke().booleanValue()) {
            LegacyWindowPreviewApi legacyWindowPreviewApiS0 = s0();
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) s0().Ae().LJJIJLIJ());
            LegacyWindowPreviewApi.PackFrom packFrom = LegacyWindowPreviewApi.PackFrom.UPDATE_MUSIC;
            Pair<AbstractC2401751ItO, Boolean> value = legacyWindowPreviewApiS0.R9().getValue();
            if (value != null) {
                zBooleanValue = value.getSecond().booleanValue();
            } else {
                zBooleanValue = true;
            }
            legacyWindowPreviewApiS0.My0(interfaceC741680SwN, true, true, zBooleanValue, false, false, null, packFrom);
        }
        s0().Sg(new ALambdaS848S0100000_17(this, 512));
    }

    @Override // X.InterfaceC725620SRp
    public final boolean QB(C725650SRs playMusicOp) {
        String name;
        Integer numValueOf;
        PackEditorRuntime editor;
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI;
        Function0<Boolean> function0;
        boolean zBooleanValue;
        String str;
        AVMusic aVMusic;
        AVMusic aVMusic2;
        AVMusic aVMusic3;
        List<InterfaceC725670SRu> list;
        AVMusic aVMusic4;
        Intrinsics.checkNotNullParameter(playMusicOp, "playMusicOp");
        C723090SHw c723090SHw = playMusicOp.LIZIZ;
        if (c723090SHw != null && Intrinsics.areEqual(this.h.getValue(), c723090SHw)) {
            C541960L7f c541960L7f = C541960L7f.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playMusic | playMusic same, name(");
            String name2 = c723090SHw.LIZ.getName();
            if (name2 == null) {
                name2 = "";
            }
            sb.append(name2);
            sb.append("), musicStrategy(");
            sb.append(this.d);
            sb.append(')');
            C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
            return false;
        }
        C725640SRr c725640SRr = this.b;
        String name3 = null;
        if (c725640SRr != null && (list = c725640SRr.LIZLLL) != null) {
            for (InterfaceC725670SRu interfaceC725670SRu : list) {
                if (interfaceC725670SRu.LIZ()) {
                    C541960L7f c541960L7f2 = C541960L7f.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("playMusic | playMusic intercepted(");
                    sb2.append(interfaceC725670SRu.name());
                    sb2.append("), name(");
                    if (c723090SHw != null && (aVMusic4 = c723090SHw.LIZ) != null) {
                        name3 = aVMusic4.getName();
                    }
                    sb2.append(name3);
                    sb2.append("), musicStrategy(");
                    sb2.append(this.d);
                    sb2.append(')');
                    C1G59.LJIILIIL(c541960L7f2, StringBuilderCache.release(sb2));
                    return false;
                }
            }
        }
        C541960L7f c541960L7f3 = C541960L7f.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("playMusic | real play [name]:");
        if (c723090SHw != null && (aVMusic3 = c723090SHw.LIZ) != null) {
            name = aVMusic3.getName();
        } else {
            name = null;
        }
        sb3.append(name);
        sb3.append(" , duration(");
        if (c723090SHw != null && (aVMusic2 = c723090SHw.LIZ) != null) {
            numValueOf = Integer.valueOf(aVMusic2.duration);
        } else {
            numValueOf = null;
        }
        sb3.append(numValueOf);
        sb3.append(") , path(");
        if (c723090SHw != null && (aVMusic = c723090SHw.LIZ) != null) {
            name3 = aVMusic.path;
        }
        sb3.append(name3);
        sb3.append("), musicStrategy(");
        sb3.append(this.d);
        sb3.append(')');
        C1G59.LJIILIIL(c541960L7f3, StringBuilderCache.release(sb3));
        this.h.setValue(c723090SHw);
        PlayMusicType playMusicType = playMusicOp.LIZ;
        if (Intrinsics.areEqual(playMusicType, PlayMusicTypeNormal.LIZ)) {
            if (c723090SHw != null && (str = c723090SHw.LIZ.path) != null && str.length() != 0) {
                InterfaceC725630SRq interfaceC725630SRq = this.d;
                if (interfaceC725630SRq != null) {
                    interfaceC725630SRq.LIZLLL(c723090SHw);
                }
                C648760PPz.LIZ(c723090SHw.LIZ.path);
            } else {
                InterfaceC725630SRq interfaceC725630SRq2 = this.d;
                if (interfaceC725630SRq2 != null) {
                    interfaceC725630SRq2.LIZ();
                }
            }
        } else if (Intrinsics.areEqual(playMusicType, PlayMusicTypeAdvMusic.LIZ)) {
            InterfaceC741680SwN interfaceC741680SwNR5 = s0().r5();
            if (interfaceC741680SwNR5 != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMusicEditorRuntimeLJIIJJI = editor.LJIIJJI()) != null) {
                iNLEMusicEditorRuntimeLJIIJJI.LJJLJLI(getCreationData().getAdvanceEditorModel().getAdvanceMusicTrackJson(), CollectionsKt__CollectionsKt.listOf((Object[]) new AudioParams.Type[]{AudioParams.Type.BGM, AudioParams.Type.EDITOR_MUSIC}));
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C725640SRr c725640SRr2 = this.b;
        if (c725640SRr2 != null && (function0 = c725640SRr2.LIZJ) != null && function0.invoke().booleanValue()) {
            LegacyWindowPreviewApi legacyWindowPreviewApiS0 = s0();
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) s0().Ae().LJJIJLIJ());
            LegacyWindowPreviewApi.PackFrom packFrom = LegacyWindowPreviewApi.PackFrom.PLAY_MUSIC;
            Pair<AbstractC2401751ItO, Boolean> value = legacyWindowPreviewApiS0.R9().getValue();
            if (value != null) {
                zBooleanValue = value.getSecond().booleanValue();
            } else {
                zBooleanValue = true;
            }
            legacyWindowPreviewApiS0.My0(interfaceC741680SwN, true, true, zBooleanValue, false, false, null, packFrom);
        }
        if (EditorAnrCrashFixSwitch.LIZ().getMusicSeekTimeOpt()) {
            if (playMusicOp.LIZJ) {
                s0().Sg(new ALambdaS848S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
                return true;
            }
            s0().Me0();
            return true;
        }
        if (playMusicOp.LIZJ) {
            s0().s7();
        }
        s0().Me0();
        return true;
    }

    @Override // X.InterfaceC725620SRp
    public final void dr(C0SIA volumeChangeOp) {
        Intrinsics.checkNotNullParameter(volumeChangeOp, "volumeChangeOp");
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeVolume | volumeChangeOp(");
        sb.append(volumeChangeOp);
        sb.append("), musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        VolumeChangeType volumeChangeType = volumeChangeOp.LIZ;
        if (!Intrinsics.areEqual(volumeChangeType, MusicVolumeChangeType.LIZ) && !Intrinsics.areEqual(volumeChangeType, AllMusicVolumeChangeType.LIZ)) {
            if (Intrinsics.areEqual(volumeChangeType, VoiceVolumeChangeType.LIZ)) {
                InterfaceC725630SRq interfaceC725630SRq = this.d;
                if (interfaceC725630SRq != null) {
                    interfaceC725630SRq.LJI(volumeChangeOp);
                }
                getCreationData().getEditorData().getAudioData().getMusicModel().setVoiceVolume(volumeChangeOp.LIZIZ);
                this.k.setValue(new C0SIB(volumeChangeOp.LIZIZ, volumeChangeOp.LIZJ));
                return;
            }
            if (volumeChangeType instanceof SlotVolumeChangeType) {
                InterfaceC725630SRq interfaceC725630SRq2 = this.d;
                if (interfaceC725630SRq2 != null) {
                    interfaceC725630SRq2.LJFF(volumeChangeOp);
                }
                getCreationData().getEditorData().getAudioData().getMusicModel().setVoiceVolume(volumeChangeOp.LIZIZ);
                this.k.setValue(new C0SIB(volumeChangeOp.LIZIZ, volumeChangeOp.LIZJ));
                return;
            }
            if (Intrinsics.areEqual(volumeChangeType, VoiceVolumeChangeNoOpType.LIZ)) {
                getCreationData().getEditorData().getAudioData().getMusicModel().setVoiceVolume(volumeChangeOp.LIZIZ);
                this.k.setValue(new C0SIB(volumeChangeOp.LIZIZ, volumeChangeOp.LIZJ));
                return;
            } else {
                if (Intrinsics.areEqual(volumeChangeType, MusicVolumeChangeNoOpType.LIZ)) {
                    getCreationData().getEditorData().getAudioData().getMusicModel().setMusicVolume(volumeChangeOp.LIZIZ);
                    this.j.setValue(new C0SIB(volumeChangeOp.LIZIZ, volumeChangeOp.LIZJ));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        InterfaceC725630SRq interfaceC725630SRq3 = this.d;
        if (interfaceC725630SRq3 != null) {
            interfaceC725630SRq3.LJ(volumeChangeOp);
        }
        getCreationData().getEditorData().getAudioData().getMusicModel().setMusicVolume(volumeChangeOp.LIZIZ);
        this.j.setValue(new C0SIB(volumeChangeOp.LIZIZ, volumeChangeOp.LIZJ));
    }

    @Override // X.InterfaceC725620SRp
    public final void Ox0(boolean z, boolean z2) {
        float voiceVolume;
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVoiceMute | isMute(");
        sb.append(z);
        sb.append("), isFromUser(");
        sb.append(z2);
        sb.append("), musicStrategy(");
        sb.append(this.d);
        sb.append(')');
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        if (z) {
            dr(new C0SIA(VoiceVolumeChangeType.LIZ, 0.0f, new C0SGY(z2, false, false, 6)));
            return;
        }
        if (getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume() == 0.0d) {
            voiceVolume = 1.0f;
        } else {
            voiceVolume = (float) getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume();
        }
        dr(new C0SIA(VoiceVolumeChangeType.LIZ, voiceVolume, new C0SGY(z2, false, false, 6)));
    }
}
