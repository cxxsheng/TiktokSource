package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;

/* loaded from: classes49.dex */
public class HotSearchGuideWord {
    public static final ProtoAdapter<HotSearchGuideWord> ADAPTER = new ProtobufGuideWordV2Adapter();

    @SerializedName("breathe_times")
    public int breatheTimes;

    @SerializedName("word")
    public String displayWord;

    @SerializedName("search_word")
    public String searchWord;

    @SerializedName("type")
    public int type;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("displayWord: ");
        sb.append(this.displayWord);
        sb.append(", searchWord: ");
        sb.append(this.searchWord);
        sb.append(", type: ");
        sb.append(this.type);
        return StringBuilderCache.release(sb);
    }
}
