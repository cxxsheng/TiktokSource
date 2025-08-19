package com.bytedance.android.shopping.mall.homepage.card.headercard.util;

import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BtmInfo {
    public BtmData btmInfo;
    public String c;
    public String d;
    public String w;

    public final BtmInfo copy(String str, String str2, String str3, BtmData btmData) {
        return new BtmInfo(str, str2, str3, btmData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BtmInfo)) {
            return false;
        }
        BtmInfo btmInfo = (BtmInfo) obj;
        return Intrinsics.areEqual(this.c, btmInfo.c) && Intrinsics.areEqual(this.d, btmInfo.d) && Intrinsics.areEqual(this.w, btmInfo.w) && Intrinsics.areEqual(this.btmInfo, btmInfo.btmInfo);
    }

    public int hashCode() {
        String str = this.c;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.w;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BtmData btmData = this.btmInfo;
        return iHashCode3 + (btmData != null ? btmData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmInfo(c=");
        sb.append(this.c);
        sb.append(", d=");
        sb.append(this.d);
        sb.append(", w=");
        sb.append(this.w);
        sb.append(", btmInfo=");
        sb.append(this.btmInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BtmData getBtmInfo() {
        return this.btmInfo;
    }

    public final String getC() {
        return this.c;
    }

    public final String getD() {
        return this.d;
    }

    public final String getW() {
        return this.w;
    }

    public BtmInfo() {
        this(null, null, null, null);
    }

    public final void setBtmInfo(BtmData btmData) {
        this.btmInfo = btmData;
    }

    public final void setC(String str) {
        this.c = str;
    }

    public final void setD(String str) {
        this.d = str;
    }

    public final void setW(String str) {
        this.w = str;
    }

    public BtmInfo(String str, String str2, String str3, BtmData btmData) {
        this.c = str;
        this.d = str2;
        this.w = str3;
        this.btmInfo = btmData;
    }
}
