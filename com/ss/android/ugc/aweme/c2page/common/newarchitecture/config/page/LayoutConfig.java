package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page;

import X.C1B7D;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LayoutConfig {
    public final int LIZ;
    public final Alignment LIZIZ;
    public final LayoutStrategy LIZJ;

    public LayoutConfig() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LayoutConfig) {
            return CheckNpe.checkEqual(((LayoutConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayoutConfig:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class Alignment {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Alignment[] $VALUES;
        public static final Alignment GRID;
        public static final Alignment WATER_FALL;

        public static EnumEntries<Alignment> getEntries() {
            return $ENTRIES;
        }

        public static Alignment[] values() {
            return (Alignment[]) $VALUES.clone();
        }

        static {
            Alignment alignment = new Alignment("WATER_FALL", 0);
            WATER_FALL = alignment;
            Alignment alignment2 = new Alignment("GRID", 1);
            GRID = alignment2;
            Alignment[] alignmentArr = {alignment, alignment2};
            $VALUES = alignmentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(alignmentArr);
        }

        public static Alignment valueOf(String str) {
            return (Alignment) Enum.valueOf(Alignment.class, str);
        }

        public Alignment(String str, int i) {
        }
    }

    public /* synthetic */ LayoutConfig(int i) {
        this(2, Alignment.WATER_FALL, C1B7D.LIZJ);
    }

    public LayoutConfig(int i, Alignment alignment, LayoutStrategy layoutStrategy) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(layoutStrategy, "layoutStrategy");
        this.LIZ = i;
        this.LIZIZ = alignment;
        this.LIZJ = layoutStrategy;
    }
}
