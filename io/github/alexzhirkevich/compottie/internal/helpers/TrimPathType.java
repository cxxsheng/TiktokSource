package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C0ETL;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class TrimPathType {
    public static final Companion Companion = new Companion();
    public static final byte LIZIZ = 1;
    public static final byte LIZJ = 2;
    public final byte LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<TrimPathType> serializer() {
            return C0ETL.LIZ;
        }
    }

    public final String toString() {
        byte b = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrimPathType(type=");
        sb.append((int) b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        byte b = this.LIZ;
        if (!(obj instanceof TrimPathType) || b != ((TrimPathType) obj).LIZ) {
            return false;
        }
        return true;
    }
}
