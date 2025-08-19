package com.ss.android.ugc.aweme.miniapp.entrance;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class PluginServiceWrapper<T> {
    public volatile T LIZ;

    public abstract Class<? extends IServiceInstanceCreator<T>> LIZIZ();

    public abstract BizType LJ();

    public final T LIZJ(final boolean z) {
        if (this.LIZ != null) {
            return this.LIZ;
        }
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizTypeLJ = LJ();
        PluginType pluginType = PluginType.START_UP;
        miniAppPluginSelector.getClass();
        T t2 = null;
        if (!MiniAppPluginSelector.LIZIZ(bizTypeLJ, pluginType).isReady()) {
            ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable(this) { // from class: com.ss.android.ugc.aweme.miniapp.entrance.PluginServiceWrapper$getServiceSyncOrNull$1
                public CallbackRunnable _d_p;
                public final /* synthetic */ PluginServiceWrapper<T> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    MiniAppPluginSelector miniAppPluginSelector2 = MiniAppPluginSelector.LIZ;
                    BizType bizTypeLJ2 = this.a.LJ();
                    PluginType pluginType2 = PluginType.START_UP;
                    miniAppPluginSelector2.getClass();
                    MiniAppPluginController miniAppPluginControllerLIZIZ = MiniAppPluginSelector.LIZIZ(bizTypeLJ2, pluginType2);
                    boolean z2 = z;
                    if (!miniAppPluginControllerLIZIZ.isReady() && miniAppPluginControllerLIZIZ.LIZ(z2)) {
                        miniAppPluginControllerLIZIZ.LIZLLL(false, null, null, null);
                    }
                }
            });
            return null;
        }
        Hive hive = Hive.INSTANCE;
        Class<? extends IServiceInstanceCreator<T>> clsLIZIZ = LIZIZ();
        hive.getClass();
        IServiceInstanceCreator iServiceInstanceCreator = (IServiceInstanceCreator) Hive.LIZIZ(clsLIZIZ);
        if (iServiceInstanceCreator != null && (t2 = (T) iServiceInstanceCreator.getServiceInstance()) != null) {
            this.LIZ = t2;
        }
        return t2;
    }

    public static void LIZ(PluginServiceWrapper pluginServiceWrapper, boolean z, Function2 onSuccess) {
        pluginServiceWrapper.getClass();
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        T t2 = pluginServiceWrapper.LIZ;
        if (t2 != null) {
            onSuccess.invoke(t2, "MiniAppService#getMiniAppService");
            return;
        }
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizTypeLJ = pluginServiceWrapper.LJ();
        PluginType pluginType = PluginType.START_UP;
        miniAppPluginSelector.getClass();
        if (!MiniAppPluginSelector.LIZIZ(bizTypeLJ, pluginType).LIZ(z)) {
            return;
        }
        MiniAppPluginSelector.LIZIZ(pluginServiceWrapper.LJ(), pluginType).LIZLLL(false, new ALambdaS273S0300000_51(pluginServiceWrapper, (PluginServiceWrapper<Object>) null, (Function2<? super String, ? super Integer, Unit>) onSuccess, (Function2<Object, ? super String, Unit>) 20), new ALambdaS946S0100000_9((Function2) null, (Function2<? super String, ? super String, Unit>) 16), null);
    }
}
