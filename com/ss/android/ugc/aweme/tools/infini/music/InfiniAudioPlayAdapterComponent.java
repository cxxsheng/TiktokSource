package com.ss.android.ugc.aweme.tools.infini.music;

import X.C0SH7;
import X.C0SIA;
import X.C0SIS;
import X.C1029090cmG;
import X.C680150QfK;
import X.C680170QfM;
import X.C723090SHw;
import X.C725650SRs;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.tools.infini.core.audio.MusicVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicTypeNormal;
import com.ss.android.ugc.aweme.tools.infini.core.audio.VoiceVolumeChangeType;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAudioPlayAdapterComponent extends LogicComponent<C0SH7> implements C0SH7, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final InfiniAudioPlayAdapterComponent b;
    public final C680150QfK c;
    public final MutableLiveData<C723090SHw> d;
    public final MutableLiveData<InfiniMusicPlayInfo> e;
    public final MutableLiveData<Float> f;
    public final MutableLiveData<Float> g;
    public final MutableLiveData<Pair<Float, Integer>> h;
    public final String i;

    @Override // X.C0SH7
    public final MutableLiveData LLIILZL() {
        return this.h;
    }

    @Override // X.C0SH7
    public final MutableLiveData Xg() {
        return this.e;
    }

    @Override // X.C0SH7
    public final MutableLiveData Zu0() {
        return this.g;
    }

    @Override // X.C0SH7
    public final MutableLiveData dg0() {
        return this.d;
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
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0SH7
    public final MutableLiveData nZ0() {
        return this.f;
    }

    @Override // X.C0SH7
    public final void X3() {
        s0().X3();
    }

    @Override // X.C0SH7
    public final void pauseMusic() {
        s0().pauseMusic();
    }

    @Override // X.C0SH7
    public final void resumeMusic() {
        s0().resumeMusic();
    }

    @Override // X.C0SH7
    public final long LLJILLL() {
        return s0().LLJILLL();
    }

    @Override // X.C0SH7
    public final boolean b00() {
        return Intrinsics.areEqual(s0().getStrategyType(), C0SIS.LIZ);
    }

    @Override // X.C0SH7
    public final long getPlayDuration() {
        return s0().getPlayDuration();
    }

    @Override // X.C0SH7
    public final boolean isPlaying() {
        return s0().isPlaying();
    }

    public final InterfaceC725620SRp s0() {
        return (InterfaceC725620SRp) this.c.getValue(this, j[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAudioPlayAdapterComponent.class, "audioPlayer", "getAudioPlayer()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0SH7
    public final void seek(long j2) {
        s0().seek(j2);
    }

    @Override // X.C0SH7
    public final void LJJLIIIJJI(InfiniMusicPlayInfo musicPlayInfo) {
        Intrinsics.checkNotNullParameter(musicPlayInfo, "musicPlayInfo");
        s0().LJJLIIIJJI(musicPlayInfo);
    }

    @Override // X.C0SH7
    public final void eV0(VEVolumeChangeOp volumeChangeOp) {
        C0SIA c0sia;
        Intrinsics.checkNotNullParameter(volumeChangeOp, "volumeChangeOp");
        if (volumeChangeOp.mType == 1) {
            c0sia = new C0SIA(MusicVolumeChangeType.LIZ, volumeChangeOp.mVolume);
        } else {
            c0sia = new C0SIA(VoiceVolumeChangeType.LIZ, volumeChangeOp.mVolume);
        }
        s0().dr(c0sia);
    }

    public InfiniAudioPlayAdapterComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC725620SRp.class);
        this.d = new MutableLiveData<>();
        s0().getMusicInfo().observe(this, new C1029090cmG(new ALambdaS901S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
        this.e = new MutableLiveData<>();
        s0().Xg().observe(this, new C1029090cmG(new ALambdaS901S0100000_17(this, 512)));
        this.f = new MutableLiveData<>();
        s0().getMusicVolume().observe(this, new C1029090cmG(new ALambdaS901S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
        this.g = new MutableLiveData<>();
        s0().vG().observe(this, new C1029090cmG(new ALambdaS901S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)));
        this.h = new MutableLiveData<>();
        s0().LLIILZL().observe(this, new C1029090cmG(new ALambdaS901S0100000_17(this, 515)));
        this.i = "InfiniAudioPlayAdapterComponent";
    }

    @Override // X.C0SH7
    public final boolean Rq0(C723090SHw c723090SHw, boolean z) {
        return s0().QB(new C725650SRs(PlayMusicTypeNormal.LIZ, c723090SHw, z));
    }
}
