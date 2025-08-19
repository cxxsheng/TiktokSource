package com.ss.android.ugc.aweme.tools.infini.audioeffect;

import X.AbstractC2274651Dts;
import X.C0S03;
import X.C0S06;
import X.C0S07;
import X.C0SF1;
import X.C0SJA;
import X.C0SJB;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2315281FdD;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC715990Rw2;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEApiComponentProxy;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEVoiceEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.mob.InfiniVoiceConversionMobHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAudioEffectComponent extends UIGroupLogicComponent<InterfaceC715990Rw2> implements InterfaceC715990Rw2, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final C680150QfK j;
    public final C680150QfK k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC2274651Dts f13178m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13179t;
    public final String u;
    public final int v;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.v;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.u;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final C0S03 D0() {
        return (C0S03) this.o.getValue();
    }

    public final InfiniVEApiComponentProxy E0() {
        return (InfiniVEApiComponentProxy) this.p.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.j.getValue(this, w[0]);
    }

    @Override // X.InterfaceC715990Rw2
    public final void IN() {
        show();
        C0SJB c0sjb = (C0SJB) this.n.getValue();
        if (c0sjb != null) {
            c0sjb.yH0();
        }
    }

    @Override // X.InterfaceC715990Rw2
    public final void LLZLLLL() {
        if (this.f13178m == null) {
            F0();
        }
        C0S03 c0s03D0 = D0();
        if (c0s03D0 != null) {
            c0s03D0.LIZJ();
        }
        E0().LLZLLLL();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAudioEffectComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAudioEffectComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        InfiniAudioEffectData audioEffectData;
        super.onCreate();
        if (getCreationData().fromDraft() && (audioEffectData = ((InfiniWindowsPreviewApi) this.k.getValue(this, w[1])).r5().getData().getAudioEffectData()) != null && audioEffectData.m971isVoiceConversion()) {
            this.l = audioEffectData.getVoiceConversionAudioPath();
        }
    }

    public final void F0() {
        InfiniVEVoiceEffectComponent infiniVEVoiceEffectComponent = (InfiniVEVoiceEffectComponent) this.q.getValue();
        if (infiniVEVoiceEffectComponent != null) {
            E0().s0(infiniVEVoiceEffectComponent);
        }
        if (C0S06.LIZIZ(getCreationData())) {
            if (C0S07.LIZIZ(getCreationData())) {
                InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent = (InfiniStreamVCOriginalAudioLogicComponent) this.f13179t.getValue();
                if (infiniStreamVCOriginalAudioLogicComponent != null) {
                    E0().s0(infiniStreamVCOriginalAudioLogicComponent);
                    return;
                }
                return;
            }
            InfiniVCOriginalAudioLogicComponent infiniVCOriginalAudioLogicComponent = (InfiniVCOriginalAudioLogicComponent) this.s.getValue();
            if (infiniVCOriginalAudioLogicComponent != null) {
                E0().s0(infiniVCOriginalAudioLogicComponent);
            }
            final InfiniVoiceConversionMobHelper infiniVoiceConversionMobHelper = new InfiniVoiceConversionMobHelper();
            InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent = (InfiniVoiceConversionRequestLogicComponent) this.r.getValue();
            if (infiniVoiceConversionRequestLogicComponent == null) {
                return;
            }
            C0SF1 c0sf1 = new C0SF1() { // from class: X.0SF3
                @Override // X.C0SF1
                public final void LIZ(C722290SEu<?> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    infiniVoiceConversionMobHelper.LIZ(result.LIZ, result.LIZIZ);
                }
            };
            if (((ArrayList) infiniVoiceConversionRequestLogicComponent.d).contains(c0sf1)) {
                return;
            }
            ((ArrayList) infiniVoiceConversionRequestLogicComponent.d).add(c0sf1);
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        AudioParams audioParamsLLILII;
        String str;
        super.onDestroy();
        InfiniVEApiComponentProxy infiniVEApiComponentProxyE0 = E0();
        ((ArrayList) infiniVEApiComponentProxyE0.d).clear();
        ((ArrayList) infiniVEApiComponentProxyE0.e).clear();
        InfiniVEApiComponentProxy infiniVEApiComponentProxyE02 = E0();
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 402);
        if (!infiniVEApiComponentProxyE02.Yb(null)) {
            ArrayList arrayList = new ArrayList();
            File fileLIZLLL = C2268221DjV.LIZ().LJLL().LJ(((BaseShortVideoContext) infiniVEApiComponentProxyE02.c.getValue(infiniVEApiComponentProxyE02, InfiniVEApiComponentProxy.g[0])).getEditContextModel().getCreationId()).LIZLLL(DraftResourceType.VOICE_CONVERSION);
            if (fileLIZLLL.exists() && fileLIZLLL.isDirectory()) {
                File[] fileArrListFiles = fileLIZLLL.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        arrayList.add(absolutePath);
                    }
                } else {
                    return;
                }
            }
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                InfiniAudioEffectData audioEffectData = infiniVEApiComponentProxyE02.b.LIZIZ().getData().getAudioEffectData();
                if (audioEffectData != null && audioEffectData.m971isVoiceConversion() && (audioParamsLLILII = infiniVEApiComponentProxyE02.b.LIZIZ().getEditor().LJIIJJI().LLILII(AudioParams.Type.ORIGIN_VOICE_CONVERSION)) != null && (str = audioParamsLLILII.LIZJ) != null && str.length() > 0) {
                    arrayList2.add(str);
                }
                arrayList.removeAll(arrayList2);
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (((Boolean) aLambdaS901S0100000_17.invoke(str2)).booleanValue()) {
                            C0SJA c0sja = C0SJA.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Dont checkToCleanVCTempFile path:");
                            sb.append(str2);
                            ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
                        } else {
                            C0SJA c0sja2 = C0SJA.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkToCleanVCTempFile path:");
                            sb2.append(str2);
                            ToolsLogUtil.d(c0sja2, StringBuilderCache.release(sb2));
                            C2315281FdD.LJ(str2);
                        }
                    }
                    C0SJA c0sja3 = C0SJA.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("checkToCleanVCTempFile:");
                    sb3.append(arrayList.size());
                    ToolsLogUtil.d(c0sja3, StringBuilderCache.release(sb3));
                }
            }
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        this.f13178m = childComponentsContainer;
        C2274291DtI.LIZIZ(childComponentsContainer, true, new ALambdaS901S0100000_17(this, 401), 1);
        AlsDSLKt.LIZIZ(childComponentsContainer, new ALambdaS490S0200000_17(this, childComponentsContainer, 139));
        F0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAudioEffectComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = C680170QfM.LIZ(this.b, CreationData.class);
        this.k = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 446));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(diContainer, 445));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(diContainer, this, 53));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS291S0300000_17(diContainer, parentScene, this, 16));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(diContainer, this, 56));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(diContainer, this, 55));
        this.f13179t = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(diContainer, this, 54));
        this.u = "InfiniAudioEffectComponent";
        this.v = R.layout.__res_0x7f0d2e06;
    }
}
