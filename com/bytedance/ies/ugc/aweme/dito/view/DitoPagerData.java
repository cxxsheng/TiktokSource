package com.bytedance.ies.ugc.aweme.dito.view;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes32.dex */
public final class DitoPagerData implements Serializable {
    public final Map<String, Object> biz_query;
    public final String page_id;
    public final String page_key;
    public final Map<String, String> template;

    public final Map<String, Object> getBiz_query() {
        return this.biz_query;
    }

    public final String getPage_id() {
        return this.page_id;
    }

    public final String getPage_key() {
        return this.page_key;
    }

    public final Map<String, String> getTemplate() {
        return this.template;
    }

    public DitoPagerData() {
        this(null, null, null, null);
    }

    public DitoPagerData(String str, String str2, Map<String, String> map, Map<String, ? extends Object> map2) {
        this.page_key = str;
        this.page_id = str2;
        this.template = map;
        this.biz_query = map2;
    }
}
