package com.ss.android.ugc.aweme.feed.anchor.framework.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class AnchorSchemaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorSchemaType[] $VALUES;
    public static final AnchorSchemaType AppletLink;
    public static final AnchorSchemaType Default;
    public static final AnchorSchemaType DetailPageTemplate;
    public static final AnchorSchemaType WebLink;
    public final int value;

    public static EnumEntries<AnchorSchemaType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorSchemaType[] values() {
        return (AnchorSchemaType[]) $VALUES.clone();
    }

    static {
        AnchorSchemaType anchorSchemaType = new AnchorSchemaType("Default", 0, 0);
        Default = anchorSchemaType;
        AnchorSchemaType anchorSchemaType2 = new AnchorSchemaType("WebLink", 1, 1);
        WebLink = anchorSchemaType2;
        AnchorSchemaType anchorSchemaType3 = new AnchorSchemaType("AppletLink", 2, 2);
        AppletLink = anchorSchemaType3;
        AnchorSchemaType anchorSchemaType4 = new AnchorSchemaType("DetailPageTemplate", 3, 3);
        DetailPageTemplate = anchorSchemaType4;
        AnchorSchemaType[] anchorSchemaTypeArr = {anchorSchemaType, anchorSchemaType2, anchorSchemaType3, anchorSchemaType4};
        $VALUES = anchorSchemaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorSchemaTypeArr);
    }

    public static AnchorSchemaType valueOf(String str) {
        return (AnchorSchemaType) Enum.valueOf(AnchorSchemaType.class, str);
    }

    public AnchorSchemaType(String str, int i, int i2) {
        this.value = i2;
    }
}
