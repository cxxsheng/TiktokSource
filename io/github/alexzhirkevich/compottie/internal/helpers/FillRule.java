package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C369440ETr;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class FillRule {
    public static final Companion Companion = new Companion();
    public static final int LIZIZ = 1;
    public final int LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<FillRule> serializer() {
            return C369440ETr.LIZ;
        }
    }

    public final String toString() {
        int i = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FillRule(type=");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        int i = this.LIZ;
        if (!(obj instanceof FillRule) || i != ((FillRule) obj).LIZ) {
            return false;
        }
        return true;
    }
}
