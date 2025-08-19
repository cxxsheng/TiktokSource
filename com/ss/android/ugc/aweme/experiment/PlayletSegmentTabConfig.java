package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PlayletSegmentTabConfig {

    @SerializedName("is_episode")
    public int isEpisode = 1;

    @SerializedName("scheme")
    public String scheme = "";

    @SerializedName("tab_name")
    public String tabName = "短剧";

    @SerializedName("type")
    public int type = 1;

    public final String getScheme() {
        return this.scheme;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final int getType() {
        return this.type;
    }

    public final int isEpisode() {
        return this.isEpisode;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.isEpisode * 31;
        String str = this.scheme;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        String str2 = this.tabName;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return ((i2 + iHashCode2) * 31) + this.type;
    }

    public final void setEpisode(int i) {
        this.isEpisode = i;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PlayletSegmentTabConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.experiment.PlayletSegmentTabConfig");
        PlayletSegmentTabConfig playletSegmentTabConfig = (PlayletSegmentTabConfig) obj;
        if (this.isEpisode == playletSegmentTabConfig.isEpisode && Intrinsics.areEqual(this.scheme, playletSegmentTabConfig.scheme) && Intrinsics.areEqual(this.tabName, playletSegmentTabConfig.tabName) && this.type == playletSegmentTabConfig.type) {
            return true;
        }
        return false;
    }
}
