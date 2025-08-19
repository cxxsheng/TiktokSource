package com.ss.android.ugc.aweme.memories.component.music;

import X.C0SIQ;
import X.C0SIR;
import X.C0SIS;
import X.C0SIT;
import X.C680150QfK;
import X.C680170QfM;
import X.C725640SRr;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC725630SRq;
import X.InterfaceC729410Sca;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PackMusicPlayStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.audio.ProjectMusicPlayerStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class MemoriesAudioConfigLogicComponent extends LogicComponent<InterfaceC729410Sca> implements InterfaceC729410Sca, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final MemoriesAudioConfigLogicComponent b;
    public final String c;
    public final C680150QfK d;
    public final C680150QfK e;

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

    /* renamed from: com.ss.android.ugc.aweme.memories.component.music.MemoriesAudioConfigLogicComponent$onCreate$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass3(Object obj) {
            super(0, obj, MemoriesAudioConfigLogicComponent.class, "autoSwitch2First", "autoSwitch2First()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            this.receiver.getClass();
            return Boolean.FALSE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.memories.component.music.MemoriesAudioConfigLogicComponent$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<C0SIQ> {
        public AnonymousClass1(Object obj) {
            super(0, obj, MemoriesAudioConfigLogicComponent.class, "generateMusicStrategyType", "generateMusicStrategyType()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/IMusicPlayStrategy$Type;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final C0SIQ invoke() {
            MemoriesAudioConfigLogicComponent memoriesAudioConfigLogicComponent = (MemoriesAudioConfigLogicComponent) this.receiver;
            if (((InfiniWindowsPreviewApi) memoriesAudioConfigLogicComponent.d.getValue(memoriesAudioConfigLogicComponent, MemoriesAudioConfigLogicComponent.f[0])).r5().getMode() != InfiniPackMode.SINGLE_IMAGE) {
                return C0SIS.LIZ;
            }
            return C0SIT.LIZ;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesAudioConfigLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesAudioConfigLogicComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesAudioConfigLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = f;
        ((InterfaceC725620SRp) c680150QfK.getValue(this, kPropertyArr[1])).LN();
        ((InterfaceC725620SRp) this.e.getValue(this, kPropertyArr[1])).zx(new C725640SRr(new AnonymousClass1(this), new AnonymousClass2(this), new AnonymousClass3(this)));
    }

    public MemoriesAudioConfigLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "MemoriesAudioConfigLogicComponent";
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC725620SRp.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
    }

    /* renamed from: com.ss.android.ugc.aweme.memories.component.music.MemoriesAudioConfigLogicComponent$onCreate$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C0SIQ, InterfaceC725630SRq> {
        public AnonymousClass2(Object obj) {
            super(1, obj, MemoriesAudioConfigLogicComponent.class, "generateMusicStrategy", "generateMusicStrategy(Lcom/ss/android/ugc/aweme/tools/infini/core/audio/IMusicPlayStrategy$Type;)Lcom/ss/android/ugc/aweme/tools/infini/core/audio/IMusicPlayStrategy;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final InterfaceC725630SRq invoke(C0SIQ p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            MemoriesAudioConfigLogicComponent memoriesAudioConfigLogicComponent = (MemoriesAudioConfigLogicComponent) this.receiver;
            memoriesAudioConfigLogicComponent.getClass();
            if (!Intrinsics.areEqual(p0, C0SIR.LIZ)) {
                if (Intrinsics.areEqual(p0, C0SIS.LIZ)) {
                    return new PackMusicPlayStrategy(memoriesAudioConfigLogicComponent.a, new MemoriesAudioConfigLogicComponent$generateMusicStrategy$1(memoriesAudioConfigLogicComponent), new MemoriesAudioConfigLogicComponent$generateMusicStrategy$2(memoriesAudioConfigLogicComponent));
                }
                if (Intrinsics.areEqual(p0, C0SIT.LIZ)) {
                    return new ProjectMusicPlayerStrategy(memoriesAudioConfigLogicComponent.a);
                }
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalArgumentException("往年今日没有模板播放器");
        }
    }
}
