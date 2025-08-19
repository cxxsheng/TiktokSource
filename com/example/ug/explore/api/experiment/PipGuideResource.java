package com.example.ug.explore.api.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PipGuideResource {
    public final String doulite;
    public final String douyin;
    public final String huoshan;

    public final PipGuideResource copy(String str, String str2, String str3) {
        return new PipGuideResource(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PipGuideResource)) {
            return false;
        }
        PipGuideResource pipGuideResource = (PipGuideResource) obj;
        return Intrinsics.areEqual(this.douyin, pipGuideResource.douyin) && Intrinsics.areEqual(this.doulite, pipGuideResource.doulite) && Intrinsics.areEqual(this.huoshan, pipGuideResource.huoshan);
    }

    public int hashCode() {
        String str = this.douyin;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.doulite;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.huoshan;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PipGuideResource(douyin=");
        sb.append(this.douyin);
        sb.append(", doulite=");
        sb.append(this.doulite);
        sb.append(", huoshan=");
        sb.append(this.huoshan);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDoulite() {
        return this.doulite;
    }

    public final String getDouyin() {
        return this.douyin;
    }

    public final String getHuoshan() {
        return this.huoshan;
    }

    public PipGuideResource() {
        this(null, null, null);
    }

    public PipGuideResource(String str, String str2, String str3) {
        this.douyin = str;
        this.doulite = str2;
        this.huoshan = str3;
    }
}
