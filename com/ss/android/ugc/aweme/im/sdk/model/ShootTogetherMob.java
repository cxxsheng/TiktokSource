package com.ss.android.ugc.aweme.im.sdk.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShootTogetherMob implements Serializable {

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("enter_method")
    public final String enterMethod;

    public final ShootTogetherMob copy(String str, String str2) {
        return new ShootTogetherMob(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShootTogetherMob)) {
            return false;
        }
        ShootTogetherMob shootTogetherMob = (ShootTogetherMob) obj;
        return Intrinsics.areEqual(this.enterFrom, shootTogetherMob.enterFrom) && Intrinsics.areEqual(this.enterMethod, shootTogetherMob.enterMethod);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterMethod;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherMob(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public ShootTogetherMob(String str, String str2) {
        this.enterFrom = str;
        this.enterMethod = str2;
    }
}
