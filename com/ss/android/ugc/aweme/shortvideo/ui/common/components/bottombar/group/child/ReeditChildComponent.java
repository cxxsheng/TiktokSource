package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.child;

import X.AbstractC2274651Dts;
import X.C05T0;
import X.C05T1;
import X.C1237504m2;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1386430m4c;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ReeditChildComponent extends UISlotComponent<InterfaceC1386430m4c, C05T0, C05T1, C1237504m2> implements InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final PublishData b;
    public final C680160QfL c;
    public final Function0<C05T1> d;
    public final Function0<C1237504m2> e;
    public final String f;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C05T1> getDefaultStates() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1237504m2> getSceneActions() {
        return this.e;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReeditChildComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ReeditChildComponent.class, "reeditApi", "getReeditApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reedit/ReeditApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReeditChildComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = ((PublishPageParams) C680170QfM.LIZ(diContainer, PublishPageParams.class).getValue(this, g[0])).a;
        this.c = C680170QfM.LIZIZ(diContainer, ReeditApi.class);
        this.d = new ALambdaS849S0100000_18(this, 166);
        this.e = new ALambdaS849S0100000_18(this, 168);
        this.f = "ReeditChildComponent";
    }
}
