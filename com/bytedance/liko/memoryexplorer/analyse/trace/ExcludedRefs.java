package com.bytedance.liko.memoryexplorer.analyse.trace;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public final class ExcludedRefs implements Serializable {
    public static final long serialVersionUID = 691858859591875722L;
    public final Map<String, Set<String>> excludeFieldMap;
    public final Map<String, Set<String>> excludeStaticFieldMap;
    public final Set<String> excludedThreads;

    public static final class Builder {
        public final Map<String, Set<String>> excludeFieldMap = new LinkedHashMap();
        public final Map<String, Set<String>> excludeStaticFieldMap = new LinkedHashMap();
        public final Set<String> excludedThreads = new LinkedHashSet();

        public ExcludedRefs build() {
            return new ExcludedRefs(this.excludeFieldMap, this.excludeStaticFieldMap, this.excludedThreads);
        }

        public Builder thread(String str) {
            ExcludedRefs.checkNotNull(str, "threadName");
            this.excludedThreads.add(str);
            return this;
        }

        public Builder instanceField(String str, String str2) {
            ExcludedRefs.checkNotNull(str, "className");
            ExcludedRefs.checkNotNull(str2, "fieldName");
            Set<String> linkedHashSet = this.excludeFieldMap.get(str);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
                this.excludeFieldMap.put(str, linkedHashSet);
            }
            linkedHashSet.add(str2);
            return this;
        }

        public Builder staticField(String str, String str2) {
            ExcludedRefs.checkNotNull(str, "className");
            ExcludedRefs.checkNotNull(str2, "fieldName");
            Set<String> linkedHashSet = this.excludeStaticFieldMap.get(str);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
                this.excludeStaticFieldMap.put(str, linkedHashSet);
            }
            linkedHashSet.add(str2);
            return this;
        }
    }

    public static <T> T checkNotNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" must not be null");
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    public ExcludedRefs(Map<String, Set<String>> map, Map<String, Set<String>> map2, Set<String> set) {
        this.excludeFieldMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        this.excludeStaticFieldMap = Collections.unmodifiableMap(new LinkedHashMap(map2));
        this.excludedThreads = Collections.unmodifiableSet(new LinkedHashSet(set));
    }
}
