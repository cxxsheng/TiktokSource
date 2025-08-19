package com.ss.android.ugc.aweme.feed.model.longvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.HashMap;

/* loaded from: classes23.dex */
public final class TheaterGuide {

    @SerializedName("add_tip")
    public final String addTip;

    @SerializedName("frequency_control")
    public final TheaterGuideFrequencyControl frequencyControl;

    @SerializedName("guide_cover")
    public final UrlModel guideCover;

    @SerializedName("guide_cover_text")
    public final GuideCoverText guideCoverText;

    @SerializedName("guide_cover_text_map")
    public final HashMap<String, GuideCoverText> guideCoverTextMap;

    @SerializedName("hit_new_version")
    public final boolean hitNewVersion;

    @SerializedName("need_guide_add")
    public final boolean needGuideAdd;

    @SerializedName("show_add_popup")
    public final boolean showAddPopup;

    @SerializedName("close_duration")
    public final int showGapDuration = 86400;

    @SerializedName("max_close_num")
    public final int maxShowTime = 5;

    public final String getAddTip() {
        return this.addTip;
    }

    public final TheaterGuideFrequencyControl getFrequencyControl() {
        return this.frequencyControl;
    }

    public final UrlModel getGuideCover() {
        return this.guideCover;
    }

    public final GuideCoverText getGuideCoverText() {
        return this.guideCoverText;
    }

    public final HashMap<String, GuideCoverText> getGuideCoverTextMap() {
        return this.guideCoverTextMap;
    }

    public final boolean getHitNewVersion() {
        return this.hitNewVersion;
    }

    public final int getMaxShowTime() {
        return this.maxShowTime;
    }

    public final boolean getNeedGuideAdd() {
        return this.needGuideAdd;
    }

    public final boolean getShowAddPopup() {
        return this.showAddPopup;
    }

    public final int getShowGapDuration() {
        return this.showGapDuration;
    }
}
