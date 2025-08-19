package com.ss.android.ugc.aweme.miniapp_api.experiment;

import X.C02EM;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("bdp_in_mp_preload_config")
/* loaded from: classes30.dex */
public final class BdpInMpPreloadAB {

    @Group(isDefault = true, value = "default")
    public static JsonElement DEFAULT;
    public static final BdpInMpPreloadAB INSTANCE = new BdpInMpPreloadAB();
    public static final String key = "bdp_in_mp_preload_config";
    public static final String TAG = "BdpInMpPreloadAB";
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(175));
    public static final Lazy boxMiniAppDayUsed$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(173));
    public static final Lazy boxMiniAppId$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(174));

    public final JsonElement getDEFAULT() {
        return DEFAULT;
    }

    public final int getBoxMiniAppDayUsed() {
        return ((Number) boxMiniAppDayUsed$delegate.getValue()).intValue();
    }

    public final String getBoxMiniAppId() {
        return (String) boxMiniAppId$delegate.getValue();
    }

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }

    public final void setDEFAULT(JsonElement jsonElement) {
        DEFAULT = jsonElement;
    }

    public final String getSettingsString(String str) {
        try {
            JsonElement jsonElement = (JsonElement) ConfigCenter.getInstance().getValue(str, false, true, JsonElement.class);
            if (jsonElement != null) {
                return jsonElement.toString();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min2.ex.bdp56", "gset1str", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(TAG, th);
        }
        try {
            JsonElement jsonElementLJ = C02EM.LJ.LJ(str);
            if (jsonElementLJ != null) {
                return jsonElementLJ.toString();
            }
            return null;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min2.ex.bdp56", "gset1str", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(TAG, th2);
            return null;
        }
    }
}
