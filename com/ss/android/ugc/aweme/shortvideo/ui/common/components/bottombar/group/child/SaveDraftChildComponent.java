package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.child;

import X.AbstractC1386380m4X;
import X.AbstractC2274651Dts;
import X.C1241704mi;
import X.C1386360m4V;
import X.C1386390m4Y;
import X.C1386480m4h;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1386370m4W;
import X.InterfaceC1386440m4d;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class SaveDraftChildComponent extends UISlotComponent<InterfaceC1386440m4d, C1386480m4h, C1386360m4V, C1241704mi> implements InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC1386370m4W {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final PublishData b;
    public final C680160QfL c;
    public final Function0<C1386360m4V> d;
    public final Function0<C1241704mi> e;
    public final String f;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386360m4V> getDefaultStates() {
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
    public final Function0<C1241704mi> getSceneActions() {
        return this.e;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SaveDraftChildComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SaveDraftChildComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC1386370m4W
    public void onEvent(AbstractC1386380m4X event) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1386390m4Y) {
            Object obj = event.LIZ;
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                setState(new ALambdaS37S0010000_29(bool.booleanValue(), 6));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveDraftChildComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = ((PublishPageParams) C680170QfM.LIZ(diContainer, PublishPageParams.class).getValue(this, g[0])).a;
        this.c = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.d = new ALambdaS860S0100000_29(this, 721);
        this.e = new ALambdaS860S0100000_29(this, 722);
        this.f = "SaveDraftChildComponent";
    }
}
