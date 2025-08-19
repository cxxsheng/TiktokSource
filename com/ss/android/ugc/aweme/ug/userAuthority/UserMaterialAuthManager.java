package com.ss.android.ugc.aweme.ug.userAuthority;

import X.C675180QTp;
import X.C785030Uk6;
import Y.AConsumerS103S0100000_16;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.model.PopupResponse;
import com.ss.android.ugc.aweme.setting.model.PopupSetting;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes17.dex */
public final class UserMaterialAuthManager {
    public static final UserMaterialAuthApi LIZIZ;
    public static final C675180QTp LIZJ;
    public static final C785030Uk6 LIZLLL;
    public static PopupSetting.PopupText LJ;
    public static final UserMaterialAuthManager LIZ = new UserMaterialAuthManager();
    public static boolean LJFF = true;

    public interface UserMaterialAuthApi {
        @GET("/aweme/v1/user/popup/")
        Observable<PopupResponse> requestPopupConfig();

        @POST("/aweme/v1/user/agreement/sign/")
        Observable<SignUserResponse> uploadUser();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0QTp] */
    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(UserMaterialAuthApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (UserMaterialAuthApi) objCreate;
        LIZLLL = new C785030Uk6();
        LIZJ = new Object() { // from class: X.0QTp
        };
    }

    public static boolean LIZ() {
        C785030Uk6 c785030Uk6 = LIZLLL;
        if (c785030Uk6.LIZ.getInt(C785030Uk6.LIZ("showed_time_key"), 0) >= c785030Uk6.LIZ.getInt(C785030Uk6.LIZ("amount_show_time_key"), 0) || AccountProxyService.userService().getCurUser().isSecret()) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("toast_type", "copyright_permission");
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager", "com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager", "mobDialogClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(Context context, Function1 function1) {
        int i;
        if (ABManager.getInstance().getIntValue(true, "show_grpd_promotion_agreement_popup", 31744, 0) != 0 && LJFF) {
            C785030Uk6 c785030Uk6 = LIZLLL;
            if (!c785030Uk6.LIZ.getBoolean(C785030Uk6.LIZ("accepted_key"), false)) {
                long j = c785030Uk6.LIZ.getLong(C785030Uk6.LIZ("last_show_time_stamp_key"), 0L);
                if (j <= 0 || ((i = c785030Uk6.LIZ.getInt(C785030Uk6.LIZ("interval_key"), 30)) > 0 && System.currentTimeMillis() - j > i * 86400000 && LJFF)) {
                    LIZIZ.requestPopupConfig().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS496S0200000_23(function1, (Function1<? super Integer, Unit>) context, (Context) 65), 71), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(function1, (Function1<? super Throwable, Unit>) 1173), 71));
                    return;
                }
            }
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(Boolean.FALSE);
    }
}
