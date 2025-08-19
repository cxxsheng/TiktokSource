package com.ss.android.ugc.aweme.ml.video.channel.dislike.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MLChannelLongPressPanelConfig {

    @SerializedName("texts")
    public final MLChannelLongPressPanelTexts texts;

    public final MLChannelLongPressPanelConfig copy(MLChannelLongPressPanelTexts mLChannelLongPressPanelTexts) {
        return new MLChannelLongPressPanelConfig(mLChannelLongPressPanelTexts);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MLChannelLongPressPanelConfig) && Intrinsics.areEqual(this.texts, ((MLChannelLongPressPanelConfig) obj).texts);
    }

    public int hashCode() {
        MLChannelLongPressPanelTexts mLChannelLongPressPanelTexts = this.texts;
        if (mLChannelLongPressPanelTexts == null) {
            return 0;
        }
        return mLChannelLongPressPanelTexts.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLChannelLongPressPanelConfig(texts=");
        sb.append(this.texts);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MLChannelLongPressPanelTexts getTexts() {
        return this.texts;
    }

    public MLChannelLongPressPanelConfig() {
        this(new MLChannelLongPressPanelTexts(null, null, null, null, null, null, null, null, null, null, null, 2047, null));
    }

    public MLChannelLongPressPanelConfig(MLChannelLongPressPanelTexts mLChannelLongPressPanelTexts) {
        this.texts = mLChannelLongPressPanelTexts;
    }
}
