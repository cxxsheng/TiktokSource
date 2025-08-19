package com.ss.android.ugc.aweme.video.simplayer;

import X.C13J7;
import X.C19930712rm;
import X.C19932612s5;
import X.C19948512ue;
import X.InterfaceC19954612vd;
import X.InterfaceC19956812vz;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.player.sdk.api.IPortraitService;
import com.ss.android.ugc.aweme.video.simplayer.SmartPortraitService;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SmartPortraitService implements IPortraitService {
    public boolean hasGetMTCFService;
    public SmartService mtcfService;

    public SmartService getMTCFService() {
        if (this.hasGetMTCFService) {
            return this.mtcfService;
        }
        SmartService service = SmartServiceManager.LIZJ().getService("smart_multi_task_client_feeds");
        this.mtcfService = service;
        this.hasGetMTCFService = true;
        return service;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
    public JSONObject getPortraits() {
        ConcurrentHashMap<String, String> concurrentHashMapLJ = PortraitCenterService.LJIIJJI().LJ();
        if (concurrentHashMapLJ != null && !concurrentHashMapLJ.isEmpty()) {
            return new JSONObject(concurrentHashMapLJ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
    public JSONObject getServerPortraits() {
        PortraitCenterService.LJIIJJI().getClass();
        ConcurrentHashMap<String, String> concurrentHashMapLJ = C19930712rm.LIZ().LJ();
        if (concurrentHashMapLJ != null && !concurrentHashMapLJ.isEmpty()) {
            return new JSONObject(concurrentHashMapLJ);
        }
        return null;
    }

    public SmartPortraitService() {
        SmartHARService.instance().addPredictListener(new InterfaceC19954612vd() { // from class: X.12vV
            @Override // X.InterfaceC19954612vd
            public final void LIZ(int i, Map map, boolean z) {
                SmartPortraitService.lambda$new$0(z, i, map);
            }
        });
        SmartServiceManager.LIZJ().getService("smart_block_prediction").LIZIZ(new InterfaceC19956812vz() { // from class: X.12vW
            @Override // X.InterfaceC19956812vz
            public final void LJIIZILJ(SmartOutputData smartOutputData) {
                SmartPortraitService.lambda$new$1(smartOutputData);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
    public Map<String, String> getGroupPortraits(String str) {
        return PortraitCenterService.LJIIJJI().LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
    public String getPortrait(String str) {
        return PortraitCenterService.LJIIJJI().LIZJ(str);
    }

    public static /* synthetic */ void lambda$new$1(SmartOutputData smartOutputData) {
        if (smartOutputData != null && smartOutputData.success()) {
            String label = smartOutputData.getLabel();
            if (!TextUtils.isEmpty(label)) {
                try {
                    try {
                        C13J7.LIZ().LIZJ(1011, Integer.parseInt(label));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sma23", "lam53", "java/lang/Exception", ProfileManager.VERSION);
                        C13J7.LIZ().LIZJ(1011, 0);
                    }
                } catch (Throwable th) {
                    C13J7.LIZ().LIZJ(1011, 0);
                    throw th;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
    public void updatePortraits(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                concurrentHashMap.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sma23", "upor2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        PortraitCenterService.LJIIJJI().getClass();
        C19932612s5.LIZ().LJIIIIZZ(concurrentHashMap);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
    public void updatePortrait(String str, String str2) {
        PortraitCenterService.LJIIJJI().getClass();
        C19932612s5.LIZ().LJII(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
    public void addGroupConfig(String str, List<String> list) {
        PortraitCenterService portraitCenterServiceLJIIJJI = PortraitCenterService.LJIIJJI();
        portraitCenterServiceLJIIJJI.getClass();
        if (str != null) {
            if (list != null) {
                portraitCenterServiceLJIIJJI.LJI.put(str, list);
            } else {
                portraitCenterServiceLJIIJJI.LJI.remove(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
    public Map<String, String> getPortrait(String str, Map<String, String> map) {
        SmartService mTCFService;
        String string;
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str) && "play_time_prob_dist".equals(str) && map != null && !TextUtils.isEmpty(map.get("sourceId")) && (mTCFService = getMTCFService()) != null && mTCFService.enable()) {
            String str2 = map.get("sourceId");
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(str2, "awemeId");
            C19948512ue c19948512ueLIZLLL = mTCFService.LIZLLL("getCurveParam", c19948512ue);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPortraits key = watch time, sourceId = ");
            sb.append(str2);
            sb.append(", result = ");
            if (c19948512ueLIZLLL == null) {
                string = " null";
            } else {
                string = c19948512ueLIZLLL.toString();
            }
            sb.append(string);
            StringBuilderCache.release(sb);
            if (c19948512ueLIZLLL != null) {
                String strLJIIIZ = c19948512ueLIZLLL.LJIIIZ("gamma");
                String strLJIIIZ2 = c19948512ueLIZLLL.LJIIIZ("beta");
                String strLJIIIZ3 = c19948512ueLIZLLL.LJIIIZ("eta");
                if (!TextUtils.isEmpty(strLJIIIZ) && !TextUtils.isEmpty(strLJIIIZ2) && !TextUtils.isEmpty(strLJIIIZ3)) {
                    map2.put("gamma", strLJIIIZ);
                    map2.put("beta", strLJIIIZ2);
                    map2.put("eta", strLJIIIZ3);
                }
            }
        }
        return map2;
    }

    public static /* synthetic */ void lambda$new$0(boolean z, int i, Map map) {
        if (z) {
            C13J7.LIZ().LIZJ(1009, i);
        }
    }
}
