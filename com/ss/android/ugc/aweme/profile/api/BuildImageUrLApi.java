package com.ss.android.ugc.aweme.profile.api;

import X.C0L01;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;

/* loaded from: classes5.dex */
public final class BuildImageUrLApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/privacy/build_privacy_image/")
        Observable<BuildImageUrlResponse> convertUri(@Query("uri") String str, @Query("appid") Integer num, @Query("format") String str2, @Query("tpl") String str3, @Query("image_expire_second") Long l);
    }

    public static final class BuildImageUrlResponse extends BaseResponse implements Serializable {

        @SerializedName("data")
        public BuildImageUrlStruct data;

        public final BuildImageUrlStruct getData() {
            return this.data;
        }

        public final void setData(BuildImageUrlStruct buildImageUrlStruct) {
            this.data = buildImageUrlStruct;
        }
    }

    public static final class BuildImageUrlStruct implements Serializable {

        @SerializedName("Uri")
        public String uri;

        @SerializedName("UrlList")
        public List<String> urlList;

        public final String getUri() {
            return this.uri;
        }

        public final List<String> getUrlList() {
            return this.urlList;
        }

        public final void setUri(String str) {
            this.uri = str;
        }

        public final void setUrlList(List<String> list) {
            this.urlList = list;
        }
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://www.snssdk.com").build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }

    @JvmStatic
    public static final Observable<BuildImageUrlResponse> LIZ(C0L01 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return LIZ.convertUri(params.LIZ, null, null, null, null);
    }
}
