package com.bytedance.multi.rpc.annotation;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class HttpMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HttpMethod[] $VALUES;
    public static final HttpMethod FORM;
    public static final HttpMethod GET;
    public static final HttpMethod POST;
    public static final HttpMethod UNKNOWN;
    public final String va;

    public static EnumEntries<HttpMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getVa() {
        return this.va;
    }

    public static HttpMethod[] values() {
        return (HttpMethod[]) $VALUES.clone();
    }

    static {
        HttpMethod httpMethod = new HttpMethod("GET", 0, FetchV3Method.METHOD_GET);
        GET = httpMethod;
        HttpMethod httpMethod2 = new HttpMethod("POST", 1, "post");
        POST = httpMethod2;
        HttpMethod httpMethod3 = new HttpMethod("FORM", 2, "form");
        FORM = httpMethod3;
        HttpMethod httpMethod4 = new HttpMethod("UNKNOWN", 3, "unknown");
        UNKNOWN = httpMethod4;
        HttpMethod[] httpMethodArr = {httpMethod, httpMethod2, httpMethod3, httpMethod4};
        $VALUES = httpMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(httpMethodArr);
    }

    public static HttpMethod valueOf(String str) {
        return (HttpMethod) Enum.valueOf(HttpMethod.class, str);
    }

    public HttpMethod(String str, int i, String str2) {
        this.va = str2;
    }
}
