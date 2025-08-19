package com.bytedance.ies.ugc.aweme.evil.node;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FontResource {
    public final String local;
    public final String url;

    private Object[] getObjects() {
        return new Object[]{this.url, this.local};
    }

    public final FontResource copy(String url, String local) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(local, "local");
        return new FontResource(url, local);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FontResource) {
            return CheckNpe.checkEqual(((FontResource) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FontResource:%s,%s", getObjects());
    }

    public final String getLocal() {
        return this.local;
    }

    public final String getUrl() {
        return this.url;
    }

    public FontResource() {
        this("", "");
    }

    public FontResource(String url, String local) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(local, "local");
        this.url = url;
        this.local = local;
    }
}
