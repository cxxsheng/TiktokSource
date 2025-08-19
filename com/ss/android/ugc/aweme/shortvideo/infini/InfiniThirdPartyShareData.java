package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.ShareContext;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniThirdPartyShareData implements Serializable {
    public boolean isFromShareLink;
    public ThirdMetaData metadata;
    public ShareContext shareContext;
    public String shareLinkAppName;

    public final InfiniThirdPartyShareData copy(boolean z, String str, ThirdMetaData thirdMetaData, ShareContext shareContext) {
        return new InfiniThirdPartyShareData(z, str, thirdMetaData, shareContext);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniThirdPartyShareData)) {
            return false;
        }
        InfiniThirdPartyShareData infiniThirdPartyShareData = (InfiniThirdPartyShareData) obj;
        return this.isFromShareLink == infiniThirdPartyShareData.isFromShareLink && Intrinsics.areEqual(this.shareLinkAppName, infiniThirdPartyShareData.shareLinkAppName) && Intrinsics.areEqual(this.metadata, infiniThirdPartyShareData.metadata) && Intrinsics.areEqual(this.shareContext, infiniThirdPartyShareData.shareContext);
    }

    public int hashCode() {
        int i = (this.isFromShareLink ? 1231 : 1237) * 31;
        String str = this.shareLinkAppName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ThirdMetaData thirdMetaData = this.metadata;
        int iHashCode2 = (iHashCode + (thirdMetaData == null ? 0 : thirdMetaData.hashCode())) * 31;
        ShareContext shareContext = this.shareContext;
        return iHashCode2 + (shareContext != null ? shareContext.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniThirdPartyShareData(isFromShareLink=");
        sb.append(this.isFromShareLink);
        sb.append(", shareLinkAppName=");
        sb.append(this.shareLinkAppName);
        sb.append(", metadata=");
        sb.append(this.metadata);
        sb.append(", shareContext=");
        sb.append(this.shareContext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ThirdMetaData getMetadata() {
        return this.metadata;
    }

    public final ShareContext getShareContext() {
        return this.shareContext;
    }

    public final String getShareLinkAppName() {
        return this.shareLinkAppName;
    }

    public final boolean isFromShareLink() {
        return this.isFromShareLink;
    }

    public InfiniThirdPartyShareData() {
        this(false, null, null, null);
    }

    public final void setFromShareLink(boolean z) {
        this.isFromShareLink = z;
    }

    public final void setMetadata(ThirdMetaData thirdMetaData) {
        this.metadata = thirdMetaData;
    }

    public final void setShareContext(ShareContext shareContext) {
        this.shareContext = shareContext;
    }

    public final void setShareLinkAppName(String str) {
        this.shareLinkAppName = str;
    }

    public InfiniThirdPartyShareData(boolean z, String str, ThirdMetaData thirdMetaData, ShareContext shareContext) {
        this.isFromShareLink = z;
        this.shareLinkAppName = str;
        this.metadata = thirdMetaData;
        this.shareContext = shareContext;
    }
}
