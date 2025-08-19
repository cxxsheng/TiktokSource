package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceNameAlias {
    public final String createFeatureName;
    public final String packName;
    public final String reportName;

    public final SequenceNameAlias copy(String str, String str2, String str3) {
        return new SequenceNameAlias(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SequenceNameAlias)) {
            return false;
        }
        SequenceNameAlias sequenceNameAlias = (SequenceNameAlias) obj;
        return Intrinsics.areEqual(this.createFeatureName, sequenceNameAlias.createFeatureName) && Intrinsics.areEqual(this.packName, sequenceNameAlias.packName) && Intrinsics.areEqual(this.reportName, sequenceNameAlias.reportName);
    }

    public int hashCode() {
        String str = this.createFeatureName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.packName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.reportName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SequenceNameAlias(createFeatureName=");
        sb.append(this.createFeatureName);
        sb.append(", packName=");
        sb.append(this.packName);
        sb.append(", reportName=");
        sb.append(this.reportName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreateFeatureName() {
        return this.createFeatureName;
    }

    public final String getPackName() {
        return this.packName;
    }

    public final String getReportName() {
        return this.reportName;
    }

    public SequenceNameAlias() {
        this(null, null, null);
    }

    public SequenceNameAlias(String str, String str2, String str3) {
        this.createFeatureName = str;
        this.packName = str2;
        this.reportName = str3;
    }
}
