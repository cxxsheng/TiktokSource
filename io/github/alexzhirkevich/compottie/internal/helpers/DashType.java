package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C369310ETe;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class DashType {
    public static final Companion Companion = new Companion();
    public static final String LIZIZ = "o";
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<DashType> serializer() {
            return C369310ETe.LIZ;
        }
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DashType(type=");
        sb.append(str);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        String str = this.LIZ;
        if (!(obj instanceof DashType) || !Intrinsics.areEqual(str, ((DashType) obj).LIZ)) {
            return false;
        }
        return true;
    }
}
