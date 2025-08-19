package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchWord implements Serializable {

    @SerializedName("common_prop")
    public final CommonProp commonProp;

    @SerializedName("element_list")
    public final List<Element> elementList;

    public final SearchWord copy(CommonProp commonProp, List<Element> list) {
        return new SearchWord(commonProp, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchWord)) {
            return false;
        }
        SearchWord searchWord = (SearchWord) obj;
        return Intrinsics.areEqual(this.commonProp, searchWord.commonProp) && Intrinsics.areEqual(this.elementList, searchWord.elementList);
    }

    public int hashCode() {
        CommonProp commonProp = this.commonProp;
        int iHashCode = (commonProp == null ? 0 : commonProp.hashCode()) * 31;
        List<Element> list = this.elementList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchWord(commonProp=");
        sb.append(this.commonProp);
        sb.append(", elementList=");
        sb.append(this.elementList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommonProp getCommonProp() {
        return this.commonProp;
    }

    public final List<Element> getElementList() {
        return this.elementList;
    }

    public SearchWord() {
        this(null, null);
    }

    public SearchWord(CommonProp commonProp, List<Element> list) {
        this.commonProp = commonProp;
        this.elementList = list;
    }
}
