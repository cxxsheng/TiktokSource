package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ContentThumb {
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    private Object[] getObjects() {
        return new Object[]{this.uri, this.urlList};
    }

    public final ContentThumb copy(String uri, List<String> urlList) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        return new ContentThumb(uri, urlList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContentThumb) {
            return CheckNpe.checkEqual(((ContentThumb) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ContentThumb:%s,%s", getObjects());
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public ContentThumb(String uri, List<String> urlList) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        this.uri = uri;
        this.urlList = urlList;
    }
}
