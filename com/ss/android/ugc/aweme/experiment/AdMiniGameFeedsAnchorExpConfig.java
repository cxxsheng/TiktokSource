package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class AdMiniGameFeedsAnchorExpConfig {

    @SerializedName("style_change_time")
    public final int changeTime;

    @SerializedName("first_line_title_change")
    public final boolean firstLineTitleChange;

    @SerializedName("style_single_line_for_ad")
    public final boolean onlySingleLine;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.changeTime), Boolean.valueOf(this.firstLineTitleChange), Boolean.valueOf(this.onlySingleLine)};
    }

    public final AdMiniGameFeedsAnchorExpConfig copy(int i, boolean z, boolean z2) {
        return new AdMiniGameFeedsAnchorExpConfig(i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdMiniGameFeedsAnchorExpConfig) {
            return CheckNpe.checkEqual(((AdMiniGameFeedsAnchorExpConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AdMiniGameFeedsAnchorExpConfig:%s,%s,%s", getObjects());
    }

    public final int getChangeTime() {
        return this.changeTime;
    }

    public final boolean getFirstLineTitleChange() {
        return this.firstLineTitleChange;
    }

    public final boolean getOnlySingleLine() {
        return this.onlySingleLine;
    }

    public AdMiniGameFeedsAnchorExpConfig() {
        this(10, false, false);
    }

    public AdMiniGameFeedsAnchorExpConfig(int i, boolean z, boolean z2) {
        this.changeTime = i;
        this.firstLineTitleChange = z;
        this.onlySingleLine = z2;
    }
}
