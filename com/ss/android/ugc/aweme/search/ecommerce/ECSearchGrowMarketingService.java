package com.ss.android.ugc.aweme.search.ecommerce;

import X.C1561260qcb;
import X.C1561280qcd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.common.absettings.ProjectConfig;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchGrowMarketingService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ECSearchGrowMarketingService implements IECSearchGrowMarketingService {
    public static volatile ECSearchGrowMarketingService LIZIZ;

    public static ECSearchGrowMarketingService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchGrowMarketingService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchGrowMarketingService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchGrowMarketingService
    public final void registerGecko() {
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchGrowMarketingService
    public final void LIZ(final String from) {
        GeckoGlobalConfig globalConfig;
        Intrinsics.checkNotNullParameter(from, "from");
        ABManager aBManager = ABManager.getInstance();
        final ProjectConfig[] projectConfigArr = C1561280qcd.LIZ;
        ProjectConfig[] projectConfigArr2 = (ProjectConfig[]) aBManager.getValueSafely(true, "ecom_search_marketing_offline_config", 31744, ProjectConfig[].class, projectConfigArr);
        if (projectConfigArr2 != null) {
            projectConfigArr = projectConfigArr2;
        }
        if (projectConfigArr.length > 0 && (globalConfig = GeckoGlobalManager.inst().getGlobalConfig()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - globalConfig.getAppColdStartTime();
            int i = 65;
            int intValue = ABManager.getInstance().getIntValue(true, "ecom_search_marketing_earliest_preload_interval", 31744, 65);
            if (intValue != 0) {
                i = intValue;
            }
            long j = i * 1000;
            if (j > jCurrentTimeMillis) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_search_grow_marketing_offline_package_trigger_status", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "2"), TuplesKt.to("fetch_when", from)), "com.ss.android.ugc.aweme.search.ecommerce.ECSearchGrowMarketingService", "com.ss.android.ugc.aweme.search.ecommerce.ECSearchGrowMarketingService", "updateGeckoOfflinePackage", "(Ljava/lang/String;)V", "0");
                ThreadUtils.LIZJ(j - jCurrentTimeMillis, new Runnable() { // from class: X.0qcc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_search_grow_marketing_offline_package_trigger_status", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "3"), TuplesKt.to("fetch_when", from)), "com.ss.android.ugc.aweme.search.ecommerce.ECSearchGrowMarketingService", "com.ss.android.ugc.aweme.search.ecommerce.ECSearchGrowMarketingService$updateGeckoOfflinePackage$1", "run", "()V", "0");
                        C1561260qcb.LIZ(from, true, projectConfigArr);
                    }
                });
            } else {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_search_grow_marketing_offline_package_trigger_status", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", ProfileManager.VERSION), TuplesKt.to("fetch_when", from)), "com.ss.android.ugc.aweme.search.ecommerce.ECSearchGrowMarketingService", "com.ss.android.ugc.aweme.search.ecommerce.ECSearchGrowMarketingService", "updateGeckoOfflinePackage", "(Ljava/lang/String;)V", "0");
                C1561260qcb.LIZ(from, false, projectConfigArr);
            }
        }
    }
}
