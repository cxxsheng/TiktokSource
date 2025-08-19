package com.bytedance.im.core.internal.task_manage.task_checker;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class KvTaskExistChecker<K, V> {
    public final Map<K, V> LIZ = new ConcurrentHashMap();
}
