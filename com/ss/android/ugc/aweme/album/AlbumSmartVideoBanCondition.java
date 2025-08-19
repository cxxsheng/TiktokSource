package com.ss.android.ugc.aweme.album;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public abstract class AlbumSmartVideoBanCondition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumSmartVideoBanCondition[] $VALUES;
    public static final AlbumSmartVideoBanCondition NORMAL;
    public static final AlbumSmartVideoBanCondition NO_VIDEO_INCLUDED;

    public AlbumSmartVideoBanCondition() {
        throw null;
    }

    public static EnumEntries<AlbumSmartVideoBanCondition> getEntries() {
        return $ENTRIES;
    }

    public abstract boolean checkBanCondition(List<? extends MediaModel> list);

    public static AlbumSmartVideoBanCondition[] values() {
        return (AlbumSmartVideoBanCondition[]) $VALUES.clone();
    }

    static {
        AlbumSmartVideoBanCondition albumSmartVideoBanCondition = new AlbumSmartVideoBanCondition("NORMAL", 0) { // from class: com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition.NORMAL
            @Override // com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition
            public boolean checkBanCondition(List<? extends MediaModel> selectMedias) {
                Intrinsics.checkNotNullParameter(selectMedias, "selectMedias");
                return selectMedias.isEmpty();
            }
        };
        NORMAL = albumSmartVideoBanCondition;
        AlbumSmartVideoBanCondition albumSmartVideoBanCondition2 = new AlbumSmartVideoBanCondition("NO_VIDEO_INCLUDED", 1) { // from class: com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition.NO_VIDEO_INCLUDED
            @Override // com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition
            public boolean checkBanCondition(List<? extends MediaModel> selectMedias) {
                Intrinsics.checkNotNullParameter(selectMedias, "selectMedias");
                if (!(selectMedias instanceof Collection) || !selectMedias.isEmpty()) {
                    Iterator<T> it = selectMedias.iterator();
                    while (it.hasNext()) {
                        if (((MediaModel) it.next()).isVideoType()) {
                            return false;
                        }
                    }
                }
                return true;
            }
        };
        NO_VIDEO_INCLUDED = albumSmartVideoBanCondition2;
        AlbumSmartVideoBanCondition[] albumSmartVideoBanConditionArr = {albumSmartVideoBanCondition, albumSmartVideoBanCondition2};
        $VALUES = albumSmartVideoBanConditionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumSmartVideoBanConditionArr);
    }

    public static AlbumSmartVideoBanCondition valueOf(String str) {
        return (AlbumSmartVideoBanCondition) Enum.valueOf(AlbumSmartVideoBanCondition.class, str);
    }

    public AlbumSmartVideoBanCondition(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
