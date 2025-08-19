package com.bytedance.geckox.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class GeckoManifest {
    public final Map<String, GeckoMd5Check> files;

    private Object[] getObjects() {
        return new Object[]{this.files};
    }

    public final GeckoManifest copy(Map<String, GeckoMd5Check> map) {
        return new GeckoManifest(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GeckoManifest) {
            return CheckNpe.checkEqual(((GeckoManifest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GeckoManifest:%s", getObjects());
    }

    public final Map<String, GeckoMd5Check> getFiles() {
        return this.files;
    }

    public GeckoManifest(Map<String, GeckoMd5Check> map) {
        this.files = map;
    }
}
