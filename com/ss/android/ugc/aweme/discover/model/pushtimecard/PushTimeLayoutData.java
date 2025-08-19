package com.ss.android.ugc.aweme.discover.model.pushtimecard;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public class PushTimeLayoutData implements Serializable {

    @SerializedName("alignment_mode")
    public final String alignmentMode;

    @SerializedName("bottom_margin")
    public final Integer bottomMargin;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("left_margin")
    public final Integer leftMargin;

    @SerializedName("right_margin")
    public final Integer rightMargin;

    @SerializedName("top_margin")
    public final Integer topMargin;

    @SerializedName("width")
    public final Integer width;

    public final String getAlignmentMode() {
        return this.alignmentMode;
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getLeftMargin() {
        return this.leftMargin;
    }

    public final Integer getRightMargin() {
        return this.rightMargin;
    }

    public final Integer getTopMargin() {
        return this.topMargin;
    }

    public final Integer getWidth() {
        return this.width;
    }
}
