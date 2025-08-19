package com.minigame.merge.miniapp.ad.manager;

import X.C0JRY;
import X.C1CDW;
import X.C485420Iu1;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.ad.model.AdModel;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS162S1200000_35;
import kotlin.jvm.internal.ALambdaS36S1110000_11;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ProtectNewUserForAd {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public final ProtectNewUserForAd$mLifecycleObserver$1 LIZJ;

    public static boolean LIZLLL(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        String strLIZIZ = LIZIZ(appId);
        if (!C0JRY.LIZ().contains(strLIZIZ) || C0JRY.LIZ().getInt(strLIZIZ, 0) <= 0) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(String str) {
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        String deviceId = HostAppInfoUtil.getHostInfo().getDeviceId("");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(deviceId);
        sb.append(str);
        sb.append(appId);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZJ(String str) {
        JSONArray jSONArrayOptJSONArray;
        HostAppInfoUtil.getHostApplication();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_AD_CONFIG);
        if (jSONObjectLIZLLL == null || (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray(GameSettings.BdpGameAdConfig.AD_PROTECTION_BLOCK_LIST.toString())) == null) {
            return false;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i, null);
            if (strOptString != null && Intrinsics.areEqual(str, strOptString)) {
                return true;
            }
        }
        return false;
    }

    public ProtectNewUserForAd(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "ProtectNewUserForAd";
        this.LIZJ = new ProtectNewUserForAd$mLifecycleObserver$1(this);
        IAppInfo appInfo = appContext.getAppInfo();
        if (appInfo.isGame()) {
            String appId = appInfo.getAppId();
            if (!LIZJ(appId == null ? "" : appId)) {
                String appId2 = appInfo.getAppId();
                String str = appId2 != null ? appId2 : "";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryRefreshOldUserStatus appId:");
                sb.append(str);
                BdpLogger.d("ProtectNewUserForAd", StringBuilderCache.release(sb));
                BdpPool.runOnAsyncIfMain(new ALambdaS162S1200000_35(this, str, appContext, 2));
            }
        }
    }

    public final boolean LJ(GameAdModel adModel) {
        AdType adType;
        AdModel adModel2;
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        if (this.LIZ.getAppInfo().isGame()) {
            HostAppInfoUtil.getHostApplication();
            if (C485420Iu1.LIZ(false, GameSettings.BDP_GAME_AD_CONFIG, GameSettings.BdpGameAdConfig.ENABLE_NEW_USER_PROTECT)) {
                String appId = this.LIZ.getAppInfo().getAppId();
                String str = "";
                if (appId == null) {
                    appId = "";
                }
                if (!LIZJ(appId)) {
                    AdContextService adContextService = (AdContextService) this.LIZ.getService(AdContextService.class);
                    String str2 = adModel.adUnitId;
                    if (this.LIZ.getAppInfo().isGame()) {
                        adType = AdType.GAME_EXCITING_VIDEO;
                    } else {
                        adType = AdType.APP_EXCITING_VIDEO;
                    }
                    C1CDW c1cdwCheckAdUnitId = adContextService.checkAdUnitId(str2, adType);
                    Intrinsics.checkNotNullExpressionValue(c1cdwCheckAdUnitId, "adContextService.checkAd…ontext.appInfo.isGame()))");
                    if (c1cdwCheckAdUnitId.LIZ && (adModel2 = c1cdwCheckAdUnitId.LJFF) != null) {
                        String appId2 = this.LIZ.getAppInfo().getAppId();
                        if (appId2 != null) {
                            str = appId2;
                        }
                        adModel2.d = LIZLLL(str);
                        return c1cdwCheckAdUnitId.LJFF.d;
                    }
                    String str3 = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("markProtectFlag appId:");
                    sb.append(this.LIZ.getAppInfo().getAppId());
                    sb.append(" isNewUser:");
                    sb.append(false);
                    BdpLogger.d(str3, StringBuilderCache.release(sb));
                }
            }
        }
        return false;
    }

    public final void LIZ(String str, final boolean z) {
        String str2 = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkOrSetOldUser appId:");
        sb.append(str);
        BdpLogger.d(str2, StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycle(this.LIZ);
        chainCreate.postOnIO();
        Chain<N> map = chainCreate.map(new ALambdaS36S1110000_11(str, z, this, 5));
        final ProtectNewUserForAd$checkOrSetOldUser$2 protectNewUserForAd$checkOrSetOldUser$2 = (ProtectNewUserForAd$checkOrSetOldUser$2) new Function2<Flow, Throwable, Boolean>() { // from class: com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd$checkOrSetOldUser$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.FALSE;
            }
        };
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hoq
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = protectNewUserForAd$checkOrSetOldUser$2;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).map(new Function2<Flow, Boolean, Unit>() { // from class: com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd$checkOrSetOldUser$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Boolean bool) {
                Flow map2 = flow;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                if (!z && zBooleanValue) {
                    ProtectNewUserForAd$mLifecycleObserver$1 protectNewUserForAd$mLifecycleObserver$1 = this.LIZJ;
                    if (protectNewUserForAd$mLifecycleObserver$1.c) {
                        BdpPool.runOnAsyncIfMain(new ALambdaS560S0200000_35(protectNewUserForAd$mLifecycleObserver$1.e, protectNewUserForAd$mLifecycleObserver$1, 37));
                    }
                }
                return Unit.INSTANCE;
            }
        }).start();
    }
}
