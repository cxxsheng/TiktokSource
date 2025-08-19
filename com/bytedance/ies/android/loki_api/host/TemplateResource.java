package com.bytedance.ies.android.loki_api.host;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class TemplateResource {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TemplateResource) {
            return CheckNpe.checkEqual(((TemplateResource) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateResource:%s,%s", LIZ());
    }

    public final String getData() {
        return this.LIZIZ;
    }

    public final String getTemplate() {
        return this.LIZ;
    }

    public TemplateResource(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
