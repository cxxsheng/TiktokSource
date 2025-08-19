package com.ss.android.ugc.aweme.shortvideo.shootmode.live;

import X.AbstractC2274651Dts;
import X.C0R03;
import X.C2317371Fga;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683960QlT;
import X.C687530QrE;
import X.C688710Qt8;
import X.C694770R6y;
import X.InterfaceC383470Ety;
import X.InterfaceC685800QoR;
import X.InterfaceC685980Qoj;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC688650Qt2;
import X.InterfaceC690560Qw7;
import X.InterfaceC690940Qwj;
import X.InterfaceC694690R6q;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.ToolOptiRecordLiveTask;
import com.ss.android.ugc.aweme.property.ToolRecordLivePreloadOpt;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.tools.live.NewPreloadLiveCreateInfoTask;
import com.ss.android.ugc.aweme.tools.live.PreloadLiveCreateInfoTask;
import com.ss.android.ugc.aweme.tools.live.RecordLiveScene;
import com.ss.android.ugc.aweme.tools.live.integration.LiveEnterExitAction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class LiveShootModeComponent extends BaseShootModeComponent<InterfaceC685980Qoj> implements InterfaceC685980Qoj {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer c;
    public final AbstractC2274651Dts d;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final Lazy j;
    public final Lazy k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        u0().LLJJJIL().LIZJ();
    }

    public final RecordLiveScene u0() {
        return (RecordLiveScene) this.k.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LiveShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LiveShootModeComponent.class, "activityApiComponent", "getActivityApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterLogicComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LiveShootModeComponent.class, "liveApiComponent", "getLiveApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/live/LiveApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        String shootWay;
        EditReportModel editReportModel;
        super.onCreate();
        whenReady(this, InterfaceC685800QoR.class, new ALambdaS900S0100000_16(this, 631));
        RecordLiveScene recordLiveSceneU0 = u0();
        ShortVideoContext shortVideoContext = recordLiveSceneU0.b;
        if (shortVideoContext != null && Intrinsics.areEqual(shortVideoContext.z, Boolean.TRUE)) {
            return;
        }
        String str = null;
        if (((Boolean) ToolRecordLivePreloadOpt.LIZ.getValue()).booleanValue()) {
            ShortVideoContext shortVideoContext2 = recordLiveSceneU0.b;
            if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            if (!Intrinsics.areEqual(shootWay, "direct_shoot")) {
                return;
            }
        }
        if (C2317371Fga.LJIIZILJ.LIZ()) {
            if (ToolOptiRecordLiveTask.LIZ() > 0) {
                RecordTaskManager.LIZ(new NewPreloadLiveCreateInfoTask(recordLiveSceneU0.LLJJJIL()));
                return;
            }
            InterfaceC694690R6q interfaceC694690R6qLLJJJIL = recordLiveSceneU0.LLJJJIL();
            Bundle bundle = new Bundle();
            bundle.putLong("duration", C683960QlT.LIZIZ);
            ShortVideoContext shortVideoContext3 = recordLiveSceneU0.b;
            if (shortVideoContext3 != null) {
                str = shortVideoContext3.x;
            }
            bundle.putString("sourceParams", str);
            interfaceC694690R6qLLJJJIL.LJIIIZ(bundle);
            return;
        }
        if (!C2317371Fga.LJIIZILJ.LJFF()) {
            return;
        }
        RecordTaskManager.LIZIZ(new PreloadLiveCreateInfoTask(recordLiveSceneU0.LLJJJIL()));
    }

    public final void LIZ(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.d.isAdded(u0())) {
                this.d.add(R.id.von, u0(), "RecordLiveScene");
                u0().show();
                return;
            } else {
                this.d.show(u0());
                u0().show();
                return;
            }
        }
        if (!this.d.isAdded(u0())) {
            return;
        }
        this.d.hide(u0());
        u0().hide();
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        ((LiveEnterExitAction) this.j.getValue()).LIZIZ();
        InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) this.c.LJIILIIL(null, InterfaceC690940Qwj.class);
        if (interfaceC690940Qwj != null) {
            interfaceC690940Qwj.r6();
        }
        C694770R6y c694770R6yLJIIZILJ = u0().LLJJJIL().LJIIZILJ();
        if (c694770R6yLJIIZILJ != null) {
            whenReady(this, C0R03.class, new ALambdaS900S0100000_16(new C688710Qt8(c694770R6yLJIIZILJ), 636));
        }
        LiveTabMobHelper.LIZJ(((ShortVideoContext) this.g.getValue(this, l[1])).getEditReportModel().getShootWay());
        LIZ(false);
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) this.c.LJIILIIL(null, InterfaceC690940Qwj.class);
        if (interfaceC690940Qwj != null) {
            interfaceC690940Qwj.P();
        }
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = l;
        ((InterfaceC690560Qw7) c680150QfK.getValue(this, kPropertyArr[0])).l0().getCameraController().LLJJL(CameraRecordMode.LIVE);
        ((LiveEnterExitAction) this.j.getValue()).LIZ();
        C694770R6y c694770R6yLJIIZILJ = u0().LLJJJIL().LJIIZILJ();
        if (c694770R6yLJIIZILJ != null) {
            whenReady(this, C0R03.class, new ALambdaS900S0100000_16(new C688710Qt8(c694770R6yLJIIZILJ), 635));
        }
        LiveTabMobHelper.LIZ(((ShortVideoContext) this.g.getValue(this, kPropertyArr[1])).getEditReportModel().getShootWay(), ((ShortVideoContext) this.g.getValue(this, kPropertyArr[1])).getEditReportModel().getEnterFrom());
        Hive hive = Hive.INSTANCE;
        hive.getClass();
        if (Hive.LIZ().isPlugin()) {
            PluginLoadTask pluginLoadTaskAddOnFail = hive.getPlugin("com.ss.android.live.broadcast").addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.0Qt6
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                public final void onSuccess(String track) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(track, "track");
                    this.LIZ.LIZ(true);
                }
            }).addOnFail(new PluginLoadFailCallback() { // from class: X.12X7
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                    PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
                }

                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                public final void onFail(String track, int i) {
                    Intrinsics.checkNotNullParameter(track, "track");
                    ToastUtil.centerToast("开播插件加载失败");
                }
            });
            pluginLoadTaskAddOnFail.LIZIZ(true);
            pluginLoadTaskAddOnFail.LIZ();
            pluginLoadTaskAddOnFail.requireByUser("LiveShootModeComponent");
            return;
        }
        LIZ(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShootModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = parentScene;
        this.e = registerShootMode;
        this.f = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZ(diContainer, ActivityCallbackRegisterLogicComponent.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC688650Qt2.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 661));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 662));
    }
}
