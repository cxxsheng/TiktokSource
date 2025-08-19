package com.bytedance.ies.ugc.aweme.script.core;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class RegexInfo {
    public final String flag;
    public long nativePtr;
    public final String regexExp;

    private Object[] getObjects() {
        return new Object[]{this.regexExp, this.flag};
    }

    private final native void release(long j);

    public final RegexInfo copy(String str, String str2) {
        return new RegexInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RegexInfo) {
            return CheckNpe.checkEqual(((RegexInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RegexInfo:%s,%s", getObjects());
    }

    public final String getFlag() {
        return this.flag;
    }

    public final long getNativePtr() {
        return this.nativePtr;
    }

    public final String getRegexExp() {
        return this.regexExp;
    }

    public final void finalize() {
        long j = this.nativePtr;
        if (j == 0) {
            return;
        }
        release(j);
        this.nativePtr = 0L;
    }

    public final boolean isValid() {
        if (this.nativePtr != 0) {
            return true;
        }
        return false;
    }

    public final void setNativePtr(long j) {
        this.nativePtr = j;
    }

    public RegexInfo(String str, String str2) {
        this.regexExp = str;
        this.flag = str2;
    }
}
