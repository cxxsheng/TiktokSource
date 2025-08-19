package com.bytedance.minigame.merge.appbase.helper;

import X.C485420Iu1;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SettingsHelper {
    public static final SettingsHelper INSTANCE = new SettingsHelper();

    public final String getHostSettingsScene(String innerLaunchFrom) {
        Intrinsics.checkNotNullParameter(innerLaunchFrom, "innerLaunchFrom");
        return getSdkSettingsScene(innerLaunchFrom);
    }

    public final String getSdkSettingsScene(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        if (str != null && str.length() != 0) {
            HostAppInfoUtil.getHostApplication();
            JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
            if (jSONObjectLJIIIIZZ == null || (jSONObjectOptJSONObject = jSONObjectLJIIIIZZ.optJSONObject("bdp_navigate_scene")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("scene_list")) == null || (strOptString = jSONObjectOptJSONObject2.optString(str)) == null || strOptString.length() == 0) {
                return getDefaultScene(str);
            }
            return strOptString;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getDefaultScene(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -347213829) {
            if (iHashCode != 100341501) {
                if (iHashCode == 1557106716 && str.equals("desktop")) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    callScope.getCallResult().value = "021020";
                    callScope.setHasMatched(true);
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = "991020";
                    }
                    return (String) callScope.getCallResult().value;
                }
                return "";
            }
            if (str.equals("in_mp")) {
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope2.getCallResult().value = "021009";
                callScope2.setHasMatched(true);
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = "991009";
                }
                return (String) callScope2.getCallResult().value;
            }
            return "";
        }
        if (str.equals("back_mp")) {
            CallScope callScope3 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope3.getCallResult().value = "021010";
            callScope3.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope3.getHasMatched()) {
                callScope3.getCallResult().value = "991010";
            }
            return (String) callScope3.getCallResult().value;
        }
        return "";
    }
}
