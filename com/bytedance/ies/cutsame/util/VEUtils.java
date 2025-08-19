package com.bytedance.ies.cutsame.util;

import X.C1113830eyw;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VECurveSpeedUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class VEUtils {
    public static final VEUtils LIZ = new VEUtils();
    public static final Lazy LIZIZ;

    static {
        new ConcurrentHashMap();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(90));
    }

    public final float calculateAveCurveSpeed(String str) {
        C1113830eyw.LIZ("VEUtils", "calculateAveCurveSpeed: ");
        if (TextUtils.isEmpty(str)) {
            C1113830eyw.LIZIZ("VEUtils", "curveParamJson is empty");
            return -19.0f;
        }
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(str), "speed_points");
            int length = jSONArray.length();
            if (length <= 0) {
                return 1.0f;
            }
            float[] fArr = new float[length];
            float[] fArr2 = new float[length];
            int i = 0;
            do {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                float f = (float) JSONObjectProtectorUtils.getDouble(jSONObject, "x");
                float f2 = (float) JSONObjectProtectorUtils.getDouble(jSONObject, "y");
                fArr[i] = f;
                fArr2[i] = f2;
                i++;
            } while (i < length);
            float aveCurveSpeed = (float) new VECurveSpeedUtils(VECurveSpeedUtils.transferTrimPointXtoSeqPointX(fArr, fArr2), fArr2).getAveCurveSpeed();
            C1113830eyw.LIZ("VEUtils", Intrinsics.stringPlus("curve speed", Float.valueOf(aveCurveSpeed)));
            return aveCurveSpeed;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.uti.VEUtils", "calculateAveCurveSpeed", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 1.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String transGif2Png(java.lang.String r12) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.cutsame.util.VEUtils.transGif2Png(java.lang.String):java.lang.String");
    }
}
