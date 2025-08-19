package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Tag {

    @SerializedName("intent")
    public final String intent;

    public final Tag copy(String str) {
        return new Tag(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Tag) && Intrinsics.areEqual(this.intent, ((Tag) obj).intent);
    }

    public int hashCode() {
        String str = this.intent;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tag(intent=");
        sb.append(this.intent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIntent() {
        return this.intent;
    }

    public Tag() {
        this(null);
    }

    public Tag(String str) {
        this.intent = str;
    }
}
