package com.ss.android.ugc.aweme.lancet;

import X.C1267400iyd;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ApmNetMonitorOptAB;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class APMMonitorOpt {
    public static final Set<String> WILDCARD_CHAR_SET;

    static {
        HashSet hashSet = new HashSet();
        WILDCARD_CHAR_SET = hashSet;
        hashSet.add("\\");
        hashSet.add("^");
        hashSet.add("$");
        hashSet.add("+");
        hashSet.add("*");
        hashSet.add(".");
        hashSet.add("?");
        hashSet.add("!");
        hashSet.add("{");
        hashSet.add("}");
        hashSet.add("(");
        hashSet.add(")");
        hashSet.add("[");
        hashSet.add("]");
        hashSet.add("|");
        hashSet.add("?<!");
    }

    public static boolean hasWildcardChar(String str) {
        Iterator<String> it = WILDCARD_CHAR_SET.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static List<String> parseMapList(JSONObject jSONObject, String str) {
        if (TextUtils.equals("api_allow_list", str) && ApmNetMonitorOptAB.LIZ()) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (C1267400iyd.LIZJ(jSONObjectOptJSONObject)) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectOptJSONObject.optInt(next) == 1 && !hasWildcardChar(next)) {
                        arrayList.add(next);
                    }
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.apm1", "pamali", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return (List) Origin.call();
    }

    public static List<Pattern> parseMapPatterns(JSONObject jSONObject, String str) {
        if (TextUtils.equals("api_allow_list", str) && ApmNetMonitorOptAB.LIZ()) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (C1267400iyd.LIZJ(jSONObjectOptJSONObject)) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectOptJSONObject.optInt(next) == 1 && hasWildcardChar(next)) {
                        String strTrim = next.trim();
                        if (!strTrim.startsWith("^/") && (!strTrim.startsWith("^") || strTrim.startsWith("^http"))) {
                            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strTrim));
                        }
                    }
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.apm1", "pamapat6", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return (List) Origin.call();
    }
}
