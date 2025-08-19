package com.ss.android.ugc.aweme.profile.tab.groupbuy;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface TabInfoApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<TabInfoApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(587));
    }

    @GET("/aweme/v1/collect/groupon/head")
    Observable<TabInfoResp> isAhead(@Query("session_id") String str, @Query("user_id") String str2);

    /* loaded from: classes13.dex */
    public static final class TabInfoResp {

        @SerializedName("is_head")
        public final boolean isAhead;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isAhead)};
        }

        public final TabInfoResp copy(boolean z) {
            return new TabInfoResp(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TabInfoResp) {
                return CheckNpe.checkEqual(((TabInfoResp) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TabInfoApi$TabInfoResp:%s", getObjects());
        }

        public final boolean isAhead() {
            return this.isAhead;
        }

        public TabInfoResp() {
            this(false);
        }

        public TabInfoResp(boolean z) {
            this.isAhead = z;
        }
    }
}
