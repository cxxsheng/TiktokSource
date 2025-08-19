package com.ss.android.ugc.aweme.emoji.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class XEmoji extends Emoji {

    @SerializedName("xmoji_id")
    public String xmojiId;

    public final String getXmojiId() {
        return this.xmojiId;
    }

    @Override // com.ss.android.ugc.aweme.emoji.model.Emoji
    public int hashCode() {
        if (ABIMEmojiMobOpt.LIZ()) {
            String str = this.xmojiId;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }
        return super.hashCode();
    }

    public final void setXmojiId(String str) {
        this.xmojiId = str;
    }

    @Override // com.ss.android.ugc.aweme.emoji.model.Emoji
    public boolean equals(Object obj) {
        if (!(obj instanceof XEmoji)) {
            return false;
        }
        if (ABIMEmojiMobOpt.LIZ() && !Intrinsics.areEqual(this.xmojiId, ((XEmoji) obj).xmojiId)) {
            return false;
        }
        return super.equals(obj);
    }
}
