package com.ss.android.ugc.aweme.friends.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes44.dex */
public final class SugTypeWords {

    @SerializedName("params")
    public final SugTypeWordsParams params;

    @SerializedName("source")
    public final String source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final String type;

    @SerializedName("words")
    public final List<SugWord> words;

    public final SugTypeWordsParams LIZ() {
        return this.params;
    }

    public final List<SugWord> LIZIZ() {
        return this.words;
    }
}
