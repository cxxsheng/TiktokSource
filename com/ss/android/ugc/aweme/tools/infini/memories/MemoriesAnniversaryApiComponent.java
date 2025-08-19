package com.ss.android.ugc.aweme.tools.infini.memories;

import X.C0SIA;
import X.C1029080cmF;
import X.C1776250wDM;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC731990Sgk;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.audio.VoiceVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class MemoriesAnniversaryApiComponent extends LogicComponent<InterfaceC731990Sgk> implements InterfaceC731990Sgk, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final MemoriesAnniversaryApiComponent e;
    public boolean f;
    public float g;
    public final String h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesAnniversaryApiComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesAnniversaryApiComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesAnniversaryApiComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InfiniWindowsPreviewApi) this.b.getValue(this, i[0])).Yh().observe(this, new C1029080cmF(new ALambdaS901S0100000_17(this, 495)));
        if (this.a.LIZLLL(InfiniMusicPanelComponentApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPanelComponentApi.class, new ALambdaS901S0100000_17(this, 494));
        }
    }

    public MemoriesAnniversaryApiComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = this;
        this.g = 0.5f;
        this.h = "MemoriesAnniversaryApiComponent";
    }

    public static final void s0(MemoriesAnniversaryApiComponent memoriesAnniversaryApiComponent, InfiniMusicPanelComponentApi infiniMusicPanelComponentApi, AVMusic aVMusic) {
        if (memoriesAnniversaryApiComponent.f) {
            if (aVMusic != null) {
                C680150QfK c680150QfK = memoriesAnniversaryApiComponent.d;
                KProperty<?>[] kPropertyArr = i;
                memoriesAnniversaryApiComponent.g = (float) ((CreationData) c680150QfK.getValue(memoriesAnniversaryApiComponent, kPropertyArr[2])).getEditorData().getAudioData().getMusicModel().getVoiceVolume();
                if (EnableEditKitAudio.LIZ()) {
                    InterfaceC725620SRp interfaceC725620SRp = (InterfaceC725620SRp) memoriesAnniversaryApiComponent.c.getValue(memoriesAnniversaryApiComponent, kPropertyArr[1]);
                    if (interfaceC725620SRp != null) {
                        interfaceC725620SRp.dr(new C0SIA(VoiceVolumeChangeType.LIZ, 0.0f));
                    }
                } else {
                    infiniMusicPanelComponentApi.c01(0.0f, false, false);
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MemoriesAnniversary volume 0, originVoiceVolume: ");
                sb.append(memoriesAnniversaryApiComponent.g);
                ToolsLogUtil.i(c1776250wDM, StringBuilderCache.release(sb));
                return;
            }
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MemoriesAnniversary volume originVoiceVolume: ");
            sb2.append(memoriesAnniversaryApiComponent.g);
            ToolsLogUtil.i(c1776250wDM2, StringBuilderCache.release(sb2));
            if (EnableEditKitAudio.LIZ()) {
                InterfaceC725620SRp interfaceC725620SRp2 = (InterfaceC725620SRp) memoriesAnniversaryApiComponent.c.getValue(memoriesAnniversaryApiComponent, i[1]);
                if (interfaceC725620SRp2 == null) {
                    return;
                }
                interfaceC725620SRp2.dr(new C0SIA(VoiceVolumeChangeType.LIZ, 0.0f));
                return;
            }
            infiniMusicPanelComponentApi.c01(memoriesAnniversaryApiComponent.g, false, false);
        }
    }
}
