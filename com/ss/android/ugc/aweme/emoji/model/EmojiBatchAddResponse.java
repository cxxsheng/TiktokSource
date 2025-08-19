package com.ss.android.ugc.aweme.emoji.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes29.dex */
public final class EmojiBatchAddResponse extends EmojiResponse {

    @SerializedName("create_status_code")
    public int b;

    @SerializedName("failed_items_code")
    public List<Integer> c;
}
