package com.ss.android.ugc.aweme.tools.infini.imagetemplate.business;

import X.C08VT;
import X.C0S5E;
import X.C0U7G;
import X.C0U89;
import X.C2274291DtI;
import X.C512860JxB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC769300Tzp;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.utils.InfiniProductPackCoverTask;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ImageTemplateFirstFrameComponent extends LogicComponent<C0U89> implements InterfaceC680210QfQ, C0U89, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final ImageTemplateFirstFrameComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final String i;
    public final C694510R5y<InterfaceC741680SwN> j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13394m;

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
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0U89
    public final C694510R5y qh0() {
        return this.j;
    }

    public final EditEffectPanelPerfMonitor s0() {
        return (EditEffectPanelPerfMonitor) this.f.getValue(this, n[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InfiniWindowsPreviewApi) this.c.getValue(this, n[0])).Yh().observe(this, new C512860JxB(new ALambdaS902S0100000_18(this, 680)));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C694510R5y c694510R5yPN0;
        super.onDestroy();
        try {
            C0U7G c0u7g = (C0U7G) this.g.getValue(this, n[4]);
            if (c0u7g != null && (c694510R5yPN0 = c0u7g.pN0()) != null) {
                c694510R5yPN0.LIZ((C08VT) this.f13394m.getValue());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ima1.bu.ImageTemplateFirstFrameComponent", "odes", "java/lang/Exception", ProfileManager.VERSION);
            C0S5E.LIZJ.LJ("template is not init");
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImageTemplateFirstFrameComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ImageTemplateFirstFrameComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ImageTemplateFirstFrameComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ImageTemplateFirstFrameComponent.class, "editEffectPanelPerfMonitor", "getEditEffectPanelPerfMonitor()Lcom/ss/android/ugc/gamora/editor/effectsticker/mob/EditEffectPanelPerfMonitor;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ImageTemplateFirstFrameComponent.class, "cKTemplateApplyApi", "getCKTemplateApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/applytemplate/component/ICKTemplateApplyApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ImageTemplateFirstFrameComponent.class, "infiniThumpApi", "getInfiniThumpApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniNoteThumbnailApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void t0(InterfaceC741680SwN interfaceC741680SwN) {
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = n;
        if (((CreationData) c680150QfK.getValue(this, kPropertyArr[1])).isCoverEditPage()) {
            return;
        }
        new InfiniProductPackCoverTask(C2274291DtI.LJ(this), (InterfaceC756950Tfu) this.e.getValue(this, kPropertyArr[2]), interfaceC741680SwN, new ALambdaS543S0200000_18(this, interfaceC741680SwN, 70)).LIZ();
    }

    public ImageTemplateFirstFrameComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZ(diContainer, EditEffectPanelPerfMonitor.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0U7G.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC769300Tzp.class);
        String name = ImageTemplateFirstFrameComponent.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.i = name;
        this.j = new C694510R5y<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 706));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 705));
        this.f13394m = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 704));
    }
}
