package com.ss.android.ugc.aweme.openplatform.cardmanagement.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class SelectSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectSource[] $VALUES;
    public static final SelectSource OpenVideoSource;
    public static final SelectSource PreviewRootSource;
    public static final SelectSource ServerSource;
    public static final SelectSource VideoMixedSource;

    public static EnumEntries<SelectSource> getEntries() {
        return $ENTRIES;
    }

    public static SelectSource[] values() {
        return (SelectSource[]) $VALUES.clone();
    }

    static {
        SelectSource selectSource = new SelectSource("VideoMixedSource", 0);
        VideoMixedSource = selectSource;
        SelectSource selectSource2 = new SelectSource("OpenVideoSource", 1);
        OpenVideoSource = selectSource2;
        SelectSource selectSource3 = new SelectSource("PreviewRootSource", 2);
        PreviewRootSource = selectSource3;
        SelectSource selectSource4 = new SelectSource("ServerSource", 3);
        ServerSource = selectSource4;
        SelectSource[] selectSourceArr = {selectSource, selectSource2, selectSource3, selectSource4};
        $VALUES = selectSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectSourceArr);
    }

    public static SelectSource valueOf(String str) {
        return (SelectSource) Enum.valueOf(SelectSource.class, str);
    }

    public SelectSource(String str, int i) {
    }
}
