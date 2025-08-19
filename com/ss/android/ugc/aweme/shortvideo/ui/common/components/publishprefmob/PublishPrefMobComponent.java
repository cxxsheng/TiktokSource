package com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob;

import X.C0SRB;
import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0TF3;
import X.C1882890yzM;
import X.C2311141FRt;
import X.C679850Qeq;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C756970Tfw;
import X.HandlerC276560Alv;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC428140Gjp;
import X.InterfaceC680210QfQ;
import X.InterfaceC748370THc;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS0S0110200_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS45S0100100_17;
import kotlin.jvm.internal.ALambdaS8S0100200_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class PublishPrefMobComponent extends LogicComponent<InterfaceC748370THc> implements InterfaceC748370THc, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public long e;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f12610m;
    public long n;
    public boolean o;
    public final C0TF3 p;
    public final String q;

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
        return this.q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishData t0() {
        return s0().a;
    }

    public final PublishPageParams s0() {
        return (PublishPageParams) this.b.getValue(this, r[0]);
    }

    @Override // X.InterfaceC748370THc
    public final void Dd1() {
        this.i = System.currentTimeMillis();
        C0TF3 c0tf3 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobHashTagLoadStartTime:");
        sb.append(this.i);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC748370THc
    public final void Vs() {
        this.g = System.currentTimeMillis();
        C0TF3 c0tf3 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobAnchorLoadStartTime:");
        sb.append(this.g);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC748370THc
    public final void mobPoiLoadStart() {
        this.f12610m = System.currentTimeMillis();
        C0TF3 c0tf3 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobPoiLoadStartTime:");
        sb.append(this.f12610m);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
    }

    public final void x0() throws UnsupportedBranchException {
        if (this.h > 0 && this.j > 0 && this.l > 0 && this.n > 0) {
            u0(false);
        }
    }

    @Override // X.InterfaceC748370THc
    public final void xv0() {
        this.k = System.currentTimeMillis();
        C0TF3 c0tf3 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobCoverLoadStartTime:");
        sb.append(this.k);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishPrefMobComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PublishPrefMobComponent.class, "componentLoadConditions", "getComponentLoadConditions()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/ComponentLoadConditions;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PublishPrefMobComponent.class, "debugBoardApi", "getDebugBoardApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/debugboard/DebugBoardApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC748370THc
    public final void VL() throws UnsupportedBranchException {
        this.l = System.currentTimeMillis();
        C0TF3 c0tf3 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobCoverLoadEndTime:");
        sb.append(this.l);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        x0();
    }

    @Override // X.InterfaceC748370THc
    public final void mobPoiLoadEnd() throws UnsupportedBranchException {
        this.n = System.currentTimeMillis();
        C0TF3 c0tf3 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobPoiLoadEndTime:");
        sb.append(this.n);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        x0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        String str;
        super.onPause();
        PublishData publishDataT0 = t0();
        C0T4E businessType = publishDataT0.getBusinessType();
        if (businessType instanceof C0T52) {
            publishDataT0.getBusinessType().getClass();
            str = "tool_image_group_publish";
        } else if (businessType instanceof C0T4G) {
            publishDataT0.getBusinessType().getClass();
            str = "tool_single_video_publish";
        } else if (businessType instanceof C0T53) {
            publishDataT0.getBusinessType().getClass();
            str = "tool_slides_publish";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        AVPerformanceMonitor.LJIL(str);
    }

    @Override // X.InterfaceC748370THc
    public final void sZ() throws UnsupportedBranchException {
        this.h = System.currentTimeMillis();
        C0TF3 c0tf3 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobAnchorLoadEndTime:");
        sb.append(this.h);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        x0();
    }

    @Override // X.InterfaceC748370THc
    public final void ut0() throws UnsupportedBranchException {
        this.j = System.currentTimeMillis();
        C0TF3 c0tf3 = this.p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobHashTagLoadEndTime:");
        sb.append(this.j);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        x0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() throws UnsupportedBranchException {
        String str;
        super.onResume();
        if (this.e == 0) {
            this.e = System.currentTimeMillis();
            C680150QfK c680150QfK = this.c;
            KProperty<?>[] kPropertyArr = r;
            ((C0SRB) c680150QfK.getValue(this, kPropertyArr[1])).LIZ();
            PublishData publishDataT0 = t0();
            if (!(publishDataT0 instanceof EditModelPublishData)) {
                if (publishDataT0 instanceof CreationDataPublishData) {
                    long goNextEndTime = ((CreationDataPublishData) publishDataT0).getCreationData().getEditorData().getTimeStamp().getGoNextEndTime();
                    PublishData publishDataT02 = t0();
                    if (!(publishDataT02 instanceof EditModelPublishData)) {
                        if (publishDataT02 instanceof CreationDataPublishData) {
                            CreationData creationData = ((CreationDataPublishData) publishDataT02).getCreationData();
                            long jAbs = Math.abs(creationData.getEditorData().getTimeStamp().getGoNextEndTime() - creationData.getEditorData().getTimeStamp().getGoNextStartTime());
                            PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", new ALambdaS45S0100100_17(goNextEndTime, this, 2));
                            if (!this.f && goNextEndTime > 0) {
                                this.f = true;
                                long j = this.e - goNextEndTime;
                                CreativeMonitorExperiment.LJII("tool_performance_publish_first_frame", new ALambdaS8S0100200_18(this, j, jAbs, 0));
                                C679850Qeq.LIZ(j, "click_next_in_edit");
                                C1882890yzM.LIZ(new C756970Tfw(ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE, t0().getMobData().getContentType(), t0().getMobData().getEditReportModel().getShootWay(), t0().getMobData().getContentSource(), j));
                                InterfaceC428140Gjp interfaceC428140Gjp = (InterfaceC428140Gjp) this.d.getValue(this, kPropertyArr[2]);
                                if (interfaceC428140Gjp != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("首帧：");
                                    sb.append(j);
                                    interfaceC428140Gjp.z30(true, new String[]{StringBuilderCache.release(sb)});
                                }
                            }
                            HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
                            QmiHandler.setName2(handlerC276560Alv, "PublishPrefMobComponent_onResume");
                            handlerC276560Alv.postDelayed(new Runnable() { // from class: X.0T6A
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws UnsupportedBranchException {
                                    this.a.u0(true);
                                }
                            }, 30000L);
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        ((EditModelPublishData) publishDataT02).getEditModel();
                        throw new UnsupportedBranchException();
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ((EditModelPublishData) publishDataT0).getEditModel();
                throw new UnsupportedBranchException();
            }
        }
        PublishData publishDataT03 = t0();
        C0T4E businessType = publishDataT03.getBusinessType();
        if (businessType instanceof C0T52) {
            publishDataT03.getBusinessType().getClass();
            str = "tool_image_group_publish";
        } else if (businessType instanceof C0T4G) {
            publishDataT03.getBusinessType().getClass();
            str = "tool_single_video_publish";
        } else if (businessType instanceof C0T53) {
            publishDataT03.getBusinessType().getClass();
            str = "tool_slides_publish";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C2311141FRt.LJIIIIZZ(t0(), str);
    }

    @Override // X.InterfaceC748370THc
    public final void sk(String nextPage) {
        Intrinsics.checkNotNullParameter(nextPage, "nextPage");
        CreativeMonitorExperiment.LJII("tool_performance_publish_next", new ALambdaS143S1100000_18(this, nextPage, 29));
    }

    public PublishPrefMobComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZ(diContainer, C0SRB.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC428140Gjp.class);
        this.p = new C0TF3("PublishPrefMobComponent");
        this.q = "PublishPrefMobComponent";
    }

    public final void u0(boolean z) throws UnsupportedBranchException {
        if (this.o) {
            return;
        }
        this.o = true;
        PublishData publishDataT0 = t0();
        if (!(publishDataT0 instanceof EditModelPublishData)) {
            if (publishDataT0 instanceof CreationDataPublishData) {
                CreativeMonitorExperiment.LJII("tool_performance_publish_stable_frame", new ALambdaS0S0110200_18(this, System.currentTimeMillis(), ((CreationDataPublishData) publishDataT0).getCreationData().getEditorData().getTimeStamp().getGoNextStartTime(), z, 0));
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataT0).getEditModel();
        throw new UnsupportedBranchException();
    }
}
