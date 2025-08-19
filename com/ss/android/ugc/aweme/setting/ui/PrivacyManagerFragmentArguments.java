package com.ss.android.ugc.aweme.setting.ui;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyManagerFragmentArguments implements Serializable {
    public final String enterFrom;
    public final String previousPage;

    public final PrivacyManagerFragmentArguments copy(String str, String str2) {
        return new PrivacyManagerFragmentArguments(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacyManagerFragmentArguments)) {
            return false;
        }
        PrivacyManagerFragmentArguments privacyManagerFragmentArguments = (PrivacyManagerFragmentArguments) obj;
        return Intrinsics.areEqual(this.previousPage, privacyManagerFragmentArguments.previousPage) && Intrinsics.areEqual(this.enterFrom, privacyManagerFragmentArguments.enterFrom);
    }

    public int hashCode() {
        String str = this.previousPage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterFrom;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyManagerFragmentArguments(previousPage=");
        sb.append(this.previousPage);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public PrivacyManagerFragmentArguments(String str, String str2) {
        this.previousPage = str;
        this.enterFrom = str2;
    }
}
