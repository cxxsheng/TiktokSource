package com.bytedance.android.shopping.api.anchorv3;

import X.C328840Co3;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECShareFission implements Serializable {
    public static final C328840Co3 Companion = new Object() { // from class: X.0Co3
    };
    public final String secActivityInfo;
    public final String shareScene;

    public final ECShareFission copy(String str, String str2) {
        return new ECShareFission(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECShareFission)) {
            return false;
        }
        ECShareFission eCShareFission = (ECShareFission) obj;
        return Intrinsics.areEqual(this.shareScene, eCShareFission.shareScene) && Intrinsics.areEqual(this.secActivityInfo, eCShareFission.secActivityInfo);
    }

    public int hashCode() {
        String str = this.shareScene;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secActivityInfo;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShareFission(shareScene=");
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

    public ECShareFission() {
        this(null, null);
    }

    public ECShareFission(String str, String str2) {
        this.shareScene = str;
        this.secActivityInfo = str2;
    }
}
