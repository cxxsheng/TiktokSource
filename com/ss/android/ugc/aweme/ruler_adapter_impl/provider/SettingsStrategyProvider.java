package com.ss.android.ugc.aweme.ruler_adapter_impl.provider;

import X.C714802jv;
import X.InterfaceC724402lT;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class SettingsStrategyProvider implements InterfaceC724402lT {
    @Override // X.InterfaceC724402lT
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC724402lT
    public final boolean isSkip() {
        return false;
    }

    @Override // X.InterfaceC724402lT
    public final String name() {
        return "配置策略";
    }

    @Override // X.InterfaceC724402lT
    public final int priority() {
        return 1;
    }

    @Override // X.InterfaceC724402lT
    public final void reset() {
    }

    @Override // X.InterfaceC724402lT
    public final String signature() {
        return "";
    }

    @Override // X.InterfaceC724402lT
    public final void update() {
    }

    public SettingsStrategyProvider() {
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.02k6
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                Task.callInBackground(new Callable() { // from class: X.02k7
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("settings changed,current thread:");
                        sb.append(ThreadMethodProxy.currentThread().getName());
                        ALog.d("StrategyProvider", StringBuilderCache.release(sb));
                        StrategyCenter.LIZLLL();
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.google.gson.JsonObject] */
    @Override // X.InterfaceC724402lT
    public final JsonObject strategies() {
        try {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new JsonObject();
            EventCenter.LIZJ("com.ss.android.ugc.aweme.ruler_adapter_impl.provider.SettingsStrategyProvider.strategies", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ruler_adapter_impl.provider.SettingsStrategyProvider.strategies.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [T, com.google.gson.JsonObject] */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    objectRef.element = C714802jv.LIZ();
                    return Unit.INSTANCE;
                }
            });
            ALog.d("StrategyProvider", "settings strategies:" + objectRef.element);
            return (JsonObject) objectRef.element;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.pro4.set41", "str10", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("StrategyProvider", th);
            return null;
        }
    }
}
