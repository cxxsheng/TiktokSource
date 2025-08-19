package com.ss.android.ugc.aweme.im.bullet.abmock;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ParamItem implements Serializable {

    @SerializedName("black_list")
    public final LynxItem[] blackList;

    @SerializedName("key")
    public final String key;

    @SerializedName("value")
    public final String value;

    @SerializedName("white_list")
    public final LynxItem[] whiteList;

    public final ParamItem copy(String str, String str2, LynxItem[] lynxItemArr, LynxItem[] lynxItemArr2) {
        return new ParamItem(str, str2, lynxItemArr, lynxItemArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParamItem)) {
            return false;
        }
        ParamItem paramItem = (ParamItem) obj;
        return Intrinsics.areEqual(this.key, paramItem.key) && Intrinsics.areEqual(this.value, paramItem.value) && Intrinsics.areEqual(this.whiteList, paramItem.whiteList) && Intrinsics.areEqual(this.blackList, paramItem.blackList);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LynxItem[] lynxItemArr = this.whiteList;
        int iHashCode3 = (iHashCode2 + (lynxItemArr == null ? 0 : Arrays.hashCode(lynxItemArr))) * 31;
        LynxItem[] lynxItemArr2 = this.blackList;
        return iHashCode3 + (lynxItemArr2 != null ? Arrays.hashCode(lynxItemArr2) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamItem(key=");
        sb.append(this.key);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", whiteList=");
        sb.append(Arrays.toString(this.whiteList));
        sb.append(", blackList=");
        sb.append(Arrays.toString(this.blackList));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LynxItem[] getBlackList() {
        return this.blackList;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }

    public final LynxItem[] getWhiteList() {
        return this.whiteList;
    }

    public ParamItem() {
        this(null, null, null, null);
    }

    public ParamItem(String str, String str2, LynxItem[] lynxItemArr, LynxItem[] lynxItemArr2) {
        this.key = str;
        this.value = str2;
        this.whiteList = lynxItemArr;
        this.blackList = lynxItemArr2;
    }
}
