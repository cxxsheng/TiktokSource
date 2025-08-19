package com.ss.android.ugc.aweme.legoImp.task;

import X.RunnableC2304021F0j;
import android.content.Context;
import android.view.View;
import com.bytedance.android.bcm.api.BcmHostDependManager;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.bridge.method.GetBcmChainMethod;
import com.bytedance.android.bcm.bridge.method.GetBcmChainMethodV2;
import com.bytedance.android.bcm.bridge.method.SetBcmParamsMethodV2;
import com.bytedance.android.bcm.bridge.method.SetPageEventParamsMethod;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.click.AutoClickFrom;
import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.android.bst.bridge.SendBstExposureMethod;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.ecom.bcm.track.api.TrackHostDependManager;
import com.bytedance.android.ecom.bcm.track.bridge.method.AppendEntranceInfoMethod;
import com.bytedance.android.ecom.bcm.track.bridge.method.GetBcmChainAndCartTrack;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.ss.android.ugc.aweme.experiment.BcmSdkLazyInitOpt;
import com.ss.android.ugc.aweme.experiment.BstSDKInitOptExp;
import com.ss.android.ugc.aweme.experiment.BstSdkLazyInitOpt;
import com.ss.android.ugc.aweme.experiment.EcomSdkLazyInitOpt;
import com.ss.android.ugc.aweme.init.runnable.BCMConfigLoader;
import com.ss.android.ugc.aweme.init.runnable.BcmConfigBusinessImpl;
import com.ss.android.ugc.aweme.init.runnable.BcmDefaultConfigImpl;
import com.ss.android.ugc.aweme.init.runnable.BstConfigProviderImpl;
import com.ss.android.ugc.aweme.init.runnable.EcomDefaultConfigImpl;
import com.ss.android.ugc.aweme.init.runnable.ExpressionRunner;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class InitBtmTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        new RunnableC2304021F0j().run();
        new Runnable() { // from class: X.1Ezk
            public static final AtomicBoolean a = new AtomicBoolean(false);
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!a.compareAndSet(false, true)) {
                    return;
                }
                if (!((Boolean) BcmSdkLazyInitOpt.LIZIZ.getValue()).booleanValue()) {
                    C2303781Ezl c2303781Ezl = new C2303781Ezl();
                    c2303781Ezl.LIZ = BcmDefaultConfigImpl.LIZ.LIZJ();
                    c2303781Ezl.LIZIZ = new BCMConfigLoader();
                    c2303781Ezl.LIZJ = new ExpressionRunner();
                    InterfaceC2303361Ez5 interfaceC2303361Ez5 = BcmSDK.LIZ;
                    BcmHostDependManager bcmHostDependManager = BcmHostDependManager.LJ;
                    bcmHostDependManager.getClass();
                    InterfaceC2302981EyT interfaceC2302981EyT = c2303781Ezl.LIZ;
                    LazySet lazySet = BcmHostDependManager.LIZIZ;
                    KProperty<?>[] kPropertyArr = BcmHostDependManager.LIZ;
                    lazySet.setValue(bcmHostDependManager, kPropertyArr[0], interfaceC2302981EyT);
                    BcmHostDependManager.LIZJ.setValue(bcmHostDependManager, kPropertyArr[1], c2303781Ezl.LIZIZ);
                    BcmHostDependManager.LIZLLL.setValue(bcmHostDependManager, kPropertyArr[2], c2303781Ezl.LIZJ);
                    BcmSDK.LIZ.init();
                    for (Map.Entry entry : ((LinkedHashMap) BcmConfigBusinessImpl.LIZ.LIZ()).entrySet()) {
                        BcmSDK.LIZ.configBusiness((String) entry.getKey(), (C2303171Eym) entry.getValue());
                    }
                } else {
                    BcmSDK.LIZ.init();
                }
                if (!((Boolean) BcmSdkLazyInitOpt.LIZJ.getValue()).booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(GetBcmChainMethod.class);
                    arrayList.add(C1514670pPS.class);
                    arrayList.add(GetBcmChainMethodV2.class);
                    arrayList.add(SetBcmParamsMethodV2.class);
                    arrayList.add(SetPageEventParamsMethod.class);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Class<? extends XBridgeMethod> cls = (Class) it.next();
                        XBridge xBridge = XBridge.INSTANCE;
                        xBridge.registerMethod(cls, XBridgePlatformType.ALL, "DEFAULT");
                        xBridge.registerMethod(cls, XBridgePlatformType.ALL, "rifle_x_bridge");
                    }
                }
                if (!((Boolean) EcomSdkLazyInitOpt.LIZIZ.getValue()).booleanValue()) {
                    C2303791Ezm c2303791Ezm = new C2303791Ezm();
                    EcomDefaultConfigImpl.LIZ.getClass();
                    c2303791Ezm.LIZ = new C418801dH();
                    c2303791Ezm.LIZIZ = new C2303761Ezj();
                    Lazy lazy = EcomBcmTracker.LIZ;
                    TrackHostDependManager.LIZLLL.getClass();
                    ISettingDepend iSettingDepend = c2303791Ezm.LIZ;
                    C212595181m c212595181m = TrackHostDependManager.LIZIZ;
                    KProperty[] kPropertyArr2 = TrackHostDependManager.LIZ;
                    c212595181m.b = iSettingDepend;
                    TrackHostDependManager.LIZJ.b = c2303791Ezm.LIZIZ;
                    EcomBcmTracker.LIZJ.getClass();
                    EcomBcmTracker.LIZ().init();
                } else {
                    EcomBcmTracker.LIZJ.getClass();
                    EcomBcmTracker.LIZ().init();
                }
                if (!((Boolean) EcomSdkLazyInitOpt.LIZJ.getValue()).booleanValue()) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(AppendEntranceInfoMethod.class);
                    arrayList2.add(GetBcmChainAndCartTrack.class);
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Class<? extends XBridgeMethod> cls2 = (Class) it2.next();
                        XBridge xBridge2 = XBridge.INSTANCE;
                        xBridge2.registerMethod(cls2, XBridgePlatformType.ALL, "DEFAULT");
                        xBridge2.registerMethod(cls2, XBridgePlatformType.ALL, "rifle_x_bridge");
                    }
                }
            }
        }.run();
        new Runnable() { // from class: X.0iit
            public static final AtomicBoolean a = new AtomicBoolean(false);
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!a.compareAndSet(false, true)) {
                    return;
                }
                if (BstSDKInitOptExp.LIZ()) {
                    if (!((Boolean) BstSdkLazyInitOpt.LIZIZ.getValue()).booleanValue()) {
                        BtmSDK.INSTANCE.setInitTag("bst_opt");
                        BstSDK.INSTANCE.getClass();
                        BstSDK.LIZ = true;
                        BstSDK.LIZIZ().initOpt(new IBstConfigProvider() { // from class: X.0iiu
                            @Override // com.bytedance.android.bst.api.config.IBstConfigProvider
                            public final long LIZIZ() {
                                return BstConfigProviderImpl.LIZ.LIZIZ();
                            }

                            @Override // com.bytedance.android.bst.api.config.IBstConfigProvider
                            public final C1257660iiv getConfig() {
                                return BstConfigProviderImpl.LIZ.getConfig();
                            }

                            @Override // com.bytedance.android.bst.api.config.IBstConfigProvider
                            public final boolean LIZ() {
                                BstConfigProviderImpl.LIZ.getClass();
                                return BstSDKInitOptExp.LIZ();
                            }
                        });
                    } else {
                        BstSDK.LIZIZ().initOptBySpi();
                        BstSDK.LIZ = true;
                    }
                    if (!((Boolean) BstSdkLazyInitOpt.LIZJ.getValue()).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(SendBstExposureMethod.class);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Class<? extends XBridgeMethod> cls = (Class) it.next();
                            XBridge xBridge = XBridge.INSTANCE;
                            xBridge.registerMethod(cls, XBridgePlatformType.ALL, "DEFAULT");
                            xBridge.registerMethod(cls, XBridgePlatformType.ALL, "rifle_x_bridge");
                        }
                    }
                    ViewEventTracker viewEventTracker = ViewEventTracker.LIZJ;
                    InterfaceC1251280iYd interfaceC1251280iYd = new InterfaceC1251280iYd() { // from class: X.0WEi
                        @Override // X.InterfaceC1251280iYd
                        public final void onViewClick(View view) {
                            if (view != null) {
                                BstSDK.LIZIZ().getClickCatchGlue().LIZ(view, AutoClickFrom.VIEW_EVENT_TRACKER);
                            }
                        }
                    };
                    viewEventTracker.getClass();
                    ViewEventTracker.LIZIZ.LIZ(interfaceC1251280iYd);
                    return;
                }
                BstSDK.LIZIZ().init(BstConfigProviderImpl.LIZ.getConfig());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(SendBstExposureMethod.class);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Class<? extends XBridgeMethod> cls2 = (Class) it2.next();
                    XBridge xBridge2 = XBridge.INSTANCE;
                    xBridge2.registerMethod(cls2, XBridgePlatformType.ALL, "DEFAULT");
                    xBridge2.registerMethod(cls2, XBridgePlatformType.ALL, "rifle_x_bridge");
                }
                ViewEventTracker viewEventTracker2 = ViewEventTracker.LIZJ;
                InterfaceC1251280iYd interfaceC1251280iYd2 = new InterfaceC1251280iYd() { // from class: X.0WEh
                    @Override // X.InterfaceC1251280iYd
                    public final void onViewClick(View view) {
                        if (view != null) {
                            BstSDK.LIZIZ().getClickCatchGlue().LIZ(view, AutoClickFrom.VIEW_EVENT_TRACKER);
                        }
                    }
                };
                viewEventTracker2.getClass();
                ViewEventTracker.LIZIZ.LIZ(interfaceC1251280iYd2);
            }
        }.run();
    }
}
