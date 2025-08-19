package com.ss.android.ugc.aweme.miniapp.bdp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ProductJumpSetting {

    @SerializedName("is_jump_other_page")
    public boolean LIZ;

    @SerializedName("jump_other_appid")
    public String LIZIZ;

    @SerializedName("jump_other_page")
    public String LIZJ;

    @SerializedName("jump_other_query")
    public Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductJumpSetting)) {
            return false;
        }
        ProductJumpSetting productJumpSetting = (ProductJumpSetting) obj;
        return this.LIZ == productJumpSetting.LIZ && Intrinsics.areEqual(this.LIZIZ, productJumpSetting.LIZIZ) && Intrinsics.areEqual(this.LIZJ, productJumpSetting.LIZJ) && Intrinsics.areEqual(this.LIZLLL, productJumpSetting.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductJumpSetting(isJumpToOtherPage=");
        sb.append(this.LIZ);
        sb.append(", jumpToOtherPageAppId=");
        sb.append(this.LIZIZ);
        sb.append(", jumpToOtherPagePath=");
        sb.append(this.LIZJ);
        sb.append(", jumpToOtherPageQuery=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ProductJumpSetting() {
        this(false, null, null, null);
    }

    public ProductJumpSetting(boolean z, String str, String str2, Map<String, String> map) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = map;
    }
}
