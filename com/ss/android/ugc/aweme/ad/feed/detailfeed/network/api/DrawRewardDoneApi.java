package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api;

import X.C412450Fzc;
import X.C412460Fzd;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.utils.DrawAdPathUtils;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DrawRewardDoneApi {
    public static final ReadApi LIZ = (ReadApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ReadApi.class);

    public interface ReadApi {
        @POST("/luckycat/aweme/v1/{subPath}")
        Observable<C412450Fzc> postShareDrawRewardResult(@Body C412460Fzd c412460Fzd, @Path("subPath") String str);
    }

    public static Observable LIZ(int i, String enterFrom, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ReadApi readApi = LIZ;
        C412460Fzd c412460Fzd = new C412460Fzd(enterFrom, i, z, str, str2);
        String str3 = (String) ((Map) DrawAdPathUtils.LIZ.getValue()).get(enterFrom);
        if (str3 == null) {
            str3 = "task/done/inspire_draw";
        }
        return readApi.postShareDrawRewardResult(c412460Fzd, str3);
    }
}
