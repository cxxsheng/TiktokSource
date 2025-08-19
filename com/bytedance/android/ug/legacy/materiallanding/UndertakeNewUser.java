package com.bytedance.android.ug.legacy.materiallanding;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.Observable;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public final class UndertakeNewUser {
    public static final UndertakeNewUserAPI LIZ = (UndertakeNewUserAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(UndertakeNewUserAPI.class);

    public interface UndertakeNewUserAPI {
        @POST("/aweme/v2/material/sort/continue/")
        Observable<BaseResponse> requestNewUser();
    }

    public static void LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
        eventMapBuilderNewBuilder.appendParam("response", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("undertake_new_request", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.materiallanding.UndertakeNewUser", "com.bytedance.android.ug.legacy.materiallanding.UndertakeNewUser", "sendRequestMob", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
