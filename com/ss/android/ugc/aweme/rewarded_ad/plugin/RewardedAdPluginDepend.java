package com.ss.android.ugc.aweme.rewarded_ad.plugin;

import X.C775050ULs;
import X.InterfaceC776490URg;
import Y.AConsumerS106S0100000_19;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.lynx.tasm.LynxEnv;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.rewarded_ad.model.IPlugin;
import com.ss.android.ugc.aweme.rewarded_ad.model.PluginState;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RewardedAdPluginDepend {
    public final Map<IPlugin, PluginState> LIZ = new LinkedHashMap();
    public Disposable LIZIZ;

    public final void LIZ(IPlugin plugin, InterfaceC776490URg listener) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object obj = ((LinkedHashMap) this.LIZ).get(plugin);
        PluginState pluginState = PluginState.LOAD_SUCCESS;
        if (obj == pluginState) {
            listener.LIZ(pluginState);
            return;
        }
        int i = C775050ULs.LIZ[plugin.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (LynxEnv.inst().hasInited()) {
                    this.LIZ.put(plugin, pluginState);
                    listener.LIZ(pluginState);
                    return;
                } else {
                    BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
                    this.LIZIZ = Observable.interval(500L, TimeUnit.MILLISECONDS).observeOn(Schedulers.computation()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(this, plugin, listener, 26), 203), new AConsumerS106S0100000_19((Function1) RewardedAdPluginDepend$loadPlugin$4.INSTANCE, 203));
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        ServiceManagerExt.loadPlugin("com.ss.android.ugc.aweme.rewarded_ad_plugin", null).then(new ALambdaS242S0300000_19(this, plugin, listener, 24)).onFailure(new ALambdaS242S0300000_19(this, plugin, listener, 25));
    }
}
