package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiRecommendInfo implements Serializable {

    @SerializedName("avatar_thumb_list")
    public final List<UrlModel> avatarList;

    @SerializedName("poi_recommend_text")
    public final String recommendText;

    public final PoiRecommendInfo copy(List<? extends UrlModel> list, String str) {
        return new PoiRecommendInfo(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRecommendInfo)) {
            return false;
        }
        PoiRecommendInfo poiRecommendInfo = (PoiRecommendInfo) obj;
        return Intrinsics.areEqual(this.avatarList, poiRecommendInfo.avatarList) && Intrinsics.areEqual(this.recommendText, poiRecommendInfo.recommendText);
    }

    public int hashCode() {
        List<UrlModel> list = this.avatarList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.recommendText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRecommendInfo(avatarList=");
        sb.append(this.avatarList);
        sb.append(", recommendText=");
        sb.append(this.recommendText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<UrlModel> getAvatarList() {
        return this.avatarList;
    }

    public final String getRecommendText() {
        return this.recommendText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiRecommendInfo(List<? extends UrlModel> list, String str) {
        this.avatarList = list;
        this.recommendText = str;
    }
}
