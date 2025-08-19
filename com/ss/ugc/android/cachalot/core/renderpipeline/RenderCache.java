package com.ss.ugc.android.cachalot.core.renderpipeline;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class RenderCache<T> {
    public T data;

    public final T getData() {
        return this.data;
    }

    public static final class Store {
        public final ConcurrentHashMap<Object, RenderCache<?>> map = new ConcurrentHashMap<>();

        public final void clear() {
            this.map.clear();
        }

        public final <T> RenderCache<T> get(Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return get((Object) clazz);
        }

        public final void remove(Object type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.map.remove(type);
        }

        public final <T> RenderCache<T> get(Object type) {
            RenderCache<T> renderCache;
            Intrinsics.checkNotNullParameter(type, "type");
            Object obj = this.map.get(type);
            if ((obj instanceof RenderCache) && (renderCache = (RenderCache) obj) != null) {
                return renderCache;
            }
            RenderCache<T> renderCache2 = (RenderCache) RenderCache.class.newInstance();
            this.map.put(type, renderCache2);
            Intrinsics.checkNotNull(renderCache2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.core.renderpipeline.RenderCache<T of com.ss.ugc.android.cachalot.core.renderpipeline.RenderCache.Store.get>");
            return renderCache2;
        }
    }

    public final void setData(T t2) {
        this.data = t2;
    }
}
