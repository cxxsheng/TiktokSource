package com.ss.android.ugc.aweme.deeplink.ab.material;

import O.O;
import X.C028K;
import X.C1238980iEn;
import X.C1241180iIL;
import X.C1250890iY0;
import X.C1255180iev;
import X.C1270420j3V;
import X.C1270440j3X;
import X.C1BN0;
import X.InterfaceC1270430j3W;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ug.legacy.api.IMaterialAbilityService;
import com.bytedance.android.ug.legacy.material.MaterialAbilityServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.deeplink.impl.DeeplinkPrefetchImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MaterialAbAbility implements InterfaceC1270430j3W {
    public static boolean LIZIZ;
    public static JsonElement LIZJ;
    public static boolean LJIIIIZZ;
    public static JsonObject LJIIIZ;
    public static Function0<Unit> LJIIJJI;
    public static final MaterialAbAbility LIZ = new MaterialAbAbility();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MaterialAbAbility$SHORT_TIMEOUT_SECONDS$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility$SHORT_TIMEOUT_SECONDS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Lazy lazy = MaterialAbTimeoutSetting.LIZ;
            return Long.valueOf(((Number) MaterialAbTimeoutSetting.LIZ.getValue()).intValue());
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(515));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public static String LJI = "";
    public static String LJII = "";
    public static final AtomicBoolean LJIIJ = new AtomicBoolean(false);
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(516));

    public interface MaterialAdvertisingApi {
        @FormUrlEncoded
        @POST("/aweme/v2/ug/reach/ab_material/")
        Observable<MaterialResponse> getMaterialRealUrl(@Field(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Field("schema") String str2, @Field("material_advertising_ab_key_filter") String str3, @Field("is_retry") int i);
    }

    public static final class MaterialResponse extends BaseResponse {

        @SerializedName("data")
        public JsonObject a;

        public final JsonObject getData() {
            return this.a;
        }
    }

    public static boolean LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canUsePopView: ");
        sb.append(LJII);
        CrashlyticsWrapper.log(4, "MaterialAbAbility", StringBuilderCache.release(sb));
        return Intrinsics.areEqual(LJII, ProfileManager.VERSION);
    }

    public static void LJI() {
        Application application;
        LJIIIIZZ = false;
        LJIIIZ = null;
        LJII = "";
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext().getApplicationContext();
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            application.unregisterActivityLifecycleCallbacks((C1255180iev) LJIIL.getValue());
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.bH0((C1270420j3V) LJIILIIL.getValue());
        }
    }

    public static HashMap LJII() {
        Object value = LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String string = ((Keva) value).getString("material_ab_ability_keva_store_key", "{}");
        if (TextUtils.isEmpty(string)) {
            return new HashMap();
        }
        try {
            Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<HashMap<String, String>>() { // from class: X.08AD
            }.getType());
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            return (HashMap) objFromJson;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.ab.mat.mat2", "gcama", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    @Override // X.InterfaceC1270430j3W
    public final boolean LIZ(Intent deeplinkIntent) {
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        return false;
    }

    public static boolean LJIIIZ(Uri uri) {
        String str;
        C1241180iIL c1241180iILLIZIZ = DeeplinkPrefetchImpl.LIZJ().LIZIZ(new C1238980iEn(uri, Boolean.FALSE), "DEEPLINK");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("白名单 checkSchema ");
        if (c1241180iILLIZIZ.LJIIJ) {
            str = "is";
        } else {
            str = "not";
        }
        sb.append(str);
        sb.append(" allowed");
        ALog.i("MaterialAbAbility", StringBuilderCache.release(sb));
        return c1241180iILLIZIZ.LJIIJ;
    }

    public static boolean LJIIJ(String str) {
        try {
            Uri uri = Uri.parse(str);
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"polaris/lynx_popup", "polaris/lynxview_popup"});
            new StringBuilder();
            return listListOf.contains(O.C(uri.getHost(), uri.getPath()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.mat.mat2", "isLynxPopup", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static String LJ(String str) {
        Object objCreateFailure;
        Uri.Builder builderBuildUpon = Uri.parse("snssdk" + AppContextManager.INSTANCE.getAppId() + "://main").buildUpon();
        try {
            objCreateFailure = Uri.parse(str).getQueryParameter("gd_label");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.mat.mat2", "buildMainActivityScheme", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            builderBuildUpon.appendQueryParameter("gd_label", str2);
        }
        builderBuildUpon.appendQueryParameter("server_origin_scheme", str);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LJIIIIZZ(Function1 onGuideDialogAsync) {
        Intrinsics.checkNotNullParameter(onGuideDialogAsync, "onGuideDialogAsync");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRetryGuideDialogAsync stayFallbackPage ");
        sb.append(LJIIIIZZ);
        sb.append(" isRetrying ");
        AtomicBoolean atomicBoolean = LJIIJ;
        sb.append(atomicBoolean);
        sb.append(" guideDialog ");
        sb.append(LJIIIZ);
        CrashlyticsWrapper.log(4, "MaterialAbAbility", StringBuilderCache.release(sb));
        if (LJIIIIZZ && atomicBoolean.get()) {
            LJIIJJI = new ALambdaS858S0100000_27(onGuideDialogAsync, 138);
        } else {
            onGuideDialogAsync.invoke(LJIIIZ);
            LJI();
        }
    }

    @Override // X.InterfaceC1270430j3W
    public final Uri LIZJ(Intent deeplinkIntent) {
        IMaterialAbilityService iMaterialAbilityServiceLIZLLL;
        IMaterialAbilityService iMaterialAbilityServiceLIZLLL2;
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        try {
            String strValueOf = String.valueOf(deeplinkIntent.getData());
            Uri uri = Uri.parse(strValueOf);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMaterialAbilityService.class, false);
            if (serviceFromMap != null) {
                iMaterialAbilityServiceLIZLLL = (IMaterialAbilityService) serviceFromMap;
            } else {
                iMaterialAbilityServiceLIZLLL = MaterialAbilityServiceImpl.LIZLLL();
            }
            iMaterialAbilityServiceLIZLLL.LIZIZ(uri);
            if (Intrinsics.areEqual(uri.getQueryParameter("is_material_half_screen"), ProfileManager.VERSION)) {
                MaterialAbAbility materialAbAbility = LIZ;
                Intrinsics.checkNotNull(uri);
                materialAbAbility.getClass();
                if (LJIIIZ(uri)) {
                    Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IMaterialAbilityService.class, false);
                    if (serviceFromMap2 != null) {
                        iMaterialAbilityServiceLIZLLL2 = (IMaterialAbilityService) serviceFromMap2;
                    } else {
                        iMaterialAbilityServiceLIZLLL2 = MaterialAbilityServiceImpl.LIZLLL();
                    }
                    iMaterialAbilityServiceLIZLLL2.LIZ(strValueOf);
                    return Uri.parse(LJ(strValueOf));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.mat.mat2", "redirectHalfScreenScheme", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return deeplinkIntent.getData();
    }

    @Override // X.InterfaceC1270430j3W
    public final boolean isMaterialAbSchema(Intent deeplinkIntent) {
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.mat.mat2", "ismat1absc", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "MaterialAbAbility", "match schema Throwable " + th.getMessage());
        }
        if (!((Boolean) MaterialAbEnableSetting.LIZ.getValue()).booleanValue()) {
            CrashlyticsWrapper.log(4, "MaterialAbAbility", "MaterialAb ability is not enable");
            return false;
        }
        Uri uri = Uri.parse(String.valueOf(deeplinkIntent.getData()));
        if (Intrinsics.areEqual(uri.getHost(), "thirdlaunchab") && StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("ab_key")) && StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("fallback_schema"))) {
            CrashlyticsWrapper.log(4, "MaterialAbAbility", "match schema success, originUrl: " + uri);
            return true;
        }
        return false;
    }

    public static String LJIILIIL(JsonObject jsonObject, String str) {
        JsonElement jsonElement;
        if (jsonObject != null) {
            try {
                JsonObject asJsonObject = jsonObject.getAsJsonObject("material_advertising");
                if (asJsonObject != null && (jsonElement = asJsonObject.get(str)) != null) {
                    return jsonElement.getAsString();
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.ab.mat.mat2", "safgstrfd", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static String LIZLLL(String str, String url) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            HashMap<String, String> queryMap = UriUtilKt.getQueryMap(uri);
            queryMap.remove("fallback_schema");
            if (!LJIIJ(str)) {
                queryMap.remove("is_material_half_screen");
            }
            Uri uri2 = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            String string = C028K.LIZ(false, queryMap, uri2).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.ab.mat.mat2", "apqpf", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    @Override // X.InterfaceC1270430j3W
    public final void LIZIZ(Intent deeplinkIntent, final Function1<? super Uri, Unit> onFinish) {
        boolean z;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        String strValueOf = String.valueOf(deeplinkIntent.getData());
        if (strValueOf.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (z) {
            onFinish.invoke(null);
            return;
        }
        Uri uri = Uri.parse(strValueOf);
        String queryParameter = uri.getQueryParameter("ab_key");
        final String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        LJI = queryParameter;
        String strLJ = (String) LJII().get(LJI);
        if (strLJ == null) {
            strLJ = "";
        }
        String jSONString = FormatExtensionKtKt.toJSONString(new C1270440j3X(CollectionsKt__CollectionsKt.mutableListOf(LJI)));
        Intrinsics.checkNotNull(uri);
        String str2 = UriUtilKt.getQueryMap(uri).get("use_cache");
        if (str2 == null) {
            str2 = ProfileManager.VERSION;
        }
        if (!Intrinsics.areEqual(str2, "0") && LJI.length() > 0 && StringExtKt.isNotNullOrEmpty(strLJ)) {
            String str3 = (String) LJII().get("can_use_popview");
            if (str3 != null) {
                str = str3;
            }
            LJII = str;
            if (LJFF()) {
                strLJ = LJ(strLJ);
            }
            onFinish.invoke(Uri.parse(strLJ));
            LJIILJJIL(jSONString, LJI, strValueOf, true, false, null);
            return;
        }
        try {
            MaterialAbAbility materialAbAbility = LIZ;
            String queryParameter2 = Uri.parse(strValueOf).getQueryParameter("fallback_schema");
            Intrinsics.checkNotNull(queryParameter2);
            materialAbAbility.getClass();
            objCreateFailure = LIZLLL(queryParameter2, strValueOf);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.mat.mat2", "remat1rea1ur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        String str4 = (String) obj;
        if (str4 != null) {
            str = str4;
        }
        CrashlyticsWrapper.log(4, "MaterialAbAbility", "fallBackSchema ".concat(str));
        C1250890iY0.LJ(deeplinkIntent);
        LJIILJJIL(jSONString, LJI, strValueOf, true, true, new Function2<String, JsonObject, Unit>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility$requestMaterialRealUrl$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str5, JsonObject jsonObject) {
                String strIfNullOrEmpty;
                String str6 = str5;
                MaterialAbAbility.LIZ.getClass();
                if (MaterialAbAbility.LJFF()) {
                    strIfNullOrEmpty = MaterialAbAbility.LJ(KtSafeMethodExtensionKt.ifNullOrEmpty(str6, str));
                } else {
                    strIfNullOrEmpty = KtSafeMethodExtensionKt.ifNullOrEmpty(str6, str);
                }
                onFinish.invoke(Uri.parse(strIfNullOrEmpty));
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(final java.lang.String r20, final java.lang.String r21, final java.lang.String r22, final boolean r23, final boolean r24, final kotlin.jvm.functions.Function2 r25) {
        /*
            long r5 = android.os.SystemClock.uptimeMillis()
            r1 = 1
            r13 = r24
            r12 = r23
            if (r12 == 0) goto L79
            if (r13 != 0) goto L79
            r9 = 1
        Le:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r10 = r0.longValue()
        L1a:
            if (r12 != 0) goto L21
            java.util.concurrent.atomic.AtomicBoolean r0 = com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility.LJIIJ
            r0.set(r1)
        L21:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility.LJFF
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility$MaterialAdvertisingApi r1 = (com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility.MaterialAdvertisingApi) r1
            r0 = r12 ^ 1
            r8 = r22
            r15 = r21
            r14 = r20
            io.reactivex.Observable r1 = r1.getMaterialRealUrl(r14, r8, r15, r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Observable r3 = r1.timeout(r10, r0)
            com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility$tryRequestServer$serverApi$1 r1 = new com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility$tryRequestServer$serverApi$1
            r7 = r25
            r16 = r1
            r17 = r5
            r19 = r8
            r20 = r15
            r21 = r9
            r22 = r10
            r24 = r12
            r25 = r7
            r16.<init>()
            Y.AConsumerS114S0100000_27 r2 = new Y.AConsumerS114S0100000_27
            r0 = 29
            r2.<init>(r1, r0)
            com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility$tryRequestServer$serverApi$2 r4 = new com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility$tryRequestServer$serverApi$2
            r4.<init>()
            Y.AConsumerS114S0100000_27 r1 = new Y.AConsumerS114S0100000_27
            r0 = 29
            r1.<init>(r4, r0)
            r3.subscribe(r2, r1)
            return
        L79:
            r9 = 0
            if (r12 != 0) goto Le
            r10 = 15
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility.LJIILJJIL(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function2):void");
    }

    public static void LJIIJJI(String str, String str2, int i, boolean z, long j, long j2, Boolean bool, JsonObject jsonObject) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("url", str);
        eventMapBuilderNewBuilder.appendParam("real_url", str2);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("timeout_threshold", j);
        eventMapBuilderNewBuilder.appendParam("cost_time", j2);
        eventMapBuilderNewBuilder.appendParam("use_cache", z ? 1 : 0);
        if (bool != null) {
            eventMapBuilderNewBuilder.appendParam("stay_fallback_page", bool.booleanValue() ? 1 : 0);
            if (jsonObject != null) {
                string = jsonObject.toString();
            } else {
                string = null;
            }
            eventMapBuilderNewBuilder.appendParam("guide_dialog_data", string);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_advertising_recall_track", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility", "com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility", "materialTechMob", "(Ljava/lang/String;Ljava/lang/String;IZJJLjava/lang/Boolean;Lcom/google/gson/JsonObject;)V", "0");
    }
}
