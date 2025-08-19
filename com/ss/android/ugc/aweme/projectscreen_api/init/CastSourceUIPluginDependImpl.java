package com.ss.android.ugc.aweme.projectscreen_api.init;

import X.C2219431Bn0;
import X.C789140Uqj;
import X.InterfaceC789150Uqk;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS192S0101000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CastSourceUIPluginDependImpl implements ICastSourceUIPluginDepend {
    public static String LIZJ;
    public static final CastSourceUIPluginDependImpl LIZ = new CastSourceUIPluginDependImpl();
    public static final IPluginService LIZIZ = OldPluginService.createIPluginServicebyMonsterPlugin(false);
    public static final boolean LIZLLL = true;

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend
    @Deprecated(message = "请使用异步load方法", replaceWith = @ReplaceWith(expression = "loadPluginAsync", imports = {}))
    public final boolean loadPlugin() {
        return ICastSourceUIPluginDepend.DefaultImpls.loadPlugin(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend
    public final boolean isPluginInstalled() {
        return LIZIZ.checkPluginInstalled("com.ss.android.ugc.aweme.projectscreen_plugin");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend
    public final boolean isPluginLoaded() {
        if (!LIZLLL) {
            return true;
        }
        return LIZIZ.checkPluginLoaded("com.ss.android.ugc.aweme.projectscreen_plugin");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend
    public final String getPluginVersion() {
        int installedVersion;
        if (LIZJ == null && (installedVersion = LIZIZ.getInstalledVersion("com.ss.android.ugc.aweme.projectscreen_plugin")) > 0) {
            LIZJ = String.valueOf(installedVersion);
        }
        return LIZJ;
    }

    public static void LIZ(final Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CastSourceUIPluginDependImpl_runOnUIThread");
        transmitHandler.post(new Runnable() { // from class: X.0JbN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend
    public final void installPlugin(final ICastSourceUIPluginCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.projectscreen_plugin";
        c2219431Bn0.LIZJ = false;
        c2219431Bn0.LIZLLL = false;
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: com.ss.android.ugc.aweme.projectscreen_api.init.CastSourceUIPluginDependImpl$installPlugin$config$1
            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailed(String str, boolean z, int i) {
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str, boolean z) {
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccessInMainThread(String str, boolean z) {
                C789140Uqj.LIZIZ(this, str, z);
                if (Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.projectscreen_plugin")) {
                    CastSourceUIPluginDependImpl castSourceUIPluginDependImpl = CastSourceUIPluginDependImpl.LIZ;
                    CastSourceUIPluginDependImpl.LIZ(new ALambdaS881S0100000_50(callback, 253));
                }
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailedInMainThread(String str, boolean z, int i) {
                C789140Uqj.LIZ(this, str, z, i);
                if (Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.projectscreen_plugin")) {
                    CastSourceUIPluginDependImpl castSourceUIPluginDependImpl = CastSourceUIPluginDependImpl.LIZ;
                    CastSourceUIPluginDependImpl.LIZ(new ALambdaS192S0101000_50(callback, i, 0));
                }
            }
        };
        LIZIZ.install(c2219431Bn0.LIZ());
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend
    public final void loadPluginAsync(final ICastSourceUIPluginCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!LIZLLL) {
            callback.onSuccess();
            return;
        }
        PluginLoadTask plugin = Hive.INSTANCE.getPlugin("com.ss.android.ugc.aweme.projectscreen_plugin");
        plugin.LIZ();
        PluginLoadTask pluginLoadTaskAddOnFail = plugin.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.1FlV
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                callback.onSuccess();
                PluginMonitorEntrance.LIZ("com.ss.android.ugc.aweme.projectscreen_plugin");
            }
        }).addOnFail(new PluginLoadFailCallback() { // from class: X.1FlU
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                callback.onFailed(String.valueOf(i));
            }
        });
        pluginLoadTaskAddOnFail.LJFF(null);
        pluginLoadTaskAddOnFail.requireByUser("CastSourceUIPluginDepen");
    }
}
