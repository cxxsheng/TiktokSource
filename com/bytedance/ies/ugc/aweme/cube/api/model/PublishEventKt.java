package com.bytedance.ies.ugc.aweme.cube.api.model;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes38.dex */
public final class PublishEventKt {
    public static final Map<String, Object> getMap(Map<String, ? extends Object> map, String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        return (Map) obj;
    }

    public static final String getString(Map<String, ? extends Object> map, String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof Boolean)) {
            return null;
        }
        if (((Boolean) obj).booleanValue()) {
            return "true";
        }
        return "false";
    }

    public static final boolean getBoolean(Map<String, ? extends Object> map, String key, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (StringsKt__StringsJVMKt.equals(str, "true", true) || StringsKt__StringsJVMKt.equals(str, "yes", true)) {
                return true;
            }
            if (StringsKt__StringsJVMKt.equals(str, "false", true) || StringsKt__StringsJVMKt.equals(str, "no", true)) {
                return false;
            }
        }
        return z;
    }
}
