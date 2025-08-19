package com.ss.android.ugc.aweme.dylite_assistant.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AssistantGuideStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AssistantGuideStyle[] $VALUES;
    public static final AssistantGuideStyle LUCKY_BAG_BUBBLE;
    public static final AssistantGuideStyle PENDANT_LOTTIE_GUIDE;
    public static final AssistantGuideStyle PENDANT_SCHEDULE;
    public final int style;

    public static EnumEntries<AssistantGuideStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static AssistantGuideStyle[] values() {
        return (AssistantGuideStyle[]) $VALUES.clone();
    }

    static {
        AssistantGuideStyle assistantGuideStyle = new AssistantGuideStyle("LUCKY_BAG_BUBBLE", 0, 0);
        LUCKY_BAG_BUBBLE = assistantGuideStyle;
        AssistantGuideStyle assistantGuideStyle2 = new AssistantGuideStyle("PENDANT_SCHEDULE", 1, 1);
        PENDANT_SCHEDULE = assistantGuideStyle2;
        AssistantGuideStyle assistantGuideStyle3 = new AssistantGuideStyle("PENDANT_LOTTIE_GUIDE", 2, 2);
        PENDANT_LOTTIE_GUIDE = assistantGuideStyle3;
        AssistantGuideStyle[] assistantGuideStyleArr = {assistantGuideStyle, assistantGuideStyle2, assistantGuideStyle3};
        $VALUES = assistantGuideStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(assistantGuideStyleArr);
    }

    public static AssistantGuideStyle valueOf(String str) {
        return (AssistantGuideStyle) Enum.valueOf(AssistantGuideStyle.class, str);
    }

    public AssistantGuideStyle(String str, int i, int i2) {
        this.style = i2;
    }
}
