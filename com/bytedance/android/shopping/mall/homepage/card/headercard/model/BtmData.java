package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BtmData {

    @SerializedName("bcm")
    public final Bcm bcm;

    @SerializedName("btm")
    public final String btm;

    @SerializedName("btm_code_list")
    public final List<String> btmCodeList;

    @SerializedName("module_name")
    public final String moduleName;

    public final BtmData copy(String str, String str2, Bcm bcm, List<String> list) {
        return new BtmData(str, str2, bcm, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BtmData)) {
            return false;
        }
        BtmData btmData = (BtmData) obj;
        return Intrinsics.areEqual(this.btm, btmData.btm) && Intrinsics.areEqual(this.moduleName, btmData.moduleName) && Intrinsics.areEqual(this.bcm, btmData.bcm) && Intrinsics.areEqual(this.btmCodeList, btmData.btmCodeList);
    }

    public int hashCode() {
        String str = this.btm;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.moduleName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Bcm bcm = this.bcm;
        int iHashCode3 = (iHashCode2 + (bcm == null ? 0 : bcm.hashCode())) * 31;
        List<String> list = this.btmCodeList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmData(btm=");
        sb.append(this.btm);
        sb.append(", moduleName=");
        sb.append(this.moduleName);
        sb.append(", bcm=");
        sb.append(this.bcm);
        sb.append(", btmCodeList=");
        sb.append(this.btmCodeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Bcm getBcm() {
        return this.bcm;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final List<String> getBtmCodeList() {
        return this.btmCodeList;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public BtmData() {
        this(null, null, null, null);
    }

    public BtmData(String str, String str2, Bcm bcm, List<String> list) {
        this.btm = str;
        this.moduleName = str2;
        this.bcm = bcm;
        this.btmCodeList = list;
    }
}
