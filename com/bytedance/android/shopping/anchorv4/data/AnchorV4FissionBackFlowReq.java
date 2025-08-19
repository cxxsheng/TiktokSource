package com.bytedance.android.shopping.anchorv4.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4FissionBackFlowReq implements Serializable {
    public final String secActivityInfo;
    public final String shareScene;

    public final AnchorV4FissionBackFlowReq copy(String str, String str2) {
        return new AnchorV4FissionBackFlowReq(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4FissionBackFlowReq)) {
            return false;
        }
        AnchorV4FissionBackFlowReq anchorV4FissionBackFlowReq = (AnchorV4FissionBackFlowReq) obj;
        return Intrinsics.areEqual(this.shareScene, anchorV4FissionBackFlowReq.shareScene) && Intrinsics.areEqual(this.secActivityInfo, anchorV4FissionBackFlowReq.secActivityInfo);
    }

    public int hashCode() {
        String str = this.shareScene;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secActivityInfo;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4FissionBackFlowReq(shareScene=");
        sb.append(this.shareScene);
        sb.append(", secActivityInfo=");
        sb.append(this.secActivityInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSecActivityInfo() {
        return this.secActivityInfo;
    }

    public final String getShareScene() {
        return this.shareScene;
    }

    public AnchorV4FissionBackFlowReq() {
        this(null, null);
    }

    public AnchorV4FissionBackFlowReq(String str, String str2) {
        this.shareScene = str;
        this.secActivityInfo = str2;
    }
}
