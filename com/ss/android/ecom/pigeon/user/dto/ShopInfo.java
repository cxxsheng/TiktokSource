package com.ss.android.ecom.pigeon.user.dto;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ShopInfo {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public JSONObject LJ;
    public long LJFF;

    public final String getConGroupId() {
        return this.LIZ;
    }

    public final long getCreateTime() {
        return this.LJFF;
    }

    public final JSONObject getExt() {
        return this.LJ;
    }

    public final String getLogo() {
        return this.LIZJ;
    }

    public final String getPigeonShopId() {
        return this.LIZIZ;
    }

    public final String getShopName() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopInfo(conGroupId='");
        sb.append(this.LIZ);
        sb.append("', pigeonShopId='");
        sb.append(this.LIZIZ);
        sb.append("', logo='");
        sb.append(this.LIZJ);
        sb.append("', shopName='");
        sb.append(this.LIZLLL);
        sb.append("', ext=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
