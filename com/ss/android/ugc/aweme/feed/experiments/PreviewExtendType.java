package com.ss.android.ugc.aweme.feed.experiments;

import X.C922440a0F;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class PreviewExtendType implements Serializable {
    public static final C922440a0F Companion = new Object() { // from class: X.0a0F
    };

    @SerializedName("enable_horizontal_tag_style")
    public int horizontalTag;

    @SerializedName("enable_new_intro_text")
    public int newTitle;

    public final int getHorizontalTag() {
        return this.horizontalTag;
    }

    public final int getNewTitle() {
        return this.newTitle;
    }

    public PreviewExtendType() {
        this(0, 1);
    }

    public final void setHorizontalTag(int i) {
        this.horizontalTag = i;
    }

    public final void setNewTitle(int i) {
        this.newTitle = i;
    }

    public PreviewExtendType(int i, int i2) {
        this.horizontalTag = i;
        this.newTitle = i2;
    }
}
