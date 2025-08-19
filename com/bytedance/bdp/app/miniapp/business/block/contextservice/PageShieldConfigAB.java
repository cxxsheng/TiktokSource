package com.bytedance.bdp.app.miniapp.business.block.contextservice;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PageShieldConfigAB {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<JSONObject>() { // from class: com.bytedance.bdp.app.miniapp.business.block.contextservice.PageShieldConfigAB$pageShieldStrategyConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() {
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ai_page_shield_config");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bdp_ai_page_shield_config: ");
                    sb.append(settingJson);
                    BdpLogger.i("PageShieldConfigAB", StringBuilderCache.release(sb));
                }
                return settingJson;
            }
        });
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.bytedance.bdp.app.miniapp.business.block.contextservice.PageShieldConfigAB$pageShieldStrategy$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                JSONObject jSONObject = (JSONObject) PageShieldConfigAB.LIZ.getValue();
                int iOptInt = 0;
                if (jSONObject != null) {
                    iOptInt = jSONObject.optInt("strategy", 0);
                }
                return Integer.valueOf(iOptInt);
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.bytedance.bdp.app.miniapp.business.block.contextservice.PageShieldConfigAB$pageShieldCacheTimeMs$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                JSONObject jSONObject = (JSONObject) PageShieldConfigAB.LIZ.getValue();
                long jOptLong = 600;
                if (jSONObject != null) {
                    jOptLong = jSONObject.optLong("shield_page_cache_time", 600L);
                }
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("shield_page_cache_time : ");
                    sb.append(jOptLong);
                    BdpLogger.i("PageShieldConfigAB", StringBuilderCache.release(sb));
                }
                return Long.valueOf(jOptLong * 1000);
            }
        });
    }
}
