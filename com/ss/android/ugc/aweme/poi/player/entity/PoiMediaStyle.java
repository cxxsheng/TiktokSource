package com.ss.android.ugc.aweme.poi.player.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PoiMediaStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiMediaStyle[] $VALUES;
    public static final PoiMediaStyle POI_MEDIA_STYLE_INTERACT;
    public static final PoiMediaStyle POI_MEDIA_STYLE_PHOTOS;
    public static final PoiMediaStyle POI_MEDIA_STYLE_VIDEO;
    public static final PoiMediaStyle POI_MEDIA_VR_MODEL;
    public final int style;

    public static EnumEntries<PoiMediaStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static PoiMediaStyle[] values() {
        return (PoiMediaStyle[]) $VALUES.clone();
    }

    static {
        PoiMediaStyle poiMediaStyle = new PoiMediaStyle("POI_MEDIA_STYLE_VIDEO", 0, 1);
        POI_MEDIA_STYLE_VIDEO = poiMediaStyle;
        PoiMediaStyle poiMediaStyle2 = new PoiMediaStyle("POI_MEDIA_STYLE_PHOTOS", 1, 2);
        POI_MEDIA_STYLE_PHOTOS = poiMediaStyle2;
        PoiMediaStyle poiMediaStyle3 = new PoiMediaStyle("POI_MEDIA_STYLE_INTERACT", 2, 3);
        POI_MEDIA_STYLE_INTERACT = poiMediaStyle3;
        PoiMediaStyle poiMediaStyle4 = new PoiMediaStyle("POI_MEDIA_VR_MODEL", 3, 4);
        POI_MEDIA_VR_MODEL = poiMediaStyle4;
        PoiMediaStyle[] poiMediaStyleArr = {poiMediaStyle, poiMediaStyle2, poiMediaStyle3, poiMediaStyle4};
        $VALUES = poiMediaStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiMediaStyleArr);
    }

    public static PoiMediaStyle valueOf(String str) {
        return (PoiMediaStyle) Enum.valueOf(PoiMediaStyle.class, str);
    }

    public PoiMediaStyle(String str, int i, int i2) {
        this.style = i2;
    }
}
