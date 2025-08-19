package com.ss.android.ugc.aweme.tools.infini.prepublish;

import X.C0SG4;
import X.C0T8N;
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
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editpageprepublish.InfiniEditPagePrePublishController;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.publish.ImagesEditPagePrePublishDelayExperiments;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptEditPagePrePublishDontCopySwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.StartEditPagePrePublishParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ImageGroupPrePublishComponent extends LogicComponent<InterfaceC748640TId> implements InterfaceC680210QfQ, InterfaceC748640TId, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final HashSet<String> f;
    public InterfaceC1881810yxc g;
    public boolean h;
    public final C680160QfL i;
    public final String j;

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
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        this.h = false;
    }

    public final InterfaceC756950Tfu s0() {
        return (InterfaceC756950Tfu) this.c.getValue(this, k[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC1881810yxc interfaceC1881810yxc;
        super.onDestroy();
        if (this.h) {
            return;
        }
        InterfaceC1881810yxc interfaceC1881810yxc2 = this.g;
        if (interfaceC1881810yxc2 != null && interfaceC1881810yxc2.LIZJ() && (interfaceC1881810yxc = this.g) != null) {
            interfaceC1881810yxc.cancelPrePublish("exit_edit_page");
        }
        this.g = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImageGroupPrePublishComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ImageGroupPrePublishComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ImageGroupPrePublishComponent.class, "infiniNextApi", "getInfiniNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ImageGroupPrePublishComponent.class, "infiniDataDiffService", "getInfiniDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ImageGroupPrePublishComponent.class, "infiniHDPhotoApi", "getInfiniHDPhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/photo/InfiniHDPhotoApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC748640TId
    public final void hj() {
        this.h = true;
        ToolsLogBusiness.EditPrePublish editPrePublish = ToolsLogBusiness.EditPrePublish.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageGroupPrePublishComponent:prepareGoPublish] isEditStatusChanged: ");
        sb.append(t0());
        StringBuilderCache.release(sb);
        C1G59.LJ(editPrePublish);
        InterfaceC1881810yxc interfaceC1881810yxc = this.g;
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
        if (this.f.size() != s0().LJJIJLIJ().size()) {
            return true;
        }
        Iterator<T> it = s0().LJJIJLIJ().iterator();
        while (it.hasNext()) {
            if (!this.f.contains(((InterfaceC741680SwN) it.next()).getData().getUuid())) {
                return true;
            }
        }
        for (InterfaceC741680SwN interfaceC741680SwN : s0().LJJIJLIJ()) {
            C0SG4 c0sg4 = (C0SG4) this.e.getValue(this, k[3]);
            if (c0sg4 != null && c0sg4.LIZIZ(interfaceC741680SwN.getData(), DataDiff$Stage.PRE_PUBLISH_START, C756720TfX.LIZIZ)) {
                return true;
            }
        }
        return false;
    }

    public final void u0() {
        if (this.h) {
            return;
        }
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "ImageGroupPrePublishComponent", "startPrePublish");
        InterfaceC1881810yxc interfaceC1881810yxc = this.g;
        if (interfaceC1881810yxc != null) {
            interfaceC1881810yxc.LIZIZ(new StartEditPagePrePublishParams(!((Boolean) InfiniPublishExpOptExperiments$InfiniPublishExpOptEditPagePrePublishDontCopySwitch.LIZ.getValue()).booleanValue(), ((Number) ImagesEditPagePrePublishDelayExperiments.LIZ.getValue()).longValue(), s0().getPlayDuration(), AFLambdaS365S0000000_12.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE)), new ALambdaS921S0100000_37(this, 572));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yIh1;
        super.onCreate();
        try {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("run in ");
            sb.append(C2274291DtI.LJ(this).getClass().getSimpleName());
            C1G59.LJIILJJIL(c1776250wDM, "ImageGroupPrePublishComponent", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.pre31.ima70", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.f.clear();
        InfiniEditPagePrePublishController infiniEditPagePrePublishControllerLJIJJLI = C2268221DjV.LIZ().getPublishService().LJIJJLI((CreationData) this.b.getValue(this, k[0]));
        this.g = infiniEditPagePrePublishControllerLJIJJLI;
        if (infiniEditPagePrePublishControllerLJIJJLI != null) {
            if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
                whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS921S0100000_37(this, 570));
            }
            for (InterfaceC741680SwN interfaceC741680SwN : s0().LJJIJLIJ()) {
                this.f.add(interfaceC741680SwN.getData().getUuid());
                C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pack uuid ");
                sb2.append(interfaceC741680SwN.getData().getUuid());
                C1G59.LJIILJJIL(c1776250wDM2, "ImageGroupPrePublishComponent", StringBuilderCache.release(sb2));
            }
        }
        C0T8N c0t8n = (C0T8N) this.i.getValue(this, k[4]);
        if (c0t8n != null && (c694510R5yIh1 = c0t8n.Ih1()) != null) {
            c694510R5yIh1.observe(this, new AObjectS291S0100000_37(this, 8));
        }
    }

    public ImageGroupPrePublishComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniNextApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SG4.class);
        this.f = new HashSet<>();
        this.i = C680170QfM.LIZIZ(diContainer, C0T8N.class);
        this.j = "ImageGroupPrePublishComponent";
    }
}
