package com.bytedance.android.shopping.slice.action;

import X.C327840CmR;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CheckLoginParam implements Serializable {
    public static final C327840CmR Companion = new Object() { // from class: X.0CmR
    };

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("source")
    public final String source;

    public final CheckLoginParam copy(String str, String str2, String str3) {
        return new CheckLoginParam(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckLoginParam)) {
            return false;
        }
        CheckLoginParam checkLoginParam = (CheckLoginParam) obj;
        return Intrinsics.areEqual(this.enterFrom, checkLoginParam.enterFrom) && Intrinsics.areEqual(this.enterMethod, checkLoginParam.enterMethod) && Intrinsics.areEqual(this.source, checkLoginParam.source);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterMethod;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.source;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckLoginParam(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getSource() {
        return this.source;
    }

    public CheckLoginParam(String str, String str2, String str3) {
        this.enterFrom = str;
        this.enterMethod = str2;
        this.source = str3;
    }
}
