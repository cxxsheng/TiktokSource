package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class InStoreButton implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final InStoreButton copy(String str) {
        return new InStoreButton(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InStoreButton) && Intrinsics.areEqual(this.title, ((InStoreButton) obj).title);
    }

    public int hashCode() {
        String str = this.title;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InStoreButton(title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTitle() {
        return this.title;
    }

    public InStoreButton() {
        this(null);
    }

    public InStoreButton(String str) {
        this.title = str;
    }
}
