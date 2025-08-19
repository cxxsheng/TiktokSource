package com.ss.android.ugc.aweme.tools.infini.prepublish;

import X.AbstractC756710TfW;
import X.C0GHI;
import X.C0S2O;
import X.C0SG4;
import X.C0SH7;
import X.C1385730m3U;
import X.C1760220vnV;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1881810yxc;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC748640TId;
import X.InterfaceC756950Tfu;
import Y.AConsumerS124S0100000_37;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editpageprepublish.InfiniEditPagePrePublishController;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.property.PublishInteractStickerNotRecodeInfini;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.StartEditPagePrePublishParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.mob.ab.InifiniPublishTimeOptEditPageFirstFrame;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class SingleVideoPrePublishComponent extends LogicComponent<InterfaceC748640TId> implements InterfaceC680210QfQ, InterfaceC748640TId, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final HashSet<String> i;
    public InterfaceC1881810yxc j;
    public boolean k;
    public final AtomicBoolean l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f13444m;
    public volatile boolean n;
    public volatile C1760220vnV o;
    public final String p;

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
        return this.p;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        this.k = false;
    }

    public final InterfaceC756950Tfu s0() {
        return (InterfaceC756950Tfu) this.c.getValue(this, q[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (this.k) {
            return;
        }
        cancelPrePublish("exit_edit_page");
        this.j = null;
        Disposable disposable = this.f13444m;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC748640TId
    public final void hj() {
        this.k = true;
        ToolsLogBusiness.EditPrePublish editPrePublish = ToolsLogBusiness.EditPrePublish.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SingleVideoPrePublishComponent:prepareGoPublish] isEditStatusChanged: ");
        sb.append(t0());
        StringBuilderCache.release(sb);
        C1G59.LJ(editPrePublish);
        InterfaceC1881810yxc interfaceC1881810yxc = this.j;
        if (interfaceC1881810yxc != null) {
            if (interfaceC1881810yxc.LIZJ() && t0()) {
                u0("cancel pre publish(edit_status_changed)");
                interfaceC1881810yxc.cancelPrePublish("edit_status_changed");
            } else {
                if (!interfaceC1881810yxc.LIZJ() || !interfaceC1881810yxc.LIZ()) {
                    return;
                }
                u0("cancel pre publish(not_real_start)");
                interfaceC1881810yxc.cancelPrePublish("not_real_start");
            }
        }
    }

    public final boolean t0() {
        if (this.i.size() != s0().LJJIJLIJ().size()) {
            return true;
        }
        Iterator<T> it = s0().LJJIJLIJ().iterator();
        while (it.hasNext()) {
            if (!this.i.contains(((InterfaceC741680SwN) it.next()).getData().getUuid())) {
                return true;
            }
        }
        for (InterfaceC741680SwN interfaceC741680SwN : s0().LJJIJLIJ()) {
            C0SG4 c0sg4 = (C0SG4) this.h.getValue(this, q[7]);
            if (c0sg4 != null && c0sg4.LIZIZ(interfaceC741680SwN.getData(), DataDiff$Stage.PRE_PUBLISH_START, new AbstractC756710TfW() { // from class: X.0TfY
                {
                    HashSet hashSetHashSetOf = SetsKt__SetsKt.hashSetOf(100, 3, 4, 5, 201, 6, 202, 7);
                    hashSetHashSetOf.add(10);
                    if (!PublishInteractStickerNotRecodeInfini.LIZ()) {
                        hashSetHashSetOf.add(203);
                    }
                }
            })) {
                return true;
            }
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleVideoPrePublishComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleVideoPrePublishComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleVideoPrePublishComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleVideoPrePublishComponent.class, "infiniNextApi", "getInfiniNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SingleVideoPrePublishComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SingleVideoPrePublishComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SingleVideoPrePublishComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SingleVideoPrePublishComponent.class, "infiniDataDiffService", "getInfiniDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl8);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        LiveData<Long> liveDataYh;
        MutableLiveData mutableLiveDataDg0;
        LiveData<Long> liveDataYh2;
        super.onCreate();
        try {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("run in ");
            sb.append(C2274291DtI.LJ(this).getClass().getSimpleName());
            C1G59.LJIILJJIL(c1776250wDM, "PrePublishComponent", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.pre31.sin29", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1G59.LJ(ToolsLogBusiness.EditPrePublish.INSTANCE);
        this.i.clear();
        C0S2O publishService = C2268221DjV.LIZ().getPublishService();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = q;
        boolean z = false;
        InfiniEditPagePrePublishController infiniEditPagePrePublishControllerLJIJJLI = publishService.LJIJJLI((CreationData) c680150QfK.getValue(this, kPropertyArr[0]));
        this.j = infiniEditPagePrePublishControllerLJIJJLI;
        if (infiniEditPagePrePublishControllerLJIJJLI != null) {
            Lazy lazy = InifiniPublishTimeOptEditPageFirstFrame.LIZ;
            if (((Number) lazy.getValue()).longValue() >= 0) {
                z = true;
            }
            if (z) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.d.getValue(this, kPropertyArr[2]);
                if (infiniWindowsPreviewApi != null && (liveDataYh2 = infiniWindowsPreviewApi.Yh()) != null) {
                    liveDataYh2.observe(this, new C1385730m3U(new ALambdaS921S0100000_37(this, 574)));
                }
                this.f13444m = Single.timer(((Number) lazy.getValue()).longValue(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 575), 48), new AConsumerS124S0100000_37((Function1) AFLambdaS383S0000000_25.get$arr$(580), 48));
            } else {
                InfiniWindowsPreviewApi infiniWindowsPreviewApi2 = (InfiniWindowsPreviewApi) this.d.getValue(this, kPropertyArr[2]);
                if (infiniWindowsPreviewApi2 != null && (liveDataYh = infiniWindowsPreviewApi2.Yh()) != null) {
                    liveDataYh.observe(this, new C1385730m3U(new ALambdaS921S0100000_37(this, 576)));
                }
            }
            C0SH7 c0sh7 = (C0SH7) this.g.getValue(this, kPropertyArr[5]);
            if (c0sh7 != null && (mutableLiveDataDg0 = c0sh7.dg0()) != null) {
                mutableLiveDataDg0.observe(this, new C1385730m3U(new ALambdaS921S0100000_37(this, 577)));
            }
            if (this.a.LIZLLL(InfiniMusicPanelComponentApi.class)) {
                whenReadyOrThrowInternal(this.a, InfiniMusicPanelComponentApi.class, new ALambdaS921S0100000_37(this, 573));
            }
            Iterator<T> it = s0().LJJIJLIJ().iterator();
            while (it.hasNext()) {
                this.i.add(((InterfaceC741680SwN) it.next()).getData().getUuid());
            }
        }
    }

    public final void u0(String str) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleVideoPrePublishComponent ");
        sb.append(str);
        C1G59.LJIILJJIL(c0ghi, "PrePublishTAG", StringBuilderCache.release(sb));
    }

    public final void cancelPrePublish(String str) {
        InterfaceC1881810yxc interfaceC1881810yxc;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel_pre_publish(");
        sb.append(str);
        sb.append(')');
        u0(StringBuilderCache.release(sb));
        InterfaceC1881810yxc interfaceC1881810yxc2 = this.j;
        if (interfaceC1881810yxc2 != null && interfaceC1881810yxc2.LIZJ() && (interfaceC1881810yxc = this.j) != null) {
            interfaceC1881810yxc.cancelPrePublish(str);
        }
    }

    public final void z0(long j) {
        if (this.k) {
            u0("start_pre_publish_error(already_publish)");
            return;
        }
        u0("start_pre_publish");
        C1G59.LJ(ToolsLogBusiness.EditPrePublish.INSTANCE);
        InterfaceC1881810yxc interfaceC1881810yxc = this.j;
        if (interfaceC1881810yxc != null) {
            interfaceC1881810yxc.LIZIZ(new StartEditPagePrePublishParams(false, j, s0().getPlayDuration(), new SingleVideoPrePublishComponent$startPrePublish$1(this)), new ALambdaS921S0100000_37(this, 579));
        }
    }

    public SingleVideoPrePublishComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniNextApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SG4.class);
        this.i = new HashSet<>();
        this.l = new AtomicBoolean(false);
        this.p = "SingleVideoPrePublishComponent";
    }

    public final synchronized void x0(long j, String str) {
        cancelPrePublish(str);
        z0(j);
    }
}
