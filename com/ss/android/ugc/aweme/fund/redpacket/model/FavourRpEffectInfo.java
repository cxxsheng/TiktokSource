package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FavourRpEffectInfo implements Serializable {

    @SerializedName("effect_key")
    public final String emojiSourceName;

    @SerializedName("has_effect")
    public final boolean hasFullScreenEmoji;

    public final FavourRpEffectInfo copy(boolean z, String str) {
        return new FavourRpEffectInfo(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FavourRpEffectInfo)) {
            return false;
        }
        FavourRpEffectInfo favourRpEffectInfo = (FavourRpEffectInfo) obj;
        return this.hasFullScreenEmoji == favourRpEffectInfo.hasFullScreenEmoji && Intrinsics.areEqual(this.emojiSourceName, favourRpEffectInfo.emojiSourceName);
    }

    public int hashCode() {
        int i = (this.hasFullScreenEmoji ? 1231 : 1237) * 31;
        String str = this.emojiSourceName;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String getEmojiSourceName() {
        return this.emojiSourceName;
    }

    public final boolean getHasFullScreenEmoji() {
        return this.hasFullScreenEmoji;
    }

    public FavourRpEffectInfo() {
        this(false, "");
    }

    public final boolean isValid() {
        if (this.hasFullScreenEmoji && StringExtKt.isNotNullOrEmpty(this.emojiSourceName)) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FavourRpEffectInfo(hasFullScreenEmoji=");
        sb.append(this.hasFullScreenEmoji);
        sb.append(", emojiSourceName=");
        sb.append(this.emojiSourceName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public FavourRpEffectInfo(boolean z, String str) {
        this.hasFullScreenEmoji = z;
        this.emojiSourceName = str;
    }
}
