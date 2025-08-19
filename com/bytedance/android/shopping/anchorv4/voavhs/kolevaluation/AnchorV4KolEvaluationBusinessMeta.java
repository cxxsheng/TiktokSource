package com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4KolEvaluationBusinessMeta implements Serializable {

    @SerializedName("kol_author_id_list")
    public final List<String> kolAuthorIdList;

    @SerializedName("kol_aweme_id_list")
    public final List<String> kolAwemeIdList;

    @SerializedName("kol_element_type_list")
    public final List<String> kolElementTypeList;

    @SerializedName("kol_video_list_schema")
    public final String kolVideoListSchema;

    @SerializedName("kol_video_play_schema")
    public final String kolVideoPlaySchema;

    public final AnchorV4KolEvaluationBusinessMeta copy(List<String> list, List<String> list2, String str, String str2, List<String> list3) {
        return new AnchorV4KolEvaluationBusinessMeta(list, list2, str, str2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4KolEvaluationBusinessMeta)) {
            return false;
        }
        AnchorV4KolEvaluationBusinessMeta anchorV4KolEvaluationBusinessMeta = (AnchorV4KolEvaluationBusinessMeta) obj;
        return Intrinsics.areEqual(this.kolAuthorIdList, anchorV4KolEvaluationBusinessMeta.kolAuthorIdList) && Intrinsics.areEqual(this.kolAwemeIdList, anchorV4KolEvaluationBusinessMeta.kolAwemeIdList) && Intrinsics.areEqual(this.kolVideoListSchema, anchorV4KolEvaluationBusinessMeta.kolVideoListSchema) && Intrinsics.areEqual(this.kolVideoPlaySchema, anchorV4KolEvaluationBusinessMeta.kolVideoPlaySchema) && Intrinsics.areEqual(this.kolElementTypeList, anchorV4KolEvaluationBusinessMeta.kolElementTypeList);
    }

    public int hashCode() {
        List<String> list = this.kolAuthorIdList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.kolAwemeIdList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.kolVideoListSchema;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.kolVideoPlaySchema;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list3 = this.kolElementTypeList;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4KolEvaluationBusinessMeta(kolAuthorIdList=");
        sb.append(this.kolAuthorIdList);
        sb.append(", kolAwemeIdList=");
        sb.append(this.kolAwemeIdList);
        sb.append(", kolVideoListSchema=");
        sb.append(this.kolVideoListSchema);
        sb.append(", kolVideoPlaySchema=");
        sb.append(this.kolVideoPlaySchema);
        sb.append(", kolElementTypeList=");
        sb.append(this.kolElementTypeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getKolAuthorIdList() {
        return this.kolAuthorIdList;
    }

    public final List<String> getKolAwemeIdList() {
        return this.kolAwemeIdList;
    }

    public final List<String> getKolElementTypeList() {
        return this.kolElementTypeList;
    }

    public final String getKolVideoListSchema() {
        return this.kolVideoListSchema;
    }

    public final String getKolVideoPlaySchema() {
        return this.kolVideoPlaySchema;
    }

    public AnchorV4KolEvaluationBusinessMeta() {
        this(null, null, null, null, null);
    }

    public AnchorV4KolEvaluationBusinessMeta(List<String> list, List<String> list2, String str, String str2, List<String> list3) {
        this.kolAuthorIdList = list;
        this.kolAwemeIdList = list2;
        this.kolVideoListSchema = str;
        this.kolVideoPlaySchema = str2;
        this.kolElementTypeList = list3;
    }
}
