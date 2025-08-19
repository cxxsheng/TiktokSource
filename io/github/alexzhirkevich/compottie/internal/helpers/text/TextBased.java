package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C0ETF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class TextBased {
    public static final Companion Companion = new Companion();
    public final byte LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<TextBased> serializer() {
            return C0ETF.LIZ;
        }
    }

    public final String toString() {
        byte b = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextBased(type=");
        sb.append((int) b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ TextBased(byte b) {
        this.LIZ = b;
    }

    public final boolean equals(Object obj) {
        byte b = this.LIZ;
        if (!(obj instanceof TextBased) || b != ((TextBased) obj).LIZ) {
            return false;
        }
        return true;
    }
}
