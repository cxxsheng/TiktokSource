package com.ss.android.ugc.aweme.tools.infini.music;

import X.C0SH7;
import X.C432510Gqs;
import X.C512900JxF;
import X.C547301y0;
import X.C620802Nn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C722560SFv;
import X.C730780Sen;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC720350S7i;
import X.InterfaceC722570SFw;
import X.InterfaceC722580SFx;
import X.InterfaceC730810Seq;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.musicStream.MusicStreamOnEditCachedTimeBuffer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniEditMusicStreamLogicComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniEditMusicStreamLogicComponent extends LogicComponent<InterfaceC722580SFx> implements InterfaceC722580SFx, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final Lazy b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public volatile boolean g;
    public long h;
    public final String i;
    public final C722560SFv j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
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

    public final InterfaceC722570SFw t0() {
        return (InterfaceC722570SFw) this.e.getValue(this, k[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C730780Sen.LJ();
        ((InterfaceC720350S7i) this.b.getValue()).LIZLLL();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InfiniWindowsPreviewApi) this.f.getValue(this, k[3])).Yh().observe(this, new C512900JxF(new ALambdaS901S0100000_17(this, 517)));
    }

    public final void s0() {
        if (this.g) {
            ToolsLogUtil.d(C432510Gqs.LIZIZ, "EditMusicStream", "dismiss loading");
            this.g = false;
            C620802Nn.LIZ(new ALambdaS848S0100000_17(this, 609));
            C547301y0.LIZ(Long.valueOf(System.currentTimeMillis() - this.h), false);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEditMusicStreamLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEditMusicStreamLogicComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEditMusicStreamLogicComponent.class, "entranceComponent", "getEntranceComponent()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/InfiniMusicEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEditMusicStreamLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0SFv] */
    public InfiniEditMusicStreamLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(297));
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC722570SFw.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = "InfiniEditMusicStreamLogicComponent";
        this.j = new InterfaceC730810Seq() { // from class: X.0SFv
            @Override // X.InterfaceC730810Seq
            public final void onConnected(String str) {
            }

            @Override // X.InterfaceC730810Seq
            public final void onOpenResult(String str, boolean z) {
            }

            @Override // X.InterfaceC730810Seq
            public final void onFinished(String str) {
                this.LIZ.s0();
            }

            @Override // X.InterfaceC730810Seq
            public final void onProgress(String str, float f) {
                InfiniEditMusicStreamLogicComponent infiniEditMusicStreamLogicComponent = this.LIZ;
                C680150QfK c680150QfK = infiniEditMusicStreamLogicComponent.c;
                KProperty<?>[] kPropertyArr = InfiniEditMusicStreamLogicComponent.k;
                long musicStartTime = ((CreationData) c680150QfK.getValue(infiniEditMusicStreamLogicComponent, kPropertyArr[0])).getEditorData().getAudioData().getMusicStartTime();
                InfiniEditMusicStreamLogicComponent infiniEditMusicStreamLogicComponent2 = this.LIZ;
                long jLLJILLL = musicStartTime + ((C0SH7) infiniEditMusicStreamLogicComponent2.d.getValue(infiniEditMusicStreamLogicComponent2, kPropertyArr[1])).LLJILLL();
                int iLIZJ = ((InterfaceC720350S7i) this.LIZ.b.getValue()).LIZJ((int) jLLJILLL, str);
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cached time=");
                sb.append(iLIZJ);
                sb.append(", targetTime=");
                sb.append(jLLJILLL);
                ToolsLogUtil.d(c432510Gqs, "EditMusicStream", StringBuilderCache.release(sb));
                if (iLIZJ <= 0) {
                    InfiniEditMusicStreamLogicComponent infiniEditMusicStreamLogicComponent3 = this.LIZ;
                    if (!infiniEditMusicStreamLogicComponent3.g) {
                        ToolsLogUtil.d(c432510Gqs, "EditMusicStream", "show loading");
                        infiniEditMusicStreamLogicComponent3.g = true;
                        C620802Nn.LIZ(new ALambdaS848S0100000_17(infiniEditMusicStreamLogicComponent3, 610));
                        infiniEditMusicStreamLogicComponent3.h = System.currentTimeMillis();
                        C547301y0.LIZ(0L, true);
                        return;
                    }
                    return;
                }
                if (iLIZJ <= ((Number) MusicStreamOnEditCachedTimeBuffer.LIZ.getValue()).intValue()) {
                    return;
                }
                this.LIZ.s0();
            }

            @Override // X.InterfaceC730810Seq
            public final void onError(String str, int i, int i2, String str2) {
                this.LIZ.s0();
            }
        };
    }
}
