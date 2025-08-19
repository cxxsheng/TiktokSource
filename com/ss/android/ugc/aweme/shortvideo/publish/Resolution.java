package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0TM9;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class Resolution {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Resolution) {
            return CheckNpe.checkEqual(((Resolution) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Resolution:%s,%s", LIZIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CompareMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CompareMode[] $VALUES;
        public static final CompareMode ALL_DIMENSION;
        public static final CompareMode ANY_DIMENSION;

        public static EnumEntries<CompareMode> getEntries() {
            return $ENTRIES;
        }

        public static CompareMode[] values() {
            return (CompareMode[]) $VALUES.clone();
        }

        static {
            CompareMode compareMode = new CompareMode("ALL_DIMENSION", 0);
            ALL_DIMENSION = compareMode;
            CompareMode compareMode2 = new CompareMode("ANY_DIMENSION", 1);
            ANY_DIMENSION = compareMode2;
            CompareMode[] compareModeArr = {compareMode, compareMode2};
            $VALUES = compareModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(compareModeArr);
        }

        public static CompareMode valueOf(String str) {
            return (CompareMode) Enum.valueOf(CompareMode.class, str);
        }

        public CompareMode(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScaleMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScaleMode[] $VALUES;
        public static final ScaleMode FIT_CENTER;

        public static EnumEntries<ScaleMode> getEntries() {
            return $ENTRIES;
        }

        public static ScaleMode[] values() {
            return (ScaleMode[]) $VALUES.clone();
        }

        static {
            ScaleMode scaleMode = new ScaleMode();
            FIT_CENTER = scaleMode;
            ScaleMode[] scaleModeArr = {scaleMode};
            $VALUES = scaleModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scaleModeArr);
        }

        public static ScaleMode valueOf(String str) {
            return (ScaleMode) Enum.valueOf(ScaleMode.class, str);
        }
    }

    public Resolution(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        int iMax = Math.max(i, i2);
        this.LIZJ = iMax;
        int iMin = Math.min(i, i2);
        this.LIZLLL = iMin;
        this.LJ = iMax / iMin;
    }

    public final Resolution LIZ(int i, int i2) {
        if (this.LIZ > this.LIZIZ) {
            return new Resolution(i, i2);
        }
        return new Resolution(i2, i);
    }

    public static boolean LIZJ(Resolution resolution, Resolution anotherOne) {
        CompareMode mode = CompareMode.ALL_DIMENSION;
        Intrinsics.checkNotNullParameter(anotherOne, "anotherOne");
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C0TM9.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (resolution.LIZJ >= anotherOne.LIZJ || resolution.LIZLLL >= anotherOne.LIZLLL) {
                    return true;
                }
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (resolution.LIZJ >= anotherOne.LIZJ && resolution.LIZLLL >= anotherOne.LIZLLL) {
            return true;
        }
        return false;
    }

    public static Resolution LIZLLL(Resolution resolution, Resolution target) {
        ScaleMode mode = ScaleMode.FIT_CENTER;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (C0TM9.LIZIZ[mode.ordinal()] == 1) {
            int i = resolution.LIZJ;
            int i2 = target.LIZLLL;
            int i3 = i * i2;
            int i4 = resolution.LIZLLL;
            int i5 = target.LIZJ;
            if (i3 >= i4 * i5) {
                return resolution.LIZ(i5, (int) (i5 / resolution.LJ));
            }
            return resolution.LIZ((int) (i2 * resolution.LJ), i2);
        }
        throw new NoWhenBranchMatchedException();
    }
}
