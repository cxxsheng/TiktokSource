package com.facebook.net;

import com.bytedance.common.utility.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class TTCallerContext {
    public final Map<String, String> extraMap;
    public Object mExtr;
    public final HashMap<String, Integer> mUrlIndex;

    public Object getExtrObject() {
        return this.mExtr;
    }

    public Map<String, String> getExtraMap() {
        return this.extraMap;
    }

    public TTCallerContext() {
        this.mUrlIndex = new HashMap<>();
        this.extraMap = new HashMap();
    }

    public void setExtrObject(Object obj) {
        this.mExtr = obj;
    }

    public TTCallerContext(Map<String, String> map) {
        this.mUrlIndex = new HashMap<>();
        this.extraMap = map;
    }

    public String getExtra(String str) {
        return this.extraMap.get(str);
    }

    public int getUrlIndex(String str) {
        if (StringUtils.isEmpty(str) || !this.mUrlIndex.containsKey(str)) {
            return -1;
        }
        return this.mUrlIndex.get(str).intValue();
    }

    public TTCallerContext addExtra(String str, String str2) {
        this.extraMap.put(str, str2);
        return this;
    }

    public void setUrlIndex(String str, int i) {
        if (!StringUtils.isEmpty(str) && i > 0) {
            this.mUrlIndex.put(str, Integer.valueOf(i));
        }
    }
}
