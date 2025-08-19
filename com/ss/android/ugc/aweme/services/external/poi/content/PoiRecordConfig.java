package com.ss.android.ugc.aweme.services.external.poi.content;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class PoiRecordConfig implements Serializable {
    public String defaultTab = "images";
    public Integer imagesModeMaxCount;
    public boolean showQuickAlbum;
    public boolean showQuickShoot;
    public long startTime;

    public final String getDefaultTab() {
        return this.defaultTab;
    }

    public final Integer getImagesModeMaxCount() {
        return this.imagesModeMaxCount;
    }

    public final boolean getShowQuickAlbum() {
        return this.showQuickAlbum;
    }

    public final boolean getShowQuickShoot() {
        return this.showQuickShoot;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setImagesModeMaxCount(Integer num) {
        this.imagesModeMaxCount = num;
    }

    public final void setShowQuickAlbum(boolean z) {
        this.showQuickAlbum = z;
    }

    public final void setShowQuickShoot(boolean z) {
        this.showQuickShoot = z;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setDefaultTab(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultTab = str;
    }
}
