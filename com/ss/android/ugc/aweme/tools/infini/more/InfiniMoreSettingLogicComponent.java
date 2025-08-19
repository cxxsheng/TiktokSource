package com.ss.android.ugc.aweme.tools.infini.more;

import X.C0TAY;
import X.C0TJI;
import X.C0TSE;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C759160TjT;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC425640Gfn;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC740260Su5;
import X.InterfaceC756270Teo;
import X.InterfaceC756950Tfu;
import X.InterfaceC761570TnM;
import X.InterfaceC762920TpX;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.settings.InfiniEditSettingsPanel;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.vivo.push.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniMoreSettingLogicComponent extends LogicComponent<InterfaceC425640Gfn> implements InterfaceC425640Gfn, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public InfiniEditSettingsPanel h;
    public final C680150QfK i;
    public final C680150QfK j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniMoreSettingLogicComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.i.getValue(this, k[6]);
    }

    public final InterfaceC761570TnM s0() {
        return (InterfaceC761570TnM) this.c.getValue(this, k[1]);
    }

    @Override // X.InterfaceC425640Gfn
    public final void FO0() {
        Boolean boolValueOf;
        C694510R5y<TaskStatus> c694510R5yEO;
        TaskStatus taskStatusLIZLLL;
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = k;
        InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) c680160QfL.getValue(this, kPropertyArr[5]);
        if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null && (taskStatusLIZLLL = c694510R5yEO.LIZLLL()) != null) {
            boolValueOf = Boolean.valueOf(taskStatusLIZLLL.isGenericPreprocessing());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), "模板应用中，此功能不可使用");
            return;
        }
        InterfaceC762920TpX interfaceC762920TpX = (InterfaceC762920TpX) this.f.getValue(this, kPropertyArr[4]);
        if (interfaceC762920TpX != null) {
            T value = interfaceC762920TpX.Xf().getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(interfaceC762920TpX.r4().getValue(), bool)) {
                interfaceC762920TpX.t80(1, null);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMoreSettingLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMoreSettingLogicComponent.class, "advancePanelApi", "getAdvancePanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advancepanel/AdvancePanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMoreSettingLogicComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniMoreSettingLogicComponent.class, "imShareApi", "getImShareApi()Lcom/ss/android/ugc/aweme/tools/infini/im/InfiniIMShareApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniMoreSettingLogicComponent.class, "quickSaveApi", "getQuickSaveApi()Lcom/ss/android/ugc/aweme/tools/infini/quicksave/InfiniQuickSaveApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniMoreSettingLogicComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniMoreSettingLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniMoreSettingLogicComponent.class, "infiniProjectData", "getInfiniProjectData()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl8);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // X.InterfaceC425640Gfn
    public final void ZH0() {
        if (!C2317371Fga.LJIJI.isLogin()) {
            C2317371Fga.LJIJI.login(C2274291DtI.LJ(this), "video_edit_page", "", null, null);
            return;
        }
        if (this.h == null) {
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.h = new InfiniEditSettingsPanel((FragmentActivity) activityLJ, ((InterfaceC756950Tfu) this.j.getValue(this, k[7])).getData(), getCreationData(), false);
        }
        C0TJI c0tji = null;
        if (VideoPublishEditModelExtKt.LJIIIIZZ(getCreationData())) {
            InfiniEditSettingsPanel infiniEditSettingsPanel = this.h;
            if (infiniEditSettingsPanel != null) {
                if (s0() != null) {
                    c0tji = new C0TJI() { // from class: X.0TnK
                        @Override // X.C0TJI
                        public final void Vf(Function0<Unit> onDismiss) {
                            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
                            InterfaceC761570TnM interfaceC761570TnMS0 = this.LIZ.s0();
                            if (interfaceC761570TnMS0 != null) {
                                interfaceC761570TnMS0.Vf(onDismiss);
                            }
                        }
                    };
                }
                Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3LIZ = infiniEditSettingsPanel.LIZ(c0tji);
                if (function3LIZ != null) {
                    function3LIZ.invoke(Boolean.TRUE, 0, new PopupWindow.OnDismissListener() { // from class: X.0TnO
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        InfiniEditSettingsPanel infiniEditSettingsPanel2 = this.h;
        if (infiniEditSettingsPanel2 != null) {
            C0TAY c0tay = new C0TAY() { // from class: X.0TnN
                @Override // X.C0TAY
                public final void LIZ() {
                }

                @Override // X.C0TAY
                public final void LIZIZ() {
                }
            };
            if (s0() != null) {
                c0tji = new C0TJI() { // from class: X.0TnL
                    @Override // X.C0TJI
                    public final void Vf(Function0<Unit> onDismiss) {
                        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
                        InterfaceC761570TnM interfaceC761570TnMS0 = this.LIZ.s0();
                        if (interfaceC761570TnMS0 != null) {
                            interfaceC761570TnMS0.Vf(onDismiss);
                        }
                    }
                };
            }
            InfiniEditSettingsPanel.LIZLLL(infiniEditSettingsPanel2, c0tay, c0tji, new ALambdaS849S0100000_18(this, 732), new ALambdaS902S0100000_18(this, 718));
        }
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS893S0100000_9(this, 967));
    }

    @Override // X.InterfaceC425640Gfn
    public final void share() {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            C430840GoB c430840GoB = new C430840GoB();
            c430840GoB.LIZ.putString("shoot_way", getCreationData().getEditReportModel().getShootWay());
            c430840GoB.LIZ.putString("content_source", CreationReviewerExtKt.LJJIJLIJ(getCreationData()));
            c430840GoB.LIZ.putString("content_type", CreationReviewerExtKt.LJJIL(getCreationData()));
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(C2274291DtI.LJ(this), "video_edit_page", "share_btn", c430840GoB.LIZ));
            return;
        }
        CreativeMonitorExperiment.LJII("edit_page_share_btn", new ALambdaS901S0100000_17(this, BuildConfig.VERSION_CODE));
        InterfaceC756270Teo interfaceC756270Teo = (InterfaceC756270Teo) this.e.getValue(this, k[3]);
        if (interfaceC756270Teo != null) {
            interfaceC756270Teo.S6(false);
        }
    }

    public InfiniMoreSettingLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC761570TnM.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC756270Teo.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC762920TpX.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.i = C680170QfM.LIZ(diContainer, CreationData.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
    }
}
