package com.ss.android.ugc.aweme.shortvideo.ui.common.components.xbiz;

import X.C0T62;
import X.C0T63;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC746870TBi;
import Y.AObjectS288S0100000_18;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class CreationXBizPublishComponent extends LogicComponent<C0T63> implements C0T63, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;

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
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishData s0() {
        return ((PublishPageParams) this.c.getValue(this, f[0])).a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CreationXBizPublishComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CreationXBizPublishComponent.class, "actionBarApi", "getActionBarApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/actionbar/ActionBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CreationXBizPublishComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() throws UnsupportedBranchException {
        super.onResume();
        PublishData publishDataS0 = s0();
        if (!(publishDataS0 instanceof EditModelPublishData)) {
            if (publishDataS0 instanceof CreationDataPublishData) {
                final CreationData creationData = ((CreationDataPublishData) publishDataS0).getCreationData();
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl.LIZ.LIZIZ(new XBizEvent.CoreEvent(creationData) { // from class: X.1AOS
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(creationData, "creation");
                        String creationId = creationData.getEditContextModel().getCreationId();
                        super(creationId == null ? "none" : creationId, creationData, XBizEvent.CoreEvent.FromPage.PUBLISH_PAGE);
                    }
                });
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataS0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() throws UnsupportedBranchException {
        super.onStart();
        PublishData publishDataS0 = s0();
        if (!(publishDataS0 instanceof EditModelPublishData)) {
            if (publishDataS0 instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishDataS0).getCreationData();
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS543S0200000_18(creationData, this, 20));
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataS0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() throws UnsupportedBranchException {
        super.onStop();
        PublishData publishDataS0 = s0();
        if (!(publishDataS0 instanceof EditModelPublishData)) {
            if (publishDataS0 instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishDataS0).getCreationData();
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS849S0100000_18(creationData, 242));
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataS0).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yT9;
        C694510R5y c694510R5yQY0;
        super.onCreate();
        ThreadExtensionKt.postOnUiThread(new ALambdaS849S0100000_18(this, 238));
        C680160QfL c680160QfL = this.d;
        KProperty<?>[] kPropertyArr = f;
        C0T62 c0t62 = (C0T62) c680160QfL.getValue(this, kPropertyArr[1]);
        if (c0t62 != null && (c694510R5yQY0 = c0t62.qY0()) != null) {
            c694510R5yQY0.observe(this, new AObjectS288S0100000_18(this, 18));
        }
        DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) this.e.getValue(this, kPropertyArr[2]);
        if (draftAndPublishApi != null && (c694510R5yT9 = draftAndPublishApi.T9()) != null) {
            c694510R5yT9.observe(this, new AObjectS288S0100000_18(this, 19));
        }
        whenReady(this, InterfaceC746870TBi.class, new ALambdaS902S0100000_18(this, 331));
    }

    public CreationXBizPublishComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "CreationXBizPublishComponent";
        this.c = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0T62.class);
        this.e = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
    }
}
