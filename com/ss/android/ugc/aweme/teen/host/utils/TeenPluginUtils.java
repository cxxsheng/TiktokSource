package com.ss.android.ugc.aweme.teen.host.utils;

import X.C0L0P;
import X.C405450FoK;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TeenPluginUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(480));
    public static final TransmitHandler LIZIZ;

    public static IPluginService LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IPluginService) value;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TeenPluginUtils_<clinit>_handler");
        LIZIZ = transmitHandler;
    }

    public static void LIZJ(final Function1 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (LIZ().checkPluginLoaded("com.ss.android.ugc.aweme.teen")) {
            C405450FoK.LIZ(4, "TeenPluginUtils", "isTeenPluginInstalled checkPluginLoaded true");
            result.invoke(Boolean.TRUE);
            return;
        }
        if (LIZ().checkPluginInstalled("com.ss.android.ugc.aweme.teen")) {
            C405450FoK.LIZ(4, "TeenPluginUtils", "isTeenPluginInstalled isInstalled = true checkPluginLoaded = false");
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && C0L0P.LIZ) {
                ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0L0O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C405450FoK.LIZ(4, "TeenPluginUtils", "async preload plugin");
                        OldPluginService.createIPluginServicebyMonsterPlugin(false).preload("com.ss.android.ugc.aweme.teen");
                        result.invoke(Boolean.TRUE);
                    }
                });
                return;
            } else {
                OldPluginService.createIPluginServicebyMonsterPlugin(false).preload("com.ss.android.ugc.aweme.teen");
                result.invoke(Boolean.TRUE);
                return;
            }
        }
        int installedVersion = LIZ().getInstalledVersion("com.ss.android.ugc.aweme.teen");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTeenPluginInstalled isInstalled = false version = ");
        sb.append(installedVersion);
        C405450FoK.LIZ(4, "TeenPluginUtils", StringBuilderCache.release(sb));
        result.invoke(Boolean.FALSE);
    }

    public static void LIZIZ(Context context, Function3 function3, long j, int i) {
        long j2 = j;
        if ((i & 4) != 0) {
            j2 = 0;
        }
        LIZJ(new TeenPluginUtils$installTeenPlugin$1(context, function3, j2, false, false));
    }
}
