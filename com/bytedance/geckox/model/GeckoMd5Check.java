package com.bytedance.geckox.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class GeckoMd5Check {
    public final String md5;

    private Object[] getObjects() {
        return new Object[]{this.md5};
    }

    public final GeckoMd5Check copy(String str) {
        return new GeckoMd5Check(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GeckoMd5Check) {
            return CheckNpe.checkEqual(((GeckoMd5Check) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GeckoMd5Check:%s", getObjects());
    }

    public final String getMd5() {
        return this.md5;
    }

    public GeckoMd5Check(String str) {
        this.md5 = str;
    }
}
