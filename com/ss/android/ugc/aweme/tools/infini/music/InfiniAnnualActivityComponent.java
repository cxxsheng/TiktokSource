package com.ss.android.ugc.aweme.tools.infini.music;

import X.C0SH7;
import X.C0SIA;
import X.C512890JxE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C761090Tma;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC730020SdZ;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.audio.VoiceVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.CreationModel;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAnnualActivityComponent extends LogicComponent<InterfaceC730020SdZ> implements InterfaceC680210QfQ, InterfaceC730020SdZ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680150QfK c;
    public final C680160QfL d;
    public InfiniMusicPanelComponentApi e;
    public float f;
    public final C680160QfL g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniAnnualActivityComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, h[1]);
    }

    public final InterfaceC725620SRp s0() {
        return (InterfaceC725620SRp) this.d.getValue(this, h[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAnnualActivityComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAnnualActivityComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAnnualActivityComponent.class, "_musicPanelOptApi", "get_musicPanelOptApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAnnualActivityComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAnnualActivityComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        BizData bizData;
        Integer memoryType;
        LiveData<Long> liveDataYh;
        BizDataSchemaCompat bizDataSchemaCompat;
        YuandanBizData yuanDanConfig;
        Integer memoryType2;
        CreationModel creationModel;
        BizData bizData2;
        Integer memoryType3;
        BizDataSchemaCompat bizDataSchemaCompat2;
        YuandanBizData yuanDanConfig2;
        BizDataSchemaCompat bizDataSchemaCompat3;
        YuandanBizData yuanDanConfig3;
        super.onCreate();
        C761090Tma c761090Tma = C761090Tma.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniAnnualActivityComponent] on Create, memoryType:");
        Creation creation = getCreationData().getCreation();
        BizData bizData3 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat3 = (BizDataSchemaCompat) bizData) != null && (yuanDanConfig3 = bizDataSchemaCompat3.getYuanDanConfig()) != null) {
            memoryType = yuanDanConfig3.getMemoryType();
        } else {
            memoryType = null;
        }
        sb.append(memoryType);
        c761090Tma.LJIIJ(StringBuilderCache.release(sb));
        whenReady(this, InfiniMusicPanelComponentApi.class, AFLambdaS373S0000000_17.get$arr$(177));
        if (!getCreationData().fromDraft() && (creationModel = getCreationData().getEditReportModel().getCreationModel()) != null) {
            Creation creation2 = getCreationData().getCreation();
            if (creation2 != null) {
                bizData2 = creation2.getBizData();
            } else {
                bizData2 = null;
            }
            if ((bizData2 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat2 = (BizDataSchemaCompat) bizData2) != null && (yuanDanConfig2 = bizDataSchemaCompat2.getYuanDanConfig()) != null) {
                memoryType3 = yuanDanConfig2.getMemoryType();
            } else {
                memoryType3 = null;
            }
            creationModel.setMemoryType(memoryType3);
        }
        Creation creation3 = getCreationData().getCreation();
        if (creation3 != null) {
            bizData3 = creation3.getBizData();
        }
        if ((bizData3 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData3) != null && (yuanDanConfig = bizDataSchemaCompat.getYuanDanConfig()) != null && (memoryType2 = yuanDanConfig.getMemoryType()) != null && memoryType2.intValue() == 2) {
            float voiceVolume = (float) getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume();
            this.f = voiceVolume;
            if (voiceVolume == 0.0f) {
                this.f = 0.5f;
            }
            C0SH7 c0sh7 = (C0SH7) this.b.getValue(this, h[0]);
            if (c0sh7 != null) {
                c0sh7.dg0().observe(this, new C512890JxE(new ALambdaS901S0100000_17(this, 508)));
                c0sh7.nZ0().observe(this, new C512890JxE(new ALambdaS901S0100000_17(this, 509)));
                c0sh7.Zu0().observe(this, new C512890JxE(new ALambdaS901S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
            }
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.g.getValue(this, h[4]);
        if (infiniWindowsPreviewApi != null && (liveDataYh = infiniWindowsPreviewApi.Yh()) != null) {
            liveDataYh.observe(this, new C512890JxE(AFLambdaS365S0000000_12.get$arr$(881)));
        }
    }

    public InfiniAnnualActivityComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.f = (float) getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume();
        this.g = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    public final void t0(boolean z) {
        if (z) {
            if (EnableEditKitAudio.LIZ()) {
                InterfaceC725620SRp interfaceC725620SRpS0 = s0();
                if (interfaceC725620SRpS0 != null) {
                    interfaceC725620SRpS0.Ox0(false, false);
                }
                InterfaceC725620SRp interfaceC725620SRpS02 = s0();
                if (interfaceC725620SRpS02 != null) {
                    interfaceC725620SRpS02.dr(new C0SIA(VoiceVolumeChangeType.LIZ, this.f));
                    return;
                }
                return;
            }
            if (this.e == null) {
                this.e = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
            }
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = this.e;
            if (infiniMusicPanelComponentApi != null) {
                infiniMusicPanelComponentApi.Mn(false, false);
            }
            C0SH7 c0sh7 = (C0SH7) this.b.getValue(this, h[0]);
            if (c0sh7 == null) {
                return;
            }
            VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(this.f);
            Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
            c0sh7.eV0(vEVolumeChangeOpOfVoice);
            return;
        }
        if (getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume() > 0.0d) {
            this.f = (float) getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolume();
        }
        if (EnableEditKitAudio.LIZ()) {
            InterfaceC725620SRp interfaceC725620SRpS03 = s0();
            if (interfaceC725620SRpS03 != null) {
                interfaceC725620SRpS03.dr(new C0SIA(VoiceVolumeChangeType.LIZ, 0.0f));
            }
            InterfaceC725620SRp interfaceC725620SRpS04 = s0();
            if (interfaceC725620SRpS04 == null) {
                return;
            }
            interfaceC725620SRpS04.Ox0(true, false);
            return;
        }
        C0SH7 c0sh72 = (C0SH7) this.b.getValue(this, h[0]);
        if (c0sh72 != null) {
            VEVolumeChangeOp vEVolumeChangeOpOfVoice2 = VEVolumeChangeOp.ofVoice(0.0f);
            Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice2, "ofVoice(...)");
            c0sh72.eV0(vEVolumeChangeOpOfVoice2);
        }
        if (this.e == null) {
            this.e = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
        }
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi2 = this.e;
        if (infiniMusicPanelComponentApi2 == null) {
            return;
        }
        infiniMusicPanelComponentApi2.Mn(true, false);
    }
}
