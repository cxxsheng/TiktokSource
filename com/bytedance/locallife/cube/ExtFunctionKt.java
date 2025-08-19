package com.bytedance.locallife.cube;

import X.C1007840cDz;
import X.C1504030p8I;
import X.C1526580pif;
import X.C1527070pjS;
import X.C1533980pub;
import X.C16R7;
import X.C1905180zZJ;
import X.C1GFA;
import X.C2329281Fzn;
import X.C527070Kf0;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.mob.PoiLynxKitMonitor;
import com.bytedance.locallife.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ExtFunctionKt {
    public static final CoroutineDispatcher LIZ(CubeCreateThreadStrategy cubeCreateThreadStrategy) {
        Intrinsics.checkNotNullParameter(cubeCreateThreadStrategy, "<this>");
        int i = C1905180zZJ.LIZ[cubeCreateThreadStrategy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                CoroutineScope coroutineScope = C527070Kf0.LIZ;
                return C527070Kf0.LJ;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }
        return Dispatchers.getMain();
    }

    public static final int LIZJ(CubeConfig cubeConfig) {
        Intrinsics.checkNotNullParameter(cubeConfig, "<this>");
        return (((((cubeConfig.getActivity().hashCode() * 31) + cubeConfig.getScene().hashCode()) * 31) + cubeConfig.getCubeInitConfig().hashCode()) * 31) + cubeConfig.getLynxInitConfig().hashCode();
    }

    public static final JSONObject LIZLLL(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C1007840cDz.LIZIZ(), obj);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "{\n        FastJSONObject…il.getGson(), this)\n    }");
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.ext24", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final C1526580pif LJ(CubeConfig cubeConfig, String sessionId) {
        Intrinsics.checkNotNullParameter(cubeConfig, "<this>");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1GFA.LIZ.getClass();
        Float fLJFF = C1GFA.LJFF(cubeConfig);
        C1526580pif c1526580pif = new C1526580pif();
        c1526580pif.LJIJJ = sessionId;
        c1526580pif.LJIILL = cubeConfig.getLynxInitConfig().getEnableSyncFlush();
        c1526580pif.LJIJJLI = Boolean.TRUE;
        if (fLJFF != null) {
            c1526580pif.LJIIJJI = fLJFF;
        } else if (Intrinsics.areEqual(cubeConfig.getLynxInitConfig().getFontScaleEnable(), Boolean.FALSE)) {
            c1526580pif.LJIIJJI = Float.valueOf(1.0f);
        } else {
            Float fontScale = cubeConfig.getLynxInitConfig().getFontScale();
            if (fontScale == null) {
                C1533980pub.LIZLLL().LJ();
                fontScale = C16R7.LIZ.LIZ();
            }
            c1526580pif.LJIIJJI = fontScale;
        }
        C1527070pjS c1527070pjS = new C1527070pjS();
        c1527070pjS.LIZ = Boolean.valueOf(cubeConfig.getLynxInitConfig().getPresetSafePoint());
        c1527070pjS.LIZIZ = Integer.valueOf(cubeConfig.getLynxInitConfig().getThreadStrategy());
        c1526580pif.LIZ = c1527070pjS;
        c1526580pif.LJIIJ = Integer.valueOf(cubeConfig.getLynxInitConfig().widthSpec());
        c1526580pif.LJIIIZ = Integer.valueOf(cubeConfig.getLynxInitConfig().heightSpec());
        c1526580pif.LJJIIJ = cubeConfig.getLynxInitConfig().getEnableVsyncAlignedMessageLoop();
        c1526580pif.LJIJ = new ALambdaS934S0100000_50(cubeConfig, 96);
        C1533980pub.LIZLLL().LJIIIIZZ();
        C2329281Fzn.LIZ.LIZLLL(cubeConfig, c1526580pif);
        return c1526580pif;
    }

    public static final void LIZIZ(CubeConfig cubeConfig, Throwable th, long j, boolean z, boolean z2, String str, int i) {
        String scene;
        boolean z3;
        String message;
        String name;
        CubeInitConfig cubeInitConfig;
        Activity activity;
        JSONObject jSONObject = new JSONObject();
        String enterFrom = null;
        if (cubeConfig != null) {
            scene = cubeConfig.getScene();
        } else {
            scene = null;
        }
        jSONObject.put("cube_key", scene);
        if (th == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        jSONObject.put("status", C1504030p8I.LIZLLL(Boolean.valueOf(z3)));
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, message);
        jSONObject.put("is_precreate", C1504030p8I.LIZLLL(Boolean.valueOf(z)));
        jSONObject.put("is_preload", C1504030p8I.LIZLLL(Boolean.valueOf(z2)));
        if (cubeConfig != null && (activity = cubeConfig.getActivity()) != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        jSONObject.put("activity_class", name);
        if (str == null) {
            str = "unknown";
        }
        jSONObject.put("session_id", str);
        jSONObject.put("cube_create_retry_count", String.valueOf(i));
        if (cubeConfig != null && (cubeInitConfig = cubeConfig.getCubeInitConfig()) != null) {
            enterFrom = cubeInitConfig.getEnterFrom();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", j);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, null, jSONObject2, jSONObject, enterFrom);
        poiLynxKitReportInfo.setEventName("cube_instance_create");
        PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
    }
}
