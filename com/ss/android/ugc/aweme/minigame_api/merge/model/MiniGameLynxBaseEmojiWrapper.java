package com.ss.android.ugc.aweme.minigame_api.merge.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MiniGameLynxBaseEmojiWrapper {
    public final int iconId;
    public final String localFilePath;
    public final String text;

    public final MiniGameLynxBaseEmojiWrapper copy(int i, String str, String str2) {
        return new MiniGameLynxBaseEmojiWrapper(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniGameLynxBaseEmojiWrapper)) {
            return false;
        }
        MiniGameLynxBaseEmojiWrapper miniGameLynxBaseEmojiWrapper = (MiniGameLynxBaseEmojiWrapper) obj;
        return this.iconId == miniGameLynxBaseEmojiWrapper.iconId && Intrinsics.areEqual(this.localFilePath, miniGameLynxBaseEmojiWrapper.localFilePath) && Intrinsics.areEqual(this.text, miniGameLynxBaseEmojiWrapper.text);
    }

    public int hashCode() {
        int i = this.iconId * 31;
        String str = this.localFilePath;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameLynxBaseEmojiWrapper(iconId=");
        sb.append(this.iconId);
        sb.append(", localFilePath=");
        sb.append(this.localFilePath);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    public final String getText() {
        return this.text;
    }

    public MiniGameLynxBaseEmojiWrapper() {
        this(0, null, null);
    }

    public MiniGameLynxBaseEmojiWrapper(int i, String str, String str2) {
        this.iconId = i;
        this.localFilePath = str;
        this.text = str2;
    }
}
