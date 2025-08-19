package com.bytedance.livesdk.preview.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PreviewViewHolderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewViewHolderType[] $VALUES;
    public static final PreviewViewHolderType DEFAUT;
    public static final PreviewViewHolderType DetailAdLiveViewHolder;
    public static final PreviewViewHolderType DetailPreviewLiveViewHolder;
    public static final PreviewViewHolderType FeedCommonLiveViewHolder;
    public static final PreviewViewHolderType FeedVoipShareLiveViewHolder;

    public static EnumEntries<PreviewViewHolderType> getEntries() {
        return $ENTRIES;
    }

    public static PreviewViewHolderType[] values() {
        return (PreviewViewHolderType[]) $VALUES.clone();
    }

    static {
        PreviewViewHolderType previewViewHolderType = new PreviewViewHolderType("DEFAUT", 0);
        DEFAUT = previewViewHolderType;
        PreviewViewHolderType previewViewHolderType2 = new PreviewViewHolderType("DetailAdLiveViewHolder", 1);
        DetailAdLiveViewHolder = previewViewHolderType2;
        PreviewViewHolderType previewViewHolderType3 = new PreviewViewHolderType("DetailPreviewLiveViewHolder", 2);
        DetailPreviewLiveViewHolder = previewViewHolderType3;
        PreviewViewHolderType previewViewHolderType4 = new PreviewViewHolderType("FeedCommonLiveViewHolder", 3);
        FeedCommonLiveViewHolder = previewViewHolderType4;
        PreviewViewHolderType previewViewHolderType5 = new PreviewViewHolderType("FeedVoipShareLiveViewHolder", 4);
        FeedVoipShareLiveViewHolder = previewViewHolderType5;
        PreviewViewHolderType[] previewViewHolderTypeArr = {previewViewHolderType, previewViewHolderType2, previewViewHolderType3, previewViewHolderType4, previewViewHolderType5};
        $VALUES = previewViewHolderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewViewHolderTypeArr);
    }

    public static PreviewViewHolderType valueOf(String str) {
        return (PreviewViewHolderType) Enum.valueOf(PreviewViewHolderType.class, str);
    }

    public PreviewViewHolderType(String str, int i) {
    }
}
