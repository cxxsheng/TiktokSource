package com.bytedance.ies.abmock.datacenter.interceptor;

import com.google.gson.JsonElement;

/* loaded from: classes.dex */
public interface PreABMockInterceptor {

    /* renamed from: com.bytedance.ies.abmock.datacenter.interceptor.PreABMockInterceptor$-CC, reason: invalid class name */
    /* loaded from: classes33.dex */
    public final /* synthetic */ class CC {
        public static int $default$getPriority(PreABMockInterceptor preABMockInterceptor) {
            return 100;
        }
    }

    <T> T LIZ(String str, JsonElement jsonElement, Class<T> cls);

    int getPriority();

    boolean shouldIntercept(String str);
}
