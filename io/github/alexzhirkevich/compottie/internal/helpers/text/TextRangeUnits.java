package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C0ETG;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class TextRangeUnits {
    public static final Companion Companion = new Companion();
    public final byte LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<TextRangeUnits> serializer() {
            return C0ETG.LIZ;
        }
    }

    public final String toString() {
        byte b = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextRangeUnits(type=");
        sb.append((int) b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        byte b = this.LIZ;
        if (!(obj instanceof TextRangeUnits) || b != ((TextRangeUnits) obj).LIZ) {
            return false;
        }
        return true;
    }
}
