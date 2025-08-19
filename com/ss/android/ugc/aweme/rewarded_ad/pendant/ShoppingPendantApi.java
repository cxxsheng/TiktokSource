package com.ss.android.ugc.aweme.rewarded_ad.pendant;

import X.C1131030fQg;
import X.C1131050fQi;
import X.C21398218ht;
import Y.AFunctionS458S0100000_25;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShoppingPendantApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RealApi.class);
    public static Response<C1131030fQg> LIZIZ;

    public static Response LIZIZ(String str) {
        Response response = (Response) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<Response<C1131030fQg>>() { // from class: X.0fQo
        }.getType());
        if (response == null) {
            return null;
        }
        response.setRawResponse(str);
        C21398218ht.LJ(new ALambdaS201S1100000_25(response, (Response<C1131030fQg>) str, (String) 11), null);
        return response;
    }

    public static Observable LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getShoppingPendantInfo: enterFrom=");
        sb.append(str);
        C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
        Response<C1131030fQg> response = LIZIZ;
        if (response != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use cached response: response=");
            sb2.append(response);
            C1131050fQi.LIZIZ(StringBuilderCache.release(sb2));
            LIZIZ = null;
            Observable observableJust = Observable.just(response);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable<R> map = LIZ.getShoppingBonus("init", str, null).map(new AFunctionS458S0100000_25(AFLambdaS383S0000000_25.get$arr$(516), 12));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
