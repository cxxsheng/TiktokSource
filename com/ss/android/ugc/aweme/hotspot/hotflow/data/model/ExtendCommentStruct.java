package com.ss.android.ugc.aweme.hotspot.hotflow.data.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class ExtendCommentStruct implements Serializable {

    @SerializedName("comment_list")
    public ArrayList<Comment> commentList;

    @SerializedName("data_source")
    public String datasource;

    @SerializedName("discussing_pv")
    public Long discussingPv;

    @SerializedName("is_gray")
    public String isGray;

    @SerializedName("sentence")
    public String sentence;

    @SerializedName("sentence_id")
    public String sentenceId;

    @SerializedName("cover_url")
    public String wordCover;

    public final ArrayList<Comment> getCommentList() {
        return this.commentList;
    }

    public final String getDatasource() {
        return this.datasource;
    }

    public final Long getDiscussingPv() {
        return this.discussingPv;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final String getWordCover() {
        return this.wordCover;
    }

    public final String isGray() {
        return this.isGray;
    }

    public final void setCommentList(ArrayList<Comment> arrayList) {
        this.commentList = arrayList;
    }

    public final void setDatasource(String str) {
        this.datasource = str;
    }

    public final void setDiscussingPv(Long l) {
        this.discussingPv = l;
    }

    public final void setGray(String str) {
        this.isGray = str;
    }

    public final void setSentence(String str) {
        this.sentence = str;
    }

    public final void setSentenceId(String str) {
        this.sentenceId = str;
    }

    public final void setWordCover(String str) {
        this.wordCover = str;
    }
}
