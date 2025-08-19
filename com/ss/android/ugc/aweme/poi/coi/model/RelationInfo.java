package com.ss.android.ugc.aweme.poi.coi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RelationInfo implements Serializable {

    @SerializedName("pub_opinions")
    public final List<String> pubRelations;

    @SerializedName("rank_desc")
    public final String rankDesc;

    @SerializedName("recomm_reasons")
    public final List<String> recommendRelations;

    @SerializedName("relation")
    public final String relation;

    @SerializedName("social_relations")
    public final List<String> socialRelations;

    public final RelationInfo copy(List<String> list, String str, List<String> list2, List<String> list3, String str2) {
        return new RelationInfo(list, str, list2, list3, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelationInfo)) {
            return false;
        }
        RelationInfo relationInfo = (RelationInfo) obj;
        return Intrinsics.areEqual(this.socialRelations, relationInfo.socialRelations) && Intrinsics.areEqual(this.rankDesc, relationInfo.rankDesc) && Intrinsics.areEqual(this.recommendRelations, relationInfo.recommendRelations) && Intrinsics.areEqual(this.pubRelations, relationInfo.pubRelations) && Intrinsics.areEqual(this.relation, relationInfo.relation);
    }

    public int hashCode() {
        List<String> list = this.socialRelations;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.rankDesc;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.recommendRelations;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.pubRelations;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.relation;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationInfo(socialRelations=");
        sb.append(this.socialRelations);
        sb.append(", rankDesc=");
        sb.append(this.rankDesc);
        sb.append(", recommendRelations=");
        sb.append(this.recommendRelations);
        sb.append(", pubRelations=");
        sb.append(this.pubRelations);
        sb.append(", relation=");
        sb.append(this.relation);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getPubRelations() {
        return this.pubRelations;
    }

    public final String getRankDesc() {
        return this.rankDesc;
    }

    public final List<String> getRecommendRelations() {
        return this.recommendRelations;
    }

    public final String getRelation() {
        return this.relation;
    }

    public final List<String> getSocialRelations() {
        return this.socialRelations;
    }

    public RelationInfo() {
        this(null, null, null, null, null);
    }

    public RelationInfo(List<String> list, String str, List<String> list2, List<String> list3, String str2) {
        this.socialRelations = list;
        this.rankDesc = str;
        this.recommendRelations = list2;
        this.pubRelations = list3;
        this.relation = str2;
    }
}
