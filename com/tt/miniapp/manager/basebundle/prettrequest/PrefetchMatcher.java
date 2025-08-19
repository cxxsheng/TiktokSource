package com.tt.miniapp.manager.basebundle.prettrequest;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.StringUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PrefetchMatcher {
    public static final PrefetchMatcher INSTANCE = new PrefetchMatcher();

    /* JADX WARN: Multi-variable type inference failed */
    private final HashMap<String, String> getQueryMapFromList(List<String> list) {
        HashMap<String, String> map = new HashMap<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                map.put(listSplit$default.get(0), listSplit$default.get(1));
            }
        }
        return map;
    }

    private final HashSet<String> cookieToSet(String str) {
        int i;
        boolean z;
        HashSet<String> hashSet = new HashSet<>();
        for (String str2 : (String[]) new Regex(";").split(str, 0).toArray(new String[0])) {
            int length = str2.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str2.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else if (z) {
                    length--;
                }
            }
            hashSet.add(str2.subSequence(i2, length + 1).toString());
        }
        return hashSet;
    }

    private final boolean isAppendHostCookieMatched(PrefetchRule prefetchRule, RequestTask requestTask) {
        if (prefetchRule.appendHostCookie() == requestTask.getExtraParam().appendHostCookie) {
            return true;
        }
        return false;
    }

    private final PrefetchDetail buildQueryPrefetchDetail(HashMap<String, String> map, HashMap<String, String> map2) {
        PrefetchDetail prefetchDetail = PrefetchDetail.DIFF_QUERY;
        JsonUtils.Companion companion = JsonUtils.Companion;
        prefetchDetail.setConfigurationValue(companion.safeToJsonObj(map));
        prefetchDetail.setActualValue(companion.safeToJsonObj(map2));
        return prefetchDetail;
    }

    private final boolean isResponseTypeMatched(PrefetchRule prefetchRule, RequestTask requestTask) {
        String responseType = prefetchRule.getResponseType();
        String str = requestTask.responseType;
        if (str == null) {
            return Intrinsics.areEqual("text", responseType);
        }
        return Intrinsics.areEqual(responseType, str);
    }

    private final boolean isValueMatched(String str, String str2) {
        if (Intrinsics.areEqual(str, str2)) {
            return true;
        }
        if (str != null && str2 != null) {
            return isJsonMatched(Uri.decode(str), Uri.decode(str2));
        }
        return false;
    }

    private final String getValueIgnoreCase(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (StringsKt__StringsJVMKt.equals(str, key, true)) {
                return value;
            }
        }
        return null;
    }

    private final boolean isDataMatched(PrefetchRule prefetchRule, RequestTask requestTask) {
        HashSet<String> requiredDataKeys = prefetchRule.getRequiredDataKeys();
        String data = prefetchRule.getData();
        String str = requestTask.data;
        if (requiredDataKeys.isEmpty()) {
            return isValueMatched(data, str);
        }
        if (data != null && str != null) {
            if (TextUtils.equals(data, str)) {
                return true;
            }
            return isDataFieldMatch(data, str, requiredDataKeys);
        }
        return false;
    }

    private final boolean isJsonMatched(String str, String str2) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        try {
            JsonParser jsonParser = new JsonParser();
            jsonElement = jsonParser.parse(str);
            jsonElement2 = jsonParser.parse(str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.man.bas3.pre5.pre88", "isjmat4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if ((jsonElement instanceof JsonObject) && (jsonElement2 instanceof JsonObject)) {
            return Intrinsics.areEqual(jsonElement, jsonElement2);
        }
        if ((jsonElement instanceof JsonArray) && (jsonElement2 instanceof JsonArray)) {
            return Intrinsics.areEqual(jsonElement, jsonElement2);
        }
        return false;
    }

    private final boolean matchCookieKeyValuePair(String str, String str2) {
        if (Objects.equals(str, str2)) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        Map<String, String> cookieStringToMap = StringUtils.parseCookieStringToMap(str);
        Intrinsics.checkNotNullExpressionValue(cookieStringToMap, "parseCookieStringToMap(s1)");
        Map<String, String> cookieStringToMap2 = StringUtils.parseCookieStringToMap(str2);
        Intrinsics.checkNotNullExpressionValue(cookieStringToMap2, "parseCookieStringToMap(s2)");
        if (cookieStringToMap.size() == cookieStringToMap2.size()) {
            if (cookieStringToMap.isEmpty()) {
                return true;
            }
            for (Map.Entry<String, String> entry : cookieStringToMap.entrySet()) {
                if (!Objects.equals(entry.getValue(), cookieStringToMap2.get(entry.getKey()))) {
                }
            }
            return true;
        }
        return false;
    }

    private final boolean isHeaderMatched(PrefetchRule prefetchRule, RequestTask requestTask) {
        HashSet hashSet;
        Map<String, String> map = requestTask.headers;
        Intrinsics.checkNotNullExpressionValue(map, "requestTask.headers");
        Map<String, String> headers = prefetchRule.getHeaders();
        HashSet<String> requiredHeaderKeys = prefetchRule.getRequiredHeaderKeys();
        if (requiredHeaderKeys.isEmpty()) {
            if (headers.size() != map.size()) {
                return false;
            }
            hashSet = new HashSet(headers.keySet());
        } else {
            hashSet = new HashSet(requiredHeaderKeys);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String key = (String) it.next();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            String valueIgnoreCase = getValueIgnoreCase(headers, key);
            String valueIgnoreCase2 = getValueIgnoreCase(map, key);
            if (StringsKt__StringsJVMKt.equals("Cookie", key, true)) {
                if (!matchCookieKeyValuePair(valueIgnoreCase, valueIgnoreCase2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#isHeaderMatched [fail] key=");
                    sb.append(key);
                    sb.append(" prefetchValue=");
                    sb.append(valueIgnoreCase);
                    sb.append(" requestValue=");
                    sb.append(valueIgnoreCase2);
                    BdpLogger.i("PrefetchMatcher", StringBuilderCache.release(sb));
                    return false;
                }
            } else if (!Objects.equals(valueIgnoreCase, valueIgnoreCase2) && (!prefetchRule.getFuzzyMatchingHeaderKeys().contains(key) || !isValueFuzzyMatched(valueIgnoreCase, valueIgnoreCase2, prefetchRule.getErrorRange()))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#isHeaderMatched [fail] key=");
                sb2.append(key);
                sb2.append(" prefetchValue=");
                sb2.append(valueIgnoreCase);
                sb2.append(" requestValue=");
                sb2.append(valueIgnoreCase2);
                BdpLogger.i("PrefetchMatcher", StringBuilderCache.release(sb2));
                return false;
            }
        }
        return true;
    }

    public final PrefetchDetail isMatched(PrefetchRule prefetchRule, RequestTask requestTask) {
        Intrinsics.checkNotNullParameter(prefetchRule, "prefetchRule");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        PrefetchDetail prefetchDetailIsUrlMatched = isUrlMatched(prefetchRule, requestTask);
        if (!prefetchDetailIsUrlMatched.isSuccess()) {
            return prefetchDetailIsUrlMatched;
        }
        if (!StringsKt__StringsJVMKt.equals(prefetchRule.getMethod(), requestTask.method, true)) {
            PrefetchDetail prefetchDetail = PrefetchDetail.DIFF_METHOD;
            prefetchDetail.setConfigurationValue(prefetchRule.getMethod());
            prefetchDetail.setActualValue(requestTask.method);
            return prefetchDetail;
        }
        if (!StringsKt__StringsJVMKt.equals("GET", requestTask.method, true) && !isDataMatched(prefetchRule, requestTask)) {
            PrefetchDetail prefetchDetail2 = PrefetchDetail.DIFF_DATA;
            prefetchDetail2.setConfigurationValue(prefetchRule.getData());
            prefetchDetail2.setActualValue(requestTask.data);
            return prefetchDetail2;
        }
        if (!isAppendHostCookieMatched(prefetchRule, requestTask)) {
            PrefetchDetail prefetchDetail3 = PrefetchDetail.DIFF_COOKIE;
            prefetchDetail3.setConfigurationValue(Boolean.valueOf(prefetchRule.appendHostCookie()));
            prefetchDetail3.setActualValue(Boolean.valueOf(requestTask.getExtraParam().appendHostCookie));
            return prefetchDetail3;
        }
        if (!isHeaderMatched(prefetchRule, requestTask)) {
            PrefetchDetail prefetchDetail4 = PrefetchDetail.DIFF_HEADER;
            JsonUtils.Companion companion = JsonUtils.Companion;
            prefetchDetail4.setConfigurationValue(companion.safeToJsonObj(prefetchRule.getHeaders()));
            Map<String, String> map = requestTask.headers;
            Intrinsics.checkNotNullExpressionValue(map, "requestTask.headers");
            prefetchDetail4.setActualValue(companion.safeToJsonObj(map));
            return prefetchDetail4;
        }
        if (!isResponseTypeMatched(prefetchRule, requestTask)) {
            PrefetchDetail prefetchDetail5 = PrefetchDetail.DIFF_RESPONSE_TYPE;
            prefetchDetail5.setConfigurationValue(prefetchRule.getResponseType());
            prefetchDetail5.setActualValue(requestTask.responseType);
            return prefetchDetail5;
        }
        return PrefetchDetail.SUCCESS;
    }

    private final PrefetchDetail isUrlMatched(PrefetchRule prefetchRule, RequestTask requestTask) {
        List<String> listEmptyList;
        List<String> listEmptyList2;
        if (Intrinsics.areEqual(prefetchRule.getUrl(), requestTask.url)) {
            return PrefetchDetail.SUCCESS;
        }
        Uri uri = Uri.parse(prefetchRule.getUrl());
        Uri uri2 = Uri.parse(requestTask.url);
        if (!Intrinsics.areEqual(uri.getHost(), uri2.getHost())) {
            PrefetchDetail prefetchDetail = PrefetchDetail.DIFF_HOST;
            prefetchDetail.setConfigurationValue(uri.getHost());
            prefetchDetail.setActualValue(uri2.getHost());
            return prefetchDetail;
        }
        if (!Intrinsics.areEqual(uri.getPath(), uri2.getPath())) {
            PrefetchDetail prefetchDetail2 = PrefetchDetail.DIFF_PATH;
            prefetchDetail2.setConfigurationValue(uri.getPath());
            prefetchDetail2.setActualValue(uri2.getPath());
            return prefetchDetail2;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null || (listEmptyList = new Regex("&").split(encodedQuery, 0)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        HashMap<String, String> queryMapFromList = getQueryMapFromList(listEmptyList);
        String encodedQuery2 = uri2.getEncodedQuery();
        if (encodedQuery2 == null || (listEmptyList2 = new Regex("&").split(encodedQuery2, 0)) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        HashMap<String, String> queryMapFromList2 = getQueryMapFromList(listEmptyList2);
        HashSet hashSet = new HashSet();
        if (prefetchRule.getRequiredQueryKeys().isEmpty()) {
            if (queryMapFromList.size() != queryMapFromList2.size()) {
                return buildQueryPrefetchDetail(queryMapFromList, queryMapFromList2);
            }
            hashSet.addAll(queryMapFromList.keySet());
        } else {
            hashSet.addAll(prefetchRule.getRequiredQueryKeys());
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!Objects.equals(queryMapFromList.get(next), queryMapFromList2.get(next))) {
                if (prefetchRule.getFuzzyMatchingQueryKeys().contains(next)) {
                    if (!isValueFuzzyMatched(queryMapFromList.get(next), queryMapFromList2.get(next), prefetchRule.getErrorRange())) {
                        return buildQueryPrefetchDetail(queryMapFromList, queryMapFromList2);
                    }
                } else if (!isValueMatched(queryMapFromList.get(next), queryMapFromList2.get(next))) {
                    return buildQueryPrefetchDetail(queryMapFromList, queryMapFromList2);
                }
            }
        }
        return PrefetchDetail.SUCCESS;
    }

    private final boolean isValueFuzzyMatched(String str, String str2, double d) {
        Double doubleOrNull;
        if (Intrinsics.areEqual(str, str2)) {
            return true;
        }
        Double doubleOrNull2 = null;
        if (str != null) {
            doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str);
        } else {
            doubleOrNull = null;
        }
        if (str2 != null) {
            doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str2);
        }
        if (doubleOrNull != null && doubleOrNull2 != null && Math.abs(doubleOrNull.doubleValue() - doubleOrNull2.doubleValue()) <= d) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isDataFieldMatch(String str, String str2, Set<String> set) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            for (String str3 : set) {
                if (!JsonFieldUtils.deepEquals(jSONObject, jSONObject2, StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"."}, false, 0, 6, (Object) null))) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("#isDataMatch curRule(");
                        sb.append(str3);
                        sb.append(") mismatch");
                        BdpLogger.i("PrefetchMatcher", StringBuilderCache.release(sb));
                    }
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.man.bas3.pre5.pre88", "isdfiemat", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#isDataMatch mismatch ruleJo=");
            sb2.append(str);
            sb2.append(" taskJo=");
            sb2.append(str2);
            sb2.append(" keys=");
            sb2.append(set);
            BdpLogger.e("PrefetchMatcher", StringBuilderCache.release(sb2), th);
            return false;
        }
    }
}
