package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiFeedAwemeReqStruct implements Serializable {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName("aweme_tab_id")
    public final int awemeTabId;

    @SerializedName("search_card_type")
    public final int searchCardType;

    public final PoiFeedAwemeReqStruct copy(String str, int i, int i2) {
        return new PoiFeedAwemeReqStruct(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFeedAwemeReqStruct)) {
            return false;
        }
        PoiFeedAwemeReqStruct poiFeedAwemeReqStruct = (PoiFeedAwemeReqStruct) obj;
        return Intrinsics.areEqual(this.awemeId, poiFeedAwemeReqStruct.awemeId) && this.awemeTabId == poiFeedAwemeReqStruct.awemeTabId && this.searchCardType == poiFeedAwemeReqStruct.searchCardType;
    }

    public int hashCode() {
        String str = this.awemeId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.awemeTabId) * 31) + this.searchCardType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFeedAwemeReqStruct(awemeId=");
        sb.append(this.awemeId);
        sb.append(", awemeTabId=");
        sb.append(this.awemeTabId);
        sb.append(", searchCardType=");
        sb.append(this.searchCardType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getAwemeTabId() {
        return this.awemeTabId;
    }

    public final int getSearchCardType() {
        return this.searchCardType;
    }

    public PoiFeedAwemeReqStruct() {
        this(null, 0, 0);
    }

    public PoiFeedAwemeReqStruct(String str, int i, int i2) {
        this.awemeId = str;
        this.awemeTabId = i;
        this.searchCardType = i2;
    }
}
