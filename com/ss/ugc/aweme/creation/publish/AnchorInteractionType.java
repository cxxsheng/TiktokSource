package com.ss.ugc.aweme.creation.publish;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AnchorInteractionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorInteractionType[] $VALUES;

    @SerializedName("2")
    public static final AnchorInteractionType ANCHOR_INTERACTION_TYPE_CLICKABLE_AND_DELETABLE;

    @SerializedName("0")
    public static final AnchorInteractionType ANCHOR_INTERACTION_TYPE_DEFAULT;

    @SerializedName(ProfileManager.VERSION)
    public static final AnchorInteractionType ANCHOR_INTERACTION_TYPE_DELETABLE;
    public final int value;

    public static EnumEntries<AnchorInteractionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorInteractionType[] values() {
        return (AnchorInteractionType[]) $VALUES.clone();
    }

    static {
        AnchorInteractionType anchorInteractionType = new AnchorInteractionType("ANCHOR_INTERACTION_TYPE_DEFAULT", 0, 0);
        ANCHOR_INTERACTION_TYPE_DEFAULT = anchorInteractionType;
        AnchorInteractionType anchorInteractionType2 = new AnchorInteractionType("ANCHOR_INTERACTION_TYPE_DELETABLE", 1, 1);
        ANCHOR_INTERACTION_TYPE_DELETABLE = anchorInteractionType2;
        AnchorInteractionType anchorInteractionType3 = new AnchorInteractionType("ANCHOR_INTERACTION_TYPE_CLICKABLE_AND_DELETABLE", 2, 2);
        ANCHOR_INTERACTION_TYPE_CLICKABLE_AND_DELETABLE = anchorInteractionType3;
        AnchorInteractionType[] anchorInteractionTypeArr = {anchorInteractionType, anchorInteractionType2, anchorInteractionType3};
        $VALUES = anchorInteractionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorInteractionTypeArr);
    }

    public static AnchorInteractionType valueOf(String str) {
        return (AnchorInteractionType) Enum.valueOf(AnchorInteractionType.class, str);
    }

    public AnchorInteractionType(String str, int i, int i2) {
        this.value = i2;
    }
}
