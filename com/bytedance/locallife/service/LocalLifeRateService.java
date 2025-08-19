package com.bytedance.locallife.service;

import X.C1903440zWV;
import X.C1903450zWW;
import X.C1903470zWY;
import X.C1903540zWf;
import X.C1908450zea;
import Y.AConsumerS124S0100000_37;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.page.rate.LifeRateActivity;
import com.bytedance.locallife.rate.net.LifeServiceRateApi;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LocalLifeRateService extends C1908450zea {
    public static final LocalLifeRateService LIZ = new LocalLifeRateService();

    public final void LIZ(Context context, String routerUrl, Long l, HashMap<String, String> ugcMobParams, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routerUrl, "routerUrl");
        Intrinsics.checkNotNullParameter(ugcMobParams, "ugcMobParams");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1903440zWV.LIZIZ.set(string);
        ((LifeServiceRateApi) HostServiceUtilsKt.LJJIJLIJ().LJIIIIZZ(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), true, LifeServiceRateApi.class, CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new C1903470zWY(string), new C1903540zWf(new C1903450zWW())}), "poi_ugc_rate_list", null, string)).getRateList(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0, routerUrl).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(43), 29), new AConsumerS124S0100000_37((Function1) AFLambdaS383S0000000_25.get$arr$(219), 29));
        Intent intent = new Intent(context, (Class<?>) LifeRateActivity.class);
        intent.putExtra("activity_create_timestamp", l);
        intent.putExtra("life_service_rate_list_router_url", routerUrl);
        PoiBundle poiBundle = new PoiBundle();
        poiBundle.ugcMobParams = ugcMobParams;
        poiBundle.ugcSceneType = i;
        intent.putExtra("poi_bundle", poiBundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
