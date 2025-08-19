package com.ss.android.ugc.aweme.emoji.shop;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class ResourceInfo implements Serializable {

    @SerializedName("stickers")
    public List<? extends Emoji> emojiList;

    @SerializedName("resource")
    public Resources resource;

    public final List<Emoji> getEmojiList() {
        return this.emojiList;
    }

    public final Resources getResource() {
        return this.resource;
    }

    public final void setEmojiList(List<? extends Emoji> list) {
        this.emojiList = list;
    }

    public final void setResource(Resources resources) {
        this.resource = resources;
    }
}
