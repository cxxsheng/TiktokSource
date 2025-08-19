package com.ss.android.ad.splash.core.version.kv;

import X.C21331918Ti;
import X.InterfaceC1358770lM0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VersionConvertBusinessFactory implements InterfaceC1358770lM0<C21331918Ti> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(152));

    @Override // X.InterfaceC1358770lM0
    public final String LIZIZ(C21331918Ti business) {
        Intrinsics.checkNotNullParameter(business, "business");
        String json = GsonProtectorUtils.toJson((Gson) this.LIZ.getValue(), business);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(business)");
        return json;
    }

    @Override // X.InterfaceC1358770lM0
    public final C21331918Ti LIZ(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            return (C21331918Ti) GsonProtectorUtils.fromJson((Gson) this.LIZ.getValue(), json, C21331918Ti.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.version.kv.VersionConvertBusinessFactory", "parseJson2T", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            SplashAdLogger.DEFAULT.aLogE("VersionControl", "gson parse error", e, 0L);
            return null;
        }
    }
}
