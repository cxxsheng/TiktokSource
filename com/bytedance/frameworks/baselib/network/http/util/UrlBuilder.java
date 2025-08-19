package com.bytedance.frameworks.baselib.network.http.util;

import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class UrlBuilder {
    public final Map<String, List<String>> mParamMap;
    public String mUrl;

    public Map<String, List<String>> getParamsWithValueList() {
        return this.mParamMap;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public String toString() {
        return build();
    }

    public UrlBuilder() {
        this.mParamMap = new LinkedHashMap();
        this.mUrl = null;
    }

    public String build() {
        if (this.mParamMap.isEmpty()) {
            return this.mUrl;
        }
        String str = UrlUtils.format(this.mParamMap, "UTF-8");
        String str2 = this.mUrl;
        if (str2 != null && str2.length() != 0) {
            if (this.mUrl.indexOf(63) >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mUrl);
                sb.append("&");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.mUrl);
            sb2.append("?");
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }

    public Map<String, String> getParams() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, List<String>> map = this.mParamMap;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, List<String>> entry : this.mParamMap.entrySet()) {
                String key = entry.getKey();
                if (!StringUtils.isEmpty(key)) {
                    List<String> value = entry.getValue();
                    if (value != null && value.size() > 0) {
                        str = value.get(0);
                    } else {
                        str = "";
                    }
                    linkedHashMap.put(key, str);
                }
            }
        }
        return linkedHashMap;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public UrlBuilder(String str) {
        this.mParamMap = new LinkedHashMap();
        this.mUrl = str;
    }

    public void addParam(String str, String str2) {
        List<String> linkedList = this.mParamMap.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(str2));
        this.mParamMap.put(str, linkedList);
    }

    public void addParam(String str, int i) {
        List<String> linkedList = this.mParamMap.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(i));
        this.mParamMap.put(str, linkedList);
    }

    public void addParam(String str, long j) {
        List<String> linkedList = this.mParamMap.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(j));
        this.mParamMap.put(str, linkedList);
    }

    public void addParam(String str, double d) {
        List<String> linkedList = this.mParamMap.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(d));
        this.mParamMap.put(str, linkedList);
    }
}
