package com.ss.android.ugc.aweme.emoji.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class CloneXEmoji extends Emoji {

    @SerializedName("state")
    public String state;

    @SerializedName("sticker_id")
    public String stickerId;

    public final String getState() {
        return this.state;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final void setState(String str) {
        this.state = str;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    @Override // com.ss.android.ugc.aweme.emoji.model.Emoji
    public boolean isSameItem(Emoji emoji) {
        CloneXEmoji cloneXEmoji;
        if ((emoji instanceof CloneXEmoji) && (cloneXEmoji = (CloneXEmoji) emoji) != null) {
            return Intrinsics.areEqual(this.stickerId, cloneXEmoji.stickerId);
        }
        return false;
    }
}
