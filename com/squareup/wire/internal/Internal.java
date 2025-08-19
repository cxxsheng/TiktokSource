package com.squareup.wire.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.wire.ProtoAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class Internal {
    public static int countNonNull(Object obj, Object obj2) {
        return (obj != null ? 1 : 0) + (obj2 == null ? 0 : 1);
    }

    public static int countNonNull(Object obj, Object obj2, Object obj3) {
        return (obj != null ? 1 : 0) + (obj2 != null ? 1 : 0) + (obj3 == null ? 0 : 1);
    }

    public static <K, V> Map<K, V> newMutableMap() {
        return new LinkedHashMap();
    }

    public static <T> List<T> newMutableList() {
        return new MutableOnWriteList(Collections.emptyList());
    }

    public static void checkElementsNotNull(List<?> list) {
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Element at index ");
                    sb.append(i);
                    sb.append(" is null");
                    throw new NullPointerException(StringBuilderCache.release(sb));
                }
            }
            return;
        }
        throw new NullPointerException("list == null");
    }

    public static void checkElementsNotNull(Map<?, ?> map) {
        if (map != null) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    if (entry.getValue() == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Value for key ");
                        sb.append(entry.getKey());
                        sb.append(" is null");
                        throw new NullPointerException(StringBuilderCache.release(sb));
                    }
                } else {
                    throw new NullPointerException("map.containsKey(null)");
                }
            }
            return;
        }
        throw new NullPointerException("map == null");
    }

    public static IllegalStateException missingRequiredFields(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        String str = "";
        for (int i = 0; i < length; i += 2) {
            if (objArr[i] == null) {
                if (sb.length() > 0) {
                    str = "s";
                }
                sb.append("\n  ");
                sb.append(objArr[i + 1]);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Required field");
        sb2.append(str);
        sb2.append(" not set:");
        sb2.append((Object) sb);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static <K, V> Map<K, V> copyOf(String str, Map<K, V> map) {
        if (map != null) {
            return new LinkedHashMap(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" == null");
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    public static <T> void redactElements(List<T> list, ProtoAdapter<T> protoAdapter) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.set(i, protoAdapter.redact(list.get(i)));
        }
    }

    public static <T> List<T> copyOf(String str, List<T> list) {
        if (list != null) {
            if (list != Collections.emptyList() && !(list instanceof ImmutableList)) {
                return new ArrayList(list);
            }
            return new MutableOnWriteList(list);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" == null");
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void redactElements(Map<?, T> map, ProtoAdapter<T> protoAdapter) {
        for (Map.Entry entry : map.entrySet()) {
            entry.setValue(protoAdapter.redact(entry.getValue()));
        }
    }

    public static <T> List<T> immutableCopyOf(String str, List<T> list) {
        if (list != null) {
            if (list instanceof MutableOnWriteList) {
                list = ((MutableOnWriteList) list).mutableList;
            }
            if (list != Collections.emptyList() && !(list instanceof ImmutableList)) {
                ImmutableList immutableList = new ImmutableList(list);
                if (!immutableList.contains(null)) {
                    return immutableList;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(".contains(null)");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return list;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" == null");
        throw new NullPointerException(StringBuilderCache.release(sb2));
    }

    public static <K, V> Map<K, V> immutableCopyOf(String str, Map<K, V> map) {
        if (map != null) {
            if (map.isEmpty()) {
                return Collections.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            if (!linkedHashMap.containsKey(null)) {
                if (!linkedHashMap.containsValue(null)) {
                    return Collections.unmodifiableMap(linkedHashMap);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(".containsValue(null)");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(".containsKey(null)");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(" == null");
        throw new NullPointerException(StringBuilderCache.release(sb3));
    }

    public static int countNonNull(Object obj, Object obj2, Object obj3, Object obj4, Object... objArr) {
        int i;
        if (obj != null) {
            i = 1;
        } else {
            i = 0;
        }
        if (obj2 != null) {
            i++;
        }
        if (obj3 != null) {
            i++;
        }
        if (obj4 != null) {
            i++;
        }
        for (Object obj5 : objArr) {
            if (obj5 != null) {
                i++;
            }
        }
        return i;
    }
}
