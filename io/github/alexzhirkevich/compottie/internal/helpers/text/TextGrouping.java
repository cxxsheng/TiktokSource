package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C369630EUk;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class TextGrouping {
    public static final Companion Companion = new Companion();
    public final int LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<TextGrouping> serializer() {
            return C369630EUk.LIZ;
        }
    }

    public final String toString() {
        int i = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextGrouping(type=");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        int i = this.LIZ;
        if (!(obj instanceof TextGrouping) || i != ((TextGrouping) obj).LIZ) {
            return false;
        }
        return true;
    }
}
