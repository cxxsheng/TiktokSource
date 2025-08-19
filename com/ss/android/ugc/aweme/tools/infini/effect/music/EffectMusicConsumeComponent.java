package com.ss.android.ugc.aweme.tools.infini.effect.music;

import X.AbstractC722690SGi;
import X.AbstractC729920SdP;
import X.C0GNE;
import X.C0RGJ;
import X.C0RYS;
import X.C0RYT;
import X.C0RYU;
import X.C0RYV;
import X.C0SH7;
import X.C0SIA;
import X.C1098190eZi;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C723090SHw;
import X.C725650SRs;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC771110U6o;
import X.InterfaceC771550U8g;
import android.text.TextUtils;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicType;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicTypeAdvMusic;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicTypeNormal;
import com.ss.android.ugc.aweme.tools.infini.core.audio.VoiceVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAudioConfigLogicApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageEffectTemplateMusicRecover;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.MusicClipData;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EffectMusicConsumeComponent extends LogicComponent<InterfaceC771550U8g> implements InterfaceC771550U8g, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] C;
    public boolean A;
    public final String B;
    public final ObjectContainer a;
    public CompositeDisposable b;
    public boolean c;
    public volatile String d;
    public Float e;
    public AVMusic f;
    public long g;
    public Boolean h;
    public Boolean i;
    public Boolean j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13296m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13297t;
    public final C680150QfK u;
    public final EffectMusicConsumeComponent v;
    public final C0RYS w;
    public C723090SHw x;
    public String y;
    public double z;

    @Override // X.InterfaceC771550U8g
    public final C0RYS GE0() {
        return this.w;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.v;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.B;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f13297t.getValue(this, C[9]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.k.getValue(this, C[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.b;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.y = null;
    }

    public final InfiniAudioConfigLogicApi t0() {
        return (InfiniAudioConfigLogicApi) this.s.getValue(this, C[8]);
    }

    public final InterfaceC725620SRp u0() {
        return (InterfaceC725620SRp) this.o.getValue(this, C[4]);
    }

    public final C0SH7 x0() {
        return (C0SH7) this.n.getValue(this, C[3]);
    }

    public final InfiniMusicPanelComponentApi z0() {
        return (InfiniMusicPanelComponentApi) this.p.getValue(this, C[5]);
    }

    @Override // X.InterfaceC771550U8g
    public final void qA() {
        this.z = getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "effectApplyFeatureAdaptApi", "getEffectApplyFeatureAdaptApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/adapt/EffectApplyFeatureAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "audioConfig", "getAudioConfig()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniAudioConfigLogicApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(EffectMusicConsumeComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl11);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        SlideEffectMusicModel slideEffectMusicModel;
        AVMusic aVMusic;
        boolean z;
        super.onCreate();
        C723090SHw musicInfo = ik().Ae().getMusicInfo();
        boolean z2 = false;
        if (musicInfo != null && (aVMusic = musicInfo.LIZ) != null) {
            if (aVMusic.getMusicPriority() != -20) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
        }
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null && (slideEffectMusicModel = editPageEffectData.getSlideEffectMusicModel()) != null) {
            this.j = Boolean.valueOf(!slideEffectMusicModel.getNotRecommendMusic());
            if (!slideEffectMusicModel.getExcludeBgm() || !this.c) {
                z2 = true;
            }
            this.i = Boolean.valueOf(z2);
        }
        if (getCreationData().fromDraft()) {
            this.e = ik().r5().getEditor().LJI().s5();
        }
        if (this.a.LIZLLL(InfiniMusicPanelComponentApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPanelComponentApi.class, new ALambdaS901S0100000_17(this, 462));
        }
        this.z = getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume();
    }

    public final void D0(boolean z) {
        boolean z2 = !z;
        if (EnableEditKitAudio.LIZ()) {
            InfiniAudioConfigLogicApi infiniAudioConfigLogicApiT0 = t0();
            if (infiniAudioConfigLogicApiT0 != null) {
                infiniAudioConfigLogicApiT0.Vk1(z2, InfiniAudioConfigLogicApi.DisableChangeVoiceReason.ExcludeEffectMusic);
                return;
            }
            return;
        }
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
        if (infiniMusicPanelComponentApi != null) {
            infiniMusicPanelComponentApi.Pl0(z2, InfiniMusicPanelComponentApi.DisableChangeVoiceReason.ExcludeEffectMusic);
        } else {
            this.i = Boolean.valueOf(z2);
        }
    }

    public final void E0(boolean z) {
        if (z) {
            C680160QfL c680160QfL = this.l;
            KProperty<?>[] kPropertyArr = C;
            InfiniMusicPreloadApi infiniMusicPreloadApi = (InfiniMusicPreloadApi) c680160QfL.getValue(this, kPropertyArr[1]);
            if (infiniMusicPreloadApi != null) {
                infiniMusicPreloadApi.m0();
            }
            InfiniMusicPreloadApi infiniMusicPreloadApi2 = (InfiniMusicPreloadApi) this.l.getValue(this, kPropertyArr[1]);
            if (infiniMusicPreloadApi2 != null) {
                infiniMusicPreloadApi2.KM0();
            }
        }
        boolean z2 = !z;
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
        if (infiniMusicPanelComponentApi != null) {
            infiniMusicPanelComponentApi.fv0(z2);
        } else {
            this.j = Boolean.valueOf(z2);
        }
    }

    public final void F0(float f) {
        if (EnableEditKitAudio.LIZ()) {
            InterfaceC725620SRp interfaceC725620SRpU0 = u0();
            if (interfaceC725620SRpU0 != null) {
                interfaceC725620SRpU0.dr(new C0SIA(VoiceVolumeChangeType.LIZ, f));
                return;
            }
            return;
        }
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
        if (infiniMusicPanelComponentApi != null) {
            infiniMusicPanelComponentApi.c01(f, true, false);
            return;
        }
        C0SH7 c0sh7X0 = x0();
        VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(f);
        Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
        c0sh7X0.eV0(vEVolumeChangeOpOfVoice);
    }

    public final void N0(C0RYU c0ryu) {
        boolean z;
        x0().X3();
        C0GNE c0gne = (C0GNE) this.q.getValue(this, C[6]);
        InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effect music null=");
        if (c0ryu == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c0gne.UR(interfaceC741680SwNR5, StringBuilderCache.release(sb));
    }

    public EffectMusicConsumeComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.f = new AVMusic();
        this.k = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.l = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f13296m = C680170QfM.LIZ(diContainer, InterfaceC771110U6o.class);
        this.n = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.p = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.q = C680170QfM.LIZ(diContainer, C0GNE.class);
        this.r = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.s = C680170QfM.LIZIZ(diContainer, InfiniAudioConfigLogicApi.class);
        this.f13297t = C680170QfM.LIZ(diContainer, CreationData.class);
        this.u = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.v = this;
        this.w = new C0RYS();
        this.z = 1.0d;
        this.A = true;
        this.B = "EffectMusicConsumeComponent";
    }

    @Override // X.InterfaceC771550U8g
    public final boolean gZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportRecoverMusic, scene: ");
        sb.append(scene);
        sb.append(", support: ");
        sb.append(TextUtils.equals(this.y, scene));
        ToolsLogUtil.i(c1098190eZi, "EffectMusicConsume", StringBuilderCache.release(sb));
        if (TextUtils.equals(this.y, scene) && ((Boolean) EditPageEffectTemplateMusicRecover.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public final void O0(C0RYU c0ryu) {
        float fLIZ;
        SlideEffectMusicModel slideEffectMusicModel;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        List<C0RGJ> list;
        C0RGJ c0rgj;
        List<C0RGJ> list2;
        if (c0ryu != null) {
            fLIZ = C0RYV.LIZ(c0ryu);
        } else {
            fLIZ = 1.0f;
        }
        this.e = Float.valueOf(fLIZ);
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null && (slideEffectMusicModel = editPageEffectData.getSlideEffectMusicModel()) != null) {
            boolean z3 = false;
            if (c0ryu != null) {
                z = c0ryu.LIZ;
            } else {
                z = false;
            }
            slideEffectMusicModel.setNotRecommendMusic(z);
            if (c0ryu != null && c0ryu.LIZIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            slideEffectMusicModel.setHasEffectMusic(z2);
            MusicClipData musicClipData = null;
            if (c0ryu != null && (list2 = c0ryu.LIZJ) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0RGJ) it.next()).LJ);
                }
            } else {
                arrayList = null;
            }
            slideEffectMusicModel.setMusicIdList(arrayList);
            if (c0ryu != null && (c0ryu.LIZIZ || (!c0ryu.LIZJ.isEmpty()))) {
                z3 = true;
            }
            slideEffectMusicModel.setExcludeBgm(z3);
            slideEffectMusicModel.setVolume(fLIZ);
            if (c0ryu != null && (list = c0ryu.LIZJ) != null && (c0rgj = (C0RGJ) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                musicClipData = new MusicClipData(c0rgj.LJI, 0.0d, c0rgj.LJFF, 0.0d);
            }
            slideEffectMusicModel.setPgcClipData(musicClipData);
        }
        CreationReviewerExtKt.Y(getCreationData());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    @Override // X.InterfaceC771550U8g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Tf1(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageEffectTemplateMusicRecover.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L14
            return
        L14:
            boolean r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio.LIZ()
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi r0 = r12.z0()
            if (r0 == 0) goto L9a
            androidx.lifecycle.MutableLiveData r0 = r0.bF0()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi r0 = r12.z0()
            if (r0 == 0) goto Lbb
            androidx.lifecycle.MutableLiveData r0 = r0.bF0()
            if (r0 == 0) goto Lbb
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r3 = (com.ss.android.ugc.aweme.shortvideo.AVMusic) r3
            if (r3 == 0) goto Lbb
            X.0SHw r2 = new X.0SHw
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo r4 = new com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo
            r5 = 0
            int r0 = r3.duration
            long r7 = (long) r0
            r9 = 0
            r10 = r9
            r11 = r9
            r4.<init>(r5, r7, r9, r10, r11)
            r2.<init>(r3, r1, r4)
        L56:
            r12.y = r13
            X.0eZi r3 = X.C1098190eZi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "recordChooseMusic， scene: "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = ", music: "
            r1.append(r0)
            X.0SHw r0 = r12.x
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.LIZ
            if (r0 == 0) goto L98
            java.lang.String r0 = r0.musicName
        L75:
            r1.append(r0)
            java.lang.String r0 = ", curMusic: "
            r1.append(r0)
            if (r2 == 0) goto L96
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r2.LIZ
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.musicName
        L85:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "EffectMusicConsume"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r3, r0, r1)
            if (r2 == 0) goto L95
            r12.x = r2
        L95:
            return
        L96:
            r0 = 0
            goto L85
        L98:
            r0 = 0
            goto L75
        L9a:
            java.lang.String r0 = "generic_template_panel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r12.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup r0 = r0.getProjectDataBackup()
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = r0.getAudioData()
            if (r0 == 0) goto Lbb
            X.0SHw r2 = r0.getMusicInfo()
            goto L56
        Lbb:
            r2 = 0
            goto L56
        Lbd:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r12.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = r0.getAudioData()
            X.0SHw r2 = r0.getMusicInfo()
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.music.EffectMusicConsumeComponent.Tf1(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(X.C0RYU r14) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.music.EffectMusicConsumeComponent.I0(X.0RYU):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fa  */
    @Override // X.InterfaceC771550U8g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void NS(com.ss.android.ugc.effectmanager.effect.model.Effect r19) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.music.EffectMusicConsumeComponent.NS(com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    @Override // X.InterfaceC771550U8g
    public final void qY(float f, boolean z) {
        InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
        if (!InfiniPackDataReviewerExtKt.LJIILLIIL(interfaceC741680SwNR5.getData())) {
            return;
        }
        interfaceC741680SwNR5.getEditor().LJI().q5(f, !z);
    }

    public final void A0(boolean z, boolean z2) {
        float f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.B);
        sb.append(" handleFeatureAndVolume");
        ((InterfaceC771110U6o) this.f13296m.getValue(this, C[2])).Iu0(StringBuilderCache.release(sb), !z);
        if (z2) {
            Boolean bool = this.h;
            if (bool != null) {
                getCreationData().getEditorData().getAudioData().getMusicModel().setVoiceVolumeDisable(bool.booleanValue());
            }
            this.h = null;
            if (RecordMicrophoneOpt.LIZ() || RecordLivePhotoOptimize.LIZ()) {
                F0((float) this.z);
                return;
            }
        }
        if (!z && !getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolumeDisable()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        F0(f);
    }

    public final void B0(InfiniMusicPanelComponentApi infiniMusicPanelComponentApi, AVMusic aVMusic) {
        boolean z;
        SlideEffectMusicModel slideEffectMusicModel;
        InterfaceC725620SRp interfaceC725620SRpU0;
        InterfaceC725620SRp interfaceC725620SRpU02;
        if (Intrinsics.areEqual(this.f, aVMusic)) {
            return;
        }
        this.f = aVMusic;
        if (aVMusic != null && aVMusic.getMusicPriority() != -20) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        InfiniEditEffectData editPageEffectData = ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null && (slideEffectMusicModel = editPageEffectData.getSlideEffectMusicModel()) != null && slideEffectMusicModel.getHasEffectMusic()) {
            float fFloatValue = 1.0f;
            if (EnableEditKitAudio.LIZ()) {
                if (this.c) {
                    InfiniAudioConfigLogicApi infiniAudioConfigLogicApiT0 = t0();
                    if (infiniAudioConfigLogicApiT0 != null) {
                        infiniAudioConfigLogicApiT0.Vk1(!slideEffectMusicModel.getExcludeBgm(), InfiniAudioConfigLogicApi.DisableChangeVoiceReason.ExcludeEffectMusic);
                    }
                    if (slideEffectMusicModel.getExcludeBgm() && (interfaceC725620SRpU02 = u0()) != null) {
                        interfaceC725620SRpU02.dr(new C0SIA(VoiceVolumeChangeType.LIZ, 0.0f));
                        return;
                    }
                    return;
                }
                InfiniAudioConfigLogicApi infiniAudioConfigLogicApiT02 = t0();
                if (infiniAudioConfigLogicApiT02 != null) {
                    infiniAudioConfigLogicApiT02.Vk1(true, InfiniAudioConfigLogicApi.DisableChangeVoiceReason.ExcludeEffectMusic);
                }
                if (!slideEffectMusicModel.getExcludeBgm() || getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolumeDisable() || (interfaceC725620SRpU0 = u0()) == null) {
                    return;
                }
                VoiceVolumeChangeType voiceVolumeChangeType = VoiceVolumeChangeType.LIZ;
                Float f = this.e;
                if (f != null) {
                    fFloatValue = f.floatValue();
                }
                interfaceC725620SRpU0.dr(new C0SIA(voiceVolumeChangeType, fFloatValue));
                return;
            }
            if (this.c) {
                infiniMusicPanelComponentApi.Pl0(true ^ slideEffectMusicModel.getExcludeBgm(), InfiniMusicPanelComponentApi.DisableChangeVoiceReason.ExcludeEffectMusic);
                if (!slideEffectMusicModel.getExcludeBgm()) {
                    return;
                }
                infiniMusicPanelComponentApi.c01(0.0f, false, false);
                return;
            }
            infiniMusicPanelComponentApi.Pl0(true, InfiniMusicPanelComponentApi.DisableChangeVoiceReason.ExcludeEffectMusic);
            if (!slideEffectMusicModel.getExcludeBgm() || getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolumeDisable()) {
                return;
            }
            Float f2 = this.e;
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            }
            infiniMusicPanelComponentApi.c01(fFloatValue, false, false);
        }
    }

    @Override // X.InterfaceC771550U8g
    public final void E91(C723090SHw c723090SHw, String scene) {
        C723090SHw c723090SHw2;
        String str;
        PlayMusicType playMusicType;
        AVMusic aVMusic;
        AVMusic aVMusic2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (getCreationData().getEditorData().getAudioData().getMusicInfo() != null && c723090SHw == null) {
            this.x = null;
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recoverChooseMusic has music, clear musicInfo, scene: ");
            sb.append(scene);
            ToolsLogUtil.i(c1098190eZi, "EffectMusicConsume", StringBuilderCache.release(sb));
            return;
        }
        if (!EnableEditKitAudio.LIZ() || (c723090SHw2 = this.x) == null || (aVMusic2 = c723090SHw2.LIZ) == null || !aVMusic2.isAdvEditorMusic) {
            if (!Intrinsics.areEqual(scene, "generic_template_panel") || c723090SHw == null) {
                c723090SHw = this.x;
            }
            c723090SHw2 = c723090SHw;
        }
        C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recoverChooseMusic, scene: ");
        sb2.append(scene);
        sb2.append(", musicInfo: ");
        if (c723090SHw2 != null && (aVMusic = c723090SHw2.LIZ) != null) {
            str = aVMusic.musicName;
        } else {
            str = null;
        }
        sb2.append(str);
        ToolsLogUtil.i(c1098190eZi2, "EffectMusicConsume", StringBuilderCache.release(sb2));
        if (c723090SHw2 != null) {
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApiZ0 = z0();
            if (infiniMusicPanelComponentApiZ0 != null) {
                infiniMusicPanelComponentApiZ0.xV(c723090SHw2.LIZ, new AbstractC722690SGi() { // from class: X.0SGm
                }, c723090SHw2.LIZJ);
            }
            if (z0() == null) {
                if (EnableEditKitAudio.LIZ()) {
                    InterfaceC725620SRp interfaceC725620SRpU0 = u0();
                    if (interfaceC725620SRpU0 != null) {
                        if (c723090SHw2.LIZ.isAdvEditorMusic) {
                            playMusicType = PlayMusicTypeAdvMusic.LIZ;
                        } else {
                            playMusicType = PlayMusicTypeNormal.LIZ;
                        }
                        interfaceC725620SRpU0.QB(new C725650SRs(playMusicType, c723090SHw2, true));
                    }
                } else {
                    x0().Rq0(c723090SHw2, true);
                }
            }
            this.x = null;
        }
    }

    public final void s0(String localPath, AbstractC729920SdP abstractC729920SdP, float f) {
        AudioParams audioParams;
        int repeat_normal;
        Intrinsics.checkNotNullParameter(abstractC729920SdP, "<this>");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        if (abstractC729920SdP instanceof C0RGJ) {
            audioParams = new AudioParams(AudioParams.Type.EFFECT_MUSIC_PGC);
        } else if (abstractC729920SdP instanceof C0RYT) {
            audioParams = new AudioParams(AudioParams.Type.EFFECT_MUSIC_UGC);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        audioParams.LIZJ = localPath;
        audioParams.LJFF = abstractC729920SdP.LIZIZ();
        audioParams.LJI = abstractC729920SdP.LIZIZ() + abstractC729920SdP.LIZ();
        audioParams.LJIIJ = Float.valueOf(abstractC729920SdP.LIZJ());
        if (abstractC729920SdP.LIZLLL()) {
            repeat_normal = NLESegmentAudio.getREPEAT_INFINITE();
        } else {
            repeat_normal = NLESegmentAudio.getREPEAT_NORMAL();
        }
        audioParams.LJIILL = Integer.valueOf(repeat_normal);
        audioParams.LJIIIZ = f;
        ik().r5().getEditor().LJIIJJI().LLILLJJLI(audioParams, true, false);
    }
}
