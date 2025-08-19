package com.ss.android.ugc.aweme.tools.cutsamemv.imuse;

import X.C2268221DjV;
import X.C432310GqY;
import com.bytedance.ies.cutsame.cut_android.TemplateSDK;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CategoryResp;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CollectResp;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.PanelResp;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImuseTemplateRequestImpl {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public interface ImuseTemplateApi {
        @POST("templates/favorite/favorite")
        Observable<CollectResp> collectTemplate(@Body JsonObject jsonObject);

        @GET("templates/favorite/my")
        Observable<CategoryResp> getCollectionTemplate(@QueryMap Map<String, Object> map, @Query("feature_list") String str, @Query("cursor") long j, @Query("count") int i);

        @GET("templates/item")
        Observable<CategoryResp> getTemplateById(@QueryMap Map<String, Object> map, @Query("feature_list") String str, @Query("template_id") String str2, @Query("type") int i);

        @GET("templates/category")
        Observable<CategoryResp> getTemplateCategory(@QueryMap Map<String, Object> map, @Query("category_ids") String str, @Query("feature_list") String str2, @Query("cursor") long j, @Query("count") int i);

        @POST("templates/panel")
        Observable<PanelResp> getTemplatePanel(@Body JsonObject jsonObject);
    }

    static {
        TemplateSDK.LIZ.LIZ();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(650));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(652));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(651));
    }

    public static Observable LIZ(List templateIds, int i) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        if (templateIds.isEmpty()) {
            Observable observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), templateIds);
        ImuseTemplateApi imuseTemplateApi = (ImuseTemplateApi) LIZ.getValue();
        Map<String, Object> map = (Map) LIZJ.getValue();
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Intrinsics.checkNotNull(json);
        Observable<CategoryResp> templateById = imuseTemplateApi.getTemplateById(map, (String) value, json, i);
        Intrinsics.checkNotNullParameter(templateById, "<this>");
        Observable<CategoryResp> observableDoOnEach = templateById.doOnEach(new C432310GqY());
        Intrinsics.checkNotNullExpressionValue(observableDoOnEach, "doOnEach(...)");
        return observableDoOnEach;
    }
}
