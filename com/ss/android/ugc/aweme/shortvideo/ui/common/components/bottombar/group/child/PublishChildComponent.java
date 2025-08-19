package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.child;

import X.AbstractC1386380m4X;
import X.AbstractC2274651Dts;
import X.C1386320m4R;
import X.C1386330m4S;
import X.C1386400m4Z;
import X.C1386460m4f;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1386350m4U;
import X.InterfaceC1386370m4W;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC746870TBi;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class PublishChildComponent extends UISlotComponent<InterfaceC1386350m4U, C1386460m4f, C1386320m4R, C1386330m4S> implements InterfaceC1386350m4U, InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC1386370m4W {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final PublishData c;
    public InterfaceC746870TBi d;
    public final C680160QfL e;
    public final Function0<C1386320m4R> f;
    public final Function0<C1386330m4S> g;
    public final String h;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386320m4R> getDefaultStates() {
        return this.f;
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
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386330m4S> getSceneActions() {
        return this.g;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC746870TBi.class, new ALambdaS913S0100000_29(this, 543));
    }

    public final DraftAndPublishApi t0() {
        return (DraftAndPublishApi) this.e.getValue(this, i[1]);
    }

    public final PublishPageParams u0() {
        return (PublishPageParams) this.b.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishChildComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PublishChildComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016c  */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, X.0m4g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1386470m4g s0() {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.child.PublishChildComponent.s0():X.0m4g");
    }

    @Override // X.InterfaceC1386370m4W
    public void onEvent(AbstractC1386380m4X event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1386400m4Z) {
            setState(new ALambdaS913S0100000_29(this, 544));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishChildComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = u0().a;
        this.e = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.f = new ALambdaS860S0100000_29(this, 717);
        this.g = new ALambdaS860S0100000_29(this, OpenOptimizeTakePhotoMaxW.OPTION_W);
        this.h = "PublishChildComponent";
    }
}
