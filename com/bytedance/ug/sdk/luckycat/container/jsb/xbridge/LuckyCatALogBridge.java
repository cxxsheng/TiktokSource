package com.bytedance.ug.sdk.luckycat.container.jsb.xbridge;

import X.AbstractC1152060fyb;
import X.C1151110fx4;
import X.C1160410gC4;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatALogHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatALogBridge extends AbstractC1152060fyb {
    public final String a = "luckycatSendALog";

    @Override // X.AbstractC1152060fyb, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    public enum ALOG_LEVEL {
        VERBOSE("verbose"),
        DEBUG("debug"),
        INFO("info"),
        WARN("warn"),
        ERROR("error");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ALOG_LEVEL(String str) {
            this.value = str;
        }
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // X.AbstractC1151130fx6
    public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
        String value;
        String strOptString = XCollectionsKt.optString(xReadableMap, "tag", "");
        if (strOptString == null || StringsKt__StringsKt.isBlank(strOptString) || strOptString == null) {
            strOptString = "LUCKY_CAT_ALOG_FE";
        }
        String strOptString2 = XCollectionsKt.optString(xReadableMap, "level", "");
        if (strOptString2 != null && !StringsKt__StringsKt.isBlank(strOptString2) && strOptString2 != null) {
            value = strOptString2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(value, "(this as java.lang.String).toLowerCase()");
        } else {
            value = ALOG_LEVEL.DEBUG.getValue();
        }
        String strOptString3 = XCollectionsKt.optString(xReadableMap, "message", "");
        if (strOptString3 != null && !StringsKt__StringsKt.isBlank(strOptString3) && strOptString3 != null) {
            if (Intrinsics.areEqual(value, ALOG_LEVEL.VERBOSE.getValue())) {
                LuckyCatALogHelper.LJI.getClass();
                LuckyCatALogHelper.LIZ(2, strOptString, strOptString3);
            } else if (Intrinsics.areEqual(value, ALOG_LEVEL.DEBUG.getValue())) {
                C1160410gC4.LIZ(strOptString, strOptString3);
            } else if (Intrinsics.areEqual(value, ALOG_LEVEL.INFO.getValue())) {
                C1160410gC4.LIZJ(strOptString, strOptString3);
            } else if (Intrinsics.areEqual(value, ALOG_LEVEL.WARN.getValue())) {
                C1160410gC4.LIZLLL(strOptString, strOptString3);
            } else if (Intrinsics.areEqual(value, ALOG_LEVEL.ERROR.getValue())) {
                C1160410gC4.LIZIZ(strOptString, strOptString3);
            } else {
                C1160410gC4.LIZ(strOptString, strOptString3);
            }
            c1151110fx4.LIZ(1, new JSONObject(), "");
            return;
        }
        c1151110fx4.LIZ(0, new JSONObject(), "message is null");
    }
}
