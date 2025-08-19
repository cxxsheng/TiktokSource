package com.bytedance.unisus.unicorn;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LoadScriptSample {
    public final boolean cacheAccepted;
    public final boolean cacheHit;
    public final int cacheSize;
    public final int codeSize;
    public final long compileStart;
    public final long end;
    public final long executeStart;
    public final long loadCacheStart;
    public final String path;
    public final long start;

    public final String component1() {
        return this.path;
    }

    public final boolean component10() {
        return this.cacheAccepted;
    }

    public final long component2() {
        return this.start;
    }

    public final long component3() {
        return this.loadCacheStart;
    }

    public final long component4() {
        return this.compileStart;
    }

    public final long component5() {
        return this.executeStart;
    }

    public final long component6() {
        return this.end;
    }

    public final int component7() {
        return this.codeSize;
    }

    public final int component8() {
        return this.cacheSize;
    }

    public final boolean component9() {
        return this.cacheHit;
    }

    public final LoadScriptSample copy(String str, long j, long j2, long j3, long j4, long j5, int i, int i2, boolean z, boolean z2) {
        return new LoadScriptSample(str, j, j2, j3, j4, j5, i, i2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadScriptSample)) {
            return false;
        }
        LoadScriptSample loadScriptSample = (LoadScriptSample) obj;
        return Intrinsics.areEqual(this.path, loadScriptSample.path) && this.start == loadScriptSample.start && this.loadCacheStart == loadScriptSample.loadCacheStart && this.compileStart == loadScriptSample.compileStart && this.executeStart == loadScriptSample.executeStart && this.end == loadScriptSample.end && this.codeSize == loadScriptSample.codeSize && this.cacheSize == loadScriptSample.cacheSize && this.cacheHit == loadScriptSample.cacheHit && this.cacheAccepted == loadScriptSample.cacheAccepted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.path;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.start;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.loadCacheStart;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.compileStart;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.executeStart;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.end;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.codeSize) * 31) + this.cacheSize) * 31;
        boolean z = this.cacheHit;
        int i6 = z;
        if (z != 0) {
            i6 = 1;
        }
        return ((i5 + i6) * 31) + (this.cacheAccepted ? 1 : 0);
    }

    public String toString() {
        String strRelease;
        String str;
        if (this.codeSize == -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoadScriptSample {\n  path      : \"");
            sb.append(this.path);
            sb.append("\"\n  start     : ");
            sb.append(this.start);
            sb.append("\n  load code : ");
            sb.append(this.loadCacheStart - this.start);
            sb.append(" \n  total     : ");
            sb.append(this.end - this.start);
            sb.append("\n} loadFile failed");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LoadScriptSample {\n  path      : \"");
        sb2.append(this.path);
        sb2.append("\"\n  start     : ");
        sb2.append(this.start);
        sb2.append("\n  load code : ");
        sb2.append(this.loadCacheStart - this.start);
        sb2.append(" \n  load cache: ");
        sb2.append(this.compileStart - this.loadCacheStart);
        sb2.append("\n  compile   : ");
        sb2.append(this.executeStart - this.compileStart);
        sb2.append("\n  execute   : ");
        sb2.append(this.end - this.executeStart);
        sb2.append("\n  total     : ");
        sb2.append(this.end - this.start);
        sb2.append("\n  code size : ");
        sb2.append(this.codeSize);
        sb2.append("\n  cache     : ");
        if (this.cacheHit) {
            StringBuilder sb3 = StringBuilderCache.get();
            if (this.cacheAccepted) {
                str = "accepted";
            } else {
                str = "rejected";
            }
            sb3.append(str);
            sb3.append(", size ");
            sb3.append(this.cacheSize);
            strRelease = StringBuilderCache.release(sb3);
        } else {
            strRelease = "miss";
        }
        sb2.append(strRelease);
        sb2.append("\n}");
        return StringBuilderCache.release(sb2);
    }

    public LoadScriptSample(String str, long j, long j2, long j3, long j4, long j5, int i, int i2, boolean z, boolean z2) {
        this.path = str;
        this.start = j;
        this.loadCacheStart = j2;
        this.compileStart = j3;
        this.executeStart = j4;
        this.end = j5;
        this.codeSize = i;
        this.cacheSize = i2;
        this.cacheHit = z;
        this.cacheAccepted = z2;
    }
}
