package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import X.AnonymousClass0841;
import Y.AConsumerS127S0100000_40;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes36.dex */
public final class OfflinePlayedCheckManager {
    public static final PlayedCheckApi LIZ = (PlayedCheckApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PlayedCheckApi.class);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(348));

    public interface PlayedCheckApi {
        @FormUrlEncoded
        @POST("/aweme/v1/web/homepage/impression/")
        Observable<AnonymousClass0841> requestVideoPlayedCheck(@Field("aweme_ids") String str);
    }

    public static void LIZ() {
        String strRelease = "";
        for (String str : (Set) LIZIZ.getValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(str);
            sb.append(',');
            strRelease = StringBuilderCache.release(sb);
        }
        LIZ.requestVideoPlayedCheck(strRelease.subSequence(0, strRelease.length() - 2).toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(39), 25), new AConsumerS127S0100000_40((Function1) AFLambdaS356S0000000_4.get$arr$(285), 25));
    }

    public static void LIZIZ(String ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        LIZ.requestVideoPlayedCheck(ids).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(40), 25), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(327), 25));
    }
}
