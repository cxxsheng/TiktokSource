package com.bytedance.pitaya.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PTYError implements ReflectionCall {
    public final int code;
    public final String domain;
    public final List<String> stacks;
    public final int subCode;
    public final String summary;

    public final PTYError copy(String str, int i, int i2, String str2, List<String> list) {
        return new PTYError(str, i, i2, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYError)) {
            return false;
        }
        PTYError pTYError = (PTYError) obj;
        return Intrinsics.areEqual(this.domain, pTYError.domain) && this.code == pTYError.code && this.subCode == pTYError.subCode && Intrinsics.areEqual(this.summary, pTYError.summary) && Intrinsics.areEqual(this.stacks, pTYError.stacks);
    }

    public int hashCode() {
        String str = this.domain;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.code) * 31) + this.subCode) * 31;
        String str2 = this.summary;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.stacks;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYError(domain=");
        sb.append(this.domain);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", subCode=");
        sb.append(this.subCode);
        sb.append(", summary=");
        sb.append(this.summary);
        sb.append(", stacks=");
        sb.append(this.stacks);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<String> getStacks() {
        return this.stacks;
    }

    public final int getSubCode() {
        return this.subCode;
    }

    public final String getSummary() {
        return this.summary;
    }

    public PTYError(String str, int i, int i2, String str2, List<String> list) {
        this.domain = str;
        this.code = i;
        this.subCode = i2;
        this.summary = str2;
        this.stacks = list;
    }
}
