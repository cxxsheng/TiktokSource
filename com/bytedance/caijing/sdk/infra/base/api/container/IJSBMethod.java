package com.bytedance.caijing.sdk.infra.base.api.container;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IJSBMethod {

    public static final class DefaultImpls {
        public static boolean canRunInBackground(IJSBMethod iJSBMethod) {
            return false;
        }

        public static void release(IJSBMethod iJSBMethod) {
        }
    }

    boolean canRunInBackground();

    String getName();

    void handle(Context context, JSONObject jSONObject, IJSBCallback iJSBCallback);

    <T> void putDependency(Class<T> cls, T t2);

    void release();
}
