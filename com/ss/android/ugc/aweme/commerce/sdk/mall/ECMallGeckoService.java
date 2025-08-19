package com.ss.android.ugc.aweme.commerce.sdk.mall;

import com.bytedance.android.shopping.api.mall.IECMallGeckoService;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallGeckoLockOptConfig;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallGeckoService implements IECMallGeckoService {
    public static volatile ECMallGeckoService LIZIZ;
    public Boolean LIZ;

    public static ECMallGeckoService LIZLLL() {
        if (LIZIZ == null) {
            synchronized (ECMallGeckoService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECMallGeckoService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallGeckoService
    public final boolean LIZIZ() {
        MixedMallPreloadUtil.LIZ.getClass();
        return MixedMallPreloadUtil.LIZIZ();
    }

    public static IECMallGeckoService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallGeckoService.class, false);
        if (serviceFromMap != null) {
            return (IECMallGeckoService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallGeckoService
    public final boolean LIZ() {
        GeckoGlobalConfig.ENVType env;
        Boolean bool = this.LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        String channel = AppContextManager.INSTANCE.getChannel();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = channel.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Lazy lazy = MallGeckoLockOptConfig.LIZ;
        boolean z = false;
        if (((Number) MallGeckoLockOptConfig.LIZ.getValue()).intValue() > 0 && !Intrinsics.areEqual(lowerCase, "test")) {
            this.LIZ = Boolean.TRUE;
            return true;
        }
        GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
        if (globalConfig != null) {
            env = globalConfig.getEnv();
        } else {
            env = null;
        }
        if (env == GeckoGlobalConfig.ENVType.PROD) {
            z = true;
        }
        this.LIZ = Boolean.valueOf(z);
        return z;
    }
}
