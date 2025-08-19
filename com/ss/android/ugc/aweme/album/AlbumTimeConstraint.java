package com.ss.android.ugc.aweme.album;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class AlbumTimeConstraint {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumTimeConstraint[] $VALUES;
    public static final AlbumTimeConstraint HOUR;
    public float value;

    public AlbumTimeConstraint() {
        throw null;
    }

    public static EnumEntries<AlbumTimeConstraint> getEntries() {
        return $ENTRIES;
    }

    public final float getValue() {
        return this.value;
    }

    public static AlbumTimeConstraint[] values() {
        return (AlbumTimeConstraint[]) $VALUES.clone();
    }

    static {
        AlbumTimeConstraint albumTimeConstraint = new AlbumTimeConstraint("HOUR", 0, 0.0f, 1, null);
        HOUR = albumTimeConstraint;
        AlbumTimeConstraint[] albumTimeConstraintArr = {albumTimeConstraint};
        $VALUES = albumTimeConstraintArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumTimeConstraintArr);
    }

    public final void setValue(float f) {
        this.value = f;
    }

    public static AlbumTimeConstraint valueOf(String str) {
        return (AlbumTimeConstraint) Enum.valueOf(AlbumTimeConstraint.class, str);
    }

    public AlbumTimeConstraint(String str, int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this.value = (i2 & 1) != 0 ? -1.0f : f;
    }
}
