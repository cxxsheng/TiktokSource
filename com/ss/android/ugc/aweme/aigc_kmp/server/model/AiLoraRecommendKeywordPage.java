package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordPage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiLoraRecommendKeywordPage implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiLoraRecommendKeywordPage> CREATOR = new Parcelable.Creator<AiLoraRecommendKeywordPage>() { // from class: X.0Frk
        @Override // android.os.Parcelable.Creator
        public final AiLoraRecommendKeywordPage[] newArray(int i) {
            return new AiLoraRecommendKeywordPage[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiLoraRecommendKeywordPage createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AiLoraRecommendKeywordPage(parcel.createStringArrayList());
        }
    };

    @SerializedName("one_page_keyword_list")
    public final List<String> keywordList;

    public final AiLoraRecommendKeywordPage copy(List<String> list) {
        return new AiLoraRecommendKeywordPage(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AiLoraRecommendKeywordPage) && Intrinsics.areEqual(this.keywordList, ((AiLoraRecommendKeywordPage) obj).keywordList);
    }

    public int hashCode() {
        List<String> list = this.keywordList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiLoraRecommendKeywordPage(keywordList=");
        sb.append(this.keywordList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.keywordList);
    }

    public final List<String> getOnePageKeywordList() {
        return this.keywordList;
    }

    public final List<String> getOnePageKeywordListImpl() {
        return this.keywordList;
    }

    public AiLoraRecommendKeywordPage() {
        this(null);
    }

    public AiLoraRecommendKeywordPage(List<String> list) {
        this.keywordList = list;
    }
}
