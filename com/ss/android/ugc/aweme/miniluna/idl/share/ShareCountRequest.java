package com.ss.android.ugc.aweme.miniluna.idl.share;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ShareCountRequest {

    @SerializedName("items")
    public final List<ShareItem> items;

    @SerializedName("share_platform")
    public final String sharePlatform;

    private Object[] getObjects() {
        return new Object[]{this.items, this.sharePlatform};
    }

    public final ShareCountRequest copy(List<ShareItem> items, String sharePlatform) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(sharePlatform, "sharePlatform");
        return new ShareCountRequest(items, sharePlatform);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareCountRequest) {
            return CheckNpe.checkEqual(((ShareCountRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareCountRequest:%s,%s", getObjects());
    }

    public final List<ShareItem> getItems() {
        return this.items;
    }

    public final String getSharePlatform() {
        return this.sharePlatform;
    }

    public ShareCountRequest(List<ShareItem> items, String sharePlatform) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(sharePlatform, "sharePlatform");
        this.items = items;
        this.sharePlatform = sharePlatform;
    }
}
