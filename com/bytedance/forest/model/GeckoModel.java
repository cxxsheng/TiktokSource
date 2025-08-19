package com.bytedance.forest.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class GeckoModel {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GeckoModel) {
            return CheckNpe.checkEqual(((GeckoModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeckoModel:%s,%s,%s", LIZ());
    }

    public final String getAccessKey() {
        return this.LIZ;
    }

    public final String getBundle() {
        return this.LIZJ;
    }

    public final String getChannel() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        if (!StringsKt__StringsKt.isBlank(this.LIZIZ) && !StringsKt__StringsKt.isBlank(this.LIZJ)) {
            return false;
        }
        return true;
    }

    public GeckoModel(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
