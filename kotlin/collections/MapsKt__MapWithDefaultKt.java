package kotlin.collections;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class MapsKt__MapWithDefaultKt {
    public static <K, V> Map<K, V> withDefault(Map<K, ? extends V> map, Function1<? super K, ? extends V> defaultValue) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (map instanceof MapWithDefault) {
            return withDefault(((MapWithDefault) map).getMap(), defaultValue);
        }
        return new MapWithDefaultImpl(map, defaultValue);
    }

    public static <K, V> Map<K, V> withDefaultMutable(Map<K, V> map, Function1<? super K, ? extends V> defaultValue) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (map instanceof MutableMapWithDefault) {
            return withDefaultMutable(((MutableMapWithDefault) map).getMap(), defaultValue);
        }
        return new MutableMapWithDefaultImpl(map, defaultValue);
    }

    public static <K, V> V getOrImplicitDefaultNullable(Map<K, ? extends V> map, K k) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map instanceof MapWithDefault) {
            return (V) ((MapWithDefault) map).getOrImplicitDefault(k);
        }
        V v = map.get(k);
        if (v == null && !map.containsKey(k)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key ");
            sb.append(k);
            sb.append(" is missing in the map.");
            throw new NoSuchElementException(StringBuilderCache.release(sb));
        }
        return v;
    }
}
