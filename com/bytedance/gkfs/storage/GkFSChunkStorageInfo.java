package com.bytedance.gkfs.storage;

import X.C2221271Bpy;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GkFSChunkStorageInfo {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 509));
    public final C2221271Bpy LIZIZ;
    public final File LIZJ;
    public final Function0<InputStream> LIZLLL;
    public final ChunkIndexingInfo LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final int LJIIIIZZ;

    public final int LIZIZ() {
        return ((Number) this.LIZ.getValue()).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GkFSChunkStorageInfo)) {
            return false;
        }
        GkFSChunkStorageInfo gkFSChunkStorageInfo = (GkFSChunkStorageInfo) obj;
        return Intrinsics.areEqual(this.LIZIZ, gkFSChunkStorageInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, gkFSChunkStorageInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, gkFSChunkStorageInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, gkFSChunkStorageInfo.LJ) && this.LJFF == gkFSChunkStorageInfo.LJFF && this.LJI == gkFSChunkStorageInfo.LJI && this.LJII == gkFSChunkStorageInfo.LJII && this.LJIIIIZZ == gkFSChunkStorageInfo.LJIIIIZZ;
    }

    public final int hashCode() {
        C2221271Bpy c2221271Bpy = this.LIZIZ;
        int iHashCode = (c2221271Bpy != null ? c2221271Bpy.hashCode() : 0) * 31;
        File file = this.LIZJ;
        int iHashCode2 = (iHashCode + (file != null ? file.hashCode() : 0)) * 31;
        Function0<InputStream> function0 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (function0 != null ? function0.hashCode() : 0)) * 31;
        ChunkIndexingInfo chunkIndexingInfo = this.LJ;
        int iHashCode4 = (iHashCode3 + (chunkIndexingInfo != null ? chunkIndexingInfo.hashCode() : 0)) * 31;
        long j = this.LJFF;
        int i = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJII;
        return ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GkFSChunkStorageInfo(identity=");
        sb.append(this.LIZIZ);
        sb.append(", chunkReaderProvider=");
        sb.append(this.LIZLLL);
        sb.append(", indexing=");
        sb.append(this.LJ);
        sb.append(", lockCost=");
        sb.append(this.LJFF);
        sb.append(", ioCost=");
        sb.append(this.LJI);
        sb.append(", timeCost=");
        sb.append(this.LJII);
        sb.append(", size=");
        sb.append(this.LJIIIIZZ);
        sb.append(", dilutedSize=");
        sb.append(LIZIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static GkFSChunkStorageInfo LIZ(GkFSChunkStorageInfo gkFSChunkStorageInfo, Function0 function0, long j, long j2, int i) {
        C2221271Bpy c2221271Bpy;
        File file;
        long j3;
        int i2;
        long j4 = j2;
        long j5 = j;
        Function0 function02 = function0;
        ChunkIndexingInfo chunkIndexingInfo = null;
        if ((i & 1) != 0) {
            c2221271Bpy = gkFSChunkStorageInfo.LIZIZ;
        } else {
            c2221271Bpy = null;
        }
        if ((i & 2) != 0) {
            file = gkFSChunkStorageInfo.LIZJ;
        } else {
            file = null;
        }
        if ((i & 4) != 0) {
            function02 = gkFSChunkStorageInfo.LIZLLL;
        }
        if ((i & 8) != 0) {
            chunkIndexingInfo = gkFSChunkStorageInfo.LJ;
        }
        if ((i & 16) != 0) {
            j3 = gkFSChunkStorageInfo.LJFF;
        } else {
            j3 = 0;
        }
        if ((i & 32) != 0) {
            j5 = gkFSChunkStorageInfo.LJI;
        }
        if ((i & 64) != 0) {
            j4 = gkFSChunkStorageInfo.LJII;
        }
        if ((i & 128) != 0) {
            i2 = gkFSChunkStorageInfo.LJIIIIZZ;
        } else {
            i2 = 0;
        }
        gkFSChunkStorageInfo.getClass();
        return new GkFSChunkStorageInfo(c2221271Bpy, file, function02, chunkIndexingInfo, j3, j5, j4, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GkFSChunkStorageInfo(C2221271Bpy c2221271Bpy, File file, Function0<? extends InputStream> function0, ChunkIndexingInfo chunkIndexingInfo, long j, long j2, long j3, int i) {
        this.LIZIZ = c2221271Bpy;
        this.LIZJ = file;
        this.LIZLLL = function0;
        this.LJ = chunkIndexingInfo;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = j3;
        this.LJIIIIZZ = i;
    }
}
