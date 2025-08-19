package com.ss.android.ugc.aweme.mate.repo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateReportResponse extends BaseResponse {

    @SerializedName("is_complete_mate_obd")
    public final Integer a;

    @SerializedName("is_show_story_obd")
    public final Boolean b;

    @SerializedName("is_show_pop_obd")
    public final Boolean c;

    @SerializedName("is_show_mate_obd")
    public final Boolean d;

    @SerializedName("is_show_mate_publish_obd")
    public final Boolean e;

    @SerializedName("is_show_pop_recommend_obd")
    public final Boolean f;

    @SerializedName("is_show_cf_comment_obd")
    public final Boolean g;

    @SerializedName("is_moment_tab_migrated")
    public final Boolean h;

    @SerializedName("is_moment_story_assets_migrated")
    public final Boolean i;

    @SerializedName("is_story_visit_list_bubble_shown")
    public final Boolean j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MateReportResponse)) {
            return false;
        }
        MateReportResponse mateReportResponse = (MateReportResponse) obj;
        return Intrinsics.areEqual(this.a, mateReportResponse.a) && Intrinsics.areEqual(this.b, mateReportResponse.b) && Intrinsics.areEqual(this.c, mateReportResponse.c) && Intrinsics.areEqual(this.d, mateReportResponse.d) && Intrinsics.areEqual(this.e, mateReportResponse.e) && Intrinsics.areEqual(this.f, mateReportResponse.f) && Intrinsics.areEqual(this.g, mateReportResponse.g) && Intrinsics.areEqual(this.h, mateReportResponse.h) && Intrinsics.areEqual(this.i, mateReportResponse.i) && Intrinsics.areEqual(this.j, mateReportResponse.j);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.c;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.d;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.e;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.f;
        int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.g;
        int iHashCode7 = (iHashCode6 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.h;
        int iHashCode8 = (iHashCode7 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.i;
        int iHashCode9 = (iHashCode8 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.j;
        return iHashCode9 + (bool9 != null ? bool9.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MateReportResponse(isCompleteMateObd=");
        sb.append(this.a);
        sb.append(", isShowStoryObd=");
        sb.append(this.b);
        sb.append(", isShowPopObd=");
        sb.append(this.c);
        sb.append(", isShowMateObd=");
        sb.append(this.d);
        sb.append(", isShowMatePublishObd=");
        sb.append(this.e);
        sb.append(", isShowPopRecommendObd=");
        sb.append(this.f);
        sb.append(", isShowCfCommentObd=");
        sb.append(this.g);
        sb.append(", isMomentTabMigrated=");
        sb.append(this.h);
        sb.append(", isMomentStoryAssetsMigrated=");
        sb.append(this.i);
        sb.append(", isStoryVisitListBubbleShown=");
        sb.append(this.j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LJJLIIIJLJLI() {
        return this.a;
    }

    public final Boolean LJJLIIIJLLLLLLLZ() {
        return this.i;
    }

    public final Boolean LJJLIIJ() {
        return this.h;
    }

    public final Boolean LJJLJ() {
        return this.g;
    }

    public final Boolean LJJLJLI() {
        return this.d;
    }

    public final Boolean LJJLL() {
        return this.e;
    }

    public final Boolean LJJZ() {
        return this.c;
    }

    public final Boolean LJJZZI() {
        return this.f;
    }

    public final Boolean LJJZZIII() {
        return this.b;
    }

    public final Boolean LJLI() {
        return this.j;
    }

    public MateReportResponse(Integer num, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9) {
        this.a = num;
        this.b = bool;
        this.c = bool2;
        this.d = bool3;
        this.e = bool4;
        this.f = bool5;
        this.g = bool6;
        this.h = bool7;
        this.i = bool8;
        this.j = bool9;
    }
}
