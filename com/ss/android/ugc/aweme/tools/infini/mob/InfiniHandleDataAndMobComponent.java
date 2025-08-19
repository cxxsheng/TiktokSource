package com.ss.android.ugc.aweme.tools.infini.mob;

import X.AbstractC748810TIu;
import X.C0GOD;
import X.C0SG4;
import X.C1G59;
import X.C2268221DjV;
import X.C422620Gav;
import X.C620802Nn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C748790TIs;
import X.C748800TIt;
import X.C748820TIv;
import X.C752090TVk;
import X.C767150TwM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC418310GLq;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC741680SwN;
import X.InterfaceC748750TIo;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import X.InterfaceC760660Tlt;
import Y.AObjectS288S0100000_18;
import android.view.KeyEvent;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS147S1200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes11.dex */
public final class InfiniHandleDataAndMobComponent extends LogicComponent<InterfaceC748750TIo> implements InterfaceC748750TIo, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final InfiniHandleDataAndMobComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public Job j;
    public final C694510R5y<Unit> k;
    public final MutableLiveData<AbstractC748810TIu> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Unit> f13413m;
    public final ConcurrentLinkedQueue<C752090TVk> n;
    public boolean o;
    public final String p;

    @Override // X.InterfaceC748750TIo
    public final MutableLiveData F51() {
        return this.l;
    }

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
        return this.p;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC748750TIo
    public final void ed0() {
        C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "copyOriginalToDraft do when manual");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        cN();
    }

    public final InterfaceC756950Tfu Ae() {
        return (InterfaceC756950Tfu) this.d.getValue(this, q[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, q[0]);
    }

    @Override // X.InterfaceC748750TIo
    public final void cN() {
        boolean z;
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("copyOriginalToDraft user cancel copy , job is null? = ");
        if (this.j == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        Job job = this.j;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void u0() {
        if (!this.o) {
            Ae().LIZ(false);
            for (InterfaceC741680SwN interfaceC741680SwN : Ae().LJJIJLIJ()) {
                C680150QfK c680150QfK = this.e;
                KProperty<?>[] kPropertyArr = q;
                ((C0SG4) c680150QfK.getValue(this, kPropertyArr[2])).LIZ(interfaceC741680SwN.getData(), DataDiff$Stage.INIT);
                if (C767150TwM.LIZIZ(getCreationData())) {
                    ((C0SG4) this.e.getValue(this, kPropertyArr[2])).LIZ(interfaceC741680SwN.getData(), DataDiff$Stage.COVER_COMPILE_OPT);
                }
            }
            this.o = true;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "dataDiffService", "getDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "globalGestureApi", "getGlobalGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniHandleDataAndMobComponent.class, "infiniSaveDraftApi", "getInfiniSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yMQ;
        super.onCreate();
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS902S0100000_18(this, 714));
        }
        getCreationData().getEditReportModel().recordLoginStatus(CreativeLoginDSLKt.LJFF());
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = q;
        ((InterfaceC760660Tlt) c680150QfK.getValue(this, kPropertyArr[3])).f21().observe(this, new AObjectS288S0100000_18(this, 125));
        if (this.a.LIZLLL(InterfaceC418310GLq.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC418310GLq.class, new ALambdaS902S0100000_18(this, 715));
        }
        if (this.a.LIZLLL(InterfaceC756060TeT.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC756060TeT.class, new ALambdaS902S0100000_18(this, 716));
        }
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS902S0100000_18(this, 717));
        }
        ((InterfaceC429780GmT) this.g.getValue(this, kPropertyArr[4])).zo0().LIZIZ(new InterfaceC429700GmL() { // from class: X.0TVj
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C693990R3y.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.u0();
                    return false;
                }
                return false;
            }
        });
        C0GOD c0god = (C0GOD) this.h.getValue(this, kPropertyArr[8]);
        if (c0god != null && (c694510R5yMQ = c0god.MQ()) != null) {
            c694510R5yMQ.observe(this, new AObjectS288S0100000_18(this, 129));
        }
    }

    public final void s0() {
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(getCreationData().getEditContextModel().getCreationId());
        int i = 0;
        for (Object obj : Ae().LJJIJLIJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) obj;
            int i3 = 0;
            for (Object obj2 : interfaceC741680SwN.getData().getOriginDataList()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) obj2;
                boolean zLJI = draftPathServiceLJ.LJI(new File(infiniClipOriginalData.getDraftDirFilePath()), DraftResourceType.ROOT);
                ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("copyOriginalToDraft try copy to draft path, needCopy ");
                sb.append(!zLJI);
                sb.append(", uuid ");
                sb.append(infiniClipOriginalData.getClipUUID());
                sb.append(" , fileUrl ");
                sb.append(infiniClipOriginalData.getDraftDirFilePath());
                sb.append(" , index ");
                sb.append(i3);
                C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
                if (!zLJI) {
                    this.n.add(new C752090TVk(interfaceC741680SwN, infiniClipOriginalData.getClipUUID(), infiniClipOriginalData));
                }
                i3 = i4;
            }
            i = i2;
        }
        if (this.n.isEmpty()) {
            C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "copyOriginalToDraft post result cause all copy");
            this.l.setValue(C748800TIt.LIZIZ);
        } else {
            System.currentTimeMillis();
            this.l.setValue(C748820TIv.LIZIZ);
            this.j = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InfiniHandleDataAndMobComponent$copyOriginalToDraft$2(this, draftPathServiceLJ, null), 2, null);
        }
    }

    public InfiniHandleDataAndMobComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.e = C680170QfM.LIZ(diContainer, C0SG4.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC760660Tlt.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        new ConcurrentHashMap();
        this.k = new C694510R5y<>();
        this.l = new MutableLiveData<>(C748790TIs.LIZIZ);
        this.f13413m = new C694510R5y<>();
        this.n = new ConcurrentLinkedQueue<>();
        this.p = "InfiniHandleDataAndMobComponent";
    }

    public final void t0(C752090TVk c752090TVk, String str) {
        try {
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("copyOriginalToDraft doReplace No.");
            sb.append(Ae().LJJIJLIJ().indexOf(c752090TVk.LIZ));
            sb.append(" file: ");
            sb.append(str);
            sb.append(", size ");
            sb.append(new File(str).getTotalSpace());
            C1G59.LJIJ(infiniFramework, StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.mob.inf152", "dorep", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C620802Nn.LIZ(new ALambdaS147S1200000_18(this, c752090TVk, str, 4));
        C422620Gav.LIZ(getCreationData(), null, true);
    }
}
