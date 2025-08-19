package com.bytedance.android.shopping.sku.common.utils;

import X.C336040Czf;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuBuyNowPanelHeightHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(677));

    @SettingPanel("sku一步提单二级页的面板高度配置")
    public static final SkuBuyHeightPercentConfig LIZIZ() {
        Object shopSetting;
        Object skuBuyHeightPercentConfig = new SkuBuyHeightPercentConfig(73, CollectionsKt__CollectionsKt.emptyList());
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("sku_buy_opt_sub_height_percent_config", SkuBuyHeightPercentConfig.class, skuBuyHeightPercentConfig, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    skuBuyHeightPercentConfig = OptSettingManager.getShopSetting("sku_buy_opt_sub_height_percent_config", obj, skuBuyHeightPercentConfig);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("sku_buy_opt_sub_height_percent_config", SkuBuyHeightPercentConfig.class, skuBuyHeightPercentConfig, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    skuBuyHeightPercentConfig = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.com.ut.SkuBuyNowPanelHeightHelper", "getSKU_BUY_OPT_HEIGHT_PERCENT_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("sku_buy_opt_sub_height_percent_config");
                if (shopSetting == null || !(shopSetting instanceof SkuBuyHeightPercentConfig)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("sku_buy_opt_sub_height_percent_config", SkuBuyHeightPercentConfig.class, skuBuyHeightPercentConfig, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("sku_buy_opt_sub_height_percent_config", obj2, skuBuyHeightPercentConfig);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("sku_buy_opt_sub_height_percent_config", SkuBuyHeightPercentConfig.class, skuBuyHeightPercentConfig, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.sh.sk.com.ut.SkuBuyNowPanelHeightHelper", "getSKU_BUY_OPT_HEIGHT_PERCENT_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = skuBuyHeightPercentConfig;
                    }
                    C336040Czf.LIZLLL.put("sku_buy_opt_sub_height_percent_config", shopSetting);
                }
                skuBuyHeightPercentConfig = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.com.ut.SkuBuyNowPanelHeightHelper", "getSKU_BUY_OPT_HEIGHT_PERCENT_CONFIG", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (SkuBuyHeightPercentConfig) skuBuyHeightPercentConfig;
    }

    public static Integer LIZJ(Integer num) {
        if (num == null || num.intValue() <= 0 || num.intValue() >= 100) {
            return null;
        }
        return num;
    }

    public static int LIZ(Integer num, String str) {
        Integer numValueOf;
        Integer numLIZJ = LIZJ(num);
        if (numLIZJ != null) {
            return numLIZJ.intValue();
        }
        JSONObject jSONObject = (JSONObject) LIZ.getValue();
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(jSONObject.optInt(str));
        } else {
            numValueOf = null;
        }
        Integer numLIZJ2 = LIZJ(numValueOf);
        if (numLIZJ2 != null) {
            return numLIZJ2.intValue();
        }
        return 73;
    }

    public static String LIZLLL(Integer num, String str) {
        UrlBuilderV2 urlBuilderV2;
        String query;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (LIZJ(num) != null && ((num == null || num.intValue() != 73) && (query = (urlBuilderV2 = new UrlBuilderV2(str)).getQuery("height_percent")) != null && query.length() != 0)) {
            Iterator<T> it = LIZIZ().getUrlWhiteList().iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                    urlBuilderV2.addOrReplaceParam("height_percent", LIZIZ().getSubHeightPercent());
                    return urlBuilderV2.build();
                }
            }
            return str;
        }
        return str;
    }
}
