package com.ss.android.ugc.aweme.live.settings;

import X.C14OE;
import X.C937420aOP;
import X.InterfaceC1294980jh7;
import X.InterfaceC1295030jhC;
import Y.AContinuationS311S0200000_27;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.livesdk.preinit.LiveInitOptNewABProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public final class LiveSDKSettingManager implements InterfaceC1294980jh7 {
    public static final LiveSDKSettingManager LIZIZ = new LiveSDKSettingManager();
    public final LiveSDKSettingApi LIZ;

    public LiveSDKSettingManager() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        this.LIZ = (LiveSDKSettingApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(StringBuilderCache.release(sb)).create(LiveSDKSettingApi.class);
    }

    @Override // X.InterfaceC1294980jh7
    public final Map<String, String> getSettingExtraParams() {
        Map<String, String> settingExtraParams;
        if (LiveInitOptNewABProxy.LIZ().LIZ()) {
            settingExtraParams = LiveOuterService.LLLLLLIL().getLiveSettingService().getSettingExtraParams();
        } else {
            settingExtraParams = ((InterfaceC1295030jhC) C937420aOP.LIZIZ(InterfaceC1295030jhC.class)).getSettingExtraParams();
        }
        if (settingExtraParams == null || settingExtraParams.isEmpty()) {
            HashMap map = new HashMap();
            map.put("dolphin_incr", ProfileManager.VERSION);
            return map;
        }
        return settingExtraParams;
    }

    @Override // X.InterfaceC1294980jh7
    public final long LIZIZ(Context context) {
        if (context == null) {
            return 0L;
        }
        return SharedPrefHelper.LIZJ(context, "live-app-core-sdk").LJI("live_setting_request_timestamp", 0L);
    }

    @Override // X.InterfaceC1294980jh7
    public final void LIZ(long j, Context context) {
        if (context == null) {
            return;
        }
        SharedPrefHelper.LIZJ(context, "live-app-core-sdk").LJIIJ(Long.valueOf(j), "live_setting_request_timestamp");
    }

    public final void LIZJ(Context context, final boolean z) {
        String str;
        HashMap map = new HashMap();
        long jLIZIZ = LIZIZ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jLIZIZ);
        sb.append("");
        map.put("live_settings_time", StringBuilderCache.release(sb));
        map.put("host_abi", Build.CPU_ABI);
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_android_pad", str);
        map.putAll(getSettingExtraParams());
        C14OE.a.putCommonParams(map);
        this.LIZ.querySettings(map, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.live.settings.LiveSDKSettingManager.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                if (z) {
                    return 0;
                }
                return 1;
            }
        }).second).continueWith(new AContinuationS311S0200000_27(this, context, 2));
    }
}
