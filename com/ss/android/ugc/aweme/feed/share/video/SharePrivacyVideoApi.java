package com.ss.android.ugc.aweme.feed.share.video;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;

/* loaded from: classes22.dex */
public final class SharePrivacyVideoApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/privacy_platform/api/privacy/permission/download")
        Observable<PrivacyVideoResponse> getDownloadStatus(@Query("item_id") String str);
    }

    public static final class PrivacyVideoResponse extends BaseResponse implements Serializable {

        @SerializedName("msg")
        public String msg = "";

        @SerializedName("status")
        public int status;

        public final String getMsg() {
            return this.msg;
        }

        public final int getStatus() {
            return this.status;
        }

        public final void setMsg(String str) {
            this.msg = str;
        }

        public final void setStatus(int i) {
            this.status = i;
        }
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://www.snssdk.com").build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }

    @JvmStatic
    public static final Observable<PrivacyVideoResponse> LIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return LIZ.getDownloadStatus(aid);
    }
}
