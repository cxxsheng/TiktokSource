package com.ss.android.ugc.aweme.hotspot.hotflow.data.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class HotViewPointItem implements Serializable {

    @SerializedName("avatar_url_list")
    public ArrayList<List<String>> avatarList;

    @SerializedName("card_type")
    public Integer cardType = 0;

    @SerializedName("comment_count")
    public Integer commentCount;

    @SerializedName("comments")
    public ArrayList<Comment> comments;

    @SerializedName("viewpoint")
    public String viewpoint;

    @SerializedName("viewpoint_id")
    public String viewpointId;

    public final ArrayList<List<String>> getAvatarList() {
        return this.avatarList;
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final Integer getCommentCount() {
        return this.commentCount;
    }

    public final ArrayList<Comment> getComments() {
        return this.comments;
    }

    public final String getViewpoint() {
        return this.viewpoint;
    }

    public final String getViewpointId() {
        return this.viewpointId;
    }

    public final void setAvatarList(ArrayList<List<String>> arrayList) {
        this.avatarList = arrayList;
    }

    public final void setCardType(Integer num) {
        this.cardType = num;
    }

    public final void setCommentCount(Integer num) {
        this.commentCount = num;
    }

    public final void setComments(ArrayList<Comment> arrayList) {
        this.comments = arrayList;
    }

    public final void setViewpoint(String str) {
        this.viewpoint = str;
    }

    public final void setViewpointId(String str) {
        this.viewpointId = str;
    }
}
