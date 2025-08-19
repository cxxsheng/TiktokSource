package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface AntiAddictionSettingsApi {
    public static final Companion LIZ = Companion.LIZIZ;

    @GET("/aweme/v1/addiction/info/")
    Observable<AntiAddictionSettingsResponse> getAntiAddictionSetting(@Query("scene_type") String str, @Header("x-tt-request-tag") String str2, @Query("elder_mode") int i);

    @GET("/aweme/v1/addiction/info/")
    Observable<String> getAntiAddictionSettingRaw(@Query("scene_type") String str, @Header("x-tt-request-tag") String str2, @Query("elder_mode") int i);

    @GET("/aweme/v1/addiction/set/info/")
    Observable<BaseResponse> setAntiAddictCustomStyle(@Query("set_info") String str, @Query("set_type") String str2, @Query("scene_type") String str3, @Query("elder_mode") int i);

    @GET("/aweme/v1/addiction/set/info/")
    Deferred<BaseResponse> setAntiAddictCustomStyleAsync(@Query("set_info") String str, @Query("set_type") String str2, @Query("scene_type") String str3, @Query("elder_mode") int i);

    public static final class Companion implements AntiAddictionSettingsApi {
        public static final /* synthetic */ Companion LIZIZ = new Companion();
        public static final Lazy<AntiAddictionSettingsApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(506));

        @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AntiAddictionSettingsApi
        public final Observable<AntiAddictionSettingsResponse> getAntiAddictionSetting(String tag, String str, int i) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Observable<AntiAddictionSettingsResponse> observableObserveOn = LIZJ.getValue().getAntiAddictionSetting(tag, str, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            return observableObserveOn;
        }

        @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AntiAddictionSettingsApi
        public final Observable<String> getAntiAddictionSettingRaw(String tag, String str, int i) {
            Scheduler schedulerMainThread;
            Intrinsics.checkNotNullParameter(tag, "tag");
            Observable<String> observableSubscribeOn = LIZJ.getValue().getAntiAddictionSettingRaw(tag, str, i).subscribeOn(Schedulers.io());
            if (ABManager.getInstance().getBooleanValue(true, "anti_addiction_opt_enable", 31744, true)) {
                schedulerMainThread = Schedulers.io();
            } else {
                schedulerMainThread = AndroidSchedulers.mainThread();
            }
            Observable<String> observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            return observableObserveOn;
        }

        @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AntiAddictionSettingsApi
        public final Deferred<BaseResponse> setAntiAddictCustomStyleAsync(String styleInfo, String styleType, String sceneType, int i) {
            Intrinsics.checkNotNullParameter(styleInfo, "styleInfo");
            Intrinsics.checkNotNullParameter(styleType, "styleType");
            Intrinsics.checkNotNullParameter(sceneType, "sceneType");
            return LIZJ.getValue().setAntiAddictCustomStyleAsync(styleInfo, styleType, sceneType, i);
        }

        @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AntiAddictionSettingsApi
        public final Observable<BaseResponse> setAntiAddictCustomStyle(String styleInfo, String styleType, String sceneType, int i) {
            Intrinsics.checkNotNullParameter(styleInfo, "styleInfo");
            Intrinsics.checkNotNullParameter(styleType, "styleType");
            Intrinsics.checkNotNullParameter(sceneType, "sceneType");
            Observable<BaseResponse> observableObserveOn = LIZJ.getValue().setAntiAddictCustomStyle(styleInfo, styleType, sceneType, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            return observableObserveOn;
        }
    }
}
