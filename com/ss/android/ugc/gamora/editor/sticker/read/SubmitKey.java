package com.ss.android.ugc.gamora.editor.sticker.read;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SubmitKey {

    @SerializedName("s_key")
    public final String key;

    public final SubmitKey copy(String str) {
        return new SubmitKey(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubmitKey) && Intrinsics.areEqual(this.key, ((SubmitKey) obj).key);
    }

    public int hashCode() {
        String str = this.key;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubmitKey(key=");
        sb.append(this.key);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.key;
    }

    public SubmitKey() {
        this(null);
    }

    public SubmitKey(String str) {
        this.key = str;
    }
}
