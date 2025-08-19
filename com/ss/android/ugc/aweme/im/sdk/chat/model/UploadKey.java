package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UploadKey {

    @SerializedName("count")
    public final int count;

    @SerializedName("key")
    public final String key;

    public final UploadKey copy(String str, int i) {
        return new UploadKey(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadKey)) {
            return false;
        }
        UploadKey uploadKey = (UploadKey) obj;
        return Intrinsics.areEqual(this.key, uploadKey.key) && this.count == uploadKey.count;
    }

    public int hashCode() {
        String str = this.key;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.count;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadKey(key=");
        sb.append(this.key);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCount() {
        return this.count;
    }

    public final String getKey() {
        return this.key;
    }

    public UploadKey() {
        this("", 0);
    }

    public UploadKey(String str, int i) {
        this.key = str;
        this.count = i;
    }
}
