package com.bytedance.bpea.basics;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PrivacyPolicy implements Serializable {
    public final String content;
    public final String dataType;
    public final String id;
    public final String version;

    public final Object[] LIZ() {
        return new Object[]{this.id, this.content, this.dataType, this.version};
    }

    public final PrivacyPolicy copy(String str, String str2, String str3, String str4) {
        return new PrivacyPolicy(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrivacyPolicy) {
            return CheckNpe.checkEqual(((PrivacyPolicy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrivacyPolicy:%s,%s,%s,%s", LIZ());
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDataType() {
        return this.dataType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getVersion() {
        return this.version;
    }

    public PrivacyPolicy(String str, String str2, String str3, String str4) {
        this.id = str;
        this.content = str2;
        this.dataType = str3;
        this.version = str4;
    }
}
