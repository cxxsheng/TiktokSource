package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import X.C02UT;
import X.C18TA;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SplashMetaInfoCache {
    public volatile boolean LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(104));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS858S0100000_27(this, 24));
    public final ConcurrentHashMap<String, C18TA> LIZLLL = new ConcurrentHashMap<>();

    public final ConcurrentHashMap<String, C18TA> LIZ() {
        return (ConcurrentHashMap) this.LIZJ.getValue();
    }

    public final C18TA LIZIZ(String splashId) {
        Intrinsics.checkNotNullParameter(splashId, "splashId");
        if (this.LIZIZ) {
            C18TA c18ta = LIZ().get(splashId);
            if (c18ta != null) {
                return c18ta;
            }
            SplashAdLogger.COMMON.i("SplashMetaInfoCache", "read from entireMetaInfoMap is null");
        }
        C18TA c18ta2 = this.LIZLLL.get(splashId);
        if (c18ta2 != null) {
            return c18ta2;
        }
        String[] stringArray = ((Keva) this.LIZ.getValue()).getStringArray(splashId, null);
        if ((stringArray instanceof String[]) && stringArray != null && stringArray.length != 0) {
            C18TA c18taLIZ = C02UT.LIZ(stringArray);
            this.LIZLLL.put(splashId, c18taLIZ);
            return c18taLIZ;
        }
        SplashAdLogger.COMMON.i("SplashMetaInfoCache", "propertyArray is null");
        return null;
    }
}
