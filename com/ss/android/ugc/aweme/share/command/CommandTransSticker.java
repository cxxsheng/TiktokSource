package com.ss.android.ugc.aweme.share.command;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class CommandTransSticker implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("sticker_name")
    public final String stickerName;

    public final String getId() {
        return this.id;
    }

    public final String getStickerName() {
        return this.stickerName;
    }

    public CommandTransSticker() {
        this(null, null);
    }

    public CommandTransSticker(String str, String str2) {
        this.id = str;
        this.stickerName = str2;
    }
}
