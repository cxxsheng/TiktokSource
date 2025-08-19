package com.bytedance.android.shopping.anchorv3;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV3ParamKt {
    public static final JSONObject LIZ(AnchorV3Param anchorV3Param) {
        Intrinsics.checkNotNullParameter(anchorV3Param, "<this>");
        return toJSONObjectOrNull(anchorV3Param.getEntranceInfo());
    }

    public static final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(AnchorV3Param anchorV3Param) {
        Intrinsics.checkNotNullParameter(anchorV3Param, "<this>");
        if (anchorV3Param.getRequestParam().getAggParams() != null) {
            return true;
        }
        return false;
    }

    public static final JSONObject toJSONObjectOrNull(String str) {
        try {
            if (isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.anc119", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean fromLive(AnchorV3Param anchorV3Param) {
        String strOptString;
        Intrinsics.checkNotNullParameter(anchorV3Param, "<this>");
        JSONObject jSONObjectOrNull = toJSONObjectOrNull(anchorV3Param.getRequestParam().getMetaParam());
        if ((jSONObjectOrNull != null && (strOptString = jSONObjectOrNull.optString("live_room_id")) != null && isNotNullOrEmpty(strOptString)) || TextUtils.equals(anchorV3Param.getRequestParam().getSourcePage(), "live")) {
            return true;
        }
        return false;
    }
}
