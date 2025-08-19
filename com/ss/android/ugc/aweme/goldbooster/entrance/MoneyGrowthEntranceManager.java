package com.ss.android.ugc.aweme.goldbooster.entrance;

import X.C1140120ffL;
import X.C1144030fle;
import X.C968170bC0;
import X.CallableC1143550fks;
import X.InterfaceC968180bC1;
import android.content.Context;
import android.content.pm.PackageInfo;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class MoneyGrowthEntranceManager implements InterfaceC968180bC1 {
    public static boolean LIZIZ;
    public static final MoneyGrowthEntranceManager LIZ = new MoneyGrowthEntranceManager();
    public static int LIZJ = 7;

    public static long LIZJ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-1567403334);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    @Override // X.InterfaceC968180bC1
    public final List getSettings() {
        return new ArrayList();
    }

    public static boolean LIZIZ() {
        long jLIZJ;
        if (!LIZIZ) {
            return false;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        try {
            jLIZJ = LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(applicationContext.getPackageManager(), applicationContext.getPackageName(), 1));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ent.mon24", "gfirins2ti", "java/lang/Throwable", ProfileManager.VERSION);
            jLIZJ = 0;
        }
        if (System.currentTimeMillis() - jLIZJ > LIZJ * 86400000) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        if (LIZIZ()) {
            OperateLevel.Companion.getClass();
            ExtKt.LIZJ(OperateLevel.LJI).operate((IconData) ExtKt.LIZIZ.getValue());
        } else {
            OperateLevel.Companion.getClass();
            ExtKt.LIZJ(OperateLevel.LIZJ).operate(new IconData(AFLambdaS383S0000000_25.get$arr$(378)));
        }
    }

    public final void LIZLLL() {
        JSONObject jSONObject;
        C968170bC0.LIZ(this);
        try {
            jSONObject = new JSONObject(C1140120ffL.LIZ.LIZJ("mini_game_bottom_flag", ""));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ent.mon24", "in", "java/lang/Throwable", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        boolean z = false;
        if (jSONObject.optInt("is_mini_game_user", 0) > 0) {
            z = true;
        }
        LIZIZ = z;
        jSONObject.optString("pass_through", "");
        LIZJ = jSONObject.optInt("icon_duration", 7);
    }

    @Override // X.InterfaceC968180bC1
    public final void LIZ(String str) {
        boolean z = LIZIZ;
        LIZLLL();
        if (!z && LIZIZ) {
            if (C1144030fle.LIZJ.isOpenOptLuckyBag()) {
                Task.callInBackground(CallableC1143550fks.a);
            } else {
                LJ();
            }
        }
    }
}
