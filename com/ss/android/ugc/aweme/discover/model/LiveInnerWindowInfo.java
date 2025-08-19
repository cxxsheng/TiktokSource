package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class LiveInnerWindowInfo implements Serializable {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("author_name")
    public String authorName;

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("level")
    public int level;

    @SerializedName("score")
    public String score;

    @SerializedName("text")
    public String text;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getText() {
        return this.text;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAuthorName(String str) {
        this.authorName = str;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setScore(String str) {
        this.score = str;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
