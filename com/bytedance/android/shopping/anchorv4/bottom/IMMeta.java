package com.bytedance.android.shopping.anchorv4.bottom;

import X.C337620D5h;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IMMeta implements Serializable {
    public String enterMethod;

    @SerializedName("im_url")
    public final String imUrl;
    public long promotionSource;
    public String sourcePage;

    public final IMMeta copy(String str, long j, String str2, String str3) {
        return new IMMeta(str, j, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMMeta)) {
            return false;
        }
        IMMeta iMMeta = (IMMeta) obj;
        return Intrinsics.areEqual(this.imUrl, iMMeta.imUrl) && this.promotionSource == iMMeta.promotionSource && Intrinsics.areEqual(this.sourcePage, iMMeta.sourcePage) && Intrinsics.areEqual(this.enterMethod, iMMeta.enterMethod);
    }

    public int hashCode() {
        String str = this.imUrl;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.promotionSource;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.sourcePage;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterMethod;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMeta(imUrl=");
        sb.append(this.imUrl);
        sb.append(", promotionSource=");
        sb.append(this.promotionSource);
        sb.append(", sourcePage=");
        sb.append(this.sourcePage);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getImUrl() {
        return this.imUrl;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public IMMeta() {
        this(null, 0L, null, null);
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setPromotionSource(long j) {
        this.promotionSource = j;
    }

    public final void setSourcePage(String str) {
        this.sourcePage = str;
    }

    public final IMMeta fillCommonMeta(CommonMeta commonMeta) {
        Long lValueOf;
        String sourcePage;
        String enterMethod = null;
        if (commonMeta != null) {
            lValueOf = Long.valueOf(commonMeta.getPromotionSource());
        } else {
            lValueOf = null;
        }
        this.promotionSource = C337620D5h.LJII(lValueOf);
        if (commonMeta != null) {
            sourcePage = commonMeta.getSourcePage();
        } else {
            sourcePage = null;
        }
        this.sourcePage = sourcePage;
        if (commonMeta != null) {
            enterMethod = commonMeta.getEnterMethod();
        }
        this.enterMethod = enterMethod;
        return this;
    }

    public IMMeta(String str, long j, String str2, String str3) {
        this.imUrl = str;
        this.promotionSource = j;
        this.sourcePage = str2;
        this.enterMethod = str3;
    }
}
