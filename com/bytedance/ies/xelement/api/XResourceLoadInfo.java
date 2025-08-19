package com.bytedance.ies.xelement.api;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XResourceLoadInfo {
    public final Uri inputUri;
    public XResourceFrom resourceFrom;
    public String resourcePath;
    public XResourceType resourceType;

    public final XResourceLoadInfo copy(Uri inputUri, String str, XResourceType xResourceType, XResourceFrom xResourceFrom) {
        Intrinsics.checkNotNullParameter(inputUri, "inputUri");
        return new XResourceLoadInfo(inputUri, str, xResourceType, xResourceFrom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XResourceLoadInfo)) {
            return false;
        }
        XResourceLoadInfo xResourceLoadInfo = (XResourceLoadInfo) obj;
        return Intrinsics.areEqual(this.inputUri, xResourceLoadInfo.inputUri) && Intrinsics.areEqual(this.resourcePath, xResourceLoadInfo.resourcePath) && this.resourceType == xResourceLoadInfo.resourceType && this.resourceFrom == xResourceLoadInfo.resourceFrom;
    }

    public int hashCode() {
        int iHashCode = this.inputUri.hashCode() * 31;
        String str = this.resourcePath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        XResourceType xResourceType = this.resourceType;
        int iHashCode3 = (iHashCode2 + (xResourceType == null ? 0 : xResourceType.hashCode())) * 31;
        XResourceFrom xResourceFrom = this.resourceFrom;
        return iHashCode3 + (xResourceFrom != null ? xResourceFrom.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XResourceLoadInfo(inputUri=");
        sb.append(this.inputUri);
        sb.append(", resourcePath=");
        sb.append(this.resourcePath);
        sb.append(", resourceType=");
        sb.append(this.resourceType);
        sb.append(", resourceFrom=");
        sb.append(this.resourceFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Uri getInputUri() {
        return this.inputUri;
    }

    public final XResourceFrom getResourceFrom() {
        return this.resourceFrom;
    }

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public final XResourceType getResourceType() {
        return this.resourceType;
    }

    public final void setResourceFrom(XResourceFrom xResourceFrom) {
        this.resourceFrom = xResourceFrom;
    }

    public final void setResourcePath(String str) {
        this.resourcePath = str;
    }

    public final void setResourceType(XResourceType xResourceType) {
        this.resourceType = xResourceType;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XResourceLoadInfo(Uri inputUri) {
        this(inputUri, null, null, null);
        Intrinsics.checkNotNullParameter(inputUri, "inputUri");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XResourceLoadInfo(Uri inputUri, String str) {
        this(inputUri, str, null, null);
        Intrinsics.checkNotNullParameter(inputUri, "inputUri");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XResourceLoadInfo(Uri inputUri, String str, XResourceType xResourceType) {
        this(inputUri, str, xResourceType, null);
        Intrinsics.checkNotNullParameter(inputUri, "inputUri");
    }

    public XResourceLoadInfo(Uri inputUri, String str, XResourceType xResourceType, XResourceFrom xResourceFrom) {
        Intrinsics.checkNotNullParameter(inputUri, "inputUri");
        this.inputUri = inputUri;
        this.resourcePath = str;
        this.resourceType = xResourceType;
        this.resourceFrom = xResourceFrom;
    }
}
