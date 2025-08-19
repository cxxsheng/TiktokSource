package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class QuickComments implements Serializable {

    @SerializedName("constant_response_words")
    public List<String> constantCommentWords;

    @SerializedName("timed_response_words")
    public List<String> timedCommentWords;

    public final List<String> getConstantCommentWords() {
        return this.constantCommentWords;
    }

    public final List<String> getTimedCommentWords() {
        return this.timedCommentWords;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickComments(constantCommentWords=");
        sb.append(this.constantCommentWords);
        sb.append(", timedCommentWords=");
        sb.append(this.timedCommentWords);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setConstantCommentWords(List<String> list) {
        this.constantCommentWords = list;
    }

    public final void setTimedCommentWords(List<String> list) {
        this.timedCommentWords = list;
    }
}
