package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class SearchNilInfo implements Serializable {

    @SerializedName("is_load_more")
    public String isLoadMore;

    @SerializedName("search_nil_item")
    public String nilItem;

    @SerializedName("search_nil_type")
    public String searchNilType;

    @SerializedName("text_type")
    public Integer textType;

    public boolean isHate() {
        return "hate_speech".equals(this.nilItem);
    }

    public boolean isHitCoreTable() {
        return "hit_core_table".equals(this.nilItem);
    }

    public boolean isHitLimit() {
        return "hit_limit".equals(this.nilItem);
    }

    public boolean isHitObsceneReactionImage() {
        return "hit_obscene_reaction_image".equals(this.nilItem);
    }

    public boolean isSensitive() {
        return this.textType.equals(12);
    }

    public boolean isHitDirtWords() {
        if (!this.textType.equals(10) && !this.textType.equals(11) && !this.textType.equals(12)) {
            return false;
        }
        return true;
    }
}
