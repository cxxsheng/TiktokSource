package com.ss.android.ugc.aweme.poi.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PoiCommentImage implements Serializable {
    public final String id;
    public final int index;
    public final String uri;
    public final String url;

    public final Object[] LIZ() {
        return new Object[]{this.id, this.url, this.uri, Integer.valueOf(this.index)};
    }

    public final PoiCommentImage copy(String id, String url, String uri, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new PoiCommentImage(id, url, uri, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiCommentImage) {
            return CheckNpe.checkEqual(((PoiCommentImage) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiCommentImage:%s,%s,%s,%s", LIZ());
    }

    public final String getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiCommentImage(String id, String url, String uri, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.id = id;
        this.url = url;
        this.uri = uri;
        this.index = i;
    }
}
