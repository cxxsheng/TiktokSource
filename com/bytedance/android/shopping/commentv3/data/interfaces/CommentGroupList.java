package com.bytedance.android.shopping.commentv3.data.interfaces;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class CommentGroupList implements Serializable {

    @SerializedName("list_components")
    public List<CommentGroup> listGroups;

    @SerializedName("multi_pic_components")
    public List<CommentGroup> multiPicGroups;

    @SerializedName("top_components")
    public List<CommentGroup> topGroups;

    public final List<CommentGroup> getListGroups() {
        return this.listGroups;
    }

    public final List<CommentGroup> getMultiPicGroups() {
        return this.multiPicGroups;
    }

    public final List<CommentGroup> getTopGroups() {
        return this.topGroups;
    }

    public final void setListGroups(List<CommentGroup> list) {
        this.listGroups = list;
    }

    public final void setMultiPicGroups(List<CommentGroup> list) {
        this.multiPicGroups = list;
    }

    public final void setTopGroups(List<CommentGroup> list) {
        this.topGroups = list;
    }
}
