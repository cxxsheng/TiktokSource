package com.ss.android.ugc.aweme.social.camera.text.component;

import X.AbstractC2274651Dts;
import X.C0QRY;
import X.C0T0D;
import X.C0T0J;
import X.C0T0L;
import X.C1G59;
import X.C348901Gy;
import X.C512320JwJ;
import X.C680160QfL;
import X.C680170QfM;
import X.C756860Tfl;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniSocialStickerInputIndicatorUIComponent extends UISlotComponent<C0T0J, InfiniSocialStickerInputIndicatorScene, C0T0L, C348901Gy> implements C0T0J, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final Lazy d;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialStickerInputIndicatorUIComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0T0L> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 241);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C348901Gy> getSceneActions() {
        return (InfiniSocialStickerInputIndicatorUIComponent$sceneActions$1) new Function0<C348901Gy>() { // from class: com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialStickerInputIndicatorUIComponent$sceneActions$1
            /* JADX WARN: Type inference failed for: r0v0, types: [X.01Gy] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C348901Gy invoke() {
                return new Object() { // from class: X.01Gy
                    public final int LIZ = -1;

                    public final Object[] LIZ() {
                        return new Object[]{Integer.valueOf(this.LIZ)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C348901Gy) {
                            return CheckNpe.checkEqual(((C348901Gy) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("SocialStickerInputIndicatorAction:%s", LIZ());
                    }
                };
            }
        };
    }

    public final InterfaceC730710Seg s0() {
        return (InterfaceC730710Seg) this.b.getValue(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSocialStickerInputIndicatorUIComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSocialStickerInputIndicatorUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        super.onDestroy();
        InterfaceC730710Seg interfaceC730710SegS0 = s0();
        if (interfaceC730710SegS0 != null && (liveDataCe = interfaceC730710SegS0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJIIJJI((C0T0D) this.d.getValue());
        }
    }

    public final boolean t0() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJLLI;
        InterfaceC730710Seg interfaceC730710SegS0 = s0();
        if (interfaceC730710SegS0 == null || (interfaceC737140Sp3Hf0 = interfaceC730710SegS0.hf0()) == null || (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) == null || (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) == null || (listLJLLI = interfaceC733950SjuXw0.LJLLI()) == null || !(!listLJLLI.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.C0T0J
    public final void LJLLJ() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC727360SYh textStickerEditApi;
        MutableLiveData mutableLiveDataZv;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC730710Seg interfaceC730710SegS0 = s0();
        if (interfaceC730710SegS0 != null && (liveDataCe = interfaceC730710SegS0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJI((C0T0D) this.d.getValue());
        }
        C0QRY.LIZIZ.LIZ(this.a, this, new ALambdaS848S0100000_17(this, 242));
        InterfaceC730710Seg interfaceC730710SegS02 = s0();
        if (interfaceC730710SegS02 != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegS02.hf0()) != null && (textStickerEditApi = interfaceC737140Sp3Hf0.getTextStickerEditApi()) != null && (mutableLiveDataZv = textStickerEditApi.zv()) != null) {
            mutableLiveDataZv.observe(this, new C512320JwJ(new ALambdaS901S0100000_17(this, 219)));
        }
        u0();
    }

    public final void u0() {
        boolean z;
        InterfaceC730710Seg interfaceC730710SegS0;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC727360SYh textStickerEditApi;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
        InterfaceC727360SYh textStickerEditApi2;
        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSocialStickerInputIndicatorUIComponent, updateIndicator call hasAnySticker = ");
        sb.append(t0());
        sb.append(", stickerInputPanelShowing = ");
        InterfaceC730710Seg interfaceC730710SegS02 = s0();
        if (interfaceC730710SegS02 != null && (interfaceC737140Sp3Hf02 = interfaceC730710SegS02.hf0()) != null && (textStickerEditApi2 = interfaceC737140Sp3Hf02.getTextStickerEditApi()) != null && textStickerEditApi2.Uc()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
        if (t0() || ((interfaceC730710SegS0 = s0()) != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegS0.hf0()) != null && (textStickerEditApi = interfaceC737140Sp3Hf0.getTextStickerEditApi()) != null && textStickerEditApi.Uc())) {
            hide();
        } else {
            show();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSocialStickerInputIndicatorUIComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.c = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 243));
    }
}
