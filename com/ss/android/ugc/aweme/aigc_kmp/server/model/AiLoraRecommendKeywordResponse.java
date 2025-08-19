package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordPage;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordResponse;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiLoraRecommendKeywordResponse implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiLoraRecommendKeywordResponse> CREATOR = new Parcelable.Creator<AiLoraRecommendKeywordResponse>() { // from class: X.0Frj
        @Override // android.os.Parcelable.Creator
        public final AiLoraRecommendKeywordResponse[] newArray(int i) {
            return new AiLoraRecommendKeywordResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiLoraRecommendKeywordResponse createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(AiLoraRecommendKeywordPage.CREATOR.createFromParcel(parcel));
                }
            }
            return new AiLoraRecommendKeywordResponse(i, string, arrayList, parcel.readString());
        }
    };

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("ugc_recommend_keyword")
    public final List<AiLoraRecommendKeywordPage> ugcRecommendKeyword;

    @SerializedName("ugc_recommend_keyword_gender")
    public final String ugcRecommendKeywordGender;

    public final AiLoraRecommendKeywordResponse copy(int i, String str, List<AiLoraRecommendKeywordPage> list, String str2) {
        return new AiLoraRecommendKeywordResponse(i, str, list, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiLoraRecommendKeywordResponse)) {
            return false;
        }
        AiLoraRecommendKeywordResponse aiLoraRecommendKeywordResponse = (AiLoraRecommendKeywordResponse) obj;
        return this.statusCode == aiLoraRecommendKeywordResponse.statusCode && Intrinsics.areEqual(this.statusMsg, aiLoraRecommendKeywordResponse.statusMsg) && Intrinsics.areEqual(this.ugcRecommendKeyword, aiLoraRecommendKeywordResponse.ugcRecommendKeyword) && Intrinsics.areEqual(this.ugcRecommendKeywordGender, aiLoraRecommendKeywordResponse.ugcRecommendKeywordGender);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<AiLoraRecommendKeywordPage> list = this.ugcRecommendKeyword;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.ugcRecommendKeywordGender;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiLoraRecommendKeywordResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", ugcRecommendKeyword=");
        sb.append(this.ugcRecommendKeyword);
        sb.append(", ugcRecommendKeywordGender=");
        sb.append(this.ugcRecommendKeywordGender);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.statusCode);
        dest.writeString(this.statusMsg);
        List<AiLoraRecommendKeywordPage> list = this.ugcRecommendKeyword;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AiLoraRecommendKeywordPage> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.ugcRecommendKeywordGender);
    }

    public final int getStatusCodeImpl() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getStatusMsgImpl() {
        return this.statusMsg;
    }

    public final List<AiLoraRecommendKeywordPage> getUgcRecommendKeyword() {
        return this.ugcRecommendKeyword;
    }

    public final String getUgcRecommendKeywordGender() {
        return this.ugcRecommendKeywordGender;
    }

    public final String getUgcRecommendKeywordGenderImpl() {
        return this.ugcRecommendKeywordGender;
    }

    public final List<AiLoraRecommendKeywordPage> getUgcRecommendKeywordImpl() {
        return this.ugcRecommendKeyword;
    }

    public AiLoraRecommendKeywordResponse() {
        this(-1, (String) null, (List<AiLoraRecommendKeywordPage>) null, (String) null);
    }

    public final Integer getStatusCode() {
        return Integer.valueOf(this.statusCode);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AiLoraRecommendKeywordResponse(Integer num, String str, List<AiLoraRecommendKeywordPage> list, String str2) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this(iIntValue, str, list, str2);
    }

    public AiLoraRecommendKeywordResponse(int i, String str, List<AiLoraRecommendKeywordPage> list, String str2) {
        this.statusCode = i;
        this.statusMsg = str;
        this.ugcRecommendKeyword = list;
        this.ugcRecommendKeywordGender = str2;
    }
}
