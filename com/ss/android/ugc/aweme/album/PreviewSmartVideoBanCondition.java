package com.ss.android.ugc.aweme.album;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public abstract class PreviewSmartVideoBanCondition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewSmartVideoBanCondition[] $VALUES;
    public static final PreviewSmartVideoBanCondition ALL;
    public static final PreviewSmartVideoBanCondition NOT_VIDEO;

    public PreviewSmartVideoBanCondition() {
        throw null;
    }

    public static EnumEntries<PreviewSmartVideoBanCondition> getEntries() {
        return $ENTRIES;
    }

    public abstract boolean checkBanCondition(MediaModel mediaModel);

    public static PreviewSmartVideoBanCondition[] values() {
        return (PreviewSmartVideoBanCondition[]) $VALUES.clone();
    }

    static {
        PreviewSmartVideoBanCondition previewSmartVideoBanCondition = new PreviewSmartVideoBanCondition("ALL", 0) { // from class: com.ss.android.ugc.aweme.album.PreviewSmartVideoBanCondition.ALL
            @Override // com.ss.android.ugc.aweme.album.PreviewSmartVideoBanCondition
            public boolean checkBanCondition(MediaModel mediaModel) {
                Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
                return true;
            }
        };
        ALL = previewSmartVideoBanCondition;
        PreviewSmartVideoBanCondition previewSmartVideoBanCondition2 = new PreviewSmartVideoBanCondition("NOT_VIDEO", 1) { // from class: com.ss.android.ugc.aweme.album.PreviewSmartVideoBanCondition.NOT_VIDEO
            @Override // com.ss.android.ugc.aweme.album.PreviewSmartVideoBanCondition
            public boolean checkBanCondition(MediaModel mediaModel) {
                Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
                return !mediaModel.isVideoType();
            }
        };
        NOT_VIDEO = previewSmartVideoBanCondition2;
        PreviewSmartVideoBanCondition[] previewSmartVideoBanConditionArr = {previewSmartVideoBanCondition, previewSmartVideoBanCondition2};
        $VALUES = previewSmartVideoBanConditionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewSmartVideoBanConditionArr);
    }

    public static PreviewSmartVideoBanCondition valueOf(String str) {
        return (PreviewSmartVideoBanCondition) Enum.valueOf(PreviewSmartVideoBanCondition.class, str);
    }

    public PreviewSmartVideoBanCondition(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
