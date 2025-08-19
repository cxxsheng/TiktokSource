package com.bytedance.bdp.appbase.base.event;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BdpAppEventReportRules {
    public static String TAG = "BdpAppEventReportRules";
    public static Function0<JSONObject> configCallable;
    public static JSONObject sEventLogReportConfig;

    public static JSONObject getEventLogReportConfig() {
        JSONObject jSONObject = sEventLogReportConfig;
        if (jSONObject != null) {
            return jSONObject;
        }
        Function0<JSONObject> function0 = configCallable;
        if (function0 != null) {
            sEventLogReportConfig = function0.invoke();
        }
        return sEventLogReportConfig;
    }

    public static void setEventLogReportConfigCallable(Function0<JSONObject> function0) {
        configCallable = function0;
    }

    public static boolean isNeedReportAfterSample(JSONObject jSONObject) {
        if (jSONObject != null) {
            double dOptDouble = jSONObject.optDouble("sample_rate", 1.0d);
            if (0.0d >= dOptDouble || Math.random() >= dOptDouble) {
                return false;
            }
        }
        return true;
    }

    public static void setEventLogReportConfig(JSONObject jSONObject) {
        sEventLogReportConfig = jSONObject;
        BdpLogger.i(TAG, "setEventLogReportConfig", jSONObject);
    }

    public static boolean patternMatches(String str, CharSequence charSequence) {
        try {
            return Pattern.matches(str, charSequence);
        } catch (PatternSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ev.bdp119", "pat1mat2", "java/util/regex/PatternSyntaxException", ProfileManager.VERSION);
            return false;
        }
    }

    public static void processOnlyParams(JSONObject jSONObject, String str) {
        JSONArray jSONArrayNames = jSONObject.names();
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String strOptString = jSONArrayNames.optString(i);
            if (!patternMatches(str, strOptString)) {
                jSONObject.remove(strOptString);
            }
        }
    }

    public static void processRemoveParams(JSONObject jSONObject, String str) {
        JSONArray jSONArrayNames = jSONObject.names();
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String strOptString = jSONArrayNames.optString(i);
            if (patternMatches(str, strOptString)) {
                jSONObject.remove(strOptString);
            }
        }
    }

    public static boolean check(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject eventLogReportConfig = getEventLogReportConfig();
        if (eventLogReportConfig != null && !TextUtils.isEmpty(str) && jSONObject != null && (jSONArrayOptJSONArray = eventLogReportConfig.optJSONArray("rules")) != null) {
            int i = 0;
            while (true) {
                if (i >= jSONArrayOptJSONArray.length()) {
                    break;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null && ruleMatch(jSONObjectOptJSONObject2, str, jSONObject) && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("actions")) != null) {
                    if (!isNeedReportAfterSample(jSONObjectOptJSONObject)) {
                        return false;
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("remove_params");
                    String strOptString2 = jSONObjectOptJSONObject.optString("only_params");
                    if (!TextUtils.isEmpty(strOptString)) {
                        processRemoveParams(jSONObject, strOptString);
                    } else if (!TextUtils.isEmpty(strOptString2)) {
                        processOnlyParams(jSONObject, strOptString2);
                    }
                } else {
                    i++;
                }
            }
        }
        return true;
    }

    public static boolean ruleMatch(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString = jSONObject.optString("event_name_pattern");
        if (!TextUtils.isEmpty(strOptString)) {
            boolean zPatternMatches = patternMatches(strOptString, str);
            if (zPatternMatches && (jSONObjectOptJSONObject = jSONObject.optJSONObject("event_params_pattern")) != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString2 = jSONObjectOptJSONObject.optString(next);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        String strOptString3 = jSONObject2.optString(next);
                        if (!TextUtils.isEmpty(strOptString3)) {
                            zPatternMatches = patternMatches(strOptString2, strOptString3);
                            if (!zPatternMatches) {
                                break;
                            }
                        }
                    }
                }
            }
            return zPatternMatches;
        }
        return false;
    }
}
