package com.ss.android.ugc.aweme.poi.dcard.poi.feedcard;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public interface MsgPullApi {
    public static final Companion LIZ = Companion.LIZ;

    /* loaded from: classes2.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<MsgPullApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(353));
    }

    @GET("/aweme/v1/life/reach/feed/card")
    Observable<MsgPullResponse> pull(@Header("x-tt-request-tag") String str, @Query("enter_from") String str2, @Query("location_permission") int i, @Query("unexposed_dcards") String str3, @Query("is_collect") int i2, @Query("loc_change_in_m") Integer num, @Query("screen_width") Integer num2, @Query("reach_data_types") String str4);

    public static final class MsgPullResponse {

        @SerializedName("data")
        public final LifeNoticeStruct data;

        @SerializedName("status_code")
        public final int statusCode;

        @SerializedName("status_msg")
        public final String statusMsg;

        public final MsgPullResponse copy(int i, String str, LifeNoticeStruct lifeNoticeStruct) {
            return new MsgPullResponse(i, str, lifeNoticeStruct);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MsgPullResponse)) {
                return false;
            }
            MsgPullResponse msgPullResponse = (MsgPullResponse) obj;
            return this.statusCode == msgPullResponse.statusCode && Intrinsics.areEqual(this.statusMsg, msgPullResponse.statusMsg) && Intrinsics.areEqual(this.data, msgPullResponse.data);
        }

        public int hashCode() {
            int i = this.statusCode * 31;
            String str = this.statusMsg;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            LifeNoticeStruct lifeNoticeStruct = this.data;
            return iHashCode + (lifeNoticeStruct != null ? lifeNoticeStruct.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MsgPullResponse(statusCode=");
            sb.append(this.statusCode);
            sb.append(", statusMsg=");
            sb.append(this.statusMsg);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final LifeNoticeStruct getData() {
            return this.data;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMsg() {
            return this.statusMsg;
        }

        public MsgPullResponse() {
            this(0, null, null);
        }

        public MsgPullResponse(int i, String str, LifeNoticeStruct lifeNoticeStruct) {
            this.statusCode = i;
            this.statusMsg = str;
            this.data = lifeNoticeStruct;
        }
    }
}
