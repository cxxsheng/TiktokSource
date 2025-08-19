package com.bytedance.bpea.basics;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class PrivacyPoint implements Serializable {
    public final String id;
    public String tag;

    public final PrivacyPoint copy(String str) {
        return new PrivacyPoint(str);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        return Objects.hash(this.id);
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrivacyPoint:%s", this.id);
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public PrivacyPoint(String str) {
        this.id = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacyPoint)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((PrivacyPoint) obj).id}, new Object[]{this.id});
    }
}
