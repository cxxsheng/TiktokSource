package com.ss.android.ugc.aweme.legoImp.task.scalpel.init;

import X.C1256520ih5;
import X.C468000IGt;
import X.C997103oM;
import X.InterfaceC1273350j8E;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class ScalpelAppContext implements InterfaceC1273350j8E {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelAppContext$buildTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() throws JSONException {
            String strLIZ = C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
            return Long.valueOf(Long.parseLong(strLIZ));
        }
    });

    @Override // X.InterfaceC1273350j8E
    public final boolean isDebug() {
        return false;
    }

    @Override // X.InterfaceC1273350j8E
    public final long LIZ() {
        return AppContextManager.INSTANCE.getVersionCode();
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean LJ() {
        return !C1256520ih5.LIZLLL;
    }

    @Override // X.InterfaceC1273350j8E
    public final Context context() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean LIZIZ() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean LIZJ() {
        return LocalTest.get().scalpelUseBoeEnv();
    }

    @Override // X.InterfaceC1273350j8E
    public final long LIZLLL() {
        return ((Number) this.LIZ.getValue()).longValue();
    }

    @Override // X.InterfaceC1273350j8E
    public final String deviceId() {
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId == null) {
            return "";
        }
        return serverDeviceId;
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean isMainProcess() {
        return ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // X.InterfaceC1273350j8E
    public final long launchTime() {
        if (Build.VERSION.SDK_INT >= 24) {
            return System.currentTimeMillis() - (SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime());
        }
        return C997103oM.LIZ.LJIIIIZZ;
    }
}
