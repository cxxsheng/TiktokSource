package com.bytedance.android.ug.legacy.deeplink;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DeeplinkUtilsKt {
    public static final String LIZ(Map<String, ? extends Object> map, String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void put(Bundle bundle, String key, T t2) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (t2 != 0) {
            if (t2 instanceof Boolean) {
                bundle.putBoolean(key, ((Boolean) t2).booleanValue());
                return;
            }
            if (t2 instanceof String) {
                bundle.putString(key, (String) t2);
                return;
            }
            if (t2 instanceof Integer) {
                bundle.putInt(key, ((Number) t2).intValue());
                return;
            }
            if (t2 instanceof Short) {
                bundle.putShort(key, ((Number) t2).shortValue());
                return;
            }
            if (t2 instanceof Long) {
                bundle.putLong(key, ((Number) t2).longValue());
                return;
            }
            if (t2 instanceof Byte) {
                bundle.putByte(key, ((Number) t2).byteValue());
                return;
            }
            if (t2 instanceof byte[]) {
                bundle.putByteArray(key, (byte[]) t2);
                return;
            }
            if (t2 instanceof Character) {
                bundle.putChar(key, ((Character) t2).charValue());
                return;
            }
            if (t2 instanceof char[]) {
                bundle.putCharArray(key, (char[]) t2);
            } else if (t2 instanceof CharSequence) {
                bundle.putCharSequence(key, (CharSequence) t2);
            } else {
                if (!(t2 instanceof Float)) {
                    return;
                }
                bundle.putFloat(key, ((Number) t2).floatValue());
            }
        }
    }
}
