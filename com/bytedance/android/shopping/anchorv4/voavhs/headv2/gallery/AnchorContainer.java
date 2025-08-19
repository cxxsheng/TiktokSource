package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import X.C333180Cv3;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class AnchorContainer {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorContainer[] $VALUES;
    public static final C333180Cv3 Companion;
    public static final AnchorContainer GALLERY_PIC;
    public final String value = "gallery_pic";

    public static EnumEntries<AnchorContainer> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AnchorContainer[] values() {
        return (AnchorContainer[]) $VALUES.clone();
    }

    static {
        AnchorContainer anchorContainer = new AnchorContainer();
        GALLERY_PIC = anchorContainer;
        AnchorContainer[] anchorContainerArr = {anchorContainer};
        $VALUES = anchorContainerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorContainerArr);
        Companion = new C333180Cv3();
    }

    public static AnchorContainer valueOf(String str) {
        return (AnchorContainer) Enum.valueOf(AnchorContainer.class, str);
    }
}
