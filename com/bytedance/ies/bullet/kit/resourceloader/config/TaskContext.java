package com.bytedance.ies.bullet.kit.resourceloader.config;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TaskContext {
    public static final Companion Companion = new Companion();
    public final ConcurrentHashMap<Class<?>, Object> LIZ = new ConcurrentHashMap<>();

    public final <T> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) this.LIZ.get(clazz);
        if (t2 == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }

    public static final class Companion {
        @JvmStatic
        public final TaskContext from(Map<Class<?>, ? extends Object> map) {
            TaskContext taskContext = new TaskContext();
            if (map != null) {
                for (Map.Entry<Class<?>, ? extends Object> entry : map.entrySet()) {
                    Class<?> clazz = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    if (value != null) {
                        taskContext.LIZ.put(clazz, value);
                    }
                }
            }
            return taskContext;
        }
    }
}
