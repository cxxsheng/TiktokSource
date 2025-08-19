package com.ss.android.ugc.aweme.exp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PlayletSchemaKeyConfig implements Serializable {

    @SerializedName("disable_inner_post_suggest")
    public boolean disableInnerPostSuggest;

    @SerializedName("key")
    public String keyName = "";
    public String value = "";

    public final boolean getDisableInnerPostSuggest() {
        return this.disableInnerPostSuggest;
    }

    public final String getKeyName() {
        return this.keyName;
    }

    public final String getValue() {
        return this.value;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.keyName);
        sb.append('=');
        sb.append(this.value);
        return StringBuilderCache.release(sb);
    }

    public final void setDisableInnerPostSuggest(boolean z) {
        this.disableInnerPostSuggest = z;
    }

    public final void setKeyName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keyName = str;
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }
}
