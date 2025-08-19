package com.ss.android.ugc.aweme.lvideo.theater.guide;

import X.C1450305fG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public interface TheaterGuideApi {
    @POST("/aweme/v1/long/video/add_screen")
    Call<LVTBaseResponse> addShowCenter(@Query("hit_new_version") boolean z);

    @GET("/aweme/v1/long/video/screen_status")
    Call<Response> getTheaterFunctionStatus();

    /* loaded from: classes23.dex */
    public static final class Response extends LVTBaseResponse {

        @SerializedName("need_guide_add")
        public final boolean a;

        @SerializedName("add_tip")
        public final String b;

        @SerializedName("hit_new_version")
        public final boolean c;

        @SerializedName("guide_cover_text")
        public final C1450305fG d;

        @SerializedName("guide_cover")
        public final UrlModel e;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Response)) {
                return false;
            }
            Response response = (Response) obj;
            return this.a == response.a && Intrinsics.areEqual(this.b, response.b) && this.c == response.c && Intrinsics.areEqual(this.d, response.d) && Intrinsics.areEqual(this.e, response.e);
        }

        public final int hashCode() {
            int i = (this.a ? 1231 : 1237) * 31;
            String str = this.b;
            int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31;
            C1450305fG c1450305fG = this.d;
            int iHashCode2 = (iHashCode + (c1450305fG == null ? 0 : c1450305fG.hashCode())) * 31;
            UrlModel urlModel = this.e;
            return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Response(needGuideAdd=");
            sb.append(this.a);
            sb.append(", addTip=");
            sb.append(this.b);
            sb.append(", hitNewVersion=");
            sb.append(this.c);
            sb.append(", guideCoverText=");
            sb.append(this.d);
            sb.append(", guideCover=");
            sb.append(this.e);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String LJJLIIIJLJLI() {
            return this.b;
        }

        public final UrlModel LJJLIIIJLLLLLLLZ() {
            return this.e;
        }

        public final C1450305fG LJJLIIJ() {
            return this.d;
        }

        public final boolean LJJLJ() {
            return this.c;
        }

        public final boolean LJJLJLI() {
            return this.a;
        }

        public Response() {
            this(false, null, true, null, null);
        }

        public Response(boolean z, String str, boolean z2, C1450305fG c1450305fG, UrlModel urlModel) {
            this.a = z;
            this.b = str;
            this.c = z2;
            this.d = c1450305fG;
            this.e = urlModel;
        }
    }
}
