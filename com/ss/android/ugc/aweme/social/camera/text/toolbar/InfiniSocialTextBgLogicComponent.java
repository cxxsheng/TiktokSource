package com.ss.android.ugc.aweme.social.camera.text.toolbar;

import X.C0T61;
import X.C0U2I;
import X.C1G59;
import X.C2252381Cz3;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C756860Tfl;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import Y.AObjectS286S0100000_16;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$2;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.camera.text.SocialTextBackgroundWrapper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InfiniSocialTextBgLogicComponent extends LogicComponent<C0U2I> implements InterfaceC680210QfQ, C0U2I, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C694510R5y<Integer> d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialTextBgLogicComponent";
    }

    @Override // X.C0U2I
    public final C694510R5y Or() {
        return this.d;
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
        return (CreationData) this.b.getValue(this, e[0]);
    }

    public final int s0() {
        Integer numLIZLLL = this.d.LIZLLL();
        if (numLIZLLL != null) {
            return numLIZLLL.intValue();
        }
        return C2252381Cz3.LIZIZ.LIZJ().LJFF();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSocialTextBgLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSocialTextBgLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.d.observe(this, new AObjectS286S0100000_16(this, 330));
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InfiniWindowsPreviewApi.class, new ALambdaS900S0100000_16(this, 779));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0U2I
    public final void j10() {
        Object obj;
        TrackExtKt$asTrackingContext$2 trackExtKt$asTrackingContext$2LIZJ;
        List list = (List) SocialTextBackgroundWrapper.LIZJ.getValue();
        int iS0 = s0();
        C694510R5y<Integer> c694510R5y = this.d;
        int i = 0;
        if (!list.contains(Integer.valueOf(iS0))) {
            obj = list.get(0);
        } else {
            int iIndexOf = list.indexOf(Integer.valueOf(iS0));
            if (iIndexOf != list.size() - 1) {
                i = iIndexOf + 1;
            }
            obj = list.get(i);
        }
        c694510R5y.LJI(obj);
        C1G59.LJIILIIL(C756860Tfl.LIZIZ, "InfiniSocialTextBgLogicComponent, changeNextCanvasBgColor call previousColor = " + iS0 + ", afterColor = " + s0());
        C2252381Cz3.LIZIZ.LIZJ().LIZJ(s0());
        CreationData creationData = getCreationData();
        if (creationData != null) {
            trackExtKt$asTrackingContext$2LIZJ = C0T61.LIZJ(creationData);
        } else {
            trackExtKt$asTrackingContext$2LIZJ = null;
        }
        CreativeMonitorExperiment.LJFF("change_background_color", trackExtKt$asTrackingContext$2LIZJ, new ALambdaS900S0100000_16(this, 778));
    }

    public InfiniSocialTextBgLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = new C694510R5y<>();
    }
}
