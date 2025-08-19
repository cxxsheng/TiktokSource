package com.bytedance.ies.logic.model.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EmotionData implements Serializable {

    @SerializedName("sticker_id")
    public String emotionKey;

    public final EmotionData copy(String str) {
        return new EmotionData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EmotionData) && Intrinsics.areEqual(this.emotionKey, ((EmotionData) obj).emotionKey);
    }

    public int hashCode() {
        String str = this.emotionKey;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmotionData(emotionKey=");
        sb.append(this.emotionKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEmotionKey() {
        return this.emotionKey;
    }

    public EmotionData() {
        this(null);
    }

    public final void setEmotionKey(String str) {
        this.emotionKey = str;
    }

    public EmotionData(String str) {
        this.emotionKey = str;
    }
}
