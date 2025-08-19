package com.tt.miniapp.ad;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SplashAdConfigHelper {
    public static final SplashAdConfigHelper INSTANCE = new SplashAdConfigHelper();
    public static final Lazy hostSettings$delegate = LazyKt__LazyJVMKt.lazy((SplashAdConfigHelper$hostSettings$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.ad.SplashAdConfigHelper$hostSettings$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_splash_ad_config_ab");
        }
    });
    public static final Lazy open$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(512));
    public static final Lazy timeOutForView$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public static final Lazy timeOutForRender$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));

    public final JSONObject getHostSettings() {
        return (JSONObject) hostSettings$delegate.getValue();
    }

    public final boolean getOpen() {
        return ((Boolean) open$delegate.getValue()).booleanValue();
    }

    public final long getTimeOutForRender() {
        return ((Number) timeOutForRender$delegate.getValue()).longValue();
    }

    public final long getTimeOutForView() {
        return ((Number) timeOutForView$delegate.getValue()).longValue();
    }
}
