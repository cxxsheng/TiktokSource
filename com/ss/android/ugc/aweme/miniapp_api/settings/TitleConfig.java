package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class TitleConfig {

    @SerializedName("hashtagmarkers_open")
    public final int hashTagMarkersOpen;

    @SerializedName("mentionmarkers_open")
    public final int mentionMarkersOpen;

    @SerializedName("open")
    public final int open;

    @SerializedName("title_length")
    public final int titleLength;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.open), Integer.valueOf(this.titleLength), Integer.valueOf(this.hashTagMarkersOpen), Integer.valueOf(this.mentionMarkersOpen)};
    }

    public final TitleConfig copy(int i, int i2, int i3, int i4) {
        return new TitleConfig(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TitleConfig) {
            return CheckNpe.checkEqual(((TitleConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TitleConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getHashTagMarkersOpen() {
        return this.hashTagMarkersOpen;
    }

    public final int getMentionMarkersOpen() {
        return this.mentionMarkersOpen;
    }

    public final int getOpen() {
        return this.open;
    }

    public final int getTitleLength() {
        return this.titleLength;
    }

    public TitleConfig() {
        this(1, 60, 1, 1);
    }

    public TitleConfig(int i, int i2, int i3, int i4) {
        this.open = i;
        this.titleLength = i2;
        this.hashTagMarkersOpen = i3;
        this.mentionMarkersOpen = i4;
    }
}
