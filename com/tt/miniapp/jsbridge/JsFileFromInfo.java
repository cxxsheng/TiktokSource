package com.tt.miniapp.jsbridge;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JsFileFromInfo {
    public final String fileName;
    public final String from;

    public final String component1() {
        return this.fileName;
    }

    public final String component2() {
        return this.from;
    }

    public final JsFileFromInfo copy(String fileName, String str) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new JsFileFromInfo(fileName, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsFileFromInfo)) {
            return false;
        }
        JsFileFromInfo jsFileFromInfo = (JsFileFromInfo) obj;
        return Intrinsics.areEqual(this.fileName, jsFileFromInfo.fileName) && Intrinsics.areEqual(this.from, jsFileFromInfo.from);
    }

    public int hashCode() {
        int iHashCode = this.fileName.hashCode() * 31;
        String str = this.from;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsFileFromInfo(fileName=");
        sb.append(this.fileName);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public JsFileFromInfo(String fileName, String str) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.fileName = fileName;
        this.from = str;
    }
}
