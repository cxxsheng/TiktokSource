package com.bytedance.android.livesdkapi.interact;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InputDraft {
    public final CharSequence LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InputDraft) && Intrinsics.areEqual(this.LIZ, ((InputDraft) obj).LIZ);
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        if (charSequence == null) {
            return 0;
        }
        return charSequence.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputDraft(input=");
        sb.append((Object) this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CharSequence getInput() {
        return this.LIZ;
    }

    public InputDraft(CharSequence charSequence) {
        this.LIZ = charSequence;
    }
}
