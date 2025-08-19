package com.google.common.collect;

import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes39.dex */
public final class MapMaker {
    public boolean LIZ;
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public MapMakerInternalMap.Strength LIZLLL;
    public MapMakerInternalMap.Strength LJ;
    public Equivalence<Object> LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Dummy {
        public static final /* synthetic */ Dummy[] $VALUES;
        public static final Dummy VALUE;

        static {
            Dummy dummy = new Dummy();
            VALUE = dummy;
            $VALUES = new Dummy[]{dummy};
        }

        public static Dummy[] values() {
            return (Dummy[]) $VALUES.clone();
        }

        public static Dummy valueOf(String str) {
            return (Dummy) Enum.valueOf(Dummy.class, str);
        }
    }

    public final MapMakerInternalMap.Strength LIZ() {
        return (MapMakerInternalMap.Strength) MoreObjects.firstNonNull(this.LIZLLL, MapMakerInternalMap.Strength.STRONG);
    }

    public final MapMakerInternalMap.Strength LIZIZ() {
        return (MapMakerInternalMap.Strength) MoreObjects.firstNonNull(this.LJ, MapMakerInternalMap.Strength.STRONG);
    }

    public final <K, V> ConcurrentMap<K, V> LIZJ() {
        if (!this.LIZ) {
            int i = this.LIZIZ;
            if (i == -1) {
                i = 16;
            }
            int i2 = this.LIZJ;
            if (i2 == -1) {
                i2 = 4;
            }
            return new ConcurrentHashMap(i, 0.75f, i2);
        }
        return MapMakerInternalMap.create(this);
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        int i = this.LIZIZ;
        if (i != -1) {
            stringHelper.add("initialCapacity", i);
        }
        int i2 = this.LIZJ;
        if (i2 != -1) {
            stringHelper.add("concurrencyLevel", i2);
        }
        MapMakerInternalMap.Strength strength = this.LIZLLL;
        if (strength != null) {
            stringHelper.add("keyStrength", Ascii.toLowerCase(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.LJ;
        if (strength2 != null) {
            stringHelper.add("valueStrength", Ascii.toLowerCase(strength2.toString()));
        }
        if (this.LJFF != null) {
            stringHelper.addValue("keyEquivalence");
        }
        return stringHelper.toString();
    }

    public final void LIZLLL(MapMakerInternalMap.Strength strength) {
        boolean z;
        MapMakerInternalMap.Strength strength2 = this.LIZLLL;
        if (strength2 == null) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z, "Key strength was already set to %s", strength2);
        Preconditions.checkNotNull(strength);
        this.LIZLLL = strength;
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.LIZ = true;
        }
    }
}
