package com.ss.android.ugc.aweme.tools.cutsamemv.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class MusicDetailMatchOptConfig implements Serializable {

    @SerializedName("adjust_collect_ui")
    public final boolean adjustCollectUI;

    @SerializedName("match_type")
    public final int matchType;

    public final boolean getAdjustCollectUI() {
        return this.adjustCollectUI;
    }

    public final int getMatchType() {
        return this.matchType;
    }
}
