package com.ss.ugc.effectplatform.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LocalPreloadResource implements Serializable {
    public final String key;
    public final String uri;

    private Object[] getObjects() {
        return new Object[]{this.key, this.uri};
    }

    public final LocalPreloadResource copy(String key, String uri) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new LocalPreloadResource(key, uri);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalPreloadResource) {
            return CheckNpe.checkEqual(((LocalPreloadResource) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LocalPreloadResource:%s,%s", getObjects());
    }

    public final String getKey() {
        return this.key;
    }

    public final String getUri() {
        return this.uri;
    }

    public LocalPreloadResource(String key, String uri) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.key = key;
        this.uri = uri;
    }
}
