package com.ss.android.ugc.aweme.tools.imagetemplate.api;

import X.C0U34;
import X.C0U5D;
import X.C0U5E;
import X.C0U5R;
import X.C0UBB;
import X.C0UBD;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2325508x8;
import X.C765500Tth;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class TemplatePanelApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(512));

    public interface Api {
        @POST("/media/api/pic/afr")
        Observable<C0UBD> callAlgorithm(@Query("algorithms") String str, @Query("conf") String str2);

        @GET("/media/api/pic/afr")
        Deferred<C0UBD> callAlgorithmOpti(@Query("algorithms") String str, @Query("conf") String str2);

        @GET("/aweme/v1/image/template/detail/")
        Observable<C0U34> getImageTempDetail(@Query("template_id") String str, @Query("template_channel") String str2);

        @GET("aweme/v1/template/history/cover/")
        Observable<String> getRecentUseCoverInfo(@Query("sdk_version") String str, @Query("access_key") String str2, @Query("template_tools_version") int i, @Query("cover_template_type") int i2, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3);

        @GET("aweme/v1/template/history/text/")
        Observable<String> getRecentUseTextInfo(@Query("access_key") String str, @Query("template_tools_version") int i, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2);

        @FormUrlEncoded
        @POST("/aweme/v1/template/recommend/text/")
        Observable<String> getRecommendTextCoverInfo(@Field("access_key") String str, @Field("cover") String str2, @Field("panel_key") String str3, @Field("sdk_version") String str4);

        @GET("templates/category")
        Observable<C0U5D> getTemplateCategory(@Query("panel_key") String str, @Query("cursor") String str2, @Query("count") int i, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3, @Query("sdk_version") String str4, @Query("oaid") String str5, @Query("region_key") String str6, @Query("template_version") String str7, @Query("template_channel") String str8, @Query("access_key") String str9);

        @GET("templates/categories")
        Observable<C0U5D> getTemplateCategorys(@Query("panel_key") String str, @Query("category_ids") String str2, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3, @Query("sdk_version") String str4, @Query("oaid") String str5, @Query("region_key") String str6, @Query("template_version") String str7, @Query("template_channel") String str8, @Query("access_key") String str9);

        @POST("templates/panel")
        Observable<C0U5E> getTemplatePanel(@Query("aid") int i, @Query("panel_key") String str, @Query("access_key") String str2, @Query("cursor") int i2, @Query("count") int i3, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3, @Query("sdk_version") String str4, @Query("oaid") String str5, @Query("region_key") String str6, @Query("template_channel") String str7, @Body JsonObject jsonObject);

        @POST("templates/panel")
        Observable<C0U5E> getTemplatePanel(@Query("aid") int i, @Query("panel_key") String str, @Query("access_key") String str2, @Query("cursor") int i2, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3, @Query("sdk_version") String str4, @Query("oaid") String str5, @Query("region_key") String str6, @Query("template_channel") String str7, @Body JsonObject jsonObject);

        @POST("templates/panel")
        Observable<C0U5E> getTemplatePanel(@Body JsonObject jsonObject, @Query("template_channel") String str);

        @GET("aweme/v1/user/profile/other")
        Observable<String> getUserInfo(@Query("user_id") long j);

        @POST("aweme/v1/template/history/upload/")
        Observable<String> uploadHistoryInfo(@Body JsonObject jsonObject);
    }

    public static Api LIZLLL() {
        return (Api) LIZIZ.getValue();
    }

    public static Observable LIZIZ(boolean z) {
        Api apiLIZLLL = LIZLLL();
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAppVersion(...)");
        return apiLIZLLL.getRecentUseTextInfo("142710f02c3a11e8b42429f14557854a", z ? 1 : 0, strLIZIZ);
    }

    public static Observable LIZJ(String mvId) {
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        return ((Api) LIZ.getValue()).getImageTempDetail(mvId, "");
    }

    public static String LJFF(ImageTemplateScene imageTemplateScene) {
        if (C0U5R.LIZ[imageTemplateScene.ordinal()] == 1) {
            return "douyin_l_cover_refine";
        }
        return "douyin_template_refine";
    }

    public static String LJ(ImageTemplateScene imageTemplateScene) {
        int i = C0U5R.LIZ[imageTemplateScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (C2268221DjV.LIZ().LJLI().isBOEEnable()) {
                    return "image-template";
                }
                return "image_template";
            }
            return "douyin_video_image_template_opt";
        }
        return "coverpage_fonts_test_new";
    }

    public static Observable LJI(ImageTemplateScene scene, String tempVersion, String categoryIds) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tempVersion, "tempVersion");
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        Api apiLIZLLL = LIZLLL();
        String strLJ = LJ(scene);
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAppVersion(...)");
        String effectVersion = TEEffectUtils.getEffectVersion();
        Intrinsics.checkNotNullExpressionValue(effectVersion, "getEffectVersion(...)");
        return apiLIZLLL.getTemplateCategorys(strLJ, categoryIds, strLIZIZ, effectVersion, "dc5f99c5911", "cn", tempVersion, "", "fae2a2a24fb82f388aec1c50610d522e");
    }

    public static Observable LJII(ImageTemplateScene scene, String tempVersion, C0UBB c0ubb) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tempVersion, "tempVersion");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("channel", C765500Tth.LIZJ());
        jsonObject.addProperty("template_channel", "");
        jsonObject.addProperty(Constants.EXTRA_KEY_APP_VERSION, ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ());
        jsonObject.addProperty("device_platform", "android");
        jsonObject.addProperty("count", (Number) 0);
        jsonObject.addProperty("sdk_version", TEEffectUtils.getEffectVersion());
        jsonObject.addProperty("access_key", "fae2a2a24fb82f388aec1c50610d522e");
        jsonObject.addProperty("region_key", "cn");
        jsonObject.addProperty("panel_key", LJ(scene));
        jsonObject.addProperty("cursor", (Number) 0);
        C2268221DjV.LIZ().getApplicationService().getClass();
        jsonObject.addProperty("device_id", TeaAgent.getServerDeviceId());
        jsonObject.addProperty("device_type", Build.MODEL);
        jsonObject.addProperty("os_version", Build.VERSION.RELEASE);
        jsonObject.addProperty("aid", Integer.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ()));
        jsonObject.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(ImageTemplateScene.COVER.getValue()));
        jsonObject.addProperty("template_version", tempVersion);
        jsonObject.addProperty("img_uri", "");
        if (c0ubb != null) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("offset_x", Float.valueOf(c0ubb.LIZ));
            jsonObject2.addProperty("offset_y", Float.valueOf(c0ubb.LIZIZ));
            jsonObject2.addProperty("scale", Float.valueOf(c0ubb.LIZJ));
            jsonObject2.addProperty("crop_img_width", Float.valueOf(c0ubb.LIZLLL));
            jsonObject2.addProperty("crop_img_height", Float.valueOf(c0ubb.LJ));
            jsonObject.add("image_adjust_info", jsonObject2);
        }
        return LIZLLL().getTemplatePanel(jsonObject, "");
    }

    public static Observable LJIIIIZZ(String coverTemplateId, Map customizeData, Boolean bool, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
        Intrinsics.checkNotNullParameter(customizeData, "customizeData");
        Api apiLIZLLL = LIZLLL();
        JsonParser jsonParser = new JsonParser();
        JSONObject jSONObject = new JSONObject();
        if (bool != null) {
            jSONObject.put("cover_template_type", !bool.booleanValue() ? 1 : 0);
        }
        jSONObject.put("template_set", "");
        jSONObject.put("cover_template_id", coverTemplateId);
        jSONObject.put("panel_name", "videocovertext");
        jSONObject.put("cover_access_key", "fae2a2a24fb82f388aec1c50610d522e");
        jSONObject.put("text_access_key", "142710f02c3a11e8b42429f14557854a");
        jSONObject.put("template_tools_version", z ? 1 : 0);
        jSONObject.put("text_template_set", new JSONObject(customizeData));
        JsonObject asJsonObject = GsonProtectorUtils.parse(jsonParser, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return apiLIZLLL.uploadHistoryInfo(asJsonObject);
    }

    public static Deferred LIZ(ImageTemplateScene scene, String templateID, String imgUri, int i, int i2, C0UBB c0ubb) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(templateID, "templateID");
        Intrinsics.checkNotNullParameter(imgUri, "imgUri");
        HashMap map = new HashMap();
        map.put("t_id", Long.valueOf(Long.parseLong(templateID)));
        map.put("img_width", Integer.valueOf(i));
        map.put("img_height", Integer.valueOf(i2));
        map.put("img_feature", "[]");
        map.put("req_key", LJFF(scene));
        map.put("img_uri", imgUri);
        if (c0ubb != null) {
            map.put("offset_x", Float.valueOf(c0ubb.LIZ));
            map.put("offset_y", Float.valueOf(c0ubb.LIZIZ));
            map.put("scale", Float.valueOf(c0ubb.LIZJ));
            map.put("crop_img_width", Float.valueOf(c0ubb.LIZLLL));
            map.put("crop_img_height", Float.valueOf(c0ubb.LJ));
        }
        Api api = (Api) LIZJ.getValue();
        String strLJFF = LJFF(scene);
        String strLIZJ = C2325508x8.LIZJ(map);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
        return api.callAlgorithmOpti(strLJFF, strLIZJ);
    }
}
