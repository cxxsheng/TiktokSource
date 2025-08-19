package com.bytedance.bdp.appbase.strategy.sensitive;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SensitiveSettings {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final byte LIZLLL;
    public final byte LJ;
    public final byte LJFF;
    public final byte LJI;
    public final byte LJII;
    public final byte LJIIIIZZ;
    public final HashSet<String> LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final HashMap<String, ArrayList<String>> LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public SensitiveSettings() {
        this(false, (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (byte) (0 == true ? 1 : 0), (byte) (0 == true ? 1 : 0), (byte) (0 == true ? 1 : 0), (byte) (0 == true ? 1 : 0), (byte) (0 == true ? 1 : 0), (byte) (0 == true ? 1 : 0), (String) null, (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (HashMap) (0 == true ? 1 : 0), 16383);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Byte.valueOf(this.LIZLLL), Byte.valueOf(this.LJ), Byte.valueOf(this.LJFF), Byte.valueOf(this.LJI), Byte.valueOf(this.LJII), Byte.valueOf(this.LJIIIIZZ), this.LJIIIZ, this.LJIIJ, Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), this.LJIILIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SensitiveSettings) {
            return CheckNpe.checkEqual(((SensitiveSettings) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SensitiveSettings:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getCorpusMinVersion() {
        return this.LJIIJ;
    }

    public final byte getEnableCompoundWord() {
        return this.LJIIIIZZ;
    }

    public final boolean getEnableDetection() {
        return this.LIZ;
    }

    public final byte getEnableExemptWord() {
        return this.LIZLLL;
    }

    public final byte getEnableFullWordMatch() {
        return this.LJFF;
    }

    public final byte getEnableNewDelete() {
        return this.LJII;
    }

    public final byte getEnablePureAlphaMatch() {
        return this.LJ;
    }

    public final boolean getEnableSensitiveMask() {
        return this.LIZJ;
    }

    public final byte getEnableUrlFilter() {
        return this.LJI;
    }

    public final HashSet<String> getExemptMicroApps() {
        return this.LJIIIZ;
    }

    public SensitiveSettings(boolean z, boolean z2, boolean z3, byte b, byte b2, byte b3, byte b4, byte b5, byte b6, HashSet<String> exemptMicroApps, String corpusMinVersion, boolean z4, boolean z5, HashMap<String, ArrayList<String>> regexCombos) {
        Intrinsics.checkNotNullParameter(exemptMicroApps, "exemptMicroApps");
        Intrinsics.checkNotNullParameter(corpusMinVersion, "corpusMinVersion");
        Intrinsics.checkNotNullParameter(regexCombos, "regexCombos");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = b;
        this.LJ = b2;
        this.LJFF = b3;
        this.LJI = b4;
        this.LJII = b5;
        this.LJIIIIZZ = b6;
        this.LJIIIZ = exemptMicroApps;
        this.LJIIJ = corpusMinVersion;
        this.LJIIJJI = z4;
        this.LJIIL = z5;
        this.LJIILIIL = regexCombos;
    }

    public /* synthetic */ SensitiveSettings(boolean z, boolean z2, boolean z3, byte b, byte b2, byte b3, byte b4, byte b5, byte b6, String str, boolean z4, boolean z5, HashMap map, int i) {
        HashSet hashSet;
        HashMap map2 = map;
        boolean z6 = z5;
        boolean z7 = z4;
        byte b7 = b6;
        byte b8 = b5;
        byte b9 = b4;
        byte b10 = b3;
        byte b11 = b2;
        String str2 = str;
        byte b12 = b;
        boolean z8 = z3;
        boolean z9 = z2;
        boolean z10 = (i & 1) != 0 ? true : z;
        z9 = (i & 2) != 0 ? true : z9;
        z8 = (i & 4) != 0 ? false : z8;
        b12 = (i & 8) != 0 ? (byte) 1 : b12;
        b11 = (i & 16) != 0 ? (byte) 1 : b11;
        b10 = (i & 32) != 0 ? (byte) 0 : b10;
        b9 = (i & 64) != 0 ? (byte) 1 : b9;
        b8 = (i & 128) != 0 ? (byte) 1 : b8;
        b7 = (i & 256) != 0 ? (byte) 1 : b7;
        if ((i & 512) != 0) {
            hashSet = new HashSet();
        } else {
            hashSet = null;
        }
        this(z10, z9, z8, b12, b11, b10, b9, b8, b7, (HashSet<String>) hashSet, (i & 1024) != 0 ? "" : str2, (i & 2048) != 0 ? true : z7, (i & 4096) != 0 ? false : z6, (HashMap<String, ArrayList<String>>) ((i & 8192) != 0 ? new HashMap() : map2));
    }
}
