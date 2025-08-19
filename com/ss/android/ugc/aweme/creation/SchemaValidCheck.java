package com.ss.android.ugc.aweme.creation;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SchemaValidCheck {
    public final Boolean enable;
    public final String errorMessage;
    public final String errorTitle;
    public final String successTitle;

    public final SchemaValidCheck copy(Boolean bool, String str, String str2, String str3) {
        return new SchemaValidCheck(bool, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemaValidCheck)) {
            return false;
        }
        SchemaValidCheck schemaValidCheck = (SchemaValidCheck) obj;
        return Intrinsics.areEqual(this.enable, schemaValidCheck.enable) && Intrinsics.areEqual(this.successTitle, schemaValidCheck.successTitle) && Intrinsics.areEqual(this.errorTitle, schemaValidCheck.errorTitle) && Intrinsics.areEqual(this.errorMessage, schemaValidCheck.errorMessage);
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.successTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorMessage;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaValidCheck(enable=");
        sb.append(this.enable);
        sb.append(", successTitle=");
        sb.append(this.successTitle);
        sb.append(", errorTitle=");
        sb.append(this.errorTitle);
        sb.append(", errorMessage=");
        sb.append(this.errorMessage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public final String getSuccessTitle() {
        return this.successTitle;
    }

    public SchemaValidCheck(Boolean bool, String str, String str2, String str3) {
        this.enable = bool;
        this.successTitle = str;
        this.errorTitle = str2;
        this.errorMessage = str3;
    }
}
