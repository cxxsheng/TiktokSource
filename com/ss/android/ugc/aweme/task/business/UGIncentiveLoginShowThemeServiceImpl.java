package com.ss.android.ugc.aweme.task.business;

import X.C02I2;
import X.C1103980ej3;
import X.C1107670ep0;
import X.InterfaceC1103990ej4;
import X.InterfaceC1104850ekS;
import com.bytedance.android.ug.legacy.api.IUGUndertakeService;
import com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.ILoginShowThemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class UGIncentiveLoginShowThemeServiceImpl implements ILoginShowThemeService {
    public static volatile UGIncentiveLoginShowThemeServiceImpl LIZ;

    public static UGIncentiveLoginShowThemeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (UGIncentiveLoginShowThemeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UGIncentiveLoginShowThemeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.ILoginShowThemeService
    public final HashMap<String, Boolean> LIZ() throws JSONException {
        IUGUndertakeService iUGUndertakeServiceLIZJ;
        String strLIZIZ;
        C1107670ep0 unloginCoinPendantConfig;
        C02I2 loginPreData;
        String strLIZ;
        HashMap<String, Boolean> map = new HashMap<>();
        ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
        if (iCoinGlobalManagerLIZ != null && (unloginCoinPendantConfig = iCoinGlobalManagerLIZ.getUnloginCoinPendantConfig()) != null) {
            String strLJIILIIL = unloginCoinPendantConfig.LJIILIIL();
            if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
                map.put(strLJIILIIL, Boolean.TRUE);
                InterfaceC1103990ej4 interfaceC1103990ej4LIZ = C1103980ej3.LIZ("incentive_login");
                if (interfaceC1103990ej4LIZ instanceof InterfaceC1104850ekS) {
                    Iterator<Map.Entry<String, Boolean>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        if (((InterfaceC1104850ekS) interfaceC1103990ej4LIZ).hasThemeId(key)) {
                            map.put(key, Boolean.FALSE);
                        }
                    }
                }
                InterfaceC1103990ej4 interfaceC1103990ej4LIZ2 = C1103980ej3.LIZ("incentive_login");
                if ((interfaceC1103990ej4LIZ2 instanceof InterfaceC1104850ekS) && (loginPreData = ((InterfaceC1104850ekS) interfaceC1103990ej4LIZ2).getLoginPreData(true)) != null && (strLIZ = loginPreData.LIZ()) != null && strLIZ.length() != 0) {
                    map.put(strLIZ, Boolean.TRUE);
                }
            } else {
                ALog.i("UGIncentiveLoginShowThemeServiceImpl", "theme id is null");
            }
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUGUndertakeService.class, false);
        if (serviceFromMap != null) {
            iUGUndertakeServiceLIZJ = (IUGUndertakeService) serviceFromMap;
        } else {
            iUGUndertakeServiceLIZJ = UGUndertakeServiceImpl.LIZJ();
        }
        if (iUGUndertakeServiceLIZJ != null && (strLIZIZ = iUGUndertakeServiceLIZJ.LIZIZ()) != null) {
            map.put(strLIZIZ, Boolean.TRUE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the map is ");
        sb.append(map);
        ALog.i("UGIncentiveLoginShowThemeServiceImpl", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "theme_id_map");
        for (Map.Entry<String, Boolean> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue().booleanValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_login_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "mobThemeIdMap", "(Ljava/util/HashMap;)V", "0");
        return map;
    }
}
