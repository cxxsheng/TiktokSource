package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload;

import X.C1532120prb;
import X.C1532150pre;
import android.app.Application;
import android.content.Context;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.applog.TeaAgent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ECMallColdStartResourceForestHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(274));
    public static volatile Forest LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    static {
        String strLIZ = C1532150pre.LJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        LIZJ = strLIZ;
        String str = C1532120prb.LIZ;
        LIZLLL = "gecko.zijieapi.com";
    }

    public static void LIZ(String geckoUrl, RequestParams params, Function1 callback) {
        Application application;
        Intrinsics.checkNotNullParameter(geckoUrl, "geckoUrl");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZIZ == null) {
            String str = LIZJ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            long appId = appContextManager.getAppId();
            String bussinessVersionName = appContextManager.getBussinessVersionName();
            String serverDeviceId = TeaAgent.getServerDeviceId();
            Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
            ForestConfig forestConfig = new ForestConfig(LIZLLL, new GeckoConfig(appId, str, "offlineX", bussinessVersionName, serverDeviceId, "cn", true), null, 4, null);
            Context context = (Context) LIZ.getValue();
            Forest forest = null;
            if ((context instanceof Application) && (application = (Application) context) != null) {
                forest = new Forest(application, forestConfig);
            }
            LIZIZ = forest;
        }
        Forest forest2 = LIZIZ;
        if (forest2 != null) {
            forest2.fetchResourceAsync(geckoUrl, params, callback);
        }
    }
}
