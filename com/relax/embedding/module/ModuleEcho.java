package com.relax.embedding.module;

import com.bytedance.memoryx.StringBuilderCache;
import com.relax.embedding.InvokeMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes2.dex */
public class ModuleEcho {
    @InvokeMethod
    public static void echo(String str, Object obj, NativeModuleCallback nativeModuleCallback) {
        nativeModuleCallback.onSucceeded(obj);
    }

    @InvokeMethod
    public static void repeat(String str, Object obj, NativeModuleCallback nativeModuleCallback) {
        if (!(obj instanceof Map)) {
            nativeModuleCallback.onFailed(100, "input not an object");
            return;
        }
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (((String) entry.getKey()).equals(MiPushMessage.KEY_CONTENT)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getValue());
                sb.append(" ");
                sb.append(entry.getValue());
                nativeModuleCallback.onSucceeded(StringBuilderCache.release(sb));
                return;
            }
        }
        nativeModuleCallback.onFailed(102, "content empty");
    }
}
