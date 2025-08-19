package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LocalMemoryInfo {
    public final boolean canClose;
    public final int click;
    public final String closeItemIcon;
    public final String closeItemIconDark;
    public final String closeItemTxt;
    public final String cover;
    public final Pair<Integer, Integer> coverWH;
    public final String schema;
    public final int showDay;
    public final Long taken;
    public final String title;
    public final int version;

    private final String component7() {
        return this.closeItemIcon;
    }

    private final String component8() {
        return this.closeItemIconDark;
    }

    public final LocalMemoryInfo copy(String cover, Pair<Integer, Integer> coverWH, int i, int i2, int i3, String title, String str, String str2, String str3, Long l) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(coverWH, "coverWH");
        Intrinsics.checkNotNullParameter(title, "title");
        return new LocalMemoryInfo(cover, coverWH, i, i2, i3, title, str, str2, str3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalMemoryInfo)) {
            return false;
        }
        LocalMemoryInfo localMemoryInfo = (LocalMemoryInfo) obj;
        return Intrinsics.areEqual(this.cover, localMemoryInfo.cover) && Intrinsics.areEqual(this.coverWH, localMemoryInfo.coverWH) && this.click == localMemoryInfo.click && this.showDay == localMemoryInfo.showDay && this.version == localMemoryInfo.version && Intrinsics.areEqual(this.title, localMemoryInfo.title) && Intrinsics.areEqual(this.closeItemIcon, localMemoryInfo.closeItemIcon) && Intrinsics.areEqual(this.closeItemIconDark, localMemoryInfo.closeItemIconDark) && Intrinsics.areEqual(this.closeItemTxt, localMemoryInfo.closeItemTxt) && Intrinsics.areEqual(this.taken, localMemoryInfo.taken);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.cover.hashCode() * 31) + this.coverWH.hashCode()) * 31) + this.click) * 31) + this.showDay) * 31) + this.version) * 31) + this.title.hashCode()) * 31;
        String str = this.closeItemIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.closeItemIconDark;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.closeItemTxt;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.taken;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalMemoryInfo(cover=");
        sb.append(this.cover);
        sb.append(", coverWH=");
        sb.append(this.coverWH);
        sb.append(", click=");
        sb.append(this.click);
        sb.append(", showDay=");
        sb.append(this.showDay);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", closeItemIcon=");
        sb.append(this.closeItemIcon);
        sb.append(", closeItemIconDark=");
        sb.append(this.closeItemIconDark);
        sb.append(", closeItemTxt=");
        sb.append(this.closeItemTxt);
        sb.append(", taken=");
        sb.append(this.taken);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanClose() {
        return this.canClose;
    }

    public final int getClick() {
        return this.click;
    }

    public final String getCloseItemTxt() {
        return this.closeItemTxt;
    }

    public final String getCover() {
        return this.cover;
    }

    public final Pair<Integer, Integer> getCoverWH() {
        return this.coverWH;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getShowDay() {
        return this.showDay;
    }

    public final Long getTaken() {
        return this.taken;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVersion() {
        return this.version;
    }

    public final String getCloseItemIcon(boolean z) {
        if (z) {
            return this.closeItemIconDark;
        }
        return this.closeItemIcon;
    }

    public LocalMemoryInfo(String cover, Pair<Integer, Integer> coverWH, int i, int i2, int i3, String title, String str, String str2, String str3, Long l) {
        boolean z;
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(coverWH, "coverWH");
        Intrinsics.checkNotNullParameter(title, "title");
        this.cover = cover;
        this.coverWH = coverWH;
        this.click = i;
        this.showDay = i2;
        this.version = i3;
        this.title = title;
        this.closeItemIcon = str;
        this.closeItemIconDark = str2;
        this.closeItemTxt = str3;
        this.taken = l;
        this.schema = "aweme://video/flashback?verify_authorization=0&has_aweme=0";
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        this.canClose = true ^ z;
    }
}
