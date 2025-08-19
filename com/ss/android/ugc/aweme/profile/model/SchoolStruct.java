package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes22.dex */
public class SchoolStruct extends BaseResponse {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("cursor")
    public int page;

    @SerializedName("schools")
    public List<School> schoolList;

    public static class School {

        @SerializedName("city")
        public String city;

        @SerializedName("country")
        public String country;

        @SerializedName("distance")
        public double distance;
        public boolean isPoiSchool;

        @SerializedName("name")
        public String name;

        @SerializedName("province")
        public String province;

        @SerializedName("type")
        public int type;

        public final void LIZJ() {
            this.isPoiSchool = true;
        }

        public final String LIZ() {
            return this.name;
        }

        public final boolean LIZIZ() {
            return this.isPoiSchool;
        }

        public final void LIZLLL(String str) {
            this.name = str;
        }
    }

    public final List<School> LJJLIIIJLJLI() {
        return this.schoolList;
    }

    public final int getPage() {
        return this.page;
    }

    public final boolean isHasMore() {
        return this.hasMore;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setPage(int i) {
        this.page = i;
    }
}
