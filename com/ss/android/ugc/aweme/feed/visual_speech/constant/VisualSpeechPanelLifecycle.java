package com.ss.android.ugc.aweme.feed.visual_speech.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class VisualSpeechPanelLifecycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VisualSpeechPanelLifecycle[] $VALUES;
    public static final VisualSpeechPanelLifecycle HIDDEN;
    public static final VisualSpeechPanelLifecycle HIDING;
    public static final VisualSpeechPanelLifecycle SHOW;
    public static final VisualSpeechPanelLifecycle SHOWING;

    public static EnumEntries<VisualSpeechPanelLifecycle> getEntries() {
        return $ENTRIES;
    }

    public static VisualSpeechPanelLifecycle[] values() {
        return (VisualSpeechPanelLifecycle[]) $VALUES.clone();
    }

    static {
        VisualSpeechPanelLifecycle visualSpeechPanelLifecycle = new VisualSpeechPanelLifecycle("SHOWING", 0);
        SHOWING = visualSpeechPanelLifecycle;
        VisualSpeechPanelLifecycle visualSpeechPanelLifecycle2 = new VisualSpeechPanelLifecycle("SHOW", 1);
        SHOW = visualSpeechPanelLifecycle2;
        VisualSpeechPanelLifecycle visualSpeechPanelLifecycle3 = new VisualSpeechPanelLifecycle("HIDING", 2);
        HIDING = visualSpeechPanelLifecycle3;
        VisualSpeechPanelLifecycle visualSpeechPanelLifecycle4 = new VisualSpeechPanelLifecycle("HIDDEN", 3);
        HIDDEN = visualSpeechPanelLifecycle4;
        VisualSpeechPanelLifecycle[] visualSpeechPanelLifecycleArr = {visualSpeechPanelLifecycle, visualSpeechPanelLifecycle2, visualSpeechPanelLifecycle3, visualSpeechPanelLifecycle4};
        $VALUES = visualSpeechPanelLifecycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(visualSpeechPanelLifecycleArr);
    }

    public static VisualSpeechPanelLifecycle valueOf(String str) {
        return (VisualSpeechPanelLifecycle) Enum.valueOf(VisualSpeechPanelLifecycle.class, str);
    }

    public VisualSpeechPanelLifecycle(String str, int i) {
    }
}
