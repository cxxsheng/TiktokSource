package com.bytedance.android.shopping.mall.homepage.tools;

import X.InterfaceC589170Mwy;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class NativeMallGeckoHelper implements InterfaceC589170Mwy {
    public static final NativeMallGeckoHelper LIZ = new NativeMallGeckoHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(344));

    public static boolean LJFF() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public final String LIZ() {
        if (LJFF()) {
            return "5fb33cde3ebff01c8433ddc22aac0816";
        }
        return "36723dc3e85a23e701d1697d57de07ed";
    }

    public final Long LJI() {
        return HybridForestLoader.INSTANCE.channelVersion(LIZIZ());
    }

    public final RequestParams LIZLLL() {
        RequestParams requestParams = new RequestParams(null, 1, null);
        NativeMallGeckoHelper nativeMallGeckoHelper = LIZ;
        requestParams.setAccessKey(nativeMallGeckoHelper.LIZ());
        requestParams.setChannel(nativeMallGeckoHelper.LIZIZ());
        requestParams.setBundle("config.json");
        return requestParams;
    }

    public final String LIZIZ() {
        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
        hybridAppInfoService.getClass();
        if (HybridAppInfoService.LJIIIZ()) {
            return "ecom_mall_cards_dylite";
        }
        if (HybridAppInfoService.LJIIJJI()) {
            return "ecom_mall_cards_legou";
        }
        if (hybridAppInfoService.isToutiao()) {
            return "ecom_mall_cards_toutiao";
        }
        if (hybridAppInfoService.isFanqieCT()) {
            return "ecom_mall_cards_novelfm";
        }
        if (hybridAppInfoService.isFanqieXS()) {
            return "ecom_mall_cards_noveldr";
        }
        if (hybridAppInfoService.isFanqieShortSeries()) {
            return "ecom_mall_cards_novelhg";
        }
        if (HybridAppInfoService.LJIIJ()) {
            return "ecom_mall_cards_huoshan";
        }
        if (hybridAppInfoService.isXiGua()) {
            return "ecom_mall_cards_xigua";
        }
        if (((Boolean) HybridAppInfoService.LJFF.getValue()).booleanValue()) {
            return "ecom_mall_cards";
        }
        return "ecom_mall_cards_saas";
    }

    public static String LIZJ() {
        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
        hybridAppInfoService.getClass();
        GeckoGlobalConfig.ENVType env = null;
        if (HybridAppInfoService.LJIIIZ()) {
            GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
            if (globalConfig != null) {
                env = globalConfig.getEnv();
            }
            if (env != GeckoGlobalConfig.ENVType.PROD) {
                return "https://tosv.byted.org/obj/gecko-internal/10180/gecko/resource/ecom_mall_cards_dylite/config.json";
            }
            return "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_mall_cards_dylite/config.json";
        }
        if (HybridAppInfoService.LJIIJ()) {
            GeckoGlobalConfig globalConfig2 = GeckoGlobalManager.inst().getGlobalConfig();
            if (globalConfig2 != null) {
                env = globalConfig2.getEnv();
            }
            if (env != GeckoGlobalConfig.ENVType.PROD) {
                return "https://tosv.byted.org/obj/gecko-internal/10180/gecko/resource/ecom_mall_cards_huoshan/config.json";
            }
            return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/mall/saas/8663/ecom_mall_cards_huoshan/config.json";
        }
        if (hybridAppInfoService.isToutiao()) {
            GeckoGlobalConfig globalConfig3 = GeckoGlobalManager.inst().getGlobalConfig();
            if (globalConfig3 != null) {
                env = globalConfig3.getEnv();
            }
            if (env != GeckoGlobalConfig.ENVType.PROD) {
                return "https://tosv.byted.org/obj/gecko-internal/10180/gecko/resource/ecom_mall_cards_toutiao/config.json";
            }
            return "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_mall_cards_toutiao/config.json";
        }
        if (hybridAppInfoService.isFanqieXS()) {
            return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/mall/saas/1967/ecom_mall_cards_noveldr/config.json";
        }
        if (hybridAppInfoService.isFanqieShortSeries()) {
            return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/mall/saas/8662/ecom_mall_cards_novelhg/config.json";
        }
        if (hybridAppInfoService.isFanqieCT()) {
            return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/mall/saas/3040/ecom_mall_cards_novelfm/config.json";
        }
        if (!HybridAppInfoService.LJIIJ()) {
            if (hybridAppInfoService.isXiGua()) {
                return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/mall/saas/32/ecom_mall_cards_xigua/config.json";
            }
            if (HybridAppInfoService.LJIIJJI()) {
                return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/ecom/lynx/ecom_mall_cards_legou/config.json";
            }
            if (((Boolean) HybridAppInfoService.LJFF.getValue()).booleanValue()) {
                return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/ecom/lynx/ecom_mall_cards/config.json";
            }
            return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/ecom/lynx/ecom_mall_cards_saas/config.json";
        }
        return "https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/mall/saas/8663/ecom_mall_cards_huoshan/config.json";
    }

    public final String LJ(String pageName) {
        GeckoGlobalConfig.ENVType env;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIIZ()) {
            GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
            if (globalConfig != null) {
                env = globalConfig.getEnv();
            } else {
                env = null;
            }
            if (env != GeckoGlobalConfig.ENVType.PROD) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://tosv.byted.org/obj/gecko-internal/10180/gecko/resource/ecom_mall_cards_dylite/");
                sb.append(pageName);
                sb.append("_config.json");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_mall_cards_dylite/");
            sb2.append(pageName);
            sb2.append("_config.json");
            return StringBuilderCache.release(sb2);
        }
        String strLIZIZ = LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://lf-ecom-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/ecom/lynx/");
        sb3.append(strLIZIZ);
        sb3.append('/');
        sb3.append(pageName);
        sb3.append("_config.json");
        return StringBuilderCache.release(sb3);
    }
}
