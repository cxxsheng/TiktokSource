package com.ss.ugc.aweme;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class EditorResourceFileType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditorResourceFileType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final EditorResourceFileType EDITORRESOURCEFILETYPE_PIC;

    @SerializedName("2")
    public static final EditorResourceFileType EDITORRESOURCEFILETYPE_VIDEO;
    public final int value;

    public static EnumEntries<EditorResourceFileType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EditorResourceFileType[] values() {
        return (EditorResourceFileType[]) $VALUES.clone();
    }

    static {
        EditorResourceFileType editorResourceFileType = new EditorResourceFileType("EDITORRESOURCEFILETYPE_PIC", 0, 1);
        EDITORRESOURCEFILETYPE_PIC = editorResourceFileType;
        EditorResourceFileType editorResourceFileType2 = new EditorResourceFileType("EDITORRESOURCEFILETYPE_VIDEO", 1, 2);
        EDITORRESOURCEFILETYPE_VIDEO = editorResourceFileType2;
        EditorResourceFileType[] editorResourceFileTypeArr = {editorResourceFileType, editorResourceFileType2};
        $VALUES = editorResourceFileTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editorResourceFileTypeArr);
    }

    public static EditorResourceFileType valueOf(String str) {
        return (EditorResourceFileType) Enum.valueOf(EditorResourceFileType.class, str);
    }

    public EditorResourceFileType(String str, int i, int i2) {
        this.value = i2;
    }
}
