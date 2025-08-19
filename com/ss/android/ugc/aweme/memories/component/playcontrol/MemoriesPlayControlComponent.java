package com.ss.android.ugc.aweme.memories.component.playcontrol;

import X.AbstractC722690SGi;
import X.C0SIT;
import X.C1373030lj0;
import X.C1374970lm8;
import X.C1387700m6f;
import X.C1DWL;
import X.C2259771DQe;
import X.C680150QfK;
import X.C680170QfM;
import X.C722720SGl;
import X.C725650SRs;
import X.InterfaceC1374890lm0;
import X.InterfaceC1374940lm5;
import X.InterfaceC1374950lm6;
import X.InterfaceC1386740m57;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicTypeNormal;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class MemoriesPlayControlComponent extends LogicComponent<InterfaceC1374950lm6> implements InterfaceC1374950lm6, InterfaceC680210QfQ, InterfaceC1386740m57 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f11223m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public int i;
    public Integer j;
    public final C1374970lm8 k;
    public boolean l;

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
    }

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i, int i2) {
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        MemoriesDataCenter.LJIIIIZZ(this);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, f11223m[5]);
    }

    public final InterfaceC725620SRp s0() {
        return (InterfaceC725620SRp) this.f.getValue(this, f11223m[4]);
    }

    public final InterfaceC1374940lm5 t0() {
        return (InterfaceC1374940lm5) this.c.getValue(this, f11223m[1]);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, f11223m[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        MemoriesDataCenter.LJ(this);
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS913S0100000_29(this, 411));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesPlayControlComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesPlayControlComponent.class, "memoriesDataApi", "getMemoriesDataApi()Lcom/ss/android/ugc/aweme/memories/component/data/MemoriesDataApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesPlayControlComponent.class, "memoriesTarotFlowLogicApi", "getMemoriesTarotFlowLogicApi()Lcom/ss/android/ugc/aweme/memories/component/tarotflow/MemoriesTarotFlowLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MemoriesPlayControlComponent.class, "playerConfig", "getPlayerConfig()Lcom/ss/android/ugc/aweme/services/social/memories/sharememories/model/LaunchConfig;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MemoriesPlayControlComponent.class, "audioPlay", "getAudioPlay()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MemoriesPlayControlComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MemoriesPlayControlComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl7);
        f11223m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
    }

    public MemoriesPlayControlComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1374940lm5.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC1374890lm0.class);
        this.e = C680170QfM.LIZ(diContainer, LaunchConfig.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC725620SRp.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.i = -1;
        this.k = new C1374970lm8();
        System.currentTimeMillis();
    }

    public final void x0(Aweme aweme) {
        String aid;
        AVMusic aVMusicLIZ;
        String musicId;
        String musicId2;
        Music music;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replayMusic - start | ");
        String musicId3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1387700m6f.LJII("MemoriesPlayControlComponent", StringBuilderCache.release(sb));
        if (aweme != null && (music = aweme.getMusic()) != null) {
            MusicBuzModel.Companion.getClass();
            aVMusicLIZ = C1DWL.LIZ(C2259771DQe.LIZ(music));
            String str2 = aVMusicLIZ.path;
            if (str2 == null || str2.length() == 0) {
                List<String> urlList = aVMusicLIZ.playUrl.getUrlList();
                if (urlList != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                } else {
                    str = null;
                }
                aVMusicLIZ.path = str;
            }
            musicId = aVMusicLIZ.getMusicId();
        } else {
            aVMusicLIZ = null;
            musicId = null;
        }
        AVMusic music2 = getCreationData().getEditorData().getAudioData().getMusic();
        if (music2 != null) {
            musicId2 = music2.getMusicId();
        } else {
            musicId2 = null;
        }
        if (Intrinsics.areEqual(musicId, musicId2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("replayMusic - skip | same music | ");
            if (aVMusicLIZ != null) {
                musicId3 = aVMusicLIZ.getMusicId();
            }
            sb2.append(musicId3);
            C1387700m6f.LJII("MemoriesPlayControlComponent", StringBuilderCache.release(sb2));
            return;
        }
        InterfaceC725620SRp interfaceC725620SRpS0 = s0();
        PlayMusicTypeNormal playMusicTypeNormal = PlayMusicTypeNormal.LIZ;
        interfaceC725620SRpS0.QB(new C725650SRs(playMusicTypeNormal, null, true));
        InfiniAudioModel audioData = getCreationData().getEditorData().getAudioData();
        C722720SGl c722720SGl = new AbstractC722690SGi() { // from class: X.0SGl
        };
        audioData.setMusic(null, c722720SGl, null);
        s0().X3();
        if (Intrinsics.areEqual(s0().getStrategyType(), C0SIT.LIZ) && aVMusicLIZ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("replayMusic - play | ");
            sb3.append(aVMusicLIZ.getMusicId());
            C1387700m6f.LJII("MemoriesPlayControlComponent", StringBuilderCache.release(sb3));
            getCreationData().getEditorData().getAudioData().setMusic(aVMusicLIZ, c722720SGl, null);
            s0().QB(new C725650SRs(playMusicTypeNormal, getCreationData().getEditorData().getAudioData().getMusicInfo(), true));
            return;
        }
        C1387700m6f.LJII("MemoriesPlayControlComponent", "replayMusic - play | no music");
    }

    @Override // X.InterfaceC1386730m56
    public final void LLJJJJ(List awemes, boolean z) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> curAwemePos, int i, IThumbnailFling.FlingStatus status) {
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        Intrinsics.checkNotNullParameter(status, "status");
        int iIntValue = curAwemePos.getFirst().intValue();
        curAwemePos.getSecond().intValue();
        InterfaceC756950Tfu interfaceC756950TfuAe = u0().Ae();
        if (iIntValue >= 0 && iIntValue < interfaceC756950TfuAe.LJJIJLIJ().size()) {
            Aweme awemeSG0 = t0().sG0(iIntValue);
            if (status == IThumbnailFling.FlingStatus.END) {
                if (!(awemeSG0 instanceof PlaceholderAweme) && iIntValue == this.i) {
                    u0().rW(C1373030lj0.LIZIZ);
                }
                this.l = false;
                return;
            }
            if (u0().isPlaying() && !this.l) {
                u0().mj(C1373030lj0.LIZIZ);
                this.l = true;
            }
        }
    }

    @Override // X.InterfaceC1386740m57
    public final void m(int i, int i2, Pair curAwemePos) {
        String aid;
        MemoriesPlayerMob.SlideMethod slideMethod;
        Integer num;
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        System.currentTimeMillis();
        int iIntValue = ((Number) curAwemePos.getFirst()).intValue();
        int iIntValue2 = ((Number) curAwemePos.getSecond()).intValue();
        Aweme awemeSG0 = t0().sG0(iIntValue);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCurPosChanged1] outerPosition:");
        sb.append(iIntValue);
        sb.append(" innerPosition:");
        sb.append(iIntValue2);
        C1387700m6f.LIZIZ("MemoriesPlayControlComponent", StringBuilderCache.release(sb));
        if (this.i == iIntValue && (num = this.j) != null && num.intValue() == iIntValue2) {
            x0(awemeSG0);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onCurPosChanged2] outerPosition:");
        sb2.append(iIntValue);
        sb2.append(" innerPosition:");
        sb2.append(iIntValue2);
        C1387700m6f.LIZIZ("MemoriesPlayControlComponent", StringBuilderCache.release(sb2));
        Set<String> set = this.k.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        String aid2 = null;
        if (awemeSG0 != null) {
            aid = awemeSG0.getAid();
        } else {
            aid = null;
        }
        sb3.append(aid);
        sb3.append('-');
        sb3.append(iIntValue);
        sb3.append('-');
        sb3.append(iIntValue2);
        set.add(StringBuilderCache.release(sb3));
        if (i != 0) {
            if (i != 1) {
                slideMethod = null;
            } else {
                slideMethod = MemoriesPlayerMob.SlideMethod.METHOD_GRID_CLICK;
            }
        } else {
            slideMethod = MemoriesPlayerMob.SlideMethod.METHOD_MANUAL;
        }
        MemoriesPlayerMob.LJJIIZ((LaunchConfig) this.e.getValue(this, f11223m[3]), awemeSG0, slideMethod);
        this.i = iIntValue;
        this.j = Integer.valueOf(iIntValue2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[onCurPosChanged3] curMementoPos:");
        sb4.append(i2);
        C1387700m6f.LIZIZ("MemoriesPlayControlComponent", StringBuilderCache.release(sb4));
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(u0().Ae().LJJIJLIJ(), i2);
        if (interfaceC741680SwN != null && !Intrinsics.areEqual(interfaceC741680SwN, u0().r5())) {
            u0().j70(interfaceC741680SwN, true, true, false, true, false, null, InfiniWindowsPreviewApi.PackFrom.MEMORIES_PLAYER);
        }
        if (!(awemeSG0 instanceof LocalThemeVideoMemoryAweme) || !ToolThemeVideoSupportTemplate.LIZIZ()) {
            x0(awemeSG0);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[onCurPosChanged4] outerAweme:");
        if (awemeSG0 != null) {
            aid2 = awemeSG0.getAid();
        }
        sb5.append(aid2);
        C1387700m6f.LIZIZ("MemoriesPlayControlComponent", StringBuilderCache.release(sb5));
    }
}
