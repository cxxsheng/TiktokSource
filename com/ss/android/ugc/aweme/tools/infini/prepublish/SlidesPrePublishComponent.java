package com.ss.android.ugc.aweme.tools.infini.prepublish;

import X.AbstractC845703Ca;
import X.C03FT;
import X.C0S2O;
import X.C0SG4;
import X.C0SM6;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C756720TfX;
import X.InterfaceC1881810yxc;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC748640TId;
import X.InterfaceC756950Tfu;
import Y.AObjectS291S0100000_37;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editpageprepublish.InfiniEditPagePrePublishController;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptEditPagePrePublishDontCopySwitch;
import com.ss.android.ugc.aweme.publish.SlidesEditPagePrePublishDelayExperiments;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.StartEditPagePrePublishParams;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class SlidesPrePublishComponent extends LogicComponent<InterfaceC748640TId> implements InterfaceC680210QfQ, InterfaceC748640TId, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public boolean f;
    public final C680160QfL g;
    public final HashSet<String> h;
    public InterfaceC1881810yxc i;
    public boolean j;
    public final String k;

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
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        this.j = false;
    }

    public final InterfaceC756950Tfu s0() {
        return (InterfaceC756950Tfu) this.c.getValue(this, l[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC1881810yxc interfaceC1881810yxc;
        super.onDestroy();
        if (this.j) {
            return;
        }
        InterfaceC1881810yxc interfaceC1881810yxc2 = this.i;
        if (interfaceC1881810yxc2 != null && interfaceC1881810yxc2.LIZJ() && (interfaceC1881810yxc = this.i) != null) {
            interfaceC1881810yxc.cancelPrePublish("exit_edit_page");
        }
        this.i = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SlidesPrePublishComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SlidesPrePublishComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SlidesPrePublishComponent.class, "infiniNextApi", "getInfiniNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SlidesPrePublishComponent.class, "infiniMusicBeatLogicApi", "getInfiniMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SlidesPrePublishComponent.class, "infiniDataDiffService", "getInfiniDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC748640TId
    public final void hj() {
        this.j = true;
        ToolsLogBusiness.EditPrePublish editPrePublish = ToolsLogBusiness.EditPrePublish.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SlidesPrePublishComponent:prepareGoPublish] isEditStatusChanged: ");
        sb.append(t0());
        StringBuilderCache.release(sb);
        C1G59.LJ(editPrePublish);
        InterfaceC1881810yxc interfaceC1881810yxc = this.i;
        if (interfaceC1881810yxc != null) {
            if (interfaceC1881810yxc.LIZJ() && t0()) {
                interfaceC1881810yxc.cancelPrePublish("edit_status_changed");
            } else {
                if (!interfaceC1881810yxc.LIZJ() || !interfaceC1881810yxc.LIZ()) {
                    return;
                }
                interfaceC1881810yxc.cancelPrePublish("not_real_start");
            }
        }
    }

    public final boolean t0() {
        if (this.h.size() != s0().LJJIJLIJ().size()) {
            return true;
        }
        Iterator<T> it = s0().LJJIJLIJ().iterator();
        while (it.hasNext()) {
            if (!this.h.contains(((InterfaceC741680SwN) it.next()).getData().getUuid())) {
                return true;
            }
        }
        for (InterfaceC741680SwN interfaceC741680SwN : s0().LJJIJLIJ()) {
            C0SG4 c0sg4 = (C0SG4) this.g.getValue(this, l[4]);
            if (c0sg4 != null && c0sg4.LIZIZ(interfaceC741680SwN.getData(), DataDiff$Stage.PRE_PUBLISH_START, C756720TfX.LIZIZ)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yAu0;
        MutableLiveData mutableLiveDataUA0;
        super.onCreate();
        try {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("run in ");
            sb.append(C2274291DtI.LJ(this).getClass().getSimpleName());
            C1G59.LJIILJJIL(c1776250wDM, "SlidesPrePublishComponent", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.pre31.sli16", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.h.clear();
        C0S2O publishService = C2268221DjV.LIZ().getPublishService();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = l;
        InfiniEditPagePrePublishController infiniEditPagePrePublishControllerLJIJJLI = publishService.LJIJJLI((CreationData) c680150QfK.getValue(this, kPropertyArr[0]));
        this.i = infiniEditPagePrePublishControllerLJIJJLI;
        if (infiniEditPagePrePublishControllerLJIJJLI != null) {
            C0SM6 c0sm6 = (C0SM6) this.e.getValue(this, kPropertyArr[3]);
            if (c0sm6 != null && (mutableLiveDataUA0 = c0sm6.uA0()) != null) {
                mutableLiveDataUA0.observe(this, new C03FT(new ALambdaS921S0100000_37(this, 580)));
            }
            C0SM6 c0sm62 = (C0SM6) this.e.getValue(this, kPropertyArr[3]);
            if (c0sm62 != null && (c694510R5yAu0 = c0sm62.au0()) != null) {
                c694510R5yAu0.observe(this, new AObjectS291S0100000_37(this, 9));
            }
            Iterator<T> it = s0().LJJIJLIJ().iterator();
            while (it.hasNext()) {
                this.h.add(((InterfaceC741680SwN) it.next()).getData().getUuid());
            }
        }
    }

    public SlidesPrePublishComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniNextApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SG4.class);
        this.h = new HashSet<>();
        this.k = "SlidesPrePublishComponent";
    }

    public final void x0(long j) {
        if (this.j) {
            return;
        }
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "SlidesPrePublishComponent", "启动预发布");
        InterfaceC1881810yxc interfaceC1881810yxc = this.i;
        if (interfaceC1881810yxc != null) {
            interfaceC1881810yxc.LIZIZ(new StartEditPagePrePublishParams(!((Boolean) InfiniPublishExpOptExperiments$InfiniPublishExpOptEditPagePrePublishDontCopySwitch.LIZ.getValue()).booleanValue(), j, s0().getPlayDuration(), new SlidesPrePublishComponent$startPrePublish$1(this)), new ALambdaS921S0100000_37(this, 581));
        }
    }

    public final void u0(AbstractC845703Ca abstractC845703Ca) {
        InterfaceC1881810yxc interfaceC1881810yxc;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMusicBeatStateChanged-");
        sb.append(abstractC845703Ca);
        String strRelease = StringBuilderCache.release(sb);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        C1G59.LJIILJJIL(c1776250wDM, "SlidesPrePublishComponent", strRelease);
        if (this.f) {
            C1G59.LJIILJJIL(c1776250wDM, "SlidesPrePublishComponent", "【去重】卡点已启动预发布");
            return;
        }
        this.f = true;
        long jLongValue = ((Number) SlidesEditPagePrePublishDelayExperiments.LIZ.getValue()).longValue();
        synchronized (this) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancel_pre_publish(");
            sb2.append("first_start");
            sb2.append(')');
            C1G59.LJIILJJIL(c1776250wDM, "SlidesPrePublishComponent", StringBuilderCache.release(sb2));
            InterfaceC1881810yxc interfaceC1881810yxc2 = this.i;
            if (interfaceC1881810yxc2 != null && interfaceC1881810yxc2.LIZJ() && (interfaceC1881810yxc = this.i) != null) {
                interfaceC1881810yxc.cancelPrePublish("first_start");
            }
            x0(jLongValue);
        }
    }
}
