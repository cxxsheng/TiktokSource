package com.bytedance.gkfs.storage;

import X.C2221131Bpk;
import X.C2221211Bps;
import X.C2221271Bpy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ChunkIndexingInfo {
    public final Lazy LIZ;
    public final transient C2221271Bpy LIZIZ;
    public final C2221131Bpk LIZJ;
    public final String[] LIZLLL;
    public final transient C2221211Bps LJ;
    public final transient long LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkIndexingInfo(id=");
        sb.append(this.LIZIZ);
        sb.append(", blockId=");
        sb.append(this.LIZJ);
        sb.append(", reference=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", blockInfo=");
        sb.append(this.LJ);
        sb.append(", timeCost=");
        sb.append(this.LJFF);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ChunkIndexingInfo.class, cls)) {
            return false;
        }
        if (obj != null) {
            ChunkIndexingInfo chunkIndexingInfo = (ChunkIndexingInfo) obj;
            if (!(!Intrinsics.areEqual(this.LIZIZ, chunkIndexingInfo.LIZIZ)) && !(!Intrinsics.areEqual(this.LIZJ, chunkIndexingInfo.LIZJ)) && !(!Intrinsics.areEqual(this.LJ, chunkIndexingInfo.LJ))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.gkfs.storage.ChunkIndexingInfo");
    }

    public /* synthetic */ ChunkIndexingInfo(C2221271Bpy c2221271Bpy, C2221131Bpk c2221131Bpk, String[] strArr, long j) {
        this(c2221271Bpy, c2221131Bpk, strArr, new C2221211Bps(0), j);
    }

    public ChunkIndexingInfo(C2221271Bpy c2221271Bpy, C2221131Bpk c2221131Bpk, String[] strArr, C2221211Bps c2221211Bps, long j) {
        this.LIZIZ = c2221271Bpy;
        this.LIZJ = c2221131Bpk;
        this.LIZLLL = strArr;
        this.LJ = c2221211Bps;
        this.LJFF = j;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 101));
    }

    public static ChunkIndexingInfo LIZ(ChunkIndexingInfo chunkIndexingInfo, C2221271Bpy c2221271Bpy, String[] strArr, C2221211Bps c2221211Bps, long j, int i) {
        C2221131Bpk c2221131Bpk;
        long j2 = j;
        C2221211Bps c2221211Bps2 = c2221211Bps;
        String[] strArr2 = strArr;
        C2221271Bpy c2221271Bpy2 = c2221271Bpy;
        if ((i & 1) != 0) {
            c2221271Bpy2 = chunkIndexingInfo.LIZIZ;
        }
        if ((i & 2) != 0) {
            c2221131Bpk = chunkIndexingInfo.LIZJ;
        } else {
            c2221131Bpk = null;
        }
        if ((i & 4) != 0) {
            strArr2 = chunkIndexingInfo.LIZLLL;
        }
        if ((i & 8) != 0) {
            c2221211Bps2 = chunkIndexingInfo.LJ;
        }
        if ((i & 16) != 0) {
            j2 = chunkIndexingInfo.LJFF;
        }
        chunkIndexingInfo.getClass();
        return new ChunkIndexingInfo(c2221271Bpy2, c2221131Bpk, strArr2, c2221211Bps2, j2);
    }
}
