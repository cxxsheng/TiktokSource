package com.bytedane.aweme.map.api.mob;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class MapMobData {
    public static final Companion Companion = new Companion();
    public final String enterFrom;
    public final String errMsg;
    public final int mapType;
    public final int result;

    public final MapMobData copy(int i, int i2, String str, String str2) {
        return new MapMobData(i, i2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapMobData)) {
            return false;
        }
        MapMobData mapMobData = (MapMobData) obj;
        return this.result == mapMobData.result && this.mapType == mapMobData.mapType && Intrinsics.areEqual(this.enterFrom, mapMobData.enterFrom) && Intrinsics.areEqual(this.errMsg, mapMobData.errMsg);
    }

    public int hashCode() {
        int i = ((this.result * 31) + this.mapType) * 31;
        String str = this.enterFrom;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errMsg;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MapMobData(result=");
        sb.append(this.result);
        sb.append(", mapType=");
        sb.append(this.mapType);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", errMsg=");
        sb.append(this.errMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final int getMapType() {
        return this.mapType;
    }

    public final int getResult() {
        return this.result;
    }

    public static final class Companion {
        public final MapMobData buildData(boolean z, boolean z2, String str) {
            int i;
            String str2;
            if (z2) {
                i = 2;
            } else {
                i = 1;
            }
            if (z) {
                str2 = null;
            } else {
                str2 = "null_map";
            }
            return new MapMobData(z ? 1 : 0, i, str, str2);
        }
    }

    public MapMobData(int i, int i2, String str, String str2) {
        this.result = i;
        this.mapType = i2;
        this.enterFrom = str;
        this.errMsg = str2;
    }
}
