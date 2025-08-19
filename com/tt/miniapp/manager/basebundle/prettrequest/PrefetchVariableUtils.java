package com.tt.miniapp.manager.basebundle.prettrequest;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class PrefetchVariableUtils {
    public static final PrefetchVariableUtils INSTANCE = new PrefetchVariableUtils();

    public final String formatKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("${");
        sb.append(key);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> formatKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "set");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(INSTANCE.formatKey(it.next()));
        }
        return linkedHashSet;
    }

    public final boolean hasVariable(String str) {
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "${", false, 2, (Object) null)) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\$\\{([^}]*)\\}").matcher(str).find();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre20", "havar", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("PrefetchVariableUtils", e);
            }
        }
        return false;
    }

    public final boolean hasVariableBeforePath(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.buildUpon().clearQuery().path("/").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.buildUpon()\n        …              .toString()");
        return hasVariable(string);
    }

    public final boolean hasVariableInHeader(Map<String, String> header) {
        Intrinsics.checkNotNullParameter(header, "header");
        Iterator<String> it = header.values().iterator();
        while (it.hasNext()) {
            if (hasVariable(it.next())) {
                return true;
            }
        }
        return false;
    }

    public final Map<String, String> formatKeys(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            linkedHashMap.put(INSTANCE.formatKey(key), entry.getValue());
        }
        return linkedHashMap;
    }

    public final boolean hasVariableBeforePath(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            return hasVariableBeforePath(uri);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre20", "havarbepat", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final String replaceVariableIfNecessary(String str, Map<String, String> map, boolean z) {
        String value = str;
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt__StringsKt.contains$default((CharSequence) value, (CharSequence) "${", false, 2, (Object) null) && map != null) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\$\\{([^}]*)\\}").matcher(value);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (matcher.find()) {
                    String target = matcher.group();
                    if (!linkedHashSet.contains(target)) {
                        Intrinsics.checkNotNullExpressionValue(target, "target");
                        linkedHashSet.add(target);
                        String strEncode = map.get(target);
                        if (strEncode != null && (!z || UrlEncoderUtils.hasUrlEncoded(strEncode) || (strEncode = Uri.encode(strEncode)) != null)) {
                            value = StringsKt__StringsJVMKt.replace$default(value, target, strEncode, false, 4, (Object) null);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre20", "repvarifnec", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("PrefetchVariableUtils", e);
            }
        }
        return value;
    }

    @JvmStatic
    public static final void replaceVariableForHeader(Map<String, String> header, Map<String, String> variableMap, Set<String> fuzzyMatchingVariableKeys, HashSet<String> fuzzyMatchingHeaderKeys) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(variableMap, "variableMap");
        Intrinsics.checkNotNullParameter(fuzzyMatchingVariableKeys, "fuzzyMatchingVariableKeys");
        Intrinsics.checkNotNullParameter(fuzzyMatchingHeaderKeys, "fuzzyMatchingHeaderKeys");
        INSTANCE.replaceVariable(header, variableMap, fuzzyMatchingVariableKeys, fuzzyMatchingHeaderKeys, false);
    }

    @JvmStatic
    public static final String replaceVariableForUrl(String url, Map<String, String> variableMap, Set<String> fuzzyMatchingVariableKeys, HashSet<String> fuzzyMatchingQueryKeys) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(variableMap, "variableMap");
        Intrinsics.checkNotNullParameter(fuzzyMatchingVariableKeys, "fuzzyMatchingVariableKeys");
        Intrinsics.checkNotNullParameter(fuzzyMatchingQueryKeys, "fuzzyMatchingQueryKeys");
        try {
            Uri uri = Uri.parse(url);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            String path = uri.getPath();
            if (path != null) {
                builderBuildUpon.encodedPath(INSTANCE.replaceVariableIfNecessary(path, variableMap, true));
            }
            String query = uri.getQuery();
            if (query != null) {
                int i = 0;
                String[] strArr = (String[]) new Regex("&").split(query, 0).toArray(new String[0]);
                HashMap map = new HashMap();
                for (String str : strArr) {
                    String[] strArr2 = (String[]) new Regex("=").split(str, 0).toArray(new String[0]);
                    if (strArr2.length >= 2) {
                        map.put(strArr2[0], strArr2[1]);
                    }
                }
                INSTANCE.replaceVariable(map, variableMap, fuzzyMatchingVariableKeys, fuzzyMatchingQueryKeys, true);
                StringBuffer stringBuffer = new StringBuffer();
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    stringBuffer.append(str2);
                    stringBuffer.append("=");
                    stringBuffer.append(str3);
                    if (i != map.size() - 1) {
                        stringBuffer.append("&");
                    }
                    i++;
                }
                builderBuildUpon.encodedQuery(stringBuffer.toString());
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n            val uri = …ld().toString()\n        }");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.man.bas3.pre5.pre20", "repvarfour", "java/lang/Throwable", ProfileManager.VERSION);
            return url;
        }
    }

    private final void replaceVariable(Map<String, String> map, Map<String, String> map2, Set<String> set, HashSet<String> hashSet, boolean z) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (map2.containsKey(value)) {
                if (CollectionsKt___CollectionsKt.contains(set, value)) {
                    hashSet.add(key);
                }
                String strEncode = map2.get(value);
                if (strEncode != null && (!z || UrlEncoderUtils.hasUrlEncoded(strEncode) || (strEncode = Uri.encode(strEncode)) != null)) {
                    map.put(key, strEncode);
                }
            }
        }
    }
}
