package com.bytedance.unisus.unicorn;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public interface Serializer {
    void value(double d);

    void value(int i);

    void value(Object obj);

    void value(String str);

    void value(Map<?, ?> map);

    void value(Function1<? super ObjectSerializer, Unit> function1);

    void value(boolean z);

    void value(byte[] bArr);

    void value(double[] dArr);

    void value(Object[] objArr);

    void value(boolean[] zArr);

    void valueNull();

    public static final class DefaultImpls {
        public static void value(Serializer serializer, Object obj) {
            if (obj == null) {
                serializer.valueNull();
                return;
            }
            if (obj instanceof Boolean) {
                serializer.value(((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof Byte) {
                serializer.value((int) ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof Short) {
                serializer.value((int) ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Integer) {
                serializer.value(((Number) obj).intValue());
                return;
            }
            if (obj instanceof Float) {
                serializer.value(((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                serializer.value(((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                serializer.value(((Number) obj).longValue());
                return;
            }
            if (obj instanceof Number) {
                serializer.value(((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Character) {
                serializer.value(String.valueOf(obj));
                return;
            }
            if (obj instanceof String) {
                serializer.value((String) obj);
                return;
            }
            if (obj instanceof double[]) {
                serializer.value((double[]) obj);
                return;
            }
            if (obj instanceof boolean[]) {
                serializer.value((boolean[]) obj);
                return;
            }
            if (obj instanceof byte[]) {
                serializer.value((byte[]) obj);
                return;
            }
            if (obj instanceof Object[]) {
                serializer.value((Object[]) obj);
            } else {
                if (obj instanceof Map) {
                    serializer.value((Map<?, ?>) obj);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unsupport value type ");
                sb.append(obj);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
    }
}
