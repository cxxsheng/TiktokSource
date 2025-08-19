package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.C0SJQ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C723130SIa;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAudioConfigLogicApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAudioConfigLogicComponent extends LogicComponent<InfiniAudioConfigLogicApi> implements InfiniAudioConfigLogicApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final InfiniAudioConfigLogicComponent b;
    public final String c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final Lazy g;
    public final Set<InfiniAudioConfigLogicApi.DisableChangeVoiceReason> h;
    public final C723130SIa i;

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
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, j[2]);
    }

    public final void init() {
        super.onCreate();
        if (this.a.LIZLLL(AudioPlayComponent.class)) {
            whenReadyOrThrowInternal(this.a, AudioPlayComponent.class, new ALambdaS901S0100000_17(this, 532));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAudioConfigLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAudioConfigLogicComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAudioConfigLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0SIa] */
    public InfiniAudioConfigLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "InfiniAudioConfig";
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 624));
        this.h = new LinkedHashSet();
        this.i = new C0SJQ() { // from class: X.0SIa
            @Override // X.C0SJQ
            public final void name() {
            }

            @Override // X.C0SJQ
            public final C723140SIb LIZ() {
                Aweme aweme;
                if (CreationReviewerExtKt.LLLJ(this.LIZ.getCreationData())) {
                    return new C723140SIb(true, false);
                }
                if (CreationReviewerExtKt.j(this.LIZ.getCreationData())) {
                    if (!C427420Gif.LIZ() || this.LIZ.getCreationData().getPassThroughData().getReplaceMusicModel() == null || ((aweme = (Aweme) this.LIZ.g.getValue()) != null && aweme.isUseMusic)) {
                        return new C723140SIb(true, true);
                    }
                    return new C723140SIb(true, false);
                }
                if (CreationReviewerExtKt.LLIZLLLIL(this.LIZ.getCreationData())) {
                    return new C723140SIb(true, false);
                }
                if (!this.LIZ.h.isEmpty()) {
                    return new C723140SIb(true, false);
                }
                if (!CreationReviewerExtKt.LLIILII(this.LIZ.getCreationData()) && !CreationReviewerExtKt.LLD(this.LIZ.getCreationData()) && !CreationReviewerExtKt.LJIJJ(this.LIZ.getCreationData())) {
                    return new C723140SIb(false, false);
                }
                return new C723140SIb(true, true);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAudioConfigLogicApi
    public final void Vk1(boolean z, InfiniAudioConfigLogicApi.DisableChangeVoiceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z) {
            this.h.remove(reason);
        } else {
            this.h.add(reason);
        }
        InterfaceC725620SRp interfaceC725620SRp = (InterfaceC725620SRp) this.e.getValue(this, j[1]);
        if (interfaceC725620SRp != null) {
            interfaceC725620SRp.LN();
        }
    }
}
