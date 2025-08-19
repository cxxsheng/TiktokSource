package com.bytedance.forest.model;

import X.C1530730ppM;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class ErrorInfo {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;
    public int LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public int errorCode;

    public enum Type {
        Pipeline,
        Memory,
        Gecko,
        Builtin,
        CDN,
        PostProcess
    }

    public ErrorInfo() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorInfo)) {
            return false;
        }
        ErrorInfo errorInfo = (ErrorInfo) obj;
        return Intrinsics.areEqual(this.LJII, errorInfo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, errorInfo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, errorInfo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, errorInfo.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, errorInfo.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, errorInfo.LJIIL);
    }

    public final int hashCode() {
        String str = this.LJII;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.LJIIL;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public String toString() {
        String strRelease = "";
        if (!StringsKt__StringsKt.isBlank(this.LJIIJJI)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append("pipelineError:");
            sb.append(this.LJIIJJI);
            sb.append(' ');
            strRelease = StringBuilderCache.release(sb);
        }
        if (!StringsKt__StringsKt.isBlank(this.LJII)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("memoryError:");
            sb2.append(this.LJII);
            sb2.append(' ');
            strRelease = StringBuilderCache.release(sb2);
        }
        if (!StringsKt__StringsKt.isBlank(this.LJIIIIZZ)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("geckoError:");
            sb3.append(this.LJIIIIZZ);
            sb3.append(' ');
            strRelease = StringBuilderCache.release(sb3);
        }
        if (!StringsKt__StringsKt.isBlank(this.LJIIIZ)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append("builtinError:");
            sb4.append(this.LJIIIZ);
            sb4.append(' ');
            strRelease = StringBuilderCache.release(sb4);
        }
        if (!StringsKt__StringsKt.isBlank(this.LJIIJ)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append("cdnError:");
            sb5.append(this.LJIIJ);
            sb5.append(' ');
            strRelease = StringBuilderCache.release(sb5);
        }
        if (!StringsKt__StringsKt.isBlank(this.LJIIL)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease);
            sb6.append("postProcessError:");
            sb6.append(this.LJIIL);
            return StringBuilderCache.release(sb6);
        }
        return strRelease;
    }

    public ErrorInfo(int i) {
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJ = "";
        this.LJI = "";
    }

    public final void LIZ(ErrorInfo errorInfo, Type... typeArr) {
        this.errorCode = errorInfo.errorCode;
        this.LIZ = errorInfo.LIZ;
        this.LIZIZ = errorInfo.LIZIZ;
        this.LIZJ = errorInfo.LIZJ;
        this.LJII = errorInfo.LJII;
        this.LJIIIIZZ = errorInfo.LJIIIIZZ;
        this.LJIIIZ = errorInfo.LJIIIZ;
        this.LJIIJ = errorInfo.LJIIJ;
        this.LJIIL = errorInfo.LJIIJJI;
        this.LJIIL = errorInfo.LJIIL;
        for (Type type : typeArr) {
            int iLIZIZ = LIZIZ(type, 1, "");
            int i = this.errorCode;
            int i2 = iLIZIZ * 10;
            this.errorCode = ((i / i2) * i2) + (i % iLIZIZ);
        }
    }

    public final void LIZJ(Type type, int i, String str) {
        this.errorCode += LIZIZ(type, i, str);
    }

    public final int LIZIZ(Type type, int i, String str) {
        int i2 = C1530730ppM.LIZ[type.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            this.LJIIJJI = str;
                            return i;
                        }
                        this.LJIIL = str;
                        return i * 100000;
                    }
                    this.LJIIJ = str;
                    return i * 10000;
                }
                this.LJIIIZ = str;
                return i * 1000;
            }
            this.LIZ = i;
            this.LJIIIIZZ = str;
            return i * 100;
        }
        this.LJII = str;
        return i * 10;
    }
}
