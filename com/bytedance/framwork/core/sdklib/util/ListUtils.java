package com.bytedance.framwork.core.sdklib.util;

import X.C1267400iyd;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ListUtils {

    public interface ComparableDiffType<A, B> {
        boolean equals(A a, B b);
    }

    public static boolean isEmpty(List<?> list) {
        if (list != null && list.size() != 0) {
            return false;
        }
        return true;
    }

    public static List<String> parseList(JSONObject jSONObject, String str) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(string);
                    }
                }
                return arrayList;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.uti.ListUtils", "parseList", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static List<String> parseMapList(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (C1267400iyd.LIZJ(jSONObjectOptJSONObject)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optInt(next) == 1) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.uti.ListUtils", "pamali", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static List<Pattern> parseMapPatterns(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (C1267400iyd.LIZJ(jSONObjectOptJSONObject)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optInt(next) == 1) {
                    arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(next));
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.uti.ListUtils", "pamapat6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static List<Pattern> parsePatterns(JSONObject jSONObject, String str) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(string));
                    }
                }
                return arrayList;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.uti.ListUtils", "parsePatterns", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static <L, O> boolean removeAll(Collection<L> collection, O o, ComparableDiffType<? super L, O> comparableDiffType) {
        Iterator<L> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (comparableDiffType.equals(it.next(), o)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }
}
