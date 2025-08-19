package com.ss.android.ugc.push.permission_dialog;

import X.C2338508zE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class PushPermissionDialogPuller {
    public static final PushPermissionInterface LIZ = (PushPermissionInterface) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PushPermissionInterface.class);

    public interface PushPermissionInterface {
        @FormUrlEncoded
        @POST("/cloudpush/pull/psort/v2/")
        ListenableFuture<String> getPushPermissionDialogGuideData(@Header("x-tt-request-tag") String str, @Field("push_type") String str2, @Field("permission_scene") String str3, @Field("permission_type") String str4, @Field("trigger_extra") String str5);

        @GET("/aweme/v1/user/settings/")
        Object getUserSetting(@Query("use_new_push_settings") int i, Continuation<? super HashMap<String, Object>> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        Object setUserSettingBatch(@Field("use_new_push_settings") int i, @Field("multi_filed_value_list") String str, Continuation<? super BaseResponse> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        Object setUserSettingV3(@Field("field") String str, @Field("value") int i, @Field("use_new_push_settings") int i2, Continuation<? super BaseResponse> continuation);

        @FormUrlEncoded
        @POST("https://polaris.zijieapi.com/polaris/task/do_action")
        Object uploadTask(@Query("task_id") String str, @Query("group") String str2, @FieldMap Map<String, Object> map, Continuation<? super C2338508zE> continuation);
    }

    public static Object LIZJ(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getUnconfined(), new PushPermissionDialogPuller$setUserSettingBatch$2(str, null), continuation);
    }

    public static Object LIZIZ(int i, String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getUnconfined(), new PushPermissionDialogPuller$setUserSetting$2(str, i, null), continuation);
    }

    public static PushPermissionGuideResponse LIZLLL(String permissionSceneStr, PermissionType permissionType, JSONObject triggerExtra) {
        Intrinsics.checkNotNullParameter(permissionSceneStr, "permissionSceneStr");
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(triggerExtra, "triggerExtra");
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter()).second;
        try {
            Intrinsics.checkNotNull(str);
            return LIZ(str, permissionSceneStr, permissionType, triggerExtra);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.pus22", "sygpuspegud", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse LIZ(java.lang.String r7, java.lang.String r8, com.ss.android.ugc.awemepushapi.PermissionType r9, org.json.JSONObject r10) throws org.json.JSONException {
        /*
            java.lang.String r3 = "pull_permission"
            java.lang.String r0 = "event_type"
            r4 = r8
            r10.put(r0, r4)
            com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r1 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
            if (r1 == 0) goto L29
            java.lang.String r5 = r9.getType()
            java.lang.String r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r10)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r2 = r7
            com.google.common.util.concurrent.ListenableFuture r0 = r1.getPushPermissionDialogGuideData(r2, r3, r4, r5, r6)
            if (r0 == 0) goto L29
            java.lang.Object r2 = r0.get()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L29
            goto L2b
        L29:
            java.lang.String r2 = ""
        L2b:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L61
            java.lang.Class<com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse> r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse.class
            java.lang.Object r5 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L61
            com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse r5 = (com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse) r5     // Catch: java.lang.Exception -> L61
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L61
            r1.<init>(r2)     // Catch: java.lang.Exception -> L61
            java.lang.String r0 = "data"
            org.json.JSONObject r4 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L61
            if (r4 == 0) goto L60
            java.util.Iterator r3 = r4.keys()     // Catch: java.lang.Exception -> L61
        L48:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L60
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Exception -> L61
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L61
            java.lang.Object r1 = r4.get(r2)     // Catch: java.lang.Exception -> L61
            java.util.Map r0 = r5.getData()     // Catch: java.lang.Exception -> L61
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L61
            goto L48
        L60:
            return r5
        L61:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.pus.per3.pus22"
            java.lang.String r2 = "gpuspedigud"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ(java.lang.String, java.lang.String, com.ss.android.ugc.awemepushapi.PermissionType, org.json.JSONObject):com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse");
    }
}
