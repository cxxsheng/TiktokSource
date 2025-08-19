package com.bytedance.ies.ugc.aweme.hangout.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HangoutLongPressPanelConfig {

    @SerializedName("texts")
    public final HangoutLongPressPanelTexts texts;

    @SerializedName("version")
    public final int version;

    public final HangoutLongPressPanelConfig copy(int i, HangoutLongPressPanelTexts hangoutLongPressPanelTexts) {
        return new HangoutLongPressPanelConfig(i, hangoutLongPressPanelTexts);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HangoutLongPressPanelConfig)) {
            return false;
        }
        HangoutLongPressPanelConfig hangoutLongPressPanelConfig = (HangoutLongPressPanelConfig) obj;
        return this.version == hangoutLongPressPanelConfig.version && Intrinsics.areEqual(this.texts, hangoutLongPressPanelConfig.texts);
    }

    public int hashCode() {
        int i = this.version * 31;
        HangoutLongPressPanelTexts hangoutLongPressPanelTexts = this.texts;
        return i + (hangoutLongPressPanelTexts == null ? 0 : hangoutLongPressPanelTexts.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HangoutLongPressPanelConfig(version=");
        sb.append(this.version);
        sb.append(", texts=");
        sb.append(this.texts);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HangoutLongPressPanelTexts getTexts() {
        return this.texts;
    }

    public final int getVersion() {
        return this.version;
    }

    public HangoutLongPressPanelConfig() {
        this(3, new HangoutLongPressPanelTexts(null, null, null, null, null, null, null, null, 255, null));
    }

    public HangoutLongPressPanelConfig(int i, HangoutLongPressPanelTexts hangoutLongPressPanelTexts) {
        this.version = i;
        this.texts = hangoutLongPressPanelTexts;
    }
}
