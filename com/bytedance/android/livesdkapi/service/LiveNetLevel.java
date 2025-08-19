package com.bytedance.android.livesdkapi.service;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public abstract class LiveNetLevel {
    public final int level;
    public final int value;

    public final int getLevel() {
        return this.level;
    }

    public final int getValue() {
        return this.value;
    }

    public static final class Offline extends LiveNetLevel {
        public static final Offline INSTANCE = new Offline();

        public Offline() {
            super(-1, -1);
        }
    }

    public static final class Unknown extends LiveNetLevel {
        public static final Unknown INSTANCE = new Unknown();

        public Unknown() {
            super(-2, -2);
        }
    }

    public static final class ExtremelyPoor extends LiveNetLevel {
        public final int LIZ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ExtremelyPoor) {
                return CheckNpe.checkEqual(((ExtremelyPoor) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LiveNetLevel$ExtremelyPoor:%s", LIZ());
        }

        public ExtremelyPoor(int i) {
            super(1, i);
            this.LIZ = i;
        }
    }

    public static final class Good extends LiveNetLevel {
        public final int LIZ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Good) {
                return CheckNpe.checkEqual(((Good) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LiveNetLevel$Good:%s", LIZ());
        }

        public Good(int i) {
            super(4, i);
            this.LIZ = i;
        }
    }

    public static final class Normal extends LiveNetLevel {
        public final int LIZ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Normal) {
                return CheckNpe.checkEqual(((Normal) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LiveNetLevel$Normal:%s", LIZ());
        }

        public Normal(int i) {
            super(3, i);
            this.LIZ = i;
        }
    }

    public static final class Poor extends LiveNetLevel {
        public final int LIZ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Poor) {
                return CheckNpe.checkEqual(((Poor) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LiveNetLevel$Poor:%s", LIZ());
        }

        public Poor(int i) {
            super(2, i);
            this.LIZ = i;
        }
    }

    public LiveNetLevel(int i, int i2) {
        this.level = i;
        this.value = i2;
    }
}
