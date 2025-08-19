package com.ss.android.ugc.aweme.album.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AvAlbumTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvAlbumTab[] $VALUES;
    public static final AvAlbumTab ALL;
    public static final AvAlbumTab LIVEPHOTO;
    public static final AvAlbumTab PHOTO;
    public static final AvAlbumTab RECOMMEND;
    public static final AvAlbumTab VIDEO;
    public final String key;
    public final int tabResId;

    public static EnumEntries<AvAlbumTab> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getTabResId() {
        return this.tabResId;
    }

    public static AvAlbumTab[] values() {
        return (AvAlbumTab[]) $VALUES.clone();
    }

    static {
        AvAlbumTab avAlbumTab = new AvAlbumTab("ALL", 0, "all", R.string.__res_0x7f1181ff);
        ALL = avAlbumTab;
        AvAlbumTab avAlbumTab2 = new AvAlbumTab("PHOTO", 1, UGCMonitor.TYPE_PHOTO, R.string.__res_0x7f114d9e);
        PHOTO = avAlbumTab2;
        AvAlbumTab avAlbumTab3 = new AvAlbumTab("VIDEO", 2, UGCMonitor.TYPE_VIDEO, R.string.__res_0x7f11b696);
        VIDEO = avAlbumTab3;
        AvAlbumTab avAlbumTab4 = new AvAlbumTab("LIVEPHOTO", 3, "live", R.string.__res_0x7f112174);
        LIVEPHOTO = avAlbumTab4;
        AvAlbumTab avAlbumTab5 = new AvAlbumTab("RECOMMEND", 4, "recommend", R.string.__res_0x7f1121da);
        RECOMMEND = avAlbumTab5;
        AvAlbumTab[] avAlbumTabArr = {avAlbumTab, avAlbumTab2, avAlbumTab3, avAlbumTab4, avAlbumTab5};
        $VALUES = avAlbumTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avAlbumTabArr);
    }

    public static AvAlbumTab valueOf(String str) {
        return (AvAlbumTab) Enum.valueOf(AvAlbumTab.class, str);
    }

    public AvAlbumTab(String str, int i, String str2, int i2) {
        this.key = str2;
        this.tabResId = i2;
    }
}
