package com.bytedance.platform.aio.context;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AioCallContext {
    public final Map<String, Object> LIZ;

    public static final class Key<T> {
        public final String LIZ;

        public final String getName() {
            return this.LIZ;
        }

        public final int hashCode() {
            return Objects.hash(this.LIZ);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("AioCallContext$Key:%s", this.LIZ);
        }

        public Key(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.LIZ = name;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Key)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((Key) obj).LIZ}, new Object[]{this.LIZ});
        }
    }

    public AioCallContext(Map<String, ? extends Object> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.LIZ = contents;
    }

    public final <T> T get(Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.LIZ.get(key.getName());
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
