package com.ss.ugc.aweme;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class EditorInstancesShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditorInstancesShowType[] $VALUES;

    @SerializedName("2")
    public static final EditorInstancesShowType INSTANCES_TO_SINGLE_VIDEO;

    @SerializedName(ProfileManager.VERSION)
    public static final EditorInstancesShowType INSTANCES_TO_SLIDES;
    public final int value;

    public static EnumEntries<EditorInstancesShowType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EditorInstancesShowType[] values() {
        return (EditorInstancesShowType[]) $VALUES.clone();
    }

    static {
        EditorInstancesShowType editorInstancesShowType = new EditorInstancesShowType("INSTANCES_TO_SLIDES", 0, 1);
        INSTANCES_TO_SLIDES = editorInstancesShowType;
        EditorInstancesShowType editorInstancesShowType2 = new EditorInstancesShowType("INSTANCES_TO_SINGLE_VIDEO", 1, 2);
        INSTANCES_TO_SINGLE_VIDEO = editorInstancesShowType2;
        EditorInstancesShowType[] editorInstancesShowTypeArr = {editorInstancesShowType, editorInstancesShowType2};
        $VALUES = editorInstancesShowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editorInstancesShowTypeArr);
    }

    public static EditorInstancesShowType valueOf(String str) {
        return (EditorInstancesShowType) Enum.valueOf(EditorInstancesShowType.class, str);
    }

    public EditorInstancesShowType(String str, int i, int i2) {
        this.value = i2;
    }
}
