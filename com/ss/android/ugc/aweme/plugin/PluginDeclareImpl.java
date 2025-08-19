package com.ss.android.ugc.aweme.plugin;

import X.C2319051FjI;
import X.InterfaceC1301460jrZ;
import Y.AConsumerS128S0100000_41;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginDeclare;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallCallBackOpt;
import com.ss.android.ugc.aweme.framework.services.dyext.PluginInitializerList;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitListener;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.plugin.common.ui.DefaultPluginLoadUI;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PluginDeclareImpl implements IPluginDeclare {
    public static volatile PluginDeclareImpl LIZ;

    public static PluginDeclareImpl LIZJ() {
        if (LIZ == null) {
            synchronized (PluginDeclareImpl.class) {
                if (LIZ == null) {
                    LIZ = new PluginDeclareImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginDeclare
    public final void LIZ(String plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        PluginInitializerList pluginInitializers = ServiceManagerExt.getPluginInitializers(plugin);
        if (pluginInitializers != null) {
            synchronized (pluginInitializers) {
                if (pluginInitializers.isInit()) {
                    return;
                }
                Iterator<IPluginInitializer> it = pluginInitializers.iterator();
                while (it.hasNext()) {
                    it.next().init();
                }
                pluginInitializers.setInit(true);
            }
        }
        List<IPluginInitListener> pluginInitListeners = ServiceManagerExt.getPluginInitListeners(plugin);
        if (pluginInitListeners != null) {
            Iterator<T> it2 = pluginInitListeners.iterator();
            while (it2.hasNext()) {
                ((IPluginInitListener) it2.next()).onAfterInit();
            }
        }
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.COMMON;
        miniAppPluginSelector.getClass();
        if (Intrinsics.areEqual(plugin, MiniAppPluginSelector.LIZ(bizType).LIZJ())) {
            MiniAppServiceProxy.inst().onMiniAppPluginAfterLoad();
        } else {
            if (!Intrinsics.areEqual(plugin, "com.ss.android.live.broadcast")) {
                return;
            }
            LiveOuterService.LLLLLLIL().LJJLIIIJJI(plugin);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginDeclare
    public final void LIZIZ(String pluginPackageName, C2319051FjI task, String style) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(style, "style");
        if (Intrinsics.areEqual(pluginPackageName, "m.l.plugin.tools_plugin")) {
            task.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.1FlQ
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                public final void onSuccess(String str) {
                    ServiceManagerExt.ensurePluginInit("m.l.plugin.tools_plugin");
                }
            });
        } else if (Intrinsics.areEqual(pluginPackageName, "m.l.live.plugin") && ((Boolean) LivePluginInstallCallBackOpt.LIZ.getValue()).booleanValue()) {
            task.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.14Nt
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                public final void onSuccess(String str) {
                    Task.callInBackground(new Callable() { // from class: X.14Ns
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Observable<T> observableSubscribeOn;
                            BehaviorSubject behaviorSubjectLLILLIZIL = LiveOuterService.LLLLLLIL().LLILLIZIL(Boolean.TRUE);
                            if (behaviorSubjectLLILLIZIL != null && (observableSubscribeOn = behaviorSubjectLLILLIZIL.subscribeOn(Schedulers.io())) != 0) {
                                observableSubscribeOn.subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(77), 52));
                            }
                            C1484260ocP.LIZLLL("Live:init", "init when plugin load success", false);
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
        }
        MiraPluginInternalServiceImpl.LJIIL().LIZIZ();
        task.LIZIZ = new InterfaceC1301460jrZ() { // from class: X.0jrW
            @Override // X.InterfaceC1301460jrZ
            public final InterfaceC2319181FjV LIZ() {
                return new DefaultPluginLoadUI();
            }
        };
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        task.LIZLLL(iOExecutor);
    }
}
