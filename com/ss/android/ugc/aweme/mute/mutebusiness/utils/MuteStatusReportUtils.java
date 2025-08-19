package com.ss.android.ugc.aweme.mute.mutebusiness.utils;

import X.C0HU0;
import Y.AConsumerS97S0100000_9;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteFunctionSwitchManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class MuteStatusReportUtils {
    public static boolean LIZ = true;
    public static final MuteStatusReportApi LIZIZ = (MuteStatusReportApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(MuteStatusReportApi.class);

    public interface MuteStatusReportApi {
        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        Observable<BaseResponse> setSetting(@Field("field") String str, @Field("value") int i);
    }

    public static void LIZ() {
        String curUserId;
        if (LIZ && C0HU0.LIZ && AccountProxyService.userService().isLogin() && MuteFunctionSwitchManager.LIZ()) {
            Keva keva = MuteStoreUtils.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_have_report_mute");
            IAccountUserService iAccountUserService = (IAccountUserService) MuteStoreUtils.LIZIZ.getValue();
            if (iAccountUserService != null) {
                curUserId = iAccountUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            sb.append(curUserId);
            if (!MuteStoreUtils.LIZ.getBoolean(StringBuilderCache.release(sb), false)) {
                LIZ = false;
                LIZIZ.setSetting("silence_mode_state", 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(169), 36));
            }
        }
    }
}
