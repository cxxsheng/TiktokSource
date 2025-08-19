package com.ss.android.ugc.aweme.homepage.cta.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TopCornerLocation {
    public final Position LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TopCornerLocation) {
            return CheckNpe.checkEqual(((TopCornerLocation) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopCornerLocation:%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Position {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Position[] $VALUES;
        public static final Position LEFT;
        public static final Position RIGHT;

        public static EnumEntries<Position> getEntries() {
            return $ENTRIES;
        }

        public static Position[] values() {
            return (Position[]) $VALUES.clone();
        }

        static {
            Position position = new Position("LEFT", 0);
            LEFT = position;
            Position position2 = new Position("RIGHT", 1);
            RIGHT = position2;
            Position[] positionArr = {position, position2};
            $VALUES = positionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(positionArr);
        }

        public static Position valueOf(String str) {
            return (Position) Enum.valueOf(Position.class, str);
        }

        public Position(String str, int i) {
        }
    }

    public TopCornerLocation(Position position, int i) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZ = position;
        this.LIZIZ = i;
    }
}
