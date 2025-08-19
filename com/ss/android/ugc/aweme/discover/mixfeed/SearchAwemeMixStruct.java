package com.ss.android.ugc.aweme.discover.mixfeed;

import X.C709902j8;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchAwemeMixStruct implements Serializable {
    public int hash;

    @SerializedName("mix_info")
    public MixStruct mixInfo;

    @SerializedName("mix_items")
    public List<Aweme> mixItems;

    public int hashCode() {
        int iHashCode;
        String str;
        int i = this.hash;
        if (i == 0) {
            MixStruct mixStruct = this.mixInfo;
            int iHashCode2 = 0;
            if (mixStruct != null && (str = mixStruct.mixId) != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode + 31) * 31;
            List<Aweme> list = this.mixItems;
            if (list != null) {
                iHashCode2 = list.hashCode();
            }
            int i3 = i2 + iHashCode2;
            this.hash = i3;
            return i3;
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchAwemeMixStruct searchAwemeMixStruct = (SearchAwemeMixStruct) obj;
        MixStruct mixStruct = this.mixInfo;
        MixStruct mixStruct2 = searchAwemeMixStruct.mixInfo;
        if ((mixStruct == mixStruct2 || (mixStruct != null && mixStruct2 != null && TextUtils.equals(mixStruct.mixId, mixStruct2.mixId))) && C709902j8.LIZ(this.mixItems, searchAwemeMixStruct.mixItems)) {
            return true;
        }
        return false;
    }
}
