package com.bytedance.livesdk.preview.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreviewWidgetState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewWidgetState[] $VALUES;
    public static final PreviewWidgetState LOADED;
    public static final PreviewWidgetState LOADING;
    public static final PreviewWidgetState UNLOAD;

    public static EnumEntries<PreviewWidgetState> getEntries() {
        return $ENTRIES;
    }

    public static PreviewWidgetState[] values() {
        return (PreviewWidgetState[]) $VALUES.clone();
    }

    static {
        PreviewWidgetState previewWidgetState = new PreviewWidgetState("LOADING", 0);
        LOADING = previewWidgetState;
        PreviewWidgetState previewWidgetState2 = new PreviewWidgetState("LOADED", 1);
        LOADED = previewWidgetState2;
        PreviewWidgetState previewWidgetState3 = new PreviewWidgetState("UNLOAD", 2);
        UNLOAD = previewWidgetState3;
        PreviewWidgetState[] previewWidgetStateArr = {previewWidgetState, previewWidgetState2, previewWidgetState3};
        $VALUES = previewWidgetStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewWidgetStateArr);
    }

    public static PreviewWidgetState valueOf(String str) {
        return (PreviewWidgetState) Enum.valueOf(PreviewWidgetState.class, str);
    }

    public PreviewWidgetState(String str, int i) {
    }
}
